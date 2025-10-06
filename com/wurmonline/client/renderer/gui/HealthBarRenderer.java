/*    */ package com.wurmonline.client.renderer.gui;
/*    */ 
/*    */ import com.wurmonline.client.renderer.backend.Queue;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public abstract class HealthBarRenderer
/*    */ {
/*    */   protected HealthBar healthBar;
/*    */   
/*    */   public HealthBarRenderer(HealthBar healthBar) {
/* 18 */     this.healthBar = healthBar;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected abstract void init();
/*    */ 
/*    */   
/*    */   public HealthBar getHealthBar() {
/* 27 */     return this.healthBar;
/*    */   }
/*    */   
/*    */   protected abstract void renderComponent(Queue paramQueue, float paramFloat);
/*    */   
/*    */   protected abstract void updatePosition();
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\HealthBarRenderer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */