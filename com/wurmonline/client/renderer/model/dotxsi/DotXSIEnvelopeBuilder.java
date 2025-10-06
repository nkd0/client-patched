/*     */ package com.wurmonline.client.renderer.model.dotxsi;
/*     */ 
/*     */ import com.mojang.joxsi.Envelope;
/*     */ import com.mojang.joxsi.Shape;
/*     */ import com.mojang.joxsi.TriangleList;
/*     */ import com.wurmonline.client.renderer.model.ModelDataBounds;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ final class DotXSIEnvelopeBuilder
/*     */ {
/*     */   private static final int NUM_ELEMENTS = 8;
/*     */   private float[] vertexBuffer;
/*  18 */   private int numVertex = 0;
/*     */ 
/*     */   
/*     */   private final boolean normalize = false;
/*     */ 
/*     */ 
/*     */   
/*     */   DotXSIEnvelopeBuilder() {
/*  26 */     reset();
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  31 */     ensureBufferSize(12000);
/*     */   }
/*     */ 
/*     */   
/*     */   public void reset() {
/*  36 */     this.numVertex = 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getNumVertex() {
/*  41 */     return this.numVertex;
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
/*     */   private void ensureBufferSize(int vertices) {
/*  54 */     if (this.vertexBuffer == null || this.vertexBuffer.length < (this.numVertex + vertices) * 8) {
/*     */       
/*  56 */       float[] prevVertex = this.vertexBuffer;
/*  57 */       this.vertexBuffer = new float[(this.numVertex + vertices) * 8];
/*  58 */       if (this.numVertex > 0)
/*     */       {
/*  60 */         System.arraycopy(prevVertex, 0, this.vertexBuffer, 0, this.numVertex * 8);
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
/*     */   void buildBuffers(TriangleList triangleList) {
/*  74 */     ensureBufferSize(triangleList.vertices);
/*     */     
/*  76 */     if (triangleList.envelopes != null) {
/*     */ 
/*     */       
/*  79 */       applyEnvelopes(triangleList);
/*     */     }
/*     */     else {
/*     */       
/*  83 */       Shape shape = triangleList.shape;
/*     */ 
/*     */       
/*  86 */       for (int i = 0; i < triangleList.vertices; i++) {
/*     */         
/*  88 */         this.vertexBuffer[(this.numVertex + i) * 8 + 0] = shape.vertexBuffer[triangleList.vertexIndexes[i] * 3 + 0];
/*  89 */         this.vertexBuffer[(this.numVertex + i) * 8 + 1] = shape.vertexBuffer[triangleList.vertexIndexes[i] * 3 + 1];
/*  90 */         this.vertexBuffer[(this.numVertex + i) * 8 + 2] = shape.vertexBuffer[triangleList.vertexIndexes[i] * 3 + 2];
/*     */         
/*  92 */         if (triangleList.hasNormals) {
/*     */ 
/*     */           
/*  95 */           this.vertexBuffer[(this.numVertex + i) * 8 + 3] = shape.normalBuffer[triangleList.normalIndexes[i] * 3 + 0];
/*  96 */           this.vertexBuffer[(this.numVertex + i) * 8 + 4] = shape.normalBuffer[triangleList.normalIndexes[i] * 3 + 1];
/*  97 */           this.vertexBuffer[(this.numVertex + i) * 8 + 5] = shape.normalBuffer[triangleList.normalIndexes[i] * 3 + 2];
/*     */         }
/*     */         else {
/*     */           
/* 101 */           this.vertexBuffer[(this.numVertex + i) * 8 + 3] = 0.0F;
/* 102 */           this.vertexBuffer[(this.numVertex + i) * 8 + 4] = 1.0F;
/* 103 */           this.vertexBuffer[(this.numVertex + i) * 8 + 5] = 0.0F;
/*     */         } 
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
/* 119 */         if (triangleList.hasTexCoords[0]) {
/*     */ 
/*     */           
/* 122 */           int texCoordIndex = triangleList.texCoordIndexes[0][i];
/* 123 */           this.vertexBuffer[(this.numVertex + i) * 8 + 6] = shape.texCoordBuffer[0][texCoordIndex * 2 + 0];
/* 124 */           this.vertexBuffer[(this.numVertex + i) * 8 + 7] = 1.0F - shape.texCoordBuffer[0][texCoordIndex * 2 + 1];
/*     */         }
/*     */         else {
/*     */           
/* 128 */           this.vertexBuffer[(this.numVertex + i) * 8 + 6] = 0.0F;
/* 129 */           this.vertexBuffer[(this.numVertex + i) * 8 + 7] = 0.0F;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 134 */     this.numVertex += triangleList.vertices;
/*     */   }
/*     */ 
/*     */   
/*     */   ModelDataBounds calcBounds(TriangleList triangleList) {
/* 139 */     if (triangleList.envelopes != null)
/*     */     {
/*     */       
/* 142 */       return calcEnvelopeBounds(triangleList);
/*     */     }
/*     */ 
/*     */     
/* 146 */     Shape shape = triangleList.shape;
/*     */     
/* 148 */     ModelDataBounds bounds = new ModelDataBounds();
/* 149 */     for (int i = 0; i < triangleList.vertices; i++) {
/*     */       
/* 151 */       float x = shape.vertexBuffer[triangleList.vertexIndexes[i] * 3 + 0];
/* 152 */       float h = shape.vertexBuffer[triangleList.vertexIndexes[i] * 3 + 1];
/* 153 */       float y = shape.vertexBuffer[triangleList.vertexIndexes[i] * 3 + 2];
/* 154 */       bounds.growToFit(x, h, y);
/*     */     } 
/*     */     
/* 157 */     return bounds;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private ModelDataBounds calcEnvelopeBounds(TriangleList triangleList) {
/* 168 */     ModelDataBounds bounds = new ModelDataBounds();
/* 169 */     Envelope[] envelopes = triangleList.envelopes;
/*     */     
/* 171 */     Shape shape = triangleList.shape;
/*     */ 
/*     */     
/* 174 */     for (int i = 0; i < triangleList.vertices; i++) {
/*     */       
/* 176 */       int vertex = triangleList.vertexIndexes[i];
/*     */ 
/*     */       
/* 179 */       float xv = shape.vertexBuffer[vertex * 3 + 0];
/* 180 */       float hv = shape.vertexBuffer[vertex * 3 + 1];
/* 181 */       float yv = shape.vertexBuffer[vertex * 3 + 2];
/*     */       
/* 183 */       float x = 0.0F;
/* 184 */       float h = 0.0F;
/* 185 */       float y = 0.0F;
/*     */       
/* 187 */       for (int j = 0; j < triangleList.envelopeCounts[vertex]; j++) {
/*     */         
/* 189 */         float weight = triangleList.envelopeWeights[j][vertex];
/* 190 */         float[] mtrx = (envelopes[triangleList.envelopeIndexes[j][vertex]]).deformationMatrix;
/*     */ 
/*     */         
/* 193 */         x += (mtrx[0] * xv + mtrx[4] * hv + mtrx[8] * yv + mtrx[12]) * weight;
/* 194 */         h += (mtrx[1] * xv + mtrx[5] * hv + mtrx[9] * yv + mtrx[13]) * weight;
/* 195 */         y += (mtrx[2] * xv + mtrx[6] * hv + mtrx[10] * yv + mtrx[14]) * weight;
/*     */       } 
/* 197 */       bounds.growToFit(x, h, y);
/*     */     } 
/* 199 */     return bounds;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void applyEnvelopes(TriangleList triangleList) {
/* 210 */     Envelope[] envelopes = triangleList.envelopes;
/*     */     
/* 212 */     boolean hasNormals = triangleList.hasNormals;
/* 213 */     Shape shape = triangleList.shape;
/*     */ 
/*     */     
/* 216 */     for (int i = 0; i < triangleList.vertices; i++) {
/*     */       
/* 218 */       int vertex = triangleList.vertexIndexes[i];
/*     */ 
/*     */       
/* 221 */       float xv = shape.vertexBuffer[vertex * 3 + 0];
/* 222 */       float hv = shape.vertexBuffer[vertex * 3 + 1];
/* 223 */       float yv = shape.vertexBuffer[vertex * 3 + 2];
/*     */       
/* 225 */       float x = 0.0F;
/* 226 */       float h = 0.0F;
/* 227 */       float y = 0.0F;
/*     */       
/* 229 */       for (int j = 0; j < triangleList.envelopeCounts[vertex]; j++) {
/*     */         
/* 231 */         float weight = triangleList.envelopeWeights[j][vertex];
/* 232 */         float[] mtrx = (envelopes[triangleList.envelopeIndexes[j][vertex]]).deformationMatrix;
/*     */ 
/*     */         
/* 235 */         x += (mtrx[0] * xv + mtrx[4] * hv + mtrx[8] * yv + mtrx[12]) * weight;
/* 236 */         h += (mtrx[1] * xv + mtrx[5] * hv + mtrx[9] * yv + mtrx[13]) * weight;
/* 237 */         y += (mtrx[2] * xv + mtrx[6] * hv + mtrx[10] * yv + mtrx[14]) * weight;
/*     */       } 
/* 239 */       this.vertexBuffer[(this.numVertex + i) * 8 + 0] = x;
/* 240 */       this.vertexBuffer[(this.numVertex + i) * 8 + 1] = h;
/* 241 */       this.vertexBuffer[(this.numVertex + i) * 8 + 2] = y;
/*     */       
/* 243 */       if (hasNormals) {
/*     */         
/* 245 */         int normal = triangleList.normalIndexes[i];
/*     */ 
/*     */         
/* 248 */         float xn = shape.normalBuffer[normal * 3 + 0];
/* 249 */         float hn = shape.normalBuffer[normal * 3 + 1];
/* 250 */         float yn = shape.normalBuffer[normal * 3 + 2];
/*     */         
/* 252 */         x = 0.0F;
/* 253 */         h = 0.0F;
/* 254 */         y = 0.0F;
/*     */         
/* 256 */         for (int k = 0; k < triangleList.envelopeCounts[vertex]; k++) {
/*     */           
/* 258 */           float weight = triangleList.envelopeWeights[k][vertex];
/* 259 */           float[] mtrx = (envelopes[triangleList.envelopeIndexes[k][vertex]]).deformationMatrix;
/*     */ 
/*     */           
/* 262 */           x += (mtrx[0] * xn + mtrx[4] * hn + mtrx[8] * yn) * weight;
/* 263 */           h += (mtrx[1] * xn + mtrx[5] * hn + mtrx[9] * yn) * weight;
/* 264 */           y += (mtrx[2] * xn + mtrx[6] * hn + mtrx[10] * yn) * weight;
/*     */         } 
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
/* 278 */         this.vertexBuffer[(this.numVertex + i) * 8 + 3] = x;
/* 279 */         this.vertexBuffer[(this.numVertex + i) * 8 + 4] = h;
/* 280 */         this.vertexBuffer[(this.numVertex + i) * 8 + 5] = y;
/*     */       
/*     */       }
/*     */       else {
/*     */ 
/*     */         
/* 286 */         this.vertexBuffer[(this.numVertex + i) * 8 + 3] = 0.0F;
/* 287 */         this.vertexBuffer[(this.numVertex + i) * 8 + 4] = 1.0F;
/* 288 */         this.vertexBuffer[(this.numVertex + i) * 8 + 5] = 0.0F;
/*     */       } 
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
/* 304 */       if (triangleList.hasTexCoords[0]) {
/*     */ 
/*     */         
/* 307 */         int texCoordIndex = triangleList.texCoordIndexes[0][i];
/* 308 */         this.vertexBuffer[(this.numVertex + i) * 8 + 6] = shape.texCoordBuffer[0][texCoordIndex * 2 + 0];
/* 309 */         this.vertexBuffer[(this.numVertex + i) * 8 + 7] = 1.0F - shape.texCoordBuffer[0][texCoordIndex * 2 + 1];
/*     */       }
/*     */       else {
/*     */         
/* 313 */         this.vertexBuffer[(this.numVertex + i) * 8 + 6] = 0.0F;
/* 314 */         this.vertexBuffer[(this.numVertex + i) * 8 + 7] = 0.0F;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public final float[] getVertexBuffer() {
/* 321 */     return this.vertexBuffer;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\model\dotxsi\DotXSIEnvelopeBuilder.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */