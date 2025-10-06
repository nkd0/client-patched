/*     */ package com.wurmonline.client.renderer.terrain.sky;
/*     */ 
/*     */ import com.wurmonline.client.renderer.Color;
/*     */ import com.wurmonline.client.renderer.OutlineColors;
/*     */ import com.wurmonline.client.renderer.PickData;
/*     */ import com.wurmonline.client.renderer.PickableUnit;
/*     */ import com.wurmonline.client.renderer.RenderVector;
/*     */ import com.wurmonline.client.renderer.SubPickableUnit;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.backend.RenderState;
/*     */ import com.wurmonline.client.resources.textures.IconLoader;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class Planet
/*     */   implements PickableUnit
/*     */ {
/*     */   private static final double DEGS_TO_RADS = 0.017453292519943295D;
/*  21 */   private final RenderVector vector = new RenderVector(0.0F, 0.0F, 1.0F);
/*     */   private float phi;
/*     */   private float theta;
/*     */   double angle;
/*     */   final float rotationAngle1;
/*     */   final float rotationAngle2;
/*     */   private final int speed;
/*     */   private final float size;
/*  29 */   private float r = 1.0F;
/*  30 */   private float g = 1.0F;
/*  31 */   private float b = 1.0F;
/*     */   
/*     */   private final String name;
/*     */   
/*     */   private final long id;
/*     */   
/*     */   private SkyRenderer skyRenderer;
/*     */   
/*     */   private final int type;
/*     */   private final short iconId;
/*     */   private boolean dontUpdateAngle = false;
/*     */   private final boolean alwaysShowWholePlanet;
/*     */   
/*     */   Planet(String name, long id, float ang1, float ang2, int speed, float size, short iconId, boolean alwaysShowWholePlanet) {
/*  45 */     this.name = name;
/*     */     
/*  47 */     this.type = (int)id;
/*     */     
/*  49 */     this.id = (id << 16L) + 14L;
/*  50 */     this.rotationAngle1 = ang1;
/*  51 */     this.rotationAngle2 = ang2;
/*  52 */     this.speed = speed;
/*  53 */     this.size = size;
/*  54 */     this.iconId = iconId;
/*  55 */     this.alwaysShowWholePlanet = alwaysShowWholePlanet;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   void setAngle(double angle) {
/*  61 */     this.vector.set(0.0F, 0.0F, 1.0F);
/*     */     
/*  63 */     this.angle = angle;
/*     */     
/*  65 */     this.vector.rotateY(this.rotationAngle2 * 0.017453292519943295D);
/*  66 */     this.vector.rotateX(angle * 0.017453292519943295D);
/*  67 */     this.vector.rotateY(this.rotationAngle1 * 0.017453292519943295D);
/*  68 */     this.vector.normalize();
/*     */     
/*  70 */     this.phi = (float)Math.atan2(this.vector.getX(), this.vector.getY());
/*  71 */     this.theta = (float)Math.acos(this.vector.getZ());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void setAngle2(double angle) {
/*  81 */     this.vector.set(0.0F, 0.0F, 1.0F);
/*     */     
/*  83 */     this.angle = angle;
/*     */     
/*  85 */     this.vector.rotateX(angle * 0.017453292519943295D);
/*  86 */     this.vector.rotateZ(this.rotationAngle2 * 0.017453292519943295D);
/*  87 */     this.vector.rotateY(this.rotationAngle1 * 0.017453292519943295D);
/*  88 */     this.vector.normalize();
/*     */     
/*  90 */     this.phi = (float)Math.atan2(this.vector.getX(), this.vector.getY());
/*  91 */     this.theta = (float)Math.acos(this.vector.getZ());
/*     */   }
/*     */ 
/*     */   
/*     */   void setTemporaryAngle(double angle, double angleRotation1, double angleRotation2) {
/*  96 */     this.vector.set(0.0F, 0.0F, 1.0F);
/*     */     
/*  98 */     this.angle = angle;
/*     */     
/* 100 */     this.vector.rotateX(angle * 0.017453292519943295D);
/* 101 */     this.vector.rotateZ(angleRotation2 * 0.017453292519943295D);
/* 102 */     this.vector.rotateY(angleRotation1 * 0.017453292519943295D);
/* 103 */     this.vector.normalize();
/*     */     
/* 105 */     this.phi = (float)Math.atan2(this.vector.getX(), this.vector.getY());
/* 106 */     this.theta = (float)Math.acos(this.vector.getZ());
/*     */   }
/*     */ 
/*     */   
/*     */   void setColor(float r, float g, float b) {
/* 111 */     this.r = r;
/* 112 */     this.g = g;
/* 113 */     this.b = b;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean getDontUpdateAngle() {
/* 118 */     return this.dontUpdateAngle;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setDontUpdateAngle(boolean dontUpdateAngle) {
/* 123 */     this.dontUpdateAngle = dontUpdateAngle;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getHoverName() {
/* 129 */     return this.name;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void getHoverDescription(PickData pd) {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public long getId() {
/* 141 */     return this.id;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Color getOutlineColor() {
/* 147 */     return OutlineColors.PLANET;
/*     */   }
/*     */ 
/*     */   
/*     */   public RenderVector getVector() {
/* 152 */     return this.vector;
/*     */   }
/*     */ 
/*     */   
/*     */   float getPhi() {
/* 157 */     return this.phi;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getTheta() {
/* 162 */     return this.theta;
/*     */   }
/*     */ 
/*     */   
/*     */   double getAngle() {
/* 167 */     return this.angle;
/*     */   }
/*     */ 
/*     */   
/*     */   int getSpeed() {
/* 172 */     return this.speed;
/*     */   }
/*     */ 
/*     */   
/*     */   float getSize() {
/* 177 */     return this.size;
/*     */   }
/*     */ 
/*     */   
/*     */   float getR() {
/* 182 */     return this.r;
/*     */   }
/*     */ 
/*     */   
/*     */   float getG() {
/* 187 */     return this.g;
/*     */   }
/*     */ 
/*     */   
/*     */   float getB() {
/* 192 */     return this.b;
/*     */   }
/*     */ 
/*     */   
/*     */   String getName() {
/* 197 */     return this.name;
/*     */   }
/*     */ 
/*     */   
/*     */   void setSkyRenderer(SkyRenderer aSkyRenderer) {
/* 202 */     this.skyRenderer = aSkyRenderer;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void renderPicked(Queue queue, RenderState state, Color color) {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void pick(Queue queue, boolean rough) {
/* 214 */     if (this.type == 99) {
/*     */       
/* 216 */       this.skyRenderer.pickSun(queue);
/*     */     }
/*     */     else {
/*     */       
/* 220 */       this.skyRenderer.pickMoon(queue, this.type);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean targetMatches(int targetMask) {
/* 227 */     return ((targetMask & 0xFFFF) != 0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<SubPickableUnit> getSubPickableUnitList() {
/* 234 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Texture getIconTexture() {
/* 240 */     return (Texture)IconLoader.getIcon(Short.valueOf(this.iconId));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public short getIconId() {
/* 246 */     return this.iconId;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void preparePick() {}
/*     */ 
/*     */ 
/*     */   
/*     */   public final int getType() {
/* 257 */     return this.type;
/*     */   }
/*     */ 
/*     */   
/*     */   public final boolean getAlwaysShowWholePlanet() {
/* 262 */     return this.alwaysShowWholePlanet;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\terrain\sky\Planet.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */