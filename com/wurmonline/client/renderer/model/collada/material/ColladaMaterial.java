/*     */ package com.wurmonline.client.renderer.model.collada.material;
/*     */ 
/*     */ import com.wurmonline.client.renderer.Color;
/*     */ import com.wurmonline.client.resources.ResourceUrl;
/*     */ import java.util.Map;
/*     */ import java.util.StringTokenizer;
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
/*     */ public final class ColladaMaterial
/*     */ {
/*     */   private String name;
/*     */   private String minFilter;
/*     */   private String magFilter;
/*     */   private String wrapS;
/*     */   private String wrapT;
/*     */   private Color ambient;
/*     */   private Color diffuse;
/*     */   private Color specular;
/*     */   private Color emissive;
/*     */   private String textureName;
/*     */   private float shininess;
/*     */   private boolean hasProperties;
/*     */   
/*     */   public ColladaMaterial() {
/*  34 */     this.hasProperties = false;
/*  35 */     this.shininess = 0.0F;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public ColladaMaterial(String name, String textureName, String minFilter, String magFilter, String wrapS, String wrapT, Color ambient, Color diffuse, Color specular, Color emissive, float shininess, boolean hasProperties) {
/*  41 */     this.name = name;
/*  42 */     this.textureName = textureName;
/*  43 */     this.minFilter = minFilter;
/*  44 */     this.magFilter = magFilter;
/*  45 */     this.wrapS = wrapS;
/*  46 */     this.wrapT = wrapT;
/*  47 */     this.hasProperties = hasProperties;
/*  48 */     this.ambient = ambient;
/*  49 */     this.diffuse = diffuse;
/*  50 */     this.specular = specular;
/*  51 */     this.emissive = emissive;
/*  52 */     this.shininess = shininess;
/*  53 */     this.hasProperties = hasProperties;
/*     */   }
/*     */ 
/*     */   
/*     */   public ColladaMaterial(ColladaMaterial orig) {
/*  58 */     this.name = orig.name;
/*  59 */     this.minFilter = orig.minFilter;
/*  60 */     this.magFilter = orig.magFilter;
/*  61 */     this.wrapS = orig.wrapS;
/*  62 */     this.wrapT = orig.wrapT;
/*  63 */     this.textureName = orig.textureName;
/*  64 */     this.shininess = orig.shininess;
/*  65 */     this.hasProperties = orig.hasProperties;
/*     */     
/*  67 */     if (orig.ambient != null)
/*     */     {
/*  69 */       this.ambient = new Color(orig.ambient);
/*     */     }
/*     */     
/*  72 */     if (orig.diffuse != null)
/*     */     {
/*  74 */       this.diffuse = new Color(orig.diffuse);
/*     */     }
/*     */     
/*  77 */     if (orig.specular != null)
/*     */     {
/*  79 */       this.specular = new Color(orig.specular);
/*     */     }
/*     */     
/*  82 */     if (orig.emissive != null)
/*     */     {
/*  84 */       this.emissive = new Color(orig.emissive);
/*     */     }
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
/*     */   public void processOverrides(ResourceUrl url) {
/*  97 */     Map<String, String> overrides = url.getOverrides();
/*  98 */     String matName = getName();
/*     */     
/* 100 */     for (Map.Entry<String, String> override : overrides.entrySet()) {
/*     */       
/* 102 */       String key = override.getKey();
/* 103 */       if (key.startsWith(matName + ".")) {
/*     */         
/* 105 */         String newVal = override.getValue();
/*     */         
/* 107 */         if (key.endsWith(".texture") && newVal.length() > 4) {
/*     */           
/* 109 */           setTextureName(newVal); continue;
/*     */         } 
/* 111 */         if (key.endsWith(".shininess")) {
/*     */           
/* 113 */           float newShininess = Float.parseFloat(newVal);
/* 114 */           if (newShininess >= 0.0F && newShininess <= 128.0F)
/* 115 */             setShininess(newShininess);  continue;
/*     */         } 
/* 117 */         if (key.endsWith(".ambient")) {
/*     */           
/* 119 */           Color color = parseColorOverride(newVal);
/* 120 */           setAmbient(color); continue;
/*     */         } 
/* 122 */         if (key.endsWith(".diffuse")) {
/*     */           
/* 124 */           Color color = parseColorOverride(newVal);
/* 125 */           setDiffuse(color); continue;
/*     */         } 
/* 127 */         if (key.endsWith(".specular")) {
/*     */           
/* 129 */           Color color = parseColorOverride(newVal);
/* 130 */           setSpecular(color); continue;
/*     */         } 
/* 132 */         if (key.endsWith(".emissive")) {
/*     */           
/* 134 */           Color color = parseColorOverride(newVal);
/* 135 */           setEmissive(color);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private Color parseColorOverride(String newVal) {
/* 143 */     Color color = new Color();
/* 144 */     StringTokenizer st = new StringTokenizer(newVal, ",");
/* 145 */     if (st.countTokens() == 4) {
/*     */       
/* 147 */       color.r = Float.parseFloat(st.nextToken());
/* 148 */       color.g = Float.parseFloat(st.nextToken());
/* 149 */       color.b = Float.parseFloat(st.nextToken());
/* 150 */       color.a = Float.parseFloat(st.nextToken());
/*     */     } 
/* 152 */     return color;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getMinFilter() {
/* 162 */     return this.minFilter;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setMinFilter(String aMinFilter) {
/* 173 */     this.minFilter = aMinFilter;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getMagFilter() {
/* 183 */     return this.magFilter;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setMagFilter(String aMagFilter) {
/* 194 */     this.magFilter = aMagFilter;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getWrapS() {
/* 204 */     return this.wrapS;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setWrapS(String aWrapS) {
/* 215 */     this.wrapS = aWrapS;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getWrapT() {
/* 225 */     return this.wrapT;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setWrapT(String aWrapT) {
/* 236 */     this.wrapT = aWrapT;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Color getAmbient() {
/* 246 */     return this.ambient;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setAmbient(Color aAmbient) {
/* 257 */     this.ambient = aAmbient;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Color getDiffuse() {
/* 267 */     return this.diffuse;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setDiffuse(Color aDiffuse) {
/* 278 */     this.diffuse = aDiffuse;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Color getSpecular() {
/* 288 */     return this.specular;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setSpecular(Color aSpecular) {
/* 299 */     this.specular = aSpecular;
/*     */ 
/*     */     
/* 302 */     if (aSpecular.r > 0.0F || aSpecular.g > 0.0F || aSpecular.b > 0.0F) {
/* 303 */       this.hasProperties = true;
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Color getEmissive() {
/* 313 */     return this.emissive;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setEmissive(Color aEmissive) {
/* 324 */     this.emissive = aEmissive;
/*     */ 
/*     */     
/* 327 */     if (aEmissive.r > 0.0F || aEmissive.g > 0.0F || aEmissive.b > 0.0F) {
/* 328 */       this.hasProperties = true;
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getTextureName() {
/* 338 */     return this.textureName;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setTextureName(String aTextureName) {
/* 349 */     this.textureName = aTextureName;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getName() {
/* 359 */     return this.name;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setName(String aName) {
/* 370 */     this.name = aName;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float getShininess() {
/* 380 */     return this.shininess;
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
/*     */   public void setShininess(float aShininess) {
/* 392 */     if (aShininess > 1.0F) {
/* 393 */       this.shininess = aShininess / 128.0F;
/*     */     } else {
/* 395 */       this.shininess = aShininess;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean hasProperties() {
/* 406 */     return this.hasProperties;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\model\collada\material\ColladaMaterial.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */