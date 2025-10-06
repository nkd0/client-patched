/*     */ package com.wurmonline.client.renderer.terrain.weather;
/*     */ 
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.Color;
/*     */ import com.wurmonline.client.renderer.Matrix;
/*     */ import com.wurmonline.client.renderer.backend.Primitive;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.backend.VertexBuffer;
/*     */ import com.wurmonline.client.resources.textures.ResourceTexture;
/*     */ import com.wurmonline.client.resources.textures.ResourceTextureLoader;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ import java.nio.FloatBuffer;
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
/*     */ final class SnowRenderer
/*     */   implements PrecipitationRenderer
/*     */ {
/*     */   private int flakesPerBox;
/*     */   private static final int PBOX_HEIGHT = 4;
/*  29 */   VertexBuffer vbo = null;
/*     */   
/*     */   int vBufSize;
/*     */   
/*     */   private ResourceTexture texture;
/*     */   
/*     */   private float lastTime;
/*     */   
/*     */   private boolean initialized = false;
/*  38 */   private final Random random = new Random(System.currentTimeMillis());
/*     */ 
/*     */   
/*     */   private float rainAmount;
/*     */ 
/*     */   
/*     */   int texAmount;
/*     */ 
/*     */   
/*     */   private int playerTileX;
/*     */ 
/*     */   
/*     */   private int playerTileY;
/*     */ 
/*     */   
/*     */   float flakeBrightness;
/*     */ 
/*     */   
/*     */   private class SnowColumn
/*     */   {
/*     */     private static final float SNOW_SPEED = 0.5F;
/*     */     
/*     */     private static final int NUM_BOXES = 2;
/*     */     
/*  62 */     private float[] progress = new float[2];
/*     */     
/*     */     private float xPos;
/*     */     
/*     */     private float yPos;
/*     */     
/*     */     private float hGround;
/*     */     
/*  70 */     private float clipHeight = 0.0F;
/*     */     private World world;
/*  72 */     private final Matrix[] modelMatrix = new Matrix[2];
/*     */ 
/*     */     
/*     */     public SnowColumn(World world) {
/*  76 */       this.world = world;
/*     */       int i;
/*  78 */       for (i = 0; i < 2; i++)
/*     */       {
/*  80 */         this.progress[i] = i / 2.0F;
/*     */       }
/*     */       
/*  83 */       for (i = 0; i < 2; i++) {
/*  84 */         this.modelMatrix[i] = new Matrix();
/*     */       }
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public void moveTo(int newX, int newY) {
/*  94 */       this.xPos = newX;
/*  95 */       this.yPos = newY;
/*  96 */       this.hGround = this.world.getNearTerrainBuffer().getInterpolatedHeight(this.xPos, this.yPos);
/*     */       
/*  98 */       if (this.world.getCellRenderer().isHouseAt(newX / 4, newY / 4)) {
/*     */ 
/*     */         
/* 101 */         this.clipHeight = this.hGround + 4.0F;
/*     */       }
/*     */       else {
/*     */         
/* 105 */         this.clipHeight = 0.0F;
/*     */       } 
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public void render(Queue queue, World world, float deltaT) {
/* 112 */       float deltaProgress = deltaT * 0.5F / 8.0F;
/*     */       
/* 114 */       for (int i = 0; i < 2; i++) {
/*     */         
/* 116 */         this.progress[i] = this.progress[i] + deltaProgress;
/* 117 */         if (this.progress[i] > 1.0F)
/*     */         {
/* 119 */           this.progress[i] = this.progress[i] % 1.0F;
/*     */         }
/*     */         
/* 122 */         float dh = -4.0F * (0.5F + 2.0F * (this.progress[i] - 1.0F));
/* 123 */         float alpha = Math.min(this.progress[i] * 8.0F, 1.0F);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 133 */         Primitive prim = queue.reservePrimitive();
/*     */         
/* 135 */         prim.type = Primitive.Type.QUADS;
/* 136 */         prim.vertex = SnowRenderer.this.vbo;
/* 137 */         prim.index = null;
/* 138 */         prim.offset = 0;
/* 139 */         prim.texture[0] = (Texture)SnowRenderer.this.texture;
/* 140 */         prim.texture[1] = null;
/* 141 */         prim.texenv[0] = Primitive.TexEnv.MODULATE;
/* 142 */         prim.texturematrix = null;
/* 143 */         prim.program = null;
/* 144 */         prim.lightManager = null;
/* 145 */         prim.setDefaultState();
/* 146 */         prim.setColor(SnowRenderer.this.flakeBrightness, SnowRenderer.this.flakeBrightness, SnowRenderer.this.flakeBrightness, alpha);
/* 147 */         prim.depthtest = Primitive.TestFunc.LESSEQUAL;
/* 148 */         prim.depthwrite = false;
/* 149 */         prim.blendmode = Primitive.BlendMode.ALPHAADD;
/* 150 */         prim.nolight = true;
/* 151 */         prim.twosided = true;
/* 152 */         prim.num = SnowRenderer.this.texAmount / 4;
/*     */         
/* 154 */         SkyOcclusion occlusion = SkyOcclusion.getInstance();
/* 155 */         if (occlusion != null) {
/*     */           
/* 157 */           prim.texture[1] = occlusion.getDepthTexture();
/* 158 */           prim.program = occlusion.getProgram();
/* 159 */           prim.bindings = occlusion.getBindings();
/*     */         } 
/* 161 */         this.modelMatrix[i].identity();
/* 162 */         this.modelMatrix[i].setTranslation(this.xPos - world.getRenderOriginX(), world.getPlayerPosH() + dh, this.yPos - world.getRenderOriginY());
/*     */         
/* 164 */         queue.queue(prim, this.modelMatrix[i]);
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */   
/* 170 */   private SnowColumn[] snowColumns = new SnowColumn[9];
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
/*     */   private void init(World world) {
/* 183 */     switch (Options.skyDetail.value()) {
/*     */       
/*     */       case 0:
/* 186 */         this.flakesPerBox = 550;
/*     */         break;
/*     */       case 1:
/* 189 */         this.flakesPerBox = 1000;
/*     */         break;
/*     */       case 2:
/* 192 */         this.flakesPerBox = 2500;
/*     */         break;
/*     */       default:
/* 195 */         this.flakesPerBox = 550;
/*     */         break;
/*     */     } 
/*     */     
/* 199 */     this.texture = ResourceTextureLoader.getTexture("img.sprite.snow");
/*     */ 
/*     */     
/* 202 */     this.vBufSize = this.flakesPerBox * 4;
/*     */     
/* 204 */     this.vbo = VertexBuffer.create(VertexBuffer.Usage.EFFECT, this.vBufSize, true, false, false, false, false, 2, 0, false, true);
/* 205 */     FloatBuffer vertex = this.vbo.lock();
/*     */ 
/*     */     
/* 208 */     float[][][] tCoords = { { { 0.0F, 0.0F }, { 0.5F, 0.0F }, { 0.5F, 0.5F }, { 0.0F, 0.5F } }, { { 0.5F, 0.0F }, { 1.0F, 0.0F }, { 1.0F, 0.5F }, { 0.5F, 0.5F } }, { { 0.0F, 0.5F }, { 0.5F, 0.5F }, { 0.5F, 1.0F }, { 0.0F, 1.0F } }, { { 0.5F, 0.5F }, { 1.0F, 0.5F }, { 1.0F, 1.0F }, { 0.5F, 1.0F } } };
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 213 */     float dVert = 0.005F;
/* 214 */     float dHoriz = 0.01F;
/*     */     
/*     */     int i;
/* 217 */     for (i = 0; i < this.flakesPerBox; i++) {
/*     */       
/* 219 */       float x = (this.random.nextFloat() - 0.5F) * 4.0F;
/* 220 */       float y = (this.random.nextFloat() - 0.5F) * 4.0F;
/* 221 */       float h = (this.random.nextFloat() - 0.5F) * 4.0F;
/*     */       
/* 223 */       if (i % 2 == 0) {
/*     */         
/* 225 */         float[][] quad = { { x, h, y - 0.01F }, { x + 0.01F, h + 0.005F, y }, { x, h, y + 0.01F }, { x - 0.01F, h + 0.005F, y } };
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 230 */         for (int j = 0; j < 4; j++)
/*     */         {
/* 232 */           vertex.put(quad[j]);
/*     */           
/* 234 */           vertex.put(tCoords[i % tCoords.length][j]);
/*     */         }
/*     */       
/*     */       } else {
/*     */         
/* 239 */         float[][] quad = { { x - 0.01F, h, y }, { x, h + 0.005F, y - 0.01F }, { x + 0.01F, h, y }, { x, h + 0.005F, y + 0.01F } };
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 244 */         for (int j = 0; j < 4; j++) {
/*     */           
/* 246 */           vertex.put(quad[j]);
/*     */           
/* 248 */           vertex.put(tCoords[i % tCoords.length][j]);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 253 */     this.vbo.unlock();
/*     */     
/* 255 */     this.playerTileX = world.getPlayerCurrentTileX();
/* 256 */     this.playerTileY = world.getPlayerCurrentTileY();
/*     */     
/* 258 */     for (i = 0; i < this.snowColumns.length; i++)
/*     */     {
/* 260 */       this.snowColumns[i] = new SnowColumn(world);
/*     */     }
/* 262 */     relocateCenter();
/*     */     
/* 264 */     setFlakeBrightness(world);
/*     */     
/* 266 */     this.initialized = true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void render(Queue queue, World world) {
/* 272 */     if (this.rainAmount == 0.0F) {
/*     */       
/* 274 */       cleanup();
/*     */       
/*     */       return;
/*     */     } 
/* 278 */     float currentTime = world.getSecondsPlayed();
/*     */     
/* 280 */     if (!this.initialized) {
/*     */       
/* 282 */       init(world);
/* 283 */       this.lastTime = currentTime;
/*     */       
/*     */       return;
/*     */     } 
/* 287 */     setFlakeBrightness(world);
/*     */     
/* 289 */     float deltaT = currentTime - this.lastTime;
/* 290 */     this.lastTime = currentTime;
/*     */     
/* 292 */     int newTileX = world.getPlayerCurrentTileX();
/* 293 */     int newTileY = world.getPlayerCurrentTileY();
/*     */     
/* 295 */     if (world.getPlayerLayer() < 0 && !world.getCaveBuffer().isOnExitBorder(newTileX, newTileY)) {
/*     */       return;
/*     */     }
/* 298 */     if (newTileX != this.playerTileX || newTileY != this.playerTileY) {
/*     */       
/* 300 */       this.playerTileX = newTileX;
/* 301 */       this.playerTileY = newTileY;
/* 302 */       relocateCenter();
/* 303 */       setFlakeBrightness(world);
/*     */     } 
/*     */     
/* 306 */     queue.setFog(0.0F, 8.0F, 0, 0.1F, Color.BLACK);
/*     */     
/* 308 */     for (SnowColumn sc : this.snowColumns)
/*     */     {
/*     */       
/* 311 */       sc.render(queue, world, deltaT);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPrecipAmount(float precipAmount) {
/* 318 */     this.rainAmount = precipAmount;
/*     */ 
/*     */     
/* 321 */     if (this.rainAmount > 1.0F) {
/* 322 */       this.rainAmount = 1.0F;
/* 323 */     } else if (this.rainAmount < 0.0F) {
/* 324 */       this.rainAmount = 0.0F;
/*     */     } 
/*     */     
/* 327 */     this.texAmount = (int)(this.vBufSize * this.rainAmount);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void relocateCenter() {
/* 335 */     int t = 4;
/* 336 */     int xpos = this.playerTileX * 4 + 2;
/* 337 */     int ypos = this.playerTileY * 4 + 2;
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 342 */     this.snowColumns[0].moveTo(xpos - 4, ypos - 4);
/* 343 */     this.snowColumns[1].moveTo(xpos, ypos - 4);
/* 344 */     this.snowColumns[2].moveTo(xpos + 4, ypos - 4);
/*     */     
/* 346 */     this.snowColumns[3].moveTo(xpos - 4, ypos);
/* 347 */     this.snowColumns[4].moveTo(xpos, ypos);
/* 348 */     this.snowColumns[5].moveTo(xpos + 4, ypos);
/*     */     
/* 350 */     this.snowColumns[6].moveTo(xpos - 4, ypos + 4);
/* 351 */     this.snowColumns[7].moveTo(xpos, ypos + 4);
/* 352 */     this.snowColumns[8].moveTo(xpos + 4, ypos + 4);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void setFlakeBrightness(World world) {
/* 360 */     this.flakeBrightness = Math.max(0.4F, 0.8F * world.getSky().getDayFactor());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void cleanup() {
/* 369 */     if (this.initialized) {
/*     */       
/* 371 */       this.initialized = false;
/*     */       
/* 373 */       if (this.vbo != null) {
/*     */         
/* 375 */         this.vbo.delete();
/* 376 */         this.vbo = null;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\terrain\weather\SnowRenderer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */