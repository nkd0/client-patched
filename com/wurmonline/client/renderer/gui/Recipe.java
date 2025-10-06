/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Recipe
/*     */ {
/*     */   private final short recipeId;
/*     */   private String name;
/*     */   private byte colourCode;
/*     */   private final short icon;
/*     */   private final boolean isLootable;
/*     */   private boolean isFavourite;
/*     */   private String notes;
/*     */   private final String skillName;
/*     */   private final List<RecipeIngredient> cookerList;
/*     */   private final List<RecipeIngredient> containerList;
/*  23 */   private RecipeIngredientGroup activeItemGroup = null;
/*  24 */   private RecipeIngredientGroup targetItemGroup = null;
/*  25 */   private List<RecipeGroup> groupList = new ArrayList<>();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Recipe(short recipeId, String name, byte colourCode, short icon, boolean isLootable, boolean isFavourite, String notes, String skillName, List<RecipeIngredient> cookerList, List<RecipeIngredient> containerList) {
/*  31 */     this.recipeId = recipeId;
/*  32 */     this.name = name;
/*  33 */     this.colourCode = colourCode;
/*  34 */     this.icon = icon;
/*  35 */     this.isLootable = isLootable;
/*  36 */     this.isFavourite = isFavourite;
/*  37 */     this.notes = notes;
/*  38 */     this.skillName = skillName;
/*  39 */     this.cookerList = cookerList;
/*  40 */     this.containerList = containerList;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setActive(RecipeIngredientGroup ingredientGroup) {
/*  45 */     this.activeItemGroup = ingredientGroup;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setTarget(RecipeIngredientGroup ingredientGroup) {
/*  50 */     this.targetItemGroup = ingredientGroup;
/*     */   }
/*     */ 
/*     */   
/*     */   public RecipeGroup addGroup(byte groupId, byte groupType) {
/*  55 */     RecipeGroup rg = new RecipeGroup(groupId, groupType);
/*  56 */     this.groupList.add(rg);
/*  57 */     return rg;
/*     */   }
/*     */ 
/*     */   
/*     */   short getRecipeId() {
/*  62 */     return this.recipeId;
/*     */   }
/*     */ 
/*     */   
/*     */   String getName() {
/*  67 */     return this.name;
/*     */   }
/*     */ 
/*     */   
/*     */   byte getColourCode() {
/*  72 */     return this.colourCode;
/*     */   }
/*     */ 
/*     */   
/*     */   short getIcon() {
/*  77 */     return this.icon;
/*     */   }
/*     */ 
/*     */   
/*     */   String getSkillName() {
/*  82 */     return this.skillName;
/*     */   }
/*     */ 
/*     */   
/*     */   RecipeIngredientGroup getActiveItemGroup() {
/*  87 */     return this.activeItemGroup;
/*     */   }
/*     */ 
/*     */   
/*     */   RecipeIngredientGroup getTargetItemGroup() {
/*  92 */     return this.targetItemGroup;
/*     */   }
/*     */ 
/*     */   
/*     */   List<RecipeIngredient> getCookers() {
/*  97 */     return this.cookerList;
/*     */   }
/*     */ 
/*     */   
/*     */   List<RecipeIngredient> getContainers() {
/* 102 */     return this.containerList;
/*     */   }
/*     */ 
/*     */   
/*     */   List<RecipeGroup> getGroups() {
/* 107 */     return this.groupList;
/*     */   }
/*     */ 
/*     */   
/*     */   boolean isLootable() {
/* 112 */     return this.isLootable;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   void setIsFavourite(boolean newIsFavourite) {
/* 118 */     this.isFavourite = newIsFavourite;
/* 119 */     if (newIsFavourite) {
/* 120 */       this.colourCode = (byte)(this.colourCode | 0x8);
/*     */     } else {
/* 122 */       this.colourCode = (byte)(this.colourCode & 0xF7);
/*     */     } 
/*     */   }
/*     */   
/*     */   boolean isFavourite() {
/* 127 */     return this.isFavourite;
/*     */   }
/*     */ 
/*     */   
/*     */   void setNotes(String newNotes) {
/* 132 */     this.notes = newNotes;
/*     */   }
/*     */ 
/*     */   
/*     */   String getNotes() {
/* 137 */     return this.notes;
/*     */   }
/*     */ 
/*     */   
/*     */   void setName(String newName) {
/* 142 */     this.name = newName;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\Recipe.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */