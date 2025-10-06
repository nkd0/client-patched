/*    */ package com.wurmonline.client.options.keybinding;
/*    */ 
/*    */ public enum PlayerKeybindCategory
/*    */ {
/*  5 */   MOVEMENT("Movement", true),
/*  6 */   HUD("HUD", true),
/*  7 */   ACTION("Action", true),
/*  8 */   CRAFTING("Crafting", true),
/*  9 */   ITEM("Item", true),
/* 10 */   CREATURE("Creature", true),
/* 11 */   TERRAFORM("Terraform", true),
/* 12 */   NATURE("Nature", true),
/* 13 */   FIGHTING("Fighting", true),
/* 14 */   PRIEST("Priest", true),
/* 15 */   SPELLS("Spells", true),
/* 16 */   CUSTOM("Custom", false),
/* 17 */   ADDITIONAL("Additional", false);
/*    */   
/*    */   private final String name;
/*    */   
/*    */   private final boolean isVisible;
/*    */   
/*    */   PlayerKeybindCategory(String name, boolean isVisible) {
/* 24 */     this.name = name;
/* 25 */     this.isVisible = isVisible;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getName() {
/* 30 */     return this.name;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean getIsVisible() {
/* 35 */     return this.isVisible;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\options\keybinding\PlayerKeybindCategory.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */