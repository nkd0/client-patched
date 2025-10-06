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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class RecipeGroup
/*    */ {
/*    */   public static final byte INGREDIENT_GROUP_RESULT = -3;
/*    */   public static final byte INGREDIENT_GROUP_ACTIVE = -2;
/*    */   public static final byte INGREDIENT_GROUP_TARGET = -1;
/*    */   public static final byte INGREDIENT_GROUP_NONE = 0;
/*    */   public static final byte INGREDIENT_GROUP_MANDATORY = 1;
/*    */   public static final byte INGREDIENT_GROUP_ZERO_OR_ONE = 2;
/*    */   public static final byte INGREDIENT_GROUP_ONE_OF = 3;
/*    */   public static final byte INGREDIENT_GROUP_ONE_OR_MORE = 4;
/*    */   public static final byte INGREDIENT_GROUP_OPTIONAL = 5;
/*    */   public static final byte INGREDIENT_GROUP_ANY = 6;
/*    */   private final byte groupId;
/*    */   private final byte groupType;
/* 29 */   private final List<RecipeIngredientGroup> ingredientGroups = new ArrayList<>();
/*    */ 
/*    */   
/*    */   RecipeGroup(byte groupId, byte groupType) {
/* 33 */     this.groupId = groupId;
/* 34 */     this.groupType = groupType;
/*    */   }
/*    */ 
/*    */   
/*    */   public void add(RecipeIngredientGroup ingredientGroup) {
/* 39 */     this.ingredientGroups.add(ingredientGroup);
/*    */   }
/*    */ 
/*    */   
/*    */   public String getGroupTypeName() {
/* 44 */     switch (this.groupType) {
/*    */       
/*    */       case 1:
/* 47 */         return "Mandatory";
/*    */       case 2:
/* 49 */         return "Zero or one";
/*    */       case 3:
/* 51 */         return "One of";
/*    */       case 4:
/* 53 */         return "One or more";
/*    */       case 5:
/* 55 */         return "Optional";
/*    */       case 6:
/* 57 */         return "Any";
/*    */     } 
/* 59 */     return "unknown";
/*    */   }
/*    */ 
/*    */   
/*    */   List<RecipeIngredientGroup> getIngredientGroups() {
/* 64 */     return this.ingredientGroups;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\RecipeGroup.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */