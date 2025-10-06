/*     */ package com.wurmonline.client.renderer.light;
/*     */ 
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.Frustum;
/*     */ import com.wurmonline.client.renderer.cell.Volume;
/*     */ import java.util.ArrayList;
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
/*     */ public final class VolumeLightManager
/*     */   extends LightManager
/*     */ {
/*     */   private LightManager master;
/*     */   protected final ArrayList<LightManager> subManagers;
/*     */   private float lastPlayerX;
/*     */   private float lastPlayerY;
/*     */   private float lastPlayerRot;
/*     */   private final Volume volume;
/*  28 */   private LightSource[] activeSources = new LightSource[128];
/*  29 */   private int numActiveSources = 0;
/*     */   
/*     */   private final boolean cave;
/*     */ 
/*     */   
/*     */   public VolumeLightManager(LightManager master, World world, Volume volume, boolean cave) {
/*  35 */     super(world);
/*  36 */     this.master = master;
/*  37 */     this.volume = volume;
/*  38 */     this.lastPlayerX = 0.0F;
/*  39 */     this.lastPlayerY = 0.0F;
/*  40 */     this.subManagers = new ArrayList<>();
/*  41 */     this.cave = cave;
/*  42 */     this.cacheToken = -1;
/*     */     
/*  44 */     if (master != null) {
/*     */       
/*  46 */       master.addSubManager(this);
/*  47 */       updateLightCache();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void volumeChanged() {
/*  53 */     this.cacheToken = -1;
/*  54 */     updateLightCache();
/*     */   }
/*     */ 
/*     */   
/*     */   public void setMaster(LightManager master) {
/*  59 */     if (this.master != null)
/*  60 */       this.master.removeSubManager(this); 
/*  61 */     this.master = master;
/*  62 */     if (this.master != null)
/*  63 */       this.master.addSubManager(this); 
/*  64 */     this.cacheToken = -1;
/*  65 */     updateLightCache();
/*     */   }
/*     */ 
/*     */   
/*     */   public LightManager getMaster() {
/*  70 */     return this.master;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void addSubManager(LightManager manager) {
/*  76 */     if (this.subManagers.contains(manager))
/*     */       return; 
/*  78 */     this.subManagers.add(manager);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void removeSubManager(LightManager manager) {
/*  84 */     this.subManagers.remove(manager);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void addLight(LightSource source) {
/*  90 */     this.master.addLight(source);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void removeLight(LightSource source) {
/*  96 */     this.master.removeLight(source);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getNumSecondaryLights() {
/* 102 */     return this.numActiveSources;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected LightSource getActiveLight(int index) {
/* 108 */     return this.activeSources[index];
/*     */   }
/*     */ 
/*     */   
/*     */   private final void updateLightCache() {
/* 113 */     if (this.master == null || this.cacheToken == this.master.getCacheToken()) {
/*     */       return;
/*     */     }
/*     */     
/* 117 */     this.dominant = this.master.dominant;
/*     */ 
/*     */     
/* 120 */     int prevNumSources = this.numSources;
/* 121 */     int newNumSources = this.master.numSources;
/* 122 */     this.numSources = 0;
/*     */     
/* 124 */     if (this.master.numSources == 0) {
/*     */       
/* 126 */       this.cacheToken = this.master.getCacheToken();
/*     */       
/*     */       return;
/*     */     } 
/* 130 */     LightReference[] refs = this.master.sources;
/* 131 */     for (int iLight = 0; iLight < newNumSources; iLight++) {
/*     */       
/* 133 */       LightReference ref = refs[iLight];
/* 134 */       if (ref == null || ref.source == null) {
/*     */         break;
/*     */       }
/* 137 */       Vector4f lightPos = ref.source.getLightPosition(1.0F);
/* 138 */       float rawsize = ref.source.getLightSize(1.0F);
/* 139 */       int modifier = ref.source.getLightModifier(1.0F);
/*     */       
/* 141 */       float constAtt = LightManager.getConstantAttenuation(modifier);
/* 142 */       float linearAtt = LightManager.getLinearAttenuation(modifier);
/* 143 */       float quadAtt = LightManager.getQuadraticAttenuation(modifier);
/*     */       
/* 145 */       float size = LightManager.getLightInfluenceSize(rawsize, constAtt, linearAtt, quadAtt, LightManager.getLightSizeFactor());
/* 146 */       if (isInfluencing(lightPos, size)) {
/*     */ 
/*     */         
/* 149 */         ref.currentDistance = distanceFromPlayer(lightPos);
/* 150 */         addLight(ref);
/*     */       } 
/*     */     } 
/*     */     
/* 154 */     for (int i = this.numSources; i < prevNumSources; i++) {
/* 155 */       this.sources[i] = null;
/*     */     }
/* 157 */     sortLights();
/*     */     
/* 159 */     this.cacheToken = this.master.getCacheToken();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void prepareRender(Frustum frustum) {
/* 167 */     if (this.master.numSources == 0) {
/*     */       return;
/*     */     }
/* 170 */     boolean resort = false;
/*     */     
/* 172 */     LightReference[] refs = this.master.sources;
/* 173 */     for (int iLight = 0; iLight < this.master.numSources; iLight++) {
/*     */       
/* 175 */       LightReference ref = refs[iLight];
/* 176 */       if (ref == null || ref.source == null) {
/*     */         break;
/*     */       }
/* 179 */       if (ref.dirty) {
/*     */ 
/*     */         
/* 182 */         float rawsize = ref.source.getLightSize(1.0F);
/* 183 */         int modifier = ref.source.getLightModifier(1.0F);
/*     */         
/* 185 */         float constAtt = LightManager.getConstantAttenuation(modifier);
/* 186 */         float linearAtt = LightManager.getLinearAttenuation(modifier);
/* 187 */         float quadAtt = LightManager.getQuadraticAttenuation(modifier);
/*     */         
/* 189 */         float size = LightManager.getLightInfluenceSize(rawsize, constAtt, linearAtt, quadAtt, LightManager.getLightSizeFactor());
/* 190 */         if (isInfluencing(ref.source.getLightPosition(1.0F), size)) {
/*     */           
/* 192 */           boolean doAdd = true;
/* 193 */           for (int iCurLight = 0; iCurLight < this.numSources; iCurLight++) {
/*     */             
/* 195 */             if ((this.sources[iCurLight]).source == ref.source) {
/*     */               
/* 197 */               doAdd = false;
/*     */               break;
/*     */             } 
/*     */           } 
/* 201 */           if (doAdd)
/*     */           {
/* 203 */             addLight(ref);
/* 204 */             resort = true;
/*     */           }
/*     */         
/*     */         } else {
/*     */           
/* 209 */           boolean doRemove = false;
/* 210 */           for (int iCurLight = 0; iCurLight < this.numSources; iCurLight++) {
/*     */             
/* 212 */             if ((this.sources[iCurLight]).source == ref.source) {
/*     */               
/* 214 */               doRemove = true;
/*     */               break;
/*     */             } 
/*     */           } 
/* 218 */           if (doRemove)
/* 219 */             removeLight(ref); 
/*     */         } 
/*     */       } 
/*     */     } 
/* 223 */     float dx = Math.abs(this.lastPlayerX - this.world.getPlayerPosX());
/* 224 */     float dy = Math.abs(this.lastPlayerY - this.world.getPlayerPosY());
/* 225 */     float dr = Math.abs(this.lastPlayerRot - this.world.getPlayerRotX());
/* 226 */     if (dx + dy > 0.5F)
/* 227 */       resort = true; 
/* 228 */     if (dr > 1.0F) {
/* 229 */       resort = true;
/*     */     }
/* 231 */     updateLightCache();
/*     */     
/* 233 */     if (resort) {
/*     */       
/* 235 */       for (int j = 0; j < this.numSources; j++) {
/*     */         
/* 237 */         LightReference ref = this.sources[j];
/* 238 */         if (ref == null || ref.source == null) {
/*     */           break;
/*     */         }
/* 241 */         float rot = this.world.getPlayerRotX();
/* 242 */         float rx = (float)Math.sin(rot * Math.PI / 180.0D);
/* 243 */         float ry = -((float)Math.cos(rot * Math.PI / 180.0D));
/*     */         
/* 245 */         Vector4f lightPos = ref.source.getLightPosition(1.0F);
/*     */         
/* 247 */         float diffx = lightPos.x - this.world.getPlayerPosX() + rx;
/* 248 */         float diffy = lightPos.y - this.world.getPlayerPosY() + ry;
/* 249 */         float difflen = (float)Math.sqrt((diffx * diffx + diffy * diffy));
/*     */         
/* 251 */         diffx /= difflen;
/* 252 */         diffy /= difflen;
/*     */         
/* 254 */         float dotangle = rx * diffx + ry * diffy;
/* 255 */         if (dotangle > 1.0F) dotangle = 1.0F; 
/* 256 */         if (dotangle < 0.0F) dotangle = 0.0F; 
/* 257 */         float angleFactor = dotangle * dotangle;
/*     */         
/* 259 */         float rawsize = ref.source.getLightSize(1.0F);
/* 260 */         int modifier = ref.source.getLightModifier(1.0F);
/*     */         
/* 262 */         float constAtt = LightManager.getConstantAttenuation(modifier);
/* 263 */         float linearAtt = LightManager.getLinearAttenuation(modifier);
/* 264 */         float quadAtt = LightManager.getQuadraticAttenuation(modifier);
/*     */         
/* 266 */         float size = LightManager.getLightInfluenceSize(rawsize, constAtt, linearAtt, quadAtt, LightManager.getLightSizeFactor());
/*     */         
/* 268 */         ref.currentDistance = distanceFactor(distanceFromPlayer(lightPos), size, angleFactor);
/*     */       } 
/*     */       
/* 271 */       this.lastPlayerX = this.world.getPlayerPosX();
/* 272 */       this.lastPlayerY = this.world.getPlayerPosY();
/* 273 */       this.lastPlayerRot = this.world.getPlayerRotX();
/*     */       
/* 275 */       sortLights();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 283 */     int limitSources = Options.maxDynamicLights.value() - 1;
/* 284 */     if (!Options.limitDynamicLights.value()) {
/* 285 */       limitSources = this.activeSources.length;
/*     */     }
/* 287 */     if (limitSources < 0)
/* 288 */       limitSources = 0; 
/* 289 */     if (limitSources > this.numSources)
/* 290 */       limitSources = this.numSources; 
/* 291 */     if (limitSources > this.activeSources.length) {
/* 292 */       limitSources = this.activeSources.length;
/*     */     }
/* 294 */     if (this.sources == null) {
/* 295 */       limitSources = 0;
/* 296 */     } else if (limitSources > this.sources.length) {
/* 297 */       limitSources = this.sources.length;
/*     */     } 
/* 299 */     int iActiveLights = 0; int i;
/* 300 */     for (i = 0; i < this.numSources && iActiveLights < limitSources; i++) {
/*     */       
/* 302 */       LightReference ref = this.sources[i];
/* 303 */       if (ref == null || ref.source == null) {
/*     */         break;
/*     */       }
/* 306 */       LightSource light = ref.source;
/* 307 */       Vector4f lightPos = light.getLightPosition(1.0F);
/* 308 */       float rawsize = light.getLightSize(1.0F);
/* 309 */       int modifier = light.getLightModifier(1.0F);
/*     */       
/* 311 */       float constAtt = LightManager.getConstantAttenuation(modifier);
/* 312 */       float linearAtt = LightManager.getLinearAttenuation(modifier);
/* 313 */       float quadAtt = LightManager.getQuadraticAttenuation(modifier);
/*     */       
/* 315 */       float size = LightManager.getLightInfluenceSize(rawsize, constAtt, linearAtt, quadAtt, LightManager.getLightSizeFactor());
/*     */       
/* 317 */       if (frustum.sphereInFrustum(lightPos.x, lightPos.z, lightPos.y, size) != 0)
/*     */       {
/*     */         
/* 320 */         this.activeSources[iActiveLights++] = light; } 
/*     */     } 
/* 322 */     for (i = iActiveLights; i < this.activeSources.length; i++) {
/*     */       
/* 324 */       if (this.activeSources[i] == null)
/*     */         break; 
/* 326 */       this.activeSources[i] = null;
/*     */     } 
/*     */     
/* 329 */     this.numActiveSources = iActiveLights;
/*     */     
/* 331 */     for (LightManager sub : this.subManagers) {
/* 332 */       sub.prepareRender(frustum);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void setupSecondaryLights(int startLight, int maxLights) {
/* 338 */     defaultSetupSecondaryLights(startLight, maxLights);
/*     */   }
/*     */ 
/*     */   
/*     */   public final boolean isCave() {
/* 343 */     return this.cave;
/*     */   }
/*     */ 
/*     */   
/*     */   private final boolean isInfluencing(Vector4f pos, float radius) {
/* 348 */     return this.volume.containsSphere(pos.x, pos.z, pos.y, radius);
/*     */   }
/*     */ 
/*     */   
/*     */   private final float distanceFromPlayer(Vector4f pos) {
/* 353 */     float dx = pos.x - this.world.getPlayerPosX();
/* 354 */     float dy = pos.y - this.world.getPlayerPosY();
/* 355 */     float distanceSquared = dx * dx + dy * dy;
/* 356 */     return distanceSquared;
/*     */   }
/*     */ 
/*     */   
/*     */   private final float distanceFactor(float distanceSquared, float size, float angleFactor) {
/* 361 */     return distanceSquared * 1.0F / (angleFactor + 0.05F);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\light\VolumeLightManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */