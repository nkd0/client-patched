/*     */ package com.wurmonline.client.renderer.gui.maps;
/*     */ 
/*     */ import com.wurmonline.client.renderer.PickData;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.gui.TextureButton;
/*     */ import com.wurmonline.client.renderer.gui.WorldMap;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ClusterMap
/*     */ {
/*     */   private final WorldMap worldMap;
/*     */   private Map overViewMap;
/*     */   private List<Map> serverMaps;
/*     */   private List<MapProperties> mapProperties;
/*     */   private final TextureButton zoomButton;
/*  20 */   private Map currentMap = null;
/*     */   private boolean showingOverViewMap;
/*     */   private boolean changedMap;
/*  23 */   private String startingMap = "";
/*     */   
/*     */   private TextureButton togglePrivateAnnotationButton;
/*     */   
/*     */   private TextureButton toggleVillageAnnotationButton;
/*     */   
/*     */   private TextureButton toggleAllianceAnnotationButton;
/*     */   public String showingName;
/*     */   
/*     */   public ClusterMap(WorldMap worldMap, String showingName, String mapName, List<MapProperties> mapProperties) {
/*  33 */     this.worldMap = worldMap;
/*  34 */     this.mapProperties = mapProperties;
/*  35 */     this.showingName = showingName;
/*     */     
/*  37 */     this.overViewMap = new Map(mapName, mapName, false, 920, 620);
/*  38 */     this.serverMaps = new ArrayList<>();
/*  39 */     this.zoomButton = new TextureButton("img.iconsheet.buttons0", 32, 32, 590, 5, "Toggle zoom", 3, 21, 11, 0, 512, 512, false);
/*  40 */     this.currentMap = this.overViewMap;
/*  41 */     this.showingOverViewMap = false;
/*  42 */     this.changedMap = false;
/*     */     
/*  44 */     this.togglePrivateAnnotationButton = new TextureButton("img.iconsheet.buttons0", 32, 32, 200, 5, "Toggle private annotations", 3, 21, 7, 0, 512, 512, true);
/*     */     
/*  46 */     this.toggleVillageAnnotationButton = new TextureButton("img.iconsheet.buttons0", 32, 32, 240, 5, "Toggle village annotations", 3, 21, 8, 0, 512, 512, true);
/*     */     
/*  48 */     this.toggleAllianceAnnotationButton = new TextureButton("img.iconsheet.buttons0", 32, 32, 280, 5, "Toggle alliance annotations", 3, 21, 9, 0, 512, 512, true);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setStartingMap(String startingMap) {
/*  54 */     this.startingMap = startingMap;
/*  55 */     for (int i = 0; i < this.serverMaps.size(); i++) {
/*     */       
/*  57 */       if (((Map)this.serverMaps.get(i)).getTextureName().equalsIgnoreCase(startingMap)) {
/*     */         
/*  59 */         this.showingOverViewMap = false;
/*  60 */         this.currentMap = this.serverMaps.get(i);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isShowingStartingMap() {
/*  67 */     if (this.currentMap.getTextureName().equalsIgnoreCase(this.startingMap))
/*     */     {
/*  69 */       return true;
/*     */     }
/*     */     
/*  72 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void changeToStartMap() {
/*  77 */     for (int i = 0; i < this.serverMaps.size(); i++) {
/*     */       
/*  79 */       if (((Map)this.serverMaps.get(i)).getTextureName().equalsIgnoreCase(this.startingMap)) {
/*     */         
/*  81 */         this.showingOverViewMap = false;
/*  82 */         this.currentMap = this.serverMaps.get(i);
/*     */         
/*     */         return;
/*     */       } 
/*     */     } 
/*  87 */     this.showingOverViewMap = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void pick(PickData pickData, int xMouse, int yMouse) {
/*  92 */     this.zoomButton.pick(pickData, xMouse, yMouse);
/*     */     
/*  94 */     if (this.showingOverViewMap) {
/*     */       
/*  96 */       for (int i = 0; i < this.mapProperties.size(); i++) {
/*     */         
/*  98 */         if (((MapProperties)this.mapProperties.get(i)).getTextureButton().checkIfHovered(xMouse, yMouse)) {
/*     */           
/* 100 */           ((MapProperties)this.mapProperties.get(i)).getTextureButton().pick(pickData, xMouse, yMouse);
/*     */           
/* 102 */           if (!this.startingMap.isEmpty() && ((MapProperties)this.mapProperties.get(i)).getTextureButton().getTextureName().contains(this.startingMap))
/*     */           {
/* 104 */             pickData.addText("You are on this island");
/*     */           }
/*     */         } 
/*     */         
/* 108 */         if (((MapProperties)this.mapProperties.get(i)).getGlowButton().checkIfHovered(xMouse, yMouse))
/*     */         {
/* 110 */           ((MapProperties)this.mapProperties.get(i)).getGlowButton().setIsToggled(true);
/*     */         }
/*     */         else
/*     */         {
/* 114 */           ((MapProperties)this.mapProperties.get(i)).getGlowButton().setIsToggled(false);
/*     */         }
/*     */       
/*     */       } 
/*     */     } else {
/*     */       
/* 120 */       this.currentMap.pick(pickData, xMouse, yMouse);
/* 121 */       this.togglePrivateAnnotationButton.pick(pickData, xMouse, yMouse);
/* 122 */       this.toggleVillageAnnotationButton.pick(pickData, xMouse, yMouse);
/* 123 */       this.toggleAllianceAnnotationButton.pick(pickData, xMouse, yMouse);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void leftReleased(int xMouse, int yMouse) {
/* 129 */     if (this.showingOverViewMap) {
/*     */       
/* 131 */       for (int i = 0; i < this.mapProperties.size(); i++)
/*     */       {
/* 133 */         if (((MapProperties)this.mapProperties.get(i)).getTextureButton().checkIfHovered(xMouse, yMouse))
/*     */         {
/* 135 */           for (int j = 0; j < this.serverMaps.size(); j++)
/*     */           {
/* 137 */             if (((Map)this.serverMaps.get(j)).getTextureName().equalsIgnoreCase(((MapProperties)this.mapProperties.get(i)).getTextureButton().getTextureName()))
/*     */             {
/* 139 */               this.currentMap = this.serverMaps.get(j);
/* 140 */               this.showingOverViewMap = false;
/* 141 */               this.changedMap = true;
/*     */             }
/*     */           
/*     */           }
/*     */         
/*     */         }
/*     */       }
/*     */     
/* 149 */     } else if (this.zoomButton.checkIfHovered(xMouse, yMouse)) {
/*     */       
/* 151 */       this.worldMap.toggleZoomCenter();
/* 152 */       currentMapSetIsShowingSubMap(this.worldMap.getIsZoomed());
/*     */     }
/* 154 */     else if (this.togglePrivateAnnotationButton.checkIfHovered(xMouse, yMouse)) {
/*     */       
/* 156 */       getCurrentMapsPrivateAnnotations().setIsEnabled(!getCurrentMapsPrivateAnnotations().getIsEnabled());
/* 157 */       this.togglePrivateAnnotationButton.setIsToggled(getCurrentMapsPrivateAnnotations().getIsEnabled());
/*     */     }
/* 159 */     else if (this.toggleVillageAnnotationButton.checkIfHovered(xMouse, yMouse)) {
/*     */       
/* 161 */       getCurrentMapsVillageAnnotations().setIsEnabled(!getCurrentMapsVillageAnnotations().getIsEnabled());
/* 162 */       this.toggleVillageAnnotationButton.setIsToggled(getCurrentMapsVillageAnnotations().getIsEnabled());
/*     */     }
/* 164 */     else if (this.toggleAllianceAnnotationButton.checkIfHovered(xMouse, yMouse)) {
/*     */       
/* 166 */       getCurrentMapsAllianceAnnotations().setIsEnabled(!getCurrentMapsAllianceAnnotations().getIsEnabled());
/* 167 */       this.toggleAllianceAnnotationButton.setIsToggled(getCurrentMapsAllianceAnnotations().getIsEnabled());
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void load() {
/* 174 */     this.zoomButton.loadTexture();
/*     */     int i;
/* 176 */     for (i = 0; i < this.mapProperties.size(); i++)
/*     */     {
/* 178 */       ((MapProperties)this.mapProperties.get(i)).getGlowButton().loadTexture();
/*     */     }
/*     */     
/* 181 */     this.overViewMap.loadTexture();
/*     */     
/* 183 */     this.serverMaps.clear();
/*     */     
/* 185 */     for (i = 0; i < this.mapProperties.size(); i++) {
/*     */ 
/*     */       
/* 188 */       Map map = new Map(((MapProperties)this.mapProperties.get(i)).getTextureButton().getPickDataText(), ((MapProperties)this.mapProperties.get(i)).getTextureButton().getTextureName(), ((MapProperties)this.mapProperties.get(i)).hasSubmap(), 920, 620);
/*     */ 
/*     */       
/* 191 */       for (int j = 0; j < ((MapProperties)this.mapProperties.get(i)).getStarterTownList().size(); j++)
/*     */       {
/* 193 */         map.addStarterTownAnnotation(((MapProperties)this.mapProperties.get(i)).getStarterTownList().get(j));
/*     */       }
/*     */       
/* 196 */       this.serverMaps.add(map);
/*     */     } 
/*     */     
/* 199 */     this.togglePrivateAnnotationButton.loadTexture();
/* 200 */     this.toggleVillageAnnotationButton.loadTexture();
/* 201 */     this.toggleAllianceAnnotationButton.loadTexture();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void gameTick(int windowX, int windowY, int textureX, int textureY, float textureScale) {
/* 207 */     if (this.showingOverViewMap) {
/*     */       
/* 209 */       this.overViewMap.gameTick(windowX, windowY, textureX, textureY, textureScale);
/*     */       
/* 211 */       for (int i = 0; i < this.mapProperties.size(); i++)
/*     */       {
/* 213 */         ((MapProperties)this.mapProperties.get(i)).getTextureButton().gameTick(windowX, windowY);
/* 214 */         ((MapProperties)this.mapProperties.get(i)).getGlowButton().gameTick(windowX, windowY);
/*     */       }
/*     */     
/*     */     } else {
/*     */       
/* 219 */       this.currentMap.gameTick(windowX, windowY, textureX, textureY, textureScale);
/* 220 */       this.togglePrivateAnnotationButton.gameTick(windowX, windowY);
/* 221 */       this.toggleVillageAnnotationButton.gameTick(windowX, windowY);
/* 222 */       this.toggleAllianceAnnotationButton.gameTick(windowX, windowY);
/*     */     } 
/*     */     
/* 225 */     this.zoomButton.gameTick(windowX, windowY);
/*     */   }
/*     */ 
/*     */   
/*     */   public void render(Queue queue, float textureX, float textureY, float textureScale) {
/* 230 */     if (this.showingOverViewMap) {
/*     */       
/* 232 */       this.overViewMap.render(queue, 0.0F, 0.0F, 1.0F);
/*     */       
/* 234 */       for (int i = 0; i < this.mapProperties.size(); i++)
/*     */       {
/* 236 */         if (((MapProperties)this.mapProperties.get(i)).getGlowButton().getIsToggled())
/*     */         {
/* 238 */           ((MapProperties)this.mapProperties.get(i)).getGlowButton().setColour(1.0F, 1.0F, 1.0F);
/* 239 */           ((MapProperties)this.mapProperties.get(i)).getGlowButton().render(queue, false);
/*     */         }
/* 241 */         else if (!this.startingMap.isEmpty() && ((MapProperties)this.mapProperties.get(i)).getGlowButton().getTextureName().contains(this.startingMap))
/*     */         {
/* 243 */           ((MapProperties)this.mapProperties.get(i)).getGlowButton().setColour(0.2F, 0.2F, 0.5F);
/* 244 */           ((MapProperties)this.mapProperties.get(i)).getGlowButton().render(queue, false);
/*     */         }
/*     */       
/*     */       }
/*     */     
/*     */     } else {
/*     */       
/* 251 */       if (!this.currentMap.isTextureLoaded())
/*     */       {
/* 253 */         this.currentMap.loadTexture();
/*     */       }
/*     */       
/* 256 */       this.currentMap.render(queue, textureX, textureY, textureScale);
/*     */       
/* 258 */       this.togglePrivateAnnotationButton.render(queue, false);
/* 259 */       this.toggleVillageAnnotationButton.render(queue, false);
/* 260 */       this.toggleAllianceAnnotationButton.render(queue, false);
/*     */       
/* 262 */       this.zoomButton.render(queue, false);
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
/*     */   public boolean getShowingOverViewMap() {
/* 277 */     return this.showingOverViewMap;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean getChangedMap() {
/* 282 */     return this.changedMap;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setChangedMap(boolean changedMap) {
/* 287 */     this.changedMap = changedMap;
/*     */   }
/*     */ 
/*     */   
/*     */   public MapAnnotationGroup getCurrentMapsPrivateAnnotations() {
/* 292 */     return this.currentMap.getPrivateAnnotation();
/*     */   }
/*     */ 
/*     */   
/*     */   public MapAnnotationGroup getCurrentMapsVillageAnnotations() {
/* 297 */     return this.currentMap.getVillageAnnotation();
/*     */   }
/*     */ 
/*     */   
/*     */   public MapAnnotationGroup getCurrentMapsAllianceAnnotations() {
/* 302 */     return this.currentMap.getAllianceAnnotation();
/*     */   }
/*     */ 
/*     */   
/*     */   public String getCurrentMapName() {
/* 307 */     return this.currentMap.getName();
/*     */   }
/*     */ 
/*     */   
/*     */   public float getCurrentZoomScale() {
/* 312 */     return this.currentMap.getZoomScale();
/*     */   }
/*     */ 
/*     */   
/*     */   public int getCurrentMapWidth() {
/* 317 */     return this.currentMap.getMapWidth();
/*     */   }
/*     */ 
/*     */   
/*     */   public int getCurrentMapHeight() {
/* 322 */     return this.currentMap.getMapHeight();
/*     */   }
/*     */ 
/*     */   
/*     */   public void currentMapToggleIsShowingSubMap() {
/* 327 */     this.currentMap.toggleIsShowingSubMap();
/*     */   }
/*     */ 
/*     */   
/*     */   public void currentMapSetIsShowingSubMap(boolean isShowingSubMap) {
/* 332 */     this.currentMap.setIsShowingSubMap(isShowingSubMap);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void addAnnotation(long id, byte type, String serverName, int positionX, int positionY, String annotationName, byte iconId) {
/* 338 */     for (int i = 0; i < this.serverMaps.size(); i++) {
/*     */       
/* 340 */       if (((Map)this.serverMaps.get(i)).getName().equalsIgnoreCase(serverName)) {
/*     */         
/* 342 */         ((Map)this.serverMaps.get(i)).addAnnotation(id, type, positionX, positionY, annotationName, iconId);
/*     */         break;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void removeAnnotation(long id, byte type, String serverName) {
/* 350 */     for (int i = 0; i < this.serverMaps.size(); i++) {
/*     */       
/* 352 */       if (((Map)this.serverMaps.get(i)).getName().equalsIgnoreCase(serverName)) {
/*     */         
/* 354 */         ((Map)this.serverMaps.get(i)).removeAnnotation(id, type);
/*     */         break;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void clearAnnotationByType(byte type) {
/* 362 */     for (int i = 0; i < this.serverMaps.size(); i++)
/*     */     {
/* 364 */       ((Map)this.serverMaps.get(i)).clearAnnotationByType(type);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void reset() {
/* 370 */     for (int i = 0; i < this.serverMaps.size(); i++)
/*     */     {
/* 372 */       ((Map)this.serverMaps.get(i)).reset();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void setZoomButton(boolean isZoomed) {
/* 378 */     this.zoomButton.setIsToggled(isZoomed);
/* 379 */     currentMapSetIsShowingSubMap(isZoomed);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\maps\ClusterMap.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */