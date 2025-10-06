/*    */ package org.newdawn.slick.openal;
/*    */ 
/*    */ import java.io.IOException;
/*    */ import org.newdawn.slick.util.Log;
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
/*    */ public class StreamSound
/*    */   extends AudioImpl
/*    */ {
/*    */   private OpenALStreamPlayer player;
/*    */   
/*    */   public StreamSound(OpenALStreamPlayer player) {
/* 23 */     this.player = player;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean isPlaying() {
/* 30 */     return SoundStore.get().isPlaying(this.player);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public int playAsMusic(float pitch, float gain, boolean loop) {
/*    */     try {
/* 38 */       this.player.setup(pitch, 1.0F);
/* 39 */       SoundStore.get().setMusicVolume(gain);
/* 40 */       this.player.play(loop);
/* 41 */       SoundStore.get().setStream(this.player);
/* 42 */     } catch (IOException e) {
/* 43 */       Log.error("Failed to read OGG source: " + this.player.getSource());
/*    */     } 
/*    */     
/* 46 */     return SoundStore.get().getSource(0);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public int playAsSoundEffect(float pitch, float gain, boolean loop, float x, float y, float z) {
/* 53 */     return playAsMusic(pitch, gain, loop);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public int playAsSoundEffect(float pitch, float gain, boolean loop) {
/* 60 */     return playAsMusic(pitch, gain, loop);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void stop() {
/* 67 */     SoundStore.get().setStream(null);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\newdawn\slick\openal\StreamSound.class
 * Java compiler version: 4 (48.0)
 * JD-Core Version:       1.1.3
 */