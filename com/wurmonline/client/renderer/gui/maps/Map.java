/*     */ package com.wurmonline.client.renderer.gui.maps;
/*     */ 
/*     */ import com.wurmonline.client.renderer.PickData;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.gui.Renderer;
/*     */ import com.wurmonline.client.resources.textures.ResourceTexture;
/*     */ import com.wurmonline.client.resources.textures.ResourceTextureLoader;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ 
/*     */ 
/*     */ public class Map
/*     */ {
/*     */   private String name;
/*     */   private String textureName;
/*     */   private ResourceTexture map;
/*     */   private int x;
/*     */   private int y;
/*     */   private int width;
/*     */   private int height;
/*  20 */   private final int leftBorder = 3;
/*  21 */   private final int topBorder = 21;
/*     */   
/*     */   private final MapAnnotationGroup privateAnnotations;
/*     */   
/*     */   private final MapAnnotationGroup villageAnnotations;
/*     */   
/*     */   private final MapAnnotationGroup allianceAnnotations;
/*     */   
/*     */   private final MapAnnotationGroup starterTowns;
/*     */   private final boolean hasSubMaps;
/*     */   private SubMap subMaps;
/*     */   private boolean isShowingSubMap = false;
/*     */   private final float zoomScale;
/*     */   
/*     */   public Map(String name, String textureName, boolean hasSubMaps, int width, int height) {
/*  36 */     this.name = name;
/*  37 */     this.textureName = textureName;
/*  38 */     this.hasSubMaps = hasSubMaps;
/*  39 */     this.width = width;
/*  40 */     this.height = height;
/*     */     
/*  42 */     this.zoomScale = 0.5F;
/*     */     
/*  44 */     this.privateAnnotations = new MapAnnotationGroup(true);
/*  45 */     this.villageAnnotations = new MapAnnotationGroup(true);
/*  46 */     this.allianceAnnotations = new MapAnnotationGroup(true);
/*     */     
/*  48 */     this.starterTowns = new MapAnnotationGroup(true);
/*     */     
/*  50 */     if (hasSubMaps)
/*     */     {
/*  52 */       this.subMaps = new SubMap(textureName + "0", 1840, 1240, 0.25F);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected void loadTexture() {
/*  58 */     this.map = ResourceTextureLoader.getNearestTextureNonScaling(this.textureName);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isTextureLoaded() {
/*  63 */     if (this.map != null)
/*     */     {
/*  65 */       return true;
/*     */     }
/*     */     
/*  68 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void pick(PickData pickData, int xMouse, int yMouse) {
/*  73 */     this.privateAnnotations.pick(pickData, xMouse, yMouse);
/*  74 */     this.villageAnnotations.pick(pickData, xMouse, yMouse);
/*  75 */     this.allianceAnnotations.pick(pickData, xMouse, yMouse);
/*  76 */     this.starterTowns.pick(pickData, xMouse, yMouse);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void gameTick(int windowX, int windowY, int textureX, int textureY, float textureScale) {
/*  82 */     this.x = windowX + 3;
/*  83 */     this.y = windowY + 21;
/*     */     
/*  85 */     if (this.hasSubMaps)
/*     */     {
/*  87 */       if (this.subMaps != null)
/*     */       {
/*  89 */         this.subMaps.gameTick(windowX, windowY);
/*     */       }
/*     */     }
/*     */     
/*  93 */     this.privateAnnotations.gameTick(windowX, windowY, textureX, textureY, textureScale);
/*  94 */     this.villageAnnotations.gameTick(windowX, windowY, textureX, textureY, textureScale);
/*  95 */     this.allianceAnnotations.gameTick(windowX, windowY, textureX, textureY, textureScale);
/*  96 */     this.starterTowns.gameTick(windowX, windowY, textureX, textureY, textureScale);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void render(Queue queue, float textureX, float textureY, float textureScale) {
/* 101 */     float resultX = textureX / this.width;
/* 102 */     float resultY = textureY / this.height;
/*     */     
/* 104 */     if (this.map != null) {
/* 105 */       Renderer.texturedQuadAlphaBlend(queue, (Texture)this.map, 1.0F, 1.0F, 1.0F, 1.0F, this.x, this.y, this.width, this.height, resultX, resultY, textureScale, textureScale);
/*     */     }
/* 107 */     if (this.hasSubMaps)
/*     */     {
/* 109 */       if (this.isShowingSubMap)
/*     */       {
/* 111 */         if (this.subMaps != null) {
/*     */           
/* 113 */           if (!this.subMaps.isTextureLoaded())
/*     */           {
/* 115 */             this.subMaps.loadTexture();
/*     */           }
/*     */           
/* 118 */           this.subMaps.render(queue, textureX, textureY, textureScale);
/*     */         } 
/*     */       }
/*     */     }
/*     */     
/* 123 */     this.privateAnnotations.render(queue);
/* 124 */     this.villageAnnotations.render(queue);
/* 125 */     this.allianceAnnotations.render(queue);
/* 126 */     this.starterTowns.render(queue);
/*     */   }
/*     */ 
/*     */   
/*     */   public String getTextureName() {
/* 131 */     return this.textureName;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getName() {
/* 136 */     return this.name;
/*     */   }
/*     */ 
/*     */   
/*     */   public MapAnnotationGroup getPrivateAnnotation() {
/* 141 */     return this.privateAnnotations;
/*     */   }
/*     */ 
/*     */   
/*     */   public MapAnnotationGroup getVillageAnnotation() {
/* 146 */     return this.villageAnnotations;
/*     */   }
/*     */ 
/*     */   
/*     */   public MapAnnotationGroup getAllianceAnnotation() {
/* 151 */     return this.allianceAnnotations;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void addAnnotation(long id, byte type, int positionX, int positionY, String annotationName, byte iconId) {
/* 157 */     switch (type) {
/*     */       
/*     */       case 0:
/* 160 */         addPrivateAnnotation(id, positionX, positionY, annotationName, iconId);
/*     */         break;
/*     */       case 1:
/* 163 */         addVillageAnnotation(id, positionX, positionY, annotationName, iconId);
/*     */         break;
/*     */       case 2:
/* 166 */         addAllianceAnnotation(id, positionX, positionY, annotationName, iconId);
/*     */         break;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void addPrivateAnnotation(long id, int positionX, int positionY, String annotationName, byte iconId) {
/* 176 */     this.privateAnnotations.addAnnotation(id, annotationName, positionX, positionY, iconId);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void addVillageAnnotation(long id, int positionX, int positionY, String annotationName, byte iconId) {
/* 182 */     this.villageAnnotations.addAnnotation(id, annotationName, positionX, positionY, iconId);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void addAllianceAnnotation(long id, int positionX, int positionY, String annotationName, byte iconId) {
/* 188 */     this.allianceAnnotations.addAnnotation(id, annotationName, positionX, positionY, iconId);
/*     */   }
/*     */ 
/*     */   
/*     */   public void addStarterTownAnnotation(MapAnnotation annotation) {
/* 193 */     this.starterTowns.addAnnotation(annotation);
/*     */   }
/*     */ 
/*     */   
/*     */   public void removeAnnotation(long id, byte type) {
/* 198 */     switch (type) {
/*     */       
/*     */       case 0:
/* 201 */         removePrivateAnnotation(id);
/*     */         break;
/*     */       case 1:
/* 204 */         removeVillageAnnotation(id);
/*     */         break;
/*     */       case 2:
/* 207 */         removeAllianceAnnotation(id);
/*     */         break;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void removePrivateAnnotation(long id) {
/* 216 */     this.privateAnnotations.removeAnnotation(id);
/*     */   }
/*     */ 
/*     */   
/*     */   private void removeVillageAnnotation(long id) {
/* 221 */     this.villageAnnotations.removeAnnotation(id);
/*     */   }
/*     */ 
/*     */   
/*     */   private void removeAllianceAnnotation(long id) {
/* 226 */     this.allianceAnnotations.removeAnnotation(id);
/*     */   }
/*     */ 
/*     */   
/*     */   public void clearAnnotationByType(byte type) {
/* 231 */     switch (type) {
/*     */       
/*     */       case 0:
/* 234 */         this.privateAnnotations.reset();
/*     */         break;
/*     */       case 1:
/* 237 */         this.villageAnnotations.reset();
/*     */         break;
/*     */       case 2:
/* 240 */         this.allianceAnnotations.reset();
/*     */         break;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void reset() {
/* 249 */     this.privateAnnotations.reset();
/* 250 */     this.villageAnnotations.reset();
/* 251 */     this.allianceAnnotations.reset();
/*     */   }
/*     */ 
/*     */   
/*     */   public void toggleIsShowingSubMap() {
/* 256 */     if (this.hasSubMaps)
/*     */     {
/* 258 */       this.isShowingSubMap = !this.isShowingSubMap;
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void setIsShowingSubMap(boolean isShowingSubMap) {
/* 264 */     if (this.hasSubMaps)
/*     */     {
/* 266 */       this.isShowingSubMap = isShowingSubMap;
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public float getZoomScale() {
/* 272 */     if (this.hasSubMaps)
/*     */     {
/* 274 */       if (this.subMaps != null)
/*     */       {
/* 276 */         return this.subMaps.getZoomScale();
/*     */       }
/*     */     }
/*     */     
/* 280 */     return this.zoomScale;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getMapWidth() {
/* 285 */     if (this.hasSubMaps)
/*     */     {
/* 287 */       if (this.subMaps != null)
/*     */       {
/* 289 */         return this.subMaps.getMapWidth();
/*     */       }
/*     */     }
/*     */     
/* 293 */     return this.width;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getMapHeight() {
/* 298 */     if (this.hasSubMaps)
/*     */     {
/* 300 */       if (this.subMaps != null)
/*     */       {
/* 302 */         return this.subMaps.getMapHeight();
/*     */       }
/*     */     }
/*     */     
/* 306 */     return this.height;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\maps\Map.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */