/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.renderer.Matrix;
/*     */ import com.wurmonline.client.renderer.PickData;
/*     */ import com.wurmonline.client.renderer.backend.Primitive;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.backend.RenderState;
/*     */ import com.wurmonline.client.renderer.backend.VertexBuffer;
/*     */ import java.nio.FloatBuffer;
/*     */ 
/*     */ 
/*     */ class WurmRadioButton
/*     */   extends FlexComponent
/*     */ {
/*     */   private String label;
/*     */   boolean checked = false;
/*     */   boolean enabled = true;
/*     */   final boolean hidden;
/*     */   private final RadioButtonGroup radioButtonGroup;
/*     */   String id;
/*     */   private final VertexBuffer vbo;
/*     */   private final Matrix modelMatrix;
/*     */   private String hoverString;
/*     */   private float textR;
/*     */   private float textG;
/*     */   private float textB;
/*     */   
/*     */   WurmRadioButton(String label, RadioButtonGroup radioButtonGroup) {
/*  29 */     this(label, radioButtonGroup, 1.0F, 1.0F, 1.0F, false);
/*     */   }
/*     */ 
/*     */   
/*     */   WurmRadioButton(String label, RadioButtonGroup radioButtonGroup, boolean hidden) {
/*  34 */     this(label, radioButtonGroup, 1.0F, 1.0F, 1.0F, hidden);
/*     */   }
/*     */ 
/*     */   
/*     */   WurmRadioButton(String label, RadioButtonGroup radioButtonGroup, float r, float g, float b) {
/*  39 */     this(label, radioButtonGroup, r, g, b, false);
/*     */   }
/*     */ 
/*     */   
/*     */   WurmRadioButton(String label, RadioButtonGroup radioButtonGroup, float r, float g, float b, boolean hidden) {
/*  44 */     super("Radio " + label);
/*  45 */     this.label = label;
/*  46 */     this.hidden = hidden;
/*  47 */     if (this.hidden) {
/*  48 */       setSize(0, 0);
/*     */     } else {
/*  50 */       setSize(this.text.getWidth(label) + 16, this.text.getHeight() + 1);
/*  51 */     }  this.radioButtonGroup = radioButtonGroup;
/*     */     
/*  53 */     this.textR = r;
/*  54 */     this.textG = g;
/*  55 */     this.textB = b;
/*     */     
/*  57 */     this.modelMatrix = Matrix.createIdentity();
/*  58 */     this.vbo = VertexBuffer.create(VertexBuffer.Usage.GUI, 13, true, false, false, false, false, 0, 0, false, true);
/*  59 */     FloatBuffer vertex = this.vbo.lock();
/*     */     
/*  61 */     float c = 2.828427F;
/*     */ 
/*     */     
/*  64 */     vertex.put(8.0F); vertex.put(12.0F); vertex.put(0.0F);
/*  65 */     vertex.put(10.828427F); vertex.put(10.828427F); vertex.put(0.0F);
/*  66 */     vertex.put(12.0F); vertex.put(8.0F); vertex.put(0.0F);
/*  67 */     vertex.put(10.828427F); vertex.put(5.1715727F); vertex.put(0.0F);
/*  68 */     vertex.put(8.0F); vertex.put(4.0F); vertex.put(0.0F);
/*  69 */     vertex.put(5.1715727F); vertex.put(5.1715727F); vertex.put(0.0F);
/*  70 */     vertex.put(4.0F); vertex.put(8.0F); vertex.put(0.0F);
/*  71 */     vertex.put(5.1715727F); vertex.put(10.828427F); vertex.put(0.0F);
/*     */     
/*  73 */     vertex.put((this.x + 8)); vertex.put(11.0F); vertex.put(0.0F);
/*  74 */     vertex.put((this.x + 8 + 3)); vertex.put(8.0F); vertex.put(0.0F);
/*  75 */     vertex.put((this.x + 8)); vertex.put(5.0F); vertex.put(0.0F);
/*  76 */     vertex.put((this.x + 8 - 3)); vertex.put(8.0F); vertex.put(0.0F);
/*  77 */     vertex.put((this.x + 8)); vertex.put(11.0F); vertex.put(0.0F);
/*     */     
/*  79 */     this.vbo.unlock();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void renderComponent(Queue queue, float alpha) {
/*  86 */     if (this.hidden) {
/*     */       return;
/*     */     }
/*  89 */     Primitive p = queue.reservePrimitive();
/*     */     
/*  91 */     p.copyStateFrom(RenderState.RENDERSTATE_DEFAULT);
/*  92 */     p.setColor(0.8F, 0.8F, 0.8F, 1.0F);
/*  93 */     p.depthtest = Primitive.TestFunc.ALWAYS;
/*  94 */     p.depthwrite = false;
/*  95 */     p.texture[0] = null;
/*  96 */     p.texture[1] = null;
/*  97 */     p.texenv[0] = Primitive.TexEnv.MODULATE;
/*  98 */     p.texturematrix = null;
/*  99 */     p.program = null;
/* 100 */     p.lightManager = null;
/* 101 */     p.vertex = this.vbo;
/* 102 */     p.index = null;
/* 103 */     p.type = Primitive.Type.LINELOOP;
/* 104 */     p.num = 8;
/* 105 */     p.offset = 0;
/* 106 */     p.clipRect = HeadsUpDisplay.scissor.getCurrent();
/*     */     
/* 108 */     queue.queue(p, this.modelMatrix.setTranslation(this.x, this.y, 0.0F));
/*     */     
/* 110 */     if (this.checked) {
/*     */       
/* 112 */       p = queue.reservePrimitive();
/*     */       
/* 114 */       p.copyStateFrom(RenderState.RENDERSTATE_DEFAULT);
/* 115 */       p.setColor(0.8F, 0.8F, 0.8F, 1.0F);
/* 116 */       p.depthtest = Primitive.TestFunc.ALWAYS;
/* 117 */       p.depthwrite = false;
/* 118 */       p.texture[0] = null;
/* 119 */       p.texture[1] = null;
/* 120 */       p.texenv[0] = Primitive.TexEnv.MODULATE;
/* 121 */       p.texturematrix = null;
/* 122 */       p.program = null;
/* 123 */       p.lightManager = null;
/* 124 */       p.vertex = this.vbo;
/* 125 */       p.index = null;
/* 126 */       p.type = Primitive.Type.TRIANGLEFAN;
/* 127 */       p.num = 3;
/* 128 */       p.offset = 8;
/* 129 */       p.clipRect = HeadsUpDisplay.scissor.getCurrent();
/*     */       
/* 131 */       queue.queue(p, this.modelMatrix.setTranslation(this.x, this.y, 0.0F));
/*     */     } 
/*     */     
/* 134 */     this.text.moveTo(this.x + 16, this.y + this.text.getHeight());
/* 135 */     if (this.enabled) {
/* 136 */       this.text.paint(queue, this.label, this.textR, this.textG, this.textB, 1.0F);
/*     */     } else {
/* 138 */       this.text.paint(queue, this.label);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void leftPressed(int xMouse, int yMouse, int clickCount) {
/* 144 */     if (this.enabled && xMouse <= this.x + 16 && xMouse >= this.x && yMouse >= this.y && yMouse <= this.y + 16)
/*     */     {
/* 146 */       this.radioButtonGroup.click(this);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected int getMouseCursor(int x, int y) {
/* 154 */     if (this.enabled && x <= this.x + 16 && x >= this.x && y >= this.y && y <= this.y + 16) {
/* 155 */       return 1;
/*     */     }
/*     */     
/* 158 */     return super.getMouseCursor(x, y);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void pick(PickData pickData, int xMouse, int yMouse) {
/* 164 */     if (this.hoverString != null)
/*     */     {
/* 166 */       pickData.addText(this.hoverString);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void setHoverString(String description) {
/* 172 */     this.hoverString = description;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\WurmRadioButton.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */