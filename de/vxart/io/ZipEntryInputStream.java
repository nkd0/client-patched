/*    */ package de.vxart.io;
/*    */ 
/*    */ import de.vxart.zip.LocalFileHeader;
/*    */ import java.io.ByteArrayInputStream;
/*    */ import java.io.DataInputStream;
/*    */ import java.io.FilterInputStream;
/*    */ import java.io.IOException;
/*    */ import java.io.SequenceInputStream;
/*    */ import java.util.zip.Inflater;
/*    */ import java.util.zip.InflaterInputStream;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ZipEntryInputStream
/*    */   extends FilterInputStream
/*    */ {
/*    */   public ZipEntryInputStream(DataInputStream in) throws IOException {
/* 50 */     super(in);
/*    */     Inflater decomp;
/* 52 */     byte[] headerBytes = new byte[30];
/* 53 */     in.readFully(headerBytes);
/* 54 */     LocalFileHeader header = new LocalFileHeader(headerBytes);
/*    */     
/* 56 */     in.skipBytes(header.nameLength);
/* 57 */     in.skipBytes(header.extraLength);
/*    */     
/* 59 */     switch (header.compressionMethod) {
/*    */       case 0:
/*    */         return;
/*    */ 
/*    */       
/*    */       case 8:
/* 65 */         decomp = new Inflater(true);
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
/* 78 */         this.in = new InflaterInputStream(
/* 79 */             new SequenceInputStream(
/* 80 */               this.in, 
/* 81 */               new ByteArrayInputStream(new byte[1])), 
/* 82 */             decomp);
/*    */     } 
/*    */ 
/*    */     
/* 86 */     throw new IOException(
/* 87 */         "Unsupported compression method: " + 
/* 88 */         Integer.toHexString(header.compressionMethod));
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\de\vxart\io\ZipEntryInputStream.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */