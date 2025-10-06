/*     */ package com.wurmonline.client.renderer;
/*     */ 
/*     */ import com.wurmonline.client.util.BufferUtil;
/*     */ import java.nio.FloatBuffer;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Frustum
/*     */ {
/*  29 */   private float[][] m_Frustum = new float[6][4];
/*     */   
/*     */   public boolean surfaceVisible;
/*     */   public boolean cavesVisible;
/*     */   public final boolean isReflection;
/*     */   public final boolean isPick;
/*     */   public final boolean controlVisible;
/*  36 */   public final float[] modelviewMatrix = new float[16];
/*  37 */   public final float[] projectionMatrix = new float[16];
/*     */   
/*  39 */   public static final FloatBuffer modelviewBuffer = BufferUtil.newFloatBuffer(16);
/*  40 */   public static final FloatBuffer projectionBuffer = BufferUtil.newFloatBuffer(16);
/*     */   
/*     */   private static final int RIGHT = 0;
/*     */   
/*     */   private static final int LEFT = 1;
/*     */   
/*     */   private static final int BOTTOM = 2;
/*     */   
/*     */   private static final int TOP = 3;
/*     */   
/*     */   private static final int BACK = 4;
/*     */   
/*     */   private static final int FRONT = 5;
/*     */   private static final int A = 0;
/*     */   private static final int B = 1;
/*     */   private static final int C = 2;
/*     */   private static final int D = 3;
/*     */   public static final int HIDDEN = 0;
/*     */   public static final int VISIBLE = 1;
/*     */   public static final int FULLY_VISIBLE = 2;
/*  60 */   public static final Frustum mainFrustum = new Frustum(false, false, true);
/*  61 */   public static final Frustum reflectionFrustum = new Frustum(true, false, false);
/*  62 */   public static final Frustum pickFrustum = new Frustum(false, true, false);
/*     */   
/*  64 */   public static final Frustum visibleFrustum = new VisibleFrustum();
/*  65 */   public static final Frustum invisibleFrustum = new InvisibleFrustum();
/*     */ 
/*     */ 
/*     */   
/*     */   public static final boolean DEBUG = false;
/*     */ 
/*     */   
/*     */   final float[][] corners;
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateFrustum(Matrix projection, Matrix view) {
/*  77 */     calculateFrustum(projection, view);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void calculateFrustum(Matrix projection, Matrix view) {
/*  88 */     float[] clip = new float[16];
/*     */     
/*  90 */     projection.get(this.projectionMatrix);
/*  91 */     view.get(this.modelviewMatrix);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  96 */     clip[0] = this.modelviewMatrix[0] * this.projectionMatrix[0] + this.modelviewMatrix[1] * this.projectionMatrix[4] + this.modelviewMatrix[2] * this.projectionMatrix[8] + this.modelviewMatrix[3] * this.projectionMatrix[12];
/*  97 */     clip[1] = this.modelviewMatrix[0] * this.projectionMatrix[1] + this.modelviewMatrix[1] * this.projectionMatrix[5] + this.modelviewMatrix[2] * this.projectionMatrix[9] + this.modelviewMatrix[3] * this.projectionMatrix[13];
/*  98 */     clip[2] = this.modelviewMatrix[0] * this.projectionMatrix[2] + this.modelviewMatrix[1] * this.projectionMatrix[6] + this.modelviewMatrix[2] * this.projectionMatrix[10] + this.modelviewMatrix[3] * this.projectionMatrix[14];
/*  99 */     clip[3] = this.modelviewMatrix[0] * this.projectionMatrix[3] + this.modelviewMatrix[1] * this.projectionMatrix[7] + this.modelviewMatrix[2] * this.projectionMatrix[11] + this.modelviewMatrix[3] * this.projectionMatrix[15];
/*     */     
/* 101 */     clip[4] = this.modelviewMatrix[4] * this.projectionMatrix[0] + this.modelviewMatrix[5] * this.projectionMatrix[4] + this.modelviewMatrix[6] * this.projectionMatrix[8] + this.modelviewMatrix[7] * this.projectionMatrix[12];
/* 102 */     clip[5] = this.modelviewMatrix[4] * this.projectionMatrix[1] + this.modelviewMatrix[5] * this.projectionMatrix[5] + this.modelviewMatrix[6] * this.projectionMatrix[9] + this.modelviewMatrix[7] * this.projectionMatrix[13];
/* 103 */     clip[6] = this.modelviewMatrix[4] * this.projectionMatrix[2] + this.modelviewMatrix[5] * this.projectionMatrix[6] + this.modelviewMatrix[6] * this.projectionMatrix[10] + this.modelviewMatrix[7] * this.projectionMatrix[14];
/* 104 */     clip[7] = this.modelviewMatrix[4] * this.projectionMatrix[3] + this.modelviewMatrix[5] * this.projectionMatrix[7] + this.modelviewMatrix[6] * this.projectionMatrix[11] + this.modelviewMatrix[7] * this.projectionMatrix[15];
/*     */     
/* 106 */     clip[8] = this.modelviewMatrix[8] * this.projectionMatrix[0] + this.modelviewMatrix[9] * this.projectionMatrix[4] + this.modelviewMatrix[10] * this.projectionMatrix[8] + this.modelviewMatrix[11] * this.projectionMatrix[12];
/* 107 */     clip[9] = this.modelviewMatrix[8] * this.projectionMatrix[1] + this.modelviewMatrix[9] * this.projectionMatrix[5] + this.modelviewMatrix[10] * this.projectionMatrix[9] + this.modelviewMatrix[11] * this.projectionMatrix[13];
/* 108 */     clip[10] = this.modelviewMatrix[8] * this.projectionMatrix[2] + this.modelviewMatrix[9] * this.projectionMatrix[6] + this.modelviewMatrix[10] * this.projectionMatrix[10] + this.modelviewMatrix[11] * this.projectionMatrix[14];
/* 109 */     clip[11] = this.modelviewMatrix[8] * this.projectionMatrix[3] + this.modelviewMatrix[9] * this.projectionMatrix[7] + this.modelviewMatrix[10] * this.projectionMatrix[11] + this.modelviewMatrix[11] * this.projectionMatrix[15];
/*     */     
/* 111 */     clip[12] = this.modelviewMatrix[12] * this.projectionMatrix[0] + this.modelviewMatrix[13] * this.projectionMatrix[4] + this.modelviewMatrix[14] * this.projectionMatrix[8] + this.modelviewMatrix[15] * this.projectionMatrix[12];
/* 112 */     clip[13] = this.modelviewMatrix[12] * this.projectionMatrix[1] + this.modelviewMatrix[13] * this.projectionMatrix[5] + this.modelviewMatrix[14] * this.projectionMatrix[9] + this.modelviewMatrix[15] * this.projectionMatrix[13];
/* 113 */     clip[14] = this.modelviewMatrix[12] * this.projectionMatrix[2] + this.modelviewMatrix[13] * this.projectionMatrix[6] + this.modelviewMatrix[14] * this.projectionMatrix[10] + this.modelviewMatrix[15] * this.projectionMatrix[14];
/* 114 */     clip[15] = this.modelviewMatrix[12] * this.projectionMatrix[3] + this.modelviewMatrix[13] * this.projectionMatrix[7] + this.modelviewMatrix[14] * this.projectionMatrix[11] + this.modelviewMatrix[15] * this.projectionMatrix[15];
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 119 */     this.m_Frustum[0][0] = clip[3] - clip[0];
/* 120 */     this.m_Frustum[0][1] = clip[7] - clip[4];
/* 121 */     this.m_Frustum[0][2] = clip[11] - clip[8];
/* 122 */     this.m_Frustum[0][3] = clip[15] - clip[12];
/*     */ 
/*     */     
/* 125 */     this.m_Frustum[1][0] = clip[3] + clip[0];
/* 126 */     this.m_Frustum[1][1] = clip[7] + clip[4];
/* 127 */     this.m_Frustum[1][2] = clip[11] + clip[8];
/* 128 */     this.m_Frustum[1][3] = clip[15] + clip[12];
/*     */ 
/*     */     
/* 131 */     this.m_Frustum[2][0] = clip[3] + clip[1];
/* 132 */     this.m_Frustum[2][1] = clip[7] + clip[5];
/* 133 */     this.m_Frustum[2][2] = clip[11] + clip[9];
/* 134 */     this.m_Frustum[2][3] = clip[15] + clip[13];
/*     */ 
/*     */     
/* 137 */     this.m_Frustum[3][0] = clip[3] - clip[1];
/* 138 */     this.m_Frustum[3][1] = clip[7] - clip[5];
/* 139 */     this.m_Frustum[3][2] = clip[11] - clip[9];
/* 140 */     this.m_Frustum[3][3] = clip[15] - clip[13];
/*     */ 
/*     */     
/* 143 */     this.m_Frustum[4][0] = clip[3] - clip[2];
/* 144 */     this.m_Frustum[4][1] = clip[7] - clip[6];
/* 145 */     this.m_Frustum[4][2] = clip[11] - clip[10];
/* 146 */     this.m_Frustum[4][3] = clip[15] - clip[14];
/*     */ 
/*     */     
/* 149 */     this.m_Frustum[5][0] = clip[3] + clip[2];
/* 150 */     this.m_Frustum[5][1] = clip[7] + clip[6];
/* 151 */     this.m_Frustum[5][2] = clip[11] + clip[10];
/* 152 */     this.m_Frustum[5][3] = clip[15] + clip[14];
/*     */     
/* 154 */     for (int side = 0; side < 6; side++) {
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 159 */       float magnitude = (float)Math.sqrt((this.m_Frustum[side][0] * this.m_Frustum[side][0] + this.m_Frustum[side][1] * this.m_Frustum[side][1] + this.m_Frustum[side][2] * this.m_Frustum[side][2]));
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 164 */       this.m_Frustum[side][0] = this.m_Frustum[side][0] / magnitude;
/* 165 */       this.m_Frustum[side][1] = this.m_Frustum[side][1] / magnitude;
/* 166 */       this.m_Frustum[side][2] = this.m_Frustum[side][2] / magnitude;
/* 167 */       this.m_Frustum[side][3] = this.m_Frustum[side][3] / magnitude;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   final float distanceTo(int plane, float x, float h, float y) {
/* 176 */     return this.m_Frustum[plane][0] * x + this.m_Frustum[plane][1] * h + this.m_Frustum[plane][2] * y + this.m_Frustum[plane][3];
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   final int pointInFrustum(float x, float h, float y) {
/* 187 */     int result = 2;
/*     */     
/* 189 */     for (int i = 0; i < 6; i++) {
/*     */       
/* 191 */       if (distanceTo(i, x, h, y) < 0.0F)
/*     */       {
/* 193 */         return 0;
/*     */       }
/*     */     } 
/*     */     
/* 197 */     return 2;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int sphereInFrustum(float x, float h, float y, float radius) {
/* 205 */     int result = 2;
/*     */     
/* 207 */     for (int i = 0; i < 6; i++) {
/*     */       
/* 209 */       float distance = distanceTo(i, x, h, y);
/* 210 */       if (distance < -radius)
/*     */       {
/*     */         
/* 213 */         return 0;
/*     */       }
/* 215 */       if (distance < radius)
/*     */       {
/*     */         
/* 218 */         result = 1;
/*     */       }
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 224 */     return result;
/*     */   }
/*     */   public Frustum(boolean isReflection, boolean isPick, boolean controlVisible) {
/* 227 */     this.corners = new float[8][3];
/*     */     this.isReflection = isReflection;
/*     */     this.isPick = isPick;
/*     */     this.controlVisible = controlVisible;
/*     */   }
/*     */   int boxInFrustum(float x0, float h0, float y0, float x1, float h1, float y1) {
/* 233 */     int result = 2;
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
/* 247 */     this.corners[0][0] = x0;
/* 248 */     this.corners[0][1] = h0;
/* 249 */     this.corners[0][2] = y0;
/*     */     
/* 251 */     this.corners[1][0] = x1;
/* 252 */     this.corners[1][1] = h0;
/* 253 */     this.corners[1][2] = y0;
/*     */     
/* 255 */     this.corners[2][0] = x0;
/* 256 */     this.corners[2][1] = h1;
/* 257 */     this.corners[2][2] = y0;
/*     */     
/* 259 */     this.corners[3][0] = x0;
/* 260 */     this.corners[3][1] = h0;
/* 261 */     this.corners[3][2] = y1;
/*     */     
/* 263 */     this.corners[4][0] = x0;
/* 264 */     this.corners[4][1] = h1;
/* 265 */     this.corners[4][2] = y1;
/*     */     
/* 267 */     this.corners[5][0] = x1;
/* 268 */     this.corners[5][1] = h0;
/* 269 */     this.corners[5][2] = y1;
/*     */     
/* 271 */     this.corners[6][0] = x1;
/* 272 */     this.corners[6][1] = h1;
/* 273 */     this.corners[6][2] = y0;
/*     */     
/* 275 */     this.corners[7][0] = x1;
/* 276 */     this.corners[7][1] = h1;
/* 277 */     this.corners[7][2] = y1;
/*     */     
/* 279 */     for (int i = 0; i < 6; i++) {
/*     */       
/* 281 */       int inside = 0;
/* 282 */       int outside = 0;
/*     */       
/* 284 */       for (int c = 0; c < 8 && (inside == 0 || outside == 0); c++) {
/*     */         
/* 286 */         if (distanceTo(i, this.corners[c][0], this.corners[c][1], this.corners[c][2]) < 0.0F) {
/*     */ 
/*     */           
/* 289 */           outside++;
/*     */         
/*     */         }
/*     */         else {
/*     */           
/* 294 */           inside++;
/*     */         } 
/*     */       } 
/*     */ 
/*     */       
/* 299 */       if (inside == 0)
/*     */       {
/*     */         
/* 302 */         return 0;
/*     */       }
/*     */       
/* 305 */       if (outside > 0)
/*     */       {
/*     */         
/* 308 */         result = 1;
/*     */       }
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 314 */     return result;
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
/*     */   public boolean boxInFrustumQuick(float x0, float h0, float y0, float x1, float h1, float y1) {
/* 332 */     for (int i = 0; i < 6; i++) {
/*     */       
/* 334 */       if (distanceTo(i, x0, h0, y0) < 0.0F)
/*     */       {
/* 336 */         if (distanceTo(i, x1, h0, y0) < 0.0F)
/*     */         {
/* 338 */           if (distanceTo(i, x0, h1, y0) < 0.0F)
/*     */           {
/* 340 */             if (distanceTo(i, x0, h0, y1) < 0.0F)
/*     */             {
/* 342 */               if (distanceTo(i, x0, h1, y1) < 0.0F)
/*     */               {
/* 344 */                 if (distanceTo(i, x1, h0, y1) < 0.0F)
/*     */                 {
/* 346 */                   if (distanceTo(i, x1, h1, y0) < 0.0F)
/*     */                   {
/* 348 */                     if (distanceTo(i, x1, h1, y1) < 0.0F)
/*     */                     {
/* 350 */                       return false; }  }  }  }  }  }  } 
/*     */       }
/*     */     } 
/* 353 */     return true;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\Frustum.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */