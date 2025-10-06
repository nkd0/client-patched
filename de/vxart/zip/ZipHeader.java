/*     */ package de.vxart.zip;
/*     */ 
/*     */ import java.io.EOFException;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.nio.ByteOrder;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public abstract class ZipHeader
/*     */ {
/*     */   public int signature;
/*     */   public int size;
/*     */   protected ByteBuffer buffer;
/*     */   
/*     */   protected ZipHeader(int signature, int size, byte[] bytes) {
/*  47 */     this.signature = signature;
/*  48 */     this.size = size;
/*  49 */     init(bytes);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected ZipHeader(int signature, int size, InputStream in) throws IOException {
/*  63 */     this.signature = signature;
/*  64 */     this.size = size;
/*  65 */     init(in);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void init(InputStream in) throws IOException {
/*  74 */     byte[] bytes = new byte[this.size];
/*     */     
/*  76 */     int n = 0;
/*     */     
/*     */     do {
/*  79 */       int count = in.read(bytes, n, this.size - n);
/*     */       
/*  81 */       if (count < 0) {
/*  82 */         throw new EOFException();
/*     */       }
/*  84 */       n += count;
/*  85 */     } while (n < this.size);
/*     */     
/*  87 */     init(bytes);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void init(byte[] bytes) {
/*  95 */     if (bytes.length != this.size)
/*     */     {
/*  97 */       throw new IllegalArgumentException(
/*  98 */           "Data for " + getClass().getName() + " has to be " + 
/*  99 */           this.size + " bytes long: " + bytes.length);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 106 */     this.buffer = ByteBuffer.wrap(bytes);
/* 107 */     this.buffer.order(ByteOrder.LITTLE_ENDIAN);
/*     */     
/* 109 */     int actualSignature = this.buffer.getInt();
/*     */     
/* 111 */     if (actualSignature != this.signature)
/*     */     {
/* 113 */       throw new IllegalArgumentException(
/* 114 */           "Data for " + getClass().getName() + 
/* 115 */           " doesn't start with magic number " + 
/* 116 */           hex(this.signature) + ": " + 
/* 117 */           hex(actualSignature));
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected String hex(int i) {
/* 130 */     return "0x" + Integer.toHexString(i);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected String hex(long l) {
/* 142 */     return "0x" + Long.toHexString(l);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\de\vxart\zip\ZipHeader.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */