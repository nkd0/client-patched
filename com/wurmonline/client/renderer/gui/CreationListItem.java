/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.WurmClientBase;
/*     */ import com.wurmonline.client.renderer.PickData;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class CreationListItem
/*     */   extends TreeListItem
/*     */ {
/*     */   private static final int SKILL = 0;
/*     */   private static final int NUMBER_OF_ITEMS = 1;
/*     */   private CreationListWindow creationListWindow;
/*     */   private final String itemName;
/*     */   private final String skill;
/*     */   private final int numberOfitems;
/*     */   private final short iconId;
/*     */   private final short categoryId;
/*     */   private final boolean isCategory;
/*     */   private final List<CreationListItem> childList;
/*     */   
/*     */   public CreationListItem(String itemName, String skill, int numberOfitems, short iconId, short categoryId, boolean isCategory) {
/*  25 */     this.itemName = itemName;
/*  26 */     this.skill = skill;
/*  27 */     this.numberOfitems = numberOfitems;
/*  28 */     this.iconId = iconId;
/*  29 */     this.categoryId = categoryId;
/*  30 */     this.isCategory = isCategory;
/*  31 */     this.childList = new ArrayList<>();
/*     */   }
/*     */ 
/*     */   
/*     */   public void setCreationListWindow(CreationListWindow creationListWindow) {
/*  36 */     this.creationListWindow = creationListWindow;
/*     */   }
/*     */ 
/*     */   
/*     */   public void addChild(CreationListItem child) {
/*  41 */     this.childList.add(child);
/*     */   }
/*     */ 
/*     */   
/*     */   public List<CreationListItem> getChilds() {
/*  46 */     return this.childList;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   void rightClick(int xMouse, int yMouse) {
/*  52 */     if (this.creationListWindow != null)
/*     */     {
/*  54 */       if (!this.isCategory)
/*     */       {
/*  56 */         if (this.childList.size() >= 2) {
/*     */           
/*  58 */           String sourceItemName = ((CreationListItem)this.childList.get(0)).getName();
/*  59 */           String targetItemName = ((CreationListItem)this.childList.get(1)).getName();
/*     */           
/*  61 */           if (sourceItemName.contains("lump"))
/*     */           {
/*  63 */             sourceItemName = formatLumps(sourceItemName);
/*     */           }
/*  65 */           if (targetItemName.contains("lump"))
/*     */           {
/*  67 */             targetItemName = formatLumps(targetItemName);
/*     */           }
/*     */           
/*  70 */           this.creationListWindow.addItemPopupWindow(xMouse, yMouse, this.itemName, targetItemName, sourceItemName);
/*     */         }
/*     */         else {
/*     */           
/*  74 */           this.creationListWindow.addOnlyHelpButton(xMouse, yMouse, this.itemName);
/*     */         } 
/*     */       }
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   void doubleClick(int xMouse, int yMouse) {
/*  83 */     if (this.creationListWindow != null) {
/*     */       
/*  85 */       this.creationListWindow.setSearchText(this.itemName);
/*     */       
/*  87 */       if (this.isCategory) {
/*     */         
/*  89 */         this.creationListWindow.rebuildListFilteredByCategory(this.itemName);
/*     */       }
/*     */       else {
/*     */         
/*  93 */         boolean findAnything = this.creationListWindow.didFindInputEqualsWithoutMaterial(this.itemName);
/*     */         
/*  95 */         if (findAnything) {
/*     */           
/*  97 */           this.creationListWindow.rebuildListFilteredByItemEqualsWithoutMaterial(this.itemName);
/*     */         }
/*     */         else {
/*     */           
/* 101 */           String mappings = "plonk.recipes." + this.itemName.replaceAll(" ", "");
/* 102 */           String bmlString = WurmClientBase.getResourceManager().getResourceAsString(mappings);
/* 103 */           WurmComponent.hud.getPlonkViewer().showPlonk(this.itemName, bmlString, 400, 300);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   String getName() {
/* 112 */     return this.itemName;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getSkill() {
/* 117 */     return this.skill;
/*     */   }
/*     */ 
/*     */   
/*     */   public short getCategoryId() {
/* 122 */     return this.categoryId;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   String getParameter(int param) {
/* 128 */     switch (param) {
/*     */       
/*     */       case 0:
/* 131 */         return this.skill;
/*     */       case 1:
/* 133 */         return (this.numberOfitems > 0) ? ("" + this.numberOfitems) : "";
/*     */     } 
/* 135 */     return "";
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   int compareTo(TreeListItem item, int sortOn) {
/* 142 */     switch (sortOn) {
/*     */       
/*     */       case -2:
/* 145 */         return this.itemName.compareToIgnoreCase(item.getName());
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 150 */     return 0;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Texture getIcon() {
/* 156 */     if (this.iconId != -1)
/*     */     {
/* 158 */       return InventoryListComponent.getIcon(Short.valueOf(this.iconId));
/*     */     }
/* 160 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   private String formatLumps(String input) {
/* 165 */     String result = input;
/*     */     
/* 167 */     if (input.lastIndexOf(" ") != -1) {
/*     */       
/* 169 */       result = input.substring(input.lastIndexOf(" "));
/* 170 */       result = result.trim();
/* 171 */       result = result + ", ";
/* 172 */       result = result + input.substring(0, input.lastIndexOf(" "));
/*     */     } 
/*     */     
/* 175 */     return result;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\CreationListItem.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */