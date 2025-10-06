/*    */ package com.wurmonline.client.game;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class DistantTerrainDataBuffer
/*    */   extends TerrainDataBuffer
/*    */ {
/*    */   private static final int SHRINK_BITS = 4;
/*    */   private static final int SHRINK_SIZE = 16;
/*    */   
/*    */   public int getStepSize() {
/* 29 */     return 16;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public int getStepBits() {
/* 35 */     return 4;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public float getHeight(int x, int y) {
/* 41 */     return getHeightInternal(x >> 4, y >> 4);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public byte getRawType(int x, int y) {
/* 47 */     return getRawTypeInternal(x >> 4, y >> 4);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void tileStrip(short xStart, short yStart, short width, short height, short[][] tileData, byte[][] aTypes) {
/* 53 */     boolean heightsChanged = false;
/*    */     
/* 55 */     for (int x = 0; x < width; x++) {
/*    */       
/* 57 */       for (int y = 0; y < height; y++) {
/*    */         
/* 59 */         int p = getBufferIndex(x + xStart, y + yStart);
/* 60 */         heightsChanged |= putHeight(p, tileData[x][y] / 10.0F);
/* 61 */         putType(p, aTypes[x][y], (byte)0);
/*    */       } 
/*    */     } 
/*    */     
/* 65 */     updateListeners(xStart << 4, yStart << 4, width << 4, height << 4, heightsChanged);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\game\DistantTerrainDataBuffer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */