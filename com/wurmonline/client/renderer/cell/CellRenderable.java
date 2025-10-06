/*      */ package com.wurmonline.client.renderer.cell;
/*      */ 
/*      */ import com.wurmonline.client.game.World;
/*      */ import com.wurmonline.client.options.Options;
/*      */ import com.wurmonline.client.renderer.Color;
/*      */ import com.wurmonline.client.renderer.Frustum;
/*      */ import com.wurmonline.client.renderer.Matrix;
/*      */ import com.wurmonline.client.renderer.ModelRenderMode;
/*      */ import com.wurmonline.client.renderer.OutlineColors;
/*      */ import com.wurmonline.client.renderer.PickData;
/*      */ import com.wurmonline.client.renderer.PickableUnit;
/*      */ import com.wurmonline.client.renderer.PlayerBodyRenderable;
/*      */ import com.wurmonline.client.renderer.RenderVector;
/*      */ import com.wurmonline.client.renderer.backend.Queue;
/*      */ import com.wurmonline.client.renderer.backend.RenderState;
/*      */ import com.wurmonline.client.renderer.effects.CustomParticleEffect;
/*      */ import com.wurmonline.client.renderer.effects.CustomParticleEffectInfo;
/*      */ import com.wurmonline.client.renderer.effects.CustomParticleEffectXml;
/*      */ import com.wurmonline.client.renderer.effects.Effect;
/*      */ import com.wurmonline.client.renderer.effects.FireEffect;
/*      */ import com.wurmonline.client.renderer.effects.Heal;
/*      */ import com.wurmonline.client.renderer.effects.IceRing;
/*      */ import com.wurmonline.client.renderer.effects.MushroomRing;
/*      */ import com.wurmonline.client.renderer.effects.ScornOfLibila;
/*      */ import com.wurmonline.client.renderer.effects.Smite;
/*      */ import com.wurmonline.client.renderer.effects.TorchFlame;
/*      */ import com.wurmonline.client.renderer.light.LightSource;
/*      */ import com.wurmonline.client.renderer.model.AnimationData;
/*      */ import com.wurmonline.client.renderer.model.ModelResourceWrapper;
/*      */ import com.wurmonline.client.renderer.model.collada.AbstractColladaModelData;
/*      */ import com.wurmonline.client.renderer.model.collada.ColladaAnimationHandler;
/*      */ import com.wurmonline.client.renderer.model.collada.ColladaModelData;
/*      */ import com.wurmonline.client.renderer.model.collada.animation.ColladaAnimation;
/*      */ import com.wurmonline.client.renderer.model.collada.importer.ColladaGeometry;
/*      */ import com.wurmonline.client.renderer.model.collada.importer.ColladaModel;
/*      */ import com.wurmonline.client.renderer.model.collada.importer.TriangleMesh;
/*      */ import com.wurmonline.client.renderer.model.collada.material.ColladaMaterial;
/*      */ import com.wurmonline.client.renderer.model.collada.math.Matrix3f;
/*      */ import com.wurmonline.client.renderer.model.collada.math.Matrix4f;
/*      */ import com.wurmonline.client.renderer.model.collada.math.Quaternion;
/*      */ import com.wurmonline.client.resources.ResourceUrl;
/*      */ import com.wurmonline.client.resources.textures.ResourceTexture;
/*      */ import com.wurmonline.client.sound.MovableSoundSource;
/*      */ import com.wurmonline.math.Vector;
/*      */ import com.wurmonline.math.Vector3f;
/*      */ import java.util.ArrayList;
/*      */ import java.util.HashMap;
/*      */ import java.util.HashSet;
/*      */ import java.util.List;
/*      */ import java.util.Locale;
/*      */ import java.util.Map;
/*      */ import java.util.Random;
/*      */ import java.util.Set;
/*      */ import java.util.concurrent.ConcurrentHashMap;
/*      */ import java.util.concurrent.ConcurrentLinkedQueue;
/*      */ import java.util.logging.Level;
/*      */ import java.util.logging.Logger;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public abstract class CellRenderable
/*      */   implements PickableUnit
/*      */ {
/*   66 */   private static final Logger logger = Logger.getLogger(CellRenderable.class.getName());
/*      */   private float xPos;
/*      */   private float yPos;
/*      */   private float hPos;
/*   70 */   private int layer = 0;
/*   71 */   private int oldLayer = 0;
/*      */ 
/*      */   
/*      */   protected float pitchOriginal;
/*      */ 
/*      */   
/*      */   protected float rollOriginal;
/*      */ 
/*      */   
/*      */   protected float approximateDiameter;
/*      */ 
/*      */   
/*      */   protected float approximateUnmodifiedDiameter;
/*      */ 
/*      */   
/*   86 */   private float animationOffset = 0.0F;
/*      */   
/*      */   protected boolean initializeAnimationOffset = true;
/*      */   protected Cell cell;
/*   90 */   private final Volume volume = new Volume();
/*      */   
/*      */   private static final float NICE_PICK_DISTANCE = 8.0F;
/*      */   
/*      */   public static World world;
/*      */   private AnimationData idleAnim;
/*      */   private AnimationData idleSwimAnim;
/*      */   private String[] extraIdleAnimationNames;
/*      */   public static boolean logAnims = false;
/*   99 */   private final ConcurrentHashMap<String, AnimationTask> activeAnimations = new ConcurrentHashMap<>();
/*      */   
/*  101 */   private static final Map<ResourceUrl, Set<String>> missingAnimations = new HashMap<>();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private boolean transparent = false;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  114 */   private float transparencyAlpha = 0.0F;
/*      */ 
/*      */ 
/*      */   
/*  118 */   private int transparencyType = 0;
/*      */   
/*      */   private LightAttached light;
/*      */   private CampFireEffect fire;
/*  122 */   private FireEffect fireFlame = null;
/*  123 */   List<TorchFlame> torchFlames = new ArrayList<>();
/*      */ 
/*      */   
/*  126 */   private Color glowColor = null;
/*      */   
/*  128 */   private Random random = new Random();
/*      */   
/*  130 */   private double animationPriority = 1.0D;
/*      */   
/*      */   private boolean isWalking = false;
/*      */   private boolean removeWhenDeadAnimIsDone = false;
/*      */   protected MovableSoundSource soundSource;
/*  135 */   private int maxLoop = 0;
/*      */   private boolean calculateLoop = false;
/*  137 */   private float actionTimerLength = 0.0F;
/*  138 */   private CellRenderable animationTarget = null;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  144 */   private float offsetScale = 0.0F;
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final float SWIMMING_OFFSET = -1.45F;
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  154 */   private float swimHeight = -1.45F;
/*      */ 
/*      */   
/*      */   private boolean removeFromAnimList = false;
/*      */   
/*      */   public TriangleMesh.LODLevel currentLod;
/*      */   
/*      */   protected boolean hasLod;
/*      */   
/*      */   protected TriangleMesh.LODLevel maxLod;
/*      */   
/*  165 */   protected float distanceFromPlayer = 0.0F;
/*      */ 
/*      */   
/*      */   protected boolean haveUpdatedPlayerLenght = false;
/*      */ 
/*      */   
/*  171 */   private final RenderVector mountOffsetcalculationVector = new RenderVector();
/*  172 */   private final RenderVector mountOffsetForPlayercalculationVector = new RenderVector();
/*      */ 
/*      */   
/*      */   public static void init(World theWorld) {
/*  176 */     world = theWorld;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setCell(Cell newCell) {
/*  181 */     this.cell = newCell;
/*      */   }
/*      */ 
/*      */   
/*      */   public final Cell getCell() {
/*  186 */     return this.cell;
/*      */   }
/*      */ 
/*      */   
/*      */   protected boolean isStatic() {
/*  191 */     return false;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setPos(float xPos, float hPos, float yPos) {
/*  196 */     this.xPos = xPos;
/*  197 */     this.yPos = yPos;
/*  198 */     this.hPos = hPos;
/*  199 */     if (this.cell != null) {
/*  200 */       this.cell.mobileMoved(this);
/*      */     }
/*      */   }
/*      */   
/*      */   public float getXPos() {
/*  205 */     return this.xPos;
/*      */   }
/*      */ 
/*      */   
/*      */   public final void setIdleAnimation(AnimationData idleAnimation) {
/*  210 */     this.idleAnim = idleAnimation;
/*      */   }
/*      */ 
/*      */   
/*      */   public final AnimationData getIdleAnimation() {
/*  215 */     return this.idleAnim;
/*      */   }
/*      */ 
/*      */   
/*      */   public final void setIdleSwimAnimation(AnimationData idleSwimAnimation) {
/*  220 */     this.idleSwimAnim = idleSwimAnimation;
/*      */   }
/*      */ 
/*      */   
/*      */   public final AnimationData getIdleSwimAnimation() {
/*  225 */     return this.idleSwimAnim;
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
/*      */   public float getXPosValue(float interpolation) {
/*  237 */     return this.xPos;
/*      */   }
/*      */ 
/*      */   
/*      */   public float getYPos() {
/*  242 */     return this.yPos;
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
/*      */   public float getYPosValue(float interpolation) {
/*  254 */     return this.yPos;
/*      */   }
/*      */ 
/*      */   
/*      */   public float getHPos() {
/*  259 */     return this.hPos;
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
/*      */   public float getHPosValue(float interpolation) {
/*  271 */     return this.hPos;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void touch() {}
/*      */ 
/*      */ 
/*      */   
/*      */   protected void prepareRender() {
/*  281 */     preparePick();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void render(Queue queue) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void renderTransparent(Queue queue) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void renderPlacing(Queue queue) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void renderShadow(Queue queue) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void renderPicked(Queue queue, RenderState state, Color color) {}
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void pick(Queue queue, boolean rough) {}
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public abstract String getHoverName();
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void getHoverDescription(PickData pd) {}
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Color getOutlineColor() {
/*  333 */     return OutlineColors.NEUTRAL;
/*      */   }
/*      */ 
/*      */   
/*      */   protected boolean wantsGameTicks() {
/*  338 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void gameTick() {}
/*      */ 
/*      */ 
/*      */   
/*      */   public void animTick() {}
/*      */ 
/*      */ 
/*      */   
/*      */   protected boolean isLoaded() {
/*  353 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public long getId() {
/*  359 */     return 0L;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final boolean isPickClose(float xd, float yd, float zd) {
/*  367 */     if (xd < -8.0F || xd > 8.0F)
/*  368 */       return false; 
/*  369 */     if (yd < -8.0F || yd > 8.0F)
/*  370 */       return false; 
/*  371 */     if (zd < -8.0F || zd > 8.0F)
/*  372 */       return false; 
/*  373 */     float d = xd * xd + yd * yd + zd * zd;
/*  374 */     return (d < 64.0F);
/*      */   }
/*      */ 
/*      */   
/*      */   public int getLayer() {
/*  379 */     return this.layer;
/*      */   }
/*      */ 
/*      */   
/*      */   public int getOldLayer() {
/*  384 */     return this.oldLayer;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setLayer(int aLayer) {
/*  389 */     if (this.layer == aLayer)
/*      */       return; 
/*  391 */     this.oldLayer = this.layer;
/*  392 */     this.layer = aLayer;
/*  393 */     layerChanged();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final LightAttached getLight() {
/*  403 */     return this.light;
/*      */   }
/*      */ 
/*      */   
/*      */   private boolean wasVisible = true;
/*      */ 
/*      */   
/*      */   public void setWasVisible(boolean wasVisible) {
/*  411 */     this.wasVisible = wasVisible;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean wasVisible() {
/*  421 */     return this.wasVisible;
/*      */   }
/*      */ 
/*      */   
/*      */   protected abstract boolean isVisible(Frustum paramFrustum);
/*      */   
/*      */   protected float getLightAttachHeightOffset() {
/*  428 */     return 1.0F;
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void addEffect(byte effectType, byte data0, byte data1, byte data2, byte data3) {
/*  464 */     if (effectType == 0) {
/*      */       
/*  466 */       if (this.light == null)
/*      */       {
/*  468 */         this.light = new LightAttached(this, (data0 & 0xFF) / 255.0F, (data1 & 0xFF) / 255.0F, (data2 & 0xFF) / 255.0F, getLightAttachHeightOffset());
/*  469 */         this.light.setModifier(data3);
/*      */         
/*  471 */         world.getLightManager(getLayer()).addLight(this.light);
/*      */       }
/*      */       else
/*      */       {
/*  475 */         this.light.setColor((data0 & 0xFF) / 255.0F, (data1 & 0xFF) / 255.0F, (data2 & 0xFF) / 255.0F);
/*  476 */         this.light.setModifier(data3);
/*      */       }
/*      */     
/*  479 */     } else if (effectType == 1) {
/*      */       
/*  481 */       removeEffect((byte)1);
/*      */       
/*  483 */       if (this.fire != null) {
/*  484 */         world.getLightManager(getLayer()).removeLight((LightSource)this.fire);
/*      */       }
/*  486 */       this.fire = new CampFireEffect(world, this, data0 / 10.0F);
/*  487 */       this.fire.setModifier(data3);
/*      */       
/*  489 */       world.getWorldRenderer().getEffectRenderer().addEffect((Effect)this.fire);
/*  490 */       world.getLightManager(getLayer()).addLight((LightSource)this.fire);
/*      */     }
/*  492 */     else if (effectType == 2) {
/*      */       
/*  494 */       this.transparent = true;
/*  495 */       this.transparencyAlpha = data0 / 255.0F;
/*  496 */       this.transparencyType = data1;
/*      */     }
/*  498 */     else if (effectType == 3) {
/*      */       
/*  500 */       this.glowColor = new Color((data0 & 0xFF) / 255.0F, (data1 & 0xFF) / 255.0F, (data2 & 0xFF) / 255.0F);
/*      */ 
/*      */ 
/*      */     
/*      */     }
/*  505 */     else if (effectType != 4) {
/*      */ 
/*      */ 
/*      */       
/*  509 */       if (effectType == 5) {
/*      */         
/*  511 */         if (this.fireFlame != null) {
/*  512 */           world.getLightManager(getLayer()).removeLight((LightSource)this.fireFlame);
/*      */         }
/*  514 */         this.fireFlame = new FireEffect(world, this, this.xPos, this.yPos, this.hPos);
/*  515 */         this.fireFlame.setModifier(data3);
/*      */         
/*  517 */         world.getWorldRenderer().getEffectRenderer().addEffect((Effect)this.fireFlame);
/*  518 */         world.getLightManager(getLayer()).addLight((LightSource)this.fireFlame);
/*      */       }
/*  520 */       else if (effectType == 6) {
/*      */         
/*  522 */         IceRing iceRing = new IceRing(world, this, 100.0F);
/*  523 */         world.getWorldRenderer().getEffectRenderer().addEffect((Effect)iceRing);
/*      */       }
/*  525 */       else if (effectType == 7) {
/*      */         
/*  527 */         MushroomRing mushroomRing = new MushroomRing(world, this, 100.0F);
/*  528 */         world.getWorldRenderer().getEffectRenderer().addEffect((Effect)mushroomRing);
/*      */       }
/*  530 */       else if (effectType == 8) {
/*      */         
/*  532 */         ScornOfLibila scornOfLibila = new ScornOfLibila(world, this);
/*  533 */         world.getWorldRenderer().getEffectRenderer().addEffect((Effect)scornOfLibila);
/*      */       }
/*  535 */       else if (effectType == 9) {
/*      */         
/*  537 */         Heal heal = new Heal(world, this);
/*  538 */         world.getWorldRenderer().getEffectRenderer().addEffect((Effect)heal);
/*      */       }
/*  540 */       else if (effectType == 10) {
/*      */         
/*  542 */         Smite smite = new Smite(world, this);
/*  543 */         world.getWorldRenderer().getEffectRenderer().addEffect((Effect)smite);
/*      */       }
/*  545 */       else if (effectType == 11) {
/*      */         
/*  547 */         Heal heal = new Heal(world, this);
/*  548 */         world.getWorldRenderer().getEffectRenderer().addEffect((Effect)heal);
/*      */       } 
/*      */     } 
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
/*      */ 
/*      */   
/*      */   public void removeEffect(byte effectType) {
/*  564 */     if (effectType == 0) {
/*      */       
/*  566 */       if (this.light != null)
/*      */       {
/*  568 */         world.getLightManager(getLayer()).removeLight(this.light);
/*  569 */         this.light = null;
/*      */       }
/*      */     
/*  572 */     } else if (effectType == 1) {
/*      */       
/*  574 */       if (this.fire != null)
/*      */       {
/*  576 */         world.getWorldRenderer().getEffectRenderer().removeEffect((Effect)this.fire);
/*  577 */         world.getLightManager(getLayer()).removeLight((LightSource)this.fire);
/*  578 */         this.fire = null;
/*      */       }
/*      */     
/*  581 */     } else if (effectType == 2) {
/*      */       
/*  583 */       this.transparent = false;
/*      */     }
/*  585 */     else if (effectType == 3) {
/*      */       
/*  587 */       this.glowColor = null;
/*      */     }
/*  589 */     else if (effectType == 4) {
/*      */       
/*  591 */       if (!this.torchFlames.isEmpty())
/*      */       {
/*  593 */         for (TorchFlame torchFlame : this.torchFlames) {
/*      */           
/*  595 */           world.getWorldRenderer().getEffectRenderer().removeEffect((Effect)torchFlame);
/*  596 */           world.getLightManager(getLayer()).removeLight((LightSource)torchFlame);
/*      */         } 
/*  598 */         this.torchFlames.clear();
/*      */       }
/*      */     
/*  601 */     } else if (effectType == 5) {
/*      */       
/*  603 */       if (this.fireFlame != null) {
/*      */         
/*  605 */         world.getWorldRenderer().getEffectRenderer().removeEffect((Effect)this.fireFlame);
/*  606 */         world.getLightManager(getLayer()).removeLight((LightSource)this.fireFlame);
/*  607 */         this.fireFlame = null;
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   void added() {
/*  614 */     if (this.light != null)
/*      */     {
/*  616 */       world.getLightManager(getLayer()).addLight(this.light);
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   void removed(boolean removeEffects) {
/*  622 */     if (removeEffects) {
/*  623 */       removeEffects();
/*      */     }
/*      */   }
/*      */   
/*      */   void removeEffects() {
/*  628 */     if (this.fire != null) {
/*      */       
/*  630 */       world.getWorldRenderer().getEffectRenderer().removeEffect((Effect)this.fire);
/*  631 */       world.getLightManager(getLayer()).removeLight((LightSource)this.fire);
/*  632 */       this.fire = null;
/*      */     } 
/*      */     
/*  635 */     if (this.fireFlame != null) {
/*      */       
/*  637 */       world.getWorldRenderer().getEffectRenderer().removeEffect((Effect)this.fireFlame);
/*  638 */       world.getLightManager(getLayer()).removeLight((LightSource)this.fireFlame);
/*  639 */       this.fireFlame = null;
/*      */     } 
/*      */     
/*  642 */     if (!this.torchFlames.isEmpty())
/*      */     {
/*  644 */       if (!(this.cell instanceof LimboCell)) {
/*      */         
/*  646 */         for (TorchFlame torchFlame : this.torchFlames) {
/*      */           
/*  648 */           world.getWorldRenderer().getEffectRenderer().removeEffect((Effect)torchFlame);
/*  649 */           world.getLightManager(getLayer()).removeLight((LightSource)torchFlame);
/*      */         } 
/*  651 */         this.torchFlames.clear();
/*      */       } 
/*      */     }
/*      */     
/*  655 */     if (this.light != null) {
/*      */       
/*  657 */       world.getLightManager(getLayer()).removeLight(this.light);
/*  658 */       this.light = null;
/*      */     } 
/*      */     
/*  661 */     if (getModelWrapper().isLoaded())
/*      */     {
/*  663 */       if (getModelWrapper().getModelData() instanceof ColladaModelData) {
/*      */         
/*  665 */         ColladaModelData modelData = (ColladaModelData)getModelWrapper().getModelData();
/*  666 */         if (modelData.getModel() != null)
/*      */         {
/*      */           
/*  669 */           if (!(modelData.getModel()).customParticleEffectList.isEmpty())
/*      */           {
/*  671 */             for (int i = 0; i < (modelData.getModel()).customParticleEffectList.size(); i++) {
/*      */ 
/*      */               
/*  674 */               CustomParticleEffect ce = (modelData.getModel()).customParticleEffectList.get(i);
/*  675 */               if (ce != null)
/*      */               {
/*  677 */                 world.getWorldRenderer().getEffectRenderer().removeEffect((Effect)ce);
/*      */               }
/*      */             } 
/*      */           }
/*      */         }
/*      */       } 
/*      */     }
/*      */     
/*  685 */     if (this.nullAttachments != null)
/*      */     {
/*  687 */       this.nullAttachments.clear();
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public void removeCustomEffects() {
/*  693 */     if (getModelWrapper().isLoaded())
/*      */     {
/*  695 */       if (getModelWrapper().getModelData() instanceof ColladaModelData) {
/*      */         
/*  697 */         ColladaModelData modelData = (ColladaModelData)getModelWrapper().getModelData();
/*  698 */         if (modelData.getModel() != null)
/*      */         {
/*      */           
/*  701 */           if (!(modelData.getModel()).customParticleEffectList.isEmpty())
/*      */           {
/*  703 */             for (int i = 0; i < (modelData.getModel()).customParticleEffectList.size(); i++) {
/*      */ 
/*      */               
/*  706 */               CustomParticleEffect ce = (modelData.getModel()).customParticleEffectList.get(i);
/*  707 */               if (ce != null)
/*      */               {
/*  709 */                 world.getWorldRenderer().getEffectRenderer().removeEffect((Effect)ce);
/*      */               }
/*      */             } 
/*      */           }
/*      */         }
/*      */       } 
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public final void layerChanged() {
/*  720 */     if (this.light != null && this.oldLayer != this.layer) {
/*      */       
/*  722 */       world.getLightManager(this.oldLayer).removeLight(this.light);
/*  723 */       world.getLightManager(this.layer).addLight(this.light);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public float getRot() {
/*  729 */     return 0.0F;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   final boolean isGlowing() {
/*  739 */     return (this.glowColor != null);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   final Color getGlowColor() {
/*  749 */     return this.glowColor;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final World getWorld() {
/*  757 */     return world;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected static final void setWorld(World aWorld) {
/*  766 */     world = aWorld;
/*      */   }
/*      */ 
/*      */   
/*      */   protected final void renderAABB(Queue queue) {
/*  771 */     if (this.volume == null) {
/*      */       return;
/*      */     }
/*  774 */     this.volume.renderAABB(queue, true, world);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public abstract AnimationData getAnimation(String paramString);
/*      */ 
/*      */   
/*      */   public abstract ModelResourceWrapper getModelWrapper();
/*      */ 
/*      */   
/*      */   public final Volume getVolume() {
/*  786 */     return this.volume;
/*      */   }
/*      */ 
/*      */   
/*      */   protected String getAnimationNameWithSuffix(String animName) {
/*  791 */     return animName;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean hasAnimationQueued() {
/*  796 */     if (!isAnimationsActive()) {
/*  797 */       return false;
/*      */     }
/*  799 */     return !this.activeAnimations.isEmpty();
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean hasDeathAnimationQueued() {
/*  804 */     if (!isAnimationsActive()) {
/*  805 */       return false;
/*      */     }
/*  807 */     if (this.activeAnimations.isEmpty()) {
/*  808 */       return false;
/*      */     }
/*  810 */     if (this.activeAnimations.get("die") != null) {
/*  811 */       return true;
/*      */     }
/*  813 */     return false;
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
/*      */ 
/*      */ 
/*      */   
/*      */   public void playAnimation(String animationName, boolean looping, boolean freeze) {
/*  828 */     if (logAnims && world.getServerConnection().isDev())
/*  829 */       System.out.println(getHoverName() + " trying to play " + animationName); 
/*  830 */     if (!isAnimationsActive()) {
/*      */       return;
/*      */     }
/*      */ 
/*      */     
/*  835 */     if (animationName.equals("ready") || animationName.equals("idle")) {
/*      */       return;
/*      */     }
/*  838 */     if (isLoaded()) {
/*      */       
/*  840 */       String fullAnimationName = getAnimationNameWithSuffix(animationName);
/*  841 */       AnimationData lCurrentAnim = getAnimation(fullAnimationName);
/*  842 */       if (lCurrentAnim != null) {
/*      */         
/*  844 */         float animTime = world.getSecondsPlayed() + lCurrentAnim.getLength();
/*      */ 
/*      */         
/*  847 */         if (this.activeAnimations.isEmpty() || fullAnimationName.toLowerCase(Locale.ENGLISH).equals("die"))
/*      */         {
/*  849 */           AnimationTask task = new AnimationTask(fullAnimationName, lCurrentAnim, looping, freeze, animTime);
/*  850 */           this.activeAnimations.put(fullAnimationName, task);
/*  851 */           lCurrentAnim.addToModel();
/*      */           
/*  853 */           if (lCurrentAnim instanceof ColladaAnimation)
/*      */           {
/*  855 */             ((ColladaAnimation)lCurrentAnim).setBlendFraction(0.0F);
/*      */           }
/*      */         }
/*  858 */         else if (this.activeAnimations.get(fullAnimationName) != null)
/*      */         {
/*      */           
/*  861 */           AnimationData animationPlaying = ((AnimationTask)this.activeAnimations.get(fullAnimationName)).getAnimation();
/*  862 */           if (animationPlaying instanceof ColladaAnimation)
/*      */           {
/*  864 */             if (animationPlaying.shouldLoop())
/*      */             {
/*  866 */               ((ColladaAnimation)animationPlaying).reset();
/*  867 */               this.maxLoop = calculateAnimationLoop((ColladaAnimation)animationPlaying);
/*      */             
/*      */             }
/*      */           
/*      */           }
/*      */         }
/*      */       
/*      */       }
/*  875 */       else if (world.getServerConnection().isDev() && Options.logExtraErrors.value()) {
/*      */         
/*  877 */         Set<String> missingAnimationsForModel = missingAnimations.get(getModelWrapper().getResourceUrl());
/*  878 */         if (missingAnimationsForModel == null) {
/*      */           
/*  880 */           missingAnimationsForModel = new HashSet<>();
/*  881 */           missingAnimations.put(getModelWrapper().getResourceUrl(), missingAnimationsForModel);
/*      */         } 
/*  883 */         if (!missingAnimationsForModel.contains(fullAnimationName)) {
/*      */           
/*  885 */           System.out.println("model " + getModelWrapper().getResourceUrl() + " has no such animation: " + fullAnimationName);
/*      */           
/*  887 */           missingAnimationsForModel.add(fullAnimationName);
/*      */         } 
/*      */       } 
/*      */     } 
/*      */   }
/*      */   
/*      */   private boolean animateFailed = false;
/*  894 */   private final ConcurrentLinkedQueue<AnimationTask> animationToRemove = new ConcurrentLinkedQueue<>();
/*      */   
/*  896 */   private float idleAnimationSwitch = 0.0F;
/*  897 */   private float lastIdleAnimationframe = (float)(System.nanoTime() / 1000000L);
/*  898 */   private float timeUntilNextIdleAnim = 20000.0F;
/*      */ 
/*      */   
/*      */   private AnimationData currentAnim;
/*      */   
/*      */   private ColladaAnimation currentReadyOrIdleAnim;
/*      */   
/*      */   private boolean isAnimatingAction = false;
/*      */   
/*      */   private boolean showEquipmentInHands = true;
/*      */   
/*      */   private boolean playFirstAnimOnce = true;
/*      */ 
/*      */   
/*      */   public void applyAnim() {
/*  913 */     this.haveUpdatedPlayerLenght = false;
/*      */     
/*  915 */     if (this.playFirstAnimOnce) {
/*      */       
/*  917 */       playAnimation("start", false, false);
/*  918 */       this.playFirstAnimOnce = false;
/*      */     } 
/*      */     
/*  921 */     this.isAnimatingAction = false;
/*  922 */     setShowEquipmentInHands(true);
/*  923 */     float timeToUse = 0.0F;
/*  924 */     this.currentAnim = null;
/*      */ 
/*      */     
/*  927 */     if (this instanceof PlayerBodyRenderable) {
/*      */       
/*  929 */       PlayerBodyRenderable player = (PlayerBodyRenderable)this;
/*  930 */       if (!player.hasTarget() && !hasDeathAnimationQueued()) {
/*      */         
/*  932 */         float currentWalkSpeed = Math.abs(player.getMovementData().getWalkSpeed());
/*  933 */         if (currentWalkSpeed > 0.01F || player.wasSwimming()) {
/*  934 */           this.activeAnimations.clear();
/*      */         }
/*      */       } 
/*      */     } 
/*  938 */     for (AnimationTask task : this.activeAnimations.values()) {
/*      */       
/*  940 */       this.currentAnim = task.getAnimation();
/*  941 */       if (this.currentAnim != null) {
/*      */         
/*  943 */         if (this.currentAnim instanceof ColladaAnimation)
/*      */         {
/*  945 */           ((ColladaAnimation)this.currentAnim).setBlend(false);
/*      */         }
/*      */ 
/*      */         
/*  949 */         float t = task.getEndTime() - world.getSecondsPlayed();
/*      */ 
/*      */         
/*  952 */         if (t < 0.0F) {
/*      */           
/*  954 */           if (task.shouldFreezeAtEnd()) {
/*      */             
/*  956 */             timeToUse = 1.0F;
/*  957 */             if (this.removeWhenDeadAnimIsDone)
/*      */             {
/*  959 */               if (this.currentAnim.getName().equals("die"))
/*      */               {
/*  961 */                 if (world.getCorpsesToAddLaterList().get(Long.valueOf(getId())) != null) {
/*      */                   
/*  963 */                   world.getCellRenderer().addRenderable((CellRenderable)world.getCorpsesToAddLaterList().get(Long.valueOf(getId())));
/*  964 */                   world.getCorpsesToAddLaterList().remove(Long.valueOf(getId()));
/*      */                 } 
/*      */                 
/*  967 */                 world.getRemoveDeadCreatureCellRenderableList().add(this);
/*  968 */                 ColladaAnimationHandler.getInstance().addToRemoveSynchQue(this);
/*      */               }
/*      */             
/*      */             }
/*  972 */           } else if (task.shouldLoop() && this.currentAnim.getLength() > 0.0F) {
/*      */             
/*  974 */             while (t < 0.0F)
/*      */             {
/*  976 */               task.addToAnimTime(this.currentAnim.getLength());
/*  977 */               t += this.currentAnim.getLength();
/*      */             }
/*      */           
/*      */           } else {
/*      */             
/*  982 */             if (this.currentAnim instanceof ColladaAnimation) {
/*      */               
/*  984 */               ((ColladaAnimation)this.currentAnim).resetAnimationSounds();
/*  985 */               ((ColladaAnimation)this.currentAnim).resetAnimationEffect();
/*  986 */               ((ColladaAnimation)this.currentAnim).reset();
/*      */             } 
/*      */             
/*  989 */             this.animationToRemove.add(task);
/*  990 */             this.currentAnim.removeFromModel();
/*  991 */             this.currentAnim = null;
/*      */             
/*  993 */             if (this instanceof GroundItemCellRenderable)
/*      */             {
/*  995 */               GroundItemCellRenderable thisRenderable = (GroundItemCellRenderable)this;
/*  996 */               thisRenderable.animationFinished();
/*      */             }
/*      */           
/*      */           } 
/* 1000 */         } else if (t >= 0.0F) {
/*      */           
/* 1002 */           if (this.currentAnim.getLength() == 0.0F) {
/*      */             
/* 1004 */             timeToUse = 1.0F;
/*      */ 
/*      */           
/*      */           }
/* 1008 */           else if (this.currentAnim.shouldLoop()) {
/*      */             
/* 1010 */             if (this.calculateLoop) {
/*      */               
/* 1012 */               this.maxLoop = calculateAnimationLoop((ColladaAnimation)this.currentAnim);
/* 1013 */               this.calculateLoop = false;
/*      */             } 
/*      */             
/* 1016 */             timeToUse = ((ColladaAnimation)this.currentAnim).applyLoopingAction(world, t, task, this.maxLoop);
/*      */           }
/*      */           else {
/*      */             
/* 1020 */             timeToUse = 1.0F - t / this.currentAnim.getLength();
/*      */           } 
/*      */         } 
/*      */       } 
/*      */ 
/*      */       
/* 1026 */       if (this.currentAnim != null) {
/*      */         
/* 1028 */         this.isAnimatingAction = true;
/*      */         
/* 1030 */         if (!this.removeWhenDeadAnimIsDone) {
/*      */           
/* 1032 */           this.currentAnim.apply(timeToUse);
/*      */         }
/* 1034 */         else if (this.currentAnim.getName().equals("die")) {
/*      */           
/* 1036 */           this.currentAnim.apply(timeToUse);
/*      */         } 
/*      */         
/* 1039 */         if (this.currentAnim instanceof ColladaAnimation) {
/*      */           
/* 1041 */           if (!this.removeWhenDeadAnimIsDone)
/*      */           {
/* 1043 */             ((ColladaAnimation)this.currentAnim).setBlend(true);
/*      */           }
/*      */           
/* 1046 */           if (this.soundSource == null) {
/*      */             
/* 1048 */             this.soundSource = new MovableSoundSource(this.xPos, this.yPos, this.hPos);
/*      */           }
/*      */           else {
/*      */             
/* 1052 */             this.soundSource.setPosition(this.xPos, this.yPos, this.hPos);
/*      */           } 
/*      */           
/* 1055 */           float timeInSeconds = timeToUse * this.currentAnim.getLength();
/*      */           
/* 1057 */           if (!this.haveUpdatedPlayerLenght) {
/*      */             
/* 1059 */             this.distanceFromPlayer = getFastLengthFromPlayer();
/* 1060 */             this.haveUpdatedPlayerLenght = true;
/*      */           } 
/*      */ 
/*      */           
/* 1064 */           if (this.distanceFromPlayer < ((ColladaAnimation)this.currentAnim).getAnimationSoundLength())
/*      */           {
/* 1066 */             ((ColladaAnimation)this.currentAnim).playAnimationSound(world, this.soundSource, timeInSeconds);
/*      */           }
/*      */           
/* 1069 */           ((ColladaAnimation)this.currentAnim).updateAnimationEffect(world, timeInSeconds);
/* 1070 */           ((ColladaAnimation)this.currentAnim).updateAnimationProperties(this, timeInSeconds);
/*      */           
/* 1072 */           setShowEquipmentInHands(((ColladaAnimation)this.currentAnim).getShowEquipmentInHands());
/*      */         } 
/*      */ 
/*      */         
/* 1076 */         resetIdleAnimationSwitch();
/*      */       } 
/*      */     } 
/*      */     
/* 1080 */     while (this.animationToRemove.peek() != null) {
/*      */       
/* 1082 */       AnimationTask animationTask = this.animationToRemove.poll();
/* 1083 */       this.activeAnimations.remove(animationTask.getName());
/*      */     } 
/*      */     
/* 1086 */     this.animationToRemove.clear();
/* 1087 */     if (this.idleAnim != null)
/*      */     {
/* 1089 */       if (this.idleAnim instanceof ColladaAnimation) {
/*      */         
/* 1091 */         ColladaAnimation anim = (ColladaAnimation)this.idleAnim;
/* 1092 */         anim.setBlend(false);
/*      */       } 
/*      */     }
/* 1095 */     if (this.idleSwimAnim != null)
/*      */     {
/* 1097 */       if (this.idleSwimAnim instanceof ColladaAnimation) {
/*      */         
/* 1099 */         ColladaAnimation anim = (ColladaAnimation)this.idleSwimAnim;
/* 1100 */         anim.setBlend(false);
/*      */       } 
/*      */     }
/*      */ 
/*      */     
/* 1105 */     if (!applyMoveAnimation())
/*      */     {
/* 1107 */       if (!setReadyAnimation())
/*      */       {
/* 1109 */         if (this.idleAnim != null)
/*      */         {
/* 1111 */           if (this.idleAnim instanceof ColladaAnimation) {
/*      */             
/* 1113 */             if (this.extraIdleAnimationNames != null) {
/*      */               
/* 1115 */               float time = (float)(System.nanoTime() / 1000000L);
/* 1116 */               this.idleAnimationSwitch += time - this.lastIdleAnimationframe;
/* 1117 */               this.lastIdleAnimationframe = time;
/*      */               
/* 1119 */               if (this.idleAnimationSwitch >= this.timeUntilNextIdleAnim) {
/*      */                 
/* 1121 */                 int anotherIdleId = this.random.nextInt(this.extraIdleAnimationNames.length);
/* 1122 */                 String extraIdleAnimation = this.extraIdleAnimationNames[anotherIdleId];
/* 1123 */                 if (extraIdleAnimation != null) {
/*      */                   
/* 1125 */                   this.idleAnimationSwitch = 0.0F;
/*      */ 
/*      */                   
/* 1128 */                   if (getAnimation(extraIdleAnimation) != null && 
/* 1129 */                     getAnimation(extraIdleAnimation) instanceof ColladaAnimation) {
/*      */ 
/*      */                     
/* 1132 */                     int randNumber = ((ColladaAnimation)getAnimation(extraIdleAnimation)).getIdleRandomNumber();
/*      */ 
/*      */                     
/* 1135 */                     if (randNumber <= 0) {
/*      */                       
/* 1137 */                       playAnimation(extraIdleAnimation, false, false);
/*      */                     }
/*      */                     else {
/*      */                       
/* 1141 */                       int randN = this.random.nextInt(randNumber);
/* 1142 */                       if (randN == 0)
/*      */                       {
/* 1144 */                         playAnimation(extraIdleAnimation, false, false);
/*      */                       }
/*      */                     } 
/*      */                   } 
/*      */ 
/*      */                   
/* 1150 */                   this.timeUntilNextIdleAnim = (this.random.nextInt(10) + 8);
/* 1151 */                   this.timeUntilNextIdleAnim *= 1000.0F;
/*      */                 } 
/*      */               } 
/*      */             } 
/*      */             
/* 1156 */             ColladaAnimation anim = (ColladaAnimation)this.idleAnim;
/*      */ 
/*      */             
/* 1159 */             if (getHPos() <= getSwimHeightModified())
/*      */             {
/*      */               
/* 1162 */               if (getHPos() != -3000.0F)
/*      */               {
/* 1164 */                 if (this.idleSwimAnim != null && this.idleSwimAnim instanceof ColladaAnimation)
/*      */                 {
/* 1166 */                   anim = (ColladaAnimation)this.idleSwimAnim;
/*      */                 }
/*      */               }
/*      */             }
/*      */             
/* 1171 */             if (this.initializeAnimationOffset) {
/*      */               
/* 1173 */               this.animationOffset = this.random.nextFloat();
/* 1174 */               this.initializeAnimationOffset = false;
/* 1175 */               this.timeUntilNextIdleAnim = ((this.random.nextInt(20) + 10) * 1000);
/* 1176 */               this.timeUntilNextIdleAnim += ((this.random.nextInt(20) + 10) * 100);
/*      */             } 
/*      */             
/* 1179 */             if (!this.removeWhenDeadAnimIsDone)
/*      */             {
/* 1181 */               if (getCurrentReadyOrIdleAnimation() != null)
/*      */               {
/* 1183 */                 if (getCurrentReadyOrIdleAnimation() != anim)
/*      */                 {
/* 1185 */                   getCurrentReadyOrIdleAnimation().setBlending(anim.getName());
/*      */                 }
/*      */               }
/*      */               
/* 1189 */               this.currentReadyOrIdleAnim = anim;
/*      */               
/* 1191 */               anim.setBlend(true);
/* 1192 */               anim.applyLooping(this.animationOffset);
/*      */             
/*      */             }
/*      */ 
/*      */           
/*      */           }
/* 1198 */           else if (this.currentAnim == null) {
/*      */             
/* 1200 */             if (this.initializeAnimationOffset) {
/*      */               
/* 1202 */               this.animationOffset = this.random.nextInt(100);
/* 1203 */               this.initializeAnimationOffset = false;
/*      */             } 
/* 1205 */             if (!this.animateFailed) {
/*      */               
/*      */               try {
/*      */                 
/* 1209 */                 this.idleAnim.apply(world.getSecondsPlayed() - this.animationOffset - 
/* 1210 */                     (int)(world.getSecondsPlayed() - this.animationOffset));
/*      */               
/*      */               }
/* 1213 */               catch (Exception ex) {
/*      */                 
/* 1215 */                 logger.log(Level.WARNING, "Idle animation failed for xsi object " + getHoverName());
/* 1216 */                 this.animateFailed = true;
/*      */               } 
/*      */             }
/*      */           } 
/*      */         }
/*      */       }
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isAnimationsActive() {
/* 1228 */     return true;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean applyMoveAnimation() {
/* 1233 */     return false;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean setReadyAnimation() {
/* 1238 */     return false;
/*      */   }
/*      */ 
/*      */   
/*      */   public final double getSquaredLengthFromPlayer() {
/* 1243 */     float playerX = world.getPlayerPosX();
/* 1244 */     float playerH = world.getPlayerPosH();
/* 1245 */     float playerY = world.getPlayerPosY();
/*      */     
/* 1247 */     float renderableX = getXPos();
/* 1248 */     float renderableH = getHPos();
/* 1249 */     float renderableY = getYPos();
/*      */ 
/*      */     
/* 1252 */     if (renderableH == 0.0F)
/*      */     {
/* 1254 */       if (getLayer() == -1) {
/*      */         
/* 1256 */         renderableH = world.getCaveBuffer().getInterpolatedFloor(renderableX, renderableY);
/*      */       }
/*      */       else {
/*      */         
/* 1260 */         renderableH = world.getNearTerrainBuffer().getInterpolatedHeight(renderableX, renderableY);
/*      */       } 
/*      */     }
/*      */     
/* 1264 */     double xDiff = (playerX - renderableX);
/* 1265 */     double yDiff = (playerY - renderableY);
/* 1266 */     double hDiff = (playerH - renderableH);
/*      */     
/* 1268 */     return xDiff * xDiff + yDiff * yDiff + hDiff * hDiff;
/*      */   }
/*      */ 
/*      */   
/*      */   public final double getLengthFromPlayer() {
/* 1273 */     return Math.sqrt(getSquaredLengthFromPlayer());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public float getFastLengthFromPlayer() {
/* 1283 */     float renderableX = getXPos();
/* 1284 */     float renderableH = getHPos();
/* 1285 */     float renderableY = getYPos();
/*      */     
/* 1287 */     float playerPositionX = world.getWorldRenderer().getCameraX();
/* 1288 */     float playerPositionH = world.getWorldRenderer().getCameraY();
/* 1289 */     float playerPositionY = world.getWorldRenderer().getCameraZ();
/*      */     
/* 1291 */     float xValue = Math.abs(renderableX - playerPositionX);
/* 1292 */     float hValue = Math.abs(renderableH - playerPositionH);
/* 1293 */     float yValue = Math.abs(renderableY - playerPositionY);
/*      */     
/* 1295 */     float result = xValue + hValue + yValue;
/* 1296 */     return result;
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final double getAnimationPoints() {
/* 1350 */     return getFastLengthFromPlayer() * this.animationPriority;
/*      */   }
/*      */ 
/*      */   
/*      */   public final boolean isCellVisible(Frustum frustum) {
/* 1355 */     return isVisible(frustum);
/*      */   }
/*      */ 
/*      */   
/*      */   public void setIdleAnimationList(String[] extraIdleAnimationNames) {
/* 1360 */     this.extraIdleAnimationNames = extraIdleAnimationNames;
/*      */   }
/*      */ 
/*      */   
/*      */   public String[] getIdleAnimationList() {
/* 1365 */     return this.extraIdleAnimationNames;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setIsWalking(boolean isWalking) {
/* 1370 */     this.isWalking = isWalking;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean getIsWalking() {
/* 1375 */     return this.isWalking;
/*      */   }
/*      */ 
/*      */   
/*      */   public void resetIdleAnimationSwitch() {
/* 1380 */     this.idleAnimationSwitch = 0.0F;
/* 1381 */     this.lastIdleAnimationframe = (float)(System.nanoTime() / 1000000L);
/*      */   }
/*      */ 
/*      */   
/*      */   public void setRemoveWhenDeadAnimIsDone(boolean removeWhenDeadAnimIsDone) {
/* 1386 */     this.removeWhenDeadAnimIsDone = removeWhenDeadAnimIsDone;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean getRemoveWhenDeadAnimIsDone() {
/* 1391 */     return this.removeWhenDeadAnimIsDone;
/*      */   }
/*      */ 
/*      */   
/*      */   public AnimationData getCurrentAnimation() {
/* 1396 */     return this.currentAnim;
/*      */   }
/*      */ 
/*      */   
/*      */   public ColladaAnimation getCurrentReadyOrIdleAnimation() {
/* 1401 */     return this.currentReadyOrIdleAnim;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setCurrentReadyOrIdleAnimation(ColladaAnimation currentReadyOrIdleAnim) {
/* 1406 */     this.currentReadyOrIdleAnim = currentReadyOrIdleAnim;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getStanceAnimationMapping(int stance) {
/* 1413 */     switch (stance)
/*      */     
/*      */     { case 0:
/* 1416 */         stanceName = "ready";
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1459 */         return stanceName;case 1: stanceName = "ready.attack.right.upper"; return stanceName;case 2: stanceName = "ready.attack.right"; return stanceName;case 3: stanceName = "ready.attack.right.lower"; return stanceName;case 4: stanceName = "ready.attack.left.lower"; return stanceName;case 5: stanceName = "ready.attack.left"; return stanceName;case 6: stanceName = "ready.attack.left.lower.upper"; return stanceName;case 7: stanceName = "ready.attack.up"; return stanceName;case 10: stanceName = "ready.attack.low"; return stanceName;case 11: stanceName = "ready.defend.down"; return stanceName;case 12: stanceName = "ready.defend.up"; return stanceName;case 13: stanceName = "ready.defend.right"; return stanceName;case 14: stanceName = "ready.defend.left"; return stanceName; }  String stanceName = "ready"; return stanceName;
/*      */   }
/*      */ 
/*      */   
/*      */   public float getSwimHeight() {
/* 1464 */     return this.swimHeight;
/*      */   }
/*      */ 
/*      */   
/*      */   public float getSwimHeightModified() {
/* 1469 */     return getSwimHeight();
/*      */   }
/*      */ 
/*      */   
/*      */   protected void setSwimHeight(float swimHeight) {
/* 1474 */     this.swimHeight = swimHeight;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean getRemoveFromAnimationList() {
/* 1479 */     return this.removeFromAnimList;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setRemoveFromAnimationList(boolean removeFromAnimList) {
/* 1484 */     this.removeFromAnimList = removeFromAnimList;
/*      */   }
/*      */   
/* 1487 */   private final Map<String, CellRenderable> nullAttachments = new HashMap<>();
/*      */ 
/*      */   
/*      */   public void attachModelToPlayer(String nullName, CellRenderable model) {
/* 1491 */     this.nullAttachments.put(nullName, model);
/*      */   }
/*      */ 
/*      */   
/*      */   public void detachModelToPlayer(String nullName) {
/* 1496 */     this.nullAttachments.remove(nullName);
/*      */   }
/*      */   
/* 1499 */   private final Quaternion rotationQuaternion = new Quaternion();
/* 1500 */   private Matrix4f transform = new Matrix4f();
/* 1501 */   private final Matrix3f rotationMatrix = new Matrix3f();
/* 1502 */   private final Vector3f axisOffset = new Vector3f();
/* 1503 */   private final Vector3f axis = new Vector3f();
/*      */ 
/*      */   
/*      */   private void renderRenderableAttachedToNull(Queue queue, Matrix modelMatrix, CellRenderable renderable, String nullName, Color color, ModelRenderMode mode) {
/* 1507 */     ModelResourceWrapper model = renderable.getModelWrapper();
/*      */     
/* 1509 */     if (model == null)
/*      */       return; 
/* 1511 */     if (!getModelWrapper().isLoaded())
/*      */       return; 
/* 1513 */     if (!getModelWrapper().isCollada()) {
/*      */       return;
/*      */     }
/* 1516 */     float xscale = 1.0F;
/* 1517 */     float hscale = 1.0F;
/* 1518 */     float yscale = 1.0F;
/*      */     
/* 1520 */     if (this instanceof MobileModelRenderable) {
/*      */       
/* 1522 */       xscale = ((MobileModelRenderable)this).getXScale();
/* 1523 */       hscale = ((MobileModelRenderable)this).getHScale();
/* 1524 */       yscale = ((MobileModelRenderable)this).getYScale();
/*      */     } 
/*      */ 
/*      */     
/* 1528 */     Vector pos = getModelWrapper().getModelData().getNullOffset(nullName, new Vector());
/* 1529 */     this.transform = ((ColladaModelData)getModelWrapper().getModelData()).getNullTransformation(nullName, this.transform);
/* 1530 */     this.transform.toRotationMatrix(this.rotationMatrix);
/* 1531 */     this.rotationQuaternion.fromRotationMatrix(this.rotationMatrix);
/* 1532 */     float angle = (float)Math.toDegrees(this.rotationQuaternion.toAngleAxis(this.axis));
/*      */ 
/*      */     
/* 1535 */     this.transform = ((ColladaModelData)getModelWrapper().getModelData()).getNullOriginalTransformation(nullName, this.transform);
/*      */     
/* 1537 */     this.transform.toRotationMatrix(this.rotationMatrix);
/* 1538 */     this.rotationQuaternion.fromRotationMatrix(this.rotationMatrix);
/* 1539 */     float angleOffset = (float)Math.toDegrees(this.rotationQuaternion.toAngleAxis(this.axisOffset));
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void renderNullAttachedModels(Queue queue, Matrix modelMatrix, Color color, ModelRenderMode mode) {
/* 1590 */     for (Map.Entry<String, CellRenderable> it : this.nullAttachments.entrySet()) {
/*      */       
/* 1592 */       String nullName = it.getKey();
/* 1593 */       CellRenderable renderableModel = it.getValue();
/*      */       
/* 1595 */       if (renderableModel != null)
/*      */       {
/* 1597 */         renderRenderableAttachedToNull(queue, modelMatrix, renderableModel, nullName, color, mode);
/*      */       }
/*      */     } 
/*      */   }
/*      */   
/* 1602 */   private float nullRotationOffsetY = 0.0F;
/*      */ 
/*      */   
/*      */   public void setNullRotationOffsetY(float nullRotationOffsetY) {
/* 1606 */     this.nullRotationOffsetY = nullRotationOffsetY;
/*      */   }
/*      */ 
/*      */   
/*      */   public float getNullRotationOffsetY() {
/* 1611 */     return this.nullRotationOffsetY;
/*      */   }
/*      */ 
/*      */   
/*      */   protected void initializeAnimationEffects(ColladaModel colladaModel) {
/* 1616 */     if (colladaModel.getColladaAnimationList() != null)
/*      */     {
/* 1618 */       for (Map.Entry<String, ColladaAnimation> it : (Iterable<Map.Entry<String, ColladaAnimation>>)colladaModel.getColladaAnimationList().entrySet()) {
/*      */         
/* 1620 */         ColladaAnimation anim = it.getValue();
/* 1621 */         if (anim != null)
/*      */         {
/* 1623 */           if (anim.getEffect() != null)
/*      */           {
/* 1625 */             for (int i = 0; i < (anim.getEffect()).length; i++) {
/*      */               
/* 1627 */               String effectName = anim.getEffect()[i].customParticleEffect().getName();
/* 1628 */               CustomParticleEffectInfo effectInfo = (CustomParticleEffectInfo)CustomParticleEffectXml.getCustomParticleList().get(effectName);
/*      */ 
/*      */               
/* 1631 */               if (effectInfo != null) {
/*      */                 
/* 1633 */                 anim.getEffect()[i].initialize(world, effectInfo, this, getLayer());
/*      */ 
/*      */               
/*      */               }
/* 1637 */               else if (Options.USE_DEV_DEBUG) {
/*      */                 
/* 1639 */                 logger.log(Level.WARNING, "Could not find the effect: " + effectName);
/*      */               } 
/*      */             } 
/*      */           }
/*      */         }
/*      */       } 
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   protected boolean isAnimatingAction() {
/* 1651 */     return this.isAnimatingAction;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setCalculateAnimationLoop(float actionTimerLength) {
/* 1656 */     this.actionTimerLength = actionTimerLength;
/* 1657 */     this.calculateLoop = true;
/*      */   }
/*      */ 
/*      */   
/*      */   public float getActionTimerLength() {
/* 1662 */     return this.actionTimerLength;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setAnimationTarget(CellRenderable animationTarget) {
/* 1667 */     this.animationTarget = animationTarget;
/*      */   }
/*      */ 
/*      */   
/*      */   public CellRenderable getAnimationTarget() {
/* 1672 */     return this.animationTarget;
/*      */   }
/*      */ 
/*      */   
/*      */   private int calculateAnimationLoop(ColladaAnimation animation) {
/* 1677 */     float loopLength = animation.getLoopEndTime() - animation.getLoopStartTime();
/* 1678 */     float totalLength = animation.getLength();
/*      */     
/* 1680 */     int loopingResult = 0;
/*      */ 
/*      */ 
/*      */     
/* 1684 */     while (totalLength + loopLength < this.actionTimerLength) {
/*      */       
/* 1686 */       loopingResult++;
/* 1687 */       totalLength += loopLength;
/*      */     } 
/*      */     
/* 1690 */     return loopingResult;
/*      */   }
/*      */ 
/*      */   
/*      */   public void animatePitchRoll(float t) {
/* 1695 */     if (this instanceof StaticModelRenderable) {
/*      */       
/* 1697 */       StaticModelRenderable renderable = (StaticModelRenderable)this;
/* 1698 */       renderable.pitch = renderable.pitchOriginal * t;
/* 1699 */       renderable.roll = renderable.rollOriginal * t;
/*      */     }
/* 1701 */     else if (this instanceof MobileModelRenderable) {
/*      */       
/* 1703 */       MobileModelRenderable renderable = (MobileModelRenderable)this;
/* 1704 */       renderable.pitch = renderable.pitchOriginal * t;
/* 1705 */       renderable.roll = renderable.rollOriginal * t;
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   protected int getRarity() {
/* 1711 */     return 0;
/*      */   }
/*      */ 
/*      */   
/*      */   public float getApproximateDiameter() {
/* 1716 */     return this.approximateDiameter;
/*      */   }
/*      */ 
/*      */   
/*      */   public float getApproximateUnmodifiedDiameter() {
/* 1721 */     return this.approximateUnmodifiedDiameter;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isShowEquipmentInHands() {
/* 1729 */     return this.showEquipmentInHands;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setShowEquipmentInHands(boolean showEquipmentInHands) {
/* 1737 */     this.showEquipmentInHands = showEquipmentInHands;
/*      */   }
/*      */ 
/*      */   
/*      */   protected void calculateCurrentLOD(ModelResourceWrapper usedModel) {
/* 1742 */     if (usedModel == null) {
/*      */       return;
/*      */     }
/* 1745 */     if (Options.enableLod.value()) {
/*      */       
/* 1747 */       if (!usedModel.isLoaded()) {
/*      */         return;
/*      */       }
/* 1750 */       if (usedModel.getModelData() instanceof AbstractColladaModelData)
/*      */       {
/* 1752 */         AbstractColladaModelData data = (AbstractColladaModelData)usedModel.getModelData();
/*      */         
/* 1754 */         float optionsLodMultiplier = Options.getLODMultiplier();
/*      */         
/* 1756 */         float lod1Switch = data.getModel().getLod1Switch() * optionsLodMultiplier;
/* 1757 */         float lod2Switch = data.getModel().getLod2Switch() * optionsLodMultiplier;
/* 1758 */         float lod3Switch = data.getModel().getLod3Switch() * optionsLodMultiplier;
/*      */         
/* 1760 */         float lenght = getFastLengthFromPlayer();
/*      */         
/* 1762 */         if (lenght > lod1Switch && lenght < lod2Switch)
/*      */         {
/* 1764 */           setCurrentLodLevel(TriangleMesh.LODLevel.LOD1);
/*      */         }
/* 1766 */         else if (lenght > lod2Switch && lenght < lod3Switch)
/*      */         {
/* 1768 */           setCurrentLodLevel(TriangleMesh.LODLevel.LOD2);
/*      */         }
/* 1770 */         else if (lenght >= lod3Switch)
/*      */         {
/* 1772 */           setCurrentLodLevel(TriangleMesh.LODLevel.LOD3);
/*      */         }
/*      */         else
/*      */         {
/* 1776 */           setCurrentLodLevel(TriangleMesh.LODLevel.NONE);
/*      */         }
/*      */       
/*      */       }
/*      */     
/*      */     } else {
/*      */       
/* 1783 */       this.currentLod = TriangleMesh.LODLevel.NONE;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private final void setCurrentLodLevel(TriangleMesh.LODLevel newLodLevel) {
/* 1790 */     newLodLevel = capLod(newLodLevel);
/*      */     
/* 1792 */     if (newLodLevel == this.currentLod) {
/*      */       return;
/*      */     }
/* 1795 */     this.currentLod = newLodLevel;
/*      */   }
/*      */ 
/*      */   
/*      */   private final TriangleMesh.LODLevel capLod(TriangleMesh.LODLevel lodLevel) {
/* 1800 */     if (!this.hasLod)
/*      */     {
/* 1802 */       return TriangleMesh.LODLevel.NONE;
/*      */     }
/*      */     
/* 1805 */     if (this.maxLod == TriangleMesh.LODLevel.LOD1) {
/*      */       
/* 1807 */       if (lodLevel == TriangleMesh.LODLevel.LOD2 || lodLevel == TriangleMesh.LODLevel.LOD3)
/*      */       {
/* 1809 */         return TriangleMesh.LODLevel.LOD1;
/*      */       }
/*      */       
/* 1812 */       return lodLevel;
/*      */     } 
/*      */     
/* 1815 */     if (this.maxLod == TriangleMesh.LODLevel.LOD2) {
/*      */       
/* 1817 */       if (lodLevel == TriangleMesh.LODLevel.LOD3)
/*      */       {
/* 1819 */         return TriangleMesh.LODLevel.LOD2;
/*      */       }
/*      */       
/* 1822 */       return lodLevel;
/*      */     } 
/*      */     
/* 1825 */     if (this.maxLod == TriangleMesh.LODLevel.LOD3)
/*      */     {
/* 1827 */       return lodLevel;
/*      */     }
/*      */     
/* 1830 */     return TriangleMesh.LODLevel.NONE;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   protected void checkForMaxLod(ModelResourceWrapper loadedModel) {
/* 1836 */     this.hasLod = false;
/* 1837 */     this.maxLod = TriangleMesh.LODLevel.NONE;
/*      */     
/* 1839 */     if (loadedModel == null) {
/*      */       return;
/*      */     }
/* 1842 */     if (loadedModel.getModelData() == null) {
/*      */       return;
/*      */     }
/* 1845 */     if (loadedModel.getModelData() instanceof AbstractColladaModelData) {
/*      */       
/* 1847 */       AbstractColladaModelData data = (AbstractColladaModelData)loadedModel.getModelData();
/*      */       
/* 1849 */       if (data.getModel() != null)
/*      */       {
/* 1851 */         if (data.getModel().getGeometryArray() != null) {
/*      */           
/* 1853 */           ColladaGeometry[] geometry = data.getModel().getGeometryArray();
/*      */           
/* 1855 */           for (int i = 0; i < geometry.length; i++) {
/*      */             
/* 1857 */             if (geometry[i].getTriangleMeshArray() != null) {
/*      */               
/* 1859 */               TriangleMesh[] mesh = geometry[i].getTriangleMeshArray();
/* 1860 */               if (mesh != null)
/*      */               {
/* 1862 */                 for (int j = 0; j < mesh.length; j++) {
/*      */                   
/* 1864 */                   if (mesh[j] != null)
/*      */                   {
/* 1866 */                     if ((mesh[j]).lodLevel != TriangleMesh.LODLevel.NONE) {
/*      */                       
/* 1868 */                       this.hasLod = true;
/*      */                       
/* 1870 */                       if ((mesh[j]).lodLevel == TriangleMesh.LODLevel.LOD1) {
/*      */                         
/* 1872 */                         if (this.maxLod != TriangleMesh.LODLevel.LOD2 && this.maxLod != TriangleMesh.LODLevel.LOD3)
/*      */                         {
/* 1874 */                           this.maxLod = TriangleMesh.LODLevel.LOD1;
/*      */                         }
/*      */                       }
/* 1877 */                       else if ((mesh[j]).lodLevel == TriangleMesh.LODLevel.LOD2) {
/*      */                         
/* 1879 */                         if (this.maxLod != TriangleMesh.LODLevel.LOD3)
/*      */                         {
/* 1881 */                           this.maxLod = TriangleMesh.LODLevel.LOD2;
/*      */                         }
/*      */                       }
/* 1884 */                       else if ((mesh[j]).lodLevel == TriangleMesh.LODLevel.LOD3) {
/*      */                         
/* 1886 */                         this.maxLod = TriangleMesh.LODLevel.LOD3;
/*      */                       } 
/*      */                     } 
/*      */                   }
/*      */                 } 
/*      */               }
/*      */             } 
/*      */           } 
/*      */         } 
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public float getOffsetScale() {
/* 1901 */     return this.offsetScale;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setOffsetScale(float offsetScale) {
/* 1906 */     this.offsetScale = offsetScale;
/*      */   }
/*      */ 
/*      */   
/*      */   public final void setTransparency(boolean transparent, int type, float alpha) {
/* 1911 */     this.transparent = (alpha > 0.05F) ? transparent : false;
/* 1912 */     this.transparencyType = type;
/* 1913 */     this.transparencyAlpha = alpha;
/*      */   }
/*      */ 
/*      */   
/*      */   public final void setTransparency(boolean transparent) {
/* 1918 */     this.transparent = transparent;
/*      */   }
/*      */ 
/*      */   
/*      */   public final boolean isTransparent() {
/* 1923 */     return this.transparent;
/*      */   }
/*      */ 
/*      */   
/*      */   public final int getTransparencyType() {
/* 1928 */     return this.transparencyType;
/*      */   }
/*      */ 
/*      */   
/*      */   public final float getTransparencyAlpha() {
/* 1933 */     return this.transparencyAlpha;
/*      */   }
/*      */ 
/*      */   
/*      */   protected void addTexturepathToDevText(PickData pd) {
/* 1938 */     if (!Options.SHOW_GRAPHICS_DEBUG) {
/*      */       return;
/*      */     }
/*      */ 
/*      */ 
/*      */     
/* 1944 */     if (world.getServerConnection().isDev())
/*      */     {
/* 1946 */       if (getModelWrapper() != null)
/*      */       {
/* 1948 */         if (getModelWrapper().getModelData() != null)
/*      */         {
/* 1950 */           if (getModelWrapper().getModelData() instanceof AbstractColladaModelData) {
/*      */             
/* 1952 */             AbstractColladaModelData abstractModelData = (AbstractColladaModelData)getModelWrapper().getModelData();
/* 1953 */             Map<ColladaMaterial, ResourceTexture> loadedTextureList = abstractModelData.getLoadedTextures();
/*      */             
/* 1955 */             if (loadedTextureList != null)
/*      */             {
/* 1957 */               for (ResourceTexture currentTexture : loadedTextureList.values()) {
/*      */                 
/* 1959 */                 if (currentTexture != null)
/*      */                 {
/* 1961 */                   pd.addDevText("Texture: " + currentTexture.getUrl(), world.getServerConnection().isDev());
/*      */                 }
/*      */               } 
/*      */             }
/*      */           } 
/*      */         }
/*      */       }
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean canPlaceOn() {
/* 1973 */     return false;
/*      */   }
/*      */   
/*      */   public void updated() {}
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\cell\CellRenderable.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */