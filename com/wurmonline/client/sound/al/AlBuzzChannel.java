/*    */ package com.wurmonline.client.sound.al;
/*    */ 
/*    */ import com.wurmonline.client.options.Options;
/*    */ import com.wurmonline.client.sound.SoundEngine;
/*    */ import com.wurmonline.client.sound.SoundSource;
/*    */ import java.util.logging.Level;
/*    */ import java.util.logging.Logger;
/*    */ import org.lwjgl.openal.AL10;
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
/*    */ public final class AlBuzzChannel
/*    */   extends AlSoundChannel
/*    */ {
/* 22 */   private static final Logger logger = Logger.getLogger(AlBuzzChannel.class.getName());
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   AlBuzzChannel(int id, int _counter) {
/* 30 */     super(id, _counter);
/* 31 */     AL10.alSourcei(id, 4103, 1);
/* 32 */     AL10.alSourcei(id, 514, 1);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public synchronized void play(AlSample aSample, SoundSource _soundSource, float volume, float aPriority, boolean isPersonal) {
/* 39 */     if (Options.USE_DEV_DEBUG && logger.isLoggable(Level.FINER))
/* 40 */       logger.entering(getClass().getName(), "play", aSample.toString()); 
/* 41 */     stop();
/* 42 */     if (aSample == null)
/*    */       return; 
/* 44 */     setPriority(aPriority);
/* 45 */     setPersonal(isPersonal);
/* 46 */     setPlaying(true);
/* 47 */     setSoundSource(_soundSource);
/* 48 */     setLooping(true);
/* 49 */     setSample(aSample);
/* 50 */     AL10.alSourcei(getId(), 4105, aSample.getId());
/* 51 */     setVol(volume);
/*    */     
/* 53 */     AL10.alSourcef(getId(), 4106, getVol());
/* 54 */     if (getCounter() == SoundEngine.CHANNEL_BUZZ_LEFT) {
/*    */       
/* 56 */       float xRot = _soundSource.getX(1.0F);
/* 57 */       float xPosMod = (float)Math.sin((xRot * 0.017453292F)) * -100.0F;
/* 58 */       float yPosMod = -((float)Math.cos((xRot * 0.017453292F))) * 1.0F;
/*    */       
/* 60 */       AL10.alSource3f(getId(), 4100, xPosMod, 0.0F, yPosMod);
/*    */     }
/*    */     else {
/*    */       
/* 64 */       float xRot = _soundSource.getX(1.0F);
/* 65 */       float xPosMod = (float)Math.sin((xRot * 0.017453292F)) * 100.0F;
/* 66 */       float yPosMod = -((float)Math.cos((xRot * 0.017453292F))) * 1.0F;
/*    */       
/* 68 */       AL10.alSource3f(getId(), 4100, xPosMod, 0.0F, yPosMod);
/*    */     } 
/* 70 */     AL10.alSourcePlay(getId());
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\sound\al\AlBuzzChannel.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */