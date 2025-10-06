/*    */ package com.wurmonline.client.resources;
/*    */ 
/*    */ import java.io.FilterInputStream;
/*    */ import java.io.InputStream;
/*    */ 
/*    */ 
/*    */ class ResourceInputStream
/*    */   extends FilterInputStream
/*    */ {
/*    */   private String resourceName;
/*    */   
/*    */   ResourceInputStream(String aResourceName, InputStream aIn) {
/* 13 */     super(aIn);
/* 14 */     this.resourceName = aResourceName;
/*    */   }
/*    */ 
/*    */   
/*    */   String getResourceName() {
/* 19 */     return this.resourceName;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\resources\ResourceInputStream.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */