/*     */ package com.wurmonline.client.renderer.cell;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ArmorMeshData
/*     */ {
/*     */   private final String itemName;
/*     */   private final String[] meshPlaces;
/*     */   private final String[] meshNames;
/*     */   private final String[] texturePlaces;
/*     */   private final String[] textureNames;
/*     */   private final boolean[] textureHasAlpha;
/*     */   private final boolean boolean1;
/*     */   private final boolean boolean2;
/*     */   private final boolean boolean3;
/*     */   
/*     */   public ArmorMeshData(String itemName, String[] meshPlaces, String[] meshName, String[] texturePlaces, String[] textureNames, boolean[] textureHasAlpha, boolean boolean1, boolean boolean2, boolean boolean3) {
/*  44 */     this.itemName = itemName;
/*  45 */     this.meshPlaces = meshPlaces;
/*  46 */     this.meshNames = meshName;
/*  47 */     this.texturePlaces = texturePlaces;
/*  48 */     this.textureNames = textureNames;
/*  49 */     this.textureHasAlpha = textureHasAlpha;
/*  50 */     this.boolean1 = boolean1;
/*  51 */     this.boolean2 = boolean2;
/*  52 */     this.boolean3 = boolean3;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getItemName() {
/*  57 */     return this.itemName;
/*     */   }
/*     */ 
/*     */   
/*     */   public String[] getMeshPlaces() {
/*  62 */     return this.meshPlaces;
/*     */   }
/*     */ 
/*     */   
/*     */   public String[] getMeshNames() {
/*  67 */     return this.meshNames;
/*     */   }
/*     */ 
/*     */   
/*     */   public String[] getTexturePlaces() {
/*  72 */     return this.texturePlaces;
/*     */   }
/*     */ 
/*     */   
/*     */   public String[] getTextureNames() {
/*  77 */     return this.textureNames;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean[] getTextureHasAlpha() {
/*  82 */     return this.textureHasAlpha;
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
/*     */   
/*     */   public boolean getBoolean1() {
/*  97 */     return this.boolean1;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean getBoolean2() {
/* 108 */     return this.boolean2;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean getBoolean3() {
/* 117 */     return this.boolean3;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\cell\ArmorMeshData.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */