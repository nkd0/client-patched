/*    */ package com.wurmonline.client.renderer.terrain.decorator.decorators;
/*    */ 
/*    */ import com.wurmonline.client.renderer.Color;
/*    */ import com.wurmonline.client.renderer.Matrix;
/*    */ import com.wurmonline.client.renderer.ModelRenderMode;
/*    */ import com.wurmonline.client.renderer.backend.Queue;
/*    */ import com.wurmonline.client.renderer.backend.RenderState;
/*    */ import com.wurmonline.client.renderer.model.ModelResourceLoader;
/*    */ import com.wurmonline.client.renderer.model.ModelResourceWrapper;
/*    */ import com.wurmonline.client.renderer.model.collada.importer.TriangleMesh;
/*    */ import com.wurmonline.client.renderer.terrain.decorator.DecoratorSprite;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ class DirtDecorator
/*    */   extends TileDecorator
/*    */ {
/* 20 */   private final ModelResourceWrapper[] rockModels = new ModelResourceWrapper[3];
/*    */   
/* 22 */   private static final List<Matrix> modelMatrix = new ArrayList<>();
/* 23 */   private static int matrixCount = 0;
/*    */   
/* 25 */   private final Color modelColor = new Color();
/*    */ 
/*    */   
/*    */   public DirtDecorator() {
/* 29 */     this.rockModels[0] = ModelResourceLoader.getModel("model.terrain.decoration.rock1");
/* 30 */     this.rockModels[1] = ModelResourceLoader.getModel("model.terrain.decoration.rock2");
/* 31 */     this.rockModels[2] = ModelResourceLoader.getModel("model.terrain.decoration.rock3");
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public final void render(Queue queue) {
/* 37 */     ModelResourceWrapper rock = this.rockModels[random.nextInt(3)];
/* 38 */     if (!rock.isLoaded()) {
/*    */       return;
/*    */     }
/*    */ 
/*    */     
/* 43 */     int count = random.nextInt(60);
/* 44 */     if (count >= 5)
/*    */       return; 
/* 46 */     count = (count == 0) ? 2 : 1;
/*    */     
/* 48 */     for (int i = 0; i < count; i++) {
/*    */       
/* 50 */       float x = (this.xTile + random.nextFloat()) * 4.0F;
/* 51 */       float y = (this.yTile + random.nextFloat()) * 4.0F;
/*    */       
/* 53 */       float s = (random.nextFloat() * 2.0F + 1.3F) / 2.0F;
/* 54 */       float h1 = this.nearTerrainBuffer.getInterpolatedHeight(x, y);
/* 55 */       float br = random.nextFloat() * 0.3F + 0.5F;
/*    */       
/* 57 */       Matrix model = (matrixCount < modelMatrix.size()) ? modelMatrix.get(matrixCount) : null;
/* 58 */       if (model == null) {
/*    */         
/* 60 */         model = new Matrix();
/* 61 */         modelMatrix.add(model);
/*    */       } 
/* 63 */       matrixCount++;
/*    */       
/* 65 */       model.fromTranslationRotationAndNonUniformScale(x - this.world.getRenderOriginX(), h1 - s * 0.16F, y - this.world.getRenderOriginY(), 
/* 66 */           (float)Math.toRadians((random.nextFloat() * 360.0F)), 0.0F, (float)Math.toRadians((random.nextFloat() * 360.0F)), s + random
/* 67 */           .nextFloat() * 0.2F, s + random.nextFloat() * 0.2F, s + random.nextFloat() * 0.2F);
/* 68 */       this.modelColor.set(br + random.nextFloat() * 0.1F, br + random.nextFloat() * 0.1F, br + random.nextFloat() * 0.1F, 1.0F);
/* 69 */       rock.render(queue, model, this.modelColor, null, null, null, RenderState.RENDERSTATE_DEFAULT, ModelRenderMode.RENDER_NORMAL, 0, 1.0F, TriangleMesh.LODLevel.NONE);
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void frameTick() {
/* 76 */     matrixCount = 0;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void gameTick() {}
/*    */ 
/*    */ 
/*    */   
/*    */   public String getSpriteTextureName() {
/* 87 */     return null;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public int addSprites(DecoratorSprite[] sprites, int xTilePosition, int yTilePosition) {
/* 93 */     return 0;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\terrain\decorator\decorators\DirtDecorator.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */