/*    */ package com.wurmonline.client.renderer.gui;
/*    */ 
/*    */ import com.wurmonline.client.renderer.PickData;
/*    */ import com.wurmonline.client.renderer.backend.Queue;
/*    */ import com.wurmonline.shared.constants.PlayerAction;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ public abstract class SelectBarRenderer
/*    */ {
/*    */   protected SelectBar selectBar;
/*    */   
/*    */   public SelectBarRenderer(SelectBar selectBar) {
/* 14 */     this.selectBar = selectBar;
/*    */   }
/*    */   
/*    */   protected abstract void init();
/*    */   
/*    */   protected abstract void renderComponent(Queue paramQueue, float paramFloat);
/*    */   
/*    */   protected abstract void updatePosition();
/*    */   
/*    */   protected abstract boolean leftPressed(int paramInt1, int paramInt2, int paramInt3);
/*    */   
/*    */   protected abstract void leftReleased(int paramInt1, int paramInt2);
/*    */   
/*    */   protected abstract void rightPressed(int paramInt1, int paramInt2, int paramInt3);
/*    */   
/*    */   public abstract void gameTick();
/*    */   
/*    */   protected abstract void pick(PickData paramPickData, int paramInt1, int paramInt2);
/*    */   
/*    */   public abstract void addActions(List<PlayerAction> paramList);
/*    */   
/*    */   public abstract void clearActions();
/*    */   
/*    */   public abstract void pressButton(int paramInt);
/*    */   
/*    */   public abstract void updateButtons();
/*    */   
/*    */   public abstract void setProgress(float paramFloat, String paramString, boolean paramBoolean);
/*    */   
/*    */   public abstract boolean getButtonsEnabled();
/*    */   
/*    */   public abstract void toggleButtonBar();
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\SelectBarRenderer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */