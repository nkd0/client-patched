/*    */ package com.bulletphysics.collision.shapes;
/*    */ 
/*    */ import com.bulletphysics.collision.broadphase.BroadphaseNativeType;
/*    */ import com.bulletphysics.linearmath.Transform;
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
/*    */ 
/*    */ public class CompoundShapeChild
/*    */ {
/* 36 */   public final Transform transform = new Transform();
/*    */   
/*    */   public CollisionShape childShape;
/*    */   public BroadphaseNativeType childShapeType;
/*    */   public float childMargin;
/*    */   
/*    */   public boolean equals(Object obj) {
/* 43 */     if (obj == null || !(obj instanceof CompoundShapeChild)) return false; 
/* 44 */     CompoundShapeChild child = (CompoundShapeChild)obj;
/* 45 */     return (this.transform.equals(child.transform) && this.childShape == child.childShape && this.childShapeType == child.childShapeType && this.childMargin == child.childMargin);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public int hashCode() {
/* 53 */     int hash = 7;
/* 54 */     hash = 19 * hash + this.transform.hashCode();
/* 55 */     hash = 19 * hash + this.childShape.hashCode();
/* 56 */     hash = 19 * hash + this.childShapeType.hashCode();
/* 57 */     hash = 19 * hash + Float.floatToIntBits(this.childMargin);
/* 58 */     return hash;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\bulletphysics\collision\shapes\CompoundShapeChild.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */