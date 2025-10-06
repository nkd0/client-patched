/*     */ package com.wurmonline.client.renderer.gui.text;
/*     */ 
/*     */ import com.wurmonline.client.renderer.Matrix;
/*     */ import com.wurmonline.client.renderer.backend.Primitive;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.backend.VertexBuffer;
/*     */ import com.wurmonline.client.renderer.gui.HeadsUpDisplay;
/*     */ import com.wurmonline.client.renderer.gui.Renderer;
/*     */ import java.awt.Font;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class SimpleTextFont
/*     */   extends TextFont
/*     */ {
/*     */   private final FontTexture ft;
/*     */   private final GuiTextFont compatFont;
/*     */   private int defaultX;
/*     */   private int defaultY;
/*     */   private final Matrix modelMatrix;
/*     */   private final float[] localVertex;
/*     */   
/*     */   SimpleTextFont(Font f, boolean enhanced) {
/*  41 */     this.ft = new FontTexture(f, enhanced);
/*  42 */     this.compatFont = new GuiTextFont(f);
/*  43 */     this.modelMatrix = new Matrix();
/*  44 */     this.modelMatrix.identity();
/*  45 */     this.localVertex = new float[5];
/*     */   }
/*     */ 
/*     */   
/*     */   public int drawString(Queue queue, String s, int x, int y, float r, float g, float b, float a) {
/*  50 */     if (!this.ft.texturesLoaded()) {
/*  51 */       this.ft.init();
/*     */     }
/*  53 */     Primitive p = queue.reservePrimitive();
/*     */     
/*  55 */     p.copyStateFrom(Renderer.stateAlphaBlend);
/*     */     
/*  57 */     p.texture[0] = this.ft.getTexture();
/*  58 */     p.texture[1] = null;
/*     */     
/*  60 */     p.texenv[0] = Primitive.TexEnv.MODULATE;
/*     */     
/*  62 */     p.num = 2;
/*  63 */     p.offset = 0;
/*  64 */     p.type = Primitive.Type.TRIANGLES;
/*  65 */     p.num = 0;
/*     */     
/*  67 */     p.index = null;
/*  68 */     p.program = null;
/*  69 */     p.lightManager = null;
/*     */     
/*  71 */     p.setColor(r, g, b, a);
/*     */     
/*  73 */     p.vertex = VertexBuffer.create(VertexBuffer.Usage.GUI, s.length() * 6, true, false, false, false, false, 2, 0, false, false);
/*  74 */     FloatBuffer vertex = p.vertex.lock();
/*     */ 
/*     */ 
/*     */     
/*  78 */     int totalWidth = 0;
/*  79 */     for (int i = 0; i < s.length(); i++) {
/*     */       
/*  81 */       char currentChar = s.charAt(i);
/*  82 */       FontTexture.CharDetails cd = this.ft.getCharDetails(currentChar);
/*     */       
/*  84 */       if (cd != null) {
/*     */         
/*  86 */         drawQuad(vertex, totalWidth, 0.0F, cd);
/*  87 */         totalWidth += cd.width;
/*  88 */         p.num += 2;
/*     */       
/*     */       }
/*     */       else {
/*     */         
/*  93 */         this.compatFont.moveTo(x + totalWidth, y + this.ft.getAscent());
/*  94 */         String str = s.substring(i, i + 1);
/*  95 */         this.compatFont.paint(queue, str);
/*  96 */         totalWidth += this.compatFont.getWidth(str);
/*     */       } 
/*     */     } 
/*     */     
/* 100 */     p.vertex.unlock();
/* 101 */     if (p.num > 0) {
/*     */       
/* 103 */       p.clipRect = HeadsUpDisplay.scissor.getCurrent();
/* 104 */       p.destroyBuffers = true;
/*     */       
/* 106 */       this.modelMatrix.setTranslation(x, y, 0.0F);
/* 107 */       queue.queue(p, this.modelMatrix);
/*     */     }
/*     */     else {
/*     */       
/* 111 */       p.vertex.delete();
/* 112 */       p.vertex = null;
/*     */     } 
/*     */     
/* 115 */     return totalWidth;
/*     */   }
/*     */ 
/*     */   
/*     */   private void drawQuad(FloatBuffer vertex, float drawX, float drawY, FontTexture.CharDetails cd) {
/* 120 */     this.localVertex[0] = drawX; this.localVertex[1] = drawY; this.localVertex[2] = 0.0F;
/* 121 */     this.localVertex[3] = cd.u0; this.localVertex[4] = cd.v0;
/* 122 */     vertex.put(this.localVertex);
/*     */     
/* 124 */     this.localVertex[0] = drawX; this.localVertex[1] = drawY + cd.height; this.localVertex[2] = 0.0F;
/* 125 */     this.localVertex[3] = cd.u0; this.localVertex[4] = cd.v1;
/* 126 */     vertex.put(this.localVertex);
/*     */     
/* 128 */     this.localVertex[0] = drawX + cd.width; this.localVertex[1] = drawY + cd.height; this.localVertex[2] = 0.0F;
/* 129 */     this.localVertex[3] = cd.u1; this.localVertex[4] = cd.v1;
/* 130 */     vertex.put(this.localVertex);
/*     */     
/* 132 */     vertex.put(this.localVertex);
/*     */     
/* 134 */     this.localVertex[0] = drawX + cd.width; this.localVertex[1] = drawY; this.localVertex[2] = 0.0F;
/* 135 */     this.localVertex[3] = cd.u1; this.localVertex[4] = cd.v0;
/* 136 */     vertex.put(this.localVertex);
/*     */     
/* 138 */     this.localVertex[0] = drawX; this.localVertex[1] = drawY; this.localVertex[2] = 0.0F;
/* 139 */     this.localVertex[3] = cd.u0; this.localVertex[4] = cd.v0;
/* 140 */     vertex.put(this.localVertex);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void moveTo(int x, int y) {
/* 146 */     this.defaultX = x;
/* 147 */     this.defaultY = y - getHeight();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int paint(Queue queue, String s, float r, float g, float b, float a) {
/* 153 */     return drawString(queue, s, this.defaultX, this.defaultY, r, g, b, a);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getHeight() {
/* 159 */     return this.ft.getMaxHeight();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getDescent() {
/* 165 */     return this.ft.getDescent();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getAscent() {
/* 171 */     return this.ft.getAscent();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getLeading() {
/* 177 */     return this.ft.getLeading();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getWidth(String s) {
/* 183 */     return this.ft.getWidth(s);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getWidth(char[] data, int off, int len) {
/* 189 */     return this.ft.getWidth(data, off, len);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\text\SimpleTextFont.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */