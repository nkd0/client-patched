/*    */ package com.wurmonline.client.renderer.particles;
/*    */ 
/*    */ import com.wurmonline.client.game.TerrainDataBuffer;
/*    */ import com.wurmonline.client.game.World;
/*    */ import com.wurmonline.client.renderer.terrain.TerrainLod;
/*    */ import java.util.Random;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class FogParticle
/*    */   extends KeyframeAlphaParticle
/*    */ {
/*    */   public FogParticle(World world, float x, float y, float h, int life, Random random, int blendMode) {
/* 14 */     super(world, x, y, h, life, random, blendMode);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   protected void setPosition(float xPos, float yPos, float hPos) {
/* 21 */     float terrainHeight = TerrainLod.getHeight2(this.world, (TerrainDataBuffer)this.world.getNearTerrainBuffer(), (int)(xPos * 4.0F), (int)(yPos * 4.0F), null);
/*    */     
/* 23 */     float clampedHeight = terrainHeight + getSize().getValue() * 0.2F;
/*    */ 
/*    */ 
/*    */     
/* 27 */     setXValue(xPos);
/* 28 */     setYValue(yPos);
/* 29 */     setHValue(clampedHeight);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\particles\FogParticle.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */