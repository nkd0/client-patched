/*    */ package com.wurmonline.client.renderer;
/*    */ 
/*    */ import com.wurmonline.client.GameCrashedException;
/*    */ import com.wurmonline.client.options.Options;
/*    */ import com.wurmonline.client.renderer.gui.HeadsUpDisplay;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class PickData
/*    */ {
/* 21 */   private final List<String> text = new ArrayList<>();
/* 22 */   private final List<String> devText = new ArrayList<>();
/*    */   
/*    */   private final HeadsUpDisplay hud;
/*    */ 
/*    */   
/*    */   public PickData(HeadsUpDisplay hud) {
/* 28 */     this.hud = hud;
/*    */   }
/*    */ 
/*    */   
/*    */   public void reset() {
/* 33 */     this.text.clear();
/* 34 */     this.devText.clear();
/*    */   }
/*    */ 
/*    */   
/*    */   public void addText(String line) {
/* 39 */     if (line == null) {
/*    */       
/* 41 */       GameCrashedException.warn("Null line in pick");
/*    */       
/*    */       return;
/*    */     } 
/* 45 */     String[] parts = line.split("\\n");
/* 46 */     for (String part : parts) {
/* 47 */       this.text.add(part);
/*    */     }
/*    */   }
/*    */   
/*    */   public List<String> getText() {
/* 52 */     return this.text;
/*    */   }
/*    */ 
/*    */   
/*    */   public void addDevText(String line) {
/* 57 */     addDevText(line, false);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void addDevText(String line, boolean isDev) {
/* 63 */     if (line == null)
/*    */     {
/* 65 */       GameCrashedException.warn("Null line in pick");
/*    */     }
/*    */     
/* 68 */     if (Options.USE_DEV_DEBUG || (isDev && !this.hud.isStreamerMode()))
/*    */     {
/* 70 */       this.devText.add(line);
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   public List<String> getDevText() {
/* 76 */     return this.devText;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\PickData.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */