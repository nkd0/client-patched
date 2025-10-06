/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.GameCrashedException;
/*     */ import com.wurmonline.client.renderer.Matrix;
/*     */ import com.wurmonline.client.renderer.backend.Primitive;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.backend.VertexBuffer;
/*     */ import com.wurmonline.client.renderer.gui.text.TextFont;
/*     */ import com.wurmonline.client.resources.textures.ResourceTextureLoader;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ import com.wurmonline.client.stats.Stats;
/*     */ import java.nio.FloatBuffer;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class HealthBarIronRenderer
/*     */   extends HealthBarRenderer
/*     */ {
/*     */   private static final int bgImageWidth = 172;
/*  20 */   final int GAUGE_HEIGHT = 10;
/*  21 */   final int GAUGE_WIDTH = 159;
/*  22 */   final int THIN_GAUGE_HEIGHT = 6;
/*  23 */   final int FOOD_GAUGE_WIDTH = 78;
/*  24 */   final int WATER_GAUGE_WIDTH = 78;
/*  25 */   final int CCFP_GAUGE_WIDTH = 38;
/*     */   
/*     */   private VertexBuffer VBObackground;
/*     */   
/*     */   private VertexBuffer VBOgauges;
/*     */   private Matrix matrix;
/*     */   private Texture texture;
/*     */   
/*     */   public HealthBarIronRenderer(HealthBar healthBar) {
/*  34 */     super(healthBar);
/*  35 */     this.matrix = Matrix.createIdentity();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void init() {
/*  41 */     this.texture = (Texture)ResourceTextureLoader.getNowrapLinearTexture("img.texture.gui.unitframes");
/*     */ 
/*     */     
/*  44 */     this.VBObackground = VertexBuffer.create(VertexBuffer.Usage.GUI, 20, true, false, false, false, false, 2, 0, false, true);
/*  45 */     FloatBuffer vertex = this.VBObackground.lock();
/*  46 */     fillBackgroundBuffer(vertex);
/*  47 */     this.VBObackground.unlock();
/*     */ 
/*     */     
/*  50 */     this.VBOgauges = VertexBuffer.create(VertexBuffer.Usage.GUI, 40, true, false, false, false, false, 2, 0, true, true);
/*  51 */     vertex = this.VBOgauges.lock();
/*  52 */     fillGaugeBuffer(vertex);
/*  53 */     this.VBOgauges.unlock();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void renderComponent(Queue queue, float alpha) {
/*  60 */     int x = this.healthBar.x;
/*  61 */     int y = this.healthBar.y;
/*  62 */     TextFont text = this.healthBar.text;
/*     */     
/*  64 */     this.matrix.identity();
/*     */     
/*  66 */     if (this.healthBar.showName) {
/*     */       
/*  68 */       text.moveTo(x, y + text.getHeight());
/*  69 */       text.paint(queue, this.healthBar.player.getPlayerName() + (
/*  70 */           this.healthBar.normalTitle.isEmpty() ? "" : (" [" + this.healthBar.normalTitle + "]")));
/*  71 */       y += text.getHeight();
/*     */     } 
/*     */     
/*  74 */     Primitive p = queue.reservePrimitive();
/*  75 */     p.copyStateFrom(Renderer.stateAlphaBlend);
/*  76 */     p.num = 1;
/*  77 */     p.type = Primitive.Type.QUADS;
/*  78 */     p.texture[0] = this.texture;
/*  79 */     p.vertex = this.VBObackground;
/*  80 */     this.matrix.setTranslation(x, y, 0.0F);
/*  81 */     queue.queue(p, this.matrix);
/*  82 */     y = (int)(y + 27.0F);
/*     */ 
/*     */     
/*  85 */     if (this.healthBar.showCCFP()) {
/*     */       
/*  87 */       p = queue.reservePrimitive();
/*  88 */       p.copyStateFrom(Renderer.stateAlphaBlend);
/*  89 */       p.num = 1;
/*  90 */       p.offset = 4;
/*  91 */       p.type = Primitive.Type.QUADS;
/*  92 */       p.texture[0] = this.texture;
/*  93 */       p.vertex = this.VBObackground;
/*  94 */       this.matrix.setTranslation(x, y, 0.0F);
/*  95 */       queue.queue(p, this.matrix);
/*  96 */       y = (int)(y + 9.0F);
/*     */     } 
/*     */ 
/*     */     
/* 100 */     if (this.healthBar.showSB) {
/*     */       
/* 102 */       p = queue.reservePrimitive();
/* 103 */       p.copyStateFrom(Renderer.stateAlphaBlend);
/* 104 */       p.num = 1;
/* 105 */       p.offset = 8;
/* 106 */       p.type = Primitive.Type.QUADS;
/* 107 */       p.texture[0] = this.texture;
/* 108 */       p.vertex = this.VBObackground;
/* 109 */       this.matrix.setTranslation(x, y, 0.0F);
/* 110 */       queue.queue(p, this.matrix);
/* 111 */       y = (int)(y + 9.0F);
/*     */     } 
/*     */ 
/*     */     
/* 115 */     if (this.healthBar.isPriest) {
/*     */       
/* 117 */       p = queue.reservePrimitive();
/* 118 */       p.copyStateFrom(Renderer.stateAlphaBlend);
/* 119 */       p.num = 1;
/* 120 */       p.offset = 12;
/* 121 */       p.type = Primitive.Type.QUADS;
/* 122 */       p.texture[0] = this.texture;
/* 123 */       p.vertex = this.VBObackground;
/* 124 */       this.matrix.setTranslation(x, y, 0.0F);
/* 125 */       queue.queue(p, this.matrix);
/* 126 */       y = (int)(y + 13.0F);
/*     */     } 
/*     */ 
/*     */     
/* 130 */     p = queue.reservePrimitive();
/* 131 */     p.copyStateFrom(Renderer.stateAlphaBlend);
/* 132 */     p.num = 1;
/* 133 */     p.offset = 16;
/* 134 */     p.type = Primitive.Type.QUADS;
/* 135 */     p.texture[0] = this.texture;
/* 136 */     p.vertex = this.VBObackground;
/* 137 */     this.matrix.setTranslation(x, y, 0.0F);
/* 138 */     y = (int)(y + 26.0F);
/* 139 */     queue.queue(p, this.matrix);
/*     */ 
/*     */     
/* 142 */     if (this.healthBar.showSpeed) {
/*     */       
/* 144 */       String speed = Stats.speed.getCurrent();
/* 145 */       text.moveTo(x + this.healthBar.width - text.getWidth(speed), y);
/* 146 */       text.paint(queue, speed);
/*     */     } 
/*     */     
/* 149 */     if (this.healthBar.showFps) {
/*     */       
/* 151 */       String fps = "FPS: " + Stats.fps.getCurrent();
/* 152 */       text.moveTo(x, y);
/* 153 */       text.paint(queue, fps);
/*     */     } 
/*     */ 
/*     */     
/* 157 */     updateGauges(alpha);
/*     */     
/* 159 */     x = this.healthBar.x;
/* 160 */     y = this.healthBar.y;
/*     */     
/* 162 */     if (this.healthBar.showName)
/* 163 */       y += text.getHeight(); 
/* 164 */     x = (int)(x + 7.0F);
/* 165 */     y = (int)(y + 7.0F);
/*     */ 
/*     */     
/* 168 */     p = queue.reservePrimitive();
/* 169 */     p.copyStateFrom(Renderer.stateAlphaBlend);
/* 170 */     p.num = 1;
/* 171 */     p.offset = 0;
/* 172 */     p.type = Primitive.Type.QUADS;
/* 173 */     p.texture[0] = this.texture;
/* 174 */     p.vertex = this.VBOgauges;
/* 175 */     this.matrix.setTranslation(x, y, 0.0F);
/* 176 */     queue.queue(p, this.matrix);
/*     */ 
/*     */     
/* 179 */     p = queue.reservePrimitive();
/* 180 */     p.copyStateFrom(Renderer.stateAlphaBlend);
/* 181 */     p.num = 1;
/* 182 */     p.offset = 4;
/* 183 */     p.type = Primitive.Type.QUADS;
/* 184 */     p.texture[0] = this.texture;
/* 185 */     p.vertex = this.VBOgauges;
/* 186 */     this.matrix.setTranslation(x, y, 0.0F);
/* 187 */     queue.queue(p, this.matrix);
/* 188 */     y = (int)(y + 13.0F);
/*     */ 
/*     */     
/* 191 */     p = queue.reservePrimitive();
/* 192 */     p.copyStateFrom(Renderer.stateAlphaBlend);
/* 193 */     p.num = 1;
/* 194 */     p.offset = 8;
/* 195 */     p.type = Primitive.Type.QUADS;
/* 196 */     p.texture[0] = this.texture;
/* 197 */     p.vertex = this.VBOgauges;
/* 198 */     this.matrix.setTranslation(x, y, 0.0F);
/* 199 */     queue.queue(p, this.matrix);
/* 200 */     x = (int)(x + 81.0F);
/*     */ 
/*     */     
/* 203 */     p = queue.reservePrimitive();
/* 204 */     p.copyStateFrom(Renderer.stateAlphaBlend);
/* 205 */     p.blendmode = Primitive.BlendMode.OPAQUE;
/* 206 */     p.num = 1;
/* 207 */     p.offset = 12;
/* 208 */     p.type = Primitive.Type.QUADS;
/* 209 */     p.texture[0] = this.texture;
/* 210 */     p.vertex = this.VBOgauges;
/* 211 */     p.r = this.healthBar.nutrition.getValue(0.0F);
/* 212 */     p.g = 0.65882355F;
/* 213 */     p.b = 0.43137255F;
/* 214 */     this.matrix.setTranslation(x, y, 0.0F);
/* 215 */     x = (int)(x - 81.0F);
/* 216 */     y = (int)(y + 9.0F);
/* 217 */     queue.queue(p, this.matrix);
/*     */ 
/*     */     
/* 220 */     if (this.healthBar.showCCFP()) {
/*     */       
/* 222 */       p = queue.reservePrimitive();
/* 223 */       p.copyStateFrom(Renderer.stateAlphaBlend);
/* 224 */       p.blendmode = Primitive.BlendMode.OPAQUE;
/* 225 */       p.num = 1;
/* 226 */       p.offset = 16;
/* 227 */       p.type = Primitive.Type.QUADS;
/* 228 */       p.texture[0] = this.texture;
/* 229 */       p.vertex = this.VBOgauges;
/* 230 */       this.matrix.setTranslation(x, y, 0.0F);
/* 231 */       queue.queue(p, this.matrix);
/* 232 */       x += 40;
/*     */       
/* 234 */       p = queue.reservePrimitive();
/* 235 */       p.copyStateFrom(Renderer.stateAlphaBlend);
/* 236 */       p.blendmode = Primitive.BlendMode.OPAQUE;
/* 237 */       p.num = 1;
/* 238 */       p.offset = 20;
/* 239 */       p.type = Primitive.Type.QUADS;
/* 240 */       p.texture[0] = this.texture;
/* 241 */       p.vertex = this.VBOgauges;
/* 242 */       this.matrix.setTranslation(x, y, 0.0F);
/* 243 */       queue.queue(p, this.matrix);
/* 244 */       x += 40;
/*     */       
/* 246 */       p = queue.reservePrimitive();
/* 247 */       p.copyStateFrom(Renderer.stateAlphaBlend);
/* 248 */       p.blendmode = Primitive.BlendMode.OPAQUE;
/* 249 */       p.num = 1;
/* 250 */       p.offset = 24;
/* 251 */       p.type = Primitive.Type.QUADS;
/* 252 */       p.texture[0] = this.texture;
/* 253 */       p.vertex = this.VBOgauges;
/* 254 */       this.matrix.setTranslation(x, y, 0.0F);
/* 255 */       queue.queue(p, this.matrix);
/* 256 */       x += 40;
/*     */       
/* 258 */       p = queue.reservePrimitive();
/* 259 */       p.copyStateFrom(Renderer.stateAlphaBlend);
/* 260 */       p.blendmode = Primitive.BlendMode.OPAQUE;
/* 261 */       p.num = 1;
/* 262 */       p.offset = 28;
/* 263 */       p.type = Primitive.Type.QUADS;
/* 264 */       p.texture[0] = this.texture;
/* 265 */       p.vertex = this.VBOgauges;
/* 266 */       this.matrix.setTranslation(x, y, 0.0F);
/* 267 */       queue.queue(p, this.matrix);
/* 268 */       x -= 120;
/*     */       
/* 270 */       y = (int)(y + 9.0F);
/*     */     } 
/*     */ 
/*     */     
/* 274 */     if (this.healthBar.showSB) {
/*     */       
/* 276 */       p = queue.reservePrimitive();
/* 277 */       p.copyStateFrom(Renderer.stateAlphaBlend);
/* 278 */       p.blendmode = Primitive.BlendMode.OPAQUE;
/* 279 */       p.num = 1;
/* 280 */       p.offset = 32;
/* 281 */       p.type = Primitive.Type.QUADS;
/* 282 */       p.texture[0] = this.texture;
/* 283 */       p.vertex = this.VBOgauges;
/* 284 */       if (!this.healthBar.player.isSleepBonusActive()) {
/*     */         
/* 286 */         p.r = 0.5F;
/* 287 */         p.g = 0.5F;
/* 288 */         p.b = 0.5F;
/*     */       } 
/* 290 */       this.matrix.setTranslation(x, y, 0.0F);
/* 291 */       y = (int)(y + 11.0F);
/* 292 */       queue.queue(p, this.matrix);
/*     */     } 
/*     */ 
/*     */     
/* 296 */     if (this.healthBar.isPriest) {
/*     */       
/* 298 */       p = queue.reservePrimitive();
/* 299 */       p.copyStateFrom(Renderer.stateAlphaBlend);
/* 300 */       p.blendmode = Primitive.BlendMode.OPAQUE;
/* 301 */       p.num = 1;
/* 302 */       p.offset = 36;
/* 303 */       p.type = Primitive.Type.QUADS;
/* 304 */       p.texture[0] = this.texture;
/* 305 */       p.vertex = this.VBOgauges;
/* 306 */       this.matrix.setTranslation(x, y, 0.0F);
/* 307 */       queue.queue(p, this.matrix);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void updateGauges(float interpolation) {
/* 313 */     float fsta = this.healthBar.stamina.getValue(interpolation);
/* 314 */     float fdmg = this.healthBar.damage.getValue(interpolation);
/* 315 */     float ffood = this.healthBar.food.getValue(interpolation);
/* 316 */     float fwater = this.healthBar.water.getValue(interpolation);
/* 317 */     float ffavor = (this.healthBar.faithValue > 0.0F) ? (this.healthBar.favorValue / this.healthBar.faithValue) : 0.0F;
/* 318 */     float fsb = this.healthBar.player.getSleepBonusSecondsLeft();
/*     */     
/* 320 */     FloatBuffer uniBuffer = this.VBOgauges.lock();
/* 321 */     if (uniBuffer == null) {
/*     */       return;
/*     */     }
/* 324 */     if (uniBuffer.capacity() < 200) {
/* 325 */       throw GameCrashedException.forFailure("HealthBarIronRenderer sanity check failed, gague vbo capacity is " + uniBuffer.capacity() + ", need " + 'Ұ');
/*     */     }
/* 327 */     fillGaugeBuffer(uniBuffer);
/*     */     
/* 329 */     float calories = this.healthBar.calories.getValue(interpolation);
/* 330 */     float carbs = this.healthBar.carbs.getValue(interpolation);
/* 331 */     float fats = this.healthBar.fats.getValue(interpolation);
/* 332 */     float proteins = this.healthBar.proteins.getValue(interpolation);
/* 333 */     float[] ccfp = { calories, carbs, fats, proteins };
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 338 */     int j = (int)(fdmg * 159.0F);
/* 339 */     int newX = (int)((1.0F - fdmg) * 159.0F);
/* 340 */     float[] arrayOfFloat1 = GaugeComponent.TranslateLocationtoUV(1 + newX, 159, j, 10, 512, 512);
/*     */     
/* 342 */     uniBuffer.put(0, newX);
/* 343 */     uniBuffer.put(15, newX);
/*     */     
/* 345 */     uniBuffer.put(3, arrayOfFloat1[0]);
/* 346 */     uniBuffer.put(18, arrayOfFloat1[0]);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 352 */     j = (int)(fsta * 159.0F);
/* 353 */     float[] tex = GaugeComponent.TranslateLocationtoUV(1, 131, j, 10, 512, 512);
/*     */     
/* 355 */     uniBuffer.put(25, j);
/* 356 */     uniBuffer.put(30, j);
/*     */     
/* 358 */     uniBuffer.put(28, tex[4]);
/* 359 */     uniBuffer.put(33, tex[4]);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 365 */     j = (int)(fwater * 78.0F);
/* 366 */     tex = GaugeComponent.TranslateLocationtoUV(1, 142, j, 6, 512, 512);
/*     */     
/* 368 */     uniBuffer.put(45, j);
/* 369 */     uniBuffer.put(50, j);
/*     */     
/* 371 */     uniBuffer.put(48, tex[4]);
/* 372 */     uniBuffer.put(53, tex[4]);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 378 */     j = (int)(ffood * 78.0F);
/* 379 */     tex = GaugeComponent.TranslateLocationtoUV(82, 142, j, 6, 512, 512);
/*     */     
/* 381 */     uniBuffer.put(65, j);
/* 382 */     uniBuffer.put(70, j);
/*     */     
/* 384 */     uniBuffer.put(68, tex[4]);
/* 385 */     uniBuffer.put(73, tex[4]);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 390 */     for (int i = 0; i < 4; i++) {
/*     */       
/* 392 */       int k = (int)(ccfp[i] * 38.0F);
/* 393 */       arrayOfFloat1 = GaugeComponent.TranslateLocationtoUV(1 + i * 39, 177, k, 6, 512, 512);
/*     */       
/* 395 */       uniBuffer.put((17 + 4 * i) * 5, k);
/* 396 */       uniBuffer.put((18 + 4 * i) * 5, k);
/*     */       
/* 398 */       uniBuffer.put((17 + 4 * i) * 5 + 3, arrayOfFloat1[4]);
/* 399 */       uniBuffer.put((18 + 4 * i) * 5 + 3, arrayOfFloat1[4]);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 406 */     int newW = (int)(Math.min(1.0F, fsb / 18000.0F) * 159.0F);
/* 407 */     tex = GaugeComponent.TranslateLocationtoUV(1, 170, newW, 6, 512, 512);
/*     */     
/* 409 */     uniBuffer.put(165, newW);
/* 410 */     uniBuffer.put(170, newW);
/*     */     
/* 412 */     uniBuffer.put(168, tex[4]);
/* 413 */     uniBuffer.put(173, tex[4]);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 419 */     newW = (int)(ffavor * 159.0F);
/* 420 */     tex = GaugeComponent.TranslateLocationtoUV(1, 149, newW, 10, 512, 512);
/*     */     
/* 422 */     uniBuffer.put(185, newW);
/* 423 */     uniBuffer.put(190, newW);
/*     */     
/* 425 */     uniBuffer.put(188, tex[4]);
/* 426 */     uniBuffer.put(193, tex[4]);
/*     */ 
/*     */     
/* 429 */     this.VBOgauges.unlock();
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
/*     */   private void fillFloatBuffers(FloatBuffer vexBuffer, int tx, int ty, int bgWidth, int bgHeight, int canvasW, int canvasH, int translX, int translY) {
/* 445 */     float[] tex = GaugeComponent.TranslateLocationtoUV(tx, ty, bgWidth, bgHeight, canvasW, canvasH);
/* 446 */     vexBuffer.put(translX); vexBuffer.put((translY + bgHeight)); vexBuffer.put(0.0F);
/* 447 */     vexBuffer.put(tex[2]); vexBuffer.put(tex[3]);
/*     */     
/* 449 */     vexBuffer.put((translX + bgWidth)); vexBuffer.put((translY + bgHeight)); vexBuffer.put(0.0F);
/* 450 */     vexBuffer.put(tex[4]); vexBuffer.put(tex[5]);
/*     */     
/* 452 */     vexBuffer.put((translX + bgWidth)); vexBuffer.put(translY); vexBuffer.put(0.0F);
/* 453 */     vexBuffer.put(tex[6]); vexBuffer.put(tex[7]);
/*     */     
/* 455 */     vexBuffer.put(translX); vexBuffer.put(translY); vexBuffer.put(0.0F);
/* 456 */     vexBuffer.put(tex[0]); vexBuffer.put(tex[1]);
/*     */   }
/*     */ 
/*     */   
/*     */   private void fillBackgroundBuffer(FloatBuffer vertex) {
/* 461 */     fillFloatBuffers(vertex, 258, 146, 172, 27, 512, 512, 0, 0);
/* 462 */     fillFloatBuffers(vertex, 258, 173, 172, 9, 512, 512, 0, 0);
/* 463 */     fillFloatBuffers(vertex, 258, 182, 172, 9, 512, 512, 0, 0);
/* 464 */     fillFloatBuffers(vertex, 258, 191, 172, 13, 512, 512, 0, 0);
/* 465 */     fillFloatBuffers(vertex, 258, 200, 172, 12, 512, 512, 0, 0);
/*     */   }
/*     */ 
/*     */   
/*     */   private void fillGaugeBuffer(FloatBuffer vertex) {
/* 470 */     fillFloatBuffers(vertex, 1, 159, 159, 10, 512, 512, 0, 0);
/* 471 */     fillFloatBuffers(vertex, 1, 131, 159, 10, 512, 512, 0, 0);
/* 472 */     fillFloatBuffers(vertex, 1, 142, 78, 6, 512, 512, 0, 0);
/* 473 */     fillFloatBuffers(vertex, 82, 142, 78, 6, 512, 512, 0, 0);
/* 474 */     fillFloatBuffers(vertex, 1, 177, 38, 6, 512, 512, 0, 0);
/* 475 */     fillFloatBuffers(vertex, 40, 177, 38, 6, 512, 512, 0, 0);
/* 476 */     fillFloatBuffers(vertex, 79, 177, 38, 6, 512, 512, 0, 0);
/* 477 */     fillFloatBuffers(vertex, 118, 177, 38, 6, 512, 512, 0, 0);
/* 478 */     fillFloatBuffers(vertex, 1, 170, 159, 6, 512, 512, 0, 0);
/* 479 */     fillFloatBuffers(vertex, 1, 149, 159, 10, 512, 512, 0, 0);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void updatePosition() {
/* 485 */     int newH = getHeight();
/* 486 */     this.healthBar.setSize(172, newH);
/*     */   }
/*     */ 
/*     */   
/*     */   private int getHeight() {
/* 491 */     int newHeight = 40;
/* 492 */     if (this.healthBar.showName)
/* 493 */       newHeight += this.healthBar.text.getHeight(); 
/* 494 */     if (this.healthBar.showFps || this.healthBar.showSpeed)
/* 495 */       newHeight += this.healthBar.text.getHeight(); 
/* 496 */     if (this.healthBar.isPriest)
/* 497 */       newHeight += 13; 
/* 498 */     if (this.healthBar.showSB)
/* 499 */       newHeight += 9; 
/* 500 */     if (this.healthBar.showCCFP())
/* 501 */       newHeight += 9; 
/* 502 */     return newHeight;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\HealthBarIronRenderer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */