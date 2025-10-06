/*     */ package com.wurmonline.client.sound.formats;
/*     */ 
/*     */ import com.wurmonline.client.util.BufferUtil;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.nio.ByteBuffer;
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
/*     */ public final class OggData
/*     */   implements SoundData
/*     */ {
/*     */   private ByteBuffer data;
/*     */   private final int rate;
/*     */   private final int channels;
/*     */   
/*     */   public OggData(ByteBuffer data, int rate, int channels) {
/*  26 */     this.data = data;
/*  27 */     this.rate = rate;
/*  28 */     this.channels = channels;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static OggData create(InputStream in, String filePath) throws IOException {
/*  34 */     OggInputStream oggInput = new OggInputStream(in, filePath);
/*     */ 
/*     */     
/*  37 */     ByteBuffer newData = readInput(oggInput);
/*  38 */     newData.rewind();
/*     */     
/*  40 */     int rate = oggInput.getRate();
/*  41 */     int channels = oggInput.getChannels();
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/*  46 */       oggInput.close();
/*     */     }
/*  48 */     catch (Exception exception) {
/*     */ 
/*     */     
/*     */     } finally {
/*     */       
/*  53 */       oggInput = null;
/*     */     } 
/*     */     
/*  56 */     return new OggData(newData, rate, channels);
/*     */   }
/*     */ 
/*     */   
/*     */   private static ByteBuffer readInput(OggInputStream oggInput) {
/*  61 */     ByteBuffer buffer = BufferUtil.newByteBuffer(1048576);
/*  62 */     while (!oggInput.atEnd()) {
/*     */       
/*  64 */       if (buffer.position() == buffer.capacity()) {
/*     */         
/*  66 */         int newSize = buffer.capacity() * 2;
/*  67 */         ByteBuffer newBuffer = BufferUtil.newByteBuffer(newSize);
/*  68 */         newBuffer.put((ByteBuffer)buffer.flip());
/*     */         
/*  70 */         BufferUtil.deallocate(buffer);
/*  71 */         buffer = newBuffer;
/*     */       } 
/*  73 */       buffer.put(oggInput.readByte());
/*     */     } 
/*  75 */     buffer.flip();
/*     */     
/*  77 */     ByteBuffer ret = BufferUtil.newByteBuffer(buffer.limit());
/*  78 */     ret.put(buffer);
/*  79 */     BufferUtil.deallocate(buffer);
/*  80 */     return ret;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final ByteBuffer getData() {
/*  88 */     return this.data;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final int getRate() {
/*  97 */     return this.rate;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final int getChannels() {
/* 106 */     return this.channels;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void clear() {
/* 112 */     if (this.data != null) {
/*     */       
/* 114 */       BufferUtil.deallocate(this.data);
/* 115 */       this.data = null;
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\sound\formats\OggData.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */