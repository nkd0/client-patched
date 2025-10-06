/*     */ package com.wurmonline.client.renderer.structures;
/*     */ 
/*     */ import com.wurmonline.client.renderer.Color;
/*     */ import com.wurmonline.client.renderer.Matrix;
/*     */ import com.wurmonline.client.renderer.ModelRenderMode;
/*     */ import com.wurmonline.client.renderer.SubPickableUnit;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.backend.RenderState;
/*     */ import com.wurmonline.client.renderer.model.AnimationData;
/*     */ import com.wurmonline.client.renderer.model.ModelLoadListener;
/*     */ import com.wurmonline.client.renderer.model.ModelResourceLoader;
/*     */ import com.wurmonline.client.renderer.model.ModelResourceWrapper;
/*     */ import com.wurmonline.client.renderer.model.collada.ColladaAnimationHandler;
/*     */ import com.wurmonline.client.renderer.model.collada.animation.ColladaAnimation;
/*     */ import com.wurmonline.client.renderer.model.collada.importer.TriangleMesh;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ import com.wurmonline.client.sound.MovableSoundSource;
/*     */ import com.wurmonline.client.timing.IFloat;
/*     */ import com.wurmonline.client.util.ColorPicker;
/*     */ import com.wurmonline.mesh.Tiles;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class MineDoorData
/*     */   extends StructureData
/*     */   implements ModelLoadListener
/*     */ {
/*     */   private int xTile;
/*     */   private int yTile;
/*     */   private final byte doorTile;
/*  34 */   private int dir = -1;
/*     */   
/*     */   private String modelName;
/*     */   
/*     */   private ModelResourceWrapper model;
/*     */   
/*     */   private AnimationData openAnimation;
/*     */   
/*     */   private Matrix renderModelMatrix;
/*     */   
/*     */   private boolean open = false;
/*     */   
/*  46 */   private final IFloat openness = new IFloat(0.0F);
/*     */   
/*  48 */   public static ArrayList<MineDoorData> doors = new ArrayList<>();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  54 */   private static final RenderState state = new RenderState(); static {
/*  55 */     state.depthOffset = -10.0F;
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
/*     */   boolean addToSynchQue;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getMapping() {
/*  80 */     switch (this.doorTile) {
/*     */       
/*     */       case 25:
/*  83 */         return "model.minedoor.wood";
/*     */       case 29:
/*  85 */         return "model.minedoor.steel";
/*     */       case 27:
/*  87 */         return "model.minedoor.gold";
/*     */       case 28:
/*  89 */         return "model.minedoor.silver";
/*     */     } 
/*  91 */     return "model.minedoor.wood";
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean doorExists(int xtile, int ytile) {
/*  97 */     return (getDoor(xtile, ytile) != null);
/*     */   }
/*     */ 
/*     */   
/*     */   public static MineDoorData getDoor(int xtile, int ytile) {
/* 102 */     for (MineDoorData door : doors) {
/*     */       
/* 104 */       if (door.xTile == xtile && door.yTile == ytile)
/* 105 */         return door; 
/*     */     } 
/* 107 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean targetMatches(int targetMask) {
/* 113 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public List<SubPickableUnit> getSubPickableUnitList() {
/* 119 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Texture getIconTexture() {
/* 126 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public short getIconId() {
/* 133 */     return 0;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void preparePick() {}
/*     */ 
/*     */ 
/*     */   
/*     */   public final boolean shouldRender() {
/* 144 */     return (this.dir > -1 && world
/* 145 */       .getWorldRenderer().getTerrainRenderer().getLodForTile(this.xTile, this.yTile).getDetail() < 7 && 
/* 146 */       Tiles.isVisibleMineDoor(this.doorTile));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void render(Queue queue) {
/* 152 */     if (this.addToSynchQue)
/*     */     {
/* 154 */       if (this.model.isCollada()) {
/*     */         
/* 156 */         this.addToSynchQue = false;
/* 157 */         if (this.model.hasAnimation())
/*     */         {
/* 159 */           ColladaAnimationHandler.getInstance().addToSynchQue(this);
/*     */         }
/*     */       } 
/*     */     }
/*     */     
/* 164 */     renderClose(queue, state, Color.WHITE, ModelRenderMode.RENDER_NORMAL);
/*     */   }
/*     */ 
/*     */   
/*     */   public void renderClose(Queue queue, RenderState state, Color color, ModelRenderMode mode) {
/* 169 */     if (!this.model.isLoaded()) {
/*     */       return;
/*     */     }
/* 172 */     if (shouldRender()) {
/* 173 */       this.model.render(queue, this.renderModelMatrix, color, null, null, null, state, mode, 0, 0.0F, TriangleMesh.LODLevel.NONE);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void renderPicked(Queue queue, RenderState state, Color color) {
/* 179 */     renderClose(queue, state, color, ModelRenderMode.RENDER_SOLID);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void pick(Queue queue, boolean rough) {
/* 185 */     if (!this.isClose) {
/*     */       return;
/*     */     }
/*     */ 
/*     */     
/* 190 */     renderClose(queue, RenderState.RENDERSTATE_DEFAULT, ColorPicker.colorCurrent(), ModelRenderMode.RENDER_SOLID);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void prepareRender() {
/* 196 */     if (this.openAnimation != null) {
/*     */       
/* 198 */       float alpha = world.getTickFraction();
/* 199 */       this.openAnimation.apply(this.openness.getValue(alpha));
/*     */     } 
/*     */     
/* 202 */     updateTransform();
/*     */   }
/*     */   
/*     */   public void updateTransform() {
/*     */     float offX, offY, h1, h2;
/* 207 */     this.dir = world.getCaveBuffer().getCaveEntranceBorder(this.xTile, this.yTile);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 213 */     switch (this.dir) {
/*     */       
/*     */       case 0:
/* 216 */         h1 = world.getNearTerrainBuffer().getHeight(this.xTile + 1, this.yTile + 1);
/* 217 */         h2 = world.getNearTerrainBuffer().getHeight(this.xTile + 1, this.yTile);
/* 218 */         offX = 2.0F;
/* 219 */         offY = 4.0F;
/*     */         break;
/*     */       case 1:
/* 222 */         h1 = world.getNearTerrainBuffer().getHeight(this.xTile + 1, this.yTile);
/* 223 */         h2 = world.getNearTerrainBuffer().getHeight(this.xTile, this.yTile + 1);
/* 224 */         offX = 4.0F;
/* 225 */         offY = 2.0F;
/*     */         break;
/*     */       case 2:
/* 228 */         h1 = world.getNearTerrainBuffer().getHeight(this.xTile, this.yTile);
/* 229 */         h2 = world.getNearTerrainBuffer().getHeight(this.xTile, this.yTile + 1);
/* 230 */         offX = 2.0F;
/* 231 */         offY = 0.0F;
/*     */         break;
/*     */       case 3:
/* 234 */         h1 = world.getNearTerrainBuffer().getHeight(this.xTile, this.yTile);
/* 235 */         h2 = world.getNearTerrainBuffer().getHeight(this.xTile + 1, this.yTile);
/* 236 */         offX = 0.0F;
/* 237 */         offY = 2.0F;
/*     */         break;
/*     */       default:
/* 240 */         h1 = world.getNearTerrainBuffer().getHeight(this.xTile, this.yTile);
/* 241 */         h2 = world.getNearTerrainBuffer().getHeight(this.xTile, this.yTile);
/* 242 */         offX = 0.0F;
/* 243 */         offY = 0.0F;
/* 244 */         this.dir = -1;
/*     */         break;
/*     */     } 
/* 247 */     setPos((this.xTile * 4), h1, (this.yTile * 4));
/* 248 */     float angle = (float)Math.atan2((h2 - h1), 4.0D) - 1.5707964F;
/* 249 */     float scale = (float)Math.sqrt(((h2 - h1) * (h2 - h1) + 16.0F)) / 4.0F;
/* 250 */     float yRot = (float)Math.toRadians((this.dir * 90));
/* 251 */     this.renderModelMatrix.fromTranslationRotationAndNonUniformScale(offX + (this.xTile * 4) - world.getRenderOriginX(), h1, offY + (this.yTile * 4) - world.getRenderOriginY(), angle, yRot, 0.0F, 1.0F, scale, 1.0F);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void gameTick() {
/* 257 */     float o = this.openness.getValue();
/*     */     
/* 259 */     o = (float)(o + (this.open ? 0.05D : -0.05D));
/* 260 */     if (o < 0.0F)
/* 261 */       o = 0.0F; 
/* 262 */     if (o > 1.0F) {
/* 263 */       o = 1.0F;
/*     */     }
/* 265 */     this.openness.setValue(o);
/*     */     
/* 267 */     UpdateAnimationSound(o);
/*     */   }
/*     */ 
/*     */   
/*     */   private void UpdateAnimationSound(float timeInAnimation) {
/* 272 */     if (this.openAnimation != null)
/*     */     {
/* 274 */       if (this.openAnimation instanceof ColladaAnimation) {
/*     */         float timeToUse;
/* 276 */         ColladaAnimation openColladaAnimation = (ColladaAnimation)this.openAnimation;
/*     */         
/* 278 */         if (timeInAnimation <= 0.0F) {
/*     */           
/* 280 */           openColladaAnimation.resetAnimationSounds();
/*     */         }
/* 282 */         else if (timeInAnimation >= 1.0F) {
/*     */           
/* 284 */           openColladaAnimation.resetAnimationSounds();
/*     */         } 
/*     */         
/* 287 */         if (this.soundSource == null) {
/*     */           
/* 289 */           this.soundSource = new MovableSoundSource(getXPos(), getYPos(), getHPos());
/*     */         }
/*     */         else {
/*     */           
/* 293 */           this.soundSource.setPosition(getXPos(), getYPos(), getHPos());
/*     */         } 
/*     */ 
/*     */ 
/*     */         
/* 298 */         if (this.open) {
/*     */ 
/*     */           
/* 301 */           timeToUse = timeInAnimation;
/*     */         
/*     */         }
/*     */         else {
/*     */           
/* 306 */           timeToUse = 1.0F - timeInAnimation;
/*     */         } 
/*     */         
/* 309 */         if (timeToUse > 0.0F && timeToUse < 1.0F)
/*     */         {
/* 311 */           openColladaAnimation.playAnimationSound(world, this.soundSource, timeInAnimation);
/*     */         }
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public final boolean isFullyClosed() {
/* 319 */     return (this.openness.getValue() == 0.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   public final void setOpen(boolean open) {
/* 324 */     this.open = open;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void remove() {
/* 330 */     doors.remove(this);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void touch() {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isStatic() {
/* 345 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ModelResourceWrapper getModel() {
/* 352 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getModels(List<ModelResourceWrapper> models, List<Matrix> matrix) {
/* 359 */     return 0;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getHoverName() {
/* 365 */     return "Mine door";
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public AnimationData getAnimation(String name) {
/* 372 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public ModelResourceWrapper getModelWrapper() {
/* 378 */     return this.model;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean wantNewModelCopy() {
/* 389 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean wantsGameTicks() {
/* 395 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void modelLoaded(ModelResourceWrapper loadedModel) {
/* 401 */     this.model = loadedModel;
/*     */     
/* 403 */     this.openAnimation = this.model.getAnimation("open");
/* 404 */     if (loadedModel.isCollada()) {
/*     */       
/* 406 */       if (loadedModel.hasAnimation())
/*     */       {
/* 408 */         if (this.cell == null) {
/*     */           
/* 410 */           this.addToSynchQue = true;
/*     */         }
/*     */         else {
/*     */           
/* 414 */           ColladaAnimationHandler.getInstance().addToSynchQue(this);
/*     */         } 
/*     */       }
/*     */       
/* 418 */       if (this.openAnimation != null)
/*     */       {
/* 420 */         this.openAnimation.addToModel();
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public MineDoorData(long id, int x, int y, byte doorTile) {
/*     */     super(id, x, y, 0, (byte)0);
/*     */     this.addToSynchQue = false;
/*     */     this.xTile = x;
/*     */     this.yTile = y;
/*     */     this.doorTile = doorTile;
/*     */     this.modelName = getMapping();
/*     */     this.model = ModelResourceLoader.getModel(this.modelName);
/*     */     this.model.addLoadListener(this);
/*     */     this.renderModelMatrix = new Matrix();
/*     */     getVolume().set((x * 4), 0.0F, (y * 4), (x * 4 + 4), 99999.0F, (y * 4 + 4));
/*     */     doors.add(this);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\structures\MineDoorData.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */