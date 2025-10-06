/*    */ package com.wurmonline.client.sound.sonar.sample;
/*    */ 
/*    */ import com.wurmonline.client.resources.ResourceUrl;
/*    */ import com.wurmonline.client.sound.SoundCache;
/*    */ import com.wurmonline.client.sound.formats.SoundData;
/*    */ import java.io.IOException;
/*    */ import java.nio.ByteBuffer;
/*    */ import java.nio.ByteOrder;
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
/*    */ public final class SampleLoader
/*    */ {
/*    */   public static SonarSample loadSample(ResourceUrl url, SoundCache cache) throws IOException {
/* 32 */     boolean isMusic = (url.getFilePath().contains("_music.ogg") || url.getFilePath().contains("sound.5.2.009."));
/*    */     
/* 34 */     SoundData sound = cache.getSoundData(url);
/* 35 */     return buildSample(sound, isMusic);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private static SonarSample buildSample(SoundData sound, boolean isMusic) {
/* 43 */     float sampleSize = 16.0F;
/* 44 */     if (sound.getChannels() == 2)
/* 45 */       sampleSize = 32.0F; 
/* 46 */     float rate = sound.getRate();
/* 47 */     boolean signed = true;
/*    */ 
/*    */     
/* 50 */     ByteBuffer bb = sound.getData().asReadOnlyBuffer();
/* 51 */     bb.order(ByteOrder.LITTLE_ENDIAN);
/* 52 */     bb.clear();
/*    */     
/* 54 */     int s = (int)(bb.remaining() / sampleSize / 8.0F);
/*    */     
/* 56 */     float[] buf = new float[s];
/*    */ 
/*    */     
/* 59 */     if (sampleSize == 16.0F) {
/*    */ 
/*    */ 
/*    */       
/* 63 */       for (int i = 0; i < s; i++)
/*    */       {
/* 65 */         buf[i] = bb.getShort() / 65535.0F;
/*    */ 
/*    */ 
/*    */       
/*    */       }
/*    */ 
/*    */ 
/*    */     
/*    */     }
/* 74 */     else if (sampleSize == 32.0F) {
/*    */ 
/*    */ 
/*    */       
/* 78 */       for (int i = 0; i < s; i++) {
/* 79 */         buf[i] = bb.getInt() / -2.1474836E9F;
/*    */       }
/*    */     } 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 88 */     bb.clear();
/*    */ 
/*    */     
/* 91 */     return new SonarSample(buf, rate, isMusic);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\sound\sonar\sample\SampleLoader.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */