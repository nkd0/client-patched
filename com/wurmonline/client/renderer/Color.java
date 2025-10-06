/*    */ package com.wurmonline.client.renderer;
/*    */ 
/*    */ import java.nio.FloatBuffer;
/*    */ import org.lwjgl.BufferUtils;
/*    */ 
/*    */ 
/*    */ public class Color
/*    */ {
/*  9 */   public static final Color ZERO = new Color(0.0F, 0.0F, 0.0F, 0.0F);
/* 10 */   public static final Color ONE = new Color(1.0F, 1.0F, 1.0F, 1.0F);
/* 11 */   public static final Color WHITE = new Color(1.0F, 1.0F, 1.0F, 1.0F);
/* 12 */   public static final Color BLACK = new Color(0.0F, 0.0F, 0.0F, 1.0F);
/* 13 */   public static Color RED = new Color(1.0F, 0.0F, 0.0F, 1.0F);
/* 14 */   public static Color GREEN = new Color(0.0F, 1.0F, 0.0F, 1.0F);
/* 15 */   public static Color BLUE = new Color(0.0F, 0.0F, 1.0F, 1.0F);
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/* 22 */   public static final FloatBuffer WHITE_BUFFER = BufferUtils.createFloatBuffer(4); static {
/* 23 */     WHITE_BUFFER.put(1.0F);
/* 24 */     WHITE_BUFFER.put(1.0F);
/* 25 */     WHITE_BUFFER.put(1.0F);
/* 26 */     WHITE_BUFFER.put(1.0F);
/* 27 */     WHITE_BUFFER.rewind();
/*    */   }
/* 29 */   public static final FloatBuffer BLACK_BUFFER = BufferUtils.createFloatBuffer(4); public float r; static {
/* 30 */     BLACK_BUFFER.put(0.0F);
/* 31 */     BLACK_BUFFER.put(0.0F);
/* 32 */     BLACK_BUFFER.put(0.0F);
/* 33 */     BLACK_BUFFER.put(0.0F);
/* 34 */     BLACK_BUFFER.rewind();
/*    */   }
/*    */   
/*    */   public float g;
/*    */   public float b;
/*    */   public float a;
/*    */   
/*    */   public Color() {
/* 42 */     this.r = this.g = this.b = this.a = 1.0F;
/* 43 */   } public Color(Color c) { if (c != null) { this.r = c.r; this.g = c.g; this.b = c.b; this.a = c.a; } else { this.r = this.g = this.b = this.a = 1.0F; }
/* 44 */      } public Color(float r, float g, float b) { this.r = r; this.g = g; this.b = b; this.a = 1.0F; } public Color(float r, float g, float b, float a) {
/* 45 */     this.r = r; this.g = g; this.b = b; this.a = a;
/*    */   }
/* 47 */   public final Color set(Color c) { if (c != null) { this.r = c.r; this.g = c.g; this.b = c.b; this.a = c.a; } else { this.r = this.g = this.b = this.a = 1.0F; }  return this; }
/* 48 */   public final Color set(float r, float g, float b) { this.r = r; this.g = g; this.b = b; return this; } public final Color set(float r, float g, float b, float a) {
/* 49 */     this.r = r; this.g = g; this.b = b; this.a = a; return this;
/*    */   } public final float[] array() {
/* 51 */     return new float[] { this.r, this.g, this.b, this.a };
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\Color.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */