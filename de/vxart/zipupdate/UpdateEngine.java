/*     */ package de.vxart.zipupdate;
/*     */ 
/*     */ import de.vxart.zipupdate.ui.MultiProgressDialog;
/*     */ import de.vxart.zipupdate.ui.ProgressDialog;
/*     */ import java.io.BufferedInputStream;
/*     */ import java.io.File;
/*     */ import java.io.FileOutputStream;
/*     */ import java.io.FilenameFilter;
/*     */ import java.io.IOException;
/*     */ import java.net.URL;
/*     */ import java.util.Enumeration;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.LinkedHashSet;
/*     */ import java.util.Map;
/*     */ import java.util.Set;
/*     */ import java.util.logging.ConsoleHandler;
/*     */ import java.util.logging.FileHandler;
/*     */ import java.util.logging.Handler;
/*     */ import java.util.logging.Level;
/*     */ import java.util.logging.Logger;
/*     */ import java.util.zip.ZipEntry;
/*     */ import java.util.zip.ZipFile;
/*     */ import java.util.zip.ZipOutputStream;
/*     */ import javax.swing.UIManager;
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
/*     */ public class UpdateEngine
/*     */ {
/*  56 */   protected static Logger logger = Logger.getLogger("de.vxart.zipupdate"); private ProgressListenerManager multiListeners;
/*     */   private ProgressListenerManager listeners;
/*     */   private static long startTime;
/*     */   
/*     */   static {
/*     */     try {
/*  62 */       String logLevel = System.getProperty("de.vxart.zipupdate.UpdateEngine.loglevel", "INFO");
/*  63 */       if (logLevel.length() > 2) {
/*     */         
/*  65 */         if (logLevel.equalsIgnoreCase("ALL")) {
/*     */           
/*  67 */           logger.setLevel(Level.ALL);
/*  68 */         } else if (logLevel.equalsIgnoreCase("FINEST")) {
/*     */           
/*  70 */           logger.setLevel(Level.FINEST);
/*  71 */         } else if (logLevel.equalsIgnoreCase("CONFIG")) {
/*     */           
/*  73 */           logger.setLevel(Level.CONFIG);
/*  74 */         } else if (logLevel.equalsIgnoreCase("FINER")) {
/*     */           
/*  76 */           logger.setLevel(Level.FINER);
/*  77 */         } else if (logLevel.equalsIgnoreCase("FINE")) {
/*     */           
/*  79 */           logger.setLevel(Level.FINE);
/*  80 */         } else if (logLevel.equalsIgnoreCase("INFO")) {
/*     */           
/*  82 */           logger.setLevel(Level.INFO);
/*  83 */         } else if (logLevel.equalsIgnoreCase("WARNING")) {
/*     */           
/*  85 */           logger.setLevel(Level.WARNING);
/*  86 */         } else if (logLevel.equalsIgnoreCase("SEVERE")) {
/*     */           
/*  88 */           logger.setLevel(Level.SEVERE);
/*     */         } 
/*     */       } else {
/*     */         
/*  92 */         logger.setLevel(Level.INFO);
/*     */       } 
/*  94 */       logger.setUseParentHandlers(false);
/*  95 */       logger.addHandler(new ConsoleHandler());
/*  96 */       logger.addHandler(new FileHandler("%t/jzipupdate.log")); byte b; int i; Handler[] arrayOfHandler;
/*  97 */       for (i = (arrayOfHandler = logger.getHandlers()).length, b = 0; b < i; ) { Handler handler = arrayOfHandler[b];
/*     */         
/*  99 */         handler.setLevel(logger.getLevel());
/*     */         b++; }
/*     */     
/* 102 */     } catch (Exception ex) {
/*     */       
/* 104 */       logger.log(Level.WARNING, "Failed to register log file", ex);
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
/*     */   public static void main(String[] args) throws Exception {
/* 118 */     if (args.length < 2) {
/*     */       
/* 120 */       System.err.println(
/* 121 */           "Usage: java de.vxart.zipupdate.UpdateEngine <ZIP file> <update URL>");
/*     */       
/* 123 */       System.err.println(
/* 124 */           "   or: java de.vxart.zipupdate.UpdateEngine <directory> <update base URL>");
/*     */       
/* 126 */       System.exit(1);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 134 */       UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
/*     */     }
/* 136 */     catch (Exception ex) {
/*     */       
/* 138 */       logger.log(Level.WARNING, "Failed to enable native LAF: " + ex.getMessage());
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 144 */     File input = new File(args[0]);
/*     */     
/* 146 */     URL url = null;
/*     */     
/*     */     try {
/* 149 */       url = new URL(args[1]);
/*     */     }
/* 151 */     catch (Exception ex) {
/*     */       
/* 153 */       logger.log(Level.SEVERE, "Invalid URL: " + args[1]);
/* 154 */       System.exit(2);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 160 */     UpdateEngine engine = new UpdateEngine();
/*     */     
/* 162 */     if (input.isDirectory()) {
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 167 */       File[] files = input.listFiles(
/* 168 */           new FilenameFilter()
/*     */           {
/*     */             public boolean accept(File dir, String name)
/*     */             {
/* 172 */               name = name.toLowerCase();
/* 173 */               return !(!name.endsWith(".zip") && !name.endsWith(".jar"));
/*     */             }
/*     */           });
/*     */       
/* 177 */       if (files.length < 1) {
/*     */         
/* 179 */         logger.log(Level.WARNING, "No ZIP/JAR files found at " + input.getAbsolutePath());
/* 180 */         System.exit(3);
/*     */       } 
/*     */       
/* 183 */       MultiProgressDialog mpd = new MultiProgressDialog();
/* 184 */       mpd.init("Monkeys!");
/* 185 */       engine.addProgressListener((ProgressListener)mpd);
/*     */       
/* 187 */       ZipFile[] archives = new ZipFile[files.length];
/* 188 */       UpdateLocation[] locations = new UpdateLocation[files.length];
/* 189 */       String[] messages = new String[files.length];
/*     */       
/* 191 */       for (int i = 0; i < files.length; i++) {
/*     */ 
/*     */         
/*     */         try {
/* 195 */           archives[i] = new ZipFile(files[i]);
/* 196 */           locations[i] = new UpdateLocation(new URL(url, files[i].getName()));
/* 197 */           messages[i] = files[i].getName();
/*     */         }
/* 199 */         catch (Exception ex) {
/*     */           
/* 201 */           logger.log(Level.SEVERE, "Failed to initialize arguments for: " + files[i].getAbsolutePath());
/* 202 */           System.exit(4);
/*     */         } 
/*     */       } 
/*     */       
/* 206 */       engine.update(archives, locations, messages);
/*     */     }
/*     */     else {
/*     */       
/* 210 */       if (!input.exists()) {
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 215 */         logger.log(Level.WARNING, "Update target doesn't exist, creating dummy: " + input.getAbsolutePath());
/*     */         
/* 217 */         ZipOutputStream zos = new ZipOutputStream(
/* 218 */             new FileOutputStream(input));
/* 219 */         zos.putNextEntry(new ZipEntry("banana"));
/* 220 */         zos.write(202);
/* 221 */         zos.write(254);
/* 222 */         zos.closeEntry();
/* 223 */         zos.close();
/*     */       } 
/*     */       
/* 226 */       ZipFile archive = new ZipFile(input);
/* 227 */       engine.addProgressListener((ProgressListener)new ProgressDialog());
/* 228 */       engine.update(archive, new UpdateLocation(url));
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public UpdateEngine() {
/* 238 */     this.listeners = new ProgressListenerManager();
/* 239 */     this.multiListeners = new ProgressListenerManager();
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
/*     */   public int update(ZipFile[] archives, UpdateLocation[] locations, String[] messages) throws IOException {
/* 260 */     if (archives.length != locations.length || 
/* 261 */       locations.length != messages.length || 
/* 262 */       locations.length != archives.length)
/*     */     {
/* 264 */       throw new IllegalArgumentException(
/* 265 */           "Argument arrays are unequal in length: archives=" + 
/* 266 */           archives.length + ", locations=" + 
/* 267 */           locations.length + ", messages=" + 
/* 268 */           messages.length);
/*     */     }
/*     */     
/* 271 */     this.multiListeners.init(
/* 272 */         "Updating " + archives.length + " archives...", 
/* 273 */         0, 
/* 274 */         archives.length);
/*     */     
/* 276 */     int updated = 0;
/* 277 */     for (int i = 0; i < archives.length; i++) {
/*     */       
/* 279 */       this.multiListeners.label(messages[i]);
/*     */       
/* 281 */       if (update(archives[i], locations[i])) {
/* 282 */         updated++;
/*     */       }
/* 284 */       this.multiListeners.update(i + 1);
/*     */     } 
/*     */     
/* 287 */     this.multiListeners.finish();
/*     */     
/* 289 */     return updated;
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
/*     */   public boolean update(ZipFile archive, UpdateLocation location) throws IOException {
/* 302 */     logger.log(Level.INFO, "TODO Updating " + archive.getName() + " from " + location.getUrl());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 309 */     Iterator<ProgressListener> it = this.listeners.iterator();
/* 310 */     while (it.hasNext())
/*     */     {
/* 312 */       location.addProgressListener(it.next());
/*     */     }
/*     */     
/* 315 */     this.listeners.init("Initializing...");
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 320 */     logger.log(Level.FINE, "Initializing patch set...");
/* 321 */     startTimer();
/* 322 */     Set<Resource> client = init(archive);
/* 323 */     logger.log(Level.FINE, "Initialized patch set (" + stopTimer() + " ms)");
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 328 */     logger.log(Level.FINE, "Fetching server-side CRC list...");
/* 329 */     startTimer();
/* 330 */     Set<Resource> server = location.getResources();
/* 331 */     logger.log(Level.FINE, "Fetched server-side CRC list (" + stopTimer() + " ms)");
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 336 */     logger.log(Level.FINE, "Diffing " + (server.size() + client.size()) + " items...");
/* 337 */     startTimer();
/* 338 */     Map<Resource, String> diff = diff(client, server);
/* 339 */     logger.log(Level.FINE, "Diffing finished (" + stopTimer() + " ms)");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 345 */     logger.log(Level.FINE, "Total items on server: " + server.size());
/* 346 */     logger.log(Level.FINE, "Total items on client: " + archive.size());
/* 347 */     printDiff(diff);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 352 */     logger.log(Level.FINE, "Patching " + archive.getName() + "...");
/* 353 */     startTimer();
/* 354 */     boolean patched = patch(archive, diff, location);
/* 355 */     if (!patched) {
/*     */       
/* 357 */       logger.log(Level.INFO, "No update necessary for " + archive.getName() + " (" + stopTimer() + " ms)");
/*     */     }
/*     */     else {
/*     */       
/* 361 */       logger.log(Level.INFO, "Updated " + archive.getName() + " (" + stopTimer() + " ms)");
/*     */     } 
/*     */     
/* 364 */     this.listeners.finish();
/*     */     
/* 366 */     return patched;
/*     */   }
/*     */ 
/*     */   
/*     */   private static void printDiff(Map<Resource, String> diff) {
/* 371 */     if (logger.isLoggable(Level.FINE)) {
/*     */ 
/*     */       
/* 374 */       int rem = 0, noop = rem, upd = noop, add = upd;
/*     */       
/* 376 */       logger.log(Level.FINE, "Final patch set size: " + diff.size());
/*     */       
/* 378 */       logger.log(Level.FINE, "This is what I would do:");
/*     */       
/* 380 */       if (diff.size() < 1) {
/*     */         
/* 382 */         logger.log(Level.FINE, "\tKeep all. No patching necessary.");
/*     */         
/*     */         return;
/*     */       } 
/* 386 */       for (Resource resource : diff.keySet()) {
/*     */         
/* 388 */         String flag = diff.get(resource);
/*     */         
/* 390 */         if (flag == "===") {
/*     */           
/* 392 */           noop++;
/*     */           continue;
/*     */         } 
/* 395 */         if (flag == "+++") {
/* 396 */           add++;
/* 397 */         } else if (flag == "!!!") {
/* 398 */           upd++;
/* 399 */         } else if (flag == "---") {
/* 400 */           rem++;
/*     */         } else {
/* 402 */           assert false : "Undefined flag: " + flag;
/*     */         } 
/* 404 */         logger.log(Level.FINER, "\t" + flag + " " + resource.getName());
/*     */       } 
/*     */       
/* 407 */       logger.log(Level.FINE, 
/* 408 */           "add: " + add + " " + 
/* 409 */           "update: " + upd + " " + 
/* 410 */           "remove: " + rem + " " + 
/* 411 */           "keep: " + noop);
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
/*     */   private Set<Resource> init(ZipFile archive) {
/* 429 */     assert archive != null;
/*     */     
/* 431 */     Set<Resource> patchSet = new LinkedHashSet<Resource>();
/*     */     
/* 433 */     for (Enumeration<? extends ZipEntry> entries = archive.entries(); entries.hasMoreElements(); ) {
/*     */       
/* 435 */       ZipEntry entry = entries.nextElement();
/*     */       
/* 437 */       Resource resource = new Resource(entry.getName());
/* 438 */       resource.setCrc(entry.getCrc());
/*     */ 
/*     */       
/*     */       try {
/* 442 */         resource.setData(archive.getInputStream(entry));
/*     */       }
/* 444 */       catch (Exception e) {
/*     */         
/* 446 */         throw new RuntimeException("Unable to open stream to " + entry.getName());
/*     */       } 
/*     */       
/* 449 */       patchSet.add(resource);
/*     */     } 
/*     */     
/* 452 */     return patchSet;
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
/*     */   private Map<Resource, String> diff(Set<Resource> client, Set<Resource> server) {
/* 466 */     Map<Resource, String> diff = new HashMap<Resource, String>(client.size());
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 471 */     for (Resource resource : client)
/*     */     {
/* 473 */       diff.put(resource, "---");
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 480 */     for (Resource serverResource : server) {
/*     */       
/* 482 */       String name = serverResource.getName();
/*     */       
/* 484 */       Resource clientResource = null;
/* 485 */       for (Resource _clientResource : client) {
/*     */         
/* 487 */         if (_clientResource.getName().equals(name)) {
/*     */           
/* 489 */           clientResource = _clientResource;
/*     */           
/*     */           break;
/*     */         } 
/*     */       } 
/* 494 */       if (clientResource == null) {
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 499 */         diff.put(serverResource, "+++");
/*     */         
/*     */         continue;
/*     */       } 
/* 503 */       long serverCRC = serverResource.getCrc();
/* 504 */       long clientCRC = clientResource.getCrc();
/*     */       
/* 506 */       if (serverCRC == clientCRC) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 515 */         diff.remove(clientResource);
/*     */ 
/*     */         
/*     */         continue;
/*     */       } 
/*     */ 
/*     */       
/* 522 */       diff.put(clientResource, "!!!");
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 527 */     return diff;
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
/*     */   private boolean patch(ZipFile archive, Map<Resource, String> diff, UpdateLocation location) throws IOException {
/* 545 */     if (diff.size() < 1) {
/* 546 */       return false;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 557 */     String MANIFEST = "META-INF/MANIFEST.MF";
/* 558 */     boolean remoteFirst = false;
/*     */     
/* 560 */     for (Resource resource : diff.keySet()) {
/*     */       
/* 562 */       String name = resource.getName();
/* 563 */       if (name.equals("META-INF/MANIFEST.MF")) {
/*     */         
/* 565 */         String flag = diff.get(resource);
/* 566 */         remoteFirst = !(!flag.equals("+++") && !flag.equals("+++"));
/*     */ 
/*     */ 
/*     */         
/*     */         break;
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 575 */     File tmpFile = new File(String.valueOf(archive.getName()) + ".tmp");
/* 576 */     if (!tmpFile.delete() && tmpFile.exists())
/*     */     {
/* 578 */       throw new IOException("Failed to delete existing tmp file: " + tmpFile);
/*     */     }
/*     */     
/* 581 */     ZipOutputStream zipFile = new ZipOutputStream(
/* 582 */         new FileOutputStream(tmpFile));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 587 */     location.fetchData(diff);
/*     */     
/* 589 */     Iterator<Resource> serverResources = location.getData(diff);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 594 */     int items = archive.size() + diff.size();
/* 595 */     this.listeners.init("Patching...", 0, items);
/*     */     
/* 597 */     logger.log(Level.FINE, "Starting to patch...");
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 602 */     if (remoteFirst) {
/*     */       
/* 604 */       logger.log(Level.FINER, "Patching first from REMOTE source.");
/* 605 */       patchRemotely(zipFile, diff, serverResources);
/* 606 */       patchLocally(zipFile, diff, archive);
/*     */     }
/*     */     else {
/*     */       
/* 610 */       logger.log(Level.FINER, "Patching first from LOCAL source.");
/* 611 */       patchLocally(zipFile, diff, archive);
/* 612 */       patchRemotely(zipFile, diff, serverResources);
/*     */     } 
/*     */     
/* 615 */     logger.log(Level.FINE, "Finalizing patched file...");
/* 616 */     this.listeners.init("Finalizing...");
/*     */     
/* 618 */     zipFile.close();
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 623 */     archive.close();
/*     */     
/* 625 */     logger.log(Level.FINE, "Finalized patched file.");
/*     */     
/* 627 */     File originalFile = new File(archive.getName());
/* 628 */     File backupFile = new File(String.valueOf(archive.getName()) + ".bck");
/*     */     
/* 630 */     logger.log(Level.FINE, "Replacing original by patched file...");
/*     */     
/* 632 */     if (originalFile.renameTo(backupFile)) {
/*     */       
/* 634 */       if (tmpFile.renameTo(originalFile)) {
/*     */         
/* 636 */         if (!backupFile.delete()) {
/* 637 */           logger.log(Level.WARNING, "Failed to delete backup: " + backupFile);
/*     */         }
/*     */       } else {
/*     */         
/* 641 */         throw new IOException("Failed to move patched file into place: " + tmpFile);
/*     */       }
/*     */     
/*     */     } else {
/*     */       
/* 646 */       throw new IOException("Failed to backup original file: " + originalFile);
/*     */     } 
/*     */     
/* 649 */     return true;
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
/*     */   private void patchLocally(ZipOutputStream zipFile, Map<Resource, String> diff, ZipFile archive) throws IOException {
/* 664 */     logger.log(Level.FINER, "Patching with local resources...");
/*     */     
/* 666 */     byte[] buf = new byte[4096];
/*     */     
/* 668 */     Enumeration<? extends ZipEntry> entries = archive.entries();
/* 669 */     while (entries.hasMoreElements()) {
/*     */       
/* 671 */       ZipEntry entry = entries.nextElement();
/*     */       
/* 673 */       String name = entry.getName();
/*     */       
/* 675 */       this.listeners.update(this.listeners.getProgress() + 1);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 681 */       String flag = "===";
/* 682 */       for (Resource resource : diff.keySet()) {
/*     */         
/* 684 */         if (name.equals(resource.getName())) {
/*     */           
/* 686 */           flag = diff.get(resource);
/*     */           
/*     */           break;
/*     */         } 
/*     */       } 
/* 691 */       if ("---".equals(flag)) {
/*     */         
/* 693 */         logger.log(Level.FINEST, "\t--- " + name);
/*     */         continue;
/*     */       } 
/* 696 */       if ("===".equals(flag)) {
/*     */         
/* 698 */         logger.log(Level.FINEST, "\t=== " + name);
/*     */         
/* 700 */         zipFile.putNextEntry(new ZipEntry(name));
/*     */         
/* 702 */         BufferedInputStream in = new BufferedInputStream(archive.getInputStream(entry));
/*     */         
/*     */         int len;
/* 705 */         while ((len = in.read(buf)) != -1)
/*     */         {
/* 707 */           zipFile.write(buf, 0, len);
/*     */         }
/*     */         
/* 710 */         zipFile.closeEntry();
/* 711 */         in.close();
/*     */       } 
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
/*     */   private void patchRemotely(ZipOutputStream zipFile, Map<Resource, String> diff, Iterator<Resource> serverResources) throws IOException {
/* 728 */     if (serverResources == null) {
/*     */       
/* 730 */       logger.log(Level.FINE, "No patching with remote resources required.");
/*     */       
/*     */       return;
/*     */     } 
/* 734 */     logger.log(Level.FINER, "Patching with remote resources...");
/*     */     
/* 736 */     byte[] buf = new byte[4096];
/* 737 */     while (serverResources.hasNext()) {
/*     */       
/* 739 */       Resource resource = serverResources.next();
/* 740 */       String name = resource.getName();
/*     */       
/* 742 */       logger.log(Level.FINEST, "\t+++/!!! " + name);
/*     */       
/* 744 */       this.listeners.update(this.listeners.getProgress() + 1);
/*     */       
/* 746 */       ZipEntry entry = new ZipEntry(name);
/* 747 */       zipFile.putNextEntry(entry);
/*     */       
/* 749 */       BufferedInputStream in = new BufferedInputStream(resource.getData());
/*     */       
/*     */       int len;
/* 752 */       while ((len = in.read(buf)) != -1)
/*     */       {
/* 754 */         zipFile.write(buf, 0, len);
/*     */       }
/*     */       
/* 757 */       zipFile.closeEntry();
/*     */       
/* 759 */       in.close();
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
/*     */   private static void startTimer() {
/* 771 */     startTime = System.currentTimeMillis();
/*     */   }
/*     */ 
/*     */   
/*     */   private static long stopTimer() {
/* 776 */     assert startTime != 0L : "Called stopTimer() before startTimer()";
/* 777 */     long time = System.currentTimeMillis() - startTime;
/* 778 */     startTime = 0L;
/* 779 */     return time;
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
/*     */   public void addProgressListener(ProgressListener listener) {
/* 794 */     if (listener instanceof MultiProgressListener)
/*     */     {
/* 796 */       this.multiListeners.add(((MultiProgressListener)listener).getOverallProgressListener());
/*     */     }
/*     */     
/* 799 */     this.listeners.add(listener);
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
/*     */   public void removeProgressListener(ProgressListener listener) {
/* 812 */     if (listener instanceof MultiProgressListener)
/*     */     {
/* 814 */       this.multiListeners.remove(((MultiProgressListener)listener).getOverallProgressListener());
/*     */     }
/*     */     
/* 817 */     this.listeners.remove(listener);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\de\vxart\zipupdate\UpdateEngine.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */