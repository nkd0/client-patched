/*     */ package com.wurmonline.client.renderer.effects;
/*     */ 
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.client.renderer.Color;
/*     */ import com.wurmonline.client.renderer.Material;
/*     */ import com.wurmonline.client.renderer.MaterialInstance;
/*     */ import com.wurmonline.client.renderer.backend.Primitive;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.backend.RenderState;
/*     */ import com.wurmonline.client.renderer.backend.VertexBuffer;
/*     */ import com.wurmonline.client.renderer.light.LightSource;
/*     */ import com.wurmonline.client.resources.textures.BuiltinTexture;
/*     */ import com.wurmonline.client.timing.IFloat;
/*     */ import com.wurmonline.client.util.GLHelper;
/*     */ import java.nio.FloatBuffer;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Random;
/*     */ import org.lwjgl.util.vector.Vector4f;
/*     */ 
/*     */ 
/*     */ public final class LightningBoltEffect
/*     */   extends Effect
/*     */   implements LightSource
/*     */ {
/*  27 */   private int life = 0;
/*  28 */   private final int lifeTime = 24;
/*  29 */   private final IFloat brightness = new IFloat(0.0F);
/*     */   
/*  31 */   private List<Segment> segments = new ArrayList<>();
/*     */   
/*     */   private final Random random;
/*  34 */   private Color lightColor = new Color(1.6F, 1.6F, 2.0F, 1.0F);
/*  35 */   private Vector4f lightPosition = new Vector4f(0.0F, 0.0F, 0.0F, 1.0F);
/*     */   
/*     */   private final VertexBuffer vbo;
/*     */   
/*     */   private int numVertex;
/*     */   
/*     */   private MaterialInstance material;
/*     */ 
/*     */   
/*     */   private final class Segment
/*     */   {
/*     */     private final float x1;
/*     */     
/*     */     private final float y1;
/*     */     private final float z1;
/*     */     private final float x2;
/*     */     private final float y2;
/*     */     private final float z2;
/*     */     private float power;
/*     */     
/*     */     private Segment(float x1, float y1, float z1, float x2, float y2, float z2, float power) {
/*  56 */       this.x1 = x1;
/*  57 */       this.y1 = y1;
/*  58 */       this.z1 = z1;
/*  59 */       this.x2 = x2;
/*  60 */       this.y2 = y2;
/*  61 */       this.z2 = z2;
/*  62 */       this.power = power;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     private void subdivide(List<Segment> result) {
/*  68 */       float xd = this.x2 - this.x1;
/*  69 */       float yd = this.y2 - this.y1;
/*  70 */       float zd = this.z2 - this.z1;
/*     */       
/*  72 */       float dist = (float)Math.sqrt((xd * xd + yd * yd + zd * zd));
/*     */       
/*  74 */       float xm1 = this.x1 * 2.0F / 3.0F + this.x2 * 1.0F / 3.0F + (LightningBoltEffect.this.random.nextFloat() + LightningBoltEffect.this.random.nextFloat() - 1.0F) * dist * 0.2F;
/*  75 */       float ym1 = this.y1 * 2.0F / 3.0F + this.y2 * 1.0F / 3.0F + (LightningBoltEffect.this.random.nextFloat() + LightningBoltEffect.this.random.nextFloat() - 1.0F) * dist * 0.2F;
/*  76 */       float zm1 = this.z1 * 2.0F / 3.0F + this.z2 * 1.0F / 3.0F + (LightningBoltEffect.this.random.nextFloat() + LightningBoltEffect.this.random.nextFloat() - 1.0F) * dist * 0.2F;
/*     */       
/*  78 */       boolean branch1 = (LightningBoltEffect.this.random.nextFloat() > this.power * 0.2F);
/*     */       
/*  80 */       float xm2 = this.x1 * 1.0F / 3.0F + this.x2 * 2.0F / 3.0F + (LightningBoltEffect.this.random.nextFloat() + LightningBoltEffect.this.random.nextFloat() - 1.0F) * dist * 0.2F;
/*  81 */       float ym2 = this.y1 * 1.0F / 3.0F + this.y2 * 2.0F / 3.0F + (LightningBoltEffect.this.random.nextFloat() + LightningBoltEffect.this.random.nextFloat() - 1.0F) * dist * 0.2F;
/*  82 */       float zm2 = this.z1 * 1.0F / 3.0F + this.z2 * 2.0F / 3.0F + (LightningBoltEffect.this.random.nextFloat() + LightningBoltEffect.this.random.nextFloat() - 1.0F) * dist * 0.2F;
/*     */       
/*  84 */       boolean branch2 = (LightningBoltEffect.this.random.nextFloat() > this.power * 0.2F);
/*     */       
/*  86 */       result.add(new Segment(this.x1, this.y1, this.z1, xm1, ym1, zm1, this.power));
/*  87 */       result.add(new Segment(xm1, ym1, zm1, xm2, ym2, zm2, this.power));
/*  88 */       if (branch1) {
/*     */         
/*  90 */         float xb1 = this.x1 * 1.0F / 3.0F + this.x2 * 2.0F / 3.0F + (LightningBoltEffect.this.random.nextFloat() + LightningBoltEffect.this.random.nextFloat() - 1.0F) * dist * 0.2F;
/*  91 */         float yb1 = this.y1 * 1.0F / 3.0F + this.y2 * 2.0F / 3.0F + (LightningBoltEffect.this.random.nextFloat() + LightningBoltEffect.this.random.nextFloat() - 1.0F) * dist * 0.2F;
/*  92 */         float zb1 = this.z1 * 1.0F / 3.0F + this.z2 * 2.0F / 3.0F + (LightningBoltEffect.this.random.nextFloat() + LightningBoltEffect.this.random.nextFloat() - 1.0F) * dist * 0.2F;
/*  93 */         result.add(new Segment(xm1, ym1, zm1, xb1, yb1, zb1, this.power * 0.33F));
/*  94 */         this.power *= 0.66F;
/*     */       } 
/*  96 */       result.add(new Segment(xm2, ym2, zm2, this.x2, this.y2, this.z2, this.power));
/*  97 */       if (branch2) {
/*     */         
/*  99 */         float xb2 = this.x2 + (LightningBoltEffect.this.random.nextFloat() + LightningBoltEffect.this.random.nextFloat() - 1.0F) * dist * 0.3F;
/* 100 */         float yb2 = this.y2 + (LightningBoltEffect.this.random.nextFloat() + LightningBoltEffect.this.random.nextFloat() - 1.0F) * dist * 0.3F;
/* 101 */         float zb2 = this.z2 + (LightningBoltEffect.this.random.nextFloat() + LightningBoltEffect.this.random.nextFloat() - 1.0F) * dist * 0.3F;
/* 102 */         result.add(new Segment(xm2, ym2, zm2, xb2, yb2, zb2, this.power * 0.33F));
/* 103 */         this.power *= 0.66F;
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public LightningBoltEffect(World world, float x, float y, float h) {
/* 110 */     this(world, new Random(), x, y, h);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private LightningBoltEffect(World world, Random random, float x, float y, float h) {
/* 116 */     super(world);
/*     */     
/* 118 */     this.lightPosition.x = x;
/* 119 */     this.lightPosition.y = y;
/* 120 */     this.lightPosition.z = h;
/*     */     
/* 122 */     this.random = random;
/* 123 */     this.segments.add(new Segment(x, y, 1000.0F, x, y, h, 1.0F));
/*     */     
/* 125 */     for (int i = 0; i < 3; i++) {
/*     */       
/* 127 */       List<Segment> newSegments = new ArrayList<>();
/* 128 */       for (Iterator<Segment> it = this.segments.iterator(); it.hasNext(); ) {
/*     */         
/* 130 */         Segment segment = it.next();
/* 131 */         segment.subdivide(newSegments);
/*     */       } 
/* 133 */       this.segments = newSegments;
/*     */     } 
/*     */     
/* 136 */     this.vbo = VertexBuffer.create(VertexBuffer.Usage.EFFECT, this.segments.size() * 4 * 6 * 6, true, false, false, true, false, 0, 0, true, false);
/* 137 */     this.numVertex = 0;
/*     */     
/* 139 */     if (GLHelper.useDeferredShading()) {
/* 140 */       this.material = Material.load("material.simple").instance();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void delete() {
/* 146 */     this.vbo.delete();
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
/*     */   void render(Queue queue, float alpha) {
/* 158 */     Primitive p = queue.reservePrimitive();
/* 159 */     p.copyStateFrom(RenderState.RENDERSTATE_ALPHABLEND);
/* 160 */     p.blendmode = Primitive.BlendMode.ADD;
/* 161 */     p.type = Primitive.Type.TRIANGLESTRIP;
/* 162 */     p.num = this.numVertex - 2;
/* 163 */     p.texture[0] = null;
/* 164 */     p.vertex = this.vbo;
/* 165 */     p.index = null;
/*     */     
/* 167 */     if (this.material != null) {
/*     */       
/* 169 */       p.texture[0] = BuiltinTexture.getWhite();
/* 170 */       p.materialInstance = this.material;
/* 171 */       p.program = this.material.getProgram();
/* 172 */       p.bindings = this.material.getProgramBindings();
/*     */     } 
/* 174 */     queue.queue(p, null);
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
/*     */   public boolean gameTick() {
/* 186 */     boolean alive = (24 - this.life >= 0);
/* 187 */     float remainingLife = (24 - this.life) / 24.0F;
/*     */     
/* 189 */     if (this.life % 4 == 0)
/*     */     {
/* 191 */       this.brightness.setValue(remainingLife);
/*     */     }
/* 193 */     if (this.life % 12 == 0)
/*     */     {
/* 195 */       this.brightness.setValue(this.random.nextFloat() * remainingLife);
/*     */     }
/* 197 */     this.life++;
/*     */     
/* 199 */     if (alive) {
/*     */       
/* 201 */       boolean first = true;
/* 202 */       this.numVertex = 0;
/* 203 */       FloatBuffer vertex = this.vbo.lock();
/* 204 */       float ox = this.world.getRenderOriginX();
/* 205 */       float oy = this.world.getRenderOriginY();
/* 206 */       for (Iterator<Segment> it = this.segments.iterator(); it.hasNext(); ) {
/*     */         
/* 208 */         Segment segment = it.next();
/* 209 */         for (int i = 0; i < 4; i++) {
/*     */           
/* 211 */           float s = ((3 - i) * 4 + 1) * segment.power * this.brightness.getValue(1.0F);
/* 212 */           float a = (i + 1) / 5.0F;
/* 213 */           float b = (i + 1) / 4.0F;
/* 214 */           float red = a * a * segment.power;
/* 215 */           float green = red;
/* 216 */           float blue = b * b * segment.power;
/* 217 */           float alpha = 1.0F;
/*     */           
/* 219 */           for (int j = 0; j <= 5; j++) {
/*     */             
/* 221 */             float lX = (float)Math.sin(j / 5.0D * Math.PI * 2.0D) * s;
/* 222 */             float lY = (float)Math.cos(j / 5.0D * Math.PI * 2.0D) * s;
/* 223 */             if (j == 0 && !first) {
/*     */               
/* 225 */               vertex.put(segment.x1 + lX - ox); vertex.put(segment.z1); vertex.put(segment.y1 + lY - oy);
/* 226 */               vertex.put(red); vertex.put(green); vertex.put(blue); vertex.put(1.0F);
/* 227 */               this.numVertex++;
/*     */               
/* 229 */               vertex.put(segment.x1 + lX - ox); vertex.put(segment.z1); vertex.put(segment.y1 + lY - oy);
/* 230 */               vertex.put(red); vertex.put(green); vertex.put(blue); vertex.put(1.0F);
/* 231 */               this.numVertex++;
/*     */               
/* 233 */               vertex.put(segment.x2 + lX - ox); vertex.put(segment.z2); vertex.put(segment.y2 + lY - oy);
/* 234 */               vertex.put(red); vertex.put(green); vertex.put(blue); vertex.put(1.0F);
/* 235 */               this.numVertex++;
/*     */             } 
/* 237 */             first = false;
/* 238 */             vertex.put(segment.x1 + lX - ox); vertex.put(segment.z1); vertex.put(segment.y1 + lY - oy);
/* 239 */             vertex.put(red); vertex.put(green); vertex.put(blue); vertex.put(1.0F);
/* 240 */             this.numVertex++;
/* 241 */             vertex.put(segment.x2 + lX - ox); vertex.put(segment.z2); vertex.put(segment.y2 + lY - oy);
/* 242 */             vertex.put(red); vertex.put(green); vertex.put(blue); vertex.put(1.0F);
/* 243 */             this.numVertex++;
/* 244 */             if (j == 5) {
/*     */               
/* 246 */               vertex.put(segment.x2 + lX - ox); vertex.put(segment.z2); vertex.put(segment.y2 + lY - oy);
/* 247 */               vertex.put(red); vertex.put(green); vertex.put(blue); vertex.put(1.0F);
/* 248 */               this.numVertex++;
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/* 253 */       this.vbo.unlock();
/*     */     }
/*     */     else {
/*     */       
/* 257 */       this.vbo.delete();
/*     */     } 
/*     */     
/* 260 */     return alive;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isAlive() {
/* 271 */     float remainingLife = (24 - this.life) / 24.0F;
/* 272 */     return (remainingLife > 0.0F);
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
/*     */   public Color getLightColor(float alpha) {
/* 287 */     return this.lightColor;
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
/*     */   public Vector4f getLightPosition(float alpha) {
/* 302 */     return this.lightPosition;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float getLightSize(float alpha) {
/* 313 */     return this.brightness.getValue(alpha) * 1000.0F;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getLightModifier(float alpha) {
/* 319 */     return 0;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\effects\LightningBoltEffect.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */