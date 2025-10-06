/*     */ package com.wurmonline.client.renderer.cave;
/*     */ 
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.client.renderer.Color;
/*     */ import com.wurmonline.client.renderer.light.LightSource;
/*     */ import org.lwjgl.util.vector.Vector4f;
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class CaveEntranceLighting
/*     */   implements LightSource
/*     */ {
/*     */   private static final float DEFAULT_SIZE = 20.0F;
/*  14 */   private final Vector4f position = new Vector4f(0.0F, 0.0F, 0.0F, 1.0F);
/*     */   
/*     */   private final float size;
/*     */   private final World world;
/*  18 */   private static final Color color = new Color();
/*     */ 
/*     */   
/*     */   public CaveEntranceLighting(World world, float x, float y, float h) {
/*  22 */     this.world = world;
/*  23 */     this.position.x = x;
/*  24 */     this.position.y = y;
/*  25 */     this.position.z = h;
/*  26 */     this.position.w = 1.0F;
/*  27 */     this.size = 20.0F;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean gameTick() {
/*  38 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Color getLightColor(float alpha) {
/*  49 */     this.world.getSky().getAmbientColor(color);
/*  50 */     color.r *= 0.75F;
/*  51 */     color.g *= 0.75F;
/*  52 */     color.b *= 0.75F;
/*  53 */     return color;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float getLightSize(float alpha) {
/*  64 */     return this.size;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Vector4f getLightPosition(float alpha) {
/*  75 */     return this.position;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isAlive() {
/*  86 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getLayer() {
/*  97 */     return -1;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getLightModifier(float alpha) {
/* 103 */     return 0;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\cave\CaveEntranceLighting.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */