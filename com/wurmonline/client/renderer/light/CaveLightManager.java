/*     */ package com.wurmonline.client.renderer.light;
/*     */ 
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.client.renderer.Color;
/*     */ import com.wurmonline.client.util.BufferUtil;
/*     */ import com.wurmonline.math.Vector;
/*     */ import org.lwjgl.opengl.GL11;
/*     */ 
/*     */ 
/*     */ public final class CaveLightManager
/*     */   extends MasterLightManager
/*     */ {
/*  13 */   private static final float[] diffuse = new float[4];
/*  14 */   private static final float[] specular = new float[4];
/*  15 */   private static final float[] ambient = new float[4];
/*  16 */   private static final float[] position = new float[4];
/*     */   
/*  18 */   private final Color ambientColor = new Color();
/*  19 */   private final Color diffuseColor = new Color();
/*     */   
/*  21 */   private final Vector lightDirection = new Vector();
/*     */ 
/*     */   
/*     */   public CaveLightManager(World world) {
/*  25 */     super(world, -1);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Vector getLightDirection() {
/*  31 */     return this.lightDirection;
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateDominantLight() {
/*  36 */     float brightness = 0.4F;
/*     */     
/*  38 */     this.diffuseColor.r = 0.28F;
/*  39 */     this.diffuseColor.g = 0.272F;
/*  40 */     this.diffuseColor.b = 0.26F;
/*  41 */     this.diffuseColor.a = 1.0F;
/*     */     
/*  43 */     this.ambientColor.r = 0.2F;
/*  44 */     this.ambientColor.g = 0.2F;
/*  45 */     this.ambientColor.b = 0.2F;
/*  46 */     this.ambientColor.a = 1.0F;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setupDominantLight() {
/*  52 */     float caveAmbient = 0.13F;
/*  53 */     float brightness = 0.4F;
/*     */     
/*  55 */     this.diffuseColor.r = 0.28F;
/*  56 */     this.diffuseColor.g = 0.272F;
/*  57 */     this.diffuseColor.b = 0.26F;
/*  58 */     this.diffuseColor.a = 1.0F;
/*     */     
/*  60 */     this.ambientColor.r = 0.2F;
/*  61 */     this.ambientColor.g = 0.2F;
/*  62 */     this.ambientColor.b = 0.2F;
/*  63 */     this.ambientColor.a = 1.0F;
/*     */     
/*  65 */     diffuse[0] = this.diffuseColor.r;
/*  66 */     diffuse[1] = this.diffuseColor.g;
/*  67 */     diffuse[2] = this.diffuseColor.b;
/*  68 */     diffuse[3] = this.diffuseColor.a;
/*     */     
/*  70 */     ambient[0] = this.ambientColor.r;
/*  71 */     ambient[1] = this.ambientColor.g;
/*  72 */     ambient[2] = this.ambientColor.b;
/*  73 */     ambient[3] = this.ambientColor.a;
/*     */     
/*  75 */     specular[0] = diffuse[0] * 0.9F;
/*  76 */     specular[1] = diffuse[1] * 0.9F;
/*  77 */     specular[2] = diffuse[2] * 0.9F;
/*  78 */     specular[3] = diffuse[3];
/*     */     
/*  80 */     position[0] = this.world.getPlayerPosX() - this.world.getRenderOriginX();
/*  81 */     position[1] = this.world.getPlayerPosH() + this.world.getPlayer().getCameraHeightOffSet();
/*  82 */     position[2] = this.world.getPlayerPosY() - this.world.getRenderOriginY();
/*  83 */     position[3] = 1.0F;
/*     */     
/*  85 */     this.lightDirection.set(position);
/*     */     
/*  87 */     GL11.glLight(16384, 4608, BufferUtil.wrap(ambient));
/*  88 */     GL11.glLight(16384, 4609, BufferUtil.wrap(diffuse));
/*  89 */     GL11.glLight(16384, 4610, BufferUtil.wrap(specular));
/*  90 */     GL11.glLight(16384, 4611, BufferUtil.wrap(position));
/*     */     
/*  92 */     GL11.glLightf(16384, 4615, 1.0F);
/*  93 */     GL11.glLightf(16384, 4616, 0.0F);
/*  94 */     GL11.glLightf(16384, 4617, 0.15F);
/*     */     
/*  96 */     GL11.glLightModel(2899, BufferUtil.wrap(0.13F, 0.13F, 0.13F, 1.0F));
/*  97 */     GL11.glLightModeli(33272, 33273);
/*     */     
/*  99 */     GL11.glMaterial(1032, 4608, Color.WHITE_BUFFER);
/* 100 */     GL11.glMaterial(1032, 4609, Color.WHITE_BUFFER);
/* 101 */     GL11.glMaterial(1032, 5632, Color.BLACK_BUFFER);
/* 102 */     GL11.glMaterial(1032, 4610, Color.BLACK_BUFFER);
/* 103 */     GL11.glMaterialf(1032, 5633, 0.0F);
/*     */     
/* 105 */     GL11.glEnable(16384);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final Color getDiffuseColor() {
/* 111 */     return this.diffuseColor;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final Color getAmbientColor() {
/* 117 */     return this.ambientColor;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\light\CaveLightManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */