/*    */ package de.vxart.zipupdate;
/*    */ 
/*    */ import java.io.InputStream;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class Resource
/*    */ {
/*    */   private String name;
/*    */   private InputStream data;
/*    */   private long crc;
/*    */   public static final String FLAG_NOOP = "===";
/*    */   public static final String FLAG_ADD = "+++";
/*    */   public static final String FLAG_UPDATE = "!!!";
/*    */   public static final String FLAG_REMOVE = "---";
/*    */   
/*    */   public Resource(String name) {
/* 40 */     this.name = name;
/*    */   }
/*    */   
/*    */   public InputStream getData() {
/* 44 */     return this.data;
/*    */   }
/*    */   public void setData(InputStream data) {
/* 47 */     this.data = data;
/*    */   }
/*    */   public long getCrc() {
/* 50 */     return this.crc;
/*    */   }
/*    */   public void setCrc(long crc) {
/* 53 */     this.crc = crc;
/*    */   }
/*    */   public String getName() {
/* 56 */     return this.name;
/*    */   }
/*    */   public void setName(String name) {
/* 59 */     this.name = name;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public String toString() {
/* 65 */     return String.valueOf(getClass().getName()) + 
/* 66 */       "[name=" + this.name + 
/* 67 */       ";crc=" + Long.toHexString(this.crc) + 
/* 68 */       "]";
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\de\vxart\zipupdate\Resource.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */