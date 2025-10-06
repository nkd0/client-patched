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
/*    */ 
/*    */ public class HouseRoofData
/*    */   extends RoofData
/*    */ {
/*    */   private final HouseData house;
/*    */   final long id;
/*    */   
/*    */   HouseRoofData(long id, HouseData house, int x, int y, int offsetHeight, byte layer, StructureConstants.FloorType roofType, StructureConstants.FloorMaterial roofMaterial, StructureConstants.FloorState roofState, float rotation, byte specialRoofId) {
/* 24 */     super(id, x, y, offsetHeight, layer, roofType, roofMaterial, roofState, rotation, specialRoofId);
/* 25 */     this.id = id;
/* 26 */     this.house = house;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public String getHoverName() {
/* 32 */     return this.house.getName() + " (" + super.getHoverName() + ")";
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean targetMatches(int targetMask) {
/* 38 */     return ((targetMask & 0x800) != 0);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\structures\HouseRoofData.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */