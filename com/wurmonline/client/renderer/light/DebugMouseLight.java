/*    */ package com.wurmonline.client.renderer.light;
/*    */ 
/*    */ import com.wurmonline.client.game.World;
/*    */ import com.wurmonline.client.renderer.Color;
/*    */ import com.wurmonline.client.util.GLHelper;
/*    */ import org.lwjgl.util.vector.Vector4f;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class DebugMouseLight
/*    */   implements LightSource
/*    */ {
/*    */   private static final float SCROLL_DIST = 0.1F;
/*    */   private static final float START_DIST = 0.5F;
/*    */   private final World world;
/* 17 */   private final Vector4f pos = new Vector4f();
/* 18 */   private final Vector4f playerPos = new Vector4f();
/* 19 */   private final Vector4f result = new Vector4f();
/* 20 */   private final Vector4f temp = new Vector4f();
/*    */   
/*    */   private boolean alive = true;
/*    */   
/* 24 */   private float distFromSurface = 0.5F;
/*    */ 
/*    */   
/*    */   public DebugMouseLight(World world) {
/* 28 */     this.world = world;
/* 29 */     world.getLightManager(world.getPlayerLayer()).addLight(this);
/*    */   }
/*    */ 
/*    */   
/*    */   public void setPosFromMouse(int width, int height, int x, int y) {
/* 34 */     float[] spos = GLHelper.screenPosToWorld(width, height, x, y);
/* 35 */     this.pos.set(spos[0], spos[2], spos[1]);
/* 36 */     this.playerPos.set(this.world.getPlayerPosX(), this.world.getPlayerPosY(), this.world.getPlayerPosH() + 2.0F);
/* 37 */     Vector4f.sub(this.pos, this.playerPos, this.temp);
/* 38 */     Vector4f.sub(this.pos, (Vector4f)this.temp.normalise().scale(this.distFromSurface), this.result);
/*    */   }
/*    */ 
/*    */   
/*    */   public void scrollDistance(float dir) {
/* 43 */     this.distFromSurface += (dir > 0.0F) ? 0.1F : -0.1F;
/*    */   }
/*    */ 
/*    */   
/*    */   public void setAlive(boolean alive) {
/* 48 */     this.alive = alive;
/* 49 */     this.distFromSurface = 0.5F;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public Color getLightColor(float alpha) {
/* 55 */     return Color.ONE;
/*    */   }
/*    */ 
/*    */   
/*    */   public Vector4f getLightPosition(float alpha) {
/* 60 */     return this.result;
/*    */   }
/*    */ 
/*    */   
/*    */   public float getLightSize(float alpha) {
/* 65 */     return 1.0F;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getLightModifier(float alpha) {
/* 70 */     return 1;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean gameTick() {
/* 75 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getLayer() {
/* 80 */     return this.world.getPlayerLayer();
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isAlive() {
/* 85 */     return this.alive;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\light\DebugMouseLight.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */