/*    */ package com.wurmonline.client.comm;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ final class CreatureAttachmentPending
/*    */ {
/*    */   private final long passengerId;
/*    */   private final long carrierId;
/*    */   private final float offx;
/*    */   private final float offy;
/*    */   private final float offz;
/*    */   private final byte placeId;
/*    */   
/*    */   CreatureAttachmentPending(long passenger, long carrier, float xOffset, float yOffset, float hOffset, byte place) {
/* 18 */     this.passengerId = passenger;
/* 19 */     this.carrierId = carrier;
/* 20 */     this.offx = xOffset;
/* 21 */     this.offy = yOffset;
/* 22 */     this.offz = hOffset;
/* 23 */     this.placeId = place;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   long getPassengerId() {
/* 33 */     return this.passengerId;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   long getCarrierId() {
/* 43 */     return this.carrierId;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   float getOffx() {
/* 53 */     return this.offx;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   float getOffy() {
/* 63 */     return this.offy;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   float getOffz() {
/* 73 */     return this.offz;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   byte getPlaceId() {
/* 83 */     return this.placeId;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\comm\CreatureAttachmentPending.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */