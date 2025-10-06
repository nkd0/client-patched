/*    */ package com.wurmonline.client.sound.al;
/*    */ 
/*    */ import com.wurmonline.client.renderer.terrain.weather.Weather;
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
/*    */ 
/*    */ 
/*    */ final class AlWeatherSoundChannel
/*    */   extends AlSoundChannel
/*    */ {
/*    */   AlWeatherSoundChannel(int id, int _counter) {
/* 23 */     super(id, _counter);
/* 24 */     AL10.alSourcei(id, 4103, 1);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   synchronized void clientTick(float alpha) {
/* 31 */     if (isPlaying()) {
/*    */       
/* 33 */       updatePosAndVel(0.0F);
/* 34 */       int state = AL10.alGetSourcei(getId(), 4112);
/* 35 */       float fr = getSample().getFadeRate();
/* 36 */       if (fr <= 0.0F)
/*    */       {
/* 38 */         stop();
/*    */       }
/* 40 */       if ((Weather.getInstance()).rain > 0.1F) {
/*    */         
/* 42 */         if ((Weather.getInstance()).windForce > (Weather.getInstance()).rain) {
/* 43 */           setVol(((Weather.getInstance()).rain + (Weather.getInstance()).windForce) / 2.0F);
/*    */         } else {
/* 45 */           setVol((Weather.getInstance()).rain);
/*    */         } 
/* 47 */       } else if ((Weather.getInstance()).windForce > 0.1F) {
/* 48 */         setVol((Weather.getInstance()).windForce);
/*    */       } else {
/* 50 */         setVol(0.0F);
/* 51 */       }  float tvol = getVol();
/*    */       
/* 53 */       if (SoundEngine.playerIsInside)
/* 54 */         tvol *= 0.25F; 
/* 55 */       if (state != 4114) {
/*    */         
/* 57 */         stop();
/*    */       }
/* 59 */       else if (fr * getVol() > 0.0F) {
/*    */ 
/*    */ 
/*    */         
/* 63 */         AL10.alSourcef(getId(), 4106, fr * tvol);
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\sound\al\AlWeatherSoundChannel.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */