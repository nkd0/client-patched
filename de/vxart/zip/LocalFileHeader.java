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
/*    */ public class LocalFileHeader
/*    */   extends ZipHeader
/*    */ {
/*    */   public short versionNeededToExtract;
/*    */   public short flag;
/*    */   public short compressionMethod;
/*    */   public short lastModificationTime;
/*    */   public short lastModificationDate;
/*    */   public long compressedSize;
/*    */   public long uncompressedSize;
/*    */   public long crc;
/*    */   public int nameLength;
/*    */   public int extraLength;
/*    */   
/*    */   public LocalFileHeader(byte[] bytes) {
/* 47 */     super(67324752, 30, bytes);
/*    */     
/* 49 */     this.versionNeededToExtract = this.buffer.getShort();
/* 50 */     this.flag = this.buffer.getShort();
/* 51 */     this.compressionMethod = this.buffer.getShort();
/* 52 */     this.lastModificationTime = this.buffer.getShort();
/* 53 */     this.lastModificationDate = this.buffer.getShort();
/* 54 */     this.crc = this.buffer.getInt() & 0xFFFFFFFFL;
/* 55 */     this.compressedSize = this.buffer.getInt() & 0xFFFFFFFFL;
/* 56 */     this.uncompressedSize = this.buffer.getInt() & 0xFFFFFFFFL;
/* 57 */     this.nameLength = this.buffer.getShort();
/* 58 */     this.extraLength = this.buffer.getShort();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public String toString() {
/* 68 */     return 
/* 69 */       String.valueOf(getClass().getName()) + 
/* 70 */       "[" + 
/* 71 */       "sig=" + hex(this.signature) + 
/* 72 */       "versionNTE=" + hex(this.versionNeededToExtract) + 
/* 73 */       "flag=" + hex(this.flag) + 
/* 74 */       "method=" + hex(this.compressionMethod) + 
/* 75 */       "lmodTime=" + hex(this.lastModificationTime) + 
/* 76 */       "lmodDate=" + hex(this.lastModificationDate) + 
/* 77 */       "crc=" + hex(this.crc) + 
/* 78 */       "compSize=" + this.compressedSize + 
/* 79 */       "uncompSize=" + this.uncompressedSize + 
/* 80 */       "nameLength=" + this.nameLength + 
/* 81 */       "extraLength=" + this.extraLength + 
/* 82 */       "]";
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\de\vxart\zip\LocalFileHeader.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */