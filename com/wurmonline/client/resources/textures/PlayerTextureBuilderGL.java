/*     */ package com.wurmonline.client.resources.textures;
/*     */ 
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.Color;
/*     */ import com.wurmonline.client.renderer.Matrix;
/*     */ import com.wurmonline.client.renderer.backend.Offscreen;
/*     */ import com.wurmonline.client.renderer.backend.Pipeline;
/*     */ import com.wurmonline.client.renderer.backend.Primitive;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.backend.RenderState;
/*     */ import com.wurmonline.client.renderer.backend.Target;
/*     */ import com.wurmonline.client.renderer.cell.PlayerArmorBuilderComponent;
/*     */ import com.wurmonline.client.renderer.shaders.Program;
/*     */ import com.wurmonline.client.renderer.shaders.ProgramBindings;
/*     */ import com.wurmonline.client.renderer.shaders.StateUniformManager;
/*     */ import com.wurmonline.client.resources.ResourceUrl;
/*     */ import java.util.Map;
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
/*     */ public class PlayerTextureBuilderGL
/*     */ {
/*     */   private Pipeline targetPipeline;
/*     */   public Offscreen targetScreen;
/*     */   private Queue queue;
/*     */   private float scaleFactor;
/*  41 */   private static final Color clearWithTransparent = new Color(0.0F, 0.0F, 0.0F, 0.0F);
/*     */   
/*     */   private final ResourceUrl modelPath;
/*     */   
/*     */   private final String baseTextureName;
/*     */   private final String baseClothTextureName;
/*     */   private final String skinColourName;
/*     */   private final Map<String, PlayerArmorBuilderComponent> armorTexture;
/*     */   private final byte kingdomId;
/*  50 */   private String textureResolution = "1024";
/*     */ 
/*     */   
/*     */   private final boolean default256;
/*     */ 
/*     */   
/*     */   private final boolean compress;
/*     */ 
/*     */   
/*     */   private String key;
/*     */ 
/*     */   
/*     */   private Texture skin;
/*     */   
/*     */   private final Map<String, Texture> preparedTextures;
/*     */   
/*     */   private static ProgramBindings skinBindings;
/*     */   
/*  68 */   private static Program skinProgram = Program.load("program.skinColor"); static {
/*  69 */     if (skinProgram != null) {
/*     */       
/*  71 */       skinBindings = new ProgramBindings();
/*  72 */       skinBindings.bindUniformSampler(skinProgram.getUniformByName("tex1").getLocation(), 1);
/*     */     } 
/*     */   }
/*  75 */   private static Program maskProgram = Program.load("program.masked.nolight"); static {
/*  76 */     if (maskProgram != null) {
/*     */       
/*  78 */       maskBindings = new ProgramBindings();
/*  79 */       maskBindings.bindUniformFloat(maskProgram.getUniformByName("secondarycolor"), StateUniformManager.get().getSecondaryColor());
/*  80 */       maskBindings.bindUniformFloat(maskProgram.getUniformByName("materialcolor"), StateUniformManager.get().getMaterialColor());
/*  81 */       maskBindings.bindUniformSampler(maskProgram.getUniformByName("tex2").getLocation(), 2);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private static ProgramBindings maskBindings;
/*     */   
/*     */   public PlayerTextureBuilderGL(Map<String, Texture> preparedTextures, ResourceUrl modelPath, String baseTextureName, String baseClothTextureName, String skinColourName, Map<String, PlayerArmorBuilderComponent> armorTexture, byte kingdomId, boolean default256, boolean compress) {
/*  89 */     this.preparedTextures = preparedTextures;
/*     */     
/*  91 */     this.modelPath = modelPath;
/*  92 */     this.baseTextureName = baseTextureName;
/*  93 */     this.baseClothTextureName = baseClothTextureName;
/*  94 */     this.skinColourName = skinColourName;
/*  95 */     this.armorTexture = armorTexture;
/*  96 */     this.kingdomId = kingdomId;
/*  97 */     this.default256 = default256;
/*  98 */     this.compress = compress;
/*     */     
/* 100 */     creatKey();
/*     */     
/* 102 */     int texSize = Options.getTextureSize(Options.maxTextureSize);
/*     */     
/* 104 */     if (default256)
/*     */     {
/* 106 */       texSize = 256;
/*     */     }
/*     */     
/* 109 */     this.scaleFactor = texSize / 2048.0F;
/*     */     
/* 111 */     this.textureResolution = String.valueOf(texSize);
/*     */     
/* 113 */     this.targetScreen = new Offscreen();
/* 114 */     this.targetScreen.init(texSize, texSize, false, true, true, false, true);
/*     */     
/* 116 */     this.targetPipeline = new Pipeline((Target)this.targetScreen);
/* 117 */     this.targetPipeline.setViewport(0, 0, this.targetScreen.getWidth(), this.targetScreen.getHeight());
/*     */     
/* 119 */     this.queue = new Queue(64, false);
/*     */     
/* 121 */     Matrix ortho = new Matrix();
/* 122 */     ortho.orthoProjection(0.0F, texSize, texSize, 0.0F, -1.0F, 1.0F);
/* 123 */     this.queue.setProjectionMatrix(ortho);
/* 124 */     this.queue.setViewMatrix(null);
/* 125 */     this.targetPipeline.addQueue(0, this.queue);
/* 126 */     this.targetPipeline.clear(true, false, clearWithTransparent, 0.0F);
/*     */     
/* 128 */     generateTexture();
/*     */     
/* 130 */     this.targetPipeline.setTarget((Target)this.targetScreen);
/* 131 */     this.targetPipeline.flush();
/*     */ 
/*     */     
/* 134 */     this.queue = null;
/* 135 */     this.targetPipeline = null;
/*     */   }
/*     */ 
/*     */   
/*     */   private void generateTexture() {
/* 140 */     if (this.armorTexture == null) {
/*     */       return;
/*     */     }
/*     */ 
/*     */     
/* 145 */     String resultTextureName = getTextureNameWithResolution(this.baseTextureName);
/* 146 */     ResourceUrl url = this.modelPath.derive(resultTextureName);
/* 147 */     Texture base = this.preparedTextures.get(resultTextureName);
/*     */     
/* 149 */     resultTextureName = this.skinColourName;
/* 150 */     this.skin = this.preparedTextures.get(resultTextureName);
/*     */     
/* 152 */     drawImageToTexture("skin", base, null, null, null, null);
/*     */     
/* 154 */     resultTextureName = getTextureNameWithResolution(this.baseClothTextureName);
/* 155 */     url = this.modelPath.derive(resultTextureName);
/* 156 */     base = this.preparedTextures.get(resultTextureName);
/* 157 */     drawImageToTexture("base", base, null, null, null, null);
/*     */     
/* 159 */     for (Map.Entry<String, PlayerArmorBuilderComponent> it : this.armorTexture.entrySet()) {
/*     */       
/* 161 */       String texturePlace = it.getKey();
/* 162 */       PlayerArmorBuilderComponent component = it.getValue();
/*     */       
/* 164 */       if (component == null) {
/*     */         continue;
/*     */       }
/* 167 */       if (component.getTextureList() != null)
/*     */       {
/* 169 */         for (int i = 0; i < component.getTextureList().size(); i++) {
/*     */           
/* 171 */           String extraTextureName = component.getTextureList().get(i);
/* 172 */           String finalTextureName = getTextureNameWithResolution(extraTextureName);
/*     */           
/* 174 */           if (extraTextureName != null) {
/*     */ 
/*     */             
/*     */             try {
/*     */               
/* 179 */               url = this.modelPath.derive(finalTextureName);
/*     */             }
/* 181 */             catch (Exception e) {
/*     */               
/* 183 */               if (Options.USE_DEV_DEBUG)
/*     */               {
/* 185 */                 System.out.println("Could not load" + finalTextureName);
/*     */               }
/*     */             } 
/*     */             
/* 189 */             Texture compTexture = this.preparedTextures.get(finalTextureName);
/* 190 */             if (compTexture != null) {
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 195 */               Texture maskTexture = this.preparedTextures.get(finalTextureName.replace(this.textureResolution, "Masks"));
/*     */               
/* 197 */               drawImageToTexture(texturePlace, compTexture, maskTexture, (Color)component.getColorMap().get(extraTextureName), (Color)component.getSecondaryColorMap().get(extraTextureName), (Color)component.getMaterialMap().get(extraTextureName));
/*     */             } 
/*     */           } 
/*     */         }  } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private void drawImage(Texture texture, int x, int y, int width, int height, Texture maskTexture, Color color, Color secondaryColor, Color materialColor) {
/* 205 */     Primitive p = this.queue.reservePrimitive();
/* 206 */     p.copyStateFrom(RenderState.RENDERSTATE_DEFAULT);
/* 207 */     p.texture[0] = texture;
/* 208 */     if (!Options.useGLSL.disabled())
/* 209 */       p.texture[2] = maskTexture; 
/* 210 */     if (p.texture[2] != null) {
/*     */       
/* 212 */       p.program = maskProgram;
/* 213 */       p.bindings = maskBindings;
/*     */       
/* 215 */       p.materialColor = (materialColor != null) ? materialColor : Color.ONE;
/* 216 */       p.secondaryColor = (secondaryColor != null) ? secondaryColor : Color.ONE;
/*     */       
/* 218 */       p.setColor(color);
/*     */     } 
/* 220 */     p.vertex = Primitive.staticVertexSquare2D;
/* 221 */     p.type = Primitive.Type.TRIANGLESTRIP;
/* 222 */     p.num = 2;
/* 223 */     p.blendmode = Primitive.BlendMode.ALPHABLEND;
/* 224 */     p.twosided = true;
/* 225 */     Matrix matrix = new Matrix();
/* 226 */     matrix.fromTranslationAndNonUniformScale(x, y, 0.0F, width, height, 0.0F);
/* 227 */     this.queue.queue(p, matrix);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void drawImageSkin(Texture texture, int x, int y, int width, int height) {
/* 233 */     if (this.skin == null || skinProgram == null) {
/*     */       
/* 235 */       drawImage(texture, x, y, width, height, null, null, null, null);
/*     */       return;
/*     */     } 
/* 238 */     Primitive p = this.queue.reservePrimitive();
/* 239 */     p.copyStateFrom(RenderState.RENDERSTATE_DEFAULT);
/* 240 */     p.texture[0] = texture;
/* 241 */     p.texture[1] = this.skin;
/* 242 */     p.vertex = Primitive.staticVertexSquare2D;
/* 243 */     p.type = Primitive.Type.TRIANGLESTRIP;
/* 244 */     p.num = 2;
/* 245 */     p.blendmode = Primitive.BlendMode.OPAQUE;
/* 246 */     p.twosided = true;
/* 247 */     p.program = skinProgram;
/* 248 */     p.bindings = skinBindings;
/* 249 */     Matrix matrix = new Matrix();
/* 250 */     matrix.fromTranslationAndNonUniformScale(x, y, 0.0F, width, height, 0.0F);
/* 251 */     this.queue.queue(p, matrix);
/*     */   }
/*     */ 
/*     */   
/*     */   private void drawImageToTexture(String texturePlace, Texture textureToDraw, Texture maskTexture, Color color, Color secondaryColor, Color materialColor) {
/* 256 */     if (texturePlace == null || textureToDraw == null) {
/*     */       return;
/*     */     }
/*     */ 
/*     */     
/* 261 */     int textureWidht = textureToDraw.getWidth();
/* 262 */     int textureHeight = textureToDraw.getHeight();
/*     */     
/* 264 */     if (texturePlace.equals("skin")) {
/*     */       
/* 266 */       drawImageSkin(textureToDraw, 0, 0, textureWidht, textureHeight);
/*     */     }
/* 268 */     else if (texturePlace.equals("head")) {
/*     */       
/* 270 */       drawImage(textureToDraw, 0, (int)(1432.0F * this.scaleFactor), textureWidht, textureHeight, maskTexture, color, secondaryColor, materialColor);
/*     */     }
/* 272 */     else if (texturePlace.equals("legs")) {
/*     */       
/* 274 */       drawImage(textureToDraw, (int)(1100.0F * this.scaleFactor), (int)(906.0F * this.scaleFactor), textureWidht, textureHeight, maskTexture, color, secondaryColor, materialColor);
/*     */     }
/* 276 */     else if (texturePlace.equals("LLL")) {
/*     */       
/* 278 */       drawImage(textureToDraw, (int)(1564.0F * this.scaleFactor), (int)(1412.0F * this.scaleFactor), textureWidht, textureHeight, maskTexture, color, secondaryColor, materialColor);
/*     */     }
/* 280 */     else if (texturePlace.equals("LLR")) {
/*     */       
/* 282 */       drawImage(textureToDraw, (int)(1080.0F * this.scaleFactor), (int)(1412.0F * this.scaleFactor), textureWidht, textureHeight, maskTexture, color, secondaryColor, materialColor);
/*     */     }
/* 284 */     else if (texturePlace.equals("torso")) {
/*     */       
/* 286 */       drawImage(textureToDraw, 0, 0, textureWidht, textureHeight, maskTexture, color, secondaryColor, materialColor);
/*     */     }
/* 288 */     else if (texturePlace.equals("UAL")) {
/*     */       
/* 290 */       drawImage(textureToDraw, (int)(1574.0F * this.scaleFactor), 0, textureWidht, textureHeight, maskTexture, color, secondaryColor, materialColor);
/*     */     }
/* 292 */     else if (texturePlace.equals("UAR")) {
/*     */       
/* 294 */       drawImage(textureToDraw, (int)(1100.0F * this.scaleFactor), 0, textureWidht, textureHeight, maskTexture, color, secondaryColor, materialColor);
/*     */     }
/* 296 */     else if (texturePlace.equals("LAL")) {
/*     */       
/* 298 */       drawImage(textureToDraw, (int)(1574.0F * this.scaleFactor), (int)(378.0F * this.scaleFactor), textureWidht, textureHeight, maskTexture, color, secondaryColor, materialColor);
/*     */     }
/* 300 */     else if (texturePlace.equals("LAR")) {
/*     */       
/* 302 */       drawImage(textureToDraw, (int)(1100.0F * this.scaleFactor), (int)(378.0F * this.scaleFactor), textureWidht, textureHeight, maskTexture, color, secondaryColor, materialColor);
/*     */     }
/* 304 */     else if (texturePlace.equals("handL")) {
/*     */       
/* 306 */       drawImage(textureToDraw, (int)(350.0F * this.scaleFactor), (int)(1090.0F * this.scaleFactor), textureWidht, textureHeight, maskTexture, color, secondaryColor, materialColor);
/*     */     }
/* 308 */     else if (texturePlace.equals("handR")) {
/*     */       
/* 310 */       drawImage(textureToDraw, 0, (int)(1090.0F * this.scaleFactor), textureWidht, textureHeight, maskTexture, color, secondaryColor, materialColor);
/*     */     }
/* 312 */     else if (texturePlace.equals("footL")) {
/*     */       
/* 314 */       drawImage(textureToDraw, (int)(700.0F * this.scaleFactor), (int)(1278.0F * this.scaleFactor), textureWidht, textureHeight, maskTexture, color, secondaryColor, materialColor);
/*     */     }
/* 316 */     else if (texturePlace.equals("footR")) {
/*     */       
/* 318 */       drawImage(textureToDraw, (int)(700.0F * this.scaleFactor), (int)(1090.0F * this.scaleFactor), textureWidht, textureHeight, maskTexture, color, secondaryColor, materialColor);
/*     */     }
/* 320 */     else if (texturePlace.equals("tasset")) {
/*     */       
/* 322 */       drawImage(textureToDraw, 0, (int)(699.0F * this.scaleFactor), textureWidht, textureHeight, maskTexture, color, secondaryColor, materialColor);
/*     */     }
/* 324 */     else if (texturePlace.equals("cape")) {
/*     */       
/* 326 */       drawImage(textureToDraw, (int)(934.0F * this.scaleFactor), (int)(1466.0F * this.scaleFactor), textureWidht, textureHeight, maskTexture, color, secondaryColor, materialColor);
/*     */     }
/* 328 */     else if (texturePlace.equals("belt")) {
/*     */       
/* 330 */       drawImage(textureToDraw, (int)(1020.0F * this.scaleFactor), 0, textureWidht, textureHeight, maskTexture, color, secondaryColor, materialColor);
/*     */     }
/* 332 */     else if (texturePlace.equals("helmetNeck")) {
/*     */       
/* 334 */       drawImage(textureToDraw, 0, (int)(1432.0F * this.scaleFactor), textureWidht, textureHeight, maskTexture, color, secondaryColor, materialColor);
/*     */     }
/* 336 */     else if (texturePlace.equals("helmetTorso")) {
/*     */       
/* 338 */       drawImage(textureToDraw, 0, 0, textureWidht, textureHeight, maskTexture, color, secondaryColor, materialColor);
/*     */     }
/* 340 */     else if (texturePlace.equals("tabardTop")) {
/*     */       
/* 342 */       drawImage(textureToDraw, 0, 0, textureWidht, textureHeight, maskTexture, color, secondaryColor, materialColor);
/*     */     }
/* 344 */     else if (texturePlace.equals("tabardDown")) {
/*     */       
/* 346 */       drawImage(textureToDraw, (int)(670.0F * this.scaleFactor), (int)(1466.0F * this.scaleFactor), textureWidht, textureHeight, maskTexture, color, secondaryColor, materialColor);
/*     */     }
/* 348 */     else if (texturePlace.equals("base")) {
/*     */       
/* 350 */       drawImage(textureToDraw, 0, 0, textureWidht, textureHeight, maskTexture, color, secondaryColor, materialColor);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private static String getBirthKingdomName(byte kingdomId) {
/* 356 */     String baseTextureName = "Default";
/* 357 */     switch (kingdomId)
/*     */     
/*     */     { case 2:
/* 360 */         baseTextureName = "Default";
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
/* 376 */         return baseTextureName;case 1: baseTextureName = "Hots"; return baseTextureName;case 4: baseTextureName = "Jk"; return baseTextureName;case 8: baseTextureName = "Mr"; return baseTextureName; }  baseTextureName = "Default"; return baseTextureName;
/*     */   }
/*     */ 
/*     */   
/*     */   public Texture getTexture() {
/* 381 */     return this.targetScreen.getTexture();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void creatKey() {
/* 389 */     this.key = "base" + this.baseTextureName;
/* 390 */     this.key += "baseCloth" + this.baseClothTextureName;
/* 391 */     this.key += "skinColor" + this.skinColourName + getBirthKingdomName(this.kingdomId);
/*     */     
/* 393 */     if (this.default256)
/*     */     {
/* 395 */       this.key += "256";
/*     */     }
/*     */     
/* 398 */     for (Map.Entry<String, PlayerArmorBuilderComponent> it : this.armorTexture.entrySet()) {
/*     */       
/* 400 */       String texturePlace = it.getKey();
/* 401 */       PlayerArmorBuilderComponent component = it.getValue();
/*     */       
/* 403 */       if (component == null) {
/*     */         continue;
/*     */       }
/* 406 */       if (component.getTextureList() != null)
/*     */       {
/* 408 */         for (int i = 0; i < component.getTextureList().size(); i++)
/*     */         {
/* 410 */           this.key += texturePlace + (String)component.getTextureList().get(i);
/*     */         }
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public String getKey() {
/* 418 */     return this.key;
/*     */   }
/*     */ 
/*     */   
/*     */   private String getTextureNameWithResolution(String textureName) {
/* 423 */     String resultTextureName = "";
/*     */     
/* 425 */     if (textureName != null)
/*     */     {
/* 427 */       if (textureName.indexOf('/') != -1) {
/*     */         
/* 429 */         String beginning = textureName.substring(0, textureName.indexOf('/'));
/* 430 */         String ending = textureName.substring(textureName.indexOf('/'));
/* 431 */         resultTextureName = beginning + "/" + this.textureResolution + ending;
/*     */       }
/*     */       else {
/*     */         
/* 435 */         resultTextureName = textureName;
/*     */       } 
/*     */     }
/*     */     
/* 439 */     return resultTextureName;
/*     */   }
/*     */ 
/*     */   
/*     */   public void delete() {
/* 444 */     this.targetScreen.delete();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\resources\textures\PlayerTextureBuilderGL.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */