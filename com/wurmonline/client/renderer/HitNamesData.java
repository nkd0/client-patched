/*     */ package com.wurmonline.client.renderer;
/*     */ 
/*     */ import java.nio.IntBuffer;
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
/*     */ public final class HitNamesData
/*     */ {
/*     */   private final IntBuffer hitBuffer;
/*     */   private int hits;
/*  23 */   private int p = 0;
/*  24 */   private int remaining = 0;
/*     */   
/*     */   private int closest;
/*     */   private int furthest;
/*     */   private int closestDetected;
/*     */   
/*     */   HitNamesData(IntBuffer hitBuffer, int hits) {
/*  31 */     this.hitBuffer = hitBuffer;
/*  32 */     this.hits = hits;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void nextChunk() {
/*  40 */     this.p += this.remaining;
/*  41 */     this.remaining = 0;
/*     */     
/*  43 */     this.hits--;
/*     */     
/*  45 */     int nameCount = this.hitBuffer.get(this.p++);
/*  46 */     this.closest = this.hitBuffer.get(this.p++);
/*  47 */     this.furthest = this.hitBuffer.get(this.p++);
/*     */     
/*  49 */     this.remaining = nameCount;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int next() {
/*  60 */     if (this.remaining-- <= 0)
/*  61 */       throw new IllegalStateException("no more names on stack"); 
/*  62 */     return this.hitBuffer.get(this.p++);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   boolean hasNextChunk() {
/*  71 */     return (this.hits > 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getClosestOfRecord() {
/*  76 */     return this.closest;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getFurthestOfRecord() {
/*  81 */     return this.furthest;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   int getClosest2() {
/*  91 */     if (!hasNextChunk())
/*     */     {
/*  93 */       return -1;
/*     */     }
/*     */     
/*  96 */     nextChunk();
/*     */     
/*  98 */     this.closestDetected = this.closest;
/*  99 */     int closestId = next();
/*     */     
/* 101 */     while (hasNextChunk()) {
/*     */       
/* 103 */       nextChunk();
/*     */ 
/*     */       
/* 106 */       if ((((this.closestDetected >= 0) ? true : false) == ((this.closest >= 0) ? true : false)) ? (this.closest < this.closestDetected) : (this.closest > this.closestDetected)) {
/*     */         
/* 108 */         this.closestDetected = this.closest;
/* 109 */         closestId = next();
/*     */       } 
/*     */     } 
/* 112 */     return closestId;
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
/*     */   public int getClosestDistance() {
/* 141 */     return this.closestDetected;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\HitNamesData.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */