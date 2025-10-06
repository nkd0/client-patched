/*    */ package com.wurmonline.client.renderer.model.collada.animation;
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class InverseKinematicsChain
/*    */ {
/*    */   private final String name;
/*    */   private final Joint[] jointArray;
/*    */   private float[] goalPositionX;
/*    */   private float[] goalPositionY;
/*    */   private float[] goalPositionZ;
/*    */   
/*    */   public InverseKinematicsChain(String name, Joint[] jointArray, float[] goalPositionX, float[] goalPositionY, float[] goalPositionZ) {
/* 14 */     this.name = name;
/* 15 */     this.jointArray = jointArray;
/*    */     
/* 17 */     this.goalPositionX = goalPositionX;
/* 18 */     this.goalPositionY = goalPositionY;
/* 19 */     this.goalPositionZ = goalPositionZ;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getName() {
/* 24 */     return this.name;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Joint[] getJointArray() {
/* 34 */     return this.jointArray;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public float[] getGoalPositionX() {
/* 44 */     return this.goalPositionX;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void setGoalPositionX(float[] aGoalPositionX) {
/* 55 */     this.goalPositionX = aGoalPositionX;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public float[] getGoalPositionY() {
/* 65 */     return this.goalPositionY;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void setGoalPositionY(float[] aGoalPositionY) {
/* 76 */     this.goalPositionY = aGoalPositionY;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public float[] getGoalPositionZ() {
/* 86 */     return this.goalPositionZ;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void setGoalPositionZ(float[] aGoalPositionZ) {
/* 97 */     this.goalPositionZ = aGoalPositionZ;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\model\collada\animation\InverseKinematicsChain.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */