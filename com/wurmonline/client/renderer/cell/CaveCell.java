/*    */ package com.wurmonline.client.renderer.cell;
/*    */ 
/*    */ import com.wurmonline.client.game.World;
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
/*    */ public final class CaveCell
/*    */   extends Cell
/*    */ {
/*    */   public CaveCell(World world) {
/* 19 */     super(world, -1);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   boolean updateTrees() {
/* 25 */     return false;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   void updateVolume() {
/* 31 */     super.updateVolume();
/*    */     
/* 33 */     this.volume.growToFit((getXPos() * 64), -1000.0F, (getYPos() * 64), ((
/* 34 */         getXPos() + 1) * 64), 1000.0F, ((getYPos() + 1) * 64));
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\cell\CaveCell.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */