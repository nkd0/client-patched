/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ 
/*     */ 
/*     */ public class ConfirmWindow
/*     */   extends WWindow
/*     */   implements ButtonListener
/*     */ {
/*     */   private static final int L_BORDER = 12;
/*     */   private static final int T_BORDER = 13;
/*     */   private static final int B_BORDER = 16;
/*     */   private static final int R_BORDER = 16;
/*  15 */   final WurmBorderPanel borderPanel = new WurmBorderPanel("Confirm window main panel");
/*     */   
/*     */   private ConfirmListener callee;
/*     */   
/*     */   private final WButton yesButton;
/*     */   private final WButton noButton;
/*     */   
/*     */   ConfirmWindow(ConfirmListener from, String confirmMessage, String confirmQuestion) {
/*  23 */     this(from, confirmMessage, confirmQuestion, 0, 0);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   ConfirmWindow(ConfirmListener from, String confirmMessage, String confirmQuestion, int x, int y) {
/*  29 */     super("Confirm window");
/*  30 */     hud.addDynamicComponent(this);
/*  31 */     this.callee = from;
/*  32 */     setTitle("Are you sure?");
/*     */     
/*  34 */     this.resizable = false;
/*  35 */     this.closeable = false;
/*     */     
/*  37 */     WurmTextPanel msgPanel = new WurmTextPanel(false);
/*  38 */     msgPanel.addLine("  " + confirmMessage);
/*  39 */     msgPanel.newLineInset = "";
/*     */     
/*  41 */     WurmTextPanel textPanel = new WurmTextPanel(false);
/*  42 */     textPanel.addLine("  " + confirmQuestion);
/*  43 */     textPanel.newLineInset = "";
/*     */     
/*  45 */     this.yesButton = new WButton("Yes", this);
/*  46 */     this.noButton = new WButton("No", this);
/*  47 */     WurmPanel spacer = new WurmPanel(16, this.yesButton.height + 16, false);
/*     */     
/*  49 */     WurmArrayPanel<FlexComponent> array = new WurmArrayPanel<>(1, this.yesButton.width + spacer.width + this.noButton.width, spacer.height);
/*     */     
/*  51 */     array.addComponent(this.yesButton);
/*  52 */     array.addComponent(spacer);
/*  53 */     array.addComponent(this.noButton);
/*     */     
/*  55 */     WurmDecorator buttonPanel = new WurmDecorator(array);
/*  56 */     buttonPanel.align = 3;
/*  57 */     buttonPanel.pack();
/*     */     
/*  59 */     if (confirmMessage.length() > 0)
/*  60 */       this.borderPanel.setComponent(msgPanel, 0); 
/*  61 */     this.borderPanel.setComponent(textPanel, 4);
/*  62 */     this.borderPanel.setComponent(buttonPanel, 2);
/*     */     
/*  64 */     setComponent(this.borderPanel);
/*  65 */     setColor(0.5F, 0.5F, 0.5F);
/*     */     
/*  67 */     int gap = 32;
/*  68 */     if (confirmMessage.length() > 0) {
/*  69 */       gap += 16;
/*     */     }
/*  71 */     int newWidth = Math.max(this.text.getWidth(confirmMessage), this.text.getWidth(confirmQuestion));
/*  72 */     setSize(newWidth + 32, 3 * this.yesButton.height + gap);
/*     */     
/*  74 */     int newX = x;
/*  75 */     int newY = y;
/*  76 */     if (x == 0 && y == 0) {
/*     */ 
/*     */       
/*  79 */       newX = ((WurmComponent)from).x + ((WurmComponent)from).width / 2 - this.width / 2;
/*  80 */       newY = ((WurmComponent)from).y + ((WurmComponent)from).height / 2 - this.height / 2;
/*     */     } 
/*  82 */     setPosition(newX, newY);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void renderComponent(Queue queue, float alpha) {
/*  88 */     renderBackground(queue);
/*     */     
/*  90 */     super.renderComponent(queue, alpha);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void renderBackground(Queue queue) {
/*  97 */     int topY = this.borderPanel.y - 8;
/*  98 */     int bottomY = this.borderPanel.y + this.borderPanel.height + 8;
/*  99 */     int bHeight = bottomY - topY;
/*     */     
/* 101 */     drawTexTilingH(queue, (Texture)panelTextureTilingH, this.r, this.g, this.b, 1.0F, this.x + 12, topY, this.width - 12 - 16, 13, 128, 13);
/* 102 */     drawTexTilingH(queue, (Texture)panelTextureTilingH, this.r, this.g, this.b, 1.0F, this.x + 12, bottomY - 16, this.width - 12 - 16, 16, 141, 16);
/*     */ 
/*     */     
/* 105 */     drawTexTilingV(queue, (Texture)panelTextureTilingV, this.r, this.g, this.b, 1.0F, this.x, topY + 13, 12, bHeight - 13 - 16, 32, 12);
/* 106 */     drawTexTilingV(queue, (Texture)panelTextureTilingV, this.r, this.g, this.b, 1.0F, this.x + this.width - 16, topY + 13, 16, bHeight - 13 - 16, 44, 16);
/*     */ 
/*     */     
/* 109 */     drawTexture(queue, (Texture)panelTexture, this.r, this.g, this.b, 1.0F, this.x, topY, 12, 13, 4, 19, 12, 13);
/* 110 */     drawTexture(queue, (Texture)panelTexture, this.r, this.g, this.b, 1.0F, this.x + this.width - 16, topY, 16, 13, 16, 19, 16, 13);
/*     */     
/* 112 */     drawTexture(queue, (Texture)panelTexture, this.r, this.g, this.b, 1.0F, this.x, bottomY - 16, 12, 16, 4, 32, 12, 16);
/* 113 */     drawTexture(queue, (Texture)panelTexture, this.r, this.g, this.b, 1.0F, this.x + this.width - 16, bottomY - 16, 16, 16, 16, 32, 16, 16);
/*     */ 
/*     */     
/* 116 */     int wBg = this.width - 12 - 16;
/* 117 */     int hBg = bHeight - 13 - 16;
/* 118 */     float u = wBg / 64.0F;
/* 119 */     float v = hBg / 64.0F;
/* 120 */     Renderer.texturedQuadAlphaBlend(queue, (Texture)backgroundTexture2, this.r, this.g, this.b, 1.0F, (this.x + 12), (topY + 13), wBg, hBg, 0.0F, 0.0F, u, v);
/*     */   }
/*     */ 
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
/* 133 */     if (button == this.yesButton) {
/* 134 */       this.callee.confirmed();
/*     */     } else {
/* 136 */       this.callee.cancelled();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void closePressed() {
/* 142 */     this.callee.cancelled();
/*     */   }
/*     */ 
/*     */   
/*     */   public void close() {
/* 147 */     this.callee = null;
/* 148 */     hud.removeDynamicComponent(this);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\ConfirmWindow.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */