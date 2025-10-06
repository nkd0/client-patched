/*    */ package com.wurmonline.client.renderer.effects;
/*    */ 
/*    */ import com.wurmonline.client.game.World;
/*    */ import com.wurmonline.client.renderer.CreatureData;
/*    */ import com.wurmonline.client.renderer.cell.CellRenderable;
/*    */ import com.wurmonline.client.renderer.cell.CreatureCellRenderable;
/*    */ import java.util.Random;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ public class Tentacles
/*    */   extends Effect
/*    */ {
/*    */   private final CreatureCellRenderable creatureCellRenderable;
/*    */   private boolean remove;
/*    */   
/*    */   public Tentacles(World world, int tileX, int tileY, int layer) {
/* 29 */     super(world); float hPosition;
/* 30 */     this.remove = false;
/*    */     
/* 32 */     Random random = new Random();
/* 33 */     float xPosition = (tileX * 4) + 0.5F + random.nextInt(3);
/* 34 */     float yPosition = (tileY * 4) + 0.5F + random.nextInt(3);
/*    */ 
/*    */     
/* 37 */     if (layer == 0) {
/*    */       
/* 39 */       hPosition = world.getNearTerrainBuffer().getInterpolatedHeight(xPosition, yPosition);
/*    */     }
/*    */     else {
/*    */       
/* 43 */       hPosition = world.getCaveBuffer().getInterpolatedFloor(xPosition, yPosition);
/*    */     } 
/*    */ 
/*    */     
/* 47 */     String[] endname = new String[3];
/* 48 */     endname[0] = "one";
/* 49 */     endname[1] = "two";
/* 50 */     endname[2] = "three";
/*    */ 
/*    */     
/* 53 */     CreatureData creature = new CreatureData(1L, "model.spell.tentacles." + endname[random.nextInt(3)], "Tentacles", (byte)0, xPosition, yPosition, hPosition, random.nextFloat() * 360.0F, layer, false, (byte)0, (byte)0, (byte)0, -10L, (byte)0);
/*    */     
/* 55 */     this.creatureCellRenderable = new CreatureCellRenderable(world, creature);
/* 56 */     this.creatureCellRenderable.initialize();
/* 57 */     this.creatureCellRenderable.setPercentHealth(100.0F);
/*    */     
/* 59 */     world.getCellRenderer().addRenderable((CellRenderable)this.creatureCellRenderable);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean gameTick() {
/* 65 */     return !this.remove;
/*    */   }
/*    */ 
/*    */   
/*    */   public void remove() {
/* 70 */     getWorld().getCellRenderer().removeRenderable((CellRenderable)this.creatureCellRenderable, true);
/* 71 */     this.remove = true;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\effects\Tentacles.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */