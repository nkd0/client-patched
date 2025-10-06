/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.renderer.Matrix;
/*     */ import com.wurmonline.client.renderer.PickData;
/*     */ import com.wurmonline.client.renderer.backend.Primitive;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.backend.VertexBuffer;
/*     */ import java.nio.FloatBuffer;
/*     */ 
/*     */ 
/*     */ final class WCheckBox
/*     */   extends FlexComponent
/*     */   implements ConfirmListener
/*     */ {
/*     */   private String label;
/*     */   boolean checked = false;
/*     */   boolean enabled = true;
/*     */   private boolean needsConfirmOnTick = false;
/*     */   private String confirmMessageOnTick;
/*     */   private String confirmQuestionOnTick;
/*     */   private boolean needsConfirmUnTick = false;
/*     */   private String confirmMessageUnTick;
/*     */   private String confirmQuestionUnTick;
/*  24 */   private ConfirmWindow confirmWindow = null;
/*     */   private String hoverString;
/*  26 */   private float customR = 1.0F;
/*  27 */   private float customG = 1.0F;
/*  28 */   private float customB = 1.0F;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  35 */   private static final VertexBuffer vbo = VertexBuffer.create(VertexBuffer.Usage.GUI, 12, true, false, false, false, false, 0, 0, false, true); static {
/*  36 */     FloatBuffer vertex = vbo.lock();
/*     */     
/*  38 */     vertex.put(4.0F); vertex.put(0.0F); vertex.put(0.0F);
/*  39 */     vertex.put(13.0F); vertex.put(0.0F); vertex.put(0.0F);
/*     */     
/*  41 */     vertex.put(3.0F); vertex.put(8.0F); vertex.put(0.0F);
/*  42 */     vertex.put(13.0F); vertex.put(8.0F); vertex.put(0.0F);
/*     */     
/*  44 */     vertex.put(4.0F); vertex.put(0.0F); vertex.put(0.0F);
/*  45 */     vertex.put(4.0F); vertex.put(8.0F); vertex.put(0.0F);
/*     */     
/*  47 */     vertex.put(13.0F); vertex.put(0.0F); vertex.put(0.0F);
/*  48 */     vertex.put(13.0F); vertex.put(8.0F); vertex.put(0.0F);
/*     */     
/*  50 */     vertex.put(6.0F); vertex.put(2.0F); vertex.put(0.0F);
/*  51 */     vertex.put(11.0F); vertex.put(7.0F); vertex.put(0.0F);
/*     */     
/*  53 */     vertex.put(11.0F); vertex.put(2.0F); vertex.put(0.0F);
/*  54 */     vertex.put(6.0F); vertex.put(7.0F); vertex.put(0.0F);
/*     */     
/*  56 */     vbo.unlock();
/*     */   }
/*     */   private final Matrix modelMatrix;
/*     */   
/*     */   WCheckBox(String label) {
/*  61 */     super("Checkbox " + label);
/*  62 */     this.height = this.text.getHeight() + 1;
/*  63 */     setLabel(label);
/*     */     
/*  65 */     this.modelMatrix = Matrix.createIdentity();
/*     */   }
/*     */ 
/*     */   
/*     */   public void setLabel(String newLabel) {
/*  70 */     this.label = newLabel;
/*  71 */     setSize(this.text.getWidth(this.label) + 16, this.height);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void renderComponent(Queue queue, float alpha) {
/*  77 */     float colR = 0.8F;
/*  78 */     float colG = 0.8F;
/*  79 */     float colB = 0.8F;
/*     */     
/*  81 */     if (this.enabled) {
/*     */       
/*  83 */       colR = this.customR;
/*  84 */       colG = this.customG;
/*  85 */       colB = this.customB;
/*     */     } 
/*     */     
/*  88 */     Primitive prim = queue.reservePrimitive();
/*     */     
/*  90 */     prim.type = Primitive.Type.LINES;
/*  91 */     prim.num = this.checked ? 6 : 4;
/*  92 */     prim.r = colR; prim.g = colG; prim.b = colB;
/*  93 */     prim.a = 1.0F;
/*  94 */     prim.texture[1] = null; prim.texture[0] = null;
/*  95 */     prim.texenv[0] = Primitive.TexEnv.MODULATE;
/*  96 */     prim.vertex = vbo;
/*  97 */     prim.index = null;
/*  98 */     prim.clipRect = HeadsUpDisplay.scissor.getCurrent();
/*     */     
/* 100 */     int dy = (this.height - 8) / 2;
/* 101 */     this.modelMatrix.setTranslation(this.x, (this.y + dy), 0.0F);
/*     */     
/* 103 */     queue.queue(prim, this.modelMatrix);
/*     */     
/* 105 */     this.text.moveTo(this.x + this.height, this.y + this.text.getHeight());
/* 106 */     this.text.paint(queue, this.label, colR, colG, colB, 1.0F);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void leftPressed(int xMouse, int yMouse, int clickCount) {
/* 112 */     if (this.enabled && xMouse <= this.x + 16 && xMouse >= this.x && yMouse >= this.y && yMouse <= this.y + this.height)
/*     */     {
/* 114 */       if (this.needsConfirmOnTick && !this.checked) {
/* 115 */         this.confirmWindow = new ConfirmWindow(this, getConfirmMessageOnTick(), getConfirmQuestionOnTick());
/* 116 */       } else if (this.needsConfirmUnTick && this.checked) {
/* 117 */         this.confirmWindow = new ConfirmWindow(this, getConfirmMessageUnTick(), getConfirmQuestionUnTick());
/*     */       } else {
/* 119 */         this.checked = !this.checked;
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected int getMouseCursor(int x, int y) {
/* 127 */     if (this.enabled && x <= this.x + 16 && x >= this.x && y >= this.y && y <= this.y + this.height) {
/* 128 */       return 1;
/*     */     }
/*     */     
/* 131 */     return super.getMouseCursor(x, y);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void pick(PickData pickData, int xMouse, int yMouse) {
/* 137 */     if (this.hoverString != null)
/*     */     {
/* 139 */       pickData.addText(this.hoverString);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   void setCustomColor(float r, float g, float b) {
/* 145 */     this.customR = r;
/* 146 */     this.customG = g;
/* 147 */     this.customB = b;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setHoverString(String description) {
/* 152 */     this.hoverString = description;
/*     */   }
/*     */ 
/*     */   
/*     */   final void setConfirmOnTickMessage(String message) {
/* 157 */     this.confirmMessageOnTick = message;
/*     */   }
/*     */ 
/*     */   
/*     */   final void setConfirmOnTickQuestion(String question) {
/* 162 */     this.confirmQuestionOnTick = question;
/* 163 */     this.needsConfirmOnTick = true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   final void setConfirm(String messageOnTick, String questionOnTick, String messageUnTick, String questionUnTick) {
/* 169 */     this.confirmMessageOnTick = messageOnTick;
/* 170 */     this.confirmQuestionOnTick = questionOnTick;
/* 171 */     this.confirmMessageUnTick = messageUnTick;
/* 172 */     this.confirmQuestionUnTick = questionUnTick;
/* 173 */     this.needsConfirmOnTick = (questionOnTick.length() > 0);
/* 174 */     this.needsConfirmUnTick = (questionUnTick.length() > 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public String getConfirmMessageOnTick() {
/* 179 */     return this.confirmMessageOnTick;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getConfirmQuestionOnTick() {
/* 184 */     return this.confirmQuestionOnTick;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getConfirmMessageUnTick() {
/* 189 */     return this.confirmMessageUnTick;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getConfirmQuestionUnTick() {
/* 194 */     return this.confirmQuestionUnTick;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void closeConfirmWindow() {
/* 202 */     if (this.confirmWindow != null) {
/*     */       
/* 204 */       this.confirmWindow.close();
/* 205 */       this.confirmWindow = null;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void confirmed() {
/* 212 */     closeConfirmWindow();
/* 213 */     this.checked = !this.checked;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void cancelled() {
/* 219 */     closeConfirmWindow();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\WCheckBox.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */