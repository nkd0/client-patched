/*     */ package com.wurmonline.client.renderer.terrain.sky;
/*     */ 
/*     */ import com.wurmonline.client.GameCrashedException;
/*     */ import com.wurmonline.client.WurmClientBase;
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.client.renderer.Color;
/*     */ import com.wurmonline.client.renderer.RenderVector;
/*     */ import com.wurmonline.client.renderer.terrain.weather.Weather;
/*     */ import com.wurmonline.client.renderer.terrain.weather.WeatherControls;
/*     */ import com.wurmonline.client.resources.ResourceUrl;
/*     */ import com.wurmonline.client.resources.Resources;
/*     */ import java.awt.image.BufferedImage;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import javax.imageio.ImageIO;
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
/*     */ public final class Sky
/*     */ {
/*     */   public static final double DEGS_TO_RADS = 0.017453292519943295D;
/*     */   public static final long MILLIS_PER_DAY = 86400000L;
/*     */   public static final float NIGHT_DARKEN = 0.2F;
/*     */   public int[][] sunColorImageDirect;
/*     */   public int[][] sunColorImageIndirect;
/*     */   private int[][] ambientColorImage;
/*     */   private int[][] skycolorImage1;
/*     */   private int[][] skycolorImage2;
/*     */   private int[][] skycolorImage3;
/*  37 */   private final Planet sun = new Planet("Sol", 99L, 20.0F, 40.0F, 1, 0.75F, (short)60, false);
/*  38 */   private final Planet[] moons = new Planet[4];
/*     */   
/*     */   private float playerPhi;
/*     */   private float playerTheta;
/*  42 */   private float sunFade = 0.0F;
/*     */   private boolean sunDirect = true;
/*     */   private final World world;
/*     */   private boolean doom;
/*     */   private boolean timeFrozen = false;
/*     */   
/*     */   private static float clamp(float val, float min, float max) {
/*  49 */     return Math.max(min, Math.min(max, val));
/*     */   }
/*     */   
/*     */   public Sky(World world) {
/*  53 */     this.world = world;
/*     */     
/*  55 */     this.sunColorImageDirect = rip("img.colorplate.sun.color");
/*  56 */     this.sunColorImageIndirect = rip("img.colorplate.sun.color.indirect");
/*  57 */     this.ambientColorImage = rip("img.colorplate.sun.ambient");
/*  58 */     this.skycolorImage1 = rip("img.colorplate.sky.day");
/*  59 */     this.skycolorImage2 = rip("img.colorplate.sky.evening");
/*  60 */     this.skycolorImage3 = rip("img.colorplate.sky.night");
/*     */ 
/*     */     
/*  63 */     this.moons[0] = new Planet("Jackal", 0L, 0.0F, 40.0F, 80, 0.67499995F, (short)60, false);
/*  64 */     this.moons[0].setColor(0.6F, 0.3F, 0.3F);
/*     */     
/*  66 */     this.moons[1] = new Planet("Valrei", 1L, 56.0F, -47.0F, 50, 0.97499996F, (short)60, false);
/*  67 */     this.moons[1].setColor(0.2F, 0.7F, 0.6F);
/*     */     
/*  69 */     this.moons[2] = new Planet("Seris", 2L, 44.0F, -43.0F, 28, 0.45000002F, (short)60, false);
/*  70 */     this.moons[2].setColor(0.4F, 0.4F, 0.4F);
/*     */     
/*  72 */     this.moons[3] = new Planet("Haven", 3L, 38.0F, -39.0F, 60, 0.05F, (short)60, true);
/*  73 */     this.moons[3].setColor(0.4F, 0.6F, 0.8F);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private int[][] rip(String resourceName) {
/*     */     InputStream is;
/*  82 */     ResourceUrl url = WurmClientBase.getResourceManager().getResource(resourceName);
/*  83 */     if (url == null)
/*     */     {
/*  85 */       throw GameCrashedException.forFailure("Sky color plate " + resourceName + " not found!");
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/*  93 */       is = url.openStream();
/*     */     }
/*  95 */     catch (IOException e) {
/*     */       
/*  97 */       throw GameCrashedException.forCrash("Error accessing " + url, e);
/*     */     } 
/*     */ 
/*     */     
/* 101 */     if (is == null)
/*     */     {
/* 103 */       throw GameCrashedException.forFailure("Internal error accessing " + url);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 110 */       image = ImageIO.read(is);
/* 111 */       is.close();
/*     */     }
/* 113 */     catch (IOException e) {
/*     */       
/* 115 */       Resources.debugResource(url);
/* 116 */       throw GameCrashedException.forCrash("Error decoding " + url, e);
/*     */     } 
/*     */     
/* 119 */     if (image == null) {
/*     */       
/* 121 */       Resources.debugResource(url);
/* 122 */       throw GameCrashedException.forCrash("No decoder for " + url);
/*     */     } 
/*     */     
/* 125 */     int[][] tmp = new int[image.getWidth()][image.getHeight()];
/* 126 */     for (int x = 0; x < image.getWidth(); x++)
/*     */     {
/* 128 */       image.getRGB(0, 0, 1, image.getHeight(), tmp[x], 0, 1);
/*     */     }
/*     */     
/* 131 */     BufferedImage image = null;
/*     */     
/* 133 */     return tmp;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setTime() {
/* 138 */     this.playerPhi = (float)(this.world.getPlayerRotX() * Math.PI / 180.0D);
/* 139 */     this.playerTheta = (float)(this.world.getPlayerRotY() * Math.PI / 180.0D);
/*     */     
/* 141 */     if (this.timeFrozen) {
/*     */       return;
/*     */     }
/* 144 */     long lTime = this.world.getWurmTime() * 1000L;
/*     */     
/* 146 */     long sunTime = lTime;
/* 147 */     double sunAngle = (sunTime % 86400000L) * 360.0D / 8.64E7D;
/* 148 */     long sunAngleInt = (long)(sunAngle / 360.0D);
/* 149 */     sunAngle -= (sunAngleInt * 360L);
/* 150 */     this.sun.setAngle(sunAngle);
/*     */     
/* 152 */     (this.world.getSoundEngine()).sunAngle = sunAngle;
/* 153 */     if ((this.world.getSoundEngine()).night && sunAngle > 70.0D && sunAngle < 290.0D) {
/* 154 */       this.world.getSoundEngine().signalNightChange(false, sunAngle);
/* 155 */     } else if (!(this.world.getSoundEngine()).night && (sunAngle >= 290.0D || sunAngle <= 70.0D)) {
/* 156 */       this.world.getSoundEngine().signalNightChange(true, sunAngle);
/*     */     } 
/* 158 */     for (int i = 0; i < this.moons.length; i++) {
/*     */       
/* 160 */       long moonTime = lTime / this.moons[i].getSpeed();
/* 161 */       double moonAngle = (moonTime % 86400000L) * 360.0D / 8.64E7D;
/* 162 */       long moonAngleInt = (long)(moonAngle / 360.0D);
/* 163 */       moonAngle -= (moonAngleInt * 360L);
/*     */ 
/*     */       
/* 166 */       if (this.moons[i].getType() == 3) {
/*     */         
/* 168 */         float minValue = -60.0F;
/* 169 */         float maxValue = 60.0F;
/*     */ 
/*     */         
/* 172 */         float deltaValue = (float)sunAngle / 360.0F;
/* 173 */         float havenAngle = Math.abs(-60.0F + deltaValue * 120.0F);
/*     */         
/* 175 */         this.moons[i].setAngle((havenAngle - 30.0F));
/*     */ 
/*     */       
/*     */       }
/* 179 */       else if (!this.moons[i].getDontUpdateAngle()) {
/*     */         
/* 181 */         this.moons[i].setAngle2(moonAngle);
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 186 */     if (WeatherControls.getInstance() != null) {
/*     */       
/* 188 */       int minute = (int)(this.world.getWurmTime() / 60L);
/* 189 */       int hour = minute / 60;
/* 190 */       WeatherControls.getInstance().updateTimeLabel(hour % 24, minute % 60);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void setTimeFrozen(boolean frozen) {
/* 196 */     this.timeFrozen = frozen;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isTimeFrozen() {
/* 201 */     return this.timeFrozen;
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
/*     */   public void getSkyColor(Color color, float phi, float theta, boolean fogEnabled) {
/* 217 */     int y = (int)(theta / 0.017453292519943295D);
/* 218 */     if (y > 99) y = 99; 
/* 219 */     if (y < 0) y = 0;
/*     */     
/* 221 */     int x = (int)((phi - this.sun.getPhi()) / 0.017453292519943295D + 180.0D);
/* 222 */     while (x < 0)
/* 223 */       x += 360; 
/* 224 */     while (x >= 360) {
/* 225 */       x -= 360;
/*     */     }
/* 227 */     int col1 = this.skycolorImage1[x][y];
/* 228 */     float b1 = (col1 >> 0 & 0xFF) / 255.0F;
/* 229 */     float g1 = (col1 >> 8 & 0xFF) / 255.0F;
/* 230 */     float r1 = (col1 >> 16 & 0xFF) / 255.0F;
/*     */     
/* 232 */     int col2 = this.skycolorImage2[x][y];
/* 233 */     float b2 = (col2 >> 0 & 0xFF) / 255.0F;
/* 234 */     float g2 = (col2 >> 8 & 0xFF) / 255.0F;
/* 235 */     float r2 = (col2 >> 16 & 0xFF) / 255.0F;
/*     */     
/* 237 */     int col3 = this.skycolorImage3[x][y];
/* 238 */     float b3 = (col3 >> 0 & 0xFF) / 255.0F;
/* 239 */     float g3 = (col3 >> 8 & 0xFF) / 255.0F;
/* 240 */     float r3 = (col3 >> 16 & 0xFF) / 255.0F;
/*     */     
/* 242 */     float i = (float)(this.sun.getTheta() / Math.PI);
/* 243 */     float br = 1.0F - i;
/* 244 */     br *= br;
/* 245 */     br = 1.0F - br;
/* 246 */     br = br * 1.2F - 0.2F;
/* 247 */     if (br < 0.0F) br = 0.0F;
/*     */     
/* 249 */     float r = 0.0F;
/* 250 */     float g = 0.0F;
/* 251 */     float b = 0.0F;
/* 252 */     if (i > 0.5F) {
/*     */       
/* 254 */       i = (i - 0.5F) * 1.0F;
/*     */       
/* 256 */       if (i > 1.0F) i = 1.0F; 
/* 257 */       if (i < 0.0F) i = 0.0F; 
/* 258 */       r = r1 * i + (1.0F - i) * r2;
/* 259 */       g = g1 * i + (1.0F - i) * g2;
/* 260 */       b = b1 * i + (1.0F - i) * b2;
/*     */     }
/*     */     else {
/*     */       
/* 264 */       i *= 2.0F;
/* 265 */       i = i * i * i * i;
/* 266 */       if (i > 1.0F) i = 1.0F; 
/* 267 */       if (i < 0.0F) i = 0.0F; 
/* 268 */       r = r2 * i + (1.0F - i) * r3;
/* 269 */       g = g2 * i + (1.0F - i) * g3;
/* 270 */       b = b2 * i + (1.0F - i) * b3;
/*     */     } 
/* 272 */     r *= br;
/* 273 */     g *= br;
/* 274 */     b *= br;
/*     */     
/* 276 */     if (fogEnabled) {
/*     */       
/* 278 */       float c = 100.0F - (Weather.getInstance()).foginess * 200.0F;
/* 279 */       if (y > c) {
/*     */         
/* 281 */         float f = (y - c) / (99.0F - c) * 1.2F;
/* 282 */         if (f > 1.0F) f = 1.0F;
/*     */         
/* 284 */         Color fogColor = (Weather.getInstance()).finalFogColor;
/*     */         
/* 286 */         r = r * (1.0F - f) + fogColor.r * f;
/* 287 */         g = g * (1.0F - f) + fogColor.g * f;
/* 288 */         b = b * (1.0F - f) + fogColor.b * f;
/*     */       } 
/*     */     } 
/*     */     
/* 292 */     color.r = r;
/* 293 */     color.g = g;
/* 294 */     color.b = b;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void getSunColor(Color color, boolean direct) {
/* 300 */     int y = (int)(this.sun.getTheta() / 0.017453292519943295D);
/* 301 */     if (y < 0)
/* 302 */       y = 0; 
/* 303 */     if (y > 179) {
/* 304 */       y = 179;
/*     */     }
/*     */     
/* 307 */     y = (int)((y - 60.0F) / 120.0F * 170.0F + 10.0F);
/* 308 */     if (y < 0)
/* 309 */       y = 0; 
/* 310 */     if (y > 179) {
/* 311 */       y = 179;
/*     */     }
/* 313 */     int[][] img = direct ? this.sunColorImageDirect : this.sunColorImageIndirect;
/* 314 */     int col = img[0][179 - y];
/* 315 */     float b = (col >> 0 & 0xFF) / 255.0F;
/* 316 */     float g = (col >> 8 & 0xFF) / 255.0F;
/* 317 */     float r = (col >> 16 & 0xFF) / 255.0F;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 324 */     r *= 1.0F - this.sunFade;
/* 325 */     g *= 1.0F - this.sunFade;
/* 326 */     b *= 1.0F - this.sunFade;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 332 */     color.r = r;
/* 333 */     color.g = g;
/* 334 */     color.b = b;
/*     */   }
/*     */ 
/*     */   
/*     */   public void getSunlightColor(Color color) {
/* 339 */     int y = (int)(this.sun.getTheta() / 0.017453292519943295D * 1.2000000476837158D - 0.20000000298023224D);
/* 340 */     if (y < 0)
/* 341 */       y = 0; 
/* 342 */     if (y > 179) {
/* 343 */       y = 179;
/*     */     }
/* 345 */     float i = (float)(this.sun.getTheta() / Math.PI);
/* 346 */     float br = 1.0F - i;
/* 347 */     br *= br;
/* 348 */     br = 1.0F - br;
/* 349 */     br = br * 1.2F - 0.2F;
/* 350 */     br *= 2.0F - this.world.getWeather().getCloudiness() * getDayFactor();
/* 351 */     if (br < 0.0F) {
/* 352 */       br = 0.0F;
/*     */     }
/* 354 */     float scale = 1.0F;
/* 355 */     int[][] img = this.sunColorImageIndirect;
/* 356 */     int col = img[0][179 - y];
/* 357 */     float b = clamp((col >> 0 & 0xFF) / 255.0F * 1.0F * br, 0.0F, 1.2F);
/* 358 */     float g = clamp((col >> 8 & 0xFF) / 255.0F * 1.0F * br, 0.0F, 1.2F);
/* 359 */     float r = clamp((col >> 16 & 0xFF) / 255.0F * 1.0F * br, 0.0F, 1.2F);
/*     */     
/* 361 */     color.r = r;
/* 362 */     color.g = g;
/* 363 */     color.b = b;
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
/*     */   public void getAmbientColor(Color color) {
/* 375 */     int y = (int)(this.sun.getTheta() / 0.017453292519943295D);
/* 376 */     if (y < 0)
/* 377 */       y = 0; 
/* 378 */     if (y > 179) {
/* 379 */       y = 179;
/*     */     }
/* 381 */     boolean direct = false;
/*     */     
/* 383 */     int[][] img = this.sunColorImageIndirect;
/* 384 */     int col = img[0][179 - y];
/* 385 */     float b = (col >> 0 & 0xFF) / 255.0F;
/* 386 */     float g = (col >> 8 & 0xFF) / 255.0F;
/* 387 */     float r = (col >> 16 & 0xFF) / 255.0F;
/*     */     
/* 389 */     int col2 = this.ambientColorImage[0][179 - y];
/* 390 */     float b2 = (col2 >> 0 & 0xFF) / 255.0F;
/* 391 */     float g2 = (col2 >> 8 & 0xFF) / 255.0F;
/* 392 */     float r2 = (col2 >> 16 & 0xFF) / 255.0F;
/*     */     
/* 394 */     float i = (float)(this.sun.getTheta() / Math.PI);
/* 395 */     float br = 1.0F - i;
/* 396 */     br *= br;
/* 397 */     br = 1.0F - br;
/* 398 */     br = br * 1.2F - 0.2F;
/* 399 */     br *= 1.6F - this.world.getWeather().getCloudiness() * getDayFactor() * 0.8F;
/*     */     
/* 401 */     if (br < 0.0F) br = 0.0F;
/*     */     
/* 403 */     float dayFactor = 0.3F + 0.7F * getDayFactor() * getDayFactor() * (1.0F - this.world.getWeather().getCloudiness() * 0.5F);
/* 404 */     color.r = r2 * dayFactor;
/* 405 */     color.g = g2 * dayFactor;
/* 406 */     color.b = b2 * dayFactor;
/*     */     
/* 408 */     if (isDoom()) {
/*     */       
/* 410 */       br = 1.0F - (float)(this.sun.getTheta() / Math.PI) * 2.0F;
/* 411 */       br *= 5.0F;
/* 412 */       if (br > 0.3F) br = 0.3F; 
/* 413 */       if (br < 0.0F) br = 0.0F;
/*     */       
/* 415 */       float shift = (float)(Math.sin(this.world.getSecondsPlayed()) * 0.1D + 0.9D);
/* 416 */       float doomBr = (1.0F - this.world.getWeather().getCloudiness()) * shift * br;
/* 417 */       color.r += doomBr * 0.4F;
/* 418 */       color.g += doomBr * 0.2F;
/* 419 */       color.b += doomBr * 0.05F;
/*     */     } 
/*     */     
/* 422 */     color.r = clamp(color.r, 0.195F, 0.9F);
/* 423 */     color.g = clamp(color.g, 0.195F, 0.9F);
/* 424 */     color.b = clamp(color.b, 0.24F, 0.9F);
/* 425 */     color.a = 1.0F;
/*     */   }
/*     */ 
/*     */   
/*     */   public Color getShadowColor(Color color) {
/* 430 */     getAmbientColor(color);
/*     */     
/* 432 */     float grey = clamp((color.r + color.g + color.b) / 3.0F, 0.0F, 1.0F);
/* 433 */     color.r = grey;
/* 434 */     color.g = grey;
/* 435 */     color.b = grey;
/*     */     
/* 437 */     color.a = clamp(1.0F - 0.2F * this.world.getWeather().getCloudiness(), 0.0F, 1.0F);
/*     */     
/* 439 */     return color;
/*     */   }
/*     */ 
/*     */   
/*     */   public RenderVector getSunVector() {
/* 444 */     return this.sun.getVector();
/*     */   }
/*     */ 
/*     */   
/*     */   float getFogDensity() {
/* 449 */     return RenderVector.dotProduct(RenderVector.fromAngles(this.playerPhi, this.playerTheta), this.sun.getVector());
/*     */   }
/*     */ 
/*     */   
/*     */   public void getFogColor(Color fogCol) {
/* 454 */     int y = (int)(this.playerTheta / 0.017453292519943295D + 90.0D);
/* 455 */     y = 80;
/* 456 */     if (y > 99) y = 99; 
/* 457 */     if (y < 0) y = 0;
/*     */     
/* 459 */     int x = (int)((-this.playerPhi - this.sun.getPhi()) / 0.017453292519943295D);
/* 460 */     while (x < 0)
/* 461 */       x += 360; 
/* 462 */     while (x >= 360) {
/* 463 */       x -= 360;
/*     */     }
/* 465 */     int col1 = this.skycolorImage1[x][y];
/* 466 */     float b1 = (col1 >> 0 & 0xFF) / 255.0F;
/* 467 */     float g1 = (col1 >> 8 & 0xFF) / 255.0F;
/* 468 */     float r1 = (col1 >> 16 & 0xFF) / 255.0F;
/*     */     
/* 470 */     int col2 = this.skycolorImage2[x][y];
/* 471 */     float b2 = (col2 >> 0 & 0xFF) / 255.0F;
/* 472 */     float g2 = (col2 >> 8 & 0xFF) / 255.0F;
/* 473 */     float r2 = (col2 >> 16 & 0xFF) / 255.0F;
/*     */     
/* 475 */     int col3 = this.skycolorImage3[x][y];
/* 476 */     float b3 = (col3 >> 0 & 0xFF) / 255.0F;
/* 477 */     float g3 = (col3 >> 8 & 0xFF) / 255.0F;
/* 478 */     float r3 = (col3 >> 16 & 0xFF) / 255.0F;
/*     */     
/* 480 */     float i = (float)(this.sun.getTheta() / Math.PI);
/* 481 */     float br = 1.0F - i;
/* 482 */     br *= br;
/* 483 */     br = 1.0F - br;
/* 484 */     br = br * 1.2F - 0.2F;
/* 485 */     if (br < 0.0F) br = 0.0F;
/*     */ 
/*     */     
/* 488 */     float r = 0.0F;
/* 489 */     float g = 0.0F;
/* 490 */     float b = 0.0F;
/* 491 */     if (i > 0.5F) {
/*     */       
/* 493 */       i = (i - 0.5F) * 2.0F;
/* 494 */       i = i * i * i;
/* 495 */       r = r1 * i + (1.0F - i) * r2;
/* 496 */       g = g1 * i + (1.0F - i) * g2;
/* 497 */       b = b1 * i + (1.0F - i) * b2;
/*     */     }
/*     */     else {
/*     */       
/* 501 */       i *= 2.0F;
/* 502 */       i = i * i * i;
/* 503 */       r = r2 * i + (1.0F - i) * r3;
/* 504 */       g = g2 * i + (1.0F - i) * g3;
/* 505 */       b = b2 * i + (1.0F - i) * b3;
/*     */     } 
/*     */     
/* 508 */     int y3 = (int)(this.sun.getTheta() / 0.017453292519943295D);
/* 509 */     while (y3 < 0)
/* 510 */       y3 = 0; 
/* 511 */     while (y3 > 179) {
/* 512 */       y3 = 179;
/*     */     }
/* 514 */     int col = this.ambientColorImage[0][179 - y3];
/* 515 */     float ba = (col >> 0 & 0xFF) / 255.0F;
/* 516 */     float ga = (col >> 8 & 0xFF) / 255.0F;
/* 517 */     float ra = (col >> 16 & 0xFF) / 255.0F;
/*     */     
/* 519 */     int y4 = (int)(this.sun.getTheta() / 0.017453292519943295D);
/* 520 */     while (y4 < 0)
/* 521 */       y4 = 0; 
/* 522 */     while (y4 > 179) {
/* 523 */       y4 = 179;
/*     */     }
/* 525 */     int[][] img = this.sunDirect ? this.sunColorImageDirect : this.sunColorImageIndirect;
/* 526 */     int col4 = img[0][179 - y4];
/* 527 */     float bs = (col4 >> 0 & 0xFF) / 255.0F;
/* 528 */     float gs = (col4 >> 8 & 0xFF) / 255.0F;
/* 529 */     float rs = (col4 >> 16 & 0xFF) / 255.0F;
/*     */     
/* 531 */     float curambient = this.sunFade;
/* 532 */     r = r * (1.0F - curambient) + ra * curambient + rs * curambient * 0.5F;
/* 533 */     g = g * (1.0F - curambient) + ga * curambient + gs * curambient * 0.5F;
/* 534 */     b = b * (1.0F - curambient) + ba * curambient + bs * curambient * 0.5F;
/* 535 */     float mid = (r + g + b) / 3.0F;
/* 536 */     float saturation = curambient * 0.2F + 0.8F;
/*     */     
/* 538 */     fogCol.r = clamp((r * saturation + mid * (1.0F - saturation)) * br, 0.0F, 1.0F);
/* 539 */     fogCol.g = clamp((g * saturation + mid * (1.0F - saturation)) * br, 0.0F, 1.0F);
/* 540 */     fogCol.b = clamp((b * saturation + mid * (1.0F - saturation)) * br, 0.0F, 1.0F);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void tick() {}
/*     */ 
/*     */ 
/*     */   
/*     */   public void setSunParameters(boolean direct, float fade) {
/* 551 */     this.sunDirect = direct;
/* 552 */     this.sunFade = clamp(fade, 0.0F, 1.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   public float getSunFade() {
/* 557 */     return this.sunFade;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isSunDirect() {
/* 562 */     return this.sunDirect;
/*     */   }
/*     */ 
/*     */   
/*     */   Planet getMoon(int i) {
/* 567 */     return this.moons[i];
/*     */   }
/*     */ 
/*     */   
/*     */   float getStarColor() {
/* 572 */     return 1.0F - getDayFactor();
/*     */   }
/*     */ 
/*     */   
/*     */   public float getDayFactor() {
/* 577 */     float i = -((float)(this.sun.getTheta() / Math.PI) * 2.0F - 1.0F);
/* 578 */     i = i * 2.0F + 0.55F;
/* 579 */     if (i < 0.0F) i = 0.0F; 
/* 580 */     if (i > 1.0F) i = 1.0F; 
/* 581 */     return 1.0F - i;
/*     */   }
/*     */ 
/*     */   
/*     */   public Planet getSun() {
/* 586 */     return this.sun;
/*     */   }
/*     */ 
/*     */   
/*     */   int getMoonCount() {
/* 591 */     return this.moons.length;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isDoom() {
/* 601 */     return this.doom;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setIsDoom(boolean doom) {
/* 606 */     this.doom = doom;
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
/*     */   public void changeValreiPositionTemporary(double angle, double angleRotation1, double angleRotation2, boolean dontUpdateAngle) {
/* 618 */     this.moons[1].setTemporaryAngle(angle, angleRotation1, angleRotation2);
/* 619 */     this.moons[1].setDontUpdateAngle(dontUpdateAngle);
/*     */   }
/*     */ 
/*     */   
/*     */   public void reloadTextures() {
/* 624 */     this.sunColorImageDirect = rip("img.colorplate.sun.color");
/* 625 */     this.sunColorImageIndirect = rip("img.colorplate.sun.color.indirect");
/* 626 */     this.ambientColorImage = rip("img.colorplate.sun.ambient");
/* 627 */     this.skycolorImage1 = rip("img.colorplate.sky.day");
/* 628 */     this.skycolorImage2 = rip("img.colorplate.sky.evening");
/* 629 */     this.skycolorImage3 = rip("img.colorplate.sky.night");
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\terrain\sky\Sky.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */