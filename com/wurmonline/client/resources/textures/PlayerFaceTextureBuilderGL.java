/*     */ package com.wurmonline.client.resources.textures;
/*     */ 
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.Color;
/*     */ import com.wurmonline.client.renderer.Matrix;
/*     */ import com.wurmonline.client.renderer.backend.Offscreen;
/*     */ import com.wurmonline.client.renderer.backend.Pipeline;
/*     */ import com.wurmonline.client.renderer.backend.Primitive;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.backend.RenderState;
/*     */ import com.wurmonline.client.renderer.backend.Target;
/*     */ import com.wurmonline.client.renderer.shaders.Program;
/*     */ import com.wurmonline.client.renderer.shaders.ProgramBindings;
/*     */ import java.util.Map;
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
/*     */ public class PlayerFaceTextureBuilderGL
/*     */ {
/*     */   public static boolean DEBUG_MODE = false;
/*     */   private Pipeline targetPipeline;
/*     */   public Offscreen targetScreen;
/*     */   private Queue queue;
/*  34 */   private final Color clearWithTransparent = new Color(0.0F, 0.0F, 0.0F, 0.0F);
/*  35 */   private float scaleFactor = 1.0F;
/*     */   
/*     */   private Texture skin;
/*     */   
/*     */   private Texture hairColor;
/*  40 */   private int texSize = 1024;
/*     */ 
/*     */ 
/*     */   
/*     */   private final boolean default256;
/*     */ 
/*     */ 
/*     */   
/*     */   private final Map<String, Texture> textures;
/*     */ 
/*     */   
/*  51 */   private static Program skinProgram = Program.load("program.skinColor"); static {
/*  52 */     if (skinProgram != null) {
/*     */       
/*  54 */       skinBindings = new ProgramBindings();
/*  55 */       skinBindings.bindUniformSampler(skinProgram.getUniformByName("tex1").getLocation(), 1);
/*     */     } 
/*     */   }
/*     */   private static ProgramBindings skinBindings;
/*     */   
/*     */   public PlayerFaceTextureBuilderGL(Map<String, Texture> textures, boolean lowRes) {
/*  61 */     this.default256 = lowRes;
/*  62 */     this.textures = textures;
/*  63 */     this.skin = textures.get("color");
/*  64 */     this.hairColor = textures.get("hairColor");
/*     */     
/*  66 */     this.texSize = Options.getTextureSize(Options.maxTextureSize);
/*     */ 
/*     */     
/*  69 */     if (this.texSize == 1024)
/*     */     {
/*  71 */       this.texSize = 512;
/*     */     }
/*     */ 
/*     */     
/*  75 */     this.texSize = Math.min(this.texSize, 1024);
/*     */     
/*  77 */     if (this.default256)
/*     */     {
/*  79 */       this.texSize = 256;
/*     */     }
/*     */     
/*  82 */     this.scaleFactor = this.texSize / 1024.0F;
/*     */     
/*  84 */     this.targetScreen = new Offscreen();
/*  85 */     this.targetScreen.init(this.texSize, this.texSize, false, true, true, false, true);
/*     */     
/*  87 */     this.targetPipeline = new Pipeline((Target)this.targetScreen);
/*  88 */     this.targetPipeline.setViewport(0, 0, this.targetScreen.getWidth(), this.targetScreen.getHeight());
/*     */     
/*  90 */     this.queue = new Queue(64, false);
/*     */     
/*  92 */     Matrix ortho = new Matrix();
/*  93 */     ortho.orthoProjection(0.0F, this.texSize, this.texSize, 0.0F, -1.0F, 1.0F);
/*  94 */     this.queue.setProjectionMatrix(ortho);
/*  95 */     this.queue.setViewMatrix(null);
/*  96 */     this.targetPipeline.addQueue(0, this.queue);
/*  97 */     this.targetPipeline.clear(true, false, this.clearWithTransparent, 0.0F);
/*     */     
/*  99 */     generateTexture();
/*     */     
/* 101 */     this.targetPipeline.setTarget((Target)this.targetScreen);
/* 102 */     this.targetPipeline.flush();
/*     */ 
/*     */     
/* 105 */     this.queue = null;
/* 106 */     this.targetPipeline = null;
/*     */   }
/*     */ 
/*     */   
/*     */   public Texture getTexture() {
/* 111 */     return this.targetScreen.getTexture();
/*     */   }
/*     */ 
/*     */   
/*     */   private void generateTexture() {
/* 116 */     for (Map.Entry<String, Texture> ent : this.textures.entrySet()) {
/*     */       
/* 118 */       Texture tex = ent.getValue();
/* 119 */       String key = ent.getKey();
/* 120 */       if (tex == null) {
/*     */         continue;
/*     */       }
/* 123 */       if (key == "head") {
/* 124 */         drawImageSkin(tex, 0, 0, tex.getWidth(), tex.getHeight()); continue;
/* 125 */       }  if (key == "eyeWhite") {
/* 126 */         drawImage(tex, (int)(64.0F * this.scaleFactor), (int)(409.0F * this.scaleFactor), tex.getWidth(), tex.getHeight()); continue;
/* 127 */       }  if (key == "eyeColor") {
/* 128 */         drawImage(tex, (int)(74.0F * this.scaleFactor), (int)(415.0F * this.scaleFactor), tex.getWidth(), tex.getHeight()); continue;
/* 129 */       }  if (key == "eye") {
/* 130 */         drawImageSkin(tex, 0, (int)(355.0F * this.scaleFactor), tex.getWidth(), tex.getHeight()); continue;
/* 131 */       }  if (key == "eyebrow") {
/* 132 */         drawImageSkin(tex, (int)(20.0F * this.scaleFactor), (int)(335.0F * this.scaleFactor), tex.getWidth(), tex.getHeight()); continue;
/* 133 */       }  if (key == "chin") {
/* 134 */         drawImageSkin(tex, 0, (int)(515.0F * this.scaleFactor), tex.getWidth(), tex.getHeight()); continue;
/* 135 */       }  if (key == "nose") {
/* 136 */         drawImageSkin(tex, 0, (int)(355.0F * this.scaleFactor), tex.getWidth(), tex.getHeight()); continue;
/* 137 */       }  if (key == "complexion") {
/* 138 */         drawImageSkin(tex, 0, (int)(205.0F * this.scaleFactor), tex.getWidth(), tex.getHeight()); continue;
/* 139 */       }  if (key == "hair") {
/* 140 */         drawImageHair(tex, 0, 0, tex.getWidth(), tex.getHeight()); continue;
/* 141 */       }  if (key == "facialHair") {
/* 142 */         drawImageHair(tex, 0, (int)(250.0F * this.scaleFactor), tex.getWidth(), tex.getHeight());
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void drawImage(Texture texture, int x, int y, int width, int height) {
/* 149 */     Primitive p = this.queue.reservePrimitive();
/* 150 */     p.copyStateFrom(RenderState.RENDERSTATE_DEFAULT);
/* 151 */     p.texture[0] = texture;
/* 152 */     p.vertex = Primitive.staticVertexSquare2D;
/* 153 */     p.type = Primitive.Type.TRIANGLESTRIP;
/* 154 */     p.num = 2;
/* 155 */     p.blendmode = Primitive.BlendMode.ALPHABLEND;
/* 156 */     p.twosided = true;
/* 157 */     Matrix matrix = new Matrix();
/* 158 */     matrix.fromTranslationAndNonUniformScale(x, y, 0.0F, width, height, 0.0F);
/* 159 */     this.queue.queue(p, matrix);
/*     */   }
/*     */ 
/*     */   
/*     */   private void drawImageHair(Texture texture, int x, int y, int width, int height) {
/* 164 */     Primitive p = this.queue.reservePrimitive();
/* 165 */     p.copyStateFrom(RenderState.RENDERSTATE_DEFAULT);
/* 166 */     p.texture[0] = texture;
/* 167 */     p.texture[1] = this.hairColor;
/*     */     
/* 169 */     p.vertex = Primitive.staticVertexSquare2D;
/* 170 */     p.type = Primitive.Type.TRIANGLESTRIP;
/* 171 */     p.num = 2;
/* 172 */     p.blendmode = Primitive.BlendMode.ALPHABLEND;
/* 173 */     p.twosided = true;
/* 174 */     Matrix matrix = new Matrix();
/* 175 */     matrix.fromTranslationAndNonUniformScale(x, y, 0.0F, width, height, 0.0F);
/* 176 */     this.queue.queue(p, matrix);
/*     */   }
/*     */ 
/*     */   
/*     */   private void drawImageSkin(Texture texture, int x, int y, int width, int height) {
/* 181 */     if (this.skin == null || skinProgram == null) {
/*     */       
/* 183 */       drawImage(texture, x, y, width, height);
/*     */       return;
/*     */     } 
/* 186 */     Primitive p = this.queue.reservePrimitive();
/* 187 */     p.copyStateFrom(RenderState.RENDERSTATE_DEFAULT);
/* 188 */     p.texture[0] = texture;
/* 189 */     p.texture[1] = this.skin;
/* 190 */     p.vertex = Primitive.staticVertexSquare2D;
/* 191 */     p.type = Primitive.Type.TRIANGLESTRIP;
/* 192 */     p.num = 2;
/* 193 */     p.blendmode = Primitive.BlendMode.ALPHABLEND;
/* 194 */     p.twosided = true;
/* 195 */     p.program = skinProgram;
/* 196 */     p.bindings = skinBindings;
/* 197 */     Matrix matrix = new Matrix();
/* 198 */     matrix.fromTranslationAndNonUniformScale(x, y, 0.0F, width, height, 0.0F);
/* 199 */     this.queue.queue(p, matrix);
/*     */   }
/*     */ 
/*     */   
/*     */   public void delete() {
/* 204 */     this.targetScreen.delete();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\resources\textures\PlayerFaceTextureBuilderGL.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */