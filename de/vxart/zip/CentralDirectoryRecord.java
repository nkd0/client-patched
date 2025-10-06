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
/*    */ public class CentralDirectoryRecord
/*    */   extends ZipHeader
/*    */ {
/*    */   public short versionMadeBy;
/*    */   public short versionNeededToExtract;
/*    */   public short flag;
/*    */   public short compressionMethod;
/*    */   public short lastModificationTime;
/*    */   public short lastModificationDate;
/*    */   public long crc;
/*    */   public long compressedSize;
/*    */   public long uncompressedSize;
/*    */   public short nameLength;
/*    */   public short extraLength;
/*    */   public short fileCommentLength;
/*    */   public short startDiskNumber;
/*    */   public short internalFileAttributes;
/*    */   public int externalFileAttributes;
/*    */   public int offsetToLocalFileHeader;
/*    */   
/*    */   public CentralDirectoryRecord(byte[] bytes) {
/* 53 */     super(33639248, 46, bytes);
/*    */     
/* 55 */     this.versionMadeBy = this.buffer.getShort();
/* 56 */     this.versionNeededToExtract = this.buffer.getShort();
/* 57 */     this.flag = this.buffer.getShort();
/* 58 */     this.compressionMethod = this.buffer.getShort();
/* 59 */     this.lastModificationTime = this.buffer.getShort();
/* 60 */     this.lastModificationDate = this.buffer.getShort();
/* 61 */     this.crc = this.buffer.getInt() & 0xFFFFFFFFL;
/* 62 */     this.compressedSize = this.buffer.getInt() & 0xFFFFFFFFL;
/* 63 */     this.uncompressedSize = this.buffer.getInt() & 0xFFFFFFFFL;
/* 64 */     this.nameLength = this.buffer.getShort();
/* 65 */     this.extraLength = this.buffer.getShort();
/* 66 */     this.fileCommentLength = this.buffer.getShort();
/* 67 */     this.startDiskNumber = this.buffer.getShort();
/* 68 */     this.internalFileAttributes = this.buffer.getShort();
/* 69 */     this.externalFileAttributes = this.buffer.getInt();
/* 70 */     this.offsetToLocalFileHeader = this.buffer.getInt();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\de\vxart\zip\CentralDirectoryRecord.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */