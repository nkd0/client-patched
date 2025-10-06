/*      */ package com.wurmonline.client.renderer.gui;
/*      */ 
/*      */ import com.wurmonline.client.game.inventory.InventoryMetaItem;
/*      */ import com.wurmonline.client.game.inventory.InventoryMetaListener;
/*      */ import com.wurmonline.client.game.inventory.InventoryMetaWindowView;
/*      */ import com.wurmonline.client.renderer.Matrix;
/*      */ import com.wurmonline.client.renderer.PickData;
/*      */ import com.wurmonline.client.renderer.backend.Primitive;
/*      */ import com.wurmonline.client.renderer.backend.Queue;
/*      */ import com.wurmonline.client.renderer.backend.VertexBuffer;
/*      */ import com.wurmonline.client.resources.textures.ResourceTextureLoader;
/*      */ import com.wurmonline.client.resources.textures.Texture;
/*      */ import com.wurmonline.client.settings.PlayerData;
/*      */ import com.wurmonline.client.settings.WindowPosition;
/*      */ import com.wurmonline.shared.util.ItemTypeUtilites;
/*      */ import java.nio.FloatBuffer;
/*      */ import java.text.DecimalFormat;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public final class ToolBeltComponent
/*      */   extends StaticComponent
/*      */   implements InventoryMetaListener, WindowSerializer
/*      */ {
/*      */   private static final int FLAG_SMALL = 1;
/*      */   private static final int FLAG_HIDDEN = 2;
/*      */   private static final int FLAG_DISABLED = 4;
/*      */   private static final int FLAG_VERTICAL = 8;
/*      */   private ToolBeltProperties beltProperties;
/*      */   
/*      */   private enum ToolBeltProperties
/*      */   {
/*   52 */     SMALL(104, 40, "img.texture.gui.toolbelt.small.new", 16, 42, 70, 3, 10, 3.0F, 36, 18),
/*   53 */     LARGE(185, 80, "img.texture.gui.toolbelt.large.new", 32, 84, 128, 0, 20, 7.0F, 71, 36);
/*      */ 
/*      */     
/*      */     private final int textureWidth;
/*      */ 
/*      */     
/*      */     private final int textureHeight;
/*      */ 
/*      */     
/*      */     private final int iconSize;
/*      */ 
/*      */     
/*      */     private final int xCoordMiddleSlot;
/*      */ 
/*      */     
/*      */     private final int xCoordEndSlot;
/*      */ 
/*      */     
/*      */     private final int slotMarginLeft;
/*      */ 
/*      */     
/*      */     private final int slotMarginTop;
/*      */ 
/*      */     
/*      */     private final int arrangementMarginLeft;
/*      */ 
/*      */     
/*      */     private final int arrangementMarginTop;
/*      */     
/*      */     private final String textureName;
/*      */     
/*      */     public final float iconOffsetVertical;
/*      */ 
/*      */     
/*      */     ToolBeltProperties(int textureWidth, int textureHeight, String textureName, int iconSize, int xCoordMiddleSlot, int xCoordEndSlot, int slotMarginLeft, int slotMarginTop, float iconOffsetVertical, int arrangementMarginLeft, int arrangementMarginTop) {
/*   88 */       this.textureWidth = textureWidth;
/*   89 */       this.textureHeight = textureHeight;
/*   90 */       this.textureName = textureName;
/*   91 */       this.iconSize = iconSize;
/*   92 */       this.xCoordMiddleSlot = xCoordMiddleSlot;
/*   93 */       this.xCoordEndSlot = xCoordEndSlot;
/*   94 */       this.slotMarginLeft = slotMarginLeft;
/*   95 */       this.slotMarginTop = slotMarginTop;
/*   96 */       this.iconOffsetVertical = iconOffsetVertical;
/*   97 */       this.arrangementMarginLeft = arrangementMarginLeft;
/*   98 */       this.arrangementMarginTop = arrangementMarginTop;
/*      */     }
/*      */     
/*  101 */     public int getTextureHeight() { return this.textureHeight; }
/*  102 */     public int getTextureWidth() { return this.textureWidth; } public String getTextureName() {
/*  103 */       return this.textureName;
/*      */     }
/*  105 */     public int getIconSize() { return this.iconSize; }
/*  106 */     public int getIconMarginLeft() { return this.slotMarginLeft; } public int getIconMarginTop() {
/*  107 */       return this.slotMarginTop;
/*      */     }
/*      */     
/*  110 */     public int getStartXLeft() { return 0; }
/*  111 */     public int getStartXRight() { return this.xCoordMiddleSlot; } public int getStartWidth() {
/*  112 */       return this.xCoordMiddleSlot;
/*      */     }
/*  114 */     public int getMiddleXLeft() { return this.xCoordMiddleSlot; }
/*  115 */     public int getMiddleXRight() { return this.xCoordEndSlot; } public int getMiddleWidth() {
/*  116 */       return this.xCoordEndSlot - this.xCoordMiddleSlot;
/*      */     }
/*  118 */     public int getEndXLeft() { return this.xCoordEndSlot; }
/*  119 */     public int getEndXRight() { return this.textureWidth; } public int getEndWidth() {
/*  120 */       return this.textureWidth - this.xCoordEndSlot;
/*      */     }
/*      */     
/*  123 */     public float getStartTCoordLeft() { return getStartXLeft() / getTextureWidth(); } public float getStartTCoordRight() {
/*  124 */       return getStartXRight() / getTextureWidth();
/*      */     }
/*  126 */     public float getMiddleTCoordLeft() { return getMiddleXLeft() / getTextureWidth(); } public float getMiddleTCoordRight() {
/*  127 */       return getMiddleXRight() / getTextureWidth();
/*      */     }
/*  129 */     public float getEndTCoordLeft() { return getEndXLeft() / getTextureWidth(); } public float getEndTCoordRight() {
/*  130 */       return getEndXRight() / getTextureWidth();
/*      */     }
/*  132 */     public int getArrangementMarginLeft() { return this.arrangementMarginLeft; } public int getArrangementMarginTop() {
/*  133 */       return this.arrangementMarginTop;
/*      */     }
/*      */   }
/*      */   
/*      */   public static class ToolBeltItem
/*      */     implements DraggableComponent {
/*      */     private final InventoryMetaItem item;
/*      */     private final Short itemType;
/*      */     
/*      */     public ToolBeltItem(InventoryMetaItem item) {
/*  143 */       this.item = item;
/*  144 */       this.itemType = Short.valueOf(item.getType());
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public void getHoverDescription(PickData pd) {
/*  150 */       pd.addText(this.item.getBaseName());
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public Texture getIcon() {
/*  156 */       return InventoryListComponent.getIcon(this.itemType);
/*      */     }
/*      */ 
/*      */     
/*      */     public InventoryMetaItem getItem() {
/*  161 */       return this.item;
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public int getIconSize() {
/*  167 */       return getIcon().getWidth();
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
/*  178 */   private static final DecimalFormat decimalFormat = new DecimalFormat("##0.00");
/*      */   
/*      */   private final ToolBeltItem[] items;
/*      */   
/*      */   private final ToolBelt toolBelt;
/*      */   
/*      */   private int generatedSlotCount;
/*      */   
/*      */   private boolean forceRebuild;
/*      */   
/*      */   private final VertexBuffer vboBelt;
/*      */   
/*      */   private final Matrix modelBelt;
/*      */   
/*      */   private final VertexBuffer vboIcon;
/*      */   
/*      */   private final Matrix modelIcon;
/*      */   private final DragController dragger;
/*  196 */   private int lastPressedEquipmentSlot = -1;
/*  197 */   private final TextureButton nextArrangements; private final TextureButton previousArrangements; private boolean vertical; public void loadTexture() { this.nextArrangements.loadTexture(); this.previousArrangements.loadTexture(); } void setQl(int ql) { int slots = (ql >= 99) ? 10 : (ql / 10); this.toolBelt.setSlotCount(slots); hud.mainMenu.setAvailable(this, isAvailable()); hud.hudSettings.setAvailable(this, isAvailable()); } private int draggedFromSlot = -1;
/*      */   public ToolBelt getToolBelt() { return this.toolBelt; }
/*      */   protected void renderComponent(Queue queue, float alpha) { int xArrangementPos, yArrangementPos; float tr = 1.0F, tg = 1.0F, tb = 1.0F, ta = 1.0F; if (this.generatedSlotCount != this.toolBelt.getSlotCount() || this.forceRebuild) { if (this.vertical) { generateBuffersVertical(); } else { generateBuffers(); }  this.generatedSlotCount = this.toolBelt.getSlotCount(); this.forceRebuild = false; }  Primitive pbelt = queue.reservePrimitive(); pbelt.copyStateFrom(Renderer.stateAlphaBlend); pbelt.type = Primitive.Type.QUADS; pbelt.num = this.toolBelt.getSlotCount() + 1; pbelt.texture[0] = (Texture)ResourceTextureLoader.getTexture(this.beltProperties.getTextureName()); pbelt.texture[1] = null; pbelt.texenv[0] = Primitive.TexEnv.MODULATE; pbelt.r = tr; pbelt.g = tg; pbelt.b = tb; pbelt.a = ta; pbelt.vertex = this.vboBelt; pbelt.index = null; pbelt.clipRect = HeadsUpDisplay.scissor.getCurrent(); this.modelBelt.setTranslation(this.x, this.y, 0.0F); queue.queue(pbelt, this.modelBelt); int i; for (i = 0; i < this.toolBelt.getSlotCount(); i++) { if (this.items[i] != null) { if (this.items[i].getItem() == hud.getSourceItem()) { tr = 0.0F; tg = 1.0F; tb = 0.5F; ta = 1.0F; } else if (this.items[i].getItem().isUnfinished()) { tr = 0.5F; tg = 0.5F; tb = 0.5F; ta = 0.4F; } else if (this.items[i].getItem().getChildren() != null && !this.items[i].getItem().getChildren().isEmpty() && !this.items[i].getItem().getBaseName().endsWith("t hand")) { tr = 1.0F; tg = 1.0F; tb = 1.0F; ta = 0.5F; } else { tr = 1.0F; tg = 1.0F; tb = 1.0F; ta = 1.0F; }  Primitive p = queue.reservePrimitive(); p.copyStateFrom(Renderer.stateAlphaBlend); p.texture[0] = this.items[i].getIcon(); p.texture[1] = null; p.texenv[0] = Primitive.TexEnv.MODULATE; p.type = Primitive.Type.QUADS; p.num = 1; p.vertex = this.vboIcon; p.index = null; p.r = tr; p.b = tb; p.g = tg; p.a = ta; p.clipRect = HeadsUpDisplay.scissor.getCurrent(); this.modelIcon.setTranslation((this.x + (this.vertical ? 0 : (i * this.beltProperties.getMiddleWidth()))), (this.y + (this.vertical ? (i * this.beltProperties.getMiddleWidth()) : 0)), 0.0F); queue.queue(p, this.modelIcon); }  }  renderArrengementButtons(queue); for (i = 0; i < this.toolBelt.getSlotCount(); i++) { if (this.items[i] != null && this.items[i].getItem().getChildren() != null && !ItemTypeUtilites.toolbeltIgnoreContents((this.items[i]).item.getTypeBits())) { int itemcount = this.items[i].getItem().getChildren().size(); if (itemcount > 0 && !this.items[i].getItem().getBaseName().endsWith("t hand")) { if (this.items[i].getItem().getChildren().get(0) == hud.getSourceItem()) { tr = 0.0F; tg = 1.0F; tb = 0.5F; } else { tr = 0.9F; tg = 0.9F; tb = 0.9F; }  String count = Integer.toString(itemcount); if (this.vertical) { int xTextPos = this.x + (int)this.beltProperties.iconOffsetVertical + this.beltProperties.getIconMarginTop() + (this.beltProperties.getIconSize() - this.text.getWidth(count)) / 2; int yTextPos = this.y + this.beltProperties.getStartWidth() + i * this.beltProperties.getMiddleWidth() + (this.beltProperties.getIconSize() + this.text.getHeight()) / 2; this.text.moveTo(xTextPos, yTextPos); this.text.paint(queue, count); } else { int xTextPos = this.x + this.beltProperties.getStartWidth() + i * this.beltProperties.getMiddleWidth() + this.beltProperties.getIconMarginLeft() + (this.beltProperties.getIconSize() - this.text.getWidth(count)) / 2; int yTextPos = this.y + this.beltProperties.getIconMarginTop() + (this.beltProperties.getIconSize() + this.text.getHeight()) / 2; this.text.moveTo(xTextPos, yTextPos); this.text.paint(queue, count, tr, tg, tb, 1.0F); }  }  }  }  String arrangementNumber = Integer.toString(PlayerData.lastToolBelt); if (this.vertical) { xArrangementPos = this.x + this.beltProperties.getTextureHeight() - this.beltProperties.getArrangementMarginTop() - this.text.getWidth(arrangementNumber) / 2; yArrangementPos = this.y + -2 + this.beltProperties.getArrangementMarginLeft() + this.text.getHeight() / 2; }
/*      */     else { xArrangementPos = this.x + this.beltProperties.getArrangementMarginLeft() - 2 - this.text.getWidth(arrangementNumber) / 2; yArrangementPos = this.y + this.beltProperties.getArrangementMarginTop() + this.text.getHeight() / 2; }
/*      */      this.text.moveTo(xArrangementPos, yArrangementPos); this.text.paint(queue, arrangementNumber); }
/*      */   private int getSlotNumberAt(int xMouse, int yMouse, boolean relaxed) { int slot = -1; if (this.vertical) { int xx = xMouse - this.x; int yy = yMouse - this.y - this.beltProperties.getStartWidth(); if (xx > 0 && xx <= this.beltProperties.getTextureHeight() && yy > 0) { int slotNumber = yy / this.beltProperties.getMiddleWidth(); int inSlotPos = yy % this.beltProperties.getMiddleWidth() - this.beltProperties.getIconMarginLeft(); yy -= this.beltProperties.getIconMarginTop(); if (relaxed && slotNumber < this.toolBelt.getSlotCount()) { slot = slotNumber; }
/*      */         else if (inSlotPos > 0 && inSlotPos < this.beltProperties.getIconSize() && slotNumber < this.toolBelt.getSlotCount() && xx > this.beltProperties.iconOffsetVertical + this.beltProperties.getIconMarginTop() && xx < this.beltProperties.iconOffsetVertical + this.beltProperties.getIconMarginTop() + this.beltProperties.getIconSize()) { slot = slotNumber; }
/*      */          }
/*      */        }
/*      */     else { int xx = xMouse - this.x - this.beltProperties.getStartWidth(); int yy = yMouse - this.y; if (xx > 0 && yy > 0 && yy <= this.beltProperties.getTextureHeight()) { int slotNumber = xx / this.beltProperties.getMiddleWidth(); int inSlotPos = xx % this.beltProperties.getMiddleWidth() - this.beltProperties.getIconMarginLeft(); yy -= this.beltProperties.getIconMarginTop(); if (relaxed && slotNumber < this.toolBelt.getSlotCount()) { slot = slotNumber; }
/*      */         else if (inSlotPos > 0 && inSlotPos < this.beltProperties.getIconSize() && slotNumber < this.toolBelt.getSlotCount() && yy > 0 && yy < this.beltProperties.getIconSize()) { slot = slotNumber; }
/*      */          }
/*      */        }
/*      */      return slot; }
/*  211 */   protected InventoryMetaItem getSlotItemAt(int xMouse, int yMouse) { ToolBeltItem toolBeltItem = getSlotToolbeltItemAt(xMouse, yMouse); return (toolBeltItem == null) ? null : toolBeltItem.getItem(); } ToolBeltComponent(final InventoryMetaWindowView playerInventory) { super("Tool belt");
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  941 */     this.vertical = false; this.items = new ToolBeltItem[10]; this.dragger = new DragController(this); playerInventory.addItemListener(this); this.toolBelt = new ToolBelt(playerInventory, this.items) { public void onSlotCountChanged(int newSlotCount) { ToolBeltComponent.this.resize(); } protected void activateItemInSlot(int slot) { WurmComponent.hud.setActiveTool(slot); } protected void onArrangementSaved(int arrangementNumber) { WurmComponent.hud.textMessage(":Event", 1.0F, 1.0F, 1.0F, "Toolbelt arrangement " + arrangementNumber + " saved."); } protected ToolBeltComponent.ToolBeltItem toolBeltItemForId(long toolId) { InventoryMetaItem toolItem = playerInventory.getItem(toolId); return (toolItem == null) ? null : new ToolBeltComponent.ToolBeltItem(toolItem); } }
/*      */       ; int beltLen = 88; this.vboBelt = VertexBuffer.create(VertexBuffer.Usage.GUI, 88, true, false, false, false, false, 2, 0, false, true); this.modelBelt = Matrix.createIdentity(); this.vboIcon = VertexBuffer.create(VertexBuffer.Usage.GUI, 4, true, false, false, false, false, 2, 0, false, true); this.modelIcon = Matrix.createIdentity(); this.generatedSlotCount = 0; this.beltProperties = ToolBeltProperties.LARGE; resize(); this.nextArrangements = new TextureButton("img.texture.gui.toolbelt.arrowUp", 16, 16, 0, 0, "Next toolbelt", 0, 0); this.previousArrangements = new TextureButton("img.texture.gui.toolbelt.arrowDown", 16, 16, 0, 0, "Previous toolbelt", 0, 0); } private ToolBeltItem getSlotToolbeltItemAt(int xMouse, int yMouse) { int slot = getSlotNumberAt(xMouse, yMouse, false); if (slot != -1) return this.items[slot];  return null; } protected void itemDropped(int xMouse, int yMouse, DraggableComponent draggedItem) { boolean makeActive = false; int itemsIndex = getSlotNumberAt(xMouse, yMouse, true); if (itemsIndex == -1) return;  InventoryMetaItem di = null; if (draggedItem instanceof InventoryListComponent.InventoryTreeListItem) { di = ((InventoryListComponent.InventoryTreeListItem)draggedItem).item; } else if (draggedItem instanceof PaperDollItem) { di = ((PaperDollItem)draggedItem).getItem(); } else if (draggedItem instanceof PaperDollSlot) { di = ((PaperDollSlot)draggedItem).getItem(); } else if (draggedItem instanceof InventoryContainerWindow.InventoryContainerItem) { di = ((InventoryContainerWindow.InventoryContainerItem)draggedItem).getItem(); } else if (draggedItem instanceof ToolBeltItem) { di = ((ToolBeltItem)draggedItem).getItem(); if (this.draggedFromSlot != -1) if (this.draggedFromSlot == itemsIndex) makeActive = true;   }  if (di != null) { this.toolBelt.removeItem(di); for (int i = 0; i < PlayerData.toolSlots.length; i++) { if (PlayerData.toolSlots[i] == di.getId()) PlayerData.toolSlots[i] = -1L;  }  this.toolBelt.setItem(di, itemsIndex, makeActive); }  super.itemDropped(xMouse, yMouse, draggedItem); } protected void leftPressed(int xMouse, int yMouse, int clickCount) { int itemIndex = getSlotNumberAt(xMouse, yMouse, false); if (itemIndex == -1) { if (this.nextArrangements.checkIfHovered(xMouse, yMouse)) { this.nextArrangements.setIsToggled(true); } else if (this.previousArrangements.checkIfHovered(xMouse, yMouse)) { this.previousArrangements.setIsToggled(true); } else { this.dragger.leftPressed(xMouse, yMouse, clickCount); }  } else if (this.items[itemIndex] != null) { InventoryMetaItem item = this.items[itemIndex].getItem(); if (item != null) this.lastPressedEquipmentSlot = itemIndex;  }  }
/*      */   protected void mouseDragged(int xMouse, int yMouse) { this.dragger.mouseDragged(xMouse, yMouse); int slotNumber = getSlotNumberAt(xMouse, yMouse, true); if (slotNumber == this.lastPressedEquipmentSlot) { this.draggedFromSlot = slotNumber; ToolBeltItem item = getSlotToolbeltItemAt(xMouse, yMouse); if (item != null) hud.startDrag(item);  }  }
/*      */   protected void leftReleased(int xMouse, int yMouse) { int itemIndex = getSlotNumberAt(xMouse, yMouse, false); if (itemIndex == -1) { if (this.nextArrangements.checkIfHovered(xMouse, yMouse)) { this.toolBelt.nextArrangement(); } else if (this.previousArrangements.checkIfHovered(xMouse, yMouse)) { this.toolBelt.prevArrangement(); } else { this.dragger.leftReleased(xMouse, yMouse); }  } else if (this.items[itemIndex] != null) { InventoryMetaItem item = this.items[itemIndex].getItem(); if (item != null) if (this.lastPressedEquipmentSlot == itemIndex) if (hud.isShiftDown()) { this.items[itemIndex] = null; } else { hud.setActiveTool(itemIndex); }    }  this.nextArrangements.setIsToggled(false); this.previousArrangements.setIsToggled(false); }
/*  945 */   void toggleVertical() { this.vertical = !this.vertical;
/*  946 */     resize(); } protected void rightPressed(int xMouse, int yMouse, int clickCount) { InventoryMetaItem item = getSlotItemAt(xMouse, yMouse); if (item != null) { hud.popupRequested(xMouse, yMouse, item.getDisplayName(), item.getId()); } else { WurmPopup popup = new WurmPopup("toolbeltMenu", "Options", xMouse, yMouse); popup.addSeparator(); this.dragger.addContextMenuEntry(popup); popup.getClass(); popup.addButton(new WurmPopup.WPopupLiveButton(popup, "Toggle size") { protected void handleLeftClick() { ToolBeltComponent.this.toggleSize(); } }
/*      */         ); String toggle = "Set vertical"; if (this.vertical) toggle = "Set horizontal";  popup.getClass(); popup.addButton(new WurmPopup.WPopupLiveButton(popup, toggle) { protected void handleLeftClick() { ToolBeltComponent.this.toggleVertical(); } }
/*      */         ); popup.getClass(); popup.addButton(new WurmPopup.WPopupLiveButton(popup, "Hide toolbelt") { protected void handleLeftClick() { hud.toggleToolbeltVisible(); } }
/*      */         ); popup.getClass(); popup.addButton(new WurmPopup.WPopupLiveButton(popup, "Load toolbelt", buildLoadMenu()) { protected void handleLeftClick() {} }
/*      */         ); popup.getClass(); popup.addButton(new WurmPopup.WPopupLiveButton(popup, "Save to...", buildSaveMenu()) { protected void handleLeftClick() {} }
/*      */         ); popup.getClass(); popup.addButton(new WurmPopup.WPopupLiveButton(popup, "Save toolbelt") { protected void handleLeftClick() { ToolBeltComponent.this.getToolBelt().saveArrangement(PlayerData.lastToolBelt); } }
/*  952 */         ); popup.getClass(); popup.addButton(new WurmPopup.WPopupLiveButton(popup, "Next toolbelt") { protected void handleLeftClick() { ToolBeltComponent.this.getToolBelt().nextArrangement(); } }); popup.getClass(); popup.addButton(new WurmPopup.WPopupLiveButton(popup, "Previous toolbelt") { protected void handleLeftClick() { ToolBeltComponent.this.getToolBelt().prevArrangement(); } }); hud.showPopupComponent(popup); }  } private WurmPopup buildLoadMenu() { WurmPopup loadMenu = new WurmPopup("ToolbeltLoadMenu"); loadMenu.addSeparator(); for (int i = 0; i < 10; i++) { final int arrangement = i; loadMenu.getClass(); loadMenu.addButton(new WurmPopup.WPopupLiveButton(loadMenu, "Load toolbelt " + arrangement) { protected void handleLeftClick() { ToolBeltComponent.this.getToolBelt().loadArrangement(arrangement); } }); }  return loadMenu; } private WurmPopup buildSaveMenu() { WurmPopup saveMenu = new WurmPopup("ToolbeltSaveMenu"); saveMenu.addSeparator(); for (int i = 0; i < 10; i++) { final int arrangement = i; saveMenu.getClass(); saveMenu.addButton(new WurmPopup.WPopupLiveButton(saveMenu, "Save to toolbelt " + arrangement) { protected void handleLeftClick() { ToolBeltComponent.this.getToolBelt().saveArrangement(arrangement); } }); }  return saveMenu; } public void pick(PickData pickData, int xMouse, int yMouse) { InventoryMetaItem item = getSlotItemAt(xMouse, yMouse); if (item != null) { pickData.addText(item.getDisplayName()); pickData.addText("Quality: " + decimalFormat.format(item.getQuality())); pickData.addText("Damage: " + decimalFormat.format(item.getDamage())); pickData.addText("Weight: " + decimalFormat.format(item.getWeight())); } else if (this.nextArrangements.checkIfHovered(xMouse, yMouse)) { this.nextArrangements.pick(pickData, xMouse, yMouse); } else if (this.previousArrangements.checkIfHovered(xMouse, yMouse)) { this.previousArrangements.pick(pickData, xMouse, yMouse); } else { pickData.addText("A slot in your toolbelt. shift+click to clear. Click to activate. Right-click for menu."); }  } public long[] getCommandTargetsFrom(int xMouse, int yMouse) { InventoryMetaItem item = getSlotItemAt(xMouse, yMouse); if (item != null) return new long[] { item.getId() };  return null; } InventoryMetaItem getItemInSlot(int index) { return this.toolBelt.getItemInSlot(index); } public void addInventoryItem(InventoryMetaItem item) { this.toolBelt.addInventoryItem(item); } public void removeInventoryItem(InventoryMetaItem item) { this.toolBelt.removeItem(item); } public void updateInventoryItem(InventoryMetaItem item) {} public void addFakeInventoryItem(long parentId) {} public void removeFakeInventoryItem(long id) {} void toggleSize() { switch (this.beltProperties) { case SMALL: this.beltProperties = ToolBeltProperties.LARGE; break;case LARGE: this.beltProperties = ToolBeltProperties.SMALL; break; }  resize(); } protected void resize() { int newWidth = this.beltProperties.getStartWidth() + this.beltProperties.getMiddleWidth() * (this.toolBelt.getSlotCount() - 1) + this.beltProperties.getEndWidth();
/*      */     
/*  954 */     if (this.vertical) {
/*  955 */       setSize(this.beltProperties.getTextureHeight(), newWidth);
/*      */     } else {
/*  957 */       setSize(newWidth, this.beltProperties.getTextureHeight());
/*  958 */     }  this.forceRebuild = true; }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void generateBuffers() {
/*  966 */     int slots = (this.toolBelt.getSlotCount() > 1) ? this.toolBelt.getSlotCount() : 1;
/*  967 */     float h = this.beltProperties.getTextureHeight();
/*  968 */     ToolBeltProperties d = this.beltProperties;
/*      */     
/*  970 */     FloatBuffer vbelt = this.vboBelt.lock();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  977 */     float[] vArrStart = { 0.0F, 0.0F, 0.0F, d.getStartTCoordLeft(), 0.0F, 0.0F, h, 0.0F, d.getStartTCoordLeft(), 1.0F, d.getStartWidth(), h, 0.0F, d.getStartTCoordRight(), 1.0F, d.getStartWidth(), 0.0F, 0.0F, d.getStartTCoordRight(), 0.0F };
/*      */     
/*  979 */     vbelt.put(vArrStart);
/*      */ 
/*      */     
/*  982 */     for (int i = 0; i < slots - 1; i++) {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  995 */       float[] vArrMiddle = { (i * d.getMiddleWidth() + d.getStartWidth()), 0.0F, 0.0F, d.getMiddleTCoordLeft(), 0.0F, (i * d.getMiddleWidth() + d.getStartWidth()), h, 0.0F, d.getMiddleTCoordLeft(), 1.0F, ((i + 1) * d.getMiddleWidth() + d.getStartWidth()), h, 0.0F, d.getMiddleTCoordRight(), 1.0F, ((i + 1) * d.getMiddleWidth() + d.getStartWidth()), 0.0F, 0.0F, d.getMiddleTCoordRight(), 0.0F };
/*      */ 
/*      */       
/*  998 */       vbelt.put(vArrMiddle);
/*      */     } 
/*      */ 
/*      */     
/* 1002 */     float xoff = (d.getStartWidth() + (slots - 1) * d.getMiddleWidth());
/* 1003 */     float end_width = d.getEndWidth();
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1008 */     float[] vArrEnd = { xoff, 0.0F, 0.0F, d.getEndTCoordLeft(), 0.0F, xoff, h, 0.0F, d.getEndTCoordLeft(), 1.0F, xoff + end_width, h, 0.0F, d.getEndTCoordRight(), 1.0F, xoff + end_width, 0.0F, 0.0F, d.getEndTCoordRight(), 0.0F };
/*      */     
/* 1010 */     vbelt.put(vArrEnd);
/*      */     
/* 1012 */     this.vboBelt.unlock();
/*      */     
/* 1014 */     FloatBuffer vicon = this.vboIcon.lock();
/*      */     
/* 1016 */     vicon.put((this.beltProperties.getStartWidth() + this.beltProperties.getIconMarginLeft())); vicon.put(this.beltProperties.getIconMarginTop()); vicon.put(0.0F);
/* 1017 */     vicon.put(0.0F); vicon.put(0.0F);
/*      */     
/* 1019 */     vicon.put((this.beltProperties.getStartWidth() + this.beltProperties.getIconMarginLeft())); vicon.put((this.beltProperties.getIconMarginTop() + this.beltProperties.getIconSize())); vicon.put(0.0F);
/* 1020 */     vicon.put(0.0F); vicon.put(1.0F);
/*      */     
/* 1022 */     vicon.put((this.beltProperties.getStartWidth() + this.beltProperties.getIconMarginLeft() + this.beltProperties.getIconSize())); vicon.put((this.beltProperties.getIconMarginTop() + this.beltProperties.getIconSize())); vicon.put(0.0F);
/* 1023 */     vicon.put(1.0F); vicon.put(1.0F);
/*      */     
/* 1025 */     vicon.put((this.beltProperties.getStartWidth() + this.beltProperties.getIconMarginLeft() + this.beltProperties.getIconSize())); vicon.put(this.beltProperties.getIconMarginTop()); vicon.put(0.0F);
/* 1026 */     vicon.put(1.0F); vicon.put(0.0F);
/*      */     
/* 1028 */     this.vboIcon.unlock();
/*      */   }
/*      */ 
/*      */   
/*      */   private void generateBuffersVertical() {
/* 1033 */     int slots = (this.toolBelt.getSlotCount() > 1) ? this.toolBelt.getSlotCount() : 1;
/* 1034 */     float h = this.beltProperties.getTextureHeight();
/* 1035 */     ToolBeltProperties d = this.beltProperties;
/*      */     
/* 1037 */     FloatBuffer vbelt = this.vboBelt.lock();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1044 */     float[] vArrStart = { h, 0.0F, 0.0F, d.getStartTCoordLeft(), 0.0F, 0.0F, 0.0F, 0.0F, d.getStartTCoordLeft(), 1.0F, 0.0F, d.getStartWidth(), 0.0F, d.getStartTCoordRight(), 1.0F, h, d.getStartWidth(), 0.0F, d.getStartTCoordRight(), 0.0F };
/*      */ 
/*      */     
/* 1047 */     vbelt.put(vArrStart);
/*      */ 
/*      */     
/* 1050 */     for (int i = 0; i < slots - 1; i++) {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1063 */       float[] vArrMiddle = { h, (i * d.getMiddleWidth() + d.getStartWidth()), 0.0F, d.getMiddleTCoordLeft(), 0.0F, 0.0F, (i * d.getMiddleWidth() + d.getStartWidth()), 0.0F, d.getMiddleTCoordLeft(), 1.0F, 0.0F, ((i + 1) * d.getMiddleWidth() + d.getStartWidth()), 0.0F, d.getMiddleTCoordRight(), 1.0F, h, ((i + 1) * d.getMiddleWidth() + d.getStartWidth()), 0.0F, d.getMiddleTCoordRight(), 0.0F };
/*      */ 
/*      */       
/* 1066 */       vbelt.put(vArrMiddle);
/*      */     } 
/*      */     
/* 1069 */     int j = slots - 1;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1076 */     float[] vArrEnd = { h, (j * d.getMiddleWidth() + d.getStartWidth()), 0.0F, d.getEndTCoordLeft(), 0.0F, 0.0F, (j * d.getMiddleWidth() + d.getStartWidth()), 0.0F, d.getEndTCoordLeft(), 1.0F, 0.0F, ((j + 1) * d.getMiddleWidth() + d.getStartWidth()), 0.0F, d.getEndTCoordRight(), 1.0F, h, ((j + 1) * d.getMiddleWidth() + d.getStartWidth()), 0.0F, d.getEndTCoordRight(), 0.0F };
/*      */ 
/*      */     
/* 1079 */     vbelt.put(vArrEnd);
/*      */     
/* 1081 */     this.vboBelt.unlock();
/*      */     
/* 1083 */     FloatBuffer vicon = this.vboIcon.lock();
/*      */     
/* 1085 */     vicon.put(this.beltProperties.iconOffsetVertical + this.beltProperties.getIconMarginTop()); vicon.put((this.beltProperties.getStartWidth() + this.beltProperties.getIconMarginLeft())); vicon.put(0.0F);
/* 1086 */     vicon.put(0.0F); vicon.put(0.0F);
/*      */     
/* 1088 */     vicon.put(this.beltProperties.iconOffsetVertical + this.beltProperties.getIconMarginTop()); vicon.put((this.beltProperties.getStartWidth() + this.beltProperties.getIconMarginLeft() + d.getIconSize())); vicon.put(0.0F);
/* 1089 */     vicon.put(0.0F); vicon.put(1.0F);
/*      */     
/* 1091 */     vicon.put(this.beltProperties.iconOffsetVertical + this.beltProperties.getIconMarginTop() + d.getIconSize()); vicon.put((this.beltProperties.getStartWidth() + this.beltProperties.getIconMarginLeft() + d.getIconSize())); vicon.put(0.0F);
/* 1092 */     vicon.put(1.0F); vicon.put(1.0F);
/*      */     
/* 1094 */     vicon.put(this.beltProperties.iconOffsetVertical + this.beltProperties.getIconMarginTop() + d.getIconSize()); vicon.put((this.beltProperties.getStartWidth() + this.beltProperties.getIconMarginLeft())); vicon.put(0.0F);
/* 1095 */     vicon.put(1.0F); vicon.put(0.0F);
/*      */     
/* 1097 */     this.vboIcon.unlock();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public WindowPosition createPositionHints() {
/* 1103 */     int flags = 0;
/* 1104 */     if (this.beltProperties == ToolBeltProperties.SMALL) flags |= 0x1; 
/* 1105 */     if (!hud.isComponentEnabled(this)) flags |= 0x2; 
/* 1106 */     if (this.dragger.isDisabled()) flags |= 0x4;
/*      */     
/* 1108 */     if (this.vertical)
/* 1109 */       flags |= 0x8; 
/* 1110 */     return new WindowPosition(this.x, this.y, flags);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void restorePositionHints(WindowPosition pos) {
/* 1116 */     if ((pos.flags & 0x1) > 0) {
/*      */       
/* 1118 */       this.beltProperties = ToolBeltProperties.SMALL;
/*      */     }
/*      */     else {
/*      */       
/* 1122 */       this.beltProperties = ToolBeltProperties.LARGE;
/*      */     } 
/*      */     
/* 1125 */     boolean isHidden = ((pos.flags & 0x2) > 0);
/* 1126 */     this.dragger.setDisabled(((pos.flags & 0x4) > 0));
/*      */     
/* 1128 */     if ((pos.flags & 0x8) > 0) {
/*      */       
/* 1130 */       this.vertical = true;
/*      */     }
/*      */     else {
/*      */       
/* 1134 */       this.vertical = false;
/*      */     } 
/*      */     
/* 1137 */     this.x = pos.x;
/* 1138 */     this.y = pos.y;
/*      */     
/* 1140 */     resize();
/*      */     
/* 1142 */     hud.toggleComponent(this, !isHidden);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   boolean isAvailable() {
/* 1148 */     return (this.toolBelt.getSlotCount() > 0);
/*      */   }
/*      */ 
/*      */   
/*      */   private void renderArrengementButtons(Queue queue) {
/* 1153 */     int currentButtonPositionX = 0;
/* 1154 */     int currentButtonPositionY = 0;
/* 1155 */     int sizeOffsetX = 0;
/* 1156 */     int sizeOffsetY = 0;
/*      */     
/* 1158 */     boolean isSmall = false;
/*      */     
/* 1160 */     switch (this.beltProperties) {
/*      */       
/*      */       case SMALL:
/* 1163 */         isSmall = true;
/*      */         break;
/*      */       case LARGE:
/* 1166 */         isSmall = false;
/*      */         break;
/*      */     } 
/*      */     
/* 1170 */     int size = 16;
/* 1171 */     if (isSmall)
/*      */     {
/* 1173 */       size = 8;
/*      */     }
/*      */     
/* 1176 */     if (this.vertical) {
/*      */       
/* 1178 */       currentButtonPositionX = this.x + (int)(this.beltProperties.getTextureHeight() * 1.1F) - this.beltProperties.getArrangementMarginTop() - this.previousArrangements.getWidth() / 2 + 10;
/* 1179 */       currentButtonPositionY = this.y + this.beltProperties.getArrangementMarginLeft() + this.text.getHeight() / 2 - 18;
/*      */       
/* 1181 */       if (isSmall)
/*      */       {
/* 1183 */         sizeOffsetX = -4;
/* 1184 */         sizeOffsetY = 5;
/*      */       }
/*      */     
/*      */     } else {
/*      */       
/* 1189 */       currentButtonPositionX = this.x + this.beltProperties.getArrangementMarginLeft() - this.nextArrangements.getWidth() / 2 - 3;
/* 1190 */       currentButtonPositionY = this.y + this.beltProperties.getArrangementMarginTop() + this.text.getHeight() / 2 - 34;
/*      */       
/* 1192 */       if (isSmall) {
/*      */         
/* 1194 */         sizeOffsetX = 1;
/* 1195 */         sizeOffsetY = 12;
/*      */       } 
/*      */     } 
/*      */     
/* 1199 */     this.nextArrangements.setWidth(size);
/* 1200 */     this.nextArrangements.setHeight(size);
/* 1201 */     this.nextArrangements.gameTick(currentButtonPositionX + sizeOffsetX, currentButtonPositionY + sizeOffsetY);
/* 1202 */     this.nextArrangements.render(queue, this.nextArrangements.getIsToggled());
/*      */     
/* 1204 */     if (this.vertical) {
/*      */       
/* 1206 */       currentButtonPositionX = this.x + (int)(this.beltProperties.getTextureHeight() * 0.75F) - this.beltProperties.getArrangementMarginTop() - this.nextArrangements.getWidth() / 2;
/* 1207 */       currentButtonPositionY = this.y + this.beltProperties.getArrangementMarginLeft() + this.text.getHeight() / 2 - 18;
/*      */       
/* 1209 */       if (isSmall)
/*      */       {
/* 1211 */         sizeOffsetX = -1;
/* 1212 */         sizeOffsetY = 5;
/*      */       }
/*      */     
/*      */     } else {
/*      */       
/* 1217 */       currentButtonPositionX = this.x + this.beltProperties.getArrangementMarginLeft() - this.previousArrangements.getWidth() / 2 - 3;
/* 1218 */       currentButtonPositionY = this.y + this.beltProperties.getArrangementMarginTop() + this.text.getHeight() / 2 + 6;
/*      */       
/* 1220 */       if (isSmall) {
/*      */         
/* 1222 */         sizeOffsetX = 1;
/* 1223 */         sizeOffsetY = -6;
/*      */       } 
/*      */     } 
/*      */     
/* 1227 */     this.previousArrangements.setWidth(size);
/* 1228 */     this.previousArrangements.setHeight(size);
/* 1229 */     this.previousArrangements.gameTick(currentButtonPositionX + sizeOffsetX, currentButtonPositionY + sizeOffsetY);
/* 1230 */     this.previousArrangements.render(queue, this.previousArrangements.getIsToggled());
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\ToolBeltComponent.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */