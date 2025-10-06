/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.renderer.PickData;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class RecipeListItem
/*     */   extends TreeListItem
/*     */ {
/*     */   private RecipeListWindow recipeListWindow;
/*     */   private final short recipeId;
/*     */   private String name;
/*     */   private final boolean isKnown;
/*     */   private final short iconId;
/*     */   private final List<RecipeListItem> childList;
/*     */   private byte colourCode;
/*     */   private boolean isFavourite;
/*     */   private String notes;
/*     */   private boolean isLootable = false;
/*     */   private boolean isUnknown = false;
/*     */   private boolean isGloballyKnown = false;
/*     */   private boolean isOpen = false;
/*     */   private boolean isContainer = false;
/*     */   
/*     */   public RecipeListItem(short recipeId, String name, boolean isKnown, byte colourCode, short imageNumber, boolean isLootable, boolean isFavourite, String notes, RecipeListWindow recipeListWindow) {
/*  29 */     this.recipeId = recipeId;
/*  30 */     this.name = name;
/*  31 */     this.isKnown = isKnown;
/*  32 */     this.iconId = imageNumber;
/*  33 */     this.isLootable = isLootable;
/*  34 */     this.isFavourite = isFavourite;
/*  35 */     this.notes = notes;
/*  36 */     this.childList = new ArrayList<>();
/*  37 */     this.recipeListWindow = recipeListWindow;
/*  38 */     setColourCode(colourCode);
/*     */   }
/*     */ 
/*     */   
/*     */   boolean isFavourite() {
/*  43 */     return this.isFavourite;
/*     */   }
/*     */ 
/*     */   
/*     */   void setIsFavourite(boolean newIsFavourite) {
/*  48 */     this.isFavourite = newIsFavourite;
/*  49 */     if (newIsFavourite) {
/*  50 */       setColourCode((byte)(this.colourCode | 0x8));
/*     */     } else {
/*  52 */       setColourCode((byte)(this.colourCode & 0xF7));
/*     */     } 
/*     */   }
/*     */   
/*     */   String getNotes() {
/*  57 */     return this.notes;
/*     */   }
/*     */ 
/*     */   
/*     */   void setNotes(String newNotes) {
/*  62 */     this.notes = newNotes;
/*     */   }
/*     */ 
/*     */   
/*     */   boolean isKnown() {
/*  67 */     return this.isKnown;
/*     */   }
/*     */ 
/*     */   
/*     */   short getRecipeId() {
/*  72 */     return this.recipeId;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setRecipeListWindow(RecipeListWindow recipeListWindow) {
/*  77 */     this.recipeListWindow = recipeListWindow;
/*     */   }
/*     */ 
/*     */   
/*     */   public void addChild(RecipeListItem child) {
/*  82 */     this.childList.add(child);
/*     */   }
/*     */ 
/*     */   
/*     */   public List<RecipeListItem> getChilds() {
/*  87 */     return this.childList;
/*     */   }
/*     */ 
/*     */   
/*     */   public byte getColourCode() {
/*  92 */     return this.colourCode;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void setName(String newName) {
/* 101 */     this.name = newName;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void setColourCode(byte newColourCode) {
/* 111 */     this.colourCode = newColourCode;
/* 112 */     if ((this.colourCode & 0x10) != 0) {
/*     */ 
/*     */       
/* 115 */       this.isUnknown = true;
/* 116 */       setCustomColor(1.0F, 0.5F, 0.5F);
/*     */       return;
/*     */     } 
/* 119 */     if ((this.colourCode & 0x8) != 0) {
/*     */ 
/*     */       
/* 122 */       setCustomColor(1.0F, 0.8745098F, 0.21568628F);
/*     */       return;
/*     */     } 
/* 125 */     if ((this.colourCode & 0x4) != 0) {
/*     */ 
/*     */       
/* 128 */       this.isGloballyKnown = true;
/* 129 */       setCustomColor(0.5F, 1.0F, 0.5F);
/*     */ 
/*     */       
/*     */       return;
/*     */     } 
/*     */     
/* 135 */     byte rarity = (byte)(this.colourCode & 0x3);
/* 136 */     switch (rarity) {
/*     */       
/*     */       case 1:
/* 139 */         setCustomColor(0.25882354F, 0.6F, 1.0F);
/*     */         return;
/*     */       case 2:
/* 142 */         setCustomColor(0.0F, 1.0F, 1.0F);
/*     */         return;
/*     */       case 3:
/* 145 */         setCustomColor(1.0F, 0.0F, 1.0F);
/*     */         return;
/*     */     } 
/*     */     
/* 149 */     setCustomColor(1.0F, 1.0F, 1.0F);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void leftClick(int xMouse, int yMouse) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   boolean isContainer() {
/* 165 */     return (this.recipeId > -1 || this.isContainer);
/*     */   }
/*     */ 
/*     */   
/*     */   void setIsContainer(boolean isContainer) {
/* 170 */     this.isContainer = isContainer;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void opening() {
/* 177 */     this.isOpen = true;
/*     */     
/* 179 */     if (this.recipeId != -1) {
/* 180 */       this.recipeListWindow.showRecipe(this.recipeId);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   void closing() {
/* 186 */     this.isOpen = false;
/*     */   }
/*     */ 
/*     */   
/*     */   boolean isOpen() {
/* 191 */     return this.isOpen;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void getHoverDescription(PickData pd) {
/* 197 */     pd.addText(getName() + ".");
/* 198 */     if (this.recipeId != -1) {
/*     */       
/* 200 */       if (this.isUnknown)
/* 201 */         pd.addText("You do not know this recipe!"); 
/* 202 */       if (this.isGloballyKnown)
/* 203 */         pd.addText("This recipe is known to everyone."); 
/* 204 */       if (this.notes.length() > 0)
/* 205 */         pd.addText(this.notes); 
/* 206 */       pd.addDevText("(RecipeId:" + this.recipeId + ")", this.recipeListWindow.isDev());
/*     */ 
/*     */ 
/*     */     
/*     */     }
/* 211 */     else if (getName().startsWith("Skill:")) {
/*     */ 
/*     */       
/* 214 */       String skill = getName().substring(7);
/* 215 */       float skillLevel = this.recipeListWindow.getSkillValue(skill);
/* 216 */       pd.addText(skill + ": " + skillLevel);
/*     */     }
/* 218 */     else if (getName().startsWith("Active:")) {
/*     */       
/* 220 */       if (getName().equalsIgnoreCase("Active: hand")) {
/* 221 */         pd.addText("You can use any active item for this recipe.");
/*     */       } else {
/* 223 */         pd.addText("You need to activate this item to be able to make this recipe.");
/*     */       } 
/* 225 */     } else if (!getName().startsWith("Tool:")) {
/*     */ 
/*     */ 
/*     */       
/* 229 */       if (!getName().startsWith("Target:"))
/*     */       {
/*     */ 
/*     */         
/* 233 */         if (getName().equalsIgnoreCase("Cookers")) {
/*     */           
/* 235 */           if (!this.isGloballyKnown) {
/* 236 */             pd.addText("This list of cookers may not include all the cookers that can be used to make this recipe.");
/*     */           }
/* 238 */         } else if (getName().equalsIgnoreCase("Containers")) {
/*     */           
/* 240 */           if (!this.isGloballyKnown) {
/* 241 */             pd.addText("This list of containers may not include all the containers that can be used to make this recipe.");
/*     */           }
/* 243 */         } else if (getName().equalsIgnoreCase("Mandatory")) {
/*     */           
/* 245 */           pd.addText("The following ingredients MUST be used in this recipe.");
/*     */         }
/* 247 */         else if (getName().equalsIgnoreCase("Zero or one")) {
/*     */           
/* 249 */           pd.addText("You may use a maximum of one of these ingredients.");
/*     */         }
/* 251 */         else if (getName().equalsIgnoreCase("One of")) {
/*     */           
/* 253 */           pd.addText("You MUST use one of the following ingredients.");
/*     */         }
/* 255 */         else if (getName().equalsIgnoreCase("One or more")) {
/*     */           
/* 257 */           pd.addText("You MUST use at least one of the following ingredients.");
/*     */         }
/* 259 */         else if (getName().equalsIgnoreCase("Optional")) {
/*     */           
/* 261 */           pd.addText("You may optionally use any of the following ingredients.");
/*     */         }
/* 263 */         else if (getName().equalsIgnoreCase("Any")) {
/*     */           
/* 265 */           pd.addText("You can use any of the following ingredients.");
/*     */         } 
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   void rightClick(final int xMouse, final int yMouse) {
/* 273 */     this.recipeListWindow.closeChildWindows();
/* 274 */     if (getRecipeId() > -1) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 280 */       final RecipeListItem rli = this;
/* 281 */       WurmPopup popup = new WurmPopup("recipe_menu", getName(), xMouse, yMouse);
/* 282 */       popup.addSeparator();
/*     */       
/* 284 */       if (isFavourite()) {
/*     */         
/* 286 */         popup.getClass(); popup.addButton(new WurmPopup.WPopupLiveButton(popup, "Clear favourite flag", null)
/*     */             {
/*     */               
/*     */               protected void handleLeftClick()
/*     */               {
/* 291 */                 RecipeListItem.this.recipeListWindow.sendRecipeFavourite(RecipeListItem.this.recipeId, false);
/*     */               }
/*     */             });
/*     */       }
/*     */       else {
/*     */         
/* 297 */         popup.getClass(); popup.addButton(new WurmPopup.WPopupLiveButton(popup, "Set as favourite", null)
/*     */             {
/*     */               
/*     */               protected void handleLeftClick()
/*     */               {
/* 302 */                 RecipeListItem.this.recipeListWindow.sendRecipeFavourite(RecipeListItem.this.recipeId, true);
/*     */               }
/*     */             });
/*     */       } 
/* 306 */       popup.getClass(); popup.addButton(new WurmPopup.WPopupLiveButton(popup, "Edit notes", null)
/*     */           {
/*     */ 
/*     */             
/*     */             protected void handleLeftClick()
/*     */             {
/* 312 */               RecipeListItem.this.recipeListWindow.showNotes(rli, RecipeListItem.this.notes, xMouse, yMouse);
/*     */             }
/*     */           });
/* 315 */       if (!this.isGloballyKnown && !this.isLootable) {
/*     */         
/* 317 */         WurmPopup popup_opt = new WurmPopup("recipe_submenu");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 326 */         popup_opt.getClass(); popup_opt.addButton(new WurmPopup.WPopupLiveButton(popup_opt, "Mark recipe to be written", null)
/*     */             {
/*     */               
/*     */               protected void handleLeftClick()
/*     */               {
/* 331 */                 RecipeListItem.this.recipeListWindow.markRecipe(rli);
/*     */               }
/*     */             });
/* 334 */         popup.getClass(); popup.addButton(new WurmPopup.WPopupDeadButton(popup, "Options", popup_opt));
/*     */       } 
/* 336 */       this.recipeListWindow.showPopup(popup);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void doubleClick(int xMouse, int yMouse) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   String getName() {
/* 374 */     return this.name;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   String getParameter(int param) {
/* 380 */     switch (param) {
/*     */     
/*     */     } 
/* 383 */     return "";
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   int compareTo(TreeListItem item, int sortOn) {
/* 390 */     switch (sortOn) {
/*     */       
/*     */       case -2:
/* 393 */         return this.name.compareToIgnoreCase(item.getName());
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 398 */     return 0;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Texture getIcon() {
/* 404 */     if (this.iconId != -1)
/*     */     {
/* 406 */       return InventoryListComponent.getIcon(Short.valueOf(this.iconId));
/*     */     }
/* 408 */     return null;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\RecipeListItem.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */