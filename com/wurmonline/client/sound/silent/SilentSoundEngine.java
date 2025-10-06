/*     */ package com.wurmonline.client.sound.silent;
/*     */ 
/*     */ import com.wurmonline.client.resources.ResourceUrl;
/*     */ import com.wurmonline.client.sound.MovementSound;
/*     */ import com.wurmonline.client.sound.Sample;
/*     */ import com.wurmonline.client.sound.SoundEngine;
/*     */ import com.wurmonline.client.sound.SoundListener;
/*     */ import com.wurmonline.client.sound.SoundSource;
/*     */ import com.wurmonline.shared.constants.BridgeConstants;
/*     */ 
/*     */ public final class SilentSoundEngine
/*     */   extends SoundEngine<SilentSample>
/*     */ {
/*  14 */   private final SilentSample silentSample = new SilentSample();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setListener(SoundListener soundListener) {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setReferenceDistance(float distance) {}
/*     */ 
/*     */ 
/*     */   
/*     */   public void shutDown() {
/*  29 */     stopThreads();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean fadeOutMusic() {
/*  35 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public SilentSample createSample(ResourceUrl url) {
/*  41 */     return this.silentSample;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void play(SilentSample sample, SoundSource soundSource, float volume, float priority, float rate, boolean isPersonal, boolean isLooping) {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void playMusic(SilentSample sample, SoundSource soundSource, float volume, float priority, float rate, boolean isPersonal) {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void playBuzzLeft(SilentSample sample) {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void playBuzzRight(SilentSample sample) {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void playFootstep(SilentSample sample, SoundSource soundSource, float volume, float priority, float rate, boolean isPersonal, boolean loop, int channel) {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public SilentSample getSample(int channel) {
/*  73 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void playWeatherLeft(SilentSample sample, float volume) {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void playWeatherRight(SilentSample sample, float volume) {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void playPersonalLeft(SilentSample sample, float volume) {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void playPersonalRight(SilentSample sample, float volume) {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void playTimeOfDay(SilentSample sample, SoundSource soundSource, int channel, float volume) {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void clientTick(float alpha) {
/* 105 */     checkPlayLoadedSamples();
/*     */   }
/*     */   
/*     */   public void playCreatureMoved(float waterBorder, String creatureName, float posx, float posy, float posh, boolean self, float walkSpeed, int layer, int counter, MovementSound.MovementType movementType, BridgeConstants.BridgeMaterial bridgeMaterial, MovementSound.MovementSwim swim) {}
/*     */   
/*     */   public void stopPersonalSounds() {}
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\sound\silent\SilentSoundEngine.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */