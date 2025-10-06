/*    */ package com.wurmonline.client.sound.al;
/*    */ 
/*    */ import com.wurmonline.client.sound.SoundEngine;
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
/*    */ final class AlAmbientSoundChannel
/*    */   extends AlSoundChannel
/*    */ {
/*    */   AlAmbientSoundChannel(int id, int _counter) {
/* 20 */     super(id, _counter);
/* 21 */     AL10.alSourcei(id, 4103, 1);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   synchronized void clientTick(float alpha) {
/* 27 */     if (isPlaying()) {
/*    */       
/* 29 */       int state = AL10.alGetSourcei(getId(), 4112);
/* 30 */       float fr = getSample().getFadeRate();
/* 31 */       if (fr <= 0.0F)
/*    */       {
/* 33 */         stop();
/*    */       }
/* 35 */       float tvol = getVol();
/* 36 */       if (SoundEngine.playerIsInside)
/*    */       {
/* 38 */         tvol *= 0.25F;
/*    */       }
/* 40 */       if (state != 4114) {
/*    */         
/* 42 */         stop();
/*    */       }
/* 44 */       else if (fr * getVol() > 0.0F) {
/*    */ 
/*    */         
/* 47 */         AL10.alSourcef(getId(), 4106, Math.max(0.0F, fr * tvol));
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\sound\al\AlAmbientSoundChannel.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */