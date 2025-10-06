/*     */ package org.newdawn.slick.opengl;
/*     */ 
/*     */ import java.nio.ByteBuffer;
/*     */ import java.nio.ByteOrder;
/*     */ import java.nio.IntBuffer;
/*     */ import org.lwjgl.BufferUtils;
/*     */ import org.newdawn.slick.opengl.renderer.Renderer;
/*     */ import org.newdawn.slick.opengl.renderer.SGL;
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
/*     */ public class TextureImpl
/*     */   implements Texture
/*     */ {
/*  26 */   protected static SGL GL = Renderer.get();
/*     */   
/*     */   static Texture lastBind;
/*     */   
/*     */   private int target;
/*     */   
/*     */   private int textureID;
/*     */   private int height;
/*     */   private int width;
/*     */   
/*     */   public static Texture getLastBind() {
/*  37 */     return lastBind;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private int texWidth;
/*     */ 
/*     */ 
/*     */   
/*     */   private int texHeight;
/*     */ 
/*     */ 
/*     */   
/*     */   private float widthRatio;
/*     */ 
/*     */ 
/*     */   
/*     */   private float heightRatio;
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean alpha;
/*     */ 
/*     */ 
/*     */   
/*     */   private String ref;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected TextureImpl() {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public TextureImpl(String ref, int target, int textureID) {
/*  75 */     this.target = target;
/*  76 */     this.ref = ref;
/*  77 */     this.textureID = textureID;
/*  78 */     lastBind = this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean hasAlpha() {
/*  85 */     return this.alpha;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getTextureRef() {
/*  92 */     return this.ref;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setAlpha(boolean alpha) {
/* 101 */     this.alpha = alpha;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void bindNone() {
/* 108 */     lastBind = null;
/* 109 */     GL.glDisable(3553);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void unbind() {
/* 118 */     lastBind = null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void bind() {
/* 125 */     if (lastBind != this) {
/* 126 */       lastBind = this;
/* 127 */       GL.glEnable(3553);
/* 128 */       GL.glBindTexture(this.target, this.textureID);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setHeight(int height) {
/* 138 */     this.height = height;
/* 139 */     setHeight();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setWidth(int width) {
/* 148 */     this.width = width;
/* 149 */     setWidth();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getImageHeight() {
/* 156 */     return this.height;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getImageWidth() {
/* 163 */     return this.width;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float getHeight() {
/* 170 */     return this.heightRatio;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float getWidth() {
/* 177 */     return this.widthRatio;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getTextureHeight() {
/* 184 */     return this.texHeight;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getTextureWidth() {
/* 191 */     return this.texWidth;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setTextureHeight(int texHeight) {
/* 200 */     this.texHeight = texHeight;
/* 201 */     setHeight();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setTextureWidth(int texWidth) {
/* 210 */     this.texWidth = texWidth;
/* 211 */     setWidth();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void setHeight() {
/* 219 */     if (this.texHeight != 0) {
/* 220 */       this.heightRatio = this.height / this.texHeight;
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void setWidth() {
/* 229 */     if (this.texWidth != 0) {
/* 230 */       this.widthRatio = this.width / this.texWidth;
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void release() {
/* 238 */     IntBuffer texBuf = createIntBuffer(1);
/* 239 */     texBuf.put(this.textureID);
/* 240 */     texBuf.flip();
/*     */     
/* 242 */     GL.glDeleteTextures(texBuf);
/*     */     
/* 244 */     if (lastBind == this) {
/* 245 */       bindNone();
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getTextureID() {
/* 253 */     return this.textureID;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setTextureID(int textureID) {
/* 262 */     this.textureID = textureID;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected IntBuffer createIntBuffer(int size) {
/* 273 */     ByteBuffer temp = ByteBuffer.allocateDirect(4 * size);
/* 274 */     temp.order(ByteOrder.nativeOrder());
/*     */     
/* 276 */     return temp.asIntBuffer();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public byte[] getTextureData() {
/* 283 */     ByteBuffer buffer = BufferUtils.createByteBuffer((hasAlpha() ? 4 : 3) * this.texWidth * this.texHeight);
/* 284 */     bind();
/* 285 */     GL.glGetTexImage(3553, 0, hasAlpha() ? 6408 : 6407, 5121, buffer);
/*     */     
/* 287 */     byte[] data = new byte[buffer.limit()];
/* 288 */     buffer.get(data);
/* 289 */     buffer.clear();
/*     */     
/* 291 */     return data;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\newdawn\slick\opengl\TextureImpl.class
 * Java compiler version: 4 (48.0)
 * JD-Core Version:       1.1.3
 */