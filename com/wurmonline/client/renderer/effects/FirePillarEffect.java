/*     */ package com.wurmonline.client.renderer.effects;
/*     */ 
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.Color;
/*     */ import com.wurmonline.client.renderer.light.LightSource;
/*     */ import com.wurmonline.client.renderer.particles.FirePillarParticle;
/*     */ import com.wurmonline.client.renderer.particles.Particle;
/*     */ import com.wurmonline.client.timing.IFloat;
/*     */ import com.wurmonline.mesh.Tiles;
/*     */ import java.util.Random;
/*     */ import org.lwjgl.util.vector.Vector4f;
/*     */ 
/*     */ 
/*     */ public class FirePillarEffect
/*     */   extends Effect
/*     */   implements LightSource
/*     */ {
/*  19 */   private static Random random = new Random();
/*     */   private final float x;
/*     */   private final float y;
/*     */   private final float h;
/*     */   private final int tileX;
/*     */   private final int tileY;
/*     */   private final int effectIntensity;
/*     */   private boolean loop;
/*     */   private boolean once;
/*     */   private final IFloat color;
/*  29 */   private final Color lightColor = new Color();
/*  30 */   private final Vector4f lightPosition = new Vector4f();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public FirePillarEffect(World world, float x, float y, float h, int layer, int effectIntensity, boolean loop) {
/*  36 */     super(world);
/*  37 */     this.x = x;
/*  38 */     this.y = y;
/*  39 */     this.h = h;
/*  40 */     this.effectIntensity = effectIntensity;
/*  41 */     this.loop = loop;
/*  42 */     this.tileX = (int)x / 4;
/*  43 */     this.tileY = (int)y / 4;
/*     */     
/*  45 */     this.color = new IFloat(0.7F);
/*  46 */     this.once = true;
/*  47 */     setLayer(layer);
/*     */     
/*  49 */     if (layer == 0) {
/*     */       
/*  51 */       if (loop)
/*     */       {
/*  53 */         world.getNearTerrainBuffer().putTempType(this.tileX, this.tileY, Tiles.Tile.TILE_LAVA.id);
/*  54 */         world.getNearTerrainBuffer().tileChanged(this.tileX, this.tileY);
/*     */       
/*     */       }
/*     */     
/*     */     }
/*  59 */     else if (loop) {
/*     */       
/*  61 */       world.getCaveBuffer().putTempType(this.tileX, this.tileY, Tiles.Tile.TILE_LAVA.id);
/*  62 */       world.getCaveBuffer().setTempTypesChanged(this.tileX, this.tileY, true);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public FirePillarEffect(World world, int tileX, int tileY, int layer, int effectIntensity, boolean loop, int heightOffset) {
/*  70 */     super(world);
/*  71 */     this.tileX = tileX;
/*  72 */     this.tileY = tileY;
/*  73 */     this.x = (tileX * 4 + 2);
/*  74 */     this.y = (tileY * 4 + 2);
/*  75 */     this.effectIntensity = effectIntensity;
/*  76 */     this.loop = loop;
/*     */     
/*  78 */     this.color = new IFloat(0.7F);
/*  79 */     this.once = true;
/*  80 */     setLayer(layer);
/*     */     
/*  82 */     if (layer == 0) {
/*     */       
/*  84 */       if (heightOffset > 0) {
/*  85 */         this.h = heightOffset / 10.0F;
/*     */       } else {
/*  87 */         this.h = world.getNearTerrainBuffer().getHeight(tileX, tileY);
/*     */       } 
/*  89 */       if (loop)
/*     */       {
/*  91 */         world.getNearTerrainBuffer().putTempType(tileX, tileY, Tiles.Tile.TILE_LAVA.id);
/*  92 */         world.getNearTerrainBuffer().tileChanged(tileX, tileY);
/*     */       }
/*     */     
/*     */     } else {
/*     */       
/*  97 */       this.h = world.getCaveBuffer().getAdjustedFloor(tileX, tileY);
/*     */       
/*  99 */       if (loop) {
/*     */         
/* 101 */         world.getCaveBuffer().putTempType(tileX, tileY, Tiles.Tile.TILE_LAVA.id);
/* 102 */         world.getCaveBuffer().setTempTypesChanged(tileX, tileY, true);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean gameTick() {
/* 110 */     super.gameTick();
/*     */     
/* 112 */     if (this.once) {
/*     */       
/* 114 */       this.once = false;
/* 115 */       if (Options.useAlphaParticles.value())
/*     */       {
/* 117 */         for (int i = 0; i < 1000; i++) {
/*     */ 
/*     */ 
/*     */           
/* 121 */           FirePillarParticle firePillarParticle = new FirePillarParticle(getWorld(), this.x + (float)Math.sin((0.3F * i)), this.y + (float)Math.cos((0.3F * i)), this.h, 10, random, 1);
/*     */ 
/*     */ 
/*     */           
/* 125 */           firePillarParticle.intensity = this.effectIntensity;
/* 126 */           firePillarParticle.initialize(this.x, this.y, this.h, i, 1.5F);
/*     */           
/* 128 */           getWorld().getWorldRenderer().addParticle((Particle)firePillarParticle);
/*     */         } 
/*     */       }
/*     */     } 
/*     */     
/* 133 */     this.lightPosition.x = this.x;
/* 134 */     this.lightPosition.y = this.y;
/* 135 */     this.lightPosition.z = this.h;
/* 136 */     this.lightPosition.w = 1.0F;
/*     */     
/* 138 */     if (!this.loop) {
/*     */       
/* 140 */       if (getLayer() == 0) {
/*     */         
/* 142 */         getWorld().getNearTerrainBuffer().putTempType(this.tileX, this.tileY, (byte)-1);
/* 143 */         getWorld().getNearTerrainBuffer().tileChanged(this.tileX, this.tileY);
/*     */       }
/*     */       else {
/*     */         
/* 147 */         getWorld().getCaveBuffer().putTempType(this.tileX, this.tileY, (byte)-1);
/* 148 */         getWorld().getCaveBuffer().setTempTypesChanged(this.tileX, this.tileY, true);
/*     */       } 
/*     */       
/* 151 */       return false;
/*     */     } 
/*     */     
/* 154 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setLooping(boolean aLoop) {
/* 159 */     this.loop = aLoop;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Color getLightColor(float alpha) {
/* 165 */     float c = this.color.getValue(alpha);
/* 166 */     this.lightColor.r = c * 1.0F;
/* 167 */     this.lightColor.g = c * 0.9F;
/* 168 */     this.lightColor.b = c * 0.8F;
/* 169 */     this.lightColor.a = 1.0F;
/* 170 */     return this.lightColor;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Vector4f getLightPosition(float alpha) {
/* 176 */     return this.lightPosition;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public float getLightSize(float alpha) {
/* 182 */     return 50.0F;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isAlive() {
/* 189 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getLightModifier(float alpha) {
/* 195 */     return 0;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\effects\FirePillarEffect.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */