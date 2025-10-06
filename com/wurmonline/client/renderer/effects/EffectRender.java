/*     */ package com.wurmonline.client.renderer.effects;
/*     */ 
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.client.job.Job;
/*     */ import com.wurmonline.client.renderer.Frustum;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.light.LightSource;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public final class EffectRender
/*     */   implements Job
/*     */ {
/*  14 */   private final List<Effect> effects = new ArrayList<>();
/*     */   
/*     */   private final World world;
/*     */ 
/*     */   
/*     */   public EffectRender(World world) {
/*  20 */     this.world = world;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void tick() {
/*  28 */     for (int i = 0; i < this.effects.size(); i++) {
/*     */       
/*  30 */       Effect effect = this.effects.get(i);
/*  31 */       boolean keep = effect.gameTick();
/*  32 */       if (!keep) {
/*     */         
/*  34 */         this.effects.remove(i);
/*  35 */         deleteEffect(effect);
/*  36 */         i--;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void execute(Object arg) {
/*  44 */     Queue queue = (Queue)arg;
/*  45 */     render(queue);
/*     */   }
/*     */ 
/*     */   
/*     */   private void render(Queue queue) {
/*  50 */     Frustum frustum = queue.getFrustum();
/*  51 */     float frac = this.world.getTickFraction();
/*  52 */     for (int i = 0; i < this.effects.size(); i++) {
/*     */       
/*  54 */       Effect effect = this.effects.get(i);
/*  55 */       if ((frustum.surfaceVisible && effect.getLayer() >= 0) || (frustum.cavesVisible && effect
/*  56 */         .getLayer() < 0))
/*     */       {
/*  58 */         effect.render(queue, frac);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addEffect(Effect effect) {
/*  69 */     this.effects.add(effect);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void removeEffect(Effect effect) {
/*  78 */     this.effects.remove(effect);
/*  79 */     deleteEffect(effect);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void clear() {
/*  87 */     for (Effect effect : this.effects)
/*  88 */       deleteEffect(effect); 
/*  89 */     this.effects.clear();
/*     */   }
/*     */ 
/*     */   
/*     */   private void deleteEffect(Effect effect) {
/*  94 */     if (effect == null)
/*     */       return; 
/*  96 */     effect.delete();
/*  97 */     if (effect instanceof LightSource) {
/*  98 */       this.world.getLightManager(effect.getLayer()).removeLight((LightSource)effect);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void renderDistortion(Queue queue) {
/* 108 */     float fraction = this.world.getTickFraction();
/* 109 */     for (int i = 0; i < this.effects.size(); i++) {
/*     */       
/* 111 */       Effect effect = this.effects.get(i);
/* 112 */       effect.renderDistortion(queue, fraction);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\effects\EffectRender.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */