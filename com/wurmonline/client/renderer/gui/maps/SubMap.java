/*    */ package com.wurmonline.client.renderer.gui.maps;
/*    */ 
/*    */ import com.wurmonline.client.renderer.backend.Queue;
/*    */ import com.wurmonline.client.renderer.gui.Renderer;
/*    */ import com.wurmonline.client.resources.textures.ResourceTexture;
/*    */ import com.wurmonline.client.resources.textures.ResourceTextureLoader;
/*    */ import com.wurmonline.client.resources.textures.Texture;
/*    */ 
/*    */ public class SubMap
/*    */ {
/*    */   private String textureName;
/*    */   private ResourceTexture map;
/*    */   private int x;
/*    */   private int y;
/*    */   private int width;
/*    */   private int height;
/* 17 */   private final int leftBorder = 3;
/* 18 */   private final int topBorder = 21;
/*    */   
/*    */   private final float zoomScale;
/*    */ 
/*    */   
/*    */   public SubMap(String textureName, int width, int height, float zoomScale) {
/* 24 */     this.textureName = textureName;
/* 25 */     this.width = width;
/* 26 */     this.height = height;
/* 27 */     this.zoomScale = zoomScale;
/*    */   }
/*    */ 
/*    */   
/*    */   protected void loadTexture() {
/* 32 */     this.map = ResourceTextureLoader.getNearestTextureNonScaling(this.textureName);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isTextureLoaded() {
/* 37 */     if (this.map != null)
/*    */     {
/* 39 */       return true;
/*    */     }
/*    */     
/* 42 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   protected void gameTick(int windowX, int windowY) {
/* 47 */     this.x = windowX + 3;
/* 48 */     this.y = windowY + 21;
/*    */   }
/*    */ 
/*    */   
/*    */   protected void render(Queue queue, float textureX, float textureY, float textureScale) {
/* 53 */     float resultX = textureX / this.width;
/* 54 */     float resultY = textureY / this.height;
/*    */     
/* 56 */     if (this.map != null) {
/* 57 */       Renderer.texturedQuadAlphaBlend(queue, (Texture)this.map, 1.0F, 1.0F, 1.0F, 1.0F, this.x, this.y, 920.0F, 620.0F, resultX, resultY, textureScale, textureScale);
/*    */     }
/*    */   }
/*    */   
/*    */   public float getZoomScale() {
/* 62 */     return this.zoomScale;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getMapWidth() {
/* 67 */     return this.width;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getMapHeight() {
/* 72 */     return this.height;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\maps\SubMap.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */