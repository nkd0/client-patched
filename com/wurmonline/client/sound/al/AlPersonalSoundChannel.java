/*    */ package com.wurmonline.client.sound.al;
/*    */ 
/*    */ import com.wurmonline.client.options.Options;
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
/*    */ 
/*    */ final class AlPersonalSoundChannel
/*    */   extends AlSoundChannel
/*    */ {
/* 22 */   private static final Logger logger = Logger.getLogger(AlPersonalSoundChannel.class.getName());
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   AlPersonalSoundChannel(int id, int _counter) {
/* 30 */     super(id, _counter);
/* 31 */     AL10.alSourcei(id, 514, 1);
/* 32 */     AL10.alSourcei(id, 4103, 1);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   synchronized void play(AlSample aSample, SoundSource _soundSource, float volume, float aPriority, boolean isPersonal) {
/* 39 */     if (Options.USE_DEV_DEBUG && logger.isLoggable(Level.FINER))
/* 40 */       logger.entering(getClass().getName(), "play", aSample.toString()); 
/* 41 */     stop();
/* 42 */     if (aSample == null)
/*    */       return; 
/* 44 */     setPriority(aPriority);
/* 45 */     setPersonal(isPersonal);
/* 46 */     setPlaying(true);
/* 47 */     setSoundSource(_soundSource);
/* 48 */     setSample(aSample);
/* 49 */     AL10.alSourcei(getId(), 4105, aSample.getId());
/* 50 */     setVol(volume);
/*    */     
/* 52 */     AL10.alSourcef(getId(), 4106, getVol());
/* 53 */     if (getCounter() == 9) {
/*    */       
/* 55 */       float xRot = _soundSource.getX(1.0F);
/* 56 */       float xPosMod = (float)Math.sin((xRot * 0.017453292F)) * -200.0F / 20.0F;
/* 57 */       float yPosMod = -((float)Math.cos((xRot * 0.017453292F))) * 3.0F;
/*    */       
/* 59 */       AL10.alSource3f(getId(), 4100, xPosMod, 1.0F, yPosMod);
/*    */     }
/*    */     else {
/*    */       
/* 63 */       float xRot = _soundSource.getX(1.0F);
/* 64 */       float xPosMod = (float)Math.sin((xRot * 0.017453292F)) * 200.0F / 20.0F;
/* 65 */       float yPosMod = -((float)Math.cos((xRot * 0.017453292F))) * 3.0F;
/*    */       
/* 67 */       AL10.alSource3f(getId(), 4100, xPosMod, 1.0F, yPosMod);
/*    */     } 
/*    */     
/* 70 */     AL10.alSourcePlay(getId());
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\sound\al\AlPersonalSoundChannel.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */