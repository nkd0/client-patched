/*     */ package org.newdawn.slick.opengl;
/*     */ 
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import org.newdawn.slick.loading.DeferredResource;
/*     */ import org.newdawn.slick.loading.LoadingList;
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
/*     */ public class DeferredTexture
/*     */   extends TextureImpl
/*     */   implements DeferredResource
/*     */ {
/*     */   private InputStream in;
/*     */   private String resourceName;
/*     */   private boolean flipped;
/*     */   private int filter;
/*     */   private TextureImpl target;
/*     */   private int[] trans;
/*     */   
/*     */   public DeferredTexture(InputStream in, String resourceName, boolean flipped, int filter, int[] trans) {
/*  39 */     this.in = in;
/*  40 */     this.resourceName = resourceName;
/*  41 */     this.flipped = flipped;
/*  42 */     this.filter = filter;
/*  43 */     this.trans = trans;
/*     */     
/*  45 */     LoadingList.get().add(this);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void load() throws IOException {
/*  52 */     boolean before = InternalTextureLoader.get().isDeferredLoading();
/*  53 */     InternalTextureLoader.get().setDeferredLoading(false);
/*  54 */     this.target = InternalTextureLoader.get().getTexture(this.in, this.resourceName, this.flipped, this.filter, this.trans);
/*  55 */     InternalTextureLoader.get().setDeferredLoading(before);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void checkTarget() {
/*  62 */     if (this.target == null) {
/*     */       try {
/*  64 */         load();
/*  65 */         LoadingList.get().remove(this);
/*     */         return;
/*  67 */       } catch (IOException e) {
/*  68 */         throw new RuntimeException("Attempt to use deferred texture before loading and resource not found: " + this.resourceName);
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void bind() {
/*  77 */     checkTarget();
/*     */     
/*  79 */     this.target.bind();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float getHeight() {
/*  86 */     checkTarget();
/*     */     
/*  88 */     return this.target.getHeight();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getImageHeight() {
/*  95 */     checkTarget();
/*  96 */     return this.target.getImageHeight();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getImageWidth() {
/* 103 */     checkTarget();
/* 104 */     return this.target.getImageWidth();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getTextureHeight() {
/* 111 */     checkTarget();
/* 112 */     return this.target.getTextureHeight();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getTextureID() {
/* 119 */     checkTarget();
/* 120 */     return this.target.getTextureID();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getTextureRef() {
/* 127 */     checkTarget();
/* 128 */     return this.target.getTextureRef();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getTextureWidth() {
/* 135 */     checkTarget();
/* 136 */     return this.target.getTextureWidth();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float getWidth() {
/* 143 */     checkTarget();
/* 144 */     return this.target.getWidth();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void release() {
/* 151 */     checkTarget();
/* 152 */     this.target.release();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setAlpha(boolean alpha) {
/* 159 */     checkTarget();
/* 160 */     this.target.setAlpha(alpha);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setHeight(int height) {
/* 167 */     checkTarget();
/* 168 */     this.target.setHeight(height);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setTextureHeight(int texHeight) {
/* 175 */     checkTarget();
/* 176 */     this.target.setTextureHeight(texHeight);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setTextureID(int textureID) {
/* 183 */     checkTarget();
/* 184 */     this.target.setTextureID(textureID);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setTextureWidth(int texWidth) {
/* 191 */     checkTarget();
/* 192 */     this.target.setTextureWidth(texWidth);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setWidth(int width) {
/* 199 */     checkTarget();
/* 200 */     this.target.setWidth(width);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getDescription() {
/* 207 */     return this.resourceName;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\newdawn\slick\opengl\DeferredTexture.class
 * Java compiler version: 4 (48.0)
 * JD-Core Version:       1.1.3
 */