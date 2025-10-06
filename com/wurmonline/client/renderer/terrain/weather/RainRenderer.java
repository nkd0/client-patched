/*     */ package com.wurmonline.client.renderer.terrain.weather;
/*     */ 
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.client.renderer.Color;
/*     */ import com.wurmonline.client.renderer.Matrix;
/*     */ import com.wurmonline.client.renderer.backend.Primitive;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.backend.VertexBuffer;
/*     */ import com.wurmonline.client.resources.textures.BuiltinTexture;
/*     */ import java.nio.FloatBuffer;
/*     */ import java.util.Random;
/*     */ 
/*     */ 
/*     */ final class RainRenderer
/*     */   implements PrecipitationRenderer
/*     */ {
/*  17 */   private VertexBuffer[] rainLists = new VertexBuffer[16];
/*     */   private boolean hasLists = false;
/*  19 */   private int currentRain = 0;
/*  20 */   private int nextRain = 0;
/*  21 */   private float lastTime = 0.0F;
/*  22 */   private float rainAmount = 0.0F;
/*     */   
/*  24 */   private float red = 0.5F;
/*  25 */   private float green = 0.5F;
/*  26 */   private float blue = 0.5F;
/*     */   
/*  28 */   final Matrix[] modelMatrix = new Matrix[2];
/*  29 */   final Matrix tformMatrix = new Matrix();
/*  30 */   final Matrix trnMatrix = new Matrix();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void init() {
/*  38 */     this.hasLists = true; int i;
/*  39 */     for (i = 0; i < this.rainLists.length; i++) {
/*     */       
/*  41 */       Random random = new Random((800 + i));
/*  42 */       float d = i / (this.rainLists.length - 1);
/*  43 */       int numLines = (int)(d * 32000.0F * 0.5F);
/*  44 */       this.rainLists[i] = VertexBuffer.create(VertexBuffer.Usage.EFFECT, numLines * 2, true, false, false, true, false, 0, 0, false, true);
/*  45 */       FloatBuffer vertex = this.rainLists[i].lock();
/*  46 */       for (int j = 0; j < numLines; j++) {
/*     */         
/*  48 */         float x = (random.nextFloat() - 0.5F) * 80.0F;
/*  49 */         float h = random.nextFloat() * 400.0F - 128.0F;
/*  50 */         float y = (random.nextFloat() - 0.5F) * 80.0F;
/*     */         
/*  52 */         vertex.put(x); vertex.put(h - 1.0F); vertex.put(y);
/*  53 */         vertex.put(this.red); vertex.put(this.green); vertex.put(this.blue); vertex.put(1.0F);
/*     */         
/*  55 */         vertex.put(x); vertex.put(h + 1.0F); vertex.put(y);
/*  56 */         vertex.put(0.0F); vertex.put(0.0F); vertex.put(0.0F); vertex.put(1.0F);
/*     */       } 
/*  58 */       this.rainLists[i].unlock();
/*     */     } 
/*     */     
/*  61 */     for (i = 0; i < this.modelMatrix.length; i++)
/*     */     {
/*  63 */       this.modelMatrix[i] = new Matrix();
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void render(Queue queue, World world) {
/*  70 */     if (this.rainAmount == 0.0F && this.currentRain == 0) {
/*     */ 
/*     */       
/*  73 */       deleteLists();
/*     */       
/*     */       return;
/*     */     } 
/*  77 */     if (!this.hasLists) {
/*  78 */       init();
/*     */     }
/*  80 */     float time = world.getSecondsPlayed();
/*     */     
/*  82 */     time *= 0.25F;
/*  83 */     if (time - this.lastTime > 1.0F) {
/*     */       
/*  85 */       this.lastTime++;
/*  86 */       if (time - this.lastTime > 1.0F)
/*     */       {
/*  88 */         this.lastTime = time;
/*     */       }
/*     */       
/*  91 */       this.currentRain = this.nextRain;
/*  92 */       this.nextRain = (int)(this.rainAmount * (this.rainLists.length - 1) + 0.5F);
/*  93 */       if (this.nextRain < 0)
/*  94 */         this.nextRain = 0; 
/*  95 */       if (this.nextRain > this.rainLists.length - 1) {
/*  96 */         this.nextRain = this.rainLists.length - 1;
/*     */       }
/*     */     } 
/*  99 */     float tt = time - this.lastTime;
/*     */     
/* 101 */     float xo = world.getPlayerPosX();
/* 102 */     float yo = world.getPlayerPosY();
/* 103 */     float ho = world.getPlayerPosH();
/*     */     
/* 105 */     queue.setFog(0.0F, 64.0F, 0, 0.1F, Color.BLACK);
/*     */     
/* 107 */     for (int zz = 0; zz <= 1; zz++) {
/*     */       
/* 109 */       float x = 0.0F;
/* 110 */       float y = 0.0F;
/* 111 */       float h = (zz - tt) * 128.0F;
/* 112 */       float windPow = (Weather.getInstance()).windForce;
/* 113 */       float windDir = (Weather.getInstance()).windDir;
/*     */       
/* 115 */       this.tformMatrix.identity();
/* 116 */       this.tformMatrix.fromTranslationRotationAndNonUniformScale(xo - world.getRenderOriginX(), ho, yo - world.getRenderOriginY(), 0.0F, 
/* 117 */           (float)Math.toRadians((-windDir + 90.0F)), 0.0F, 1.0F, 1.0F, 1.0F);
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 122 */       this.trnMatrix.identity();
/* 123 */       this.trnMatrix.fromRotation((float)Math.toRadians((-windPow * 35.0F)), 0.0F, 0.0F);
/* 124 */       Matrix.mult(this.tformMatrix, this.trnMatrix, this.modelMatrix[zz]);
/* 125 */       this.trnMatrix.identity();
/* 126 */       this.trnMatrix.fromRotation(0.0F, (float)Math.toRadians((windDir - 90.0F)), 0.0F);
/* 127 */       Matrix.mult(this.modelMatrix[zz], this.trnMatrix, this.tformMatrix);
/* 128 */       this.trnMatrix.identity();
/* 129 */       this.trnMatrix.setTranslation(0.0F, h, 0.0F);
/* 130 */       Matrix.mult(this.tformMatrix, this.trnMatrix, this.modelMatrix[zz]);
/*     */       
/* 132 */       Primitive prim = queue.reservePrimitive();
/*     */       
/* 134 */       prim.type = Primitive.Type.LINES;
/* 135 */       prim.index = null;
/* 136 */       prim.offset = 0;
/* 137 */       prim.texture[0] = null;
/* 138 */       prim.texture[1] = null;
/* 139 */       prim.texenv[0] = Primitive.TexEnv.MODULATE;
/* 140 */       prim.texturematrix = null;
/* 141 */       prim.program = null;
/* 142 */       prim.lightManager = null;
/* 143 */       prim.setDefaultState();
/* 144 */       prim.depthtest = Primitive.TestFunc.LESSEQUAL;
/* 145 */       prim.depthwrite = false;
/* 146 */       prim.blendmode = Primitive.BlendMode.ADD;
/* 147 */       prim.nolight = true;
/* 148 */       SkyOcclusion occlusion = SkyOcclusion.getInstance();
/* 149 */       if (occlusion != null) {
/*     */         
/* 151 */         if (queue.isModern()) {
/*     */           
/* 153 */           prim.setColor(0.1F, 0.1F, 0.1F, 0.1F);
/* 154 */           prim.texture[0] = BuiltinTexture.getWhite();
/*     */         } 
/* 156 */         prim.texture[1] = occlusion.getDepthTexture();
/* 157 */         prim.materialInstance = occlusion.getMaterial();
/* 158 */         prim.program = occlusion.getProgram();
/* 159 */         prim.bindings = occlusion.getBindings();
/*     */       } 
/*     */       
/* 162 */       if (zz == 0) {
/* 163 */         prim.vertex = this.rainLists[this.currentRain];
/*     */       } else {
/* 165 */         prim.vertex = this.rainLists[this.nextRain];
/*     */       } 
/* 167 */       prim.num = prim.vertex.getNumVertex() / 2;
/* 168 */       queue.queue(prim, this.modelMatrix[zz]);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPrecipAmount(float precipAmount) {
/* 175 */     this.rainAmount = precipAmount;
/*     */   }
/*     */ 
/*     */   
/*     */   private void deleteLists() {
/* 180 */     if (this.hasLists) {
/*     */       
/* 182 */       for (int i = 0; i < this.rainLists.length; i++) {
/*     */         
/* 184 */         this.rainLists[i].delete();
/* 185 */         this.rainLists[i] = null;
/*     */       } 
/* 187 */       this.hasLists = false;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void cleanup() {
/* 194 */     deleteLists();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setColorAndUpdate(float red, float green, float blue) {
/* 200 */     this.red = red;
/* 201 */     this.green = green;
/* 202 */     this.blue = blue;
/*     */ 
/*     */     
/* 205 */     deleteLists();
/*     */ 
/*     */     
/* 208 */     init();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\terrain\weather\RainRenderer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */