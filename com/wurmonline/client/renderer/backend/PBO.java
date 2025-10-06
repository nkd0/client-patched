/*    */ package com.wurmonline.client.renderer.backend;
/*    */ 
/*    */ import java.nio.ByteBuffer;
/*    */ import org.lwjgl.opengl.GL15;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class PBO
/*    */ {
/*    */   private ByteBuffer systemBuffer;
/*    */   private int bufferObject;
/* 17 */   private int size = 0;
/*    */ 
/*    */   
/*    */   public PBO(int size) {
/* 21 */     this.size = size;
/* 22 */     allocate();
/*    */   }
/*    */ 
/*    */   
/*    */   private void allocate() {
/* 27 */     this.bufferObject = GL15.glGenBuffers();
/*    */     
/* 29 */     GL15.glBindBuffer(35051, this.bufferObject);
/* 30 */     GL15.glBufferData(35051, this.size, 35041);
/* 31 */     GL15.glBindBuffer(35051, 0);
/*    */   }
/*    */ 
/*    */   
/*    */   public void bind() {
/* 36 */     GL15.glBindBuffer(35051, this.bufferObject);
/*    */   }
/*    */ 
/*    */   
/*    */   public void unbind() {
/* 41 */     GL15.glBindBuffer(35051, 0);
/*    */   }
/*    */ 
/*    */   
/*    */   public ByteBuffer read(ByteBuffer target) {
/* 46 */     if (this.systemBuffer == null) {
/* 47 */       this.systemBuffer = GL15.glMapBuffer(35051, 35000, null);
/*    */     } else {
/* 49 */       GL15.glMapBuffer(35051, 35000, this.systemBuffer);
/* 50 */     }  if (this.systemBuffer == null)
/* 51 */       return null; 
/* 52 */     this.systemBuffer.rewind();
/* 53 */     target.rewind();
/* 54 */     target.put(this.systemBuffer);
/* 55 */     target.rewind();
/* 56 */     GL15.glUnmapBuffer(35051);
/* 57 */     return this.systemBuffer;
/*    */   }
/*    */ 
/*    */   
/*    */   public void unmap() {
/* 62 */     GL15.glUnmapBuffer(35051);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\backend\PBO.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */