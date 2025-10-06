/*     */ package com.mojang.joxsi.renderer;
/*     */ 
/*     */ import com.mojang.joxsi.Envelope;
/*     */ import com.mojang.joxsi.Shape;
/*     */ import com.mojang.joxsi.TriangleList;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.nio.ByteOrder;
/*     */ import java.nio.FloatBuffer;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class EnvelopeBuilder
/*     */ {
/*     */   public FloatBuffer vertexBuffer2;
/*     */   public FloatBuffer normalBuffer2;
/*     */   public FloatBuffer colorBuffer2;
/*     */   public FloatBuffer[] texCoordBuffers2;
/*     */   private float[] vertexBuffer;
/*     */   private float[] normalBuffer;
/*     */   private float[] colorBuffer;
/*     */   private float[][] texCoordBuffers;
/*     */   private boolean normalize = false;
/*     */   
/*     */   public EnvelopeBuilder() {
/*  26 */     this.texCoordBuffers2 = new FloatBuffer[4];
/*  27 */     this.texCoordBuffers = new float[4][];
/*     */   }
/*     */   
/*     */   private static FloatBuffer allocateDirectFloatBuffer(int i) {
/*  31 */     return ByteBuffer.allocateDirect(i * 4).order(
/*  32 */         ByteOrder.nativeOrder()).asFloatBuffer();
/*     */   }
/*     */   
/*     */   private void ensureBufferSize(int i) {
/*  36 */     if (this.vertexBuffer == null || this.vertexBuffer.length < i * 3) {
/*  37 */       this.vertexBuffer2 = allocateDirectFloatBuffer(i * 3);
/*  38 */       this.normalBuffer2 = allocateDirectFloatBuffer(i * 3);
/*  39 */       this.colorBuffer2 = allocateDirectFloatBuffer(i * 4);
/*  40 */       for (int i_0_ = 0; i_0_ < 4; i_0_++)
/*  41 */         this.texCoordBuffers2[i_0_] = allocateDirectFloatBuffer(i * 2); 
/*  42 */       this.vertexBuffer = new float[i * 3];
/*  43 */       this.normalBuffer = new float[i * 3];
/*  44 */       this.colorBuffer = new float[i * 4];
/*  45 */       for (int i_1_ = 0; i_1_ < 4; i_1_++)
/*  46 */         this.texCoordBuffers[i_1_] = new float[i * 2]; 
/*     */     } 
/*     */   }
/*     */   
/*     */   public void buildBuffers(TriangleList trianglelist) {
/*  51 */     ensureBufferSize(trianglelist.vertices);
/*  52 */     if (trianglelist.envelopes != null) {
/*  53 */       applyEnvelopes(trianglelist);
/*     */     } else {
/*  55 */       Shape shape = trianglelist.shape; int i;
/*  56 */       for (i = 0; i < trianglelist.vertices; i++) {
/*  57 */         this.vertexBuffer[i * 3 + 0] = 
/*  58 */           shape.vertexBuffer[
/*  59 */             trianglelist.vertexIndexes[i] * 3 + 0];
/*  60 */         this.vertexBuffer[i * 3 + 1] = 
/*  61 */           shape.vertexBuffer[
/*  62 */             trianglelist.vertexIndexes[i] * 3 + 1];
/*  63 */         this.vertexBuffer[i * 3 + 2] = 
/*  64 */           shape.vertexBuffer[
/*  65 */             trianglelist.vertexIndexes[i] * 3 + 2];
/*     */       } 
/*  67 */       this.vertexBuffer2.clear();
/*  68 */       this.vertexBuffer2.put(this.vertexBuffer);
/*  69 */       if (trianglelist.hasNormals) {
/*  70 */         for (i = 0; i < trianglelist.vertices; i++) {
/*  71 */           this.normalBuffer[i * 3 + 0] = 
/*  72 */             shape.normalBuffer[
/*  73 */               trianglelist.normalIndexes[i] * 3 + 0];
/*  74 */           this.normalBuffer[i * 3 + 1] = 
/*  75 */             shape.normalBuffer[
/*  76 */               trianglelist.normalIndexes[i] * 3 + 1];
/*  77 */           this.normalBuffer[i * 3 + 2] = 
/*  78 */             shape.normalBuffer[
/*  79 */               trianglelist.normalIndexes[i] * 3 + 2];
/*     */         } 
/*  81 */         this.normalBuffer2.clear();
/*  82 */         this.normalBuffer2.put(this.normalBuffer);
/*     */       } 
/*     */     } 
/*  85 */     buildColorAndUvBuffers(trianglelist);
/*     */   }
/*     */   
/*     */   private void applyEnvelopes(TriangleList trianglelist) {
/*  89 */     Envelope[] envelopes = trianglelist.envelopes;
/*  90 */     boolean bool = trianglelist.hasNormals;
/*  91 */     Shape shape = trianglelist.shape;
/*  92 */     for (int i = 0; i < trianglelist.vertices; i++) {
/*  93 */       int i_2_ = trianglelist.vertexIndexes[i];
/*  94 */       float f = shape.vertexBuffer[i_2_ * 3 + 0];
/*  95 */       float f_3_ = shape.vertexBuffer[i_2_ * 3 + 1];
/*  96 */       float f_4_ = shape.vertexBuffer[i_2_ * 3 + 2];
/*  97 */       float f_5_ = 0.0F;
/*  98 */       float f_6_ = 0.0F;
/*  99 */       float f_7_ = 0.0F;
/* 100 */       if (i_2_ < trianglelist.envelopeCounts.length) {
/* 101 */         for (int i_8_ = 0; i_8_ < trianglelist.envelopeCounts[i_2_]; 
/* 102 */           i_8_++) {
/* 103 */           float f_9_ = trianglelist.envelopeWeights[i_8_][i_2_];
/* 104 */           float[] fs = 
/* 105 */             (envelopes[trianglelist.envelopeIndexes[i_8_][i_2_]]).deformationMatrix;
/*     */           
/* 107 */           f_5_ += (fs[0] * f + fs[4] * f_3_ + fs[8] * f_4_ + fs[12]) * 
/* 108 */             f_9_;
/* 109 */           f_6_ += (fs[1] * f + fs[5] * f_3_ + fs[9] * f_4_ + fs[13]) * 
/* 110 */             f_9_;
/* 111 */           f_7_ += (fs[2] * f + fs[6] * f_3_ + fs[10] * f_4_ + 
/* 112 */             fs[14]) * f_9_;
/*     */         } 
/*     */       }
/* 115 */       this.vertexBuffer[i * 3 + 0] = f_5_;
/* 116 */       this.vertexBuffer[i * 3 + 1] = f_6_;
/* 117 */       this.vertexBuffer[i * 3 + 2] = f_7_;
/* 118 */       if (bool) {
/* 119 */         int i_10_ = trianglelist.normalIndexes[i];
/* 120 */         float f_11_ = shape.normalBuffer[i_10_ * 3 + 0];
/* 121 */         float f_12_ = shape.normalBuffer[i_10_ * 3 + 1];
/* 122 */         float f_13_ = shape.normalBuffer[i_10_ * 3 + 2];
/* 123 */         f_5_ = 0.0F;
/* 124 */         f_6_ = 0.0F;
/* 125 */         f_7_ = 0.0F;
/* 126 */         if (i_2_ < trianglelist.envelopeCounts.length) {
/* 127 */           int i_14_ = 0;
/* 128 */           for (; i_14_ < trianglelist.envelopeCounts[i_2_]; i_14_++) {
/* 129 */             float f_15_ = 
/* 130 */               trianglelist.envelopeWeights[i_14_][i_2_];
/* 131 */             float[] fs = 
/* 132 */               (envelopes[
/* 133 */                 trianglelist.envelopeIndexes[i_14_][i_2_]]).deformationMatrix;
/*     */             
/* 135 */             f_5_ += (fs[0] * f_11_ + fs[4] * f_12_ + 
/* 136 */               fs[8] * f_13_) * f_15_;
/* 137 */             f_6_ += (fs[1] * f_11_ + fs[5] * f_12_ + 
/* 138 */               fs[9] * f_13_) * f_15_;
/* 139 */             f_7_ += (fs[2] * f_11_ + fs[6] * f_12_ + 
/* 140 */               fs[10] * f_13_) * f_15_;
/*     */           } 
/*     */         } 
/* 143 */         if (this.normalize) {
/* 144 */           float f_16_ = 
/* 145 */             (float)(1.0D / 
/*     */             
/* 147 */             Math.sqrt((f_5_ * f_5_ + f_6_ * f_6_ + f_7_ * f_7_)));
/* 148 */           this.normalBuffer[i * 3 + 0] = f_5_ * f_16_;
/* 149 */           this.normalBuffer[i * 3 + 1] = f_6_ * f_16_;
/* 150 */           this.normalBuffer[i * 3 + 2] = f_7_ * f_16_;
/*     */         } else {
/* 152 */           this.normalBuffer[i * 3 + 0] = f_5_;
/* 153 */           this.normalBuffer[i * 3 + 1] = f_6_;
/* 154 */           this.normalBuffer[i * 3 + 2] = f_7_;
/*     */         } 
/*     */       } 
/*     */     } 
/* 158 */     this.vertexBuffer2.clear();
/* 159 */     this.vertexBuffer2.put(this.vertexBuffer);
/* 160 */     if (bool) {
/* 161 */       this.normalBuffer2.clear();
/* 162 */       this.normalBuffer2.put(this.normalBuffer);
/*     */     } 
/*     */   }
/*     */   
/*     */   private void buildColorAndUvBuffers(TriangleList trianglelist) {
/* 167 */     boolean bool = trianglelist.hasColors;
/* 168 */     Shape shape = trianglelist.shape;
/* 169 */     if (bool) {
/* 170 */       for (int j = 0; j < trianglelist.vertices; j++) {
/* 171 */         int i_17_ = trianglelist.colorIndexes[j];
/* 172 */         this.colorBuffer[j * 4 + 0] = shape.colorBuffer[i_17_ * 4 + 0];
/* 173 */         this.colorBuffer[j * 4 + 1] = shape.colorBuffer[i_17_ * 4 + 1];
/* 174 */         this.colorBuffer[j * 4 + 2] = shape.colorBuffer[i_17_ * 4 + 2];
/* 175 */         this.colorBuffer[j * 4 + 3] = shape.colorBuffer[i_17_ * 4 + 3];
/*     */       } 
/* 177 */       this.colorBuffer2.clear();
/* 178 */       this.colorBuffer2.put(this.colorBuffer);
/*     */     } 
/* 180 */     for (int i = 0; i < trianglelist.hasTexCoords.length; i++) {
/* 181 */       if (trianglelist.hasTexCoords[i]) {
/* 182 */         for (int i_18_ = 0; i_18_ < trianglelist.vertices; i_18_++) {
/* 183 */           int i_19_ = trianglelist.texCoordIndexes[i][i_18_];
/* 184 */           this.texCoordBuffers[i][i_18_ * 2 + 0] = 
/* 185 */             shape.texCoordBuffer[i][i_19_ * 2 + 0];
/* 186 */           this.texCoordBuffers[i][i_18_ * 2 + 1] = 
/* 187 */             shape.texCoordBuffer[i][i_19_ * 2 + 1];
/*     */         } 
/* 189 */         this.texCoordBuffers2[i].clear();
/* 190 */         this.texCoordBuffers2[i].put(this.texCoordBuffers[i]);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\mojang\joxsi\renderer\EnvelopeBuilder.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */