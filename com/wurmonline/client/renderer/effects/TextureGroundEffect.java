/*    */ package com.wurmonline.client.renderer.effects;
/*    */ 
/*    */ import com.wurmonline.client.game.World;
/*    */ 
/*    */ 
/*    */ public class TextureGroundEffect
/*    */   extends Effect
/*    */ {
/*    */   private final int tileX;
/*    */   private final int tileY;
/*    */   private final int layer;
/*    */   private final byte tileTypeId;
/*    */   
/*    */   public TextureGroundEffect(World world, int tileX, int tileY, int layer, byte tileTypeId) {
/* 15 */     super(world);
/* 16 */     this.tileX = tileX;
/* 17 */     this.tileY = tileY;
/* 18 */     this.layer = layer;
/* 19 */     this.tileTypeId = tileTypeId;
/*    */     
/* 21 */     startEffect();
/*    */   }
/*    */ 
/*    */   
/*    */   private void startEffect() {
/* 26 */     if (this.layer == 0) {
/*    */       
/* 28 */       getWorld().getNearTerrainBuffer().putTempType(this.tileX, this.tileY, this.tileTypeId);
/* 29 */       getWorld().getNearTerrainBuffer().tileChanged(this.tileX, this.tileY);
/*    */     }
/*    */     else {
/*    */       
/* 33 */       getWorld().getCaveBuffer().putTempType(this.tileX, this.tileY, this.tileTypeId);
/* 34 */       getWorld().getCaveBuffer().setTempTypesChanged(this.tileX, this.tileY, true);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public void stopEffect() {
/* 40 */     if (this.layer == 0) {
/*    */       
/* 42 */       getWorld().getNearTerrainBuffer().putTempType(this.tileX, this.tileY, (byte)-1);
/* 43 */       getWorld().getNearTerrainBuffer().tileChanged(this.tileX, this.tileY);
/*    */     }
/*    */     else {
/*    */       
/* 47 */       getWorld().getCaveBuffer().putTempType(this.tileX, this.tileY, (byte)-1);
/* 48 */       getWorld().getCaveBuffer().setTempTypesChanged(this.tileX, this.tileY, true);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\effects\TextureGroundEffect.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */