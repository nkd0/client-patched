/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.WurmClientBase;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.resources.textures.ResourceTexture;
/*     */ import com.wurmonline.client.resources.textures.ResourceTextureLoader;
/*     */ 
/*     */ public class Plonk
/*     */   extends FlexComponent
/*     */   implements ButtonListener {
/*     */   private final short plonkId;
/*     */   private final String title;
/*     */   private final String mappings;
/*     */   private final WTextureButton plonkButton;
/*     */   private boolean removeMe;
/*     */   private final TextureButton glow;
/*     */   private boolean useGlow = false;
/*  18 */   private float alphaPlonk = 1.0F;
/*     */   
/*     */   private boolean addAlpha = false;
/*     */   
/*     */   private final int windowWidth;
/*     */   private final int windowHeight;
/*     */   
/*     */   public Plonk(short plonkId, String textureName, String title, String mappings, int windowWidth, int windowHeight) {
/*  26 */     super(title);
/*  27 */     this.plonkId = plonkId;
/*  28 */     this.title = title;
/*  29 */     this.mappings = mappings;
/*  30 */     this.windowWidth = windowWidth;
/*  31 */     this.windowHeight = windowHeight;
/*     */     
/*  33 */     ResourceTexture texture = ResourceTextureLoader.getTexture(textureName);
/*  34 */     this.plonkButton = new WTextureButton("", title, texture, this);
/*  35 */     this.plonkButton.width = 32;
/*  36 */     this.plonkButton.height = 32;
/*  37 */     this.removeMe = false;
/*  38 */     setSize(32, 35);
/*     */     
/*  40 */     this.glow = new TextureButton("img.plonk.glow", 32, 32, 0, 0, "", 0, 0);
/*  41 */     this.glow.loadTexture();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void renderComponent(Queue queue, float alpha) {
/*  47 */     this.plonkButton.setPosition(this.x, this.y);
/*  48 */     this.plonkButton.renderComponent(queue, alpha);
/*     */     
/*  50 */     if (this.useGlow)
/*     */     {
/*  52 */       renderGlow(queue, alpha);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateAlpha() {
/*  58 */     if (this.useGlow) {
/*     */       
/*  60 */       if (this.addAlpha) {
/*     */         
/*  62 */         this.alphaPlonk += 0.04F;
/*     */       }
/*     */       else {
/*     */         
/*  66 */         this.alphaPlonk -= 0.04F;
/*     */       } 
/*     */       
/*  69 */       if (this.alphaPlonk > 1.0F) {
/*     */         
/*  71 */         this.addAlpha = false;
/*     */       }
/*  73 */       else if (this.alphaPlonk < 0.0F) {
/*     */         
/*  75 */         this.addAlpha = true;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void renderGlow(Queue queue, float alpha) {
/*  82 */     this.glow.gameTick(this.x, this.y);
/*  83 */     this.glow.render(queue, false);
/*  84 */     this.glow.setColourAlpha(this.alphaPlonk);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public FlexComponent getComponentAt(int xMouse, int yMouse) {
/*  90 */     if (this.plonkButton.contains(xMouse, yMouse))
/*     */     {
/*  92 */       return this.plonkButton;
/*     */     }
/*     */     
/*  95 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void buttonPressed(WButton button) {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void buttonClicked(WButton button) {
/* 107 */     if (this.plonkButton.equals(button)) {
/*     */       
/* 109 */       String bmlString = WurmClientBase.getResourceManager().getResourceAsString(this.mappings);
/* 110 */       hud.getPlonkViewer().showPlonk(this.title, bmlString, this.windowWidth, this.windowHeight);
/* 111 */       this.removeMe = true;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean getRemoveMe() {
/* 117 */     return this.removeMe;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setUseGlow(boolean useGlow) {
/* 122 */     this.useGlow = useGlow;
/*     */   }
/*     */ 
/*     */   
/*     */   public short getPlonkId() {
/* 127 */     return this.plonkId;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\Plonk.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */