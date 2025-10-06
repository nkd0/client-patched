/*     */ package com.wurmonline.client.renderer.model.dotxsi;
/*     */ 
/*     */ import com.mojang.joxsi.Action;
/*     */ import com.mojang.joxsi.Material;
/*     */ import com.mojang.joxsi.Mesh;
/*     */ import com.mojang.joxsi.Model;
/*     */ import com.mojang.joxsi.Scene;
/*     */ import com.mojang.joxsi.TriangleList;
/*     */ import com.mojang.joxsi.loader.SI_Transform;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.Color;
/*     */ import com.wurmonline.client.renderer.Matrix;
/*     */ import com.wurmonline.client.renderer.ModelRenderMode;
/*     */ import com.wurmonline.client.renderer.backend.Primitive;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.backend.RenderState;
/*     */ import com.wurmonline.client.renderer.backend.VertexBuffer;
/*     */ import com.wurmonline.client.renderer.cell.Volume;
/*     */ import com.wurmonline.client.renderer.light.LightManager;
/*     */ import com.wurmonline.client.renderer.model.AbstractModelData;
/*     */ import com.wurmonline.client.renderer.model.AnimationData;
/*     */ import com.wurmonline.client.renderer.model.ModelDataBounds;
/*     */ import com.wurmonline.client.renderer.model.collada.importer.TriangleMesh;
/*     */ import com.wurmonline.client.resources.ResourceUrl;
/*     */ import com.wurmonline.client.resources.textures.ResourceTexture;
/*     */ import com.wurmonline.client.resources.textures.ResourceTextureLoader;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ import com.wurmonline.math.Vector;
/*     */ import java.nio.FloatBuffer;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ @Deprecated
/*     */ public final class DotXSIModelData
/*     */   extends AbstractModelData
/*     */ {
/*  46 */   final Map<Material, ResourceTexture> loadedTextures = new HashMap<>(4);
/*     */ 
/*     */   
/*  49 */   private final Map<String, AnimationData> animMap = new HashMap<>(4);
/*  50 */   private ModelDataBounds bounds = null;
/*     */ 
/*     */   
/*     */   private class CompiledPrimitive
/*     */   {
/*     */     public VertexBuffer vertex;
/*     */     
/*     */     public ResourceTexture texture;
/*     */   }
/*     */ 
/*     */   
/*     */   private class CompiledModel
/*     */   {
/*     */     public List<DotXSIModelData.CompiledPrimitive> primitives;
/*     */     public Matrix matrix;
/*     */     public Matrix animMatrix;
/*     */   }
/*  67 */   private final Map<Model, CompiledModel> modelMap = new HashMap<>(4);
/*     */ 
/*     */ 
/*     */   
/*  71 */   private static final DotXSIEnvelopeBuilder envelopeBuilder = new DotXSIEnvelopeBuilder();
/*     */   
/*     */   private final Scene scene;
/*     */   
/*     */   DotXSIModelData(ResourceUrl url, Scene scene) {
/*  76 */     super(url);
/*  77 */     this.scene = scene;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isXSI() {
/*  83 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void unload() {
/*  89 */     for (Model model : this.scene.models) {
/*     */       
/*  91 */       unloadTextures(model);
/*  92 */       unloadBuffers(model);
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
/*     */ 
/*     */   
/*     */   public void render(Queue queue, Matrix modelMatrix, Color color, Color emissive, Color secondaryColor, Color materialColor, RenderState state, ModelRenderMode mode, int rarity, float time, TriangleMesh.LODLevel currentLodLevel) {
/* 112 */     for (Model model : this.scene.models)
/*     */     {
/* 114 */       renderModel(model, queue, modelMatrix, color, emissive, state, mode, time);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   private void renderModel(Model model, Queue queue, Matrix modelMatrix, Color color, Color emissive, RenderState state, ModelRenderMode mode, float time) {
/* 120 */     if (mode == ModelRenderMode.RENDER_SHADOW) {
/*     */       return;
/*     */     }
/* 123 */     CompiledModel compiled = this.modelMap.get(model);
/* 124 */     if (compiled == null) {
/*     */       return;
/*     */     }
/* 127 */     Matrix localMatrix = modelMatrix;
/* 128 */     if (model.animated != null)
/*     */     {
/* 130 */       synchronized (compiled) {
/* 131 */         if (compiled.animMatrix == null)
/* 132 */           compiled.animMatrix = Matrix.createIdentity(); 
/* 133 */         compiled.animMatrix.fromTranslationRotationAndNonUniformScale(model.animated.transX, model.animated.transY, model.animated.transZ, 
/*     */             
/* 135 */             (float)Math.toRadians(model.animated.rotX), (float)Math.toRadians(model.animated.rotY), (float)Math.toRadians(model.animated.rotZ), model.animated.scalX, model.animated.scalY, model.animated.scalZ);
/*     */         
/* 137 */         if (modelMatrix == null) {
/* 138 */           compiled.matrix.set(compiled.animMatrix);
/*     */         } else {
/* 140 */           Matrix.mult(modelMatrix, compiled.animMatrix, compiled.matrix);
/* 141 */         }  localMatrix = new Matrix();
/* 142 */         localMatrix.set(compiled.matrix);
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/* 147 */     for (CompiledPrimitive compprim : compiled.primitives) {
/*     */       
/* 149 */       Primitive p = queue.reservePrimitive();
/* 150 */       p.copyStateFrom(state);
/* 151 */       p.vertex = compprim.vertex;
/* 152 */       p.index = null;
/* 153 */       p.type = Primitive.Type.TRIANGLES;
/* 154 */       p.num = compprim.vertex.getNumVertex() / 3;
/* 155 */       if (color != null) {
/*     */         
/* 157 */         p.r = color.r;
/* 158 */         p.g = color.g;
/* 159 */         p.b = color.b;
/* 160 */         p.a = color.a;
/*     */       } 
/* 162 */       if (mode == ModelRenderMode.RENDER_NORMAL) {
/*     */         
/* 164 */         p.emissive = emissive;
/* 165 */         p.texture[0] = (Texture)compprim.texture;
/* 166 */         p.lightManager = queue.getSecondaryLightManager();
/* 167 */         p.numSecondaryLights = LightManager.getMaxSecondaryLights(p.lightManager, 0, null);
/*     */       }
/*     */       else {
/*     */         
/* 171 */         p.texture[0] = null;
/* 172 */         p.lightManager = null;
/*     */       } 
/* 174 */       p.program = null;
/* 175 */       queue.queue(p, localMatrix);
/*     */     } 
/*     */ 
/*     */     
/* 179 */     for (Model subModel : model.models)
/*     */     {
/* 181 */       renderModel(subModel, queue, localMatrix, color, emissive, state, mode, time);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void init() {
/* 188 */     calcBounds();
/*     */     
/* 190 */     for (Model model : this.scene.models) {
/*     */ 
/*     */       
/* 193 */       cacheTextures(model);
/* 194 */       cacheBuffers(model);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void calcBounds() {
/* 200 */     this.bounds = new ModelDataBounds();
/*     */     
/* 202 */     for (Model model : this.scene.models)
/*     */     {
/* 204 */       addBoundsModel(model, Matrix.createIdentity());
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   private void addBoundsModel(Model model, Matrix matrix) {
/* 210 */     Matrix curmatrix = matrix;
/*     */     
/* 212 */     if (model.animated != null) {
/*     */       
/* 214 */       SI_Transform tform = model.animated;
/* 215 */       curmatrix = Matrix.createIdentity();
/* 216 */       curmatrix.fromTranslationRotationAndNonUniformScale(tform.transX, tform.transY, tform.transZ, tform.rotX, tform.rotY, tform.rotZ, tform.scalX, tform.scalY, tform.scalZ);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 222 */     float[] matrixArr = new float[16];
/* 223 */     curmatrix.get(matrixArr);
/*     */     int i;
/* 225 */     for (i = 0; i < model.meshes.length; i++) {
/*     */       
/* 227 */       for (int j = 0; j < (model.meshes[i]).triangleLists.length; j++) {
/*     */         
/* 229 */         if (((model.meshes[i]).triangleLists[j]).vertices > 0) {
/* 230 */           this.bounds.growToFit((Volume)calcBoundsTriangleList((model.meshes[i]).triangleLists[j]).rotate(matrixArr));
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 235 */     for (i = 0; i < model.models.length; i++)
/*     */     {
/* 237 */       addBoundsModel(model.models[i], curmatrix);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   private ModelDataBounds calcBoundsTriangleList(TriangleList triangleList) {
/* 243 */     ModelDataBounds localbounds = new ModelDataBounds();
/* 244 */     localbounds.growToFit((Volume)envelopeBuilder.calcBounds(triangleList));
/* 245 */     return localbounds;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private final void cacheTextures(Model model) {
/* 251 */     for (Mesh mesh : model.meshes) {
/*     */       
/* 253 */       for (TriangleList triangleList : mesh.triangleLists) {
/*     */         
/* 255 */         Material material = model.scene.getMaterial(triangleList.material);
/*     */ 
/*     */         
/* 258 */         if (material.imageName != null && this.loadedTextures.get(material) == null) {
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 263 */           ResourceUrl url = getUrl().derive(material.imageName);
/*     */ 
/*     */           
/*     */           try {
/* 267 */             ResourceTexture texture = ResourceTextureLoader.getPreparedTexture(url, material);
/* 268 */             this.loadedTextures.put(material, texture);
/*     */           }
/* 270 */           catch (Exception e) {
/*     */             
/* 272 */             System.out.println("Failed to load " + url);
/* 273 */             e.printStackTrace();
/* 274 */             material.imageName = null;
/* 275 */             this.loadedTextures.remove(material);
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/* 280 */     for (Model subModel : model.models)
/*     */     {
/* 282 */       cacheTextures(subModel);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   private final void cacheBuffers(Model model) {
/* 288 */     List<Material> processed = new ArrayList<>();
/* 289 */     Material currentMaterial = null;
/* 290 */     int numLists = 0;
/*     */ 
/*     */     
/*     */     do {
/* 294 */       envelopeBuilder.reset();
/* 295 */       numLists = 0;
/* 296 */       currentMaterial = null;
/*     */       
/* 298 */       for (int i = 0; i < model.meshes.length; i++) {
/*     */         
/* 300 */         for (int j = 0; j < (model.meshes[i]).triangleLists.length; j++) {
/*     */           
/* 302 */           TriangleList triangleList = (model.meshes[i]).triangleLists[j];
/* 303 */           Material material = triangleList.scene.getMaterial(triangleList.material);
/*     */           
/* 305 */           if (!processed.contains(material))
/*     */           {
/*     */             
/* 308 */             if (material == currentMaterial || currentMaterial == null) {
/*     */               
/* 310 */               currentMaterial = material;
/* 311 */               envelopeBuilder.buildBuffers(triangleList);
/* 312 */               numLists++;
/*     */             } 
/*     */           }
/*     */         } 
/*     */       } 
/* 317 */       if (numLists <= 0) {
/*     */         continue;
/*     */       }
/*     */       
/* 321 */       CompiledPrimitive prim = new CompiledPrimitive();
/* 322 */       prim.texture = this.loadedTextures.get(currentMaterial);
/* 323 */       prim.vertex = VertexBuffer.create(VertexBuffer.Usage.MODEL, envelopeBuilder.getNumVertex(), true, false, true, false, false, 2, 0, false, true);
/* 324 */       FloatBuffer vertex = prim.vertex.lock();
/* 325 */       vertex.put(envelopeBuilder.getVertexBuffer(), 0, envelopeBuilder.getNumVertex() * 8);
/* 326 */       prim.vertex.unlock();
/*     */       
/* 328 */       CompiledModel compiled = this.modelMap.get(model);
/* 329 */       if (compiled == null) {
/*     */         
/* 331 */         compiled = new CompiledModel();
/* 332 */         compiled.matrix = Matrix.createIdentity();
/* 333 */         compiled.primitives = new ArrayList<>();
/* 334 */         this.modelMap.put(model, compiled);
/*     */       } 
/* 336 */       compiled.primitives.add(prim);
/*     */       
/* 338 */       processed.add(currentMaterial);
/*     */     
/*     */     }
/* 341 */     while (numLists > 0);
/*     */     
/* 343 */     for (Model subModel : model.models)
/*     */     {
/* 345 */       cacheBuffers(subModel);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private final void unloadTextures(Model model) {
/* 352 */     for (Mesh mesh : model.meshes) {
/*     */       
/* 354 */       for (TriangleList triangleList : mesh.triangleLists) {
/*     */         
/* 356 */         Material material = model.scene.getMaterial(triangleList.material);
/* 357 */         this.loadedTextures.remove(material);
/*     */       } 
/*     */     } 
/*     */     
/* 361 */     for (Model subModel : model.models)
/*     */     {
/* 363 */       unloadTextures(subModel);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private final void unloadBuffers(Model model) {}
/*     */ 
/*     */ 
/*     */   
/*     */   public final void preload() {
/* 374 */     for (Model model : this.scene.models) {
/*     */       
/* 376 */       for (Action action : model.actions) {
/*     */         
/* 378 */         DotXSIDataAnimation loadAnim = new DotXSIDataAnimation(action);
/* 379 */         this.animMap.put(loadAnim.getName(), loadAnim);
/*     */       } 
/*     */     } 
/*     */     
/* 383 */     preloadTextures();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public ModelDataBounds getBounds() {
/* 389 */     return this.bounds;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ModelDataBounds getPickingBounds() {
/* 400 */     return this.bounds;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public AnimationData getAnimation(String name) {
/* 406 */     return this.animMap.get(name);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Scene getScene() {
/* 415 */     return this.scene;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 424 */     if (Options.USE_DEV_DEBUG)
/*     */     {
/* 426 */       return "DotXSIModelData [URL: " + getUrl() + ", #Animations: " + this.animMap.size() + ", Bounds: " + this.bounds + ", Scene: " + this.scene + ' ' + this.scene
/* 427 */         .hashCode() + ']';
/*     */     }
/* 429 */     return super.toString();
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
/*     */   public boolean hasNull(String nullName) {
/* 445 */     if (Options.attachEquipment.value())
/*     */     {
/*     */       
/* 448 */       for (Model model : this.scene.models) {
/*     */         
/* 450 */         if (model.getModel(nullName) != null)
/*     */         {
/* 452 */           return true;
/*     */         }
/*     */       } 
/*     */     }
/* 456 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Vector getNullOffset(String nullName, Vector result) {
/* 462 */     for (Model model : this.scene.models) {
/*     */       
/* 464 */       if (model.getModel(nullName) != null) {
/*     */         
/* 466 */         result.vector[0] = (model.getModel(nullName)).transform.transX;
/* 467 */         result.vector[1] = (model.getModel(nullName)).transform.transY;
/* 468 */         result.vector[2] = (model.getModel(nullName)).transform.transZ;
/* 469 */         return result;
/*     */       } 
/*     */     } 
/*     */     
/* 473 */     return result;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Vector getOriginalNullOffset(String nullName, Vector result) {
/* 479 */     for (Model model : this.scene.models) {
/*     */       
/* 481 */       if (model.getModel(nullName) != null) {
/*     */         
/* 483 */         result.vector[0] = (model.getModel(nullName)).transform.transX;
/* 484 */         result.vector[1] = (model.getModel(nullName)).transform.transY;
/* 485 */         result.vector[2] = (model.getModel(nullName)).transform.transZ;
/* 486 */         return result;
/*     */       } 
/*     */     } 
/*     */     
/* 490 */     return result;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Vector getNullScale(String nullName) {
/* 496 */     Vector nullScale = new Vector(1.0F, 1.0F, 1.0F);
/* 497 */     for (Model model : this.scene.models) {
/*     */       
/* 499 */       if (model.getModel(nullName) != null) {
/*     */         
/* 501 */         nullScale.vector[0] = (model.getModel(nullName)).transform.scalX;
/* 502 */         nullScale.vector[1] = (model.getModel(nullName)).transform.scalY;
/* 503 */         nullScale.vector[2] = (model.getModel(nullName)).transform.scalZ;
/* 504 */         return nullScale;
/*     */       } 
/*     */     } 
/*     */     
/* 508 */     return nullScale;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addNull(String nullName, AbstractModelData attachment) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void removeNull(String nullName) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void preloadTextures() {
/* 537 */     for (int i = 0; i < this.scene.models.length; i++)
/*     */     {
/* 539 */       preloadTextures(this.scene.models[i]);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   private void preloadTextures(Model model) {
/* 545 */     for (Mesh mesh : model.meshes) {
/*     */       
/* 547 */       for (TriangleList triangleList : mesh.triangleLists) {
/*     */         
/* 549 */         Material material = model.scene.getMaterial(triangleList.material);
/*     */ 
/*     */         
/* 552 */         if (!this.loadedTextures.containsKey(material)) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 558 */           String override = (String)getUrl().getOverrides().get(material.name);
/* 559 */           if (override != null)
/*     */           {
/* 561 */             material.imageName = override;
/*     */           }
/*     */ 
/*     */           
/* 565 */           if (material.imageName != null) {
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 570 */             ResourceUrl url = getUrl().derive(material.imageName);
/* 571 */             ResourceTextureLoader.prepareTexture(url, material, true);
/*     */ 
/*     */             
/* 574 */             this.loadedTextures.put(material, null);
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 583 */     for (Model subModel : model.models)
/*     */     {
/* 585 */       preloadTextures(subModel);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public DotXSIModelData getCopy() {
/* 592 */     return null;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\model\dotxsi\DotXSIModelData.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */