/*     */ package com.wurmonline.client.startup.packs;
/*     */ 
/*     */ import com.wurmonline.client.launcherfx.WurmMain;
/*     */ import com.wurmonline.client.settings.GlobalData;
/*     */ import com.wurmonline.client.util.Computer;
/*     */ import java.io.BufferedReader;
/*     */ import java.io.File;
/*     */ import java.io.FileNotFoundException;
/*     */ import java.io.FileOutputStream;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.io.InputStreamReader;
/*     */ import java.net.MalformedURLException;
/*     */ import java.net.URL;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collections;
/*     */ import java.util.Enumeration;
/*     */ import java.util.HashMap;
/*     */ import java.util.HashSet;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Set;
/*     */ import java.util.zip.ZipEntry;
/*     */ import java.util.zip.ZipFile;
/*     */ import java.util.zip.ZipOutputStream;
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
/*     */ public class MultiPackUpdater
/*     */ {
/*     */   private static final String BASE_PACKS = "http://updates.wurmonline.com/packs/";
/*     */   private static final String CDN_PACKS = "http://501271234.r.cdn77.net/packs/";
/*     */   private static final String CORAL_PACKS = "http://updates.wurmonline.com/packs/";
/*     */   private static final String TEST_PACK_LIST = "packlist_test.txt";
/*     */   private static final String UNSTABLE_PACK_LIST = "packlist_unstable.txt";
/*     */   private static final String MAIN_PACK_LIST = "packlist_stable.txt";
/*     */   public static final String PACK_TYPE_BASE = "base";
/*     */   public static final String PACK_TYPE_GRAPHICS = "graphics";
/*     */   public static final String PACK_TYPE_SOUND = "sound";
/*     */   public static final String PACK_TYPE_EXPERIMENTAL = "experimental";
/*     */   public static final String PACK_TYPE_UNKNOWN = "unknown";
/*     */   public static final String FORCE_CHECK = "force-check";
/*  65 */   private static final String[] packTypes = new String[] { "base", "graphics", "sound", "experimental" };
/*     */ 
/*     */   
/*     */   private final File baseDir;
/*     */ 
/*     */   
/*     */   private final String packList;
/*     */ 
/*     */   
/*     */   private final MultiPackListener listener;
/*     */ 
/*     */   
/*     */   private final boolean packListLoaded = false;
/*     */ 
/*     */   
/*  80 */   private final Map<String, List<MultiPack>> packListMap = new HashMap<>();
/*     */ 
/*     */   
/*  83 */   private final List<MultiPack> wantedPacks = new ArrayList<>();
/*     */ 
/*     */   
/*     */   private Set<String> newWantedPackTypes;
/*     */ 
/*     */   
/*     */   Set<String> wantedPackTypes;
/*     */ 
/*     */   
/*  92 */   volatile Thread runningThread = null;
/*     */ 
/*     */   
/*  95 */   volatile Thread waitingThread = null;
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean isDownloading = false;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MultiPackUpdater(MultiPackListener listener) {
/* 105 */     if (WurmMain.IS_TEST_CLIENT) {
/*     */       
/* 107 */       this.packList = "packlist_unstable.txt";
/*     */     }
/*     */     else {
/*     */       
/* 111 */       this.packList = "packlist_stable.txt";
/*     */     } 
/*     */     
/* 114 */     this.baseDir = GlobalData.getPackDirectory();
/* 115 */     Computer.ensureDirectoryExists(this.baseDir, true);
/*     */     
/* 117 */     this.listener = listener;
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
/*     */   protected synchronized Set<String> getSetWanted(Set<String> newSet) {
/* 132 */     Set<String> oldSet = this.newWantedPackTypes;
/* 133 */     this.newWantedPackTypes = newSet;
/* 134 */     return oldSet;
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
/*     */   public void startThread(Set<String> wantedSets) {
/* 147 */     if (getSetWanted(wantedSets) != null) {
/*     */       return;
/*     */     }
/*     */     
/* 151 */     this.waitingThread = new Thread(new Runnable()
/*     */         {
/*     */ 
/*     */           
/*     */           public void run()
/*     */           {
/* 157 */             if (MultiPackUpdater.this.runningThread != null) {
/*     */ 
/*     */               
/* 160 */               MultiPackUpdater.this.runningThread.interrupt();
/*     */               
/*     */               try {
/* 163 */                 MultiPackUpdater.this.runningThread.join();
/*     */               }
/* 165 */               catch (InterruptedException interruptedException) {}
/*     */             } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 172 */             MultiPackUpdater.this.runningThread = MultiPackUpdater.this.waitingThread;
/*     */             
/* 174 */             MultiPackUpdater.this.waitingThread = null;
/*     */ 
/*     */ 
/*     */             
/* 178 */             MultiPackUpdater.this.wantedPackTypes = MultiPackUpdater.this.getSetWanted(null);
/*     */ 
/*     */             
/* 181 */             MultiPackUpdater.this.startUpdate();
/*     */ 
/*     */             
/* 184 */             MultiPackUpdater.this.runningThread = null;
/*     */           }
/*     */         },  "Pack updater");
/* 187 */     this.waitingThread.setDaemon(true);
/* 188 */     this.waitingThread.start();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void checkInterrupts() {
/* 199 */     if (Thread.interrupted() && !this.isDownloading) {
/* 200 */       throw new MultiPackException("Interrupted!", new InterruptedException());
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void startUpdate() {
/*     */     try {
/* 210 */       migrate();
/*     */ 
/*     */ 
/*     */       
/* 214 */       this.listener.updateProgress("Loading pack list...");
/* 215 */       loadPackList();
/*     */ 
/*     */       
/* 218 */       boolean isForceCheck = this.wantedPackTypes.remove("force-check");
/*     */       
/* 220 */       this.listener.updateProgress("Selecting packs to use...");
/* 221 */       selectWantedPacks();
/*     */       
/* 223 */       this.listener.updateProgress("Looking for new pack contents...");
/* 224 */       loadPackIndexes();
/*     */       
/* 226 */       this.listener.updateProgress("Updating new packs...");
/* 227 */       packFileUpdate(isForceCheck);
/*     */       
/* 229 */       this.listener.updateComplete(this.wantedPacks.size() + " pack(s) up to date.", this.wantedPacks);
/*     */     }
/* 231 */     catch (MultiPackException e) {
/*     */       
/* 233 */       if (e.wasInterrupt()) {
/*     */         
/* 235 */         this.listener.updateFailed("Update aborted.");
/*     */       }
/*     */       else {
/*     */         
/* 239 */         e.printStackTrace();
/* 240 */         this.listener.updateFailed("Error: " + e.getMessage());
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void migrate() {
/*     */     MultiPack dummy;
/* 251 */     File stableCore = new File(this.baseDir, "graphics.jar");
/* 252 */     File stableSound = new File(this.baseDir, "sound.jar");
/* 253 */     File testCore = new File(this.baseDir, "test_graphics.jar");
/* 254 */     File testSound = new File(this.baseDir, "test_sound.jar");
/*     */     
/* 256 */     File[] oldCore = new File[10];
/* 257 */     oldCore[0] = new File(this.baseDir, "base.jar");
/* 258 */     for (int i = 1; i < oldCore.length; i++)
/*     */     {
/* 260 */       oldCore[i] = new File(this.baseDir, "optional" + i + ".jar");
/*     */     }
/* 262 */     File oldSound = new File(this.baseDir, "optionalsound.jar");
/*     */     
/* 264 */     boolean hasSource = false;
/* 265 */     for (int j = 0; j < oldCore.length; j++) {
/*     */       
/* 267 */       if (oldCore[j].exists()) {
/*     */         
/* 269 */         hasSource = true;
/*     */         
/*     */         break;
/*     */       } 
/*     */     } 
/* 274 */     boolean migrateOld = (!stableCore.exists() && hasSource);
/* 275 */     if (!testCore.exists()); boolean migrateTest = false;
/*     */ 
/*     */     
/* 278 */     if (!migrateOld && !migrateTest) {
/*     */       return;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 286 */       dummy = new MultiPack("http://updates.wurmonline.com/packs/", "http://501271234.r.cdn77.net/packs/", this.baseDir, "Converting pack structure", this);
/*     */     }
/* 288 */     catch (MalformedURLException e) {
/*     */       
/* 290 */       e.printStackTrace();
/*     */       return;
/*     */     } 
/* 293 */     List<MultiPack> dummyList = new ArrayList<>();
/* 294 */     dummyList.add(dummy);
/* 295 */     this.listener.setPackList(dummyList);
/*     */     
/* 297 */     if (migrateOld)
/*     */     {
/* 299 */       migrateOld(dummy, oldCore, stableCore, oldSound, stableSound);
/*     */     }
/*     */     
/* 302 */     if (migrateTest) {
/*     */       
/* 304 */       if (!testCore.exists() && stableCore.exists()) {
/*     */         
/* 306 */         this.listener.setPackStatus(dummy, "Converting " + stableCore.getName() + " to " + testCore.getName(), "Copying");
/* 307 */         Computer.copyFile(stableCore, testCore);
/*     */       } 
/*     */       
/* 310 */       if (!testSound.exists() && stableSound.exists()) {
/*     */         
/* 312 */         this.listener.setPackStatus(dummy, "Converting " + stableSound.getName() + " to " + testSound.getName(), "Copying");
/* 313 */         Computer.copyFile(stableSound, testSound);
/*     */       } 
/*     */     } 
/*     */     
/* 317 */     System.out.println("Pack migration complete.");
/*     */   }
/*     */ 
/*     */   
/*     */   private void migrateOld(MultiPack dummy, File[] coreSource, File coreDest, File soundSource, File soundDest) {
/*     */     ZipOutputStream zipOut;
/* 323 */     this.listener.setPackStatus(dummy, "Preparing migration of old packs", "Copying");
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 328 */       zipOut = new ZipOutputStream(new FileOutputStream(coreDest));
/*     */     }
/* 330 */     catch (FileNotFoundException e) {
/*     */       
/* 332 */       System.out.println("Error during pack migration to " + coreDest);
/* 333 */       e.printStackTrace();
/*     */       
/*     */       return;
/*     */     } 
/* 337 */     Set<String> seen = new HashSet<>();
/* 338 */     byte[] buffer = new byte[4096];
/*     */ 
/*     */     
/* 341 */     for (int i = 0; i < coreSource.length; i++) {
/*     */       ZipFile zipIn;
/* 343 */       File src = coreSource[i];
/* 344 */       this.listener.setPackStatus(dummy, "Migrating " + src.getName(), "Copying");
/*     */ 
/*     */ 
/*     */       
/*     */       try {
/* 349 */         zipIn = new ZipFile(src);
/*     */       }
/* 351 */       catch (IOException e) {
/*     */         
/* 353 */         System.out.println("Error opening " + src);
/* 354 */         e.printStackTrace();
/*     */       } 
/*     */ 
/*     */       
/* 358 */       int pos = 0;
/* 359 */       int size = zipIn.size();
/* 360 */       Enumeration<? extends ZipEntry> entries = zipIn.entries();
/* 361 */       while (entries.hasMoreElements()) {
/*     */         
/* 363 */         ZipEntry inEntry = entries.nextElement();
/* 364 */         this.listener.setPackProgress(dummy, inEntry.getName(), ++pos, size);
/* 365 */         if (!seen.add(inEntry.getName())) {
/*     */           continue;
/*     */         }
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 372 */         ZipEntry outEntry = new ZipEntry(inEntry);
/*     */ 
/*     */         
/*     */         try {
/* 376 */           InputStream entryIn = zipIn.getInputStream(inEntry);
/* 377 */           zipOut.putNextEntry(outEntry); int len;
/* 378 */           while ((len = entryIn.read(buffer)) != -1)
/*     */           {
/* 380 */             zipOut.write(buffer, 0, len);
/*     */           }
/* 382 */           zipOut.closeEntry();
/* 383 */           entryIn.close();
/*     */         }
/* 385 */         catch (IOException e) {
/*     */           
/* 387 */           System.out.println("Error on entry " + inEntry.getName());
/* 388 */           e.printStackTrace();
/*     */         } 
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/*     */       try {
/* 395 */         zipIn.close();
/*     */       }
/* 397 */       catch (IOException e) {
/*     */ 
/*     */         
/* 400 */         System.out.println("Problem closing zip input");
/* 401 */         e.printStackTrace();
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/*     */     try {
/* 407 */       zipOut.close();
/*     */     }
/* 409 */     catch (IOException e) {
/*     */ 
/*     */       
/* 412 */       System.out.println("Problem closing zip output");
/* 413 */       e.printStackTrace();
/*     */     } 
/*     */     
/* 416 */     if (!soundDest.exists() && soundSource.exists()) {
/*     */       
/* 418 */       this.listener.setPackStatus(dummy, "Converting " + soundSource.getName() + " to " + soundDest.getName(), "Copying");
/* 419 */       Computer.copyFile(soundSource, soundDest);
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
/*     */   private InputStream requestPackList(String packHost) throws IOException {
/*     */     URL listURL;
/*     */     try {
/* 438 */       listURL = new URL(packHost + this.packList);
/*     */     }
/* 440 */     catch (MalformedURLException e) {
/*     */       
/* 442 */       throw new MultiPackException("Could not parse pack list location.", e);
/*     */     } 
/*     */ 
/*     */     
/* 446 */     return listURL.openStream();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void loadPackList() {
/*     */     String packHost;
/*     */     InputStream is;
/*     */     try {
/* 458 */       packHost = "http://updates.wurmonline.com/packs/";
/* 459 */       is = requestPackList(packHost);
/*     */     }
/* 461 */     catch (IOException e) {
/*     */       
/* 463 */       System.out.println("Connection to patch server failed, falling back to Coral.");
/*     */       
/*     */       try {
/* 466 */         packHost = "http://updates.wurmonline.com/packs/";
/* 467 */         is = requestPackList(packHost);
/*     */       }
/* 469 */       catch (IOException f) {
/*     */         
/* 471 */         System.out.println("Coral failed as well, abandoning this attempt.");
/*     */ 
/*     */         
/* 474 */         throw new MultiPackException("Error opening connection to patch server.", e);
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 479 */     BufferedReader br = new BufferedReader(new InputStreamReader(is));
/*     */ 
/*     */     
/*     */     try {
/* 483 */       this.packListMap.clear();
/*     */ 
/*     */       
/* 486 */       for (String packType : packTypes)
/*     */       {
/* 488 */         this.packListMap.put(packType, new ArrayList<>());
/*     */       }
/*     */       
/* 491 */       String line = "";
/* 492 */       while ((line = br.readLine()) != null) {
/*     */ 
/*     */         
/* 495 */         line = line.trim();
/*     */ 
/*     */         
/* 498 */         if (line.length() == 0 || line.startsWith("#") || line.startsWith("//")) {
/*     */           continue;
/*     */         }
/*     */ 
/*     */ 
/*     */         
/* 504 */         if (line.indexOf('=') == -1) {
/*     */           
/* 506 */           System.out.println("Unable to parse pack directive <" + line + ">");
/*     */           
/*     */           continue;
/*     */         } 
/* 510 */         String[] tokens = line.split("=", 2);
/* 511 */         String packName = tokens[0].trim();
/* 512 */         String rawPackType = tokens[1].trim();
/*     */ 
/*     */         
/* 515 */         String packType = "unknown";
/* 516 */         for (String possiblePackType : packTypes) {
/*     */           
/* 518 */           if (rawPackType.indexOf(possiblePackType) != -1) {
/*     */             
/* 520 */             packType = possiblePackType;
/*     */             
/*     */             break;
/*     */           } 
/*     */         } 
/* 525 */         if (packType == "unknown") {
/*     */           continue;
/*     */         }
/*     */         
/* 529 */         List<MultiPack> sublist = this.packListMap.get(packType);
/* 530 */         MultiPack newPack = new MultiPack(packHost, "http://501271234.r.cdn77.net/packs/", this.baseDir, packName, this);
/* 531 */         sublist.add(newPack);
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/* 536 */       for (List<MultiPack> list : this.packListMap.values())
/*     */       {
/* 538 */         Collections.sort(list);
/*     */       
/*     */       }
/*     */     }
/* 542 */     catch (IOException e) {
/*     */       
/* 544 */       throw new MultiPackException("Error reading pack list.", e);
/*     */     } finally {
/*     */ 
/*     */       
/*     */       try {
/*     */         
/* 550 */         br.close();
/*     */       }
/* 552 */       catch (IOException e) {
/*     */         
/* 554 */         e.printStackTrace();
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
/*     */   private void selectWantedPacks() {
/* 567 */     this.wantedPacks.clear();
/*     */     
/* 569 */     for (String packType : this.wantedPackTypes)
/*     */     {
/* 571 */       this.wantedPacks.addAll(this.packListMap.get(packType));
/*     */     }
/*     */     
/* 574 */     if (this.wantedPacks.isEmpty())
/*     */     {
/* 576 */       throw new MultiPackException("No packs selected, something is wrong.");
/*     */     }
/*     */     
/* 579 */     this.listener.setPackList(this.wantedPacks);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void loadPackIndexes() {
/* 587 */     for (MultiPack pack : this.wantedPacks) {
/*     */ 
/*     */       
/*     */       try {
/* 591 */         checkInterrupts();
/* 592 */         this.isDownloading = true;
/* 593 */         pack.index();
/* 594 */         this.isDownloading = false;
/*     */       }
/* 596 */       catch (MultiPackException e) {
/*     */         
/* 598 */         this.listener.setPackFailed(pack, "Error during indexing.");
/* 599 */         throw e;
/*     */       } 
/*     */       
/* 602 */       if (pack.isComplete()) {
/*     */         
/* 604 */         if (pack.isNew()) {
/* 605 */           this.listener.setPackComplete(pack, "New pack downloaded!"); continue;
/*     */         } 
/* 607 */         this.listener.setPackComplete(pack, "No update necessary.");
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void packFileUpdate(boolean isForceCheck) {
/* 617 */     for (MultiPack pack : this.wantedPacks) {
/*     */       
/* 619 */       if (pack.isComplete() && !isForceCheck) {
/*     */         continue;
/*     */       }
/*     */       
/*     */       try {
/* 624 */         checkInterrupts();
/* 625 */         this.isDownloading = true;
/* 626 */         pack.download();
/* 627 */         this.isDownloading = false;
/*     */       }
/* 629 */       catch (MultiPackException e) {
/*     */         
/* 631 */         this.listener.setPackFailed(pack, "Error during patching.");
/* 632 */         throw e;
/*     */       } 
/*     */       
/* 635 */       this.listener.setPackComplete(pack, "Update completed!");
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean verify() {
/* 641 */     for (MultiPack pack : this.wantedPacks) {
/*     */       
/* 643 */       if (!pack.verify())
/*     */       {
/* 645 */         return false;
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 650 */     for (MultiPack pack : this.wantedPacks)
/*     */     {
/* 652 */       pack.clear();
/*     */     }
/* 654 */     this.wantedPacks.clear();
/*     */     
/* 656 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void reportPackStatus(MultiPack pack, String message, String mode) {
/* 666 */     checkInterrupts();
/* 667 */     this.listener.setPackStatus(pack, message, mode);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void reportPackProgress(MultiPack pack, String piece, long current, long total) {
/* 677 */     checkInterrupts();
/* 678 */     this.listener.setPackProgress(pack, piece, current, total);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void reportPackTransfer(MultiPack pack, long current, long total) {
/* 688 */     checkInterrupts();
/* 689 */     this.listener.setPackTransfer(pack, current, total);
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
/*     */   public void reportPackChangelog(String changelog) {
/* 701 */     this.listener.setPackChangelog(changelog);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\startup\packs\MultiPackUpdater.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */