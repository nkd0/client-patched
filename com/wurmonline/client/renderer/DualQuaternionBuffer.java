/*    */ package com.wurmonline.client.renderer;
/*    */ 
/*    */ import com.wurmonline.client.util.BufferUtil;
/*    */ import com.wurmonline.math.FastMath;
/*    */ import java.nio.FloatBuffer;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class DualQuaternionBuffer
/*    */ {
/*    */   public FloatBuffer buffer;
/*    */   public int numNodes;
/*    */   
/*    */   public DualQuaternionBuffer(int numNodes) {
/* 15 */     setNumNodes(numNodes);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void finalize() throws Throwable {
/* 21 */     destroy();
/* 22 */     super.finalize();
/*    */   }
/*    */ 
/*    */   
/*    */   public void destroy() {
/* 27 */     if (this.buffer != null)
/* 28 */       BufferUtil.deallocate(this.buffer); 
/* 29 */     this.buffer = null;
/* 30 */     this.numNodes = 0;
/*    */   }
/*    */ 
/*    */   
/*    */   public void setNumNodes(int numNodes) {
/* 35 */     if (numNodes != this.numNodes || this.buffer == null) {
/*    */       
/* 37 */       destroy();
/*    */       
/* 39 */       this.numNodes = numNodes;
/* 40 */       this.buffer = BufferUtil.newFloatBuffer(numNodes * 8);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public void setNodeTransform(int node, float qx, float qy, float qz, float qw, float tx, float ty, float tz) {
/* 46 */     if (this.buffer == null) {
/*    */       
/* 48 */       System.out.println("BufferError: Buffer for node transform is null. This shouldn't happen, please report this on the forums.");
/*    */       
/*    */       return;
/*    */     } 
/* 52 */     float qnorm = qx * qx + qy * qy + qz * qz + qw * qw;
/* 53 */     float invqn = FastMath.invSqrt(qnorm);
/*    */     
/* 55 */     qx *= invqn;
/* 56 */     qy *= invqn;
/* 57 */     qz *= invqn;
/* 58 */     qw *= invqn;
/*    */     
/* 60 */     float tqx = 0.5F * (tx * qw + ty * qz - tz * qy);
/* 61 */     float tqy = 0.5F * (-tx * qz + ty * qw + tz * qx);
/* 62 */     float tqz = 0.5F * (tx * qy - ty * qx + tz * qw);
/* 63 */     float tqw = -0.5F * (tx * qx + ty * qy + tz * qz);
/*    */     
/* 65 */     this.buffer.position(node * 8);
/*    */     
/* 67 */     this.buffer.put(qx);
/* 68 */     this.buffer.put(qy);
/* 69 */     this.buffer.put(qz);
/* 70 */     this.buffer.put(qw);
/*    */     
/* 72 */     this.buffer.put(tqx);
/* 73 */     this.buffer.put(tqy);
/* 74 */     this.buffer.put(tqz);
/* 75 */     this.buffer.put(tqw);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\DualQuaternionBuffer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */