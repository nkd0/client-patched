/*    */ package com.wurmonline.client.timing;
/*    */ 
/*    */ public final class IRotFloat
/*    */   extends IFloat
/*    */ {
/*    */   public IRotFloat(float val) {
/*  7 */     super(val);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void setValue(float newValue) {
/* 13 */     newValue %= 360.0F;
/* 14 */     if (newValue < 0.0F) {
/* 15 */       newValue += 360.0F;
/*    */     }
/* 17 */     float diff = newValue - getValue();
/* 18 */     if (diff > 180.0F)
/* 19 */       this.value += 360.0F; 
/* 20 */     if (diff < -180.0F) {
/* 21 */       this.value -= 360.0F;
/*    */     }
/* 23 */     super.setValue(newValue);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public final void reallySetValue(float newValue) {
/* 30 */     newValue %= 360.0F;
/* 31 */     if (newValue < 0.0F) {
/* 32 */       newValue += 360.0F;
/*    */     }
/* 34 */     super.reallySetValue(newValue);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\timing\IRotFloat.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */