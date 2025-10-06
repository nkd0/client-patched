/*      */ package com.wurmonline.client.startup.packs;
/*      */ 
/*      */ import com.wurmonline.client.GameCrashedException;
/*      */ import de.vxart.io.ZipEntryInputStream;
/*      */ import java.io.BufferedInputStream;
/*      */ import java.io.ByteArrayInputStream;
/*      */ import java.io.ByteArrayOutputStream;
/*      */ import java.io.Closeable;
/*      */ import java.io.DataInputStream;
/*      */ import java.io.File;
/*      */ import java.io.FileNotFoundException;
/*      */ import java.io.FileOutputStream;
/*      */ import java.io.IOException;
/*      */ import java.io.InputStream;
/*      */ import java.io.OutputStream;
/*      */ import java.io.UnsupportedEncodingException;
/*      */ import java.net.HttpURLConnection;
/*      */ import java.net.MalformedURLException;
/*      */ import java.net.URI;
/*      */ import java.net.URISyntaxException;
/*      */ import java.net.URL;
/*      */ import java.util.Enumeration;
/*      */ import java.util.HashMap;
/*      */ import java.util.LinkedHashMap;
/*      */ import java.util.Map;
/*      */ import java.util.zip.CRC32;
/*      */ import java.util.zip.CheckedInputStream;
/*      */ import java.util.zip.Checksum;
/*      */ import java.util.zip.InflaterInputStream;
/*      */ import java.util.zip.ZipEntry;
/*      */ import java.util.zip.ZipException;
/*      */ import java.util.zip.ZipFile;
/*      */ import java.util.zip.ZipOutputStream;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public final class MultiPack
/*      */   implements Comparable<MultiPack>
/*      */ {
/*      */   private static final int BUFFER_SIZE = 4096;
/*      */   private static final String ART_CHANGELOG = "art_changelog.txt";
/*      */   private final MultiPackUpdater owner;
/*      */   private final String packName;
/*      */   private final File packFile;
/*      */   private final URL remoteFile;
/*      */   private final URL remoteFileCDN;
/*      */   private final URL remoteIndex;
/*      */   private final File tempFile;
/*      */   private final File backupFile;
/*      */   
/*      */   private static final class MultiPackEntry
/*      */   {
/*      */     final String name;
/*      */     final long crc;
/*      */     final long endOffset;
/*      */     boolean valid;
/*      */     
/*      */     MultiPackEntry(String name, long crc, long endOffset) {
/*   65 */       this.name = name;
/*   66 */       this.crc = crc;
/*   67 */       this.endOffset = endOffset;
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private boolean indexDownloaded = false;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private boolean uptodate = false;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private boolean newpack = false;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private final Map<String, MultiPackEntry> items;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   MultiPack(String baseURL, String cdnURL, File baseDir, String packName, MultiPackUpdater owner) throws MalformedURLException {
/*  110 */     this.packName = packName;
/*  111 */     this.packFile = new File(baseDir, packName);
/*  112 */     this.owner = owner;
/*  113 */     this.remoteFile = new URL(baseURL + packName);
/*  114 */     this.remoteIndex = new URL(baseURL + packName + ".idx");
/*  115 */     this.remoteFileCDN = new URL(cdnURL + packName);
/*      */     
/*  117 */     this.tempFile = new File(this.packFile.getAbsolutePath() + ".tmp");
/*  118 */     this.backupFile = new File(this.packFile.getAbsolutePath() + ".bak");
/*      */     
/*  120 */     this.items = new LinkedHashMap<>();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getName() {
/*  128 */     return this.packName;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void index() {
/*  143 */     if (!this.packFile.exists()) {
/*      */       
/*  145 */       this.owner.reportPackStatus(this, "Downloading new pack...", "Connecting");
/*      */ 
/*      */       
/*  148 */       if (!downloadFull(this.remoteFileCDN))
/*      */       {
/*  150 */         downloadFull(this.remoteFile);
/*      */       }
/*  152 */       this.newpack = true;
/*      */     } 
/*      */     
/*  155 */     this.owner.reportPackStatus(this, "Fetching index...", "Connecting");
/*  156 */     getRemoteIndex();
/*  157 */     this.owner.reportPackStatus(this, "Checking index...", "Indexing");
/*  158 */     diffIndexes();
/*  159 */     if (!isComplete())
/*      */     {
/*  161 */       this.owner.reportPackStatus(this, "Waiting to perform update...", "Waiting");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isNew() {
/*  170 */     return this.newpack;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isComplete() {
/*  178 */     return this.uptodate;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean verify() {
/*  187 */     diffIndexes();
/*      */     
/*  189 */     return isComplete();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void getRemoteIndex() {
/*  199 */     if (this.indexDownloaded) {
/*      */       return;
/*      */     }
/*  202 */     ByteArrayOutputStream tempOutput = new ByteArrayOutputStream();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  208 */     this.owner.reportPackProgress(this, "Downloading index for " + this.packName, 0L, 1L);
/*  209 */     downloadWithRetries(this.remoteIndex, tempOutput, null, this, -1);
/*      */ 
/*      */     
/*  212 */     ByteArrayInputStream tempInput = new ByteArrayInputStream(tempOutput.toByteArray());
/*      */     
/*  214 */     Checksum checker = new CRC32();
/*      */     
/*  216 */     DataInputStream index = new DataInputStream(new CheckedInputStream(new InflaterInputStream(new BufferedInputStream(tempInput)), checker));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     try {
/*  226 */       this.items.clear();
/*      */       String name;
/*  228 */       while (!"".equals(name = index.readUTF())) {
/*      */         
/*  230 */         long crc = index.readLong();
/*  231 */         long endOffset = index.readLong();
/*  232 */         this.items.put(name, new MultiPackEntry(name, crc, endOffset));
/*      */       } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  241 */       long computedChecksum = checker.getValue();
/*  242 */       long storedChecksum = index.readLong();
/*      */       
/*  244 */       if (computedChecksum != storedChecksum)
/*      */       {
/*  246 */         throw new MultiPackException("Index file corrupted or out-of-date!");
/*      */       }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  253 */       this.indexDownloaded = true;
/*      */     
/*      */     }
/*  256 */     catch (IOException e) {
/*      */       
/*  258 */       throw new MultiPackException("Unable to read remote index, update server may be unreachable.", e);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void diffIndexes() {
/*  271 */     if (!this.indexDownloaded)
/*      */     {
/*  273 */       throw new MultiPackException("Pack indexing is required.");
/*      */     }
/*      */     
/*  276 */     ZipFile archive = openArchive();
/*      */ 
/*      */     
/*      */     try {
/*  280 */       for (MultiPackEntry entry : this.items.values())
/*      */       {
/*  282 */         entry.valid = false;
/*      */       }
/*      */       
/*  285 */       int pos = 0;
/*  286 */       int len = archive.size();
/*      */ 
/*      */       
/*  289 */       Enumeration<? extends ZipEntry> zipEntries = archive.entries();
/*  290 */       while (zipEntries.hasMoreElements()) {
/*      */         
/*  292 */         ZipEntry zipEntry = zipEntries.nextElement();
/*  293 */         MultiPackEntry packEntry = this.items.get(zipEntry.getName());
/*      */         
/*  295 */         this.owner.reportPackProgress(this, zipEntry.getName(), ++pos, len);
/*      */         
/*  297 */         if (packEntry != null)
/*      */         {
/*  299 */           if (zipEntry.getCrc() == packEntry.crc) {
/*      */ 
/*      */             
/*  302 */             packEntry.valid = true;
/*      */             
/*  304 */             if ("art_changelog.txt".equals(packEntry.name)) {
/*      */               
/*      */               try {
/*      */                 
/*  308 */                 InputStream stream = archive.getInputStream(zipEntry);
/*  309 */                 submitChangelog(stream);
/*      */               }
/*  311 */               catch (IOException e) {
/*      */                 
/*  313 */                 System.out.println("Unable to read art changelog!");
/*      */               } 
/*      */             }
/*      */           } 
/*      */         }
/*      */       } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  333 */       this.uptodate = true;
/*  334 */       for (MultiPackEntry entry : this.items.values()) {
/*      */         
/*  336 */         if (!entry.valid) {
/*      */           
/*  338 */           this.uptodate = false;
/*      */ 
/*      */           
/*      */           break;
/*      */         } 
/*      */       } 
/*      */     } finally {
/*  345 */       closeArchive(archive);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void clear() {
/*  352 */     this.items.clear();
/*  353 */     this.indexDownloaded = false;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private ZipFile openArchive() {
/*      */     ZipOutputStream zipOut;
/*      */     try {
/*  366 */       return new ZipFile(this.packFile);
/*      */     }
/*  368 */     catch (ZipException e) {
/*      */       
/*  370 */       System.out.println("Invalid archive " + this.packFile);
/*  371 */       e.printStackTrace();
/*      */     }
/*  373 */     catch (FileNotFoundException e) {
/*      */       
/*  375 */       System.out.println("Missing archive " + this.packFile);
/*      */     }
/*  377 */     catch (IOException e) {
/*      */       
/*  379 */       System.out.println("Unable to open archive " + this.packFile);
/*  380 */       e.printStackTrace();
/*      */     } 
/*      */     
/*  383 */     if (this.packFile.exists())
/*      */     {
/*  385 */       if (!this.packFile.delete())
/*      */       {
/*  387 */         throw new MultiPackException("Could not delete invalid archive " + this.packFile);
/*      */       }
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     try {
/*  396 */       zipOut = new ZipOutputStream(new FileOutputStream(this.packFile));
/*      */     }
/*  398 */     catch (FileNotFoundException e) {
/*      */       
/*  400 */       throw new MultiPackException("Could not create empty archive " + this.packFile, e);
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/*      */     try {
/*  406 */       zipOut.putNextEntry(new ZipEntry("empty.arc"));
/*      */     }
/*  408 */     catch (IOException e) {
/*      */       
/*  410 */       throw new MultiPackException("Could not populate empty archive " + this.packFile, e);
/*      */     }
/*      */     finally {
/*      */       
/*  414 */       close(zipOut);
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     try {
/*  421 */       return new ZipFile(this.packFile);
/*      */     }
/*  423 */     catch (ZipException e) {
/*      */       ZipOutputStream zipOutputStream;
/*  425 */       throw new MultiPackException("Invalid archive " + this.packFile, zipOutputStream);
/*      */     }
/*  427 */     catch (IOException e) {
/*      */       
/*  429 */       throw new MultiPackException("Unable to open archive " + this.packFile, e);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void closeArchive(ZipFile archive) {
/*  437 */     if (archive == null) {
/*      */       return;
/*      */     }
/*      */     try {
/*  441 */       archive.close();
/*      */     }
/*  443 */     catch (IOException e) {
/*      */       
/*  445 */       System.out.println("Problem closing archive");
/*  446 */       e.printStackTrace();
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private static void close(Closeable resource) {
/*  452 */     close(resource, "Problem closing object (ignored)");
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private static void close(Closeable resource, String message) {
/*      */     try {
/*  459 */       resource.close();
/*      */     }
/*  461 */     catch (IOException e) {
/*      */       
/*  463 */       System.out.println(message);
/*  464 */       e.printStackTrace();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void download() {
/*  480 */     this.owner.reportPackStatus(this, "Looking for outdated local files...", "Analyzing");
/*  481 */     downloadDelta();
/*      */ 
/*      */     
/*  484 */     this.owner.reportPackStatus(this, "Validating pack contents...", "Verifying");
/*  485 */     diffIndexes();
/*      */     
/*  487 */     if (!isComplete())
/*      */     {
/*  489 */       throw new MultiPackException("Unknown error during update.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private boolean downloadFull(URL packURL) {
/*      */     FileOutputStream output;
/*  502 */     this.owner.reportPackProgress(this, "Downloading " + this.packName, 0L, 1L);
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     try {
/*  508 */       output = new FileOutputStream(this.packFile);
/*      */     }
/*  510 */     catch (FileNotFoundException e) {
/*      */       
/*  512 */       throw new MultiPackException("Could not access local file " + this.packFile, e);
/*      */     } 
/*      */     
/*  515 */     IOException err = null;
/*      */ 
/*      */ 
/*      */     
/*      */     try {
/*  520 */       downloadSingle(packURL, output, null, this, -1);
/*      */     }
/*  522 */     catch (IOException e) {
/*      */       
/*  524 */       System.out.println("Failed to download full pack " + this.packFile);
/*  525 */       e.printStackTrace();
/*      */       
/*  527 */       err = e;
/*      */     } 
/*      */ 
/*      */     
/*  531 */     close(output);
/*      */ 
/*      */     
/*  534 */     if (err != null) {
/*      */       
/*  536 */       if (!this.packFile.delete())
/*      */       {
/*  538 */         throw new MultiPackException("Could not delete incomplete file " + this.packFile);
/*      */       }
/*      */       
/*  541 */       return false;
/*      */     } 
/*  543 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void downloadDelta() {
/*      */     ZipOutputStream zipOut;
/*  552 */     if (this.tempFile.exists() && !this.tempFile.delete())
/*      */     {
/*  554 */       throw new MultiPackException("Could not delete existing temp file " + this.tempFile);
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     try {
/*  561 */       zipOut = new ZipOutputStream(new FileOutputStream(this.tempFile));
/*      */     }
/*  563 */     catch (FileNotFoundException e) {
/*      */       
/*  565 */       throw new MultiPackException("Could not access temp file " + this.tempFile, e);
/*      */     } 
/*      */ 
/*      */     
/*  569 */     long copiedEntries = 0L;
/*  570 */     long totalEntries = this.items.size();
/*      */ 
/*      */     
/*  573 */     long prevEndOffset = -1L;
/*  574 */     Map<String, String> headers = new HashMap<>();
/*  575 */     ByteArrayOutputStream tempOut = new ByteArrayOutputStream();
/*      */ 
/*      */     
/*  578 */     CRC32 crc = new CRC32();
/*      */     
/*  580 */     ZipFile archive = openArchive();
/*      */     
/*      */     try {
/*  583 */       for (MultiPackEntry entry : this.items.values()) {
/*      */         
/*  585 */         this.owner.reportPackProgress(this, entry.name, copiedEntries, totalEntries);
/*      */         
/*  587 */         long endOffset = entry.endOffset;
/*      */ 
/*      */ 
/*      */         
/*      */         try {
/*  592 */           ZipEntry zipEntry = new ZipEntry(entry.name);
/*  593 */           zipOut.putNextEntry(zipEntry);
/*      */           
/*  595 */           ByteArrayInputStream validData = null;
/*      */ 
/*      */           
/*  598 */           if (entry.valid) {
/*      */             
/*      */             try {
/*      */ 
/*      */               
/*  603 */               InputStream stream = archive.getInputStream(archive.getEntry(entry.name));
/*      */ 
/*      */               
/*  606 */               tempOut.reset();
/*  607 */               copyStream(stream, tempOut, 0L, null);
/*      */ 
/*      */               
/*  610 */               byte[] data = tempOut.toByteArray();
/*  611 */               crc.reset();
/*  612 */               crc.update(data);
/*      */ 
/*      */               
/*  615 */               if (crc.getValue() == entry.crc)
/*      */               {
/*  617 */                 validData = new ByteArrayInputStream(data);
/*      */               }
/*      */               else
/*      */               {
/*  621 */                 System.out.println("Incorrect crc from local data, fetching remote copy for " + entry.name);
/*      */               }
/*      */             
/*  624 */             } catch (IOException e) {
/*      */               
/*  626 */               System.out.println("Error while checking local data, fetching remote copy for " + entry.name);
/*  627 */               e.printStackTrace();
/*      */             } 
/*      */           }
/*      */ 
/*      */           
/*  632 */           if (validData == null) {
/*      */ 
/*      */             
/*  635 */             headers.put("Range", "bytes=" + (prevEndOffset + 1L) + "-" + endOffset);
/*  636 */             int contentSize = (int)(endOffset - prevEndOffset);
/*      */             
/*  638 */             int tries = 3;
/*      */ 
/*      */ 
/*      */             
/*      */             while (true) {
/*      */               try {
/*  644 */                 tempOut.reset();
/*  645 */                 downloadWithRetries(this.remoteFile, tempOut, headers, null, contentSize);
/*      */ 
/*      */                 
/*  648 */                 byte[] requestBytes = tempOut.toByteArray();
/*  649 */                 ByteArrayInputStream tempIn = new ByteArrayInputStream(requestBytes);
/*  650 */                 ZipEntryInputStream unzipped = new ZipEntryInputStream(new DataInputStream(tempIn));
/*      */ 
/*      */                 
/*  653 */                 tempOut.reset();
/*  654 */                 copyStream((InputStream)unzipped, tempOut, 0L, this);
/*      */ 
/*      */                 
/*  657 */                 byte[] inflatedData = tempOut.toByteArray();
/*  658 */                 crc.reset();
/*  659 */                 crc.update(inflatedData);
/*      */ 
/*      */                 
/*  662 */                 if (crc.getValue() == entry.crc) {
/*      */                   
/*  664 */                   validData = new ByteArrayInputStream(inflatedData);
/*      */                   
/*      */                   break;
/*      */                 } 
/*  668 */                 System.out.println("Incorrect CRC from remote copy for " + entry.name + " (expected=" + entry.crc + " actual=" + crc
/*  669 */                     .getValue() + ")");
/*      */ 
/*      */                 
/*  672 */                 int maxIndex = Math.min(requestBytes.length, 256);
/*  673 */                 for (int i = 0; i < maxIndex; i++) {
/*      */                   
/*  675 */                   switch (i % 16) {
/*      */                     
/*      */                     case 0:
/*  678 */                       if (i > 0) System.out.println(); 
/*      */                       break;
/*      */                     case 8:
/*  681 */                       System.out.print("  ");
/*      */                       break;
/*      */                     default:
/*  684 */                       System.out.print(" "); break;
/*      */                   } 
/*  686 */                   System.out.printf("%02X", new Object[] { Byte.valueOf(requestBytes[i]) });
/*      */                 } 
/*  688 */                 System.out.println();
/*      */               }
/*  690 */               catch (IOException e) {
/*      */                 
/*  692 */                 System.out.println("Error while fetching remote copy for " + entry.name);
/*  693 */                 e.printStackTrace();
/*      */               }
/*  695 */               catch (IllegalArgumentException e) {
/*      */                 
/*  697 */                 System.out.println("Error while fetching remote copy for " + entry.name);
/*  698 */                 e.printStackTrace();
/*      */               } 
/*      */               
/*  701 */               tries--;
/*  702 */               if (tries == 0) {
/*      */                 
/*  704 */                 System.out.println("All retries failed for " + entry.name + " with " + (String)headers.get("Range"));
/*  705 */                 throw new MultiPackException("All attempts failed for " + entry.name);
/*      */               } 
/*      */             } 
/*      */           } 
/*      */ 
/*      */           
/*  711 */           copyStream(validData, zipOut, 0L, this);
/*      */ 
/*      */           
/*  714 */           if ("art_changelog.txt".equals(entry.name) && validData != null) {
/*      */             
/*  716 */             validData.reset();
/*  717 */             submitChangelog(validData);
/*      */           } 
/*      */ 
/*      */           
/*  721 */           zipOut.closeEntry();
/*      */           
/*  723 */           if (zipEntry.getCrc() != entry.crc)
/*      */           {
/*  725 */             throw new MultiPackException("Written zip entry had incorrect crc for " + entry.name);
/*      */           }
/*      */         }
/*  728 */         catch (IllegalArgumentException e) {
/*      */ 
/*      */           
/*  731 */           close(zipOut, "Problem closing zip output");
/*      */           
/*  733 */           throw new MultiPackException("Error while handling " + entry.name, e);
/*      */         }
/*  735 */         catch (IOException e) {
/*      */ 
/*      */           
/*  738 */           close(zipOut, "Problem closing zip output");
/*      */           
/*  740 */           throw new MultiPackException("Error while handling " + entry.name, e);
/*      */         } 
/*      */ 
/*      */         
/*  744 */         prevEndOffset = endOffset;
/*  745 */         copiedEntries++;
/*      */       } 
/*      */       
/*  748 */       this.owner.reportPackProgress(this, "", copiedEntries, totalEntries);
/*      */     
/*      */     }
/*      */     finally {
/*      */       
/*  753 */       close(zipOut, "Problem closing zip output");
/*      */ 
/*      */       
/*  756 */       closeArchive(archive);
/*      */     } 
/*      */ 
/*      */     
/*  760 */     if (this.backupFile.exists()) {
/*      */       
/*  762 */       System.out.println("WARNING: Backup already existed, deleting " + this.backupFile.getName());
/*  763 */       if (!this.backupFile.delete())
/*      */       {
/*  765 */         throw new MultiPackException("Could not delete existing backup file " + this.backupFile.getName());
/*      */       }
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  774 */     if (!this.packFile.renameTo(this.backupFile)) {
/*      */       
/*  776 */       this.tempFile.delete();
/*  777 */       throw new MultiPackException("Could not copy " + this.packFile.getName() + " to " + this.backupFile.getName());
/*      */     } 
/*      */     
/*  780 */     if (!this.tempFile.renameTo(this.packFile)) {
/*      */ 
/*      */       
/*  783 */       this.tempFile.delete();
/*  784 */       this.packFile.delete();
/*  785 */       this.backupFile.renameTo(this.packFile);
/*  786 */       throw new MultiPackException("Could not rename " + this.tempFile.getName() + " to " + this.packFile.getName());
/*      */     } 
/*      */ 
/*      */     
/*  790 */     this.backupFile.delete();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void submitChangelog(InputStream validData) {
/*  801 */     byte[] buffer = new byte[1024];
/*  802 */     StringBuilder sb = new StringBuilder();
/*  803 */     int len = 0;
/*      */     
/*  805 */     while (len != -1) {
/*      */       String s;
/*      */       
/*      */       try {
/*  809 */         len = validData.read(buffer);
/*      */       }
/*  811 */       catch (IOException e1) {
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  816 */         len = -1;
/*      */       } 
/*      */       
/*  819 */       if (len == -1) {
/*      */         break;
/*      */       }
/*      */ 
/*      */       
/*      */       try {
/*  825 */         s = new String(buffer, 0, len, "UTF-8");
/*      */       }
/*  827 */       catch (UnsupportedEncodingException e) {
/*      */         
/*  829 */         s = "Unsupported text encoding in art changelog!";
/*      */       } 
/*  831 */       sb.append(s);
/*      */     } 
/*      */     
/*  834 */     this.owner.reportPackChangelog(sb.toString());
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private static void downloadWithRetries(URL source, ByteArrayOutputStream destination, Map<String, String> headers, MultiPack responsible, int expectedSize) {
/*  840 */     int retries = 10;
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     while (true) {
/*      */       try {
/*  847 */         destination.reset();
/*      */         
/*  849 */         downloadSingle(source, destination, headers, responsible, expectedSize);
/*      */ 
/*      */ 
/*      */         
/*      */         break;
/*  854 */       } catch (IOException e) {
/*      */         
/*  856 */         String pathName = source.getPath();
/*  857 */         String fileName = pathName.substring(pathName.lastIndexOf('/') + 1);
/*      */         
/*  859 */         retries--;
/*  860 */         if (retries == 0)
/*      */         {
/*  862 */           throw new MultiPackException("All retries failed for " + fileName);
/*      */         }
/*      */         
/*  865 */         System.out.println("Error while downloading " + fileName + " (" + retries + " tries remaining)");
/*      */         
/*  867 */         e.printStackTrace();
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static void downloadSingle(URL source, OutputStream destination, Map<String, String> headers, MultiPack responsible, int expectedSize) throws IOException {
/*      */     InputStream remoteInput;
/*  884 */     HttpURLConnection conn = (HttpURLConnection)source.openConnection();
/*      */     
/*  886 */     if (headers != null) {
/*      */ 
/*      */       
/*  889 */       boolean disableCaching = false;
/*      */ 
/*      */       
/*  892 */       for (Map.Entry<String, String> entry : headers.entrySet()) {
/*      */         
/*  894 */         conn.setRequestProperty(entry.getKey(), entry.getValue());
/*      */         
/*  896 */         if (((String)entry.getKey()).equals("Range"))
/*      */         {
/*      */           
/*  899 */           disableCaching = true;
/*      */         }
/*      */       } 
/*      */       
/*  903 */       if (disableCaching) {
/*      */         
/*  905 */         conn.setUseCaches(false);
/*      */ 
/*      */         
/*  908 */         conn.setIfModifiedSince(0L);
/*      */       } 
/*      */     } 
/*      */     
/*  912 */     conn.connect();
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     try {
/*  918 */       remoteInput = conn.getInputStream();
/*      */     }
/*  920 */     catch (FileNotFoundException e) {
/*      */       
/*  922 */       String pathName = source.getPath();
/*  923 */       String fileName = pathName.substring(pathName.lastIndexOf('/') + 1);
/*      */       
/*  925 */       throw new MultiPackException("File missing on server: " + fileName, e);
/*      */     } 
/*      */     
/*  928 */     long size = conn.getContentLength();
/*      */     
/*  930 */     if (expectedSize > 0 && expectedSize != size) {
/*      */       
/*  932 */       String pathName = source.getPath();
/*  933 */       String fileName = pathName.substring(pathName.lastIndexOf('/') + 1);
/*      */       
/*  935 */       conn.disconnect();
/*      */       
/*  937 */       System.out.println("Size mismatch, expected " + expectedSize + " but got " + size);
/*  938 */       System.out.println("*** Response details ***");
/*  939 */       System.out.println("File: " + fileName);
/*      */       
/*  941 */       if (conn.getHeaderFields() != null && conn.getHeaderFields().keySet() != null)
/*      */       {
/*  943 */         for (String key : conn.getHeaderFields().keySet())
/*      */         {
/*  945 */           System.out.println(key + ": " + conn.getHeaderField(key));
/*      */         }
/*      */       }
/*      */       
/*  949 */       throw new MultiPackException("Patch requests are being tampered with, cannot proceed.");
/*      */     } 
/*      */ 
/*      */     
/*  953 */     copyStream(remoteInput, destination, size, responsible);
/*      */     
/*  955 */     close(remoteInput, "Problem closing network response stream.");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static void copyStream(InputStream source, OutputStream destination, long size, MultiPack responsible) throws IOException {
/*  995 */     byte[] buffer = new byte[4096];
/*  996 */     int len = 0;
/*  997 */     int read = 0;
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1002 */     if (size > 0L && responsible != null) {
/* 1003 */       responsible.owner.reportPackTransfer(responsible, 0L, size);
/*      */     }
/* 1005 */     while (len != -1) {
/*      */       
/* 1007 */       len = source.read(buffer);
/*      */       
/* 1009 */       if (len == -1) {
/*      */         break;
/*      */       }
/* 1012 */       destination.write(buffer, 0, len);
/*      */       
/* 1014 */       read += len;
/* 1015 */       if (size > 0L && responsible != null) {
/* 1016 */         responsible.owner.reportPackTransfer(responsible, read, size);
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int compareTo(MultiPack other) {
/* 1026 */     return this.packName.compareTo(other.packName);
/*      */   }
/*      */ 
/*      */   
/*      */   public static final String getClientVersion(String versionFileName) {
/* 1031 */     ByteArrayOutputStream out = new ByteArrayOutputStream();
/*      */ 
/*      */     
/*      */     try {
/* 1035 */       downloadWithRetries(getClientVersionURL(versionFileName, false), out, null, null, -1);
/*      */     }
/* 1037 */     catch (MultiPackException e1) {
/*      */ 
/*      */       
/* 1040 */       out.reset();
/*      */ 
/*      */       
/*      */       try {
/* 1044 */         downloadWithRetries(getClientVersionURL(versionFileName, true), out, null, null, -1);
/*      */       }
/* 1046 */       catch (MultiPackException e2) {
/*      */ 
/*      */         
/* 1049 */         throw GameCrashedException.forCrash("Could not check client version.", e1);
/*      */       } 
/*      */     } 
/*      */     
/* 1053 */     return new String(out.toByteArray());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final URL getClientVersionURL(String versionFileName, boolean useCoral) {
/*      */     URL verFile;
/*      */     try {
/* 1062 */       verFile = (new URI("http", "//www.wurmonline.com" + (useCoral ? ".nyud.net" : "") + "/client/" + versionFileName + "?ts=" + System.currentTimeMillis(), null)).toURL();
/*      */     }
/* 1064 */     catch (MalformedURLException e) {
/*      */       
/* 1066 */       throw GameCrashedException.forFailure("Error checking client version.");
/*      */     }
/* 1068 */     catch (URISyntaxException e) {
/*      */       
/* 1070 */       throw GameCrashedException.forFailure("Error checking client version.");
/*      */     } 
/*      */     
/* 1073 */     return verFile;
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\startup\packs\MultiPack.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */