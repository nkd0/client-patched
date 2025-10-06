/*     */ package de.vxart.zipupdate;
/*     */ 
/*     */ import de.vxart.zip.CentralDirectoryRecord;
/*     */ import de.vxart.zip.EndOfCentralDirectory;
/*     */ import java.io.BufferedOutputStream;
/*     */ import java.io.DataOutputStream;
/*     */ import java.io.File;
/*     */ import java.io.FileOutputStream;
/*     */ import java.io.FilenameFilter;
/*     */ import java.io.IOException;
/*     */ import java.io.RandomAccessFile;
/*     */ import java.util.LinkedHashMap;
/*     */ import java.util.Map;
/*     */ import java.util.logging.Level;
/*     */ import java.util.logging.Logger;
/*     */ import java.util.zip.CRC32;
/*     */ import java.util.zip.CheckedOutputStream;
/*     */ import java.util.zip.Checksum;
/*     */ import java.util.zip.Deflater;
/*     */ import java.util.zip.DeflaterOutputStream;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Indexer
/*     */ {
/*  49 */   private static Logger logger = Logger.getLogger(Indexer.class.getName());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void main(String[] args) throws Exception {
/*  60 */     if (args.length < 1) {
/*     */       
/*  62 */       System.err.println("Usage: java de.vxart.zipupdate.Indexer <ZIP file | directory>");
/*  63 */       System.exit(1);
/*     */     } 
/*     */     
/*  66 */     File input = new File(args[0]);
/*     */     
/*  68 */     if (input.isFile()) {
/*     */       
/*  70 */       index(input);
/*     */     }
/*  72 */     else if (input.isDirectory()) {
/*     */       
/*  74 */       File[] files = input.listFiles(new FilenameFilter()
/*     */           {
/*     */             public boolean accept(File dir, String name)
/*     */             {
/*  78 */               name = name.toLowerCase();
/*  79 */               return !(!name.endsWith(".zip") && !name.endsWith(".jar"));
/*     */             }
/*     */           });
/*     */       
/*  83 */       if (files.length < 1) {
/*     */         
/*  85 */         logger.log(Level.WARNING, "No ZIP/JAR files found in " + input.getCanonicalPath());
/*  86 */         System.exit(2);
/*     */       } 
/*     */       
/*  89 */       logger.log(Level.INFO, "Generating index for all files in " + input); byte b; int i;
/*     */       File[] arrayOfFile1;
/*  91 */       for (i = (arrayOfFile1 = files).length, b = 0; b < i; ) { File file = arrayOfFile1[b];
/*     */         
/*  93 */         index(file);
/*     */         b++; }
/*     */     
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void index(File archive) throws IOException {
/* 114 */     logger.log(Level.INFO, "Generating index for " + archive.getAbsolutePath());
/*     */     
/* 116 */     Map<Resource, Long> entries = parseZipFile(archive);
/*     */     
/* 118 */     Checksum checker = new CRC32();
/* 119 */     Deflater deflater = new Deflater(9, false);
/*     */     
/* 121 */     File indexFile = new File(
/* 122 */         archive.getParentFile(), 
/* 123 */         String.valueOf(archive.getName()) + ".idx");
/*     */     
/* 125 */     DataOutputStream index = new DataOutputStream(
/* 126 */         new CheckedOutputStream(
/* 127 */           new BufferedOutputStream(
/* 128 */             new DeflaterOutputStream(
/* 129 */               new FileOutputStream(indexFile), 
/* 130 */               deflater)), 
/*     */           
/* 132 */           checker));
/*     */ 
/*     */     
/* 135 */     for (Resource entry : entries.keySet()) {
/*     */       
/* 137 */       String name = entry.getName();
/* 138 */       long crc = entry.getCrc();
/* 139 */       long endOffset = ((Long)entries.get(entry)).longValue();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 148 */       index.writeUTF(name);
/* 149 */       index.writeLong(crc);
/* 150 */       index.writeLong(endOffset);
/*     */     } 
/*     */     
/* 153 */     index.writeUTF("");
/* 154 */     index.flush();
/*     */     
/* 156 */     long checksum = checker.getValue();
/* 157 */     index.writeLong(checksum);
/*     */     
/* 159 */     logger.log(Level.FINE, 
/* 160 */         "Checksum for index data: 0x" + 
/* 161 */         Long.toHexString(checksum).toUpperCase());
/*     */     
/* 163 */     index.close();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Map<Resource, Long> parseZipFile(File archive) throws IOException {
/* 178 */     RandomAccessFile file = new RandomAccessFile(archive, "r");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 188 */     byte[] sig = { 80, 75, 5, 6 };
/* 189 */     byte[] buf = new byte[44];
/*     */     
/* 191 */     int sigPos = -1;
/* 192 */     for (int i = 1; sigPos == -1; i++) {
/*     */       
/* 194 */       file.seek(file.length() - 22L - (i * 22));
/* 195 */       file.readFully(buf);
/* 196 */       sigPos = find(buf, sig);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 204 */     byte[] endOfCentralDirectory = new byte[22];
/* 205 */     System.arraycopy(buf, sigPos, endOfCentralDirectory, 0, endOfCentralDirectory.length);
/*     */     
/* 207 */     EndOfCentralDirectory eocd = new EndOfCentralDirectory(endOfCentralDirectory);
/* 208 */     file.seek(eocd.centralDirectoryOffset);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 215 */     Map<Resource, Long> entries = new LinkedHashMap<Resource, Long>();
/*     */     
/* 217 */     Resource resource = null;
/*     */     
/* 219 */     byte[] bytes = new byte[46];
/* 220 */     for (int j = 0; j < eocd.centralDirectoryRecordsAllDisks; j++) {
/*     */       
/* 222 */       file.readFully(bytes);
/*     */       
/* 224 */       CentralDirectoryRecord header = new CentralDirectoryRecord(bytes);
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 229 */       byte[] nameBytes = new byte[header.nameLength];
/* 230 */       file.readFully(nameBytes);
/* 231 */       String name = new String(nameBytes, "us-ascii");
/*     */       
/* 233 */       file.skipBytes(header.extraLength);
/* 234 */       file.skipBytes(header.fileCommentLength);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 242 */       if (resource != null)
/*     */       {
/* 244 */         entries.put(resource, Long.valueOf((header.offsetToLocalFileHeader - 1)));
/*     */       }
/*     */       
/* 247 */       resource = new Resource(name);
/* 248 */       resource.setCrc(header.crc);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 254 */     if (resource != null)
/*     */     {
/* 256 */       entries.put(resource, Long.valueOf((eocd.centralDirectoryOffset - 1)));
/*     */     }
/*     */     
/* 259 */     return entries;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static int find(byte[] source, byte[] key) {
/* 329 */     for (int i = 0; i < source.length - key.length; i++) {
/*     */ 
/*     */       
/* 332 */       int k = 0; while (true) { if (k >= key.length)
/*     */         {
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 338 */           return i + k - key.length; }  if (source[i + k] != key[k])
/*     */           break;  k++; }
/*     */     
/* 341 */     }  return -1;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\de\vxart\zipupdate\Indexer.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */