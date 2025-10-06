/*     */ package org.newdawn.slick.opengl.renderer;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class QuadBasedLineStripRenderer
/*     */   implements LineStripRenderer
/*     */ {
/*  12 */   private static SGL GL = Renderer.get();
/*     */ 
/*     */   
/*  15 */   public static int MAX_POINTS = 10000;
/*     */   
/*     */   private boolean antialias;
/*     */   
/*  19 */   private float width = 1.0F;
/*     */ 
/*     */   
/*     */   private float[] points;
/*     */   
/*     */   private float[] colours;
/*     */   
/*     */   private int pts;
/*     */   
/*     */   private int cpt;
/*     */   
/*  30 */   private DefaultLineStripRenderer def = new DefaultLineStripRenderer();
/*     */ 
/*     */   
/*     */   private boolean renderHalf;
/*     */ 
/*     */ 
/*     */   
/*     */   public QuadBasedLineStripRenderer() {
/*  38 */     this.points = new float[MAX_POINTS * 2];
/*  39 */     this.colours = new float[MAX_POINTS * 4];
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void start() {
/*  46 */     if (this.width == 1.0F) {
/*  47 */       this.def.start();
/*     */       
/*     */       return;
/*     */     } 
/*  51 */     this.pts = 0;
/*  52 */     this.cpt = 0;
/*  53 */     GL.flush();
/*     */     
/*  55 */     float[] col = GL.getCurrentColor();
/*  56 */     color(col[0], col[1], col[2], col[3]);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void end() {
/*  63 */     if (this.width == 1.0F) {
/*  64 */       this.def.end();
/*     */       
/*     */       return;
/*     */     } 
/*  68 */     renderLines(this.points, this.pts);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void vertex(float x, float y) {
/*  75 */     if (this.width == 1.0F) {
/*  76 */       this.def.vertex(x, y);
/*     */       
/*     */       return;
/*     */     } 
/*  80 */     this.points[this.pts * 2] = x;
/*  81 */     this.points[this.pts * 2 + 1] = y;
/*  82 */     this.pts++;
/*     */     
/*  84 */     int index = this.pts - 1;
/*  85 */     color(this.colours[index * 4], this.colours[index * 4 + 1], this.colours[index * 4 + 2], this.colours[index * 4 + 3]);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setWidth(float width) {
/*  92 */     this.width = width;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setAntiAlias(boolean antialias) {
/*  99 */     this.def.setAntiAlias(true);
/*     */     
/* 101 */     this.antialias = antialias;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void renderLines(float[] points, int count) {
/* 111 */     if (this.antialias) {
/* 112 */       this.renderHalf = true;
/* 113 */       renderLinesImpl(points, count, this.width + 1.0F);
/*     */     } 
/*     */     
/* 116 */     this.renderHalf = false;
/* 117 */     renderLinesImpl(points, count, this.width);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void renderLinesImpl(float[] points, int count, float w) {
/* 128 */     float width = w / 2.0F;
/* 129 */     GL.glBegin(7);
/*     */     
/* 131 */     float lastx1 = 0.0F;
/* 132 */     float lasty1 = 0.0F;
/* 133 */     float lastx2 = 0.0F;
/* 134 */     float lasty2 = 0.0F;
/*     */     
/* 136 */     for (int i = 0; i < count + 1; i++) {
/* 137 */       int current = i;
/* 138 */       int next = i + 1;
/* 139 */       int prev = i - 1;
/* 140 */       if (prev < 0) {
/* 141 */         prev += count;
/*     */       }
/* 143 */       if (next >= count) {
/* 144 */         next -= count;
/*     */       }
/* 146 */       if (current >= count) {
/* 147 */         current -= count;
/*     */       }
/*     */       
/* 150 */       float x1 = points[current * 2];
/* 151 */       float y1 = points[current * 2 + 1];
/* 152 */       float x2 = points[next * 2];
/* 153 */       float y2 = points[next * 2 + 1];
/*     */ 
/*     */       
/* 156 */       float dx = x2 - x1;
/* 157 */       float dy = y2 - y1;
/*     */       
/* 159 */       if (dx != 0.0F || dy != 0.0F) {
/*     */ 
/*     */ 
/*     */         
/* 163 */         float d2 = dx * dx + dy * dy;
/* 164 */         float d = (float)Math.sqrt(d2);
/* 165 */         dx *= width;
/* 166 */         dy *= width;
/* 167 */         dx /= d;
/* 168 */         dy /= d;
/*     */         
/* 170 */         float tx = dy;
/* 171 */         float ty = -dx;
/*     */         
/* 173 */         if (i != 0) {
/* 174 */           bindColor(prev);
/* 175 */           GL.glVertex3f(lastx1, lasty1, 0.0F);
/* 176 */           GL.glVertex3f(lastx2, lasty2, 0.0F);
/* 177 */           bindColor(current);
/* 178 */           GL.glVertex3f(x1 + tx, y1 + ty, 0.0F);
/* 179 */           GL.glVertex3f(x1 - tx, y1 - ty, 0.0F);
/*     */         } 
/*     */         
/* 182 */         lastx1 = x2 - tx;
/* 183 */         lasty1 = y2 - ty;
/* 184 */         lastx2 = x2 + tx;
/* 185 */         lasty2 = y2 + ty;
/*     */         
/* 187 */         if (i < count - 1) {
/* 188 */           bindColor(current);
/* 189 */           GL.glVertex3f(x1 + tx, y1 + ty, 0.0F);
/* 190 */           GL.glVertex3f(x1 - tx, y1 - ty, 0.0F);
/* 191 */           bindColor(next);
/* 192 */           GL.glVertex3f(x2 - tx, y2 - ty, 0.0F);
/* 193 */           GL.glVertex3f(x2 + tx, y2 + ty, 0.0F);
/*     */         } 
/*     */       } 
/*     */     } 
/* 197 */     GL.glEnd();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void bindColor(int index) {
/* 206 */     if (index < this.cpt) {
/* 207 */       if (this.renderHalf) {
/* 208 */         GL.glColor4f(this.colours[index * 4] * 0.5F, this.colours[index * 4 + 1] * 0.5F, this.colours[index * 4 + 2] * 0.5F, this.colours[index * 4 + 3] * 0.5F);
/*     */       } else {
/*     */         
/* 211 */         GL.glColor4f(this.colours[index * 4], this.colours[index * 4 + 1], this.colours[index * 4 + 2], this.colours[index * 4 + 3]);
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void color(float r, float g, float b, float a) {
/* 221 */     if (this.width == 1.0F) {
/* 222 */       this.def.color(r, g, b, a);
/*     */       
/*     */       return;
/*     */     } 
/* 226 */     this.colours[this.pts * 4] = r;
/* 227 */     this.colours[this.pts * 4 + 1] = g;
/* 228 */     this.colours[this.pts * 4 + 2] = b;
/* 229 */     this.colours[this.pts * 4 + 3] = a;
/* 230 */     this.cpt++;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\newdawn\slick\opengl\renderer\QuadBasedLineStripRenderer.class
 * Java compiler version: 4 (48.0)
 * JD-Core Version:       1.1.3
 */