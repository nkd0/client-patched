/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.WurmClientBase;
/*     */ import com.wurmonline.client.renderer.PickData;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.resources.textures.BuiltinTexture;
/*     */ import com.wurmonline.client.resources.textures.ComputeTextureTask;
/*     */ import com.wurmonline.client.resources.textures.HttpTextureBuilder;
/*     */ import com.wurmonline.client.resources.textures.ResourceTextureLoader;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ import com.wurmonline.client.resources.textures.TextureLoadListener;
/*     */ 
/*     */ class WurmImage
/*     */   extends FlexComponent implements TextureLoadListener {
/*     */   private boolean resourceExists = true;
/*     */   private String hoverText;
/*     */   private Texture texture;
/*     */   private String resourceName;
/*     */   private boolean overlayResourceExists = false;
/*     */   private Texture overlayTexture;
/*     */   private String overlayResourceName;
/*     */   private boolean hasBorder = false;
/*     */   
/*     */   WurmImage(String aResourceName, String hoverText, boolean hasBorder) {
/*  25 */     this(aResourceName, hoverText, 16, 16);
/*  26 */     this.hasBorder = hasBorder;
/*     */   }
/*     */ 
/*     */   
/*     */   WurmImage(String aResourceName, String hoverText) {
/*  31 */     this(aResourceName, hoverText, 16, 16);
/*     */   }
/*     */ 
/*     */   
/*     */   WurmImage(String aResourceName, String hoverText, int width, int height) {
/*  36 */     this(aResourceName, hoverText, width, height, "");
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   WurmImage(String aResourceName, String hoverText, int width, int height, String aOverlayResourceName) {
/*  42 */     super("Image src=" + aResourceName);
/*  43 */     this.hoverText = hoverText;
/*     */     
/*  45 */     if (aResourceName.startsWith("http://")) {
/*     */       
/*  47 */       HttpTextureBuilder builder = new HttpTextureBuilder(aResourceName);
/*  48 */       WurmClientBase.getTextureLoader().submitTask((ComputeTextureTask)builder, this);
/*  49 */       this.resourceExists = false;
/*     */     
/*     */     }
/*  52 */     else if (WurmClientBase.getResourceManager().getResource(aResourceName) == null) {
/*     */       
/*  54 */       this.resourceExists = false;
/*     */     }
/*     */     else {
/*     */       
/*  58 */       this.texture = (Texture)ResourceTextureLoader.getTexture(aResourceName);
/*  59 */       this.resourceName = aResourceName;
/*     */     } 
/*     */     
/*  62 */     if (aOverlayResourceName.length() == 0) {
/*     */       
/*  64 */       this.overlayResourceExists = false;
/*     */     }
/*  66 */     else if (aOverlayResourceName.startsWith("http://")) {
/*     */       
/*  68 */       HttpTextureBuilder builder = new HttpTextureBuilder(aOverlayResourceName);
/*  69 */       WurmClientBase.getTextureLoader().submitTask((ComputeTextureTask)builder, this);
/*  70 */       this.overlayResourceExists = false;
/*     */     
/*     */     }
/*  73 */     else if (WurmClientBase.getResourceManager().getResource(aOverlayResourceName) == null) {
/*     */       
/*  75 */       this.overlayResourceExists = false;
/*     */     }
/*     */     else {
/*     */       
/*  79 */       this.overlayTexture = (Texture)ResourceTextureLoader.getNearestTextureNonScaling(aOverlayResourceName);
/*  80 */       this.overlayResourceName = aOverlayResourceName;
/*  81 */       this.overlayResourceExists = true;
/*     */     } 
/*     */     
/*  84 */     this.sizeFlags = 3;
/*  85 */     setSize(width, height);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setImage(WurmImage wurmImage) {
/*  90 */     this.texture = wurmImage.getTexture();
/*  91 */     this.hoverText = wurmImage.getHoverText();
/*  92 */     this.resourceName = wurmImage.getResourceName();
/*     */   }
/*     */ 
/*     */   
/*     */   public void setOverlayImage(WurmImage wurmImage) {
/*  97 */     this.overlayTexture = wurmImage.getTexture();
/*  98 */     this.overlayResourceName = wurmImage.getResourceName();
/*     */   }
/*     */ 
/*     */   
/*     */   public String getHoverText() {
/* 103 */     return this.hoverText;
/*     */   }
/*     */ 
/*     */   
/*     */   public Texture getTexture() {
/* 108 */     return this.texture;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getResourceName() {
/* 113 */     return this.resourceName;
/*     */   }
/*     */ 
/*     */   
/*     */   public Texture getOverlayTexture() {
/* 118 */     return this.overlayTexture;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getOverlayResourceName() {
/* 123 */     return this.overlayResourceName;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void renderComponent(Queue queue, float alpha) {
/* 129 */     if (!this.resourceExists) {
/*     */       return;
/*     */     }
/* 132 */     drawTexture(queue, BuiltinTexture.getWhite(), 0.0F, 0.0F, 0.0F, 1.0F, this.x, this.y, this.width + 2, this.height + 3, 0, 0, 256, 256);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 137 */     drawTexture(queue, this.texture, this.r, this.g, this.b, 1.0F, this.x + 1, this.y + 1, this.width - 1, this.height - 2, 0, 0, 256, 256);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 143 */     if (this.overlayResourceExists) {
/* 144 */       drawTexture(queue, this.overlayTexture, this.r, this.g, this.b, 1.0F, this.x, this.y, this.width, this.height, 0, 0, 256, 256);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void pick(PickData pickData, int xMouse, int yMouse) {
/* 153 */     if (!this.hoverText.isEmpty()) {
/* 154 */       pickData.addText(this.hoverText);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   boolean isCenterable() {
/* 160 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void textureLoaded(Texture newTexture) {
/* 166 */     this.texture = newTexture;
/* 167 */     this.resourceExists = true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void itemDropped(int xMouse, int yMouse, DraggableComponent draggedItem) {
/* 174 */     super.itemDropped(xMouse, yMouse, draggedItem);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   void setSize(int newWidth, int newHeight) {
/* 180 */     this.height = newHeight;
/* 181 */     this.width = newWidth;
/* 182 */     if (this.hasBorder) {
/*     */       
/* 184 */       this.width += 2;
/* 185 */       this.height += 3;
/*     */     } 
/* 187 */     componentResized();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\WurmImage.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */