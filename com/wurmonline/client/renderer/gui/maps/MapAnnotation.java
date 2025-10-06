/*    */ package com.wurmonline.client.renderer.gui.maps;
/*    */ 
/*    */ import com.wurmonline.client.renderer.PickData;
/*    */ import com.wurmonline.client.renderer.backend.Queue;
/*    */ import com.wurmonline.client.renderer.gui.TextureButton;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class MapAnnotation
/*    */ {
/*    */   private final long id;
/*    */   private final String name;
/*    */   private final TextureButton textureButton;
/*    */   
/*    */   public MapAnnotation(long id, String textureName, String name, int x, int y) {
/* 16 */     this.id = id;
/* 17 */     this.name = name;
/*    */     
/* 19 */     this.textureButton = new TextureButton(textureName, 16, 16, x, y, name, 3, 21);
/* 20 */     this.textureButton.loadTexture();
/*    */   }
/*    */ 
/*    */   
/*    */   protected void gameTick(int windowX, int windowY, int offsetX, int offsetY, float scale) {
/* 25 */     int buttonX = windowX + 3;
/* 26 */     int buttonY = windowY + 21;
/*    */     
/* 28 */     buttonX = (int)(buttonX + this.textureButton.getLocalPositionX() / scale);
/* 29 */     buttonY = (int)(buttonY + this.textureButton.getLocalPositionY() / scale);
/* 30 */     buttonX = (int)(buttonX - offsetX / 0.5F);
/* 31 */     buttonY = (int)(buttonY - offsetY / 0.5F);
/* 32 */     buttonX -= 8;
/* 33 */     buttonY -= 8;
/*    */     
/* 35 */     this.textureButton.setRealPosition(buttonX, buttonY);
/*    */   }
/*    */ 
/*    */   
/*    */   public void pick(PickData pickData) {
/* 40 */     pickData.reset();
/*    */     
/* 42 */     pickData.addText(this.name);
/*    */   }
/*    */ 
/*    */   
/*    */   public void render(Queue queue) {
/* 47 */     this.textureButton.render(queue, false);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isHoveringAnnotation(int xMouse, int yMouse) {
/* 52 */     return this.textureButton.checkIfHovered(xMouse, yMouse);
/*    */   }
/*    */ 
/*    */   
/*    */   public long getId() {
/* 57 */     return this.id;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\maps\MapAnnotation.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */