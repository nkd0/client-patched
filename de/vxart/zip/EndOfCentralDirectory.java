/*    */ package de.vxart.zip;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class EndOfCentralDirectory
/*    */   extends ZipHeader
/*    */ {
/*    */   public short currentDiskNumber;
/*    */   public short cdStartDiskNumber;
/*    */   public short centralDirectoryRecordsThisDisk;
/*    */   public short centralDirectoryRecordsAllDisks;
/*    */   public int centralDirectorySize;
/*    */   public int centralDirectoryOffset;
/*    */   public short commentLength;
/*    */   
/*    */   public EndOfCentralDirectory(byte[] bytes) {
/* 45 */     super(101010256, 22, bytes);
/*    */     
/* 47 */     this.currentDiskNumber = this.buffer.getShort();
/* 48 */     this.cdStartDiskNumber = this.buffer.getShort();
/* 49 */     this.centralDirectoryRecordsThisDisk = this.buffer.getShort();
/* 50 */     this.centralDirectoryRecordsAllDisks = this.buffer.getShort();
/* 51 */     this.centralDirectorySize = this.buffer.getInt();
/* 52 */     this.centralDirectoryOffset = this.buffer.getInt();
/* 53 */     this.commentLength = this.buffer.getShort();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\de\vxart\zip\EndOfCentralDirectory.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */