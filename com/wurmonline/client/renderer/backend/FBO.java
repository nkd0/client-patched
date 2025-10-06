/*     */ package com.wurmonline.client.renderer.backend;
/*     */ 
/*     */ import com.wurmonline.client.GameCrashedException;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.resources.textures.PreProcessedTextureData;
/*     */ import com.wurmonline.client.resources.textures.RawTexture;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ import com.wurmonline.client.util.GLHelper;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Iterator;
/*     */ import org.lwjgl.opengl.EXTFramebufferObject;
/*     */ import org.lwjgl.opengl.GL11;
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
/*     */ public class FBO
/*     */   extends Target
/*     */ {
/*  35 */   private final int[] fboNames = new int[3];
/*     */   
/*     */   private final int width;
/*     */   
/*     */   private final int height;
/*     */   
/*     */   private final boolean hasDepth;
/*     */   
/*     */   private final boolean hasTexture;
/*     */   
/*     */   private final boolean hasMipmap;
/*     */   
/*     */   private final boolean generateMipMapOnUnbind;
/*     */   
/*     */   private final boolean anisotropicFiltering;
/*     */   
/*     */   private final int[] internalformats;
/*     */   
/*     */   private final int format;
/*     */   
/*     */   private boolean bound;
/*     */   
/*     */   private RawTexture texture;
/*     */   
/*     */   private RawTexture depthTexture;
/*     */   
/*  61 */   private int sharedDepth = 0;
/*     */ 
/*     */   
/*  64 */   private static Object deferredRemoveFBOs = new Object();
/*  65 */   private static ArrayList<Integer> deferredRemoveFramebuffers = new ArrayList<>();
/*  66 */   private static ArrayList<Integer> deferredRemoveRenderbuffers = new ArrayList<>();
/*  67 */   private static ArrayList<Integer> deferredRemoveTextures = new ArrayList<>();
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
/*     */   public FBO(int width, int height, boolean hasDepth, boolean hasTexture, boolean hasMipmap, boolean generateMipMapOnUnbind, boolean anisotropicFiltering, int format, int... internalformats) {
/*  87 */     if (Options.useFBO.disabled())
/*     */     {
/*  89 */       throw GameCrashedException.forFailure("FBO created while disabled");
/*     */     }
/*     */     
/*  92 */     this.width = width;
/*  93 */     this.height = height;
/*  94 */     this.hasDepth = hasDepth;
/*  95 */     this.hasTexture = hasTexture;
/*  96 */     this.hasMipmap = hasMipmap;
/*  97 */     this.generateMipMapOnUnbind = generateMipMapOnUnbind;
/*  98 */     this.anisotropicFiltering = anisotropicFiltering;
/*  99 */     this.internalformats = internalformats;
/* 100 */     this.format = format;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean init() {
/* 110 */     delete();
/*     */     
/* 112 */     this.fboNames[0] = wglGenFramebuffers();
/* 113 */     wglBindFramebuffer(36160, this.fboNames[0]);
/*     */     
/* 115 */     if (this.hasDepth)
/*     */     {
/* 117 */       if (!this.hasTexture) {
/*     */         
/* 119 */         this.fboNames[1] = wglGenRenderbuffers();
/* 120 */         wglBindRenderbuffer(36161, this.fboNames[1]);
/* 121 */         wglRenderbufferStorage(36161, 6402, this.width, this.height);
/* 122 */         wglFramebufferRenderbuffer(36160, 36096, 36161, this.fboNames[1]);
/*     */       
/*     */       }
/*     */       else {
/*     */         
/* 127 */         this.fboNames[1] = (this.sharedDepth != 0) ? this.sharedDepth : GL11.glGenTextures();
/* 128 */         GL11.glBindTexture(3553, this.fboNames[1]);
/*     */         
/* 130 */         if (this.sharedDepth == 0) {
/*     */           
/* 132 */           GL11.glTexImage2D(3553, 0, 6402, this.width, this.height, 0, 6402, 5121, (ByteBuffer)null);
/* 133 */           GL11.glTexParameterf(3553, 10242, 10496.0F);
/* 134 */           GL11.glTexParameterf(3553, 10243, 10496.0F);
/* 135 */           GL11.glTexParameteri(3553, 10240, 9729);
/* 136 */           GL11.glTexParameteri(3553, 10241, 9729);
/*     */         } 
/* 138 */         wglFramebufferTexture2D(36160, 36096, 3553, this.fboNames[1], 0);
/*     */         
/* 140 */         this.depthTexture = new RawTexture(this.fboNames[1], new PreProcessedTextureData(null, this.width, this.height, false));
/* 141 */         this.depthTexture.setNeedMipmap(false);
/*     */       } 
/*     */     }
/*     */     
/* 145 */     if (this.hasTexture) {
/*     */       
/* 147 */       int itry = 0;
/* 148 */       for (; itry < this.internalformats.length; itry++) {
/*     */         
/* 150 */         this.fboNames[2] = GL11.glGenTextures();
/* 151 */         GL11.glBindTexture(3553, this.fboNames[2]);
/* 152 */         GL11.glTexImage2D(3553, 0, this.internalformats[itry], this.width, this.height, 0, this.format, 5121, (ByteBuffer)null);
/* 153 */         GL11.glTexParameterf(3553, 10242, 33071.0F);
/* 154 */         GL11.glTexParameterf(3553, 10243, 33071.0F);
/* 155 */         GL11.glTexParameteri(3553, 10240, 9729);
/* 156 */         if (!this.hasMipmap) {
/*     */           
/* 158 */           GL11.glTexParameteri(3553, 10241, 9729);
/*     */         }
/*     */         else {
/*     */           
/* 162 */           GL11.glTexParameteri(3553, 10241, 9987);
/*     */         } 
/* 164 */         if (this.anisotropicFiltering) {
/* 165 */           GLHelper.setAnisotropicTextureFiltering();
/*     */         }
/* 167 */         wglFramebufferTexture2D(36160, 36064, 3553, this.fboNames[2], 0);
/*     */         
/* 169 */         this.texture = new RawTexture(this.fboNames[2], new PreProcessedTextureData(null, this.width, this.height, (this.format == 6408)));
/* 170 */         this.texture.setNeedMipmap(this.hasMipmap);
/*     */         
/* 172 */         int status = wglCheckFramebufferStatus(36160);
/*     */         
/* 174 */         wglBindRenderbuffer(36161, 0);
/* 175 */         wglBindFramebuffer(36160, 0);
/*     */         
/* 177 */         if (status != 36053) {
/*     */           
/* 179 */           System.out.println("Could not complete FBO with format (0x" + Integer.toHexString(this.format) + "): " + status + " (0x" + Integer.toHexString(status) + ")");
/*     */ 
/*     */         
/*     */         }
/* 183 */         else if (!bindBuffer()) {
/*     */           
/* 185 */           System.out.println("Could not bind FBO with format (0x" + Integer.toHexString(this.format) + ")");
/*     */         }
/*     */         else {
/*     */           
/* 189 */           unbindBuffer();
/*     */           
/*     */           break;
/*     */         } 
/*     */       } 
/*     */       
/* 195 */       if (itry == this.internalformats.length) {
/* 196 */         return false;
/*     */       }
/*     */     } else {
/*     */       
/* 200 */       this.fboNames[2] = wglGenRenderbuffers();
/* 201 */       wglBindRenderbuffer(36161, this.fboNames[2]);
/* 202 */       wglRenderbufferStorage(36161, this.format, this.width, this.height);
/* 203 */       wglFramebufferRenderbuffer(36160, 36064, 36161, this.fboNames[2]);
/*     */       
/* 205 */       int status = wglCheckFramebufferStatus(36160);
/*     */ 
/*     */       
/* 208 */       wglBindRenderbuffer(36161, 0);
/* 209 */       wglBindFramebuffer(36160, 0);
/*     */       
/* 211 */       if (status != 36053) {
/*     */         
/* 213 */         System.out.println("Could not complete FBO: " + status + " (0x" + Integer.toHexString(status) + ")");
/* 214 */         return false;
/*     */       } 
/*     */       
/* 217 */       if (!bindBuffer()) {
/*     */         
/* 219 */         System.out.println("Could not complete FBO: Unable to bind buffer");
/* 220 */         return false;
/*     */       } 
/*     */       
/* 223 */       unbindBuffer();
/*     */     } 
/*     */     
/* 226 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setDepthTexture(Texture texture) {
/* 231 */     this.sharedDepth = texture.getId();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean bindBuffer() {
/* 239 */     if (this.bound)
/*     */     {
/* 241 */       throw GameCrashedException.forFailure("FBO already bound.");
/*     */     }
/* 243 */     this.bound = true;
/*     */     
/* 245 */     wglBindFramebuffer(36160, this.fboNames[0]);
/*     */     
/* 247 */     int status = wglCheckFramebufferStatus(36160);
/*     */     
/* 249 */     if (status != 36053) {
/*     */       
/* 251 */       unbindBuffer();
/* 252 */       System.out.println("FBO turned incomplete: " + status + " (0x" + Integer.toHexString(status) + ")");
/* 253 */       return false;
/*     */     } 
/* 255 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void unbindBuffer() {
/* 265 */     if (!this.bound)
/*     */     {
/* 267 */       throw GameCrashedException.forFailure("FBO not bound.");
/*     */     }
/* 269 */     this.bound = false;
/*     */     
/* 271 */     wglBindFramebuffer(36160, 0);
/*     */     
/* 273 */     if (this.hasTexture && this.texture != null) {
/*     */       
/* 275 */       this.texture.setNeedMipmap(this.hasMipmap);
/* 276 */       if (this.generateMipMapOnUnbind && this.texture.getId() != -1) {
/*     */         
/* 278 */         GL11.glBindTexture(3553, this.texture.getId());
/* 279 */         this.texture.generateMipmap();
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean activate() {
/* 287 */     return bindBuffer();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void deactivate() {
/* 293 */     unbindBuffer();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getWidth() {
/* 299 */     return this.width;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getHeight() {
/* 305 */     return this.height;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void delete() {
/* 313 */     if (this.fboNames[0] == 0) {
/*     */       return;
/*     */     }
/* 316 */     if (Backend.isGLThread()) {
/*     */       
/* 318 */       if (this.fboNames[0] != 0)
/* 319 */         wglDeleteFramebuffers(this.fboNames[0]); 
/* 320 */       this.fboNames[0] = 0;
/*     */       
/* 322 */       if (this.sharedDepth == 0) {
/*     */         
/* 324 */         if (this.hasDepth && this.fboNames[1] != 0)
/*     */         {
/* 326 */           if (this.hasTexture) {
/* 327 */             GL11.glDeleteTextures(this.fboNames[1]);
/*     */           } else {
/* 329 */             wglDeleteRenderbuffers(this.fboNames[1]);
/*     */           }  } 
/* 331 */         this.fboNames[1] = 0;
/*     */       } 
/* 333 */       if (this.fboNames[2] != 0)
/*     */       {
/* 335 */         if (this.hasTexture) {
/* 336 */           GL11.glDeleteTextures(this.fboNames[2]);
/*     */         } else {
/* 338 */           wglDeleteRenderbuffers(this.fboNames[2]);
/*     */         }  } 
/* 340 */       this.fboNames[2] = 0;
/*     */     }
/*     */     else {
/*     */       
/* 344 */       synchronized (deferredRemoveFBOs) {
/*     */         
/* 346 */         deferredRemoveFramebuffers.add(Integer.valueOf(this.fboNames[0]));
/* 347 */         if (this.hasDepth && this.fboNames[1] != 0)
/* 348 */           deferredRemoveRenderbuffers.add(Integer.valueOf(this.fboNames[1])); 
/* 349 */         if (this.fboNames[2] != 0)
/*     */         {
/* 351 */           if (this.hasTexture) {
/* 352 */             deferredRemoveTextures.add(Integer.valueOf(this.fboNames[2]));
/*     */           } else {
/* 354 */             deferredRemoveRenderbuffers.add(Integer.valueOf(this.fboNames[2]));
/*     */           } 
/*     */         }
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void finalize() throws Throwable {
/* 366 */     delete();
/*     */   }
/*     */ 
/*     */   
/*     */   public static void deleteDeferred() {
/* 371 */     synchronized (deferredRemoveFBOs) {
/*     */       Iterator<Integer> iterator;
/* 373 */       for (iterator = deferredRemoveFramebuffers.iterator(); iterator.hasNext(); ) { int i = ((Integer)iterator.next()).intValue();
/* 374 */         wglDeleteFramebuffers(i); }
/*     */       
/* 376 */       for (iterator = deferredRemoveRenderbuffers.iterator(); iterator.hasNext(); ) { int i = ((Integer)iterator.next()).intValue();
/* 377 */         wglDeleteRenderbuffers(i); }
/*     */       
/* 379 */       for (iterator = deferredRemoveTextures.iterator(); iterator.hasNext(); ) { int i = ((Integer)iterator.next()).intValue();
/* 380 */         GL11.glDeleteTextures(i); }
/*     */       
/* 382 */       deferredRemoveFramebuffers.clear();
/* 383 */       deferredRemoveRenderbuffers.clear();
/* 384 */       deferredRemoveTextures.clear();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final Texture getTexture() {
/* 394 */     return (Texture)this.texture;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final Texture getDepthTexture() {
/* 403 */     return (Texture)this.depthTexture;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final int getTextureId() {
/* 412 */     return this.hasTexture ? this.fboNames[2] : 0;
/*     */   }
/*     */ 
/*     */   
/*     */   private static final int wglGenFramebuffers() {
/* 417 */     if (Options.useFBO.inCore())
/* 418 */       return GL30.glGenFramebuffers(); 
/* 419 */     return EXTFramebufferObject.glGenFramebuffersEXT();
/*     */   }
/*     */ 
/*     */   
/*     */   private static final int wglGenRenderbuffers() {
/* 424 */     if (Options.useFBO.inCore())
/* 425 */       return GL30.glGenRenderbuffers(); 
/* 426 */     return EXTFramebufferObject.glGenRenderbuffersEXT();
/*     */   }
/*     */ 
/*     */   
/*     */   private static final void wglDeleteFramebuffers(int framebuffer) {
/* 431 */     if (Options.useFBO.inCore()) {
/* 432 */       GL30.glDeleteFramebuffers(framebuffer);
/*     */     } else {
/* 434 */       EXTFramebufferObject.glDeleteFramebuffersEXT(framebuffer);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static final void wglDeleteRenderbuffers(int renderbuffer) {
/* 439 */     if (Options.useFBO.inCore()) {
/* 440 */       GL30.glDeleteRenderbuffers(renderbuffer);
/*     */     } else {
/* 442 */       EXTFramebufferObject.glDeleteRenderbuffersEXT(renderbuffer);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static final void wglBindFramebuffer(int target, int framebuffer) {
/* 447 */     if (Options.useFBO.inCore()) {
/* 448 */       GL30.glBindFramebuffer(target, framebuffer);
/*     */     } else {
/* 450 */       EXTFramebufferObject.glBindFramebufferEXT(target, framebuffer);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static final void wglBindRenderbuffer(int target, int renderbuffer) {
/* 455 */     if (Options.useFBO.inCore()) {
/* 456 */       GL30.glBindRenderbuffer(target, renderbuffer);
/*     */     } else {
/* 458 */       EXTFramebufferObject.glBindRenderbufferEXT(target, renderbuffer);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private static final void wglRenderbufferStorage(int target, int internalformat, int width, int height) {
/* 464 */     if (Options.useFBO.inCore()) {
/* 465 */       GL30.glRenderbufferStorage(target, internalformat, width, height);
/*     */     } else {
/* 467 */       EXTFramebufferObject.glRenderbufferStorageEXT(target, internalformat, width, height);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private static final void wglFramebufferRenderbuffer(int target, int attachment, int renderbuffertarget, int renderbuffer) {
/* 473 */     if (Options.useFBO.inCore()) {
/* 474 */       GL30.glFramebufferRenderbuffer(target, attachment, renderbuffertarget, renderbuffer);
/*     */     } else {
/* 476 */       EXTFramebufferObject.glFramebufferRenderbufferEXT(target, attachment, renderbuffertarget, renderbuffer);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private static final void wglFramebufferTexture2D(int target, int attachment, int textarget, int texture, int level) {
/* 482 */     if (Options.useFBO.inCore()) {
/* 483 */       GL30.glFramebufferTexture2D(target, attachment, textarget, texture, level);
/*     */     } else {
/* 485 */       EXTFramebufferObject.glFramebufferTexture2DEXT(target, attachment, textarget, texture, level);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static final int wglCheckFramebufferStatus(int target) {
/* 490 */     if (Options.useFBO.inCore())
/* 491 */       return GL30.glCheckFramebufferStatus(target); 
/* 492 */     return EXTFramebufferObject.glCheckFramebufferStatusEXT(target);
/*     */   }
/*     */ 
/*     */   
/*     */   public void blitTo(FBO target) {
/* 497 */     GL30.glBindFramebuffer(36008, this.fboNames[0]);
/* 498 */     GL30.glBindFramebuffer(36009, target.getId());
/* 499 */     GL30.glBlitFramebuffer(0, 0, this.width, this.height, 0, 0, this.width, this.height, 16640, 9728);
/* 500 */     GL30.glBindFramebuffer(36160, 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getId() {
/* 505 */     return this.fboNames[0];
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\backend\FBO.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */