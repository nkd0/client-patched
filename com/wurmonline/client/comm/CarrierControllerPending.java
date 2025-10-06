/*     */ package com.wurmonline.client.comm;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ final class CarrierControllerPending
/*     */ {
/*     */   private final long controller;
/*     */   private final long carrier;
/*     */   private final float xOffset;
/*     */   private final float yOffset;
/*     */   private final float hOffset;
/*     */   private final float maxDepth;
/*     */   private final float maxHeight;
/*     */   private final float maxHeightDiff;
/*     */   private final float vehicleRotation;
/*     */   private final byte placeId;
/*     */   
/*     */   CarrierControllerPending(long _controller, long _carrier, float _xOffset, float _yOffset, float _hOffset, float _maxDepth, float _maxHeight, float _maxHeightDiff, float _vehicleRotation, byte _placeId) {
/*  24 */     this.controller = _controller;
/*  25 */     this.carrier = _carrier;
/*  26 */     this.xOffset = _xOffset;
/*  27 */     this.yOffset = _yOffset;
/*  28 */     this.hOffset = _hOffset;
/*  29 */     this.maxDepth = _maxDepth;
/*  30 */     this.maxHeight = _maxHeight;
/*  31 */     this.maxHeightDiff = _maxHeightDiff;
/*  32 */     this.vehicleRotation = _vehicleRotation;
/*  33 */     this.placeId = _placeId;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   long getController() {
/*  43 */     return this.controller;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   long getCarrier() {
/*  53 */     return this.carrier;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   float getxOffset() {
/*  63 */     return this.xOffset;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   float getyOffset() {
/*  73 */     return this.yOffset;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   float gethOffset() {
/*  83 */     return this.hOffset;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   float getMaxDepth() {
/*  93 */     return this.maxDepth;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   float getMaxHeight() {
/* 103 */     return this.maxHeight;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   float getMaxHeightDiff() {
/* 113 */     return this.maxHeightDiff;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   float getVehicleRotation() {
/* 123 */     return this.vehicleRotation;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   byte getPlaceId() {
/* 133 */     return this.placeId;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\comm\CarrierControllerPending.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */