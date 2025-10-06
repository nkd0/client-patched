/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.renderer.PickData;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.resources.textures.ResourceTextureLoader;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class TextureButton
/*     */ {
/*     */   private final String textureName;
/*     */   private int width;
/*     */   private int height;
/*     */   private int x;
/*     */   private int y;
/*     */   private int xPosition;
/*     */   private int yPosition;
/*     */   private Texture texture;
/*     */   private String pickDataText;
/*     */   private final int windowXoffset;
/*     */   private final int windowYoffset;
/*     */   private final boolean isTextureSheet;
/*     */   private final int xSheetPosition;
/*     */   private final int ySheetPosition;
/*     */   private final int textureSheetWidth;
/*     */   private final int texturesheetHeight;
/*     */   private boolean isToggled = false;
/*     */   private boolean useIsToggledToOffsetTexture = true;
/*  32 */   public float colourR = 1.0F;
/*  33 */   public float colourG = 1.0F;
/*  34 */   public float colourB = 1.0F;
/*     */   
/*  36 */   private float colourAlpha = 1.0F;
/*     */ 
/*     */ 
/*     */   
/*     */   public TextureButton(String textureName, int width, int height, int xPosition, int yPosition, String pickDataText, int windowXoffset, int windowYoffset) {
/*  41 */     this.textureName = textureName;
/*  42 */     this.width = width;
/*  43 */     this.height = height;
/*  44 */     this.xPosition = xPosition;
/*  45 */     this.yPosition = yPosition;
/*     */     
/*  47 */     this.pickDataText = pickDataText;
/*  48 */     this.windowXoffset = windowXoffset;
/*  49 */     this.windowYoffset = windowYoffset;
/*     */     
/*  51 */     this.isTextureSheet = false;
/*  52 */     this.xSheetPosition = 0;
/*  53 */     this.ySheetPosition = 0;
/*  54 */     this.textureSheetWidth = 0;
/*  55 */     this.texturesheetHeight = 0;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public TextureButton(Texture texture, int width, int height, int xPosition, int yPosition, String pickDataText, int windowXoffset, int windowYoffset) {
/*  61 */     this.texture = texture;
/*  62 */     this.textureName = "";
/*  63 */     this.width = width;
/*  64 */     this.height = height;
/*  65 */     this.xPosition = xPosition;
/*  66 */     this.yPosition = yPosition;
/*     */     
/*  68 */     this.pickDataText = pickDataText;
/*  69 */     this.windowXoffset = windowXoffset;
/*  70 */     this.windowYoffset = windowYoffset;
/*     */     
/*  72 */     this.isTextureSheet = false;
/*  73 */     this.xSheetPosition = 0;
/*  74 */     this.ySheetPosition = 0;
/*  75 */     this.textureSheetWidth = 0;
/*  76 */     this.texturesheetHeight = 0;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public TextureButton(String textureName, int width, int height, int xPosition, int yPosition, String pickDataText, int windowXoffset, int windowYoffset, int xSheetPosition, int ySheetPosition, int textureSheetWidth, int textureSheetHeight, boolean isToggled) {
/*  83 */     this.textureName = textureName;
/*  84 */     this.width = width;
/*  85 */     this.height = height;
/*  86 */     this.xPosition = xPosition;
/*  87 */     this.yPosition = yPosition;
/*     */     
/*  89 */     this.pickDataText = pickDataText;
/*  90 */     this.windowXoffset = windowXoffset;
/*  91 */     this.windowYoffset = windowYoffset;
/*     */     
/*  93 */     this.isTextureSheet = true;
/*  94 */     this.xSheetPosition = xSheetPosition;
/*  95 */     this.ySheetPosition = ySheetPosition;
/*  96 */     this.textureSheetWidth = textureSheetWidth;
/*  97 */     this.texturesheetHeight = textureSheetHeight;
/*  98 */     this.isToggled = isToggled;
/*     */   }
/*     */ 
/*     */   
/*     */   public void loadTexture() {
/* 103 */     if (this.textureName != null)
/*     */     {
/* 105 */       this.texture = (Texture)ResourceTextureLoader.getTexture(this.textureName);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean checkIfHovered(int xMouse, int yMouse) {
/* 111 */     if (yMouse >= this.y && yMouse < this.y + this.height && xMouse >= this.x && xMouse < this.x + this.width)
/*     */     {
/* 113 */       return true;
/*     */     }
/*     */     
/* 116 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void pick(PickData pickData, int xMouse, int yMouse) {
/* 121 */     if (checkIfHovered(xMouse, yMouse)) {
/*     */       
/* 123 */       pickData.reset();
/* 124 */       pickData.addText(this.pickDataText);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void gameTick(int windowX, int windowY) {
/* 130 */     this.x = windowX + this.xPosition + this.windowXoffset;
/* 131 */     this.y = windowY + this.yPosition + this.windowYoffset;
/*     */   }
/*     */ 
/*     */   
/*     */   public void render(Queue queue, boolean isNotAvailable) {
/* 136 */     float r2 = this.colourR;
/* 137 */     float g2 = this.colourG;
/* 138 */     float b2 = this.colourB;
/* 139 */     float a2 = this.colourAlpha;
/*     */     
/* 141 */     if (isNotAvailable) {
/*     */       
/* 143 */       r2 /= 2.0F;
/* 144 */       g2 /= 2.0F;
/* 145 */       b2 /= 2.0F;
/*     */     } 
/*     */     
/* 148 */     if (this.isTextureSheet) {
/*     */       
/* 150 */       renderTexturePart(queue, r2, g2, b2, a2);
/*     */     }
/*     */     else {
/*     */       
/* 154 */       renderTexture(queue, r2, g2, b2, a2);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void renderTexture(Queue queue, float r, float g, float b, float a) {
/* 160 */     if (this.texture != null) {
/* 161 */       Renderer.texturedQuadAlphaBlend(queue, this.texture, r, g, b, a, this.x, this.y, this.width, this.height, 0.0F, 0.0F, 1.0F, 1.0F);
/*     */     }
/*     */   }
/*     */   
/*     */   private void renderTexturePart(Queue queue, float r, float g, float b, float a) {
/* 166 */     if (this.texture != null) {
/*     */       
/* 168 */       int isToggledOffset = 0;
/*     */ 
/*     */       
/* 171 */       if (this.useIsToggledToOffsetTexture)
/*     */       {
/* 173 */         isToggledOffset = this.isToggled ? 1 : 0;
/*     */       }
/*     */       
/* 176 */       float u = (this.xSheetPosition * this.width) / this.textureSheetWidth;
/* 177 */       float v = ((this.ySheetPosition + isToggledOffset) * this.height) / this.texturesheetHeight;
/*     */       
/* 179 */       float uwidth = this.width / this.textureSheetWidth;
/* 180 */       float vheight = this.height / this.texturesheetHeight;
/*     */       
/* 182 */       Renderer.texturedQuadAlphaBlend(queue, this.texture, r, g, b, a, this.x, this.y, this.width, this.height, u, v, uwidth, vheight);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public String getTextureName() {
/* 188 */     return this.textureName;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setRealPosition(int x, int y) {
/* 193 */     this.x = x;
/* 194 */     this.y = y;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getX() {
/* 199 */     return this.x;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getY() {
/* 204 */     return this.y;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getLocalPositionX() {
/* 209 */     return this.xPosition;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setLocalPositionX(int xPosition) {
/* 214 */     this.xPosition = xPosition;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getLocalPositionY() {
/* 219 */     return this.yPosition;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setLocalPositionY(int yPosition) {
/* 224 */     this.yPosition = yPosition;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getWidth() {
/* 229 */     return this.width;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setWidth(int width) {
/* 234 */     this.width = width;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getHeight() {
/* 239 */     return this.height;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setHeight(int height) {
/* 244 */     this.height = height;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getPickDataText() {
/* 249 */     return this.pickDataText;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setIsToggled(boolean isToggled) {
/* 254 */     this.isToggled = isToggled;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean getIsToggled() {
/* 259 */     return this.isToggled;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setColourAlpha(float colourAlpha) {
/* 264 */     this.colourAlpha = colourAlpha;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setColour(float r, float g, float b) {
/* 269 */     this.colourR = r;
/* 270 */     this.colourG = g;
/* 271 */     this.colourB = b;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setUseIsToggledToOffsetTexture(boolean useIsToggledToOffsetTexture) {
/* 279 */     this.useIsToggledToOffsetTexture = useIsToggledToOffsetTexture;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\TextureButton.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */