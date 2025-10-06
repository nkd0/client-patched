/*     */ package com.wurmonline.client.renderer.light;
/*     */ 
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.Color;
/*     */ import com.wurmonline.client.renderer.Frustum;
/*     */ import com.wurmonline.client.renderer.terrain.weather.Weather;
/*     */ import com.wurmonline.math.Vector;
/*     */ import java.nio.FloatBuffer;
/*     */ import java.util.ArrayList;
/*     */ import org.lwjgl.util.vector.Vector4f;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public abstract class MasterLightManager
/*     */   extends LightManager
/*     */ {
/*     */   protected final ArrayList<LightManager> subManagers;
/*     */   protected final int layer;
/*     */   
/*     */   public MasterLightManager(World world, int layer) {
/*  23 */     super(world);
/*  24 */     this.subManagers = new ArrayList<>();
/*  25 */     this.cacheToken = 0;
/*  26 */     this.layer = layer;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void addLight(LightSource source) {
/*  32 */     for (int isrc = 0; isrc < this.numSources; isrc++) {
/*     */       
/*  34 */       if (this.sources[isrc] != null && (this.sources[isrc]).source == source) {
/*     */         return;
/*     */       }
/*     */     } 
/*  38 */     addLight(new LightReference(source));
/*  39 */     this.cacheToken++;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void removeLight(LightSource source) {
/*  47 */     for (int isrc = 0; isrc < this.numSources; isrc++) {
/*     */       
/*  49 */       if ((this.sources[isrc]).source == source) {
/*     */         
/*  51 */         if (isrc < this.numSources - 1)
/*     */         {
/*     */           
/*  54 */           this.sources[isrc] = this.sources[this.numSources - 1];
/*     */         }
/*  56 */         this.sources[--this.numSources] = null;
/*  57 */         this.cacheToken++;
/*     */         break;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public final World getWorld() {
/*  65 */     return this.world;
/*     */   }
/*     */ 
/*     */   
/*     */   public abstract void setupDominantLight();
/*     */   
/*     */   public abstract Vector getLightDirection();
/*     */   
/*     */   public void setupSecondaryLights(int startIndex, int maxCount) {
/*  74 */     defaultSetupSecondaryLights(startIndex, maxCount);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void addSubManager(LightManager manager) {
/*  80 */     if (this.subManagers.contains(manager))
/*     */       return; 
/*  82 */     this.subManagers.add(manager);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void removeSubManager(LightManager manager) {
/*  88 */     this.subManagers.remove(manager);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void prepareRender(Frustum frustum) {
/*  95 */     for (int isrc = 0; isrc < this.numSources; ) {
/*     */       
/*  97 */       if (this.sources[isrc] == null || (this.sources[isrc]).source == null) {
/*     */         break;
/*     */       }
/* 100 */       LightSource source = (this.sources[isrc]).source;
/*     */       
/* 102 */       boolean alive = (this.sources[isrc]).source.isAlive();
/* 103 */       if (!alive) {
/* 104 */         removeLight(source);
/*     */         
/*     */         continue;
/*     */       } 
/* 108 */       int sourceLayer = source.getLayer();
/* 109 */       if (((sourceLayer >= 0 && this.layer < 0) || (sourceLayer < 0 && this.layer >= 0)) && this.world.getLightManager(0) != this.world.getLightManager(-1)) {
/*     */         
/* 111 */         removeLight(source);
/* 112 */         this.world.getLightManager(source.getLayer()).addLight(source);
/*     */         
/*     */         continue;
/*     */       } 
/* 116 */       Vector4f currentPosition = source.getLightPosition(1.0F);
/*     */       
/* 118 */       float dx = currentPosition.x - this.world.getPlayerPosX();
/* 119 */       float dy = currentPosition.y - this.world.getPlayerPosY();
/* 120 */       float dz = currentPosition.z - this.world.getPlayerPosH();
/* 121 */       float distanceSquared = dx * dx + dy * dy + dz * dz;
/* 122 */       (this.sources[isrc]).currentDistance = distanceSquared;
/*     */       
/* 124 */       isrc++;
/*     */     } 
/*     */     
/* 127 */     sortLights();
/*     */   }
/*     */ 
/*     */   
/*     */   public final LightReference[] getLightSources() {
/* 132 */     return this.sources;
/*     */   }
/*     */ 
/*     */   
/*     */   public final int getNumLightSources() {
/* 137 */     return this.numSources;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final int getNumSecondaryLights() {
/* 143 */     int activeSources = this.numSources;
/*     */     
/* 145 */     int limitSources = Options.maxDynamicLights.value() - 1;
/* 146 */     if (!Options.limitDynamicLights.value()) {
/* 147 */       limitSources = activeSources;
/*     */     }
/* 149 */     return (limitSources > this.numSources) ? this.numSources : limitSources;
/*     */   }
/*     */ 
/*     */   
/*     */   public final int getMaxPassLights() {
/* 154 */     return 8;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static final boolean lightPositionEqual(Vector4f currentPosition, Vector4f cachedPosition) {
/* 162 */     float diff = Math.abs(currentPosition.x - cachedPosition.x) + Math.abs(currentPosition.y - cachedPosition.y) + Math.abs(currentPosition.z - cachedPosition.z);
/* 163 */     return (diff < 0.1F);
/*     */   }
/*     */   
/*     */   public abstract Color getDiffuseColor();
/*     */   
/*     */   public abstract Color getAmbientColor();
/*     */   
/*     */   public float getDirectionalBrightness() {
/* 171 */     return 1.0F;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected LightSource getActiveLight(int index) {
/* 177 */     return (getLightSources()[index]).source;
/*     */   }
/*     */ 
/*     */   
/*     */   public void fillFogBuffer(FloatBuffer fogBuffer) {
/* 182 */     Color fogColor = Weather.getInstance().getFogColor();
/*     */     
/* 184 */     float fogginess = Weather.getInstance().getFoginess();
/* 185 */     float ff = fogginess * 0.9F;
/* 186 */     ff = ff * ff * ff * ff * ff * ff * ff;
/* 187 */     float density = ff + 2.0E-4F;
/* 188 */     fogBuffer.put(fogColor.r);
/* 189 */     fogBuffer.put(fogColor.g);
/* 190 */     fogBuffer.put(fogColor.b);
/* 191 */     fogBuffer.put(density);
/*     */   }
/*     */   
/*     */   public void addSunLight(FloatBuffer fb) {}
/*     */   
/*     */   public void updateDominantLight() {}
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\light\MasterLightManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */