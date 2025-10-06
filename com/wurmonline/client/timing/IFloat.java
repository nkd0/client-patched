/*    */ package com.wurmonline.client.timing;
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
/*    */ 
/*    */ 
/*    */ public class IFloat
/*    */ {
/*    */   float value;
/*    */   float span;
/*    */   private boolean first = true;
/*    */   
/*    */   public IFloat() {}
/*    */   
/*    */   public IFloat(float newValue) {
/* 25 */     this();
/* 26 */     setValue(newValue);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void setValue(float newValue) {
/* 34 */     if (this.first) {
/*    */       
/* 36 */       this.first = false;
/* 37 */       setValue(newValue);
/*    */     } 
/*    */     
/* 40 */     float previous = this.value;
/* 41 */     this.value = newValue;
/* 42 */     this.span = this.value - previous;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void reallySetValue(float newValue) {
/* 48 */     if (this.first)
/*    */     {
/* 50 */       this.first = false;
/*    */     }
/*    */     
/* 53 */     this.value = newValue;
/* 54 */     this.span = 0.0F;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public final float getValue(float interpolation) {
/* 65 */     return this.value - this.span * (1.0F - interpolation);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public final float getDelta() {
/* 71 */     return this.span;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public final float getValue() {
/* 77 */     return this.value;
/*    */   }
/*    */ 
/*    */   
/*    */   public final void add(float add) {
/* 82 */     setValue(this.value + add);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public final String toString() {
/* 91 */     return String.valueOf(this.value);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\timing\IFloat.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */