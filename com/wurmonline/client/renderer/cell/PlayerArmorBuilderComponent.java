/*    */ package com.wurmonline.client.renderer.cell;
/*    */ 
/*    */ import com.wurmonline.client.renderer.Color;
/*    */ import java.util.ArrayList;
/*    */ import java.util.HashMap;
/*    */ import java.util.List;
/*    */ import java.util.Map;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class PlayerArmorBuilderComponent
/*    */ {
/* 15 */   private final List<String> textureList = new ArrayList<>();
/* 16 */   private final Map<String, Color> materialMap = new HashMap<>();
/* 17 */   private final Map<String, Color> colorMap = new HashMap<>();
/* 18 */   private final Map<String, Color> secondaryColorMap = new HashMap<>();
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public List<String> getTextureList() {
/* 26 */     return this.textureList;
/*    */   }
/*    */ 
/*    */   
/*    */   public Map<String, Color> getMaterialMap() {
/* 31 */     return this.materialMap;
/*    */   }
/*    */ 
/*    */   
/*    */   public Map<String, Color> getColorMap() {
/* 36 */     return this.colorMap;
/*    */   }
/*    */ 
/*    */   
/*    */   public Map<String, Color> getSecondaryColorMap() {
/* 41 */     return this.secondaryColorMap;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\cell\PlayerArmorBuilderComponent.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */