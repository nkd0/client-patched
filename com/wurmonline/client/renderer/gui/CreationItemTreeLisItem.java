/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.renderer.PickData;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class CreationItemTreeLisItem
/*     */   extends TreeListItem
/*     */ {
/*     */   private final CreationWindow creationWindow;
/*     */   private static final int CHANCE = 0;
/*     */   private final String name;
/*     */   private final String chance;
/*     */   private final short actionId;
/*     */   private final short iconId;
/*     */   private final short changeOrQuantity;
/*     */   private boolean cantCreate;
/*     */   
/*     */   public CreationItemTreeLisItem(CreationWindow creationWindow, String name, short chance, short actionId, short iconId, boolean useChance) {
/*  21 */     this.creationWindow = creationWindow;
/*  22 */     this.name = name;
/*  23 */     this.changeOrQuantity = chance;
/*     */     
/*  25 */     if (chance == -1) {
/*     */       
/*  27 */       this.chance = "";
/*     */ 
/*     */     
/*     */     }
/*  31 */     else if (useChance) {
/*     */       
/*  33 */       this.chance = chance + " %";
/*  34 */       if (chance == 0)
/*     */       {
/*  36 */         setCustomColor(1.0F, 0.0F, 0.0F);
/*  37 */         this.cantCreate = true;
/*     */       }
/*     */       else
/*     */       {
/*  41 */         this.cantCreate = false;
/*     */       }
/*     */     
/*     */     } else {
/*     */       
/*  46 */       this.chance = "" + chance;
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/*  51 */     this.actionId = actionId;
/*  52 */     this.iconId = iconId;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void getHoverDescription(PickData pd) {
/*  58 */     pd.reset();
/*     */     
/*  60 */     pd.addText(getName());
/*     */     
/*  62 */     if (this.cantCreate)
/*     */     {
/*  64 */       pd.addText("You have too low skill to craft this item");
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   void leftClick(int xMouse, int yMouse) {
/*  71 */     this.creationWindow.setLastSelectedAction(this.actionId);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   void rightClick(int xMouse, int yMouse) {
/*  77 */     this.creationWindow.createSearchPopup(xMouse, yMouse, this.name);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   void doubleClick(int xMouse, int yMouse) {
/*  83 */     this.creationWindow.sendCreateAction();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   String getName() {
/*  89 */     return this.name;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   String getParameter(int param) {
/*  95 */     switch (param) {
/*     */       
/*     */       case 0:
/*  98 */         return this.chance;
/*     */     } 
/* 100 */     return "";
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   int compareTo(TreeListItem item, int sortOn) {
/* 107 */     if (!(item instanceof CreationItemTreeLisItem))
/*     */     {
/* 109 */       return 0;
/*     */     }
/*     */     
/* 112 */     CreationItemTreeLisItem other = (CreationItemTreeLisItem)item;
/*     */     
/* 114 */     switch (sortOn) {
/*     */       
/*     */       case -2:
/* 117 */         return this.name.compareToIgnoreCase(other.getName());
/*     */       
/*     */       case 0:
/* 120 */         return Short.compare(this.changeOrQuantity, other.changeOrQuantity);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 125 */     return 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public short getActionId() {
/* 130 */     return this.actionId;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Texture getIcon() {
/* 136 */     if (this.iconId != -1)
/*     */     {
/* 138 */       return InventoryListComponent.getIcon(Short.valueOf(this.iconId));
/*     */     }
/* 140 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getChance() {
/* 145 */     return this.chance;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\CreationItemTreeLisItem.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */