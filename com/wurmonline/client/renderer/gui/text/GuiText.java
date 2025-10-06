/*    */ package com.wurmonline.client.renderer.gui.text;
/*    */ 
/*    */ import com.wurmonline.client.util.BufferUtil;
/*    */ import java.nio.ByteBuffer;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class GuiText
/*    */ {
/*    */   private static ByteBuffer emptyBuf;
/*    */   private static int xOrigin;
/*    */   private static int yOrigin;
/*    */   
/*    */   static {
/* 17 */     byte[] bb = new byte[8];
/* 18 */     emptyBuf = BufferUtil.newByteBuffer(bb.length);
/* 19 */     emptyBuf.clear();
/* 20 */     emptyBuf.put(bb);
/* 21 */     emptyBuf.flip();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   static void setPos(int x, int y) {}
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static void setOrigin(int x, int y) {
/* 60 */     xOrigin = x;
/* 61 */     yOrigin = y;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\text\GuiText.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */