/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.game.TerrainChangeListener;
/*     */ import com.wurmonline.client.game.inventory.InventoryMetaWindowListener;
/*     */ import com.wurmonline.client.game.inventory.InventoryMetaWindowView;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.PickData;
/*     */ import com.wurmonline.client.renderer.PickableUnit;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.cave.CaveBufferChangeListener;
/*     */ import com.wurmonline.client.renderer.cave.CaveWallPicker;
/*     */ import com.wurmonline.client.renderer.cell.CellRenderable;
/*     */ import com.wurmonline.client.renderer.cell.CreatureCellRenderable;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ import com.wurmonline.client.settings.WindowPosition;
/*     */ import com.wurmonline.mesh.Tiles;
/*     */ import com.wurmonline.shared.constants.PlayerAction;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class SelectBar
/*     */   extends StaticComponent
/*     */   implements WindowSerializer, TerrainChangeListener, CaveBufferChangeListener, InventoryMetaWindowListener
/*     */ {
/*     */   protected final DragController dragger;
/*  27 */   protected PickableUnit selectedUnit = null;
/*  28 */   protected PickableUnit oldSelectedUnit = null;
/*  29 */   protected String selectedUnitName = "";
/*     */   protected boolean showHealth = false;
/*  31 */   protected float selectedUnitHealth = 0.0F;
/*  32 */   protected Texture selectedIconTexture = null;
/*  33 */   protected short selectedIconId = -1;
/*     */   
/*     */   private SelectBarRenderer renderer;
/*     */   
/*  37 */   private long keepSelectedItemId = -1L;
/*     */   
/*  39 */   private float time = 0.0F;
/*  40 */   private float oldDistanceToItem = 0.0F;
/*  41 */   private final float distanceThreshold = 2.0F;
/*     */   private byte requestId;
/*     */   public void gameTick() { this.renderer.gameTick(); this.time += 0.041666668F; if (this.time > 1.0F) { float distance = getDistanceToItem(); if (Math.abs(distance) < 12.0F) { float distanceDiff = Math.abs(this.oldDistanceToItem - distance); if (distanceDiff > 2.0F) { sendActionRequest(true); this.oldDistanceToItem = distance; }  } else if (this.oldDistanceToItem < 12.0F) { sendActionRequest(true); this.oldDistanceToItem = distance; }  this.time = 0.0F; }  if (this.selectedUnit != null && this.selectedUnit instanceof CreatureCellRenderable) { CreatureCellRenderable creature = (CreatureCellRenderable)this.selectedUnit; if (creature.getCell() == null) { this.selectedUnit = null; this.showHealth = false; this.selectedUnitHealth = 1.0F; }  }  }
/*  44 */   protected void renderComponent(Queue queue, float alpha) { this.renderer.renderComponent(queue, alpha); } public void createRenderer() { if (Options.guiSkins.value() == 1) { this.renderer = new SelectBarIronRenderer(this); } else { this.renderer = new SelectBarClassicRenderer(this); }  this.renderer.init(); this.renderer.updatePosition(); } private void setSelectedUnitProperties() { if (this.selectedUnit != null) { if (this.selectedUnit instanceof CreatureCellRenderable) { CreatureCellRenderable creature = (CreatureCellRenderable)this.selectedUnit; updateCreatureSelectedUnit(creature); } else { updateNormalSelectedUnit(this.selectedUnit); }  } else { this.selectedUnitName = "Nothing selected"; this.selectedIconTexture = null; this.selectedIconId = -1; }  } public SelectBar() { super("Select Bar");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 369 */     this.requestId = 0; this.dragger = new DragController(this); hud.world.getNearTerrainBuffer().addListener(this); hud.world.getCaveBuffer().addCaveBufferListener(this); hud.world.getInventoryManager().addWindowListener(this); }
/*     */   public void setNewSelectedIfKeepId(PickableUnit pickable) { if (this.keepSelectedItemId == -1L) return;  if (pickable == null) return;  if (pickable.getId() == this.keepSelectedItemId) { this.selectedUnit = pickable; setSelectedUnitProperties(); sendActionRequest(true); this.oldSelectedUnit = this.selectedUnit; this.keepSelectedItemId = -1L; }  }
/*     */   public void setNewSelectedIftheSameId(PickableUnit pickable) { if (this.selectedUnit == null) return;  if (pickable == null) return;  if (pickable.getId() == this.selectedUnit.getId()) { this.selectedUnit = pickable; setSelectedUnitProperties(); sendActionRequest(true); this.oldSelectedUnit = this.selectedUnit; this.keepSelectedItemId = -1L; }  }
/* 372 */   void setSelected(PickableUnit pickable) { this.selectedUnit = pickable; setSelectedUnitProperties(); sendActionRequest(false); this.oldSelectedUnit = this.selectedUnit; this.keepSelectedItemId = -1L; } public void sendActionRequest(boolean changedActivatedItem) { if (this.selectedUnit != null)
/*     */     {
/*     */       
/* 375 */       if (changedActivatedItem)
/*     */       
/* 377 */       { this.requestId = (byte)(this.requestId + 1);
/* 378 */         hud.getWorld().getServerConnection().requestSelectionBarActions(this.requestId, hud.getSourceItemId(), this.selectedUnit.getId()); }
/*     */       
/* 380 */       else if (this.oldSelectedUnit != null)
/*     */       
/* 382 */       { if (this.oldSelectedUnit.getId() != this.selectedUnit.getId())
/*     */         {
/* 384 */           this.requestId = (byte)(this.requestId + 1);
/* 385 */           hud.getWorld().getServerConnection().requestSelectionBarActions(this.requestId, hud.getSourceItemId(), this.selectedUnit.getId());
/*     */           
/* 387 */           this.oldDistanceToItem = getDistanceToItem();
/*     */         }
/*     */         else
/*     */         {
/* 391 */           float distance = getDistanceToItem();
/*     */ 
/*     */           
/* 394 */           float distanceDiff = Math.abs(this.oldDistanceToItem - distance);
/* 395 */           if (distanceDiff > 2.0F)
/*     */           {
/* 397 */             this.requestId = (byte)(this.requestId + 1);
/* 398 */             hud.getWorld().getServerConnection().requestSelectionBarActions(this.requestId, hud.getSourceItemId(), this.selectedUnit.getId());
/* 399 */             this.oldDistanceToItem = distance;
/*     */           }
/*     */         
/*     */         }
/*     */          }
/*     */       else
/*     */       
/* 406 */       { this.requestId = (byte)(this.requestId + 1);
/* 407 */         hud.getWorld().getServerConnection().requestSelectionBarActions(this.requestId, hud.getSourceItemId(), this.selectedUnit.getId());
/* 408 */         this.oldDistanceToItem = getDistanceToItem(); }  }  } public boolean updateItem(long id) { if (this.selectedUnit != null)
/*     */       if (this.selectedUnit.getId() == id) { updateSelectedItem(); return true; }   return false; }
/*     */   private void updateSelectedItem() { if (this.selectedUnit != null) { if (this.selectedUnit instanceof CreatureCellRenderable) { CreatureCellRenderable creature = (CreatureCellRenderable)this.selectedUnit; updateCreatureSelectedUnit(creature); } else if (this.selectedUnit instanceof CaveWallPicker) { CaveWallPicker cave = (CaveWallPicker)this.selectedUnit; updateCaveSelectedUnit(cave); } else { updateNormalSelectedUnit(this.selectedUnit); }  sendActionRequest(true); } else { this.selectedUnitName = "Nothing selected"; this.selectedIconTexture = null; this.selectedIconId = -1; }  }
/*     */   private void updateCreatureSelectedUnit(CreatureCellRenderable creature) { if (creature.isItem()) { this.showHealth = false; } else { this.showHealth = true; }
/*     */      this.selectedUnitName = creature.getCreatureData().getName(); this.selectedUnitHealth = creature.getPercentHealth(); this.selectedIconTexture = null; this.selectedIconId = this.selectedUnit.getIconId(); }
/*     */   private void updateCaveSelectedUnit(CaveWallPicker cave) { Tiles.Tile neighborTile = hud.world.getCaveBuffer().getTileType(cave.getXNeighbor(), cave.getYNeighbor()); if (neighborTile != null) { String tileName = neighborTile.getTileName((byte)cave.getWallId()); this.selectedUnitName = tileName; this.selectedIconTexture = null; this.selectedIconId = this.selectedUnit.getIconId(); }
/*     */     else { this.selectedUnitName = this.selectedUnit.getHoverName(); }
/*     */      this.showHealth = false; }
/* 416 */   public void pick(PickData pickData, int xMouse, int yMouse) { this.renderer.pick(pickData, xMouse, yMouse); } private void updateNormalSelectedUnit(PickableUnit newUnit) { this.showHealth = false; this.selectedUnitName = newUnit.getHoverName(); this.selectedIconTexture = null; this.selectedIconId = newUnit.getIconId(); }
/*     */   public boolean removeItem(long id) { if (this.selectedUnit != null) if (this.selectedUnit.getId() == id) { if (this.selectedUnit.getId() == this.keepSelectedItemId) { clearSelectedItem(false); } else { clearSelectedItem(true); }  return true; }   return false; }
/*     */   private void clearSelectedItem(boolean shouldClearActionList) { this.selectedUnit = null; this.oldSelectedUnit = null; this.selectedIconTexture = null; this.selectedIconId = -1; this.showHealth = false; this.selectedUnitHealth = 1.0F; if (shouldClearActionList)
/*     */       this.renderer.clearActions();  }
/*     */   private float getDistanceToItem() { if (this.selectedUnit == null)
/*     */       return 0.0F;  float renderableX = 0.0F; float renderableY = 0.0F; float renderableH = 0.0F; if (this.selectedUnit instanceof CellRenderable) { CellRenderable renderable = (CellRenderable)this.selectedUnit; renderableX = renderable.getXPos(); renderableY = renderable.getYPos(); renderableH = renderable.getHPos(); } else { return 0.0F; }  float playerX = hud.world.getPlayerPosX(); float playerY = hud.world.getPlayerPosY(); float playerH = hud.world.getPlayerPosH(); float xValue = Math.abs(renderableX - playerX); float hValue = Math.abs(renderableH - playerH); float yValue = Math.abs(renderableY - playerY); float result = xValue + hValue + yValue; return result; }
/* 422 */   protected void leftPressed(int xMouse, int yMouse, int clickCount) { boolean pressedButton = this.renderer.leftPressed(xMouse, yMouse, clickCount);
/*     */ 
/*     */     
/* 425 */     if (!pressedButton)
/*     */     {
/* 427 */       this.dragger.leftPressed(xMouse, yMouse, clickCount);
/*     */     } }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void mouseDragged(int xMouse, int yMouse) {
/* 434 */     this.dragger.mouseDragged(xMouse, yMouse);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void leftReleased(int xMouse, int yMouse) {
/* 440 */     this.renderer.leftReleased(xMouse, yMouse);
/* 441 */     this.dragger.leftReleased(xMouse, yMouse);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void rightPressed(int xMouse, int yMouse, int clickCount) {
/* 447 */     this.renderer.rightPressed(xMouse, yMouse, clickCount);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void restorePositionHints(WindowPosition pos) {
/* 453 */     setPosition(pos.x, pos.y);
/*     */     
/* 455 */     if ((pos.flags & 0x1) > 0) {
/* 456 */       this.dragger.setDisabled(true);
/*     */     } else {
/* 458 */       this.dragger.setDisabled(false);
/*     */     } 
/* 460 */     boolean isHidden = ((pos.flags & 0x2) > 0);
/* 461 */     hud.toggleComponent(this, !isHidden);
/*     */     
/* 463 */     boolean isButtonsEnabled = ((pos.flags & 0x4) > 0);
/* 464 */     if (!isButtonsEnabled) {
/* 465 */       this.renderer.toggleButtonBar();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public WindowPosition createPositionHints() {
/* 471 */     int flags = 0;
/* 472 */     if (this.dragger.isDisabled())
/*     */     {
/* 474 */       flags |= 0x1;
/*     */     }
/*     */     
/* 477 */     if (!hud.isComponentEnabled(this))
/*     */     {
/* 479 */       flags |= 0x2;
/*     */     }
/*     */     
/* 482 */     if (this.renderer.getButtonsEnabled())
/*     */     {
/* 484 */       flags |= 0x4;
/*     */     }
/*     */     
/* 487 */     return new WindowPosition(this.x, this.y, flags);
/*     */   }
/*     */ 
/*     */   
/*     */   public void pressButton(int buttonIndex) {
/* 492 */     this.renderer.pressButton(buttonIndex);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void addActions(byte requestedID, List<PlayerAction> actionList) {
/* 498 */     if (this.requestId == requestedID)
/*     */     {
/* 500 */       this.renderer.addActions(actionList);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateActions() {
/* 506 */     this.renderer.updateButtons();
/*     */   }
/*     */ 
/*     */   
/*     */   public void setProgress(float progress, String actionMessage, boolean changeColor) {
/* 511 */     this.renderer.setProgress(progress, actionMessage, changeColor);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void terrainUpdated(int x0, int y0, int x1, int y1, boolean heightsChanged, boolean rowsReceived) {
/* 518 */     if (this.selectedUnit == null) {
/*     */       return;
/*     */     }
/* 521 */     for (int i = x0; i < x1; i++) {
/*     */       
/* 523 */       for (int j = y0; j < y1; j++) {
/*     */ 
/*     */         
/* 526 */         long tileId = Tiles.getTileId(i, j, 0);
/* 527 */         if (this.selectedUnit.getId() == tileId) {
/*     */           
/* 529 */           updateSelectedItem();
/*     */           return;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void caveChanged(int x0, int y0, int x1, int y1, boolean heightsChanged) {
/* 540 */     if (this.selectedUnit == null) {
/*     */       return;
/*     */     }
/* 543 */     for (int i = x0; i < x1; i++) {
/*     */       
/* 545 */       for (int j = y0; j < y1; j++) {
/*     */ 
/*     */         
/* 548 */         if (heightsChanged) {
/*     */           
/* 550 */           removeCaveWallsIfRightId(i, j);
/*     */         }
/*     */         else {
/*     */           
/* 554 */           updateCaveWallsIfRightId(i, j);
/*     */         } 
/*     */         
/* 557 */         updateCaveFloorAndRoofIfRIghtId(i, j);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void removeCaveWallsIfRightId(int x0, int y0) {
/* 564 */     boolean didRemove = false;
/* 565 */     didRemove = removeItem(CaveWallPicker.getCaveWallId(x0, y0, 2));
/* 566 */     if (didRemove) {
/*     */       return;
/*     */     }
/* 569 */     didRemove = removeItem(CaveWallPicker.getCaveWallId(x0, y0, 4));
/* 570 */     if (didRemove) {
/*     */       return;
/*     */     }
/* 573 */     didRemove = removeItem(CaveWallPicker.getCaveWallId(x0, y0, 5));
/* 574 */     if (didRemove) {
/*     */       return;
/*     */     }
/* 577 */     didRemove = removeItem(CaveWallPicker.getCaveWallId(x0, y0, 3));
/* 578 */     if (didRemove) {
/*     */       return;
/*     */     }
/*     */   }
/*     */   
/*     */   private void updateCaveWallsIfRightId(int x0, int y0) {
/* 584 */     boolean didUpdate = false;
/*     */     
/* 586 */     didUpdate = updateItem(CaveWallPicker.getCaveWallId(x0, y0, 2));
/* 587 */     if (didUpdate) {
/*     */       return;
/*     */     }
/* 590 */     didUpdate = updateItem(CaveWallPicker.getCaveWallId(x0, y0, 4));
/* 591 */     if (didUpdate) {
/*     */       return;
/*     */     }
/* 594 */     didUpdate = updateItem(CaveWallPicker.getCaveWallId(x0, y0, 5));
/* 595 */     if (didUpdate) {
/*     */       return;
/*     */     }
/* 598 */     didUpdate = updateItem(CaveWallPicker.getCaveWallId(x0, y0, 3));
/* 599 */     if (didUpdate) {
/*     */       return;
/*     */     }
/*     */   }
/*     */   
/*     */   private void updateCaveFloorAndRoofIfRIghtId(int x0, int y0) {
/* 605 */     boolean didUpdate = false;
/*     */     
/* 607 */     didUpdate = updateItem(CaveWallPicker.getCaveWallId(x0, y0, 0));
/* 608 */     if (didUpdate) {
/*     */       return;
/*     */     }
/* 611 */     didUpdate = updateItem(CaveWallPicker.getCaveWallId(x0, y0, 1));
/* 612 */     if (didUpdate) {
/*     */       return;
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addInventoryWindow(InventoryMetaWindowView newWindow) {
/* 621 */     if (this.selectedUnit == null) {
/*     */       return;
/*     */     }
/* 624 */     if (newWindow == null) {
/*     */       return;
/*     */     }
/* 627 */     if (this.selectedUnit.getId() == newWindow.getWindowId())
/*     */     {
/* 629 */       updateSelectedItem();
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void removeInventoryWindow(InventoryMetaWindowView oldWindow) {
/* 637 */     if (this.selectedUnit == null) {
/*     */       return;
/*     */     }
/* 640 */     if (oldWindow == null) {
/*     */       return;
/*     */     }
/* 643 */     if (this.selectedUnit.getId() == oldWindow.getWindowId())
/*     */     {
/* 645 */       updateSelectedItem();
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void keepSelectedItem(long id) {
/* 655 */     if (this.selectedUnit != null)
/*     */     {
/*     */       
/* 658 */       if (this.selectedUnit.getId() == id) {
/*     */         
/* 660 */         this.keepSelectedItemId = id;
/*     */         
/*     */         return;
/*     */       } 
/*     */     }
/* 665 */     this.keepSelectedItemId = -1L;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\SelectBar.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */