/*     */ package org.newdawn.slick.opengl.renderer;
/*     */ 
/*     */ import java.nio.DoubleBuffer;
/*     */ import java.nio.FloatBuffer;
/*     */ import org.lwjgl.BufferUtils;
/*     */ import org.lwjgl.opengl.GL11;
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
/*     */ public class VAOGLRenderer
/*     */   extends ImmediateModeOGLRenderer
/*     */ {
/*     */   private static final int TOLERANCE = 20;
/*     */   public static final int NONE = -1;
/*     */   public static final int MAX_VERTS = 5000;
/*  24 */   private int currentType = -1;
/*     */   
/*  26 */   private float[] color = new float[] { 1.0F, 1.0F, 1.0F, 1.0F };
/*     */   
/*  28 */   private float[] tex = new float[] { 0.0F, 0.0F };
/*     */ 
/*     */   
/*     */   private int vertIndex;
/*     */   
/*  33 */   private float[] verts = new float[15000];
/*     */   
/*  35 */   private float[] cols = new float[20000];
/*     */   
/*  37 */   private float[] texs = new float[15000];
/*     */ 
/*     */   
/*  40 */   private FloatBuffer vertices = BufferUtils.createFloatBuffer(15000);
/*     */   
/*  42 */   private FloatBuffer colors = BufferUtils.createFloatBuffer(20000);
/*     */   
/*  44 */   private FloatBuffer textures = BufferUtils.createFloatBuffer(10000);
/*     */ 
/*     */   
/*  47 */   private int listMode = 0;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void initDisplay(int width, int height) {
/*  53 */     super.initDisplay(width, height);
/*     */     
/*  55 */     startBuffer();
/*  56 */     GL11.glEnableClientState(32884);
/*  57 */     GL11.glEnableClientState(32888);
/*  58 */     GL11.glEnableClientState(32886);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void startBuffer() {
/*  65 */     this.vertIndex = 0;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void flushBuffer() {
/*  72 */     if (this.vertIndex < 20) {
/*  73 */       GL11.glBegin(this.currentType);
/*  74 */       for (int i = 0; i < this.vertIndex; i++) {
/*  75 */         GL11.glColor4f(this.cols[i * 4 + 0], this.cols[i * 4 + 1], this.cols[i * 4 + 2], this.cols[i * 4 + 3]);
/*  76 */         GL11.glTexCoord2f(this.texs[i * 2 + 0], this.texs[i * 2 + 1]);
/*  77 */         GL11.glVertex3f(this.verts[i * 3 + 0], this.verts[i * 3 + 1], this.verts[i * 3 + 2]);
/*     */       } 
/*  79 */       GL11.glEnd();
/*  80 */       this.currentType = -1;
/*     */       return;
/*     */     } 
/*  83 */     this.vertices.clear();
/*  84 */     this.colors.clear();
/*  85 */     this.textures.clear();
/*     */     
/*  87 */     this.vertices.put(this.verts, 0, this.vertIndex * 3);
/*  88 */     this.colors.put(this.cols, 0, this.vertIndex * 4);
/*  89 */     this.textures.put(this.texs, 0, this.vertIndex * 2);
/*     */     
/*  91 */     this.vertices.flip();
/*  92 */     this.colors.flip();
/*  93 */     this.textures.flip();
/*     */     
/*  95 */     GL11.glVertexPointer(3, 0, this.vertices);
/*  96 */     GL11.glColorPointer(4, 0, this.colors);
/*  97 */     GL11.glTexCoordPointer(2, 0, this.textures);
/*     */     
/*  99 */     GL11.glDrawArrays(this.currentType, 0, this.vertIndex);
/* 100 */     this.currentType = -1;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void applyBuffer() {
/* 107 */     if (this.listMode > 0) {
/*     */       return;
/*     */     }
/*     */     
/* 111 */     if (this.vertIndex != 0) {
/* 112 */       flushBuffer();
/* 113 */       startBuffer();
/*     */     } 
/*     */     
/* 116 */     super.glColor4f(this.color[0], this.color[1], this.color[2], this.color[3]);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void flush() {
/* 123 */     super.flush();
/*     */     
/* 125 */     applyBuffer();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void glBegin(int geomType) {
/* 132 */     if (this.listMode > 0) {
/* 133 */       super.glBegin(geomType);
/*     */       
/*     */       return;
/*     */     } 
/* 137 */     if (this.currentType != geomType) {
/* 138 */       applyBuffer();
/* 139 */       this.currentType = geomType;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void glColor4f(float r, float g, float b, float a) {
/* 147 */     this.color[0] = r;
/* 148 */     this.color[1] = g;
/* 149 */     this.color[2] = b;
/* 150 */     this.color[3] = a;
/*     */     
/* 152 */     if (this.listMode > 0) {
/* 153 */       super.glColor4f(r, g, b, a);
/*     */       return;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void glEnd() {
/* 162 */     if (this.listMode > 0) {
/* 163 */       super.glEnd();
/*     */       return;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void glTexCoord2f(float u, float v) {
/* 172 */     if (this.listMode > 0) {
/* 173 */       super.glTexCoord2f(u, v);
/*     */       
/*     */       return;
/*     */     } 
/* 177 */     this.tex[0] = u;
/* 178 */     this.tex[1] = v;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void glVertex2f(float x, float y) {
/* 185 */     if (this.listMode > 0) {
/* 186 */       super.glVertex2f(x, y);
/*     */       
/*     */       return;
/*     */     } 
/* 190 */     glVertex3f(x, y, 0.0F);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void glVertex3f(float x, float y, float z) {
/* 197 */     if (this.listMode > 0) {
/* 198 */       super.glVertex3f(x, y, z);
/*     */       
/*     */       return;
/*     */     } 
/* 202 */     this.verts[this.vertIndex * 3 + 0] = x;
/* 203 */     this.verts[this.vertIndex * 3 + 1] = y;
/* 204 */     this.verts[this.vertIndex * 3 + 2] = z;
/* 205 */     this.cols[this.vertIndex * 4 + 0] = this.color[0];
/* 206 */     this.cols[this.vertIndex * 4 + 1] = this.color[1];
/* 207 */     this.cols[this.vertIndex * 4 + 2] = this.color[2];
/* 208 */     this.cols[this.vertIndex * 4 + 3] = this.color[3];
/* 209 */     this.texs[this.vertIndex * 2 + 0] = this.tex[0];
/* 210 */     this.texs[this.vertIndex * 2 + 1] = this.tex[1];
/* 211 */     this.vertIndex++;
/*     */     
/* 213 */     if (this.vertIndex > 4950 && 
/* 214 */       isSplittable(this.vertIndex, this.currentType)) {
/* 215 */       int type = this.currentType;
/* 216 */       applyBuffer();
/* 217 */       this.currentType = type;
/*     */     } 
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
/*     */   private boolean isSplittable(int count, int type) {
/* 230 */     switch (type) {
/*     */       case 7:
/* 232 */         return (count % 4 == 0);
/*     */       case 4:
/* 234 */         return (count % 3 == 0);
/*     */       case 6913:
/* 236 */         return (count % 2 == 0);
/*     */     } 
/*     */     
/* 239 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void glBindTexture(int target, int id) {
/* 246 */     applyBuffer();
/* 247 */     super.glBindTexture(target, id);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void glBlendFunc(int src, int dest) {
/* 254 */     applyBuffer();
/* 255 */     super.glBlendFunc(src, dest);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void glCallList(int id) {
/* 262 */     applyBuffer();
/* 263 */     super.glCallList(id);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void glClear(int value) {
/* 270 */     applyBuffer();
/* 271 */     super.glClear(value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void glClipPlane(int plane, DoubleBuffer buffer) {
/* 278 */     applyBuffer();
/* 279 */     super.glClipPlane(plane, buffer);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void glColorMask(boolean red, boolean green, boolean blue, boolean alpha) {
/* 286 */     applyBuffer();
/* 287 */     super.glColorMask(red, green, blue, alpha);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void glDisable(int item) {
/* 294 */     applyBuffer();
/* 295 */     super.glDisable(item);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void glEnable(int item) {
/* 302 */     applyBuffer();
/* 303 */     super.glEnable(item);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void glLineWidth(float width) {
/* 310 */     applyBuffer();
/* 311 */     super.glLineWidth(width);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void glPointSize(float size) {
/* 318 */     applyBuffer();
/* 319 */     super.glPointSize(size);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void glPopMatrix() {
/* 326 */     applyBuffer();
/* 327 */     super.glPopMatrix();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void glPushMatrix() {
/* 334 */     applyBuffer();
/* 335 */     super.glPushMatrix();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void glRotatef(float angle, float x, float y, float z) {
/* 342 */     applyBuffer();
/* 343 */     super.glRotatef(angle, x, y, z);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void glScalef(float x, float y, float z) {
/* 350 */     applyBuffer();
/* 351 */     super.glScalef(x, y, z);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void glScissor(int x, int y, int width, int height) {
/* 358 */     applyBuffer();
/* 359 */     super.glScissor(x, y, width, height);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void glTexEnvi(int target, int mode, int value) {
/* 366 */     applyBuffer();
/* 367 */     super.glTexEnvi(target, mode, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void glTranslatef(float x, float y, float z) {
/* 374 */     applyBuffer();
/* 375 */     super.glTranslatef(x, y, z);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void glEndList() {
/* 382 */     this.listMode--;
/* 383 */     super.glEndList();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void glNewList(int id, int option) {
/* 390 */     this.listMode++;
/* 391 */     super.glNewList(id, option);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float[] getCurrentColor() {
/* 398 */     return this.color;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\newdawn\slick\opengl\renderer\VAOGLRenderer.class
 * Java compiler version: 4 (48.0)
 * JD-Core Version:       1.1.3
 */