/*    */ package com.wurmonline.client.resources.textures;
/*    */ 
/*    */ import com.wurmonline.client.options.Options;
/*    */ import com.wurmonline.client.resources.ResourceUrl;
/*    */ import java.lang.ref.Reference;
/*    */ import org.lwjgl.opengl.GL11;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ResourceTexture
/*    */   extends Texture
/*    */ {
/*    */   protected ResourceUrl url;
/*    */   protected TextureLoader.Filter filter;
/*    */   protected boolean compress;
/*    */   protected boolean wrap;
/*    */   protected boolean anisotropicFiltering;
/*    */   protected PreProcessedTextureData data;
/*    */   private Reference<ResourceTexture> selfReference;
/*    */   
/*    */   public ResourceTexture(PreProcessedTextureData data, ResourceUrl url, TextureLoader.Filter filter, boolean mayCompress, boolean useWrap, boolean anisotropicFiltering) {
/* 33 */     super(-1, data);
/* 34 */     this.url = url;
/* 35 */     this.filter = filter;
/* 36 */     this.compress = mayCompress;
/* 37 */     this.wrap = useWrap;
/* 38 */     this.anisotropicFiltering = anisotropicFiltering;
/* 39 */     this.data = data;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   final void setData(PreProcessedTextureData data, ResourceUrl newUrl, TextureLoader.Filter filter, boolean mayCompress, boolean useWrap, boolean anisotropicFiltering) {
/* 45 */     setData(data);
/* 46 */     this.url = newUrl;
/* 47 */     this.filter = filter;
/* 48 */     this.compress = mayCompress;
/* 49 */     this.wrap = useWrap;
/* 50 */     this.anisotropicFiltering = anisotropicFiltering;
/* 51 */     this.data = data;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void reinit() {
/* 57 */     if (this.data == null) {
/*    */       return;
/*    */     }
/* 60 */     boolean fixReference = (needReinit() && this.id == -1);
/* 61 */     if (this.id != -1)
/*    */     {
/* 63 */       GL11.glDeleteTextures(this.id);
/*    */     }
/* 65 */     this.id = GL11.glGenTextures();
/*    */     
/* 67 */     TextureLoader.initTexture(this, this.data, this.filter, this.compress, this.wrap, this.anisotropicFiltering);
/*    */     
/* 69 */     if (!(this instanceof ResourceTextureGif)) {
/* 70 */       this.data = null;
/*    */     }
/* 72 */     if (fixReference)
/*    */     {
/* 74 */       ResourceTextureLoader.fixReference(this.selfReference, this.id);
/*    */     }
/* 76 */     super.reinit();
/*    */   }
/*    */ 
/*    */   
/*    */   public final ResourceUrl getUrl() {
/* 81 */     return this.url;
/*    */   }
/*    */ 
/*    */   
/*    */   public void setReference(Reference<ResourceTexture> ref) {
/* 86 */     this.selfReference = ref;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public String toString() {
/* 92 */     if (Options.USE_DEV_DEBUG)
/*    */     {
/* 94 */       return super.toString() + ", loaded from " + this.url;
/*    */     }
/* 96 */     return super.toString();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\resources\textures\ResourceTexture.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */