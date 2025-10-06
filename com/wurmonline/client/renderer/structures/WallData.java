/*      */ package com.wurmonline.client.renderer.structures;
/*      */ 
/*      */ import com.wurmonline.client.game.SeasonManager;
/*      */ import com.wurmonline.client.options.Options;
/*      */ import com.wurmonline.client.renderer.Color;
/*      */ import com.wurmonline.client.renderer.Material;
/*      */ import com.wurmonline.client.renderer.MaterialInstance;
/*      */ import com.wurmonline.client.renderer.Matrix;
/*      */ import com.wurmonline.client.renderer.ModelRenderMode;
/*      */ import com.wurmonline.client.renderer.PickData;
/*      */ import com.wurmonline.client.renderer.SubPickableUnit;
/*      */ import com.wurmonline.client.renderer.backend.Primitive;
/*      */ import com.wurmonline.client.renderer.backend.Queue;
/*      */ import com.wurmonline.client.renderer.backend.RenderState;
/*      */ import com.wurmonline.client.renderer.backend.VertexBuffer;
/*      */ import com.wurmonline.client.renderer.light.LightManager;
/*      */ import com.wurmonline.client.renderer.model.AnimationData;
/*      */ import com.wurmonline.client.renderer.model.ModelLoadListener;
/*      */ import com.wurmonline.client.renderer.model.ModelResourceLoader;
/*      */ import com.wurmonline.client.renderer.model.ModelResourceWrapper;
/*      */ import com.wurmonline.client.renderer.model.collada.ColladaAnimationHandler;
/*      */ import com.wurmonline.client.renderer.model.collada.animation.ColladaAnimation;
/*      */ import com.wurmonline.client.resources.textures.IconLoader;
/*      */ import com.wurmonline.client.resources.textures.ResourceTextureLoader;
/*      */ import com.wurmonline.client.resources.textures.Texture;
/*      */ import com.wurmonline.client.sound.MovableSoundSource;
/*      */ import com.wurmonline.client.timing.IFloat;
/*      */ import com.wurmonline.client.util.ColorPicker;
/*      */ import com.wurmonline.client.util.GLHelper;
/*      */ import com.wurmonline.math.Transform;
/*      */ import com.wurmonline.shared.constants.StructureConstantsEnum;
/*      */ import com.wurmonline.shared.constants.WallConstants;
/*      */ import java.nio.FloatBuffer;
/*      */ import java.util.List;
/*      */ import javax.vecmath.Matrix4f;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class WallData
/*      */   extends StructureData
/*      */   implements ModelLoadListener
/*      */ {
/*   55 */   private static final float[] SHEAR_MATRIX = new float[] { 1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F };
/*      */ 
/*      */   
/*      */   private final int xEnd;
/*      */ 
/*      */   
/*      */   private final int yEnd;
/*      */ 
/*      */   
/*      */   private float r;
/*      */ 
/*      */   
/*      */   private float g;
/*      */ 
/*      */   
/*      */   private float b;
/*      */ 
/*      */   
/*      */   private float a;
/*      */ 
/*      */   
/*      */   private Color wallColor;
/*      */ 
/*      */   
/*      */   private float groundHeight;
/*      */ 
/*      */   
/*      */   private float endGroundHeight;
/*      */ 
/*      */   
/*      */   private final byte dir;
/*      */ 
/*      */   
/*      */   private StructureConstantsEnum type;
/*      */ 
/*      */   
/*      */   private final boolean complete;
/*      */   
/*      */   private final boolean reversed;
/*      */   
/*      */   private final boolean overrideReverse;
/*      */   
/*      */   private final boolean isGate;
/*      */   
/*   99 */   private final float[] normal = new float[3];
/*      */ 
/*      */   
/*      */   private boolean open = false;
/*      */   
/*      */   private boolean mayPass = false;
/*      */   
/*  106 */   private final IFloat openness = new IFloat(0.0F);
/*      */   
/*      */   private float h1;
/*      */   
/*      */   private float h2;
/*      */   
/*      */   private float collisionHeight;
/*      */   
/*      */   private float collisionThickness;
/*      */   
/*      */   private String modelName;
/*      */   
/*      */   private ModelResourceWrapper model;
/*      */   
/*      */   private AnimationData openAnimation;
/*      */   
/*      */   private final Transform renderTransform;
/*      */   
/*      */   private final Matrix renderModelMatrix;
/*      */   
/*      */   private final RenderState renderState;
/*  127 */   private VertexBuffer billboardVertex = null;
/*  128 */   private Texture billboardTexture = null;
/*  129 */   private static MaterialInstance billboardMaterial = null;
/*  130 */   private static MaterialInstance billboardDeferredMaterial = null;
/*      */   private SeasonManager.Season lastSeason;
/*      */   boolean addToSynchQue;
/*      */   
/*      */   static
/*      */   {
/*  136 */     if (!Options.useGLSL.disabled()) {
/*      */       
/*  138 */       billboardMaterial = Material.load("material.mesh.static").instance();
/*  139 */       if (GLHelper.useDeferredShading())
/*      */       {
/*  141 */         billboardDeferredMaterial = Material.load("material.gbuffer.static").instance(); } 
/*      */     } 
/*      */   } public void initialize() { this.model.addLoadListener(this); } private void setupModel() { this.modelName = WallConstants.getModelName(this.type, getDamageState(), getRealHeight()); this.model = ModelResourceLoader.getModel(this.modelName); } public static boolean isAlwaysOpen(StructureConstantsEnum type) { if (type == StructureConstantsEnum.WALL_DOOR_ARCHED_PLAN || type == StructureConstantsEnum.WALL_DOOR_ARCHED_WOODEN || type == StructureConstantsEnum.WALL_DOOR_ARCHED_STONE_DECORATED || type == StructureConstantsEnum.WALL_DOOR_ARCHED_WOODEN_PLAN)
/*      */       return true;  return false; }
/*      */   public void updateModel() { this.model.removeLoadListener(this); setupModel(); this.model.addLoadListener(this); }
/*      */   private final void updateTransform() { float alpha = world.getTickFraction(); float xOfs = 0.0F; float yOfs = 0.0F; float directionAngle = (this.dir == 0) ? -180.0F : -90.0F; float fakeAnimationAngle = 0.0F; if (this.isGate && this.openAnimation == null)
/*      */       fakeAnimationAngle = this.openness.getValue(alpha) * 90.0F;  if (this.reversed) { if (!this.overrideReverse) {
/*      */         directionAngle += 180.0F; if (this.dir == 0) {
/*      */           xOfs += 4.0F;
/*      */         } else {
/*      */           yOfs += 4.0F;
/*      */         } 
/*      */       }  }
/*      */     else if (this.overrideReverse)
/*      */     { directionAngle += 180.0F; if (this.dir == 0) {
/*      */         xOfs += 4.0F;
/*      */       } else {
/*      */         yOfs += 4.0F;
/*      */       }  }
/*      */      this.renderTransform.translation.set(getXPos() + xOfs - world.getRenderOriginX(), getHPos(), getYPos() + yOfs - world.getRenderOriginY()); this.renderTransform.rotation.fromAngles(0.0F, (float)Math.toRadians(-(directionAngle + fakeAnimationAngle)), 0.0F); this.renderModelMatrix.fromTransform(this.renderTransform); }
/*      */   public void preparePick() {}
/*  162 */   public WallData(long id, int x, int y, int offset, byte dir, StructureConstantsEnum type, boolean reversed, byte layer, boolean overrideReverse) { super(id, x, y, offset, layer);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  763 */     this.addToSynchQue = false; this.dir = dir; this.type = type; this.complete = WallConstants.isBlocking(type); this.reversed = reversed; this.overrideReverse = overrideReverse; this.isGate = WallConstants.isGate(type); this.collisionHeight = WallConstants.getCollisionHeight(type); this.collisionThickness = WallConstants.getCollisionThickness(type); this.realHeight = offset; if (dir == 0) { this.xEnd = this.xTile + 1; this.yEnd = this.yTile; this.normal[0] = 0.0F; this.normal[1] = -1.0F; this.normal[2] = 0.0F; } else if (dir == 1 || dir == 2) { this.xEnd = this.xTile; this.yEnd = this.yTile + 1; this.normal[0] = 1.0F; this.normal[1] = 0.0F; this.normal[2] = 0.0F; } else { this.xEnd = this.xTile; this.yEnd = this.yTile; if (Options.logExtraErrors.value()) System.out.println(dir + " is not a wall direction!");  }  setupModel(); this.renderTransform = new Transform(); this.renderModelMatrix = new Matrix(); this.renderState = new RenderState(); this.renderState.alphatest = Primitive.TestFunc.GREATEREQUAL; this.renderState.alphaval = 0.7F; this.renderState.depthwrite = true; this.renderState.depthtest = Primitive.TestFunc.LESSEQUAL; if (GLHelper.useDeferredShading()) { this.renderState.blendmode = Primitive.BlendMode.OPAQUE; } else { this.renderState.blendmode = Primitive.BlendMode.ALPHABLEND; }  touch(); } public void gameTick() { float o = this.openness.getValue(); o = (float)(o + (this.open ? 0.05D : -0.05D)); if (o < 0.0F) o = 0.0F;  if (o > 1.0F) o = 1.0F;  this.openness.setValue(o); UpdateAnimationSound(o); } public void prepareRender() { if (!isStatic()) if (this.openAnimation != null) { float alpha = world.getTickFraction(); this.openAnimation.apply(this.openness.getValue(alpha)); }   updateTransform(); }
/*      */   private void UpdateAnimationSound(float timeInAnimation) { if (this.openAnimation != null) if (this.openAnimation instanceof ColladaAnimation) { float timeToUse; ColladaAnimation openColladaAnimation = (ColladaAnimation)this.openAnimation; if (timeInAnimation <= 0.0F) { openColladaAnimation.resetAnimationSounds(); } else if (timeInAnimation >= 1.0F) { openColladaAnimation.resetAnimationSounds(); }  if (this.soundSource == null) { this.soundSource = new MovableSoundSource(getXPos(), getYPos(), getHPos()); } else { this.soundSource.setPosition(getXPos(), getYPos(), getHPos()); }  if (this.open) { timeToUse = timeInAnimation; } else { timeToUse = 1.0F - timeInAnimation; }  if (timeToUse > 0.0F && timeToUse < 1.0F) openColladaAnimation.playAnimationSound(world, this.soundSource, timeInAnimation);  }   }
/*      */   public int getModels(List<ModelResourceWrapper> models, List<Matrix> matrix) { models.add(this.model); matrix.add(this.renderModelMatrix); return 1; }
/*      */   public void render(Queue queue) { if (this.addToSynchQue) if (this.model.isCollada()) { this.addToSynchQue = false; if (this.model.hasAnimation()) ColladaAnimationHandler.getInstance().addToSynchQue(this);  }   if (!this.isClose) { if (shouldRenderDistance()) renderDistant(queue, this.renderState, getRenderColor(), ModelRenderMode.RENDER_NORMAL);  } else { renderClose(queue, this.renderState, getRenderColor(), ModelRenderMode.RENDER_NORMAL); }  }
/*      */   protected void renderPlacing(Queue queue) { calculateCurrentLOD(this.model); if (!this.model.isLoaded()) return;  this.model.render(queue, this.renderModelMatrix, null, null, null, null, RenderState.RENDERSTATE_DEFAULT, ModelRenderMode.RENDER_WORLD_NORMALS, 0, 0.0F, this.currentLod); }
/*  768 */   public boolean wantNewModelCopy() { return false; }
/*      */   private void renderDistant(Queue queue, RenderState state, Color color, ModelRenderMode mode) { if (this.billboardVertex == null)
/*      */       return;  if ((mode == ModelRenderMode.RENDER_NORMAL && this.lastSeason != world.getSeasonManager().getSeason()) || this.billboardTexture == null)
/*      */       try {
/*      */         this.billboardTexture = (Texture)ResourceTextureLoader.getTexture(WallConstants.getTextureName(this.type).concat(world.getSeasonManager().getSeasonAppendix())); this.lastSeason = world.getSeasonManager().getSeason();
/*      */       } catch (Exception e) {
/*      */         return;
/*      */       }   MaterialInstance material = queue.isDeferred() ? billboardDeferredMaterial : billboardMaterial; Primitive p = queue.reservePrimitive(); p.copyStateFrom(state); p.type = Primitive.Type.TRIANGLESTRIP; p.num = 8; p.texture[0] = (mode != ModelRenderMode.RENDER_NORMAL) ? null : this.billboardTexture; p.lightManager = (LightManager)queue.getPrimaryLightManager(); p.numSecondaryLights = LightManager.getMaxSecondaryLights(p.lightManager, 0, p.program); if (material != null) {
/*      */       p.materialInstance = material; p.program = material.getProgram(); p.bindings = material.getProgramBindings(p.program);
/*      */     }  if (color != null) {
/*      */       p.r = color.r; p.g = color.g; p.b = color.b; p.a = color.a;
/*  779 */     }  p.vertex = this.billboardVertex; p.index = null; queue.queue(p, null); } public void modelLoaded(ModelResourceWrapper loadedModel) { this.model = loadedModel;
/*      */     
/*  781 */     this.openAnimation = this.model.getAnimation("open");
/*      */     
/*  783 */     if (this.cell != null)
/*      */     {
/*  785 */       this.cell.structureUpdated(this);
/*      */     }
/*  787 */     if (loadedModel.isCollada()) {
/*      */       
/*  789 */       if (loadedModel.hasAnimation())
/*      */       {
/*  791 */         if (this.cell == null) {
/*      */           
/*  793 */           this.addToSynchQue = true;
/*      */         }
/*      */         else {
/*      */           
/*  797 */           ColladaAnimationHandler.getInstance().addToSynchQue(this);
/*      */         } 
/*      */       }
/*      */       
/*  801 */       if (this.openAnimation != null)
/*      */       {
/*  803 */         this.openAnimation.addToModel();
/*      */       }
/*      */     } 
/*      */     
/*  807 */     checkForMaxLod(this.model); }
/*      */   private void renderClose(Queue queue, RenderState state, Color color, ModelRenderMode mode) { calculateCurrentLOD(this.model); if (!this.model.isLoaded()) return;  this.model.render(queue, this.renderModelMatrix, color, null, null, null, state, mode, 0, 0.0F, this.currentLod); }
/*      */   private void rebuildBillboard() { float billboardHeight; if (this.billboardVertex == null) this.billboardVertex = VertexBuffer.create(VertexBuffer.Usage.STRUCTURE, 10, true, false, true, false, false, 2, 0, false, true);  if (this.type == StructureConstantsEnum.FENCE_STONEWALL_HIGH || this.type == StructureConstantsEnum.FENCE_PALISADE) { billboardHeight = 5.0F; } else if (this.type == StructureConstantsEnum.FENCE_PALISADE_GATE) { billboardHeight = 6.0F; } else { billboardHeight = 4.0F; }  float hoffset = getRealHeight() / 10.0F; FloatBuffer vertex = this.billboardVertex.lock(); float ox = world.getRenderOriginX(), oy = world.getRenderOriginY(); vertex.put((this.xTile * 4) - ox); vertex.put(hoffset + this.h1); vertex.put((this.yTile * 4) - oy); vertex.put(this.normal[0]); vertex.put(this.normal[2]); vertex.put(this.normal[1]); vertex.put(0.0F); vertex.put(1.0F); vertex.put((this.xTile * 4) - ox); vertex.put(hoffset + this.h1 + billboardHeight); vertex.put((this.yTile * 4) - oy); vertex.put(this.normal[0]); vertex.put(this.normal[2]); vertex.put(this.normal[1]); vertex.put(0.0F); vertex.put(0.0F); vertex.put((this.xEnd * 4) - ox); vertex.put(hoffset + this.h2); vertex.put((this.yEnd * 4) - oy); vertex.put(this.normal[0]); vertex.put(this.normal[2]); vertex.put(this.normal[1]); vertex.put(1.0F); vertex.put(1.0F); vertex.put((this.xEnd * 4) - ox); vertex.put(hoffset + this.h2 + billboardHeight); vertex.put((this.yEnd * 4) - oy); vertex.put(this.normal[0]); vertex.put(this.normal[2]); vertex.put(this.normal[1]); vertex.put(1.0F); vertex.put(0.0F); vertex.put((this.xEnd * 4) - ox); vertex.put(hoffset + this.h2 + billboardHeight); vertex.put((this.yEnd * 4) - oy); vertex.put(this.normal[0]); vertex.put(this.normal[2]); vertex.put(this.normal[1]); vertex.put(1.0F); vertex.put(0.0F); vertex.put((this.xEnd * 4) - ox); vertex.put(hoffset + this.h2); vertex.put((this.yEnd * 4) - oy); vertex.put(-this.normal[0]); vertex.put(-this.normal[2]); vertex.put(-this.normal[1]); vertex.put(1.0F); vertex.put(1.0F); vertex.put((this.xEnd * 4) - ox); vertex.put(hoffset + this.h2); vertex.put((this.yEnd * 4) - oy); vertex.put(-this.normal[0]); vertex.put(-this.normal[2]); vertex.put(-this.normal[1]); vertex.put(1.0F); vertex.put(1.0F); vertex.put((this.xEnd * 4) - ox); vertex.put(hoffset + this.h2 + billboardHeight); vertex.put((this.yEnd * 4) - oy); vertex.put(-this.normal[0]); vertex.put(-this.normal[2]); vertex.put(-this.normal[1]); vertex.put(1.0F); vertex.put(0.0F); vertex.put((this.xTile * 4) - ox); vertex.put(hoffset + this.h1); vertex.put((this.yTile * 4) - oy); vertex.put(-this.normal[0]); vertex.put(-this.normal[2]); vertex.put(-this.normal[1]); vertex.put(0.0F); vertex.put(1.0F); vertex.put((this.xTile * 4) - ox); vertex.put(hoffset + this.h1 + billboardHeight); vertex.put((this.yTile * 4) - oy); vertex.put(-this.normal[0]); vertex.put(-this.normal[2]); vertex.put(-this.normal[1]); vertex.put(0.0F); vertex.put(0.0F); this.billboardVertex.unlock(); }
/*      */   private void enablePaint() {}
/*      */   public Matrix4f getSlopeMatrix() { float dist = 4.0F; Matrix4f mat = new Matrix4f(); mat.setIdentity(); float slope = (this.h2 - this.h1) / 4.0F; if (this.dir == 0) { mat.m10 = slope; } else { mat.m12 = slope; }  return mat; }
/*      */   public boolean isLoaded() { return this.model.isLoaded(); }
/*  813 */   public void touch() { this.h1 = this.terrainBuffer.getInterpolatedHeight((this.xTile * 4), (this.yTile * 4)); this.h2 = this.terrainBuffer.getInterpolatedHeight((this.xEnd * 4), (this.yEnd * 4)); int xMin = this.xTile; int yMin = this.yTile; float zMin = this.h1; int xMax = this.xTile; int yMax = this.yTile; float zMax = this.h1; if (this.xEnd < xMin) xMin = this.xEnd;  if (this.xEnd > xMax) xMax = this.xEnd;  if (this.yEnd < yMin) yMin = this.yEnd;  if (this.yEnd > yMax) yMax = this.yEnd;  if (this.h2 < zMin) zMin = this.h2;  if (this.h2 > zMax) zMax = this.h2;  float oldgh = this.groundHeight; this.groundHeight = this.terrainBuffer.getInterpolatedHeight((this.xTile * 4), (this.yTile * 4)); setPos((this.xTile * 4), this.groundHeight + this.realHeight / 10.0F, (this.yTile * 4)); float oldegh = this.endGroundHeight; this.endGroundHeight = this.terrainBuffer.getInterpolatedHeight((this.xEnd * 4), (this.yEnd * 4)); float minGroundHeight = Math.min(this.groundHeight, this.endGroundHeight); float maxGroundHeight = Math.max(this.groundHeight, this.endGroundHeight); getVolume().set((xMin - 0.25F) * 4.0F, minGroundHeight + this.heightOffset / 10.0F, (yMin - 0.25F) * 4.0F, (xMax + 0.25F) * 4.0F, maxGroundHeight + this.heightOffset / 10.0F + 4.0F + 1.0F, (yMax + 0.25F) * 4.0F); if (oldgh != this.groundHeight || oldegh != this.endGroundHeight) if (world.getCollisionManager().removeStructure(this)) world.getCollisionManager().addStructure(this);   if (!wantsGameTicks()) updateTransform();  rebuildBillboard(); } public void remove() { if (this.billboardVertex != null) this.billboardVertex.delete();  } public final boolean wantsGameTicks() { return this.isGate; } public final boolean isStatic() { return (!this.isGate && this.wallColor == null); } public String getHoverName() { return WallConstants.getName(this.type); } public void getHoverDescription(PickData pd) { pd.addDevText(this.model.getResourceUrl().toString(), world.getServerConnection().isDev()); pd.addDevText((this.model.getResourceUrl().toString().equalsIgnoreCase("internal:res/missingmodel/bag.xsi") ? "Missing: " : "Model: ") + this.modelName, world.getServerConnection().isDev()); pd.addDevText("gate: " + this.isGate + ", closed: " + this.open + ", rot: " + this.openness.getValue() + " dam: " + this.damageState); pd.addDevText("x,y = [" + this.xTile + ", " + this.yTile + "] distant=" + (!this.isClose ? 1 : 0) + " hOffs=" + this.realHeight); pd.addDevText("id: " + getId() + "  layer: " + getLayer()); pd.addDevText("LOD: " + this.currentLod); if (Options.SHOW_GRAPHICS_DEBUG) { addTexturepathToDevText(pd); pd.addDevText("Distance texture mapping: " + WallConstants.getTextureName(this.type).concat(world.getSeasonManager().getSeasonAppendix()), world.getServerConnection().isDev()); }  } public void pick(Queue queue, boolean rough) { if (!this.isClose)
/*      */     {
/*  815 */       if (!shouldRenderDistance()) {
/*      */         return;
/*      */       }
/*      */     }
/*      */ 
/*      */     
/*  821 */     if (rough) {
/*      */       
/*  823 */       if (shouldRenderDistance()) {
/*  824 */         renderDistant(queue, this.renderState, ColorPicker.colorCurrent(), ModelRenderMode.RENDER_SOLID);
/*      */       }
/*      */     } else {
/*      */       
/*  828 */       renderClose(queue, this.renderState, ColorPicker.colorCurrent(), ModelRenderMode.RENDER_SOLID);
/*      */     }  }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void renderShadow(Queue queue) {
/*  842 */     renderClose(queue, this.renderState, (Color)null, ModelRenderMode.RENDER_SHADOW);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void renderPicked(Queue queue, RenderState state, Color color) {
/*  849 */     renderClose(queue, state, color, ModelRenderMode.RENDER_SOLID);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setMayPass(boolean newMayPass) {
/*  860 */     this.mayPass = newMayPass;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean getMayPass() {
/*  865 */     return this.mayPass;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void setColor(float aR, float aG, float aB, float aA) {
/*  871 */     if (aA < 1.0F) {
/*  872 */       this.wallColor = null;
/*  873 */     } else if (this.wallColor == null) {
/*  874 */       this.wallColor = new Color(aR, aG, aB, aA);
/*      */     } else {
/*  876 */       this.wallColor.set(aR, aG, aB, aA);
/*      */     } 
/*      */   }
/*      */   
/*      */   public Color getRenderColor() {
/*  881 */     if (this.wallColor == null) {
/*  882 */       return Color.ONE;
/*      */     }
/*  884 */     float r = this.wallColor.r;
/*  885 */     float g = this.wallColor.g;
/*  886 */     float b = this.wallColor.b;
/*  887 */     float a = this.wallColor.a;
/*  888 */     if (r == g && r == b) {
/*      */       
/*  890 */       float aa = a * 0.4F;
/*  891 */       return new Color(r * aa + (1.0F - aa) * 0.5F, g * aa + (1.0F - aa) * 0.5F, b * aa + (1.0F - aa) * 0.5F, a);
/*      */     } 
/*      */ 
/*      */     
/*  895 */     float aFactor = ((1.0F - a) * 0.39F + 0.11F) * 2.0F;
/*  896 */     return new Color(r + aFactor, g + aFactor, b + aFactor, 1.0F);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void setOpen(boolean aOpen) {
/*  904 */     this.open = aOpen;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final boolean touches(float x, float y) {
/*  916 */     return ((x == this.xTile && y == this.yTile) || (x == this.xEnd && y == this.yEnd));
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean targetMatches(int targetMask) {
/*  922 */     return ((targetMask & 0x400) != 0);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public AnimationData getAnimation(String animationName) {
/*  928 */     if (getModelWrapper() != null)
/*  929 */       return getModelWrapper().getAnimation(animationName); 
/*  930 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public ModelResourceWrapper getModelWrapper() {
/*  939 */     return this.model;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<SubPickableUnit> getSubPickableUnitList() {
/*  946 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public int getTileXEnd() {
/*  952 */     return this.xEnd;
/*      */   }
/*      */ 
/*      */   
/*      */   public int getTileYEnd() {
/*  957 */     return this.yEnd;
/*      */   }
/*      */ 
/*      */   
/*      */   public byte getDir() {
/*  962 */     return this.dir;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isGate() {
/*  967 */     return this.isGate;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public StructureConstantsEnum getType() {
/*  973 */     return this.type;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isOpen() {
/*  978 */     return this.open;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isComplete() {
/*  983 */     return this.complete;
/*      */   }
/*      */ 
/*      */   
/*      */   public float getCollisionHeight() {
/*  988 */     return this.collisionHeight;
/*      */   }
/*      */ 
/*      */   
/*      */   public float getCollisionThickness() {
/*  993 */     return this.collisionThickness;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isReversed() {
/*  998 */     return this.overrideReverse ? (!this.reversed) : this.reversed;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Texture getIconTexture() {
/* 1004 */     return (Texture)IconLoader.getIcon(Short.valueOf((short)WallConstants.getIconId(this.type)));
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public short getIconId() {
/* 1010 */     return (short)WallConstants.getIconId(this.type);
/*      */   }
/*      */ 
/*      */   
/*      */   private boolean shouldRenderDistance() {
/* 1015 */     if (this.type == StructureConstantsEnum.WALL_RUBBLE || this.type == StructureConstantsEnum.FENCE_RUBBLE)
/*      */     {
/* 1017 */       return false;
/*      */     }
/*      */     
/* 1020 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public ModelResourceWrapper getModel() {
/* 1026 */     return this.model;
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\structures\WallData.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */