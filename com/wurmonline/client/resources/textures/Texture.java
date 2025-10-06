/*     */ package com.wurmonline.client.resources.textures;
/*     */ 
/*     */ import com.wurmonline.client.options.Options;
/*     */ import org.lwjgl.opengl.EXTFramebufferObject;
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
/*     */ public class Texture
/*     */ {
/*     */   protected int id;
/*     */   private int width;
/*     */   private int height;
/*     */   private boolean hasAlpha;
/*     */   private boolean needMipmap;
/*     */   private boolean needReinit;
/*     */   
/*     */   public Texture(int aId, PreProcessedTextureData data) {
/*  26 */     this.id = aId;
/*  27 */     this.needMipmap = false;
/*  28 */     if (data != null) {
/*  29 */       setData(data);
/*     */     }
/*     */   }
/*     */   
/*     */   final void setData(PreProcessedTextureData data) {
/*  34 */     this.width = data.getWidth();
/*  35 */     this.height = data.getHeight();
/*  36 */     this.hasAlpha = data.hasAlpha();
/*  37 */     this.needMipmap = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public final int getId() {
/*  42 */     return this.id;
/*     */   }
/*     */ 
/*     */   
/*     */   public final boolean needMipmap() {
/*  47 */     return this.needMipmap;
/*     */   }
/*     */ 
/*     */   
/*     */   public final boolean needReinit() {
/*  52 */     return this.needReinit;
/*     */   }
/*     */ 
/*     */   
/*     */   public final void setNeedMipmap(boolean need) {
/*  57 */     this.needMipmap = need;
/*     */   }
/*     */ 
/*     */   
/*     */   public final void setNeedReinit(boolean need) {
/*  62 */     this.needReinit = need;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/*  68 */     if (Options.USE_DEV_DEBUG) {
/*     */       
/*  70 */       String name = getClass().getName();
/*  71 */       return this.id + " (" + name.substring(name.lastIndexOf('.') + 1) + ") " + this.width + "x" + this.height + " a=" + this.hasAlpha;
/*     */     } 
/*     */     
/*  74 */     return super.toString();
/*     */   }
/*     */ 
/*     */   
/*     */   public final boolean isValid() {
/*  79 */     return (this.id != -1 && this.width > 0 && this.height > 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public final int getWidth() {
/*  84 */     return this.width;
/*     */   }
/*     */ 
/*     */   
/*     */   public final int getHeight() {
/*  89 */     return this.height;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void tick() {}
/*     */ 
/*     */ 
/*     */   
/*     */   public void reinit() {
/*  99 */     this.needReinit = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void generateMipmap() {
/* 104 */     if (Options.useFBO.inCore()) {
/* 105 */       GL30.glGenerateMipmap(3553);
/*     */     } else {
/* 107 */       EXTFramebufferObject.glGenerateMipmapEXT(3553);
/* 108 */     }  this.needMipmap = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public final boolean hasAlpha() {
/* 113 */     return this.hasAlpha;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\resources\textures\Texture.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */