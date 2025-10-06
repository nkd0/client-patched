/*     */ package com.wurmonline.client.renderer.effects;
/*     */ 
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.client.renderer.Color;
/*     */ import com.wurmonline.client.renderer.backend.Primitive;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.backend.VertexBuffer;
/*     */ import com.wurmonline.client.renderer.light.LightSource;
/*     */ import com.wurmonline.client.resources.textures.ResourceTextureLoader;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ import com.wurmonline.client.timing.IFloat;
/*     */ import java.nio.FloatBuffer;
/*     */ import java.util.Random;
/*     */ import org.lwjgl.util.vector.Vector4f;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class GlobalWarningEffect
/*     */   extends Effect
/*     */   implements LightSource
/*     */ {
/*     */   private float timer;
/*     */   private final float xPosition;
/*     */   private final float yPosition;
/*     */   private final float hPosition;
/*     */   private boolean showNight;
/*     */   private boolean showValrei;
/*     */   private final boolean showBeam;
/*     */   private float r;
/*     */   private float g;
/*     */   private float b;
/*     */   private boolean holy;
/*  36 */   private final IFloat brightness = new IFloat(0.0F);
/*     */   
/*     */   private float beamTime;
/*     */   private float height;
/*  40 */   private Color lightColor = new Color(1.0F, 1.0F, 1.0F, 1.0F);
/*  41 */   private Vector4f lightPosition = new Vector4f(0.0F, 0.0F, 0.0F, 1.0F);
/*     */ 
/*     */   
/*     */   private final VertexBuffer vbo;
/*     */ 
/*     */   
/*     */   public GlobalWarningEffect(World world, float xPosition, float yPosition, float hPosition, int entityId, boolean showBeam, boolean showNight, boolean showValrei) {
/*  48 */     super(world);
/*  49 */     this.xPosition = xPosition;
/*  50 */     this.yPosition = yPosition;
/*  51 */     this.hPosition = hPosition;
/*  52 */     this.showBeam = showBeam;
/*  53 */     this.showNight = showNight;
/*  54 */     this.showValrei = showValrei;
/*  55 */     this.timer = 0.0F;
/*  56 */     this.beamTime = 0.0F;
/*     */     
/*  58 */     this.vbo = VertexBuffer.create(VertexBuffer.Usage.EFFECT, 40, true, false, false, true, false, 2, 2, true, false);
/*     */     
/*  60 */     if (showNight)
/*     */     {
/*  62 */       setNight();
/*     */     }
/*     */     
/*  65 */     if (showBeam)
/*     */     {
/*  67 */       initializeBeam(entityId);
/*     */     }
/*     */     
/*  70 */     if (showValrei)
/*     */     {
/*  72 */       world.getSky().changeValreiPositionTemporary(180.0D, 0.0D, 0.0D, true);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void delete() {
/*  79 */     if (this.vbo != null) {
/*  80 */       this.vbo.delete();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void render(Queue queue, float alpha) {
/*  86 */     if (this.showBeam)
/*     */     {
/*  88 */       renderBeam(queue, alpha, this.xPosition, this.yPosition);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean gameTick() {
/*  95 */     super.gameTick();
/*     */     
/*  97 */     if (this.showBeam) {
/*     */       
/*  99 */       this.beamTime++;
/* 100 */       this.brightness.setValue((float)(Math.sin((this.beamTime / 54.4242F)) + Math.sin((this.beamTime / 29.432F)) * 0.5D) + 2.5F);
/*     */     } 
/*     */     
/* 103 */     this.timer += 0.041666668F;
/*     */     
/* 105 */     this.lightPosition.x = this.xPosition;
/* 106 */     this.lightPosition.y = this.yPosition;
/* 107 */     this.lightPosition.z = getWorld().getNearTerrainBuffer().getInterpolatedHeight(this.xPosition, this.yPosition) + 30.0F;
/*     */     
/* 109 */     this.lightColor.r = this.r;
/* 110 */     this.lightColor.g = this.g;
/* 111 */     this.lightColor.b = this.b;
/*     */     
/* 113 */     if (this.timer >= 67.5F) {
/*     */       
/* 115 */       if (this.showNight)
/*     */       {
/* 117 */         getWorld().setWurmTimeOffset(0L);
/*     */       }
/*     */       
/* 120 */       if (this.showValrei)
/*     */       {
/* 122 */         getWorld().getSky().changeValreiPositionTemporary(180.0D, 0.0D, 0.0D, false);
/*     */       }
/*     */       
/* 125 */       return false;
/*     */     } 
/*     */     
/* 128 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setShowNight(boolean showNight) {
/* 133 */     this.showNight = showNight;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setShowValrei(boolean showValrei) {
/* 138 */     this.showValrei = showValrei;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void setNight() {
/* 146 */     float dayfraction = (float)getWorld().getDayFraction();
/*     */     
/* 148 */     long offsetTime = getWorld().getWurmTimeOffset();
/*     */     
/* 150 */     if (dayfraction < 0.5F) {
/*     */       
/* 152 */       offsetTime = (long)((float)offsetTime + -(dayfraction * 24.0F) * 3600.0F);
/*     */     }
/*     */     else {
/*     */       
/* 156 */       offsetTime = (long)((float)offsetTime + -(dayfraction * 24.0F) * 3600.0F);
/*     */     } 
/*     */     
/* 159 */     getWorld().setWurmTimeOffset(offsetTime);
/*     */   }
/*     */ 
/*     */   
/*     */   private void initializeBeam(int entityId) {
/* 164 */     this.beamTime = 0.0F;
/* 165 */     this.height = 5000.0F;
/*     */     
/* 167 */     if (entityId == 1) {
/*     */       
/* 169 */       this.r = 0.64640296F;
/* 170 */       this.g = 0.79785436F;
/* 171 */       this.b = 0.29044646F;
/* 172 */       this.holy = true;
/*     */     }
/* 174 */     else if (entityId == 2) {
/*     */       
/* 176 */       this.r = 1.0F;
/* 177 */       this.g = 0.6F;
/* 178 */       this.b = 0.0F;
/* 179 */       this.holy = true;
/*     */     }
/* 181 */     else if (entityId == 3) {
/*     */       
/* 183 */       this.r = 0.0F;
/* 184 */       this.g = 0.6F;
/* 185 */       this.b = 1.0F;
/*     */       
/* 187 */       this.holy = true;
/*     */     }
/* 189 */     else if (entityId == 4) {
/*     */       
/* 191 */       this.r = 0.6F;
/* 192 */       this.g = 0.6F;
/* 193 */       this.b = 0.6F;
/*     */       
/* 195 */       this.holy = false;
/*     */     }
/*     */     else {
/*     */       
/* 199 */       Random randomColour = new Random(entityId);
/* 200 */       this.r = Math.max(randomColour.nextFloat(), 0.1F);
/* 201 */       this.g = Math.max(randomColour.nextFloat(), 0.1F);
/* 202 */       this.b = Math.max(randomColour.nextFloat(), 0.1F);
/* 203 */       this.holy = true;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void renderBeamEffect(Queue queue, float alpha, VertexBuffer vbo, float endX, float endY, float brightness, float beamTime, float r, float g, float b, float playerX, float playerY, float hPosition, float height, boolean holy) {
/* 211 */     FloatBuffer vertex = vbo.lock();
/*     */     
/* 213 */     for (int i = 0; i < 7; i++) {
/*     */       
/* 215 */       float s = brightness * 2.0F + 1.0F;
/*     */       
/* 217 */       float x = (float)Math.sin(i / 7.0D * Math.PI * 2.0D) * s;
/* 218 */       float y = (float)Math.cos(i / 7.0D * Math.PI * 2.0D) * s;
/*     */       
/* 220 */       float vo = -(i / 7.0F - (beamTime + alpha) / 28.0F);
/* 221 */       float uo2 = 0.0F;
/* 222 */       float vo2 = -(i / 7.0F - (beamTime + alpha) / 8.0F);
/*     */       
/* 224 */       if (i > 0) {
/*     */         
/* 226 */         vertex.put(endX + x); vertex.put(hPosition); vertex.put(endY + y);
/* 227 */         vertex.put(r); vertex.put(g); vertex.put(b); vertex.put(1.0F);
/* 228 */         vertex.put(0.0F); vertex.put(vo);
/* 229 */         vertex.put(0.0F); vertex.put(vo2);
/*     */       } 
/*     */       
/* 232 */       vertex.put(endX + x); vertex.put(hPosition); vertex.put(endY + y);
/* 233 */       vertex.put(r); vertex.put(g); vertex.put(b); vertex.put(1.0F);
/* 234 */       vertex.put(0.0F); vertex.put(vo);
/* 235 */       vertex.put(0.0F); vertex.put(vo2);
/*     */       
/* 237 */       vertex.put(playerX + x); vertex.put(height); vertex.put(playerY + y);
/* 238 */       vertex.put(r); vertex.put(g); vertex.put(b); vertex.put(1.0F);
/* 239 */       vertex.put(0.0F); vertex.put(50.0F + vo);
/* 240 */       vertex.put(0.0F); vertex.put(700.0F + vo2);
/*     */       
/* 242 */       vertex.put(endX - x); vertex.put(hPosition); vertex.put(endY - y);
/* 243 */       vertex.put(r); vertex.put(g); vertex.put(b); vertex.put(1.0F);
/* 244 */       vertex.put(1.0F); vertex.put(vo);
/* 245 */       vertex.put(2.0F); vertex.put(vo2);
/*     */       
/* 247 */       vertex.put(playerX - x); vertex.put(height); vertex.put(playerY - y);
/* 248 */       vertex.put(r); vertex.put(g); vertex.put(b); vertex.put(1.0F);
/* 249 */       vertex.put(1.0F); vertex.put(50.0F + vo);
/* 250 */       vertex.put(2.0F); vertex.put(700.0F + vo2);
/*     */       
/* 252 */       if (i < 6) {
/*     */         
/* 254 */         vertex.put(playerX - x); vertex.put(height); vertex.put(playerY - y);
/* 255 */         vertex.put(r); vertex.put(g); vertex.put(b); vertex.put(1.0F);
/* 256 */         vertex.put(1.0F); vertex.put(50.0F + vo);
/* 257 */         vertex.put(2.0F); vertex.put(700.0F + vo2);
/*     */       } 
/*     */     } 
/*     */     
/* 261 */     vbo.unlock();
/*     */     
/* 263 */     Primitive p = queue.reservePrimitive();
/* 264 */     if (holy) {
/* 265 */       p.blendmode = Primitive.BlendMode.ADD;
/*     */     } else {
/* 267 */       p.blendmode = Primitive.BlendMode.INVERT;
/* 268 */     }  p.texture[0] = (Texture)ResourceTextureLoader.getTexture("img.texture.plasma.shape");
/* 269 */     p.texture[1] = (Texture)ResourceTextureLoader.getTexture("img.texture.plasma.noise");
/* 270 */     p.texenv[0] = Primitive.TexEnv.MODULATE;
/* 271 */     p.texenv[1] = Primitive.TexEnv.MODULATE;
/* 272 */     p.type = Primitive.Type.TRIANGLESTRIP;
/* 273 */     p.vertex = vbo;
/* 274 */     p.index = null;
/* 275 */     p.num = vbo.getNumVertex() - 2;
/* 276 */     queue.queue(p, null);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void renderBeam(Queue queue, float alpha, float endX, float endY) {
/* 281 */     renderBeamEffect(queue, alpha, this.vbo, endX - this.world.getRenderOriginX(), endY - this.world.getRenderOriginY(), this.brightness.getValue(alpha), this.beamTime, this.r, this.g, this.b, this.world
/* 282 */         .getPlayerPosX() - this.world.getRenderOriginX(), this.world.getPlayerPosY() - this.world.getRenderOriginY(), this.hPosition, this.height, this.holy);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Color getLightColor(float alpha) {
/* 288 */     return this.lightColor;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Vector4f getLightPosition(float alpha) {
/* 294 */     return this.lightPosition;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public float getLightSize(float alpha) {
/* 300 */     return 100.0F;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isAlive() {
/* 306 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getLightModifier(float alpha) {
/* 312 */     return 0;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\effects\GlobalWarningEffect.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */