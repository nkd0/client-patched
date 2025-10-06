/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.renderer.PickData;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class WButton
/*     */   extends FlexComponent
/*     */   implements Comparable<Object>
/*     */ {
/*     */   String label;
/*     */   private final int hPadding;
/*     */   private final int vPadding;
/*     */   private boolean isClosing;
/*     */   boolean isCloseHovered;
/*     */   boolean isDown;
/*  22 */   private ButtonListener buttonListener = null;
/*  23 */   float rText = 1.0F;
/*  24 */   float gText = 1.0F;
/*  25 */   float bText = 1.0F;
/*     */ 
/*     */   
/*     */   private boolean enabled = true;
/*     */ 
/*     */   
/*     */   boolean hoverMode = false;
/*     */ 
/*     */   
/*     */   boolean hovered = false;
/*     */   
/*     */   private boolean needsConfirm = false;
/*     */   
/*     */   private String confirmMessage;
/*     */   
/*     */   private String confirmQuestion;
/*     */   
/*     */   private static final int TPOS_TILING_H = 61;
/*     */   
/*     */   private static final int TEX_HEIGHT = 16;
/*     */   
/*     */   private String hoverString;
/*     */ 
/*     */   
/*     */   WButton(String aLabel) {
/*  50 */     this(aLabel, 1, 0);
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
/*     */   WButton(String aLabel, int hPadding, int vPadding) {
/*  65 */     super("Button with label " + aLabel);
/*  66 */     this.hPadding = hPadding;
/*  67 */     this.vPadding = vPadding;
/*  68 */     setLabel(aLabel);
/*  69 */     this.sizeFlags = 2;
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
/*     */   WButton(String aLabel, ButtonListener abuttonListener, int hPadding, int vPadding) {
/*  86 */     this(aLabel, hPadding, vPadding);
/*  87 */     setButtonListener(abuttonListener);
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
/*     */   WButton(String aLabel, ButtonListener abuttonListener) {
/* 100 */     this(aLabel, abuttonListener, 1, 0);
/*     */   }
/*     */ 
/*     */   
/*     */   WButton(String aLabel, ButtonListener abuttonListener, String confirmQuestion) {
/* 105 */     this(aLabel, abuttonListener, "", confirmQuestion);
/*     */   }
/*     */ 
/*     */   
/*     */   WButton(String aLabel, ButtonListener abuttonListener, String confirmMessage, String confirmQuestion) {
/* 110 */     this(aLabel, abuttonListener, 1, 0);
/* 111 */     this.confirmMessage = confirmMessage;
/* 112 */     this.confirmQuestion = confirmQuestion;
/* 113 */     this.needsConfirm = true;
/*     */   }
/*     */ 
/*     */   
/*     */   void setLabel(String aLabel) {
/* 118 */     setLabel(aLabel, true);
/*     */   }
/*     */ 
/*     */   
/*     */   void setLabel(String aLabel, boolean resize) {
/* 123 */     this.label = aLabel;
/* 124 */     if (resize) {
/* 125 */       setSize(this.text.getWidth(this.label) + 8 + 2 * this.hPadding, this.text.getHeight() + 2 * this.vPadding);
/*     */     }
/*     */   }
/*     */   
/*     */   void setLabelOnlySize(String label) {
/* 130 */     setSize(this.text.getWidth(label) + 8 + 2 * this.hPadding, this.text.getHeight() + 2 * this.vPadding);
/*     */   }
/*     */ 
/*     */   
/*     */   String getLabel() {
/* 135 */     return this.label;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   final void setButtonListener(ButtonListener abuttonListener) {
/* 144 */     this.buttonListener = abuttonListener;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   final void setDown(boolean down) {
/* 153 */     this.isDown = down;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void renderComponent(Queue queue, float alpha) {
/* 159 */     if (!this.hoverMode || this.hovered) {
/*     */       
/* 161 */       float r2 = this.r;
/* 162 */       float g2 = this.g;
/* 163 */       float b2 = this.b;
/* 164 */       if (!this.enabled) {
/*     */         
/* 166 */         r2 /= 2.0F;
/* 167 */         g2 /= 2.0F;
/* 168 */         b2 /= 2.0F;
/*     */       } 
/* 170 */       int i = ((this.isCloseHovered || this.isDown) && this.enabled) ? 16 : 0;
/*     */ 
/*     */       
/* 173 */       drawTexture(queue, (Texture)panelTexture, r2, g2, b2, 1.0F, this.x, this.y, 8, this.height, 64, 16 + i, 8, 16);
/*     */ 
/*     */       
/* 176 */       drawTexture(queue, (Texture)panelTexture, r2, g2, b2, 1.0F, this.x + this.width - 8, this.y, 8, this.height, 88, 16 + i, 8, 16);
/*     */ 
/*     */       
/* 179 */       if (this.width > 16)
/*     */       {
/* 181 */         drawTexTilingH(queue, (Texture)panelTextureTilingH, r2, g2, b2, 1.0F, this.x + 8, this.y, this.width - 16, this.height, 61 + i, 16);
/*     */       }
/*     */     } 
/*     */     
/* 185 */     int yo = ((this.isCloseHovered || this.isDown) && this.enabled) ? 1 : 0;
/* 186 */     float c = ((this.isCloseHovered || this.isDown) && this.enabled) ? 0.8F : 1.0F;
/* 187 */     this.text.moveTo(this.x + 2 + this.hPadding / 2 + this.width / 2 - this.text.getWidth(this.label) / 2, this.y + this.height / 2 + this.text.getHeight() / 2 + yo + this.vPadding / 2);
/* 188 */     this.text.paint(queue, this.label, this.rText * c, this.gText * c, this.bText * c, 1.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   final void setTextColor(float r, float g, float b) {
/* 193 */     this.rText = r;
/* 194 */     this.gText = g;
/* 195 */     this.bText = b;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void leftPressed(int xMouse, int yMouse, int clickCount) {
/* 201 */     if (this.enabled && yMouse >= this.y && yMouse < this.y + this.height && xMouse >= this.x && xMouse < this.x + this.width) {
/*     */       
/* 203 */       this.isClosing = true;
/* 204 */       this.isCloseHovered = true;
/*     */       
/* 206 */       if (this.buttonListener != null) {
/* 207 */         this.buttonListener.buttonPressed(this);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void mouseDragged(int xMouse, int yMouse) {
/* 214 */     if (this.isClosing)
/*     */     {
/* 216 */       if (yMouse >= this.y && yMouse < this.y + this.height && xMouse >= this.x && xMouse < this.x + this.width) {
/* 217 */         this.isCloseHovered = true;
/*     */       } else {
/* 219 */         this.isCloseHovered = false;
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected final void leftReleased(int xMouse, int yMouse) {
/* 226 */     if (this.isClosing) {
/*     */       
/* 228 */       if (this.isCloseHovered && this.buttonListener != null) {
/* 229 */         this.buttonListener.buttonClicked(this);
/*     */       }
/* 231 */       this.isClosing = false;
/* 232 */       this.isCloseHovered = false;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   final boolean isDown() {
/* 238 */     return this.isDown;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void mouseExited() {
/* 244 */     this.hovered = false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void mouseMoved(int xMouse, int yMouse) {
/* 250 */     this.hovered = true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected final int getMouseCursor(int mousePos, int mousePos2) {
/* 256 */     return 1;
/*     */   }
/*     */ 
/*     */   
/*     */   final boolean isEnabled() {
/* 261 */     return this.enabled;
/*     */   }
/*     */ 
/*     */   
/*     */   final void setEnabled(boolean enabled) {
/* 266 */     this.enabled = enabled;
/*     */   }
/*     */ 
/*     */   
/*     */   final void setConfirm(boolean confirm) {
/* 271 */     this.needsConfirm = confirm;
/*     */   }
/*     */ 
/*     */   
/*     */   final void setConfirmMessage(String message) {
/* 276 */     this.confirmMessage = message;
/*     */   }
/*     */ 
/*     */   
/*     */   final void setConfirmQuestion(String question) {
/* 281 */     this.confirmQuestion = question;
/* 282 */     this.needsConfirm = true;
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
/*     */   public void pick(PickData pickData, int xMouse, int yMouse) {
/* 294 */     if (this.hoverString != null)
/*     */     {
/* 296 */       pickData.addText(this.hoverString);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void setHoverString(String description) {
/* 302 */     this.hoverString = description;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getHoverString() {
/* 307 */     return this.hoverString;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean needsConfirmation() {
/* 312 */     return this.needsConfirm;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getConfirmMessage() {
/* 317 */     return this.confirmMessage;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getConfirmQuestion() {
/* 322 */     return this.confirmQuestion;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int compareTo(Object object) {
/* 328 */     if (object instanceof WButton) {
/* 329 */       return this.label.compareTo(((WButton)object).label);
/*     */     }
/* 331 */     return -1;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\WButton.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */