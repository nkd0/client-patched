/*    */ package com.wurmonline.client.renderer.effects;
/*    */ 
/*    */ import com.wurmonline.client.game.World;
/*    */ import com.wurmonline.client.renderer.cell.CellRenderable;
/*    */ import com.wurmonline.client.renderer.cell.ProjectileCellRenderable;
/*    */ import com.wurmonline.client.util.SecureStrings;
/*    */ 
/*    */ 
/*    */ public class StickTrap
/*    */   extends Effect
/*    */ {
/*    */   private final float xPosition;
/*    */   private final float yPosition;
/*    */   private float hPosition;
/*    */   private final float maxHPos;
/*    */   private final ProjectileCellRenderable model;
/*    */   private float time;
/*    */   private float alpha;
/*    */   
/*    */   public StickTrap(World world, int tileX, int tileY) {
/* 21 */     super(world);
/* 22 */     this.xPosition = (tileX * 4 + 2);
/* 23 */     this.yPosition = (tileY * 4 + 2);
/* 24 */     this.hPosition = world.getNearTerrainBuffer().getInterpolatedHeight(this.xPosition, this.yPosition) - 2.0F;
/* 25 */     this.maxHPos = world.getNearTerrainBuffer().getInterpolatedHeight(this.xPosition, this.yPosition);
/*    */     
/* 27 */     this.time = 0.0F;
/* 28 */     this.alpha = 0.0F;
/*    */     
/* 30 */     this.model = new ProjectileCellRenderable("Stick Trap", new SecureStrings("model.trap.sticks"), this.xPosition, this.hPosition, this.yPosition, 0.0F, 0);
/* 31 */     this.model.initialize();
/*    */     
/* 33 */     this.model.setTransparency(true, 0, this.alpha);
/* 34 */     world.getCellRenderer().addRenderable((CellRenderable)this.model);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean gameTick() {
/* 40 */     this.time += 0.041666668F;
/* 41 */     if (this.hPosition < this.maxHPos) {
/*    */       
/* 43 */       this.hPosition += 0.5F;
/* 44 */       this.model.setPosition(this.xPosition, this.yPosition, this.hPosition);
/*    */     } 
/*    */     
/* 47 */     if (this.time > 20.0F) {
/*    */ 
/*    */       
/* 50 */       this.alpha += 0.041666668F;
/* 51 */       this.model.setTransparency(true, 0, this.alpha);
/*    */       
/* 53 */       if (this.alpha > 1.0F) {
/*    */         
/* 55 */         getWorld().getCellRenderer().removeRenderable((CellRenderable)this.model, true);
/* 56 */         return false;
/*    */       } 
/*    */     } 
/*    */     
/* 60 */     return true;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\effects\StickTrap.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */