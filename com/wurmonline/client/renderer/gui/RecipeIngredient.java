/*    */ package com.wurmonline.client.renderer.gui;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class RecipeIngredient
/*    */ {
/*    */   private String name;
/*    */   private byte colourCode;
/*    */   private final short iconId;
/*    */   private final short linkRecipeId;
/*    */   private boolean isLinkKnown;
/*    */   private boolean isLinkFavourite = false;
/* 16 */   private String linkNotes = "";
/*    */ 
/*    */   
/*    */   private boolean isTool = false;
/*    */ 
/*    */   
/*    */   public RecipeIngredient(String name, byte colourCode, short iconId, short linkRecipeId, boolean isLinkKnown, boolean linkFavourite, String linkNotes) {
/* 23 */     this.name = name;
/* 24 */     this.colourCode = colourCode;
/* 25 */     this.iconId = iconId;
/* 26 */     this.linkRecipeId = linkRecipeId;
/* 27 */     this.isLinkKnown = isLinkKnown;
/* 28 */     this.isLinkFavourite = linkFavourite;
/* 29 */     this.linkNotes = linkNotes;
/*    */   }
/*    */ 
/*    */   
/*    */   public void setIsTool(boolean isTool) {
/* 34 */     this.isTool = isTool;
/*    */   }
/*    */ 
/*    */   
/*    */   boolean isTool() {
/* 39 */     return this.isTool;
/*    */   }
/*    */ 
/*    */   
/*    */   String getName() {
/* 44 */     return this.name;
/*    */   }
/*    */ 
/*    */   
/*    */   short getLinkRecipeId() {
/* 49 */     return this.linkRecipeId;
/*    */   }
/*    */ 
/*    */   
/*    */   boolean isLinkKnown() {
/* 54 */     return this.isLinkKnown;
/*    */   }
/*    */ 
/*    */   
/*    */   boolean isLinkFavourite() {
/* 59 */     return (this.isLinkKnown && this.isLinkFavourite);
/*    */   }
/*    */ 
/*    */   
/*    */   String getLinkNotes() {
/* 64 */     if (this.isLinkKnown)
/* 65 */       return this.linkNotes; 
/* 66 */     return "";
/*    */   }
/*    */ 
/*    */   
/*    */   byte getColourCode() {
/* 71 */     return this.colourCode;
/*    */   }
/*    */ 
/*    */   
/*    */   short getIconId() {
/* 76 */     return this.iconId;
/*    */   }
/*    */ 
/*    */   
/*    */   void setName(String newName) {
/* 81 */     this.name = newName;
/*    */   }
/*    */ 
/*    */   
/*    */   void setColourCode(byte newColourCode) {
/* 86 */     this.colourCode = newColourCode;
/*    */   }
/*    */ 
/*    */   
/*    */   void setLinkKnown(boolean isLinkKnown) {
/* 91 */     this.isLinkKnown = isLinkKnown;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\RecipeIngredient.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */