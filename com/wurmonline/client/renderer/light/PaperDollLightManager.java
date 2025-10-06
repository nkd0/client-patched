/*     */ package com.wurmonline.client.renderer.light;
/*     */ 
/*     */ import com.wurmonline.client.renderer.Color;
/*     */ import com.wurmonline.client.util.BufferUtil;
/*     */ import com.wurmonline.math.Vector;
/*     */ import java.nio.FloatBuffer;
/*     */ import org.lwjgl.opengl.GL11;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class PaperDollLightManager
/*     */   extends MasterLightManager
/*     */ {
/*  14 */   private final Color ambientColor = new Color(0.2F, 0.2F, 0.2F, 1.0F);
/*  15 */   private final Color diffuseColor = new Color(0.9F, 0.9F, 0.9F, 1.0F);
/*     */   
/*  17 */   private final Vector lightDirection = new Vector();
/*     */ 
/*     */   
/*     */   public PaperDollLightManager() {
/*  21 */     super(null, 0);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Vector getLightDirection() {
/*  27 */     return this.lightDirection;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setupDominantLight() {
/*  33 */     GL11.glLight(16384, 4608, BufferUtil.wrap(this.ambientColor.r, this.ambientColor.g, this.ambientColor.b, this.ambientColor.a));
/*  34 */     GL11.glLight(16384, 4609, BufferUtil.wrap(this.diffuseColor.r, this.diffuseColor.g, this.diffuseColor.b, this.diffuseColor.a));
/*     */     
/*  36 */     FloatBuffer nullBuffer = BufferUtil.wrap(0.0F, 0.0F, 0.0F, 1.0F);
/*  37 */     GL11.glLight(16384, 4610, nullBuffer);
/*  38 */     GL11.glLight(16384, 4611, nullBuffer);
/*     */     
/*  40 */     GL11.glLightModel(2899, Color.BLACK_BUFFER);
/*  41 */     GL11.glLightModeli(33272, 33273);
/*     */     
/*  43 */     GL11.glMaterial(1032, 4608, Color.WHITE_BUFFER);
/*  44 */     GL11.glMaterial(1032, 4609, Color.WHITE_BUFFER);
/*  45 */     GL11.glMaterial(1032, 5632, Color.BLACK_BUFFER);
/*  46 */     GL11.glMaterial(1032, 4610, Color.BLACK_BUFFER);
/*  47 */     GL11.glMaterialf(1032, 5633, 0.0F);
/*     */     
/*  49 */     GL11.glLightf(16384, 4615, 1.0F);
/*  50 */     GL11.glLightf(16384, 4616, 0.0F);
/*  51 */     GL11.glLightf(16384, 4617, 0.0F);
/*     */     
/*  53 */     GL11.glEnable(16384);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void addSunLight(FloatBuffer fb) {
/*  59 */     fb.clear();
/*     */     
/*  61 */     fb.put(0.0F);
/*  62 */     fb.put(0.0F);
/*  63 */     fb.put(2.0F);
/*  64 */     fb.put(0.0F);
/*     */ 
/*     */     
/*  67 */     fb.put(1.0F);
/*  68 */     fb.put(1.0F);
/*  69 */     fb.put(1.0F);
/*  70 */     fb.put(1.0F);
/*     */ 
/*     */     
/*  73 */     fb.put(0.3F);
/*  74 */     fb.put(0.3F);
/*  75 */     fb.put(0.3F);
/*  76 */     fb.put(1.0F);
/*     */     
/*  78 */     fb.put(0.0F);
/*  79 */     fb.put(0.0F);
/*  80 */     fb.put(0.0F);
/*  81 */     fb.put(0.0F);
/*     */ 
/*     */     
/*  84 */     fb.put(0.0F);
/*  85 */     fb.put(0.0F);
/*  86 */     fb.put(0.0F);
/*  87 */     fb.put(0.0F);
/*  88 */     fb.rewind();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final Color getDiffuseColor() {
/*  94 */     return this.diffuseColor;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final Color getAmbientColor() {
/* 100 */     return this.ambientColor;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\light\PaperDollLightManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */