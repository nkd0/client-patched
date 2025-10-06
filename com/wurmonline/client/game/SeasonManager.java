/*     */ package com.wurmonline.client.game;
/*     */ 
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.terrain.weather.Weather;
/*     */ import java.util.Random;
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
/*     */ public final class SeasonManager
/*     */ {
/*     */   private static final int DAY = 86400;
/*     */   private static final int YEAR = 29030400;
/*     */   private final World world;
/*  26 */   private float averageTemperature = 9.0F;
/*     */ 
/*     */   
/*  29 */   private float dayNightDeltaT = 12.0F;
/*     */ 
/*     */   
/*  32 */   private float summerWinterDeltaT = 24.0F;
/*     */ 
/*     */   
/*     */   private float currentTemperature;
/*     */ 
/*     */   
/*  38 */   private Season currentSeason = Season.SUMMER;
/*     */ 
/*     */   
/*  41 */   private SeasonProperties seasonProperties = (new SeasonProperties.Builder()).build();
/*     */ 
/*     */   
/*  44 */   private float elevation = 0.0F;
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean initialized = false;
/*     */ 
/*     */ 
/*     */   
/*     */   public enum Season
/*     */   {
/*  54 */     WINTER(".winter"),
/*  55 */     SPRING(".spring"),
/*  56 */     SUMMER(".summer"),
/*  57 */     FALL(".fall");
/*     */     
/*     */     private final String mapping;
/*     */ 
/*     */     
/*     */     Season(String mapping) {
/*  63 */       this.mapping = mapping;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public String getMapping() {
/*  73 */       return this.mapping;
/*     */     } }
/*     */   public static final class SeasonProperties { private final float insectRate; private final float leafRate;
/*     */     private final float flowerRate;
/*     */     private final float birdRate;
/*     */     private final float grassScale;
/*     */     private final float fireflyRate;
/*     */     
/*  81 */     public static final class Builder { private float insectRate = 0.0F;
/*  82 */       private float fireflyRate = 0.0F;
/*  83 */       private float leafRate = 0.0F;
/*  84 */       private float flowerRate = 0.0F;
/*  85 */       private float birdRate = 0.0F;
/*  86 */       private float grassScale = 0.0F;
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
/*     */       public Builder insectRate(float rate) {
/*  98 */         this.insectRate = rate;
/*  99 */         return this;
/*     */       }
/*     */ 
/*     */       
/*     */       public Builder fireflyRate(float rate) {
/* 104 */         this.fireflyRate = rate;
/* 105 */         return this;
/*     */       }
/*     */ 
/*     */       
/*     */       public Builder leafRate(float rate) {
/* 110 */         this.leafRate = rate;
/* 111 */         return this;
/*     */       }
/*     */ 
/*     */       
/*     */       public Builder flowerRate(float rate) {
/* 116 */         this.flowerRate = rate;
/* 117 */         return this;
/*     */       }
/*     */ 
/*     */       
/*     */       public Builder birdRate(float rate) {
/* 122 */         this.birdRate = rate;
/* 123 */         return this;
/*     */       }
/*     */ 
/*     */       
/*     */       public Builder grassScale(float s) {
/* 128 */         this.grassScale = s;
/* 129 */         return this;
/*     */       }
/*     */ 
/*     */ 
/*     */       
/*     */       public SeasonManager.SeasonProperties build() {
/* 135 */         return new SeasonManager.SeasonProperties(this);
/*     */       } }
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
/*     */     private SeasonProperties(Builder builder) {
/* 152 */       this.insectRate = builder.insectRate;
/* 153 */       this.fireflyRate = builder.fireflyRate;
/* 154 */       this.leafRate = builder.leafRate;
/* 155 */       this.flowerRate = builder.flowerRate;
/* 156 */       this.birdRate = builder.birdRate;
/* 157 */       this.grassScale = builder.grassScale;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public float getInsectRate() {
/* 167 */       return this.insectRate;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public float getFireflyRate() {
/* 177 */       return this.fireflyRate;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public float getLeafRate() {
/* 187 */       return this.leafRate;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public float getFlowerRate() {
/* 197 */       return this.flowerRate;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public float getBirdRate() {
/* 207 */       return this.birdRate;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public float getGrassScale() {
/* 217 */       return this.grassScale;
/*     */     } }
/*     */ 
/*     */   
/*     */   public SeasonManager(World aWorld)
/*     */   {
/* 223 */     this.world = aWorld;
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
/*     */   public void initialize(long time, float playerHeight) {
/* 235 */     this.initialized = true;
/*     */     
/* 237 */     Random random = new Random();
/* 238 */     random.setSeed(time / 29030400L);
/* 239 */     this.averageTemperature += random.nextFloat() - 0.5F;
/* 240 */     this.summerWinterDeltaT += random.nextFloat() - 0.5F;
/*     */     
/* 242 */     updateAvgTemperature(time);
/* 243 */     playerMoved(playerHeight);
/* 244 */     update(time, true);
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
/*     */   public void tick(long time) {
/* 257 */     updateAvgTemperature(time);
/* 258 */     updateWeather();
/*     */     
/* 260 */     update(time, false);
/*     */   }
/*     */   public static final class Builder {
/*     */     private float insectRate = 0.0F;
/*     */     private float fireflyRate = 0.0F;
/*     */     private float leafRate = 0.0F;
/*     */     private float flowerRate = 0.0F;
/*     */     private float birdRate = 0.0F;
/*     */     private float grassScale = 0.0F; public Builder insectRate(float rate) { this.insectRate = rate; return this; } public Builder fireflyRate(float rate) { this.fireflyRate = rate; return this; } public Builder leafRate(float rate) { this.leafRate = rate; return this; } public Builder flowerRate(float rate) { this.flowerRate = rate;
/*     */       return this; } public Builder birdRate(float rate) { this.birdRate = rate;
/*     */       return this; } public Builder grassScale(float s) { this.grassScale = s;
/* 271 */       return this; } public SeasonManager.SeasonProperties build() { return new SeasonManager.SeasonProperties(this); } } private void updateAvgTemperature(long time) { this.currentTemperature = getDayNightCycleTemp(time) + getYearCycleTemp(time); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void playerMoved(float playerElevation) {
/* 280 */     this.elevation = playerElevation;
/* 281 */     updateWeather();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void updateWeather() {
/* 291 */     Weather.getInstance().setTemperature(getTemperature(this.elevation));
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
/*     */   private void update(long time, boolean changeSeason) {
/* 303 */     if (this.world.getServerConnection().isDev() && Options.seasonOverride.value() > 0) {
/*     */       
/* 305 */       this.currentSeason = Season.values()[Options.seasonOverride.value() - 1];
/* 306 */       this.seasonProperties = buildSeasonProperties(this.currentSeason, 20.0F, 0.0F);
/*     */       
/*     */       return;
/*     */     } 
/*     */     
/* 311 */     if (this.world.getServerName() != null)
/*     */     {
/* 313 */       if (this.world.getServerName().equals("Golden Valley")) {
/*     */         
/* 315 */         this.currentSeason = Season.SUMMER;
/* 316 */         this.seasonProperties = buildSeasonProperties(this.currentSeason, 20.0F, 0.0F);
/*     */         
/*     */         return;
/*     */       } 
/*     */     }
/* 321 */     Season oldSeason = this.currentSeason;
/*     */     
/* 323 */     float yearCycleTemp = getYearCycleTemp(time);
/*     */     
/* 325 */     float dT = yearCycleTemp - getYearCycleTemp(time - 86400L);
/*     */     
/* 327 */     if (changeSeason)
/*     */     {
/* 329 */       this.currentSeason = selectSeason(yearCycleTemp, dT);
/*     */     }
/* 331 */     this.seasonProperties = buildSeasonProperties(this.currentSeason, yearCycleTemp, dT);
/*     */     
/* 333 */     if (oldSeason == this.currentSeason);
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
/*     */   private Season selectSeason(float yearCycleTemp, float dT) {
/*     */     Season newSeason;
/* 349 */     if (yearCycleTemp > 10.0F) {
/*     */       
/* 351 */       newSeason = Season.SUMMER;
/*     */     }
/* 353 */     else if (yearCycleTemp < -2.0F) {
/*     */       
/* 355 */       newSeason = Season.WINTER;
/*     */     }
/* 357 */     else if (dT > 0.0F) {
/*     */       
/* 359 */       newSeason = Season.SPRING;
/*     */     }
/*     */     else {
/*     */       
/* 363 */       newSeason = Season.FALL;
/*     */     } 
/*     */     
/* 366 */     return newSeason;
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
/*     */   private SeasonProperties buildSeasonProperties(Season season, float temp, float dT) {
/*     */     float fireflyRate;
/* 384 */     SeasonProperties.Builder builder = new SeasonProperties.Builder();
/*     */     
/* 386 */     switch (season) {
/*     */       
/*     */       case SPRING:
/* 389 */         builder.insectRate(1.0F)
/* 390 */           .flowerRate(1.0F)
/* 391 */           .birdRate(1.0F)
/* 392 */           .grassScale(0.6F);
/*     */         break;
/*     */       
/*     */       case SUMMER:
/* 396 */         fireflyRate = 0.0F;
/* 397 */         if (temp > 18.0F && temp < 22.0F && dT < 0.0F)
/*     */         {
/* 399 */           fireflyRate = 1.0F - Math.abs(temp - 20.0F) / 2.0F;
/*     */         }
/* 401 */         builder.insectRate(0.6F)
/* 402 */           .fireflyRate(fireflyRate)
/* 403 */           .leafRate(0.2F)
/* 404 */           .flowerRate(0.3F)
/* 405 */           .birdRate(0.8F)
/* 406 */           .grassScale(0.8F);
/*     */         break;
/*     */       case FALL:
/* 409 */         builder.insectRate(0.2F)
/* 410 */           .leafRate(1.0F)
/* 411 */           .flowerRate(0.1F)
/* 412 */           .birdRate(0.7F)
/* 413 */           .grassScale(1.0F);
/*     */         break;
/*     */       case WINTER:
/* 416 */         builder.leafRate(0.1F)
/* 417 */           .flowerRate(0.0F)
/* 418 */           .birdRate(0.2F)
/* 419 */           .grassScale(0.75F);
/*     */         break;
/*     */     } 
/*     */ 
/*     */     
/* 424 */     return builder.build();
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
/*     */   private float getDayNightCycleTemp(long wurmtime) {
/* 436 */     float hour = (float)wurmtime % 86400.0F / 3600.0F;
/*     */     
/* 438 */     float dayFraction = (hour - 3.5F) / 24.0F;
/*     */ 
/*     */     
/* 441 */     float amplitude = this.dayNightDeltaT * 0.5F * (1.0F - 0.3F * Weather.getInstance().getCloudiness());
/*     */     
/* 443 */     return amplitude * (float)-Math.cos(6.283185307179586D * dayFraction);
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
/*     */   private float getYearCycleTemp(long wurmtime) {
/* 455 */     float yearFraction = (float)wurmtime % 2.90304E7F / 2.90304E7F;
/*     */     
/* 457 */     return this.averageTemperature + this.summerWinterDeltaT * 0.5F * (float)-Math.cos(6.283185307179586D * yearFraction);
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
/*     */   private float getTemperature(float height) {
/* 470 */     return this.currentTemperature - 0.0064999997F * height;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getSeasonAppendix() {
/* 480 */     return this.currentSeason.getMapping();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Season getSeason() {
/* 490 */     return this.currentSeason;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public SeasonProperties getSeasonProperties() {
/* 500 */     return this.seasonProperties;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isInitialized() {
/* 505 */     return this.initialized;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\game\SeasonManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */