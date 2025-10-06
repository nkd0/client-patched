/*    */ package com.wurmonline.client.renderer.gui;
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
/*    */ 
/*    */ public abstract class AbstractTab
/*    */   implements ButtonListener
/*    */ {
/*    */   protected ChatManager owner;
/*    */   protected TabButton tabButton;
/*    */   protected WurmBorderPanel panel;
/*    */   protected boolean closeable;
/*    */   protected boolean closed;
/*    */   protected boolean floatable;
/*    */   protected boolean floating;
/*    */   protected boolean hidden;
/*    */   protected String name;
/*    */   
/*    */   public abstract void select();
/*    */   
/*    */   public abstract void unselect();
/*    */   
/*    */   public abstract void open();
/*    */   
/*    */   public abstract void close();
/*    */   
/*    */   public abstract void gameTick();
/*    */   
/*    */   public abstract void clearTab();
/*    */   
/*    */   public void changeOwner(ChatManager cm, boolean closable) {}
/*    */   
/*    */   public boolean isFloatable() {
/* 42 */     return this.floatable;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isFloating() {
/* 47 */     return this.floating;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void toggleFloat() {}
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean isCloseable() {
/* 57 */     return this.closeable;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void setIsMuteable(boolean isMuteable) {}
/*    */ 
/*    */ 
/*    */   
/*    */   public void setHeading(String text) {
/* 67 */     this.panel.setComponent(new WurmLabel(text), 0);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void buttonPressed(WButton button) {
/* 73 */     select();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void buttonClicked(WButton button) {}
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void copyTicket() {}
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean isOpened() {
/* 89 */     return !this.closed;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isHidden() {
/* 94 */     return this.hidden;
/*    */   }
/*    */ 
/*    */   
/*    */   public void setHidden(boolean hidden) {
/* 99 */     this.hidden = hidden;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\AbstractTab.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */