/*     */ package com.wurmonline.client.renderer.model.collada;
/*     */ 
/*     */ import com.wurmonline.client.renderer.Color;
/*     */ import com.wurmonline.client.renderer.Matrix;
/*     */ import com.wurmonline.client.renderer.ModelRenderMode;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.backend.RenderState;
/*     */ import com.wurmonline.client.renderer.model.AbstractModelData;
/*     */ import com.wurmonline.client.renderer.model.ModelDataBounds;
/*     */ import com.wurmonline.client.renderer.model.collada.importer.ColladaGeometry;
/*     */ import com.wurmonline.client.renderer.model.collada.importer.ColladaModel;
/*     */ import com.wurmonline.client.renderer.model.collada.importer.TriangleMesh;
/*     */ import com.wurmonline.client.renderer.model.collada.material.ColladaMaterial;
/*     */ import com.wurmonline.client.resources.ResourceUrl;
/*     */ import com.wurmonline.client.resources.textures.ResourceTexture;
/*     */ import com.wurmonline.client.resources.textures.ResourceTextureLoader;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ import com.wurmonline.client.util.GLHelper;
/*     */ import com.wurmonline.math.Vector;
/*     */ import java.util.HashMap;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public abstract class AbstractColladaModelData
/*     */   extends AbstractModelData
/*     */ {
/*     */   protected ColladaModel model;
/*     */   protected ModelDataBounds bounds;
/*     */   protected ModelDataBounds pickingBound;
/*     */   protected boolean canRenderSubMeshes = false;
/*  54 */   protected final Map<ColladaMaterial, ResourceTexture> loadedTextures = new HashMap<>(4);
/*     */   
/*  56 */   protected static final ColladaModelRender COLLADA_MODEL_RENDER = new ColladaModelRender();
/*     */   
/*     */   protected Map<String, Object> maskKeys;
/*     */   
/*     */   protected Map<Object, ResourceUrl> maskUrls;
/*     */   protected Map<String, Object> normalmapKeys;
/*     */   protected Map<Object, ResourceUrl> normalmapUrls;
/*     */   
/*     */   public AbstractColladaModelData(ResourceUrl url, ColladaModel model) {
/*  65 */     super(url);
/*  66 */     this.model = model;
/*     */   }
/*     */ 
/*     */   
/*     */   public void preload() {
/*  71 */     preloadTextures(false);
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
/*     */   protected void preloadTextures(boolean changingTextures) {
/*  83 */     if (this.model.mask != null || this.model.meshMasks != null) {
/*     */       
/*  85 */       this.maskKeys = new HashMap<>();
/*  86 */       this.maskUrls = new HashMap<>();
/*  87 */       this.normalmapKeys = new HashMap<>();
/*  88 */       this.normalmapUrls = new HashMap<>();
/*  89 */       if (this.model.mask != null) {
/*     */         
/*  91 */         ResourceUrl url = null;
/*     */         
/*     */         try {
/*  94 */           url = getUrl().derive(this.model.mask);
/*     */         }
/*  96 */         catch (Exception e) {
/*     */ 
/*     */           
/*     */           try {
/*     */             
/* 101 */             url = getUrl().changeFilePath(this.model.mask);
/*     */           }
/* 103 */           catch (Exception ee) {
/*     */             
/* 105 */             ee.printStackTrace();
/*     */           } 
/*     */         } 
/*     */         
/* 109 */         if (url != null) {
/*     */           
/* 111 */           Object key = new Object();
/* 112 */           this.maskKeys.put("defaultMask", key);
/* 113 */           this.maskUrls.put(key, url);
/* 114 */           ResourceTextureLoader.prepareTexture(url, key, true);
/*     */         } 
/*     */       } 
/* 117 */       for (Map.Entry<String, String> entry : (Iterable<Map.Entry<String, String>>)this.model.meshMasks.entrySet()) {
/*     */         
/* 119 */         String mesh = entry.getKey();
/* 120 */         String mask = entry.getValue();
/* 121 */         ResourceUrl url = null;
/*     */         
/*     */         try {
/* 124 */           url = getUrl().derive(mask);
/*     */         }
/* 126 */         catch (Exception e) {
/*     */ 
/*     */           
/*     */           try {
/*     */             
/* 131 */             url = getUrl().changeFilePath(mask);
/*     */           }
/* 133 */           catch (Exception ee) {
/*     */             
/* 135 */             ee.printStackTrace();
/*     */           } 
/*     */         } 
/*     */         
/* 139 */         if (url != null) {
/*     */           
/* 141 */           Object key = new Object();
/* 142 */           this.maskKeys.put(mesh, key);
/* 143 */           this.maskUrls.put(key, url);
/* 144 */           ResourceTextureLoader.prepareTexture(url, key, true);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 149 */     for (ColladaGeometry geometry : this.model.getGeometryArray()) {
/*     */       
/* 151 */       for (TriangleMesh mesh : geometry.getTriangleMeshArray()) {
/*     */         
/* 153 */         if (mesh.hasMaterial()) {
/*     */           
/* 155 */           ColladaMaterial material = mesh.getColladaMaterial();
/*     */           
/* 157 */           if (!this.loadedTextures.containsKey(material) || changingTextures) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 163 */             if (material.getName().length() > 0)
/*     */             {
/* 165 */               material.processOverrides(getUrl());
/*     */             }
/*     */             
/* 168 */             String textureName = material.getTextureName();
/*     */             
/* 170 */             if (textureName != null)
/*     */             {
/*     */ 
/*     */ 
/*     */               
/* 175 */               if (!textureName.isEmpty()) {
/*     */ 
/*     */                 
/*     */                 try {
/*     */ 
/*     */ 
/*     */                   
/* 182 */                   ResourceUrl url = getUrl().derive(textureName);
/* 183 */                   ResourceTextureLoader.prepareTexture(url, material, true);
/*     */                 }
/* 185 */                 catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */ 
/*     */                 
/* 190 */                 if (GLHelper.useNormalMaps()) {
/*     */                   
/* 192 */                   boolean searchRoot = false;
/* 193 */                   String normalmapTexture = (String)this.model.normalmaps.get(textureName);
/* 194 */                   if (normalmapTexture == null) {
/* 195 */                     normalmapTexture = textureName.replace(".dds", "_n.dds").replace(".png", "_n.png").replace(".jpg", "_n.jpg");
/*     */                   } else {
/* 197 */                     searchRoot = true;
/*     */                   } 
/*     */                   
/*     */                   try {
/* 201 */                     ResourceUrl url = getUrl().derive(normalmapTexture);
/* 202 */                     Object key = new Object();
/* 203 */                     this.normalmapKeys.put(mesh.getName(), key);
/* 204 */                     this.normalmapUrls.put(key, url);
/* 205 */                     ResourceTextureLoader.prepareTexture(url, key, true);
/*     */                   }
/* 207 */                   catch (Exception e) {
/*     */                     
/* 209 */                     if (searchRoot) {
/*     */                       
/*     */                       try {
/*     */                         
/* 213 */                         ResourceUrl url = getUrl().changeFilePath(normalmapTexture);
/*     */                         
/* 215 */                         Object key = new Object();
/* 216 */                         this.normalmapKeys.put(mesh.getName(), key);
/* 217 */                         this.normalmapUrls.put(key, url);
/* 218 */                         ResourceTextureLoader.prepareTexture(url, key, true);
/*     */                       }
/* 220 */                       catch (Exception ee) {
/*     */                         
/* 222 */                         ee.printStackTrace();
/*     */                       } 
/*     */                     }
/*     */                   } 
/*     */                 } 
/*     */                 
/* 228 */                 this.loadedTextures.put(material, null);
/*     */               }  } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public void init() {
/* 237 */     this.bounds = this.model.calculateBoundingBox();
/* 238 */     this.pickingBound = this.model.calculatePickingBox();
/* 239 */     if (this.pickingBound == null)
/*     */     {
/* 241 */       this.pickingBound = new ModelDataBounds(this.bounds);
/*     */     }
/*     */     
/* 244 */     loadTexture(false);
/*     */ 
/*     */     
/* 247 */     for (ColladaGeometry geometry : getModel().getGeometryArray()) {
/*     */       
/* 249 */       for (TriangleMesh mesh : geometry.getTriangleMeshArray()) {
/*     */         
/* 251 */         if (mesh.getMeshType() == TriangleMesh.MeshType.Collision) {
/*     */           
/* 253 */           createCollisionMesh(mesh);
/*     */           break;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void loadTexture(boolean changingTextures) {
/* 262 */     HashMap<String, ResourceTexture> maskTextures = new HashMap<>();
/* 263 */     for (Map.Entry<String, Object> entry : this.maskKeys.entrySet()) {
/*     */       
/* 265 */       String mesh = entry.getKey();
/* 266 */       Object key = entry.getValue();
/* 267 */       ResourceTexture tex = ResourceTextureLoader.getPreparedTexture(this.maskUrls.get(key), key);
/* 268 */       maskTextures.put(mesh, tex);
/*     */     } 
/* 270 */     for (ColladaGeometry geometry : this.model.getGeometryArray()) {
/*     */       
/* 272 */       for (TriangleMesh mesh : geometry.getTriangleMeshArray()) {
/*     */         
/* 274 */         if (mesh.hasMaterial()) {
/*     */           
/* 276 */           ColladaMaterial material = mesh.getColladaMaterial();
/*     */ 
/*     */           
/* 279 */           String textureName = material.getTextureName();
/* 280 */           if (textureName != null)
/*     */           {
/*     */ 
/*     */ 
/*     */             
/* 285 */             if (!textureName.isEmpty())
/*     */             {
/*     */ 
/*     */ 
/*     */               
/* 290 */               if (this.loadedTextures.get(material) == null || changingTextures) {
/*     */ 
/*     */ 
/*     */ 
/*     */                 
/* 295 */                 ResourceUrl url = null;
/* 296 */                 ResourceTexture texture = null;
/*     */ 
/*     */ 
/*     */ 
/*     */                 
/*     */                 try {
/* 302 */                   url = getUrl().derive(textureName);
/*     */                 }
/* 304 */                 catch (Exception e) {
/*     */ 
/*     */                   
/* 307 */                   texture = ResourceTextureLoader.getTexture("img");
/* 308 */                   this.loadedTextures.put(material, texture);
/*     */                   
/*     */                   return;
/*     */                 } 
/*     */                 
/*     */                 try {
/* 314 */                   texture = ResourceTextureLoader.getPreparedTexture(url, material);
/* 315 */                   if (texture == null)
/* 316 */                     texture = ResourceTextureLoader.getTexture("img"); 
/* 317 */                   this.loadedTextures.put(material, texture);
/*     */                 }
/* 319 */                 catch (Exception e) {
/*     */                   
/* 321 */                   System.out.println("Failed to load " + url);
/* 322 */                   e.printStackTrace();
/* 323 */                   material.setTextureName(null);
/* 324 */                   this.loadedTextures.remove(material);
/*     */                 } 
/*     */                 
/* 327 */                 ResourceTexture maskTexture = null;
/*     */                 
/* 329 */                 for (Map.Entry<String, ResourceTexture> entry : maskTextures.entrySet()) {
/*     */ 
/*     */                   
/* 332 */                   if (mesh.getName().toLowerCase().contains(((String)entry.getKey()).toLowerCase())) {
/* 333 */                     maskTexture = entry.getValue();
/*     */                   }
/*     */                 } 
/* 336 */                 Object normalKey = this.normalmapKeys.get(mesh.getName());
/* 337 */                 if (normalKey != null) {
/*     */                   
/* 339 */                   ResourceTexture normalTexture = ResourceTextureLoader.getPreparedTexture(this.normalmapUrls.get(normalKey), normalKey);
/* 340 */                   mesh.setNormalMap(normalTexture);
/*     */                 } 
/*     */ 
/*     */                 
/* 344 */                 if (maskTexture == null)
/* 345 */                   maskTexture = maskTextures.get("defaultMask"); 
/* 346 */                 mesh.setMaskTexture((Texture)maskTexture);
/*     */               }  }  } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public ColladaModel getModel() {
/* 354 */     return this.model;
/*     */   }
/*     */ 
/*     */   
/*     */   public Map<ColladaMaterial, ResourceTexture> getLoadedTextures() {
/* 359 */     return this.loadedTextures;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean hasNull(String nullName) {
/* 365 */     return this.model.hasNull(nullName);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Vector getNullOffset(String nullName, Vector result) {
/* 371 */     return this.model.getNullAttachmentOffset(nullName, result);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Vector getOriginalNullOffset(String nullName, Vector result) {
/* 377 */     return this.model.getOriginalNullAttachmentOffset(nullName, result);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Vector getNullScale(String nullName) {
/* 383 */     return this.model.getNullScale(nullName);
/*     */   }
/*     */ 
/*     */   
/*     */   public Vector getNullRotation(String nullName) {
/* 388 */     return this.model.getNullRotation(nullName);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public ModelDataBounds getBounds() {
/* 394 */     return this.bounds;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public ModelDataBounds getPickingBounds() {
/* 400 */     return this.pickingBound;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isCollada() {
/* 406 */     return true;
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
/*     */   public void renderSubMesh(Queue queue, Matrix modelMatrix, Color color, Color emissive, Color secondaryColor, Color materialColor, RenderState state, ModelRenderMode mode, int rarity, String meshName) {
/* 418 */     if (canRenderSubMesh())
/*     */     {
/* 420 */       COLLADA_MODEL_RENDER.renderSpecificMesh(queue, modelMatrix, color, emissive, secondaryColor, materialColor, state, this, mode, rarity, meshName);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canRenderSubMesh() {
/* 426 */     return this.canRenderSubMeshes;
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
/*     */   private void createCollisionMesh(TriangleMesh collisionMesh) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean useWindAsRotation() {
/* 449 */     return this.model.getUseWindAsRotation();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\model\collada\AbstractColladaModelData.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */