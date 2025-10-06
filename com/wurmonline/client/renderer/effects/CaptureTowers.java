/*     */ package com.wurmonline.client.renderer.effects;
/*     */ 
/*     */ import com.wurmonline.client.game.KingdomInfo;
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.client.renderer.cell.CellRenderable;
/*     */ import com.wurmonline.client.renderer.cell.GroundItemCellRenderable;
/*     */ import com.wurmonline.client.renderer.cell.ProjectileCellRenderable;
/*     */ import com.wurmonline.client.renderer.model.collada.StaticColladaModelData;
/*     */ import com.wurmonline.client.renderer.model.collada.importer.ColladaModel;
/*     */ import com.wurmonline.client.resources.textures.ResourceTextureLoader;
/*     */ import com.wurmonline.client.util.SecureStrings;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class CaptureTowers
/*     */   extends Effect
/*     */ {
/*     */   private final GroundItemCellRenderable towerItem;
/*     */   private final ProjectileCellRenderable flagModel;
/*     */   private float flagPositionX;
/*     */   private float flagPositionY;
/*     */   private float flagPositionH;
/*     */   private float flagRotation;
/*     */   private float targetFlagPercent;
/*     */   private float currentFlagPercent;
/*     */   private byte currentKingdom;
/*     */   private byte oldKingdom;
/*     */   private final float maxHeight;
/*     */   
/*     */   public CaptureTowers(World world, float currentFlagHeight, GroundItemCellRenderable tower, int layer) {
/*  32 */     super(world);
/*  33 */     this.towerItem = tower;
/*     */     
/*  35 */     if (this.towerItem != null) {
/*     */       
/*  37 */       this.flagPositionX = this.towerItem.getXPos();
/*  38 */       this.flagPositionY = this.towerItem.getYPos();
/*  39 */       this.flagPositionH = world.getNearTerrainBuffer().getInterpolatedHeight(this.towerItem.getXPos(), this.towerItem.getYPos());
/*  40 */       this.flagRotation = this.towerItem.getRot();
/*     */     } 
/*     */     
/*  43 */     this.currentFlagPercent = currentFlagHeight / 100.0F;
/*  44 */     this.targetFlagPercent = currentFlagHeight / 100.0F;
/*  45 */     this.currentKingdom = -1;
/*  46 */     this.oldKingdom = -1;
/*     */     
/*  48 */     this.maxHeight = 6.226F;
/*     */     
/*  50 */     this.flagModel = new ProjectileCellRenderable("flag", new SecureStrings("model.structure.captureflag"), this.flagPositionX, this.flagPositionH, this.flagPositionY, this.flagRotation, layer);
/*  51 */     world.getCellRenderer().addRenderable((CellRenderable)this.flagModel);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean gameTick() {
/*  57 */     float delta = 0.041666668F;
/*  58 */     updateFlagPercent(0.041666668F);
/*  59 */     updateFlagPosition();
/*  60 */     updateFlagTexture();
/*  61 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   private void updateFlagPercent(float alpha) {
/*  66 */     if (this.currentFlagPercent != this.targetFlagPercent) {
/*     */       
/*  68 */       if (this.currentFlagPercent > this.targetFlagPercent) {
/*     */         
/*  70 */         this.currentFlagPercent -= 0.03F * alpha;
/*     */ 
/*     */         
/*  73 */         if (this.currentFlagPercent < this.targetFlagPercent)
/*     */         {
/*  75 */           this.currentFlagPercent = this.targetFlagPercent;
/*     */         }
/*     */       }
/*  78 */       else if (this.currentFlagPercent < this.targetFlagPercent) {
/*     */         
/*  80 */         this.currentFlagPercent += 0.03F * alpha;
/*     */ 
/*     */         
/*  83 */         if (this.currentFlagPercent > this.targetFlagPercent)
/*     */         {
/*  85 */           this.currentFlagPercent = this.targetFlagPercent;
/*     */         }
/*     */       } 
/*     */       
/*  89 */       this.currentFlagPercent = Math.max(0.0F, this.currentFlagPercent);
/*  90 */       this.currentFlagPercent = Math.min(1.0F, this.currentFlagPercent);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void updateFlagPosition() {
/*  96 */     if (this.towerItem != null) {
/*     */       
/*  98 */       this.flagPositionX = this.towerItem.getXPos();
/*  99 */       this.flagPositionY = this.towerItem.getYPos();
/* 100 */       this.flagPositionH = this.towerItem.getHPos() + this.maxHeight * this.currentFlagPercent;
/* 101 */       this.flagRotation = this.towerItem.getRot();
/*     */     } 
/*     */     
/* 104 */     this.flagModel.setPosition(this.flagPositionX, this.flagPositionY, this.flagPositionH);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void updateFlagTexture() {
/* 110 */     if (this.currentKingdom != this.oldKingdom) {
/*     */       
/* 112 */       boolean didChangeTexture = setNewFlagTexture(getKingdomMappings(this.currentKingdom));
/*     */ 
/*     */       
/* 115 */       if (didChangeTexture)
/*     */       {
/* 117 */         this.oldKingdom = this.currentKingdom;
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private String getKingdomMappings(byte kingdom) {
/* 124 */     if (kingdom >= 0) {
/*     */       
/* 126 */       KingdomInfo kingdomInfo = (KingdomInfo)getWorld().getKingdomList().get(Byte.valueOf(kingdom));
/*     */       
/* 128 */       if (kingdomInfo != null)
/*     */       {
/* 130 */         return "texture.capturetower.flag." + kingdomInfo.getSuffix();
/*     */       }
/*     */     } 
/*     */     
/* 134 */     return "texture.capturetower.flag.jenn";
/*     */   }
/*     */ 
/*     */   
/*     */   private boolean setNewFlagTexture(String mappings) {
/* 139 */     boolean didChangeTexture = false;
/*     */     
/* 141 */     ColladaModel model = null;
/*     */     
/* 143 */     if (this.flagModel != null)
/*     */     {
/* 145 */       if (this.flagModel.getModelWrapper() != null)
/*     */       {
/* 147 */         if (this.flagModel.getModelWrapper().getModelData() != null)
/*     */         {
/* 149 */           if (this.flagModel.getModelWrapper().getModelData() instanceof StaticColladaModelData)
/*     */           {
/* 151 */             model = ((StaticColladaModelData)this.flagModel.getModelWrapper().getModelData()).getModel();
/*     */           }
/*     */         }
/*     */       }
/*     */     }
/*     */     
/* 157 */     if (model != null)
/*     */     {
/* 159 */       if (model.getGeometryArray() != null)
/*     */       {
/* 161 */         for (int i = 0; i < (model.getGeometryArray()).length; i++) {
/*     */           
/* 163 */           if (model.getGeometryArray()[i].getTriangleMeshArray() != null)
/*     */           {
/* 165 */             for (int j = 0; j < (model.getGeometryArray()[i].getTriangleMeshArray()).length; j++) {
/*     */               
/* 167 */               model.getGeometryArray()[i].getTriangleMeshArray()[j].setOverridedTexture(
/* 168 */                   ResourceTextureLoader.getTexture(mappings));
/*     */               
/* 170 */               didChangeTexture = true;
/*     */             } 
/*     */           }
/*     */         } 
/*     */       }
/*     */     }
/*     */     
/* 177 */     return didChangeTexture;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateTargetStatus(byte type, float status) {
/* 184 */     this.targetFlagPercent = status / 100.0F;
/* 185 */     this.currentKingdom = type;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void removed() {
/* 191 */     getWorld().getCellRenderer().removeRenderable((CellRenderable)this.flagModel, true);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\effects\CaptureTowers.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */