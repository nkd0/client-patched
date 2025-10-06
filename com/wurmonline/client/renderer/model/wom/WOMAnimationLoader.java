/*     */ package com.wurmonline.client.renderer.model.wom;
/*     */ 
/*     */ import com.wurmonline.client.GameCrashedException;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.model.collada.animation.ColladaAnimation;
/*     */ import com.wurmonline.client.renderer.model.collada.animation.Joint;
/*     */ import com.wurmonline.client.renderer.model.collada.animation.KeyFrame;
/*     */ import com.wurmonline.client.renderer.model.collada.importer.ColladaModel;
/*     */ import com.wurmonline.client.renderer.model.collada.math.Matrix4f;
/*     */ import com.wurmonline.client.resources.ResourceUrl;
/*     */ import com.wurmonline.client.util.BufferUtil;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.io.UnsupportedEncodingException;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.nio.ByteOrder;
/*     */ import java.util.logging.Level;
/*     */ import java.util.logging.Logger;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class WOMAnimationLoader
/*     */ {
/*  25 */   private static final Logger logger = Logger.getLogger(WOMAnimationLoader.class.getName());
/*     */   
/*     */   public static boolean DEBUG_WOM_ANIMATION = false;
/*     */   
/*  29 */   private static final byte[] stringByteArray = new byte[65535];
/*     */   
/*     */   private ColladaAnimation animation;
/*     */   
/*     */   private ByteBuffer bb;
/*  34 */   private byte[] temp = new byte[16384];
/*     */ 
/*     */   
/*     */   public WOMAnimationLoader() {
/*  38 */     this.animation = null;
/*  39 */     this.bb = null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public ColladaAnimation load(String animationName, ResourceUrl url, ColladaModel model, boolean animateCamera, boolean staticCamera) {
/*  45 */     initializeAnimation(animationName, url, model, animateCamera, staticCamera);
/*     */     
/*  47 */     int numberOfJoints = this.bb.getInt();
/*     */     
/*  49 */     if (numberOfJoints == 0)
/*     */     {
/*  51 */       if (Options.USE_DEV_DEBUG && DEBUG_WOM_ANIMATION)
/*     */       {
/*  53 */         logger.log(Level.WARNING, url.toString() + " animation does not have any joints");
/*     */       }
/*     */     }
/*     */     
/*  57 */     for (int i = 0; i < numberOfJoints; i++) {
/*     */       
/*  59 */       int jointNameLenght = this.bb.getInt();
/*  60 */       String jointName = readStringGivenLength(this.bb, jointNameLenght);
/*     */       
/*  62 */       Joint joint = model.getJoint(jointName);
/*  63 */       if (joint != null) {
/*     */         
/*  65 */         int numberOfKeyframes = this.bb.getInt();
/*     */         
/*  67 */         KeyFrame[] keyFrames = this.animation.getKeyFrames();
/*  68 */         if (keyFrames == null) {
/*     */           
/*  70 */           keyFrames = new KeyFrame[numberOfKeyframes];
/*  71 */           this.animation.setKeyFrames(keyFrames);
/*     */         } 
/*  73 */         Matrix4f firstKeyframe = null;
/*     */         
/*  75 */         for (int j = 0; j < numberOfKeyframes; j++) {
/*     */           
/*  77 */           Matrix4f animationMatrix = readMatrix4f();
/*  78 */           float time = this.bb.getFloat();
/*     */           
/*  80 */           if (firstKeyframe == null) {
/*  81 */             firstKeyframe = animationMatrix;
/*     */           }
/*     */ 
/*     */ 
/*     */           
/*  86 */           if (j == numberOfKeyframes - 1) {
/*     */             
/*  88 */             animationMatrix.set(firstKeyframe);
/*  89 */             if (jointName.equalsIgnoreCase("root"))
/*     */             {
/*  91 */               this.animation.setRootBindMatrix(animationMatrix);
/*     */             }
/*     */           } 
/*     */           
/*  95 */           if (keyFrames[j] == null)
/*     */           {
/*  97 */             keyFrames[j] = new KeyFrame(j, time, new Matrix4f[] { animationMatrix }, new String[] { jointName });
/*     */           
/*     */           }
/*     */           else
/*     */           {
/*     */             
/* 103 */             keyFrames[j].addJointData(animationMatrix, jointName);
/*     */           }
/*     */         
/*     */         } 
/*     */       } else {
/*     */         
/* 109 */         int numberOfKeyframes = this.bb.getInt();
/* 110 */         for (int j = 0; j < numberOfKeyframes; j++) {
/*     */ 
/*     */           
/* 113 */           readMatrix4fButDoNotSave();
/* 114 */           this.bb.getFloat();
/*     */         } 
/*     */         
/* 117 */         if (Options.USE_DEV_DEBUG && DEBUG_WOM_ANIMATION)
/*     */         {
/* 119 */           logger.log(Level.WARNING, url.toString() + " Did not have joint " + jointName);
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 124 */     cleanup();
/*     */     
/* 126 */     return this.animation;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void initializeAnimation(String animationName, ResourceUrl url, ColladaModel model, boolean animateCamera, boolean staticCamera) {
/* 132 */     this.animation = new ColladaAnimation(animationName, model, animateCamera, staticCamera);
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 137 */       InputStream inputStream = url.openStream();
/*     */       
/* 139 */       this.bb = readAllBytes(inputStream);
/* 140 */       this.bb.rewind();
/* 141 */       this.bb.order(ByteOrder.LITTLE_ENDIAN);
/*     */ 
/*     */       
/* 144 */       inputStream.close();
/*     */     }
/* 146 */     catch (IOException e) {
/*     */       
/* 148 */       e.printStackTrace();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private ByteBuffer readAllBytes(InputStream is) {
/* 154 */     ByteBuffer buffer = BufferUtil.newByteBuffer(524288);
/* 155 */     int numRead = 0;
/*     */     
/*     */     try {
/* 158 */       while ((numRead = is.read(this.temp, 0, this.temp.length)) >= 0)
/*     */       {
/* 160 */         if (buffer.position() + numRead >= buffer.capacity()) {
/*     */           
/* 162 */           int newSize = buffer.capacity() * 2;
/* 163 */           ByteBuffer newBuffer = BufferUtil.newByteBuffer(newSize);
/* 164 */           newBuffer.put((ByteBuffer)buffer.flip());
/*     */           
/* 166 */           BufferUtil.deallocate(buffer);
/* 167 */           buffer = newBuffer;
/*     */         } 
/* 169 */         buffer.put(this.temp, 0, numRead);
/*     */       }
/*     */     
/* 172 */     } catch (IOException e) {
/*     */       
/* 174 */       e.printStackTrace();
/*     */     } 
/* 176 */     buffer.flip();
/*     */     
/* 178 */     return buffer;
/*     */   }
/*     */ 
/*     */   
/*     */   private void cleanup() {
/* 183 */     if (this.bb != null) {
/*     */       
/* 185 */       BufferUtil.deallocate(this.bb);
/* 186 */       this.bb = null;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private Matrix4f readMatrix4f() {
/* 192 */     Matrix4f matrix = new Matrix4f();
/*     */     
/* 194 */     matrix.m00 = this.bb.getFloat();
/* 195 */     matrix.m01 = this.bb.getFloat();
/* 196 */     matrix.m02 = this.bb.getFloat();
/* 197 */     matrix.m03 = this.bb.getFloat();
/*     */     
/* 199 */     matrix.m10 = this.bb.getFloat();
/* 200 */     matrix.m11 = this.bb.getFloat();
/* 201 */     matrix.m12 = this.bb.getFloat();
/* 202 */     matrix.m13 = this.bb.getFloat();
/*     */     
/* 204 */     matrix.m20 = this.bb.getFloat();
/* 205 */     matrix.m21 = this.bb.getFloat();
/* 206 */     matrix.m22 = this.bb.getFloat();
/* 207 */     matrix.m23 = this.bb.getFloat();
/*     */     
/* 209 */     matrix.m30 = this.bb.getFloat();
/* 210 */     matrix.m31 = this.bb.getFloat();
/* 211 */     matrix.m32 = this.bb.getFloat();
/* 212 */     matrix.m33 = this.bb.getFloat();
/*     */     
/* 214 */     return matrix;
/*     */   }
/*     */ 
/*     */   
/*     */   private void readMatrix4fButDoNotSave() {
/* 219 */     this.bb.getFloat();
/* 220 */     this.bb.getFloat();
/* 221 */     this.bb.getFloat();
/* 222 */     this.bb.getFloat();
/*     */     
/* 224 */     this.bb.getFloat();
/* 225 */     this.bb.getFloat();
/* 226 */     this.bb.getFloat();
/* 227 */     this.bb.getFloat();
/*     */     
/* 229 */     this.bb.getFloat();
/* 230 */     this.bb.getFloat();
/* 231 */     this.bb.getFloat();
/* 232 */     this.bb.getFloat();
/*     */     
/* 234 */     this.bb.getFloat();
/* 235 */     this.bb.getFloat();
/* 236 */     this.bb.getFloat();
/* 237 */     this.bb.getFloat();
/*     */   }
/*     */ 
/*     */   
/*     */   private String readStringGivenLength(ByteBuffer byteBuffer, int length) {
/* 242 */     if (length > 65535)
/*     */     {
/* 244 */       throw GameCrashedException.forFailure("String too long!");
/*     */     }
/*     */     
/* 247 */     byteBuffer.get(stringByteArray, 0, length);
/*     */ 
/*     */     
/*     */     try {
/* 251 */       return new String(stringByteArray, 0, length, "UTF-8");
/*     */     }
/* 253 */     catch (UnsupportedEncodingException e) {
/*     */ 
/*     */       
/* 256 */       throw GameCrashedException.forFailure("Impossible encoding error, alert devs.", e);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\model\wom\WOMAnimationLoader.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */