/*    */ package com.wurmonline.client.renderer.model.collada.importer;
/*    */ 
/*    */ import com.wurmonline.client.renderer.model.collada.math.Quaternion;
/*    */ import com.wurmonline.math.Vector3f;
/*    */ 
/*    */ 
/*    */ public class ColladaOffset
/*    */ {
/*    */   private final Vector3f positionOffset;
/*    */   private final float angleOffset;
/*    */   private final Vector3f axisOffset;
/*    */   private final float maleScale;
/*    */   private final float femaleScale;
/*    */   
/*    */   public ColladaOffset(float positionX, float positionY, float positionZ, Quaternion rotationQuat, float maleScale, float femaleScale) {
/* 16 */     this.positionOffset = new Vector3f(positionX, positionY, positionZ);
/* 17 */     this.axisOffset = new Vector3f();
/* 18 */     this.angleOffset = (float)Math.toDegrees(rotationQuat.toAngleAxis(this.axisOffset));
/* 19 */     this.maleScale = maleScale;
/* 20 */     this.femaleScale = femaleScale;
/*    */   }
/*    */ 
/*    */   
/*    */   public Vector3f getPositionOffset() {
/* 25 */     return this.positionOffset;
/*    */   }
/*    */ 
/*    */   
/*    */   public float getAngleOffset() {
/* 30 */     return this.angleOffset;
/*    */   }
/*    */ 
/*    */   
/*    */   public Vector3f getAxisOffset() {
/* 35 */     return this.axisOffset;
/*    */   }
/*    */ 
/*    */   
/*    */   public float getScale(boolean isMale) {
/* 40 */     if (isMale)
/*    */     {
/* 42 */       return this.maleScale;
/*    */     }
/*    */     
/* 45 */     return this.femaleScale;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\model\collada\importer\ColladaOffset.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */