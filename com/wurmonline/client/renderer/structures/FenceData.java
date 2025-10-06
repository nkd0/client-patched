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
/*      */ import com.wurmonline.client.renderer.effects.CustomParticleEffect;
/*      */ import com.wurmonline.client.renderer.effects.CustomParticleEffectInfo;
/*      */ import com.wurmonline.client.renderer.effects.CustomParticleEffectXml;
/*      */ import com.wurmonline.client.renderer.effects.Effect;
/*      */ import com.wurmonline.client.renderer.model.AnimationData;
/*      */ import com.wurmonline.client.renderer.model.ModelLoadListener;
/*      */ import com.wurmonline.client.renderer.model.ModelResourceLoader;
/*      */ import com.wurmonline.client.renderer.model.ModelResourceWrapper;
/*      */ import com.wurmonline.client.renderer.model.collada.ColladaAnimationHandler;
/*      */ import com.wurmonline.client.renderer.model.collada.ColladaModelData;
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
/*      */ public class FenceData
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
/*      */   private Color fenceColor;
/*      */ 
/*      */   
/*      */   private float groundHeight;
/*      */ 
/*      */   
/*      */   private float endGroundHeight;
/*      */   
/*      */   private final byte dir;
/*      */   
/*      */   private StructureConstantsEnum type;
/*      */   
/*      */   private final boolean complete;
/*      */   
/*      */   private final boolean reversed;
/*      */   
/*      */   private final boolean isGate;
/*      */   
/*   94 */   private final float[] normal = new float[3];
/*      */ 
/*      */   
/*      */   private boolean open = false;
/*      */   
/*      */   private boolean mayPass = false;
/*      */   
/*  101 */   private final IFloat openness = new IFloat(0.0F);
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
/*      */   private Transform renderTransform;
/*      */   
/*      */   private Matrix renderModelMatrix;
/*      */   
/*      */   private Matrix renderModelMatrixTform;
/*      */   
/*      */   private Matrix renderModelMatrixShear;
/*      */   private RenderState renderState;
/*      */   private boolean doAnimTick = true;
/*  126 */   private VertexBuffer billboardVertex = null;
/*  127 */   private Texture billboardTexture = null;
/*      */   
/*  129 */   private static MaterialInstance billboardMaterial = null;
/*  130 */   private static MaterialInstance billboardDeferredMaterial = null;
/*      */   
/*      */   private SeasonManager.Season lastSeason;
/*      */   
/*  134 */   private String name = null;
/*      */   boolean addToSynchQue;
/*      */   
/*      */   static {
/*  138 */     if (!Options.useGLSL.disabled()) {
/*      */       
/*  140 */       billboardMaterial = Material.load("material.mesh.static").instance();
/*  141 */       if (GLHelper.useDeferredShading())
/*      */       {
/*  143 */         billboardDeferredMaterial = Material.load("material.gbuffer.static").instance(); } 
/*      */     } 
/*      */   } private void setupModel() { this.modelName = WallConstants.getModelName(this.type, getDamageState(), getRealHeight() / 30) + world.getSeasonManager().getSeasonAppendix(); this.model = ModelResourceLoader.getModel(this.modelName); } public void initialize() { this.model.addLoadListener(this); }
/*      */   public static boolean isAlwaysOpen(StructureConstantsEnum type) { if (type == StructureConstantsEnum.WALL_DOOR_ARCHED_PLAN || type == StructureConstantsEnum.WALL_DOOR_ARCHED_WOODEN || type == StructureConstantsEnum.WALL_DOOR_ARCHED_STONE_DECORATED || type == StructureConstantsEnum.WALL_DOOR_ARCHED_WOODEN_PLAN)
/*      */       return true;  return false; }
/*      */   public void updateModel() { this.model.removeLoadListener(this); setupModel(); this.model.addLoadListener(this); }
/*      */   private final void updateTransform() { float alpha = world.getTickFraction(); float directionAngle = (this.dir == 0) ? -180.0F : -90.0F; float fakeAnimationAngle = 0.0F;
/*      */     if (this.isGate && this.openAnimation == null)
/*      */       fakeAnimationAngle = this.openness.getValue(alpha) * 90.0F; 
/*      */     float dist = 4.0F;
/*      */     float hDist = this.h2 - this.h1;
/*      */     this.renderTransform.translation.set(getXPos() + (this.reversed ? -4.0F : 0.0F) - world.getRenderOriginX(), getHPos(), getYPos() - world.getRenderOriginY());
/*      */     this.renderTransform.rotation.fromAngles(0.0F, (float)Math.toRadians((-(directionAngle + fakeAnimationAngle) + (this.reversed ? 180.0F : 0.0F))), 0.0F);
/*      */     this.renderModelMatrixTform.fromTransform(this.renderTransform);
/*      */     this.renderModelMatrixShear.identity();
/*      */     this.renderModelMatrixShear.m01(-hDist / 4.0F);
/*      */     Matrix.mult(this.renderModelMatrixTform, this.renderModelMatrixShear, this.renderModelMatrix); }
/*      */   public void animTick() { if (this.doAnimTick && this.model.isLoaded()) {
/*      */       applyAnim();
/*      */       this.doAnimTick = false;
/*      */     }  }
/*  164 */   public FenceData(long id, int x, int y, int offset, byte dir, StructureConstantsEnum type, boolean reversed, byte layer, String name) { super(id, x, y, offset, layer);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  750 */     this.addToSynchQue = false; this.r = 0.0F; this.g = 0.0F; this.b = 0.0F; this.a = 0.0F; this.dir = dir; this.type = type; this.complete = WallConstants.isBlocking(type); this.reversed = reversed; this.isGate = WallConstants.isGate(type); this.collisionHeight = WallConstants.getCollisionHeight(type); this.collisionThickness = WallConstants.getCollisionThickness(type); this.realHeight = offset; this.name = name; if (dir == 0) { this.xEnd = this.xTile + 1; this.yEnd = this.yTile; this.normal[0] = 0.0F; this.normal[1] = -1.0F; this.normal[2] = 0.0F; } else if (dir == 1 || dir == 2) { this.xEnd = this.xTile; this.yEnd = this.yTile + 1; this.normal[0] = 1.0F; this.normal[1] = 0.0F; this.normal[2] = 0.0F; } else { this.xEnd = this.xTile; this.yEnd = this.yTile; if (Options.logExtraErrors.value()) System.out.println(dir + " is not a wall direction!");  }  this.renderTransform = new Transform(); this.renderModelMatrix = new Matrix(); this.renderModelMatrixTform = new Matrix(); this.renderModelMatrixShear = new Matrix(); this.renderState = new RenderState(); this.renderState.alphatest = Primitive.TestFunc.GREATEREQUAL; this.renderState.alphaval = 0.7F; this.renderState.depthwrite = true; this.renderState.depthtest = Primitive.TestFunc.LESSEQUAL; if (GLHelper.useDeferredShading()) { this.renderState.blendmode = Primitive.BlendMode.OPAQUE; } else { this.renderState.blendmode = Primitive.BlendMode.ALPHABLEND; }  setupModel(); touch(); } public void gameTick() { float o = this.openness.getValue(); o = (float)(o + (this.open ? 0.05D : -0.05D)); if (o < 0.0F) o = 0.0F;  if (o > 1.0F) o = 1.0F;  this.openness.setValue(o); UpdateAnimationSound(o); } public void prepareRender() { if (this.model.isLoaded()) if (!isStatic()) if (this.openAnimation != null) { float alpha = world.getTickFraction(); this.openAnimation.apply(this.openness.getValue(alpha)); }    }
/*      */   public void preparePick() {}
/*      */   private void UpdateAnimationSound(float timeInAnimation) { if (this.openAnimation != null) if (this.openAnimation instanceof ColladaAnimation) { float timeToUse; ColladaAnimation openColladaAnimation = (ColladaAnimation)this.openAnimation; if (timeInAnimation <= 0.0F) { openColladaAnimation.resetAnimationSounds(); } else if (timeInAnimation >= 1.0F) { openColladaAnimation.resetAnimationSounds(); }  if (this.soundSource == null) { this.soundSource = new MovableSoundSource(getXPos(), getYPos(), getHPos()); } else { this.soundSource.setPosition(getXPos(), getYPos(), getHPos()); }  if (this.open) { timeToUse = timeInAnimation; } else { timeToUse = 1.0F - timeInAnimation; }  if (timeToUse > 0.0F && timeToUse < 1.0F) openColladaAnimation.playAnimationSound(world, this.soundSource, timeInAnimation);  }   }
/*      */   public int getModels(List<ModelResourceWrapper> models, List<Matrix> matrix) { models.add(this.model); matrix.add(this.renderModelMatrix); return 1; }
/*      */   public void render(Queue queue) { if (this.addToSynchQue) if (this.model.isCollada()) { this.addToSynchQue = false; if (this.model.hasAnimation()) ColladaAnimationHandler.getInstance().addToSynchQue(this);  }   this.doAnimTick = true; if (!this.isClose) { if (shouldRenderDistance()) renderDistant(queue, this.renderState, getRenderColor(), ModelRenderMode.RENDER_NORMAL);  } else { renderClose(queue, this.renderState, getRenderColor(), ModelRenderMode.RENDER_NORMAL); }  }
/*  755 */   public boolean wantNewModelCopy() { return false; }
/*      */   private void renderClose(Queue queue, RenderState state, Color color, ModelRenderMode mode) { calculateCurrentLOD(this.model); if (!this.model.isLoaded())
/*      */       return;  this.model.render(queue, this.renderModelMatrix, color, null, null, null, state, mode, 0, 0.0F, this.currentLod); }
/*      */   protected void renderPlacing(Queue queue) { calculateCurrentLOD(this.model); if (!this.model.isLoaded())
/*      */       return;  this.model.render(queue, this.renderModelMatrix, null, null, null, null, RenderState.RENDERSTATE_DEFAULT, ModelRenderMode.RENDER_WORLD_NORMALS, 0, 0.0F, this.currentLod); }
/*      */   private void renderDistant(Queue queue, RenderState state, Color color, ModelRenderMode mode) { if (this.billboardVertex == null)
/*      */       return;  if ((mode == ModelRenderMode.RENDER_NORMAL && this.lastSeason != world.getSeasonManager().getSeason()) || this.billboardTexture == null)
/*      */       try { this.billboardTexture = (Texture)ResourceTextureLoader.getTexture(WallConstants.getTextureName(this.type).concat(world.getSeasonManager().getSeasonAppendix())); this.lastSeason = world.getSeasonManager().getSeason(); }
/*      */       catch (Exception exception) {}  MaterialInstance material = queue.isDeferred() ? billboardDeferredMaterial : billboardMaterial; Primitive p = queue.reservePrimitive(); p.copyStateFrom(state); p.type = Primitive.Type.TRIANGLESTRIP; p.num = 8; p.texture[0] = (mode != ModelRenderMode.RENDER_NORMAL) ? null : this.billboardTexture; if (material != null) { p.materialInstance = material; p.program = material.getProgram(); p.bindings = material.getProgramBindings(p.program); }
/*      */      if (color != null) {
/*      */       p.r = color.r; p.g = color.g; p.b = color.b; p.a = color.a;
/*  766 */     }  p.vertex = this.billboardVertex; p.index = null; queue.queue(p, null); } public void modelLoaded(ModelResourceWrapper loadedModel) { this.model = loadedModel;
/*      */     
/*  768 */     this.openAnimation = this.model.getAnimation("open");
/*      */     
/*  770 */     if (this.cell != null)
/*      */     {
/*  772 */       this.cell.structureUpdated(this);
/*      */     }
/*      */     
/*  775 */     if (loadedModel.isCollada()) {
/*      */       
/*  777 */       if (loadedModel.hasAnimation())
/*      */       {
/*  779 */         if (this.cell == null) {
/*      */           
/*  781 */           this.addToSynchQue = true;
/*      */         }
/*      */         else {
/*      */           
/*  785 */           ColladaAnimationHandler.getInstance().addToSynchQue(this);
/*      */         } 
/*      */       }
/*      */       
/*  789 */       if (this.openAnimation != null)
/*      */       {
/*  791 */         this.openAnimation.addToModel();
/*      */       }
/*      */       
/*  794 */       if (loadedModel.getModelData() instanceof ColladaModelData) {
/*      */         
/*  796 */         ColladaModelData modelData = (ColladaModelData)loadedModel.getModelData();
/*      */ 
/*      */         
/*  799 */         if (!(modelData.getModel()).customParticleEffectList.isEmpty())
/*      */         {
/*  801 */           for (int i = 0; i < (modelData.getModel()).customParticleEffectList.size(); i++) {
/*      */             
/*  803 */             CustomParticleEffect ce = (modelData.getModel()).customParticleEffectList.get(i);
/*  804 */             CustomParticleEffectInfo effectInfo = (CustomParticleEffectInfo)CustomParticleEffectXml.getCustomParticleList().get(ce
/*  805 */                 .getName());
/*      */             
/*  807 */             if (effectInfo != null) {
/*      */               
/*  809 */               float directionAngle = (this.dir == 0) ? -180.0F : -90.0F;
/*  810 */               ce.initialize(world, effectInfo, this, getLayer(), directionAngle);
/*  811 */               world.getWorldRenderer().getEffectRenderer().addEffect((Effect)ce);
/*      */             } 
/*      */           } 
/*      */         }
/*      */       } 
/*      */     } 
/*      */     
/*  818 */     checkForMaxLod(this.model);
/*      */ 
/*      */     
/*  821 */     updateTransform(); }
/*      */   private void rebuildBillboard() { float billboardHeight; if (this.billboardVertex == null) this.billboardVertex = VertexBuffer.create(VertexBuffer.Usage.STRUCTURE, 10, true, false, true, false, false, 2, 0, false, true);  if (this.type == StructureConstantsEnum.FENCE_STONEWALL_HIGH || this.type == StructureConstantsEnum.FENCE_PALISADE) { billboardHeight = 5.0F; } else if (this.type == StructureConstantsEnum.FENCE_PALISADE_GATE) { billboardHeight = 6.0F; } else { billboardHeight = 4.0F; }  float hoffset = getRealHeight() / 10.0F; FloatBuffer vertex = this.billboardVertex.lock(); float ox = world.getRenderOriginX(), oy = world.getRenderOriginY(); vertex.put((this.xTile * 4) - ox); vertex.put(hoffset + this.h1); vertex.put((this.yTile * 4) - oy); vertex.put(this.normal[0]); vertex.put(this.normal[2]); vertex.put(this.normal[1]); vertex.put(0.0F); vertex.put(1.0F); vertex.put((this.xTile * 4) - ox); vertex.put(hoffset + this.h1 + billboardHeight); vertex.put((this.yTile * 4) - oy); vertex.put(this.normal[0]); vertex.put(this.normal[2]); vertex.put(this.normal[1]); vertex.put(0.0F); vertex.put(0.0F); vertex.put((this.xEnd * 4) - ox); vertex.put(hoffset + this.h2); vertex.put((this.yEnd * 4) - oy); vertex.put(this.normal[0]); vertex.put(this.normal[2]); vertex.put(this.normal[1]); vertex.put(1.0F); vertex.put(1.0F); vertex.put((this.xEnd * 4) - ox); vertex.put(hoffset + this.h2 + billboardHeight); vertex.put((this.yEnd * 4) - oy); vertex.put(this.normal[0]); vertex.put(this.normal[2]); vertex.put(this.normal[1]); vertex.put(1.0F); vertex.put(0.0F); vertex.put((this.xEnd * 4) - ox); vertex.put(hoffset + this.h2 + billboardHeight); vertex.put((this.yEnd * 4) - oy); vertex.put(this.normal[0]); vertex.put(this.normal[2]); vertex.put(this.normal[1]); vertex.put(1.0F); vertex.put(0.0F); vertex.put((this.xEnd * 4) - ox); vertex.put(hoffset + this.h2); vertex.put((this.yEnd * 4) - oy); vertex.put(-this.normal[0]); vertex.put(-this.normal[2]); vertex.put(-this.normal[1]); vertex.put(1.0F); vertex.put(1.0F); vertex.put((this.xEnd * 4) - ox); vertex.put(hoffset + this.h2); vertex.put((this.yEnd * 4) - oy); vertex.put(-this.normal[0]); vertex.put(-this.normal[2]); vertex.put(-this.normal[1]); vertex.put(1.0F); vertex.put(1.0F); vertex.put((this.xEnd * 4) - ox); vertex.put(hoffset + this.h2 + billboardHeight); vertex.put((this.yEnd * 4) - oy); vertex.put(-this.normal[0]); vertex.put(-this.normal[2]); vertex.put(-this.normal[1]); vertex.put(1.0F); vertex.put(0.0F); vertex.put((this.xTile * 4) - ox); vertex.put(hoffset + this.h1); vertex.put((this.yTile * 4) - oy); vertex.put(-this.normal[0]); vertex.put(-this.normal[2]); vertex.put(-this.normal[1]); vertex.put(0.0F); vertex.put(1.0F); vertex.put((this.xTile * 4) - ox); vertex.put(hoffset + this.h1 + billboardHeight); vertex.put((this.yTile * 4) - oy); vertex.put(-this.normal[0]); vertex.put(-this.normal[2]); vertex.put(-this.normal[1]); vertex.put(0.0F); vertex.put(0.0F); this.billboardVertex.unlock(); }
/*      */   public Matrix4f getSlopeMatrix() { float dist = 4.0F; Matrix4f mat = new Matrix4f(); mat.setIdentity(); float slope = (this.h2 - this.h1) / 4.0F; if (this.dir == 0) { mat.m10 = slope; } else { mat.m12 = slope; }  return mat; }
/*      */   public boolean isLoaded() { return this.model.isLoaded(); }
/*      */   public void touch() { this.h1 = this.terrainBuffer.getInterpolatedHeight((this.xTile * 4), (this.yTile * 4)); this.h2 = this.terrainBuffer.getInterpolatedHeight((this.xEnd * 4), (this.yEnd * 4)); int xMin = this.xTile; int yMin = this.yTile; float zMin = this.h1; int xMax = this.xTile; int yMax = this.yTile; float zMax = this.h1; if (this.xEnd < xMin) xMin = this.xEnd;  if (this.xEnd > xMax) xMax = this.xEnd;  if (this.yEnd < yMin) yMin = this.yEnd;  if (this.yEnd > yMax) yMax = this.yEnd;  if (this.h2 < zMin) zMin = this.h2;  if (this.h2 > zMax) zMax = this.h2;  float oldgh = this.groundHeight; this.groundHeight = this.terrainBuffer.getInterpolatedHeight((this.xTile * 4), (this.yTile * 4)); setPos((this.xTile * 4), this.groundHeight + this.realHeight / 10.0F, (this.yTile * 4)); float oldegh = this.endGroundHeight; this.endGroundHeight = this.terrainBuffer.getInterpolatedHeight((this.xEnd * 4), (this.yEnd * 4)); float minGroundHeight = Math.min(this.groundHeight, this.endGroundHeight); float maxGroundHeight = Math.max(this.groundHeight, this.endGroundHeight); getVolume().set((xMin - 0.25F) * 4.0F, minGroundHeight + this.realHeight / 10.0F, (yMin - 0.25F) * 4.0F, (xMax + 0.25F) * 4.0F, maxGroundHeight + this.realHeight / 10.0F + 4.0F + 1.0F, (yMax + 0.25F) * 4.0F); if (oldgh != this.groundHeight || oldegh != this.endGroundHeight) if (world.getCollisionManager().removeStructure(this)) world.getCollisionManager().addStructure(this);   updateTransform(); rebuildBillboard(); }
/*      */   public void remove() { if (getModelWrapper().isLoaded()) if (getModelWrapper().getModelData() instanceof ColladaModelData) { ColladaModelData modelData = (ColladaModelData)getModelWrapper().getModelData(); if (modelData.getModel() != null) if (!(modelData.getModel()).customParticleEffectList.isEmpty()) for (int i = 0; i < (modelData.getModel()).customParticleEffectList.size(); i++) { CustomParticleEffect ce = (modelData.getModel()).customParticleEffectList.get(i); if (ce != null) world.getWorldRenderer().getEffectRenderer().removeEffect((Effect)ce);  }    }   if (this.billboardVertex != null) this.billboardVertex.delete();  }
/*      */   public final boolean wantsGameTicks() { return (this.isGate || !isStatic()); }
/*  828 */   public final boolean isStatic() { if (getModelWrapper() != null) if (getModelWrapper().hasAnimation()) return false;   return (!this.isGate && this.fenceColor == null); } public String getHoverName() { if (this.name == null) return WallConstants.getName(this.type);  return WallConstants.getName(this.type) + " - " + this.name; } public void getHoverDescription(PickData pd) { pd.addDevText(this.model.getResourceUrl().toString(), world.getServerConnection().isDev()); pd.addDevText((this.model.getResourceUrl().toString().equalsIgnoreCase("internal:res/missingmodel/bag.xsi") ? "Missing: " : "Model: ") + this.modelName, world.getServerConnection().isDev()); pd.addDevText("gate: " + this.isGate + ", closed: " + this.open + ", rot: " + this.openness.getValue() + " dam: " + this.damageState); pd.addDevText("x,y = [" + this.xTile + ", " + this.yTile + "] distant=" + (!this.isClose ? 1 : 0) + " hOffs=" + this.realHeight); pd.addDevText("id: " + getId() + "  layer: " + getLayer()); pd.addDevText("LOD: " + this.currentLod); if (Options.SHOW_GRAPHICS_DEBUG) { addTexturepathToDevText(pd); pd.addDevText("Distance texture mapping: " + WallConstants.getTextureName(this.type).concat(world.getSeasonManager().getSeasonAppendix()), world.getServerConnection().isDev()); }  } public void pick(Queue queue, boolean rough) { if (!this.isClose)
/*      */     {
/*  830 */       if (!shouldRenderDistance()) {
/*      */         return;
/*      */       }
/*      */     }
/*      */ 
/*      */     
/*  836 */     if (rough) {
/*      */       
/*  838 */       if (shouldRenderDistance()) {
/*  839 */         renderDistant(queue, this.renderState, ColorPicker.colorCurrent(), ModelRenderMode.RENDER_SOLID);
/*      */       }
/*      */     } else {
/*      */       
/*  843 */       renderClose(queue, this.renderState, ColorPicker.colorCurrent(), ModelRenderMode.RENDER_SOLID);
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
/*  857 */     renderClose(queue, this.renderState, (Color)null, ModelRenderMode.RENDER_SHADOW);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void renderPicked(Queue queue, RenderState state, Color color) {
/*  864 */     renderClose(queue, state, color, ModelRenderMode.RENDER_SOLID);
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
/*  875 */     this.mayPass = newMayPass;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean getMayPass() {
/*  880 */     return this.mayPass;
/*      */   }
/*      */ 
/*      */   
/*      */   public final void setColor(float aR, float aG, float aB, float aA) {
/*  885 */     this.r = aR;
/*  886 */     this.g = aG;
/*  887 */     this.b = aB;
/*  888 */     this.a = aA;
/*      */     
/*  890 */     if (aA < 1.0F) {
/*  891 */       this.fenceColor = null;
/*  892 */     } else if (this.fenceColor == null) {
/*  893 */       this.fenceColor = new Color(aR, aG, aB, aA);
/*      */     } else {
/*  895 */       this.fenceColor.set(aR, aG, aB, aA);
/*      */     } 
/*      */   }
/*      */   
/*      */   public Color getRenderColor() {
/*  900 */     if (this.fenceColor == null) {
/*  901 */       return Color.ONE;
/*      */     }
/*  903 */     float r = this.fenceColor.r;
/*  904 */     float g = this.fenceColor.g;
/*  905 */     float b = this.fenceColor.b;
/*  906 */     float a = this.fenceColor.a;
/*  907 */     if (r == g && r == b) {
/*      */       
/*  909 */       float aa = a * 0.4F;
/*  910 */       return new Color(r * aa + (1.0F - aa) * 0.5F, g * aa + (1.0F - aa) * 0.5F, b * aa + (1.0F - aa) * 0.5F, a);
/*      */     } 
/*      */ 
/*      */     
/*  914 */     float aFactor = ((1.0F - a) * 0.39F + 0.11F) * 2.0F;
/*  915 */     return new Color(r + aFactor, g + aFactor, b + aFactor, 1.0F);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void setOpen(boolean aOpen) {
/*  923 */     this.open = aOpen;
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
/*  935 */     return ((x == this.xTile && y == this.yTile) || (x == this.xEnd && y == this.yEnd));
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean targetMatches(int targetMask) {
/*  941 */     return ((targetMask & 0x400) != 0);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public AnimationData getAnimation(String animationName) {
/*  947 */     if (getModelWrapper() != null)
/*  948 */       return getModelWrapper().getAnimation(animationName); 
/*  949 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public ModelResourceWrapper getModelWrapper() {
/*  958 */     return this.model;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<SubPickableUnit> getSubPickableUnitList() {
/*  965 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public int getTileXEnd() {
/*  971 */     return this.xEnd;
/*      */   }
/*      */ 
/*      */   
/*      */   public int getTileYEnd() {
/*  976 */     return this.yEnd;
/*      */   }
/*      */ 
/*      */   
/*      */   public byte getDir() {
/*  981 */     return this.dir;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isGate() {
/*  986 */     return this.isGate;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public StructureConstantsEnum getType() {
/*  992 */     return this.type;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isOpen() {
/*  997 */     return this.open;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Texture getIconTexture() {
/* 1003 */     return (Texture)IconLoader.getIcon(Short.valueOf((short)WallConstants.getIconId(this.type)));
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public short getIconId() {
/* 1009 */     return (short)WallConstants.getIconId(this.type);
/*      */   }
/*      */ 
/*      */   
/*      */   private boolean shouldRenderDistance() {
/* 1014 */     if (this.type == StructureConstantsEnum.WALL_RUBBLE || this.type == StructureConstantsEnum.FENCE_RUBBLE || this.type == StructureConstantsEnum.FENCE_MAGIC_FIRE)
/*      */     {
/* 1016 */       return false;
/*      */     }
/*      */     
/* 1019 */     return true;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isComplete() {
/* 1024 */     return this.complete;
/*      */   }
/*      */ 
/*      */   
/*      */   public float getCollisionHeight() {
/* 1029 */     return this.collisionHeight;
/*      */   }
/*      */ 
/*      */   
/*      */   public float getCollisionThickness() {
/* 1034 */     return this.collisionThickness;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public ModelResourceWrapper getModel() {
/* 1040 */     return this.model;
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\structures\FenceData.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */