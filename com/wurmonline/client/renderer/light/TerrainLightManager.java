/*     */ package com.wurmonline.client.renderer.light;
/*     */ 
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.Frustum;
/*     */ import org.lwjgl.util.vector.Vector4f;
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
/*     */ public final class TerrainLightManager
/*     */   extends LightManager
/*     */ {
/*     */   private final LightManager master;
/*  27 */   private Vector4f minPos = new Vector4f();
/*  28 */   private Vector4f midPos = new Vector4f();
/*  29 */   private Vector4f maxPos = new Vector4f();
/*  30 */   private Vector4f size = new Vector4f();
/*     */   private boolean isOuter = false;
/*  32 */   private int detailLevel = 0;
/*  33 */   private float radiusSquared = 0.0F;
/*  34 */   private float radius = 0.0F;
/*  35 */   private float innerRadius = 0.0F;
/*  36 */   private float innerRadiusSqr = 0.0F;
/*     */   
/*     */   private float innerX;
/*     */   
/*     */   private float innerZ;
/*     */   private boolean forceSort = false;
/*     */   private float lastPlayerX;
/*     */   private float lastPlayerY;
/*  44 */   private LightSource[] activeSources = new LightSource[128];
/*  45 */   private int numActiveSources = 0;
/*     */   
/*  47 */   private static int baseDetailLevel = 0;
/*     */ 
/*     */   
/*     */   public TerrainLightManager(LightManager master, World world) {
/*  51 */     super(world);
/*  52 */     this.master = master;
/*  53 */     this.lastPlayerX = 0.0F;
/*  54 */     this.lastPlayerY = 0.0F;
/*     */     
/*  56 */     master.addSubManager(this);
/*     */     
/*  58 */     updateLightCache();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void addLight(LightSource source) {
/*  64 */     this.master.addLight(source);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void removeLight(LightSource source) {
/*  70 */     this.master.removeLight(source);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getNumSecondaryLights() {
/*  76 */     return this.numActiveSources;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected LightSource getActiveLight(int index) {
/*  82 */     return this.activeSources[index];
/*     */   }
/*     */ 
/*     */   
/*     */   private final void updateLightCache() {
/*  87 */     if (this.cacheToken == this.master.getCacheToken()) {
/*     */       return;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*  93 */     this.dominant = this.master.dominant;
/*     */ 
/*     */     
/*  96 */     int prevNumSources = this.numSources;
/*  97 */     int newNumSources = this.master.numSources;
/*  98 */     this.numSources = 0;
/*     */     
/* 100 */     if (this.master.numSources == 0) {
/*     */       
/* 102 */       this.cacheToken = this.master.getCacheToken();
/*     */       
/*     */       return;
/*     */     } 
/* 106 */     LightReference[] refs = this.master.sources;
/* 107 */     for (int iLight = 0; iLight < newNumSources; iLight++) {
/*     */       
/* 109 */       LightReference ref = refs[iLight];
/* 110 */       if (ref == null || ref.source == null) {
/*     */         break;
/*     */       }
/* 113 */       Vector4f pos = ref.source.getLightPosition(1.0F);
/* 114 */       float rawsize = ref.source.getLightSize(1.0F);
/* 115 */       int modifier = ref.source.getLightModifier(1.0F);
/*     */       
/* 117 */       float constAtt = LightManager.getConstantAttenuation(modifier);
/* 118 */       float linearAtt = LightManager.getLinearAttenuation(modifier);
/* 119 */       float quadAtt = LightManager.getQuadraticAttenuation(modifier);
/* 120 */       float size = LightManager.getLightInfluenceSize(rawsize, constAtt, linearAtt, quadAtt, LightManager.getLightSizeFactor());
/*     */       
/* 122 */       if (isInfluencing(pos, size)) {
/* 123 */         addLight(ref);
/*     */       }
/*     */     } 
/* 126 */     for (int i = this.numSources; i < prevNumSources; i++) {
/* 127 */       this.sources[i] = null;
/*     */     }
/* 129 */     this.forceSort = true;
/* 130 */     this.cacheToken = this.master.getCacheToken();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void prepareRender(Frustum frustum) {
/* 138 */     if (this.master.numSources == 0) {
/*     */       return;
/*     */     }
/* 141 */     boolean resort = this.forceSort;
/*     */     
/* 143 */     LightReference[] refs = this.master.sources;
/* 144 */     for (int iLight = 0; iLight < this.master.numSources; iLight++) {
/*     */       
/* 146 */       LightReference ref = refs[iLight];
/* 147 */       if (ref == null || ref.source == null) {
/*     */         break;
/*     */       }
/* 150 */       if (ref.dirty) {
/*     */ 
/*     */         
/* 153 */         Vector4f lightPos = ref.source.getLightPosition(1.0F);
/* 154 */         float rawsize = ref.source.getLightSize(1.0F);
/* 155 */         int modifier = ref.source.getLightModifier(1.0F);
/*     */         
/* 157 */         float constAtt = LightManager.getConstantAttenuation(modifier);
/* 158 */         float linearAtt = LightManager.getLinearAttenuation(modifier);
/* 159 */         float quadAtt = LightManager.getQuadraticAttenuation(modifier);
/* 160 */         float size = LightManager.getLightInfluenceSize(rawsize, constAtt, linearAtt, quadAtt, LightManager.getLightSizeFactor());
/*     */ 
/*     */ 
/*     */         
/* 164 */         if (isInfluencing(lightPos, size)) {
/*     */           
/* 166 */           boolean doAdd = true;
/* 167 */           for (int iCurLight = 0; iCurLight < this.numSources; iCurLight++) {
/*     */             
/* 169 */             if ((this.sources[iCurLight]).source == ref.source) {
/*     */               
/* 171 */               doAdd = false;
/*     */               break;
/*     */             } 
/*     */           } 
/* 175 */           if (doAdd)
/*     */           {
/* 177 */             addLight(ref);
/* 178 */             resort = true;
/*     */           }
/*     */         
/*     */         } else {
/*     */           
/* 183 */           boolean doRemove = false;
/* 184 */           for (int iCurLight = 0; iCurLight < this.numSources; iCurLight++) {
/*     */             
/* 186 */             if ((this.sources[iCurLight]).source == ref.source) {
/*     */               
/* 188 */               doRemove = true;
/*     */               break;
/*     */             } 
/*     */           } 
/* 192 */           if (doRemove)
/* 193 */             removeLight(ref); 
/*     */         } 
/*     */       } 
/*     */     } 
/* 197 */     float dx = Math.abs(this.lastPlayerX - this.world.getPlayerPosX());
/* 198 */     float dy = Math.abs(this.lastPlayerY - this.world.getPlayerPosY());
/* 199 */     if ((dx + dy) > 0.5D) {
/* 200 */       resort = true;
/*     */     }
/* 202 */     updateLightCache();
/*     */     
/* 204 */     if (this.forceSort || resort) {
/* 205 */       resortLights();
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 212 */     int limitSources = Options.maxDynamicLights.value() - 1;
/* 213 */     if (!Options.limitDynamicLights.value())
/* 214 */       limitSources = this.activeSources.length; 
/* 215 */     if (this.isOuter)
/*     */     {
/* 217 */       if (this.detailLevel > baseDetailLevel + 5) {
/* 218 */         limitSources = 8 - this.detailLevel - baseDetailLevel + 5;
/*     */       }
/*     */     }
/* 221 */     if (limitSources < 0)
/* 222 */       limitSources = 0; 
/* 223 */     if (limitSources > this.numSources)
/* 224 */       limitSources = this.numSources; 
/* 225 */     if (limitSources > this.activeSources.length) {
/* 226 */       limitSources = this.activeSources.length;
/*     */     }
/* 228 */     if (this.sources == null) {
/* 229 */       limitSources = 0;
/* 230 */     } else if (limitSources > this.sources.length) {
/* 231 */       limitSources = this.sources.length;
/*     */     } 
/* 233 */     int iActiveLights = 0; int i;
/* 234 */     for (i = 0; i < this.numSources && iActiveLights < limitSources; i++) {
/*     */       
/* 236 */       LightReference ref = this.sources[i];
/* 237 */       if (ref == null || ref.source == null) {
/*     */         break;
/*     */       }
/* 240 */       LightSource light = ref.source;
/* 241 */       Vector4f lightPos = light.getLightPosition(1.0F);
/* 242 */       float rawsize = light.getLightSize(1.0F);
/* 243 */       int modifier = light.getLightModifier(1.0F);
/*     */       
/* 245 */       float constAtt = LightManager.getConstantAttenuation(modifier);
/* 246 */       float linearAtt = LightManager.getLinearAttenuation(modifier);
/* 247 */       float quadAtt = LightManager.getQuadraticAttenuation(modifier);
/* 248 */       float size = LightManager.getLightInfluenceSize(rawsize, constAtt, linearAtt, quadAtt, LightManager.getLightSizeFactor());
/*     */       
/* 250 */       if (frustum.sphereInFrustum(lightPos.x, lightPos.z, lightPos.y, size) != 0)
/*     */       {
/*     */ 
/*     */ 
/*     */         
/* 255 */         this.activeSources[iActiveLights++] = light; } 
/*     */     } 
/* 257 */     for (i = iActiveLights; i < this.activeSources.length; i++) {
/*     */       
/* 259 */       if (this.activeSources[i] == null)
/*     */         break; 
/* 261 */       this.activeSources[i] = null;
/*     */     } 
/*     */     
/* 264 */     this.numActiveSources = iActiveLights;
/*     */   }
/*     */ 
/*     */   
/*     */   private void resortLights() {
/* 269 */     for (int iLight = 0; iLight < this.numSources; iLight++) {
/*     */       
/* 271 */       LightReference ref = this.sources[iLight];
/* 272 */       if (ref == null || ref.source == null) {
/*     */         break;
/*     */       }
/* 275 */       ref.currentDistance = distanceFromPlayer(ref.source.getLightPosition(1.0F));
/*     */     } 
/*     */     
/* 278 */     this.forceSort = false;
/*     */     
/* 280 */     this.lastPlayerX = this.world.getPlayerPosX();
/* 281 */     this.lastPlayerY = this.world.getPlayerPosY();
/*     */     
/* 283 */     sortLights();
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setLodDetails(float x0, float y0, float z0, float x1, float y1, float z1, boolean outer, int detail, float innerRadius, float innerX, float innerZ) {
/* 301 */     if (this.minPos.x == x0 && this.minPos.y == y0 && this.minPos.z == z0 && this.maxPos.x == x1 && this.maxPos.y == y1 && this.maxPos.z == z1 && this.isOuter == outer && this.detailLevel == detail && this.innerRadius == innerRadius) {
/*     */       return;
/*     */     }
/*     */     
/* 305 */     this.minPos.x = x0;
/* 306 */     this.minPos.y = y0;
/* 307 */     this.minPos.z = z0;
/* 308 */     this.maxPos.x = x1;
/* 309 */     this.maxPos.y = y1;
/* 310 */     this.maxPos.z = z1;
/* 311 */     this.midPos.x = x0 + (x1 - x0) * 0.5F;
/* 312 */     this.midPos.y = y0 + (y1 - y0) * 0.5F;
/* 313 */     this.midPos.z = z0 + (z1 - z0) * 0.5F;
/*     */     
/* 315 */     this.size.x = Math.abs(this.midPos.x - x0);
/* 316 */     this.size.y = 0.0F;
/* 317 */     this.size.z = Math.abs(this.midPos.z - z0);
/* 318 */     this.radiusSquared = this.size.x * this.size.x + this.size.y * this.size.y + this.size.z * this.size.z;
/* 319 */     this.radius = (float)Math.sqrt(this.radiusSquared);
/*     */     
/* 321 */     this.innerX = innerX;
/* 322 */     this.innerZ = innerZ;
/* 323 */     this.innerRadius = innerRadius;
/* 324 */     this.innerRadiusSqr = this.innerRadius * this.innerRadius;
/*     */     
/* 326 */     this.detailLevel = detail;
/* 327 */     this.isOuter = outer;
/*     */     
/* 329 */     if (!this.isOuter) {
/* 330 */       baseDetailLevel = this.detailLevel;
/*     */     }
/* 332 */     this.cacheToken = this.master.getCacheToken() - 1;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setupSecondaryLights(int startLight, int maxLights) {
/* 338 */     defaultSetupSecondaryLights(startLight, maxLights);
/*     */   }
/*     */ 
/*     */   
/*     */   private final float distanceFromPlayer(Vector4f pos) {
/* 343 */     float dx = pos.x - this.world.getPlayerPosX();
/* 344 */     float dz = pos.y - this.world.getPlayerPosY();
/* 345 */     float distanceSquared = dx * dx + dz * dz;
/* 346 */     return distanceSquared;
/*     */   }
/*     */ 
/*     */   
/*     */   private final boolean isInfluencing(Vector4f pos, float lightSize) {
/* 351 */     float dx = Math.abs(pos.x - this.midPos.x);
/* 352 */     float dz = Math.abs(pos.y - this.midPos.z);
/*     */     
/* 354 */     if (dx > this.size.x + lightSize || dz > this.size.z + lightSize) {
/* 355 */       return false;
/*     */     }
/* 357 */     float idx = Math.abs(pos.x - this.innerX);
/* 358 */     float idz = Math.abs(pos.y - this.innerZ);
/*     */     
/* 360 */     if (idx + lightSize < this.innerRadius && idz + lightSize < this.innerRadius) {
/* 361 */       return false;
/*     */     }
/* 363 */     return true;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\light\TerrainLightManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */