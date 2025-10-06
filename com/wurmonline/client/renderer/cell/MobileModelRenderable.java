/*      */ package com.wurmonline.client.renderer.cell;
/*      */ 
/*      */ import com.wurmonline.client.options.Options;
/*      */ import com.wurmonline.client.renderer.Color;
/*      */ import com.wurmonline.client.renderer.CreatureConditionsXml;
/*      */ import com.wurmonline.client.renderer.Frustum;
/*      */ import com.wurmonline.client.renderer.ItemColorsXml;
/*      */ import com.wurmonline.client.renderer.Matrix;
/*      */ import com.wurmonline.client.renderer.ModelRenderMode;
/*      */ import com.wurmonline.client.renderer.OutlineColors;
/*      */ import com.wurmonline.client.renderer.RenderVector;
/*      */ import com.wurmonline.client.renderer.backend.Primitive;
/*      */ import com.wurmonline.client.renderer.backend.Queue;
/*      */ import com.wurmonline.client.renderer.backend.RenderState;
/*      */ import com.wurmonline.client.renderer.effects.CustomParticleEffect;
/*      */ import com.wurmonline.client.renderer.effects.CustomParticleEffectInfo;
/*      */ import com.wurmonline.client.renderer.effects.CustomParticleEffectXml;
/*      */ import com.wurmonline.client.renderer.effects.Effect;
/*      */ import com.wurmonline.client.renderer.model.AnimationData;
/*      */ import com.wurmonline.client.renderer.model.ModelDataBounds;
/*      */ import com.wurmonline.client.renderer.model.ModelLoadListener;
/*      */ import com.wurmonline.client.renderer.model.ModelResourceLoader;
/*      */ import com.wurmonline.client.renderer.model.ModelResourceWrapper;
/*      */ import com.wurmonline.client.renderer.model.collada.AbstractColladaModelData;
/*      */ import com.wurmonline.client.renderer.model.collada.ColladaAnimationHandler;
/*      */ import com.wurmonline.client.renderer.model.collada.ColladaModelData;
/*      */ import com.wurmonline.client.renderer.model.collada.animation.ColladaAnimation;
/*      */ import com.wurmonline.client.renderer.model.collada.importer.ColladaModel;
/*      */ import com.wurmonline.client.renderer.model.collada.importer.TriangleMesh;
/*      */ import com.wurmonline.client.renderer.model.collada.math.Matrix4f;
/*      */ import com.wurmonline.client.resources.textures.BuiltinTexture;
/*      */ import com.wurmonline.client.sound.MovementSound;
/*      */ import com.wurmonline.client.timing.IFloat;
/*      */ import com.wurmonline.client.timing.IRotFloat;
/*      */ import com.wurmonline.client.util.ColorPicker;
/*      */ import com.wurmonline.client.util.SecureStrings;
/*      */ import com.wurmonline.math.Quaternion;
/*      */ import com.wurmonline.math.Transform;
/*      */ import com.wurmonline.math.Vector3f;
/*      */ import com.wurmonline.shared.constants.BridgeConstants;
/*      */ import java.util.Random;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public abstract class MobileModelRenderable
/*      */   extends CellRenderable
/*      */   implements ModelLoadListener
/*      */ {
/*      */   static final int X = 0;
/*      */   static final int Y = 1;
/*      */   static final int H = 2;
/*      */   static final int YAW = 3;
/*      */   static final int PITCH = 4;
/*      */   static final int ROLL = 5;
/*   69 */   static final float[] upNormal = new float[] { 0.0F, 0.0F, 1.0F };
/*      */   
/*   71 */   static final Random rand = new Random();
/*      */ 
/*      */   
/*   74 */   private static float WHEEL_SOUND_LENGTH = 0.6F;
/*      */   
/*      */   private float x;
/*      */   
/*      */   private float h;
/*      */   
/*      */   private float y;
/*   81 */   public float pitch = 0.0F;
/*      */   
/*   83 */   float roll = 0.0F;
/*      */ 
/*      */   
/*      */   private float yaw;
/*      */ 
/*      */   
/*      */   private int oldTilex;
/*      */ 
/*      */   
/*      */   private int oldTiley;
/*      */ 
/*      */   
/*      */   private int oldLayer;
/*      */ 
/*      */   
/*      */   private SecureStrings modelName;
/*      */ 
/*      */   
/*      */   private ModelResourceWrapper model;
/*      */ 
/*      */   
/*      */   int layer;
/*      */ 
/*      */   
/*      */   private boolean onGround = false;
/*      */ 
/*      */   
/*      */   private float xScale;
/*      */ 
/*      */   
/*      */   private float hScale;
/*      */ 
/*      */   
/*      */   private float yScale;
/*      */   
/*  118 */   float[] offsets = new float[3];
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  123 */   IFloat[] interTickOffset = new IFloat[] { new IFloat(), new IFloat(), new IFloat() };
/*      */ 
/*      */ 
/*      */   
/*  127 */   float[] posTargets = new float[6];
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  132 */   float[] oldPosTargets = new float[6];
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  137 */   float[] oldTargetDiff = new float[6];
/*      */ 
/*      */   
/*  140 */   IFloat[] interTickPos = new IFloat[] { new IFloat(), new IFloat(), new IFloat(), (IFloat)new IRotFloat(0.0F), (IFloat)new IRotFloat(0.0F), (IFloat)new IRotFloat(0.0F) };
/*      */ 
/*      */   
/*      */   private boolean isTarget = false;
/*      */ 
/*      */   
/*      */   private boolean isCollidable = false;
/*      */ 
/*      */   
/*      */   private MountOffsets mountOffsets;
/*      */ 
/*      */   
/*      */   MovementData movementData;
/*      */ 
/*      */   
/*      */   CreatureCellRenderable carrierCreature;
/*      */ 
/*      */   
/*      */   boolean hitched = false;
/*      */ 
/*      */   
/*      */   private MountItems mountItems;
/*      */ 
/*      */   
/*      */   boolean positionSet = true;
/*      */ 
/*      */   
/*      */   private boolean hasPlayerBodyAttached = false;
/*      */ 
/*      */   
/*  170 */   private int rarity = 0;
/*      */   
/*  172 */   protected final Transform renderTransform = new Transform();
/*  173 */   protected final Matrix renderModel = new Matrix();
/*  174 */   protected final RenderState renderState = new RenderState();
/*  175 */   protected final RenderState renderStatePick = new RenderState();
/*  176 */   private final Color renderColor = new Color();
/*  177 */   private final Quaternion rotQuat = new Quaternion();
/*      */   
/*      */   private Color secondaryColor;
/*      */   
/*      */   private Color materialColor;
/*      */   
/*  183 */   private final Transform nullTransform = new Transform();
/*  184 */   private final Transform localTransform = new Transform();
/*      */ 
/*      */ 
/*      */   
/*      */   private boolean doAnimTick = true;
/*      */ 
/*      */ 
/*      */   
/*      */   protected boolean isCreature = false;
/*      */ 
/*      */ 
/*      */   
/*      */   private boolean solid = true;
/*      */ 
/*      */ 
/*      */   
/*      */   private float paintRed;
/*      */ 
/*      */ 
/*      */   
/*      */   private float paintGreen;
/*      */ 
/*      */ 
/*      */   
/*      */   private float paintBlue;
/*      */ 
/*      */ 
/*      */   
/*      */   private float paintAlpha;
/*      */ 
/*      */   
/*      */   private int blendTimer;
/*      */ 
/*      */   
/*      */   private boolean blendToStop;
/*      */ 
/*      */   
/*      */   private boolean blendToStart;
/*      */ 
/*      */   
/*      */   private boolean oldIsSwimming;
/*      */ 
/*      */   
/*      */   private AnimationData lastMoveAnim;
/*      */ 
/*      */ 
/*      */   
/*      */   public void loadMaterialColor() {
/*  232 */     this.materialColor = ItemColorsXml.findItemColor(this.modelName.toString());
/*  233 */     if (this.materialColor == null && this instanceof CreatureCellRenderable) {
/*      */       
/*  235 */       CreatureCellRenderable creature = (CreatureCellRenderable)this;
/*  236 */       if (creature.getCreatureData() == null)
/*      */         return; 
/*  238 */       this.materialColor = CreatureConditionsXml.findConditionColor(creature.getCreatureData().getModifier());
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void initialize() {
/*  244 */     this.model.addLoadListener(this);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final boolean wantsGameTicks() {
/*  254 */     return true;
/*      */   }
/*      */   public final void setPaint(float r, float g, float b, float a, int paintMode) { if (paintMode == 1) { if (r == -1.0F && b == -1.0F && g == -1.0F) { this.secondaryColor = null; } else { this.secondaryColor = new Color(r, g, b, a); }  return; }  if (a == 0.0F) { this.paintRed = -1.0F; this.paintGreen = -1.0F; this.paintBlue = -1.0F; this.paintAlpha = -1.0F; } else { this.paintRed = r; this.paintGreen = g; this.paintBlue = b; this.paintAlpha = a; if (this.isCreature) overrideMaskTextures();  }  }
/*  257 */   public final void overrideMaskTextures() { if (this.model != null && this.model.isLoaded()) { ColladaModel rmodel = ((ColladaModelData)getModelWrapper().getModelData()).getModel(); if (rmodel.getGeometryArray() != null) for (int i = 0; i < (rmodel.getGeometryArray()).length; i++) { if (rmodel.getGeometryArray()[i].getTriangleMeshArray() != null) for (int j = 0; j < (rmodel.getGeometryArray()[i].getTriangleMeshArray()).length; j++) { if (rmodel.getGeometryArray()[i].getTriangleMeshArray()[j].getMaskTexture() != null) rmodel.getGeometryArray()[i].getTriangleMeshArray()[j].setMaskTexture(BuiltinTexture.getFullColorMask());  }   }   }  } public final void setScale(float xScale, float hScale, float yScale) { this.xScale = xScale; this.hScale = hScale; this.yScale = yScale; setVolumeFromModel(); } public void setRarity(byte newRarity) { this.rarity = newRarity; } protected int getRarity() { return this.rarity; } public final void setPos(float xPos, float zPos, float yPos) { super.setPos(xPos, zPos, yPos); } public final void setTarget(boolean target) { this.isTarget = target; } protected void updatePos() { if (this.oldTilex != (int)Math.floor((this.x / 4.0F)) || this.oldTiley != (int)Math.floor((this.y / 4.0F)) || this.layer != this.oldLayer); if (!isOnGround()) { setVolumeFromModel(); return; }  float oldH = this.h; if (this.layer >= 0) { this.h = world.getNearTerrainBuffer().getInterpolatedHeight(this.x, this.y); } else { this.h = world.getCaveBuffer().getInterpolatedFloor(this.x, this.y); }  if (this.h != oldH) if (this.cell != null) this.cell.mobileMoved(this);   setVolumeFromModel(); } MobileModelRenderable(SecureStrings modelName, float x, float h, float y, float rot, int layer) { this.paintRed = -1.0F; this.paintGreen = -1.0F; this.paintBlue = -1.0F; this.paintAlpha = -1.0F;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1150 */     this.blendTimer = 0;
/* 1151 */     this.blendToStop = false;
/* 1152 */     this.blendToStart = false;
/* 1153 */     this.oldIsSwimming = false;
/* 1154 */     this.lastMoveAnim = null; this.movementData = new MovementData(null, 0.0F, MovementSound.MovementType.WALK); this.modelName = modelName; this.x = x; this.h = h; this.y = y; this.yaw = rot; this.layer = layer; this.approximateDiameter = 0.0F; this.approximateUnmodifiedDiameter = 0.0F; setOnGround((h == -3000.0F)); setPos(x, h, y); setPaint(-1.0F, -1.0F, -1.0F, 0.0F, 1); setScale(1.0F, 1.0F, 1.0F); getVolume().set(x - 2.0F, h - 2.0F, y - 2.0F, x + 2.0F, h + 2.0F, y + 2.0F); if (this.mountOffsets == null) this.mountOffsets = new MountOffsets();  String name = modelName.toString(); this.model = ModelResourceLoader.getModel(name); loadMaterialColor(); this.hasLod = false; this.currentLod = TriangleMesh.LODLevel.NONE; this.maxLod = TriangleMesh.LODLevel.NONE; }
/*      */   public void posUpdated() { setPos(this.x, this.h, this.y); }
/*      */   public void render(Queue queue) { calculateCurrentLOD(this.model); this.doAnimTick = true; if (this.model.isLoaded()) { Color actualMaterialColor = hasColor() ? Color.ONE : this.materialColor; renderAttachedNulls(queue); this.model.render(queue, this.renderModel, getRenderColor(), getGlowColor(), this.secondaryColor, actualMaterialColor, this.renderState, ModelRenderMode.RENDER_NORMAL, getRarity(), 0.0F, this.currentLod); }  }
/*      */   public void pick(Queue queue, boolean rough) { if (!this.solid) return;  if (this.model.isLoaded()) { if (!rough) { this.model.render(queue, this.renderModel, ColorPicker.colorCurrent(), null, null, null, this.renderStatePick, ModelRenderMode.RENDER_SOLID, 0, 0.0F, this.currentLod); } else { this.model.renderPickingBounds(queue, this.renderModel, true); }  if (this instanceof PlayerCellRenderable) ((PlayerCellRenderable)this).renderEquipmentForPicking(queue, this.renderStatePick, ColorPicker.colorCurrent());  }  }
/* 1158 */   public void renderPicked(Queue queue, RenderState state, Color color) { if (this.model.isLoaded()) { this.model.render(queue, this.renderModel, color, null, null, null, state, ModelRenderMode.RENDER_SOLID, 0, 0.0F, this.currentLod); if (this instanceof PlayerCellRenderable) ((PlayerCellRenderable)this).renderAllEquipment(queue, state, color, ModelRenderMode.RENDER_SOLID);  }  } protected void renderShadow(Queue queue) { if (isTransparent()) return;  if (this.model.isLoaded()) { this.model.render(queue, this.renderModel, null, null, null, null, this.renderState, ModelRenderMode.RENDER_SHADOW, 0, 0.0F, this.currentLod); if (this instanceof PlayerCellRenderable) ((PlayerCellRenderable)this).renderAllEquipment(queue, this.renderState, (Color)null, ModelRenderMode.RENDER_SHADOW);  }  } public boolean hasColor() { return (this.paintRed >= 0.0F); } public Color getOutlineColor() { return OutlineColors.NEUTRAL; } public void animTick() { if (this.doAnimTick && this.model.isLoaded()) { applyAnim(); this.doAnimTick = false; }  } public boolean isSwimming() { if (getHPos() <= getSwimHeightModified())
/*      */     {
/* 1160 */       if (Math.abs(this.movementData.getWalkSpeed()) > 0.002D)
/*      */       {
/* 1162 */         return true;
/*      */       }
/*      */     }
/*      */     
/* 1166 */     return false; } public void gameTick() { super.gameTick(); if (this.model.hasAnimation()) setVolumeFromModel();  } protected void prepareRender() { if (this.model.isLoaded()) { if (isTransparent()) { this.renderColor.set(1.0F, 1.0F, 1.0F, 1.0F - getTransparencyAlpha()); if (getTransparencyType() == 1) { this.renderState.blendmode = Primitive.BlendMode.ALPHAADD; } else { this.renderState.blendmode = Primitive.BlendMode.ALPHABLEND; }  this.renderState.depthwrite = false; } else { if (this.paintRed > 0.0F) { this.renderColor.set(this.paintRed, this.paintGreen, this.paintBlue, this.paintAlpha); } else { this.renderColor.set(1.0F, 1.0F, 1.0F, 1.0F); }  this.renderState.blendmode = Primitive.BlendMode.OPAQUE; this.renderState.depthwrite = true; }  if (this instanceof PlayerCellRenderable) { PlayerCellRenderable p = (PlayerCellRenderable)this; if (this.carrierCreature == null) { this.renderTransform.rotation.fromAngles(0.0F, (float)Math.toRadians(this.yaw), 0.0F); if (this.pitch != 0.0F) { this.rotQuat.fromAngles((float)Math.toRadians(this.pitch), 0.0F, 0.0F); this.renderTransform.rotation.mult(this.rotQuat); }  if (this.roll != 0.0F) { this.rotQuat.fromAngles(0.0F, 0.0F, (float)Math.toRadians(this.roll)); this.renderTransform.rotation.mult(this.rotQuat); }  } else { this.renderTransform.rotation.fromAngles(0.0F, (float)Math.toRadians(this.carrierCreature.getRot()), 0.0F); this.renderTransform.rotation.identity(); }  } else { this.renderTransform.rotation.fromAngles(0.0F, (float)Math.toRadians(this.yaw), 0.0F); if (this.pitch != 0.0F) { this.rotQuat.fromAngles((float)Math.toRadians(this.pitch), 0.0F, 0.0F); this.renderTransform.rotation.mult(this.rotQuat); }  if (this.roll != 0.0F) { this.rotQuat.fromAngles(0.0F, 0.0F, (float)Math.toRadians(this.roll)); this.renderTransform.rotation.mult(this.rotQuat); }  }  this.renderTransform.translation.set(this.x - world.getRenderOriginX(), this.h, this.y - world.getRenderOriginY()); this.renderModel.fromTransformAndNonUniformScale(this.renderTransform, this.xScale + getOffsetScale(), this.hScale + getOffsetScale(), this.yScale + getOffsetScale()); if (this.carrierCreature != null && !this.hitched) addMountTransforms();  }  super.prepareRender(); } public void addMountTransforms() { if (this.carrierCreature == null || !getModelWrapper().isCollada()) return;  MountOffsets offset = getMountOffset(); if (!offset.hasCarrierCreatureMountJoint()) return;  float cpitch = this.carrierCreature.getPitch(); float cyaw = this.carrierCreature.getRot(); float croll = this.carrierCreature.getRoll(); this.nullTransform.rotation.fromAngles(0.0F, (float)Math.toRadians(cyaw), 0.0F); if (cpitch != 0.0F) { this.localTransform.rotation.fromAngles((float)Math.toRadians(cpitch), 0.0F, 0.0F); this.nullTransform.rotation.mult(this.localTransform.rotation); }  if (croll != 0.0F) { this.localTransform.rotation.fromAngles(0.0F, 0.0F, (float)Math.toRadians(croll)); this.nullTransform.rotation.mult(this.localTransform.rotation); }  this.localTransform.translation.set(offset.getMountOffsetX(), offset.getMountOffsetH(), offset.getMountOffsetY()); this.nullTransform.rotation.rotate(this.localTransform.translation, this.nullTransform.translation); this.nullTransform.translation.addLocal(this.renderTransform.translation); this.renderTransform.rotation.fromAngles(0.0F, (float)Math.toRadians(offset.getMountJointRotationOffset()), 0.0F); this.nullTransform.rotation.mult(this.renderTransform.rotation); this.renderModel.fromTransform(this.nullTransform); }
/*      */   public MountOffsets getMountOffset() { return this.mountOffsets; }
/*      */   protected void setMountOffset(MountOffsets mountOffsets) { this.mountOffsets = mountOffsets; }
/*      */   public int getLayer() { return this.layer; }
/*      */   public final void changeModel(SecureStrings newModelName) { if (this.modelName.toString().equals(newModelName.toString())) return;  this.modelName = newModelName; this.model.removeLoadListener(this); if (this.model.isLoaded()) if (this.model.getModelData().hasAnimation()) ColladaAnimationHandler.getInstance().addToRemoveSynchQue(this);   this.model = ModelResourceLoader.getModel(newModelName.toString()); this.model.addLoadListener(this); setVolumeFromModel(); }
/*      */   public final ModelResourceWrapper getModelWrapper() { return this.model; }
/* 1172 */   public boolean applyMoveAnimation() { if ((this.carrierCreature == null && Math.abs(this.movementData.getWalkSpeed()) > 0.002D) || (this.hitched && 
/* 1173 */       Math.abs(this.carrierCreature.getMovementData().getWalkSpeed()) > 0.002D)) {
/*      */       
/* 1175 */       boolean isSwimming = false;
/*      */       
/* 1177 */       if (getHPos() <= getSwimHeightModified())
/*      */       {
/* 1179 */         isSwimming = true;
/*      */       }
/*      */       
/* 1182 */       AnimationData anim = this.movementData.getWalkAnim();
/*      */       
/* 1184 */       if (anim != null)
/*      */       {
/* 1186 */         float wsp = this.movementData.getWalkSpeed();
/* 1187 */         float t = this.movementData.getWalkTime().getValue(world.getTickFraction());
/*      */         
/* 1189 */         if (this.hitched) {
/*      */           
/* 1191 */           t = this.carrierCreature.getMovementData().getWalkTime().getValue(world.getTickFraction());
/* 1192 */           wsp = this.carrierCreature.getMovementData().getWalkSpeed();
/*      */         } 
/*      */         
/* 1195 */         float switchToWalkAnim = 0.1F;
/* 1196 */         float switchToRunAnim = 0.16F;
/* 1197 */         if (getModelWrapper().isLoaded())
/*      */         {
/* 1199 */           if (getModelWrapper().getModelData() instanceof ColladaModelData) {
/*      */             
/* 1201 */             ColladaModelData modelData = (ColladaModelData)getModelWrapper().getModelData();
/* 1202 */             float modifier = modelData.getModel().getMoveAnimationSpeedModifier();
/* 1203 */             switchToWalkAnim = modelData.getModel().getSwitchToWalkSpeed();
/* 1204 */             switchToRunAnim = modelData.getModel().getSwitchToRunSpeed();
/*      */ 
/*      */             
/* 1207 */             if (modifier != 0.0F)
/*      */             {
/* 1209 */               t *= modifier;
/*      */             }
/*      */           } 
/*      */         }
/*      */         
/* 1214 */         t -= (int)t;
/*      */         
/* 1216 */         if (t < 0.0F) {
/* 1217 */           t = 1.0F + t;
/*      */         }
/*      */         
/* 1220 */         if (t < 0.49F && this.movementData.getNumsteps() == 2) {
/* 1221 */           this.movementData.setNumsteps(0);
/*      */         }
/* 1223 */         float timeToUse = t;
/* 1224 */         this.movementData.setLastWalkTimeUsed(timeToUse);
/*      */         
/* 1226 */         AnimationData animation = anim;
/* 1227 */         AnimationData blendAnim = this.movementData.getWalkAnim();
/*      */         
/* 1229 */         if (this.lastMoveAnim != null)
/*      */         {
/* 1231 */           if (this.lastMoveAnim instanceof ColladaAnimation)
/*      */           {
/* 1233 */             blendAnim = this.lastMoveAnim;
/*      */           }
/*      */         }
/*      */         
/* 1237 */         if (animation instanceof ColladaAnimation) {
/*      */           
/* 1239 */           float currentWalkSpeed = Math.abs(this.movementData.getWalkSpeed());
/*      */           
/* 1241 */           if (isSwimming) {
/*      */             
/* 1243 */             animation = this.movementData.getCurrentSwimAnim(false, false);
/*      */             
/* 1245 */             if (animation == null)
/*      */             {
/* 1247 */               animation = getGroundMovementAnim(currentWalkSpeed, switchToWalkAnim, switchToRunAnim);
/*      */             }
/*      */           }
/*      */           else {
/*      */             
/* 1252 */             animation = getGroundMovementAnim(currentWalkSpeed, switchToWalkAnim, switchToRunAnim);
/*      */           } 
/*      */ 
/*      */ 
/*      */           
/* 1257 */           if (animation != null)
/*      */           {
/* 1259 */             if (blendAnim != animation) {
/*      */               
/* 1261 */               if (blendAnim instanceof ColladaAnimation && animation instanceof ColladaAnimation)
/*      */               {
/* 1263 */                 blendMovementAnims((ColladaAnimation)blendAnim, (ColladaAnimation)animation, timeToUse);
/*      */               
/*      */               }
/*      */               else
/*      */               {
/*      */                 
/* 1269 */                 animation.apply(timeToUse);
/* 1270 */                 this.lastMoveAnim = animation;
/* 1271 */                 this.blendTimer = 0;
/*      */               }
/*      */             
/*      */             } else {
/*      */               
/* 1276 */               animation.apply(timeToUse);
/* 1277 */               this.lastMoveAnim = animation;
/* 1278 */               this.blendTimer = 0;
/*      */             
/*      */             }
/*      */ 
/*      */           
/*      */           }
/*      */         }
/* 1285 */         else if (animation != null) {
/*      */           
/* 1287 */           animation.apply(timeToUse);
/*      */         } 
/*      */ 
/*      */         
/* 1291 */         this.oldIsSwimming = isSwimming;
/* 1292 */         applyMoveSound(t, wsp);
/*      */         
/* 1294 */         this.blendToStop = true;
/* 1295 */         setIsWalking(true);
/*      */         
/* 1297 */         resetIdleAnimationSwitch();
/*      */ 
/*      */         
/* 1300 */         if (anim instanceof ColladaAnimation && getIdleAnimation() instanceof ColladaAnimation)
/*      */         {
/* 1302 */           if (getCurrentAnimation() != null) {
/*      */             
/* 1304 */             ColladaAnimation current = (ColladaAnimation)getCurrentAnimation();
/* 1305 */             if (current != null)
/*      */             {
/* 1307 */               if (this.blendToStart) {
/*      */                 
/* 1309 */                 AnimationData swimAnimData = this.movementData.getCurrentSwimAnim(false, false);
/* 1310 */                 if (isSwimming && swimAnimData != null) {
/*      */                   
/* 1312 */                   current.setBlending(swimAnimData.getName());
/*      */                 }
/*      */                 else {
/*      */                   
/* 1316 */                   current.setBlending(anim.getName());
/*      */                 } 
/* 1318 */                 this.blendToStart = false;
/*      */               } 
/*      */               
/* 1321 */               if (current.getBlendBetween())
/*      */               {
/* 1323 */                 setIsWalking(false);
/* 1324 */                 return false;
/*      */               }
/*      */             
/*      */             }
/*      */           
/*      */           }
/* 1330 */           else if (getCurrentReadyOrIdleAnimation() != null) {
/*      */             
/* 1332 */             if (this.blendToStart) {
/*      */               
/* 1334 */               AnimationData swimAnimData = this.movementData.getCurrentSwimAnim(false, false);
/* 1335 */               if (isSwimming && swimAnimData != null) {
/*      */                 
/* 1337 */                 getCurrentReadyOrIdleAnimation().setBlending(swimAnimData.getName());
/*      */               }
/*      */               else {
/*      */                 
/* 1341 */                 getCurrentReadyOrIdleAnimation().setBlending(anim.getName());
/*      */               } 
/*      */               
/* 1344 */               this.blendToStart = false;
/*      */             } 
/*      */             
/* 1347 */             if (getCurrentReadyOrIdleAnimation().getBlendBetween()) {
/*      */               
/* 1349 */               setIsWalking(false);
/* 1350 */               return false;
/*      */             } 
/*      */           } 
/*      */         }
/*      */ 
/*      */         
/* 1356 */         if (this instanceof CreatureCellRenderable && anim instanceof ColladaAnimation) {
/*      */           
/* 1358 */           if (((CreatureCellRenderable)this).hasTarget())
/*      */           {
/*      */ 
/*      */             
/* 1362 */             return false;
/*      */           }
/* 1364 */           if (((CreatureCellRenderable)this).blendReadyStance) {
/*      */             
/* 1366 */             ((CreatureCellRenderable)this).blendReadyStance = false;
/* 1367 */             return false;
/*      */           } 
/*      */         } 
/*      */         
/* 1371 */         return true;
/*      */       
/*      */       }
/*      */     
/*      */     }
/* 1376 */     else if (this.movementData.getWalkAnim() instanceof ColladaAnimation && this.blendToStop && this.movementData
/* 1377 */       .getFootstepType() != MovementSound.MovementType.ROLL) {
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1382 */       ColladaAnimation anim = null;
/* 1383 */       if (this.lastMoveAnim instanceof ColladaAnimation)
/*      */       {
/* 1385 */         anim = (ColladaAnimation)this.lastMoveAnim;
/*      */       }
/*      */       
/* 1388 */       ColladaAnimation readyOrIdle = getCurrentReadyOrIdleAnimation();
/* 1389 */       if (readyOrIdle == getIdleAnimation() || readyOrIdle == getIdleSwimAnimation())
/*      */       {
/* 1391 */         if (getIdleAnimation() != null && getIdleAnimation() instanceof ColladaAnimation) {
/*      */           
/* 1393 */           readyOrIdle = (ColladaAnimation)getIdleAnimation();
/* 1394 */           setCurrentReadyOrIdleAnimation(readyOrIdle);
/*      */         } 
/*      */       }
/*      */       
/* 1398 */       if (getHPos() <= getSwimHeightModified())
/*      */       {
/* 1400 */         if (readyOrIdle == getIdleAnimation() || readyOrIdle == getIdleSwimAnimation())
/*      */         {
/* 1402 */           if (getIdleSwimAnimation() != null && getIdleSwimAnimation() instanceof ColladaAnimation) {
/*      */             
/* 1404 */             readyOrIdle = (ColladaAnimation)getIdleSwimAnimation();
/* 1405 */             setCurrentReadyOrIdleAnimation(readyOrIdle);
/*      */           } 
/*      */         }
/*      */       }
/*      */       
/* 1410 */       if (anim != null && readyOrIdle != null)
/*      */       {
/* 1412 */         anim.setBlending(readyOrIdle.getName());
/* 1413 */         this.lastMoveAnim = (AnimationData)anim;
/* 1414 */         this.blendToStop = false;
/* 1415 */         resetIdleAnimationSwitch();
/*      */ 
/*      */         
/* 1418 */         return false;
/*      */       }
/*      */     
/* 1421 */     } else if (this.carrierCreature != null) {
/*      */       
/* 1423 */       boolean hasTarget = false;
/* 1424 */       if (this instanceof CreatureCellRenderable)
/*      */       {
/* 1426 */         hasTarget = ((CreatureCellRenderable)this).hasTarget();
/*      */       }
/* 1428 */       if (this instanceof PlayerCellRenderable)
/*      */       {
/* 1430 */         if (((PlayerCellRenderable)this).getMountOffset() != null) {
/*      */ 
/*      */ 
/*      */           
/* 1434 */           if (!((PlayerCellRenderable)this).getMountOffset().hasCarrierCreatureMountJoint())
/*      */           {
/* 1436 */             return false;
/*      */           }
/* 1438 */           if (((PlayerCellRenderable)this).getMountOffset().isStanding())
/*      */           {
/* 1440 */             return false;
/*      */           }
/*      */         } 
/*      */       }
/*      */       
/* 1445 */       String rideAnimName = "ride." + this.carrierCreature.getCreatureData().getModelName().toString();
/*      */       
/* 1447 */       AnimationData anim = getAnimation(rideAnimName);
/*      */       
/* 1449 */       if (anim != null && anim instanceof ColladaAnimation)
/*      */       {
/* 1451 */         anim.addToModel();
/* 1452 */         ((ColladaAnimation)anim).applyLooping(0.0F);
/* 1453 */         setIsWalking(true);
/*      */ 
/*      */         
/* 1456 */         if (hasTarget)
/*      */         {
/* 1458 */           return false;
/*      */         }
/*      */ 
/*      */         
/* 1462 */         return true;
/*      */       
/*      */       }
/*      */ 
/*      */     
/*      */     }
/* 1468 */     else if (this.movementData.getFootstepType() == MovementSound.MovementType.ROLL) {
/*      */       
/* 1470 */       if (this.movementData.getWalkAnim() != null)
/*      */       {
/* 1472 */         this.movementData.getWalkAnim().apply(this.movementData.getLastWalkTimeUsed());
/* 1473 */         setIsWalking(false);
/* 1474 */         return true;
/*      */       }
/*      */     
/*      */     }
/*      */     else {
/*      */       
/* 1480 */       this.movementData.getWalkTime().setValue(0.0F);
/*      */     } 
/*      */     
/* 1483 */     this.blendToStart = true;
/* 1484 */     setIsWalking(false);
/*      */     
/* 1486 */     return false; } public final SecureStrings getModelName() { return this.modelName; }
/*      */   public final boolean isLoaded() { return (this.model != null && this.model.isLoaded()); }
/*      */   protected final void setVolumeFromModel() { if (!isLoaded())
/*      */       return;  boolean ROUGH_VOLUMES = true; ModelDataBounds modelDataBounds = this.model.getPickingBounds(); float halfSize = Math.max(modelDataBounds.getSizeX(), Math.max(modelDataBounds.getSizeH(), modelDataBounds.getSizeY())) / 2.0F; halfSize *= Math.max(getXScale(), Math.max(getYScale(), getHScale())); float addH = (float)Math.cos(Math.toRadians(this.pitch)) * halfSize; halfSize += addH / 1.5F; if (getCarrierCreature() != null && getModelWrapper().isCollada() && getMountOffset().hasCarrierCreatureMountJoint())
/*      */       halfSize += Math.max(Math.max(getMountOffset().getMountOffsetX(), getMountOffset().getMountOffsetH()), getMountOffset().getMountOffsetY());  getVolume().set(this.x - halfSize, this.h - halfSize, this.y - halfSize, this.x + halfSize, this.h + halfSize, this.y + halfSize); }
/*      */   public boolean wantNewModelCopy() { return false; }
/* 1492 */   private AnimationData getGroundMovementAnim(float currentWalkSpeed, float switchToWalkAnim, float switchToRunAnim) { if (currentWalkSpeed < switchToWalkAnim)
/*      */     {
/* 1494 */       return this.movementData.getWalkAnim();
/*      */     }
/* 1496 */     if (this.movementData.getRunAnim() != null && currentWalkSpeed > switchToRunAnim)
/*      */     {
/* 1498 */       return this.movementData.getRunAnim();
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1504 */     if (this.oldIsSwimming)
/*      */     {
/* 1506 */       return this.movementData.getWalkAnim();
/*      */     }
/*      */     
/* 1509 */     if (this.lastMoveAnim == null)
/*      */     {
/* 1511 */       return this.movementData.getWalkAnim();
/*      */     }
/*      */     
/* 1514 */     return this.lastMoveAnim; } public void modelLoaded(ModelResourceWrapper loadedModel) { this.model = loadedModel; setIdleAnimation(getModelWrapper().getAnimation("idle")); setIdleSwimAnimation(getModelWrapper().getAnimation("idleSwim")); this.movementData.setWalkAnim(getModelWrapper().getAnimation("walk")); this.movementData.setRunAnim(getModelWrapper().getAnimation("run")); this.movementData.setRidingAnim(getModelWrapper().getAnimation("ride")); this.movementData.setSwimAnim(getModelWrapper().getAnimation("swim")); this.movementData.setSwimBackwardsAnim(getModelWrapper().getAnimation("swimBackwards")); this.movementData.setFootstepType(MovementSound.MovementType.WALK); if (this.movementData.getWalkAnim() == null) { this.movementData.setWalkAnim(getModelWrapper().getAnimation("wheel")); this.movementData.setFootstepType(MovementSound.MovementType.ROLL); if (this.movementData.getWalkAnim() == null) { this.movementData.setWalkAnim(getModelWrapper().getAnimation("sail")); this.movementData.setFootstepType(MovementSound.MovementType.FLOAT); }  }  if (getMountOffset() == null) setMountOffset(new MountOffsets());  if (loadedModel.isCollada()) { ColladaModelData colladaModelData = (ColladaModelData)loadedModel.getModelData(); if (getIdleAnimationList() == null) if (colladaModelData.getModel().getNumberOfExtraIdleAnimations() != 0) { setIdleAnimationList(new String[colladaModelData.getModel().getNumberOfExtraIdleAnimations()]); for (int i = 0; i < (getIdleAnimationList()).length; i++) getIdleAnimationList()[i] = "idle" + i;  }   if (!(colladaModelData.getModel()).customParticleEffectList.isEmpty()) for (int i = 0; i < (colladaModelData.getModel()).customParticleEffectList.size(); i++) { CustomParticleEffect ce = (colladaModelData.getModel()).customParticleEffectList.get(i); CustomParticleEffectInfo effectInfo = (CustomParticleEffectInfo)CustomParticleEffectXml.getCustomParticleList().get(ce.getName()); if (effectInfo != null) { ce.initialize(world, effectInfo, this, getLayer(), 0.0F); world.getWorldRenderer().getEffectRenderer().addEffect((Effect)ce); }  }   Vector3f playermount = colladaModelData.getNullOriginalTransformation("NullMount", new Matrix4f()).toTranslationVector(); (getMountOffset().getCreatureMountJointPosition()).vector[0] = playermount.x; (getMountOffset().getCreatureMountJointPosition()).vector[1] = playermount.y; (getMountOffset().getCreatureMountJointPosition()).vector[2] = playermount.z; if (loadedModel.hasAnimation()) { ColladaAnimationHandler.getInstance().addToSynchQue(this); if (Options.colladaAnimations.value() == 0) colladaModelData.initializeModel(world);  initializeAnimationEffects(colladaModelData.getModel()); }  if (colladaModelData.getModel() != null) setSwimHeight(colladaModelData.getModel().getSwimHeight());  }  AbstractColladaModelData modelData = (AbstractColladaModelData)loadedModel.getModelData(); if (modelData.getModel().getCanHaveMountItems()) { if (this.mountItems == null) this.mountItems = new MountItems(this);  if (this.modelName.toString().contains(".boat.")) this.mountItems.setIsBoat(true);  }  this.initializeAnimationOffset = true; checkForMaxLod(loadedModel); if (this.paintRed > 0.0F && this.isCreature) overrideMaskTextures();  }
/*      */   public CreatureCellRenderable getCarrierCreature() { return this.carrierCreature; }
/*      */   public final void attachTo(CreatureCellRenderable newCarrierCreature, float xOffset1, float yOffset1, float hOffset1, byte placeId) { if (newCarrierCreature != null) { world.getHud().getSelectBar().updateItem(newCarrierCreature.getId()); } else if (this.carrierCreature != null) { world.getHud().getSelectBar().updateItem(this.carrierCreature.getId()); }  this.carrierCreature = newCarrierCreature; this.offsets[0] = xOffset1; this.offsets[1] = yOffset1; this.offsets[2] = hOffset1; String mountName = "NullMount" + placeId; if (this.carrierCreature != null) { if (shouldHitch())
/*      */         this.hitched = true;  if (this.carrierCreature.getModelWrapper().isLoaded()) { if (this.carrierCreature.getModelWrapper().getModelData() instanceof AbstractColladaModelData)
/*      */           if (this instanceof CreatureCellRenderable && !this.hitched) { CreatureCellRenderable p = (CreatureCellRenderable)this; getMountOffset().setMountPlace(mountName); if (this.carrierCreature.getModelWrapper().getModelData().hasNull(p.getMountOffset().getMountPlace())) { this.offsets[0] = 0.0F; this.offsets[1] = 0.0F; this.offsets[2] = 0.0F; getMountOffset().setHasCarrierCreatureMountJoint(true); getMountOffset().calculateMountOffsetCreatureCell(p, this.carrierCreature); this.interTickPos[0].setValue(this.carrierCreature.getX()); this.interTickPos[1].setValue(this.carrierCreature.getY()); this.interTickPos[2].setValue(this.carrierCreature.getH()); this.interTickOffset[0].setValue(0.0F); this.interTickOffset[1].setValue(0.0F); this.interTickOffset[2].setValue(0.0F); p.setRenderPos(0.0F); this.positionSet = true; return; }  }   } else if (this instanceof CreatureCellRenderable && !this.hitched) { CreatureCellRenderable p = (CreatureCellRenderable)this; p.getMountOffset().setTryReattachModel(true); p.getMountOffset().setMountPlace(mountName); }  this.offsets[0] = xOffset1; this.offsets[1] = yOffset1; this.offsets[2] = hOffset1; this.posTargets[3] = this.carrierCreature.getYawValue(1.0F); this.interTickPos[3].reallySetValue(this.posTargets[3]); float phi = (float)Math.toRadians(this.carrierCreature.interTickPos[3].getValue()); float carrierX = this.carrierCreature.interTickPos[0].getValue(); float carrierY = this.carrierCreature.interTickPos[1].getValue(); float carrierH = this.carrierCreature.getFinalHPos(); RenderVector hitchOffset = new RenderVector(xOffset1, yOffset1, hOffset1); RenderVector hitchedPos = new RenderVector(carrierX, carrierY, carrierH); hitchOffset.rotateXsmallangle(Math.toRadians(this.carrierCreature.roll)); hitchOffset.rotateYsmallangle(Math.toRadians(this.carrierCreature.pitch)); hitchOffset.rotateZ((phi + 1.5707964F)); hitchedPos.add(hitchOffset); this.interTickPos[0].reallySetValue(hitchedPos.getX()); this.interTickPos[1].reallySetValue(hitchedPos.getY()); this.interTickPos[2].reallySetValue(hitchedPos.getZ()); hitchedPos.subtract(carrierX, carrierY, carrierH); this.interTickOffset[0].reallySetValue(hitchedPos.getX()); this.interTickOffset[1].reallySetValue(hitchedPos.getY()); this.interTickOffset[2].reallySetValue(hitchedPos.getZ()); } else { this.hitched = false; }  this.positionSet = true; if (this instanceof CreatureCellRenderable)
/*      */       getMountOffset().setHasCarrierCreatureMountJoint(false);  }
/*      */   public MovementData getMovementData() { return this.movementData; }
/* 1521 */   private void blendMovementAnims(ColladaAnimation fromAnim, ColladaAnimation toAnim, float timeToUse) { if (this.blendTimer <= 10 || !fromAnim.isBlendBetweenDone()) {
/*      */       
/* 1523 */       toAnim.apply(timeToUse);
/* 1524 */       fromAnim.apply(timeToUse);
/*      */       
/* 1526 */       if (!fromAnim.getBlendBetween() && this.blendTimer == 0) {
/*      */         
/* 1528 */         fromAnim.setBlending(toAnim.getName());
/* 1529 */         toAnim.setBlendBetweenDone(true);
/*      */       } 
/*      */       
/* 1532 */       this.blendTimer++;
/* 1533 */       this.lastMoveAnim = (AnimationData)toAnim;
/*      */     }
/*      */     else {
/*      */       
/* 1537 */       this.blendTimer = 0;
/* 1538 */       fromAnim.apply(timeToUse);
/* 1539 */       this.lastMoveAnim = (AnimationData)toAnim;
/*      */     }  }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void applyMoveSound(float t, float wsp) {
/* 1546 */     if (!getModelWrapper().isLoaded()) {
/*      */       return;
/*      */     }
/*      */ 
/*      */     
/* 1551 */     if (!isTransparent())
/*      */     {
/* 1553 */       if ((this.movementData.getFootstepType() == MovementSound.MovementType.WALK && this.movementData.getNumsteps() == 0) || (this.movementData
/* 1554 */         .getNumsteps() == 1 && t > 0.49F)) {
/*      */         
/* 1556 */         this.movementData.increaseNumSteps();
/*      */         
/* 1558 */         int stepCount = rand.nextInt(6) + 1;
/* 1559 */         if (stepCount == this.movementData.getLastStepCount())
/* 1560 */           stepCount = rand.nextInt(6) + 1; 
/* 1561 */         this.movementData.setLastStepCount(stepCount);
/*      */         
/* 1563 */         BridgeConstants.BridgeMaterial bridgeMaterial = null;
/* 1564 */         if (this instanceof CreatureCellRenderable)
/*      */         {
/* 1566 */           if (((CreatureCellRenderable)this).getBridgeId() > 0L)
/*      */           {
/* 1568 */             bridgeMaterial = ((CreatureCellRenderable)this).getBridgeMaterial(getXPos(), getYPos());
/*      */           }
/*      */         }
/*      */ 
/*      */ 
/*      */         
/* 1574 */         world.getSoundEngine().playCreatureMoved(getModelWrapper().getBounds().getBoxTop(), getModelName().toString(), 
/* 1575 */             getXPosValue(0.0F), getYPosValue(0.0F), getFinalHPos(), (world.getPlayer().getCarrierCreature() == this), wsp, 
/* 1576 */             getLayer(), stepCount, this.movementData.getFootstepType(), bridgeMaterial, isSwimming() ? MovementSound.MovementSwim.SWIM : MovementSound.MovementSwim.NOSWIM);
/*      */       }
/* 1578 */       else if (this.movementData.getFootstepType() == MovementSound.MovementType.ROLL) {
/*      */ 
/*      */         
/* 1581 */         float now = world.getSecondsPlayed();
/*      */         
/* 1583 */         if (now - this.movementData.getLastWheelSoundTime() > WHEEL_SOUND_LENGTH) {
/*      */           
/* 1585 */           int stepCount = rand.nextInt(6) + 1;
/* 1586 */           if (stepCount == this.movementData.getLastStepCount())
/* 1587 */             stepCount = rand.nextInt(6) + 1; 
/* 1588 */           this.movementData.setLastStepCount(stepCount);
/*      */           
/* 1590 */           BridgeConstants.BridgeMaterial bridgeMaterial = null;
/* 1591 */           if (this instanceof CreatureCellRenderable)
/*      */           {
/* 1593 */             if (((CreatureCellRenderable)this).getBridgeId() > 0L)
/*      */             {
/* 1595 */               bridgeMaterial = ((CreatureCellRenderable)this).getBridgeMaterial(getXPos(), getYPos());
/*      */             }
/*      */           }
/*      */           
/* 1599 */           this.movementData.setLastWheelSoundTime(now);
/* 1600 */           world.getSoundEngine().playCreatureMoved(getModelWrapper().getBounds().getBoxTop(), 
/* 1601 */               getModelName().toString(), getXPosValue(0.0F), getYPosValue(0.0F), getFinalHPos(), false, wsp, 
/* 1602 */               getLayer(), stepCount, this.movementData.getFootstepType(), bridgeMaterial, MovementSound.MovementSwim.HEIGHT);
/*      */         } 
/*      */       } 
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean shouldHitch() {
/* 1610 */     return ((getId() & 0xFFL) != 0L && 
/* 1611 */       !getModelName().toString().toLowerCase().contains("human.wagoner"));
/*      */   }
/*      */ 
/*      */   
/*      */   public Color getRenderColor() {
/* 1616 */     if (this.renderColor == null) {
/* 1617 */       return Color.ONE;
/*      */     }
/* 1619 */     float r = this.renderColor.r;
/* 1620 */     float g = this.renderColor.g;
/* 1621 */     float b = this.renderColor.b;
/* 1622 */     float a = this.renderColor.a;
/* 1623 */     if (r == g && r == b) {
/*      */       
/* 1625 */       float aa = a * 0.8F;
/* 1626 */       return new Color(r * aa + (1.0F - aa) * 0.5F, g * aa + (1.0F - aa) * 0.5F, b * aa + (1.0F - aa) * 0.5F, a);
/*      */     } 
/*      */ 
/*      */     
/* 1630 */     float aFactor = (1.0F - a) * 0.39F + 0.11F;
/* 1631 */     return new Color(r + aFactor, g + aFactor, b + aFactor, 1.0F);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final boolean isVisible(Frustum frustum) {
/* 1641 */     boolean isVisible = getVolume().isVisible(frustum);
/* 1642 */     if (frustum.controlVisible)
/* 1643 */       setWasVisible(isVisible); 
/* 1644 */     return isVisible;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected final float getX() {
/* 1652 */     return this.x;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected final void setX(float aX) {
/* 1661 */     this.x = aX;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected final float getH() {
/* 1669 */     return this.h;
/*      */   }
/*      */ 
/*      */   
/*      */   public final float getXScale() {
/* 1674 */     return this.xScale + getOffsetScale();
/*      */   }
/*      */ 
/*      */   
/*      */   public final float getXScaleWithoutOffset() {
/* 1679 */     return this.xScale;
/*      */   }
/*      */ 
/*      */   
/*      */   public final float getYScale() {
/* 1684 */     return this.yScale + getOffsetScale();
/*      */   }
/*      */ 
/*      */   
/*      */   public final float getYScaleWithoutOffset() {
/* 1689 */     return this.yScale;
/*      */   }
/*      */ 
/*      */   
/*      */   public final float getHScale() {
/* 1694 */     return this.hScale + getOffsetScale();
/*      */   }
/*      */ 
/*      */   
/*      */   public final float getHScaleWithoutOffset() {
/* 1699 */     return this.hScale;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected final void setH(float aH) {
/* 1708 */     this.h = aH;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected final float getY() {
/* 1716 */     return this.y;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected final void setY(float aY) {
/* 1725 */     this.y = aY;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected final void setRot(float aRot) {
/* 1734 */     this.yaw = aRot;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final float getRot() {
/* 1743 */     return this.yaw;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected final void setPitch(float aPitch) {
/* 1752 */     this.pitch = aPitch;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final float getPitch() {
/* 1762 */     return this.pitch;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected final void setRoll(float aRoll) {
/* 1771 */     this.roll = aRoll;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final float getRoll() {
/* 1781 */     return this.roll;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final float getYaw() {
/* 1791 */     return this.yaw;
/*      */   }
/*      */ 
/*      */   
/*      */   final boolean isCollidable() {
/* 1796 */     return this.isCollidable;
/*      */   }
/*      */ 
/*      */   
/*      */   public final void setCollidable(boolean aisCollidable) {
/* 1801 */     if (Options.USE_DEV_DEBUG)
/*      */     {
/* 1803 */       System.out.println("Set collision on " + this.modelName.toString() + " to " + aisCollidable);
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void removed(boolean removeEffects) {
/* 1889 */     super.removed(removeEffects);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1906 */     if (removeEffects && isLoaded() && this.model.isCollada()) {
/*      */       
/* 1908 */       ColladaModelData modelData = (ColladaModelData)this.model.getModelData();
/* 1909 */       for (int i = 0; i < (modelData.getModel()).customParticleEffectList.size(); i++) {
/*      */         
/* 1911 */         CustomParticleEffect ce = (modelData.getModel()).customParticleEffectList.get(i);
/* 1912 */         world.getWorldRenderer().getEffectRenderer().removeEffect((Effect)ce);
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
/*      */   public MountItems getMountItems() {
/* 1924 */     return this.mountItems;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setMountItems(MountItems mountItems) {
/* 1929 */     this.mountItems = mountItems;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setHasPlayerBodyAttached(boolean hasPlayerBodyAttached) {
/* 1934 */     this.hasPlayerBodyAttached = hasPlayerBodyAttached;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean hasPlayerBodyAttached() {
/* 1939 */     return this.hasPlayerBodyAttached;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean shouldRotatePlayerBodyMounted() {
/* 1944 */     if (this.hasPlayerBodyAttached)
/*      */     {
/* 1946 */       if (getModelWrapper().isLoaded())
/*      */       {
/* 1948 */         if (getModelWrapper().getModelData() instanceof AbstractColladaModelData) {
/*      */           
/* 1950 */           ColladaModel colladaModel = ((AbstractColladaModelData)getModelWrapper().getModelData()).getModel();
/* 1951 */           if (colladaModel.getNotRotateIfMounted())
/*      */           {
/* 1953 */             return false;
/*      */           }
/*      */         } 
/*      */       }
/*      */     }
/*      */     
/* 1959 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isOnGround() {
/* 1966 */     return this.onGround;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setOnGround(boolean onGround) {
/* 1971 */     this.onGround = onGround;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setSolid(boolean solid) {
/* 1976 */     this.solid = solid;
/*      */   }
/*      */   
/*      */   public abstract float getFinalHPos();
/*      */   
/*      */   public abstract void renderAttachedNulls(Queue paramQueue);
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\cell\MobileModelRenderable.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */