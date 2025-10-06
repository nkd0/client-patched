/*     */ package com.wurmonline.client.renderer.model.collada;
/*     */ 
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.client.sound.MovableSoundSource;
/*     */ import com.wurmonline.client.sound.SoundSource;
/*     */ 
/*     */ public class ColladaAnimationSound
/*     */ {
/*     */   private String name;
/*     */   private float[] time;
/*     */   private boolean[] shouldPlay;
/*     */   private int[] soundCount;
/*     */   
/*     */   public ColladaAnimationSound(String name, float[] time) {
/*  15 */     this.name = name;
/*  16 */     this.time = time;
/*  17 */     this.shouldPlay = new boolean[time.length]; int i;
/*  18 */     for (i = 0; i < this.shouldPlay.length; i++)
/*     */     {
/*  20 */       this.shouldPlay[i] = true;
/*     */     }
/*     */     
/*  23 */     this.soundCount = new int[time.length];
/*  24 */     for (i = 0; i < this.soundCount.length; i++)
/*     */     {
/*  26 */       this.soundCount[i] = 0;
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ColladaAnimationSound(ColladaAnimationSound original) {
/*  39 */     this.name = original.name;
/*  40 */     this.time = original.time;
/*     */     
/*  42 */     this.shouldPlay = new boolean[this.time.length]; int i;
/*  43 */     for (i = 0; i < this.shouldPlay.length; i++)
/*     */     {
/*  45 */       this.shouldPlay[i] = true;
/*     */     }
/*     */     
/*  48 */     this.soundCount = new int[this.time.length];
/*  49 */     for (i = 0; i < this.soundCount.length; i++)
/*     */     {
/*  51 */       this.soundCount[i] = 0;
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void playSound(World world, MovableSoundSource fixedSoundSource, float timeInSeconds, int whenToPlayAnimationSound) {
/*  57 */     for (int i = 0; i < this.time.length; i++) {
/*     */       
/*  59 */       if (timeInSeconds >= this.time[i])
/*     */       {
/*  61 */         if (this.shouldPlay[i]) {
/*     */ 
/*     */           
/*  64 */           if (whenToPlayAnimationSound == 0) {
/*     */             
/*  66 */             world.getSoundEngine().play(this.name, (SoundSource)fixedSoundSource, 1.0F, 5.0F, 1.0F, false, false);
/*     */ 
/*     */ 
/*     */           
/*     */           }
/*  71 */           else if (this.soundCount[i] >= whenToPlayAnimationSound) {
/*     */             
/*  73 */             world.getSoundEngine().play(this.name, (SoundSource)fixedSoundSource, 1.0F, 5.0F, 1.0F, false, false);
/*  74 */             this.soundCount[i] = 0;
/*     */           }
/*     */           else {
/*     */             
/*  78 */             this.soundCount[i] = this.soundCount[i] + 1;
/*     */           } 
/*     */ 
/*     */           
/*  82 */           this.shouldPlay[i] = false;
/*     */         } 
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void reset() {
/*  90 */     for (int i = 0; i < this.shouldPlay.length; i++)
/*     */     {
/*  92 */       this.shouldPlay[i] = true;
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void resetIfInsideLoop(float loopStartTime) {
/*  98 */     for (int i = 0; i < this.time.length; i++) {
/*     */       
/* 100 */       if (this.time[i] >= loopStartTime)
/*     */       {
/* 102 */         if (!this.shouldPlay[i])
/*     */         {
/* 104 */           this.shouldPlay[i] = true;
/*     */         }
/*     */       }
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\model\collada\ColladaAnimationSound.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */