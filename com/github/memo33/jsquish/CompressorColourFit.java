/*    */ package com.github.memo33.jsquish;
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
/*    */ abstract class CompressorColourFit
/*    */ {
/*    */   protected static final float GRID_X = 31.0F;
/*    */   protected static final float GRID_Y = 63.0F;
/*    */   protected static final float GRID_Z = 31.0F;
/*    */   protected static final float GRID_X_RCP = 0.032258064F;
/*    */   protected static final float GRID_Y_RCP = 0.015873017F;
/*    */   protected static final float GRID_Z_RCP = 0.032258064F;
/*    */   protected final ColourSet colours;
/*    */   protected final Squish.CompressionType type;
/*    */   
/*    */   protected CompressorColourFit(ColourSet colours, Squish.CompressionType type) {
/* 45 */     this.colours = colours;
/* 46 */     this.type = type;
/*    */   }
/*    */   
/*    */   final void compress(byte[] block, int offset) {
/* 50 */     if (this.type == Squish.CompressionType.DXT1) {
/* 51 */       compress3(block, offset);
/* 52 */       if (!this.colours.isTransparent()) {
/* 53 */         compress4(block, offset);
/*    */       }
/*    */     } else {
/* 56 */       compress4(block, offset);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   abstract void init();
/*    */   
/*    */   abstract void compress3(byte[] paramArrayOfbyte, int paramInt);
/*    */   
/*    */   abstract void compress4(byte[] paramArrayOfbyte, int paramInt);
/*    */   
/*    */   protected static float clamp(float v, float GRID, float GRID_RCP) {
/* 68 */     if (v <= 0.0F)
/* 69 */       return 0.0F; 
/* 70 */     if (v >= 1.0F) {
/* 71 */       return 1.0F;
/*    */     }
/* 73 */     return (int)(GRID * v + 0.5F) * GRID_RCP;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\github\memo33\jsquish\CompressorColourFit.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */