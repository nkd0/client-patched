/*     */ package com.wurmonline.client.renderer.cell;
/*     */ 
/*     */ import com.wurmonline.client.renderer.Color;
/*     */ import com.wurmonline.client.renderer.Frustum;
/*     */ import com.wurmonline.client.renderer.Matrix;
/*     */ import com.wurmonline.client.renderer.SubPickableUnit;
/*     */ import com.wurmonline.client.renderer.backend.Primitive;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.backend.RenderState;
/*     */ import com.wurmonline.client.renderer.backend.VertexBuffer;
/*     */ import com.wurmonline.client.renderer.model.AnimationData;
/*     */ import com.wurmonline.client.renderer.model.ModelResourceWrapper;
/*     */ import com.wurmonline.client.renderer.structures.BridgeData;
/*     */ import com.wurmonline.client.renderer.structures.BridgePartData;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ import java.nio.FloatBuffer;
/*     */ import java.util.Arrays;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class TilesOverlay
/*     */   extends CellRenderable
/*     */ {
/*  29 */   private float thickness = 0.2F;
/*  30 */   private float depth = 0.2F;
/*  31 */   private float off = 0.1F;
/*  32 */   private float groundDist = 0.25F;
/*  33 */   private Matrix modelMatrix = new Matrix();
/*     */   
/*  35 */   private Color color = new Color(0.0F, 0.9F, 0.0F, 0.5F);
/*     */   
/*  37 */   private int[] xTile = new int[0];
/*  38 */   private int[] yTile = new int[0];
/*  39 */   private byte[] layerTile = new byte[0];
/*  40 */   private long[] bridgeTile = new long[0];
/*  41 */   private byte[] floorTile = new byte[0];
/*  42 */   private int tileCount = 0;
/*     */ 
/*     */   
/*     */   private int totalVertices;
/*     */   
/*     */   private boolean dirty = false;
/*     */   
/*     */   private VertexBuffer vbo;
/*     */ 
/*     */   
/*     */   TilesOverlay(float x, float y, float z) {
/*  53 */     this.tileCount = 0;
/*     */     
/*  55 */     this.dirty = true;
/*  56 */     setPos(x, y, z);
/*  57 */     setTransparency(true);
/*  58 */     this.vbo = VertexBuffer.create(VertexBuffer.Usage.EFFECT, 0, true, false, false, false, false, 0, 0, true, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public static TilesOverlay createCircle(int centerX, int centerY, float radius) {
/*  63 */     TilesOverlay tiles = new TilesOverlay((centerX * 4), 0.0F, (centerY * 4));
/*  64 */     for (int x = (int)-radius; x <= radius; x++) {
/*     */       
/*  66 */       for (int y = (int)-radius; y <= radius; y++) {
/*     */         
/*  68 */         if ((x * x + y * y) < radius * radius)
/*     */         {
/*  70 */           tiles.addTile(centerX + x, centerY + y, (byte)0, -10L, (byte)0);
/*     */         }
/*     */       } 
/*     */     } 
/*  74 */     return tiles;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static TilesOverlay createFromTiles(int tileCount, int[] xTile, int[] yTile, byte[] layerTile, long[] bridgeTile, byte[] floorTile) {
/*  80 */     TilesOverlay tiles = new TilesOverlay(xTile[0], 0.0F, yTile[0]);
/*  81 */     tiles.tileCount = tileCount;
/*  82 */     tiles.xTile = xTile;
/*  83 */     tiles.yTile = yTile;
/*  84 */     tiles.layerTile = layerTile;
/*  85 */     tiles.bridgeTile = bridgeTile;
/*  86 */     tiles.floorTile = floorTile;
/*  87 */     tiles.dirty = true;
/*  88 */     return tiles;
/*     */   }
/*     */ 
/*     */   
/*     */   private boolean coversTile(int x, int y) {
/*  93 */     for (int i = 0; i < this.tileCount; i++) {
/*     */       
/*  95 */       if (x == this.xTile[i] && y == this.yTile[i])
/*  96 */         return true; 
/*     */     } 
/*  98 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void addTile(int x, int y, byte layer, long bridge, byte floor) {
/* 104 */     this.xTile = Arrays.copyOf(this.xTile, this.xTile.length + 1);
/* 105 */     this.yTile = Arrays.copyOf(this.yTile, this.yTile.length + 1);
/* 106 */     this.bridgeTile = Arrays.copyOf(this.bridgeTile, this.bridgeTile.length + 1);
/* 107 */     this.layerTile = Arrays.copyOf(this.layerTile, this.layerTile.length + 1);
/* 108 */     this.floorTile = Arrays.copyOf(this.floorTile, this.floorTile.length + 1);
/* 109 */     this.xTile[this.xTile.length - 1] = x;
/* 110 */     this.yTile[this.yTile.length - 1] = y;
/* 111 */     this.bridgeTile[this.bridgeTile.length - 1] = bridge;
/* 112 */     this.layerTile[this.layerTile.length - 1] = layer;
/* 113 */     this.floorTile[this.floorTile.length - 1] = floor;
/* 114 */     this.tileCount++;
/* 115 */     setLayer(layer);
/* 116 */     this.dirty = true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void render(Queue queue) {
/* 122 */     if (!this.vbo.canRender() || this.tileCount == 0) {
/*     */       return;
/*     */     }
/*     */     
/* 126 */     Primitive p = queue.reservePrimitive();
/* 127 */     p.copyStateFrom(RenderState.RENDERSTATE_ALPHABLEND);
/* 128 */     p.vertex = this.vbo;
/* 129 */     p.type = Primitive.Type.QUADS;
/* 130 */     p.num = this.totalVertices / 3 / 4;
/* 131 */     p.index = null;
/* 132 */     p.texture[0] = null;
/* 133 */     p.nolight = true;
/* 134 */     p.twosided = false;
/* 135 */     p.depthwrite = true;
/*     */     
/* 137 */     p.setColor(this.color);
/* 138 */     queue.queue(p, this.modelMatrix);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setColor(Color color) {
/* 143 */     this.color = color;
/*     */   }
/*     */ 
/*     */   
/*     */   public void delete() {
/* 148 */     if (this.vbo != null) {
/* 149 */       this.vbo.delete();
/*     */     }
/* 151 */     world.getCellRenderer().removeRenderable(this, false);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void prepareRender() {
/* 160 */     if (!this.dirty || this.tileCount == 0) {
/*     */       return;
/*     */     }
/* 163 */     this.modelMatrix.fromTranslationRotation(0.0F, this.groundDist, 0.0F, 0.0F, 0.0F, 0.0F);
/*     */     
/* 165 */     this.dirty = false;
/*     */     
/* 167 */     int approxVertices = this.tileCount * 500;
/* 168 */     this.vbo = VertexBuffer.create(VertexBuffer.Usage.EFFECT, approxVertices, true, false, false, false, false, 0, 0, true, true);
/* 169 */     FloatBuffer vertBuffer = this.vbo.lock();
/*     */     
/* 171 */     this.totalVertices = 0;
/* 172 */     for (int i = 0; i < this.tileCount; i++) {
/*     */       float h1, f1, f2, f3;
/* 174 */       int tileX = this.xTile[i];
/* 175 */       int tileY = this.yTile[i];
/*     */ 
/*     */       
/* 178 */       if (this.layerTile[i] == 0) {
/*     */         
/* 180 */         h1 = world.getNearTerrainBuffer().getHeight(tileX + 1, tileY + 1);
/* 181 */         f1 = world.getNearTerrainBuffer().getHeight(tileX + 1, tileY);
/* 182 */         f2 = world.getNearTerrainBuffer().getHeight(tileX, tileY + 1);
/* 183 */         f3 = world.getNearTerrainBuffer().getHeight(tileX, tileY);
/*     */       }
/*     */       else {
/*     */         
/* 187 */         h1 = world.getCaveBuffer().getHeight(tileX + 1, tileY + 1);
/* 188 */         f1 = world.getCaveBuffer().getHeight(tileX + 1, tileY);
/* 189 */         f2 = world.getCaveBuffer().getHeight(tileX, tileY + 1);
/* 190 */         f3 = world.getCaveBuffer().getHeight(tileX, tileY);
/*     */       } 
/*     */       
/* 193 */       if (this.floorTile[i] > 0) {
/*     */         
/* 195 */         float floorOffset = 0.2F + (30 * this.floorTile[i]) / 10.0F;
/* 196 */         h1 += floorOffset;
/* 197 */         f3 = f2 = f1 = h1;
/*     */       }
/* 199 */       else if (this.bridgeTile[i] > 0L) {
/*     */         
/* 201 */         BridgeData bd = (BridgeData)world.getServerConnection().getServerConnectionListener().getStructures().get(Long.valueOf(this.bridgeTile[i]));
/* 202 */         if (bd != null)
/*     */         {
/* 204 */           for (BridgePartData bpd : bd.getBridgeParts().values()) {
/*     */             
/* 206 */             if (bpd.getTileX() == tileX && bpd.getTileY() == tileY) {
/*     */               
/* 208 */               float slope = bpd.getSlope();
/* 209 */               if (bpd.getDir() == 0 || bpd.getDir() == 4) {
/*     */                 
/* 211 */                 h1 = bpd.getRealHeight() / 10.0F + slope - 0.1F;
/* 212 */                 float f4 = bpd.getRealHeight() / 10.0F - 0.1F;
/* 213 */                 float f5 = bpd.getRealHeight() / 10.0F + slope - 0.1F;
/* 214 */                 float f6 = bpd.getRealHeight() / 10.0F - 0.1F;
/*     */                 
/*     */                 break;
/*     */               } 
/* 218 */               h1 = bpd.getRealHeight() / 10.0F + slope - 0.1F;
/* 219 */               f1 = bpd.getRealHeight() / 10.0F + slope - 0.1F;
/* 220 */               f2 = bpd.getRealHeight() / 10.0F - 0.1F;
/* 221 */               f3 = bpd.getRealHeight() / 10.0F - 0.1F;
/*     */               
/*     */               break;
/*     */             } 
/*     */           } 
/*     */         }
/*     */       } 
/* 228 */       float ox = world.getRenderOriginX();
/* 229 */       float oy = world.getRenderOriginY();
/*     */       
/* 231 */       float xPos = (tileX * 4 + 4) - ox;
/* 232 */       float yPos = (tileY * 4 + 4) - oy;
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 237 */       float[] northVertices = { -this.off + xPos, f1 - this.depth, this.off - 4.0F + yPos, -4.0F + this.thickness + this.off + xPos, f3 - this.depth, this.off - 4.0F + yPos, -4.0F + this.thickness + this.off + xPos, f3, this.off - 4.0F + yPos, -this.off + xPos, f1, this.off - 4.0F + yPos, this.thickness - this.off + xPos, f1 - this.depth, this.off - 4.0F + yPos, -this.off + xPos, f1 - this.depth, this.off - 4.0F + yPos, -this.off + xPos, f1, this.off - 4.0F + yPos, this.thickness - this.off + xPos, f1, this.off - 4.0F + yPos, this.off - 4.0F + this.thickness + xPos, f3 - this.depth, this.off - 4.0F + yPos, this.off - 4.0F + xPos, f3 - this.depth, this.off - 4.0F + yPos, this.off - 4.0F + xPos, f3, this.off - 4.0F + yPos, this.off - 4.0F + this.thickness + xPos, f3, this.off - 4.0F + yPos };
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
/* 254 */       float[] southVertices = { -this.off + xPos, h1 - this.depth, -this.off + this.thickness + yPos, -this.off + xPos, h1, -this.off + this.thickness + yPos, -4.0F + this.thickness + this.off + xPos, f2, -this.off + this.thickness + yPos, -4.0F + this.thickness + this.off + xPos, f2 - this.depth, -this.off + this.thickness + yPos, this.thickness - this.off + xPos, h1 - this.depth, -this.off + this.thickness + yPos, this.thickness - this.off + xPos, h1, -this.off + this.thickness + yPos, -this.off + xPos, h1, -this.off + this.thickness + yPos, -this.off + xPos, h1 - this.depth, -this.off + this.thickness + yPos, this.off - 4.0F + xPos, f2 - this.depth, -this.off + this.thickness + yPos, this.thickness + this.off - 4.0F + xPos, f2 - this.depth, -this.off + this.thickness + yPos, this.thickness + this.off - 4.0F + xPos, f2, -this.off + this.thickness + yPos, this.off - 4.0F + xPos, f2, -this.off + this.thickness + yPos };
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
/* 270 */       float[] westVertices = { -4.0F + this.off + xPos, f2 - this.depth, -this.off + yPos, -4.0F + this.off + xPos, f2, -this.off + yPos, -4.0F + this.off + xPos, f3, -4.0F + this.thickness + this.off + yPos, -4.0F + this.off + xPos, f3 - this.depth, -4.0F + this.thickness + this.off + yPos, this.off - 4.0F + xPos, f2 - this.depth, -this.off + this.thickness + yPos, this.off - 4.0F + xPos, f2, -this.off + this.thickness + yPos, this.off - 4.0F + xPos, f2, -this.off + yPos, this.off - 4.0F + xPos, f2 - this.depth, -this.off + yPos, this.off - 4.0F + xPos, f3 - this.depth, this.off + this.thickness - 4.0F + yPos, this.off - 4.0F + xPos, f3, this.off + this.thickness - 4.0F + yPos, this.off - 4.0F + xPos, f3, this.off - 4.0F + yPos, this.off - 4.0F + xPos, f3 - this.depth, this.off - 4.0F + yPos };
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
/* 286 */       float[] eastVertices = { this.thickness - this.off + xPos, h1 - this.depth, -this.off + yPos, this.thickness - this.off + xPos, f1 - this.depth, -4.0F + this.thickness + this.off + yPos, this.thickness - this.off + xPos, f1, -4.0F + this.thickness + this.off + yPos, this.thickness - this.off + xPos, h1, -this.off + yPos, this.thickness - this.off + xPos, f1 - this.depth, this.off - 4.0F + this.thickness + yPos, this.thickness - this.off + xPos, f1 - this.depth, -4.0F + this.off + yPos, this.thickness - this.off + xPos, f1, -4.0F + this.off + yPos, this.thickness - this.off + xPos, f1, this.off - 4.0F + this.thickness + yPos, this.thickness - this.off + xPos, h1 - this.depth, -this.off + this.thickness + yPos, this.thickness - this.off + xPos, h1 - this.depth, -this.off + yPos, this.thickness - this.off + xPos, h1, -this.off + yPos, this.thickness - this.off + xPos, h1, -this.off + this.thickness + yPos };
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
/* 302 */       float[] mainVertices = { -this.off + xPos, h1, -this.off + yPos, this.thickness - this.off + xPos, h1, -this.off + yPos, this.thickness - this.off + xPos, f1, -4.0F + this.thickness + this.off + yPos, -this.off + xPos, f1, -4.0F + this.thickness + this.off + yPos, -this.off + xPos, h1, -this.off + yPos, -4.0F + this.thickness + this.off + xPos, f2, -this.off + yPos, -4.0F + this.thickness + this.off + xPos, f2, this.thickness - this.off + yPos, -this.off + xPos, h1, this.thickness - this.off + yPos, -this.off + xPos, f1, this.off - 4.0F + yPos, -4.0F + this.thickness + this.off + xPos, f3, this.off - 4.0F + yPos, -4.0F + this.thickness + this.off + xPos, f3, this.thickness + this.off - 4.0F + yPos, -this.off + xPos, f1, this.thickness + this.off - 4.0F + yPos, 0.0F + this.off - 4.0F + xPos, f2, -this.off + yPos, this.thickness + this.off - 4.0F + xPos, f2, -this.off + yPos, this.thickness + this.off - 4.0F + xPos, f3, -4.0F + this.thickness + this.off + yPos, 0.0F + this.off - 4.0F + xPos, f3, -4.0F + this.thickness + this.off + yPos, -this.off + xPos, h1 - this.depth, -this.off + yPos, -this.off + xPos, h1, -this.off + yPos, -this.off + xPos, f1, -4.0F + this.thickness + this.off + yPos, -this.off + xPos, f1 - this.depth, -4.0F + this.thickness + this.off + yPos, -4.0F + this.off + this.thickness + xPos, f2 - this.depth, -this.off + yPos, -4.0F + this.off + this.thickness + xPos, f3 - this.depth, -4.0F + this.thickness + this.off + yPos, -4.0F + this.off + this.thickness + xPos, f3, -4.0F + this.thickness + this.off + yPos, -4.0F + this.off + this.thickness + xPos, f2, -this.off + yPos, -this.off + xPos, h1 - this.depth, -this.off + yPos, -4.0F + this.thickness + this.off + xPos, f2 - this.depth, -this.off + yPos, -4.0F + this.thickness + this.off + xPos, f2, -this.off + yPos, -this.off + xPos, h1, -this.off + yPos, -this.off + xPos, f1 - this.depth, this.off + this.thickness - 4.0F + yPos, -this.off + xPos, f1, this.off + this.thickness - 4.0F + yPos, -4.0F + this.thickness + this.off + xPos, f3, this.off + this.thickness - 4.0F + yPos, -4.0F + this.thickness + this.off + xPos, f3 - this.depth, this.off + this.thickness - 4.0F + yPos, -this.off + xPos, h1, -this.off + yPos, -this.off + xPos, h1, this.thickness - this.off + yPos, this.thickness - this.off + xPos, h1, this.thickness - this.off + yPos, this.thickness - this.off + xPos, h1, -this.off + yPos, -this.off + xPos, f1, this.off - 4.0F + yPos, -this.off + xPos, f1, this.thickness + this.off - 4.0F + yPos, this.thickness - this.off + xPos, f1, this.thickness + this.off - 4.0F + yPos, this.thickness - this.off + xPos, f1, this.off - 4.0F + yPos, this.off - 4.0F + xPos, f3, this.off - 4.0F + yPos, this.off - 4.0F + xPos, f3, this.thickness + this.off - 4.0F + yPos, this.thickness + this.off - 4.0F + xPos, f3, this.thickness + this.off - 4.0F + yPos, this.thickness + this.off - 4.0F + xPos, f3, this.off - 4.0F + yPos, this.off - 4.0F + xPos, f2, -this.off + yPos, this.off - 4.0F + xPos, f2, this.thickness - this.off + yPos, this.thickness + this.off - 4.0F + xPos, f2, this.thickness - this.off + yPos, this.thickness + this.off - 4.0F + xPos, f2, -this.off + yPos };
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
/* 368 */       vertBuffer.put(mainVertices);
/* 369 */       this.totalVertices += mainVertices.length;
/*     */       
/* 371 */       boolean forceOutside = (this.floorTile[i] > 0 || this.bridgeTile[i] > 0L);
/* 372 */       if (!coversTile(this.xTile[i] + 1, this.yTile[i]) || forceOutside) {
/*     */         
/* 374 */         vertBuffer.put(eastVertices);
/* 375 */         this.totalVertices += eastVertices.length;
/*     */       } 
/* 377 */       if (!coversTile(this.xTile[i] - 1, this.yTile[i]) || forceOutside) {
/*     */         
/* 379 */         vertBuffer.put(westVertices);
/* 380 */         this.totalVertices += westVertices.length;
/*     */       } 
/* 382 */       if (!coversTile(this.xTile[i], this.yTile[i] - 1) || forceOutside) {
/*     */         
/* 384 */         vertBuffer.put(northVertices);
/* 385 */         this.totalVertices += northVertices.length;
/*     */       } 
/* 387 */       if (!coversTile(this.xTile[i], this.yTile[i] + 1) || forceOutside) {
/*     */         
/* 389 */         vertBuffer.put(southVertices);
/* 390 */         this.totalVertices += southVertices.length;
/*     */       } 
/*     */     } 
/* 393 */     vertBuffer.flip();
/* 394 */     this.vbo.unlock();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean wantsGameTicks() {
/* 400 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean targetMatches(int targetMask) {
/* 406 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public List<SubPickableUnit> getSubPickableUnitList() {
/* 412 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Texture getIconTexture() {
/* 418 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public short getIconId() {
/* 424 */     return 0;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void preparePick() {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getHoverName() {
/* 436 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean isVisible(Frustum frustum) {
/* 442 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public AnimationData getAnimation(String name) {
/* 448 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public ModelResourceWrapper getModelWrapper() {
/* 454 */     return null;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\cell\TilesOverlay.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */