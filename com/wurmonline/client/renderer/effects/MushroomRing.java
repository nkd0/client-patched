/*    */ package com.wurmonline.client.renderer.effects;
/*    */ 
/*    */ import com.wurmonline.client.game.World;
/*    */ import com.wurmonline.client.renderer.CreatureData;
/*    */ import com.wurmonline.client.renderer.cell.CellRenderable;
/*    */ import com.wurmonline.client.renderer.cell.CreatureCellRenderable;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class MushroomRing
/*    */   extends Effect
/*    */ {
/*    */   private final CellRenderable target;
/*    */   private final float duration;
/*    */   private float hPosition;
/*    */   private float time;
/*    */   private boolean animationDone;
/*    */   private final CreatureCellRenderable model;
/*    */   
/*    */   public MushroomRing(World world, CellRenderable target, float duration) {
/* 25 */     super(world);
/* 26 */     this.target = target;
/* 27 */     this.duration = duration;
/* 28 */     this.hPosition = target.getHPos() - 2.0F;
/* 29 */     this.time = 0.0F;
/*    */     
/* 31 */     this
/* 32 */       .model = new CreatureCellRenderable(world, new CreatureData(0L, "model.spell.shroomring", "Ice Ring", (byte)0, target.getXPos(), target.getYPos(), this.hPosition, 0.0F, target.getLayer(), false, (byte)0, (byte)0, (byte)0, -10L, (byte)0));
/*    */     
/* 34 */     this.model.initialize();
/* 35 */     world.getCellRenderer().addRenderable((CellRenderable)this.model);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean gameTick() {
/* 41 */     if (this.hPosition < this.target.getHPos() && !this.animationDone) {
/*    */       
/* 43 */       this.hPosition += 0.1F;
/*    */     }
/*    */     else {
/*    */       
/* 47 */       this.hPosition = this.target.getHPos();
/* 48 */       this.animationDone = true;
/*    */     } 
/*    */     
/* 51 */     this.model.setPosImmediately(this.target.getXPos(), this.target.getYPos(), this.hPosition, true, false);
/*    */     
/* 53 */     if (this.time > this.duration) {
/*    */       
/* 55 */       getWorld().getCellRenderer().removeRenderable((CellRenderable)this.model, true);
/* 56 */       return false;
/*    */     } 
/*    */     
/* 59 */     this.time++;
/*    */     
/* 61 */     return true;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\effects\MushroomRing.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */