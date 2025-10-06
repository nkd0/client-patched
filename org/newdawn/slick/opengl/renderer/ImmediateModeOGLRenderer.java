/*     */ package org.newdawn.slick.opengl.renderer;
/*     */ 
/*     */ import java.nio.ByteBuffer;
/*     */ import java.nio.DoubleBuffer;
/*     */ import java.nio.FloatBuffer;
/*     */ import java.nio.IntBuffer;
/*     */ import org.lwjgl.opengl.GL11;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ImmediateModeOGLRenderer
/*     */   implements SGL
/*     */ {
/*     */   private int width;
/*     */   private int height;
/*  21 */   private float[] current = new float[] { 1.0F, 1.0F, 1.0F, 1.0F };
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void initDisplay(int width, int height) {
/*  27 */     this.width = width;
/*  28 */     this.height = height;
/*     */     
/*  30 */     String extensions = GL11.glGetString(7939);
/*     */     
/*  32 */     GL11.glEnable(3553);
/*  33 */     GL11.glShadeModel(7425);
/*  34 */     GL11.glDisable(2929);
/*  35 */     GL11.glDisable(2896);
/*     */     
/*  37 */     GL11.glClearColor(0.0F, 0.0F, 0.0F, 0.0F);
/*  38 */     GL11.glClearDepth(1.0D);
/*     */     
/*  40 */     GL11.glEnable(3042);
/*  41 */     GL11.glBlendFunc(770, 771);
/*     */     
/*  43 */     GL11.glViewport(0, 0, width, height);
/*  44 */     GL11.glMatrixMode(5888);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void enterOrtho(int xsize, int ysize) {
/*  51 */     GL11.glMatrixMode(5889);
/*  52 */     GL11.glLoadIdentity();
/*  53 */     GL11.glOrtho(0.0D, this.width, this.height, 0.0D, 1.0D, -1.0D);
/*  54 */     GL11.glMatrixMode(5888);
/*     */     
/*  56 */     GL11.glTranslatef(((this.width - xsize) / 2), ((this.height - ysize) / 2), 0.0F);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void glBegin(int geomType) {
/*  64 */     GL11.glBegin(geomType);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void glBindTexture(int target, int id) {
/*  71 */     GL11.glBindTexture(target, id);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void glBlendFunc(int src, int dest) {
/*  78 */     GL11.glBlendFunc(src, dest);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void glCallList(int id) {
/*  85 */     GL11.glCallList(id);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void glClear(int value) {
/*  92 */     GL11.glClear(value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void glClearColor(float red, float green, float blue, float alpha) {
/*  99 */     GL11.glClearColor(red, green, blue, alpha);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void glClipPlane(int plane, DoubleBuffer buffer) {
/* 106 */     GL11.glClipPlane(plane, buffer);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void glColor4f(float r, float g, float b, float a) {
/* 113 */     this.current = new float[] { r, g, b, a };
/*     */     
/* 115 */     GL11.glColor4f(r, g, b, a);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void glColorMask(boolean red, boolean green, boolean blue, boolean alpha) {
/* 122 */     GL11.glColorMask(red, green, blue, alpha);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void glCopyTexImage2D(int target, int level, int internalFormat, int x, int y, int width, int height, int border) {
/* 129 */     GL11.glCopyTexImage2D(target, level, internalFormat, x, y, width, height, border);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void glDeleteTextures(IntBuffer buffer) {
/* 136 */     GL11.glDeleteTextures(buffer);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void glDisable(int item) {
/* 143 */     GL11.glDisable(item);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void glEnable(int item) {
/* 150 */     GL11.glEnable(item);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void glEnd() {
/* 157 */     GL11.glEnd();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void glEndList() {
/* 164 */     GL11.glEndList();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int glGenLists(int count) {
/* 171 */     return GL11.glGenLists(count);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void glGetFloat(int id, FloatBuffer ret) {
/* 178 */     GL11.glGetFloat(id, ret);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void glGetInteger(int id, IntBuffer ret) {
/* 185 */     GL11.glGetInteger(id, ret);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void glGetTexImage(int target, int level, int format, int type, ByteBuffer pixels) {
/* 192 */     GL11.glGetTexImage(target, level, format, type, pixels);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void glLineWidth(float width) {
/* 199 */     GL11.glLineWidth(width);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void glLoadIdentity() {
/* 206 */     GL11.glLoadIdentity();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void glNewList(int id, int option) {
/* 213 */     GL11.glNewList(id, option);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void glPointSize(float size) {
/* 220 */     GL11.glPointSize(size);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void glPopMatrix() {
/* 227 */     GL11.glPopMatrix();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void glPushMatrix() {
/* 234 */     GL11.glPushMatrix();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void glReadPixels(int x, int y, int width, int height, int format, int type, ByteBuffer pixels) {
/* 241 */     GL11.glReadPixels(x, y, width, height, format, type, pixels);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void glRotatef(float angle, float x, float y, float z) {
/* 248 */     GL11.glRotatef(angle, x, y, z);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void glScalef(float x, float y, float z) {
/* 255 */     GL11.glScalef(x, y, z);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void glScissor(int x, int y, int width, int height) {
/* 262 */     GL11.glScissor(x, y, width, height);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void glTexCoord2f(float u, float v) {
/* 269 */     GL11.glTexCoord2f(u, v);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void glTexEnvi(int target, int mode, int value) {
/* 276 */     GL11.glTexEnvi(target, mode, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void glTranslatef(float x, float y, float z) {
/* 283 */     GL11.glTranslatef(x, y, z);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void glVertex2f(float x, float y) {
/* 290 */     GL11.glVertex2f(x, y);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void glVertex3f(float x, float y, float z) {
/* 297 */     GL11.glVertex3f(x, y, z);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void flush() {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void glTexParameteri(int target, int param, int value) {
/* 310 */     GL11.glTexParameteri(target, param, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float[] getCurrentColor() {
/* 317 */     return this.current;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void glDeleteLists(int list, int count) {
/* 324 */     GL11.glDeleteLists(list, count);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void glClearDepth(float value) {
/* 331 */     GL11.glClearDepth(value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void glDepthFunc(int func) {
/* 338 */     GL11.glDepthFunc(func);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void glDepthMask(boolean mask) {
/* 345 */     GL11.glDepthMask(mask);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\newdawn\slick\opengl\renderer\ImmediateModeOGLRenderer.class
 * Java compiler version: 4 (48.0)
 * JD-Core Version:       1.1.3
 */