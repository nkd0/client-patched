/*     */ package com.wurmonline.client.renderer.terrain;
/*     */ 
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.client.renderer.model.ModelResourceLoader;
/*     */ import com.wurmonline.client.renderer.model.ModelResourceWrapper;
/*     */ import com.wurmonline.client.util.BufferUtil;
/*     */ import com.wurmonline.mesh.BushData;
/*     */ import com.wurmonline.mesh.Tiles;
/*     */ import com.wurmonline.mesh.TreeData;
/*     */ import java.awt.image.BufferedImage;
/*     */ import java.awt.image.DataBufferByte;
/*     */ import java.io.FileNotFoundException;
/*     */ import java.io.FileOutputStream;
/*     */ import java.io.IOException;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.nio.FloatBuffer;
/*     */ import javax.imageio.ImageIO;
/*     */ import org.lwjgl.opengl.GL11;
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
/*     */ 
/*     */ public final class TreeTextureBuilder
/*     */ {
/*     */   private static final int WIDTH = 256;
/*     */   private static final int HEIGHT = 256;
/*     */   private static final int GRID_WIDTH = 4;
/*     */   private static final int GRID_HEIGHT = 8;
/*     */   private static final int FULL_WIDTH = 1024;
/*     */   private static final int FULL_HEIGHT = 2048;
/*  96 */   private static final float[] treeImageWidths = new float[32];
/*  97 */   private static final float[] treeImageHeights = new float[32];
/*     */   
/*     */   private float x0;
/*     */   
/*     */   private float y0;
/*     */   
/*     */   private float x1;
/*     */   private float y1;
/*     */   private World world;
/*     */   
/*     */   public TreeTextureBuilder(World theWorld) {
/* 108 */     this.world = theWorld;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void buildTextures() {
/* 114 */     ByteBuffer pixelBuffer = BufferUtil.newByteBuffer(262144);
/* 115 */     BufferedImage bi = new BufferedImage(1024, 2048, 6);
/* 116 */     byte[] pixels = ((DataBufferByte)bi.getRaster().getDataBuffer()).getData();
/*     */     
/* 118 */     GL11.glViewport(0, 0, 256, 256);
/* 119 */     GL11.glClearColor(1.0F, 1.0F, 1.0F, 1.0F);
/*     */     
/* 121 */     GL11.glMatrixMode(5889);
/* 122 */     GL11.glLoadIdentity();
/* 123 */     GL11.glOrtho(0.0D, 256.0D, 256.0D, 0.0D, -1000.0D, 1000.0D);
/* 124 */     GL11.glMatrixMode(5888);
/* 125 */     GL11.glLoadIdentity();
/*     */     
/* 127 */     GL11.glEnable(3553);
/* 128 */     GL11.glDepthMask(true);
/* 129 */     GL11.glEnable(2929);
/*     */     int x;
/* 131 */     for (x = 0; x < 4; x++) {
/*     */       
/* 133 */       for (int y = 0; y < 8; y++) {
/*     */         
/* 135 */         if (!handleSingleModel(x, y, pixelBuffer, pixels))
/*     */         {
/* 137 */           handleSingleBushModel(x, y, pixelBuffer, pixels);
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 142 */     GL11.glClearColor(0.0F, 0.0F, 0.0F, 0.0F);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 147 */     for (x = 0; x < 1024; x++) {
/*     */       
/* 149 */       for (int y = 0; y < 2048; y++) {
/*     */         
/* 151 */         int a, i = x + y * 1024;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 158 */         int raw_r = pixels[i * 4 + 0] & 0xFF;
/* 159 */         int raw_g = pixels[i * 4 + 1] & 0xFF;
/* 160 */         int raw_b = pixels[i * 4 + 2] & 0xFF;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 169 */         if (raw_r >= 250 && raw_g + raw_b < 5) {
/*     */           
/* 171 */           a = 0;
/*     */         }
/*     */         else {
/*     */           
/* 175 */           a = 255;
/*     */         } 
/* 177 */         pixels[i * 4 + 0] = (byte)a;
/* 178 */         pixels[i * 4 + 1] = (byte)raw_b;
/* 179 */         pixels[i * 4 + 2] = (byte)raw_g;
/* 180 */         pixels[i * 4 + 3] = (byte)raw_r;
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 185 */     for (x = 0; x < 1024; x++) {
/*     */       
/* 187 */       for (int y = 0; y < 2048; y++) {
/*     */         
/* 189 */         int i = x + y * 1024;
/* 190 */         int mask = 1;
/*     */         
/* 192 */         int a = pixels[i * 4 + 0] & 0xFF;
/* 193 */         int b = pixels[i * 4 + 1] & 0xFF;
/* 194 */         int g = pixels[i * 4 + 2] & 0xFF;
/* 195 */         int r = pixels[i * 4 + 3] & 0xFF;
/*     */ 
/*     */         
/* 198 */         if (a == 0) {
/*     */           
/* 200 */           int samples = 0;
/* 201 */           r = 0;
/* 202 */           g = 0;
/* 203 */           b = 0;
/* 204 */           for (int xx = x - 1; xx <= x + 1; xx++) {
/*     */             
/* 206 */             for (int yy = y - 1; yy <= y + 1; yy++) {
/*     */               
/* 208 */               if (xx >= 0 && yy >= 0 && xx < 1024 && yy < 2048) {
/*     */                 
/* 210 */                 int j = xx + yy * 1024;
/* 211 */                 int a2 = pixels[j * 4 + 0] & 0xFF;
/* 212 */                 if (a2 != 0) {
/*     */                   
/* 214 */                   samples++;
/* 215 */                   b += pixels[j * 4 + 1] & 0xFF;
/* 216 */                   g += pixels[j * 4 + 2] & 0xFF;
/* 217 */                   r += pixels[j * 4 + 3] & 0xFF;
/*     */                 } 
/*     */               } 
/*     */             } 
/*     */           } 
/* 222 */           if (samples == 0) {
/*     */             
/* 224 */             r = 0;
/* 225 */             g = 0;
/* 226 */             b = 0;
/*     */           }
/*     */           else {
/*     */             
/* 230 */             r /= samples;
/* 231 */             g /= samples;
/* 232 */             b /= samples;
/*     */           } 
/*     */         } 
/*     */         
/* 236 */         pixels[i * 4 + 0] = (byte)a;
/* 237 */         pixels[i * 4 + 1] = (byte)b;
/* 238 */         pixels[i * 4 + 2] = (byte)g;
/* 239 */         pixels[i * 4 + 3] = (byte)r;
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/*     */     try {
/* 245 */       ImageIO.write(bi, "png", new FileOutputStream("trees.png"));
/*     */     }
/* 247 */     catch (FileNotFoundException e) {
/*     */       
/* 249 */       e.printStackTrace();
/*     */     }
/* 251 */     catch (IOException e) {
/*     */       
/* 253 */       e.printStackTrace();
/*     */     } 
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
/*     */   private boolean handleSingleModel(int x, int y, ByteBuffer pixelBuffer, byte[] pixels) {
/* 290 */     int treeId = x + y * 4;
/*     */     
/* 292 */     if (!TreeData.isValidTree(treeId))
/*     */     {
/* 294 */       return false;
/*     */     }
/*     */     
/* 297 */     TreeData.TreeType tt = TreeData.TreeType.fromInt(treeId);
/*     */     
/* 299 */     String modelName = tt.getModelResourceName(15);
/*     */     
/* 301 */     Tiles.Tile tile = this.world.getNearTerrainBuffer().getTileType(x, y);
/*     */     
/* 303 */     GL11.glClear(16640);
/*     */     
/* 305 */     System.out.println("Building texture for " + modelName);
/*     */     
/* 307 */     ModelResourceWrapper model = ModelResourceLoader.getModel(modelName);
/*     */     
/* 309 */     model.waitUntilLoaded();
/*     */     
/* 311 */     int size = 10000;
/* 312 */     FloatBuffer buf = null;
/* 313 */     int len = -1;
/*     */     
/* 315 */     GL11.glPushMatrix();
/*     */     
/* 317 */     GL11.glTranslatef(128.0F, 128.0F, 0.0F);
/* 318 */     GL11.glRotatef(90.0F, 0.0F, 1.0F, 0.0F);
/* 319 */     GL11.glRotatef(10.0F, 0.0F, 0.0F, 1.0F);
/*     */     
/*     */     while (true) {
/* 322 */       size *= 3;
/* 323 */       buf = BufferUtil.newFloatBuffer(size);
/* 324 */       buf.clear();
/* 325 */       GL11.glFeedbackBuffer(1536, buf);
/* 326 */       GL11.glRenderMode(7169);
/*     */ 
/*     */       
/* 329 */       len = GL11.glRenderMode(7168);
/*     */       
/* 331 */       if (len >= 0) {
/* 332 */         System.out.println("Rendered with size=" + size + " len=" + len);
/*     */         
/* 334 */         GL11.glPopMatrix();
/*     */         
/* 336 */         float s = tile.isBush() ? 2.5F : 10.0F;
/*     */ 
/*     */ 
/*     */         
/* 340 */         this.x0 = this.y0 = 1.0E9F;
/* 341 */         this.x1 = this.y1 = -1.0E9F;
/*     */         
/* 343 */         printBuffer(buf, len);
/*     */         
/* 345 */         this.x0 -= 128.0F;
/* 346 */         this.x1 -= 128.0F;
/* 347 */         this.y0 -= 128.0F;
/* 348 */         this.y1 -= 128.0F;
/*     */ 
/*     */         
/* 351 */         System.out.println("Result raw x0=" + this.x0 + " x1=" + this.x1 + " y0=" + this.y0 + " y1=" + this.y1);
/* 352 */         System.out.println("Expected size x0=" + (this.x0 * s) + " x1=" + (this.x1 * s) + " y0=" + (this.y0 * s) + " y1=" + (this.y1 * s));
/*     */         
/* 354 */         this.y1 = 1.0F / s;
/*     */ 
/*     */         
/* 357 */         float dx = this.x1 - this.x0;
/* 358 */         float dy = this.y1 - this.y0;
/* 359 */         float w = 255.0F / dx;
/* 360 */         float h = 255.0F / dy;
/*     */         
/* 362 */         treeImageWidths[treeId] = w / 256.0F;
/* 363 */         treeImageHeights[treeId] = h / 256.0F;
/* 364 */         System.out.println("w=" + w + " (" + (w / 256.0F) + ") h=" + h + " (" + (h / 256.0F) + ")");
/*     */         
/* 366 */         GL11.glColor4f(1.0F, 0.0F, 0.0F, 1.0F);
/* 367 */         GL11.glBegin(5);
/*     */         
/* 369 */         GL11.glVertex2f(0.0F, 0.0F);
/* 370 */         GL11.glVertex2f(0.0F, 256.0F);
/* 371 */         GL11.glVertex2f(256.0F, 0.0F);
/* 372 */         GL11.glVertex2f(256.0F, 256.0F);
/*     */         
/* 374 */         GL11.glEnd();
/* 375 */         GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
/*     */ 
/*     */         
/* 378 */         GL11.glEnable(3008);
/* 379 */         GL11.glAlphaFunc(516, 0.5F);
/*     */         
/* 381 */         GL11.glEnable(16384);
/* 382 */         GL11.glEnable(2977);
/*     */         
/* 384 */         setupLight(16384);
/*     */         
/* 386 */         GL11.glPushMatrix();
/*     */         
/* 388 */         GL11.glTranslatef(128.0F, 0.0F, 0.0F);
/* 389 */         GL11.glScalef(w, h, 10.0F);
/* 390 */         GL11.glTranslatef(0.0F, 1.0F / s, 0.0F);
/* 391 */         GL11.glRotatef(90.0F, 0.0F, 1.0F, 0.0F);
/* 392 */         GL11.glRotatef(10.0F, 0.0F, 0.0F, 1.0F);
/*     */ 
/*     */ 
/*     */         
/* 396 */         GL11.glPopMatrix();
/*     */         
/* 398 */         GL11.glDisable(2977);
/* 399 */         GL11.glDisable(2896);
/* 400 */         GL11.glDisable(16384);
/* 401 */         GL11.glDisable(3008);
/*     */ 
/*     */         
/* 404 */         pixelBuffer.rewind();
/* 405 */         GL11.glReadPixels(0, 0, 256, 256, 6408, 5121, pixelBuffer);
/*     */         
/* 407 */         pixelBuffer.rewind();
/* 408 */         int xOrigin = tt.getTexturPosX() * 256;
/* 409 */         int yOrigin = tt.getTexturPosY() * 256;
/* 410 */         for (int row = 0; row < 256; row++) {
/*     */           
/* 412 */           int posPixel = xOrigin + (yOrigin + row) * 1024;
/* 413 */           pixelBuffer.get(pixels, posPixel * 4, 1024);
/*     */         } 
/*     */         
/* 416 */         return false;
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private void handleSingleBushModel(int x, int y, ByteBuffer pixelBuffer, byte[] pixels) {
/* 422 */     int bushId = x + y * 4 - TreeData.TreeType.getLength();
/*     */     
/* 424 */     if (!BushData.isValidBush(bushId)) {
/*     */       return;
/*     */     }
/*     */ 
/*     */     
/* 429 */     BushData.BushType bt = BushData.BushType.fromInt(bushId);
/*     */     
/* 431 */     String modelName = bt.getModelResourceName(15);
/*     */     
/* 433 */     Tiles.Tile tile = this.world.getNearTerrainBuffer().getTileType(x, y);
/*     */     
/* 435 */     GL11.glClear(16640);
/*     */     
/* 437 */     System.out.println("Building texture for " + modelName);
/*     */     
/* 439 */     ModelResourceWrapper model = ModelResourceLoader.getModel(modelName);
/*     */     
/* 441 */     model.waitUntilLoaded();
/*     */     
/* 443 */     int size = 10000;
/* 444 */     FloatBuffer buf = null;
/* 445 */     int len = -1;
/*     */     
/* 447 */     GL11.glPushMatrix();
/*     */     
/* 449 */     GL11.glTranslatef(128.0F, 128.0F, 0.0F);
/* 450 */     GL11.glRotatef(90.0F, 0.0F, 1.0F, 0.0F);
/* 451 */     GL11.glRotatef(10.0F, 0.0F, 0.0F, 1.0F);
/*     */     
/*     */     while (true) {
/* 454 */       size *= 3;
/* 455 */       buf = BufferUtil.newFloatBuffer(size);
/* 456 */       buf.clear();
/* 457 */       GL11.glFeedbackBuffer(1536, buf);
/* 458 */       GL11.glRenderMode(7169);
/*     */ 
/*     */       
/* 461 */       len = GL11.glRenderMode(7168);
/*     */       
/* 463 */       if (len >= 0) {
/* 464 */         System.out.println("Rendered with size=" + size + " len=" + len);
/*     */         
/* 466 */         GL11.glPopMatrix();
/*     */         
/* 468 */         float s = tile.isBush() ? 2.5F : 10.0F;
/*     */ 
/*     */         
/* 471 */         this.x0 = this.y0 = 1.0E9F;
/* 472 */         this.x1 = this.y1 = -1.0E9F;
/*     */         
/* 474 */         printBuffer(buf, len);
/*     */         
/* 476 */         this.x0 -= 128.0F;
/* 477 */         this.x1 -= 128.0F;
/* 478 */         this.y0 -= 128.0F;
/* 479 */         this.y1 -= 128.0F;
/*     */ 
/*     */         
/* 482 */         System.out.println("Result raw x0=" + this.x0 + " x1=" + this.x1 + " y0=" + this.y0 + " y1=" + this.y1);
/* 483 */         System.out.println("Expected size x0=" + (this.x0 * s) + " x1=" + (this.x1 * s) + " y0=" + (this.y0 * s) + " y1=" + (this.y1 * s));
/*     */         
/* 485 */         this.y1 = 1.0F / s;
/*     */ 
/*     */         
/* 488 */         float dx = this.x1 - this.x0;
/* 489 */         float dy = this.y1 - this.y0;
/* 490 */         float w = 255.0F / dx;
/* 491 */         float h = 255.0F / dy;
/*     */         
/* 493 */         treeImageWidths[bushId] = w / 256.0F;
/* 494 */         treeImageHeights[bushId] = h / 256.0F;
/* 495 */         System.out.println("w=" + w + " (" + (w / 256.0F) + ") h=" + h + " (" + (h / 256.0F) + ")");
/*     */         
/* 497 */         GL11.glColor4f(1.0F, 0.0F, 0.0F, 1.0F);
/* 498 */         GL11.glBegin(5);
/*     */         
/* 500 */         GL11.glVertex2f(0.0F, 0.0F);
/* 501 */         GL11.glVertex2f(0.0F, 256.0F);
/* 502 */         GL11.glVertex2f(256.0F, 0.0F);
/* 503 */         GL11.glVertex2f(256.0F, 256.0F);
/*     */         
/* 505 */         GL11.glEnd();
/* 506 */         GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
/*     */ 
/*     */         
/* 509 */         GL11.glEnable(3008);
/* 510 */         GL11.glAlphaFunc(516, 0.5F);
/*     */         
/* 512 */         GL11.glEnable(16384);
/* 513 */         GL11.glEnable(2977);
/*     */         
/* 515 */         setupLight(16384);
/*     */         
/* 517 */         GL11.glPushMatrix();
/*     */         
/* 519 */         GL11.glTranslatef(128.0F, 0.0F, 0.0F);
/* 520 */         GL11.glScalef(w, h, 10.0F);
/* 521 */         GL11.glTranslatef(0.0F, 1.0F / s, 0.0F);
/* 522 */         GL11.glRotatef(90.0F, 0.0F, 1.0F, 0.0F);
/* 523 */         GL11.glRotatef(10.0F, 0.0F, 0.0F, 1.0F);
/*     */ 
/*     */ 
/*     */         
/* 527 */         GL11.glPopMatrix();
/*     */         
/* 529 */         GL11.glDisable(2977);
/* 530 */         GL11.glDisable(2896);
/* 531 */         GL11.glDisable(16384);
/* 532 */         GL11.glDisable(3008);
/*     */ 
/*     */         
/* 535 */         pixelBuffer.rewind();
/* 536 */         GL11.glReadPixels(0, 0, 256, 256, 6408, 5121, pixelBuffer);
/*     */         
/* 538 */         pixelBuffer.rewind();
/* 539 */         int xOrigin = bt.getTexturPosX() * 256;
/* 540 */         int yOrigin = bt.getTexturPosY() * 256;
/* 541 */         for (int row = 0; row < 256; row++) {
/*     */           
/* 543 */           int posPixel = xOrigin + (yOrigin + row) * 1024;
/* 544 */           pixelBuffer.get(pixels, posPixel * 4, 1024);
/*     */         } 
/*     */         return;
/*     */       } 
/*     */     } 
/*     */   } private void setupLight(int light_id) {
/* 550 */     GL11.glLightModel(2899, BufferUtil.wrap(0.0F, 0.0F, 0.0F, 1.0F));
/* 551 */     GL11.glMaterial(1032, 4608, BufferUtil.wrap(1.0F, 1.0F, 1.0F, 1.0F));
/* 552 */     GL11.glMaterial(1032, 4609, BufferUtil.wrap(1.0F, 1.0F, 1.0F, 1.0F));
/* 553 */     GL11.glMaterial(1032, 5632, BufferUtil.wrap(0.0F, 0.0F, 0.0F, 0.0F));
/* 554 */     GL11.glMaterial(1032, 4610, BufferUtil.wrap(0.0F, 0.0F, 0.0F, 0.0F));
/* 555 */     GL11.glMaterialf(1032, 5633, 0.0F);
/*     */     
/* 557 */     GL11.glLight(light_id, 4609, BufferUtil.wrap(1.0F, 1.0F, 1.0F, 1.0F));
/* 558 */     GL11.glLight(light_id, 4608, BufferUtil.wrap(0.25F, 0.25F, 0.25F, 1.0F));
/*     */     
/* 560 */     GL11.glLight(light_id, 4611, BufferUtil.wrap(0.5F, -0.8F, 0.15F, 0.0F));
/*     */     
/* 562 */     GL11.glLightf(light_id, 4615, 1.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   void printBuffer(FloatBuffer buffer, int size) {
/* 567 */     buffer.rewind();
/* 568 */     buffer.limit(size);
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
/* 590 */     while (buffer.remaining() > 0) {
/*     */       
/* 592 */       int sides, i, type = (int)buffer.get();
/* 593 */       switch (type) {
/*     */ 
/*     */         
/*     */         case 1793:
/* 597 */           readVertex(buffer);
/*     */ 
/*     */ 
/*     */         
/*     */         case 1794:
/* 602 */           readVertex(buffer);
/* 603 */           readVertex(buffer);
/*     */ 
/*     */ 
/*     */         
/*     */         case 1799:
/* 608 */           readVertex(buffer);
/* 609 */           readVertex(buffer);
/*     */ 
/*     */ 
/*     */         
/*     */         case 1795:
/* 614 */           sides = (int)buffer.get();
/* 615 */           for (i = 0; i < sides; i++)
/*     */           {
/* 617 */             readVertex(buffer);
/*     */           }
/*     */ 
/*     */ 
/*     */         
/*     */         case 6656:
/* 623 */           readVertex(buffer);
/*     */ 
/*     */ 
/*     */         
/*     */         case 1797:
/* 628 */           readVertex(buffer);
/*     */ 
/*     */ 
/*     */         
/*     */         case 1798:
/* 633 */           readVertex(buffer);
/*     */ 
/*     */ 
/*     */         
/*     */         case 1792:
/* 638 */           buffer.get();
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void readVertex(FloatBuffer buffer) {
/* 650 */     float x = buffer.get();
/* 651 */     float y = buffer.get();
/* 652 */     if (this.x0 > x)
/* 653 */       this.x0 = x; 
/* 654 */     if (this.y0 > y)
/* 655 */       this.y0 = y; 
/* 656 */     if (this.x1 < x)
/* 657 */       this.x1 = x; 
/* 658 */     if (this.y1 < y)
/* 659 */       this.y1 = y; 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\terrain\TreeTextureBuilder.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */