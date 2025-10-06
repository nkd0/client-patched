/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.game.inventory.InventoryMetaItem;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.gui.text.TextFont;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class CreationListWindow
/*     */   extends WWindow
/*     */   implements InputFieldListener, ButtonListener
/*     */ {
/*     */   final InventoryWindow inventoryWindow;
/*     */   private final WurmTreeList<CreationListItem> createItemTreeList;
/*     */   private Map<Short, CreationListItem> categoryMap;
/*     */   private final List<CreationListItem> createItemList;
/*     */   private final WurmInputField inputField;
/*     */   private boolean removeTextOnClick;
/*     */   private final SearchButton searchItemButton;
/*     */   private final SearchButton searchCategoryButton;
/*     */   private final SearchButton searchMaterialButton;
/*     */   private final WButton clearButton;
/*     */   private final SearchButton[] searchButtons;
/*     */   private final CreationListItem startingItems;
/*     */   private final CreationListItem additionalItems;
/*  32 */   private SearchType searchType = null;
/*     */   boolean openFirstTime = true;
/*     */   private short numberofItemsToRebuild;
/*     */   private int itemCount;
/*     */   private String searchOnLoad;
/*  37 */   private void setSearchType(SearchType newSearchType) { if (newSearchType.equals(this.searchType)) return;  this.searchType = newSearchType; for (SearchButton button : this.searchButtons) { if (this.searchType.equals(button.searchType)) { button.setTextColor(1.0F, 1.0F, 1.0F); } else { button.setTextColor(0.0F, 0.0F, 0.0F); }  }  } public void handleInput(String input) { this.searchOnLoad = input; rebuildListFilteredBySearchType(input); this.inputField.setTextMoveToEnd(input); } public void handleInputChanged(WurmInputField field, String input) { this.searchOnLoad = input; rebuildListFilteredBySearchType(input); } public void gameTick() { if (this.openFirstTime) { this.openFirstTime = false; this.createItemList.clear(); hud.getWorld().getServerConnection().sendRequestFullCreateItemList(); }  this.inputField.gameTick(); } public void renderComponent(Queue queue, float alpha) { this.inputField.width = this.width - this.searchItemButton.width - this.searchCategoryButton.width - this.clearButton.width - this.searchMaterialButton.width; this.searchItemButton.x = this.x + this.inputField.width - 3; this.searchCategoryButton.x = this.x + this.inputField.width + this.searchItemButton.width - 3; this.searchMaterialButton.x = this.x + this.inputField.width + this.searchItemButton.width + this.searchCategoryButton.width - 3; this.clearButton.x = this.x + this.inputField.width + this.searchItemButton.width + this.searchCategoryButton.width + this.searchMaterialButton.width - 3; super.renderComponent(queue, alpha); if (this.inputField.hasKbFocus) if (this.removeTextOnClick) { this.removeTextOnClick = false; this.inputField.setTextAndSelect(""); }   } protected void rebuildListFilteredByItem(String input) { this.createItemTreeList.clear(); for (int i = 0; i < this.createItemList.size(); i++) { CreationListItem item = this.createItemList.get(i); CreationListItem category = this.categoryMap.get(Short.valueOf(item.getCategoryId())); if (input.isEmpty() || item.getName().toLowerCase().contains(input.toLowerCase())) additemToRebuildList(item, category, !input.isEmpty());  }  this.createItemTreeList.setSortOn(-2); this.createItemTreeList.setSortOn(-1); } public CreationListWindow(InventoryWindow inventoryWindow) { super("CreationListWindow");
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
/* 340 */     this.itemCount = 0;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 501 */     this.searchOnLoad = ""; setTitle("Crafting Recipes"); this.inventoryWindow = inventoryWindow; int skillWidth = TextFont.getText().getWidth("weapon heads smithing") + 4 * Options.fontSizeDefault.value(); int textWidth = TextFont.getText().getWidth("1999") + 4 * Options.fontSizeDefault.value(); int[] colWidths = { skillWidth, textWidth }; String[] colNames = { "Skill", "Quantity" }; this.createItemTreeList = new WurmTreeList<>("item treelist", colWidths, colNames); WurmBorderPanel mainPanel = new WurmBorderPanel("test"); mainPanel.setComponent(this.createItemTreeList, 4); this.removeTextOnClick = true; this.inputField = new WurmInputField(this.name, this); this.inputField.setTextMoveToEnd("Search here"); this.searchItemButton = new SearchButton(SearchType.ITEM, "Search", this); this.searchCategoryButton = new SearchButton(SearchType.CATEGORY, "Search category", this); this.searchMaterialButton = new SearchButton(SearchType.MATERIAL, "Search material", this); this.clearButton = new WButton("Clear", this); this.searchButtons = new SearchButton[] { this.searchItemButton, this.searchCategoryButton, this.searchMaterialButton }; setSearchType(SearchType.ITEM); WurmArrayPanel<FlexComponent> array = new WurmArrayPanel<>(1); array.addComponent(this.inputField); array.addComponent(this.searchItemButton); array.addComponent(this.searchCategoryButton); array.addComponent(this.searchMaterialButton); array.addComponent(this.clearButton); mainPanel.setComponent(array, 2); this.categoryMap = new HashMap<>(); this.createItemList = new ArrayList<>(); setComponent(mainPanel); this.startingItems = new CreationListItem("Starting items", "", 0, (short)-1, (short)-1, false); this.additionalItems = new CreationListItem("Additional items", "", 0, (short)-1, (short)-1, false); setInitialSize(array.width, 300, false, 0.0F, 0.5F); }
/*     */   protected void rebuildListFilteredByItemEqualsWithoutMaterial(String input) { String inputString = input; if (inputString.indexOf(",") != -1) inputString = inputString.substring(0, inputString.indexOf(","));  this.createItemTreeList.clear(); for (int i = 0; i < this.createItemList.size(); i++) { CreationListItem item = this.createItemList.get(i); CreationListItem category = this.categoryMap.get(Short.valueOf(item.getCategoryId())); String compareString = item.getName(); if (compareString.indexOf(",") != -1) compareString = compareString.substring(0, compareString.indexOf(","));  if (inputString.isEmpty() || compareString.toLowerCase().equals(inputString.toLowerCase())) additemToRebuildList(item, category, !inputString.isEmpty());  }  this.createItemTreeList.setSortOn(-2); this.createItemTreeList.setSortOn(-1); }
/*     */   protected boolean didFindInputEqualsWithoutMaterial(String input) { String inputString = input; if (inputString.indexOf(",") != -1) inputString = inputString.substring(0, inputString.indexOf(","));  for (int i = 0; i < this.createItemList.size(); i++) { CreationListItem item = this.createItemList.get(i); String compareString = item.getName(); if (compareString.indexOf(",") != -1) compareString = compareString.substring(0, compareString.indexOf(","));  if (inputString.isEmpty() || compareString.toLowerCase().equals(inputString.toLowerCase())) return true;  }  return false; }
/* 504 */   protected void rebuildListFilteredByCategory(String input) { this.createItemTreeList.clear(); for (int i = 0; i < this.createItemList.size(); i++) { CreationListItem item = this.createItemList.get(i); CreationListItem category = this.categoryMap.get(Short.valueOf(item.getCategoryId())); if (input.isEmpty() || category.getName().toLowerCase().contains(input.toLowerCase())) additemToRebuildList(item, category, !input.isEmpty());  }  this.createItemTreeList.setSortOn(-2); this.createItemTreeList.setSortOn(-1); } protected void rebuildListFilteredByMaterial(String input) { this.createItemTreeList.clear(); for (int i = 0; i < this.createItemList.size(); i++) { CreationListItem item = this.createItemList.get(i); CreationListItem category = this.categoryMap.get(Short.valueOf(item.getCategoryId())); if (input.isEmpty() || hasItemChildWithName(item, input)) additemToRebuildList(item, category, !input.isEmpty());  }  this.createItemTreeList.setSortOn(-2); this.createItemTreeList.setSortOn(-1); } private boolean hasItemChildWithName(CreationListItem item, String input) { for (int i = 0; i < item.getChilds().size(); i++) { if (((CreationListItem)item.getChilds().get(i)).getName().toLowerCase().contains(input)) return true;  }  return false; } private void additemToRebuildList(CreationListItem item, CreationListItem category, boolean openCategory) { if (category != null) if (!this.createItemTreeList.containsNode(category)) { this.createItemTreeList.addTreeListItem(category, null); if (openCategory) this.createItemTreeList.getNode(category).setOpen(true);  }   this.createItemTreeList.addTreeListItem(item, category); for (int i = 0; i < item.getChilds().size(); i++) { if (i == 0) { this.createItemTreeList.addTreeListItem(this.startingItems, item); this.createItemTreeList.getNode(this.startingItems).setOpen(true); } else if (i == 2) { this.createItemTreeList.addTreeListItem(this.additionalItems, item); }  if (i > 1) { this.createItemTreeList.addTreeListItem(item.getChilds().get(i), this.additionalItems); } else { this.createItemTreeList.addTreeListItem(item.getChilds().get(i), this.startingItems); }  }  } public void setSearchItemAfterLoading(String parentName) { this.searchOnLoad = parentName; } public void handleEscape(WurmInputField field) {} public void addCategoryCreationLists(Map<Short, CreationListItem> categoryMap1, short numberofItemsToRebuild1) { this.categoryMap = categoryMap1; addWindowToCategorys(); this.numberofItemsToRebuild = numberofItemsToRebuild1; } private void addWindowToCategorys() { for (Map.Entry<Short, CreationListItem> it : this.categoryMap.entrySet()) { CreationListItem category = it.getValue(); category.setCreationListWindow(this); }  } public void addItemToCreationList(CreationListItem item) { this.itemCount++; this.createItemList.add(item); item.setCreationListWindow(this); for (int i = 0; i < item.getChilds().size(); i++) { CreationListItem child = item.getChilds().get(i); child.setCreationListWindow(this); }  if (this.itemCount == this.numberofItemsToRebuild) { rebuildListFilteredBySearchType(this.searchOnLoad); this.itemCount = 0; }  } public void buttonPressed(WButton button) {} public void buttonClicked(WButton button) { String input = this.inputField.getText(); if (button.equals(this.clearButton)) { this.removeTextOnClick = true; this.inputField.setTextMoveToEnd("Search here"); input = ""; } else if (button instanceof SearchButton) { setSearchType(((SearchButton)button).searchType); }  rebuildListFilteredBySearchType(input); } private void rebuildListFilteredBySearchType(String filter) { switch (this.searchType) { case CATEGORY: rebuildListFilteredByCategory(filter); return;case MATERIAL: rebuildListFilteredByMaterial(filter); return; }  rebuildListFilteredByItem(filter); } protected void addItemPopupWindow(int xMouse, int yMouse, final String parentName, final String sourceName, final String targetName) { WurmPopup popup = new WurmPopup("item", parentName, xMouse, yMouse); popup.addSeparator(); if (!Options.hideMenuExamine.value()) { popup.getClass(); popup.addButton(new WurmPopup.WPopupLiveButton(popup, "Add starting items to crafting", null) { protected void handleLeftClick() { InventoryMetaItem sourceItem = null; InventoryMetaItem targetItem = null; if (!sourceName.isEmpty()) if (sourceName.equals("hand")) { sourceItem = hud.getPaperDollInventory().getHandItem(); } else { sourceItem = CreationListWindow.this.inventoryWindow.getInventoryListComponent().getItemWithName(sourceName, 0); }   if (!targetName.isEmpty()) if (targetName.equals("hand")) { targetItem = hud.getPaperDollInventory().getHandItem(); } else if (sourceName.equals(targetName)) { targetItem = CreationListWindow.this.inventoryWindow.getInventoryListComponent().getItemWithName(targetName, 1); } else { targetItem = CreationListWindow.this.inventoryWindow.getInventoryListComponent().getItemWithName(targetName, 0); }   hud.openCreationWindowVisible(); hud.getCreationWindow().addToCreationframes(parentName, sourceItem, targetItem); } }
/*     */         ); }  String helpString = getHelpString(parentName); popup.addSeparator(); popup.addHelpButton("Find on Wurmpedia", helpString); hud.showPopupComponent(popup); } protected void addOnlyHelpButton(int xMouse, int yMouse, String parentName) { WurmPopup popup = new WurmPopup("item", parentName, xMouse, yMouse); String helpString = getHelpString(parentName); popup.addSeparator(); popup.addHelpButton("Find on Wurmpedia", helpString); hud.showPopupComponent(popup); }
/*     */   private String getHelpString(String parentName) { String result = parentName; if (result.indexOf(",") != -1) result = result.substring(0, result.indexOf(","));  result = result.replaceAll(" ", "_"); return "Item:" + result; }
/*     */   protected void setSearchText(String input) { this.inputField.setTextMoveToEnd(input); }
/*     */   void closePressed() { hud.toggleCreationListWindowVisible(); }
/*     */   public boolean getOpenFirstTime() { return this.openFirstTime; }
/* 510 */   public boolean hasInputField() { return true; }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public WurmInputField getInputField() {
/* 516 */     return this.inputField;
/*     */   }
/*     */   
/*     */   private enum SearchType
/*     */   {
/* 521 */     ITEM,
/* 522 */     CATEGORY,
/* 523 */     MATERIAL;
/*     */   }
/*     */   
/*     */   private static final class SearchButton
/*     */     extends WButton
/*     */   {
/*     */     final CreationListWindow.SearchType searchType;
/*     */     
/*     */     SearchButton(CreationListWindow.SearchType searchType, String label, CreationListWindow parent) {
/* 532 */       super(label, parent);
/* 533 */       this.searchType = searchType;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\CreationListWindow.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */