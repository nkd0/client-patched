/*     */ package com.wurmonline.client.renderer.model.collada;
/*     */ 
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.effects.CustomParticleEffect;
/*     */ import com.wurmonline.client.renderer.model.collada.animation.Joint;
/*     */ import com.wurmonline.client.renderer.model.collada.importer.ColladaImporter;
/*     */ import com.wurmonline.client.renderer.model.collada.importer.ColladaModel;
/*     */ import com.wurmonline.client.renderer.model.collada.importer.ColladaOffset;
/*     */ import com.wurmonline.client.renderer.model.collada.math.Quaternion;
/*     */ import com.wurmonline.client.renderer.model.wom.WOMLoader;
/*     */ import com.wurmonline.client.resources.ResourceUrl;
/*     */ import com.wurmonline.shared.xml.XmlNode;
/*     */ import com.wurmonline.shared.xml.XmlParser;
/*     */ import java.io.InputStream;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import java.util.logging.Level;
/*     */ import java.util.logging.Logger;
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class ColladaPropertiesXml
/*     */ {
/*  24 */   private static final Logger logger = Logger.getLogger(ColladaPropertiesXml.class.getName());
/*  25 */   private static final Object INSTANCE_LOCK = new Object();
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
/*     */   public static void load(ColladaModel colladaModel, ResourceUrl url, boolean isWomModel) {
/*  45 */     synchronized (INSTANCE_LOCK) {
/*     */       
/*  47 */       loadInternal(colladaModel, url, isWomModel);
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
/*     */   private static void loadInternal(ColladaModel colladaModel, ResourceUrl url, boolean isWomModel) {
/*     */     ResourceUrl propertiesXmlUrl;
/*     */     try {
/*  63 */       propertiesXmlUrl = url.derive("properties.xml");
/*     */     }
/*  65 */     catch (Exception e) {
/*     */       
/*  67 */       if (Options.USE_DEV_DEBUG && ColladaImporter.DEBUG_COLLADA)
/*     */       {
/*  69 */         logger.log(Level.INFO, "Could not find properties.xml, this is ok if the model does not need the xml. " + e);
/*     */       }
/*     */       
/*     */       return;
/*     */     } 
/*     */     
/*  75 */     XmlNode rootNode = null;
/*     */     
/*     */     try {
/*  78 */       InputStream xmlStream = propertiesXmlUrl.openStream();
/*  79 */       rootNode = XmlParser.parse(xmlStream);
/*     */     }
/*  81 */     catch (Exception e) {
/*     */       
/*  83 */       if (Options.USE_DEV_DEBUG)
/*     */       {
/*  85 */         logger.log(Level.WARNING, "Could not load properties xml due to " + e);
/*     */       }
/*     */     } 
/*     */     
/*  89 */     if (rootNode != null) {
/*     */       
/*  91 */       String resulModelName = colladaModel.getUrl();
/*     */       
/*  93 */       resulModelName = removeStringUpToChar(resulModelName, 58);
/*     */       
/*  95 */       resulModelName = removeStringFromChar(resulModelName, 63);
/*     */       
/*  97 */       resulModelName = removeStringUpToChar(resulModelName, 47);
/*     */       
/*  99 */       List<XmlNode> models = rootNode.getChildren();
/*     */       
/* 101 */       for (XmlNode model : models) {
/*     */         
/* 103 */         String xmlTagName = model.getName();
/*     */         
/* 105 */         if (!resulModelName.equalsIgnoreCase(xmlTagName)) {
/*     */           continue;
/*     */         }
/*     */ 
/*     */         
/* 110 */         List<XmlNode> categorys = model.getChildren();
/*     */         
/* 112 */         for (int i = 0; i < categorys.size(); i++) {
/*     */           
/* 114 */           XmlNode category = categorys.get(i);
/*     */           
/* 116 */           if (category.getName().equals("anim")) {
/*     */             
/* 118 */             if (isWomModel) {
/*     */               
/* 120 */               WOMLoader.loadModelAnimation(colladaModel, url, category);
/*     */             }
/*     */             else {
/*     */               
/* 124 */               ColladaImporter.loadModelAnimations(colladaModel, url, category);
/*     */             } 
/*     */             
/* 127 */             loadAnimationProperties(colladaModel, category);
/*     */           }
/* 129 */           else if (category.getName().equals("offsetToNull")) {
/*     */             
/* 131 */             loadObjectOffset(colladaModel, category);
/*     */           }
/* 133 */           else if (category.getName().equals("jointProperties")) {
/*     */             
/* 135 */             loadJointProperties(colladaModel, category);
/*     */           }
/* 137 */           else if (category.getName().equals("modelProperties")) {
/*     */             
/* 139 */             loadModelProperties(colladaModel, category);
/*     */           }
/* 141 */           else if (category.getName().equals("customEffect")) {
/*     */             
/* 143 */             loadCustomEffects(colladaModel, category);
/*     */           }
/* 145 */           else if (category.getName().equals("subSelection")) {
/*     */             
/* 147 */             loadSubSelection(colladaModel, category);
/*     */           }
/* 149 */           else if (category.getName().equals("maps")) {
/*     */             
/* 151 */             loadMaps(colladaModel, category);
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/* 158 */   private static float[] rotation = new float[3];
/* 159 */   private static Quaternion rotationQuat = new Quaternion();
/*     */ 
/*     */   
/*     */   private static void loadObjectOffset(ColladaModel colladaModel, XmlNode offsetRootNode) {
/* 163 */     if (offsetRootNode != null) {
/*     */       
/* 165 */       List<XmlNode> offsetChildren = offsetRootNode.getChildren();
/* 166 */       for (int i = 0; i < offsetChildren.size(); i++) {
/*     */         
/* 168 */         XmlNode child = offsetChildren.get(i);
/*     */         
/* 170 */         String name = child.getName();
/*     */         
/* 172 */         float positionX = 0.0F;
/* 173 */         float positionY = 0.0F;
/* 174 */         float positionZ = 0.0F;
/*     */         
/* 176 */         float maleScale = 1.0F;
/* 177 */         float femaleScale = 1.0F;
/*     */         
/* 179 */         rotation[0] = 0.0F;
/* 180 */         rotation[1] = 0.0F;
/* 181 */         rotation[2] = 0.0F;
/* 182 */         rotationQuat.identity();
/*     */         
/* 184 */         List<XmlNode> offsets = child.getChildren();
/* 185 */         for (int j = 0; j < offsets.size(); j++) {
/*     */           
/* 187 */           XmlNode offset = offsets.get(j);
/*     */           
/* 189 */           if (offset.getName().equals("xPos")) {
/*     */             
/* 191 */             positionX = Float.parseFloat(offset.getText());
/*     */           }
/* 193 */           else if (offset.getName().equals("yPos")) {
/*     */             
/* 195 */             positionY = Float.parseFloat(offset.getText());
/*     */           }
/* 197 */           else if (offset.getName().equals("zPos")) {
/*     */             
/* 199 */             positionZ = Float.parseFloat(offset.getText());
/*     */           }
/* 201 */           else if (offset.getName().equals("xRot")) {
/*     */             
/* 203 */             rotation[0] = (float)Math.toRadians(Float.parseFloat(offset.getText()));
/*     */           }
/* 205 */           else if (offset.getName().equals("yRot")) {
/*     */             
/* 207 */             rotation[1] = (float)Math.toRadians(Float.parseFloat(offset.getText()));
/*     */           }
/* 209 */           else if (offset.getName().equals("zRot")) {
/*     */             
/* 211 */             rotation[2] = (float)Math.toRadians(Float.parseFloat(offset.getText()));
/*     */           }
/* 213 */           else if (offset.getName().equals("maleScale")) {
/*     */             
/* 215 */             maleScale = Float.parseFloat(offset.getText());
/*     */           }
/* 217 */           else if (offset.getName().equals("femaleScale")) {
/*     */             
/* 219 */             femaleScale = Float.parseFloat(offset.getText());
/*     */           } 
/*     */         } 
/*     */         
/* 223 */         rotationQuat.fromAngles(rotation);
/*     */         
/* 225 */         colladaModel.getModelsOffsetToNullList().put(name, new ColladaOffset(positionX, positionY, positionZ, rotationQuat, maleScale, femaleScale));
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static void loadJointProperties(ColladaModel colladaModel, XmlNode jointPropertiestRootNode) {
/* 233 */     List<XmlNode> jointProperties = jointPropertiestRootNode.getChildren();
/* 234 */     for (int i = 0; i < jointProperties.size(); i++) {
/*     */       
/* 236 */       XmlNode jointProperty = jointProperties.get(i);
/* 237 */       String jointName = jointProperty.getName();
/*     */ 
/*     */       
/* 240 */       boolean isStanding = (jointProperty.getFirst("standing") != null);
/*     */ 
/*     */ 
/*     */       
/* 244 */       if (isStanding) {
/*     */         
/* 246 */         Joint joint = colladaModel.getJoint(jointName);
/* 247 */         if (joint != null)
/*     */         {
/* 249 */           joint.setIsStanding(isStanding);
/*     */         }
/*     */       } 
/*     */       
/* 253 */       XmlNode rotationNode = jointProperty.getFirst("mountrotation");
/* 254 */       if (rotationNode != null) {
/*     */         
/* 256 */         float rotationOffser = Float.parseFloat(rotationNode.getText());
/* 257 */         Joint joint = colladaModel.getJoint(jointName);
/* 258 */         if (joint != null)
/*     */         {
/* 260 */           joint.setMountRotationOffset(rotationOffser);
/*     */         }
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private static void loadModelProperties(ColladaModel colladaModel, XmlNode modelPropertiestRootNode) {
/* 268 */     List<XmlNode> modelProperties = modelPropertiestRootNode.getChildren();
/* 269 */     for (int i = 0; i < modelProperties.size(); i++) {
/*     */       
/* 271 */       XmlNode modelProperty = modelProperties.get(i);
/* 272 */       String modelPropertyName = modelProperty.getName();
/*     */       
/* 274 */       if (modelPropertyName.equals("swimHeight")) {
/*     */         
/* 276 */         float swimHeight = Float.parseFloat(modelProperty.getText());
/*     */         
/* 278 */         colladaModel.setSwimHeight(swimHeight);
/*     */       }
/* 280 */       else if (modelPropertyName.equals("canHaveMountItems")) {
/*     */         
/* 282 */         colladaModel.setCanHaveMountItems(true);
/*     */       }
/* 284 */       else if (modelPropertyName.equals("notStaticModelData")) {
/*     */         
/* 286 */         colladaModel.setNotStaticData(true);
/*     */       }
/* 288 */       else if (modelPropertyName.equals("numberOfExtraIdleAnimations")) {
/*     */         
/* 290 */         int numberOfExtraIdleAnimations = Integer.parseInt(modelProperty.getText());
/*     */         
/* 292 */         colladaModel.setNumberOfExtraIdleAnimations(numberOfExtraIdleAnimations);
/*     */       }
/* 294 */       else if (modelPropertyName.equals("moveAnimationSpeedModifier")) {
/*     */         
/* 296 */         float moveAnimationSpeedModifier = Float.parseFloat(modelProperty.getText());
/* 297 */         colladaModel.setMoveAnimationSpeedModifier(moveAnimationSpeedModifier);
/*     */       }
/* 299 */       else if (modelPropertyName.equals("mountNotRotateGround")) {
/*     */         
/* 301 */         colladaModel.setNotRotateIfMounted(true);
/*     */       }
/* 303 */       else if (modelPropertyName.equals("movementAnimationSwitch")) {
/*     */         
/* 305 */         List<XmlNode> movementSwitch = modelProperty.getChildren();
/*     */         
/* 307 */         if (movementSwitch != null)
/*     */         {
/* 309 */           for (XmlNode movementSwitchProperty : movementSwitch) {
/*     */             
/* 311 */             if (movementSwitchProperty.getName().equalsIgnoreCase("switchToRunSpeed")) {
/*     */               
/* 313 */               float switchToRunAnim = Float.parseFloat(movementSwitchProperty.getText());
/*     */ 
/*     */               
/* 316 */               float realResult = switchToRunAnim / 60.0F / 60.0F / 24.0F * 1000.0F;
/* 317 */               colladaModel.setSwitchToRunSpeed(realResult); continue;
/*     */             } 
/* 319 */             if (movementSwitchProperty.getName().equalsIgnoreCase("switchToWalkSpeed"))
/*     */             {
/* 321 */               float switchToWalkAnim = Float.parseFloat(movementSwitchProperty.getText());
/*     */               
/* 323 */               float realResult = switchToWalkAnim / 60.0F / 60.0F / 24.0F * 1000.0F;
/* 324 */               colladaModel.setSwitchToWalkSpeed(realResult);
/*     */             }
/*     */           
/*     */           } 
/*     */         }
/* 329 */       } else if (modelPropertyName.equals("maxMovementAnimationSpeed")) {
/*     */         
/* 331 */         float maxMovementAnimationSpeed = Float.parseFloat(modelProperty.getText());
/*     */         
/* 333 */         float realResult = maxMovementAnimationSpeed / 60.0F / 60.0F / 24.0F * 1000.0F;
/* 334 */         colladaModel.setMaxMovementAnimationSpeed(realResult);
/*     */       }
/* 336 */       else if (modelPropertyName.equalsIgnoreCase("cantBeBaked")) {
/*     */         
/* 338 */         boolean cantBeBaked = Boolean.parseBoolean(modelProperty.getText());
/* 339 */         colladaModel.setCantBeBaked(cantBeBaked);
/*     */       }
/* 341 */       else if (modelPropertyName.equals("useWindRotation")) {
/*     */         
/* 343 */         colladaModel.setUseWindAsRotation(true);
/*     */       }
/* 345 */       else if (modelPropertyName.equals("lod1")) {
/*     */         
/* 347 */         float lod = Float.parseFloat(modelProperty.getText());
/* 348 */         colladaModel.setLod1Switch(lod);
/*     */ 
/*     */         
/* 351 */         if (colladaModel.getLod2Switch() < lod)
/*     */         {
/* 353 */           colladaModel.setLod2Switch(lod + 0.1F);
/*     */         }
/*     */         
/* 356 */         if (colladaModel.getLod3Switch() < lod)
/*     */         {
/* 358 */           colladaModel.setLod3Switch(lod + 0.11F);
/*     */         }
/*     */       }
/* 361 */       else if (modelPropertyName.equals("lod2")) {
/*     */         
/* 363 */         float lod = Float.parseFloat(modelProperty.getText());
/* 364 */         colladaModel.setLod2Switch(lod);
/*     */ 
/*     */         
/* 367 */         if (colladaModel.getLod3Switch() < lod)
/*     */         {
/* 369 */           colladaModel.setLod3Switch(lod + 0.1F);
/*     */         }
/*     */       }
/* 372 */       else if (modelPropertyName.equals("lod3")) {
/*     */         
/* 374 */         float lod = Float.parseFloat(modelProperty.getText());
/* 375 */         colladaModel.setLod3Switch(lod);
/*     */       }
/* 377 */       else if (modelPropertyName.equals("scale")) {
/*     */         
/* 379 */         float scale = Float.parseFloat(modelProperty.getText());
/* 380 */         colladaModel.setOffsetScale(scale);
/*     */       }
/* 382 */       else if (modelPropertyName.equals("mask")) {
/*     */         
/* 384 */         loadMasking(colladaModel, modelProperty);
/*     */       }
/* 386 */       else if (modelPropertyName.equals("meshMask")) {
/*     */         
/* 388 */         loadMeshMasking(colladaModel, modelProperty);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static void loadAnimationProperties(ColladaModel colladaModel, XmlNode animationPropertiestRootNode) {
/* 397 */     List<XmlNode> animationProperties = animationPropertiestRootNode.getChildren();
/* 398 */     for (int i = 0; i < animationProperties.size(); i++) {
/*     */       
/* 400 */       XmlNode animation = animationProperties.get(i);
/* 401 */       String animationName = animation.getName();
/*     */       
/* 403 */       List<XmlNode> animationChildProperties = animation.getChildren();
/* 404 */       for (int j = 0; j < animationChildProperties.size(); j++) {
/*     */         
/* 406 */         XmlNode animationChildProperty = animationChildProperties.get(j);
/* 407 */         String animationChildPropertyName = animationChildProperty.getName();
/*     */         
/* 409 */         if (animationChildPropertyName.equalsIgnoreCase("idleRandom")) {
/*     */           
/* 411 */           int idleRandom = Integer.parseInt(animationChildProperty.getText());
/*     */           
/* 413 */           if (colladaModel.getColladaAnimation(animationName) != null)
/*     */           {
/* 415 */             colladaModel.getColladaAnimation(animationName).setIdleRandomNumber(idleRandom);
/*     */           }
/*     */         }
/* 418 */         else if (animationChildPropertyName.equalsIgnoreCase("effect")) {
/*     */           
/* 420 */           List<XmlNode> effects = animationChildProperty.getChildren();
/* 421 */           if (effects != null)
/*     */           {
/* 423 */             int size = effects.size();
/* 424 */             ColladaAnimationEffect[] effectList = new ColladaAnimationEffect[size];
/* 425 */             int count = 0;
/*     */             
/* 427 */             for (XmlNode effect : effects) {
/*     */               
/* 429 */               String effectName = effect.getName();
/*     */ 
/*     */               
/* 432 */               String nullName = (effect.getFirst("nullName") != null) ? effect.getFirst("nullName").getText() : "";
/*     */ 
/*     */               
/* 435 */               float time = (effect.getFirst("time") != null) ? Float.parseFloat(effect.getFirst("time").getText()) : 0.0F;
/*     */               
/* 437 */               effectList[count] = new ColladaAnimationEffect(new CustomParticleEffect(null, effectName, nullName), time);
/*     */ 
/*     */               
/* 440 */               count++;
/*     */             } 
/*     */             
/* 443 */             if (colladaModel.getColladaAnimation(animationName) != null)
/*     */             {
/* 445 */               colladaModel.getColladaAnimation(animationName).setEffect(effectList);
/*     */             }
/*     */           }
/*     */         
/* 449 */         } else if (animationChildPropertyName.equalsIgnoreCase("addToPeriodic")) {
/*     */           
/* 451 */           if (colladaModel.getColladaAnimation(animationName) != null)
/*     */           {
/* 453 */             colladaModel.getColladaAnimation(animationName).addToModel();
/* 454 */             colladaModel.getColladaAnimation(animationName).setPeriodic(true);
/*     */           }
/*     */         
/* 457 */         } else if (animationChildPropertyName.equalsIgnoreCase("isLooping")) {
/*     */           
/* 459 */           setLoopingProperties(colladaModel, animationName, animationChildProperty.getChildren());
/*     */         }
/* 461 */         else if (animationChildPropertyName.equalsIgnoreCase("blending")) {
/*     */           
/* 463 */           setBlendingProperties(colladaModel, animationName, animationChildProperty.getChildren());
/*     */         }
/* 465 */         else if (animationChildPropertyName.equalsIgnoreCase("animatePitchRoll")) {
/*     */           
/* 467 */           if (colladaModel.getColladaAnimation(animationName) != null)
/*     */           {
/* 469 */             colladaModel.getColladaAnimation(animationName).setAnimatePitchRoll(true);
/*     */           }
/*     */         }
/* 472 */         else if (animationChildPropertyName.equalsIgnoreCase("notShowEquipment")) {
/*     */           
/* 474 */           if (colladaModel.getColladaAnimation(animationName) != null)
/*     */           {
/* 476 */             colladaModel.getColladaAnimation(animationName).setShowEquipmentInHands(false);
/*     */           }
/*     */         }
/* 479 */         else if (animationChildPropertyName.equals("animationsoundlength")) {
/*     */           
/* 481 */           float animationSoundLength = Float.parseFloat(animationChildProperty.getText());
/* 482 */           if (colladaModel.getColladaAnimation(animationName) != null)
/*     */           {
/* 484 */             colladaModel.getColladaAnimation(animationName).setAnimationSoundLength(animationSoundLength);
/*     */           }
/*     */         }
/* 487 */         else if (animationChildPropertyName.equals("whenToPlayAnimationSound")) {
/*     */           
/* 489 */           int whenToPlayAnimationSound = Integer.parseInt(animationChildProperty.getText());
/* 490 */           if (colladaModel.getColladaAnimation(animationName) != null)
/*     */           {
/* 492 */             colladaModel.getColladaAnimation(animationName).setWhenToPlayAnimationSound(whenToPlayAnimationSound);
/*     */           }
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static void setLoopingProperties(ColladaModel colladaModel, String animationName, List<XmlNode> loopingProperties) {
/* 502 */     if (loopingProperties != null) {
/*     */       
/* 504 */       float loopStart = 0.0F;
/* 505 */       float loopEnd = 0.0F;
/* 506 */       for (XmlNode loopingProperty : loopingProperties) {
/*     */         
/* 508 */         if (loopingProperty.getName().equalsIgnoreCase("loopStart")) {
/*     */           
/* 510 */           loopStart = Float.parseFloat(loopingProperty.getText()); continue;
/*     */         } 
/* 512 */         if (loopingProperty.getName().equalsIgnoreCase("loopEnd"))
/*     */         {
/* 514 */           loopEnd = Float.parseFloat(loopingProperty.getText());
/*     */         }
/*     */       } 
/*     */       
/* 518 */       if (colladaModel.getColladaAnimation(animationName) != null)
/*     */       {
/* 520 */         colladaModel.getColladaAnimation(animationName).setLoopingProperties(true, loopStart, loopEnd);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static void setBlendingProperties(ColladaModel colladaModel, String animationName, List<XmlNode> blendingProperties) {
/* 528 */     if (blendingProperties != null) {
/*     */       
/* 530 */       float blendIn = 0.0F;
/* 531 */       float blendOut = 0.0F;
/*     */       
/* 533 */       for (XmlNode blendingProperty : blendingProperties) {
/*     */         
/* 535 */         if (blendingProperty.getName().equalsIgnoreCase("blendIn")) {
/*     */           
/* 537 */           blendIn = Float.parseFloat(blendingProperty.getText()); continue;
/*     */         } 
/* 539 */         if (blendingProperty.getName().equalsIgnoreCase("blendOut"))
/*     */         {
/* 541 */           blendOut = Float.parseFloat(blendingProperty.getText());
/*     */         }
/*     */       } 
/*     */       
/* 545 */       if (colladaModel.getColladaAnimation(animationName) != null) {
/*     */         
/* 547 */         colladaModel.getColladaAnimation(animationName).setBlendIn(blendIn);
/* 548 */         colladaModel.getColladaAnimation(animationName).setBlendOut(blendOut);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private static void loadCustomEffects(ColladaModel colladaModel, XmlNode effectPropertiestRootNode) {
/* 555 */     List<XmlNode> effects = effectPropertiestRootNode.getChildren();
/* 556 */     for (int i = 0; i < effects.size(); i++) {
/*     */       
/* 558 */       XmlNode effect = effects.get(i);
/* 559 */       String effectName = effect.getName();
/*     */       
/* 561 */       String nullName = "";
/* 562 */       List<XmlNode> effectProperies = effect.getChildren();
/* 563 */       for (int j = 0; j < effectProperies.size(); j++) {
/*     */         
/* 565 */         if (((XmlNode)effectProperies.get(j)).getName().equalsIgnoreCase("nullName"))
/*     */         {
/* 567 */           nullName = ((XmlNode)effectProperies.get(j)).getText();
/*     */         }
/*     */       } 
/*     */       
/* 571 */       CustomParticleEffect customEffect = new CustomParticleEffect(null, effectName, nullName);
/* 572 */       colladaModel.customParticleEffectList.add(customEffect);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private static void loadSubSelection(ColladaModel colladaModel, XmlNode subSelectionPropertiestRootNode) {
/* 578 */     colladaModel.subSelectionProperties = new HashMap<>();
/*     */     
/* 580 */     List<XmlNode> subSelectionlist = subSelectionPropertiestRootNode.getChildren();
/* 581 */     for (int i = 0; i < subSelectionlist.size(); i++) {
/*     */       
/* 583 */       XmlNode subSelection = subSelectionlist.get(i);
/* 584 */       String subSelectionName = subSelection.getName();
/* 585 */       int direction = (subSelection.getFirst("direction") != null) ? Integer.parseInt(subSelection.getFirst("direction").getText()) : -1;
/*     */       
/* 587 */       colladaModel.subSelectionProperties.put(subSelectionName, Integer.valueOf(direction));
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void loadMaps(ColladaModel colladaModel, XmlNode mapsRootNode) {
/* 592 */     List<XmlNode> mapslist = mapsRootNode.getChildren();
/* 593 */     for (int i = 0; i < mapslist.size(); i++) {
/*     */       
/* 595 */       XmlNode property = mapslist.get(i);
/* 596 */       String textureName = property.getName();
/* 597 */       String normalmapName = ((XmlNode)property.getChildren().get(0)).getText();
/* 598 */       colladaModel.normalmaps.put(textureName, normalmapName);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void loadMasking(ColladaModel colladaModel, XmlNode masking) {
/* 603 */     colladaModel.mask = masking.getText();
/*     */   }
/*     */ 
/*     */   
/*     */   private static void loadMeshMasking(ColladaModel colladaModel, XmlNode masking) {
/* 608 */     String meshName = null;
/* 609 */     String maskName = null;
/* 610 */     for (XmlNode node : masking.getChildren()) {
/*     */       
/* 612 */       if (node.getName().equals("mesh")) {
/* 613 */         meshName = node.getText(); continue;
/* 614 */       }  if (node.getName().equals("mask")) {
/* 615 */         maskName = node.getText();
/*     */       }
/*     */     } 
/* 618 */     colladaModel.meshMasks.put(meshName, maskName);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static String removeStringUpToChar(String inValue, int charToRemove) {
/*     */     String outValue;
/* 629 */     int lastChar = inValue.lastIndexOf(charToRemove);
/*     */ 
/*     */     
/* 632 */     if (lastChar != -1 && lastChar + 1 <= inValue.length()) {
/*     */       
/* 634 */       outValue = inValue.substring(lastChar + 1);
/*     */     }
/*     */     else {
/*     */       
/* 638 */       outValue = inValue;
/*     */     } 
/*     */     
/* 641 */     return outValue;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static String removeStringFromChar(String inValue, int charToRemove) {
/*     */     String outValue;
/* 652 */     int lastChar = inValue.lastIndexOf(charToRemove);
/*     */ 
/*     */     
/* 655 */     if (lastChar != -1) {
/*     */       
/* 657 */       outValue = inValue.substring(0, lastChar);
/*     */     }
/*     */     else {
/*     */       
/* 661 */       outValue = inValue;
/*     */     } 
/*     */     
/* 664 */     return outValue;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\model\collada\ColladaPropertiesXml.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */