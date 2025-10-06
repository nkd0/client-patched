/*    */ package com.wurmonline.client.renderer;
/*    */ 
/*    */ import com.wurmonline.client.renderer.cell.CreatureCellRenderable;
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
/*    */ 
/*    */ 
/*    */ public class CreatureData
/*    */   extends ObjectData
/*    */ {
/*    */   private byte kingdomId;
/*    */   private final byte bloodKingdom;
/*    */   private final byte modifier;
/*    */   
/*    */   public CreatureData(long id, String modelName, String name, byte materialId, float x, float y, float h, float rot, int layer, boolean _floating, byte creatureKingdomId, byte rarity, byte bloodKingdom, long bridgeId, byte modifier) {
/* 31 */     super(id, name, "", modelName, materialId, x, y, h, rot, layer, _floating, "", (short)0, rarity, bridgeId);
/*    */     
/* 33 */     this.kingdomId = creatureKingdomId;
/* 34 */     this.bloodKingdom = bloodKingdom;
/* 35 */     this.modifier = modifier;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public CreatureData(long id, String modelName, String name, byte materialId, float x, float y, float h, float rot, int layer, boolean _floating, byte bloodKingdom, long bridgeId, byte modifier) {
/* 43 */     super(id, name, "", modelName, materialId, x, y, h, rot, layer, _floating, "", (short)0, (byte)0, bridgeId);
/*    */ 
/*    */     
/* 46 */     this.kingdomId = -1;
/* 47 */     this.bloodKingdom = bloodKingdom;
/* 48 */     this.modifier = modifier;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public final void setRenderable(CreatureCellRenderable aRenderable) {}
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void setKingdom(byte newKingdomId) {
/* 61 */     this.kingdomId = newKingdomId;
/*    */   }
/*    */ 
/*    */   
/*    */   public byte getKingdomId() {
/* 66 */     return this.kingdomId;
/*    */   }
/*    */ 
/*    */   
/*    */   public byte getBloodKingdom() {
/* 71 */     return this.bloodKingdom;
/*    */   }
/*    */ 
/*    */   
/*    */   public byte getModifier() {
/* 76 */     return this.modifier;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\CreatureData.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */