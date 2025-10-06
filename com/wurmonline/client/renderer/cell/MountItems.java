/*     */ package com.wurmonline.client.renderer.cell;
/*     */ 
/*     */ import com.wurmonline.client.renderer.model.collada.ColladaModelData;
/*     */ import com.wurmonline.client.renderer.model.collada.StaticColladaModelData;
/*     */ import com.wurmonline.client.renderer.model.collada.importer.ColladaModel;
/*     */ import com.wurmonline.client.resources.textures.ResourceTextureLoader;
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
/*     */ public class MountItems
/*     */ {
/*     */   private ColladaModel model;
/*     */   private boolean shouldChangeItems = true;
/*     */   private String bardingName;
/*     */   private String baseName;
/*     */   private String saddleName;
/*     */   private String bardingTextureOverrideName;
/*     */   private String[] shoeNames;
/*     */   private String[] shoeTextureOverrideNames;
/*     */   private String lavaName;
/*     */   private String bridleName;
/*     */   private String bagsName;
/*     */   private boolean hasNet = false;
/*     */   private boolean isBoat = false;
/*     */   final MobileModelRenderable creature;
/*     */   
/*     */   public MountItems(MobileModelRenderable creature) {
/*  38 */     this.creature = creature;
/*  39 */     this.bardingTextureOverrideName = "";
/*     */     
/*  41 */     this.shoeNames = new String[4];
/*  42 */     this.shoeTextureOverrideNames = new String[4];
/*  43 */     for (int i = 0; i < 4; i++) {
/*  44 */       this.shoeTextureOverrideNames[i] = "";
/*     */     }
/*  46 */     changeBarding(false, (byte)-1);
/*  47 */     changeSaddle(false);
/*  48 */     changeBags(false, (byte)0);
/*  49 */     changeBridle(false);
/*  50 */     changeShoes((byte)15, false, (byte)-1);
/*     */   }
/*     */ 
/*     */   
/*     */   public void changeBarding(boolean hasBarding, byte material) {
/*  55 */     if (hasBarding) {
/*     */       
/*  57 */       if (material == 17)
/*     */       {
/*  59 */         this.baseName = "BodyBarded01";
/*  60 */         this.bardingName = "Cloth_barding";
/*  61 */         this.bardingTextureOverrideName = "";
/*  62 */         this.lavaName = "bodylavabarded01";
/*     */       }
/*  64 */       else if (material == 11)
/*     */       {
/*  66 */         this.baseName = "BodyBarded03";
/*  67 */         this.bardingName = "Chain_barding";
/*  68 */         this.bardingTextureOverrideName = "";
/*  69 */         this.lavaName = "bodylavabarded03";
/*     */       }
/*  71 */       else if (material == 16)
/*     */       {
/*  73 */         this.baseName = "BodyBarded02";
/*  74 */         this.bardingName = "Leather_barding";
/*  75 */         this.bardingTextureOverrideName = "";
/*  76 */         this.lavaName = "bodylavabarded02";
/*     */       }
/*  78 */       else if (material == 7)
/*     */       {
/*  80 */         this.baseName = "BodyBarded03";
/*  81 */         this.bardingName = "Chain_barding";
/*  82 */         this.bardingTextureOverrideName = "chain.barding.gold";
/*  83 */         this.lavaName = "bodylavabarded03";
/*     */       }
/*  85 */       else if (material == 10)
/*     */       {
/*  87 */         this.baseName = "BodyBarded03";
/*  88 */         this.bardingName = "Chain_barding";
/*  89 */         this.bardingTextureOverrideName = "chain.barding.copper";
/*  90 */         this.lavaName = "bodylavabarded03";
/*     */       }
/*  92 */       else if (material == 31)
/*     */       {
/*  94 */         this.baseName = "BodyBarded03";
/*  95 */         this.bardingName = "Chain_barding";
/*  96 */         this.bardingTextureOverrideName = "chain.barding.bronze";
/*  97 */         this.lavaName = "bodylavabarded03";
/*     */       }
/*  99 */       else if (material == 9)
/*     */       {
/* 101 */         this.baseName = "BodyBarded03";
/* 102 */         this.bardingName = "Chain_barding";
/* 103 */         this.bardingTextureOverrideName = "chain.barding.steel";
/* 104 */         this.lavaName = "bodylavabarded03";
/*     */       }
/* 106 */       else if (material == 8)
/*     */       {
/* 108 */         this.baseName = "BodyBarded03";
/* 109 */         this.bardingName = "Chain_barding";
/* 110 */         this.bardingTextureOverrideName = "chain.barding.silver";
/* 111 */         this.lavaName = "bodylavabarded03";
/*     */       }
/* 113 */       else if (material == 67)
/*     */       {
/* 115 */         this.baseName = "BodyBarded03";
/* 116 */         this.bardingName = "Chain_barding";
/* 117 */         this.bardingTextureOverrideName = "chain.barding.seryll";
/* 118 */         this.lavaName = "bodylavabarded03";
/*     */       }
/* 120 */       else if (material == 56)
/*     */       {
/* 122 */         this.baseName = "BodyBarded03";
/* 123 */         this.bardingName = "Chain_barding";
/* 124 */         this.bardingTextureOverrideName = "chain.barding.adamantine";
/* 125 */         this.lavaName = "bodylavabarded03";
/*     */       }
/* 127 */       else if (material == 57)
/*     */       {
/* 129 */         this.baseName = "BodyBarded03";
/* 130 */         this.bardingName = "Chain_barding";
/* 131 */         this.bardingTextureOverrideName = "chain.barding.glimmersteel";
/* 132 */         this.lavaName = "bodylavabarded03";
/*     */       }
/* 134 */       else if (material == 30)
/*     */       {
/* 136 */         this.baseName = "BodyBarded03";
/* 137 */         this.bardingName = "Chain_barding";
/* 138 */         this.bardingTextureOverrideName = "chain.barding.brass";
/* 139 */         this.lavaName = "bodylavabarded03";
/*     */       }
/* 141 */       else if (material == 12)
/*     */       {
/* 143 */         this.baseName = "BodyBarded03";
/* 144 */         this.bardingName = "Chain_barding";
/* 145 */         this.bardingTextureOverrideName = "chain.barding.lead";
/* 146 */         this.lavaName = "bodylavabarded03";
/*     */       }
/* 148 */       else if (material == 34)
/*     */       {
/* 150 */         this.baseName = "BodyBarded03";
/* 151 */         this.bardingName = "Chain_barding";
/* 152 */         this.bardingTextureOverrideName = "chain.barding.tin";
/* 153 */         this.lavaName = "bodylavabarded03";
/*     */       }
/* 155 */       else if (material == 13)
/*     */       {
/* 157 */         this.baseName = "BodyBarded03";
/* 158 */         this.bardingName = "Chain_barding";
/* 159 */         this.bardingTextureOverrideName = "chain.barding.zinc";
/* 160 */         this.lavaName = "bodylavabarded03";
/*     */       }
/* 162 */       else if (material == 96)
/*     */       {
/* 164 */         this.baseName = "BodyBarded03";
/* 165 */         this.bardingName = "Chain_barding";
/* 166 */         this.bardingTextureOverrideName = "chain.barding.electrum";
/* 167 */         this.lavaName = "bodylavabarded03";
/*     */       }
/*     */     
/*     */     } else {
/*     */       
/* 172 */       this.baseName = "bodyMesh";
/* 173 */       this.lavaName = "bodylavaMesh";
/* 174 */       this.bardingName = "DONTADD";
/*     */     } 
/* 176 */     this.shouldChangeItems = true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void changeSaddle(boolean hasSaddle) {
/* 181 */     if (hasSaddle) {
/*     */       
/* 183 */       this.saddleName = "saddle";
/*     */     }
/*     */     else {
/*     */       
/* 187 */       this.saddleName = "DONTADD";
/*     */     } 
/*     */     
/* 190 */     this.shouldChangeItems = true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void changeBridle(boolean hasBridle) {
/* 195 */     if (hasBridle) {
/*     */       
/* 197 */       this.bridleName = "bridle";
/*     */     }
/*     */     else {
/*     */       
/* 201 */       this.bridleName = "DONTADD";
/*     */     } 
/*     */     
/* 204 */     this.shouldChangeItems = true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void changeShoes(byte shoes, boolean add, byte material) {
/* 213 */     for (int i = 0; i < 4; i++) {
/* 214 */       if ((shoes & 1 << i) == 1 << i) {
/*     */         
/* 216 */         this.shoeNames[i] = add ? ("horseshoe" + (i + 1)) : "DONTADD";
/*     */         
/* 218 */         if (add) {
/*     */           
/* 220 */           if (material == 7) {
/* 221 */             this.shoeTextureOverrideNames[i] = "horseshoe.gold";
/* 222 */           } else if (material == 8) {
/* 223 */             this.shoeTextureOverrideNames[i] = "horseshoe.silver";
/* 224 */           } else if (material == 9) {
/* 225 */             this.shoeTextureOverrideNames[i] = "horseshoe.steel";
/* 226 */           } else if (material == 96) {
/* 227 */             this.shoeTextureOverrideNames[i] = "horseshoe.electrum";
/*     */           } else {
/* 229 */             this.shoeTextureOverrideNames[i] = "";
/*     */           } 
/*     */         } else {
/* 232 */           this.shoeTextureOverrideNames[i] = "";
/*     */         } 
/*     */       } 
/* 235 */     }  this.shouldChangeItems = true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void changeKeepNet(boolean hasNet) {
/* 240 */     this.hasNet = hasNet;
/* 241 */     this.isBoat = true;
/* 242 */     this.shouldChangeItems = true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setIsBoat(boolean isBoat) {
/* 247 */     this.isBoat = isBoat;
/* 248 */     this.shouldChangeItems = true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static byte getFootMap(byte slot) {
/* 254 */     if (slot == 0)
/* 255 */       return 1; 
/* 256 */     if (slot == 1)
/* 257 */       return 2; 
/* 258 */     if (slot == 9)
/* 259 */       return 4; 
/* 260 */     if (slot == 10) {
/* 261 */       return 8;
/*     */     }
/* 263 */     return 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public void changeBags(boolean hasBags, byte auxData) {
/* 268 */     if (hasBags) {
/*     */ 
/*     */ 
/*     */       
/* 272 */       switch (auxData) {
/*     */         
/*     */         case 1:
/* 275 */           this.bagsName = "bag";
/*     */           break;
/*     */         case 2:
/* 278 */           this.bagsName = "xmas";
/*     */           break;
/*     */         default:
/* 281 */           this.bagsName = "bag";
/*     */           break;
/*     */       } 
/*     */     
/*     */     } else {
/* 286 */       this.bagsName = "DONTADD";
/*     */     } 
/* 288 */     this.shouldChangeItems = true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateItems() {
/* 293 */     this.shouldChangeItems = true;
/* 294 */     if (this.shouldChangeItems) {
/*     */       
/* 296 */       if (this.model == null)
/*     */       {
/* 298 */         if (this.creature.getModelWrapper() != null)
/*     */         {
/* 300 */           if (this.creature.getModelWrapper().isCollada()) {
/*     */             
/* 302 */             this.model = ((ColladaModelData)this.creature.getModelWrapper().getModelData()).getModel();
/*     */           }
/* 304 */           else if (this.creature.getModelWrapper().getModelData() instanceof StaticColladaModelData) {
/*     */             
/* 306 */             this.model = ((StaticColladaModelData)this.creature.getModelWrapper().getModelData()).getModel();
/*     */           } 
/*     */         }
/*     */       }
/*     */       
/* 311 */       if (this.model != null) {
/*     */ 
/*     */         
/* 314 */         if (this.model.getCanHaveMountItems())
/*     */         {
/* 316 */           if (this.isBoat) {
/* 317 */             calculateItemsBoat();
/*     */           } else {
/* 319 */             calculateItems();
/*     */           }  } 
/* 321 */         this.shouldChangeItems = false;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void calculateItems() {
/* 328 */     reset();
/*     */ 
/*     */ 
/*     */     
/* 332 */     if (this.model.getGeometryArray() != null)
/*     */     {
/* 334 */       for (int i = 0; i < (this.model.getGeometryArray()).length; i++) {
/*     */         
/* 336 */         if (this.model.getGeometryArray()[i].getTriangleMeshArray() != null)
/*     */         {
/* 338 */           for (int j = 0; j < (this.model.getGeometryArray()[i].getTriangleMeshArray()).length; j++) {
/*     */             
/* 340 */             String name = this.model.getGeometryArray()[i].getTriangleMeshArray()[j].getName();
/* 341 */             if (name.contains(this.bardingName)) {
/*     */               
/* 343 */               (this.model.getGeometryArray()[i].getTriangleMeshArray()[j]).enableRender = true;
/*     */               
/* 345 */               if (!this.bardingTextureOverrideName.isEmpty()) {
/* 346 */                 this.model.getGeometryArray()[i].getTriangleMeshArray()[j].setOverridedTexture(ResourceTextureLoader.getTexture(this.bardingTextureOverrideName));
/*     */               } else {
/* 348 */                 this.model.getGeometryArray()[i].getTriangleMeshArray()[j].setOverridedTexture(null);
/*     */               } 
/* 350 */             } else if (name.contains(this.baseName)) {
/*     */               
/* 352 */               (this.model.getGeometryArray()[i].getTriangleMeshArray()[j]).enableRender = true;
/*     */             }
/* 354 */             else if (name.contains(this.lavaName)) {
/*     */               
/* 356 */               (this.model.getGeometryArray()[i].getTriangleMeshArray()[j]).enableRender = true;
/*     */             }
/* 358 */             else if (name.contains(this.bridleName)) {
/*     */               
/* 360 */               (this.model.getGeometryArray()[i].getTriangleMeshArray()[j]).enableRender = true;
/*     */             }
/* 362 */             else if (name.contains(this.saddleName)) {
/*     */               
/* 364 */               (this.model.getGeometryArray()[i].getTriangleMeshArray()[j]).enableRender = true;
/*     */             }
/* 366 */             else if (name.contains(this.bagsName)) {
/* 367 */               (this.model.getGeometryArray()[i].getTriangleMeshArray()[j]).enableRender = true;
/*     */             } else {
/*     */               
/* 370 */               for (int z = 0; z < 4; z++) {
/* 371 */                 if (name.contains(this.shoeNames[z])) {
/*     */                   
/* 373 */                   (this.model.getGeometryArray()[i].getTriangleMeshArray()[j]).enableRender = true;
/*     */                   
/* 375 */                   if (!this.shoeTextureOverrideNames[z].isEmpty()) {
/* 376 */                     this.model.getGeometryArray()[i].getTriangleMeshArray()[j].setOverridedTexture(ResourceTextureLoader.getTexture(this.shoeTextureOverrideNames[z]));
/*     */                   } else {
/* 378 */                     this.model.getGeometryArray()[i].getTriangleMeshArray()[j].setOverridedTexture(null);
/*     */                   } 
/*     */                 } 
/*     */               } 
/*     */             } 
/*     */           }  } 
/*     */       } 
/*     */     }
/*     */   }
/*     */   
/*     */   private void calculateItemsBoat() {
/* 389 */     reset();
/*     */ 
/*     */ 
/*     */     
/* 393 */     if (this.model.getGeometryArray() != null)
/*     */     {
/* 395 */       for (int i = 0; i < (this.model.getGeometryArray()).length; i++) {
/*     */         
/* 397 */         if (this.model.getGeometryArray()[i].getTriangleMeshArray() != null)
/*     */         {
/* 399 */           for (int j = 0; j < (this.model.getGeometryArray()[i].getTriangleMeshArray()).length; j++) {
/*     */             
/* 401 */             String name = this.model.getGeometryArray()[i].getTriangleMeshArray()[j].getName();
/* 402 */             if (name.contains("SailingShip") || name.contains("rowingBoat")) {
/*     */               
/* 404 */               (this.model.getGeometryArray()[i].getTriangleMeshArray()[j]).enableRender = true;
/*     */             }
/* 406 */             else if ((name.contains("Net") || name.contains("Frame")) && this.hasNet) {
/*     */               
/* 408 */               (this.model.getGeometryArray()[i].getTriangleMeshArray()[j]).enableRender = true;
/*     */             } 
/*     */           } 
/*     */         }
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void reset() {
/* 419 */     if (this.model.getGeometryArray() != null)
/*     */     {
/* 421 */       for (int i = 0; i < (this.model.getGeometryArray()).length; i++) {
/*     */         
/* 423 */         if (this.model.getGeometryArray()[i].getTriangleMeshArray() != null)
/*     */         {
/* 425 */           for (int j = 0; j < (this.model.getGeometryArray()[i].getTriangleMeshArray()).length; j++)
/*     */           {
/* 427 */             (this.model.getGeometryArray()[i].getTriangleMeshArray()[j]).enableRender = false;
/*     */           }
/*     */         }
/*     */       } 
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\cell\MountItems.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */