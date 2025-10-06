/*    */ package com.wurmonline.client.options.gui;
/*    */ 
/*    */ import javax.swing.JComponent;
/*    */ 
/*    */ public final class DisplayOptionWrapper
/*    */   extends OptionWidget
/*    */ {
/*    */   private final JComponent component;
/*    */   
/*    */   public DisplayOptionWrapper(JComponent component, String description) {
/* 11 */     super(description, null);
/* 12 */     this.component = component;
/*    */   }
/*    */ 
/*    */   
/*    */   public DisplayOptionWrapper(JComponent component, String description, String aLongDescription) {
/* 17 */     super(description, null, aLongDescription);
/* 18 */     this.component = component;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public JComponent getComponent() {
/* 24 */     return this.component;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void forgetChanges() {}
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void saveChangesIndirectly() {}
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void saveChanges() {}
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean hasChanges() {
/* 49 */     return false;
/*    */   }
/*    */   
/*    */   void disableIfReadonly() {}
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\options\gui\DisplayOptionWrapper.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */