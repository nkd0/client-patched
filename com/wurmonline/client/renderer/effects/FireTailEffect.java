/*    */ package com.wurmonline.client.renderer.effects;
/*    */ 
/*    */ import com.wurmonline.client.game.World;
/*    */ import com.wurmonline.client.renderer.cell.ProjectileCellRenderable;
/*    */ import com.wurmonline.client.renderer.particles.FireParticle;
/*    */ import com.wurmonline.client.renderer.particles.Particle;
/*    */ import com.wurmonline.client.renderer.particles.SmokeParticle;
/*    */ import java.util.Random;
/*    */ 
/*    */ 
/*    */ public class FireTailEffect
/*    */   extends Effect
/*    */ {
/* 14 */   private static Random random = new Random();
/*    */   
/*    */   private float x;
/*    */   private float y;
/*    */   private float h;
/*    */   private final ProjectileCellRenderable projectil;
/*    */   
/*    */   public FireTailEffect(World world, ProjectileCellRenderable projectil) {
/* 22 */     super(world);
/* 23 */     this.projectil = projectil;
/* 24 */     this.x = projectil.getXPos();
/* 25 */     this.y = projectil.getYPos();
/* 26 */     this.h = projectil.getHPos();
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public FireTailEffect(World world, float x, float y, float h) {
/* 32 */     super(world);
/* 33 */     this.x = x;
/* 34 */     this.y = y;
/* 35 */     this.h = h + 100.0F;
/* 36 */     this.projectil = null;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean gameTick() {
/* 42 */     if (this.projectil != null) {
/*    */       
/* 44 */       this.x = this.projectil.getXPos();
/* 45 */       this.y = this.projectil.getYPos();
/* 46 */       this.h = this.projectil.getHPos();
/*    */     } 
/*    */     
/* 49 */     FireParticle fireParticle = new FireParticle(getWorld(), this.x, this.y, this.h, 1, random, 1, "img.sprite.smoke");
/*    */     
/* 51 */     getWorld().getWorldRenderer().addParticle((Particle)fireParticle);
/*    */ 
/*    */     
/* 54 */     SmokeParticle smokeParticle = new SmokeParticle(getWorld(), this.x + (float)(Math.random() - 0.5D) * 0.5F, this.y + (float)(Math.random() - 0.5D) * 0.5F, this.h + (float)(Math.random() - 0.5D) * 0.1F + 0.5F, 30, random, 0);
/*    */ 
/*    */     
/* 57 */     smokeParticle.setTexture("img.sprite.smoke");
/* 58 */     getWorld().getWorldRenderer().addParticle((Particle)smokeParticle);
/*    */     
/* 60 */     if (getWorld().getNearTerrainBuffer().getHeight((int)this.x / 4, (int)this.y / 4) > this.h) {
/*    */       
/* 62 */       for (int i = 0; i < 1000; i++) {
/*    */ 
/*    */ 
/*    */         
/* 66 */         FireParticle fire = new FireParticle(getWorld(), this.x + (float)Math.sin((0.3F * i)), this.y + (float)Math.cos((0.3F * i)), getWorld().getNearTerrainBuffer().getHeight((int)this.x / 4, (int)this.y / 4), 10, random, 1, "img.sprite.smoke");
/*    */         
/* 68 */         fire.setLife(0.3F);
/* 69 */         getWorld().getWorldRenderer().addParticle((Particle)fire);
/*    */       } 
/*    */       
/* 72 */       return false;
/*    */     } 
/*    */     
/* 75 */     return true;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\effects\FireTailEffect.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */