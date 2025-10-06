/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.renderer.PickData;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.gui.maps.ClusterMap;
/*     */ import com.wurmonline.client.renderer.gui.maps.MapXml;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Iterator;
/*     */ import java.util.Map;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class WorldMap
/*     */   extends WWindow
/*     */ {
/*     */   private final WurmBorderPanel mainPanel;
/*  18 */   private final int windowSizeWidht = 920;
/*  19 */   private final int windowSizeHeight = 620;
/*     */   
/*     */   private ClusterMap ifFailedCluster;
/*     */   
/*     */   private ClusterMap currentCluster;
/*     */   private boolean isLeftDown;
/*  25 */   private float textureX = 0.0F;
/*  26 */   private float textureY = 0.0F;
/*     */   
/*  28 */   private int lastMouseX = 0;
/*  29 */   private int lastMouseY = 0;
/*     */   
/*  31 */   float textureScale = 1.0F;
/*     */   private boolean isZoomed = false;
/*     */   protected AddAnnotationWindow addAnnotationWindow;
/*     */   private boolean haveVillagePermission = false;
/*     */   private boolean haveAlliancePermission = false;
/*     */   int lastShowingCluster;
/*     */   private int rightClickXMouse; private int rightClickYMouse; public void load() { Map<Integer, ClusterMap> clusterMapList = MapXml.load(this); if (clusterMapList.size() > 0) {
/*     */       Iterator<ClusterMap> iterator = clusterMapList.values().iterator(); if (iterator.hasNext()) {
/*     */         ClusterMap map = iterator.next(); this.currentCluster = map; this.currentCluster.load();
/*     */       } 
/*  41 */     }  this.addAnnotationWindow.load(); } public void setStartingArea(int cluster, String serverName) { String startingMapName = "map."; startingMapName = startingMapName + serverName.toLowerCase(); this.currentCluster.setStartingMap(startingMapName); changeToPlayersMap(); } public void pick(PickData pickData, int xMouse, int yMouse) { this.currentCluster.pick(pickData, xMouse, yMouse); this.lastMouseX = xMouse; this.lastMouseY = yMouse; } protected void leftReleased(int xMouse, int yMouse) { this.currentCluster.leftReleased(xMouse, yMouse); this.isLeftDown = false; } protected void leftPressed(int xMouse, int yMouse, int clickCount) { this.isLeftDown = true; } protected void rightPressed(int xMouse, int yMouse, int clickCount) { this.rightClickXMouse = xMouse; this.rightClickYMouse = yMouse; hud.getWorld().getServerConnection().sendRequestMapPermissions(); } WorldMap() { super("World Map");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 161 */     this.lastShowingCluster = 0;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 454 */     this.rightClickXMouse = 0;
/* 455 */     this.rightClickYMouse = 0; setTitle("World Map"); this.resizable = false; this.mainPanel = new WurmBorderPanel("World Map"); setComponent(this.mainPanel); this.ifFailedCluster = new ClusterMap(this, "failed", "map.failed", new ArrayList()); this.currentCluster = this.ifFailedCluster; setInitialSize(926, 645, false); this.addAnnotationWindow = new AddAnnotationWindow(); }
/*     */   protected void mouseMoved(int xMouse, int yMouse) { this.lastMouseX = xMouse; this.lastMouseY = yMouse; }
/*     */   protected void mouseDragged(int xMouse, int yMouse) { int mapSizeWidht = this.currentCluster.getCurrentMapWidth(); int mapSizeHeight = this.currentCluster.getCurrentMapHeight(); int deltaMouseX = this.lastMouseX - xMouse; int deltaMouseY = this.lastMouseY - yMouse; if (this.isLeftDown && this.isZoomed) { this.textureX += deltaMouseX; this.textureY += deltaMouseY; if (this.textureX < 0.0F) this.textureX = 0.0F;  if (this.textureY < 0.0F) this.textureY = 0.0F;  if (this.textureX + mapSizeWidht * this.textureScale >= mapSizeWidht) this.textureX = mapSizeWidht * (1.0F - this.textureScale);  if (this.textureY + mapSizeHeight * this.textureScale >= mapSizeHeight) this.textureY = mapSizeHeight * (1.0F - this.textureScale);  }  this.lastMouseX = xMouse; this.lastMouseY = yMouse; }
/*     */   public void update() { setSize(926, 645); this.currentCluster.gameTick(this.x, this.y, (int)this.textureX, (int)this.textureY, this.textureScale); }
/* 459 */   public void toggleZoomCenter() { int mapSizeWidht = this.currentCluster.getCurrentMapWidth(); int mapSizeHeight = this.currentCluster.getCurrentMapHeight(); float mapZoomScale = this.currentCluster.getCurrentZoomScale(); this.isZoomed = !this.isZoomed; this.textureScale = this.isZoomed ? this.currentCluster.getCurrentZoomScale() : 1.0F; if (this.isZoomed) { this.textureX = (mapSizeWidht / 2); this.textureY = (mapSizeHeight / 2); this.textureX -= mapSizeWidht * mapZoomScale / 2.0F; this.textureY -= mapSizeHeight * mapZoomScale / 2.0F; if (this.textureX < 0.0F) this.textureX = 0.0F;  if (this.textureY < 0.0F) this.textureY = 0.0F;  if (this.textureX + mapSizeWidht * this.textureScale >= mapSizeWidht) this.textureX = mapSizeWidht * (1.0F - this.textureScale);  if (this.textureY + mapSizeHeight * this.textureScale >= mapSizeHeight) this.textureY = mapSizeHeight * (1.0F - this.textureScale);  } else { this.textureX = 0.0F; this.textureY = 0.0F; }  } protected void toggleZoom(int xMouse, int yMouse) { int mapSizeWidht = this.currentCluster.getCurrentMapWidth(); int mapSizeHeight = this.currentCluster.getCurrentMapHeight(); float mapZoomScale = this.currentCluster.getCurrentZoomScale(); this.isZoomed = !this.isZoomed; this.textureScale = this.isZoomed ? this.currentCluster.getCurrentZoomScale() : 1.0F; if (this.isZoomed) { float textureScaleWeight = this.textureScale / 0.5F; if (textureScaleWeight <= 0.0F) textureScaleWeight = 1.0E-5F;  this.textureX = (xMouse - this.x - 3) / textureScaleWeight; this.textureY = (yMouse - this.y - 21) / textureScaleWeight; this.textureX -= mapSizeWidht * mapZoomScale / 2.0F; this.textureY -= mapSizeHeight * mapZoomScale / 2.0F; if (this.textureX < 0.0F) this.textureX = 0.0F;  if (this.textureY < 0.0F) this.textureY = 0.0F;  if (this.textureX + mapSizeWidht * this.textureScale >= mapSizeWidht) this.textureX = mapSizeWidht * (1.0F - this.textureScale);  if (this.textureY + mapSizeHeight * this.textureScale >= mapSizeHeight) this.textureY = mapSizeHeight * (1.0F - this.textureScale);  } else { this.textureX = 0.0F; this.textureY = 0.0F; }  } public void openContextMenu() { WurmPopup popup = new WurmPopup("Map", "Options", this.rightClickXMouse, this.rightClickYMouse);
/*     */     
/* 461 */     popup.addSeparator();
/*     */     
/* 463 */     this.dragger.addContextMenuEntry(popup);
/*     */     
/* 465 */     if (!this.currentCluster.getShowingOverViewMap()) {
/*     */       
/* 467 */       addZoomPopUp(popup, this.rightClickXMouse, this.rightClickYMouse);
/*     */       
/* 469 */       popUpforAnnotations(popup, this.rightClickXMouse, this.rightClickYMouse);
/*     */     } 
/*     */     
/* 472 */     hud.showPopupComponent(popup); } protected void renderComponent(Queue queue, float alpha) { super.renderComponent(queue, alpha); update(); this.currentCluster.render(queue, this.textureX, this.textureY, this.textureScale); } public void closePressed() { hud.toggleWorldMapVisible(); } protected void changeToPlayersMap() { if (!this.currentCluster.isShowingStartingMap()) if (this.isZoomed) toggleZoom(0, 0);   this.currentCluster.changeToStartMap(); } private void addZoomPopUp(WurmPopup popup, final int xMouse, final int yMouse) { popup.getClass(); popup.addButton(new WurmPopup.WPopupLiveButton(popup, "Toggle zoom", null) { protected void handleLeftClick() { WorldMap.this.toggleZoom(xMouse, yMouse); } }
/*     */       ); } private void popUpforAnnotations(WurmPopup popup, int xMouse, int yMouse) { final long annotationId = getIdToRemoveFromAnnotation(xMouse, yMouse); if (annotationId != -1L) { final String serverName = this.currentCluster.getCurrentMapName(); final byte annotationType = getTypeToRemoveFromAnnotation(xMouse, yMouse); if (annotationType != -1) { popup.getClass(); popup.addButton(new WurmPopup.WPopupLiveButton(popup, "Remove annotation", null) { protected void handleLeftClick() { hud.getWorld().getServerConnection().sendRemoveAnnotation(annotationId, annotationType); WorldMap.this.removeAnnotation(annotationId, annotationType, serverName); } }
/*     */           ); }  } else { float textureScaleWeight = this.textureScale / 0.5F; final int xToAdd = (int)((xMouse - this.x - 3) * this.textureScale) + (int)(this.textureX * textureScaleWeight); final int yToAdd = (int)((yMouse - this.y - 21) * this.textureScale) + (int)(this.textureY * textureScaleWeight); final String serverName = this.currentCluster.getCurrentMapName(); popup.getClass(); popup.addButton(new WurmPopup.WPopupLiveButton(popup, "Add annotation", null) { protected void handleLeftClick() { WorldMap.this.addAnnotationWindow.SetAnnotationProperies(serverName, xToAdd, yToAdd, (byte)0); hud.addDynamicComponent(WorldMap.this.addAnnotationWindow); } }
/*     */         ); if (this.haveVillagePermission) { popup.getClass(); popup.addButton(new WurmPopup.WPopupLiveButton(popup, "Add village annotation", null) { protected void handleLeftClick() { WorldMap.this.addAnnotationWindow.SetAnnotationProperies(serverName, xToAdd, yToAdd, (byte)1); hud.addDynamicComponent(WorldMap.this.addAnnotationWindow); } }
/*     */           ); }  if (this.haveAlliancePermission) { popup.getClass(); popup.addButton(new WurmPopup.WPopupLiveButton(popup, "Add alliance annotation", null) { protected void handleLeftClick() { WorldMap.this.addAnnotationWindow.SetAnnotationProperies(serverName, xToAdd, yToAdd, (byte)2); hud.addDynamicComponent(WorldMap.this.addAnnotationWindow); } }
/* 477 */           ); }  }  } private long getIdToRemoveFromAnnotation(int xMouse, int yMouse) { long id = this.currentCluster.getCurrentMapsPrivateAnnotations().getAnnotationId(xMouse, yMouse); if (id == -1L) if (this.haveVillagePermission) id = this.currentCluster.getCurrentMapsVillageAnnotations().getAnnotationId(xMouse, yMouse);   if (id == -1L) if (this.haveAlliancePermission) id = this.currentCluster.getCurrentMapsAllianceAnnotations().getAnnotationId(xMouse, yMouse);   return id; } private byte getTypeToRemoveFromAnnotation(int xMouse, int yMouse) { long id = this.currentCluster.getCurrentMapsPrivateAnnotations().getAnnotationId(xMouse, yMouse); if (id != -1L) return 0;  if (this.haveVillagePermission) { id = this.currentCluster.getCurrentMapsVillageAnnotations().getAnnotationId(xMouse, yMouse); if (id != -1L) return 1;  }  if (this.haveAlliancePermission) { id = this.currentCluster.getCurrentMapsAllianceAnnotations().getAnnotationId(xMouse, yMouse); if (id != -1L) return 2;  }  return -1; } public void addAnnotation(long id, byte type, String serverName, int positionX, int positionY, String annotationName, byte iconId) { this.currentCluster.addAnnotation(id, type, serverName, positionX, positionY, annotationName, iconId); } public void removeAnnotation(long id, byte type, String serverName) { this.currentCluster.removeAnnotation(id, type, serverName); } public void clearAnnotationByType(byte type) { this.currentCluster.clearAnnotationByType(type); } public void setPermissions(boolean haveVillagePermission, boolean haveAlliancePermission) { this.haveVillagePermission = haveVillagePermission; this.haveAlliancePermission = haveAlliancePermission; } public void reset() { this.currentCluster.reset(); }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean getIsZoomed() {
/* 482 */     return this.isZoomed;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\WorldMap.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */