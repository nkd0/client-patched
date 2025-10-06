/*    */ package com.wurmonline.client.renderer.gui.maps.valrei;
/*    */ 
/*    */ import com.wurmonline.client.renderer.PickData;
/*    */ import com.wurmonline.client.renderer.backend.Queue;
/*    */ import com.wurmonline.client.renderer.gui.TextureButton;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ValreiEntity
/*    */ {
/*    */   private String name;
/*    */   private ValreiMapHexType mapHex;
/*    */   private TextureButton icon;
/*    */   
/*    */   public ValreiEntity(String name, int texturePosX, int texturePosY, ValreiMapHexType mapHex, String locationDescription) {
/* 16 */     setName(name);
/* 17 */     setMapHex(mapHex);
/*    */     
/* 19 */     this.icon = new TextureButton("img.valrei.entity", 32, 32, 0, 0, name, 3, 21, texturePosX, texturePosY, 256, 256, false);
/*    */   }
/*    */ 
/*    */   
/*    */   public void loadTexture() {
/* 24 */     this.icon.loadTexture();
/*    */   }
/*    */ 
/*    */   
/*    */   public void render(Queue queue, int windowX, int windowY, int totalListSize, int numberInList) {
/* 29 */     if (totalListSize == 1) {
/*    */       
/* 31 */       this.icon.gameTick(windowX + 10, windowY + 10);
/*    */     }
/* 33 */     else if (numberInList == 0) {
/*    */       
/* 35 */       this.icon.gameTick(windowX, windowY);
/*    */     }
/* 37 */     else if (numberInList == 1) {
/*    */       
/* 39 */       this.icon.gameTick(windowX + 22, windowY);
/*    */     }
/* 41 */     else if (numberInList == 2) {
/*    */       
/* 43 */       this.icon.gameTick(windowX, windowY + 22);
/*    */     }
/* 45 */     else if (numberInList == 3) {
/*    */       
/* 47 */       this.icon.gameTick(windowX + 22, windowY + 22);
/*    */     }
/*    */     else {
/*    */       
/* 51 */       this.icon.gameTick(windowX + 10, windowY + 10);
/*    */     } 
/*    */     
/* 54 */     this.icon.render(queue, false);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean checkIfHovered(int xMouse, int yMouse) {
/* 59 */     return this.icon.checkIfHovered(xMouse, yMouse);
/*    */   }
/*    */ 
/*    */   
/*    */   public void addPickingText(PickData pickData) {
/* 64 */     pickData.addText(this.icon.getPickDataText());
/* 65 */     pickData.addText("Location: " + this.mapHex.getName());
/*    */   }
/*    */ 
/*    */   
/*    */   public String getName() {
/* 70 */     return this.name;
/*    */   }
/*    */ 
/*    */   
/*    */   public void setName(String name) {
/* 75 */     this.name = name;
/*    */   }
/*    */ 
/*    */   
/*    */   public ValreiMapHexType getMapHex() {
/* 80 */     return this.mapHex;
/*    */   }
/*    */ 
/*    */   
/*    */   public void setMapHex(ValreiMapHexType mapHex) {
/* 85 */     this.mapHex = mapHex;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\maps\valrei\ValreiEntity.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */