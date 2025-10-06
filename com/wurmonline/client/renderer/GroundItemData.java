/*     */ package com.wurmonline.client.renderer;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class GroundItemData
/*     */   extends ObjectData
/*     */ {
/*     */   private float r;
/*     */   private float g;
/*     */   private float b;
/*     */   private float a;
/*     */   private Color itemColor;
/*  16 */   private float scale = 1.0F;
/*     */   
/*  18 */   private byte placeable = 0;
/*     */   
/*     */   private long parent;
/*     */   
/*  22 */   private int cMod = 0;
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
/*     */   
/*     */   public GroundItemData(long id, String modelName, String name, String hoverText, byte materialId, float x, float y, float h, float rot, float r, float g, float b, float a, int layer, String lDesc, short iconId, float scale, byte rarity, long bridgeId, byte placeable, long parent, int cMod) {
/*  47 */     super(id, name, hoverText, modelName, materialId, x, y, h, rot, layer, false, lDesc, iconId, rarity, bridgeId);
/*  48 */     setPaint(r, g, b, a);
/*  49 */     this.scale = scale;
/*  50 */     this.placeable = placeable;
/*  51 */     this.parent = parent;
/*  52 */     this.cMod = cMod;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setPaint(float r, float g, float b, float a) {
/*  57 */     this.r = r;
/*  58 */     this.g = g;
/*  59 */     this.b = b;
/*  60 */     this.a = a;
/*     */     
/*  62 */     if (a > 0.0F) {
/*     */       
/*  64 */       if (this.itemColor != null) {
/*  65 */         this.itemColor.set(r, g, b, a);
/*     */       } else {
/*  67 */         this.itemColor = new Color(r, g, b, a);
/*     */       } 
/*     */     } else {
/*  70 */       this.itemColor = null;
/*     */     } 
/*     */   }
/*     */   
/*     */   public float getR() {
/*  75 */     return this.r;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getG() {
/*  80 */     return this.g;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getB() {
/*  85 */     return this.b;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getA() {
/*  90 */     return this.a;
/*     */   }
/*     */ 
/*     */   
/*     */   public Color getColor() {
/*  95 */     return this.itemColor;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getScale() {
/* 100 */     return this.scale;
/*     */   }
/*     */ 
/*     */   
/*     */   public byte getPlaceable() {
/* 105 */     return this.placeable;
/*     */   }
/*     */ 
/*     */   
/*     */   public long getParent() {
/* 110 */     return this.parent;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getCMod() {
/* 115 */     return this.cMod;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\GroundItemData.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */