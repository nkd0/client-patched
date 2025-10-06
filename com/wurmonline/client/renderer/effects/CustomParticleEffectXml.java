/*     */ package com.wurmonline.client.renderer.effects;
/*     */ 
/*     */ import com.wurmonline.client.WurmClientBase;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.model.collada.ColladaPropertiesXml;
/*     */ import com.wurmonline.shared.xml.XmlNode;
/*     */ import com.wurmonline.shared.xml.XmlParser;
/*     */ import java.io.InputStream;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.logging.Level;
/*     */ import java.util.logging.Logger;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class CustomParticleEffectXml
/*     */ {
/*  21 */   private static final Logger logger = Logger.getLogger(ColladaPropertiesXml.class.getName());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static Map<String, CustomParticleEffectInfo> customParticleEffecList;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Map<String, CustomParticleEffectInfo> getCustomParticleList() {
/*  35 */     if (customParticleEffecList == null)
/*     */     {
/*  37 */       loadParticleEffects();
/*     */     }
/*  39 */     return customParticleEffecList;
/*     */   }
/*     */ 
/*     */   
/*     */   public static void reloadParticlesFile() {
/*  44 */     loadParticleEffects();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static void loadParticleEffects() {
/*  55 */     customParticleEffecList = new HashMap<>();
/*  56 */     XmlNode rootNode = null;
/*     */     
/*     */     try {
/*  59 */       InputStream xmlStream = WurmClientBase.getResourceManager().getResourceAsStream("particle.xml");
/*  60 */       rootNode = XmlParser.parse(xmlStream);
/*     */     }
/*  62 */     catch (Exception e) {
/*     */       
/*  64 */       if (Options.USE_DEV_DEBUG)
/*     */       {
/*  66 */         logger.log(Level.WARNING, "Could not load particleEffects xml due to " + e);
/*     */       }
/*     */     } 
/*     */     
/*  70 */     if (rootNode != null) {
/*     */       
/*  72 */       List<XmlNode> particleEffects = rootNode.getChildren();
/*     */       
/*  74 */       for (XmlNode particleEffect : particleEffects) {
/*     */         
/*  76 */         String name = particleEffect.getName();
/*  77 */         CustomParticleEffectInfo customParticleEffect = loadEffectProperties(particleEffect);
/*     */         
/*  79 */         customParticleEffecList.put(name, customParticleEffect);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private static CustomParticleEffectInfo loadEffectProperties(XmlNode effectPropertiestRootNode) {
/*  86 */     boolean isLocal = false;
/*  87 */     String textureName = "";
/*  88 */     boolean animateTexture = false;
/*  89 */     int totalParticles = 1;
/*  90 */     float timeToAddparticles = 1.0F;
/*  91 */     float endTime = -1.0F;
/*  92 */     int minNumberOfParticles = 1;
/*  93 */     int maxNumberOfParticles = 1;
/*  94 */     float xPosition = 0.0F;
/*  95 */     float yPosition = 0.0F;
/*  96 */     float zPosition = 0.0F;
/*  97 */     float startRotation = 0.0F;
/*  98 */     float minStartSize = 0.0F;
/*  99 */     float maxStartSize = 0.0F;
/* 100 */     float minEndSize = 1.0F;
/* 101 */     float maxEndSize = 1.0F;
/* 102 */     float minLife = 1.0F;
/* 103 */     float maxLife = 1.0F;
/* 104 */     float minForceX = 0.0F;
/* 105 */     float maxForceX = 0.0F;
/* 106 */     float minForceY = 0.0F;
/* 107 */     float maxForceY = 0.0F;
/* 108 */     float minForceZ = 0.0F;
/* 109 */     float maxForceZ = 0.0F;
/* 110 */     float minForceRotation = 0.0F;
/* 111 */     float maxForceRotation = 0.0F;
/* 112 */     float minGravityX = 0.0F;
/* 113 */     float maxGravityX = 0.0F;
/* 114 */     float minGravityY = 0.0F;
/* 115 */     float maxGravityY = 0.0F;
/* 116 */     float minGravityZ = 0.0F;
/* 117 */     float maxGravityZ = 0.0F;
/* 118 */     float startR = 1.0F;
/* 119 */     float startG = 1.0F;
/* 120 */     float startB = 1.0F;
/* 121 */     float startA = 1.0F;
/* 122 */     float endR = 1.0F;
/* 123 */     float endG = 1.0F;
/* 124 */     float endB = 1.0F;
/* 125 */     float endA = 1.0F;
/* 126 */     int blendMode = 1;
/* 127 */     boolean sunLight = false;
/* 128 */     boolean scaleParticleAfterRenderable = false;
/* 129 */     boolean fullTexture = false;
/* 130 */     ArrayList<CustomParticleEffectInfo.TimedColorChange> colorChanges = null;
/* 131 */     ArrayList<CustomParticleEffectInfo.TimedSizeChange> sizeChanges = null;
/* 132 */     boolean hasColor0 = false;
/* 133 */     boolean hasSize0 = false;
/*     */     
/* 135 */     List<XmlNode> effectProperties = effectPropertiestRootNode.getChildren();
/* 136 */     for (int i = 0; i < effectProperties.size(); i++) {
/*     */       
/* 138 */       XmlNode effectProperty = effectProperties.get(i);
/* 139 */       String effectPropertyName = effectProperty.getName();
/*     */       
/* 141 */       if (effectPropertyName.equalsIgnoreCase("isLocal")) {
/*     */         
/* 143 */         isLocal = Boolean.parseBoolean(effectProperty.getText());
/*     */       }
/* 145 */       else if (effectPropertyName.equalsIgnoreCase("textureName")) {
/*     */         
/* 147 */         textureName = effectProperty.getText();
/*     */       }
/* 149 */       else if (effectPropertyName.equalsIgnoreCase("animateTexture")) {
/*     */         
/* 151 */         animateTexture = Boolean.parseBoolean(effectProperty.getText());
/*     */       }
/* 153 */       else if (effectPropertyName.equalsIgnoreCase("totalParticles")) {
/*     */         
/* 155 */         totalParticles = Integer.parseInt(effectProperty.getText());
/*     */       }
/* 157 */       else if (effectPropertyName.equalsIgnoreCase("timeToAddparticles")) {
/*     */         
/* 159 */         timeToAddparticles = Float.parseFloat(effectProperty.getText());
/*     */       }
/* 161 */       else if (effectPropertyName.equalsIgnoreCase("endTime")) {
/*     */         
/* 163 */         endTime = Float.parseFloat(effectProperty.getText());
/*     */       }
/* 165 */       else if (effectPropertyName.equalsIgnoreCase("minNumberOfParticles")) {
/*     */         
/* 167 */         minNumberOfParticles = Integer.parseInt(effectProperty.getText());
/*     */       }
/* 169 */       else if (effectPropertyName.equalsIgnoreCase("maxNumberOfParticles")) {
/*     */         
/* 171 */         maxNumberOfParticles = Integer.parseInt(effectProperty.getText());
/*     */       }
/* 173 */       else if (effectPropertyName.equalsIgnoreCase("xPosition")) {
/*     */         
/* 175 */         xPosition = Float.parseFloat(effectProperty.getText());
/*     */       }
/* 177 */       else if (effectPropertyName.equalsIgnoreCase("yPosition")) {
/*     */         
/* 179 */         yPosition = Float.parseFloat(effectProperty.getText());
/*     */       }
/* 181 */       else if (effectPropertyName.equalsIgnoreCase("zPosition")) {
/*     */         
/* 183 */         zPosition = Float.parseFloat(effectProperty.getText());
/*     */       }
/* 185 */       else if (effectPropertyName.equalsIgnoreCase("startRotation")) {
/*     */         
/* 187 */         startRotation = Float.parseFloat(effectProperty.getText());
/*     */       }
/* 189 */       else if (effectPropertyName.equalsIgnoreCase("minStartSize")) {
/*     */         
/* 191 */         minStartSize = Float.parseFloat(effectProperty.getText());
/*     */       }
/* 193 */       else if (effectPropertyName.equalsIgnoreCase("maxStartSize")) {
/*     */         
/* 195 */         maxStartSize = Float.parseFloat(effectProperty.getText());
/*     */       }
/* 197 */       else if (effectPropertyName.equalsIgnoreCase("minEndSize")) {
/*     */         
/* 199 */         minEndSize = Float.parseFloat(effectProperty.getText());
/*     */       }
/* 201 */       else if (effectPropertyName.equalsIgnoreCase("maxEndSize")) {
/*     */         
/* 203 */         maxEndSize = Float.parseFloat(effectProperty.getText());
/*     */       }
/* 205 */       else if (effectPropertyName.equalsIgnoreCase("minLife")) {
/*     */         
/* 207 */         minLife = Float.parseFloat(effectProperty.getText());
/*     */       }
/* 209 */       else if (effectPropertyName.equalsIgnoreCase("maxLife")) {
/*     */         
/* 211 */         maxLife = Float.parseFloat(effectProperty.getText());
/*     */       }
/* 213 */       else if (effectPropertyName.equalsIgnoreCase("minForceX")) {
/*     */         
/* 215 */         minForceX = Float.parseFloat(effectProperty.getText());
/*     */       }
/* 217 */       else if (effectPropertyName.equalsIgnoreCase("maxForceX")) {
/*     */         
/* 219 */         maxForceX = Float.parseFloat(effectProperty.getText());
/*     */       }
/* 221 */       else if (effectPropertyName.equalsIgnoreCase("minForceY")) {
/*     */         
/* 223 */         minForceY = Float.parseFloat(effectProperty.getText());
/*     */       }
/* 225 */       else if (effectPropertyName.equalsIgnoreCase("maxForceY")) {
/*     */         
/* 227 */         maxForceY = Float.parseFloat(effectProperty.getText());
/*     */       }
/* 229 */       else if (effectPropertyName.equalsIgnoreCase("minForceZ")) {
/*     */         
/* 231 */         minForceZ = Float.parseFloat(effectProperty.getText());
/*     */       }
/* 233 */       else if (effectPropertyName.equalsIgnoreCase("maxForceZ")) {
/*     */         
/* 235 */         maxForceZ = Float.parseFloat(effectProperty.getText());
/*     */       }
/* 237 */       else if (effectPropertyName.equalsIgnoreCase("minForceRotation")) {
/*     */         
/* 239 */         minForceRotation = Float.parseFloat(effectProperty.getText());
/*     */       }
/* 241 */       else if (effectPropertyName.equalsIgnoreCase("maxForceRotation")) {
/*     */         
/* 243 */         maxForceRotation = Float.parseFloat(effectProperty.getText());
/*     */       }
/* 245 */       else if (effectPropertyName.equalsIgnoreCase("minGravityX")) {
/*     */         
/* 247 */         minGravityX = Float.parseFloat(effectProperty.getText());
/*     */       }
/* 249 */       else if (effectPropertyName.equalsIgnoreCase("maxGravityX")) {
/*     */         
/* 251 */         maxGravityX = Float.parseFloat(effectProperty.getText());
/*     */       }
/* 253 */       else if (effectPropertyName.equalsIgnoreCase("minGravityY")) {
/*     */         
/* 255 */         minGravityY = Float.parseFloat(effectProperty.getText());
/*     */       }
/* 257 */       else if (effectPropertyName.equalsIgnoreCase("maxGravityY")) {
/*     */         
/* 259 */         maxGravityY = Float.parseFloat(effectProperty.getText());
/*     */       }
/* 261 */       else if (effectPropertyName.equalsIgnoreCase("minGravityZ")) {
/*     */         
/* 263 */         minGravityZ = Float.parseFloat(effectProperty.getText());
/*     */       }
/* 265 */       else if (effectPropertyName.equalsIgnoreCase("maxGravityZ")) {
/*     */         
/* 267 */         maxGravityZ = Float.parseFloat(effectProperty.getText());
/*     */       }
/* 269 */       else if (effectPropertyName.equalsIgnoreCase("startR")) {
/*     */         
/* 271 */         startR = Float.parseFloat(effectProperty.getText());
/*     */       }
/* 273 */       else if (effectPropertyName.equalsIgnoreCase("startG")) {
/*     */         
/* 275 */         startG = Float.parseFloat(effectProperty.getText());
/*     */       }
/* 277 */       else if (effectPropertyName.equalsIgnoreCase("startB")) {
/*     */         
/* 279 */         startB = Float.parseFloat(effectProperty.getText());
/*     */       }
/* 281 */       else if (effectPropertyName.equalsIgnoreCase("startA")) {
/*     */         
/* 283 */         startA = Float.parseFloat(effectProperty.getText());
/*     */       }
/* 285 */       else if (effectPropertyName.equalsIgnoreCase("endR")) {
/*     */         
/* 287 */         endR = Float.parseFloat(effectProperty.getText());
/*     */       }
/* 289 */       else if (effectPropertyName.equalsIgnoreCase("endG")) {
/*     */         
/* 291 */         endG = Float.parseFloat(effectProperty.getText());
/*     */       }
/* 293 */       else if (effectPropertyName.equalsIgnoreCase("endB")) {
/*     */         
/* 295 */         endB = Float.parseFloat(effectProperty.getText());
/*     */       }
/* 297 */       else if (effectPropertyName.equalsIgnoreCase("endA")) {
/*     */         
/* 299 */         endA = Float.parseFloat(effectProperty.getText());
/*     */       }
/* 301 */       else if (effectPropertyName.equalsIgnoreCase("blendMode")) {
/*     */         
/* 303 */         blendMode = Integer.parseInt(effectProperty.getText());
/*     */       }
/* 305 */       else if (effectPropertyName.equalsIgnoreCase("sunLight")) {
/*     */         
/* 307 */         sunLight = Boolean.parseBoolean(effectProperty.getText());
/*     */       }
/* 309 */       else if (effectPropertyName.equalsIgnoreCase("scaleParticleAfterRenderable")) {
/*     */         
/* 311 */         scaleParticleAfterRenderable = Boolean.parseBoolean(effectProperty.getText());
/*     */       }
/* 313 */       else if (effectPropertyName.equalsIgnoreCase("fullTexture")) {
/*     */         
/* 315 */         fullTexture = Boolean.parseBoolean(effectProperty.getText());
/*     */       }
/* 317 */       else if (effectPropertyName.equalsIgnoreCase("timedColor")) {
/*     */         
/* 319 */         if (colorChanges == null) {
/* 320 */           colorChanges = new ArrayList<>();
/*     */         }
/* 322 */         float time = -1.0F;
/* 323 */         float r = 0.0F;
/* 324 */         float g = 0.0F;
/* 325 */         float b = 0.0F;
/* 326 */         float a = 0.0F;
/*     */         
/* 328 */         for (XmlNode n : effectProperty.getChildren()) {
/*     */           
/* 330 */           String nodeName = n.getName();
/*     */           
/* 332 */           if (nodeName.equalsIgnoreCase("time")) {
/*     */             
/* 334 */             time = Float.parseFloat(n.getText()); continue;
/*     */           } 
/* 336 */           if (nodeName.equalsIgnoreCase("r")) {
/*     */             
/* 338 */             r = Float.parseFloat(n.getText()); continue;
/*     */           } 
/* 340 */           if (nodeName.equalsIgnoreCase("g")) {
/*     */             
/* 342 */             g = Float.parseFloat(n.getText()); continue;
/*     */           } 
/* 344 */           if (nodeName.equalsIgnoreCase("b")) {
/*     */             
/* 346 */             b = Float.parseFloat(n.getText()); continue;
/*     */           } 
/* 348 */           if (nodeName.equalsIgnoreCase("a"))
/*     */           {
/* 350 */             a = Float.parseFloat(n.getText());
/*     */           }
/*     */         } 
/*     */         
/* 354 */         if (time == 0.0F)
/* 355 */           hasColor0 = true; 
/* 356 */         colorChanges.add(new CustomParticleEffectInfo.TimedColorChange(time, r, g, b, a));
/*     */       }
/* 358 */       else if (effectPropertyName.equalsIgnoreCase("timedSize")) {
/*     */         
/* 360 */         if (sizeChanges == null) {
/* 361 */           sizeChanges = new ArrayList<>();
/*     */         }
/* 363 */         float minSize = 0.0F;
/* 364 */         float maxSize = 0.0F;
/* 365 */         float time = 0.0F;
/*     */         
/* 367 */         for (XmlNode n : effectProperty.getChildren()) {
/*     */           
/* 369 */           String nodeName = n.getName();
/*     */           
/* 371 */           if (nodeName.equalsIgnoreCase("time")) {
/*     */             
/* 373 */             time = Float.parseFloat(n.getText()); continue;
/*     */           } 
/* 375 */           if (nodeName.equalsIgnoreCase("minSize")) {
/*     */             
/* 377 */             minSize = Float.parseFloat(n.getText()); continue;
/*     */           } 
/* 379 */           if (nodeName.equalsIgnoreCase("maxSize"))
/*     */           {
/* 381 */             maxSize = Float.parseFloat(n.getText());
/*     */           }
/*     */         } 
/*     */         
/* 385 */         if (time == 0.0F)
/* 386 */           hasSize0 = true; 
/* 387 */         sizeChanges.add(new CustomParticleEffectInfo.TimedSizeChange(time, minSize, maxSize));
/*     */       } 
/*     */     } 
/*     */     
/* 391 */     if (!hasColor0) {
/*     */       
/* 393 */       if (colorChanges == null) {
/* 394 */         colorChanges = new ArrayList<>();
/*     */       }
/* 396 */       colorChanges.add(new CustomParticleEffectInfo.TimedColorChange(0.0F, startR, startG, startB, startA));
/* 397 */       colorChanges.add(new CustomParticleEffectInfo.TimedColorChange(maxLife, endR, endG, endB, endA));
/*     */     } 
/*     */     
/* 400 */     if (!hasSize0) {
/*     */       
/* 402 */       if (sizeChanges == null) {
/* 403 */         sizeChanges = new ArrayList<>();
/*     */       }
/* 405 */       sizeChanges.add(new CustomParticleEffectInfo.TimedSizeChange(0.0F, minStartSize, maxStartSize));
/* 406 */       sizeChanges.add(new CustomParticleEffectInfo.TimedSizeChange(maxLife, minEndSize, maxEndSize));
/*     */     } 
/*     */     
/* 409 */     CustomParticleEffectInfo result = new CustomParticleEffectInfo(isLocal, textureName, animateTexture, totalParticles, timeToAddparticles, endTime, minNumberOfParticles, maxNumberOfParticles, xPosition, yPosition, zPosition, startRotation, minStartSize, maxStartSize, minEndSize, maxEndSize, minLife, maxLife, minForceX, maxForceX, minForceY, maxForceY, minForceZ, maxForceZ, minForceRotation, maxForceRotation, minGravityX, maxGravityX, minGravityY, maxGravityY, minGravityZ, maxGravityZ, startR, startG, startB, startA, endR, endG, endB, endA, blendMode, sunLight, scaleParticleAfterRenderable, fullTexture, colorChanges, sizeChanges);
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
/* 457 */     return result;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\effects\CustomParticleEffectXml.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */