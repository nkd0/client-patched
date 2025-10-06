/*    */ package com.wurmonline.client.renderer.light;
/*    */ 
/*    */ import org.lwjgl.util.vector.Vector4f;
/*    */ 
/*    */ 
/*    */ public class LightReference
/*    */   implements Comparable
/*    */ {
/*    */   public final LightSource source;
/*    */   public final Vector4f cachedPosition;
/*    */   public float currentDistance;
/*    */   public boolean dirty;
/*    */   
/*    */   public LightReference(LightSource source) {
/* 15 */     this.source = source;
/* 16 */     this.cachedPosition = new Vector4f(0.0F, 0.0F, 0.0F, 1.0F);
/* 17 */     this.currentDistance = 0.0F;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public int compareTo(Object arg0) {
/* 23 */     LightReference ref = (LightReference)arg0;
/* 24 */     if (ref == null)
/* 25 */       return 0; 
/* 26 */     if (ref.currentDistance > this.currentDistance)
/* 27 */       return -1; 
/* 28 */     if (ref.currentDistance < this.currentDistance)
/* 29 */       return 1; 
/* 30 */     return 0;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\light\LightReference.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */