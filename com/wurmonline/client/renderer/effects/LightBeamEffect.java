/*     */ package com.wurmonline.client.renderer.effects;
/*     */ 
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.client.renderer.Color;
/*     */ import com.wurmonline.client.renderer.backend.Primitive;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.backend.RenderState;
/*     */ import com.wurmonline.client.renderer.backend.VertexBuffer;
/*     */ import com.wurmonline.client.renderer.light.LightSource;
/*     */ import com.wurmonline.client.resources.textures.ResourceTextureLoader;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ import com.wurmonline.client.timing.IFloat;
/*     */ import java.nio.FloatBuffer;
/*     */ import org.lwjgl.util.vector.Vector4f;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class LightBeamEffect
/*     */   extends Effect
/*     */   implements LightSource
/*     */ {
/*  24 */   private final IFloat brightness = new IFloat(0.0F);
/*     */   private final float x;
/*     */   private final float y;
/*     */   private final float h;
/*     */   private final boolean holy;
/*     */   private final float l1;
/*     */   private static final float l2 = 0.0F;
/*  31 */   private int time = 0;
/*     */   
/*     */   private boolean alive;
/*  34 */   private Color lightColor = new Color(1.0F, 1.0F, 1.0F, 1.0F);
/*  35 */   private Vector4f lightPosition = new Vector4f(0.0F, 0.0F, 0.0F, 1.0F);
/*     */   
/*     */   private final VertexBuffer vbo;
/*     */ 
/*     */   
/*     */   public LightBeamEffect(World world, float x, float y, float h, boolean holy) {
/*  41 */     super(world);
/*  42 */     this.x = x;
/*  43 */     this.y = y;
/*  44 */     this.h = h;
/*  45 */     this.holy = holy;
/*  46 */     this.alive = true;
/*     */     
/*  48 */     this.vbo = VertexBuffer.create(VertexBuffer.Usage.EFFECT, 40, true, false, false, true, false, 2, 2, true, false);
/*     */     
/*  50 */     if (holy) {
/*     */       
/*  52 */       this.l1 = 0.7F;
/*     */     }
/*     */     else {
/*     */       
/*  56 */       this.l1 = 0.6F;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void delete() {
/*  63 */     if (this.vbo != null)
/*  64 */       this.vbo.delete(); 
/*  65 */     this.alive = false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void render(Queue queue, float alpha) {
/*  76 */     FloatBuffer vertex = this.vbo.lock();
/*     */     
/*  78 */     float ox = this.world.getRenderOriginX();
/*  79 */     float oy = this.world.getRenderOriginY();
/*  80 */     for (int i = 0; i < 7; i++) {
/*     */       
/*  82 */       float s = this.brightness.getValue(alpha) * 2.0F + 1.0F;
/*     */       
/*  84 */       float lx = (float)Math.sin(i / 7.0D * Math.PI * 2.0D) * s;
/*  85 */       float ly = (float)Math.cos(i / 7.0D * Math.PI * 2.0D) * s;
/*     */       
/*  87 */       float vo = i / 7.0F - (this.time + alpha) / 280.0F;
/*  88 */       float uo2 = 0.0F;
/*  89 */       float vo2 = i / 7.0F - (this.time + alpha) / 82.0F;
/*     */       
/*  91 */       if (i > 0) {
/*     */         
/*  93 */         vertex.put(this.x + lx - ox); vertex.put(this.h); vertex.put(this.y + ly - oy);
/*  94 */         vertex.put(this.l1); vertex.put(this.l1); vertex.put(this.l1); vertex.put(1.0F);
/*  95 */         vertex.put(0.0F); vertex.put(vo);
/*  96 */         vertex.put(0.0F); vertex.put(vo2);
/*     */       } 
/*     */       
/*  99 */       vertex.put(this.x + lx - ox); vertex.put(this.h); vertex.put(this.y + ly - oy);
/* 100 */       vertex.put(this.l1); vertex.put(this.l1); vertex.put(this.l1); vertex.put(1.0F);
/* 101 */       vertex.put(0.0F); vertex.put(vo);
/* 102 */       vertex.put(0.0F); vertex.put(vo2);
/*     */       
/* 104 */       vertex.put(this.x + lx - ox); vertex.put(5000.0F); vertex.put(this.y + ly - oy);
/* 105 */       vertex.put(0.0F); vertex.put(0.0F); vertex.put(0.0F); vertex.put(1.0F);
/* 106 */       vertex.put(0.0F); vertex.put(50.0F + vo);
/* 107 */       vertex.put(0.0F); vertex.put(700.0F + vo2);
/*     */       
/* 109 */       vertex.put(this.x - lx - ox); vertex.put(this.h); vertex.put(this.y - ly - oy);
/* 110 */       vertex.put(this.l1); vertex.put(this.l1); vertex.put(this.l1); vertex.put(1.0F);
/* 111 */       vertex.put(1.0F); vertex.put(vo);
/* 112 */       vertex.put(2.0F); vertex.put(vo2);
/*     */       
/* 114 */       vertex.put(this.x - lx - ox); vertex.put(5000.0F); vertex.put(this.y - ly - oy);
/* 115 */       vertex.put(0.0F); vertex.put(0.0F); vertex.put(0.0F); vertex.put(1.0F);
/* 116 */       vertex.put(1.0F); vertex.put(50.0F + vo);
/* 117 */       vertex.put(2.0F); vertex.put(700.0F + vo2);
/*     */       
/* 119 */       if (i < 6) {
/*     */         
/* 121 */         vertex.put(this.x - lx - ox); vertex.put(5000.0F); vertex.put(this.y - ly - oy);
/* 122 */         vertex.put(0.0F); vertex.put(0.0F); vertex.put(0.0F); vertex.put(1.0F);
/* 123 */         vertex.put(1.0F); vertex.put(50.0F + vo);
/* 124 */         vertex.put(2.0F); vertex.put(700.0F + vo2);
/*     */       } 
/*     */     } 
/*     */     
/* 128 */     this.vbo.unlock();
/*     */     
/* 130 */     Primitive p = queue.reservePrimitive();
/* 131 */     p.copyStateFrom(RenderState.RENDERSTATE_ALPHABLEND);
/* 132 */     if (this.holy) {
/* 133 */       p.blendmode = Primitive.BlendMode.ADD;
/*     */     } else {
/* 135 */       p.blendmode = Primitive.BlendMode.INVERT;
/* 136 */     }  p.texture[0] = (Texture)ResourceTextureLoader.getTexture("img.texture.plasma.shape");
/* 137 */     p.texture[1] = (Texture)ResourceTextureLoader.getTexture("img.texture.plasma.noise");
/* 138 */     p.texenv[0] = Primitive.TexEnv.MODULATE;
/* 139 */     p.texenv[1] = Primitive.TexEnv.MODULATE;
/* 140 */     p.type = Primitive.Type.TRIANGLESTRIP;
/* 141 */     p.twosided = true;
/* 142 */     p.nolight = true;
/* 143 */     p.vertex = this.vbo;
/* 144 */     p.index = null;
/* 145 */     p.num = this.vbo.getNumVertex() - 2;
/* 146 */     queue.queue(p, null);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean gameTick() {
/* 157 */     this.time++;
/* 158 */     this.brightness.setValue((float)(Math.sin((this.time / 54.4242F)) + Math.sin((this.time / 29.432F)) * 0.5D) + 2.5F);
/*     */     
/* 160 */     float t = getWorld().getSecondsPlayed() / 2.0F;
/* 161 */     this.lightPosition.x = this.x + (float)Math.sin(t) * 2.0F;
/* 162 */     this.lightPosition.y = this.y + (float)Math.cos(t) * 2.0F;
/* 163 */     this.lightPosition.z = this.h + (float)Math.sin((getWorld().getSecondsPlayed() / 5.0F)) * 5.0F + 5.0F;
/*     */     
/* 165 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Color getLightColor(float alpha) {
/* 176 */     return this.lightColor;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Vector4f getLightPosition(float alpha) {
/* 187 */     return this.lightPosition;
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
/* 198 */     float s = this.brightness.getValue(alpha) * 2.0F + 1.0F;
/* 199 */     return s * 25.0F;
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
/* 210 */     return this.alive;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getLightModifier(float alpha) {
/* 216 */     return 0;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\effects\LightBeamEffect.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */