/*     */ package com.wurmonline.client.sound.al;
/*     */ 
/*     */ import com.wurmonline.client.resources.ResourceUrl;
/*     */ import com.wurmonline.client.sound.Sample;
/*     */ import com.wurmonline.client.sound.SoundCache;
/*     */ import com.wurmonline.client.sound.formats.SoundData;
/*     */ import com.wurmonline.client.util.BufferUtil;
/*     */ import java.io.IOException;
/*     */ import java.nio.ByteBuffer;
/*     */ import org.lwjgl.openal.AL10;
/*     */ import org.lwjgl.openal.OpenALException;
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
/*     */ public class AlSample
/*     */   extends Sample
/*     */ {
/*     */   private final int id;
/*     */   private final ResourceUrl resource;
/*     */   private final boolean isMusic;
/*     */   private static final int MIN_BUFSIZE = 500000;
/*  29 */   private static final Object bufferLock = new Object();
/*     */   
/*     */   private static ByteBuffer loadBuffer;
/*     */ 
/*     */   
/*     */   public AlSample(ResourceUrl url, SoundCache cache) throws IOException {
/*  35 */     this.resource = url;
/*  36 */     this.isMusic = (url.getFilePath().contains("_music.ogg") || url.getFilePath().contains("sound.5.2.009."));
/*  37 */     this.id = AL10.alGenBuffers();
/*     */     
/*  39 */     SoundData sound = cache.getSoundData(url);
/*  40 */     int format = (sound.getChannels() > 1) ? 4355 : 4353;
/*     */     
/*  42 */     if (sound instanceof com.wurmonline.client.sound.formats.WavData) {
/*     */ 
/*     */       
/*  45 */       AL10.alBufferData(this.id, format, sound.getData(), sound.getRate());
/*     */     
/*     */     }
/*     */     else {
/*     */       
/*  50 */       ByteBuffer soundData = sound.getData();
/*     */ 
/*     */       
/*  53 */       synchronized (bufferLock) {
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*  58 */         ByteBuffer directBuffer = getBuffer((soundData == null) ? 1 : soundData.capacity());
/*     */         
/*  60 */         if (soundData != null) {
/*     */           
/*  62 */           soundData.rewind();
/*  63 */           directBuffer.put(soundData);
/*  64 */           directBuffer.rewind();
/*     */         } 
/*     */         
/*  67 */         AL10.alBufferData(this.id, format, directBuffer, sound.getRate());
/*     */       } 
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
/*     */   
/*     */   private static ByteBuffer getBuffer(int capacity) {
/*  82 */     if (loadBuffer == null) {
/*     */       
/*  84 */       int newSize = (capacity > 500000) ? capacity : 500000;
/*  85 */       loadBuffer = BufferUtil.newByteBuffer(newSize);
/*     */     }
/*  87 */     else if (loadBuffer.capacity() < capacity) {
/*     */       
/*  89 */       BufferUtil.deallocate(loadBuffer);
/*  90 */       loadBuffer = BufferUtil.newByteBuffer(capacity);
/*     */     
/*     */     }
/*     */     else {
/*     */       
/*  95 */       loadBuffer.clear();
/*  96 */       loadBuffer.limit(capacity);
/*     */     } 
/*  98 */     return loadBuffer;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void cleanup() {
/* 104 */     super.cleanup();
/*     */ 
/*     */     
/*     */     try {
/* 108 */       AL10.alDeleteBuffers(this.id);
/*     */     }
/* 110 */     catch (OpenALException e) {
/*     */       
/* 112 */       System.out.println("Error during sample cleanup");
/* 113 */       e.printStackTrace();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public int getId() {
/* 119 */     return this.id;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 125 */     return "[" + this.id + "] " + this.resource.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isMusic() {
/* 131 */     return this.isMusic;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\sound\al\AlSample.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */