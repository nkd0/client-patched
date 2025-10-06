/*     */ package com.wurmonline.client.renderer;
/*     */ 
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.backend.RenderState;
/*     */ import com.wurmonline.client.renderer.cell.CellRenderable;
/*     */ import com.wurmonline.client.renderer.cell.GroundItemCellRenderable;
/*     */ import com.wurmonline.client.renderer.cell.WaystoneData;
/*     */ import com.wurmonline.client.renderer.model.ModelResourceWrapper;
/*     */ import com.wurmonline.client.renderer.model.collada.AbstractColladaModelData;
/*     */ import com.wurmonline.client.renderer.structures.BridgePartData;
/*     */ import com.wurmonline.client.renderer.structures.FloorData;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ import com.wurmonline.client.util.ColorPicker;
/*     */ import com.wurmonline.math.Transform;
/*     */ import com.wurmonline.mesh.Tiles;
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
/*     */ public class SubPickableUnit
/*     */   implements PickableUnit
/*     */ {
/*     */   private final World world;
/*     */   private final CellRenderable parentCellRenderable;
/*     */   private final ModelResourceWrapper parentModel;
/*     */   private final int heightOffset;
/*     */   private final String meshName;
/*     */   private final int direction;
/*  36 */   private RenderState renderStatePick = new RenderState();
/*  37 */   private Transform renderTransform = new Transform();
/*  38 */   private Matrix renderModelMatrix = new Matrix();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public SubPickableUnit(World world, CellRenderable parentCellRenderable, ModelResourceWrapper parentModel, String meshName, int direction, int heightOffset) {
/*  44 */     this.world = world;
/*  45 */     this.parentCellRenderable = parentCellRenderable;
/*  46 */     this.parentModel = parentModel;
/*  47 */     this.meshName = meshName;
/*  48 */     this.direction = direction;
/*  49 */     this.heightOffset = heightOffset;
/*  50 */     this.renderStatePick.depthOffset = -1.0F;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void getHoverDescription(PickData pd) {
/*  56 */     pd.addDevText(this.meshName + " dir : " + this.direction, this.world.getServerConnection().isDev());
/*  57 */     if (this.parentCellRenderable instanceof FloorData) {
/*     */       
/*  59 */       pd.addDevText("floor id: " + getId(), this.world.getServerConnection().isDev());
/*     */     }
/*  61 */     else if (this.parentCellRenderable instanceof GroundItemCellRenderable) {
/*     */       
/*  63 */       pd.addDevText("(waystone id: " + getId() + ")", this.world.getServerConnection().isDev());
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getHoverName() {
/*  70 */     if (this.parentCellRenderable instanceof FloorData) {
/*     */ 
/*     */ 
/*     */       
/*  74 */       if (this.meshName.contains("Border")) {
/*  75 */         return "Tile border";
/*     */       }
/*  77 */       return "Tile corner";
/*     */     } 
/*  79 */     if (this.parentCellRenderable instanceof GroundItemCellRenderable) {
/*     */       
/*  81 */       GroundItemCellRenderable groundItem = (GroundItemCellRenderable)this.parentCellRenderable;
/*  82 */       if (groundItem.getWaystoneData() != null) {
/*     */         
/*  84 */         WaystoneData wayData = groundItem.getWaystoneData();
/*     */         
/*  86 */         if (wayData.getRedGem(this.direction))
/*  87 */           return "Under Construction"; 
/*  88 */         if (wayData.getGreenGem(this.direction)) {
/*     */           
/*  90 */           int distance = wayData.getDistance(this.direction);
/*  91 */           String villageName = wayData.getVillage(this.direction);
/*  92 */           if (!villageName.equals(""))
/*  93 */             return villageName + " (" + distance + ")"; 
/*  94 */           return "Unknown";
/*     */         } 
/*     */       } 
/*     */     } 
/*  98 */     if (this.parentCellRenderable instanceof BridgePartData)
/*     */     {
/* 100 */       return "Tile corner";
/*     */     }
/* 102 */     return "";
/*     */   }
/*     */ 
/*     */   
/*     */   public ModelResourceWrapper getPickingModel() {
/* 107 */     if (this.parentCellRenderable instanceof FloorData)
/* 108 */       return this.world.getPickingForFloor(); 
/* 109 */     if (this.parentCellRenderable instanceof BridgePartData)
/* 110 */       return this.world.getPickingForBridge(); 
/* 111 */     return this.parentModel;
/*     */   }
/*     */ 
/*     */   
/*     */   public PickableUnit getParent() {
/* 116 */     return (PickableUnit)this.parentCellRenderable;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void preparePick() {
/* 122 */     ModelResourceWrapper model = getPickingModel();
/*     */     
/* 124 */     if (model == null) {
/*     */       return;
/*     */     }
/* 127 */     if (this.parentCellRenderable instanceof com.wurmonline.client.renderer.structures.StructureData)
/* 128 */       this.renderTransform.rotation.fromAngles(0.0F, (float)Math.toRadians(180.0D), 0.0F); 
/* 129 */     this.renderTransform.translation.set(this.parentCellRenderable.getXPos() - this.world.getRenderOriginX(), this.parentCellRenderable.getHPos(), this.parentCellRenderable.getYPos() - this.world.getRenderOriginY());
/* 130 */     this.renderModelMatrix.fromTransformAndScale(this.renderTransform, 1.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   public void render(Queue queue, RenderState renderState, Color color, ModelRenderMode mode) {
/* 135 */     ModelResourceWrapper model = getPickingModel();
/*     */     
/* 137 */     if (model == null) {
/*     */       return;
/*     */     }
/* 140 */     if (model.isLoaded())
/*     */     {
/* 142 */       if (model.getModelData() instanceof AbstractColladaModelData) {
/*     */         Matrix renderMatrix;
/*     */         
/* 145 */         if (this.parentCellRenderable instanceof BridgePartData) {
/* 146 */           renderMatrix = ((BridgePartData)this.parentCellRenderable).getRenderMatrix();
/*     */         } else {
/* 148 */           renderMatrix = this.renderModelMatrix;
/*     */         } 
/* 150 */         AbstractColladaModelData modelData = (AbstractColladaModelData)model.getModelData();
/* 151 */         modelData.renderSubMesh(queue, renderMatrix, color, null, null, null, renderState, mode, 0, this.meshName);
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void renderPicked(Queue queue, RenderState state, Color color) {
/* 159 */     render(queue, state, color, ModelRenderMode.RENDER_SOLID);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public long getId() {
/* 165 */     float x = this.parentCellRenderable.getXPos() / 4.0F;
/* 166 */     float y = this.parentCellRenderable.getYPos() / 4.0F;
/* 167 */     Tiles.TileBorderDirection borderDirection = Tiles.TileBorderDirection.DIR_DOWN;
/*     */     
/* 169 */     if (this.parentCellRenderable instanceof FloorData) {
/*     */       
/* 171 */       if (this.meshName.contains("Border")) {
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 176 */         if (this.direction == 0) {
/*     */           
/* 178 */           x += 0.0F;
/* 179 */           y += 0.0F;
/* 180 */           borderDirection = Tiles.TileBorderDirection.DIR_HORIZ;
/*     */         }
/* 182 */         else if (this.direction == 1) {
/*     */           
/* 184 */           x++;
/* 185 */           y += 0.0F;
/* 186 */           borderDirection = Tiles.TileBorderDirection.DIR_DOWN;
/*     */         }
/* 188 */         else if (this.direction == 2) {
/*     */           
/* 190 */           x += 0.0F;
/* 191 */           y++;
/* 192 */           borderDirection = Tiles.TileBorderDirection.DIR_HORIZ;
/*     */         }
/* 194 */         else if (this.direction == 3) {
/*     */           
/* 196 */           x += 0.0F;
/* 197 */           y += 0.0F;
/* 198 */           borderDirection = Tiles.TileBorderDirection.DIR_DOWN;
/*     */         } 
/* 200 */         int i = ((FloorData)this.parentCellRenderable).getLayer();
/* 201 */         return Tiles.getBorderId((int)x, (int)y, this.heightOffset, (byte)i, borderDirection.getCode());
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/* 206 */       if (this.direction == 0) {
/*     */         
/* 208 */         x += 0.0F;
/* 209 */         y += 0.0F;
/*     */       }
/* 211 */       else if (this.direction == 1) {
/*     */         
/* 213 */         x++;
/* 214 */         y += 0.0F;
/*     */       }
/* 216 */       else if (this.direction == 2) {
/*     */         
/* 218 */         x++;
/* 219 */         y++;
/*     */       }
/* 221 */       else if (this.direction == 3) {
/*     */         
/* 223 */         x += 0.0F;
/* 224 */         y++;
/*     */       } 
/* 226 */       int layer = ((FloorData)this.parentCellRenderable).getLayer();
/* 227 */       return Tiles.getTileCornerId((int)x, (int)y, this.heightOffset, (byte)layer);
/*     */     } 
/*     */     
/* 230 */     if (this.parentCellRenderable instanceof BridgePartData) {
/*     */ 
/*     */       
/* 233 */       if (this.direction == 0) {
/*     */         
/* 235 */         x += 0.0F;
/* 236 */         y += 0.0F;
/*     */       }
/* 238 */       else if (this.direction == 1) {
/*     */         
/* 240 */         x++;
/* 241 */         y += 0.0F;
/*     */       }
/* 243 */       else if (this.direction == 2) {
/*     */         
/* 245 */         x++;
/* 246 */         y++;
/*     */       }
/* 248 */       else if (this.direction == 3) {
/*     */         
/* 250 */         x += 0.0F;
/* 251 */         y++;
/*     */       } 
/*     */       
/* 254 */       BridgePartData bpd = this.world.getCellRenderer().getBridgePartAt((int)x, (int)y, this.parentCellRenderable.getLayer());
/* 255 */       if (bpd != null) {
/* 256 */         return Tiles.getBridgePartId((int)x, (int)y, bpd.getRealHeight(), (byte)this.parentCellRenderable.getLayer(), Tiles.TileBorderDirection.CORNER.getCode());
/*     */       }
/* 258 */       return this.parentCellRenderable.getId();
/*     */     } 
/* 260 */     if (this.parentCellRenderable instanceof GroundItemCellRenderable) {
/*     */       
/* 262 */       GroundItemCellRenderable groundItem = (GroundItemCellRenderable)this.parentCellRenderable;
/* 263 */       return groundItem.getId();
/*     */     } 
/* 265 */     return 0L;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Color getOutlineColor() {
/* 271 */     return OutlineColors.NEUTRAL;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void pick(Queue queue, boolean rough) {
/* 277 */     if (this.parentCellRenderable instanceof BridgePartData)
/*     */     {
/* 279 */       if (!((BridgePartData)this.parentCellRenderable).shouldPickCorner(this.direction))
/*     */         return; 
/*     */     }
/* 282 */     render(queue, this.renderStatePick, ColorPicker.colorCurrent(), ModelRenderMode.RENDER_SOLID);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean targetMatches(int targetMask) {
/* 289 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<SubPickableUnit> getSubPickableUnitList() {
/* 296 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Texture getIconTexture() {
/* 303 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public short getIconId() {
/* 309 */     return -1;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\SubPickableUnit.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */