/*     */ package com.wurmonline.client.renderer.structures;
/*     */ 
/*     */ import com.wurmonline.client.game.IDataBuffer;
/*     */ import com.wurmonline.client.renderer.Frustum;
/*     */ import com.wurmonline.client.renderer.Matrix;
/*     */ import com.wurmonline.client.renderer.cell.CellRenderable;
/*     */ import com.wurmonline.client.renderer.model.ModelResourceWrapper;
/*     */ import com.wurmonline.client.renderer.model.collada.importer.TriangleMesh;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public abstract class StructureData
/*     */   extends CellRenderable
/*     */ {
/*     */   public static final byte NORTH_BORDER = 0;
/*     */   public static final byte WEST_BORDER_HOUSE = 1;
/*     */   public static final byte WEST_BORDER_FENCE = 2;
/*     */   public static final float DAMAGE_STATE_DIVIDER = 60.0F;
/*     */   final IDataBuffer terrainBuffer;
/*     */   final int xTile;
/*     */   final int yTile;
/*  31 */   int realHeight = 0;
/*     */   
/*  33 */   int heightOffset = 0;
/*     */   
/*     */   private final long id;
/*     */   
/*     */   protected boolean isClose = false;
/*     */   
/*  39 */   private short layer = 0;
/*  40 */   protected byte damageState = 0;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   StructureData(long id, int x, int y, int heightOffset, byte aLayer) {
/*  53 */     if (aLayer == 0) {
/*  54 */       this.terrainBuffer = (IDataBuffer)world.getNearTerrainBuffer();
/*     */     } else {
/*  56 */       this.terrainBuffer = (IDataBuffer)world.getCaveBuffer();
/*  57 */     }  this.xTile = x;
/*  58 */     this.yTile = y;
/*  59 */     this.heightOffset = heightOffset;
/*  60 */     this.id = id;
/*  61 */     this.layer = (short)aLayer;
/*  62 */     float groundHeight = this.terrainBuffer.getInterpolatedHeight((this.xTile * 4), (this.yTile * 4));
/*  63 */     setPos((x * 4), groundHeight + heightOffset / 10.0F, (y * 4));
/*     */     
/*  65 */     this.currentLod = TriangleMesh.LODLevel.NONE;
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
/*     */   StructureData(long id, int x, int y, int realHeight, byte aLayer, boolean isBridge) {
/*  80 */     if (aLayer == 0) {
/*  81 */       this.terrainBuffer = (IDataBuffer)world.getNearTerrainBuffer();
/*     */     } else {
/*  83 */       this.terrainBuffer = (IDataBuffer)world.getCaveBuffer();
/*  84 */     }  this.xTile = x;
/*  85 */     this.yTile = y;
/*  86 */     this.realHeight = realHeight;
/*  87 */     this.id = id;
/*  88 */     this.layer = (short)aLayer;
/*  89 */     float groundHeight = this.terrainBuffer.getInterpolatedHeight((this.xTile * 4), (this.yTile * 4));
/*  90 */     this.heightOffset = realHeight - (int)(groundHeight * 10.0F);
/*     */     
/*  92 */     setPos((x * 4), realHeight / 10.0F, (y * 4));
/*     */     
/*  94 */     this.currentLod = TriangleMesh.LODLevel.NONE;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final long getId() {
/* 100 */     return this.id;
/*     */   }
/*     */ 
/*     */   
/*     */   public final void setClose(boolean isClose) {
/* 105 */     this.isClose = isClose;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public abstract void remove();
/*     */ 
/*     */   
/*     */   public abstract void touch();
/*     */ 
/*     */   
/*     */   public void updated() {
/* 117 */     touch();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final boolean isVisible(Frustum frustum) {
/* 123 */     boolean visible = getVolume().isVisible(frustum);
/* 124 */     if (frustum.controlVisible)
/* 125 */       setWasVisible(visible); 
/* 126 */     return visible;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public abstract boolean isStatic();
/*     */ 
/*     */   
/*     */   public final int getLayer() {
/* 135 */     return this.layer;
/*     */   }
/*     */ 
/*     */   
/*     */   public final byte getDamageState() {
/* 140 */     return this.damageState;
/*     */   }
/*     */ 
/*     */   
/*     */   public final void setDamageState(byte newState) {
/* 145 */     this.damageState = newState;
/* 146 */     updateModel();
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateModel() {}
/*     */ 
/*     */   
/*     */   public abstract ModelResourceWrapper getModel();
/*     */ 
/*     */   
/*     */   public abstract int getModels(List<ModelResourceWrapper> paramList, List<Matrix> paramList1);
/*     */   
/*     */   public int getRealHeight() {
/* 159 */     return this.realHeight;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getHeightOffset() {
/* 164 */     return this.heightOffset;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getTileX() {
/* 169 */     return this.xTile;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getTileY() {
/* 174 */     return this.yTile;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\structures\StructureData.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */