/*    */ package org.newdawn.slick.openal;
/*    */ 
/*    */ import ibxm.Module;
/*    */ import ibxm.OpenALMODPlayer;
/*    */ import java.io.IOException;
/*    */ import java.io.InputStream;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class MODSound
/*    */   extends AudioImpl
/*    */ {
/* 16 */   private static OpenALMODPlayer player = new OpenALMODPlayer();
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private Module module;
/*    */ 
/*    */ 
/*    */   
/*    */   private SoundStore store;
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public MODSound(SoundStore store, InputStream in) throws IOException {
/* 31 */     this.store = store;
/* 32 */     this.module = OpenALMODPlayer.loadModule(in);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public int playAsMusic(float pitch, float gain, boolean loop) {
/* 39 */     player.play(this.module, this.store.getSource(0), loop, SoundStore.get().isMusicOn());
/* 40 */     player.setup(pitch, 1.0F);
/* 41 */     this.store.setMusicVolume(gain);
/*    */     
/* 43 */     this.store.setMOD(this);
/*    */     
/* 45 */     return this.store.getSource(0);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void poll() {
/* 52 */     player.update();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public int playAsSoundEffect(float pitch, float gain, boolean loop) {
/* 59 */     return -1;
/*    */   }
/*    */   
/*    */   public void stop() {
/* 63 */     this.store.setMOD(null);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\newdawn\slick\openal\MODSound.class
 * Java compiler version: 4 (48.0)
 * JD-Core Version:       1.1.3
 */