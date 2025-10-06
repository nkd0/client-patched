/*    */ package com.wurmonline.client.renderer.structures;
/*    */ 
/*    */ import com.wurmonline.shared.constants.StructureConstants;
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
/*    */ public class HouseFloorData
/*    */   extends FloorData
/*    */ {
/*    */   private final HouseData house;
/*    */   
/*    */   HouseFloorData(long id, HouseData house, int x, int y, int offsetHeight, StructureConstants.FloorType floorType, StructureConstants.FloorMaterial floorMaterial, StructureConstants.FloorState floorState, byte layer, byte dir) {
/* 22 */     super(id, x, y, offsetHeight, floorType, floorMaterial, floorState, layer, dir);
/* 23 */     this.house = house;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public String getHoverName() {
/* 29 */     return this.house.getName() + " (" + super.getHoverName() + ")";
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean targetMatches(int targetMask) {
/* 35 */     return ((targetMask & 0x800) != 0);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\structures\HouseFloorData.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */