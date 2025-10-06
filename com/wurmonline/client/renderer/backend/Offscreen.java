/*     */ package com.wurmonline.client.renderer.backend;
/*     */ 
/*     */ import com.wurmonline.client.WurmClientBase;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.resources.textures.RawTexture;
/*     */ import com.wurmonline.client.resources.textures.RawTextureLoader;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ import java.nio.ByteBuffer;
/*     */ import org.lwjgl.opengl.GL11;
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
/*     */ public class Offscreen
/*     */   extends Target
/*     */ {
/*  60 */   private boolean useFBO = !Options.useFBO.disabled();
/*     */   
/*     */   private FBO fbo;
/*     */   
/*     */   private RawTexture texture;
/*     */   private int wantedWidth;
/*     */   private int wantedHeight;
/*     */   private int clampedWidth;
/*     */   
/*     */   public void finalize() throws Throwable {
/*  70 */     super.finalize();
/*  71 */     delete();
/*     */   }
/*     */ 
/*     */   
/*     */   private int clampedHeight;
/*     */   private boolean wantedSquare;
/*     */   private boolean wantedMipMap;
/*     */   private boolean wantedAlpha;
/*     */   private boolean wantedAniso;
/*     */   
/*     */   private void verifyAndCreateTextureForBackBuffer() {
/*  82 */     int clampWidth = WurmClientBase.getGameWindow().getWidth();
/*  83 */     int clampHeight = WurmClientBase.getGameWindow().getHeight();
/*     */     
/*  85 */     if (this.wantedWidth < clampWidth)
/*  86 */       clampWidth = this.wantedWidth; 
/*  87 */     if (this.wantedHeight < clampHeight)
/*  88 */       clampHeight = this.wantedHeight; 
/*  89 */     if (this.wantedSquare)
/*     */     {
/*  91 */       if (clampWidth < clampHeight) {
/*  92 */         clampHeight = clampWidth;
/*     */       } else {
/*  94 */         clampWidth = clampHeight;
/*     */       } 
/*     */     }
/*  97 */     if (this.texture != null && (clampWidth != this.clampedWidth || clampHeight != this.clampedHeight)) {
/*     */       
/*  99 */       RawTextureLoader.deleteTexture(this.texture);
/* 100 */       this.texture = null;
/*     */     } 
/* 102 */     if (this.texture == null) {
/*     */       
/* 104 */       this.texture = RawTextureLoader.newMipmapTexture(clampWidth, clampHeight, false, false, this.wantedAniso);
/* 105 */       this.clampedWidth = clampWidth;
/* 106 */       this.clampedHeight = clampHeight;
/*     */     } 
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
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void init(int width, int height, boolean hasDepth, boolean keepSquare, boolean generateMipMap, boolean hasAlpha, boolean anisotropicFiltering) {
/* 126 */     this.wantedWidth = width;
/* 127 */     this.wantedHeight = height;
/* 128 */     this.wantedSquare = keepSquare;
/* 129 */     this.wantedMipMap = generateMipMap;
/* 130 */     this.wantedAlpha = hasAlpha;
/* 131 */     this.wantedAniso = anisotropicFiltering;
/*     */     
/* 133 */     if (this.fbo != null)
/* 134 */       this.fbo.delete(); 
/* 135 */     this.fbo = null;
/*     */     
/* 137 */     if (this.useFBO) {
/*     */       
/* 139 */       this.fbo = new FBO(width, height, hasDepth, true, true, generateMipMap, this.wantedAniso, hasAlpha ? 6408 : 6407, new int[] { hasAlpha ? 32856 : 32849 });
/* 140 */       if (!this.fbo.init()) {
/*     */         
/* 142 */         System.out.println("Failed initializing FBO for offscreen: " + width + "x" + height + " - fallback path triggered");
/* 143 */         this.fbo.delete();
/* 144 */         this.fbo = null;
/* 145 */         this.useFBO = false;
/*     */       } 
/*     */     } 
/*     */     
/* 149 */     if (this.fbo == null) {
/* 150 */       verifyAndCreateTextureForBackBuffer();
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void delete() {
/* 159 */     if (this.fbo != null)
/* 160 */       this.fbo.delete(); 
/* 161 */     if (this.texture != null) {
/* 162 */       RawTextureLoader.deleteTexture(this.texture);
/*     */     }
/* 164 */     this.fbo = null;
/* 165 */     this.texture = null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Texture getTexture() {
/* 174 */     if (this.fbo != null)
/* 175 */       return this.fbo.getTexture(); 
/* 176 */     return (Texture)this.texture;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean activate() {
/* 187 */     if (this.fbo != null) {
/*     */       
/* 189 */       if (this.fbo.activate()) {
/* 190 */         return true;
/*     */       }
/* 192 */       System.out.println("Failed activating FBO for offscreen: " + this.fbo.getWidth() + "x" + this.fbo.getHeight() + " - fallback path triggered");
/*     */       
/* 194 */       this.fbo.delete();
/* 195 */       this.fbo = null;
/* 196 */       this.useFBO = false;
/*     */ 
/*     */       
/* 199 */       init(this.wantedWidth, this.wantedHeight, false, this.wantedSquare, this.wantedMipMap, this.wantedAlpha, this.wantedAniso);
/*     */     } 
/*     */     
/* 202 */     verifyAndCreateTextureForBackBuffer();
/* 203 */     if (this.texture != null) {
/*     */       
/* 205 */       GL11.glBindTexture(3553, 0);
/* 206 */       return true;
/*     */     } 
/*     */     
/* 209 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void deactivate() {
/* 218 */     if (this.fbo != null) {
/* 219 */       this.fbo.deactivate();
/* 220 */     } else if (this.texture != null) {
/*     */       
/* 222 */       GL11.glBindTexture(3553, this.texture.getId());
/* 223 */       GL11.glReadBuffer(1029);
/* 224 */       GL11.glCopyTexSubImage2D(3553, 0, 0, 0, 0, 0, this.texture.getWidth(), this.texture.getHeight());
/* 225 */       GL11.glBindTexture(3553, 0);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getWidth() {
/* 232 */     if (this.fbo != null)
/* 233 */       return this.fbo.getWidth(); 
/* 234 */     return (this.texture != null) ? this.texture.getWidth() : 0;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getHeight() {
/* 240 */     if (this.fbo != null)
/* 241 */       return this.fbo.getHeight(); 
/* 242 */     return (this.texture != null) ? this.texture.getHeight() : 0;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getBackingWidth() {
/* 248 */     if (this.fbo != null)
/* 249 */       return this.fbo.getBackingWidth(); 
/* 250 */     return WurmClientBase.getGameWindow().getWidth();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getBackingHeight() {
/* 256 */     if (this.fbo != null)
/* 257 */       return this.fbo.getBackingHeight(); 
/* 258 */     return WurmClientBase.getGameWindow().getHeight();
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
/*     */   public boolean readPixels(int x, int y, int width, int height, ByteBuffer pixels) {
/* 273 */     if (this.fbo != null) {
/* 274 */       GL11.glReadBuffer(36064);
/*     */     } else {
/* 276 */       GL11.glReadBuffer(1029);
/* 277 */     }  GL11.glReadPixels(x, y, width, height, 6407, 5121, pixels);
/* 278 */     return true;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\backend\Offscreen.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */