/*     */ package com.wurmonline.client.renderer.model.wom;
/*     */ 
/*     */ import com.wurmonline.client.GameCrashedException;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.Color;
/*     */ import com.wurmonline.client.renderer.model.collada.ColladaAnimationSound;
/*     */ import com.wurmonline.client.renderer.model.collada.animation.ColladaAnimation;
/*     */ import com.wurmonline.client.renderer.model.collada.animation.Joint;
/*     */ import com.wurmonline.client.renderer.model.collada.animation.KeyFrame;
/*     */ import com.wurmonline.client.renderer.model.collada.importer.ColladaGeometry;
/*     */ import com.wurmonline.client.renderer.model.collada.importer.ColladaImporter;
/*     */ import com.wurmonline.client.renderer.model.collada.importer.ColladaModel;
/*     */ import com.wurmonline.client.renderer.model.collada.importer.TriangleMesh;
/*     */ import com.wurmonline.client.renderer.model.collada.material.ColladaMaterial;
/*     */ import com.wurmonline.client.renderer.model.collada.math.Matrix4f;
/*     */ import com.wurmonline.client.resources.ResourceUrl;
/*     */ import com.wurmonline.client.util.BufferUtil;
/*     */ import com.wurmonline.math.Vector3f;
/*     */ import com.wurmonline.shared.xml.XmlNode;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.io.UnsupportedEncodingException;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.nio.ByteOrder;
/*     */ import java.nio.FloatBuffer;
/*     */ import java.nio.IntBuffer;
/*     */ import java.nio.ShortBuffer;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Arrays;
/*     */ import java.util.List;
/*     */ import java.util.Locale;
/*     */ import java.util.logging.Level;
/*     */ import java.util.logging.Logger;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class WOMLoader
/*     */ {
/*  41 */   private static final Logger logger = Logger.getLogger(WOMLoader.class.getName());
/*     */   
/*     */   public static boolean DEBUG_WOM = false;
/*     */   private static WOMLoader instance;
/*  45 */   private static final Object INSTANCE_LOCK = new Object();
/*     */ 
/*     */   
/*  48 */   private static final byte[] stringByteArray = new byte[65535];
/*     */   
/*     */   private ColladaModel model;
/*     */   
/*     */   private String urlString;
/*     */   private ByteBuffer bb;
/*  54 */   private byte[] temp = new byte[16384];
/*     */   
/*     */   private final WOMAnimationLoader womAnimationLoder;
/*     */ 
/*     */   
/*     */   public WOMLoader() {
/*  60 */     this.womAnimationLoder = new WOMAnimationLoader();
/*     */   }
/*     */ 
/*     */   
/*     */   public static final ColladaModel loadeNewModel(ResourceUrl url) throws Exception {
/*  65 */     synchronized (INSTANCE_LOCK) {
/*     */       
/*  67 */       if (instance == null)
/*     */       {
/*  69 */         instance = new WOMLoader();
/*     */       }
/*  71 */       return instance.load(url);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static final void loadModelAnimation(ColladaModel modelToAddAnim, ResourceUrl url, XmlNode animRootNode) {
/*  77 */     synchronized (INSTANCE_LOCK) {
/*     */       
/*  79 */       if (instance == null)
/*     */       {
/*  81 */         instance = new WOMLoader();
/*     */       }
/*     */       
/*  84 */       instance.loadAnimations(modelToAddAnim, url, animRootNode);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private ColladaModel load(ResourceUrl url) throws Exception {
/*  90 */     this.urlString = url.toString();
/*     */ 
/*     */     
/*     */     try {
/*  94 */       initializeBytebuffer(url);
/*     */     }
/*  96 */     catch (Exception e) {
/*     */       
/*  98 */       if (Options.USE_DEV_DEBUG && DEBUG_WOM)
/*     */       {
/* 100 */         logger.log(Level.WARNING, "Could not initialize byte buffer on " + this.urlString);
/*     */       }
/* 102 */       cleanup();
/*     */ 
/*     */       
/* 105 */       throw e;
/*     */     } 
/*     */     
/* 108 */     this.model = new ColladaModel(this.urlString);
/*     */ 
/*     */     
/*     */     try {
/* 112 */       loadModel();
/*     */     }
/* 114 */     catch (Exception e) {
/*     */       
/* 116 */       if (Options.USE_DEV_DEBUG && DEBUG_WOM)
/*     */       {
/* 118 */         logger.log(Level.WARNING, "Could not load model " + this.urlString);
/*     */       }
/*     */       
/* 121 */       cleanup();
/* 122 */       this.model = null;
/*     */ 
/*     */       
/* 125 */       throw e;
/*     */     } 
/*     */     
/* 128 */     cleanup();
/* 129 */     return this.model;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void initializeBytebuffer(ResourceUrl url) throws Exception {
/* 135 */     InputStream inputStream = url.openStream();
/*     */ 
/*     */     
/* 138 */     this.bb = readAllBytes(inputStream);
/* 139 */     this.bb.rewind();
/* 140 */     this.bb.order(ByteOrder.LITTLE_ENDIAN);
/*     */ 
/*     */     
/* 143 */     inputStream.close();
/*     */   }
/*     */ 
/*     */   
/*     */   private ByteBuffer readAllBytes(InputStream is) {
/* 148 */     ByteBuffer buffer = BufferUtil.newByteBuffer(524288);
/* 149 */     int numRead = 0;
/*     */     
/*     */     try {
/* 152 */       while ((numRead = is.read(this.temp, 0, this.temp.length)) >= 0)
/*     */       {
/* 154 */         if (buffer.position() + numRead >= buffer.capacity()) {
/*     */           
/* 156 */           int newSize = buffer.capacity() * 2;
/* 157 */           ByteBuffer newBuffer = BufferUtil.newByteBuffer(newSize);
/* 158 */           newBuffer.put((ByteBuffer)buffer.flip());
/*     */           
/* 160 */           BufferUtil.deallocate(buffer);
/* 161 */           buffer = newBuffer;
/*     */         } 
/* 163 */         buffer.put(this.temp, 0, numRead);
/*     */       }
/*     */     
/* 166 */     } catch (IOException e) {
/*     */       
/* 168 */       e.printStackTrace();
/*     */     } 
/* 170 */     buffer.flip();
/*     */     
/* 172 */     return buffer;
/*     */   }
/*     */ 
/*     */   
/*     */   private void cleanup() {
/* 177 */     this.urlString = "";
/*     */     
/* 179 */     if (this.bb != null) {
/*     */       
/* 181 */       BufferUtil.deallocate(this.bb);
/* 182 */       this.bb = null;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void loadModel() throws Exception {
/* 188 */     int numberOfMeshes = this.bb.getInt();
/*     */ 
/*     */     
/* 191 */     ColladaGeometry[] geometryList = new ColladaGeometry[1];
/* 192 */     geometryList[0] = new ColladaGeometry("Geometry");
/*     */ 
/*     */     
/* 195 */     TriangleMesh[] meshList = new TriangleMesh[numberOfMeshes];
/*     */     
/* 197 */     this.model.setGeometryArray(geometryList);
/* 198 */     this.model.getGeometryArray()[0].setTriangleMeshArray(meshList);
/*     */ 
/*     */     
/* 201 */     for (int i = 0; i < numberOfMeshes; i++) {
/*     */       
/* 203 */       importMesh(i);
/*     */       
/* 205 */       int numberOfMaterials = this.bb.getInt();
/* 206 */       for (int m = 0; m < numberOfMaterials; m++)
/*     */       {
/* 208 */         importMaterial(i);
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 213 */     int numberOfJoints = this.bb.getInt();
/* 214 */     for (int j = 0; j < numberOfJoints; j++)
/*     */     {
/* 216 */       importJoint();
/*     */     }
/*     */ 
/*     */     
/* 220 */     boolean didAnyMeshHaveSkinning = false; int k;
/* 221 */     for (k = 0; k < numberOfMeshes; k++) {
/*     */       
/* 223 */       boolean hasSkinning = (this.bb.get() != 0);
/* 224 */       if (hasSkinning) {
/*     */         
/* 226 */         didAnyMeshHaveSkinning = true;
/* 227 */         importSkinning(k);
/*     */       } 
/*     */     } 
/*     */     
/* 231 */     if (didAnyMeshHaveSkinning)
/*     */     {
/* 233 */       calculateSkinning();
/*     */     }
/* 235 */     for (k = 0; k < (this.model.getGeometryArray()[0].getTriangleMeshArray()).length; k++)
/*     */     {
/* 237 */       this.model.getGeometryArray()[0].getTriangleMeshArray()[k].setOptimized(true);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   private void importMesh(int meshIndex) throws Exception {
/* 243 */     boolean hasTangents = (this.bb.get() != 0);
/* 244 */     boolean hasBinormal = (this.bb.get() != 0);
/* 245 */     boolean hasVertexColor = (this.bb.get() != 0);
/*     */     
/* 247 */     int nameLenght = this.bb.getInt();
/* 248 */     String name = readStringGivenLength(this.bb, nameLenght);
/*     */     
/* 250 */     int numberofVertices = this.bb.getInt();
/*     */     
/* 252 */     float[] vertexArray = new float[numberofVertices * 3];
/* 253 */     float[] normalArray = new float[numberofVertices * 3];
/* 254 */     float[] uvArray = new float[numberofVertices * 2];
/*     */     
/* 256 */     for (int i = 0; i < numberofVertices; i++)
/*     */     {
/* 258 */       importVertex(i, hasTangents, hasBinormal, hasVertexColor, vertexArray, normalArray, uvArray);
/*     */     }
/*     */     
/* 261 */     int numberOfIndices = this.bb.getInt();
/* 262 */     int[] indiceArray = new int[numberOfIndices];
/* 263 */     for (int j = 0; j < numberOfIndices; j++) {
/*     */       
/* 265 */       int indice = this.bb.getShort();
/* 266 */       indiceArray[j] = indice;
/*     */     } 
/*     */     
/* 269 */     FloatBuffer vertexBuffer = BufferUtil.newFloatBuffer(vertexArray.length);
/* 270 */     vertexBuffer.put(vertexArray);
/* 271 */     vertexBuffer.rewind();
/*     */     
/* 273 */     IntBuffer indiceBuffer = BufferUtil.newIntBuffer(indiceArray.length);
/* 274 */     indiceBuffer.put(indiceArray);
/* 275 */     indiceBuffer.rewind();
/*     */     
/* 277 */     FloatBuffer normalbuffer = BufferUtil.newFloatBuffer(normalArray.length);
/* 278 */     normalbuffer.put(normalArray);
/* 279 */     normalbuffer.rewind();
/*     */     
/* 281 */     FloatBuffer textureCoords = BufferUtil.newFloatBuffer(uvArray.length);
/* 282 */     textureCoords.put(uvArray);
/* 283 */     textureCoords.rewind();
/*     */     
/* 285 */     this.model.getGeometryArray()[0].getTriangleMeshArray()[meshIndex] = new TriangleMesh(name);
/*     */     
/* 287 */     this.model.getGeometryArray()[0].getTriangleMeshArray()[meshIndex].setVertexBuffer(vertexBuffer);
/* 288 */     this.model.getGeometryArray()[0].getTriangleMeshArray()[meshIndex].setOriginalVertexBuffer(vertexArray);
/*     */     
/* 290 */     this.model.getGeometryArray()[0].getTriangleMeshArray()[meshIndex].setIndexBuffer(indiceBuffer);
/*     */     
/* 292 */     this.model.getGeometryArray()[0].getTriangleMeshArray()[meshIndex].setNormalBuffer(normalbuffer);
/* 293 */     this.model.getGeometryArray()[0].getTriangleMeshArray()[meshIndex].setOriginalNormalBuffer(normalArray);
/*     */     
/* 295 */     this.model.getGeometryArray()[0].getTriangleMeshArray()[meshIndex].setHasNormalBuffer(true);
/* 296 */     this.model.getGeometryArray()[0].getTriangleMeshArray()[meshIndex].setTextureCoordBuffer(textureCoords, 0, 2);
/*     */     
/* 298 */     this.model.getGeometryArray()[0].getTriangleMeshArray()[meshIndex].getVBO(true);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void importVertex(int vertexIndex, boolean hasTangents, boolean hasBinormal, boolean hasVertexColor, float[] vertexArray, float[] normalArray, float[] uvArray) throws Exception {
/* 306 */     float vertexPositionX = this.bb.getFloat();
/* 307 */     float vertexPositionY = this.bb.getFloat();
/* 308 */     float vertexPositionZ = this.bb.getFloat();
/*     */     
/* 310 */     vertexArray[vertexIndex * 3 + 0] = vertexPositionX;
/* 311 */     vertexArray[vertexIndex * 3 + 1] = vertexPositionY;
/* 312 */     vertexArray[vertexIndex * 3 + 2] = vertexPositionZ;
/*     */     
/* 314 */     float vertexNormalX = this.bb.getFloat();
/* 315 */     float vertexNormalY = this.bb.getFloat();
/* 316 */     float vertexNormalZ = this.bb.getFloat();
/*     */     
/* 318 */     normalArray[vertexIndex * 3 + 0] = vertexNormalX;
/* 319 */     normalArray[vertexIndex * 3 + 1] = vertexNormalY;
/* 320 */     normalArray[vertexIndex * 3 + 2] = vertexNormalZ;
/*     */     
/* 322 */     float vertexUvX = this.bb.getFloat();
/* 323 */     float vertexUvY = this.bb.getFloat();
/*     */     
/* 325 */     uvArray[vertexIndex * 2 + 0] = vertexUvX;
/* 326 */     uvArray[vertexIndex * 2 + 1] = vertexUvY;
/*     */     
/* 328 */     if (hasVertexColor) {
/*     */       
/* 330 */       float vertexColorR = this.bb.getFloat();
/* 331 */       float vertexColorG = this.bb.getFloat();
/* 332 */       float f1 = this.bb.getFloat();
/*     */     } 
/*     */     
/* 335 */     if (hasTangents) {
/*     */       
/* 337 */       float vertexTangentX = this.bb.getFloat();
/* 338 */       float vertexTangentY = this.bb.getFloat();
/* 339 */       float f1 = this.bb.getFloat();
/*     */     } 
/*     */     
/* 342 */     if (hasBinormal) {
/*     */       
/* 344 */       float vertexBinormalX = this.bb.getFloat();
/* 345 */       float vertexBinormalY = this.bb.getFloat();
/* 346 */       float f1 = this.bb.getFloat();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void importMaterial(int meshIndex) {
/* 354 */     ColladaMaterial material = new ColladaMaterial();
/*     */     
/* 356 */     int textureNameLenght = this.bb.getInt();
/* 357 */     String textureName = readStringGivenLength(this.bb, textureNameLenght);
/*     */     
/* 359 */     int materialNameLenght = this.bb.getInt();
/* 360 */     String materialName = readStringGivenLength(this.bb, materialNameLenght);
/*     */     
/* 362 */     boolean hasMaterialProperties = (this.bb.get() != 0);
/*     */     
/* 364 */     if (hasMaterialProperties) {
/*     */       
/* 366 */       boolean hasEmissive = (this.bb.get() != 0);
/* 367 */       if (hasEmissive) {
/*     */         
/* 369 */         float emisiveR = this.bb.getFloat();
/* 370 */         float emissiveG = this.bb.getFloat();
/* 371 */         float emissiveB = this.bb.getFloat();
/* 372 */         float emissiveA = this.bb.getFloat();
/* 373 */         material.setEmissive(new Color(emisiveR, emissiveG, emissiveB, emissiveA));
/*     */       } 
/*     */       
/* 376 */       boolean hasShininess = (this.bb.get() != 0);
/* 377 */       if (hasShininess) {
/*     */         
/* 379 */         float shininess = this.bb.getFloat();
/* 380 */         material.setShininess(shininess);
/*     */       } 
/*     */       
/* 383 */       boolean hasSpecular = (this.bb.get() != 0);
/* 384 */       if (hasSpecular) {
/*     */         
/* 386 */         float specularR = this.bb.getFloat();
/* 387 */         float specularG = this.bb.getFloat();
/* 388 */         float specularB = this.bb.getFloat();
/* 389 */         float specularA = this.bb.getFloat();
/* 390 */         material.setSpecular(new Color(specularR, specularG, specularB, specularA));
/*     */       } 
/*     */       
/* 393 */       boolean hasTransparencyColor = (this.bb.get() != 0);
/* 394 */       if (hasTransparencyColor) {
/*     */         
/* 396 */         float transparencyColorR = this.bb.getFloat();
/* 397 */         float transparencyColorG = this.bb.getFloat();
/* 398 */         float transparencyColorB = this.bb.getFloat();
/* 399 */         float f1 = this.bb.getFloat();
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 404 */     material.setName(materialName);
/* 405 */     material.setTextureName(textureName);
/*     */     
/* 407 */     this.model.getGeometryArray()[0].getTriangleMeshArray()[meshIndex].setColladaMaterial(material);
/* 408 */     this.model.getGeometryArray()[0].getTriangleMeshArray()[meshIndex].setHasMaterial(true);
/*     */   }
/*     */ 
/*     */   
/*     */   private void importJoint() {
/* 413 */     int parentNameLenght = this.bb.getInt();
/* 414 */     String parentName = readStringGivenLength(this.bb, parentNameLenght);
/*     */     
/* 416 */     int nameLenght = this.bb.getInt();
/* 417 */     String name = readStringGivenLength(this.bb, nameLenght);
/*     */     
/* 419 */     boolean isChildOfBlend = (this.bb.get() != 0);
/*     */     
/* 421 */     Matrix4f bindMatrix = readMatrix4f();
/* 422 */     Matrix4f bindOffset = readMatrix4f();
/*     */ 
/*     */     
/* 425 */     Joint joint = new Joint(name);
/*     */     
/* 427 */     joint.setIsBlendOrChildOfBlend(isChildOfBlend);
/*     */     
/* 429 */     joint.setBindMatrix(bindMatrix);
/* 430 */     joint.setOriginalBindMatrix(new Matrix4f(bindMatrix));
/*     */     
/* 432 */     joint.setOriginalInvertBindMatrix(bindMatrix.invert());
/* 433 */     joint.setBindmatrixOffset(bindOffset);
/*     */     
/* 435 */     Vector3f x = new Vector3f(bindMatrix.m00, bindMatrix.m10, bindMatrix.m20);
/* 436 */     Vector3f y = new Vector3f(bindMatrix.m01, bindMatrix.m11, bindMatrix.m21);
/* 437 */     Vector3f z = new Vector3f(bindMatrix.m02, bindMatrix.m12, bindMatrix.m22);
/* 438 */     joint.setBindMatrixScale(new Vector3f(x.length(), y.length(), z.length()));
/*     */ 
/*     */     
/* 441 */     if (name.toLowerCase(Locale.ENGLISH).equals("root")) {
/*     */       
/* 443 */       this.model.setRootJointName(name);
/* 444 */       this.model.setHasSkeleton(true);
/* 445 */       this.model.calculateRootVectorLength(joint);
/*     */     } 
/*     */     
/* 448 */     this.model.addJoint(joint);
/*     */ 
/*     */     
/* 451 */     if (!parentName.isEmpty()) {
/*     */       
/* 453 */       Joint parentJoint = this.model.getJoint(parentName);
/* 454 */       if (parentJoint != null) {
/*     */ 
/*     */         
/* 457 */         if (parentJoint.getChildList() == null)
/*     */         {
/* 459 */           parentJoint.setChildList(new ArrayList());
/*     */         }
/*     */ 
/*     */         
/* 463 */         joint.setParent(parentJoint);
/* 464 */         parentJoint.getChildList().add(joint);
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 469 */     String[] jointIds = new String[1];
/* 470 */     jointIds[0] = name;
/* 471 */     this.model.setJointIds(jointIds);
/*     */   }
/*     */ 
/*     */   
/*     */   private boolean importSkinning(int meshIndex) {
/* 476 */     int numberOfSkinning = this.bb.getInt();
/* 477 */     for (int i = 0; i < numberOfSkinning; i++) {
/*     */       
/* 479 */       int jointNameLenght = this.bb.getInt();
/* 480 */       String jointName = readStringGivenLength(this.bb, jointNameLenght);
/*     */       
/* 482 */       Matrix4f bindMatrix = readMatrix4f();
/* 483 */       Matrix4f bindmatrixInverse = readMatrix4f();
/*     */       
/* 485 */       Joint joint = this.model.getJoint(jointName);
/*     */       
/* 487 */       if (joint != null) {
/*     */         
/* 489 */         joint.setBindMatrix(bindMatrix);
/* 490 */         joint.setOriginalBindMatrix(new Matrix4f(bindMatrix));
/* 491 */         joint.setOriginalInvertBindMatrix(bindmatrixInverse);
/*     */ 
/*     */         
/* 494 */         if (jointName.toLowerCase(Locale.ENGLISH).equals("root")) {
/*     */           
/* 496 */           this.model.setRootJointName(jointName);
/* 497 */           this.model.setHasSkeleton(true);
/* 498 */           this.model.calculateRootVectorLength(joint);
/*     */         } 
/*     */         
/* 501 */         int numberOfSkinId = this.bb.getInt();
/* 502 */         for (int j = 0; j < numberOfSkinId; j++)
/*     */         {
/* 504 */           int vertexId = this.bb.getInt();
/* 505 */           float weight = this.bb.getFloat();
/*     */           
/* 507 */           joint.addBoneInfluence(new ColladaImporter.MeshVertPair(0, meshIndex, vertexId), weight);
/*     */         }
/*     */       
/*     */       }
/*     */       else {
/*     */         
/* 513 */         int numberOfSkinId = this.bb.getInt();
/* 514 */         for (int j = 0; j < numberOfSkinId; j++) {
/*     */           
/* 516 */           this.bb.getInt();
/* 517 */           this.bb.getFloat();
/*     */         } 
/*     */         
/* 520 */         if (Options.USE_DEV_DEBUG && DEBUG_WOM)
/*     */         {
/* 522 */           logger.log(Level.WARNING, "Warning: did not have the right joint: " + jointName);
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 527 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   private Matrix4f readMatrix4f() {
/* 532 */     Matrix4f matrix = new Matrix4f();
/*     */     
/* 534 */     matrix.m00 = this.bb.getFloat();
/* 535 */     matrix.m01 = this.bb.getFloat();
/* 536 */     matrix.m02 = this.bb.getFloat();
/* 537 */     matrix.m03 = this.bb.getFloat();
/*     */     
/* 539 */     matrix.m10 = this.bb.getFloat();
/* 540 */     matrix.m11 = this.bb.getFloat();
/* 541 */     matrix.m12 = this.bb.getFloat();
/* 542 */     matrix.m13 = this.bb.getFloat();
/*     */     
/* 544 */     matrix.m20 = this.bb.getFloat();
/* 545 */     matrix.m21 = this.bb.getFloat();
/* 546 */     matrix.m22 = this.bb.getFloat();
/* 547 */     matrix.m23 = this.bb.getFloat();
/*     */     
/* 549 */     matrix.m30 = this.bb.getFloat();
/* 550 */     matrix.m31 = this.bb.getFloat();
/* 551 */     matrix.m32 = this.bb.getFloat();
/* 552 */     matrix.m33 = this.bb.getFloat();
/*     */     
/* 554 */     return matrix;
/*     */   }
/*     */ 
/*     */   
/*     */   private String readStringGivenLength(ByteBuffer byteBuffer, int length) {
/* 559 */     if (length > 65535)
/*     */     {
/* 561 */       throw GameCrashedException.forFailure("String too long!");
/*     */     }
/*     */     
/* 564 */     byteBuffer.get(stringByteArray, 0, length);
/*     */ 
/*     */     
/*     */     try {
/* 568 */       return new String(stringByteArray, 0, length, "UTF-8");
/*     */     }
/* 570 */     catch (UnsupportedEncodingException e) {
/*     */ 
/*     */       
/* 573 */       throw GameCrashedException.forFailure("Impossible encoding error, alert devs.", e);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void calculateSkinning() {
/* 579 */     boolean hasTooManyWeights = false;
/*     */     
/* 581 */     short boneIndex = 0;
/* 582 */     for (String jointName : this.model.getJointIds()) {
/*     */       
/* 584 */       Joint joint = this.model.getJoint(jointName);
/*     */       
/* 586 */       joint.setBoneIndex(boneIndex);
/* 587 */       this.model.setJointByIndex(joint, boneIndex);
/*     */       
/* 589 */       for (Joint.BoneInfluence boneInfluence : joint.getBoneInfluenceList()) {
/*     */         
/* 591 */         ColladaImporter.MeshVertPair boneVertexPosition = boneInfluence.getBoneVertexPosition();
/* 592 */         int geometryIndex = boneVertexPosition.getGeometry();
/* 593 */         int meshIndex = boneVertexPosition.getMesh();
/* 594 */         int vertexIndex = boneVertexPosition.getVertexIndex();
/* 595 */         float weight = boneInfluence.getWeight();
/*     */         
/* 597 */         TriangleMesh mesh = this.model.getGeometryArray()[geometryIndex].getTriangleMeshArray()[meshIndex];
/*     */         
/* 599 */         if (mesh.getWeightBuffer() == null) {
/*     */ 
/*     */           
/* 602 */           int vertexBufferSize = mesh.getVertexBuffer().capacity();
/* 603 */           if (vertexBufferSize > vertexIndex) {
/*     */             
/* 605 */             mesh.setWeightBuffer(BufferUtil.newFloatBuffer(vertexBufferSize * 4));
/* 606 */             mesh.setBoneBuffer(BufferUtil.newShortBuffer(vertexBufferSize * 4));
/* 607 */             mesh.setHasWeightBuffer(true);
/*     */           
/*     */           }
/*     */           else {
/*     */             
/* 612 */             throw GameCrashedException.forFailure("Invalid collada model, weight list has invalid vertex index");
/*     */           } 
/*     */         } 
/*     */ 
/*     */         
/* 617 */         FloatBuffer weightBuffer = mesh.getWeightBuffer();
/* 618 */         ShortBuffer boneBuffer = mesh.getBoneBuffer();
/*     */ 
/*     */         
/* 621 */         for (int i = 0; i < 4; i++) {
/*     */           
/* 623 */           if (weightBuffer.get(vertexIndex * 4 + i) < weight) {
/*     */             
/* 625 */             if (!hasTooManyWeights && weightBuffer.get(vertexIndex * 4 + 3) > 0.0F) {
/*     */               
/* 627 */               hasTooManyWeights = true;
/* 628 */               if (Options.USE_DEV_DEBUG && DEBUG_WOM)
/*     */               {
/* 630 */                 logger.log(Level.WARNING, "Model " + this.model.getUrl() + " has too many bones influencing vertices");
/*     */               }
/*     */             } 
/*     */             
/* 634 */             for (int j = 2; j >= i; j--) {
/*     */               
/* 636 */               float prevWeight = weightBuffer.get(vertexIndex * 4 + j);
/* 637 */               short prevBone = boneBuffer.get(vertexIndex * 4 + j);
/* 638 */               weightBuffer.put(vertexIndex * 4 + j + 1, prevWeight);
/* 639 */               boneBuffer.put(vertexIndex * 4 + j + 1, prevBone);
/*     */             } 
/*     */             
/* 642 */             weightBuffer.put(vertexIndex * 4 + i, weight);
/* 643 */             boneBuffer.put(vertexIndex * 4 + i, boneIndex);
/*     */             
/*     */             break;
/*     */           } 
/*     */         } 
/*     */       } 
/* 649 */       joint.clearBoneInfluenceList();
/*     */       
/* 651 */       boneIndex = (short)(boneIndex + 1);
/*     */     } 
/*     */     
/* 654 */     for (ColladaGeometry geometry : this.model.getGeometryArray()) {
/*     */       
/* 656 */       for (TriangleMesh mesh : geometry.getTriangleMeshArray()) {
/*     */         
/* 658 */         mesh.normalizeBoneWeights();
/* 659 */         mesh.setBones(this.model.getJointByIndexArr());
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void loadAnimations(ColladaModel modelToAddAnim, ResourceUrl url, XmlNode animRootNode) {
/* 666 */     if (animRootNode != null) {
/*     */       
/* 668 */       List<XmlNode> animations = animRootNode.getChildren();
/* 669 */       for (XmlNode animation : animations) {
/*     */         ResourceUrl animUrl;
/* 671 */         String animationName = animation.getName();
/*     */         
/* 673 */         String[] animationFile = new String[1];
/* 674 */         boolean[] animateCamera = new boolean[2];
/* 675 */         animateCamera[0] = false;
/*     */         
/* 677 */         ColladaAnimationSound[] animationSounds = loadAnimationXml(animation, animationFile, animateCamera);
/*     */ 
/*     */ 
/*     */         
/*     */         try {
/* 682 */           animUrl = url.derive(animationFile[0]);
/*     */         }
/* 684 */         catch (Exception e) {
/*     */ 
/*     */           
/*     */           try {
/*     */             
/* 689 */             animUrl = url.changeFilePath(animationFile[0]);
/*     */           }
/* 691 */           catch (Exception e1) {
/*     */             
/* 693 */             if (Options.USE_DEV_DEBUG && DEBUG_WOM)
/*     */             {
/* 695 */               logger.log(Level.WARNING, "Could not find animation file: " + animationFile[0]);
/*     */             }
/*     */             
/*     */             continue;
/*     */           } 
/*     */         } 
/* 701 */         if (animUrl == null) {
/*     */           
/* 703 */           if (Options.USE_DEV_DEBUG && DEBUG_WOM)
/*     */           {
/* 705 */             logger.log(Level.WARNING, "Could not find animation file: " + Arrays.toString((Object[])animationFile));
/*     */           }
/*     */           
/*     */           continue;
/*     */         } 
/*     */         
/* 711 */         loadAnimation(modelToAddAnim, animationName, animUrl, animateCamera[0], animateCamera[1]);
/*     */         
/* 713 */         ColladaAnimation colladaAnimation = modelToAddAnim.getColladaAnimation(animationName);
/* 714 */         if (colladaAnimation != null)
/*     */         {
/* 716 */           colladaAnimation.setAnimSound(animationSounds);
/*     */         }
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private ColladaAnimationSound[] loadAnimationXml(XmlNode animation, String[] animationFile, boolean[] animateCamera) {
/* 724 */     ColladaAnimationSound[] animationSounds = null;
/* 725 */     List<XmlNode> children = animation.getChildren();
/* 726 */     if (children != null)
/*     */     {
/* 728 */       for (XmlNode child : children) {
/*     */         
/* 730 */         if (child.getName().equalsIgnoreCase("file")) {
/*     */           
/* 732 */           animationFile[0] = child.getText(); continue;
/*     */         } 
/* 734 */         if (child.getName().equalsIgnoreCase("animateCamera")) {
/*     */           
/* 736 */           animateCamera[0] = true; continue;
/*     */         } 
/* 738 */         if (child.getName().equalsIgnoreCase("staticCamera")) {
/*     */           
/* 740 */           animateCamera[1] = true; continue;
/*     */         } 
/* 742 */         if (child.getName().equalsIgnoreCase("sound")) {
/*     */           
/* 744 */           List<XmlNode> sounds = child.getChildren();
/* 745 */           if (sounds != null) {
/*     */             
/* 747 */             animationSounds = new ColladaAnimationSound[sounds.size()];
/* 748 */             int soundCount = 0;
/* 749 */             for (XmlNode sound : sounds) {
/*     */               
/* 751 */               String soundName = sound.getName();
/* 752 */               List<XmlNode> times = sound.getChildren();
/*     */               
/* 754 */               if (times != null) {
/*     */                 
/* 756 */                 float[] tider = new float[times.size()];
/* 757 */                 int timeCount = 0;
/* 758 */                 for (XmlNode time : times) {
/*     */                   
/* 760 */                   tider[timeCount] = Float.parseFloat(time.getText());
/* 761 */                   timeCount++;
/*     */                 } 
/* 763 */                 animationSounds[soundCount] = new ColladaAnimationSound(soundName, tider);
/* 764 */                 soundCount++;
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     }
/*     */     
/* 772 */     return animationSounds;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void loadAnimation(ColladaModel modelToAddAnim, String animationName, ResourceUrl url, boolean animateCamera, boolean staticCamera) {
/* 778 */     ColladaAnimation animation = this.womAnimationLoder.load(animationName, url, modelToAddAnim, animateCamera, staticCamera);
/* 779 */     if (animation != null) {
/*     */ 
/*     */       
/* 782 */       if (animation.getKeyFrames() != null) {
/*     */         
/* 784 */         float startTime = animation.getKeyFrames()[0].getTime();
/* 785 */         if (startTime > 0.0F)
/*     */         {
/* 787 */           for (KeyFrame keyframe : animation.getKeyFrames())
/*     */           {
/* 789 */             keyframe.setTime(keyframe.getTime() - startTime);
/*     */           }
/*     */         }
/*     */       } 
/*     */       
/* 794 */       animation.calculateRootVectorLength();
/* 795 */       modelToAddAnim.addColladaAnimation(animationName, animation);
/* 796 */       modelToAddAnim.setHasAnimation(true);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\model\wom\WOMLoader.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */