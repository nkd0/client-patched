/*    */ package com.wurmonline.client.renderer.cell;
/*    */ 
/*    */ import com.wurmonline.client.renderer.Color;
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
/*    */ public class PlayerArmorEquipement
/*    */ {
/* 18 */   private String[] modelNames = new String[28];
/* 19 */   private boolean[] hasColour = new boolean[28];
/* 20 */   private Color[] color = new Color[28];
/* 21 */   private Color[] secondaryColor = new Color[28];
/* 22 */   private byte[] rarity = new byte[28];
/*    */ 
/*    */ 
/*    */   
/*    */   private boolean isChanged = true;
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void addEquipement(int equipmentSlot, String modelName, boolean hasColours, float red, float green, float blue, float secondaryRed, float secondaryGreen, float secondaryBlue, byte rarity1) {
/* 32 */     if (equipmentSlot >= 0 && equipmentSlot < 28) {
/*    */       
/* 34 */       this.modelNames[equipmentSlot] = modelName;
/* 35 */       this.hasColour[equipmentSlot] = hasColours;
/* 36 */       this.color[equipmentSlot] = new Color(red, green, blue, 1.0F);
/* 37 */       this.secondaryColor[equipmentSlot] = new Color(secondaryRed, secondaryGreen, secondaryBlue);
/* 38 */       this.rarity[equipmentSlot] = rarity1;
/*    */       
/* 40 */       this.isChanged = true;
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public String getEquipementModelName(int equipmentSlot) {
/* 46 */     if (equipmentSlot >= 0 && equipmentSlot < 28)
/*    */     {
/* 48 */       return this.modelNames[equipmentSlot];
/*    */     }
/*    */     
/* 51 */     return "Fail_Model";
/*    */   }
/*    */ 
/*    */   
/*    */   public byte getEquipementRarity(int equipmentSlot) {
/* 56 */     if (equipmentSlot >= 0 && equipmentSlot < 28)
/*    */     {
/* 58 */       return this.rarity[equipmentSlot];
/*    */     }
/*    */     
/* 61 */     return 0;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void removeEquipement(int equipmentSlot) {
/* 67 */     if (equipmentSlot >= 0 && equipmentSlot < 28) {
/*    */       
/* 69 */       this.modelNames[equipmentSlot] = null;
/* 70 */       this.hasColour[equipmentSlot] = false;
/* 71 */       this.color[equipmentSlot] = null;
/* 72 */       this.isChanged = true;
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public Color getColor(int equipmentSlot) {
/* 78 */     return this.color[equipmentSlot];
/*    */   }
/*    */ 
/*    */   
/*    */   public Color getSecondaryColor(int equipmentSlot) {
/* 83 */     return this.secondaryColor[equipmentSlot];
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean getIsChanged() {
/* 88 */     return this.isChanged;
/*    */   }
/*    */ 
/*    */   
/*    */   public void setIsChanged(boolean isChanged) {
/* 93 */     this.isChanged = isChanged;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\cell\PlayerArmorEquipement.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */