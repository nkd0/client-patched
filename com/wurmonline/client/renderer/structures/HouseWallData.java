/*    */ package com.wurmonline.client.renderer.structures;
/*    */ 
/*    */ import com.wurmonline.shared.constants.StructureConstantsEnum;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class HouseWallData
/*    */   extends WallData
/*    */ {
/*    */   private final HouseData house;
/*    */   private String doorname;
/*    */   
/*    */   HouseWallData(long id, HouseData house, int x, int y, int offseth, byte dir, StructureConstantsEnum typeId, boolean reversed, byte layer, String doorName, boolean overrideReverse) {
/* 28 */     super(id, x, y, offseth, dir, typeId, reversed, layer, overrideReverse);
/* 29 */     this.house = house;
/* 30 */     this.doorname = doorName;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public String getHoverName() {
/* 36 */     if (this.house == null) {
/*    */       
/* 38 */       if (this.doorname == null)
/* 39 */         return "(" + super.getHoverName() + ")"; 
/* 40 */       return this.doorname;
/*    */     } 
/* 42 */     if (this.doorname == null)
/* 43 */       return this.house.getName() + " (" + super.getHoverName() + ")"; 
/* 44 */     return this.house.getName() + " - " + this.doorname;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean targetMatches(int targetMask) {
/* 50 */     return ((targetMask & 0x800) != 0);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\structures\HouseWallData.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */