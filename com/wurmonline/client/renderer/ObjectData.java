/*     */ package com.wurmonline.client.renderer;
/*     */ 
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.util.SecureStrings;
/*     */ import com.wurmonline.shared.util.MaterialUtilities;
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
/*     */ public class ObjectData
/*     */ {
/*     */   private final long id;
/*     */   private SecureStrings name;
/*     */   private SecureStrings hoverText;
/*     */   private SecureStrings modelName;
/*     */   private SecureStrings displayName;
/*     */   private byte materialId;
/*     */   private String description;
/*     */   private short iconId;
/*     */   private float x;
/*     */   private float y;
/*     */   private float h;
/*     */   private float rot;
/*     */   private int layer;
/*     */   private final boolean isFloating;
/*  37 */   private byte rarity = 0;
/*     */ 
/*     */   
/*     */   private long bridgeId;
/*     */ 
/*     */   
/*     */   public ObjectData(long id, String name, String hoverText, String modelName, byte materialId, float x, float y, float h, float rot, int layer, boolean isFloating, String customDescription, short iconId, byte _rarity, long bridge) {
/*  44 */     this.id = id;
/*  45 */     this.name = new SecureStrings(name);
/*  46 */     this.hoverText = new SecureStrings(hoverText);
/*  47 */     this.modelName = new SecureStrings(modelName);
/*  48 */     this.materialId = materialId;
/*  49 */     this.description = customDescription;
/*  50 */     this.iconId = iconId;
/*  51 */     this.x = x;
/*  52 */     this.y = y;
/*  53 */     this.h = h;
/*  54 */     this.rot = rot;
/*  55 */     this.layer = layer;
/*  56 */     this.isFloating = isFloating;
/*  57 */     this.rarity = _rarity;
/*  58 */     setBridgeId(bridge);
/*  59 */     updateDisplayName();
/*     */   }
/*     */ 
/*     */   
/*     */   public final long getId() {
/*  64 */     return this.id;
/*     */   }
/*     */ 
/*     */   
/*     */   public final float getX() {
/*  69 */     return this.x;
/*     */   }
/*     */ 
/*     */   
/*     */   public final float getY() {
/*  74 */     return this.y;
/*     */   }
/*     */ 
/*     */   
/*     */   public final float getH() {
/*  79 */     return this.h;
/*     */   }
/*     */ 
/*     */   
/*     */   public final float getRot() {
/*  84 */     return this.rot;
/*     */   }
/*     */ 
/*     */   
/*     */   public final void setRot(float aRot) {
/*  89 */     this.rot = aRot;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final int getLayer() {
/*  96 */     return this.layer;
/*     */   }
/*     */ 
/*     */   
/*     */   public final void setLayer(int aLayer) {
/* 101 */     this.layer = aLayer;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final boolean isFloating() {
/* 108 */     return this.isFloating;
/*     */   }
/*     */ 
/*     */   
/*     */   public final String getName() {
/* 113 */     return this.displayName.toString();
/*     */   }
/*     */ 
/*     */   
/*     */   public final String getHoverText() {
/* 118 */     return this.hoverText.toString();
/*     */   }
/*     */ 
/*     */   
/*     */   public final void setHoverText(String hoverText) {
/* 123 */     this.hoverText = new SecureStrings(hoverText);
/*     */   }
/*     */ 
/*     */   
/*     */   public final SecureStrings getModelName() {
/* 128 */     return this.modelName;
/*     */   }
/*     */ 
/*     */   
/*     */   public final byte getMaterialId() {
/* 133 */     return this.materialId;
/*     */   }
/*     */ 
/*     */   
/*     */   public final byte getRarity() {
/* 138 */     return this.rarity;
/*     */   }
/*     */ 
/*     */   
/*     */   public final void setRarity(byte newRarity) {
/* 143 */     this.rarity = newRarity;
/*     */   }
/*     */ 
/*     */   
/*     */   public final void renameNameOnly(String newName) {
/* 148 */     if (Options.USE_DEV_DEBUG)
/*     */     {
/* 150 */       System.out.println("Object rename " + this.name.toString() + " -> " + newName);
/*     */     }
/*     */     
/* 153 */     this.name = new SecureStrings(newName);
/*     */     
/* 155 */     updateDisplayName();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void rename(String newName, String newModelName, byte newMaterialId) {
/* 162 */     if (Options.USE_DEV_DEBUG)
/*     */     {
/* 164 */       System.out.println("Detail rename " + this.modelName.toString() + " (" + this.materialId + ") -> " + newModelName + " (" + newMaterialId + ")");
/*     */     }
/*     */ 
/*     */     
/* 168 */     if (newModelName != null)
/*     */     {
/* 170 */       this.modelName = new SecureStrings(newModelName);
/*     */     }
/* 172 */     this.materialId = newMaterialId;
/*     */     
/* 174 */     renameNameOnly(newName);
/*     */   }
/*     */ 
/*     */   
/*     */   public final void setModelName(String newModelName) {
/* 179 */     if (newModelName != null)
/*     */     {
/* 181 */       this.modelName = new SecureStrings(newModelName);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   private void updateDisplayName() {
/* 187 */     StringBuilder sb = new StringBuilder();
/*     */     
/* 189 */     MaterialUtilities.insertRarityDescription(sb, this.rarity);
/*     */     
/* 191 */     MaterialUtilities.appendNameWithMaterial(sb, this.name.toString(), this.materialId);
/*     */     
/* 193 */     this.displayName = new SecureStrings(sb.toString());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setIconId(short newIconId) {
/* 204 */     this.iconId = newIconId;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setDescription(String newDescription) {
/* 215 */     this.description = newDescription;
/*     */   }
/*     */ 
/*     */   
/*     */   public short getIconId() {
/* 220 */     return this.iconId;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getDescription() {
/* 225 */     return this.description;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object o) {
/* 231 */     if (o instanceof ObjectData)
/*     */     {
/* 233 */       return (((ObjectData)o).id == this.id);
/*     */     }
/* 235 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 241 */     return (this.name != null) ? Long.valueOf(this.id).hashCode() : 0;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public long getBridgeId() {
/* 249 */     return this.bridgeId;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setBridgeId(long bridgeId) {
/* 257 */     this.bridgeId = bridgeId;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\ObjectData.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */