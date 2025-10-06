/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.renderer.Matrix;
/*     */ import com.wurmonline.client.renderer.backend.Primitive;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.backend.VertexBuffer;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ import java.nio.FloatBuffer;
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
/*     */ class WurmDropDown
/*     */   extends FlexComponent
/*     */ {
/*     */   private int value;
/*     */   private final String[] options;
/*     */   private final int maxHeight;
/*     */   private static VertexBuffer vbo;
/*     */   private final Matrix matrixModel;
/*     */   private static final int TPOS_TILING_H = 109;
/*     */   private static final int TEX_HEIGHT = 16;
/*     */   private static final int TEX_WIDTH = 8;
/*     */   
/*     */   public WurmDropDown(String name, int value, String[] options) {
/*  33 */     super(name);
/*  34 */     this.value = value;
/*  35 */     this.options = options;
/*  36 */     int textWidth = (options == null || options.length == 0) ? this.text.getWidth("default input text size") : 1;
/*  37 */     if (options != null)
/*     */     {
/*  39 */       for (String option : options)
/*     */       {
/*  41 */         textWidth = Math.max(textWidth, this.text.getWidth(option));
/*     */       }
/*     */     }
/*  44 */     setSize(textWidth + 16, this.text.getHeight() + 1);
/*  45 */     this.maxHeight = this.height;
/*     */     
/*  47 */     this.matrixModel = Matrix.createIdentity();
/*  48 */     if (vbo == null) {
/*     */       
/*  50 */       vbo = VertexBuffer.create(VertexBuffer.Usage.GUI, 6, true, false, false, false, false, 0, 0, false, true);
/*  51 */       FloatBuffer vertex = vbo.lock();
/*     */       
/*  53 */       vertex.put(-10.0F); vertex.put(4.0F); vertex.put(0.0F);
/*  54 */       vertex.put(-2.0F); vertex.put(4.0F); vertex.put(0.0F);
/*     */       
/*  56 */       vertex.put(-10.0F); vertex.put(4.0F); vertex.put(0.0F);
/*  57 */       vertex.put(-6.0F); vertex.put(12.0F); vertex.put(0.0F);
/*     */       
/*  59 */       vertex.put(-2.0F); vertex.put(4.0F); vertex.put(0.0F);
/*  60 */       vertex.put(-6.0F); vertex.put(12.0F); vertex.put(0.0F);
/*     */       
/*  62 */       vbo.unlock();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void renderComponent(Queue queue, float alpha) {
/*  69 */     int yo = 32;
/*     */     
/*  71 */     drawTexture(queue, (Texture)panelTexture, this.r, this.g, this.b, 1.0F, this.x, this.y, 8, this.maxHeight, 64, 48, 8, 16);
/*     */ 
/*     */     
/*  74 */     drawTexture(queue, (Texture)panelTexture, this.r, this.g, this.b, 1.0F, this.x + this.width - 8, this.y, 8, this.maxHeight, 88, 48, 8, 16);
/*     */ 
/*     */     
/*  77 */     if (this.width > 16)
/*     */     {
/*  79 */       drawTexTilingH(queue, (Texture)panelTextureTilingH, this.r, this.g, this.b, 1.0F, this.x + 8, this.y, this.width - 16, this.maxHeight, 109, 16);
/*     */     }
/*     */ 
/*     */     
/*  83 */     this.matrixModel.setTranslation((this.x + this.width), this.y, 0.0F);
/*     */     
/*  85 */     Primitive prim = queue.reservePrimitive();
/*  86 */     prim.copyStateFrom(Renderer.stateAlphaBlend);
/*  87 */     prim.r = prim.g = prim.b = 0.8F; prim.a = 1.0F;
/*  88 */     prim.type = Primitive.Type.LINES;
/*  89 */     prim.num = 3;
/*  90 */     prim.vertex = vbo;
/*  91 */     prim.texture[0] = null;
/*  92 */     prim.clipRect = HeadsUpDisplay.scissor.getCurrent();
/*  93 */     queue.queue(prim, this.matrixModel);
/*     */     
/*  95 */     this.text.moveTo(this.x + 4, this.y + this.text.getHeight());
/*  96 */     if (this.options.length > 0) {
/*  97 */       this.text.paint(queue, this.options[this.value], 1.0F, 1.0F, 1.0F, 1.0F);
/*     */     } else {
/*  99 */       this.text.paint(queue, "<empty>", 1.0F, 1.0F, 1.0F, 1.0F);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void leftPressed(int xMouse, int yMouse, int clickCount) {
/* 105 */     if (this.options.length > 0 && xMouse <= this.x + this.width && xMouse >= this.x && yMouse >= this.y && yMouse <= this.y + this.maxHeight) {
/*     */ 
/*     */       
/* 108 */       WurmDropdownPopup popup = new WurmDropdownPopup(this, this.x, this.y + this.maxHeight, this.width, this.options, this.value);
/* 109 */       popup.setColor(1.0F, 1.0F, 1.0F);
/*     */       
/* 111 */       hud.showDropdownPopupComponent(popup);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected int getMouseCursor(int x, int y) {
/* 119 */     if (x <= this.x + this.width && x >= this.x + this.width - 16 && y >= this.y && y <= this.y + this.maxHeight) {
/* 120 */       return 1;
/*     */     }
/*     */     
/* 123 */     return super.getMouseCursor(x, y);
/*     */   }
/*     */ 
/*     */   
/*     */   void setValue(int value) {
/* 128 */     this.value = value;
/*     */   }
/*     */ 
/*     */   
/*     */   int getValue() {
/* 133 */     return this.value;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\WurmDropDown.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */