/*    */ package com.wurmonline.client.renderer.gui;
/*    */ 
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class RecipeIngredientGroup
/*    */ {
/* 13 */   private List<RecipeIngredient> ingredientList = new ArrayList<>();
/*    */   
/*    */   private final String name;
/*    */   private final short iconId;
/*    */   
/*    */   public RecipeIngredientGroup(String name, short iconId) {
/* 19 */     this.name = name;
/* 20 */     this.iconId = iconId;
/*    */   }
/*    */ 
/*    */   
/*    */   String getName() {
/* 25 */     return this.name;
/*    */   }
/*    */ 
/*    */   
/*    */   short getIconId() {
/* 30 */     return this.iconId;
/*    */   }
/*    */ 
/*    */   
/*    */   public void setIsTool(boolean isTool) {
/* 35 */     if (this.ingredientList.isEmpty())
/*    */       return; 
/* 37 */     ((RecipeIngredient)this.ingredientList.get(0)).setIsTool(isTool);
/*    */   }
/*    */ 
/*    */   
/*    */   boolean isTool() {
/* 42 */     if (this.ingredientList.isEmpty())
/* 43 */       return false; 
/* 44 */     return ((RecipeIngredient)this.ingredientList.get(0)).isTool();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public RecipeIngredient addIngredient(String name, byte colourCode, short iconId, short linkRecipeId, boolean isLinkKnown, boolean linkFavourite, String linkNotes) {
/* 51 */     RecipeIngredient ri = new RecipeIngredient(name, colourCode, iconId, linkRecipeId, isLinkKnown, linkFavourite, linkNotes);
/*    */     
/* 53 */     this.ingredientList.add(ri);
/* 54 */     return ri;
/*    */   }
/*    */ 
/*    */   
/*    */   List<RecipeIngredient> getIngredients() {
/* 59 */     return this.ingredientList;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\RecipeIngredientGroup.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */