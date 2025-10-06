/*    */ package com.wurmonline.client.renderer.cell;
/*    */ 
/*    */ import com.wurmonline.client.game.World;
/*    */ import com.wurmonline.client.options.Options;
/*    */ import com.wurmonline.client.renderer.effects.FireEffect;
/*    */ import org.lwjgl.util.vector.Vector4f;
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class CampFireEffect
/*    */   extends FireEffect
/*    */ {
/*    */   private final CellRenderable renderable;
/*    */   
/*    */   CampFireEffect(World world, CellRenderable renderable, float radius) {
/* 16 */     super(world, renderable.getXPos(), renderable.getYPos(), renderable.getHPos());
/* 17 */     setRadius(radius);
/* 18 */     this.renderable = renderable;
/* 19 */     setLayer(renderable.getLayer());
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean gameTick() {
/* 30 */     setX(this.renderable.getXPos());
/* 31 */     setY(this.renderable.getYPos());
/* 32 */     setH(this.renderable.getHPos());
/*    */     
/* 34 */     return super.gameTick();
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public String toString() {
/* 40 */     if (Options.USE_DEV_DEBUG) {
/*    */       
/* 42 */       Vector4f pos = getLightPosition(1.0F);
/* 43 */       return "CampFire attached to " + this.renderable + " at (" + pos.x + "," + pos.z + "," + pos.z + ")";
/*    */     } 
/* 45 */     return super.toString();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\cell\CampFireEffect.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */