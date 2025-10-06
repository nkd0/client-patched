/*    */ package com.wurmonline.client.sound.formats;
/*    */ 
/*    */ import java.io.InputStream;
/*    */ import java.nio.ByteBuffer;
/*    */ import org.lwjgl.util.WaveData;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class WavData
/*    */   implements SoundData
/*    */ {
/*    */   private final WaveData wavedata;
/*    */   private final int channels;
/*    */   
/*    */   public WavData(WaveData wavedata, int channelCount) {
/* 21 */     this.wavedata = wavedata;
/* 22 */     this.channels = channelCount;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static WavData create(InputStream in) {
/*    */     int channelCount;
/* 33 */     WaveData waveData = WaveData.create(in);
/*    */ 
/*    */     
/* 36 */     if (waveData == null) {
/* 37 */       return null;
/*    */     }
/*    */     
/* 40 */     if (waveData.format == 4355) {
/* 41 */       channelCount = 2;
/* 42 */     } else if (waveData.format == 4353) {
/* 43 */       channelCount = 1;
/*    */     } else {
/* 45 */       return null;
/*    */     } 
/* 47 */     return new WavData(waveData, channelCount);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public final ByteBuffer getData() {
/* 56 */     return this.wavedata.data;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public final int getRate() {
/* 65 */     return this.wavedata.samplerate;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public final int getChannels() {
/* 74 */     return this.channels;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void clear() {
/* 80 */     if (this.wavedata != null)
/*    */     {
/* 82 */       this.wavedata.dispose();
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\sound\formats\WavData.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */