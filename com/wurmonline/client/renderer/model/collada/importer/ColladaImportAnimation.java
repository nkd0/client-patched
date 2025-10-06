/*     */ package com.wurmonline.client.renderer.model.collada.importer;
/*     */ 
/*     */ import com.jmex.model.collada.schema.Name_arrayType;
/*     */ import com.jmex.model.collada.schema.animationType;
/*     */ import com.jmex.model.collada.schema.float_arrayType;
/*     */ import com.jmex.model.collada.schema.library_animationsType;
/*     */ import com.jmex.model.collada.schema.paramType3;
/*     */ import com.jmex.model.collada.schema.sourceType;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.model.collada.animation.ColladaAnimation;
/*     */ import com.wurmonline.client.renderer.model.collada.animation.InverseKinematicsChain;
/*     */ import com.wurmonline.client.renderer.model.collada.animation.Joint;
/*     */ import com.wurmonline.client.renderer.model.collada.animation.KeyFrame;
/*     */ import com.wurmonline.client.renderer.model.collada.math.Matrix4f;
/*     */ import com.wurmonline.client.renderer.model.collada.math.Quaternion;
/*     */ import com.wurmonline.math.Vector3f;
/*     */ import java.util.HashMap;
/*     */ import java.util.Map;
/*     */ import java.util.StringTokenizer;
/*     */ import java.util.logging.Level;
/*     */ import java.util.logging.Logger;
/*     */ 
/*     */ 
/*     */ public final class ColladaImportAnimation
/*     */ {
/*  26 */   private static final Logger logger = Logger.getLogger(ColladaImportAnimation.class.getName());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static final String GOAL = "Goal";
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void loadAnimation(ColladaModel colladaModel, String animationName, String url, library_animationsType animationLibrary, boolean animateCamera) throws Exception {
/*  41 */     if (animationLibrary.hasanimation()) {
/*     */       
/*  43 */       ColladaAnimation resourceAnimation = ColladaImporter.animationResources.get(url);
/*     */ 
/*     */ 
/*     */       
/*  47 */       if (resourceAnimation != null) {
/*     */         
/*  49 */         ColladaAnimation animation = new ColladaAnimation(resourceAnimation, colladaModel);
/*     */         
/*  51 */         colladaModel.setHasAnimation(true);
/*  52 */         colladaModel.addColladaAnimation(animationName, animation);
/*     */       }
/*     */       else {
/*     */         
/*  56 */         ColladaAnimation animation = new ColladaAnimation(animationName, colladaModel, animateCamera, false);
/*  57 */         for (int i = 0; i < animationLibrary.getanimationCount(); i++)
/*     */         {
/*  59 */           processAnimation(colladaModel, animationLibrary.getanimationAt(i), animation);
/*     */         }
/*     */         
/*  62 */         if (animation.getKeyFrames() != null) {
/*     */           
/*  64 */           float startTime = animation.getKeyFrames()[0].getTime();
/*  65 */           if (startTime > 0.0F)
/*     */           {
/*  67 */             for (KeyFrame keyframe : animation.getKeyFrames())
/*     */             {
/*  69 */               keyframe.setTime(keyframe.getTime() - startTime);
/*     */             }
/*     */           }
/*     */         } 
/*     */         
/*  74 */         animation.calculateRootVectorLength();
/*     */         
/*  76 */         colladaModel.setHasAnimation(true);
/*  77 */         colladaModel.addColladaAnimation(animationName, animation);
/*     */         
/*  79 */         ColladaImporter.animationResources.put(url, animation);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void processAnimationLibrary(library_animationsType animationLibrary) throws Exception {
/*  88 */     if (animationLibrary.hasanimation()) {
/*     */       
/*  90 */       Map<String, ColladaAnimation> animations = new HashMap<>();
/*  91 */       for (int i = 0; i < animationLibrary.getanimationCount(); i++) {
/*     */         
/*  93 */         String animationName = "BindAnimation";
/*  94 */         if (!animations.containsKey("BindAnimation")) {
/*     */           
/*  96 */           ColladaAnimation colladaAnimation = new ColladaAnimation("BindAnimation", ColladaImporter.getModel(), false, false);
/*  97 */           animations.put("BindAnimation", colladaAnimation);
/*  98 */           ColladaImporter.getModel().addColladaAnimation("BindAnimation", colladaAnimation);
/*     */         } 
/* 100 */         ColladaAnimation animation = animations.get("BindAnimation");
/* 101 */         processAnimation(null, animationLibrary.getanimationAt(i), animation);
/* 102 */         ColladaImporter.getModel().setHasAnimation(true);
/*     */       } 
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
/*     */   private static void processAnimation(ColladaModel model, animationType animation, ColladaAnimation out) throws Exception {
/* 118 */     if (animation.hassource())
/*     */     {
/* 120 */       for (int i = 0; i < animation.getsourceCount(); i++)
/*     */       {
/* 122 */         processSource(animation.getsourceAt(i));
/*     */       }
/*     */     }
/*     */     
/* 126 */     int size = 0;
/* 127 */     float[] rotationX = null;
/* 128 */     float[] rotationY = null;
/* 129 */     float[] rotationZ = null;
/* 130 */     float[] translationX = null;
/* 131 */     float[] translationY = null;
/* 132 */     float[] translationZ = null;
/* 133 */     float[] goalTranslationX = null;
/* 134 */     float[] goalTranslationY = null;
/* 135 */     float[] goalTranslationZ = null;
/* 136 */     float[] times = null;
/* 137 */     Matrix4f[] transforms = null;
/* 138 */     boolean hasGoal = false;
/*     */     
/* 140 */     if (animation.hassampler()) {
/*     */       
/* 142 */       for (int j = 0; j < animation.getsamplerCount(); j++) {
/*     */         
/* 144 */         for (int i = 0; i < animation.getsamplerAt(j).getinputCount(); i++) {
/*     */           
/* 146 */           if ("INPUT".equals(animation.getsamplerAt(j).getinputAt(i).getsemantic().toString())) {
/*     */             
/* 148 */             String key = animation.getsamplerAt(j).getinputAt(i).getsource().toString().substring(1);
/*     */             
/* 150 */             if (!key.contains("Light") && !key.contains("Camera"))
/*     */             {
/* 152 */               times = (float[])ColladaImporter.getResourceLibrary().get(key);
/*     */               
/* 154 */               if (times == null)
/*     */               {
/* 156 */                 if (Options.USE_DEV_DEBUG && ColladaImporter.DEBUG_COLLADA)
/*     */                 {
/* 158 */                   logger.warning("Animation source invalid: " + key);
/*     */                 }
/*     */               }
/*     */             }
/*     */           
/*     */           }
/* 164 */           else if ("OUTPUT".equals(animation.getsamplerAt(j).getinputAt(i).getsemantic().toString())) {
/*     */             
/* 166 */             size = animation.getsamplerAt(j).getinputCount();
/*     */ 
/*     */ 
/*     */             
/* 170 */             if (times == null) {
/*     */               
/* 172 */               String modelName = "Unknown";
/* 173 */               String animationName = "Unknown";
/*     */               
/* 175 */               if (model != null) {
/*     */                 
/* 177 */                 modelName = model.getUrl();
/*     */               }
/* 179 */               else if (ColladaImporter.getModel() != null) {
/*     */                 
/* 181 */                 modelName = ColladaImporter.getModel().getUrl();
/*     */               } 
/*     */               
/* 184 */               if (out != null)
/*     */               {
/* 186 */                 animationName = out.getName();
/*     */               }
/*     */               
/* 189 */               String str1 = animation.getsamplerAt(j).getinputAt(i).getsource().toString().substring(1);
/*     */               
/* 191 */               throw new Exception("Times is null. Model name: " + modelName + " Animation Name: " + animationName + " key: " + str1);
/*     */             } 
/*     */             
/* 194 */             size = times.length;
/*     */             
/* 196 */             String key = animation.getsamplerAt(j).getinputAt(i).getsource().toString().substring(1);
/*     */             
/* 198 */             Object object = ColladaImporter.getResourceLibrary().get(key);
/* 199 */             if (size == 0) {
/*     */               
/* 201 */               if (Options.USE_DEV_DEBUG && ColladaImporter.DEBUG_COLLADA)
/*     */               {
/* 203 */                 logger.warning("Animation size is 0 for key " + key + ", object " + object);
/*     */               
/*     */               }
/*     */             }
/* 207 */             else if (object == null) {
/*     */               
/* 209 */               if (Options.USE_DEV_DEBUG && ColladaImporter.DEBUG_COLLADA)
/*     */               {
/* 211 */                 logger.warning("Animation source invalid: " + key);
/*     */               }
/*     */             }
/*     */             else {
/*     */               
/* 216 */               if (object instanceof float[])
/*     */               {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                 
/* 224 */                 if (!key.contains("Light") && !key.contains("Camera")) {
/*     */                   
/* 226 */                   String sourceName = animation.getsamplerAt(j).getinputAt(i).getsource().toString();
/* 227 */                   if (sourceName.contains("Goal")) {
/*     */                     
/* 229 */                     if (sourceName.contains("translation_X")) {
/*     */                       
/* 231 */                       goalTranslationX = processFloatArray((float[])object, size);
/*     */                     }
/* 233 */                     else if (sourceName.contains("translation_Y")) {
/*     */                       
/* 235 */                       goalTranslationY = processFloatArray((float[])object, size);
/*     */                     }
/* 237 */                     else if (sourceName.contains("translation_Z")) {
/*     */                       
/* 239 */                       goalTranslationZ = processFloatArray((float[])object, size);
/*     */                     } 
/*     */                     
/* 242 */                     hasGoal = true;
/*     */                   }
/* 244 */                   else if (sourceName.contains("rotationX") || sourceName.contains("rotation_X") || sourceName
/* 245 */                     .contains("rotateX")) {
/*     */                     
/* 247 */                     rotationX = processFloatArray((float[])object, size);
/*     */                   }
/* 249 */                   else if (sourceName.contains("rotationY") || sourceName.contains("rotation_Y") || sourceName
/* 250 */                     .contains("rotateY")) {
/*     */                     
/* 252 */                     rotationY = processFloatArray((float[])object, size);
/*     */                   }
/* 254 */                   else if (sourceName.contains("rotationZ") || sourceName.contains("rotation_Z") || sourceName
/* 255 */                     .contains("rotateZ")) {
/*     */                     
/* 257 */                     rotationZ = processFloatArray((float[])object, size);
/*     */                   }
/* 259 */                   else if (sourceName.contains("translation_X") || sourceName.contains("translationX") || sourceName
/* 260 */                     .contains("translateX")) {
/*     */                     
/* 262 */                     translationX = processFloatArray((float[])object, size);
/*     */                   }
/* 264 */                   else if (sourceName.contains("translation_Y") || sourceName.contains("translationY") || sourceName
/* 265 */                     .contains("translateY")) {
/*     */                     
/* 267 */                     translationY = processFloatArray((float[])object, size);
/*     */                   }
/* 269 */                   else if (sourceName.contains("translation_Z") || sourceName.contains("translationZ") || sourceName
/* 270 */                     .contains("translateZ")) {
/*     */                     
/* 272 */                     translationZ = processFloatArray((float[])object, size);
/*     */                   }
/* 274 */                   else if (sourceName.contains("translate")) {
/*     */                     
/* 276 */                     Vector3f[] translation = processTranslationFloatArray((float[])object, size);
/*     */                     
/* 278 */                     translationX = new float[size];
/* 279 */                     translationY = new float[size];
/* 280 */                     translationZ = new float[size];
/*     */                     
/* 282 */                     for (int x = 0; x < translation.length; x++)
/*     */                     {
/* 284 */                       translationX[x] = (translation[x]).x;
/* 285 */                       translationY[x] = (translation[x]).y;
/* 286 */                       translationZ[x] = (translation[x]).z;
/*     */                     
/*     */                     }
/*     */                   
/*     */                   }
/* 291 */                   else if (Options.USE_DEV_DEBUG && ColladaImporter.DEBUG_COLLADA) {
/*     */                     
/* 293 */                     logger.warning("Not sure what this sampler is." + sourceName);
/*     */                   } 
/*     */                 } 
/*     */               }
/*     */               
/* 298 */               if (object instanceof Matrix4f[])
/*     */               {
/* 300 */                 transforms = processMatrixArray((Matrix4f[])object, size);
/*     */               }
/*     */             } 
/* 303 */           } else if ("INTERPOLATION".equals(animation.getsamplerAt(j).getinputAt(i).getsemantic().toString())) {
/*     */             
/* 305 */             String key = animation.getsamplerAt(j).getinputAt(i).getsource().toString().substring(1);
/*     */             
/* 307 */             int[] interpolation = (int[])ColladaImporter.getResourceLibrary().get(key);
/* 308 */             if (interpolation == null) {
/*     */               
/* 310 */               if (Options.USE_DEV_DEBUG && ColladaImporter.DEBUG_COLLADA)
/*     */               {
/* 312 */                 logger.warning("Animation source invalid: " + key);
/*     */               }
/*     */             }
/*     */             else {
/*     */               
/* 317 */               out.setInterpolationTypes(interpolation);
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/* 322 */       if (transforms == null)
/*     */       {
/* 324 */         transforms = generateTransforms(rotationX, rotationY, rotationZ, translationX, translationY, translationZ);
/*     */       }
/*     */ 
/*     */       
/* 328 */       if (model == null) {
/*     */         
/* 330 */         setTransforms(animation, transforms, times, out);
/*     */       }
/*     */       else {
/*     */         
/* 334 */         setTransforms(model, animation, transforms, times, out);
/*     */       } 
/*     */       
/* 337 */       if (hasGoal)
/*     */       {
/* 339 */         setInverseKinematicsTransforms(animation, goalTranslationX, goalTranslationY, goalTranslationZ, times);
/*     */       }
/*     */     } 
/*     */     
/* 343 */     if (animation.hasanimation())
/*     */     {
/* 345 */       for (int i = 0; i < animation.getanimationCount(); i++)
/*     */       {
/* 347 */         processAnimation(model, animation.getanimationAt(i), out);
/*     */       }
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static void setInverseKinematicsTransforms(animationType animation, float[] goalPositionX, float[] goalPositionY, float[] goalPositionZ, float[] times) throws Exception {
/* 359 */     if (animation.haschannel()) {
/*     */       
/* 361 */       String target = animation.getchannel().gettarget().toString();
/*     */       
/* 363 */       if (target.contains("/")) {
/*     */         
/* 365 */         target = target.substring(0, target.indexOf('/'));
/* 366 */         String key = target.substring(target.indexOf('_') + 1);
/* 367 */         key = key.substring(0, key.indexOf('_'));
/* 368 */         key = key + "_Leg";
/* 369 */         key = key + target.substring(target.lastIndexOf('_'));
/* 370 */         key = key + "_01";
/* 371 */         key = key + "_chain";
/*     */         
/* 373 */         Object object = ColladaImporter.getResourceLibrary().get(key);
/*     */         
/* 375 */         if (object instanceof InverseKinematicsChain) {
/*     */           
/* 377 */           InverseKinematicsChain chain = (InverseKinematicsChain)object;
/*     */           
/* 379 */           key = animation.getchannel().gettarget().toString();
/* 380 */           key = key.substring(key.indexOf('/') + 1);
/*     */           
/* 382 */           if ("translation.X".equals(key))
/*     */           {
/* 384 */             chain.setGoalPositionX(goalPositionX);
/*     */           }
/* 386 */           else if ("translation.Y".equals(key))
/*     */           {
/* 388 */             chain.setGoalPositionY(goalPositionY);
/*     */           }
/* 390 */           else if ("translation.Z".equals(key))
/*     */           {
/* 392 */             chain.setGoalPositionZ(goalPositionZ);
/*     */           }
/*     */         
/*     */         } else {
/*     */           
/* 397 */           logger.log(Level.WARNING, "Couldent find Inverse Kinematics Chain: " + key);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static void setTransforms(animationType animation, Matrix4f[] transforms, float[] times, ColladaAnimation colladaAnimation) throws Exception {
/* 406 */     if (transforms.length != 0)
/*     */     {
/* 408 */       if (animation.haschannel()) {
/*     */         
/* 410 */         int nums = animation.getchannelCount();
/*     */         
/* 412 */         for (int x = 0; x < nums; x++) {
/*     */           
/* 414 */           String target = animation.getchannelAt(x).gettarget().toString();
/*     */           
/* 416 */           if (target.contains("/")) {
/*     */             
/* 418 */             Joint joint = null;
/* 419 */             String key = target.substring(0, animation.getchannelAt(x).gettarget().toString().indexOf('/'));
/* 420 */             joint = (Joint)ColladaImporter.getResourceLibrary().get(key);
/*     */ 
/*     */             
/* 423 */             if (joint == null) {
/*     */               
/* 425 */               key = key.substring(key.indexOf('_') + 1);
/* 426 */               joint = (Joint)ColladaImporter.getResourceLibrary().get(key);
/*     */             } 
/*     */             
/* 429 */             if (joint != null) {
/*     */               
/* 431 */               KeyFrame[] keyFrames = colladaAnimation.getKeyFrames();
/*     */               
/* 433 */               if (colladaAnimation.getKeyFrames() == null) {
/*     */                 
/* 435 */                 keyFrames = new KeyFrame[times.length];
/* 436 */                 colladaAnimation.setKeyFrames(keyFrames);
/*     */               } 
/*     */               
/* 439 */               for (int time = 0; time < times.length; time++) {
/*     */                 
/* 441 */                 if (keyFrames[time] == null)
/*     */                 {
/* 443 */                   keyFrames[time] = new KeyFrame(time, times[time], new Matrix4f[] { transforms[time] }, new String[] { key });
/*     */                 
/*     */                 }
/*     */                 else
/*     */                 {
/*     */                   
/* 449 */                   keyFrames[time].addJointData(transforms[time], joint.getName());
/*     */                 }
/*     */               
/*     */               } 
/*     */             } else {
/*     */               
/* 455 */               KeyFrame[] keyFrames = colladaAnimation.getKeyFrames();
/*     */               
/* 457 */               if (colladaAnimation.getKeyFrames() == null) {
/*     */                 
/* 459 */                 keyFrames = new KeyFrame[times.length];
/* 460 */                 colladaAnimation.setKeyFrames(keyFrames);
/*     */               } 
/*     */               
/* 463 */               for (int time = 0; time < times.length; time++) {
/*     */                 
/* 465 */                 if (keyFrames[time] == null) {
/*     */                   
/* 467 */                   keyFrames[time] = new KeyFrame(time, times[time], new Matrix4f[] { transforms[time] }, new String[] { key });
/*     */                 
/*     */                 }
/*     */                 else {
/*     */ 
/*     */                   
/* 473 */                   keyFrames[time].addJointData(transforms[time], key);
/*     */                 } 
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static void setTransforms(ColladaModel model, animationType animation, Matrix4f[] transforms, float[] times, ColladaAnimation colladaAnimation) throws Exception {
/* 486 */     if (transforms.length != 0)
/*     */     {
/* 488 */       if (animation.haschannel()) {
/*     */         
/* 490 */         int nums = animation.getchannelCount();
/*     */         
/* 492 */         for (int x = 0; x < nums; x++) {
/*     */           
/* 494 */           String target = animation.getchannelAt(x).gettarget().toString();
/*     */           
/* 496 */           if (target.contains("/")) {
/*     */             
/* 498 */             Joint joint = null;
/* 499 */             String key = target.substring(0, animation.getchannelAt(x).gettarget().toString().indexOf('/'));
/* 500 */             joint = model.getJoint(key);
/*     */ 
/*     */             
/* 503 */             if (joint == null) {
/*     */               
/* 505 */               String keySubstring = key.substring(key.indexOf('_') + 1);
/* 506 */               joint = model.getJoint(keySubstring);
/* 507 */               key = keySubstring;
/*     */             } 
/*     */ 
/*     */ 
/*     */             
/* 512 */             if (joint == null) {
/*     */               
/* 514 */               String keySubstring = key.substring(key.lastIndexOf('_') + 1);
/* 515 */               joint = model.getJoint(keySubstring);
/* 516 */               key = keySubstring;
/*     */             } 
/*     */             
/* 519 */             if (joint != null) {
/*     */               
/* 521 */               KeyFrame[] keyFrames = colladaAnimation.getKeyFrames();
/*     */               
/* 523 */               if (colladaAnimation.getKeyFrames() == null) {
/*     */ 
/*     */ 
/*     */ 
/*     */                 
/* 528 */                 keyFrames = new KeyFrame[times.length - 1];
/* 529 */                 colladaAnimation.setKeyFrames(keyFrames);
/*     */               } 
/*     */               
/* 532 */               for (int time = 0; time < times.length; time++)
/*     */               {
/*     */ 
/*     */ 
/*     */                 
/* 537 */                 if (time == times.length - 1)
/*     */                 {
/* 539 */                   if (joint.getName().equalsIgnoreCase("root"))
/*     */                   {
/* 541 */                     Matrix4f rootBindMatrix = transforms[time];
/* 542 */                     colladaAnimation.setRootBindMatrix(rootBindMatrix);
/*     */                   
/*     */                   }
/*     */                 
/*     */                 }
/* 547 */                 else if (keyFrames[time] == null)
/*     */                 {
/* 549 */                   keyFrames[time] = new KeyFrame(time, times[time], new Matrix4f[] { transforms[time] }, new String[] { key });
/*     */                 
/*     */                 }
/*     */                 else
/*     */                 {
/*     */                   
/* 555 */                   keyFrames[time].addJointData(transforms[time], joint.getName());
/*     */                 
/*     */                 }
/*     */               
/*     */               }
/*     */             
/*     */             }
/*     */             else {
/*     */               
/* 564 */               KeyFrame[] keyFrames = colladaAnimation.getKeyFrames();
/*     */               
/* 566 */               if (colladaAnimation.getKeyFrames() == null) {
/*     */ 
/*     */ 
/*     */ 
/*     */                 
/* 571 */                 keyFrames = new KeyFrame[times.length - 1];
/* 572 */                 colladaAnimation.setKeyFrames(keyFrames);
/*     */               } 
/*     */               
/* 575 */               for (int time = 0; time < times.length; time++) {
/*     */ 
/*     */ 
/*     */ 
/*     */                 
/* 580 */                 if (time == times.length - 1) {
/*     */                   
/* 582 */                   if (key.equalsIgnoreCase("root"))
/*     */                   {
/* 584 */                     Matrix4f rootBindMatrix = transforms[time];
/* 585 */                     colladaAnimation.setRootBindMatrix(rootBindMatrix);
/*     */                   
/*     */                   }
/*     */                 
/*     */                 }
/* 590 */                 else if (keyFrames[time] == null) {
/*     */                   
/* 592 */                   keyFrames[time] = new KeyFrame(time, times[time], new Matrix4f[] { transforms[time] }, new String[] { key });
/*     */                 
/*     */                 }
/*     */                 else {
/*     */ 
/*     */                   
/* 598 */                   keyFrames[time].addJointData(transforms[time], key);
/*     */                 } 
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static Matrix4f[] generateTransforms(float[] rotx, float[] roty, float[] rotz, float[] transx, float[] transy, float[] transz) {
/* 612 */     Quaternion rot = new Quaternion();
/* 613 */     int index = 0;
/* 614 */     if (rotx != null) {
/*     */       
/* 616 */       index = rotx.length;
/*     */     }
/* 618 */     else if (roty != null) {
/*     */       
/* 620 */       index = roty.length;
/*     */     }
/* 622 */     else if (rotz != null) {
/*     */       
/* 624 */       index = rotz.length;
/*     */     }
/* 626 */     else if (transx != null) {
/*     */       
/* 628 */       index = transx.length;
/*     */     }
/* 630 */     else if (transy != null) {
/*     */       
/* 632 */       index = transy.length;
/*     */     }
/* 634 */     else if (transz != null) {
/*     */       
/* 636 */       index = transz.length;
/*     */     } 
/*     */     
/* 639 */     Matrix4f[] transforms = new Matrix4f[index];
/* 640 */     float[] angles = new float[3];
/* 641 */     for (int i = 0; i < transforms.length; i++) {
/*     */       
/* 643 */       angles[0] = 0.0F;
/* 644 */       angles[1] = 0.0F;
/* 645 */       angles[2] = 0.0F;
/* 646 */       if (rotx != null)
/*     */       {
/* 648 */         angles[0] = (float)Math.toRadians(rotx[i]);
/*     */       }
/* 650 */       if (roty != null)
/*     */       {
/* 652 */         angles[1] = (float)Math.toRadians(roty[i]);
/*     */       }
/* 654 */       if (rotz != null)
/*     */       {
/* 656 */         angles[2] = (float)Math.toRadians(rotz[i]);
/*     */       }
/* 658 */       rot.fromAngles(angles);
/* 659 */       transforms[i] = rot.toRotationMatrix(new Matrix4f());
/*     */       
/* 661 */       if (transx != null)
/*     */       {
/* 663 */         (transforms[i]).m03 = transx[i];
/*     */       }
/* 665 */       if (transy != null)
/*     */       {
/* 667 */         (transforms[i]).m13 = transy[i];
/*     */       }
/* 669 */       if (transz != null)
/*     */       {
/* 671 */         (transforms[i]).m23 = transz[i];
/*     */       }
/*     */     } 
/* 674 */     return transforms;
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
/*     */   private static void processSource(sourceType source) throws Exception {
/* 687 */     if (source.hasfloat_array()) {
/*     */       
/* 689 */       if (source.hastechnique_common())
/*     */       {
/* 691 */         float[] floatArray = processFloatArray(source.getfloat_array());
/*     */         
/* 693 */         paramType3 p = source.gettechnique_common().getaccessor().getparam();
/*     */ 
/*     */ 
/*     */         
/* 697 */         if ("TIME".equals(p.getname().toString()))
/*     */         {
/*     */           
/* 700 */           ColladaImporter.put(source.getid().toString(), floatArray);
/*     */         }
/* 702 */         else if ("float4x4".equals(p.gettype().toString()))
/*     */         {
/* 704 */           Matrix4f[] transforms = new Matrix4f[floatArray.length / 16];
/*     */           
/* 706 */           for (int i = 0; i < transforms.length; i++) {
/*     */             
/* 708 */             transforms[i] = new Matrix4f();
/* 709 */             float[] data = new float[16];
/*     */             
/* 711 */             for (int x = 0; x < 16; x++)
/*     */             {
/* 713 */               data[x] = floatArray[16 * i + x];
/*     */             }
/* 715 */             transforms[i].set(data, true);
/*     */           } 
/*     */           
/* 718 */           ColladaImporter.put(source.getid().toString(), transforms);
/*     */         }
/* 720 */         else if ("rotation_x.ANGLE".equals(p.getname().toString()))
/*     */         {
/* 722 */           if ("float".equals(p.gettype().toString()))
/*     */           {
/* 724 */             float[] xRotation = new float[floatArray.length];
/* 725 */             System.arraycopy(floatArray, 0, xRotation, 0, xRotation.length);
/* 726 */             ColladaImporter.put(source.getid().toString(), xRotation);
/*     */ 
/*     */           
/*     */           }
/* 730 */           else if (Options.USE_DEV_DEBUG && ColladaImporter.DEBUG_COLLADA)
/*     */           {
/* 732 */             logger.warning(p.gettype() + " not yet supported for animation transforms.");
/*     */           }
/*     */         
/*     */         }
/* 736 */         else if ("rotation_y.ANGLE".equals(p.getname().toString()))
/*     */         {
/* 738 */           if ("float".equals(p.gettype().toString()))
/*     */           {
/* 740 */             float[] yRotation = new float[floatArray.length];
/* 741 */             System.arraycopy(floatArray, 0, yRotation, 0, yRotation.length);
/* 742 */             ColladaImporter.put(source.getid().toString(), yRotation);
/*     */ 
/*     */           
/*     */           }
/* 746 */           else if (Options.USE_DEV_DEBUG && ColladaImporter.DEBUG_COLLADA)
/*     */           {
/* 748 */             logger.warning(p.gettype() + " not yet supported for animation transforms.");
/*     */           }
/*     */         
/*     */         }
/* 752 */         else if ("rotation_z.ANGLE".equals(p.getname().toString()))
/*     */         {
/* 754 */           if ("float".equals(p.gettype().toString()))
/*     */           {
/* 756 */             float[] zRotation = new float[floatArray.length];
/* 757 */             System.arraycopy(floatArray, 0, zRotation, 0, zRotation.length);
/* 758 */             ColladaImporter.put(source.getid().toString(), zRotation);
/*     */ 
/*     */           
/*     */           }
/* 762 */           else if (Options.USE_DEV_DEBUG && ColladaImporter.DEBUG_COLLADA)
/*     */           {
/* 764 */             logger.warning(p.gettype() + " not yet supported for animation transforms.");
/*     */           }
/*     */         
/*     */         }
/* 768 */         else if ("translation.X".equals(p.getname().toString()))
/*     */         {
/* 770 */           if ("float".equals(p.gettype().toString()))
/*     */           {
/* 772 */             float[] xTranslation = new float[floatArray.length];
/* 773 */             System.arraycopy(floatArray, 0, xTranslation, 0, xTranslation.length);
/* 774 */             ColladaImporter.put(source.getid().toString(), xTranslation);
/*     */ 
/*     */           
/*     */           }
/* 778 */           else if (Options.USE_DEV_DEBUG && ColladaImporter.DEBUG_COLLADA)
/*     */           {
/* 780 */             logger.warning(p.gettype() + " not yet supported for animation transforms.");
/*     */           }
/*     */         
/*     */         }
/* 784 */         else if ("translation.Y".equals(p.getname().toString()))
/*     */         {
/* 786 */           if ("float".equals(p.gettype().toString()))
/*     */           {
/* 788 */             float[] yTranslation = new float[floatArray.length];
/* 789 */             System.arraycopy(floatArray, 0, yTranslation, 0, yTranslation.length);
/* 790 */             ColladaImporter.put(source.getid().toString(), yTranslation);
/*     */ 
/*     */           
/*     */           }
/* 794 */           else if (Options.USE_DEV_DEBUG && ColladaImporter.DEBUG_COLLADA)
/*     */           {
/* 796 */             logger.warning(p.gettype() + " not yet supported for animation transforms.");
/*     */           }
/*     */         
/*     */         }
/* 800 */         else if ("translation.Z".equals(p.getname().toString()))
/*     */         {
/* 802 */           if ("float".equals(p.gettype().toString()))
/*     */           {
/* 804 */             float[] zTranslation = new float[floatArray.length];
/* 805 */             System.arraycopy(floatArray, 0, zTranslation, 0, zTranslation.length);
/* 806 */             ColladaImporter.put(source.getid().toString(), zTranslation);
/*     */ 
/*     */           
/*     */           }
/* 810 */           else if (Options.USE_DEV_DEBUG && ColladaImporter.DEBUG_COLLADA)
/*     */           {
/* 812 */             logger.warning(p.gettype() + " not yet supported for animation transforms.");
/*     */           }
/*     */         
/*     */         }
/* 816 */         else if ("VALUE".equals(p.getname().toString()))
/*     */         {
/* 818 */           ColladaImporter.put(source.getid().toString(), floatArray);
/*     */         }
/* 820 */         else if ("X".equals(p.getname().toString()))
/*     */         {
/* 822 */           ColladaImporter.put(source.getid().toString(), floatArray);
/*     */         }
/* 824 */         else if ("Y".equals(p.getname().toString()))
/*     */         {
/* 826 */           ColladaImporter.put(source.getid().toString(), floatArray);
/*     */         }
/* 828 */         else if ("Z".equals(p.getname().toString()))
/*     */         {
/* 830 */           ColladaImporter.put(source.getid().toString(), floatArray);
/*     */         }
/* 832 */         else if ("ANGLE".equals(p.getname().toString()))
/*     */         {
/* 834 */           ColladaImporter.put(source.getid().toString(), floatArray);
/*     */ 
/*     */         
/*     */         }
/* 838 */         else if (Options.USE_DEV_DEBUG && ColladaImporter.DEBUG_COLLADA)
/*     */         {
/* 840 */           logger.warning("Name: " + p.getname() + "Id: " + source.getid().toString() + "Type: " + p.gettype().toString() + " not yet supported for animation source.");
/*     */         }
/*     */       
/*     */       }
/*     */     
/* 845 */     } else if (source.hasName_array()) {
/*     */       
/* 847 */       int[] interpolation = processInterpolationArray(source.getName_array());
/* 848 */       ColladaImporter.put(source.getid().toString(), interpolation);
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
/*     */   private static float[] processFloatArray(float_arrayType array) throws Exception {
/* 863 */     StringTokenizer st = new StringTokenizer(array.getValue().toString());
/* 864 */     float[] out = new float[array.getcount().intValue()];
/*     */     
/* 866 */     for (int i = 0; i < out.length; i++)
/*     */     {
/* 868 */       out[i] = Float.parseFloat(st.nextToken());
/*     */     }
/*     */     
/* 871 */     return out;
/*     */   }
/*     */ 
/*     */   
/*     */   private static float[] processFloatArray(float[] floatArray, int size) throws Exception {
/* 876 */     float[] out = new float[size];
/* 877 */     for (int i = 0; i < Math.min(size, floatArray.length); i++)
/*     */     {
/* 879 */       out[i] = floatArray[i];
/*     */     }
/*     */     
/* 882 */     return out;
/*     */   }
/*     */ 
/*     */   
/*     */   private static Matrix4f[] processMatrixArray(Matrix4f[] matrixArray, int size) throws Exception {
/* 887 */     Matrix4f[] out = new Matrix4f[size];
/* 888 */     for (int i = 0; i < Math.min(size, matrixArray.length); i++)
/*     */     {
/* 890 */       out[i] = matrixArray[i];
/*     */     }
/*     */     
/* 893 */     return out;
/*     */   }
/*     */ 
/*     */   
/*     */   private static Vector3f[] processTranslationFloatArray(float[] floatArray, int size) throws Exception {
/* 898 */     Vector3f[] out = new Vector3f[size];
/*     */     
/* 900 */     for (int j = 0; j < floatArray.length;) {
/*     */       
/* 902 */       for (int i = 0; i < out.length; i++) {
/*     */         
/* 904 */         out[i] = new Vector3f();
/* 905 */         (out[i]).x = floatArray[j++];
/* 906 */         (out[i]).y = floatArray[j++];
/* 907 */         (out[i]).z = floatArray[j++];
/*     */       } 
/*     */     } 
/*     */     
/* 911 */     return out;
/*     */   }
/*     */ 
/*     */   
/*     */   private static int[] processInterpolationArray(Name_arrayType array) throws Exception {
/* 916 */     StringTokenizer st = new StringTokenizer(array.getValue().toString());
/* 917 */     int[] out = new int[array.getcount().intValue()];
/* 918 */     String token = null;
/*     */     
/* 920 */     for (int i = 0; i < out.length; i++) {
/*     */       
/* 922 */       token = st.nextToken();
/*     */       
/* 924 */       if ("LINEAR".equals(token)) {
/*     */         
/* 926 */         out[i] = 0;
/*     */       }
/* 928 */       else if ("BEZIER".equals(token)) {
/*     */         
/* 930 */         out[i] = 1;
/*     */       } 
/*     */     } 
/* 933 */     return out;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\model\collada\importer\ColladaImportAnimation.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */