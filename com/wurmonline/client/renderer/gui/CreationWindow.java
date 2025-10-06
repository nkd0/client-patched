/*      */ package com.wurmonline.client.renderer.gui;
/*      */ 
/*      */ import com.wurmonline.client.game.inventory.InventoryMetaItem;
/*      */ import com.wurmonline.client.game.inventory.InventoryMetaListener;
/*      */ import com.wurmonline.client.game.inventory.InventoryMetaWindowView;
/*      */ import com.wurmonline.client.options.Options;
/*      */ import com.wurmonline.client.renderer.PickData;
/*      */ import com.wurmonline.client.renderer.backend.Queue;
/*      */ import com.wurmonline.client.renderer.gui.text.TextFont;
/*      */ import com.wurmonline.client.resources.textures.ResourceTexture;
/*      */ import com.wurmonline.client.resources.textures.ResourceTextureLoader;
/*      */ import com.wurmonline.client.resources.textures.Texture;
/*      */ import com.wurmonline.shared.constants.PlayerAction;
/*      */ import com.wurmonline.shared.util.ItemTypeUtilites;
/*      */ import java.util.ArrayList;
/*      */ import java.util.List;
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
/*      */ public class CreationWindow
/*      */   extends WWindow
/*      */   implements InventoryMetaListener
/*      */ {
/*      */   boolean isUnfinishedView = false;
/*      */   private final WurmTreeList<CreationItemTreeLisItem> createItemList;
/*      */   private final WurmTreeList<CreationItemTreeLisItem> unfinishedItemList;
/*      */   private CreationItemTreeLisItem currentCategory;
/*      */   private final TextureButton createButton;
/*      */   private final TextureButton continueButton;
/*      */   private final TextureButton cancelButton;
/*      */   private final CreationFrame source;
/*      */   private final CreationFrame target;
/*   40 */   WurmBorderPanel mainPanel = new WurmBorderPanel("Creation Window");
/*      */   
/*      */   private final WurmProgressBar progressBar;
/*      */   private final TextureButton toggleCreationListButton;
/*      */   private final TextureButton decreaseButton;
/*      */   private final TextureButton addButton;
/*      */   private final TextureButton addMaxButton;
/*      */   private final TextureButton decreaseMaxButton;
/*      */   private final WurmTextPanel numberOfActionsTodo;
/*   49 */   private int maxnumberOfActions = 3;
/*   50 */   private int selectedActions = 1;
/*      */   
/*      */   private TextureButton[] queList;
/*   53 */   private int actionInUse = 0;
/*      */   
/*      */   private boolean isFail = false;
/*   56 */   private float failAlpha = -1.0F;
/*      */   
/*      */   private final TextureButton fail;
/*      */   
/*      */   private final TextureButton succes;
/*      */   
/*      */   private boolean isFirstTimeOpen = true;
/*      */   private ResourceTexture playerBackground;
/*   64 */   private final int resultIconX = 147;
/*   65 */   private final int resultIconY = 214;
/*   66 */   private final int resultWidth = 32;
/*   67 */   private final int resultHeight = 32;
/*      */   
/*   69 */   private short lastSelectedAction = 0;
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*   74 */   private String itemNameToSelect = "";
/*      */   
/*      */   final InventoryMetaWindowView playerInventory;
/*      */   
/*      */   private final TextureButton addHandButton;
/*      */   
/*      */   private final TextureButton removeCraftingList;
/*      */   private final TextureButton addCraftingList;
/*   82 */   private final int originalWidht = 646;
/*   83 */   private final int originalHeight = 425;
/*      */   
/*   85 */   private final int craftingListToggledWidth = 326;
/*   86 */   private final int craftingListToggledHeight = 425;
/*      */ 
/*      */   
/*      */   private boolean isShowingCraftingList = true;
/*      */ 
/*      */   
/*      */   private final MindLogicCalculator mindLogicCalculator;
/*      */ 
/*      */   
/*   95 */   protected List<Long> removedUsedItems = new ArrayList<>();
/*      */   private short unfinishedActionId;
/*      */   private long lastCombinedId;
/*      */   private boolean requestCombinedList;
/*   99 */   private boolean isSourceCombined; public void changeTreeListView(boolean showList, boolean toUnfinished) { if (showList) { if (toUnfinished) { this.mainPanel.setComponent(this.unfinishedItemList, 1); } else { this.mainPanel.setComponent(this.createItemList, 1); }  } else { this.mainPanel.setComponent((FlexComponent)null, 1); }  } public void load() { this.playerBackground = ResourceTextureLoader.getNearestTexture("img.gui.crafting.background"); this.createButton.loadTexture(); this.continueButton.loadTexture(); this.cancelButton.loadTexture(); this.decreaseButton.loadTexture(); this.addButton.loadTexture(); this.addMaxButton.loadTexture(); this.decreaseMaxButton.loadTexture(); this.toggleCreationListButton.loadTexture(); this.addHandButton.loadTexture(); this.removeCraftingList.loadTexture(); this.addCraftingList.loadTexture(); this.fail.loadTexture(); this.succes.loadTexture(); for (int i = 0; i < this.queList.length; i++) this.queList[i].loadTexture();  } public void pick(PickData pickData, int xMouse, int yMouse) { this.source.pick(pickData, xMouse, yMouse); this.target.pick(pickData, xMouse, yMouse); this.toggleCreationListButton.pick(pickData, xMouse, yMouse); this.addHandButton.pick(pickData, xMouse, yMouse); if (this.isShowingCraftingList) { this.removeCraftingList.pick(pickData, xMouse, yMouse); } else { this.addCraftingList.pick(pickData, xMouse, yMouse); }  if (!this.createItemList.getSelections().isEmpty()) { if (yMouse >= this.y + 214 && yMouse < this.y + 214 + 32 && xMouse >= this.x + 147 && xMouse < this.x + 147 + 32) { String resultName = ((CreationItemTreeLisItem)this.createItemList.getSelections().get(0)).getName(); pickData.reset(); pickData.addText(resultName); }  } else if (this.isUnfinishedView) { if (yMouse >= this.y + 214 && yMouse < this.y + 214 + 32 && xMouse >= this.x + 147 && xMouse < this.x + 147 + 32) { String resultName = ""; if (this.source.isItemUnfinished()) { resultName = this.source.getFirstItemName(); } else if (this.target.isItemUnfinished()) { resultName = this.target.getFirstItemName(); }  if (!resultName.isEmpty()) { resultName = resultName.replace("Unfinished ", ""); resultName = resultName.replace("Incomplete ", ""); pickData.reset(); pickData.addText(resultName); }  }  }  for (int i = 0; i < this.queList.length; i++) this.queList[i].pick(pickData, xMouse, yMouse);  } protected void renderComponent(Queue queue, float alpha) { if (this.isFirstTimeOpen) { this.isFirstTimeOpen = false; this.maxnumberOfActions = this.mindLogicCalculator.getMaxNumberOfActions(); this.numberOfActionsTodo.removeAllLines(); this.numberOfActionsTodo.gameTick(); this.numberOfActionsTodo.addLine(this.selectedActions + " / " + this.maxnumberOfActions); }  if (this.actionInUse == 0) if (!this.removedUsedItems.isEmpty()) this.removedUsedItems.clear();   super.renderComponent(queue, alpha); renderResourceTexture(queue, this.x + 3, this.y + 21, 320, 400, this.playerBackground); renderFrames(queue); renderButtons(queue); renderResultIcon(queue); renderActionResultEffect(queue); renderQueList(queue); this.source.renderText(queue, this.text); this.target.renderText(queue, this.text); if (this.maxnumberOfActions == 10) { if (this.selectedActions == 10) { this.numberOfActionsTodo.x = this.x + 141; } else { this.numberOfActionsTodo.x = this.x + 144; }  } else { this.numberOfActionsTodo.x = this.x + 146; }  this.numberOfActionsTodo.y = this.y + 310 + 17; this.numberOfActionsTodo.renderComponent(queue, alpha); this.progressBar.setPosition(this.x + 60 + 3, this.y + 336 + 21); this.progressBar.renderComponent(queue, alpha); } private void renderFrames(Queue queue) { this.source.render(queue, this.x, this.y); this.target.render(queue, this.x, this.y); } private void renderButtons(Queue queue) { this.continueButton.gameTick(this.x, this.y); this.createButton.gameTick(this.x, this.y); if (this.isUnfinishedView) { this.continueButton.render(queue, this.continueButton.getIsToggled()); } else { this.createButton.render(queue, this.createButton.getIsToggled()); }  this.cancelButton.gameTick(this.x, this.y); this.cancelButton.render(queue, this.cancelButton.getIsToggled()); this.decreaseButton.gameTick(this.x, this.y); this.decreaseButton.render(queue, this.decreaseButton.getIsToggled()); this.addButton.gameTick(this.x, this.y); this.addButton.render(queue, this.addButton.getIsToggled()); this.decreaseMaxButton.gameTick(this.x, this.y); this.decreaseMaxButton.render(queue, this.decreaseMaxButton.getIsToggled()); this.addMaxButton.gameTick(this.x, this.y); this.addMaxButton.render(queue, this.addMaxButton.getIsToggled()); this.toggleCreationListButton.gameTick(this.x, this.y); this.toggleCreationListButton.render(queue, this.toggleCreationListButton.getIsToggled()); this.addHandButton.gameTick(this.x, this.y); this.addHandButton.render(queue, this.addHandButton.getIsToggled()); this.removeCraftingList.gameTick(this.x, this.y); this.addCraftingList.gameTick(this.x, this.y); if (this.isShowingCraftingList) { this.removeCraftingList.render(queue, this.removeCraftingList.getIsToggled()); } else { this.addCraftingList.render(queue, this.removeCraftingList.getIsToggled()); }  } private void renderQueList(Queue queue) { if (this.actionInUse > this.maxnumberOfActions) { this.actionInUse = this.maxnumberOfActions; } else if (this.actionInUse < 0) { this.actionInUse = 0; }  for (int i = 0; i < this.queList.length; i++) { this.queList[i].gameTick(this.x, this.y); boolean isEnabled = (i > this.maxnumberOfActions - 1); boolean isInUse = (i < this.actionInUse); this.queList[i].setIsToggled(isInUse); this.queList[i].render(queue, isEnabled); }  } private void renderActionResultEffect(Queue queue) { if (this.failAlpha >= 0.0F) { this.failAlpha -= 0.01F; if (this.failAlpha < 0.0F) { this.failAlpha = -1.0F; this.fail.setColourAlpha(0.0F); this.succes.setColourAlpha(0.0F); } else if (this.isFail) { this.fail.setColourAlpha(this.failAlpha); this.fail.gameTick(this.x, this.y); this.fail.render(queue, false); } else { this.succes.setColourAlpha(this.failAlpha); this.succes.gameTick(this.x, this.y); this.succes.render(queue, false); }  }  } private void renderResultIcon(Queue queue) { Texture texture = null; if (!this.createItemList.getSelections().isEmpty()) texture = ((CreationItemTreeLisItem)this.createItemList.getSelections().get(0)).getIcon();  if (this.isUnfinishedView) if (this.source.isItemUnfinished()) { texture = this.source.getTexture(); } else if (this.target.isItemUnfinished()) { texture = this.target.getTexture(); }   if (texture != null) Renderer.texturedQuadAlphaBlend(queue, texture, 1.0F, 1.0F, 1.0F, 1.0F, (this.x + 147), (this.y + 214), 32.0F, 32.0F, 0.0F, 0.0F, 1.0F, 1.0F);  } private void renderResourceTexture(Queue queue, int xPosition, int yPosition, int width1, int height1, ResourceTexture texture) { Renderer.texturedQuadAlphaBlend(queue, (Texture)texture, 1.0F, 1.0F, 1.0F, 1.0F, xPosition, yPosition, width1, height1, 0.0F, 0.0F, 1.0F, 1.0F); } public CreationWindow(InventoryMetaWindowView playerInventory) { super("Crafting");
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
/*  488 */     this.unfinishedActionId = -1;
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
/*      */     
/* 1336 */     this.lastCombinedId = -1L;
/* 1337 */     this.requestCombinedList = false; this.playerInventory = playerInventory; setTitle("Crafting"); setInitialSize(646, 425, false); this.resizable = false; playerInventory.addItemListener(this); this.mindLogicCalculator = (new MindLogicCalculator(hud) {
/*      */         public void onMaxNumberOfActionsChanged(int oldNumber, int newNumber) { CreationWindow.this.newMaxNumberOfActions(oldNumber, newNumber); }
/*      */       }).init(); this.text = TextFont.getStaticSizeText(); int Chance = this.text.getWidth("Chance") + 4 * Options.fontSizeDefault.value(); int[] colWidths = { Chance }; String[] colNames = { "Chance" }; this.createItemList = new WurmTreeList<>("item treelist", colWidths, colNames); this.createItemList.changeText(TextFont.getStaticSizeText()); this.createItemList.hasImpColumn = false; this.createItemList.setSize(320, this.height); String[] colNames1 = { "Quantity" }; this.unfinishedItemList = new WurmTreeList<>("unfinished ItemL ist", colWidths, colNames1); this.unfinishedItemList.changeText(TextFont.getStaticSizeText()); this.unfinishedItemList.hasImpColumn = false; this.unfinishedItemList.setSize(320, this.height); this.removeCraftingList = new TextureButton("img.gui.crafting.decrese", 19, 22, 296, 166, "Remove crafting list", 3, 21); this.addCraftingList = new TextureButton("img.gui.crafting.add", 19, 22, 296, 166, "Add crafting list", 3, 21); this.addHandButton = new TextureButton("img.gui.crafting.hand", 20, 20, 34, 11, "Add hand", 3, 21); this.toggleCreationListButton = new TextureButton("img.gui.crafting.recipe", 29, 37, 9, 355, "Toggle crafting recipes", 3, 21); this.createButton = new TextureButton("img.gui.crafting.create", 136, 28, 92, 242, "Create", 3, 21); this.continueButton = new TextureButton("img.gui.crafting.continue", 136, 28, 92, 242, "Continue", 3, 21); this.cancelButton = new TextureButton("img.gui.crafting.cancel", 100, 26, 110, 364, "Cancel", 3, 21); this.fail = new TextureButton("img.gui.crafting.fail", 42, 45, 139, 183, "", 3, 21); this.succes = new TextureButton("img.gui.crafting.succes", 40, 40, 140, 189, "", 3, 21); this.decreaseButton = new TextureButton("img.gui.crafting.decrese", 19, 22, 110, 305, "left", 3, 21); this.addButton = new TextureButton("img.gui.crafting.add", 19, 22, 191, 305, "right", 3, 21); this.decreaseMaxButton = new TextureButton("img.gui.crafting.decresemax", 29, 23, 75, 304, "left", 3, 21); this.addMaxButton = new TextureButton("img.gui.crafting.addmax", 29, 23, 216, 304, "right", 3, 21); this.source = new CreationFrame(59, 14, "Source"); this.target = new CreationFrame(219, 14, "Target"); this.progressBar = new WurmProgressBar(""); this.progressBar.text = TextFont.getStaticSizeText(); this.progressBar.width = 200; this.progressBar.setCustomHeight(17); this.numberOfActionsTodo = new WurmTextPanel(false); this.numberOfActionsTodo.text = TextFont.getStaticSizeText(); this.numberOfActionsTodo.addLine(this.selectedActions + " / " + this.maxnumberOfActions); this.queList = new TextureButton[10]; for (int i = 0; i < this.queList.length; i++) this.queList[i] = new TextureButton("img.gui.crafting.que", 20, 20, 42 + 24 * i, 276, "Action queue.\nHow many actions you can queue up depends on your mind logic.", 3, 21, 0, 0, 20, 40, false);  this.mainPanel.setComponent(this.createItemList, 1); setComponent(this.mainPanel); }
/*      */   public void setIsUnfinishedView(boolean isUnfinishedView) { this.isUnfinishedView = isUnfinishedView; changeTreeListView(this.isShowingCraftingList, isUnfinishedView); this.unfinishedItemList.clear(); }
/*      */   public void setCurrentCategory(String categoryName) { if (!this.isUnfinishedView) { this.currentCategory = new CreationItemTreeLisItem(this, categoryName, (short)-1, (short)-1, (short)-1, false); this.createItemList.addTreeListItem(this.currentCategory, (CreationItemTreeLisItem)null); } else { this.currentCategory = new CreationItemTreeLisItem(this, categoryName, (short)-1, (short)-1, (short)-1, false); this.unfinishedItemList.addTreeListItem(this.currentCategory, (CreationItemTreeLisItem)null); }  }
/* 1342 */   public void AddCreationItem(String itemName, short procent, short actionId, short iconId) { if (this.isUnfinishedView) { if (this.currentCategory != null) { this.unfinishedItemList.addTreeListItem(new CreationItemTreeLisItem(this, itemName, procent, actionId, iconId, false), this.currentCategory); this.unfinishedItemList.toggleAllNodes(true); this.unfinishedActionId = actionId; }  } else if (this.currentCategory != null) { CreationItemTreeLisItem item = new CreationItemTreeLisItem(this, itemName, procent, actionId, iconId, true); this.createItemList.addTreeListItem(item, this.currentCategory); this.createItemList.toggleAllNodes(true); if (item.getActionId() == this.lastSelectedAction) { this.createItemList.clearSelections(); WTreeListNode<CreationItemTreeLisItem> node = this.createItemList.getNode(item); if (node != null) node.setSelected(true);  }  if (!this.itemNameToSelect.isEmpty()) if (item.getName().equalsIgnoreCase(this.itemNameToSelect)) { this.createItemList.clearSelections(); WTreeListNode<CreationItemTreeLisItem> node = this.createItemList.getNode(item); if (node != null) node.setSelected(true);  this.itemNameToSelect = ""; }   }  } void closePressed() { hud.toggleCreationWindowVisible(); } protected boolean checkIfItemCanBeAdded(InventoryMetaItem item) { boolean canBeAdded = checkIfPlayerIsOwner(item); if (canBeAdded) canBeAdded = !checkIfItemIsGroup(item);  return canBeAdded; } private boolean checkIfPlayerIsOwner(InventoryMetaItem item) { if (item != null) return (this.playerInventory.getItem(item.getId()) != null);  return false; } private boolean checkIfItemIsGroup(InventoryMetaItem item) { if (item != null) return ItemTypeUtilites.isInventoryGroup(item.getTypeBits());  return false; } public final void itemDropped(int xMouse, int yMouse, DraggableComponent draggedObject) { InventoryMetaItem itemToAdd = null; List<InventoryListComponent.InventoryTreeListItem> list = null; List<InventoryContainerWindow.InventoryContainerItem> list1 = null; if (draggedObject instanceof InventoryListComponent.InventoryTreeListItem) { InventoryListComponent.InventoryTreeListItem draggedItem = (InventoryListComponent.InventoryTreeListItem)draggedObject; itemToAdd = draggedItem.item; list = draggedItem.getSelectedItems(); } else if (draggedObject instanceof PaperDollItem) { PaperDollItem draggedItem = (PaperDollItem)draggedObject; itemToAdd = draggedItem.getItem(); } else if (draggedObject instanceof PaperDollSlot) { PaperDollSlot draggedItem = (PaperDollSlot)draggedObject; itemToAdd = draggedItem.getItem(); } else if (draggedObject instanceof InventoryContainerWindow.InventoryContainerItem) { InventoryContainerWindow.InventoryContainerItem draggedItem = (InventoryContainerWindow.InventoryContainerItem)draggedObject; itemToAdd = draggedItem.getItem(); list1 = draggedItem.getSelectedItems(); } else if (draggedObject instanceof ToolBeltComponent.ToolBeltItem) { ToolBeltComponent.ToolBeltItem draggedItem = (ToolBeltComponent.ToolBeltItem)draggedObject; itemToAdd = draggedItem.getItem(); }  if (checkIfItemCanBeAdded(itemToAdd)) if (addToCreationframes(itemToAdd, list, list1, xMouse, yMouse)) requestCreationList();   } protected void itemDroppedKeyBind(DraggableComponent draggedObject) { InventoryMetaItem itemToAdd = null; List<InventoryListComponent.InventoryTreeListItem> list = null; List<InventoryContainerWindow.InventoryContainerItem> list1 = null; if (draggedObject instanceof InventoryListComponent.InventoryTreeListItem) { InventoryListComponent.InventoryTreeListItem draggedItem = (InventoryListComponent.InventoryTreeListItem)draggedObject; itemToAdd = draggedItem.item; list = draggedItem.getSelectedItems(); } else if (draggedObject instanceof PaperDollItem) { PaperDollItem draggedItem = (PaperDollItem)draggedObject; itemToAdd = draggedItem.getItem(); } else if (draggedObject instanceof PaperDollSlot) { PaperDollSlot draggedItem = (PaperDollSlot)draggedObject; itemToAdd = draggedItem.getItem(); } else if (draggedObject instanceof InventoryContainerWindow.InventoryContainerItem) { InventoryContainerWindow.InventoryContainerItem draggedItem = (InventoryContainerWindow.InventoryContainerItem)draggedObject; itemToAdd = draggedItem.getItem(); list1 = draggedItem.getSelectedItems(); }  if (checkIfItemCanBeAdded(itemToAdd)) { addToCreationframes(itemToAdd, list, list1); requestCreationList(); }  } public void sendCombineAction(long sourceId, long[] targetId, CreationFrame frame) { hud.getWorld().getServerConnection().sendAction(sourceId, targetId, PlayerAction.COMBINE);
/* 1343 */     this.lastCombinedId = sourceId;
/* 1344 */     this.isSourceCombined = frame.equals(this.source);
/* 1345 */     this.requestCombinedList = true; } protected void itemDroppedKeyBindSingle(InventoryMetaItem itemToAdd) { if (checkIfItemCanBeAdded(itemToAdd)) { addToCreationframes(itemToAdd, (List<InventoryListComponent.InventoryTreeListItem>)null, (List<InventoryContainerWindow.InventoryContainerItem>)null); requestCreationList(); }  } public void addCreationGroundItem(String name1, long id, float quality, float damage, float weight, short iconId, CreationFrame.ItemType itemType) { hud.openCreationWindowVisible(); if (this.source.getFirstItemId() == -1L) { this.source.clearItemList(); this.source.addGroundItem(name1, id, quality, damage, weight, itemType); this.source.setTexture(iconId); this.target.clearGroundItemIfId(id); if (this.source.isItemUnfinished() && this.target.isItemUnfinished()) { this.target.clearGroundItem(); this.target.clearItemList(); this.target.clearTexture(); }  } else if (this.target.getFirstItemId() == -1L) { this.target.clearItemList(); this.target.addGroundItem(name1, id, quality, damage, weight, itemType); this.target.setTexture(iconId); this.source.clearGroundItemIfId(id); if (this.target.isItemUnfinished() && this.source.isItemUnfinished()) { this.source.clearGroundItem(); this.source.clearItemList(); this.source.clearTexture(); }  } else { this.source.clearItemList(); this.source.addGroundItem(name1, id, quality, damage, weight, itemType); this.source.setTexture(iconId); this.target.clearGroundItemIfId(id); if (this.source.isItemUnfinished() && this.target.isItemUnfinished()) { this.target.clearGroundItem(); this.target.clearItemList(); this.target.clearTexture(); }  }  requestCreationList(); } public void replaceCreationGroundItem(long replaceWithId, String name1, long id, float quality, float damage, float weight, short iconId, CreationFrame.ItemType itemType) { if (replaceWithId == -10L) { addCreationGroundItem(name1, id, quality, damage, weight, iconId, itemType); } else { if (this.source.getFirstItemId() == replaceWithId) { this.source.clearItemList(); this.source.addGroundItem(name1, id, quality, damage, weight, itemType); this.source.setTexture(iconId); this.target.clearGroundItemIfId(id); if (this.source.isItemUnfinished() && this.target.isItemUnfinished()) { this.target.clearGroundItem(); this.target.clearItemList(); this.target.clearTexture(); }  } else if (this.target.getFirstItemId() == replaceWithId) { this.target.clearItemList(); this.target.addGroundItem(name1, id, quality, damage, weight, itemType); this.target.setTexture(iconId); this.source.clearGroundItemIfId(id); if (this.target.isItemUnfinished() && this.source.isItemUnfinished()) { this.source.clearGroundItem(); this.source.clearItemList(); this.source.clearTexture(); }  }  requestCreationList(); }  } public void updateCreationGroundItem(long id, float ql, float weight, float damage) { if (this.source.getGroundItemId() == id) { this.source.updateGroundItem(ql, weight, damage); } else if (this.target.getGroundItemId() == id) { this.target.updateGroundItem(ql, weight, damage); }  } public void removeCreationGroundItem(long id) { if (this.source.getGroundItemId() == id) { this.source.clearGroundItem(); this.source.clearTexture(); } else if (this.target.getGroundItemId() == id) { this.target.clearGroundItem(); this.target.clearTexture(); }  requestCreationList(); }
/*      */   protected boolean addToCreationframes(InventoryMetaItem itemToAdd, List<InventoryListComponent.InventoryTreeListItem> list, List<InventoryContainerWindow.InventoryContainerItem> list1, int xMouse, int yMouse) { boolean wasAnythingAdded = false; if (itemToAdd != null) if (this.source.checkIfSlotHovered(xMouse, yMouse)) { wasAnythingAdded = true; addToCreationFrameSource(itemToAdd, list, list1); } else if (this.target.checkIfSlotHovered(xMouse, yMouse)) { wasAnythingAdded = true; addToCreationFrameTarget(itemToAdd, list, list1); }   return wasAnythingAdded; }
/*      */   private void addToCreationFrameSource(InventoryMetaItem itemToAdd, List<InventoryListComponent.InventoryTreeListItem> list, List<InventoryContainerWindow.InventoryContainerItem> list1) { this.source.addToRemovedUsedItems(this, getActionInUse()); this.source.clearGroundItem(); this.source.clearItemList(); this.source.clearTexture(); this.source.setTexture(itemToAdd); boolean didAddChildren = false; if (list != null && list.size() > 1) { for (int i = 0; i < list.size(); i++) { if (itemToAdd.getType() == ((InventoryListComponent.InventoryTreeListItem)list.get(i)).item.getType()) { this.source.addItem(((InventoryListComponent.InventoryTreeListItem)list.get(i)).item); this.target.removeItem(((InventoryListComponent.InventoryTreeListItem)list.get(i)).item); didAddChildren = true; }  }  } else if (list1 != null && list1.size() > 1) { for (int i = 0; i < list1.size(); i++) { if (itemToAdd.getType() == ((InventoryContainerWindow.InventoryContainerItem)list1.get(i)).getItem().getType()) { this.source.addItem(((InventoryContainerWindow.InventoryContainerItem)list1.get(i)).getItem()); this.target.removeItem(((InventoryContainerWindow.InventoryContainerItem)list1.get(i)).getItem()); didAddChildren = true; }  }  }  if (!didAddChildren) { this.source.addItem(itemToAdd); this.target.removeItem(itemToAdd); }  if (this.source.isItemUnfinished() && this.target.isItemUnfinished()) { this.target.clearGroundItem(); this.target.clearItemList(); this.target.clearTexture(); }  }
/*      */   private void addToCreationFrameTarget(InventoryMetaItem itemToAdd, List<InventoryListComponent.InventoryTreeListItem> list, List<InventoryContainerWindow.InventoryContainerItem> list1) { this.target.addToRemovedUsedItems(this, getActionInUse()); this.target.clearGroundItem(); this.target.clearItemList(); this.target.clearTexture(); this.target.setTexture(itemToAdd); boolean didAddChildren = false; if (list != null && list.size() > 1) { for (int i = 0; i < list.size(); i++) { if (itemToAdd.getType() == ((InventoryListComponent.InventoryTreeListItem)list.get(i)).item.getType()) { this.target.addItem(((InventoryListComponent.InventoryTreeListItem)list.get(i)).item); this.source.removeItem(((InventoryListComponent.InventoryTreeListItem)list.get(i)).item); didAddChildren = true; }  }  } else if (list1 != null && list1.size() > 1) { for (int i = 0; i < list1.size(); i++) { if (itemToAdd.getType() == ((InventoryContainerWindow.InventoryContainerItem)list1.get(i)).getItem().getType()) { this.target.addItem(((InventoryContainerWindow.InventoryContainerItem)list1.get(i)).getItem()); this.source.removeItem(((InventoryContainerWindow.InventoryContainerItem)list1.get(i)).getItem()); didAddChildren = true; }  }  }  if (!didAddChildren) { this.target.addItem(itemToAdd); this.source.removeItem(itemToAdd); }  if (this.target.isItemUnfinished() && this.source.isItemUnfinished()) { this.source.clearGroundItem(); this.source.clearItemList(); this.source.clearTexture(); }  }
/*      */   protected void addToCreationframes(InventoryMetaItem itemToAdd, List<InventoryListComponent.InventoryTreeListItem> list, List<InventoryContainerWindow.InventoryContainerItem> list1) { boolean addToSource = false; if (this.source.getFirstItemId() == -1L) { addToSource = true; } else if (this.target.getFirstItemId() == -1L) { addToSource = false; } else { addToSource = true; }  if (addToSource) { addToCreationFrameSource(itemToAdd, list, list1); } else { addToCreationFrameTarget(itemToAdd, list, list1); }  }
/* 1350 */   protected void sendCreateAction() { if (this.isUnfinishedView)
/*      */     
/*      */     { 
/* 1353 */       if (this.source.isFence() || this.target.isFence())
/*      */       {
/* 1355 */         sendUnfinishedCreateAction(PlayerAction.CONTINUE_BUILDING);
/*      */       }
/* 1357 */       else if (this.source.isWall() || this.target.isWall())
/*      */       {
/* 1359 */         sendUnfinishedCreateAction(new PlayerAction(this.unfinishedActionId, 65535, "", false));
/*      */       }
/* 1361 */       else if (this.source.isFloorOrRoof() || this.target.isFloorOrRoof())
/*      */       {
/* 1363 */         sendUnfinishedCreateAction(new PlayerAction(this.unfinishedActionId, 65535, "", false));
/*      */       }
/*      */       else
/*      */       {
/* 1367 */         sendUnfinishedCreateAction(PlayerAction.CONTINUE);
/*      */       }
/*      */        }
/*      */     else
/*      */     
/* 1372 */     { sendNormalCreationAction(); }  } public void addToCreationframes(String itemToCreateName, InventoryMetaItem sourceItem, InventoryMetaItem targetItem) { boolean addedBothItems = true; if (sourceItem != null) { this.source.clearGroundItem(); this.source.clearItemList(); this.source.clearTexture(); this.source.setTexture(sourceItem); this.source.addItem(sourceItem); this.target.removeItem(sourceItem); } else { this.source.clearGroundItem(); this.source.clearItemList(); this.source.clearTexture(); this.source.setTexture(sourceItem); this.source.setTexture((short)60); this.source.addGroundItem("You don't have that item.", -1L, -1.0F, -1.0F, -1.0F, CreationFrame.ItemType.NONE); addedBothItems = false; }  if (targetItem != null) { this.target.clearGroundItem(); this.target.clearItemList(); this.target.clearTexture(); this.target.setTexture(targetItem); this.target.addItem(targetItem); this.source.removeItem(targetItem); } else { this.target.clearGroundItem(); this.target.clearItemList(); this.target.clearTexture(); this.target.setTexture((short)60); this.target.addGroundItem("You don't have that item.", -1L, -1.0F, -1.0F, -1.0F, CreationFrame.ItemType.NONE); addedBothItems = false; }  if (addedBothItems) { this.itemNameToSelect = itemToCreateName; this.lastSelectedAction = 0; }  requestCreationList(); } public void addInventoryItem(InventoryMetaItem item) { if (this.lastCombinedId == item.getId()) { if (this.isSourceCombined) { this.source.addItem(item); this.source.setTexture(item); } else { this.target.addItem(item); this.target.setTexture(item); }  if (this.requestCombinedList) { this.requestCombinedList = false; requestCreationList(); }  }  } public void removeInventoryItem(InventoryMetaItem item) { CreationFrame.RemovedResult sourceResult = this.source.removeItem(item); if (sourceResult == CreationFrame.RemovedResult.ALL) { requestCreationList(); } else if (sourceResult == CreationFrame.RemovedResult.ONE) { if (this.target.isItemUnfinished() || this.source.isItemUnfinished()) requestCreationList();  }  CreationFrame.RemovedResult targetResult = this.target.removeItem(item); if (targetResult == CreationFrame.RemovedResult.ALL) { requestCreationList(); } else if (targetResult == CreationFrame.RemovedResult.ONE) { if (this.target.isItemUnfinished() || this.source.isItemUnfinished()) requestCreationList();  }  if (sourceResult == CreationFrame.RemovedResult.NONE && targetResult == CreationFrame.RemovedResult.NONE) requestCreationListIfInList(item.getId());  this.removedUsedItems.remove(Long.valueOf(item.getId())); } public void updateInventoryItem(InventoryMetaItem item) { if (!this.source.isStructure() && !this.target.isStructure()) if (!this.source.isItemUnfinished() && this.target.isItemUnfinished()) { if (this.source.getFirstItemId() == item.getId()) { requestCreationList(); } else { requestCreationListIfInList(item.getId()); }  } else if (!this.target.isItemUnfinished() && this.source.isItemUnfinished()) { if (this.target.getFirstItemId() == item.getId()) { requestCreationList(); } else { requestCreationListIfInList(item.getId()); }  }   } private void requestCreationListIfInList(long id) { for (int i = 0; i < this.removedUsedItems.size(); i++) { if (((Long)this.removedUsedItems.get(i)).equals(Long.valueOf(id))) { requestCreationList(); break; }  }  }
/*      */   public void addFakeInventoryItem(long parentId) {}
/*      */   public void removeFakeInventoryItem(long parentId) {}
/*      */   protected void leftPressed(int xMouse, int yMouse, int clickCount) { this.source.leftPressed(xMouse, yMouse); this.target.leftPressed(xMouse, yMouse); if (this.createButton.checkIfHovered(xMouse, yMouse) || this.continueButton.checkIfHovered(xMouse, yMouse)) { this.createButton.setIsToggled(true); this.continueButton.setIsToggled(true); } else if (this.cancelButton.checkIfHovered(xMouse, yMouse)) { this.cancelButton.setIsToggled(true); } else if (this.addButton.checkIfHovered(xMouse, yMouse)) { this.addButton.setIsToggled(true); } else if (this.decreaseButton.checkIfHovered(xMouse, yMouse)) { this.decreaseButton.setIsToggled(true); } else if (this.addMaxButton.checkIfHovered(xMouse, yMouse)) { this.addMaxButton.setIsToggled(true); } else if (this.decreaseMaxButton.checkIfHovered(xMouse, yMouse)) { this.decreaseMaxButton.setIsToggled(true); } else if (this.toggleCreationListButton.checkIfHovered(xMouse, yMouse)) { this.toggleCreationListButton.setIsToggled(true); } else if (this.addHandButton.checkIfHovered(xMouse, yMouse)) { this.addHandButton.setIsToggled(true); } else if (this.removeCraftingList.checkIfHovered(xMouse, yMouse) || this.addCraftingList.checkIfHovered(xMouse, yMouse)) { this.removeCraftingList.setIsToggled(true); this.addCraftingList.setIsToggled(true); }  }
/*      */   protected void leftReleased(int xMouse, int yMouse) { if (this.createButton.checkIfHovered(xMouse, yMouse) || this.continueButton.checkIfHovered(xMouse, yMouse)) { if (this.createButton.getIsToggled() || this.continueButton.getIsToggled()) sendCreateAction();  } else if (this.cancelButton.checkIfHovered(xMouse, yMouse)) { if (this.cancelButton.getIsToggled()) hud.getWorld().sendLocalAction(PlayerAction.STOP);  } else if (this.addButton.checkIfHovered(xMouse, yMouse)) { if (this.addButton.getIsToggled()) { this.selectedActions++; if (this.selectedActions > this.maxnumberOfActions) this.selectedActions = this.maxnumberOfActions;  this.numberOfActionsTodo.removeAllLines(); this.numberOfActionsTodo.gameTick(); this.numberOfActionsTodo.addLine(this.selectedActions + " / " + this.maxnumberOfActions); }  } else if (this.decreaseButton.checkIfHovered(xMouse, yMouse)) { if (this.decreaseButton.getIsToggled()) { this.selectedActions--; if (this.selectedActions < 1) this.selectedActions = 1;  this.numberOfActionsTodo.removeAllLines(); this.numberOfActionsTodo.gameTick(); this.numberOfActionsTodo.addLine(this.selectedActions + " / " + this.maxnumberOfActions); }  } else if (this.addMaxButton.checkIfHovered(xMouse, yMouse)) { if (this.addMaxButton.getIsToggled()) { this.selectedActions = this.maxnumberOfActions; this.numberOfActionsTodo.removeAllLines(); this.numberOfActionsTodo.gameTick(); this.numberOfActionsTodo.addLine(this.selectedActions + " / " + this.maxnumberOfActions); }  } else if (this.decreaseMaxButton.checkIfHovered(xMouse, yMouse)) { if (this.decreaseMaxButton.getIsToggled()) { this.selectedActions = 1; this.numberOfActionsTodo.removeAllLines(); this.numberOfActionsTodo.gameTick(); this.numberOfActionsTodo.addLine(this.selectedActions + " / " + this.maxnumberOfActions); }  } else if (this.toggleCreationListButton.checkIfHovered(xMouse, yMouse)) { if (this.toggleCreationListButton.getIsToggled()) hud.toggleCreationListWindowVisible();  } else if (this.addHandButton.checkIfHovered(xMouse, yMouse)) { if (this.addHandButton.getIsToggled()) { InventoryMetaItem handItem = hud.getPaperDollInventory().getHandItem(); hud.getCreationWindow().addCreationGroundItem(handItem.getBaseName(), handItem.getId(), handItem.getQuality(), handItem.getDamage(), handItem.getWeight(), handItem.getType(), CreationFrame.ItemType.ITEM); }  } else if (this.removeCraftingList.checkIfHovered(xMouse, yMouse) || this.addCraftingList.checkIfHovered(xMouse, yMouse)) { if (this.removeCraftingList.getIsToggled() || this.addCraftingList.getIsToggled()) toggleWindowSize();  }  this.source.leftReleased(this, xMouse, yMouse); this.target.leftReleased(this, xMouse, yMouse); this.createButton.setIsToggled(false); this.continueButton.setIsToggled(false); this.cancelButton.setIsToggled(false); this.addButton.setIsToggled(false); this.decreaseButton.setIsToggled(false); this.addMaxButton.setIsToggled(false); this.decreaseMaxButton.setIsToggled(false); this.toggleCreationListButton.setIsToggled(false); this.addHandButton.setIsToggled(false); this.removeCraftingList.setIsToggled(false); this.addCraftingList.setIsToggled(false); }
/*      */   protected void rightPressed(int xMouse, int yMouse, int clickCount) { if (this.source.checkIfitemHovered(xMouse, yMouse)) { this.source.rightClicked(hud, this, xMouse, yMouse); } else if (this.target.checkIfitemHovered(xMouse, yMouse)) { this.target.rightClicked(hud, this, xMouse, yMouse); }  this.createButton.setIsToggled(false); this.continueButton.setIsToggled(false); this.cancelButton.setIsToggled(false); this.addButton.setIsToggled(false); this.decreaseButton.setIsToggled(false); this.addMaxButton.setIsToggled(false); this.decreaseMaxButton.setIsToggled(false); this.toggleCreationListButton.setIsToggled(false); this.source.setIsTogglesOnButtons(false); this.target.setIsTogglesOnButtons(false); }
/* 1378 */   private void sendUnfinishedCreateAction(PlayerAction playerAction) { long sourceId = (this.source != null) ? this.source.getFirstItemId() : -1L;
/* 1379 */     long targetId = (this.target != null) ? this.target.getFirstItemId() : -1L;
/*      */     
/* 1381 */     if (sourceId != -1L && targetId != -1L)
/*      */     {
/*      */       
/* 1384 */       if (this.source.isItemUnfinished()) {
/*      */ 
/*      */         
/* 1387 */         if (this.target.itemSize() > 1) {
/*      */           
/* 1389 */           long id = -1L;
/* 1390 */           if (this.selectedActions == 1) {
/*      */             
/* 1392 */             id = getIdWhenCreatingSingle(this.target);
/* 1393 */             if (id != -1L)
/*      */             {
/* 1395 */               hud.getWorld().getServerConnection().sendSingleAction(id, sourceId, playerAction);
/* 1396 */               this.actionInUse++;
/*      */             }
/*      */           
/*      */           } else {
/*      */             
/* 1401 */             for (int i = 0; i < this.selectedActions; i++) {
/*      */               
/* 1403 */               id = this.target.getIdAt(i);
/*      */               
/* 1405 */               if (id != -1L)
/*      */               {
/* 1407 */                 hud.getWorld().getServerConnection().sendSingleAction(id, sourceId, playerAction);
/* 1408 */                 this.actionInUse++;
/*      */               }
/*      */             
/*      */             } 
/*      */           } 
/*      */         } else {
/*      */           
/* 1415 */           for (int i = 0; i < this.selectedActions; i++)
/*      */           {
/* 1417 */             hud.getWorld().getServerConnection().sendSingleAction(targetId, sourceId, playerAction);
/* 1418 */             this.actionInUse++;
/*      */           }
/*      */         
/*      */         } 
/* 1422 */       } else if (this.target.isItemUnfinished()) {
/*      */ 
/*      */         
/* 1425 */         if (this.source.itemSize() > 1) {
/*      */           
/* 1427 */           long id = -1L;
/* 1428 */           if (this.selectedActions == 1) {
/*      */             
/* 1430 */             id = getIdWhenCreatingSingle(this.source);
/* 1431 */             if (id != -1L)
/*      */             {
/* 1433 */               hud.getWorld().getServerConnection().sendSingleAction(id, targetId, playerAction);
/* 1434 */               this.actionInUse++;
/*      */             }
/*      */           
/*      */           } else {
/*      */             
/* 1439 */             for (int i = 0; i < this.selectedActions; i++) {
/*      */               
/* 1441 */               id = this.source.getIdAt(i);
/* 1442 */               if (id != -1L)
/*      */               {
/* 1444 */                 hud.getWorld().getServerConnection().sendSingleAction(id, targetId, playerAction);
/* 1445 */                 this.actionInUse++;
/*      */               }
/*      */             
/*      */             } 
/*      */           } 
/*      */         } else {
/*      */           
/* 1452 */           for (int i = 0; i < this.selectedActions; i++) {
/*      */             
/* 1454 */             hud.getWorld().getServerConnection().sendSingleAction(sourceId, targetId, playerAction);
/* 1455 */             this.actionInUse++;
/*      */           } 
/*      */         } 
/*      */       } 
/*      */     } }
/*      */ 
/*      */ 
/*      */   
/*      */   private void sendNormalCreationAction() {
/* 1464 */     if (!this.createItemList.getSelections().isEmpty()) {
/*      */       
/* 1466 */       short actionId = ((CreationItemTreeLisItem)this.createItemList.getSelections().get(0)).getActionId();
/* 1467 */       setLastSelectedAction(actionId);
/*      */       
/* 1469 */       if (actionId != -1) {
/*      */         
/* 1471 */         long sourceId = (this.source != null) ? this.source.getFirstItemId() : -1L;
/* 1472 */         long targetId = (this.target != null) ? this.target.getFirstItemId() : -1L;
/*      */         
/* 1474 */         if (sourceId != -1L && targetId != -1L)
/*      */         {
/*      */           
/* 1477 */           if (this.source.IsUseOnGroundOnly()) {
/*      */             
/* 1479 */             for (int i = 0; i < this.selectedActions; i++)
/*      */             {
/* 1481 */               hud.getWorld().getServerConnection().sendSingleAction(targetId, sourceId, new PlayerAction(actionId, 65535, "", false));
/*      */               
/* 1483 */               this.actionInUse++;
/*      */             
/*      */             }
/*      */           
/*      */           }
/* 1488 */           else if (this.source.itemSize() > 1 && this.target.itemSize() > 1) {
/*      */             
/* 1490 */             long sourceItemId = -1L;
/* 1491 */             long targetItemId = -1L;
/* 1492 */             if (this.selectedActions == 1) {
/*      */               
/* 1494 */               sourceItemId = getIdWhenCreatingSingle(this.source);
/* 1495 */               targetItemId = getIdWhenCreatingSingle(this.target);
/* 1496 */               if (sourceItemId != -1L && targetItemId != -1L)
/*      */               {
/* 1498 */                 hud.getWorld().getServerConnection().sendSingleAction(sourceItemId, targetItemId, new PlayerAction(actionId, 65535, "", false));
/*      */                 
/* 1500 */                 this.actionInUse++;
/*      */               }
/*      */             
/*      */             } else {
/*      */               
/* 1505 */               for (int i = 0; i < this.selectedActions; i++) {
/*      */                 
/* 1507 */                 sourceItemId = this.source.getIdAt(i);
/* 1508 */                 targetItemId = this.target.getIdAt(i);
/*      */                 
/* 1510 */                 if (sourceItemId != -1L && targetItemId != -1L)
/*      */                 {
/* 1512 */                   hud.getWorld().getServerConnection().sendSingleAction(sourceItemId, targetItemId, new PlayerAction(actionId, 65535, "", false));
/*      */                   
/* 1514 */                   this.actionInUse++;
/*      */                 }
/*      */               
/*      */               } 
/*      */             } 
/* 1519 */           } else if (this.source.itemSize() > 1) {
/*      */             
/* 1521 */             long sourceItemId = -1L;
/* 1522 */             if (this.selectedActions == 1) {
/*      */               
/* 1524 */               sourceItemId = getIdWhenCreatingSingle(this.source);
/* 1525 */               if (sourceItemId != -1L)
/*      */               {
/* 1527 */                 hud.getWorld().getServerConnection().sendSingleAction(sourceItemId, targetId, new PlayerAction(actionId, 65535, "", false));
/*      */                 
/* 1529 */                 this.actionInUse++;
/*      */               }
/*      */             
/*      */             } else {
/*      */               
/* 1534 */               for (int i = 0; i < this.selectedActions; i++) {
/*      */                 
/* 1536 */                 sourceItemId = this.source.getIdAt(i);
/* 1537 */                 if (sourceItemId != -1L)
/*      */                 {
/* 1539 */                   hud.getWorld().getServerConnection().sendSingleAction(sourceItemId, targetId, new PlayerAction(actionId, 65535, "", false));
/*      */                   
/* 1541 */                   this.actionInUse++;
/*      */                 }
/*      */               
/*      */               } 
/*      */             } 
/* 1546 */           } else if (this.target.itemSize() > 1) {
/*      */             
/* 1548 */             long targetItemId = -1L;
/* 1549 */             if (this.selectedActions == 1) {
/*      */               
/* 1551 */               targetItemId = getIdWhenCreatingSingle(this.target);
/* 1552 */               if (targetItemId != -1L)
/*      */               {
/* 1554 */                 hud.getWorld().getServerConnection().sendSingleAction(sourceId, targetItemId, new PlayerAction(actionId, 65535, "", false));
/*      */                 
/* 1556 */                 this.actionInUse++;
/*      */               }
/*      */             
/*      */             } else {
/*      */               
/* 1561 */               for (int i = 0; i < this.selectedActions; i++) {
/*      */                 
/* 1563 */                 targetItemId = this.target.getIdAt(i);
/* 1564 */                 if (targetItemId != -1L)
/*      */                 {
/* 1566 */                   hud.getWorld().getServerConnection().sendSingleAction(sourceId, targetItemId, new PlayerAction(actionId, 65535, "", false));
/*      */                   
/* 1568 */                   this.actionInUse++;
/*      */                 }
/*      */               
/*      */               } 
/*      */             } 
/*      */           } else {
/*      */             
/* 1575 */             for (int i = 0; i < this.selectedActions; i++) {
/*      */               
/* 1577 */               hud.getWorld().getServerConnection().sendSingleAction(sourceId, targetId, new PlayerAction(actionId, 65535, "", false));
/*      */               
/* 1579 */               this.actionInUse++;
/*      */             } 
/*      */           } 
/*      */         }
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private long getIdWhenCreatingSingle(CreationFrame frame) {
/* 1590 */     long id = frame.getIdAt(this.actionInUse);
/* 1591 */     if (id != -1L)
/*      */     {
/* 1593 */       return id;
/*      */     }
/*      */     
/* 1596 */     id = frame.getIdAt(0);
/* 1597 */     if (id != -1L)
/*      */     {
/* 1599 */       return id;
/*      */     }
/*      */     
/* 1602 */     return -1L;
/*      */   }
/*      */ 
/*      */   
/*      */   protected void requestCreationList() {
/* 1607 */     long sourceId = this.source.getFirstItemId();
/* 1608 */     long targetId = this.target.getFirstItemId();
/*      */     
/* 1610 */     if (sourceId != -1L && targetId != -1L) {
/*      */       
/* 1612 */       if (this.source.isItemUnfinished()) {
/*      */         
/* 1614 */         if (this.source.isStructure())
/*      */         {
/* 1616 */           hud.getWorld().getServerConnection().sendRequestCreateItemList(sourceId, targetId);
/*      */         }
/*      */         else
/*      */         {
/* 1620 */           hud.getWorld().getServerConnection().sendRequestCreateItemList(sourceId, -10L);
/*      */         }
/*      */       
/* 1623 */       } else if (this.target.isItemUnfinished()) {
/*      */         
/* 1625 */         if (this.target.isStructure())
/*      */         {
/* 1627 */           hud.getWorld().getServerConnection().sendRequestCreateItemList(targetId, sourceId);
/*      */         }
/*      */         else
/*      */         {
/* 1631 */           hud.getWorld().getServerConnection().sendRequestCreateItemList(targetId, -10L);
/*      */         }
/*      */       
/*      */       } else {
/*      */         
/* 1636 */         this.createItemList.clear();
/* 1637 */         hud.getWorld().getServerConnection().sendRequestCreateItemList(sourceId, targetId);
/* 1638 */         setIsUnfinishedView(false);
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*      */         return;
/*      */       } 
/* 1645 */     } else if (sourceId != -1L) {
/*      */       
/* 1647 */       if (this.source.isItemUnfinished()) {
/*      */         
/* 1649 */         hud.getWorld().getServerConnection().sendRequestCreateItemList(sourceId, -10L);
/*      */         
/*      */         return;
/*      */       } 
/* 1653 */     } else if (targetId != -1L) {
/*      */       
/* 1655 */       if (this.target.isItemUnfinished()) {
/*      */         
/* 1657 */         hud.getWorld().getServerConnection().sendRequestCreateItemList(targetId, -10L);
/*      */         
/*      */         return;
/*      */       } 
/*      */     } 
/*      */     
/* 1663 */     boolean isAnyoneUnfinished = this.source.isItemUnfinished() ? true : this.target.isItemUnfinished();
/* 1664 */     if (!isAnyoneUnfinished) {
/*      */       
/* 1666 */       this.unfinishedItemList.clear();
/* 1667 */       this.createItemList.clear();
/* 1668 */       setIsUnfinishedView(false);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void setProgress(float progress, String actionMessage, boolean changeColor) {
/* 1674 */     this.progressBar.setProgress(progress, actionMessage, changeColor);
/*      */   }
/*      */ 
/*      */   
/*      */   private void toggleWindowSize() {
/* 1679 */     this.isShowingCraftingList = !this.isShowingCraftingList;
/*      */     
/* 1681 */     if (this.isShowingCraftingList) {
/*      */       
/* 1683 */       setSize(646, 425);
/* 1684 */       changeTreeListView(this.isShowingCraftingList, this.isUnfinishedView);
/*      */     }
/*      */     else {
/*      */       
/* 1688 */       setSize(326, 425);
/* 1689 */       changeTreeListView(this.isShowingCraftingList, false);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void decreaseActionInUse() {
/* 1695 */     if (this.actionInUse > 0)
/*      */     {
/* 1697 */       this.actionInUse--;
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public int getActionInUse() {
/* 1703 */     return this.actionInUse;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setActionResult(boolean isFail) {
/* 1708 */     this.isFail = isFail;
/* 1709 */     this.failAlpha = 1.0F;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void newMaxNumberOfActions(int oldMaxNumberOfActions, int newMaxNumberOfActions) {
/* 1715 */     if (newMaxNumberOfActions < this.selectedActions)
/*      */     {
/* 1717 */       this.selectedActions = newMaxNumberOfActions;
/*      */     }
/*      */     
/* 1720 */     this.numberOfActionsTodo.removeAllLines();
/* 1721 */     this.numberOfActionsTodo.gameTick();
/* 1722 */     this.numberOfActionsTodo.addLine(this.selectedActions + " / " + newMaxNumberOfActions);
/*      */   }
/*      */ 
/*      */   
/*      */   public void setLastSelectedAction(short actionId) {
/* 1727 */     this.lastSelectedAction = actionId;
/*      */   }
/*      */ 
/*      */   
/*      */   public void createSearchPopup(int xMouse, int yMouse, final String parentName) {
/* 1732 */     WurmPopup popup = new WurmPopup("item", parentName, xMouse, yMouse);
/*      */     
/* 1734 */     popup.addSeparator();
/* 1735 */     if (!Options.hideMenuExamine.value()) {
/*      */       
/* 1737 */       popup.getClass(); popup.addButton(new WurmPopup.WPopupLiveButton(popup, "Search in crafting recipes", null)
/*      */           {
/*      */             
/*      */             protected void handleLeftClick()
/*      */             {
/* 1742 */               if (hud.getCreationListWindow().getOpenFirstTime()) {
/*      */                 
/* 1744 */                 hud.getCreationListWindow().setSearchItemAfterLoading(parentName);
/*      */               }
/*      */               else {
/*      */                 
/* 1748 */                 hud.getCreationListWindow().rebuildListFilteredByItem(parentName);
/*      */               } 
/*      */               
/* 1751 */               hud.openCreationListWindowVisible();
/*      */             }
/*      */           });
/*      */     } 
/*      */     
/* 1756 */     hud.showPopupComponent(popup);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void sortCreationItemList() {
/* 1762 */     int leavesCount = this.createItemList.getLeavesCount();
/*      */ 
/*      */     
/* 1765 */     if (leavesCount == 1 && !((WTreeListNode)(this.createItemList.getNode((T)null)).children.get(0)).children.isEmpty()) {
/*      */       
/* 1767 */       this.createItemList.clearSelections();
/*      */       
/* 1769 */       ((WTreeListNode)((WTreeListNode)(this.createItemList.getNode((T)null)).children.get(0)).children.get(0)).setSelected(true);
/*      */     } 
/*      */     
/* 1772 */     if (this.isUnfinishedView) {
/*      */       
/* 1774 */       this.unfinishedItemList.setSortOn(-2);
/* 1775 */       this.unfinishedItemList.setSortOn(-1);
/*      */     }
/*      */     else {
/*      */       
/* 1779 */       this.createItemList.setSortOn(-2);
/* 1780 */       this.createItemList.setSortOn(-1);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void requestStructureCreationList(long fenceId) {
/* 1786 */     long sourceId = this.source.getFirstItemId();
/* 1787 */     long targetId = this.target.getFirstItemId();
/*      */     
/* 1789 */     if (fenceId == sourceId || fenceId == targetId)
/*      */     {
/* 1791 */       requestCreationList();
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public void clearItemLists() {
/* 1797 */     this.createItemList.clear();
/* 1798 */     this.unfinishedItemList.clear();
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\CreationWindow.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */