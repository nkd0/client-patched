/*     */ package com.wurmonline.client.renderer.model.collada.animation;
/*     */ 
/*     */ import com.wurmonline.client.renderer.model.collada.math.Matrix4f;
/*     */ import java.util.Arrays;
/*     */ import java.util.logging.Level;
/*     */ import java.util.logging.Logger;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class KeyFrame
/*     */ {
/*  16 */   private static final Logger logger = Logger.getLogger(KeyFrame.class.getName());
/*     */   private float time;
/*  18 */   private Matrix4f[] transformations = null;
/*  19 */   private String[] jointIds = null;
/*  20 */   private Joint[] joints = null;
/*  21 */   private int jointsNum = 0;
/*     */   
/*     */   private int id;
/*     */   
/*     */   public KeyFrame(int id, float keyFrameTime, Matrix4f[] keyFrameTransforms, String[] jointsAffectedIds) {
/*  26 */     this.id = id;
/*  27 */     this.time = keyFrameTime;
/*  28 */     this.transformations = keyFrameTransforms;
/*  29 */     this.jointIds = jointsAffectedIds;
/*  30 */     this.jointsNum = this.jointIds.length;
/*     */   }
/*     */ 
/*     */   
/*     */   public final float getTime() {
/*  35 */     return this.time;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void setTime(float time) {
/*  41 */     this.time = time;
/*     */   }
/*     */ 
/*     */   
/*     */   protected final int getId() {
/*  46 */     return this.id;
/*     */   }
/*     */ 
/*     */   
/*     */   protected final Matrix4f[] getTransformations() {
/*  51 */     return this.transformations;
/*     */   }
/*     */ 
/*     */   
/*     */   protected final Matrix4f getTransformation(int jointNumber) {
/*  56 */     return this.transformations[jointNumber];
/*     */   }
/*     */ 
/*     */   
/*     */   protected final String[] getJointIds() {
/*  61 */     return this.jointIds;
/*     */   }
/*     */ 
/*     */   
/*     */   protected final int getJointNum() {
/*  66 */     return this.jointsNum;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void addJointData(Matrix4f newTransform, Joint jointAffected) {
/*  87 */     logger.log(Level.INFO, "Adding joint data for keyframe at " + this.time + ":" + jointAffected);
/*  88 */     boolean found = false;
/*  89 */     for (int x = 0; x < this.joints.length; x++) {
/*     */       
/*  91 */       if (this.joints[x] == jointAffected) {
/*     */         
/*  93 */         found = true;
/*  94 */         if (this.transformations[x] == null) {
/*     */           
/*  96 */           logger.log(Level.WARNING, "Adding transform to existing joint but old transform did not exist. A transform should always exist if the joint exists.");
/*     */ 
/*     */           
/*  99 */           this.transformations[x] = newTransform;
/*     */         }
/*     */         else {
/*     */           
/* 103 */           this.transformations[x] = newTransform.mult(this.transformations[x]);
/*     */         } 
/*     */       } 
/*     */     } 
/* 107 */     if (!found) {
/*     */       
/* 109 */       Joint[] newJoints = Arrays.<Joint>copyOf(this.joints, this.joints.length + 1);
/* 110 */       newJoints[newJoints.length - 1] = jointAffected;
/* 111 */       this.joints = newJoints;
/* 112 */       Matrix4f[] newtransforms = Arrays.<Matrix4f>copyOf(this.transformations, this.transformations.length + 1);
/* 113 */       newtransforms[newtransforms.length - 1] = newTransform;
/* 114 */       this.transformations = newtransforms;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void addJointData(Matrix4f newTransform, String jointAffectedId) {
/* 132 */     boolean found = false;
/* 133 */     for (int x = 0; x < this.jointsNum; x++) {
/*     */       
/* 135 */       if (this.jointIds[x].equals(jointAffectedId)) {
/*     */         
/* 137 */         found = true;
/* 138 */         if (this.transformations[x] == null) {
/*     */           
/* 140 */           logger.log(Level.WARNING, "Adding transform to existing joint but old transform did not exist. A transform should always exist if the joint exists.");
/*     */ 
/*     */           
/* 143 */           this.transformations[x] = newTransform;
/*     */         }
/*     */         else {
/*     */           
/* 147 */           this.transformations[x] = newTransform.mult(this.transformations[x]);
/*     */         } 
/*     */       } 
/*     */     } 
/* 151 */     if (!found)
/*     */     {
/* 153 */       if (this.jointsNum < this.jointIds.length) {
/*     */         
/* 155 */         this.jointIds[this.jointsNum] = jointAffectedId;
/* 156 */         this.transformations[this.jointsNum] = newTransform;
/* 157 */         this.jointsNum++;
/*     */       }
/*     */       else {
/*     */         
/* 161 */         String[] newJoints = Arrays.<String>copyOf(this.jointIds, this.jointIds.length * 4);
/* 162 */         newJoints[this.jointsNum] = jointAffectedId;
/* 163 */         this.jointIds = newJoints;
/*     */         
/* 165 */         Matrix4f[] newTransforms = Arrays.<Matrix4f>copyOf(this.transformations, this.transformations.length * 4);
/* 166 */         newTransforms[this.jointsNum] = newTransform;
/* 167 */         this.transformations = newTransforms;
/* 168 */         this.jointsNum++;
/*     */       } 
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\model\collada\animation\KeyFrame.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */