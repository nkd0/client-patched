/*     */ package com.wurmonline.client.plugins.deedexport;
/*     */ 
/*     */ import com.wurmonline.client.WurmClientBase;
/*     */ import com.wurmonline.client.game.World;
/*     */ import java.io.File;
/*     */ import java.io.FileOutputStream;
/*     */ import java.io.IOException;
/*     */ import java.io.OutputStream;
/*     */ import java.util.HashMap;
/*     */ import java.util.Map;
/*     */ import javafx.stage.FileChooser;
/*     */ import javax.swing.JFileChooser;
/*     */ import javax.swing.JFrame;
/*     */ import javax.swing.SwingUtilities;
/*     */ import javax.swing.filechooser.FileFilter;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public abstract class DeedExporter
/*     */ {
/*  26 */   private static final Map<String, DeedExporter> exporters = new HashMap<>(); private static DeedExporter selectedExporter; static {
/*  27 */     addToMap(new DeedPlannerExporter());
/*     */   }
/*     */   private final String name; private final String fileFormat;
/*     */   private static void addToMap(DeedExporter exporter) {
/*  31 */     exporters.put(exporter.getFileFormat(), exporter);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void export(World world, String villageName, int startX, int startY, int endX, int endY, int tokenX, int tokenY, int perimSize) {
/*  36 */     SwingUtilities.invokeLater(() -> javaSwingExport(world, villageName, startX, startY, endX, endY, tokenX, tokenY, perimSize));
/*     */   }
/*     */ 
/*     */   
/*     */   private static void javafxExport(World world, String villageName, int startX, int startY, int endX, int endY, int tokenX, int tokenY, int perimSize) {
/*  41 */     FileChooser fc = new FileChooser();
/*  42 */     fc.setTitle("Export deed plan");
/*  43 */     fc.getExtensionFilters().clear();
/*  44 */     for (DeedExporter exporter : exporters.values()) {
/*  45 */       fc.getExtensionFilters().add(new FileChooser.ExtensionFilter(exporter.name, new String[] { "*." + exporter.fileFormat }));
/*     */     } 
/*     */     
/*  48 */     File file = fc.showSaveDialog(null);
/*  49 */     performExport(file, world, villageName, startX, startY, endX, endY, tokenX, tokenY, perimSize);
/*     */   }
/*     */   
/*     */   private static void javaSwingExport(World world, String villageName, int startX, int startY, int endX, int endY, int tokenX, int tokenY, int perimSize) {
/*  53 */     JFrame frame = new JFrame();
/*  54 */     frame.setAlwaysOnTop(true);
/*     */     
/*  56 */     JFileChooser fc = new JFileChooser();
/*  57 */     fc.removeChoosableFileFilter(fc.getChoosableFileFilters()[0]);
/*  58 */     for (DeedExporter exporter : exporters.values()) {
/*  59 */       fc.addChoosableFileFilter(new FileFilter()
/*     */           {
/*     */             public boolean accept(File arg0)
/*     */             {
/*  63 */               DeedExporter.selectedExporter = exporter; return (
/*  64 */                 arg0.getName().endsWith("." + exporter.getFileFormat()) || arg0.isDirectory());
/*     */             }
/*     */ 
/*     */             
/*     */             public String getDescription() {
/*  69 */               return exporter.getName();
/*     */             }
/*     */           });
/*     */     } 
/*     */ 
/*     */     
/*  75 */     int option = fc.showSaveDialog(frame);
/*  76 */     if (option == 0) {
/*  77 */       File file = fc.getSelectedFile();
/*  78 */       if (!file.getName().endsWith("." + selectedExporter.getFileFormat())) {
/*  79 */         file = new File(file.getAbsolutePath() + "." + selectedExporter.getFileFormat());
/*     */       }
/*     */       
/*  82 */       performExport(file, world, villageName, startX, startY, endX, endY, tokenX, tokenY, perimSize);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void performExport(File file, World world, String villageName, int startX, int startY, int endX, int endY, int tokenX, int tokenY, int perimSize) {
/*  87 */     if (file != null) {
/*     */       
/*     */       try {
/*  90 */         file.createNewFile();
/*     */       }
/*  92 */       catch (IOException e) {
/*     */         
/*  94 */         WurmClientBase.processError(e, "Trying to create deed plan file");
/*     */       } 
/*  96 */       String fileName = file.getName();
/*  97 */       String extension = "";
/*  98 */       int i = fileName.lastIndexOf(".");
/*  99 */       if (i > 0) {
/* 100 */         extension = fileName.substring(i + 1);
/*     */       }
/* 102 */       DeedExporter exporter = exporters.get(extension);
/* 103 */       if (exporter != null) {
/* 104 */         try (FileOutputStream out = new FileOutputStream(file)) {
/* 105 */           exporter.export(out, world, villageName, startX, startY, endX, endY, tokenX, tokenY, perimSize);
/* 106 */         } catch (IOException e) {
/* 107 */           WurmClientBase.processError(e, "Trying to save deed plan");
/*     */         } 
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public DeedExporter(String name, String fileFormat) {
/* 117 */     this.name = name;
/* 118 */     this.fileFormat = fileFormat;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getName() {
/* 124 */     return this.name;
/*     */   }
/*     */   
/*     */   public String getFileFormat() {
/* 128 */     return this.fileFormat;
/*     */   }
/*     */   
/*     */   public abstract void export(OutputStream paramOutputStream, World paramWorld, String paramString, int paramInt1, int paramInt2, int paramInt3, int paramInt4, int paramInt5, int paramInt6, int paramInt7);
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\plugins\deedexport\DeedExporter.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */