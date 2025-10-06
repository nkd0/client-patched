/*     */ package com.wurmonline.client.renderer.model.collada;
/*     */ 
/*     */ import com.wurmonline.client.job.Job;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.PlayerBodyRenderable;
/*     */ import com.wurmonline.client.renderer.cell.CellRenderable;
/*     */ import com.wurmonline.client.renderer.cell.PlayerCellRenderable;
/*     */ import com.wurmonline.client.renderer.model.collada.animation.ColladaAnimation;
/*     */ import com.wurmonline.client.renderer.model.collada.animation.ForwardKinematics;
/*     */ import com.wurmonline.client.renderer.model.collada.importer.ColladaModel;
/*     */ import com.wurmonline.client.renderer.model.collada.importer.TriangleMesh;
/*     */ import java.util.Map;
/*     */ 
/*     */ 
/*     */ public class ColladaAnimationJob
/*     */   implements Job
/*     */ {
/*  18 */   private ColladaAnimation[] animationArray = new ColladaAnimation[32];
/*  19 */   private ColladaAnimation[] activeAnimations = new ColladaAnimation[32];
/*  20 */   private final ForwardKinematics forwardKinematics = new ForwardKinematics();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void execute(Object arg) {
/*  26 */     if (arg == null || !(arg instanceof ColladaAnimationJobArg)) {
/*     */ 
/*     */       
/*  29 */       System.out.println("ColladaAnimationJob: passed a null argument");
/*  30 */       if (Options.USE_DEV_DEBUG)
/*     */       {
/*  32 */         for (Map.Entry<Thread, StackTraceElement[]> e : Thread.getAllStackTraces().entrySet()) {
/*     */           
/*  34 */           System.out.println(((Thread)e.getKey()).toString());
/*  35 */           StackTraceElement[] elements = e.getValue();
/*  36 */           for (StackTraceElement el : elements)
/*     */           {
/*  38 */             System.out.println("    " + el.toString());
/*     */           }
/*     */         } 
/*     */       }
/*     */       
/*     */       return;
/*     */     } 
/*  45 */     ColladaAnimationJobArg jobArg = (ColladaAnimationJobArg)arg;
/*     */     
/*  47 */     for (int i = 0; i < jobArg.num; i++) {
/*     */       
/*  49 */       CellRenderable renderable = jobArg.renderable[i];
/*  50 */       ColladaModel model = jobArg.model[i];
/*  51 */       ColladaModelData modelData = jobArg.modelData[i];
/*     */       
/*  53 */       if (renderable instanceof PlayerBodyRenderable) {
/*     */         
/*  55 */         PlayerBodyRenderable playerBody = (PlayerBodyRenderable)renderable;
/*  56 */         applyAnimations(modelData, model, renderable.getIsWalking(), playerBody.hasTarget(), true, renderable.currentLod);
/*     */ 
/*     */         
/*  59 */         if (playerBody.getPaperDollModel().isCollada())
/*     */         {
/*  61 */           ColladaModelData paperDollModel = (ColladaModelData)playerBody.getPaperDollModel().getModelData();
/*  62 */           applyAnimations(paperDollModel, paperDollModel.getModel(), false, false, false, renderable.currentLod);
/*     */         }
/*     */       
/*  65 */       } else if (renderable instanceof PlayerCellRenderable) {
/*     */         
/*  67 */         applyAnimations(modelData, model, renderable.getIsWalking(), ((PlayerCellRenderable)renderable).hasTarget(), true, renderable.currentLod);
/*     */       }
/*  69 */       else if (renderable != null) {
/*     */         
/*  71 */         applyAnimations(modelData, model, renderable.getIsWalking(), false, false, renderable.currentLod);
/*     */       } 
/*     */       
/*  74 */       jobArg.renderable[i] = null;
/*  75 */       jobArg.model[i] = null;
/*  76 */       jobArg.modelData[i] = null;
/*     */     } 
/*     */     
/*  79 */     jobArg.num = 0;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private final void applyAnimations(ColladaModelData modelData, ColladaModel colladaModel, boolean isWalking, boolean hasTarget, boolean isPlayer, TriangleMesh.LODLevel currentLod) {
/*  85 */     colladaModel.setUpdateSkinning(false);
/*  86 */     boolean animateCamera = false;
/*     */     
/*  88 */     this.animationArray = (ColladaAnimation[])colladaModel.getCurrentAnimations().toArray((Object[])this.animationArray);
/*     */     
/*  90 */     ColladaAnimation[] bodyAnimation = colladaModel.getBodyAnimation();
/*  91 */     ColladaAnimation[] legsAnimation = colladaModel.getLegsAnimation();
/*     */     
/*  93 */     ColladaAnimation idleAnim = null;
/*     */     
/*  95 */     boolean animQueued = false;
/*     */     
/*  97 */     updateAnimations(colladaModel);
/*     */     
/*  99 */     int i = 0;
/*     */     
/* 101 */     boolean isRiding = false;
/* 102 */     ColladaAnimation rideAnim = null;
/* 103 */     for (ColladaAnimation animation : this.animationArray) {
/*     */       
/* 105 */       if (animation == null) {
/*     */         break;
/*     */       }
/* 108 */       float animationTime = animation.getAnimationTime();
/* 109 */       animation.setCurrentFraction(animationTime);
/*     */       
/* 111 */       if (animation.isUpdated()) {
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 116 */         animation.setUpdated(false);
/* 117 */         if (animation.getName().contains("ride")) {
/*     */           
/* 119 */           isRiding = true;
/* 120 */           rideAnim = animation;
/*     */         } 
/* 122 */         this.activeAnimations[i++] = animation;
/*     */       } 
/*     */     } 
/* 125 */     boolean bodyAnimQueued = false;
/* 126 */     for (ColladaAnimation animation : this.activeAnimations) {
/*     */       
/* 128 */       if (animation != null)
/*     */       {
/*     */ 
/*     */         
/* 132 */         if (isPlayer && (hasTarget || isRiding)) {
/*     */           
/* 134 */           if (animation.getName().contains("idle") || animation.getName().contains("ready") || animation.getName().contains("ride"))
/*     */           {
/* 136 */             idleAnim = animation;
/*     */           }
/*     */           
/* 139 */           if (animation.getName().equals("walk") || animation.getName().equals("run") || animation
/* 140 */             .getName().equals("walk.p1") || animation.getName().equals("run.p1") || animation
/* 141 */             .getName().contains("ride"))
/*     */           {
/* 143 */             animQueued = true;
/* 144 */             queueLegsAnimation(colladaModel, animation);
/*     */ 
/*     */           
/*     */           }
/* 148 */           else if (!animation.getName().contains("idle") && !animation.getName().contains("ready"))
/*     */           {
/* 150 */             animQueued = true;
/* 151 */             bodyAnimQueued = true;
/* 152 */             queueBodyAnimation(colladaModel, animation);
/*     */           
/*     */           }
/*     */         
/*     */         }
/*     */         else {
/*     */           
/* 159 */           if (animation.getName().contains("idle") || animation.getName().contains("ready"))
/*     */           {
/* 161 */             idleAnim = animation;
/*     */           }
/*     */           
/* 164 */           if (!animation.getName().contains("idle") && !animation.getName().contains("ready")) {
/*     */             
/* 166 */             animQueued = true;
/* 167 */             queueAnimation(colladaModel, animation);
/*     */           } 
/*     */         } 
/*     */       }
/*     */     } 
/*     */     
/* 173 */     updateAnimations(colladaModel);
/*     */     
/* 175 */     if (!animQueued && idleAnim != null) {
/*     */       
/* 177 */       queueAnimation(colladaModel, idleAnim);
/*     */     }
/* 179 */     else if (isRiding && !bodyAnimQueued) {
/*     */       
/* 181 */       queueBodyAnimation(colladaModel, idleAnim);
/*     */     } 
/* 183 */     this.activeAnimations[0] = bodyAnimation[0];
/* 184 */     this.activeAnimations[1] = bodyAnimation[1];
/* 185 */     this.activeAnimations[2] = legsAnimation[0];
/* 186 */     this.activeAnimations[3] = legsAnimation[1];
/*     */     
/* 188 */     for (i = 0; i < 2; i++) {
/*     */       
/* 190 */       ColladaAnimation animation = bodyAnimation[i];
/* 191 */       if (animation == null) {
/*     */         break;
/*     */       }
/* 194 */       boolean curAnimateCamera = animation.getAnimateCamera();
/* 195 */       animateCamera |= curAnimateCamera;
/*     */     } 
/*     */     
/* 198 */     for (i = 0; i < 2; i++) {
/*     */       
/* 200 */       ColladaAnimation animation = bodyAnimation[i];
/* 201 */       if (animation == null) {
/*     */         break;
/*     */       }
/*     */       
/* 205 */       float animationTime = animation.getCurrentFraction();
/*     */       
/* 207 */       this.forwardKinematics.calculateForwardKinematics(animationTime, animation, true, false, animateCamera);
/*     */     } 
/*     */     
/* 210 */     if (bodyAnimation[0] != null && bodyAnimation[1] != null) {
/* 211 */       this.forwardKinematics.blendBetweenAnimation(bodyAnimation[0], bodyAnimation[1], true, false);
/*     */     }
/*     */     
/* 214 */     if (!animateCamera)
/*     */     {
/* 216 */       colladaModel.setCameraFraction(0.0F);
/*     */     }
/*     */     
/* 219 */     for (i = 0; i < 2; i++) {
/*     */       
/* 221 */       ColladaAnimation animation = legsAnimation[i];
/* 222 */       if (animation == null) {
/*     */         break;
/*     */       }
/* 225 */       float animationTime = animation.getCurrentFraction();
/*     */       
/* 227 */       this.forwardKinematics.calculateForwardKinematics(animationTime, animation, false, true, animateCamera);
/*     */     } 
/*     */ 
/*     */     
/* 231 */     if (legsAnimation[0] != null && legsAnimation[1] != null) {
/* 232 */       this.forwardKinematics.blendBetweenAnimation(legsAnimation[0], legsAnimation[1], false, true);
/*     */     }
/* 234 */     if (colladaModel.getUpdateSkinning()) {
/*     */       
/* 236 */       if (isPlayer) {
/*     */         
/* 238 */         float alpha = CellRenderable.getWorld().getTickFraction();
/* 239 */         float legRotation = colladaModel.getLegRotation(alpha);
/* 240 */         float torsoRotation = colladaModel.getTorsoRotation(alpha);
/*     */         
/* 242 */         this.forwardKinematics.updateBoneTransformations(colladaModel, colladaModel
/* 243 */             .getJoint(colladaModel.getRootJointName()), null, animateCamera, legRotation, torsoRotation);
/*     */       }
/*     */       else {
/*     */         
/* 247 */         this.forwardKinematics.updateBoneTransformations(colladaModel, colladaModel
/* 248 */             .getJoint(colladaModel.getRootJointName()), null, animateCamera);
/*     */       } 
/*     */       
/* 251 */       modelData.calculateSkins(currentLod);
/*     */       
/* 253 */       modelData.setShouldBeRendered(true);
/*     */     } 
/*     */     
/* 256 */     for (i = 0; i < this.animationArray.length; i++) {
/* 257 */       this.animationArray[i] = null;
/*     */     }
/* 259 */     for (i = 0; i < this.activeAnimations.length; i++) {
/* 260 */       this.activeAnimations[i] = null;
/*     */     }
/*     */   }
/*     */   
/*     */   private void updateAnimations(ColladaModel model) {
/* 265 */     ColladaAnimation[] bodyAnimation = model.getBodyAnimation();
/* 266 */     ColladaAnimation[] legsAnimation = model.getLegsAnimation();
/* 267 */     if (bodyAnimation[1] != null)
/*     */     {
/* 269 */       if (model.getBodyBlendingFraction() <= 0.0F) {
/*     */         
/* 271 */         bodyAnimation[0] = bodyAnimation[1];
/* 272 */         bodyAnimation[1] = bodyAnimation[2];
/* 273 */         model.setBodyBlendingFraction(1.0F);
/* 274 */         bodyAnimation[2] = null;
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/* 279 */     if (legsAnimation[1] != null)
/*     */     {
/* 281 */       if (model.getLegsBlendingFraction() <= 0.0F) {
/*     */         
/* 283 */         legsAnimation[0] = legsAnimation[1];
/* 284 */         legsAnimation[1] = legsAnimation[2];
/* 285 */         model.setLegsBlendingFraction(1.0F);
/* 286 */         legsAnimation[2] = null;
/*     */       } 
/*     */     }
/*     */     
/* 290 */     if (bodyAnimation[2] != null)
/*     */     {
/* 292 */       if (bodyAnimation[2].getAnimationTime() == bodyAnimation[2].getLastModificationTime()) {
/* 293 */         bodyAnimation[2] = null;
/*     */       }
/*     */     }
/* 296 */     if (legsAnimation[2] != null)
/*     */     {
/* 298 */       if (legsAnimation[2].getAnimationTime() == legsAnimation[2].getLastModificationTime()) {
/* 299 */         legsAnimation[2] = null;
/*     */       }
/*     */     }
/*     */   }
/*     */   
/*     */   private void queueAnimation(ColladaModel model, ColladaAnimation anim) {
/* 305 */     queueBodyAnimation(model, anim);
/* 306 */     queueLegsAnimation(model, anim);
/*     */   }
/*     */ 
/*     */   
/*     */   private void queueBodyAnimation(ColladaModel model, ColladaAnimation anim) {
/* 311 */     ColladaAnimation[] bodyAnimation = model.getBodyAnimation();
/*     */     
/* 313 */     if (bodyAnimation[0] == null) {
/*     */       
/* 315 */       bodyAnimation[0] = anim;
/*     */     }
/* 317 */     else if (bodyAnimation[1] == null) {
/*     */       
/* 319 */       if (bodyAnimation[0] != anim)
/*     */       {
/* 321 */         bodyAnimation[1] = anim;
/* 322 */         model.setBodyBlendingFraction(1.0F);
/*     */       
/*     */       }
/*     */     
/*     */     }
/* 327 */     else if (bodyAnimation[1] != anim) {
/* 328 */       bodyAnimation[2] = anim;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void queueLegsAnimation(ColladaModel model, ColladaAnimation anim) {
/* 334 */     ColladaAnimation[] legsAnimation = model.getLegsAnimation();
/* 335 */     if (legsAnimation[0] == null) {
/*     */       
/* 337 */       legsAnimation[0] = anim;
/*     */     }
/* 339 */     else if (legsAnimation[1] == null) {
/*     */       
/* 341 */       if (legsAnimation[0] != anim)
/*     */       {
/* 343 */         legsAnimation[1] = anim;
/* 344 */         model.setLegsBlendingFraction(1.0F);
/*     */       
/*     */       }
/*     */     
/*     */     }
/* 349 */     else if (legsAnimation[1] != anim) {
/* 350 */       legsAnimation[2] = anim;
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\model\collada\ColladaAnimationJob.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */