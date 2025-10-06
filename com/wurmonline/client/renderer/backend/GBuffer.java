/*     */ package com.wurmonline.client.renderer.backend;
/*     */ 
/*     */ import com.wurmonline.client.GameCrashedException;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.shaders.Program;
/*     */ import com.wurmonline.client.renderer.shaders.ProgramBindings;
/*     */ import com.wurmonline.client.resources.textures.PreProcessedTextureData;
/*     */ import com.wurmonline.client.resources.textures.RawTexture;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ import com.wurmonline.client.util.BufferUtil;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.nio.IntBuffer;
/*     */ import org.lwjgl.opengl.EXTFramebufferObject;
/*     */ import org.lwjgl.opengl.GL11;
/*     */ import org.lwjgl.opengl.GL20;
/*     */ import org.lwjgl.opengl.GL30;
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
/*     */ public class GBuffer
/*     */   extends Target
/*     */ {
/*     */   private int fbo;
/*  73 */   private int[] textureNames = new int[3];
/*  74 */   private RawTexture[] textures = new RawTexture[3];
/*     */   
/*     */   private int depthName;
/*     */   
/*     */   private Texture depthTexture;
/*     */   
/*     */   private final int width;
/*     */   
/*     */   private final int height;
/*     */   
/*     */   private final int samples;
/*     */   
/*     */   private boolean bound = false;
/*     */   public static Program geometryProgram;
/*     */   public static ProgramBindings geometryBindings;
/*     */   public static Program skinProgram;
/*     */   public static ProgramBindings skinBindings;
/*     */   
/*     */   public GBuffer(int width, int height, int samples) {
/*  93 */     this.width = width;
/*  94 */     this.height = height;
/*  95 */     this.samples = samples;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean init() {
/* 100 */     delete();
/*     */     
/* 102 */     this.fbo = wglGenFramebuffers();
/* 103 */     wglBindFramebuffer(36160, this.fbo);
/*     */     
/* 105 */     this.depthName = GL11.glGenTextures();
/* 106 */     GL11.glBindTexture(3553, this.depthName);
/*     */     
/* 108 */     GL11.glTexImage2D(3553, 0, 6402, this.width, this.height, 0, 6402, 5126, (ByteBuffer)null);
/* 109 */     GL11.glTexParameterf(3553, 10242, 10496.0F);
/* 110 */     GL11.glTexParameterf(3553, 10243, 10496.0F);
/* 111 */     GL11.glTexParameteri(3553, 10240, 9729);
/* 112 */     GL11.glTexParameteri(3553, 10241, 9729);
/* 113 */     wglFramebufferTexture2D(36160, 36096, 3553, this.depthName, 0);
/*     */     
/* 115 */     this.depthTexture = (Texture)new RawTexture(this.depthName, new PreProcessedTextureData(null, this.width, this.height, false));
/* 116 */     this.depthTexture.setNeedMipmap(false);
/*     */     
/* 118 */     this.textureNames[0] = GL11.glGenTextures();
/* 119 */     GL11.glBindTexture(3553, this.textureNames[0]);
/* 120 */     GL11.glTexImage2D(3553, 0, 32856, this.width, this.height, 0, 6408, 5121, (ByteBuffer)null);
/* 121 */     GL11.glTexParameterf(3553, 10242, 33071.0F);
/* 122 */     GL11.glTexParameterf(3553, 10243, 33071.0F);
/* 123 */     GL11.glTexParameteri(3553, 10240, 9728);
/* 124 */     GL11.glTexParameteri(3553, 10241, 9728);
/* 125 */     GL30.glFramebufferTexture2D(36160, 36064, 3553, this.textureNames[0], 0);
/* 126 */     this.textures[0] = new RawTexture(this.textureNames[0], new PreProcessedTextureData(null, this.width, this.height, false));
/* 127 */     this.textures[0].setNeedMipmap(false);
/*     */     
/* 129 */     this.textureNames[1] = GL11.glGenTextures();
/* 130 */     GL11.glBindTexture(3553, this.textureNames[1]);
/* 131 */     GL11.glTexImage2D(3553, 0, 34837, this.width, this.height, 0, 6407, 5126, (ByteBuffer)null);
/* 132 */     GL11.glTexParameterf(3553, 10242, 33071.0F);
/* 133 */     GL11.glTexParameterf(3553, 10243, 33071.0F);
/* 134 */     GL11.glTexParameteri(3553, 10240, 9728);
/* 135 */     GL11.glTexParameteri(3553, 10241, 9728);
/* 136 */     GL30.glFramebufferTexture2D(36160, 36065, 3553, this.textureNames[1], 0);
/* 137 */     this.textures[1] = new RawTexture(this.textureNames[1], new PreProcessedTextureData(null, this.width, this.height, false));
/* 138 */     this.textures[1].setNeedMipmap(false);
/*     */     
/* 140 */     this.textureNames[2] = GL11.glGenTextures();
/* 141 */     GL11.glBindTexture(3553, this.textureNames[2]);
/* 142 */     GL11.glTexImage2D(3553, 0, 34837, this.width, this.height, 0, 6407, 5126, (ByteBuffer)null);
/* 143 */     GL11.glTexParameterf(3553, 10242, 33071.0F);
/* 144 */     GL11.glTexParameterf(3553, 10243, 33071.0F);
/* 145 */     GL11.glTexParameteri(3553, 10240, 9728);
/* 146 */     GL11.glTexParameteri(3553, 10241, 9728);
/* 147 */     GL30.glFramebufferTexture2D(36160, 36066, 3553, this.textureNames[2], 0);
/* 148 */     this.textures[2] = new RawTexture(this.textureNames[2], new PreProcessedTextureData(null, this.width, this.height, false));
/* 149 */     this.textures[2].setNeedMipmap(false);
/* 150 */     IntBuffer ib = BufferUtil.intBuffer(3);
/* 151 */     ib.put(36064);
/* 152 */     ib.put(36065);
/* 153 */     ib.put(36066);
/* 154 */     ib.rewind();
/* 155 */     GL20.glDrawBuffers(ib);
/*     */     
/* 157 */     int status = wglCheckFramebufferStatus(36160);
/*     */     
/* 159 */     if (status != 36053)
/*     */     {
/* 161 */       System.out.println("Could not complete GBuffer");
/*     */     }
/* 163 */     if (!bindBuffer())
/*     */     {
/* 165 */       System.out.println("Could not bind GBuffer");
/*     */     }
/*     */     
/* 168 */     unbindBuffer();
/*     */     
/* 170 */     wglBindRenderbuffer(36161, 0);
/* 171 */     wglBindFramebuffer(36160, 0);
/*     */     
/* 173 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean bindBuffer() {
/* 181 */     if (this.bound)
/*     */     {
/* 183 */       throw GameCrashedException.forFailure("FBO already bound.");
/*     */     }
/* 185 */     this.bound = true;
/*     */     
/* 187 */     wglBindFramebuffer(36160, this.fbo);
/*     */     
/* 189 */     int status = wglCheckFramebufferStatus(36160);
/*     */     
/* 191 */     if (status != 36053) {
/*     */       
/* 193 */       unbindBuffer();
/* 194 */       System.out.println("FBO turned incomplete: " + status + " (0x" + Integer.toHexString(status) + ")");
/* 195 */       return false;
/*     */     } 
/* 197 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void unbindBuffer() {
/* 207 */     if (!this.bound)
/*     */     {
/* 209 */       throw GameCrashedException.forFailure("FBO not bound.");
/*     */     }
/* 211 */     this.bound = false;
/*     */     
/* 213 */     wglBindFramebuffer(36160, 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public Texture getDiffuseTexture() {
/* 218 */     return (Texture)this.textures[0];
/*     */   }
/*     */ 
/*     */   
/*     */   public Texture getNormalTexture() {
/* 223 */     return (Texture)this.textures[1];
/*     */   }
/*     */ 
/*     */   
/*     */   public Texture getSSETexture() {
/* 228 */     return (Texture)this.textures[2];
/*     */   }
/*     */ 
/*     */   
/*     */   public Texture getDepthTexture() {
/* 233 */     return this.depthTexture;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean activate() {
/* 239 */     return bindBuffer();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void deactivate() {
/* 245 */     unbindBuffer();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getWidth() {
/* 251 */     return this.width;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getHeight() {
/* 257 */     return this.height;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void delete() {
/* 265 */     if (this.fbo == 0) {
/*     */       return;
/*     */     }
/* 268 */     wglDeleteFramebuffers(this.fbo);
/* 269 */     this.fbo = 0;
/*     */     
/* 271 */     GL11.glDeleteTextures(this.depthName);
/* 272 */     this.depthName = 0;
/* 273 */     this.depthTexture = null;
/*     */     
/* 275 */     for (int i = 0; i < this.textureNames.length; i++)
/*     */     {
/* 277 */       GL11.glDeleteTextures(this.textureNames[i]);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void blitTo(FBO target) {
/* 283 */     GL30.glBindFramebuffer(36008, this.fbo);
/* 284 */     GL30.glBindFramebuffer(36009, target.getId());
/* 285 */     GL30.glBlitFramebuffer(0, 0, this.width, this.height, 0, 0, this.width, this.height, 16640, 9728);
/* 286 */     GL30.glBindFramebuffer(36160, 0);
/*     */   }
/*     */ 
/*     */   
/*     */   private static final int wglGenFramebuffers() {
/* 291 */     if (Options.useFBO.inCore())
/* 292 */       return GL30.glGenFramebuffers(); 
/* 293 */     return EXTFramebufferObject.glGenFramebuffersEXT();
/*     */   }
/*     */ 
/*     */   
/*     */   private static final int wglGenRenderbuffers() {
/* 298 */     if (Options.useFBO.inCore())
/* 299 */       return GL30.glGenRenderbuffers(); 
/* 300 */     return EXTFramebufferObject.glGenRenderbuffersEXT();
/*     */   }
/*     */ 
/*     */   
/*     */   private static final void wglDeleteFramebuffers(int framebuffer) {
/* 305 */     if (Options.useFBO.inCore()) {
/* 306 */       GL30.glDeleteFramebuffers(framebuffer);
/*     */     } else {
/* 308 */       EXTFramebufferObject.glDeleteFramebuffersEXT(framebuffer);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static final void wglDeleteRenderbuffers(int renderbuffer) {
/* 313 */     if (Options.useFBO.inCore()) {
/* 314 */       GL30.glDeleteRenderbuffers(renderbuffer);
/*     */     } else {
/* 316 */       EXTFramebufferObject.glDeleteRenderbuffersEXT(renderbuffer);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static final void wglBindFramebuffer(int target, int framebuffer) {
/* 321 */     if (Options.useFBO.inCore()) {
/* 322 */       GL30.glBindFramebuffer(target, framebuffer);
/*     */     } else {
/* 324 */       EXTFramebufferObject.glBindFramebufferEXT(target, framebuffer);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static final void wglBindRenderbuffer(int target, int renderbuffer) {
/* 329 */     if (Options.useFBO.inCore()) {
/* 330 */       GL30.glBindRenderbuffer(target, renderbuffer);
/*     */     } else {
/* 332 */       EXTFramebufferObject.glBindRenderbufferEXT(target, renderbuffer);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private static final void wglRenderbufferStorage(int target, int internalformat, int width, int height) {
/* 338 */     if (Options.useFBO.inCore()) {
/* 339 */       GL30.glRenderbufferStorage(target, internalformat, width, height);
/*     */     } else {
/* 341 */       EXTFramebufferObject.glRenderbufferStorageEXT(target, internalformat, width, height);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private static final void wglFramebufferRenderbuffer(int target, int attachment, int renderbuffertarget, int renderbuffer) {
/* 347 */     if (Options.useFBO.inCore()) {
/* 348 */       GL30.glFramebufferRenderbuffer(target, attachment, renderbuffertarget, renderbuffer);
/*     */     } else {
/* 350 */       EXTFramebufferObject.glFramebufferRenderbufferEXT(target, attachment, renderbuffertarget, renderbuffer);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private static final void wglFramebufferTexture2D(int target, int attachment, int textarget, int texture, int level) {
/* 356 */     if (Options.useFBO.inCore()) {
/* 357 */       GL30.glFramebufferTexture2D(target, attachment, textarget, texture, level);
/*     */     } else {
/* 359 */       EXTFramebufferObject.glFramebufferTexture2DEXT(target, attachment, textarget, texture, level);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static final int wglCheckFramebufferStatus(int target) {
/* 364 */     if (Options.useFBO.inCore())
/* 365 */       return GL30.glCheckFramebufferStatus(target); 
/* 366 */     return EXTFramebufferObject.glCheckFramebufferStatusEXT(target);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\backend\GBuffer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */