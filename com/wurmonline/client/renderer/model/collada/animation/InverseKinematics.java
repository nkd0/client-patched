/*     */ package com.wurmonline.client.renderer.model.collada.animation;
/*     */ 
/*     */ import com.wurmonline.client.renderer.model.collada.importer.ColladaModel;
/*     */ import com.wurmonline.client.renderer.model.collada.util.Util;
/*     */ import com.wurmonline.math.Vector3f;
/*     */ 
/*     */ 
/*     */ public final class InverseKinematics
/*     */ {
/*     */   private final ColladaModel model;
/*  11 */   private final float damping = 1.0F;
/*     */ 
/*     */   
/*     */   public InverseKinematics(ColladaModel model) {
/*  15 */     this.model = model;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean calculateInverseKinematics(InverseKinematicsChain chain, int keyframe) {
/*  23 */     System.out.println("Updating Chain: " + chain.getName());
/*     */     
/*  25 */     Vector3f[] resultRotation = new Vector3f[10];
/*     */     
/*  27 */     for (int i = 0; i < resultRotation.length; i++)
/*     */     {
/*  29 */       resultRotation[i] = new Vector3f();
/*     */     }
/*     */     
/*  32 */     if (chain.getGoalPositionX() == null || chain.getGoalPositionY() == null || chain.getGoalPositionZ() == null)
/*     */     {
/*  34 */       return false;
/*     */     }
/*     */ 
/*     */     
/*  38 */     Vector3f endPosition = new Vector3f(chain.getGoalPositionX()[keyframe], chain.getGoalPositionY()[keyframe], chain.getGoalPositionZ()[keyframe]);
/*     */     
/*  40 */     int EffectorPosition = (chain.getJointArray()).length - 1;
/*  41 */     int maxIkTries = 100;
/*  42 */     float ikPositionThresh = 5.0F;
/*     */     
/*  44 */     Vector3f rootPosition = null;
/*  45 */     Vector3f currentEndPosition = null;
/*  46 */     Vector3f desiredEndPosition = null;
/*  47 */     Vector3f targetVector = null;
/*  48 */     Vector3f currentVector = null;
/*  49 */     Vector3f crossResult = null;
/*     */     
/*  51 */     float cosAngle = 0.0F;
/*  52 */     float turnAngle = 0.0F;
/*  53 */     float turndegree = 0.0F;
/*     */     
/*  55 */     int tries = 0;
/*  56 */     int link = EffectorPosition - 1;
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
/*     */     
/*     */     do {
/*  77 */       System.out.println("Tries: " + tries);
/*  78 */       System.out.println("Updating Link: " + link);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  84 */       rootPosition = chain.getJointArray()[link].getBindMatrix().toTranslationVector();
/*  85 */       currentEndPosition = chain.getJointArray()[EffectorPosition].getBindMatrix().toTranslationVector();
/*     */       
/*  87 */       desiredEndPosition = endPosition;
/*     */       
/*  89 */       float distance = currentEndPosition.distance(desiredEndPosition);
/*  90 */       if (distance <= 5.0F)
/*     */         continue; 
/*  92 */       currentVector = currentEndPosition.subtract(rootPosition);
/*  93 */       targetVector = endPosition.subtract(rootPosition);
/*     */       
/*  95 */       currentVector = currentVector.normalize();
/*  96 */       targetVector = targetVector.normalize();
/*     */       
/*  98 */       cosAngle = targetVector.dot(currentVector);
/*     */       
/* 100 */       if (cosAngle < 0.99999D) {
/*     */         
/* 102 */         crossResult = targetVector.cross(currentVector);
/*     */         
/* 104 */         if (crossResult.z > 0.0F) {
/*     */           
/* 106 */           turnAngle = (float)Math.acos(cosAngle);
/* 107 */           turndegree = (float)Math.toDegrees(turnAngle);
/*     */           
/* 109 */           if (turndegree > 1.0F)
/*     */           {
/* 111 */             turndegree = 1.0F;
/*     */           }
/*     */           
/* 114 */           if (chain.getJointArray()[link].getRotationZ() < chain.getJointArray()[link].getDegreeOfFreedomZ())
/*     */           {
/* 116 */             System.out.println("Rotatiing Link: " + link + " with degrees: " + turndegree + "on " + Util.Axle.Z_AXLE
/* 117 */                 .toString());
/* 118 */             this.model.setTransformation(chain.getJointArray()[link], turndegree, Util.Axle.Z_AXLE, true);
/*     */           }
/*     */         
/* 121 */         } else if (crossResult.z < 0.0F) {
/*     */           
/* 123 */           turnAngle = (float)Math.acos(cosAngle);
/* 124 */           turndegree = (float)Math.toDegrees(turnAngle);
/*     */           
/* 126 */           if (turndegree > 1.0F)
/*     */           {
/* 128 */             turndegree = 1.0F;
/*     */           }
/*     */           
/* 131 */           turndegree = -turndegree;
/*     */           
/* 133 */           if (chain.getJointArray()[link].getRotationZ() > -chain.getJointArray()[link].getDegreeOfFreedomZ()) {
/*     */             
/* 135 */             System.out.println("Rotatiing Link: " + link + " with degrees: " + turndegree + "on " + Util.Axle.Z_AXLE
/* 136 */                 .toString());
/* 137 */             this.model.setTransformation(chain.getJointArray()[link], turndegree, Util.Axle.Z_AXLE, true);
/*     */           } 
/*     */         } 
/*     */         
/* 141 */         if (crossResult.y > 0.0F) {
/*     */           
/* 143 */           turnAngle = (float)Math.acos(cosAngle);
/* 144 */           turndegree = (float)Math.toDegrees(turnAngle);
/*     */           
/* 146 */           if (turndegree > 1.0F)
/*     */           {
/* 148 */             turndegree = 1.0F;
/*     */           }
/*     */           
/* 151 */           if (chain.getJointArray()[link].getRotationY() < chain.getJointArray()[link].getDegreeOfFreedomY())
/*     */           {
/* 153 */             System.out.println("Rotatiing Link: " + link + " with degrees: " + turndegree + "on " + Util.Axle.Y_AXLE
/* 154 */                 .toString());
/* 155 */             this.model.setTransformation(chain.getJointArray()[link], turndegree, Util.Axle.Y_AXLE, true);
/*     */           }
/*     */         
/* 158 */         } else if (crossResult.y < 0.0F) {
/*     */           
/* 160 */           turnAngle = (float)Math.acos(cosAngle);
/* 161 */           turndegree = (float)Math.toDegrees(turnAngle);
/*     */           
/* 163 */           if (turndegree > 1.0F)
/*     */           {
/* 165 */             turndegree = 1.0F;
/*     */           }
/*     */           
/* 168 */           turndegree = -turndegree;
/*     */           
/* 170 */           if (chain.getJointArray()[link].getRotationY() > -chain.getJointArray()[link].getDegreeOfFreedomY()) {
/*     */             
/* 172 */             System.out.println("Rotatiing Link: " + link + " with degrees: " + turndegree + "on " + Util.Axle.Y_AXLE
/* 173 */                 .toString());
/* 174 */             this.model.setTransformation(chain.getJointArray()[link], turndegree, Util.Axle.Y_AXLE, true);
/*     */           } 
/*     */         } 
/*     */         
/* 178 */         if (crossResult.x > 0.0F) {
/*     */           
/* 180 */           turnAngle = (float)Math.acos(cosAngle);
/* 181 */           turndegree = (float)Math.toDegrees(turnAngle);
/*     */           
/* 183 */           if (turndegree > 1.0F)
/*     */           {
/* 185 */             turndegree = 1.0F;
/*     */           }
/*     */           
/* 188 */           if (chain.getJointArray()[link].getRotationX() < chain.getJointArray()[link].getDegreeOfFreedomX())
/*     */           {
/* 190 */             System.out.println("Rotatiing Link: " + link + " with degrees: " + turndegree + "on " + Util.Axle.X_AXLE
/* 191 */                 .toString());
/* 192 */             this.model.setTransformation(chain.getJointArray()[link], turndegree, Util.Axle.X_AXLE, true);
/*     */           }
/*     */         
/* 195 */         } else if (crossResult.x < 0.0F) {
/*     */           
/* 197 */           turnAngle = (float)Math.acos(cosAngle);
/* 198 */           turndegree = (float)Math.toDegrees(turnAngle);
/*     */           
/* 200 */           if (turndegree > 1.0F)
/*     */           {
/* 202 */             turndegree = 1.0F;
/*     */           }
/*     */           
/* 205 */           turndegree = -turndegree;
/*     */           
/* 207 */           if (chain.getJointArray()[link].getRotationX() > -chain.getJointArray()[link].getDegreeOfFreedomX()) {
/*     */             
/* 209 */             System.out.println("Rotatiing Link: " + link + " with degrees: " + turndegree + "on " + Util.Axle.X_AXLE
/* 210 */                 .toString());
/* 211 */             this.model.setTransformation(chain.getJointArray()[link], turndegree, Util.Axle.X_AXLE, true);
/*     */           } 
/*     */         } 
/*     */       } 
/*     */       
/* 216 */       if (--link >= 0)
/*     */         continue; 
/* 218 */       link = EffectorPosition - 1;
/*     */ 
/*     */ 
/*     */     
/*     */     }
/* 223 */     while (tries++ < 100 && currentEndPosition.distance(desiredEndPosition) > 5.0F);
/*     */     
/* 225 */     return false;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\model\collada\animation\InverseKinematics.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */