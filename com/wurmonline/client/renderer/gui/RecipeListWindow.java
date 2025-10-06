/*      */ package com.wurmonline.client.renderer.gui;
/*      */ 
/*      */ import com.wurmonline.client.renderer.backend.Queue;
/*      */ import java.util.ArrayList;
/*      */ import java.util.HashMap;
/*      */ import java.util.List;
/*      */ import java.util.Map;
/*      */ 
/*      */ public class RecipeListWindow
/*      */   extends WWindow
/*      */   implements InputFieldListener, ButtonListener, TextWindowListener, ConfirmListener {
/*      */   final InventoryWindow inventoryWindow;
/*      */   private final WurmTreeList<RecipeListItem> recipeItemTreeList;
/*      */   private Map<Short, Recipe> recipes;
/*      */   private final List<RecipeListItem> recipeItemList;
/*      */   private final WurmInputField inputField;
/*      */   private boolean removeTextOnClick;
/*      */   private final WButton clearButton;
/*   19 */   private final WurmTextPanel txtPanel = new WurmTextPanel();
/*   20 */   private final RadioButtonGroup radGroup = new RadioButtonGroup();
/*   21 */   private final WCheckBox cbFavourites = new WCheckBox("Show favourites only ");
/*   22 */   private final WurmRadioButton rbName = new WurmRadioButton("name ", this.radGroup);
/*   23 */   private final WurmRadioButton rbNotes = new WurmRadioButton("notes ", this.radGroup);
/*   24 */   private final WurmRadioButton rbIngredient = new WurmRadioButton("ingredient ", this.radGroup);
/*   25 */   private final WurmRadioButton rbCooker = new WurmRadioButton("cooker ", this.radGroup);
/*   26 */   private final WurmRadioButton rbContainer = new WurmRadioButton("container ", this.radGroup);
/*      */   
/*      */   private boolean showFavourites = false;
/*      */   boolean openFirstTime = true;
/*   30 */   private String searchOnLoad = "";
/*      */   
/*   32 */   private ConfirmWindow confirmWindow = null;
/*   33 */   private TextWindow textWindow = null;
/*   34 */   private RecipeListItem callee = null;
/*   35 */   private WurmPopup popup = null;
/*      */ 
/*      */   
/*      */   public RecipeListWindow(InventoryWindow inventoryWindow) {
/*   39 */     super("RecipeListWindow");
/*   40 */     setTitle("Your Cooking Recipes");
/*      */     
/*   42 */     this.inventoryWindow = inventoryWindow;
/*   43 */     WurmBorderPanel mainPanel = new WurmBorderPanel("test");
/*      */     
/*   45 */     int[] colWidths = new int[0];
/*   46 */     String[] colNames = new String[0];
/*   47 */     this.recipeItemTreeList = new WurmTreeList<>("item treelist", colWidths, colNames);
/*   48 */     mainPanel.setComponent(this.recipeItemTreeList, 4);
/*      */ 
/*      */     
/*   51 */     this.inputField = new WurmInputField(this.name, this);
/*   52 */     setSearchHere();
/*   53 */     this.clearButton = new WButton("Clear", this);
/*      */ 
/*      */     
/*   56 */     this.inputField.width = 350 - this.clearButton.width - 6;
/*   57 */     this.clearButton.x = this.x + this.inputField.width - 3;
/*      */     
/*   59 */     this.txtPanel.addLine("Search by:");
/*   60 */     this.txtPanel.resize();
/*   61 */     WurmTextPanel txtPanel2 = new WurmTextPanel();
/*   62 */     txtPanel2.addLine(" ");
/*   63 */     txtPanel2.resize();
/*      */ 
/*      */     
/*   66 */     this.rbName.checked = true;
/*   67 */     this.radGroup.add(this.rbName);
/*   68 */     this.radGroup.add(this.rbNotes);
/*   69 */     this.radGroup.add(this.rbIngredient);
/*   70 */     this.radGroup.add(this.rbCooker);
/*   71 */     this.radGroup.add(this.rbContainer);
/*      */     
/*   73 */     WurmArrayPanel<FlexComponent> topline = new WurmArrayPanel<>(1);
/*   74 */     topline.addComponent(this.txtPanel);
/*   75 */     topline.addComponent(this.rbName);
/*   76 */     topline.addComponent(this.rbNotes);
/*   77 */     topline.addComponent(this.rbIngredient);
/*      */     
/*   79 */     WurmArrayPanel<FlexComponent> line2 = new WurmArrayPanel<>(1);
/*   80 */     line2.addComponent(txtPanel2);
/*   81 */     line2.addComponent(this.rbCooker);
/*   82 */     line2.addComponent(this.rbContainer);
/*   83 */     line2.addComponent(txtPanel2);
/*      */     
/*   85 */     this.cbFavourites.setCustomColor(1.0F, 0.8745098F, 0.21568628F);
/*   86 */     line2.addComponent(this.cbFavourites);
/*      */     
/*   88 */     WurmArrayPanel<FlexComponent> array = new WurmArrayPanel<>(1);
/*   89 */     array.addComponent(this.inputField);
/*   90 */     array.addComponent(this.clearButton);
/*   91 */     WurmArrayPanel<FlexComponent> south = new WurmArrayPanel<>(0);
/*   92 */     south.addComponent(topline);
/*   93 */     south.addComponent(line2);
/*   94 */     south.addComponent(array);
/*   95 */     mainPanel.setComponent(south, 2);
/*      */     
/*   97 */     this.recipes = new HashMap<>();
/*   98 */     this.recipeItemList = new ArrayList<>();
/*      */     
/*  100 */     setComponent(mainPanel);
/*      */ 
/*      */     
/*  103 */     setInitialSize(array.width, 400, false, 0.0F, 0.5F);
/*      */     
/*  105 */     this.recipeItemTreeList.setSortRootOnly(true);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void handleInput(String input) {
/*  111 */     this.searchOnLoad = input;
/*  112 */     rebuildListFilteredBySearchType(input);
/*  113 */     this.inputField.setPenColor(1.0F, 1.0F, 1.0F);
/*  114 */     this.inputField.setTextMoveToEnd(input);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void handleInputChanged(WurmInputField field, String input) {
/*  120 */     this.searchOnLoad = input;
/*  121 */     rebuildListFilteredBySearchType(input);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void gameTick() {
/*  127 */     if (this.openFirstTime) {
/*      */       
/*  129 */       this.openFirstTime = false;
/*  130 */       this.recipeItemList.clear();
/*  131 */       hud.getWorld().getServerConnection().sendRequestFullRecipeList();
/*      */     } 
/*  133 */     if (!this.inputField.hasKbFocus && this.inputField.getText().length() == 0)
/*      */     {
/*  135 */       setSearchHere();
/*      */     }
/*  137 */     this.inputField.gameTick();
/*  138 */     if (this.cbFavourites.checked != this.showFavourites) {
/*      */       
/*  140 */       this.showFavourites = this.cbFavourites.checked;
/*      */       
/*  142 */       rebuildListFilteredBySearchType(this.searchOnLoad);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void renderComponent(Queue queue, float alpha) {
/*  149 */     this.inputField.width = this.width - this.clearButton.width - 6;
/*  150 */     this.clearButton.x = this.x + this.inputField.width - 3;
/*      */     
/*  152 */     super.renderComponent(queue, alpha);
/*      */     
/*  154 */     if (this.inputField.hasKbFocus)
/*      */     {
/*  156 */       if (this.removeTextOnClick) {
/*      */         
/*  158 */         this.removeTextOnClick = false;
/*  159 */         this.inputField.setPenColor(1.0F, 1.0F, 1.0F);
/*  160 */         this.inputField.setTextAndSelect("");
/*      */       } 
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   boolean isDev() {
/*  167 */     return hud.getWorld().getServerConnection().isDev();
/*      */   }
/*      */ 
/*      */   
/*      */   float getSkillValue(String skillName) {
/*  172 */     return hud.getWorld().getPlayer().getSkillSet().getSkillValue(skillName);
/*      */   }
/*      */ 
/*      */   
/*      */   protected void rebuildListFilteredByName(String input) {
/*  177 */     this.recipeItemTreeList.clear();
/*  178 */     for (int i = 0; i < this.recipeItemList.size(); i++) {
/*      */       
/*  180 */       RecipeListItem item = this.recipeItemList.get(i);
/*  181 */       if (input.isEmpty() || item.getName().toLowerCase().contains(input.toLowerCase()))
/*      */       {
/*  183 */         if (!this.showFavourites || item.isFavourite())
/*  184 */           addRecipeToRebuildList(item, !input.isEmpty()); 
/*      */       }
/*      */     } 
/*  187 */     this.recipeItemTreeList.setSortOn(-2);
/*  188 */     this.recipeItemTreeList.setSortOn(-1);
/*      */   }
/*      */ 
/*      */   
/*      */   protected void rebuildListFilteredByNotes(String input) {
/*  193 */     this.recipeItemTreeList.clear();
/*  194 */     for (int i = 0; i < this.recipeItemList.size(); i++) {
/*      */       
/*  196 */       RecipeListItem item = this.recipeItemList.get(i);
/*  197 */       if (input.isEmpty() || item.getNotes().toLowerCase().contains(input.toLowerCase()))
/*      */       {
/*  199 */         if (!this.showFavourites || item.isFavourite())
/*  200 */           addRecipeToRebuildList(item, !input.isEmpty()); 
/*      */       }
/*      */     } 
/*  203 */     this.recipeItemTreeList.setSortOn(-2);
/*  204 */     this.recipeItemTreeList.setSortOn(-1);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void rebuildListFilteredByIngredient(String input) {
/*  215 */     this.recipeItemTreeList.clear();
/*  216 */     for (int i = 0; i < this.recipeItemList.size(); i++) {
/*      */       
/*  218 */       RecipeListItem item = this.recipeItemList.get(i);
/*  219 */       if (input.isEmpty()) {
/*      */         
/*  221 */         if (!this.showFavourites || item.isFavourite()) {
/*  222 */           addRecipeToRebuildList(item, false);
/*      */         }
/*      */       } else {
/*      */         
/*  226 */         Recipe recipe = this.recipes.get(Short.valueOf(item.getRecipeId()));
/*  227 */         if (recipe != null) {
/*      */           
/*  229 */           boolean found = false;
/*      */           
/*  231 */           if (recipe.getActiveItemGroup() != null) {
/*  232 */             found = matchIngredient(recipe.getActiveItemGroup(), input);
/*      */           }
/*  234 */           if (!found && recipe.getTargetItemGroup() != null) {
/*  235 */             found = matchIngredient(recipe.getTargetItemGroup(), input);
/*      */           }
/*  237 */           if (!found)
/*      */           {
/*  239 */             for (RecipeGroup container : recipe.getGroups()) {
/*      */               
/*  241 */               for (RecipeIngredientGroup rig : container.getIngredientGroups()) {
/*      */                 
/*  243 */                 found = matchIngredient(rig, input);
/*  244 */                 if (found)
/*      */                   break; 
/*      */               } 
/*  247 */               if (found)
/*      */                 break; 
/*      */             } 
/*      */           }
/*  251 */           if (found)
/*      */           {
/*  253 */             if (!this.showFavourites || item.isFavourite())
/*  254 */               addRecipeToRebuildList(item, true); 
/*      */           }
/*      */         } 
/*      */       } 
/*      */     } 
/*  259 */     this.recipeItemTreeList.setSortOn(-2);
/*  260 */     this.recipeItemTreeList.setSortOn(-1);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private boolean matchIngredient(RecipeIngredientGroup rig, String input) {
/*  272 */     for (RecipeIngredient ingredient : rig.getIngredients()) {
/*      */       
/*  274 */       if (ingredient.getName().toLowerCase().contains(input.toLowerCase()))
/*  275 */         return true; 
/*      */     } 
/*  277 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void rebuildListFilteredByCooker(String input) {
/*  286 */     this.recipeItemTreeList.clear();
/*  287 */     for (int i = 0; i < this.recipeItemList.size(); i++) {
/*      */       
/*  289 */       RecipeListItem item = this.recipeItemList.get(i);
/*  290 */       if (input.isEmpty()) {
/*      */         
/*  292 */         if (!this.showFavourites || item.isFavourite()) {
/*  293 */           addRecipeToRebuildList(item, false);
/*      */         }
/*      */       } else {
/*      */         
/*  297 */         Recipe recipe = this.recipes.get(Short.valueOf(item.getRecipeId()));
/*  298 */         if (recipe != null)
/*      */         {
/*      */           
/*  301 */           for (RecipeIngredient cooker : recipe.getCookers()) {
/*      */             
/*  303 */             if (cooker.getName().toLowerCase().contains(input.toLowerCase()) && (
/*  304 */               !this.showFavourites || item.isFavourite()))
/*  305 */               addRecipeToRebuildList(item, true); 
/*      */           } 
/*      */         }
/*      */       } 
/*      */     } 
/*  310 */     this.recipeItemTreeList.setSortOn(-2);
/*  311 */     this.recipeItemTreeList.setSortOn(-1);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void rebuildListFilteredByContainer(String input) {
/*  320 */     this.recipeItemTreeList.clear();
/*  321 */     for (int i = 0; i < this.recipeItemList.size(); i++) {
/*      */       
/*  323 */       RecipeListItem item = this.recipeItemList.get(i);
/*  324 */       if (input.isEmpty()) {
/*      */         
/*  326 */         if (!this.showFavourites || item.isFavourite()) {
/*  327 */           addRecipeToRebuildList(item, false);
/*      */         }
/*      */       } else {
/*      */         
/*  331 */         Recipe recipe = this.recipes.get(Short.valueOf(item.getRecipeId()));
/*  332 */         if (recipe != null)
/*      */         {
/*      */           
/*  335 */           for (RecipeIngredient container : recipe.getContainers()) {
/*      */             
/*  337 */             if (container.getName().toLowerCase().contains(input.toLowerCase()) && (
/*  338 */               !this.showFavourites || item.isFavourite()))
/*  339 */               addRecipeToRebuildList(item, true); 
/*      */           } 
/*      */         }
/*      */       } 
/*      */     } 
/*  344 */     this.recipeItemTreeList.setSortOn(-2);
/*  345 */     this.recipeItemTreeList.setSortOn(-1);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private void addRecipeToRebuildList(RecipeListItem item, boolean openCategory) {
/*  351 */     this.recipeItemTreeList.addTreeListItem(item, null);
/*      */     
/*  353 */     if (item.isKnown())
/*      */     {
/*      */       
/*  356 */       this.recipeItemTreeList.addTreeListItem(new RecipeListItem((short)-1, "loading...", false, (byte)0, (short)-1, false, false, "", this), item);
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void handleEscape(WurmInputField field) {
/*  364 */     closeChildWindows();
/*      */   }
/*      */ 
/*      */   
/*      */   void showPopup(WurmPopup popup) {
/*  369 */     this.popup = popup;
/*  370 */     hud.showPopupComponent(popup);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void addItemToRecipeList(RecipeListItem item) {
/*  379 */     this.recipeItemList.add(item);
/*  380 */     item.setRecipeListWindow(this);
/*      */     
/*  382 */     for (int i = 0; i < item.getChilds().size(); i++) {
/*      */       
/*  384 */       RecipeListItem child = item.getChilds().get(i);
/*  385 */       child.setRecipeListWindow(this);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void showList() {
/*  391 */     rebuildListFilteredBySearchType(this.searchOnLoad);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void addRecipe(Recipe recipe) {
/*  402 */     for (Recipe rec : this.recipes.values()) {
/*      */ 
/*      */       
/*  405 */       if (rec.getActiveItemGroup() != null)
/*      */       {
/*  407 */         for (RecipeIngredient ri : rec.getActiveItemGroup().getIngredients()) {
/*      */           
/*  409 */           if (ri.getLinkRecipeId() == recipe.getRecipeId())
/*      */           {
/*  411 */             updateIngredient(ri, recipe);
/*      */           }
/*      */         } 
/*      */       }
/*      */       
/*  416 */       if (rec.getTargetItemGroup() != null)
/*      */       {
/*  418 */         for (RecipeIngredient ri : rec.getTargetItemGroup().getIngredients()) {
/*      */           
/*  420 */           if (ri.getLinkRecipeId() == recipe.getRecipeId())
/*      */           {
/*  422 */             updateIngredient(ri, recipe);
/*      */           }
/*      */         } 
/*      */       }
/*      */       
/*  427 */       for (RecipeGroup ig : rec.getGroups()) {
/*      */         
/*  429 */         for (RecipeIngredientGroup rig : ig.getIngredientGroups()) {
/*      */           
/*  431 */           for (RecipeIngredient ri : rig.getIngredients()) {
/*      */             
/*  433 */             if (ri.getLinkRecipeId() == recipe.getRecipeId())
/*      */             {
/*  435 */               updateIngredient(ri, recipe);
/*      */             }
/*      */           } 
/*      */         } 
/*      */       } 
/*      */     } 
/*  441 */     this.recipes.put(Short.valueOf(recipe.getRecipeId()), recipe);
/*      */     
/*  443 */     RecipeListItem found = null;
/*  444 */     for (RecipeListItem rli : this.recipeItemList) {
/*      */       
/*  446 */       if (rli.getRecipeId() == recipe.getRecipeId()) {
/*      */         
/*  448 */         found = rli;
/*      */         break;
/*      */       } 
/*      */     } 
/*  452 */     if (found != null) {
/*      */ 
/*      */       
/*  455 */       if (found.getColourCode() != recipe.getColourCode())
/*      */       {
/*  457 */         found.setColourCode(recipe.getColourCode());
/*      */       }
/*  459 */       if (!found.getName().equals(recipe.getName()))
/*      */       {
/*  461 */         found.setName(recipe.getName());
/*      */       
/*      */       }
/*      */     
/*      */     }
/*      */     else {
/*      */       
/*  468 */       RecipeListItem rli = new RecipeListItem(recipe.getRecipeId(), recipe.getName(), true, recipe.getColourCode(), recipe.getIcon(), recipe.isLootable(), recipe.isFavourite(), recipe.getNotes(), this);
/*  469 */       this.recipeItemList.add(rli);
/*      */       
/*  471 */       String input = this.inputField.getText();
/*  472 */       if (!recipe.getName().contains(input)) {
/*      */ 
/*      */         
/*  475 */         this.recipeItemTreeList.addTreeListItem(rli, null);
/*  476 */         this.recipeItemTreeList.addTreeListItem(new RecipeListItem((short)-1, "loading...", false, (byte)0, (short)-1, false, false, "", this), rli);
/*      */         
/*  478 */         this.recipeItemTreeList.setSortOn(-2);
/*  479 */         this.recipeItemTreeList.setSortOn(-1);
/*      */       } 
/*      */     } 
/*      */     
/*  483 */     showRecipe(recipe);
/*  484 */     this.txtPanel.setHoverString("Total number of known recipes:" + this.recipes.size());
/*      */   }
/*      */ 
/*      */   
/*      */   void updateIngredient(RecipeIngredient ri, Recipe recipe) {
/*  489 */     ri.setColourCode(recipe.getColourCode());
/*  490 */     ri.setLinkKnown(true);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Recipe getRecipe(short recipeId) {
/*  500 */     return this.recipes.get(Short.valueOf(recipeId));
/*      */   }
/*      */ 
/*      */   
/*      */   public HeadsUpDisplay getHud() {
/*  505 */     return hud;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void showRecipe(short recipeId) {
/*  516 */     Recipe recipe = this.recipes.get(Short.valueOf(recipeId));
/*  517 */     if (recipe == null) {
/*      */ 
/*      */       
/*  520 */       hud.getWorld().getServerConnection().sendRequestForRecipe(recipeId);
/*      */     }
/*      */     else {
/*      */       
/*  524 */       showRecipe(recipe);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   void showRecipe(Recipe recipe) {
/*  534 */     for (int i = 0; i < this.recipeItemList.size(); i++) {
/*      */       
/*  536 */       RecipeListItem item = this.recipeItemList.get(i);
/*      */       
/*  538 */       if (item.getRecipeId() == recipe.getRecipeId()) {
/*      */         
/*  540 */         putRecipeAt(item, recipe);
/*      */       
/*      */       }
/*      */       else {
/*      */         
/*  545 */         checkSubordinates(item, recipe);
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void checkSubordinates(RecipeListItem item, Recipe recipe) {
/*  557 */     WTreeListNode<RecipeListItem> itemNode = this.recipeItemTreeList.getNode(item);
/*  558 */     if (itemNode != null)
/*      */     {
/*  560 */       if (!itemNode.children.isEmpty() && itemNode.isOpen()) {
/*      */         
/*  562 */         for (WTreeListNode<RecipeListItem> subNode : itemNode.children) {
/*      */           
/*  564 */           if (((RecipeListItem)subNode.item).getRecipeId() == recipe.getRecipeId())
/*      */           {
/*  566 */             putRecipeAt((RecipeListItem)subNode.item, recipe);
/*      */           }
/*      */         } 
/*  569 */         for (WTreeListNode<RecipeListItem> subNode : itemNode.children)
/*      */         {
/*  571 */           checkSubordinates((RecipeListItem)subNode.item, recipe);
/*      */         }
/*      */       } 
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void putRecipeAt(RecipeListItem parentItem, Recipe recipe) {
/*  586 */     WTreeListNode<RecipeListItem> parentNode = this.recipeItemTreeList.getNode(parentItem);
/*      */     
/*  588 */     if (parentNode != null) {
/*      */       
/*  590 */       if (!parentNode.children.isEmpty())
/*      */       {
/*      */         
/*  593 */         while (!parentNode.children.isEmpty()) {
/*      */           
/*  595 */           WTreeListNode<RecipeListItem> rli = parentNode.children.get(0);
/*      */           
/*  597 */           this.recipeItemTreeList.removeTreeListItem((RecipeListItem)rli.item);
/*      */         } 
/*      */       }
/*      */       
/*  601 */       this.recipeItemTreeList.addTreeListItem(new RecipeListItem((short)-1, "Skill: " + recipe
/*  602 */             .getSkillName(), false, (byte)0, (short)-1, false, false, "", this), parentItem);
/*      */       
/*  604 */       if (recipe.getActiveItemGroup() != null) {
/*      */         
/*  606 */         RecipeIngredientGroup group = recipe.getActiveItemGroup();
/*      */         
/*  608 */         if (group.isTool()) {
/*      */ 
/*      */           
/*  611 */           this.recipeItemTreeList.addTreeListItem(new RecipeListItem((short)-1, "Tool: " + group
/*  612 */                 .getName(), false, (byte)0, group
/*  613 */                 .getIconId(), false, false, "", this), parentItem);
/*      */         
/*      */         }
/*      */         else {
/*      */           
/*  618 */           RecipeListItem parentGroup = parentItem;
/*  619 */           String groupName = "Active: ";
/*  620 */           boolean isGroup = (group.getIngredients().size() > 1);
/*  621 */           if (isGroup) {
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*  626 */             parentGroup = new RecipeListItem((short)-1, groupName + group.getName(), false, (byte)0, group.getIconId(), false, false, "", this);
/*  627 */             WTreeListNode<RecipeListItem> rli = this.recipeItemTreeList.addTreeListItem(parentGroup, parentItem);
/*  628 */             rli.setOpen(true);
/*  629 */             parentGroup.setIsContainer(true);
/*  630 */             parentGroup.isOpen();
/*  631 */             groupName = "";
/*      */           } 
/*      */           
/*  634 */           for (RecipeIngredient ri : group.getIngredients()) {
/*      */             
/*  636 */             if (!isGroup || ri.isLinkKnown() || ri.getLinkRecipeId() == -1) {
/*      */ 
/*      */ 
/*      */ 
/*      */               
/*  641 */               RecipeListItem recipeListItem = new RecipeListItem(ri.getLinkRecipeId(), groupName + ri.getName(), ri.isLinkKnown(), ri.getColourCode(), ri.getIconId(), false, ri.isLinkFavourite(), ri.getLinkNotes(), this);
/*  642 */               this.recipeItemTreeList.addTreeListItem(recipeListItem, parentGroup);
/*  643 */               if (ri.isLinkKnown())
/*      */               {
/*  645 */                 this.recipeItemTreeList.addTreeListItem(new RecipeListItem((short)-1, "loading...", false, (byte)0, (short)-1, false, false, "", this), recipeListItem);
/*      */               }
/*      */             } 
/*      */           } 
/*      */         } 
/*      */       } 
/*      */       
/*  652 */       if (recipe.getTargetItemGroup() != null) {
/*      */         
/*  654 */         RecipeIngredientGroup group = recipe.getTargetItemGroup();
/*  655 */         RecipeListItem parentGroup = parentItem;
/*  656 */         String groupName = "Target: ";
/*  657 */         boolean isGroup = (group.getIngredients().size() > 1);
/*  658 */         if (isGroup) {
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*  663 */           parentGroup = new RecipeListItem((short)-1, groupName + group.getName(), false, (byte)0, group.getIconId(), false, false, "", this);
/*  664 */           WTreeListNode<RecipeListItem> rli = this.recipeItemTreeList.addTreeListItem(parentGroup, parentItem);
/*  665 */           rli.setOpen(true);
/*  666 */           parentGroup.setIsContainer(true);
/*  667 */           parentGroup.isOpen();
/*  668 */           groupName = "";
/*      */         } 
/*      */         
/*  671 */         for (RecipeIngredient ri : group.getIngredients()) {
/*      */           
/*  673 */           if (!isGroup || ri.isLinkKnown() || ri.getLinkRecipeId() == -1) {
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*  678 */             RecipeListItem recipeListItem = new RecipeListItem(ri.getLinkRecipeId(), groupName + ri.getName(), ri.isLinkKnown(), ri.getColourCode(), ri.getIconId(), false, ri.isLinkFavourite(), ri.getLinkNotes(), this);
/*  679 */             this.recipeItemTreeList.addTreeListItem(recipeListItem, parentGroup);
/*  680 */             if (ri.isLinkKnown())
/*      */             {
/*  682 */               this.recipeItemTreeList.addTreeListItem(new RecipeListItem((short)-1, "loading...", false, (byte)0, (short)-1, false, false, "", this), recipeListItem);
/*      */             }
/*      */           } 
/*      */         } 
/*      */       } 
/*      */       
/*  688 */       List<RecipeIngredient> cookers = recipe.getCookers();
/*  689 */       if (!cookers.isEmpty()) {
/*      */ 
/*      */         
/*  692 */         RecipeListItem cookersChild = new RecipeListItem((short)-1, "Cookers", false, (byte)0, (short)-1, false, false, "", this);
/*      */         
/*  694 */         WTreeListNode<RecipeListItem> rli = this.recipeItemTreeList.addTreeListItem(cookersChild, parentItem);
/*  695 */         rli.setOpen(true);
/*  696 */         for (RecipeIngredient cooker : cookers)
/*      */         {
/*  698 */           this.recipeItemTreeList.addTreeListItem(new RecipeListItem((short)-1, cooker
/*  699 */                 .getName(), false, (byte)0, cooker.getIconId(), false, false, "", this), cookersChild);
/*      */         }
/*      */       } 
/*      */       
/*  703 */       List<RecipeIngredient> containers = recipe.getContainers();
/*  704 */       if (!containers.isEmpty()) {
/*      */ 
/*      */         
/*  707 */         RecipeListItem containersChild = new RecipeListItem((short)-1, "Containers", false, (byte)0, (short)-1, false, false, "", this);
/*      */         
/*  709 */         WTreeListNode<RecipeListItem> rli = this.recipeItemTreeList.addTreeListItem(containersChild, parentItem);
/*  710 */         rli.setOpen(true);
/*  711 */         for (RecipeIngredient container : containers)
/*      */         {
/*  713 */           this.recipeItemTreeList.addTreeListItem(new RecipeListItem((short)-1, container
/*  714 */                 .getName(), false, (byte)0, container.getIconId(), false, false, "", this), containersChild);
/*      */         }
/*      */       } 
/*      */ 
/*      */       
/*  719 */       List<RecipeGroup> groups = recipe.getGroups();
/*  720 */       if (!groups.isEmpty())
/*      */       {
/*  722 */         for (RecipeGroup gr : groups) {
/*      */           
/*  724 */           if (!gr.getIngredientGroups().isEmpty()) {
/*      */ 
/*      */             
/*  727 */             RecipeListItem groupsChild = new RecipeListItem((short)-1, gr.getGroupTypeName(), false, (byte)0, (short)-1, false, false, "", this);
/*      */             
/*  729 */             WTreeListNode<RecipeListItem> rli = this.recipeItemTreeList.addTreeListItem(groupsChild, parentItem);
/*  730 */             rli.setOpen(true);
/*      */             
/*  732 */             for (RecipeIngredientGroup group : gr.getIngredientGroups()) {
/*      */               
/*  734 */               RecipeListItem parentGroup = groupsChild;
/*  735 */               boolean isGroup = (group.getIngredients().size() > 1);
/*  736 */               if (isGroup) {
/*      */ 
/*      */ 
/*      */ 
/*      */                 
/*  741 */                 parentGroup = new RecipeListItem((short)-1, group.getName(), false, (byte)0, group.getIconId(), false, false, "", this);
/*  742 */                 rli = this.recipeItemTreeList.addTreeListItem(parentGroup, groupsChild);
/*  743 */                 rli.setOpen(true);
/*  744 */                 parentGroup.setIsContainer(true);
/*  745 */                 parentGroup.isOpen();
/*      */               } 
/*      */               
/*  748 */               for (RecipeIngredient ri : group.getIngredients()) {
/*      */                 
/*  750 */                 if (!isGroup || ri.isLinkKnown() || ri.getLinkRecipeId() == -1) {
/*      */ 
/*      */ 
/*      */ 
/*      */                   
/*  755 */                   RecipeListItem recipeListItem = new RecipeListItem(ri.getLinkRecipeId(), ri.getName(), ri.isLinkKnown(), ri.getColourCode(), ri.getIconId(), false, ri.isLinkFavourite(), ri.getLinkNotes(), this);
/*  756 */                   this.recipeItemTreeList.addTreeListItem(recipeListItem, parentGroup);
/*  757 */                   if (ri.isLinkKnown())
/*      */                   {
/*  759 */                     this.recipeItemTreeList.addTreeListItem(new RecipeListItem((short)-1, "loading...", false, (byte)0, (short)-1, false, false, "", this), recipeListItem);
/*      */                   }
/*      */                 } 
/*      */               } 
/*      */             } 
/*      */           } 
/*      */         } 
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   void sendRecipeFavourite(short recipeId, boolean isFavourite) {
/*  778 */     hud.getWorld().getServerConnection().sendRecipeFavourite(recipeId, isFavourite);
/*  779 */     setFavourite(recipeId, isFavourite);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setFavourite(short recipeId, boolean newIsFavourite) {
/*  790 */     Recipe recipe = this.recipes.get(Short.valueOf(recipeId));
/*  791 */     if (recipe != null) {
/*  792 */       recipe.setIsFavourite(newIsFavourite);
/*      */     }
/*  794 */     for (int i = 0; i < this.recipeItemList.size(); i++) {
/*      */       
/*  796 */       RecipeListItem item = this.recipeItemList.get(i);
/*      */       
/*  798 */       if (item.getRecipeId() == recipeId) {
/*      */         
/*  800 */         item.setIsFavourite(newIsFavourite);
/*      */       
/*      */       }
/*      */       else {
/*      */         
/*  805 */         checkSubordinates(item, recipeId, newIsFavourite);
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private void checkSubordinates(RecipeListItem item, short recipeId, boolean newIsFavourite) {
/*  812 */     WTreeListNode<RecipeListItem> itemNode = this.recipeItemTreeList.getNode(item);
/*  813 */     if (itemNode != null)
/*      */     {
/*  815 */       if (!itemNode.children.isEmpty() && itemNode.isOpen()) {
/*      */         
/*  817 */         for (WTreeListNode<RecipeListItem> subNode : itemNode.children) {
/*      */           
/*  819 */           if (((RecipeListItem)subNode.item).getRecipeId() == recipeId)
/*      */           {
/*  821 */             ((RecipeListItem)subNode.item).setIsFavourite(newIsFavourite);
/*      */           }
/*      */         } 
/*  824 */         for (WTreeListNode<RecipeListItem> subNode : itemNode.children)
/*      */         {
/*  826 */           checkSubordinates((RecipeListItem)subNode.item, recipeId, newIsFavourite);
/*      */         }
/*      */       } 
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setNotes(short recipeId, String newNotes) {
/*  840 */     Recipe recipe = this.recipes.get(Short.valueOf(recipeId));
/*  841 */     if (recipe != null) {
/*  842 */       recipe.setNotes(newNotes);
/*      */     }
/*  844 */     for (int i = 0; i < this.recipeItemList.size(); i++) {
/*      */       
/*  846 */       RecipeListItem item = this.recipeItemList.get(i);
/*      */       
/*  848 */       if (item.getRecipeId() == recipeId) {
/*      */         
/*  850 */         item.setNotes(newNotes);
/*      */       
/*      */       }
/*      */       else {
/*      */         
/*  855 */         checkSubordinates(item, recipeId, newNotes);
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private void checkSubordinates(RecipeListItem item, short recipeId, String newNotes) {
/*  862 */     WTreeListNode<RecipeListItem> itemNode = this.recipeItemTreeList.getNode(item);
/*  863 */     if (itemNode != null)
/*      */     {
/*  865 */       if (!itemNode.children.isEmpty() && itemNode.isOpen()) {
/*      */         
/*  867 */         for (WTreeListNode<RecipeListItem> subNode : itemNode.children) {
/*      */           
/*  869 */           if (((RecipeListItem)subNode.item).getRecipeId() == recipeId)
/*      */           {
/*  871 */             ((RecipeListItem)subNode.item).setNotes(newNotes);
/*      */           }
/*      */         } 
/*  874 */         for (WTreeListNode<RecipeListItem> subNode : itemNode.children)
/*      */         {
/*  876 */           checkSubordinates((RecipeListItem)subNode.item, recipeId, newNotes);
/*      */         }
/*      */       } 
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void removeRecipe(short recipeId) {
/*  885 */     Recipe recipe = this.recipes.remove(Short.valueOf(recipeId));
/*      */     int i;
/*  887 */     for (i = 0; i < this.recipeItemList.size(); i++) {
/*      */       
/*  889 */       RecipeListItem item = this.recipeItemList.get(i);
/*      */       
/*  891 */       if (item.getRecipeId() == recipeId);
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  897 */     for (i = 0; i < this.recipeItemList.size(); i++) {
/*      */       
/*  899 */       RecipeListItem item = this.recipeItemList.get(i);
/*  900 */       checkSubordinates(item, recipeId);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private void checkSubordinates(RecipeListItem item, short recipeId) {
/*  906 */     WTreeListNode<RecipeListItem> itemNode = this.recipeItemTreeList.getNode(item);
/*  907 */     if (itemNode != null)
/*      */     {
/*  909 */       if (!itemNode.children.isEmpty() && itemNode.isOpen()) {
/*      */         
/*  911 */         for (WTreeListNode<RecipeListItem> subNode : itemNode.children) {
/*      */           
/*  913 */           if (((RecipeListItem)subNode.item).getRecipeId() == recipeId);
/*      */         } 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  919 */         for (WTreeListNode<RecipeListItem> subNode : itemNode.children)
/*      */         {
/*  921 */           checkSubordinates((RecipeListItem)subNode.item, recipeId);
/*      */         }
/*      */       } 
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void buttonPressed(WButton button) {}
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void buttonClicked(WButton button) {
/*  936 */     String input = this.inputField.getText();
/*  937 */     if (button.equals(this.clearButton)) {
/*      */       
/*  939 */       setSearchHere();
/*  940 */       input = "";
/*      */     } 
/*  942 */     rebuildListFilteredBySearchType(input);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   void setSearchHere() {
/*  950 */     this.removeTextOnClick = true;
/*  951 */     this.inputField.setPenColor(0.8F, 0.8F, 0.8F);
/*  952 */     this.inputField.setTextMoveToEnd("Search here");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void rebuildListFilteredBySearchType(String filter) {
/*  961 */     WurmRadioButton rbSelected = this.radGroup.getCheckedRadioButton();
/*  962 */     if (rbSelected == this.rbNotes) {
/*  963 */       rebuildListFilteredByNotes(filter);
/*  964 */     } else if (rbSelected == this.rbIngredient) {
/*  965 */       rebuildListFilteredByIngredient(filter);
/*  966 */     } else if (rbSelected == this.rbCooker) {
/*  967 */       rebuildListFilteredByCooker(filter);
/*  968 */     } else if (rbSelected == this.rbContainer) {
/*  969 */       rebuildListFilteredByContainer(filter);
/*      */     } else {
/*  971 */       rebuildListFilteredByName(filter);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   void close() {
/* 1069 */     if (this.popup != null)
/* 1070 */       hud.removePopup(this.popup); 
/* 1071 */     this.popup = null;
/* 1072 */     closeChildWindows();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   void closePressed() {
/* 1079 */     hud.toggleRecipeListWindowVisible();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean hasInputField() {
/* 1086 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public WurmInputField getInputField() {
/* 1092 */     return this.inputField;
/*      */   }
/*      */ 
/*      */   
/*      */   void showNotes(RecipeListItem rli, String oldNotes, int xMouse, int yMouse) {
/* 1097 */     closeChildWindows();
/* 1098 */     this.callee = rli;
/* 1099 */     this.textWindow = new TextWindow(this, rli.getName() + " notes", "Edit notes", oldNotes, 200, xMouse, yMouse);
/*      */   }
/*      */ 
/*      */   
/*      */   void showConfirm(RecipeListItem rli, int xMouse, int yMouse) {
/* 1104 */     closeChildWindows();
/* 1105 */     this.callee = rli;
/* 1106 */     this
/* 1107 */       .confirmWindow = new ConfirmWindow(this, "Are you sure you want to do that?", "This will remove recipe \"" + rli.getName() + "\" from your cookbook.", xMouse, yMouse);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   void markRecipe(RecipeListItem rli) {
/* 1117 */     hud.getWorld().getServerConnection().sendMarkRecipe(rli.getRecipeId());
/*      */   }
/*      */ 
/*      */   
/*      */   void closeChildWindows() {
/* 1122 */     if (this.textWindow != null) {
/*      */       
/* 1124 */       this.textWindow.close();
/* 1125 */       this.textWindow = null;
/*      */     } 
/* 1127 */     if (this.confirmWindow != null) {
/*      */       
/* 1129 */       this.confirmWindow.close();
/* 1130 */       this.confirmWindow = null;
/*      */     } 
/* 1132 */     this.callee = null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void textConfirmed(String newText) {
/* 1139 */     if (this.callee != null)
/*      */     {
/*      */       
/* 1142 */       if (!this.callee.getNotes().equals(newText)) {
/*      */ 
/*      */         
/* 1145 */         hud.getWorld().getServerConnection().sendRecipeNotes(this.callee.getRecipeId(), newText);
/* 1146 */         setNotes(this.callee.getRecipeId(), newText);
/*      */       } 
/*      */     }
/* 1149 */     closeChildWindows();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void textCancelled() {
/* 1155 */     closeChildWindows();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void confirmed() {
/* 1162 */     if (this.callee != null) {
/*      */ 
/*      */       
/* 1165 */       hud.getWorld().getServerConnection().sendRemoveRecipe(this.callee.getRecipeId());
/* 1166 */       removeRecipe(this.callee.getRecipeId());
/*      */     } 
/* 1168 */     closeChildWindows();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void cancelled() {
/* 1174 */     closeChildWindows();
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\RecipeListWindow.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */