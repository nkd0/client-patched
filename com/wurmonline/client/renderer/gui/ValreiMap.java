/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.renderer.PickData;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.gui.maps.valrei.Creatures.ValreiCreatureCustomDeity;
/*     */ import com.wurmonline.client.renderer.gui.maps.valrei.Creatures.ValreiCreatureDemigod;
/*     */ import com.wurmonline.client.renderer.gui.maps.valrei.Creatures.ValreiCreatureEntity;
/*     */ import com.wurmonline.client.renderer.gui.maps.valrei.Creatures.ValreiCreatureStandard;
/*     */ import com.wurmonline.client.renderer.gui.maps.valrei.ValreiCollectibleEntity;
/*     */ import com.wurmonline.client.renderer.gui.maps.valrei.ValreiCreatureType;
/*     */ import com.wurmonline.client.renderer.gui.maps.valrei.ValreiEntity;
/*     */ import com.wurmonline.client.renderer.gui.maps.valrei.ValreiMapHexTiles;
/*     */ import com.wurmonline.client.renderer.gui.maps.valrei.ValreiMapHexType;
/*     */ import com.wurmonline.client.renderer.gui.maps.valrei.ValreiSourceTokenEntity;
/*     */ import com.wurmonline.client.resources.textures.ResourceTexture;
/*     */ import com.wurmonline.client.resources.textures.ResourceTextureLoader;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Arrays;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ 
/*     */ public class ValreiMap extends WWindow {
/*  25 */   public static int EntityTypeSourceToken = 1;
/*  26 */   public static int EntityTypeCollectible = 2;
/*  27 */   public static int EntityTypeDemiGod = 7;
/*     */   
/*  29 */   public static int EntityTypeCustomGod = 30;
/*     */   
/*     */   private final WurmBorderPanel mainPanel;
/*     */   
/*  33 */   private final int windowSizeWidht = 920;
/*  34 */   private final int windowSizeHeight = 620;
/*     */   
/*  36 */   private Map<Integer, ValreiMapHexTiles> mapHexTiles = new HashMap<>();
/*  37 */   private Map<Long, ValreiCreatureEntity> creatureEntityList = new HashMap<>();
/*     */   
/*     */   final List<ValreiMapHexType> valreiMapHexList;
/*     */   
/*     */   final List<ValreiCreatureType> creatureTypes;
/*  42 */   final List<TextureButton> testList = new ArrayList<>();
/*     */ 
/*     */   
/*     */   private ResourceTexture map;
/*     */   
/*     */   private TextureButton fightsButton;
/*     */ 
/*     */   
/*     */   public ValreiMap() {
/*  51 */     super("Valrei Map");
/*  52 */     setTitle("Valrei Map");
/*     */     
/*  54 */     this.mainPanel = new WurmBorderPanel("Valrei Map");
/*  55 */     setComponent(this.mainPanel);
/*  56 */     this.resizable = false;
/*     */     
/*  58 */     this.valreiMapHexList = Arrays.asList(ValreiMapHexType.values());
/*     */     
/*  60 */     this.creatureTypes = Arrays.asList(ValreiCreatureType.values());
/*     */     
/*  62 */     for (ValreiMapHexType types : this.valreiMapHexList)
/*     */     {
/*  64 */       this.mapHexTiles.put(Integer.valueOf(types.getHexNumber()), new ValreiMapHexTiles(types));
/*     */     }
/*     */     
/*  67 */     this.fightsButton = new TextureButton("img.valrei.fights", 114, 28, 760, 530, "Valrei Fights", 0, 0);
/*     */     
/*  69 */     setInitialSize(926, 645, false);
/*  70 */     setSize(926, 645);
/*     */   }
/*     */ 
/*     */   
/*     */   public void load() {
/*  75 */     for (ValreiMapHexTiles tiles : this.mapHexTiles.values())
/*     */     {
/*  77 */       tiles.loadTexture();
/*     */     }
/*     */     
/*  80 */     this.map = ResourceTextureLoader.getNearestTextureNonScaling("map.valrei");
/*  81 */     this.fightsButton.loadTexture();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean hasCreatureWithId(long id) {
/*  86 */     if (this.creatureEntityList.get(Long.valueOf(id)) != null)
/*     */     {
/*  88 */       return true;
/*     */     }
/*     */     
/*  91 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addCreatureEntity(long id, int hexId, float bodyStr, float bodySta, float bodyCon, float mindLog, float mindSpe, float soulStr, float soulDep, String collectibleName, int numberOfCollectibles, int numberOfSourceTokens, long timeToNextMove, int targetHexId) {
/*  99 */     ValreiCreatureType creatureType = getValreiCreatureType(id);
/* 100 */     ValreiMapHexType hexType = getValreiHexType(hexId);
/* 101 */     ValreiMapHexTiles tile = this.mapHexTiles.get(Integer.valueOf(hexType.getHexNumber()));
/* 102 */     ValreiMapHexType targethexType = getValreiHexType(targetHexId);
/*     */ 
/*     */     
/* 105 */     ValreiCreatureStandard creature = new ValreiCreatureStandard(creatureType, hexType, bodyStr, bodySta, bodyCon, mindLog, mindSpe, soulStr, soulDep, timeToNextMove, targethexType.getName());
/* 106 */     creature.setCollectible(collectibleName, numberOfCollectibles);
/* 107 */     creature.setSourceToken(numberOfSourceTokens);
/*     */     
/* 109 */     this.creatureEntityList.put(Long.valueOf(creatureType.getId()), creature);
/*     */     
/* 111 */     if (tile != null)
/*     */     {
/* 113 */       tile.addEntity((ValreiEntity)creature);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addDemiGodEntity(long id, String demiGodName, int hexId, float bodyStr, float bodySta, float bodyCon, float mindLog, float mindSpe, float soulStr, float soulDep, String collectibleName, int numberOfCollectibles, int numberOfSourceTokens, long timeToNextMove, int targetHexId) {
/* 122 */     ValreiCreatureType creatureType = getValreiCreatureType(id);
/* 123 */     ValreiMapHexType hexType = getValreiHexType(hexId);
/* 124 */     ValreiMapHexTiles tile = this.mapHexTiles.get(Integer.valueOf(hexType.getHexNumber()));
/*     */ 
/*     */     
/* 127 */     ValreiCreatureDemigod demigod = new ValreiCreatureDemigod(demiGodName, hexType, bodyStr, bodySta, bodyCon, mindLog, mindSpe, soulStr, soulDep);
/* 128 */     demigod.setCollectible(collectibleName, numberOfCollectibles);
/* 129 */     demigod.setSourceToken(numberOfSourceTokens);
/*     */     
/* 131 */     this.creatureEntityList.put(Long.valueOf(creatureType.getId()), demigod);
/*     */     
/* 133 */     if (tile != null)
/*     */     {
/* 135 */       tile.addEntity((ValreiEntity)demigod);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addCustomDeityEntity(long id, String demiGodName, int hexId, float bodyStr, float bodySta, float bodyCon, float mindLog, float mindSpe, float soulStr, float soulDep, String collectibleName, int numberOfCollectibles, int numberOfSourceTokens, long timeToNextMove, int targetHexId) {
/* 143 */     ValreiMapHexType hexType = getValreiHexType(hexId);
/* 144 */     ValreiMapHexTiles tile = this.mapHexTiles.get(Integer.valueOf(hexType.getHexNumber()));
/* 145 */     ValreiMapHexType targethexType = getValreiHexType(targetHexId);
/*     */ 
/*     */     
/* 148 */     ValreiCreatureCustomDeity customDeity = new ValreiCreatureCustomDeity(demiGodName, hexType, bodyStr, bodySta, bodyCon, mindLog, mindSpe, soulStr, soulDep, timeToNextMove, targethexType.getName());
/* 149 */     customDeity.setCollectible(collectibleName, numberOfCollectibles);
/* 150 */     customDeity.setSourceToken(numberOfSourceTokens);
/*     */     
/* 152 */     this.creatureEntityList.put(Long.valueOf(id), customDeity);
/*     */     
/* 154 */     if (tile != null)
/*     */     {
/* 156 */       tile.addEntity((ValreiEntity)customDeity);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateCreatureEntity(long id, int moveToHexId, float bodyStr, float bodySta, float bodyCon, float mindLog, float mindSpe, float soulStr, float soulDep, String collectibleName, int numberOfCollectibles, int numberOfSourceTokens, long timeToNextMove, int targetHexId) {
/* 164 */     ValreiCreatureEntity creature = getValreiCreatureEntity(id);
/*     */     
/* 166 */     if (creature != null) {
/*     */ 
/*     */       
/* 169 */       removeEntityFromHex(creature.getMapHex().getHexNumber(), creature.getName());
/*     */ 
/*     */       
/* 172 */       ValreiMapHexTiles moveToTile = getMapHexTile(moveToHexId);
/*     */       
/* 174 */       if (moveToTile != null) {
/*     */         
/* 176 */         creature.setMapHex(getValreiHexType(moveToHexId));
/* 177 */         moveToTile.addEntity((ValreiEntity)creature);
/*     */       } 
/*     */       
/* 180 */       creature.setBodyStr(bodyStr);
/* 181 */       creature.setBodySta(bodySta);
/* 182 */       creature.setBodyCon(bodyCon);
/* 183 */       creature.setMindLog(mindLog);
/* 184 */       creature.setMindSpe(mindSpe);
/* 185 */       creature.setSoulStr(soulStr);
/* 186 */       creature.setSoulDep(soulDep);
/*     */       
/* 188 */       creature.setCollectible(collectibleName, numberOfCollectibles);
/* 189 */       creature.setSourceToken(numberOfSourceTokens);
/* 190 */       creature.setTimeToNextMove(timeToNextMove);
/* 191 */       creature.setTargethexTileName(getValreiHexType(targetHexId).getName());
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateCreatureTimeToMove(long id, long timeToNextMove) {
/* 197 */     ValreiCreatureEntity creature = getValreiCreatureEntity(id);
/*     */     
/* 199 */     if (creature != null)
/*     */     {
/* 201 */       creature.setTimeToNextMove(timeToNextMove);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void addCollectibleEntityToHex(int hexId, String collectibleName, String locationDescription) {
/* 207 */     ValreiMapHexType hexType = getValreiHexType(hexId);
/* 208 */     ValreiMapHexTiles tile = this.mapHexTiles.get(Integer.valueOf(hexType.getHexNumber()));
/*     */     
/* 210 */     if (tile != null) {
/*     */       
/* 212 */       ValreiCollectibleEntity collectible = new ValreiCollectibleEntity(collectibleName, hexType, locationDescription);
/* 213 */       tile.addEntity((ValreiEntity)collectible);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void addSourceTokenEntityToHex(int hexId, String locationDescription) {
/* 219 */     ValreiMapHexType hexType = getValreiHexType(hexId);
/* 220 */     ValreiMapHexTiles tile = this.mapHexTiles.get(Integer.valueOf(hexType.getHexNumber()));
/*     */     
/* 222 */     if (tile != null) {
/*     */       
/* 224 */       ValreiSourceTokenEntity sourceToken = new ValreiSourceTokenEntity(hexType, locationDescription);
/* 225 */       tile.addEntity((ValreiEntity)sourceToken);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void removeEntityFromHex(int hexId, String entityName) {
/* 231 */     ValreiMapHexTiles tile = this.mapHexTiles.get(Integer.valueOf(hexId));
/*     */     
/* 233 */     if (tile != null)
/*     */     {
/* 235 */       tile.remove(entityName);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void renderComponent(Queue queue, float alpha) {
/* 242 */     super.renderComponent(queue, alpha);
/*     */     
/* 244 */     renderBackground(queue);
/*     */     
/* 246 */     renderValreiMap(queue);
/*     */     
/* 248 */     this.fightsButton.gameTick(this.x, this.y);
/* 249 */     this.fightsButton.render(queue, false);
/*     */   }
/*     */ 
/*     */   
/*     */   private void renderBackground(Queue queue) {
/* 254 */     renderResourceTexture(queue, this.x + 3, this.y + 21, 920, 620, this.map);
/*     */   }
/*     */ 
/*     */   
/*     */   private void renderValreiMap(Queue queue) {
/* 259 */     for (ValreiMapHexTiles tiles : this.mapHexTiles.values()) {
/*     */       
/* 261 */       if (tiles.getHexType() != ValreiMapHexType.Error) {
/*     */         
/* 263 */         tiles.loadTexture();
/* 264 */         tiles.render(queue, this.x, this.y);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void leftPressed(int xMouse, int yMouse, int clickCount) {
/* 272 */     if (this.fightsButton.checkIfHovered(xMouse, yMouse))
/*     */     {
/* 274 */       this.fightsButton.setIsToggled(true);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void leftReleased(int xMouse, int yMouse) {
/* 281 */     if (this.fightsButton.checkIfHovered(xMouse, yMouse) && this.fightsButton.getIsToggled())
/*     */     {
/* 283 */       hud.toggleValreiFightListWindow();
/*     */     }
/*     */     
/* 286 */     this.fightsButton.setIsToggled(false);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void pick(PickData pickData, int xMouse, int yMouse) {
/* 293 */     for (ValreiMapHexTiles tiles : this.mapHexTiles.values())
/*     */     {
/* 295 */       tiles.resetPickingArea();
/*     */     }
/*     */ 
/*     */     
/* 299 */     for (ValreiMapHexTiles tiles : this.mapHexTiles.values()) {
/*     */ 
/*     */       
/* 302 */       if (tiles.pick(pickData, xMouse, yMouse)) {
/*     */         break;
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 308 */     this.fightsButton.pick(pickData, xMouse, yMouse);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void renderResourceTexture(Queue queue, int xPosition, int yPosition, int width1, int height1, ResourceTexture texture) {
/* 314 */     if (texture != null) {
/* 315 */       Renderer.texturedQuadAlphaBlend(queue, (Texture)texture, this.r, this.g, this.b, 1.0F, xPosition, yPosition, width1, height1, 0.0F, 0.0F, 1.0F, 1.0F);
/*     */     }
/*     */   }
/*     */   
/*     */   public ValreiMapHexType getValreiHexType(int id) {
/* 320 */     for (ValreiMapHexType valreiMapHexType : this.valreiMapHexList) {
/*     */       
/* 322 */       if (valreiMapHexType.getHexNumber() == id)
/*     */       {
/* 324 */         return valreiMapHexType;
/*     */       }
/*     */     } 
/*     */     
/* 328 */     return ValreiMapHexType.Error;
/*     */   }
/*     */ 
/*     */   
/*     */   public ValreiCreatureType getValreiCreatureType(long id) {
/* 333 */     for (ValreiCreatureType valreiCreatureType : this.creatureTypes) {
/*     */       
/* 335 */       if (valreiCreatureType.getId() == id)
/*     */       {
/* 337 */         return valreiCreatureType;
/*     */       }
/*     */     } 
/*     */     
/* 341 */     return ValreiCreatureType.Error;
/*     */   }
/*     */ 
/*     */   
/*     */   public ValreiCreatureEntity getValreiCreatureEntity(long id) {
/* 346 */     return this.creatureEntityList.get(Long.valueOf(id));
/*     */   }
/*     */ 
/*     */   
/*     */   public ValreiMapHexTiles getMapHexTile(int hexId) {
/* 351 */     return this.mapHexTiles.get(Integer.valueOf(hexId));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void closePressed() {
/* 357 */     hud.toggleComponent(this);
/*     */   }
/*     */ 
/*     */   
/*     */   public void reset() {
/* 362 */     for (ValreiMapHexTiles valreiMapHexTiles : this.mapHexTiles.values())
/*     */     {
/* 364 */       valreiMapHexTiles.clearEntityList();
/*     */     }
/*     */     
/* 367 */     this.creatureEntityList.clear();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\ValreiMap.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */