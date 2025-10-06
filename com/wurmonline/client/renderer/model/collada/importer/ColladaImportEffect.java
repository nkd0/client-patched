/*     */ package com.wurmonline.client.renderer.model.collada.importer;
/*     */ 
/*     */ import com.jmex.model.collada.schema.blinnType;
/*     */ import com.jmex.model.collada.schema.common_newparam_type;
/*     */ import com.jmex.model.collada.schema.effectType;
/*     */ import com.jmex.model.collada.schema.fx_sampler2D_common;
/*     */ import com.jmex.model.collada.schema.fx_surface_common;
/*     */ import com.jmex.model.collada.schema.lambertType;
/*     */ import com.jmex.model.collada.schema.library_effectsType;
/*     */ import com.jmex.model.collada.schema.phongType;
/*     */ import com.jmex.model.collada.schema.techniqueType2;
/*     */ import com.jmex.model.collada.schema.textureType;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.model.collada.material.ColladaMaterial;
/*     */ import com.wurmonline.client.renderer.model.collada.util.Util;
/*     */ import java.util.logging.Level;
/*     */ import java.util.logging.Logger;
/*     */ 
/*     */ 
/*     */ public final class ColladaImportEffect
/*     */ {
/*  22 */   private static final Logger logger = Logger.getLogger(ColladaImportEffect.class.getName());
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
/*     */   public static void processEffects(library_effectsType libraryEffects) throws Exception {
/*  44 */     if (libraryEffects.haseffect())
/*     */     {
/*  46 */       for (int i = 0; i < libraryEffects.geteffectCount(); i++) {
/*     */         
/*  48 */         String key = libraryEffects.geteffectAt(i).getid().toString();
/*  49 */         ColladaMaterial material = (ColladaMaterial)ColladaImporter.getResourceLibrary().get(key);
/*  50 */         if (material != null)
/*     */         {
/*  52 */           fillMaterial(libraryEffects.geteffectAt(i), material);
/*     */         }
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   private static void fillMaterial(effectType effect, ColladaMaterial material) throws Exception {
/*  60 */     if (effect.hasprofile_COMMON()) {
/*     */       int i;
/*  62 */       for (i = 0; i < effect.getprofile_COMMON().getnewparamCount(); i++)
/*     */       {
/*  64 */         processNewParam(effect.getprofile_COMMON().getnewparamAt(i), material);
/*     */       }
/*  66 */       for (i = 0; i < effect.getprofile_COMMON().gettechniqueCount(); i++)
/*     */       {
/*  68 */         processTechniqueCOMMON(effect.getprofile_COMMON().gettechniqueAt(i), material);
/*     */       }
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
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static void processTechniqueCOMMON(techniqueType2 technique, ColladaMaterial material) throws Exception {
/*  86 */     if (technique.haslambert())
/*     */     {
/*  88 */       processLambert(technique.getlambert(), material);
/*     */     }
/*  90 */     if (technique.hasphong())
/*     */     {
/*  92 */       processPhong(technique.getphong(), material);
/*     */     }
/*  94 */     if (technique.hasblinn())
/*     */     {
/*  96 */       processBlinn(technique.getblinn(), material);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   private static void processBlinn(blinnType blinn, ColladaMaterial material) throws Exception {
/* 102 */     if (blinn.hasambient())
/*     */     {
/* 104 */       material.setAmbient(Util.getColor(blinn.getambient().getcolor()));
/*     */     }
/*     */     
/* 107 */     if (blinn.hasdiffuse()) {
/*     */       
/* 109 */       if (blinn.getdiffuse().hascolor())
/*     */       {
/* 111 */         material.setDiffuse(Util.getColor(blinn.getdiffuse().getcolor()));
/*     */       }
/*     */       
/* 114 */       if (blinn.getdiffuse().hastexture())
/*     */       {
/* 116 */         for (int i = 0; i < blinn.getdiffuse().gettextureCount(); i++)
/*     */         {
/* 118 */           processTexture(blinn.getdiffuse().gettextureAt(i), material);
/*     */         }
/*     */       }
/*     */     } 
/*     */     
/* 123 */     if (blinn.hasemission())
/*     */     {
/* 125 */       material.setEmissive(Util.getColor(blinn.getemission().getcolor()));
/*     */     }
/*     */     
/* 128 */     if (blinn.hasspecular())
/*     */     {
/* 130 */       material.setSpecular(Util.getColor(blinn.getspecular().getcolor()));
/*     */     }
/*     */     
/* 133 */     if (blinn.hasshininess())
/*     */     {
/* 135 */       material.setShininess(blinn.getshininess().getfloat2().getValue().floatValue());
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   private static void processLambert(lambertType lambert, ColladaMaterial material) throws Exception {
/* 141 */     if (lambert.hasambient())
/*     */     {
/* 143 */       material.setAmbient(Util.getColor(lambert.getambient().getcolor()));
/*     */     }
/*     */     
/* 146 */     if (lambert.hasdiffuse()) {
/*     */       
/* 148 */       if (lambert.getdiffuse().hascolor())
/*     */       {
/* 150 */         material.setDiffuse(Util.getColor(lambert.getdiffuse().getcolor()));
/*     */       }
/*     */       
/* 153 */       if (lambert.getdiffuse().hastexture())
/*     */       {
/* 155 */         for (int i = 0; i < lambert.getdiffuse().gettextureCount(); i++)
/*     */         {
/* 157 */           processTexture(lambert.getdiffuse().gettextureAt(i), material);
/*     */         }
/*     */       }
/*     */     } 
/*     */     
/* 162 */     if (lambert.hasemission())
/*     */     {
/* 164 */       material.setEmissive(Util.getColor(lambert.getemission().getcolor()));
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   private static void processPhong(phongType phong, ColladaMaterial material) throws Exception {
/* 170 */     if (phong.hasambient())
/*     */     {
/* 172 */       if (phong.getambient().hascolor())
/*     */       {
/* 174 */         material.setAmbient(Util.getColor(phong.getambient().getcolor()));
/*     */       }
/*     */     }
/*     */     
/* 178 */     if (phong.hasdiffuse()) {
/*     */       
/* 180 */       if (phong.getdiffuse().hascolor())
/*     */       {
/* 182 */         material.setDiffuse(Util.getColor(phong.getdiffuse().getcolor()));
/*     */       }
/*     */       
/* 185 */       if (phong.getdiffuse().hastexture()) {
/*     */         
/* 187 */         int size = phong.getdiffuse().gettextureCount();
/* 188 */         for (int i = 0; i < size; i++)
/*     */         {
/* 190 */           processTexture(phong.getdiffuse().gettextureAt(i), material);
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 195 */     if (phong.hasemission())
/*     */     {
/* 197 */       material.setEmissive(Util.getColor(phong.getemission().getcolor()));
/*     */     }
/*     */     
/* 200 */     if (phong.hasspecular())
/*     */     {
/* 202 */       material.setSpecular(Util.getColor(phong.getspecular().getcolor()));
/*     */     }
/*     */     
/* 205 */     if (phong.hasshininess())
/*     */     {
/* 207 */       material.setShininess(phong.getshininess().getfloat2().getValue().floatValue());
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
/*     */ 
/*     */   
/*     */   public static void processTexture(textureType texture, ColladaMaterial material) throws Exception {
/* 222 */     String key = texture.gettexture().toString();
/* 223 */     String channel = texture.gettexcoord().toString();
/* 224 */     if (channel.contains("CHANNEL"))
/*     */     {
/* 226 */       channel = channel.substring(channel.indexOf("CHANNEL") + 7);
/*     */     }
/*     */     
/* 229 */     int index = 0;
/*     */     
/*     */     try {
/* 232 */       index = Integer.parseInt(channel) - 1;
/*     */     }
/* 234 */     catch (NumberFormatException numberFormatException) {}
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 239 */     processTexture(key, material, index);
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
/*     */   public static void processTexture(String key, ColladaMaterial material, int index) throws Exception {
/* 252 */     String surfaceName = (String)ColladaImporter.getResourceLibrary().get(key);
/* 253 */     if (surfaceName == null) {
/*     */       
/* 255 */       if (Options.USE_DEV_DEBUG && ColladaImporter.DEBUG_COLLADA)
/*     */       {
/* 257 */         logger.log(Level.WARNING, "Could not find " + key + " in the resorceLibrary");
/*     */       }
/*     */       
/*     */       return;
/*     */     } 
/*     */     
/* 263 */     String imageName = (String)ColladaImporter.getResourceLibrary().get(surfaceName.trim());
/* 264 */     if (imageName == null) {
/*     */       
/* 266 */       String str = Util.clip(surfaceName.trim() + '.', '/', '.');
/* 267 */       str = Util.clip(str + '.', '\\', '.');
/* 268 */       material.setTextureName(str);
/*     */       
/* 270 */       if (Options.USE_DEV_DEBUG && ColladaImporter.DEBUG_COLLADA)
/*     */       {
/* 272 */         logger.log(Level.WARNING, "Could not find " + surfaceName + " in the resorceLibrary, adding: " + str + " as the texture for the material, this may not be intended");
/*     */       }
/*     */ 
/*     */       
/*     */       return;
/*     */     } 
/*     */     
/* 279 */     String fileName = (String)ColladaImporter.getResourceLibrary().get(imageName.trim());
/* 280 */     if (fileName == null) {
/*     */       
/* 282 */       if (Options.USE_DEV_DEBUG && ColladaImporter.DEBUG_COLLADA)
/*     */       {
/* 284 */         logger.log(Level.WARNING, "Could not find " + imageName.trim() + " in the resorceLibrary");
/*     */       }
/*     */       
/*     */       return;
/*     */     } 
/*     */     
/* 290 */     String newTexture = Util.clip(fileName.trim() + '.', '/', '.');
/* 291 */     newTexture = Util.clip(newTexture + '.', '\\', '.');
/* 292 */     material.setTextureName(newTexture);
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
/*     */   private static void processNewParam(common_newparam_type param, ColladaMaterial material) throws Exception {
/* 307 */     if (param.hassampler2D())
/*     */     {
/* 309 */       processSampler2D(param.getsid().toString(), param.getsampler2D(), material);
/*     */     }
/* 311 */     if (param.hassurface())
/*     */     {
/* 313 */       processSurface(param.getsid().toString(), param.getsurface());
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static void processSampler2D(String id, fx_sampler2D_common sampler, ColladaMaterial material) throws Exception {
/* 331 */     if (sampler.hasmagfilter())
/*     */     {
/* 333 */       material.setMagFilter(sampler.getmagfilter().getValue());
/*     */     }
/* 335 */     if (sampler.hasminfilter())
/*     */     {
/* 337 */       material.setMinFilter(sampler.getminfilter().getValue());
/*     */     }
/* 339 */     material.setWrapS("WRAP");
/* 340 */     material.setWrapT("WRAP");
/*     */     
/* 342 */     ColladaImporter.put(id, sampler.getsource().getValue());
/*     */   }
/*     */ 
/*     */   
/*     */   private static void processSurface(String id, fx_surface_common surface) throws Exception {
/* 347 */     ColladaImporter.put(id, surface.getinit_from().getValue().toString());
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\model\collada\importer\ColladaImportEffect.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */