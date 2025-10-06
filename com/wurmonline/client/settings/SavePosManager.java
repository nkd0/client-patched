/*     */ package com.wurmonline.client.settings;
/*     */ 
/*     */ import com.wurmonline.client.WurmClientBase;
/*     */ import com.wurmonline.client.renderer.gui.WindowSerializer;
/*     */ import com.wurmonline.client.util.Computer;
/*     */ import java.io.File;
/*     */ import java.util.HashMap;
/*     */ import java.util.Map;
/*     */ import java.util.Properties;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class SavePosManager
/*     */ {
/*  18 */   private final Properties rawPositions = new Properties();
/*  19 */   private final Map<WindowSerializer, String> customers = new HashMap<>();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private int width;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private int height;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void resize(int newWidth, int newHeight) {
/*  38 */     if (this.width > 0 && this.height > 0)
/*     */     {
/*  40 */       savePositions();
/*     */     }
/*     */     
/*  43 */     this.width = newWidth;
/*  44 */     this.height = newHeight;
/*  45 */     loadPositions();
/*     */     
/*  47 */     for (Map.Entry<WindowSerializer, String> entry : this.customers.entrySet())
/*     */     {
/*  49 */       refreshComponent(entry.getKey(), entry.getValue());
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
/*     */   public void registerAndRefresh(WindowSerializer comp, String key) {
/*  61 */     register(comp, key);
/*  62 */     refreshComponent(comp, key);
/*     */   }
/*     */ 
/*     */   
/*     */   public void register(WindowSerializer comp, String key) {
/*  67 */     this.customers.put(comp, key);
/*     */   }
/*     */ 
/*     */   
/*     */   public void refreshComponent(WindowSerializer comp, String key) {
/*  72 */     String rawPos = this.rawPositions.getProperty(key, null);
/*  73 */     if (rawPos == null) {
/*     */       
/*  75 */       System.out.println("No position data stored for " + key);
/*     */     }
/*     */     else {
/*     */       
/*  79 */       WindowPosition pos = WindowPosition.parseFromString(rawPos);
/*  80 */       if (pos == null) {
/*     */         
/*  82 */         System.out.println("Invalid position data stored for " + key);
/*     */       }
/*     */       else {
/*     */         
/*  86 */         comp.restorePositionHints(pos);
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
/*     */   public boolean hasComponentRawPositions(String key) {
/*  99 */     if (this.rawPositions.getProperty(key, null) == null)
/*     */     {
/* 101 */       return false;
/*     */     }
/*     */     
/* 104 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void loadPositions() {
/* 112 */     File f_positions = WurmClientBase.getProfileManager().getWindowPositionsFile(this.width, this.height);
/*     */     
/* 114 */     if (f_positions.exists()) {
/*     */ 
/*     */       
/* 117 */       System.out.println("Loading window positions from " + Computer.filterUsername(f_positions.toString()));
/* 118 */       Computer.loadPropertiesGeneric(f_positions, this.rawPositions);
/*     */     
/*     */     }
/*     */     else {
/*     */       
/* 123 */       System.out.println("No positions file for " + this.width + "x" + this.height);
/* 124 */       this.rawPositions.clear();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void savePositions() {
/* 135 */     File f_positions = WurmClientBase.getProfileManager().getWindowPositionsFile(this.width, this.height);
/*     */ 
/*     */     
/* 138 */     for (WindowSerializer comp : this.customers.keySet()) {
/*     */       
/* 140 */       String key = this.customers.get(comp);
/* 141 */       WindowPosition pos = comp.createPositionHints();
/* 142 */       this.rawPositions.setProperty(key, pos.toString());
/*     */     } 
/*     */ 
/*     */     
/* 146 */     System.out.println("Saving window positions to " + Computer.filterUsername(f_positions.toString()));
/* 147 */     Computer.savePropertiesGeneric(f_positions, this.rawPositions, "Wurm Unlimited window positions");
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\settings\SavePosManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */