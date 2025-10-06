/*      */ package com.wurmonline.client.renderer.model.collada.importer;
/*      */ 
/*      */ import com.wurmonline.client.options.Options;
/*      */ import com.wurmonline.client.renderer.effects.CustomParticleEffect;
/*      */ import com.wurmonline.client.renderer.model.ModelDataBounds;
/*      */ import com.wurmonline.client.renderer.model.collada.animation.ColladaAnimation;
/*      */ import com.wurmonline.client.renderer.model.collada.animation.InverseKinematicsChain;
/*      */ import com.wurmonline.client.renderer.model.collada.animation.Joint;
/*      */ import com.wurmonline.client.renderer.model.collada.material.ColladaMaterial;
/*      */ import com.wurmonline.client.renderer.model.collada.math.Matrix4f;
/*      */ import com.wurmonline.client.renderer.model.collada.math.Quaternion;
/*      */ import com.wurmonline.client.renderer.model.collada.util.Util;
/*      */ import com.wurmonline.client.timing.IFloat;
/*      */ import com.wurmonline.math.Vector;
/*      */ import com.wurmonline.math.Vector3f;
/*      */ import java.util.ArrayList;
/*      */ import java.util.Arrays;
/*      */ import java.util.HashMap;
/*      */ import java.util.List;
/*      */ import java.util.Map;
/*      */ import java.util.concurrent.ConcurrentHashMap;
/*      */ import java.util.concurrent.ConcurrentLinkedQueue;
/*      */ import java.util.logging.Level;
/*      */ import java.util.logging.Logger;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public final class ColladaModel
/*      */ {
/*      */   private final String url;
/*   33 */   private static final Logger logger = Logger.getLogger(ColladaModel.class.getName());
/*      */   
/*      */   private ColladaGeometry[] geometryList;
/*      */   
/*      */   private Map<String, ColladaAnimation> animations;
/*      */   
/*      */   private boolean hasAnimation = false;
/*      */   
/*      */   private final Map<String, Joint> joints;
/*      */   
/*      */   private Joint[] jointsByIndex;
/*      */   
/*      */   private String[] jointIds;
/*      */   
/*      */   private final List<InverseKinematicsChain> chainList;
/*      */   
/*      */   private final List<String> chainNameList;
/*      */   
/*      */   private String rootJointName;
/*      */   
/*      */   private boolean hasSkeleton;
/*      */   
/*      */   private final Vector3f modelrotation;
/*      */   
/*      */   private final List<NullAttachment> nullAttachmentList;
/*      */   
/*      */   private boolean updateSkinning = false;
/*      */   
/*   61 */   private static final Map<Integer, Float> ALREADY_UPDATED = new HashMap<>();
/*      */   
/*   63 */   private float animationTimeSinceUpdate = 0.0F;
/*      */ 
/*      */   
/*      */   private ConcurrentLinkedQueue<ColladaAnimation> currentAnimation;
/*      */ 
/*      */   
/*      */   private int numberOfExtraIdleAnimations;
/*      */ 
/*      */   
/*   72 */   private ColladaAnimation[] bodyAnimation = new ColladaAnimation[3];
/*   73 */   private ColladaAnimation[] legsAnimation = new ColladaAnimation[3];
/*      */   
/*      */   private float bodyBlendingFraction;
/*      */   
/*      */   private float legsBlendingFraction;
/*   78 */   private float cameraFraction = 0.0F;
/*      */ 
/*      */   
/*      */   private ColladaAnimation queuedAnimation;
/*      */ 
/*      */   
/*      */   private final Map<String, ColladaOffset> modelsOffsetToNullList;
/*      */ 
/*      */   
/*      */   private float rootVectorLength;
/*      */   
/*   89 */   private float swimHeight = -1.45F;
/*      */   
/*   91 */   private IFloat legRotation = new IFloat(0.0F);
/*      */   
/*   93 */   private IFloat torsoRotation = new IFloat(0.0F);
/*      */   
/*      */   public final List<CustomParticleEffect> customParticleEffectList;
/*      */   
/*      */   public Map<String, Integer> subSelectionProperties;
/*      */   
/*   99 */   public Map<String, String> normalmaps = new HashMap<>();
/*      */   
/*      */   public String mask;
/*  102 */   public Map<String, String> meshMasks = new HashMap<>();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private boolean canHaveMountItems;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private boolean useWindAsRotation;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private boolean notStaticData;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private float moveAnimationSpeedModifier;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private boolean shouldNotRotateIfMounted = false;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private float switchToRunSpeed;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private float switchToWalkSpeed;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private float maxMovementAnimationSpeed;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private boolean cantBeBaked;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private float lod1Switch;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private float lod2Switch;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private float lod3Switch;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private float offsetScale;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   final Vector nullScale;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private float[] newRot;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private final Quaternion quaternion;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   final Vector nullRotation;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void optimize() {
/*  276 */     for (ColladaGeometry geometry : getGeometryArray()) {
/*      */       
/*  278 */       for (TriangleMesh mesh : geometry.getTriangleMeshArray())
/*      */       {
/*  280 */         mesh.optimize();
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void addColladaAnimation(String name, ColladaAnimation aAnimation) {
/*  293 */     if (name == null || aAnimation == null)
/*      */       return; 
/*  295 */     if (this.animations == null)
/*  296 */       this.animations = new ConcurrentHashMap<>(); 
/*  297 */     this.animations.put(name, aAnimation);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public ColladaAnimation getColladaAnimation(String name) {
/*  307 */     if (this.animations == null)
/*  308 */       return null; 
/*  309 */     return this.animations.get(name);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public ColladaAnimation getColladaAnimationRemoveBackwards(String name) {
/*  319 */     if (this.animations == null) {
/*  320 */       return null;
/*      */     }
/*  322 */     String test = name;
/*  323 */     while (!this.animations.containsKey(test)) {
/*      */       
/*  325 */       int dotId = test.lastIndexOf('.');
/*  326 */       if (dotId != -1)
/*      */       {
/*  328 */         test = test.substring(0, dotId);
/*      */       }
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  336 */     return this.animations.get(test);
/*      */   }
/*      */ 
/*      */   
/*      */   public Map<String, ColladaAnimation> getColladaAnimationList() {
/*  341 */     return this.animations;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void update() {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void unloadBuffers() {
/*  355 */     for (ColladaGeometry geom : this.geometryList) {
/*      */       
/*  357 */       for (TriangleMesh mesh : geom.getTriangleMeshArray())
/*      */       {
/*  359 */         mesh.destroy();
/*      */       }
/*  361 */       geom.setTriangleMeshArray(null);
/*      */     } 
/*  363 */     this.geometryList = null;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setDefaultMaterials() {
/*  368 */     for (ColladaGeometry geometry : getGeometryArray()) {
/*      */       
/*  370 */       for (TriangleMesh mesh : geometry.getTriangleMeshArray()) {
/*      */         
/*  372 */         if (isMasked()) {
/*  373 */           mesh.setMaskedMaterial();
/*      */         } else {
/*  375 */           mesh.setDefaultMaterial();
/*      */         } 
/*      */       } 
/*      */     } 
/*      */   }
/*      */   
/*      */   public final String getUrl() {
/*  382 */     return this.url;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean replaceTexture(String meshName, String newTexture, boolean contains) {
/*  387 */     if (this.geometryList != null)
/*      */     {
/*  389 */       for (int i = 0; i < this.geometryList.length; i++) {
/*      */         
/*  391 */         for (int j = 0; j < (this.geometryList[i].getTriangleMeshArray()).length; j++) {
/*      */           
/*  393 */           boolean haveMesh = false;
/*  394 */           if (contains) {
/*      */             
/*  396 */             if (this.geometryList[i].getTriangleMeshArray()[j].getName().contains(meshName))
/*      */             {
/*  398 */               haveMesh = true;
/*      */             
/*      */             }
/*      */           
/*      */           }
/*  403 */           else if (this.geometryList[i].getTriangleMeshArray()[j].getName().equals(meshName)) {
/*      */             
/*  405 */             haveMesh = true;
/*      */           } 
/*      */ 
/*      */           
/*  409 */           if (haveMesh) {
/*      */             
/*  411 */             ColladaMaterial material = this.geometryList[i].getTriangleMeshArray()[j].getColladaMaterial();
/*  412 */             if (material != null) {
/*      */               
/*  414 */               material.setTextureName(newTexture);
/*      */             }
/*      */             else {
/*      */               
/*  418 */               logger.log(Level.WARNING, "The Mesh: " + meshName + " dosent have a Material");
/*      */             } 
/*  420 */             return true;
/*      */           } 
/*      */         } 
/*      */       } 
/*      */     }
/*  425 */     logger.log(Level.WARNING, "Could not find the Mesh: " + meshName);
/*  426 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean hasAnimation() {
/*  436 */     return this.hasAnimation;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setHasAnimation(boolean aHasAnimation) {
/*  447 */     this.hasAnimation = aHasAnimation;
/*      */   }
/*      */ 
/*      */   
/*      */   public Joint getJoint(String jointName) {
/*  452 */     return this.joints.get(jointName);
/*      */   }
/*      */ 
/*      */   
/*      */   public void addJoint(Joint joint) {
/*  457 */     this.joints.put(joint.getName(), joint);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Map<String, Joint> getJoints() {
/*  471 */     return this.joints;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setJointByIndex(Joint joint, short index) {
/*  476 */     if (this.jointsByIndex == null)
/*  477 */       this.jointsByIndex = new Joint[this.joints.size()]; 
/*  478 */     this.jointsByIndex[index] = joint;
/*      */   }
/*      */ 
/*      */   
/*      */   public final Joint[] getJointByIndexArr() {
/*  483 */     return this.jointsByIndex;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String[] getJointIds() {
/*  497 */     return this.jointIds;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setJointIds(String[] aJointIds) {
/*  509 */     if (this.jointIds == null) {
/*      */       
/*  511 */       this.jointIds = aJointIds;
/*      */     }
/*      */     else {
/*      */       
/*  515 */       for (String string : aJointIds) {
/*      */         
/*  517 */         boolean add = true;
/*  518 */         for (String string1 : this.jointIds) {
/*      */           
/*  520 */           if (string.equals(string1)) {
/*      */             
/*  522 */             add = false;
/*      */             
/*      */             break;
/*      */           } 
/*      */         } 
/*  527 */         if (add) {
/*      */           
/*  529 */           String[] newJoints = Arrays.<String>copyOf(this.jointIds, this.jointIds.length + 1);
/*  530 */           newJoints[newJoints.length - 1] = string;
/*  531 */           this.jointIds = newJoints;
/*      */         } 
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   void addChainToList(InverseKinematicsChain aChainToAdd) {
/*  543 */     if (aChainToAdd != null)
/*      */     {
/*  545 */       this.chainList.add(aChainToAdd);
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   int getChainListSize() {
/*  556 */     return this.chainList.size();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   void addChainNameToList(String aChainNameToAdd) {
/*  564 */     if (aChainNameToAdd != null)
/*      */     {
/*  566 */       this.chainNameList.add(aChainNameToAdd);
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   String getChainNameFromList(int index) {
/*  580 */     return this.chainNameList.get(index);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   int getChainNameListSize() {
/*  590 */     return this.chainNameList.size();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getRootJointName() {
/*  600 */     return this.rootJointName;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setRootJointName(String aRootJointName) {
/*  611 */     this.rootJointName = aRootJointName;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   boolean hasSkeleton() {
/*  621 */     return this.hasSkeleton;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setHasSkeleton(boolean aHasSkeleton) {
/*  632 */     this.hasSkeleton = aHasSkeleton;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setTransformation(Joint joint, float angle, Util.Axle axle, boolean inverseKinematics) {
/*  648 */     if (angle == 0.0F) {
/*      */       return;
/*      */     }
/*      */ 
/*      */     
/*  653 */     ALREADY_UPDATED.clear();
/*      */     
/*  655 */     Quaternion rotation = new Quaternion(0.0F, 0.0F, 0.0F, 1.0F);
/*  656 */     if (axle == Util.Axle.X_AXLE) {
/*      */       
/*  658 */       if (inverseKinematics)
/*  659 */         joint.setRotationX(joint.getRotationX() + angle); 
/*  660 */       rotation.x = (float)Math.toRadians(angle);
/*      */     }
/*  662 */     else if (axle == Util.Axle.Y_AXLE) {
/*      */       
/*  664 */       if (inverseKinematics)
/*  665 */         joint.setRotationY(joint.getRotationY() + angle); 
/*  666 */       rotation.y = (float)Math.toRadians(angle);
/*      */     }
/*  668 */     else if (axle == Util.Axle.Z_AXLE) {
/*      */       
/*  670 */       if (inverseKinematics)
/*  671 */         joint.setRotationZ(joint.getRotationZ() + angle); 
/*  672 */       rotation.z = (float)Math.toRadians(angle);
/*      */     } 
/*      */     
/*  675 */     joint.getBindMatrix().setRotationQuaternion(rotation);
/*      */     
/*  677 */     joint.setUpdateJoint(true);
/*  678 */     if (joint.getChildList() != null)
/*      */     {
/*  680 */       for (Joint childJoint : joint.getChildList()) {
/*      */         
/*  682 */         if (childJoint != null);
/*      */       } 
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean hasNull(String nullIdentifier) {
/*  764 */     if (this.jointIds != null)
/*      */     {
/*  766 */       for (int i = 0; i < this.jointIds.length; i++) {
/*      */         
/*  768 */         if (((Joint)this.joints.get(this.jointIds[i])).getName().equalsIgnoreCase(nullIdentifier))
/*      */         {
/*  770 */           return true;
/*      */         }
/*      */       } 
/*      */     }
/*  774 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int getNullId(String nullIdentifier) {
/*  784 */     if (this.jointIds != null)
/*      */     {
/*  786 */       for (int i = 0; i < this.jointIds.length; i++) {
/*      */         
/*  788 */         if (((Joint)this.joints.get(this.jointIds[i])).getName().equalsIgnoreCase(nullIdentifier))
/*      */         {
/*  790 */           return i;
/*      */         }
/*      */       } 
/*      */     }
/*      */     
/*  795 */     return -1;
/*      */   }
/*      */ 
/*      */   
/*      */   public void attachToNull(String nullIdentifier, ColladaModel model) {
/*  800 */     for (NullAttachment nullAttachment : this.nullAttachmentList) {
/*      */       
/*  802 */       if (nullAttachment.getModel() == model) {
/*      */         
/*  804 */         logger.warning("Cant add same model to more then one nullIdentifier");
/*      */         
/*      */         return;
/*      */       } 
/*      */     } 
/*  809 */     for (int i = 0; i < this.joints.size(); i++) {
/*      */       
/*  811 */       Joint joint = this.joints.get(this.jointIds[i]);
/*  812 */       if (joint.getName().equals(nullIdentifier)) {
/*      */         
/*  814 */         this.nullAttachmentList.add(new NullAttachment(joint.getName(), model));
/*      */         return;
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public Vector getNullAttachmentOffset(String nullIdentifier, Vector result) {
/*  822 */     result.reset();
/*      */     
/*  824 */     boolean set = false;
/*  825 */     for (int i = 0; i < this.joints.size(); i++) {
/*      */       
/*  827 */       Joint joint = this.joints.get(this.jointIds[i]);
/*  828 */       if (joint.getName().equalsIgnoreCase(nullIdentifier)) {
/*      */         
/*  830 */         Matrix4f matrix = joint.getBindMatrix();
/*  831 */         result.vector[0] = matrix.m03;
/*  832 */         result.vector[1] = matrix.m13;
/*  833 */         result.vector[2] = matrix.m23;
/*  834 */         set = true;
/*      */         
/*      */         break;
/*      */       } 
/*      */     } 
/*  839 */     if ("genericEffect".equals(nullIdentifier) && !set) {
/*      */       
/*  841 */       result.vector[0] = 0.0F;
/*  842 */       result.vector[1] = 0.5F;
/*  843 */       result.vector[2] = 0.0F;
/*      */     } 
/*      */     
/*  846 */     return result;
/*      */   }
/*      */ 
/*      */   
/*      */   public Vector getOriginalNullAttachmentOffset(String nullIdentifier, Vector result) {
/*  851 */     result.reset();
/*      */     
/*  853 */     boolean set = false;
/*  854 */     for (int i = 0; i < this.joints.size(); i++) {
/*      */       
/*  856 */       Joint joint = this.joints.get(this.jointIds[i]);
/*  857 */       if (joint.getName().equalsIgnoreCase(nullIdentifier)) {
/*      */         
/*  859 */         Matrix4f matrix = joint.getOriginalBindMatrix();
/*  860 */         result.vector[0] = matrix.m03;
/*  861 */         result.vector[1] = matrix.m13;
/*  862 */         result.vector[2] = matrix.m23;
/*  863 */         set = true;
/*      */         
/*      */         break;
/*      */       } 
/*      */     } 
/*  868 */     if ("genericEffect".equals(nullIdentifier) && !set) {
/*      */       
/*  870 */       result.vector[0] = 0.0F;
/*  871 */       result.vector[1] = 0.5F;
/*  872 */       result.vector[2] = 0.0F;
/*      */     } 
/*      */     
/*  875 */     return result;
/*      */   }
/*      */ 
/*      */   
/*      */   public Vector getNullAttachmentOffset(int id, Vector result) {
/*  880 */     result.reset();
/*      */     
/*  882 */     if (id >= 0 && id < this.jointIds.length) {
/*      */       
/*  884 */       Joint joint = this.joints.get(this.jointIds[id]);
/*      */       
/*  886 */       Matrix4f matrix = joint.getBindMatrix();
/*  887 */       result.vector[0] = matrix.m03;
/*  888 */       result.vector[1] = matrix.m13;
/*  889 */       result.vector[2] = matrix.m23;
/*      */     } 
/*      */     
/*  892 */     return result;
/*      */   }
/*      */   
/*  895 */   public ColladaModel(String loadUrl) { this.nullScale = new Vector(1.0F, 1.0F, 1.0F);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  917 */     this.newRot = new float[3];
/*  918 */     this.quaternion = new Quaternion();
/*  919 */     this.nullRotation = new Vector(); this.url = loadUrl; this.joints = new ConcurrentHashMap<>(); this.hasSkeleton = false; this.modelrotation = new Vector3f(); this.nullAttachmentList = new ArrayList<>(); this.chainList = new ArrayList<>(); this.chainNameList = new ArrayList<>(); this.modelsOffsetToNullList = new HashMap<>(); this.rootVectorLength = 1.0F; this.swimHeight = -1.45F; this.customParticleEffectList = new ArrayList<>(); this.canHaveMountItems = false; this.useWindAsRotation = false; this.notStaticData = false; this.numberOfExtraIdleAnimations = 0; this.shouldNotRotateIfMounted = false; this.switchToRunSpeed = 0.16F; this.switchToWalkSpeed = 0.1F; this.maxMovementAnimationSpeed = -1.0F; this.cantBeBaked = true; this.lod1Switch = 8.0F; this.lod2Switch = 20.0F; this.lod3Switch = 40.0F; this.offsetScale = 0.0F; } public ColladaModel(ColladaModel model) { this.nullScale = new Vector(1.0F, 1.0F, 1.0F); this.newRot = new float[3]; this.quaternion = new Quaternion(); this.nullRotation = new Vector(); this.url = model.getUrl(); if (model.geometryList != null) { this.geometryList = new ColladaGeometry[model.geometryList.length]; for (int x = 0; x < model.geometryList.length; x++) this.geometryList[x] = new ColladaGeometry(model.geometryList[x]);  }  this.joints = new ConcurrentHashMap<>(); for (Map.Entry<String, Joint> j : model.joints.entrySet()) { Joint newj = new Joint(j.getValue()); newj.setBoneIndex(((Joint)j.getValue()).getBoneIndex()); this.joints.put(j.getKey(), newj); }  for (Map.Entry<String, Joint> j : model.joints.entrySet()) { Joint joint = this.joints.get(j.getKey()); joint.copyChilds(j.getValue(), this); joint.copyParent(j.getValue(), this); setJointByIndex(joint, joint.getBoneIndex()); }  if (model.animations != null && model.animations.size() > 0) { Map<String, ColladaAnimation> animationCopy = new ConcurrentHashMap<>(); for (Map.Entry<String, ColladaAnimation> entry : model.animations.entrySet()) { if (entry.getValue() != null) animationCopy.put(entry.getKey(), new ColladaAnimation(entry.getValue(), this));  }  this.animations = animationCopy; }  this.hasAnimation = model.hasAnimation; this.jointIds = model.jointIds; this.chainList = new ArrayList<>(); this.chainNameList = model.chainNameList; this.rootJointName = model.rootJointName; this.hasSkeleton = model.hasSkeleton; if (model.modelrotation != null) { this.modelrotation = new Vector3f(model.modelrotation); } else { this.modelrotation = new Vector3f(); }  if (model.modelsOffsetToNullList != null) { this.modelsOffsetToNullList = model.modelsOffsetToNullList; } else { this.modelsOffsetToNullList = new HashMap<>(); }  this.nullAttachmentList = new ArrayList<>(); this.rootVectorLength = model.rootVectorLength; this.swimHeight = model.swimHeight; this.customParticleEffectList = new ArrayList<>(); if (model.customParticleEffectList != null) for (CustomParticleEffect oldEffect : model.customParticleEffectList)
/*      */         this.customParticleEffectList.add(new CustomParticleEffect(oldEffect.getWorld(), oldEffect.getName(), oldEffect.getNullName()));   if (model.subSelectionProperties != null)
/*      */       this.subSelectionProperties = model.subSelectionProperties;  this.canHaveMountItems = model.canHaveMountItems; this.useWindAsRotation = model.useWindAsRotation; this.notStaticData = model.notStaticData; this.numberOfExtraIdleAnimations = model.numberOfExtraIdleAnimations; this.shouldNotRotateIfMounted = model.shouldNotRotateIfMounted; this.moveAnimationSpeedModifier = model.moveAnimationSpeedModifier; this.switchToRunSpeed = model.switchToRunSpeed; this.switchToWalkSpeed = model.switchToWalkSpeed; this.maxMovementAnimationSpeed = model.maxMovementAnimationSpeed; for (ColladaGeometry geometry : getGeometryArray()) { for (TriangleMesh mesh : geometry.getTriangleMeshArray())
/*  922 */         mesh.setBones(getJointByIndexArr());  }  this.cantBeBaked = model.cantBeBaked; this.lod1Switch = model.lod1Switch; this.lod2Switch = model.lod2Switch; this.lod3Switch = model.lod3Switch; this.offsetScale = model.offsetScale; this.mask = model.mask; this.meshMasks = model.meshMasks; } public Vector getNullRotation(String nullIdentifier) { this.nullRotation.reset();
/*      */     
/*  924 */     for (int i = 0; i < this.joints.size(); i++) {
/*      */       
/*  926 */       Joint joint = this.joints.get(this.jointIds[i]);
/*  927 */       if (joint.getName().equals(nullIdentifier)) {
/*      */         
/*  929 */         joint.getBindMatrix().toRotationQuat(this.quaternion);
/*      */         
/*  931 */         this.newRot = this.quaternion.toAngles(this.newRot);
/*  932 */         this.nullRotation.vector[0] = (float)Math.toDegrees(this.newRot[0]);
/*  933 */         this.nullRotation.vector[1] = (float)Math.toDegrees(this.newRot[1]);
/*  934 */         this.nullRotation.vector[2] = (float)Math.toDegrees(this.newRot[2]);
/*      */         
/*      */         break;
/*      */       } 
/*      */     } 
/*  939 */     return this.nullRotation; }
/*      */   public Vector getNullScale(String nullIdentifier) { this.nullScale.vector[0] = 1.0F; this.nullScale.vector[1] = 1.0F; this.nullScale.vector[2] = 1.0F; for (int i = 0; i < this.joints.size(); i++) {
/*      */       Joint joint = this.joints.get(this.jointIds[i]);
/*      */       if (joint.getName().equals(nullIdentifier)) {
/*      */         this.nullScale.vector[0] = (joint.getBindMatrixScale()).x;
/*      */         this.nullScale.vector[1] = (joint.getBindMatrixScale()).y;
/*      */         this.nullScale.vector[2] = (joint.getBindMatrixScale()).z;
/*      */         break;
/*      */       } 
/*      */     } 
/*  949 */     return this.nullScale; } public Matrix4f getNullTransformation(String nullIdentifier) { for (int i = 0; i < this.joints.size(); i++) {
/*      */       
/*  951 */       Joint joint = this.joints.get(this.jointIds[i]);
/*  952 */       if (joint.getName().equals(nullIdentifier))
/*      */       {
/*  954 */         return new Matrix4f(joint.getBindMatrix());
/*      */       }
/*      */     } 
/*      */     
/*  958 */     return new Matrix4f(); }
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix4f getNullTransformation(String nullIdentifier, Matrix4f outMatrix) {
/*  963 */     outMatrix.setIdentity();
/*      */     
/*  965 */     for (int i = 0; i < this.joints.size(); i++) {
/*      */       
/*  967 */       Joint joint = this.joints.get(this.jointIds[i]);
/*  968 */       if (joint.getName().equals(nullIdentifier)) {
/*      */         
/*  970 */         outMatrix.copy(joint.getBindMatrix());
/*  971 */         return outMatrix;
/*      */       } 
/*      */     } 
/*      */     
/*  975 */     return outMatrix;
/*      */   }
/*      */ 
/*      */   
/*      */   public Matrix4f getNullTransformation(int nullIdentifier, Matrix4f outMatrix) {
/*  980 */     outMatrix.setIdentity();
/*      */     
/*  982 */     if (nullIdentifier >= 0 && nullIdentifier < this.jointIds.length) {
/*      */       
/*  984 */       Joint joint = this.joints.get(this.jointIds[nullIdentifier]);
/*  985 */       outMatrix.copy(joint.getBindMatrix());
/*  986 */       return outMatrix;
/*      */     } 
/*      */     
/*  989 */     return outMatrix;
/*      */   }
/*      */ 
/*      */   
/*      */   public Matrix4f getNullOriginalTransformation(String nullIdentifier, Matrix4f outMatrix) {
/*  994 */     outMatrix.setIdentity();
/*      */     
/*  996 */     for (int i = 0; i < this.joints.size(); i++) {
/*      */       
/*  998 */       Joint joint = this.joints.get(this.jointIds[i]);
/*  999 */       if (joint.getName().equalsIgnoreCase(nullIdentifier)) {
/*      */         
/* 1001 */         outMatrix.copy(joint.getOriginalBindMatrix());
/* 1002 */         return outMatrix;
/*      */       } 
/*      */     } 
/*      */     
/* 1006 */     return outMatrix;
/*      */   }
/*      */ 
/*      */   
/*      */   public Matrix4f getNullOriginalTransformation(int nullIdentifier, Matrix4f outMatrix) {
/* 1011 */     outMatrix.setIdentity();
/*      */     
/* 1013 */     if (nullIdentifier >= 0 && nullIdentifier < this.jointIds.length) {
/*      */       
/* 1015 */       Joint joint = this.joints.get(this.jointIds[nullIdentifier]);
/* 1016 */       outMatrix.copy(joint.getOriginalBindMatrix());
/* 1017 */       return outMatrix;
/*      */     } 
/*      */     
/* 1020 */     return outMatrix;
/*      */   }
/*      */ 
/*      */   
/*      */   public void detachFromNull(String nullIdentifier) {
/* 1025 */     for (int i = 0; i < this.nullAttachmentList.size(); i++) {
/*      */       
/* 1027 */       if (((NullAttachment)this.nullAttachmentList.get(i)).getName().equals(nullIdentifier))
/*      */       {
/* 1029 */         this.nullAttachmentList.remove(i);
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setGeometryArray(ColladaGeometry[] aGeometryList) {
/* 1042 */     this.geometryList = aGeometryList;
/*      */   }
/*      */ 
/*      */   
/*      */   public ColladaGeometry[] getGeometryArray() {
/* 1047 */     return this.geometryList;
/*      */   }
/*      */ 
/*      */   
/*      */   public void addToCurrentAnimations(ColladaAnimation animation) {
/* 1052 */     if (this.currentAnimation == null)
/*      */     {
/* 1054 */       this.currentAnimation = new ConcurrentLinkedQueue<>();
/*      */     }
/*      */     
/* 1057 */     if (animation != null && !this.currentAnimation.contains(animation))
/*      */     {
/* 1059 */       this.currentAnimation.add(animation);
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public void removeFromCurrentAnimations(ColladaAnimation animation) {
/* 1065 */     if (this.currentAnimation == null)
/*      */     {
/* 1067 */       this.currentAnimation = new ConcurrentLinkedQueue<>();
/*      */     }
/*      */     
/* 1070 */     this.currentAnimation.remove(animation);
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isCollada() {
/* 1075 */     return true;
/*      */   }
/*      */ 
/*      */   
/*      */   public ConcurrentLinkedQueue<ColladaAnimation> getCurrentAnimations() {
/* 1080 */     if (this.currentAnimation == null)
/*      */     {
/* 1082 */       this.currentAnimation = new ConcurrentLinkedQueue<>();
/*      */     }
/*      */     
/* 1085 */     return this.currentAnimation;
/*      */   }
/*      */ 
/*      */   
/*      */   public int getTotalVertices() {
/* 1090 */     int vertices = 0;
/* 1091 */     for (ColladaGeometry geometry : getGeometryArray()) {
/*      */       
/* 1093 */       for (TriangleMesh mesh : geometry.getTriangleMeshArray())
/*      */       {
/* 1095 */         vertices += mesh.getVertexCount();
/*      */       }
/*      */     } 
/* 1098 */     return vertices;
/*      */   }
/*      */ 
/*      */   
/*      */   public void addTimeSinceAnimated(float dt) {
/* 1103 */     this.animationTimeSinceUpdate += dt;
/*      */   }
/*      */ 
/*      */   
/*      */   public float getTimeSinceAnimated() {
/* 1108 */     return this.animationTimeSinceUpdate;
/*      */   }
/*      */ 
/*      */   
/*      */   public void resetTimeSinceAnimated() {
/* 1113 */     this.animationTimeSinceUpdate = 0.0F;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setUpdateSkinning(boolean updateSkinning) {
/* 1118 */     this.updateSkinning = updateSkinning;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean getUpdateSkinning() {
/* 1123 */     return this.updateSkinning;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setNumberOfExtraIdleAnimations(int numberOfExtraIdleAnimations) {
/* 1128 */     this.numberOfExtraIdleAnimations = numberOfExtraIdleAnimations;
/*      */   }
/*      */ 
/*      */   
/*      */   public int getNumberOfExtraIdleAnimations() {
/* 1133 */     return this.numberOfExtraIdleAnimations;
/*      */   }
/*      */ 
/*      */   
/*      */   public final Map<String, ColladaOffset> getModelsOffsetToNullList() {
/* 1138 */     return this.modelsOffsetToNullList;
/*      */   }
/*      */ 
/*      */   
/*      */   public void calculateRootVectorLength(Joint rootJoint) {
/* 1143 */     if (rootJoint.getOriginalBindMatrix() != null) {
/*      */       
/* 1145 */       Vector3f translation = rootJoint.getOriginalBindMatrix().toTranslationVector();
/* 1146 */       this.rootVectorLength = Math.abs(translation.y);
/*      */     }
/*      */     else {
/*      */       
/* 1150 */       this.rootVectorLength = 1.0F;
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public ModelDataBounds calculateBoundingBox() {
/* 1156 */     float resultMaxX = 0.0F;
/* 1157 */     float resultMaxY = 0.0F;
/* 1158 */     float resultMaxZ = 0.0F;
/*      */     
/* 1160 */     float resultMinX = 0.0F;
/* 1161 */     float resultMinY = 0.0F;
/* 1162 */     float resultMinZ = 0.0F;
/*      */     
/* 1164 */     for (ColladaGeometry geometry : this.geometryList) {
/*      */       
/* 1166 */       for (TriangleMesh mesh : geometry.getTriangleMeshArray()) {
/*      */         
/* 1168 */         boolean hasBoundingBoxAlredy = false;
/*      */         
/* 1170 */         if (mesh.getMeshType() == TriangleMesh.MeshType.BoundingBox) {
/*      */           
/* 1172 */           resultMaxX = 0.0F;
/* 1173 */           resultMaxY = 0.0F;
/* 1174 */           resultMaxZ = 0.0F;
/*      */           
/* 1176 */           resultMinX = 0.0F;
/* 1177 */           resultMinY = 0.0F;
/* 1178 */           resultMinZ = 0.0F;
/*      */           
/* 1180 */           hasBoundingBoxAlredy = true;
/*      */         } 
/*      */         
/* 1183 */         Vector3f translate = new Vector3f();
/* 1184 */         if (mesh.getBindmatrix() != null)
/*      */         {
/* 1186 */           if (mesh.getBindmatrix().toTranslationVector() != null)
/*      */           {
/* 1188 */             translate = mesh.getBindmatrix().toTranslationVector();
/*      */           }
/*      */         }
/*      */         
/* 1192 */         for (int i = 0; i < mesh.getVertexBuffer().capacity(); i++) {
/*      */           
/* 1194 */           float x = mesh.getVertexBuffer().get(i) + translate.x;
/* 1195 */           float y = mesh.getVertexBuffer().get(++i) + translate.y;
/* 1196 */           float z = mesh.getVertexBuffer().get(++i) + translate.z;
/*      */           
/* 1198 */           resultMaxX = Math.max(resultMaxX, x);
/* 1199 */           resultMaxY = Math.max(resultMaxY, y);
/* 1200 */           resultMaxZ = Math.max(resultMaxZ, z);
/*      */           
/* 1202 */           resultMinX = Math.min(resultMinX, x);
/* 1203 */           resultMinY = Math.min(resultMinY, y);
/* 1204 */           resultMinZ = Math.min(resultMinZ, z);
/*      */         } 
/*      */         
/* 1207 */         if (hasBoundingBoxAlredy)
/*      */         {
/* 1209 */           return new ModelDataBounds(resultMinX, resultMinY, resultMinZ, resultMaxX, resultMaxY, resultMaxZ);
/*      */         }
/*      */       } 
/*      */     } 
/*      */     
/* 1214 */     return new ModelDataBounds(resultMinX, resultMinY, resultMinZ, resultMaxX, resultMaxY, resultMaxZ);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public ModelDataBounds calculatePickingBox() {
/* 1224 */     float resultMaxX = 0.0F;
/* 1225 */     float resultMaxY = 0.0F;
/* 1226 */     float resultMaxZ = 0.0F;
/*      */     
/* 1228 */     float resultMinX = 0.0F;
/* 1229 */     float resultMinY = 0.0F;
/* 1230 */     float resultMinZ = 0.0F;
/*      */     
/* 1232 */     ModelDataBounds bounds = null;
/*      */     
/* 1234 */     for (ColladaGeometry geometry : this.geometryList) {
/*      */       
/* 1236 */       for (TriangleMesh mesh : geometry.getTriangleMeshArray()) {
/*      */ 
/*      */ 
/*      */         
/* 1240 */         if (mesh.getMeshType() == TriangleMesh.MeshType.PickingBox) {
/*      */           
/* 1242 */           Vector3f translate = new Vector3f();
/* 1243 */           if (mesh.getBindmatrix() != null)
/*      */           {
/* 1245 */             if (mesh.getBindmatrix().toTranslationVector() != null)
/*      */             {
/* 1247 */               translate = mesh.getBindmatrix().toTranslationVector();
/*      */             }
/*      */           }
/*      */           
/* 1251 */           for (int i = 0; i < mesh.getVertexBuffer().capacity(); i++) {
/*      */             
/* 1253 */             float x = mesh.getVertexBuffer().get(i) + translate.x;
/* 1254 */             float y = mesh.getVertexBuffer().get(++i) + translate.y;
/* 1255 */             float z = mesh.getVertexBuffer().get(++i) + translate.z;
/*      */             
/* 1257 */             resultMaxX = Math.max(resultMaxX, x);
/* 1258 */             resultMaxY = Math.max(resultMaxY, y);
/* 1259 */             resultMaxZ = Math.max(resultMaxZ, z);
/*      */             
/* 1261 */             resultMinX = Math.min(resultMinX, x);
/* 1262 */             resultMinY = Math.min(resultMinY, y);
/* 1263 */             resultMinZ = Math.min(resultMinZ, z);
/*      */           } 
/*      */           
/* 1266 */           bounds = new ModelDataBounds(resultMinX, resultMinY, resultMinZ, resultMaxX, resultMaxY, resultMaxZ);
/*      */         } 
/*      */       } 
/*      */     } 
/*      */     
/* 1271 */     return bounds;
/*      */   }
/*      */ 
/*      */   
/*      */   public float getRootVectorLength() {
/* 1276 */     return this.rootVectorLength;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String toString() {
/* 1287 */     if (Options.USE_DEV_DEBUG)
/*      */     {
/* 1289 */       return "ColladaModel [url=" + this.url + ", hasAnimation=" + this.hasAnimation + ", hasSkeleton=" + this.hasSkeleton + "]";
/*      */     }
/* 1291 */     return super.toString();
/*      */   }
/*      */ 
/*      */   
/*      */   public float getSwimHeight() {
/* 1296 */     return this.swimHeight;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setSwimHeight(float swimHeight) {
/* 1304 */     this.swimHeight = swimHeight;
/*      */   }
/*      */ 
/*      */   
/*      */   public float getLegRotation(float alpha) {
/* 1309 */     return this.legRotation.getValue(alpha);
/*      */   }
/*      */ 
/*      */   
/*      */   public void setLegRotation(float legRotation) {
/* 1314 */     this.legRotation.setValue(legRotation);
/*      */   }
/*      */ 
/*      */   
/*      */   public float getTorsoRotation(float alpha) {
/* 1319 */     return this.torsoRotation.getValue(alpha);
/*      */   }
/*      */ 
/*      */   
/*      */   public void setTorsoRotation(float torsoRotation) {
/* 1324 */     this.torsoRotation.setValue(torsoRotation);
/*      */   }
/*      */ 
/*      */   
/*      */   public void setCanHaveMountItems(boolean canHaveMountItems) {
/* 1329 */     this.canHaveMountItems = canHaveMountItems;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean getCanHaveMountItems() {
/* 1334 */     return this.canHaveMountItems;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean getNotStaticData() {
/* 1339 */     return this.notStaticData;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setNotStaticData(boolean notStatic) {
/* 1344 */     this.notStaticData = notStatic;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setUseWindAsRotation(boolean useWindAsRotation) {
/* 1349 */     this.useWindAsRotation = useWindAsRotation;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean getUseWindAsRotation() {
/* 1354 */     return this.useWindAsRotation;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setMoveAnimationSpeedModifier(float moveAnimationSpeedModifier) {
/* 1359 */     this.moveAnimationSpeedModifier = moveAnimationSpeedModifier;
/*      */   }
/*      */ 
/*      */   
/*      */   public float getMoveAnimationSpeedModifier() {
/* 1364 */     return this.moveAnimationSpeedModifier;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setNotRotateIfMounted(boolean shouldNotRotateIfMounted) {
/* 1369 */     this.shouldNotRotateIfMounted = shouldNotRotateIfMounted;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean getNotRotateIfMounted() {
/* 1374 */     return this.shouldNotRotateIfMounted;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setSwitchToRunSpeed(float switchToRunSpeed) {
/* 1379 */     this.switchToRunSpeed = switchToRunSpeed;
/*      */   }
/*      */ 
/*      */   
/*      */   public float getSwitchToRunSpeed() {
/* 1384 */     return this.switchToRunSpeed;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setSwitchToWalkSpeed(float switchToWalkSpeed) {
/* 1389 */     this.switchToWalkSpeed = switchToWalkSpeed;
/*      */   }
/*      */ 
/*      */   
/*      */   public float getSwitchToWalkSpeed() {
/* 1394 */     return this.switchToWalkSpeed;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setMaxMovementAnimationSpeed(float maxMovementAnimationSpeed) {
/* 1399 */     this.maxMovementAnimationSpeed = maxMovementAnimationSpeed;
/*      */   }
/*      */ 
/*      */   
/*      */   public float getMaxMovementAnimationSpeed() {
/* 1404 */     return this.maxMovementAnimationSpeed;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setCantBeBaked(boolean cantBeBaked) {
/* 1409 */     this.cantBeBaked = cantBeBaked;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean getCantBeBaked() {
/* 1414 */     return this.cantBeBaked;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public float getLod1Switch() {
/* 1422 */     return this.lod1Switch;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setLod1Switch(float lod1Switch) {
/* 1430 */     this.lod1Switch = lod1Switch;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public float getLod2Switch() {
/* 1438 */     return this.lod2Switch;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setLod2Switch(float lod2Switch) {
/* 1446 */     this.lod2Switch = lod2Switch;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public float getLod3Switch() {
/* 1454 */     return this.lod3Switch;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setLod3Switch(float lod3Switch) {
/* 1462 */     this.lod3Switch = lod3Switch;
/*      */   }
/*      */ 
/*      */   
/*      */   public float getOffsetScale() {
/* 1467 */     return this.offsetScale;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setOffsetScale(float offsetScale) {
/* 1472 */     this.offsetScale = offsetScale;
/*      */   }
/*      */   
/*      */   public boolean isMasked() {
/* 1476 */     return (this.mask != null || !this.meshMasks.isEmpty());
/*      */   }
/*      */ 
/*      */   
/*      */   public ColladaAnimation[] getLegsAnimation() {
/* 1481 */     return this.legsAnimation;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public ColladaAnimation[] getBodyAnimation() {
/* 1487 */     return this.bodyAnimation;
/*      */   }
/*      */ 
/*      */   
/*      */   public float getBodyBlendingFraction() {
/* 1492 */     return this.bodyBlendingFraction;
/*      */   }
/*      */ 
/*      */   
/*      */   public float getLegsBlendingFraction() {
/* 1497 */     return this.legsBlendingFraction;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setBodyBlendingFraction(float frac) {
/* 1502 */     this.bodyBlendingFraction = frac;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setLegsBlendingFraction(float frac) {
/* 1507 */     this.legsBlendingFraction = frac;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void setCameraFraction(float frac) {
/* 1513 */     this.cameraFraction = frac;
/*      */   }
/*      */ 
/*      */   
/*      */   public float getCameraFraction() {
/* 1518 */     return this.cameraFraction;
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\model\collada\importer\ColladaModel.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */