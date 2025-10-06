/*    */ package com.wurmonline.client.renderer.gui.StatusEffect;
/*    */ 
/*    */ 
/*    */ public class StatusEffectInfo
/*    */ {
/*    */   final String name;
/*    */   final short iconId;
/*    */   final String description;
/*    */   
/*    */   public StatusEffectInfo(String name, short iconId, String description) {
/* 11 */     this.name = name;
/* 12 */     this.iconId = iconId;
/* 13 */     this.description = description;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getName() {
/* 18 */     return this.name;
/*    */   }
/*    */ 
/*    */   
/*    */   public short getIconId() {
/* 23 */     return this.iconId;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getDescription() {
/* 28 */     return this.description;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\StatusEffect\StatusEffectInfo.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */