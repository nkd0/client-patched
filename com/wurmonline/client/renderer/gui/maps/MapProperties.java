/*    */ package com.wurmonline.client.renderer.gui.maps;
/*    */ 
/*    */ import com.wurmonline.client.renderer.gui.TextureButton;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class MapProperties
/*    */ {
/*    */   private final int id;
/*    */   private final String name;
/*    */   private final boolean hasSubmap;
/*    */   private final TextureButton textureButton;
/*    */   private final TextureButton glowButton;
/*    */   private final List<MapAnnotation> starterTownList;
/*    */   
/*    */   public MapProperties(int id, String name, boolean hasSubmap, TextureButton textureButton, TextureButton glowButton, List<MapAnnotation> starterTownList) {
/* 18 */     this.id = id;
/* 19 */     this.name = name;
/* 20 */     this.hasSubmap = hasSubmap;
/* 21 */     this.textureButton = textureButton;
/* 22 */     this.glowButton = glowButton;
/* 23 */     this.starterTownList = starterTownList;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public int getId() {
/* 31 */     return this.id;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public String getName() {
/* 39 */     return this.name;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean hasSubmap() {
/* 47 */     return this.hasSubmap;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public TextureButton getTextureButton() {
/* 55 */     return this.textureButton;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public TextureButton getGlowButton() {
/* 63 */     return this.glowButton;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public List<MapAnnotation> getStarterTownList() {
/* 72 */     return this.starterTownList;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\maps\MapProperties.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */