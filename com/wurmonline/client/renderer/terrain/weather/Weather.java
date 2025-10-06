/*     */ package com.wurmonline.client.renderer.terrain.weather;
/*     */ 
/*     */ import com.wurmonline.client.game.SeasonManager;
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.client.job.Job;
/*     */ import com.wurmonline.client.renderer.Color;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.terrain.sky.Sky;
/*     */ import com.wurmonline.client.util.GLHelper;
/*     */ import com.wurmonline.shared.constants.WeatherConstants;
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class Weather
/*     */   implements Job
/*     */ {
/*     */   public Sky sky;
/*     */   public static final int FOG_LINEAR = 0;
/*     */   public static final int FOG_EXP = 1;
/*  20 */   private float cloudiness = 0.0F;
/*     */   
/*  22 */   public float foginess = 0.0F;
/*     */   
/*  24 */   public float rain = 0.0F;
/*     */   
/*  26 */   public float xWind = 0.0F;
/*     */   
/*  28 */   public float yWind = 0.0F;
/*     */   
/*     */   public float windForce;
/*     */   
/*  32 */   private float temperature = 20.0F;
/*     */ 
/*     */   
/*  35 */   public final Color sunFogColor = new Color();
/*     */   
/*  37 */   public final Color finalFogColor = new Color();
/*     */ 
/*     */   
/*  40 */   public float windDir = 0.0F;
/*     */   
/*  42 */   private SeasonManager.Season lastSeason = SeasonManager.Season.SUMMER;
/*     */ 
/*     */   
/*     */   private PrecipitationRenderer precipitationRenderer;
/*     */   
/*     */   private boolean weatherDirty = false;
/*     */   
/*  49 */   public Winds wind = new Winds();
/*     */   
/*     */   private boolean weatherOverride = false;
/*     */   
/*  53 */   private World world = null;
/*  54 */   private static Weather instance = null;
/*     */   
/*     */   public boolean isChallengeDestruction = false;
/*     */ 
/*     */   
/*     */   public Weather(World world) {
/*  60 */     instance = this;
/*  61 */     this.world = world;
/*  62 */     this.precipitationRenderer = new RainRenderer();
/*     */   }
/*     */ 
/*     */   
/*     */   public static Weather getInstance() {
/*  67 */     return instance;
/*     */   }
/*     */ 
/*     */   
/*     */   public void execute(Object arg) {
/*  72 */     Queue queue = (Queue)arg;
/*  73 */     render(queue);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void render(Queue queue) {
/*  79 */     if (GLHelper.useDeferredShading() || this.world.getPlayerLayer() >= 0 || this.world.getWorldRenderer().playerOnCaveEntrance()) {
/*  80 */       renderRain(queue);
/*     */     }
/*     */   }
/*     */   
/*     */   public void setSky(Sky sky) {
/*  85 */     this.sky = sky;
/*     */   }
/*     */ 
/*     */   
/*     */   public void signalWeatherChange() {
/*  90 */     this.world.getSoundEngine().signalWeatherChange(this.rain, this.windForce);
/*  91 */     this.precipitationRenderer.setPrecipAmount(this.rain);
/*     */   }
/*     */ 
/*     */   
/*     */   public float getSunFade() {
/*  96 */     return this.cloudiness * 0.75F + this.foginess;
/*     */   }
/*     */ 
/*     */   
/*     */   public final float getFoginess() {
/* 101 */     return this.foginess;
/*     */   }
/*     */ 
/*     */   
/*     */   public final Color getFogColor() {
/* 106 */     return this.finalFogColor;
/*     */   }
/*     */ 
/*     */   
/*     */   public void tick() {
/* 111 */     this.wind.tick();
/*     */     
/* 113 */     this.sky.getFogColor(this.sunFogColor);
/*     */     
/* 115 */     float rFog = 1.0F - 0.5F * this.rain;
/* 116 */     float gFog = 1.0F - 0.5F * this.rain;
/* 117 */     float bFog = 1.0F - 0.39999998F * this.rain;
/*     */     
/* 119 */     this.sunFogColor.r *= rFog;
/* 120 */     this.sunFogColor.g *= gFog;
/* 121 */     this.sunFogColor.b *= bFog;
/*     */     
/* 123 */     if (this.sky != null)
/*     */     {
/* 125 */       this.sky.tick();
/*     */     }
/*     */ 
/*     */     
/* 129 */     if (this.weatherDirty) {
/*     */       
/* 131 */       changeWeatherEffect();
/* 132 */       signalWeatherChange();
/* 133 */       this.weatherDirty = false;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void setRain(float newRain) {
/* 139 */     this.rain = newRain;
/* 140 */     this.weatherDirty = true;
/*     */   }
/*     */ 
/*     */   
/*     */   public final void setTemperature(float temp) {
/* 145 */     this.temperature = temp;
/* 146 */     this.weatherDirty = true;
/*     */   }
/*     */ 
/*     */   
/*     */   void setWindDir(float newWindDir) {
/* 151 */     this.windDir = newWindDir;
/* 152 */     updateWinds();
/* 153 */     this.weatherDirty = true;
/*     */   }
/*     */ 
/*     */   
/*     */   void setWindForce(float newWindPower) {
/* 158 */     this.windForce = newWindPower;
/* 159 */     updateWinds();
/* 160 */     this.weatherDirty = true;
/*     */   }
/*     */ 
/*     */   
/*     */   private void updateWinds() {
/* 165 */     this.xWind = WeatherConstants.getWindX(this.windDir, this.windForce);
/* 166 */     this.yWind = WeatherConstants.getWindY(this.windDir, this.windForce);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void changeWeatherEffect() {
/* 174 */     if (this.weatherOverride) {
/*     */       return;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 180 */     if (this.lastSeason != this.world.getSeasonManager().getSeason()) {
/*     */       
/* 182 */       if (this.world.getSeasonManager().getSeason() == SeasonManager.Season.WINTER) {
/*     */ 
/*     */         
/* 185 */         if (this.precipitationRenderer instanceof RainRenderer)
/*     */         {
/* 187 */           this.precipitationRenderer.cleanup();
/* 188 */           this.precipitationRenderer = new SnowRenderer();
/*     */         
/*     */         }
/*     */ 
/*     */       
/*     */       }
/* 194 */       else if (this.precipitationRenderer instanceof SnowRenderer) {
/*     */         
/* 196 */         this.precipitationRenderer.cleanup();
/* 197 */         this.precipitationRenderer = new RainRenderer();
/*     */       } 
/*     */ 
/*     */       
/* 201 */       this.lastSeason = this.world.getSeasonManager().getSeason();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void renderRain(Queue queue) {
/* 207 */     this.precipitationRenderer.render(queue, this.world);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setIgnoreWeather(boolean ignoreWeather) {
/* 212 */     this.weatherOverride = ignoreWeather;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setWeather(float cloudiness, float fogginess, float rain, float windRot, float windPower, float temp) {
/* 218 */     if (this.weatherOverride) {
/*     */       return;
/*     */     }
/*     */ 
/*     */     
/* 223 */     this.cloudiness = cloudiness;
/* 224 */     this.foginess = fogginess;
/* 225 */     this.rain = rain;
/* 226 */     this.windDir = windRot;
/* 227 */     this.windForce = windPower;
/*     */     
/* 229 */     this.temperature = temp;
/*     */     
/* 231 */     changeWeatherEffect();
/* 232 */     updateWinds();
/* 233 */     signalWeatherChange();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float getTemperature() {
/* 242 */     return this.temperature;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float getCloudiness() {
/* 251 */     return this.cloudiness;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setCloudiness(float cloudiness) {
/* 261 */     if (cloudiness > 1.0F || cloudiness < 0.0F) {
/*     */       
/* 263 */       this.cloudiness = 0.0F;
/*     */     }
/*     */     else {
/*     */       
/* 267 */       this.cloudiness = cloudiness;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void setRainColor(float red, float green, float blue) {
/* 273 */     if (this.precipitationRenderer instanceof RainRenderer)
/*     */     {
/* 275 */       ((RainRenderer)this.precipitationRenderer).setColorAndUpdate(red, green, blue);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void changeToRain() {
/* 284 */     if (!(this.precipitationRenderer instanceof RainRenderer)) {
/*     */       
/* 286 */       if (this.precipitationRenderer != null)
/*     */       {
/* 288 */         this.precipitationRenderer.cleanup();
/*     */       }
/*     */       
/* 291 */       this.precipitationRenderer = new RainRenderer();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void setChallengeDestruction(boolean isChallengeDestruction) {
/* 297 */     this.isChallengeDestruction = isChallengeDestruction;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\terrain\weather\Weather.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */