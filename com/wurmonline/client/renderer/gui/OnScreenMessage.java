/*    */ package com.wurmonline.client.renderer.gui;
/*    */ 
/*    */ import com.wurmonline.client.renderer.backend.Queue;
/*    */ import com.wurmonline.client.renderer.gui.text.TextFont;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class OnScreenMessage
/*    */ {
/*    */   private static final float MAX_TIME = 3.0F;
/*    */   private String message;
/*    */   private float fadeMultiplier;
/*    */   private float time;
/*    */   private int x;
/*    */   private int y;
/*    */   private float r;
/*    */   private float g;
/*    */   private float b;
/*    */   private boolean showMessage;
/*    */   
/*    */   public OnScreenMessage(String message, int x, int y, float r, float g, float b) {
/* 25 */     this.message = message;
/* 26 */     this.x = x;
/* 27 */     this.y = y;
/*    */     
/* 29 */     this.r = r;
/* 30 */     this.g = g;
/* 31 */     this.b = b;
/*    */     
/* 33 */     this.fadeMultiplier = 1.0F;
/* 34 */     this.time = 0.0F;
/*    */     
/* 36 */     this.showMessage = true;
/*    */   }
/*    */ 
/*    */   
/*    */   public void prepareRender(float timeToAdd, int xPos, int yPos) {
/* 41 */     this.x = xPos;
/* 42 */     this.y = yPos;
/*    */     
/* 44 */     if (this.time < 3.0F) {
/*    */       
/* 46 */       this.time += timeToAdd;
/*    */ 
/*    */       
/* 49 */       if (this.time >= 2.0F)
/*    */       {
/* 51 */         this.fadeMultiplier -= timeToAdd;
/*    */       }
/*    */     }
/*    */     else {
/*    */       
/* 56 */       this.showMessage = false;
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public void render(Queue queue, TextFont headerText) {
/* 62 */     if (this.showMessage) {
/*    */ 
/*    */       
/* 65 */       headerText.moveTo(this.x + 2, this.y + 3);
/* 66 */       headerText.paint(queue, this.message, 0.0F, 0.0F, 0.0F, 0.25F * this.fadeMultiplier);
/*    */ 
/*    */       
/* 69 */       headerText.moveTo(this.x, this.y);
/* 70 */       headerText.paint(queue, this.message, this.r, this.g, this.b, 1.0F * this.fadeMultiplier);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public String getMessage() {
/* 76 */     return this.message;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean getShowMessage() {
/* 81 */     return this.showMessage;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\OnScreenMessage.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */