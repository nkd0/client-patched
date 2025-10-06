/*    */ package com.wurmonline.client.options;
/*    */ 
/*    */ import java.util.Set;
/*    */ 
/*    */ public final class GLOption
/*    */   extends MultiOption {
/*  7 */   private static final String[] states = new String[] { "Disabled", "Extension", "Core" };
/*  8 */   private static final String[] statesNoDisabled = new String[] { "Extension", "Core" };
/*    */   
/*    */   private boolean canDisable = true;
/*    */ 
/*    */   
/*    */   GLOption(String aKey, Set<Option> aSet, boolean canDisable) {
/* 14 */     super(aKey, aSet, 2, canDisable ? states : statesNoDisabled);
/* 15 */     this.canDisable = canDisable;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean inCore() {
/* 20 */     return this.canDisable ? ((value() == 2)) : ((value() == 1));
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean inExtension() {
/* 25 */     return this.canDisable ? ((value() == 1)) : ((value() == 0));
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean disabled() {
/* 30 */     return (this.canDisable && value() == 0);
/*    */   }
/*    */ 
/*    */   
/*    */   public void setInCore() {
/* 35 */     set(this.canDisable ? 2 : 1);
/*    */   }
/*    */ 
/*    */   
/*    */   public void setInExtension() {
/* 40 */     set(this.canDisable ? 1 : 0);
/*    */   }
/*    */ 
/*    */   
/*    */   public void setDisabled() {
/* 45 */     set(0);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\options\GLOption.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */