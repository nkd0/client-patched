/*     */ package com.wurmonline.client.renderer.particles;
/*     */ 
/*     */ import com.wurmonline.client.game.World;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Random;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class KeyframeAlphaParticle
/*     */   extends AlphaParticle
/*     */ {
/*  22 */   private final List<ParticleKeyFrame> keyframes = new ArrayList<>();
/*     */   
/*     */   private int time;
/*     */   
/*     */   private ParticleKeyFrame lastFrame;
/*     */   
/*     */   private ParticleKeyFrame nextFrame;
/*     */   
/*     */   private Iterator<ParticleKeyFrame> it;
/*     */   
/*     */   public KeyframeAlphaParticle(World world, float x, float y, float h, int life, Random random, int blendMode) {
/*  33 */     super(world, x, y, h, life, random, blendMode);
/*     */     
/*  35 */     this.xa = (random.nextFloat() - 0.5F) * 0.001F;
/*  36 */     this.ya = (random.nextFloat() - 0.5F) * 0.001F;
/*  37 */     this.ha = 0.0F;
/*  38 */     this.time = 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public void addKeyFrame(ParticleKeyFrame keyFrame) {
/*  43 */     this.keyframes.add(keyFrame);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean gameTick() {
/*  49 */     if (this.lastFrame == null) {
/*     */       
/*  51 */       this.it = this.keyframes.iterator();
/*  52 */       this.lastFrame = this.it.next();
/*  53 */       this.nextFrame = this.it.next();
/*     */     } 
/*     */     
/*  56 */     float alpha = (this.time - this.lastFrame.getTime()) / (this.nextFrame.getTime() - this.lastFrame.getTime());
/*     */     
/*  58 */     float xPos = getXValue();
/*  59 */     float yPos = getYValue();
/*  60 */     float hPos = getHValue();
/*     */     
/*  62 */     xPos += interp(this.lastFrame.getXa(), this.nextFrame.getXa(), alpha);
/*  63 */     yPos += interp(this.lastFrame.getYa(), this.nextFrame.getYa(), alpha);
/*  64 */     hPos += interp(this.lastFrame.getHa(), this.nextFrame.getHa(), alpha);
/*     */     
/*  66 */     setPosition(xPos, yPos, hPos);
/*     */     
/*  68 */     getSize().setValue(interp(this.lastFrame.getSize(), this.nextFrame.getSize(), alpha));
/*     */     
/*  70 */     getR().setValue(interp(this.lastFrame.getR(), this.nextFrame.getR(), alpha));
/*  71 */     getG().setValue(interp(this.lastFrame.getG(), this.nextFrame.getG(), alpha));
/*  72 */     getB().setValue(interp(this.lastFrame.getB(), this.nextFrame.getB(), alpha));
/*  73 */     getA().setValue(interp(this.lastFrame.getA(), this.nextFrame.getA(), alpha));
/*     */     
/*  75 */     if (this.lastFrame.hasRotation())
/*     */     {
/*  77 */       setRotation(interp(this.lastFrame.getRotation(), this.nextFrame.getRotation(), alpha));
/*     */     }
/*     */     
/*  80 */     this.time++;
/*     */     
/*  82 */     if (this.time > this.nextFrame.getTime())
/*     */     {
/*  84 */       if (this.it.hasNext()) {
/*     */         
/*  86 */         this.lastFrame = this.nextFrame;
/*  87 */         this.nextFrame = this.it.next();
/*     */       }
/*     */       else {
/*     */         
/*  91 */         return false;
/*     */       } 
/*     */     }
/*     */     
/*  95 */     super.gameTick();
/*     */     
/*  97 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void setPosition(float xPos, float yPos, float hPos) {
/* 102 */     setXValue(xPos);
/* 103 */     setYValue(yPos);
/* 104 */     setHValue(hPos);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\particles\KeyframeAlphaParticle.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */