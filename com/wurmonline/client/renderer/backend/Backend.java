/*    */ package com.wurmonline.client.renderer.backend;
/*    */ 
/*    */ import com.wurmonline.client.resources.textures.BuiltinTexture;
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
/*    */ public class Backend
/*    */ {
/*    */   public static int defaultTextureId;
/*    */   public static int primitiveCount;
/* 18 */   public static int[] primitiveCountQueue = new int[100];
/*    */   
/*    */   public static int triangleCount;
/*    */   
/* 22 */   public static int[] triangleCountQueue = new int[100];
/*    */ 
/*    */   
/*    */   public static int lineCount;
/*    */ 
/*    */   
/*    */   public static int pointCount;
/*    */ 
/*    */   
/*    */   public static int primitiveAllocs;
/*    */   
/*    */   private static Thread glThread;
/*    */ 
/*    */   
/*    */   public static void initialize() {
/* 37 */     Primitive.initializeResources();
/*    */     
/* 39 */     Pipeline.initializeState();
/*    */     
/* 41 */     defaultTextureId = BuiltinTexture.getWhite().getId();
/*    */ 
/*    */     
/* 44 */     BuiltinTexture.getFlatNormalMap();
/*    */     
/* 46 */     glThread = Thread.currentThread();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static void shutdown() {
/* 54 */     Primitive.finalizeResources();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static boolean isGLThread() {
/* 64 */     return (Thread.currentThread() == glThread);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static void beginFrame() {
/* 73 */     primitiveCount = 0;
/* 74 */     triangleCount = 0;
/* 75 */     lineCount = 0;
/* 76 */     pointCount = 0;
/* 77 */     primitiveAllocs = 0;
/* 78 */     for (int i = 0; i < 100; i++) {
/*    */       
/* 80 */       primitiveCountQueue[i] = 0;
/* 81 */       triangleCountQueue[i] = 0;
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void endFrame() {}
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\backend\Backend.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */