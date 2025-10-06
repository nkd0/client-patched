/*     */ package org.newdawn.slick.openal;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class AudioImpl
/*     */   implements Audio
/*     */ {
/*     */   private SoundStore store;
/*     */   private int buffer;
/*  14 */   private int index = -1;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   AudioImpl(SoundStore store, int buffer) {
/*  23 */     this.store = store;
/*  24 */     this.buffer = buffer;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getBufferID() {
/*  34 */     return this.buffer;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected AudioImpl() {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void stop() {
/*  48 */     if (this.index != -1) {
/*  49 */       this.store.stopSource(this.index);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isPlaying() {
/*  57 */     if (this.index != -1) {
/*  58 */       return this.store.isPlaying(this.index);
/*     */     }
/*     */     
/*  61 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int playAsSoundEffect(float pitch, float gain, boolean loop) {
/*  68 */     this.index = this.store.playAsSound(this.buffer, pitch, gain, loop);
/*  69 */     return this.store.getSource(this.index);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int playAsSoundEffect(float pitch, float gain, boolean loop, float x, float y, float z) {
/*  77 */     this.index = this.store.playAsSoundAt(this.buffer, pitch, gain, loop, x, y, z);
/*  78 */     return this.store.getSource(this.index);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int playAsMusic(float pitch, float gain, boolean loop) {
/*  85 */     this.store.playAsMusic(this.buffer, pitch, gain, loop);
/*  86 */     this.index = 0;
/*  87 */     return this.store.getSource(0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void pauseMusic() {
/*  94 */     SoundStore.get().pauseLoop();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void restartMusic() {
/* 101 */     SoundStore.get().restartLoop();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\newdawn\slick\openal\AudioImpl.class
 * Java compiler version: 4 (48.0)
 * JD-Core Version:       1.1.3
 */