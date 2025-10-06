/*     */ package de.vxart.wurm;
/*     */ 
/*     */ import de.vxart.zipupdate.ProgressListener;
/*     */ import de.vxart.zipupdate.UpdateEngine;
/*     */ import de.vxart.zipupdate.UpdateLocation;
/*     */ import de.vxart.zipupdate.ui.MultiProgressDialog;
/*     */ import java.io.File;
/*     */ import java.io.FilenameFilter;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.net.URL;
/*     */ import java.util.Properties;
/*     */ import java.util.logging.Level;
/*     */ import java.util.logging.Logger;
/*     */ import java.util.zip.ZipFile;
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
/*     */ public class PackUpdateEngine
/*     */ {
/*  31 */   private static Logger logger = Logger.getLogger(PackUpdateEngine.class.getName());
/*     */ 
/*     */   
/*     */   public static final String PACK_DESCRIPTOR = "pack.txt";
/*     */ 
/*     */   
/*     */   public static void main(String[] args) {
/*  38 */     if (args.length < 1) {
/*     */       
/*  40 */       System.err.println("Usage: java de.vxart.wurm.PackUpdateEngine <pack file | directory>");
/*  41 */       System.exit(1);
/*     */     } 
/*     */     
/*  44 */     File input = new File(args[0]);
/*     */     
/*  46 */     File[] files = (File[])null;
/*     */     
/*  48 */     if (input.isFile()) {
/*     */       
/*  50 */       logger.log(Level.INFO, "Generating index for " + input);
/*  51 */       files = new File[1];
/*  52 */       files[0] = input;
/*     */     }
/*  54 */     else if (input.isDirectory()) {
/*     */       
/*  56 */       files = input.listFiles(new FilenameFilter()
/*     */           {
/*     */             public boolean accept(File dir, String name)
/*     */             {
/*  60 */               name = name.toLowerCase();
/*  61 */               return !(!name.endsWith(".zip") && !name.endsWith(".jar"));
/*     */             }
/*     */           });
/*     */     }
/*     */     else {
/*     */       
/*  67 */       logger.log(Level.WARNING, "Neither directory nor ZIP/JAR file: " + input);
/*  68 */       System.exit(2);
/*     */     } 
/*     */ 
/*     */     
/*     */     try {
/*  73 */       update(files);
/*     */     }
/*  75 */     catch (Exception ex) {
/*     */       
/*  77 */       logger.log(Level.SEVERE, "Failed to update packs", ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void update(File[] files) throws IOException, IllegalArgumentException {
/*  84 */     ZipFile[] archives = new ZipFile[files.length];
/*  85 */     UpdateLocation[] locations = new UpdateLocation[files.length];
/*  86 */     String[] messages = new String[files.length];
/*     */     
/*  88 */     for (int i = 0; i < files.length; i++) {
/*     */       
/*  90 */       archives[i] = new ZipFile(files[i]);
/*  91 */       Properties pack = getPackDescriptor(archives[i]);
/*     */       
/*  93 */       String urlString = pack.getProperty("url").replaceAll("www.wurmonline.com", "wurm.vxart.de");
/*  94 */       locations[i] = new UpdateLocation(new URL(urlString));
/*  95 */       messages[i] = pack.getProperty("description");
/*     */     } 
/*     */     
/*  98 */     UpdateEngine engine = new UpdateEngine();
/*  99 */     engine.addProgressListener((ProgressListener)new MultiProgressDialog());
/* 100 */     engine.update(archives, locations, messages);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static Properties getPackDescriptor(ZipFile archive) throws IOException {
/* 106 */     InputStream stream = archive.getInputStream(
/* 107 */         archive.getEntry("pack.txt"));
/*     */     
/* 109 */     Properties packDescriptor = new Properties();
/* 110 */     packDescriptor.load(stream);
/*     */     
/* 112 */     return packDescriptor;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\de\vxart\wurm\PackUpdateEngine.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */