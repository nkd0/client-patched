/*     */ package com.wurmonline.client.renderer;
/*     */ 
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.backend.Primitive;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.backend.RenderState;
/*     */ import com.wurmonline.client.renderer.backend.VertexBuffer;
/*     */ import com.wurmonline.client.resources.textures.ResourceTextureLoader;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ import java.nio.FloatBuffer;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class PostProcessRenderer
/*     */ {
/*     */   public static final int SORT_DEAD_EFFECT = 10;
/*     */   private final World world;
/*     */   private final Texture noiseTexture;
/*     */   private final Texture shapeTexture;
/*  25 */   private float lastTime = 0.0F;
/*  26 */   private final float[] accTimeX = new float[] { 0.0F, 0.0F, 0.0F };
/*  27 */   private final float[] accTimeY = new float[] { 0.0F, 0.0F, 0.0F };
/*     */   
/*  29 */   private final float[] xSpeed = new float[] { 0.06F, 0.07F, -0.05F };
/*  30 */   private final float[] ySpeed = new float[] { -0.04F, -0.05F, -0.025F };
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  35 */   private Primitive[] binocularsPrimitive = new Primitive[3];
/*  36 */   private float lastBinocularsRatio = 0.0F;
/*     */ 
/*     */   
/*     */   public PostProcessRenderer(World world) {
/*  40 */     this.world = world;
/*     */     
/*  42 */     this.noiseTexture = (Texture)ResourceTextureLoader.getTexture("img.texture.plasma.noise");
/*  43 */     this.shapeTexture = (Texture)ResourceTextureLoader.getTexture("img.texture.plasma.shape");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void renderDeadEffect(Queue queue, float strength) {
/*  53 */     float curTime = this.world.getSecondsPlayed();
/*  54 */     if (curTime - this.lastTime < 1.0F) {
/*     */       
/*  56 */       float dt = curTime - this.lastTime;
/*  57 */       for (int i = 0; i < 3; i++) {
/*     */ 
/*     */ 
/*     */         
/*  61 */         this.accTimeX[i] = this.accTimeX[i] + dt * this.xSpeed[i];
/*  62 */         if ((int)Math.ceil(this.accTimeX[i]) != 0) {
/*  63 */           this.accTimeX[i] = this.accTimeX[i] - (float)Math.ceil(this.accTimeX[i]);
/*     */         }
/*  65 */         this.accTimeY[i] = this.accTimeY[i] + dt * this.ySpeed[i];
/*  66 */         if ((int)Math.ceil(this.accTimeY[i]) != 0)
/*  67 */           this.accTimeY[i] = this.accTimeY[i] - (float)Math.ceil(this.accTimeY[i]); 
/*     */       } 
/*     */     } 
/*  70 */     this.lastTime = curTime;
/*     */     
/*  72 */     for (int j = 0; j < 3; j++) {
/*     */       
/*  74 */       float xSize = 4.0F;
/*  75 */       float ySize = 1.3F;
/*  76 */       float col = 1.0F;
/*     */       
/*  78 */       Primitive p = queue.reservePrimitive();
/*  79 */       p.copyStateFrom(RenderState.RENDERSTATE_ALPHABLEND);
/*  80 */       if (j == 0) {
/*     */         
/*  82 */         p.blendmode = Primitive.BlendMode.ALPHABLEND;
/*  83 */         p.texture[0] = this.noiseTexture;
/*  84 */         col = 0.0F;
/*     */       }
/*  86 */       else if (j == 1) {
/*     */         
/*  88 */         p.blendmode = Primitive.BlendMode.ALPHAADD;
/*  89 */         p.texture[0] = this.noiseTexture;
/*     */       }
/*  91 */       else if (j == 2) {
/*     */         
/*  93 */         xSize = 2.0F;
/*  94 */         ySize = 0.5F;
/*  95 */         p.blendmode = Primitive.BlendMode.SELFMODULATEADD;
/*  96 */         p.texture[0] = this.shapeTexture;
/*     */       } 
/*  98 */       p.texture[1] = null;
/*  99 */       p.twosided = true;
/* 100 */       p.depthtest = Primitive.TestFunc.ALWAYS;
/* 101 */       p.depthwrite = false;
/* 102 */       p.type = Primitive.Type.TRIANGLESTRIP;
/* 103 */       p.destroyBuffers = true;
/* 104 */       int SUBDIVISION = 256;
/* 105 */       p.num = 512;
/* 106 */       p.vertex = VertexBuffer.create(VertexBuffer.Usage.EFFECT, 514, true, false, false, true, false, 2, 0, true, false);
/* 107 */       FloatBuffer vertex = p.vertex.lock();
/* 108 */       for (int i = 0; i <= 256; i++) {
/*     */         
/* 110 */         float s = (float)Math.sin(i / 128.0D * Math.PI) * 0.85F;
/* 111 */         float c = (float)Math.cos(i / 128.0D * Math.PI) * 0.85F;
/*     */         
/* 113 */         float u = i / 256.0F * xSize - this.accTimeX[j];
/* 114 */         float v = this.accTimeY[j];
/*     */         
/* 116 */         vertex.put(s + 0.5F); vertex.put(c + 0.5F); vertex.put(0.0F);
/* 117 */         vertex.put(0.5F * col); vertex.put(0.2F * col); vertex.put(0.2F * col); vertex.put(1.0F);
/* 118 */         vertex.put(u); vertex.put(v);
/*     */         
/* 120 */         float midpointFactor = (1.0F - strength) * 0.4F;
/* 121 */         vertex.put(s * midpointFactor + 0.5F); vertex.put(c * midpointFactor + 0.5F); vertex.put(0.0F);
/* 122 */         vertex.put(0.0F); vertex.put(0.0F); vertex.put(0.0F); vertex.put(0.0F);
/* 123 */         vertex.put(u); vertex.put(ySize * strength - v);
/*     */       } 
/* 125 */       p.vertex.unlock();
/* 126 */       p.index = null;
/* 127 */       queue.queue(p, null);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void renderBinocularsEffect(Queue queue, int width, int height) {
/* 133 */     float h = width / height;
/*     */     
/* 135 */     prepareBinocularsEffect(h);
/*     */     
/* 137 */     queue.queue(this.binocularsPrimitive[0], null);
/* 138 */     queue.queue(this.binocularsPrimitive[1], null);
/* 139 */     queue.queue(this.binocularsPrimitive[2], null);
/*     */   }
/*     */ 
/*     */   
/*     */   public void renderBrightness(Queue queue) {
/* 144 */     Primitive p = queue.reservePrimitive();
/* 145 */     p.type = Primitive.Type.TRIANGLESTRIP;
/* 146 */     p.num = 2;
/* 147 */     p.vertex = Primitive.staticVertexSquare2D;
/* 148 */     p.texture[0] = null;
/* 149 */     p.index = null;
/*     */     
/* 151 */     float brightness = Options.screenBrightness.value();
/* 152 */     brightness = Math.max(-1.0F, Math.min(1.0F, brightness));
/*     */     
/* 154 */     if (Math.abs(brightness) < 0.01F) {
/*     */       return;
/*     */     }
/* 157 */     if (brightness > 0.0F) {
/*     */ 
/*     */       
/* 160 */       p.setColor(brightness / 20.0F, brightness / 20.0F, brightness / 20.0F, 0.0F);
/* 161 */       p.setBlendMode(Primitive.BlendMode.ADD);
/*     */     }
/* 163 */     else if (brightness < 0.0F) {
/*     */ 
/*     */       
/* 166 */       p.setColor(0.0F, 0.0F, 0.0F, -brightness * 0.8F);
/* 167 */       p.setBlendMode(Primitive.BlendMode.ALPHABLEND);
/*     */     } 
/*     */     
/* 170 */     queue.queue(p, null);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void prepareBinocularsEffect(float h) {
/* 179 */     if (this.lastBinocularsRatio == h) {
/*     */       return;
/*     */     }
/* 182 */     if (this.binocularsPrimitive[0] != null) {
/*     */       
/* 184 */       (this.binocularsPrimitive[1]).vertex.delete();
/* 185 */       (this.binocularsPrimitive[0]).vertex.delete();
/* 186 */       (this.binocularsPrimitive[2]).vertex.delete();
/*     */     } 
/* 188 */     this.lastBinocularsRatio = h;
/* 189 */     Primitive lens = new Primitive();
/* 190 */     VertexBuffer lensVbo = VertexBuffer.create(VertexBuffer.Usage.EFFECT, 4, true, false, false, false, false, 2, 0, true, false);
/* 191 */     FloatBuffer fb = lensVbo.lock();
/*     */     
/* 193 */     float xoff = 0.1F;
/* 194 */     float yoff = xoff * h;
/* 195 */     fb.put(0.0F); fb.put(0.0F); fb.put(0.0F);
/* 196 */     fb.put(xoff); fb.put(1.0F - yoff);
/* 197 */     fb.put(1.0F); fb.put(0.0F); fb.put(0.0F);
/* 198 */     fb.put(1.0F - xoff); fb.put(1.0F - yoff);
/* 199 */     fb.put(1.0F); fb.put(1.0F); fb.put(0.0F);
/* 200 */     fb.put(1.0F - xoff); fb.put(yoff);
/* 201 */     fb.put(0.0F); fb.put(1.0F); fb.put(0.0F);
/* 202 */     fb.put(xoff); fb.put(yoff);
/*     */     
/* 204 */     lensVbo.unlock();
/* 205 */     lens.type = Primitive.Type.QUADS;
/* 206 */     lens.texture[0] = (Texture)ResourceTextureLoader.getTexture("img.effect.scratch");
/* 207 */     lens.num = 1;
/* 208 */     lens.twosided = true;
/* 209 */     lens.vertex = lensVbo;
/* 210 */     lens.depthtest = Primitive.TestFunc.ALWAYS;
/* 211 */     lens.depthwrite = false;
/* 212 */     lens.setBlendMode(Primitive.BlendMode.ALPHABLEND);
/*     */     
/* 214 */     Primitive outer = new Primitive();
/* 215 */     outer.copyStateFrom(RenderState.RENDERSTATE_DEFAULT);
/* 216 */     VertexBuffer outerVbo = VertexBuffer.create(VertexBuffer.Usage.EFFECT, 198, true, false, false, true, false, 0, 0, true, false);
/* 217 */     fb = outerVbo.lock();
/* 218 */     for (int i = 0; i <= 32; i++) {
/*     */       
/* 220 */       float s = (float)Math.sin(i / 16.0D * Math.PI);
/* 221 */       float c = (float)Math.cos(i / 16.0D * Math.PI) * h;
/* 222 */       fb.put(s * 0.57F + 0.5F); fb.put(c * 0.57F + 0.5F); fb.put(0.0F);
/* 223 */       fb.put(0.0F); fb.put(0.0F); fb.put(0.0F); fb.put(1.0F);
/* 224 */       fb.put(s + 0.5F); fb.put(c + 0.5F); fb.put(0.0F);
/* 225 */       fb.put(0.0F); fb.put(0.0F); fb.put(0.0F); fb.put(1.0F);
/*     */     } 
/* 227 */     outerVbo.unlock();
/* 228 */     outer.type = Primitive.Type.TRIANGLESTRIP;
/* 229 */     outer.num = 64;
/* 230 */     outer.twosided = true;
/* 231 */     outer.vertex = outerVbo;
/* 232 */     outer.depthtest = Primitive.TestFunc.ALWAYS;
/* 233 */     outer.depthwrite = false;
/*     */     
/* 235 */     Primitive blur = new Primitive();
/* 236 */     blur.copyStateFrom(RenderState.RENDERSTATE_DEFAULT);
/* 237 */     VertexBuffer blurVbo = VertexBuffer.create(VertexBuffer.Usage.EFFECT, 198, true, false, false, true, false, 0, 0, true, false);
/* 238 */     fb = blurVbo.lock();
/* 239 */     for (int j = 0; j <= 32; j++) {
/*     */       
/* 241 */       float s = (float)Math.sin(j / 16.0D * Math.PI);
/* 242 */       float c = (float)Math.cos(j / 16.0D * Math.PI) * h;
/* 243 */       fb.put(s * 0.57F + 0.5F); fb.put(c * 0.57F + 0.5F); fb.put(0.0F);
/* 244 */       fb.put(0.0F); fb.put(0.0F); fb.put(0.0F); fb.put(1.0F);
/* 245 */       fb.put(s * 0.45F + 0.5F); fb.put(c * 0.45F + 0.5F); fb.put(0.0F);
/* 246 */       fb.put(0.0F); fb.put(0.0F); fb.put(0.0F); fb.put(0.0F);
/*     */     } 
/* 248 */     blurVbo.unlock();
/* 249 */     blur.type = Primitive.Type.TRIANGLESTRIP;
/* 250 */     blur.num = 64;
/* 251 */     blur.twosided = true;
/* 252 */     blur.vertex = blurVbo;
/* 253 */     blur.depthtest = Primitive.TestFunc.ALWAYS;
/* 254 */     blur.depthwrite = false;
/* 255 */     blur.setBlendMode(Primitive.BlendMode.ALPHABLEND);
/*     */     
/* 257 */     this.binocularsPrimitive[0] = lens;
/* 258 */     this.binocularsPrimitive[1] = blur;
/* 259 */     this.binocularsPrimitive[2] = outer;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\PostProcessRenderer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */