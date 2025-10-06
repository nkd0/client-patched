/*     */ package com.wurmonline.client.renderer.model.collada.animation;
/*     */ 
/*     */ import com.wurmonline.client.renderer.model.collada.importer.ColladaImporter;
/*     */ import com.wurmonline.client.renderer.model.collada.importer.ColladaModel;
/*     */ import com.wurmonline.client.renderer.model.collada.math.Matrix4f;
/*     */ import com.wurmonline.math.Vector3f;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class Joint
/*     */ {
/*     */   public static final String NULL_CAMERA_NAME = "NullCamera0";
/*     */   private final String name;
/*  17 */   private Matrix4f bindMatrix = new Matrix4f();
/*  18 */   private Matrix4f originalBindMatrix = new Matrix4f();
/*  19 */   private Matrix4f originalInvertBindMatrix = new Matrix4f();
/*  20 */   private Matrix4f animationMatrix = new Matrix4f();
/*     */   private List<Joint> childList;
/*     */   private Joint parent;
/*  23 */   private float rotationX = 0.0F;
/*  24 */   private float rotationY = 0.0F;
/*  25 */   private float rotationZ = 0.0F;
/*  26 */   private Vector3f rotateLater = new Vector3f();
/*     */ 
/*     */   
/*     */   private boolean rotateLaterBool = false;
/*     */   
/*     */   private boolean updateJoint = false;
/*     */   
/*     */   private float degreeOfFreedomX;
/*     */   
/*     */   private float degreeOfFreedomY;
/*     */   
/*     */   private float degreeOfFreedomZ;
/*     */   
/*     */   private boolean locked = false;
/*     */   
/*     */   private final Matrix4f forwardKinematicsMatrix;
/*     */   
/*     */   private final Matrix4f forwardKinematicsMatrixTotal;
/*     */   
/*     */   private short boneIndex;
/*     */   
/*     */   private List<BoneInfluence> boneInfluenceList;
/*     */   
/*     */   private boolean isBlendOrChildOfBlend;
/*     */   
/*  51 */   private Matrix4f bindmatrixOffset = null;
/*     */ 
/*     */   
/*     */   private Vector3f bindMatrixScale;
/*     */ 
/*     */   
/*     */   private boolean isStanding;
/*     */ 
/*     */   
/*     */   private float mountRotationOffset;
/*     */ 
/*     */ 
/*     */   
/*     */   public static final class BoneInfluence
/*     */   {
/*     */     private final ColladaImporter.MeshVertPair boneVertexPosition;
/*     */ 
/*     */     
/*     */     private final float weight;
/*     */ 
/*     */     
/*     */     public BoneInfluence(ColladaImporter.MeshVertPair boneVertexPosition, float weight) {
/*  73 */       this.boneVertexPosition = boneVertexPosition;
/*  74 */       this.weight = weight;
/*     */     }
/*     */ 
/*     */     
/*     */     public BoneInfluence(BoneInfluence orig) {
/*  79 */       this.boneVertexPosition = new ColladaImporter.MeshVertPair(orig.boneVertexPosition);
/*  80 */       this.weight = orig.weight;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public ColladaImporter.MeshVertPair getBoneVertexPosition() {
/*  90 */       return this.boneVertexPosition;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public float getWeight() {
/* 100 */       return this.weight;
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public Joint(String name) {
/* 106 */     this.name = name;
/* 107 */     this.isBlendOrChildOfBlend = false;
/* 108 */     this.childList = new ArrayList<>();
/* 109 */     this.boneInfluenceList = new ArrayList<>();
/* 110 */     this.bindMatrixScale = new Vector3f(1.0F, 1.0F, 1.0F);
/* 111 */     this.degreeOfFreedomX = 45.0F;
/* 112 */     this.degreeOfFreedomY = 45.0F;
/* 113 */     this.degreeOfFreedomZ = 45.0F;
/*     */     
/* 115 */     this.forwardKinematicsMatrix = new Matrix4f();
/* 116 */     this.forwardKinematicsMatrixTotal = new Matrix4f();
/*     */     
/* 118 */     this.isStanding = false;
/* 119 */     this.mountRotationOffset = 0.0F;
/*     */   }
/*     */ 
/*     */   
/*     */   public void copyChilds(Joint orig, ColladaModel origModel) {
/* 124 */     this.childList = new ArrayList<>();
/* 125 */     for (Joint j : orig.childList)
/*     */     {
/* 127 */       this.childList.add(origModel.getJoint(j.getName()));
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void copyParent(Joint orig, ColladaModel currentModel) {
/* 133 */     if (orig.getParent() != null)
/*     */     {
/* 135 */       this.parent = currentModel.getJoint(orig.getParent().getName());
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public Joint(Joint orig) {
/* 141 */     this.bindmatrixOffset = orig.bindmatrixOffset;
/* 142 */     this.name = orig.name;
/* 143 */     this.bindMatrixScale = new Vector3f(orig.bindMatrixScale);
/* 144 */     this.bindMatrix = new Matrix4f(orig.bindMatrix);
/* 145 */     this.originalBindMatrix = orig.originalBindMatrix;
/* 146 */     this.originalInvertBindMatrix = orig.originalInvertBindMatrix;
/* 147 */     this.animationMatrix = new Matrix4f(orig.animationMatrix);
/*     */     
/* 149 */     this.boneInfluenceList = orig.boneInfluenceList;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 159 */     this.rotationX = 0.0F;
/* 160 */     this.rotationY = 0.0F;
/* 161 */     this.rotationZ = 0.0F;
/* 162 */     this.rotateLater = new Vector3f();
/*     */     
/* 164 */     this.rotateLaterBool = false;
/* 165 */     this.updateJoint = false;
/* 166 */     this.degreeOfFreedomX = orig.degreeOfFreedomX;
/* 167 */     this.degreeOfFreedomY = orig.degreeOfFreedomY;
/* 168 */     this.degreeOfFreedomZ = orig.degreeOfFreedomZ;
/* 169 */     this.forwardKinematicsMatrix = new Matrix4f();
/* 170 */     this.forwardKinematicsMatrixTotal = new Matrix4f();
/* 171 */     this.isBlendOrChildOfBlend = orig.isBlendOrChildOfBlend;
/* 172 */     this.isStanding = orig.isStanding;
/* 173 */     this.mountRotationOffset = orig.mountRotationOffset;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getName() {
/* 178 */     return this.name;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   final void resetBindMatrix() {
/* 187 */     if (!isLocked()) {
/*     */       
/* 189 */       this.bindMatrix.copy(this.originalBindMatrix);
/* 190 */       if (getChildList() != null)
/*     */       {
/* 192 */         for (Joint j : getChildList()) {
/*     */           
/* 194 */           if (j != null)
/*     */           {
/* 196 */             j.resetBindMatrix();
/*     */           }
/*     */         } 
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public final boolean isLocked() {
/* 205 */     return this.locked;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void lock() {
/* 215 */     this.locked = true;
/* 216 */     if (getChildList() != null)
/*     */     {
/* 218 */       for (Joint j : getChildList()) {
/*     */         
/* 220 */         if (j != null)
/*     */         {
/* 222 */           if (!j.isLocked())
/*     */           {
/* 224 */             j.lock();
/*     */           }
/*     */         }
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public final void unlock() {
/* 233 */     this.locked = false;
/* 234 */     if (getChildList() != null)
/*     */     {
/* 236 */       for (Joint j : getChildList()) {
/*     */         
/* 238 */         if (j != null)
/*     */         {
/* 240 */           j.unlock();
/*     */         }
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public Matrix4f getBindMatrix() {
/* 248 */     return this.bindMatrix;
/*     */   }
/*     */ 
/*     */   
/*     */   public Matrix4f getOriginalBindMatrix() {
/* 253 */     return this.originalBindMatrix;
/*     */   }
/*     */ 
/*     */   
/*     */   public Matrix4f getOriginalInvertBindMatrix() {
/* 258 */     return this.originalInvertBindMatrix;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setBindMatrix(Matrix4f aBindMatrix) {
/* 263 */     this.bindMatrix = aBindMatrix;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setOriginalBindMatrix(Matrix4f aOriginalBindMatrix) {
/* 268 */     this.originalBindMatrix = aOriginalBindMatrix;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setOriginalInvertBindMatrix(Matrix4f originalInvertBindMatrix) {
/* 273 */     this.originalInvertBindMatrix = originalInvertBindMatrix;
/*     */   }
/*     */ 
/*     */   
/*     */   public void addBoneInfluence(ColladaImporter.MeshVertPair boneVertexPosition, float weight) {
/* 278 */     this.boneInfluenceList.add(new BoneInfluence(boneVertexPosition, weight));
/*     */   }
/*     */ 
/*     */   
/*     */   public List<BoneInfluence> getBoneInfluenceList() {
/* 283 */     return this.boneInfluenceList;
/*     */   }
/*     */ 
/*     */   
/*     */   public void clearBoneInfluenceList() {
/* 288 */     this.boneInfluenceList = null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setParent(Joint aParent) {
/* 299 */     this.parent = aParent;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Matrix4f getAnimationMatrix() {
/* 309 */     return this.animationMatrix;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Joint> getChildList() {
/* 320 */     return this.childList;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setChildList(List<Joint> aChildList) {
/* 331 */     this.childList = aChildList;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float getRotationX() {
/* 341 */     return this.rotationX;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setRotationX(float aRotationX) {
/* 352 */     this.rotationX = aRotationX;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float getRotationY() {
/* 362 */     return this.rotationY;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setRotationY(float aRotationY) {
/* 373 */     this.rotationY = aRotationY;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float getRotationZ() {
/* 383 */     return this.rotationZ;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setRotationZ(float aRotationZ) {
/* 394 */     this.rotationZ = aRotationZ;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Vector3f getRotateLater() {
/* 404 */     return this.rotateLater;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setRotateLater(Vector3f aRotateLater) {
/* 415 */     this.rotateLater = aRotateLater;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isRotateLaterBool() {
/* 425 */     return this.rotateLaterBool;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setRotateLaterBool(boolean aRotateLaterBool) {
/* 436 */     this.rotateLaterBool = aRotateLaterBool;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isUpdateJoint() {
/* 446 */     return this.updateJoint;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setUpdateJoint(boolean aUpdateJoint) {
/* 457 */     this.updateJoint = aUpdateJoint;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float getDegreeOfFreedomX() {
/* 467 */     return this.degreeOfFreedomX;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setDegreeOfFreedomX(float aDegreeOfFreedomX) {
/* 478 */     this.degreeOfFreedomX = aDegreeOfFreedomX;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float getDegreeOfFreedomY() {
/* 488 */     return this.degreeOfFreedomY;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setDegreeOfFreedomY(float aDegreeOfFreedomY) {
/* 499 */     this.degreeOfFreedomY = aDegreeOfFreedomY;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float getDegreeOfFreedomZ() {
/* 509 */     return this.degreeOfFreedomZ;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setDegreeOfFreedomZ(float aDegreeOfFreedomZ) {
/* 520 */     this.degreeOfFreedomZ = aDegreeOfFreedomZ;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Joint getParent() {
/* 530 */     return this.parent;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Matrix4f getBindmatrixOffset() {
/* 539 */     return this.bindmatrixOffset;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setBindmatrixOffset(Matrix4f bindmatrixOffset) {
/* 548 */     this.bindmatrixOffset = bindmatrixOffset;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Vector3f getBindMatrixScale() {
/* 557 */     return this.bindMatrixScale;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setBindMatrixScale(Vector3f bindMatrixScale) {
/* 562 */     this.bindMatrixScale = bindMatrixScale;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Matrix4f getForwardKinematicsMatrix() {
/* 571 */     return this.forwardKinematicsMatrix;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Matrix4f getForwardKinematicsMatrixTotal() {
/* 580 */     return this.forwardKinematicsMatrixTotal;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isBlendOrChildOfBlend() {
/* 585 */     return this.isBlendOrChildOfBlend;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setIsBlendOrChildOfBlend(boolean isBlendOrChildOfBlend) {
/* 590 */     this.isBlendOrChildOfBlend = isBlendOrChildOfBlend;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isStanding() {
/* 601 */     return this.isStanding;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setIsStanding(boolean isStanding) {
/* 606 */     this.isStanding = isStanding;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float getMountRotationOffset() {
/* 613 */     return this.mountRotationOffset;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setMountRotationOffset(float mountRotationOffset) {
/* 618 */     this.mountRotationOffset = mountRotationOffset;
/*     */   }
/*     */ 
/*     */   
/*     */   public final short getBoneIndex() {
/* 623 */     return this.boneIndex;
/*     */   }
/*     */ 
/*     */   
/*     */   public final void setBoneIndex(short boneIndex) {
/* 628 */     this.boneIndex = boneIndex;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\model\collada\animation\Joint.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */