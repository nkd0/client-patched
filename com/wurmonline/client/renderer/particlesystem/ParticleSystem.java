/*     */ package com.wurmonline.client.renderer.particlesystem;
/*     */ 
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.client.renderer.Frustum;
/*     */ import com.wurmonline.mesh.Tiles;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ParticleSystem
/*     */ {
/*     */   private ParticleEmitter systemEmitter;
/*     */   private ParticleController systemController;
/*     */   private ParticleSystemRenderer systemRenderer;
/*     */   private List<ParticleSystemParticle> particles;
/*     */   private String texture;
/*     */   private World world;
/*     */   float x;
/*     */   float y;
/*     */   float h;
/*     */   private int layer;
/*     */   private boolean systemIsAlive = true;
/*     */   
/*     */   ParticleSystem() {}
/*     */   
/*     */   public ParticleSystem(World _world) {
/*  59 */     this.world = _world;
/*  60 */     this.particles = new ArrayList<>(256);
/*     */     
/*  62 */     this.systemEmitter = new ParticleEmitter();
/*  63 */     this.systemRenderer = new ParticleSystemRenderer(this.world, this);
/*  64 */     this.systemController = new ParticleController();
/*     */   }
/*     */ 
/*     */   
/*     */   public void moveTo(float _x, float _y, float _h, int _layer) {
/*  69 */     this.x = _x;
/*  70 */     this.y = _y;
/*  71 */     this.h = _h;
/*  72 */     this.layer = _layer;
/*  73 */     this.systemController.setMaxHeight(5000.0F);
/*  74 */     if (this.layer == -1)
/*     */     {
/*  76 */       if (this.world.getCaveBuffer().getTileType((int)this.x / 4, (int)this.y / 4) != Tiles.Tile.TILE_CAVE_EXIT)
/*     */       {
/*  78 */         this.systemController.setMaxHeight(this.world.getCaveBuffer().getInterpolatedCeiling(this.x, this.y) - this.h);
/*     */       }
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public final void gameTick() {
/*  85 */     this.systemEmitter.emitParticles(this.particles);
/*  86 */     this.systemController.moveParticles(this.particles);
/*     */   }
/*     */ 
/*     */   
/*     */   public final void render(float alpha) {
/*  91 */     this.systemRenderer.renderUsingPointSprites(this.particles, alpha);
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
/*     */   public boolean isAlive() {
/* 103 */     return this.systemIsAlive;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isVisible(Frustum frustum) {
/* 108 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setTexture(String _texture) {
/* 114 */     this.texture = _texture;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getTexture() {
/* 119 */     return this.texture;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\particlesystem\ParticleSystem.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */