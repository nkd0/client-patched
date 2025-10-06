/*     */ package com.wurmonline.client.renderer.cell;
/*     */ 
/*     */ import com.wurmonline.client.WurmClientBase;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.resources.ResourceUrl;
/*     */ import com.wurmonline.client.resources.textures.PlayerFaceTextureBuilderGL;
/*     */ import com.wurmonline.client.resources.textures.PlayerTextureBuilderGL;
/*     */ import com.wurmonline.client.resources.textures.ResourceTextureLoader;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ import com.wurmonline.client.resources.textures.TextureLoadListener;
/*     */ import java.util.HashMap;
/*     */ import java.util.HashSet;
/*     */ import java.util.LinkedHashMap;
/*     */ import java.util.Map;
/*     */ import java.util.concurrent.atomic.AtomicBoolean;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class PlayerTexture
/*     */ {
/*     */   class PlayerBodyTextureLoader
/*     */     extends Thread
/*     */   {
/*     */     HashSet<String> textures;
/*     */     
/*     */     public PlayerBodyTextureLoader(HashSet<String> textures) {
/*  30 */       PlayerTexture.this.bodyTexturesPrepared.set(false);
/*  31 */       this.textures = textures;
/*     */     }
/*     */ 
/*     */     
/*     */     public void run() {
/*  36 */       for (String tex : this.textures) {
/*     */         
/*  38 */         String result = (tex.contains("skinColor") || tex.contains("Masks/")) ? tex : PlayerTexture.this.getTextureNameWithResolution(tex);
/*     */         
/*     */         try {
/*     */           ResourceUrl url;
/*  42 */           String key = result + Thread.currentThread().getId();
/*     */           
/*  44 */           if (tex.contains("skinColor")) {
/*  45 */             url = WurmClientBase.getResourceManager().getResource(result);
/*     */           } else {
/*  47 */             url = PlayerTexture.this.modelPath.derive(result);
/*  48 */           }  if (url == null)
/*     */             continue; 
/*  50 */           ResourceTextureLoader.prepareTexture(url, key, false);
/*  51 */           PlayerTexture.this.preparedBodyTextures.put(result, ResourceTextureLoader.getPreparedTexture(url, key));
/*     */         }
/*  53 */         catch (Exception e) {
/*     */           
/*  55 */           if (Options.USE_DEV_DEBUG)
/*     */           {
/*  57 */             System.out.println("Could not load" + result);
/*     */           }
/*     */         } 
/*     */       } 
/*  61 */       PlayerTexture.this.bodyTexturesPrepared.set(true);
/*     */     }
/*     */   }
/*     */   
/*     */   class PlayerFaceTextureLoader
/*     */     extends Thread {
/*     */     LinkedHashMap<String, String> textures;
/*     */     
/*     */     public PlayerFaceTextureLoader(LinkedHashMap<String, String> textures) {
/*  70 */       PlayerTexture.this.faceTexturesPrepared.set(false);
/*  71 */       this.textures = textures;
/*     */     }
/*     */ 
/*     */     
/*     */     public void run() {
/*  76 */       for (Map.Entry<String, String> ent : this.textures.entrySet()) {
/*     */         
/*  78 */         String result = ent.getValue();
/*     */         
/*     */         try {
/*  81 */           String key = result + Thread.currentThread().getId();
/*  82 */           ResourceUrl url = WurmClientBase.getResourceManager().getResource(result);
/*  83 */           if (url == null) {
/*     */             continue;
/*     */           }
/*  86 */           ResourceTextureLoader.prepareTexture(url, key, false);
/*  87 */           PlayerTexture.this.preparedFaceTextures.put(ent.getKey(), ResourceTextureLoader.getPreparedTexture(url, key));
/*     */         }
/*  89 */         catch (Exception e) {
/*     */           
/*  91 */           if (Options.USE_DEV_DEBUG)
/*     */           {
/*  93 */             System.out.println("Could not load" + result);
/*     */           }
/*     */         } 
/*     */       } 
/*  97 */       PlayerTexture.this.faceTexturesPrepared.set(true);
/*     */     }
/*     */   }
/*     */   
/* 101 */   private Map<String, Texture> preparedBodyTextures = new HashMap<>();
/* 102 */   private Map<String, Texture> preparedFaceTextures = new LinkedHashMap<>();
/*     */   
/* 104 */   private PlayerBodyTexture playerBodyTexture = new PlayerBodyTexture();
/* 105 */   private PlayerFaceTexture playerFaceTexture = new PlayerFaceTexture();
/*     */   
/*     */   protected boolean doneLoadingFace = false;
/*     */   
/*     */   protected boolean doneLoadingBody = false;
/*     */   
/*     */   protected boolean updateMesh = true;
/*     */   
/*     */   protected boolean compress = true;
/*     */   private PlayerTextureBuilderGL bodyBuilder;
/*     */   private PlayerFaceTextureBuilderGL faceBuilder;
/*     */   private Thread bodyLoaderThread;
/*     */   private Thread faceLoaderThread;
/* 118 */   private AtomicBoolean bodyTexturesPrepared = new AtomicBoolean(false);
/* 119 */   private AtomicBoolean faceTexturesPrepared = new AtomicBoolean(false);
/*     */   
/* 121 */   private String textureResolution = "1024";
/* 122 */   private String faceTextureResolution = "1024";
/*     */   
/*     */   private ResourceUrl modelPath;
/*     */   
/*     */   private String baseTextureName;
/*     */   private String baseClothTextureName;
/*     */   private String skinColourName;
/*     */   private Map<String, PlayerArmorBuilderComponent> armorTexture;
/*     */   private byte kingdomId;
/*     */   private boolean lowRes;
/*     */   private String sex;
/* 133 */   private static long lastTextureGenerated = 0L;
/*     */ 
/*     */   
/*     */   private static final long GENERATION_TIMEOUT = 100L;
/*     */ 
/*     */   
/*     */   public PlayerTexture() {
/* 140 */     this.doneLoadingFace = false;
/* 141 */     this.doneLoadingBody = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void tick() {
/* 146 */     if (System.currentTimeMillis() - lastTextureGenerated < 100L) {
/*     */       return;
/*     */     }
/* 149 */     if (!this.doneLoadingBody && this.bodyTexturesPrepared.get()) {
/*     */       
/* 151 */       if (this.bodyBuilder != null) {
/* 152 */         this.bodyBuilder.delete();
/*     */       }
/* 154 */       this.bodyBuilder = new PlayerTextureBuilderGL(this.preparedBodyTextures, this.modelPath, this.baseTextureName, this.baseClothTextureName, this.skinColourName, this.armorTexture, this.kingdomId, this.lowRes, this.compress);
/* 155 */       this.playerBodyTexture.textureLoaded(this.bodyBuilder.getTexture());
/* 156 */       this.preparedBodyTextures.clear();
/* 157 */       lastTextureGenerated = System.currentTimeMillis();
/*     */     } 
/* 159 */     if (!this.doneLoadingFace && this.faceTexturesPrepared.get()) {
/*     */       
/* 161 */       if (this.faceBuilder != null) {
/* 162 */         this.faceBuilder.delete();
/*     */       }
/* 164 */       this.faceBuilder = new PlayerFaceTextureBuilderGL(this.preparedFaceTextures, this.lowRes);
/* 165 */       this.playerFaceTexture.textureLoaded(this.faceBuilder.getTexture());
/* 166 */       this.preparedFaceTextures.clear();
/* 167 */       lastTextureGenerated = System.currentTimeMillis();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void loadPlayerBody(ResourceUrl modelPath, String baseTextureName, String baseClothTextureName, String skinColourName, Map<String, PlayerArmorBuilderComponent> armorTexture, byte kingdomId, boolean lowRes) {
/* 174 */     this.modelPath = modelPath;
/* 175 */     this.baseTextureName = baseTextureName;
/* 176 */     this.baseClothTextureName = baseClothTextureName;
/* 177 */     this.skinColourName = getTextureNameWithKingdomSuffix(skinColourName, kingdomId);
/* 178 */     this.armorTexture = armorTexture;
/* 179 */     this.kingdomId = kingdomId;
/* 180 */     this.lowRes = lowRes;
/*     */     
/* 182 */     this.doneLoadingBody = false;
/*     */     
/* 184 */     if (this.bodyLoaderThread != null) {
/* 185 */       this.bodyLoaderThread.interrupt();
/*     */     }
/* 187 */     if (lowRes) {
/* 188 */       this.textureResolution = "256";
/*     */     } else {
/* 190 */       this.textureResolution = String.valueOf(Options.getTextureSize(Options.maxTextureSize));
/*     */     } 
/*     */     
/* 193 */     HashSet<String> textures = new HashSet<>();
/* 194 */     for (PlayerArmorBuilderComponent comp : armorTexture.values()) {
/*     */       
/* 196 */       for (String texture : comp.getTextureList()) {
/*     */         
/* 198 */         textures.add(texture);
/*     */ 
/*     */         
/* 201 */         textures.add(texture.replace("textures", "textures/Masks"));
/*     */       } 
/*     */     } 
/* 204 */     textures.add(baseTextureName);
/* 205 */     textures.add(baseClothTextureName);
/* 206 */     textures.add(this.skinColourName);
/*     */     
/* 208 */     this.bodyTexturesPrepared.set(false);
/* 209 */     this.bodyLoaderThread = new PlayerBodyTextureLoader(textures);
/* 210 */     this.bodyLoaderThread.start();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void loadPlayerFace(PlayerFace playerFace, byte birthKingdomId, boolean isMale, boolean lowRes) {
/* 219 */     this.doneLoadingFace = false;
/* 220 */     this.sex = isMale ? "" : ".female";
/*     */     
/* 222 */     int texSize = Options.getTextureSize(Options.maxTextureSize);
/* 223 */     if (texSize == 1024)
/*     */     {
/* 225 */       texSize = 512;
/*     */     }
/*     */ 
/*     */     
/* 229 */     texSize = Math.min(texSize, 1024);
/*     */     
/* 231 */     if (lowRes)
/*     */     {
/* 233 */       texSize = 256;
/*     */     }
/*     */     
/* 236 */     this.faceTextureResolution = String.valueOf(texSize);
/*     */     
/* 238 */     LinkedHashMap<String, String> toLoad = new LinkedHashMap<>();
/*     */     
/* 240 */     toLoad.put("head", getTextureNameWithSexSufix(playerFace.getHeadTypeTextureName()));
/* 241 */     toLoad.put("eyeWhite", getTextureNameWithSexSufix("eyeWhite"));
/* 242 */     toLoad.put("eyeColor", getTextureNameWithKingdomAndResolutionSuffix(playerFace.getEyeColorTextureName() + this.sex, birthKingdomId));
/*     */     
/* 244 */     toLoad.put("eye", getTextureNameWithSexSufix(playerFace.getEyeTypeTextureName()));
/* 245 */     toLoad.put("eyebrow", getTextureNameWithSexSufix(playerFace.getEyeBrowTypeTextureName()));
/* 246 */     toLoad.put("chin", getTextureNameWithSexSufix(playerFace.getChinTypeTextureName()));
/* 247 */     toLoad.put("nose", getTextureNameWithSexSufix(playerFace.getnoseTypeTextureName()));
/* 248 */     toLoad.put("complexion", getTextureNameWithSexSufix(playerFace.getComplexionTypeTextureName()));
/* 249 */     toLoad.put("hair", getTextureNameWithSexSufix(playerFace.getHairTypeTextureName()));
/* 250 */     toLoad.put("facialHair", getTextureNameWithSexSufix(playerFace.getFacialHairTextureName()));
/*     */     
/* 252 */     toLoad.put("hairColor", playerFace.getHairColorTextureName() + "Default");
/* 253 */     toLoad.put("color", getTextureNameWithKingdomSuffix(playerFace.getSkinColorTextureName(), birthKingdomId));
/*     */     
/* 255 */     this.faceTexturesPrepared.set(false);
/* 256 */     this.faceLoaderThread = new PlayerFaceTextureLoader(toLoad);
/* 257 */     this.faceLoaderThread.start();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private String getTextureNameWithSexSufix(String textureName) {
/* 266 */     return textureName + this.sex + "." + this.faceTextureResolution;
/*     */   }
/*     */ 
/*     */   
/*     */   private String getTextureNameWithKingdomAndResolutionSuffix(String textureName, byte kingdomId) {
/* 271 */     String kName = getBirthKingdomName(kingdomId);
/*     */     
/* 273 */     if (!kName.equalsIgnoreCase("Hots"))
/* 274 */       kName = "Default"; 
/* 275 */     return textureName + kName + "." + this.faceTextureResolution;
/*     */   }
/*     */ 
/*     */   
/*     */   private String getTextureNameWithKingdomSuffix(String textureName, byte kingdomId) {
/* 280 */     String kName = getBirthKingdomName(kingdomId);
/*     */     
/* 282 */     if (!kName.equalsIgnoreCase("Hots"))
/* 283 */       kName = "Default"; 
/* 284 */     return textureName + kName;
/*     */   }
/*     */ 
/*     */   
/*     */   private String getTextureNameWithResolution(String textureName) {
/* 289 */     String resultTextureName = "";
/*     */     
/* 291 */     if (textureName != null)
/*     */     {
/* 293 */       if (textureName.indexOf('/') != -1) {
/*     */         
/* 295 */         String beginning = textureName.substring(0, textureName.indexOf('/'));
/* 296 */         String ending = textureName.substring(textureName.indexOf('/'));
/* 297 */         resultTextureName = beginning + "/" + this.textureResolution + ending;
/*     */       }
/*     */       else {
/*     */         
/* 301 */         resultTextureName = textureName;
/*     */       } 
/*     */     }
/*     */     
/* 305 */     return resultTextureName;
/*     */   }
/*     */ 
/*     */   
/*     */   private static String getBirthKingdomName(byte kingdomId) {
/* 310 */     String baseTextureName = "Default";
/* 311 */     switch (kingdomId)
/*     */     
/*     */     { case 2:
/* 314 */         baseTextureName = "Default";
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
/* 330 */         return baseTextureName;case 1: baseTextureName = "Hots"; return baseTextureName;case 4: baseTextureName = "Jk"; return baseTextureName;case 8: baseTextureName = "Mr"; return baseTextureName; }  baseTextureName = "Default"; return baseTextureName;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setCompression(boolean compress) {
/* 335 */     this.compress = compress;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setUpdateMesh(boolean updateMesh) {
/* 340 */     this.updateMesh = updateMesh;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean getUpdateMesh() {
/* 345 */     return this.updateMesh;
/*     */   }
/*     */ 
/*     */   
/*     */   public Texture getFaceTexture() {
/* 350 */     return this.playerFaceTexture.getTexture();
/*     */   }
/*     */ 
/*     */   
/*     */   public Texture getBodyTexture() {
/* 355 */     return this.playerBodyTexture.getTexture();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private class PlayerBodyTexture
/*     */     implements TextureLoadListener
/*     */   {
/*     */     private Texture bodyTexture;
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public void textureLoaded(Texture texture) {
/* 370 */       this.bodyTexture = texture;
/* 371 */       PlayerTexture.this.doneLoadingBody = true;
/* 372 */       if (PlayerTexture.this.doneLoadingFace)
/*     */       {
/* 374 */         PlayerTexture.this.updateMesh = true;
/*     */       }
/*     */     }
/*     */ 
/*     */     
/*     */     protected Texture getTexture() {
/* 380 */       return this.bodyTexture;
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private class PlayerFaceTexture
/*     */     implements TextureLoadListener
/*     */   {
/*     */     private Texture faceTexture;
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public void textureLoaded(Texture texture) {
/* 396 */       this.faceTexture = texture;
/* 397 */       PlayerTexture.this.doneLoadingFace = true;
/*     */       
/* 399 */       if (PlayerTexture.this.doneLoadingBody)
/*     */       {
/* 401 */         PlayerTexture.this.updateMesh = true;
/*     */       }
/*     */     }
/*     */ 
/*     */     
/*     */     protected Texture getTexture() {
/* 407 */       return this.faceTexture;
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void delete() {
/* 413 */     if (this.faceBuilder != null)
/* 414 */       this.faceBuilder.delete(); 
/* 415 */     if (this.bodyBuilder != null)
/* 416 */       this.bodyBuilder.delete(); 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\cell\PlayerTexture.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */