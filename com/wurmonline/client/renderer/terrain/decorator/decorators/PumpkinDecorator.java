/*     */ package com.wurmonline.client.renderer.terrain.decorator.decorators;
/*     */ 
/*     */ import com.wurmonline.client.renderer.Matrix;
/*     */ import com.wurmonline.client.renderer.ModelRenderMode;
/*     */ import com.wurmonline.client.renderer.backend.Primitive;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.backend.RenderState;
/*     */ import com.wurmonline.client.renderer.model.ModelResourceLoader;
/*     */ import com.wurmonline.client.renderer.model.ModelResourceWrapper;
/*     */ import com.wurmonline.client.renderer.model.collada.importer.TriangleMesh;
/*     */ import com.wurmonline.client.renderer.terrain.decorator.DecoratorSprite;
/*     */ import com.wurmonline.mesh.FieldData;
/*     */ import com.wurmonline.mesh.Tiles;
/*     */ 
/*     */ 
/*     */ public class PumpkinDecorator
/*     */   extends TileDecorator
/*     */ {
/*  19 */   private final ModelResourceWrapper[] pumpkinModels = new ModelResourceWrapper[4];
/*  20 */   private final ModelResourceWrapper[] cabbageModels = new ModelResourceWrapper[4];
/*     */   
/*     */   private final RenderState renderState;
/*     */ 
/*     */   
/*     */   public PumpkinDecorator() {
/*  26 */     this.renderState = new RenderState();
/*  27 */     this.renderState.alphatest = Primitive.TestFunc.GREATER;
/*  28 */     this.renderState.alphaval = 0.5F;
/*     */   }
/*     */   
/*     */   public final void render(Queue queue) {
/*     */     int modelIndex;
/*     */     ModelResourceWrapper ageModel;
/*  34 */     Tiles.Tile tile = this.nearTerrainBuffer.getTileType(this.xTile, this.yTile);
/*  35 */     byte data = this.nearTerrainBuffer.getData(this.xTile, this.yTile);
/*  36 */     int age = FieldData.getAge(data);
/*  37 */     boolean fieldTended = FieldData.isTended(data);
/*  38 */     float scale = 1.0F;
/*     */     
/*  40 */     String model = "pumpkin";
/*  41 */     if (FieldData.getType(tile, data) == 15) {
/*  42 */       model = "cabbage";
/*     */     }
/*     */     
/*  45 */     switch (age) {
/*     */       
/*     */       case 0:
/*  48 */         scale -= 0.3F;
/*     */       
/*     */       case 1:
/*  51 */         scale -= 0.3F;
/*     */       
/*     */       case 2:
/*  54 */         modelIndex = 0;
/*     */         break;
/*     */       case 3:
/*  57 */         scale -= 0.5F;
/*     */       
/*     */       case 4:
/*  60 */         scale += 0.5F;
/*  61 */         modelIndex = 1;
/*     */         break;
/*     */       case 5:
/*  64 */         scale -= 0.1F;
/*     */       
/*     */       case 6:
/*  67 */         scale += 0.1F;
/*  68 */         modelIndex = 2;
/*     */         break;
/*     */       case 7:
/*  71 */         modelIndex = 3;
/*     */         break;
/*     */       default:
/*  74 */         modelIndex = 2;
/*     */         break;
/*     */     } 
/*     */     
/*  78 */     if (model.equalsIgnoreCase("cabbage")) {
/*     */       
/*  80 */       ageModel = this.cabbageModels[modelIndex];
/*  81 */       if (ageModel == null) {
/*     */ 
/*     */         
/*  84 */         this.cabbageModels[modelIndex] = ModelResourceLoader.getModel("model.terrain.farm." + model + (modelIndex + 1));
/*     */ 
/*     */         
/*     */         return;
/*     */       } 
/*     */     } else {
/*  90 */       ageModel = this.pumpkinModels[modelIndex];
/*  91 */       if (ageModel == null) {
/*     */ 
/*     */         
/*  94 */         this.pumpkinModels[modelIndex] = ModelResourceLoader.getModel("model.terrain.farm." + model + (modelIndex + 1));
/*     */         return;
/*     */       } 
/*     */     } 
/*  98 */     if (!ageModel.isLoaded()) {
/*     */       return;
/*     */     }
/*     */ 
/*     */     
/* 103 */     int maxX = (int)(random.nextFloat() * 1.5F) + 3;
/* 104 */     int maxY = (maxX == 4) ? 2 : 3;
/*     */     
/* 106 */     for (int i = 0; i < maxX; i++) {
/*     */       
/* 108 */       float xGap = 0.9F / maxX;
/* 109 */       float x = (this.xTile + xGap * i + xGap / 2.0F + 0.05F) * 4.0F;
/* 110 */       for (int j = 0; j < maxY; j++) {
/*     */         
/* 112 */         int iM = i + j * 5;
/* 113 */         float yGap = 0.8F / maxY;
/* 114 */         float y = (this.yTile + yGap * j + random.nextFloat() * yGap / 2.0F + 0.2F) * 4.0F;
/*     */         
/* 116 */         x = fieldTended ? x : (x + xGap * random.nextFloat());
/* 117 */         float h1 = this.nearTerrainBuffer.getInterpolatedHeight(x, y);
/* 118 */         float ry = 0.0F;
/* 119 */         float sx = scale;
/* 120 */         float sy = scale;
/* 121 */         float sz = scale;
/* 122 */         if (!fieldTended) {
/*     */           
/* 124 */           ry = (float)Math.toRadians((random.nextFloat() * 360.0F));
/* 125 */           sx += random.nextFloat() / 6.0F;
/* 126 */           sy += random.nextFloat() / 12.0F;
/* 127 */           sz += random.nextFloat() / 8.0F;
/*     */         } 
/*     */         
/* 130 */         Matrix tmpMatrix = Matrix.createIdentity();
/* 131 */         tmpMatrix.fromTranslationRotationAndNonUniformScale(x - this.world.getRenderOriginX(), h1 + 0.05F, y - this.world.getRenderOriginY(), 0.0F, ry, 0.0F, sx, sy, sz);
/* 132 */         ageModel.render(queue, tmpMatrix, null, null, null, null, this.renderState, ModelRenderMode.RENDER_NORMAL, 0, 1.0F, TriangleMesh.LODLevel.NONE);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void gameTick() {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getSpriteTextureName() {
/* 146 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int addSprites(DecoratorSprite[] sprites, int xTilePosition, int yTilePosition) {
/* 152 */     return 0;
/*     */   }
/*     */   
/*     */   public void frameTick() {}
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\terrain\decorator\decorators\PumpkinDecorator.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */