/*     */ package com.wurmonline.client.sound;public final class SoundPlayerInstruction<E extends Sample> { private final E sample; private final float volume;
/*     */   private final float priority;
/*     */   private final float rate;
/*     */   private final SoundSource soundSource;
/*     */   private final boolean looping;
/*     */   
/*   7 */   public enum SoundType { EVENT, AMBIENT, MUSIC, BUZZ, FOOTSTEP, PERSONAL, WEATHER_LEFT, WEATHER_RIGHT; }
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean personalLeft = false;
/*     */ 
/*     */   
/*     */   private boolean buzzLeft = false;
/*     */ 
/*     */   
/*     */   private boolean isPersonal;
/*     */ 
/*     */   
/*     */   private final int channel;
/*     */ 
/*     */   
/*     */   private final SoundType type;
/*     */ 
/*     */ 
/*     */   
/*     */   public SoundPlayerInstruction(E sam, float vol, float prio, float _rate, SoundType _type, SoundSource source, int _channel, boolean _looping, boolean _isPersonal) {
/*  28 */     this.sample = sam;
/*  29 */     this.volume = vol;
/*  30 */     this.priority = prio;
/*  31 */     this.rate = _rate;
/*  32 */     this.type = _type;
/*  33 */     this.soundSource = source;
/*     */ 
/*     */     
/*  36 */     this.channel = _channel;
/*  37 */     this.looping = _looping;
/*  38 */     this.isPersonal = _isPersonal;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   SoundPlayerInstruction(E sam, float vol, float prio, float _rate, SoundType _type, SoundSource source, boolean _looping, boolean _isPersonal) {
/*  44 */     this(sam, vol, prio, _rate, _type, source, -1, _looping, _isPersonal);
/*     */   }
/*     */ 
/*     */   
/*     */   SoundPlayerInstruction(E sam, SoundType _type) {
/*  49 */     this(sam, 1.0F, 1.0F, 1.0F, _type, null, -1, false, false);
/*     */   }
/*     */ 
/*     */   
/*     */   SoundPlayerInstruction(E sam, float vol, SoundType _type) {
/*  54 */     this(sam, vol, 1.0F, 1.0F, _type, null, -1, false, false);
/*     */   }
/*     */ 
/*     */   
/*     */   E getSample() {
/*  59 */     return this.sample;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   float getVolume() {
/*  67 */     return this.volume;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   float getPriority() {
/*  75 */     return this.priority;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   float getRate() {
/*  83 */     return this.rate;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   boolean isLooping() {
/*  92 */     return this.looping;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   SoundSource getSoundSource() {
/* 100 */     return this.soundSource;
/*     */   }
/*     */ 
/*     */   
/*     */   final SoundType getSoundType() {
/* 105 */     return this.type;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   boolean isPersonalLeft() {
/* 113 */     return this.personalLeft;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void setPersonalLeft(boolean aPersonalleft) {
/* 122 */     this.personalLeft = aPersonalleft;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void setBuzzLeft(boolean aBuzzLeft) {
/* 131 */     this.buzzLeft = aBuzzLeft;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   boolean isBuzzLeft() {
/* 139 */     return this.buzzLeft;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   boolean getPersonal() {
/* 147 */     return this.isPersonal;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   int getChannel() {
/* 155 */     return this.channel;
/*     */   } }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\sound\SoundPlayerInstruction.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */