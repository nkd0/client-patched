/*     */ package com.wurmonline.client.renderer.structures;
/*     */ 
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.Color;
/*     */ import com.wurmonline.client.renderer.Matrix;
/*     */ import com.wurmonline.client.renderer.SubPickableUnit;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.backend.RenderState;
/*     */ import com.wurmonline.client.renderer.model.AnimationData;
/*     */ import com.wurmonline.client.renderer.model.ModelResourceWrapper;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ import com.wurmonline.mesh.Tiles;
/*     */ import com.wurmonline.shared.constants.BridgeConstants;
/*     */ import java.util.HashMap;
/*     */ import java.util.HashSet;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Set;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class BridgeData
/*     */   extends StructureData
/*     */ {
/*     */   private final class BridgeTile
/*     */   {
/*     */     final int iX;
/*     */     final int iY;
/*     */     boolean isWallCorner;
/*     */     int wallMask;
/*     */     
/*     */     BridgeTile(int aX, int aY) {
/*  47 */       this.iX = aX;
/*  48 */       this.iY = aY;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public int hashCode() {
/*  54 */       int prime = 31;
/*  55 */       int result = 1;
/*  56 */       result = 31 * result + getOuterType().hashCode();
/*  57 */       result = 31 * result + this.iX;
/*  58 */       result = 31 * result + this.iY;
/*  59 */       return result;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public boolean equals(Object obj) {
/*  65 */       if (this == obj)
/*  66 */         return true; 
/*  67 */       if (obj == null)
/*  68 */         return false; 
/*  69 */       if (!(obj instanceof BridgeTile))
/*  70 */         return false; 
/*  71 */       BridgeTile other = (BridgeTile)obj;
/*  72 */       if (!getOuterType().equals(other.getOuterType()))
/*  73 */         return false; 
/*  74 */       if (this.iX != other.iX)
/*  75 */         return false; 
/*  76 */       if (this.iY != other.iY)
/*  77 */         return false; 
/*  78 */       return true;
/*     */     }
/*     */ 
/*     */     
/*     */     private BridgeData getOuterType() {
/*  83 */       return BridgeData.this;
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*  88 */   private final Map<Long, BridgePartData> bridgeParts = new HashMap<>();
/*     */ 
/*     */   
/*  91 */   private final Set<BridgeTile> tiles = new HashSet<>();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private String name;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BridgeData(long aId, String aName, int aX, int aY, byte layer) {
/* 108 */     super(aId, aX, aY, 0, layer, true);
/* 109 */     this.name = aName;
/*     */   }
/*     */ 
/*     */   
/*     */   public final void setName(String name) {
/* 114 */     this.name = name;
/*     */   }
/*     */ 
/*     */   
/*     */   String getName() {
/* 119 */     return this.name;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getModels(List<ModelResourceWrapper> models, List<Matrix> matrix) {
/* 125 */     return 0;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void render(Queue queue) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void preparePick() {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean containsTile(int tx, int ty) {
/* 145 */     for (BridgeTile t : this.tiles) {
/*     */       
/* 147 */       if (t.iX == tx && t.iY == ty)
/*     */       {
/* 149 */         return true;
/*     */       }
/*     */     } 
/* 152 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isFinished() {
/* 158 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isStatic() {
/* 164 */     return true;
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
/*     */   public void touch() {
/* 180 */     getVolume().setEmpty();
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
/*     */   public void toggleTile(int aX, int aY) {
/* 200 */     BridgeTile tile = getTile(aX, aY);
/*     */     
/* 202 */     if (tile == null) {
/*     */       
/* 204 */       this.tiles.add(new BridgeTile(aX, aY));
/*     */     }
/*     */     else {
/*     */       
/* 208 */       this.tiles.remove(tile);
/*     */     } 
/*     */ 
/*     */     
/* 212 */     touch();
/*     */     
/* 214 */     this.cell.structureUpdated(this);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private BridgeTile getTile(int aX, int aY) {
/* 221 */     for (Iterator<BridgeTile> it = this.tiles.iterator(); it.hasNext(); ) {
/*     */       
/* 223 */       BridgeTile tile = it.next();
/* 224 */       if (tile.iX == aX && tile.iY == aY)
/* 225 */         return tile; 
/*     */     } 
/* 227 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   boolean isFree(int aX, int aY) {
/* 232 */     return (getTile(aX, aY) == null);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void setDamageState(long bridgePartId, byte newState) {
/* 243 */     StructureData bridgePart = this.bridgeParts.get(Long.valueOf(bridgePartId));
/* 244 */     if (bridgePart != null)
/*     */     {
/* 246 */       bridgePart.setDamageState(newState);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getHoverName() {
/* 253 */     return this.name;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void remove() {
/* 259 */     for (Iterator<BridgePartData> it = getBridgeParts().values().iterator(); it.hasNext(); ) {
/*     */       
/* 261 */       BridgePartData next = it.next();
/* 262 */       world.getCellRenderer().removeStructure(next);
/* 263 */       world.getCollisionManager().removeStructure(next);
/* 264 */       next.remove();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void pick(Queue queue, boolean rough) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void renderShadow(Queue queue) {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void renderPicked(Queue queue, RenderState state, Color color) {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean targetMatches(int targetMask) {
/* 289 */     return ((targetMask & 0x800) != 0);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public AnimationData getAnimation(String animationName) {
/* 295 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ModelResourceWrapper getModelWrapper() {
/* 304 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void addBridgePart(int x, int y, short bridgePartRealHeight, BridgeConstants.BridgeType bridgeType, BridgeConstants.BridgeMaterial bridgeMaterial, BridgeConstants.BridgeState bridgeState, byte dir, byte slope, byte roadType, byte layer) {
/* 310 */     long id = Tiles.getBridgePartId(x, y, bridgePartRealHeight, layer, (byte)0);
/*     */     
/* 312 */     BridgePartData oldBridgePart = getBridgeParts().remove(Long.valueOf(id));
/* 313 */     if (oldBridgePart != null) {
/*     */       
/* 315 */       world.getCollisionManager().removeStructure(oldBridgePart);
/* 316 */       world.getCellRenderer().removeStructure(oldBridgePart);
/* 317 */       oldBridgePart.setRemoveFromAnimationList(true);
/* 318 */       if (Options.logExtraErrors.value());
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 324 */     BridgePartData bridgePart = new BridgePartData(id, this, x, y, bridgePartRealHeight, bridgeType, bridgeMaterial, bridgeState, dir, slope, roadType, layer);
/*     */     
/* 326 */     bridgePart.initialize();
/* 327 */     getBridgeParts().put(Long.valueOf(id), bridgePart);
/* 328 */     world.getCellRenderer().addStructure(bridgePart);
/* 329 */     world.getCollisionManager().addStructure(bridgePart);
/*     */   }
/*     */ 
/*     */   
/*     */   public void removeBridgePart(int x, int y, short hOffset, byte layer) {
/* 334 */     long id = Tiles.getBridgePartId(x, y, hOffset, layer, (byte)0);
/*     */     
/* 336 */     if (getBridgeParts() != null && getBridgeParts().containsKey(Long.valueOf(id))) {
/*     */       
/* 338 */       BridgePartData bridgePart = getBridgeParts().get(Long.valueOf(id));
/* 339 */       getBridgeParts().remove(Long.valueOf(bridgePart.getId()));
/* 340 */       world.getCellRenderer().removeStructure(bridgePart);
/* 341 */       world.getCollisionManager().removeStructure(bridgePart);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<SubPickableUnit> getSubPickableUnitList() {
/* 349 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Map<Long, BridgePartData> getBridgeParts() {
/* 357 */     return this.bridgeParts;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Texture getIconTexture() {
/* 364 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public short getIconId() {
/* 371 */     return 0;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public ModelResourceWrapper getModel() {
/* 377 */     return null;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\structures\BridgeData.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */