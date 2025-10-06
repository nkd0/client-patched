/*     */ package com.wurmonline.client.renderer.gui.maps.valrei;
/*     */ 
/*     */ import com.wurmonline.client.renderer.PickData;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.gui.TextureButton;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ValreiMapHexTiles
/*     */ {
/*     */   private final ValreiMapHexType type;
/*     */   private final TextureButton pickingArea;
/*     */   private final List<ValreiEntity> entityList;
/*     */   
/*     */   public ValreiMapHexTiles(ValreiMapHexType type) {
/*  20 */     this.type = type;
/*     */     
/*  22 */     this.pickingArea = new TextureButton("hex", 54, 54, this.type.getxPos(), this.type.getyPos(), this.type.getName(), 3, 21);
/*  23 */     this.entityList = new ArrayList<>();
/*     */   }
/*     */ 
/*     */   
/*     */   public void loadTexture() {
/*  28 */     this.pickingArea.loadTexture();
/*     */   }
/*     */ 
/*     */   
/*     */   public void addEntity(ValreiEntity newEntity) {
/*  33 */     newEntity.loadTexture();
/*     */     
/*  35 */     this.entityList.add(newEntity);
/*     */   }
/*     */ 
/*     */   
/*     */   public void render(Queue queue, int windowX, int windowY) {
/*  40 */     this.pickingArea.gameTick(windowX, windowY);
/*     */     
/*  42 */     if (this.pickingArea.getIsToggled()) {
/*  43 */       this.pickingArea.render(queue, false);
/*     */     }
/*  45 */     for (int i = 0; i < this.entityList.size(); i++)
/*     */     {
/*  47 */       ((ValreiEntity)this.entityList.get(i)).render(queue, windowX + this.type.getxPos(), windowY + this.type.getyPos(), this.entityList.size(), i);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean pick(PickData pickData, int xMouse, int yMouse) {
/*  53 */     boolean didPick = false;
/*     */     
/*  55 */     if (this.pickingArea.checkIfHovered(xMouse, yMouse)) {
/*     */       
/*  57 */       pickData.reset();
/*     */       
/*  59 */       this.pickingArea.setIsToggled(true);
/*  60 */       pickData.addText(this.pickingArea.getPickDataText());
/*     */       
/*  62 */       for (int i = 0; i < this.entityList.size(); i++) {
/*     */         
/*  64 */         if (((ValreiEntity)this.entityList.get(i)).checkIfHovered(xMouse, yMouse)) {
/*     */           
/*  66 */           pickData.reset();
/*  67 */           ((ValreiEntity)this.entityList.get(i)).addPickingText(pickData);
/*     */         } 
/*     */       } 
/*     */       
/*  71 */       didPick = true;
/*     */     } 
/*     */     
/*  74 */     return didPick;
/*     */   }
/*     */ 
/*     */   
/*     */   public void resetPickingArea() {
/*  79 */     this.pickingArea.setIsToggled(false);
/*     */   }
/*     */ 
/*     */   
/*     */   public void remove(String entityName) {
/*  84 */     for (Iterator<ValreiEntity> iterator = this.entityList.iterator(); iterator.hasNext(); ) {
/*     */       
/*  86 */       ValreiEntity entity = iterator.next();
/*     */       
/*  88 */       if (entity.getName() == entityName) {
/*     */         
/*  90 */         iterator.remove();
/*     */         break;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public ValreiMapHexType getHexType() {
/*  98 */     return this.type;
/*     */   }
/*     */ 
/*     */   
/*     */   public void clearEntityList() {
/* 103 */     this.entityList.clear();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\maps\valrei\ValreiMapHexTiles.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */