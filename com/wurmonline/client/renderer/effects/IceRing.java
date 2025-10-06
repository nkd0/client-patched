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
/*    */ public class IceRing
/*    */   extends Effect
/*    */ {
/*    */   private final CellRenderable target;
/*    */   private final float duration;
/*    */   private float time;
/*    */   private final CreatureCellRenderable model;
/*    */   private float hPosition;
/*    */   private boolean animationDone = false;
/*    */   
/*    */   public IceRing(World world, CellRenderable target, float duration) {
/* 25 */     super(world);
/* 26 */     this.target = target;
/* 27 */     this.duration = duration;
/* 28 */     this.time = 0.0F;
/*    */     
/* 30 */     this.hPosition = target.getHPos() - 2.0F;
/*    */     
/* 32 */     this
/*    */       
/* 34 */       .model = new CreatureCellRenderable(world, new CreatureData(0L, "model.spell.icering", "Ice Ring", (byte)0, target.getXPos(), target.getYPos(), this.hPosition, 0.0F, target.getLayer(), false, (byte)0, (byte)0, (byte)0, -10L, (byte)0));
/* 35 */     this.model.initialize();
/*    */     
/* 37 */     world.getCellRenderer().addRenderable((CellRenderable)this.model);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean gameTick() {
/* 44 */     if (this.hPosition < this.target.getHPos() && !this.animationDone) {
/*    */       
/* 46 */       this.hPosition += 0.1F;
/*    */     }
/*    */     else {
/*    */       
/* 50 */       this.hPosition = this.target.getHPos();
/* 51 */       this.animationDone = true;
/*    */     } 
/*    */     
/* 54 */     this.model.setPosImmediately(this.target.getXPos(), this.target.getYPos(), this.hPosition, true, false);
/* 55 */     this.time++;
/*    */     
/* 57 */     if (this.time > this.duration) {
/*    */       
/* 59 */       getWorld().getCellRenderer().removeRenderable((CellRenderable)this.model, true);
/* 60 */       return false;
/*    */     } 
/*    */     
/* 63 */     return true;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\effects\IceRing.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */