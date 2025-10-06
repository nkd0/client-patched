/*     */ package com.wurmonline.client.renderer.cell;
/*     */ 
/*     */ import com.wurmonline.client.renderer.Color;
/*     */ 
/*     */ 
/*     */ public class PlayerFace
/*     */ {
/*   8 */   private String hairTypeModelName = "hair0";
/*   9 */   private String headTypeMeshName = "upperFace0";
/*  10 */   private String chinTypeMeshName = "lowerFace0";
/*  11 */   private String noseTypeMeshName = "nose0";
/*  12 */   private String facialHairMeshName = "facialHair0";
/*  13 */   private final String baseMeshName = "backpart";
/*     */   
/*  15 */   private String headTypeTextureName = "upperFace0";
/*  16 */   private String eyeTypeTextureName = "eyeType0";
/*  17 */   private String eyeBrowTypeTextureName = "eyebrow0";
/*  18 */   private String complexionTypeTextureName = "complexion0";
/*  19 */   private String chinTypeTextureName = "lowerFace0";
/*  20 */   private String hairTypeTextureName = "hairType0";
/*  21 */   private String facialHairTextureName = "facialHair0";
/*  22 */   private String eyeColorTextureName = "eyeColor0";
/*  23 */   private String hairColorTextureName = "hairColor0";
/*  24 */   private String skinColorTextureName = "skinColor0";
/*  25 */   private String noseTypeTextureName = "nose0";
/*     */   
/*  27 */   private int headType = 0;
/*  28 */   private int eyeType = 0;
/*  29 */   private int complexionType = 0;
/*  30 */   private int mouthType = 0;
/*  31 */   private int hairType = 0;
/*  32 */   private int noseType = 0;
/*  33 */   private int facialHairOrEyeBrow = 0;
/*  34 */   private int eyeColor = 0;
/*  35 */   private int hairColor = 0;
/*  36 */   private int skinColor = 0;
/*  37 */   private long ownface = 0L;
/*     */   
/*  39 */   private String faceId = "";
/*     */   
/*  41 */   private final byte bitMask = 7;
/*     */   
/*  43 */   private final String[] meshTypes = new String[5];
/*     */   
/*  45 */   private final Color hairColorData = new Color();
/*     */   
/*     */   private boolean changeHair = true;
/*  48 */   private String lastHairType = "";
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void loadFace(long face, boolean isMale, byte bloodKingdom) {
/*  56 */     this.headType = (int)face & 0x7;
/*  57 */     this.eyeType = (int)(face >> 3L) & 0x7;
/*  58 */     this.complexionType = (int)(face >> 6L) & 0x7;
/*  59 */     this.mouthType = (int)(face >> 9L) & 0x7;
/*  60 */     this.hairType = (int)(face >> 12L) & 0x7;
/*  61 */     this.noseType = (int)(face >> 15L) & 0x7;
/*  62 */     this.facialHairOrEyeBrow = (int)(face >> 18L) & 0x7;
/*  63 */     this.eyeColor = (int)(face >> 21L) & 0x7;
/*  64 */     this.hairColor = (int)(face >> 24L) & 0x7;
/*  65 */     this.skinColor = (int)(face >> 27L) & 0x7;
/*     */     
/*  67 */     this.hairTypeModelName = "hair" + this.hairType;
/*  68 */     this.headTypeMeshName = "upperFace" + this.headType;
/*  69 */     this.chinTypeMeshName = "lowerFace" + this.mouthType;
/*  70 */     this.noseTypeMeshName = "nose" + this.noseType;
/*     */     
/*  72 */     this.headTypeTextureName = "upperFace" + this.headType;
/*  73 */     this.eyeTypeTextureName = "eyeType" + this.eyeType;
/*  74 */     this.complexionTypeTextureName = "complexion" + this.complexionType;
/*  75 */     this.chinTypeTextureName = "lowerFace" + this.mouthType;
/*  76 */     this.hairTypeTextureName = "hairType" + this.hairType;
/*  77 */     this.noseTypeTextureName = "nose" + this.noseType;
/*     */     
/*  79 */     this.eyeColorTextureName = "eyeColor" + this.eyeColor;
/*  80 */     this.hairColorTextureName = "hairColor" + this.hairColor;
/*  81 */     this.skinColorTextureName = "skinColor" + this.skinColor;
/*     */     
/*  83 */     if (isMale) {
/*     */       
/*  85 */       this.facialHairMeshName = "facialHair" + this.facialHairOrEyeBrow;
/*  86 */       this.facialHairTextureName = "facialHair" + this.facialHairOrEyeBrow;
/*     */       
/*  88 */       this.eyeBrowTypeTextureName = "eyebrow" + this.headType;
/*     */     
/*     */     }
/*     */     else {
/*     */       
/*  93 */       this.facialHairMeshName = "facialHair0";
/*  94 */       this.facialHairTextureName = "facialHair0";
/*     */       
/*  96 */       this.eyeBrowTypeTextureName = "eyebrow" + this.facialHairOrEyeBrow;
/*     */     } 
/*     */     
/*  99 */     this.faceId = "" + this.headType + this.eyeType + this.complexionType + this.mouthType + this.hairType + this.noseType + this.facialHairOrEyeBrow + this.eyeColor + this.hairColor + this.skinColor;
/*     */ 
/*     */ 
/*     */     
/* 103 */     this.ownface = face;
/*     */     
/* 105 */     updateMeshTypes();
/* 106 */     calculatehairColour(bloodKingdom);
/*     */     
/* 108 */     if (!this.lastHairType.equals(this.hairTypeModelName))
/*     */     {
/* 110 */       this.changeHair = true;
/*     */     }
/*     */     
/* 113 */     this.lastHairType = this.hairTypeModelName;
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
/*     */   public long save(long headType, long eyeType, long noseType, long chinType, long complexionType, long skinColor, long eyeColor, long hairType, long facialHairOrEyeBrow, long hairColor, byte bloodKingdom) {
/* 149 */     long face = headType + (eyeType << 3L) + (complexionType << 6L) + (chinType << 9L) + (hairType << 12L) + (noseType << 15L) + (facialHairOrEyeBrow << 18L) + (eyeColor << 21L) + (hairColor << 24L) + (skinColor << 27L);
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
/* 160 */     this.ownface = face;
/*     */     
/* 162 */     updateMeshTypes();
/* 163 */     calculatehairColour(bloodKingdom);
/*     */     
/* 165 */     if (!this.lastHairType.equals(this.hairTypeModelName))
/*     */     {
/* 167 */       this.changeHair = true;
/*     */     }
/*     */     
/* 170 */     this.lastHairType = this.hairTypeModelName;
/*     */     
/* 172 */     return face;
/*     */   }
/*     */ 
/*     */   
/*     */   public long save(long face, byte bloodKingdom) {
/* 177 */     this.ownface = face;
/*     */     
/* 179 */     updateMeshTypes();
/* 180 */     calculatehairColour(bloodKingdom);
/*     */     
/* 182 */     if (!this.lastHairType.equals(this.hairTypeModelName))
/*     */     {
/* 184 */       this.changeHair = true;
/*     */     }
/*     */     
/* 187 */     this.lastHairType = this.hairTypeModelName;
/*     */     
/* 189 */     return face;
/*     */   }
/*     */ 
/*     */   
/*     */   public void loadOwnface(boolean isMale, byte bloodKingdom) {
/* 194 */     loadFace(this.ownface, isMale, bloodKingdom);
/*     */   }
/*     */ 
/*     */   
/*     */   public String getHeadTypeTextureName() {
/* 199 */     return this.headTypeTextureName;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getEyeTypeTextureName() {
/* 204 */     return this.eyeTypeTextureName;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getEyeBrowTypeTextureName() {
/* 209 */     return this.eyeBrowTypeTextureName;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getnoseTypeTextureName() {
/* 214 */     return this.noseTypeTextureName;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getComplexionTypeTextureName() {
/* 219 */     return this.complexionTypeTextureName;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getChinTypeTextureName() {
/* 224 */     return this.chinTypeTextureName;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getHairTypeTextureName() {
/* 229 */     return this.hairTypeTextureName;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getFacialHairTextureName() {
/* 234 */     return this.facialHairTextureName;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getEyeColorTextureName() {
/* 239 */     return this.eyeColorTextureName;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getHairColorTextureName() {
/* 244 */     return this.hairColorTextureName;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getSkinColorTextureName() {
/* 249 */     return this.skinColorTextureName;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getHairTypeModelName() {
/* 254 */     return this.hairTypeModelName;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getHeadTypeMeshName() {
/* 259 */     return this.headTypeMeshName;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getMouthTypeMeshName() {
/* 264 */     return this.chinTypeMeshName;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getNoseTypeMeshName() {
/* 269 */     return this.noseTypeMeshName;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getFacialHairMeshName() {
/* 274 */     return this.facialHairMeshName;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getFaceId() {
/* 279 */     return this.faceId;
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateMeshTypes() {
/* 284 */     this.meshTypes[0] = this.headTypeMeshName;
/* 285 */     this.meshTypes[1] = this.chinTypeMeshName;
/* 286 */     this.meshTypes[2] = this.noseTypeMeshName;
/* 287 */     this.meshTypes[3] = this.facialHairMeshName;
/* 288 */     this.meshTypes[4] = "backpart";
/*     */   }
/*     */ 
/*     */   
/*     */   public String[] getMeshTypes() {
/* 293 */     return this.meshTypes;
/*     */   }
/*     */ 
/*     */   
/*     */   private void calculatehairColour(byte bloodKingdom) {
/* 298 */     switch (bloodKingdom) {
/*     */       
/*     */       case 2:
/* 301 */         setHairColorDefault();
/*     */         return;
/*     */       case 1:
/* 304 */         setHairColorDefault();
/*     */         return;
/*     */       case 4:
/* 307 */         setHairColorDefault();
/*     */         return;
/*     */       case 8:
/* 310 */         setHairColorDefault();
/*     */         return;
/*     */     } 
/* 313 */     setHairColorDefault();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Color getHairColour() {
/* 320 */     return this.hairColorData;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean getChangeHair() {
/* 325 */     return this.changeHair;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setChangeHair(boolean changeHair) {
/* 330 */     this.changeHair = changeHair;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getHeadType() {
/* 335 */     return this.headType;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getEyeType() {
/* 340 */     return this.eyeType;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getComplexionType() {
/* 345 */     return this.complexionType;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getMouthType() {
/* 350 */     return this.mouthType;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getHairType() {
/* 355 */     return this.hairType;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getNoseType() {
/* 360 */     return this.noseType;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getFacialHairOrEyeBrow() {
/* 365 */     return this.facialHairOrEyeBrow;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getEyeColor() {
/* 370 */     return this.eyeColor;
/*     */   }
/*     */ 
/*     */   
/*     */   public final int getHairColorValue() {
/* 375 */     return this.hairColor;
/*     */   }
/*     */ 
/*     */   
/*     */   public final Color getHairColor() {
/* 380 */     return this.hairColorData;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getSkinColor() {
/* 385 */     return this.skinColor;
/*     */   }
/*     */ 
/*     */   
/*     */   private void setHairColorDefault() {
/* 390 */     if (getHairColorTextureName().contains("0")) {
/*     */       
/* 392 */       this.hairColorData.r = 0.14902F;
/* 393 */       this.hairColorData.g = 0.15294F;
/* 394 */       this.hairColorData.b = 0.16471F;
/*     */     
/*     */     }
/* 397 */     else if (getHairColorTextureName().contains("1")) {
/*     */       
/* 399 */       this.hairColorData.r = 0.94118F;
/* 400 */       this.hairColorData.g = 0.83529F;
/* 401 */       this.hairColorData.b = 0.71765F;
/*     */     
/*     */     }
/* 404 */     else if (getHairColorTextureName().contains("2")) {
/*     */       
/* 406 */       this.hairColorData.r = 0.43137F;
/* 407 */       this.hairColorData.g = 0.28627F;
/* 408 */       this.hairColorData.b = 0.22353F;
/*     */     
/*     */     }
/* 411 */     else if (getHairColorTextureName().contains("3")) {
/*     */       
/* 413 */       this.hairColorData.r = 0.94118F;
/* 414 */       this.hairColorData.g = 0.90588F;
/* 415 */       this.hairColorData.b = 0.84314F;
/*     */     
/*     */     }
/* 418 */     else if (getHairColorTextureName().contains("4")) {
/*     */       
/* 420 */       this.hairColorData.r = 0.76471F;
/* 421 */       this.hairColorData.g = 0.45098F;
/* 422 */       this.hairColorData.b = 0.23922F;
/*     */     
/*     */     }
/* 425 */     else if (getHairColorTextureName().contains("5")) {
/*     */       
/* 427 */       this.hairColorData.r = 0.2549F;
/* 428 */       this.hairColorData.g = 0.18431F;
/* 429 */       this.hairColorData.b = 0.14902F;
/*     */     
/*     */     }
/* 432 */     else if (getHairColorTextureName().contains("6")) {
/*     */       
/* 434 */       this.hairColorData.r = 0.768F;
/* 435 */       this.hairColorData.g = 0.67F;
/* 436 */       this.hairColorData.b = 0.329F;
/*     */     }
/* 438 */     else if (getHairColorTextureName().contains("7")) {
/*     */       
/* 440 */       this.hairColorData.r = 0.615F;
/* 441 */       this.hairColorData.g = 0.223F;
/* 442 */       this.hairColorData.b = 0.066F;
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\cell\PlayerFace.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */