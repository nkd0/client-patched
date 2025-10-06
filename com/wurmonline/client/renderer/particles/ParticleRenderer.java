/*     */ package com.wurmonline.client.renderer.particles;
/*     */ 
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.client.job.Job;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.Frustum;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.cell.Cell;
/*     */ import com.wurmonline.client.stats.Stats;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Arrays;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ParticleRenderer
/*     */   implements Job
/*     */ {
/*  26 */   protected final List<AlphaParticle> alphaParticles = new ArrayList<>(256);
/*  27 */   protected AlphaParticle[] sortedParticles = new AlphaParticle[0];
/*     */   
/*  29 */   private final List<Particle> particles = new ArrayList<>(256);
/*     */   
/*     */   protected final World world;
/*     */   
/*     */   public ParticleRenderer(World world) {
/*  34 */     this.world = world;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void tick() {
/*  44 */     int count = 0;
/*  45 */     int fps = Stats.fps.get() + 1;
/*  46 */     boolean fpsLow = (fps < 16);
/*     */     
/*  48 */     if (Options.useNonAlphaParticles.value())
/*     */     {
/*  50 */       for (Iterator<Particle> it = this.particles.iterator(); it.hasNext(); ) {
/*     */         
/*  52 */         Particle particle = it.next();
/*  53 */         boolean alive = particle.gameTick();
/*  54 */         if (!alive || (fpsLow && count++ % fps == 0)) {
/*     */           
/*  56 */           it.remove();
/*  57 */           particle.delete();
/*     */         } 
/*     */       } 
/*     */     }
/*     */     
/*  62 */     if (Options.useAlphaParticles.value())
/*     */     {
/*  64 */       for (Iterator<AlphaParticle> it = this.alphaParticles.iterator(); it.hasNext(); ) {
/*     */         
/*  66 */         AlphaParticle particle = it.next();
/*     */         
/*  68 */         boolean alive = particle.gameTick();
/*  69 */         if (!alive || (fpsLow && count++ % fps == 0)) {
/*     */           
/*  71 */           it.remove();
/*  72 */           particle.delete();
/*     */         } 
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void addParticle(Particle particle) {
/*  80 */     if (particle instanceof AlphaParticle) {
/*     */       
/*  82 */       if (Options.useAlphaParticles.value())
/*     */       {
/*  84 */         this.alphaParticles.add((AlphaParticle)particle);
/*     */       
/*     */       }
/*     */     
/*     */     }
/*  89 */     else if (Options.useNonAlphaParticles.value()) {
/*     */       
/*  91 */       this.particles.add(particle);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void removeParticle(Particle particle) {
/*  98 */     if (!this.alphaParticles.remove(particle)) {
/*  99 */       this.particles.remove(particle);
/*     */     }
/*     */   }
/*     */   
/*     */   public void renderSolidParticles(Queue solidQueue, Queue waterQueue) {
/* 104 */     float alpha = this.world.getTickFraction();
/*     */     
/* 106 */     for (int i = 0; i < this.particles.size(); i++) {
/*     */       
/* 108 */       Particle particle = this.particles.get(i);
/*     */       
/* 110 */       Queue queue = (particle instanceof Fish) ? waterQueue : solidQueue;
/* 111 */       Frustum frustum = queue.getFrustum();
/* 112 */       if (particle.isVisible(frustum, alpha)) {
/*     */         
/* 114 */         float x = particle.getXValue(alpha);
/* 115 */         float y = particle.getYValue(alpha);
/* 116 */         Cell cell = this.world.getCellRenderer().findCell(x, y, 0);
/* 117 */         particle.render(queue, alpha, cell);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void renderAlphaParticles(Queue queue) {
/* 124 */     float alpha = this.world.getTickFraction();
/*     */     
/* 126 */     if (this.sortedParticles.length < this.alphaParticles.size())
/*     */     {
/* 128 */       this.sortedParticles = new AlphaParticle[this.alphaParticles.size() * 2];
/*     */     }
/*     */     
/* 131 */     float xCam = this.world.getPlayerPosX();
/* 132 */     float yCam = this.world.getPlayerPosY();
/* 133 */     float hCam = this.world.getPlayerPosH();
/* 134 */     int visibleParticles = 0; int i;
/* 135 */     for (i = 0; i < this.alphaParticles.size(); i++) {
/*     */ 
/*     */       
/* 138 */       AlphaParticle keyframeAlphaParticle = this.alphaParticles.get(i);
/* 139 */       if (keyframeAlphaParticle.isVisible(queue.getFrustum(), alpha)) {
/*     */         
/* 141 */         keyframeAlphaParticle.calcDistance(xCam, yCam, hCam, alpha);
/* 142 */         this.sortedParticles[visibleParticles++] = keyframeAlphaParticle;
/*     */       } 
/*     */     } 
/* 145 */     Arrays.sort((Object[])this.sortedParticles, 0, visibleParticles);
/*     */     
/* 147 */     for (i = 0; i < visibleParticles; i++) {
/*     */       
/* 149 */       float x = this.sortedParticles[i].getXValue(alpha);
/* 150 */       float y = this.sortedParticles[i].getYValue(alpha);
/* 151 */       Cell cell = this.world.getCellRenderer().findCell(x, y, 0);
/* 152 */       this.sortedParticles[i].render(queue, alpha, cell);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void execute(Object arg) {
/* 159 */     Queue queue = (Queue)arg;
/*     */     
/* 161 */     if (this.world.getPlayerLayer() != -1 && Options.useNonAlphaParticles.value()) {
/* 162 */       renderSolidParticles(queue, queue);
/*     */     }
/* 164 */     if (Options.useAlphaParticles.value())
/*     */     {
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
/*     */ 
/*     */ 
/*     */       
/* 224 */       renderAlphaParticles(queue);
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\particles\ParticleRenderer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */