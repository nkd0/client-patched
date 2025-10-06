/*     */ package com.wurmonline.client.renderer.effects;
/*     */ 
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.client.renderer.CreatureData;
/*     */ import com.wurmonline.client.renderer.cell.CellRenderable;
/*     */ import com.wurmonline.client.renderer.cell.CreatureCellRenderable;
/*     */ import com.wurmonline.client.renderer.particles.Gas;
/*     */ import com.wurmonline.client.renderer.particles.Particle;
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
/*     */ 
/*     */ public class FungusTrap
/*     */   extends Effect
/*     */ {
/*     */   private final float xPosition;
/*     */   private float hPosition;
/*     */   private final float yPosition;
/*     */   private float scale;
/*     */   private final CreatureCellRenderable creatureCellRenderable;
/*     */   private boolean remove = false;
/*     */   private final Random random;
/*  32 */   private float time = 10.0F;
/*     */ 
/*     */   
/*     */   public FungusTrap(World world, int tileX, int tileY, int layer, int heightOffset) {
/*  36 */     super(world);
/*  37 */     this.random = new Random();
/*     */     
/*  39 */     this.xPosition = (tileX * 4) + 0.5F + this.random.nextInt(3);
/*  40 */     this.yPosition = (tileY * 4) + 0.5F + this.random.nextInt(3);
/*     */     
/*  42 */     if (layer == 0) {
/*     */       
/*  44 */       if (heightOffset == 0) {
/*  45 */         this.hPosition = world.getNearTerrainBuffer().getInterpolatedHeight(this.xPosition, this.yPosition) - 0.2F;
/*     */       } else {
/*  47 */         this.hPosition = heightOffset / 10.0F;
/*     */       } 
/*     */     } else {
/*     */       
/*  51 */       this.hPosition = world.getCaveBuffer().getInterpolatedFloor(this.xPosition, this.yPosition) - 0.2F;
/*     */     } 
/*     */     
/*  54 */     this.scale = 0.0F;
/*     */     
/*  56 */     String[] endname = new String[3];
/*  57 */     endname[0] = "one";
/*  58 */     endname[1] = "two";
/*  59 */     endname[2] = "three";
/*     */     
/*  61 */     CreatureData creature = new CreatureData(1L, "model.spell.mushroom." + endname[this.random.nextInt(3)], "Fungus Trap", (byte)0, this.xPosition, this.yPosition, this.hPosition, 0.0F, layer, false, (byte)-1, (byte)0, (byte)0, -10L, (byte)0);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  68 */     this.creatureCellRenderable = new CreatureCellRenderable(world, creature);
/*  69 */     this.creatureCellRenderable.initialize();
/*  70 */     this.creatureCellRenderable.setScale(this.scale, this.scale, this.scale);
/*  71 */     this.creatureCellRenderable.setPercentHealth(100.0F);
/*  72 */     world.getCellRenderer().addRenderable((CellRenderable)this.creatureCellRenderable);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean gameTick() {
/*  78 */     this.time++;
/*  79 */     if (this.scale < 2.0F) {
/*     */       
/*  81 */       this.scale += 0.05F;
/*  82 */       this.creatureCellRenderable.setScale(this.scale, this.scale, this.scale);
/*     */     }
/*  84 */     else if (this.time > 5.0F) {
/*     */       
/*  86 */       float xDirection = 2.0F * this.random.nextFloat() - 1.0F;
/*  87 */       float yDirection = 2.0F * this.random.nextFloat() - 1.0F;
/*  88 */       float len = (float)Math.sqrt((xDirection * xDirection + yDirection * yDirection));
/*     */       
/*  90 */       Gas poisonGas = new Gas(getWorld(), this.xPosition, this.yPosition, this.hPosition, 1, new Random(), 1, 0.0F, 1.0F, 0.0F, xDirection / len, yDirection / len, 1.0F, 1.0F, 1.0F);
/*     */ 
/*     */       
/*  93 */       getWorld().getWorldRenderer().addParticle((Particle)poisonGas);
/*     */       
/*  95 */       this.time = 0.0F;
/*     */     } 
/*     */     
/*  98 */     if (this.remove)
/*     */     {
/* 100 */       return false;
/*     */     }
/*     */     
/* 103 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void remove() {
/* 108 */     getWorld().getCellRenderer().removeRenderable((CellRenderable)this.creatureCellRenderable, true);
/*     */     
/* 110 */     this.remove = true;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\effects\FungusTrap.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */