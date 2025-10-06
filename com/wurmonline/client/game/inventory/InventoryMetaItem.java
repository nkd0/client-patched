/*     */ package com.wurmonline.client.game.inventory;
/*     */ 
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.shared.util.ItemTypeUtilites;
/*     */ import com.wurmonline.shared.util.MaterialUtilities;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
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
/*     */ public final class InventoryMetaItem
/*     */ {
/*     */   private final long id;
/*     */   private long parentId;
/*     */   private short type;
/*     */   private float quality;
/*     */   private float damage;
/*     */   private float weight;
/*     */   private final int price;
/*  27 */   private short improveIconId = -1;
/*     */ 
/*     */   
/*     */   private final short typeBits;
/*     */ 
/*     */   
/*     */   private byte materialId;
/*     */ 
/*     */   
/*     */   private byte temperatureState;
/*     */ 
/*     */   
/*     */   private String baseName;
/*     */ 
/*     */   
/*     */   private String hoverText;
/*     */   
/*     */   private String customName;
/*     */   
/*     */   private String displayName;
/*     */   
/*     */   private String groupName;
/*     */   
/*     */   private boolean markedForUpdate;
/*     */   
/*  52 */   private final List<InventoryMetaItem> children = new ArrayList<>();
/*     */ 
/*     */   
/*     */   private float r;
/*     */ 
/*     */   
/*     */   private float g;
/*     */ 
/*     */   
/*     */   private float b;
/*     */ 
/*     */   
/*     */   private boolean colorOverride = false;
/*     */ 
/*     */   
/*     */   private byte rarity;
/*     */   
/*     */   private byte auxData;
/*     */ 
/*     */   
/*     */   InventoryMetaItem(long aId, long aParentId, short aType, String aBaseName, String aHoverText, String aCustomName, byte materialId, float aQuality, float aDamage, float aWeight, float aRed, float aGreen, float aBlue, int aPrice, short aImproveIcon, short typeBits, byte temperature, byte rarity, byte auxData) {
/*  73 */     this.id = aId;
/*  74 */     this.parentId = aParentId;
/*  75 */     this.type = aType;
/*  76 */     this.baseName = aBaseName;
/*  77 */     this.hoverText = aHoverText;
/*  78 */     this.customName = aCustomName;
/*  79 */     this.quality = aQuality;
/*  80 */     this.damage = aDamage;
/*  81 */     this.weight = aWeight;
/*  82 */     this.price = aPrice;
/*  83 */     this.r = aRed;
/*  84 */     this.g = aGreen;
/*  85 */     this.b = aBlue;
/*  86 */     this.improveIconId = aImproveIcon;
/*  87 */     this.typeBits = typeBits;
/*  88 */     this.materialId = materialId;
/*  89 */     this.temperatureState = temperature;
/*  90 */     this.rarity = rarity;
/*  91 */     this.auxData = auxData;
/*  92 */     updateDisplayName();
/*     */   }
/*     */ 
/*     */   
/*     */   public byte getRarity() {
/*  97 */     return this.rarity;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setRarity(byte newRarity) {
/* 102 */     this.rarity = newRarity;
/* 103 */     updateDisplayName();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public long getId() {
/* 111 */     return this.id;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public long getParentId() {
/* 119 */     return this.parentId;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void setParentId(long aParentId) {
/* 128 */     this.parentId = aParentId;
/*     */   }
/*     */ 
/*     */   
/*     */   public byte getMaterialId() {
/* 133 */     return this.materialId;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setMaterialId(byte newMaterial) {
/* 138 */     this.materialId = newMaterial;
/* 139 */     updateDisplayName();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public short getType() {
/* 147 */     return this.type;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getBaseName() {
/* 155 */     return this.baseName;
/*     */   }
/*     */ 
/*     */   
/*     */   void setBaseName(String baseName) {
/* 160 */     this.baseName = baseName;
/* 161 */     updateDisplayName();
/*     */   }
/*     */ 
/*     */   
/*     */   public String getHoverText() {
/* 166 */     return this.hoverText;
/*     */   }
/*     */ 
/*     */   
/*     */   void setType(short aType, String aBaseName) {
/* 171 */     this.type = aType;
/* 172 */     this.baseName = aBaseName;
/*     */     
/* 174 */     updateDisplayName();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getCustomName() {
/* 182 */     return this.customName;
/*     */   }
/*     */ 
/*     */   
/*     */   void setCustomName(String aCustomName) {
/* 187 */     this.customName = aCustomName;
/*     */     
/* 189 */     updateDisplayName();
/*     */   }
/*     */ 
/*     */   
/*     */   public String getDisplayName() {
/* 194 */     return this.displayName;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getGroupName() {
/* 199 */     return this.groupName;
/*     */   }
/*     */ 
/*     */   
/*     */   private void updateDisplayName() {
/* 204 */     StringBuilder sb = new StringBuilder();
/*     */     
/* 206 */     MaterialUtilities.insertRarityDescription(sb, this.rarity);
/*     */     
/* 208 */     if (Options.materialAsSuffix.value()) {
/*     */       
/* 210 */       MaterialUtilities.appendNameWithMaterialSuffix(sb, this.baseName, this.materialId);
/*     */     }
/*     */     else {
/*     */       
/* 214 */       MaterialUtilities.appendNameWithMaterial(sb, this.baseName, this.materialId);
/*     */     } 
/*     */ 
/*     */     
/* 218 */     if (MaterialUtilities.isGrain(this.materialId) || MaterialUtilities.isWood(this.materialId)) {
/*     */       
/* 220 */       this.groupName = this.baseName;
/*     */     }
/* 222 */     else if (ItemTypeUtilites.isInventoryGroup(this.typeBits)) {
/*     */ 
/*     */       
/* 225 */       this.groupName = sb.toString() + " group";
/*     */     }
/*     */     else {
/*     */       
/* 229 */       this.groupName = sb.toString();
/*     */     } 
/*     */     
/* 232 */     if (this.customName != null && this.customName.length() > 0)
/*     */     {
/* 234 */       sb.append(" (").append(this.customName).append(")");
/*     */     }
/*     */     
/* 237 */     this.displayName = sb.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float getQuality() {
/* 245 */     return this.quality;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float getDamage() {
/* 253 */     return this.damage;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float getWeight() {
/* 261 */     return this.weight;
/*     */   }
/*     */ 
/*     */   
/*     */   void setData(float aQl, float aDamage, float aWeight, short aImpIcon) {
/* 266 */     this.quality = aQl;
/* 267 */     this.damage = aDamage;
/* 268 */     this.weight = aWeight;
/* 269 */     this.improveIconId = aImpIcon;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getPrice() {
/* 277 */     return this.price;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public short getImproveIconId() {
/* 285 */     return this.improveIconId;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void setMarkedForUpdate(boolean aMarkedForUpdate) {
/* 294 */     this.markedForUpdate = aMarkedForUpdate;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isMarkedForUpdate() {
/* 302 */     return this.markedForUpdate;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<InventoryMetaItem> getChildren() {
/* 310 */     return this.children;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float getR() {
/* 318 */     return this.r;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void setR(float aR) {
/* 327 */     this.r = aR;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float getG() {
/* 335 */     return this.g;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void setG(float aG) {
/* 344 */     this.g = aG;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float getB() {
/* 352 */     return this.b;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void setB(float aB) {
/* 361 */     this.b = aB;
/*     */   }
/*     */ 
/*     */   
/*     */   void setColorOverride(boolean override) {
/* 366 */     this.colorOverride = override;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isColorOverride() {
/* 371 */     return this.colorOverride;
/*     */   }
/*     */ 
/*     */   
/*     */   public short getTypeBits() {
/* 376 */     return this.typeBits;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isUnfinished() {
/* 381 */     return this.baseName.toLowerCase().startsWith("unfinished");
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 387 */     if (Options.USE_DEV_DEBUG)
/*     */     {
/* 389 */       return "[" + this.id + "] {" + this.parentId + "} " + this.baseName + " (" + this.customName + ")";
/*     */     }
/* 391 */     return super.toString();
/*     */   }
/*     */ 
/*     */   
/*     */   public void setTemperatureState(byte newTemperature) {
/* 396 */     this.temperatureState = newTemperature;
/*     */   }
/*     */ 
/*     */   
/*     */   public byte getTemperature() {
/* 401 */     return this.temperatureState;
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
/*     */   public String getTemperatureStateText() {
/* 414 */     String msg = "";
/* 415 */     switch (getTemperature())
/*     */     
/*     */     { case 0:
/* 418 */         msg = "";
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
/* 443 */         return msg;case 5: msg = "It is glowing from heat."; return msg;case 1: msg = "It is very warm."; return msg;case 2: msg = "It is hot."; return msg;case 3: msg = "It is boiling."; return msg;case 4: msg = "It is searing hot."; return msg;case -1: msg = "It is frozen."; return msg; }  msg = ""; return msg;
/*     */   }
/*     */ 
/*     */   
/*     */   public float[] getRarityColors() {
/* 448 */     switch (this.rarity) {
/*     */       
/*     */       case 1:
/* 451 */         return new float[] { 0.26F, 0.6F, 0.88F };
/*     */       case 2:
/* 453 */         return new float[] { 0.0F, 1.0F, 1.0F };
/*     */       case 3:
/* 455 */         return new float[] { 1.0F, 0.0F, 1.0F };
/*     */     } 
/* 457 */     return new float[] { 1.0F, 1.0F, 1.0F };
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public byte getAuxData() {
/* 463 */     return this.auxData;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\game\inventory\InventoryMetaItem.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */