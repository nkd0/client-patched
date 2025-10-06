/*    */ package com.wurmonline.client.resources;
/*    */ 
/*    */ import java.io.IOException;
/*    */ import java.io.InputStream;
/*    */ import java.net.URL;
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
/*    */ final class InternalPack
/*    */   extends Pack
/*    */ {
/*    */   InternalPack() {
/* 20 */     super("internal");
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   void close() {}
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   InputStream openStream(String aName) throws IOException {
/* 32 */     return InternalPack.class.getResourceAsStream(aName);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   long getSize(String aName) {
/*    */     try {
/* 40 */       URL url = InternalPack.class.getResource(aName);
/* 41 */       return (url == null) ? -1L : url.openConnection().getContentLength();
/*    */     }
/* 43 */     catch (IOException e) {
/*    */       
/* 45 */       e.printStackTrace();
/* 46 */       return -1L;
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   boolean contains(String aName) {
/* 53 */     return (InternalPack.class.getResource(aName) != null);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\resources\InternalPack.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */