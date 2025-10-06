/*     */ package com.wurmonline.client.renderer.model.collada;
/*     */ 
/*     */ import com.wurmonline.client.GameCrashedException;
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.Color;
/*     */ import com.wurmonline.client.renderer.MaterialInstance;
/*     */ import com.wurmonline.client.renderer.Matrix;
/*     */ import com.wurmonline.client.renderer.ModelRenderMode;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.backend.RenderState;
/*     */ import com.wurmonline.client.renderer.cell.PlayerFace;
/*     */ import com.wurmonline.client.renderer.model.AbstractModelData;
/*     */ import com.wurmonline.client.renderer.model.AnimationData;
/*     */ import com.wurmonline.client.renderer.model.ModelDataBounds;
/*     */ import com.wurmonline.client.renderer.model.collada.animation.ColladaAnimation;
/*     */ import com.wurmonline.client.renderer.model.collada.animation.Joint;
/*     */ import com.wurmonline.client.renderer.model.collada.importer.ColladaGeometry;
/*     */ import com.wurmonline.client.renderer.model.collada.importer.ColladaModel;
/*     */ import com.wurmonline.client.renderer.model.collada.importer.TriangleMesh;
/*     */ import com.wurmonline.client.renderer.model.collada.material.ColladaMaterial;
/*     */ import com.wurmonline.client.renderer.model.collada.math.Matrix4f;
/*     */ import com.wurmonline.client.resources.ResourceUrl;
/*     */ import com.wurmonline.client.resources.textures.ResourceTexture;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ import com.wurmonline.client.util.BufferUtil;
/*     */ import com.wurmonline.math.Vector;
/*     */ import com.wurmonline.math.Vector3f;
/*     */ import java.nio.FloatBuffer;
/*     */ import java.nio.IntBuffer;
/*     */ import java.nio.ShortBuffer;
/*     */ import java.util.ArrayList;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class ColladaModelData
/*     */   extends AbstractColladaModelData
/*     */ {
/*     */   private ModelDataBounds originalPickingBound;
/*     */   private boolean shouldBeRendered = true;
/*  55 */   private Map<String, String> specificMeshesToDraw = null;
/*     */   
/*  57 */   private TriangleMesh bakedMesh = null;
/*  58 */   private Matrix4f pickingBoundsOriginalTransformation = new Matrix4f();
/*     */   
/*  60 */   private List<TriangleMesh> bakedMeshes = new ArrayList<>();
/*  61 */   private List<Texture> bakedMeshesTexture = new ArrayList<>();
/*     */ 
/*     */   
/*     */   public ColladaModelData(ResourceUrl url, ColladaModel model) {
/*  65 */     super(url, model);
/*     */ 
/*     */     
/*  68 */     if (Options.colladaAnimations.value() != 0)
/*     */     {
/*  70 */       if (hasAnimation() && model.getColladaAnimationList() != null)
/*     */       {
/*  72 */         if (getModel().getColladaAnimationList().containsKey("idle"))
/*     */         {
/*  74 */           this.shouldBeRendered = false;
/*     */         }
/*     */       }
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*  81 */     String os = System.getProperty("os.name");
/*  82 */     if (os.contains("mac"))
/*     */     {
/*  84 */       this.shouldBeRendered = true;
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public ColladaModelData(ResourceUrl url, ColladaModelData modelData) {
/*  90 */     super(url, new ColladaModel(modelData.model));
/*  91 */     this.bounds = modelData.bounds;
/*  92 */     this.pickingBound = modelData.pickingBound;
/*  93 */     this.originalPickingBound = modelData.originalPickingBound;
/*  94 */     this.canRenderSubMeshes = modelData.canRenderSubMeshes;
/*     */     
/*  96 */     preloadTextures(false);
/*     */     
/*  98 */     loadTexture(false);
/*     */ 
/*     */     
/* 101 */     if (Options.colladaAnimations.value() != 0)
/*     */     {
/* 103 */       if (hasAnimation() && getModel().getColladaAnimationList() != null)
/*     */       {
/* 105 */         if (getModel().getColladaAnimationList().containsKey("idle"))
/*     */         {
/* 107 */           this.shouldBeRendered = false;
/*     */         }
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
/*     */   public void unload() {
/* 120 */     if (this.bakedMesh != null)
/* 121 */       this.bakedMesh.destroy(); 
/* 122 */     this.bakedMesh = null;
/*     */     
/* 124 */     if (this.bakedMeshes != null) for (TriangleMesh mesh : this.bakedMeshes) {
/*     */         
/* 126 */         if (mesh != null)
/* 127 */           mesh.destroy(); 
/*     */       }  
/* 129 */     this.bakedMeshes = null;
/*     */     
/* 131 */     if (this.model != null) {
/* 132 */       this.model.unloadBuffers();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void init() {
/* 138 */     super.init();
/*     */     
/* 140 */     this.originalPickingBound = new ModelDataBounds(this.pickingBound);
/* 141 */     this.canRenderSubMeshes = true;
/*     */ 
/*     */     
/* 144 */     if (this.model != null) {
/* 145 */       this.model.setDefaultMaterials();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void render(Queue queue, Matrix modelMatrix, Color color, Color emissive, Color secondaryColor, Color materialColor, RenderState state, ModelRenderMode mode, int rarity, float time, TriangleMesh.LODLevel currentLodLevel) {
/* 151 */     this.model.update();
/*     */     
/* 153 */     if (!getShouldBeRendered()) {
/*     */       return;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 160 */     if (!this.bakedMeshes.isEmpty() && this.bakedMeshes.size() == this.bakedMeshesTexture.size()) {
/*     */       
/* 162 */       int i = 0;
/* 163 */       for (TriangleMesh mesh : this.bakedMeshes)
/*     */       {
/* 165 */         if (mesh != null)
/* 166 */           COLLADA_MODEL_RENDER.renderTriangleList(queue, modelMatrix, color, emissive, secondaryColor, materialColor, state, this, mesh, this.bakedMeshesTexture.get(i), mode, rarity); 
/* 167 */         i++;
/*     */       }
/*     */     
/* 170 */     } else if (this.bakedMesh != null) {
/*     */       
/* 172 */       COLLADA_MODEL_RENDER.renderTriangleList(queue, modelMatrix, color, emissive, secondaryColor, materialColor, state, this, this.bakedMesh, null, mode, rarity);
/*     */     }
/* 174 */     else if (this.specificMeshesToDraw != null) {
/*     */       
/* 176 */       int i = 0;
/* 177 */       for (Map.Entry<String, String> it : this.specificMeshesToDraw.entrySet())
/*     */       {
/* 179 */         COLLADA_MODEL_RENDER.renderSpecificMesh(queue, modelMatrix, color, emissive, secondaryColor, materialColor, state, this, mode, rarity, it.getValue());
/*     */       }
/*     */     }
/*     */     else {
/*     */       
/* 184 */       COLLADA_MODEL_RENDER.renderModel(queue, modelMatrix, color, emissive, secondaryColor, materialColor, state, this, mode, currentLodLevel, rarity);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public AnimationData getAnimation(String name) {
/* 195 */     ColladaAnimation returnAnimation = this.model.getColladaAnimation(name);
/*     */     
/* 197 */     if (returnAnimation == null) {
/*     */       
/* 199 */       returnAnimation = this.model.getColladaAnimationRemoveBackwards(name);
/* 200 */       if (returnAnimation != null)
/*     */       {
/* 202 */         this.model.addColladaAnimation(name, returnAnimation);
/*     */       }
/*     */     } 
/*     */     
/* 206 */     return (AnimationData)returnAnimation;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public ModelDataBounds getBounds() {
/* 212 */     return this.bounds;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public ModelDataBounds getPickingBounds() {
/* 218 */     if (this.pickingBound == null)
/* 219 */       calcpickingBounds(); 
/* 220 */     return this.pickingBound;
/*     */   }
/*     */ 
/*     */   
/*     */   private void calcpickingBounds() {
/* 225 */     if (this.model.hasNull("Root")) {
/*     */       
/* 227 */       Vector offset = this.model.getNullAttachmentOffset("Root", new Vector());
/* 228 */       this.pickingBoundsOriginalTransformation = this.model.getNullOriginalTransformation("Root", this.pickingBoundsOriginalTransformation);
/*     */       
/* 230 */       Vector3f translation = this.pickingBoundsOriginalTransformation.toTranslationVector();
/*     */ 
/*     */       
/* 233 */       float newX = offset.vector[0] - translation.x;
/* 234 */       float newH = offset.vector[1] - translation.y;
/* 235 */       float newY = offset.vector[2] - translation.z;
/*     */       
/* 237 */       float x0 = this.originalPickingBound.getX0() + newX;
/* 238 */       float h0 = this.originalPickingBound.getH0() + newH;
/* 239 */       float y0 = this.originalPickingBound.getY0() + newY;
/*     */       
/* 241 */       float x1 = this.originalPickingBound.getX1() + newX;
/* 242 */       float h1 = this.originalPickingBound.getH1() + newH;
/* 243 */       float y1 = this.originalPickingBound.getY1() + newY;
/*     */       
/* 245 */       this.pickingBound.set(x0, h0, y0, x1, h1, y1);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addNull(String nullName, AbstractModelData attachment) {
/* 253 */     if (attachment instanceof ColladaModelData)
/*     */     {
/* 255 */       this.model.attachToNull(nullName, ((ColladaModelData)attachment).getModel());
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public Vector getNullOffset(int nullId, Vector result) {
/* 261 */     return this.model.getNullAttachmentOffset(nullId, result);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Matrix4f getNullTransformation(String nullName) {
/* 271 */     return this.model.getNullTransformation(nullName);
/*     */   }
/*     */ 
/*     */   
/*     */   public Matrix4f getNullTransformation(String nullName, Matrix4f outMatrix) {
/* 276 */     return this.model.getNullTransformation(nullName, outMatrix);
/*     */   }
/*     */ 
/*     */   
/*     */   public Matrix4f getNullTransformation(int nullId, Matrix4f outMatrix) {
/* 281 */     return this.model.getNullTransformation(nullId, outMatrix);
/*     */   }
/*     */ 
/*     */   
/*     */   public Matrix4f getNullOriginalTransformation(String nullName, Matrix4f outMatrix) {
/* 286 */     return this.model.getNullOriginalTransformation(nullName, outMatrix);
/*     */   }
/*     */ 
/*     */   
/*     */   public Matrix4f getNullOriginalTransformation(int nullId, Matrix4f outMatrix) {
/* 291 */     return this.model.getNullOriginalTransformation(nullId, outMatrix);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void removeNull(String nullName) {
/* 297 */     this.model.detachFromNull(nullName);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getNullId(String nullIdentifier) {
/* 302 */     return this.model.getNullId(nullIdentifier);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void replaceTexture(String meshName, String newTexture, boolean contains) {
/* 312 */     if (this.model.replaceTexture(meshName, newTexture, contains)) {
/*     */       
/* 314 */       preloadTextures(true);
/* 315 */       loadTexture(true);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void replaceBakedMeshTexture(ResourceTexture newTexture) {
/* 321 */     if (this.bakedMesh != null) {
/*     */       
/* 323 */       ColladaMaterial material = this.bakedMesh.getColladaMaterial();
/*     */       
/* 325 */       if (material != null)
/*     */       {
/* 327 */         getLoadedTextures().put(material, newTexture);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void replaceTextureContainsMeshName(String meshName, ResourceTexture newTexture) {
/* 334 */     for (ColladaGeometry geometry : this.model.getGeometryArray()) {
/*     */       
/* 336 */       for (TriangleMesh mesh : geometry.getTriangleMeshArray()) {
/*     */         
/* 338 */         if (mesh.getName().contains(meshName)) {
/*     */           
/* 340 */           ColladaMaterial material = mesh.getColladaMaterial();
/*     */           
/* 342 */           if (material != null)
/*     */           {
/* 344 */             getLoadedTextures().put(material, newTexture);
/*     */           }
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean hasAnimation() {
/* 354 */     return this.model.hasAnimation();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isShareable() {
/* 360 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ColladaModelData getCopy() {
/* 367 */     return new ColladaModelData(getUrl(), this);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setSpecificMeshesToDraw(Map<String, String> specificMeshesToDraw) {
/* 377 */     this.specificMeshesToDraw = specificMeshesToDraw;
/*     */   }
/*     */ 
/*     */   
/*     */   public Map<String, String> getSpecificMeshesToDraw() {
/* 382 */     return this.specificMeshesToDraw;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean getShouldBeRendered() {
/* 387 */     return this.shouldBeRendered;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setShouldBeRendered(boolean shouldBeRendered) {
/* 392 */     this.shouldBeRendered = shouldBeRendered;
/*     */   }
/*     */ 
/*     */   
/*     */   public void calculateSkins(TriangleMesh.LODLevel currentLod) {
/* 397 */     if (!this.bakedMeshes.isEmpty() && this.bakedMeshes.size() == this.bakedMeshesTexture.size()) {
/*     */       
/* 399 */       for (TriangleMesh mesh : this.bakedMeshes)
/*     */       {
/* 401 */         if (mesh != null)
/*     */         {
/* 403 */           mesh.calculateSkin();
/*     */         }
/*     */       }
/*     */     
/* 407 */     } else if (this.bakedMesh != null) {
/*     */       
/* 409 */       this.bakedMesh.calculateSkin();
/*     */     }
/*     */     else {
/*     */       
/* 413 */       for (ColladaGeometry geometry : getModel().getGeometryArray()) {
/*     */         
/* 415 */         for (TriangleMesh mesh : geometry.getTriangleMeshArray()) {
/*     */           
/* 417 */           if (mesh.shouldRender)
/*     */           {
/*     */             
/* 420 */             if (mesh.getMeshType() != TriangleMesh.MeshType.BoundingBox)
/*     */             {
/*     */               
/* 423 */               if (mesh.getMeshType() != TriangleMesh.MeshType.PickingBox)
/*     */               {
/*     */                 
/* 426 */                 if (mesh.getMeshType() != TriangleMesh.MeshType.Collision)
/*     */                 {
/*     */                   
/* 429 */                   if (shouldWeRenderThisLODMesh(currentLod, mesh))
/*     */                   {
/*     */ 
/*     */ 
/*     */                     
/* 434 */                     mesh.calculateSkin(); }  }  } 
/*     */             }
/*     */           }
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private boolean shouldWeRenderThisLODMesh(TriangleMesh.LODLevel currentLod, TriangleMesh mesh) {
/* 443 */     if (currentLod == TriangleMesh.LODLevel.NONE) {
/*     */       
/* 445 */       if (mesh.lodLevel == TriangleMesh.LODLevel.LOD1)
/*     */       {
/* 447 */         return false;
/*     */       }
/*     */       
/* 450 */       if (mesh.lodLevel == TriangleMesh.LODLevel.LOD2)
/*     */       {
/* 452 */         return false;
/*     */       }
/*     */       
/* 455 */       if (mesh.lodLevel == TriangleMesh.LODLevel.LOD3)
/*     */       {
/* 457 */         return false;
/*     */       
/*     */       }
/*     */     }
/*     */     else {
/*     */       
/* 463 */       if (mesh.lodLevel == TriangleMesh.LODLevel.NONE)
/*     */       {
/* 465 */         return false;
/*     */       }
/*     */       
/* 468 */       if (currentLod == TriangleMesh.LODLevel.LOD1)
/*     */       {
/* 470 */         if (mesh.lodLevel != TriangleMesh.LODLevel.LOD1)
/*     */         {
/* 472 */           return false;
/*     */         }
/*     */       }
/*     */       
/* 476 */       if (currentLod == TriangleMesh.LODLevel.LOD2)
/*     */       {
/* 478 */         if (mesh.lodLevel != TriangleMesh.LODLevel.LOD2)
/*     */         {
/* 480 */           return false;
/*     */         }
/*     */       }
/*     */       
/* 484 */       if (currentLod == TriangleMesh.LODLevel.LOD3)
/*     */       {
/* 486 */         if (mesh.lodLevel != TriangleMesh.LODLevel.LOD3)
/*     */         {
/* 488 */           return false;
/*     */         }
/*     */       }
/*     */     } 
/*     */     
/* 493 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public TriangleMesh bakeDefaultMesh(TriangleMesh additionalMesh) {
/* 498 */     List<TriangleMesh> meshes = new ArrayList<>();
/*     */     
/* 500 */     if (this.specificMeshesToDraw != null)
/*     */     {
/* 502 */       for (Map.Entry<String, String> it : this.specificMeshesToDraw.entrySet()) {
/*     */         
/* 504 */         String meshName = it.getValue();
/*     */         
/* 506 */         TriangleMesh mesh = getMesh(meshName);
/* 507 */         if (mesh == null) {
/*     */ 
/*     */           
/* 510 */           if (meshName.endsWith("L") || meshName.endsWith("R")) {
/*     */ 
/*     */             
/* 513 */             meshName = ((String)it.getKey()).substring(0, ((String)it.getKey()).length() - 1);
/* 514 */             meshName = meshName + "00";
/* 515 */             meshName = meshName + ((String)it.getKey()).substring(((String)it.getKey()).length() - 1);
/*     */           
/*     */           }
/*     */           else {
/*     */             
/* 520 */             meshName = (String)it.getKey() + "00";
/*     */           } 
/*     */           
/* 523 */           mesh = getMesh(meshName);
/*     */         } 
/*     */         
/* 526 */         if (mesh == null) {
/*     */           continue;
/*     */         }
/* 529 */         meshes.add(mesh);
/*     */       } 
/*     */     }
/*     */     
/* 533 */     if (additionalMesh != null)
/*     */     {
/* 535 */       meshes.add(additionalMesh);
/*     */     }
/*     */ 
/*     */     
/* 539 */     return bakeMesh(meshes);
/*     */   }
/*     */ 
/*     */   
/*     */   public TriangleMesh bakeFaceMesh(PlayerFace playerface) {
/* 544 */     List<TriangleMesh> meshes = new ArrayList<>();
/*     */     
/* 546 */     String[] meshTypes = playerface.getMeshTypes();
/*     */     
/* 548 */     for (int i = 0; i < meshTypes.length; i++) {
/*     */       
/* 550 */       String meshName = meshTypes[i];
/*     */       
/* 552 */       TriangleMesh mesh = getMesh(meshName);
/* 553 */       if (mesh == null) {
/*     */ 
/*     */         
/* 556 */         meshName = meshName.substring(0, meshName.length() - 1) + Character.MIN_VALUE;
/*     */         
/* 558 */         mesh = getMesh(meshName);
/* 559 */         if (mesh == null) {
/*     */           continue;
/*     */         }
/*     */       } 
/*     */ 
/*     */       
/* 565 */       meshes.add(mesh);
/*     */       continue;
/*     */     } 
/* 568 */     return bakeMesh(meshes);
/*     */   }
/*     */ 
/*     */   
/*     */   private synchronized TriangleMesh bakeMesh(List<TriangleMesh> meshes) {
/* 573 */     if (meshes == null || meshes.size() < 1) {
/* 574 */       return null;
/*     */     }
/* 576 */     if (meshes.size() == 1) {
/*     */       
/* 578 */       TriangleMesh inputMesh = meshes.get(0);
/* 579 */       if (inputMesh == null) {
/* 580 */         return null;
/*     */       }
/* 582 */       TriangleMesh outputMesh = new TriangleMesh(inputMesh);
/* 583 */       if (outputMesh.getMaterialInstance() == null)
/*     */       {
/* 585 */         if (inputMesh.getMaterialInstance() != null) {
/*     */           
/* 587 */           outputMesh.setMaterialInstance(inputMesh.getMaterialInstance());
/* 588 */           outputMesh.setMaterialSolidInstance(inputMesh.getMaterialSolidInstance());
/* 589 */           outputMesh.setMaterialSolidSimpleInstance(inputMesh.getMaterialSolidSimpleInstance());
/* 590 */           outputMesh.setMaterialRareInstance(inputMesh.getMaterialRareInstance());
/* 591 */           outputMesh.setMaterialReflectionInstance(inputMesh.getMaterialReflectionInstance());
/*     */           
/* 593 */           outputMesh.setMaterialDeferredInstance(inputMesh.getMaterialDeferredInstance());
/* 594 */           outputMesh.setMaterialDeferredRareInstance(inputMesh.getMaterialDeferredRareInstance());
/*     */         } else {
/*     */           
/* 597 */           outputMesh.setDefaultMaterial();
/*     */         }  } 
/* 599 */       return outputMesh;
/*     */     } 
/*     */     
/* 602 */     MaterialInstance resultMaterial = null;
/* 603 */     MaterialInstance resultMaterialDeferred = null;
/* 604 */     MaterialInstance resultMaterialDeferredRare = null;
/* 605 */     MaterialInstance resultMaterialSolid = null;
/* 606 */     MaterialInstance resultMaterialSolidSimple = null;
/* 607 */     MaterialInstance resultMaterialRare = null;
/* 608 */     MaterialInstance resultMaterialReflection = null;
/*     */     
/* 610 */     boolean hasWeightBuffer = false;
/* 611 */     boolean hasNormalBuffer = false;
/* 612 */     boolean hasColorBuffer = false;
/* 613 */     int numTextureCoords0 = 0;
/* 614 */     int numTextureCoords1 = 0;
/*     */     
/* 616 */     Joint[] bones = null;
/*     */     
/* 618 */     int vertexBufferSize = 0;
/* 619 */     int indexBufferSize = 0;
/*     */ 
/*     */ 
/*     */     
/* 623 */     for (TriangleMesh triangleMesh : meshes) {
/*     */       
/* 625 */       if (resultMaterial == null && triangleMesh.getMaterialInstance() != null) {
/*     */         
/* 627 */         resultMaterial = triangleMesh.getMaterialInstance();
/* 628 */         resultMaterialDeferred = triangleMesh.getMaterialDeferredInstance();
/* 629 */         resultMaterialDeferredRare = triangleMesh.getMaterialDeferredRareInstance();
/* 630 */         resultMaterialSolid = triangleMesh.getMaterialSolidInstance();
/* 631 */         resultMaterialSolidSimple = triangleMesh.getMaterialSolidSimpleInstance();
/* 632 */         resultMaterialRare = triangleMesh.getMaterialRareInstance();
/* 633 */         resultMaterialReflection = triangleMesh.getMaterialReflectionInstance();
/*     */       } 
/*     */       
/* 636 */       if (bones == null) {
/* 637 */         bones = triangleMesh.getBones();
/*     */       }
/* 639 */       if (triangleMesh.isSlimmed())
/* 640 */         throw GameCrashedException.forCrash("Unable to bake slimmed mesh: " + triangleMesh.getName() + " (" + meshes.size() + " input meshes)"); 
/* 641 */       if (triangleMesh.getOriginalVertexBuffer() == null)
/* 642 */         throw GameCrashedException.forCrash("Unable to bake mesh with no original vertex buffer: " + triangleMesh.getName() + " (" + meshes.size() + " input meshes)"); 
/* 643 */       if (triangleMesh.hasNormalBuffer() && triangleMesh.getOriginalNormalBuffer() == null)
/* 644 */         throw GameCrashedException.forCrash("Unable to bake mesh that has normal buffer with no original normal buffer: " + triangleMesh.getName() + " (" + meshes.size() + " input meshes)"); 
/* 645 */       if (triangleMesh.getBones() != bones) {
/* 646 */         throw GameCrashedException.forCrash("Unable to bake mesh that has separate bones array: " + triangleMesh.getName() + " (" + meshes.size() + " input meshes)");
/*     */       }
/* 648 */       vertexBufferSize += triangleMesh.getVertexCount();
/*     */       
/* 650 */       if (triangleMesh.hasWeightBuffer())
/* 651 */         hasWeightBuffer = true; 
/* 652 */       if (triangleMesh.hasNormalBuffer())
/* 653 */         hasNormalBuffer = true; 
/* 654 */       if (triangleMesh.hasColorBuffer())
/* 655 */         hasColorBuffer = true; 
/* 656 */       if (triangleMesh.getNumTextureCoords(0) > numTextureCoords0)
/* 657 */         numTextureCoords0 = triangleMesh.getNumTextureCoords(0); 
/* 658 */       if (triangleMesh.getNumTextureCoords(1) > numTextureCoords1) {
/* 659 */         numTextureCoords1 = triangleMesh.getNumTextureCoords(1);
/*     */       }
/* 661 */       if (triangleMesh.getIndexBuffer() != null) {
/* 662 */         indexBufferSize += triangleMesh.getIndexCount(); continue;
/*     */       } 
/* 664 */       indexBufferSize += triangleMesh.getVertexCount();
/*     */     } 
/*     */ 
/*     */     
/* 668 */     FloatBuffer resultVertextBuffer = BufferUtil.newFloatBuffer(vertexBufferSize * 3);
/* 669 */     FloatBuffer resultWeightBuffer = hasWeightBuffer ? BufferUtil.newFloatBuffer(vertexBufferSize * 4) : null;
/* 670 */     FloatBuffer resultNormalBuffer = hasNormalBuffer ? BufferUtil.newFloatBuffer(vertexBufferSize * 3) : null;
/* 671 */     FloatBuffer resultColorBuffer = hasColorBuffer ? BufferUtil.newFloatBuffer(vertexBufferSize * 3) : null;
/* 672 */     ShortBuffer resultBoneBuffer = hasWeightBuffer ? BufferUtil.newShortBuffer(vertexBufferSize * 4) : null;
/* 673 */     FloatBuffer resultTextureBuffer0 = (numTextureCoords0 > 0) ? BufferUtil.newFloatBuffer(vertexBufferSize * numTextureCoords0) : null;
/* 674 */     FloatBuffer resultTextureBuffer1 = (numTextureCoords1 > 0) ? BufferUtil.newFloatBuffer(vertexBufferSize * numTextureCoords1) : null;
/*     */     
/* 676 */     float[] originalVertexBuffer = new float[vertexBufferSize * 3];
/* 677 */     float[] originalNormalBuffer = hasNormalBuffer ? new float[vertexBufferSize * 3] : null;
/*     */     
/* 679 */     IntBuffer resultIndexBuffer = BufferUtil.newIntBuffer(indexBufferSize);
/*     */     
/* 681 */     int vertexCount = 0;
/* 682 */     int indexCount = 0;
/*     */     
/* 684 */     for (TriangleMesh triangleMesh : meshes) { synchronized (triangleMesh) {
/*     */         
/* 686 */         int thisVertexCount = triangleMesh.getVertexCount();
/* 687 */         if (vertexCount + thisVertexCount > vertexBufferSize) {
/* 688 */           throw GameCrashedException.forCrash("Triangle mesh bake failure, vertex count overflow");
/*     */         }
/*     */         
/* 691 */         if (triangleMesh.getIndexBuffer() != null) {
/*     */           
/* 693 */           IntBuffer meshIndexBuffer = triangleMesh.getIndexBuffer();
/* 694 */           meshIndexBuffer.rewind();
/* 695 */           for (int iin = 0; iin < triangleMesh.getIndexCount(); iin++)
/* 696 */             resultIndexBuffer.put(meshIndexBuffer.get() + vertexCount); 
/* 697 */           indexCount += triangleMesh.getIndexCount();
/*     */         }
/*     */         else {
/*     */           
/* 701 */           for (int iv = 0; iv < thisVertexCount; iv++) {
/*     */             
/* 703 */             resultIndexBuffer.put(indexCount);
/* 704 */             indexCount++;
/*     */           } 
/*     */         } 
/*     */ 
/*     */         
/* 709 */         resultVertextBuffer.position(vertexCount * 3);
/* 710 */         resultVertextBuffer.put(triangleMesh.getOriginalVertexBuffer(), 0, thisVertexCount * 3);
/* 711 */         System.arraycopy(triangleMesh.getOriginalVertexBuffer(), 0, originalVertexBuffer, vertexCount * 3, thisVertexCount * 3);
/*     */ 
/*     */         
/* 714 */         if (resultWeightBuffer != null && triangleMesh.getWeightBuffer() != null) {
/*     */           
/* 716 */           resultWeightBuffer.position(vertexCount * 4);
/* 717 */           triangleMesh.getWeightBuffer().position(0);
/* 718 */           triangleMesh.getWeightBuffer().limit(thisVertexCount * 4);
/* 719 */           resultWeightBuffer.put(triangleMesh.getWeightBuffer());
/*     */         } 
/*     */ 
/*     */         
/* 723 */         if (resultNormalBuffer != null && triangleMesh.getOriginalNormalBuffer() != null) {
/*     */           
/* 725 */           resultNormalBuffer.position(vertexCount * 3);
/* 726 */           resultNormalBuffer.put(triangleMesh.getOriginalNormalBuffer(), 0, thisVertexCount * 3);
/* 727 */           System.arraycopy(triangleMesh.getOriginalNormalBuffer(), 0, originalNormalBuffer, vertexCount * 3, thisVertexCount * 3);
/*     */         } 
/*     */ 
/*     */         
/* 731 */         if (resultColorBuffer != null && triangleMesh.getColorBuffer() != null) {
/*     */           
/* 733 */           resultColorBuffer.position(vertexCount * 3);
/* 734 */           triangleMesh.getColorBuffer().position(0);
/* 735 */           triangleMesh.getColorBuffer().limit(thisVertexCount * 3);
/* 736 */           resultColorBuffer.put(triangleMesh.getColorBuffer());
/*     */         } 
/*     */ 
/*     */         
/* 740 */         if (resultBoneBuffer != null && triangleMesh.getBoneBuffer() != null) {
/*     */           
/* 742 */           resultBoneBuffer.position(vertexCount * 4);
/* 743 */           triangleMesh.getBoneBuffer().position(0);
/* 744 */           triangleMesh.getBoneBuffer().limit(thisVertexCount * 4);
/* 745 */           resultBoneBuffer.put(triangleMesh.getBoneBuffer());
/*     */         } 
/*     */ 
/*     */         
/* 749 */         if (resultTextureBuffer0 != null && triangleMesh.getTextureCoordBuffer(0) != null) {
/*     */           
/* 751 */           resultTextureBuffer0.position(vertexCount * numTextureCoords0);
/* 752 */           triangleMesh.getTextureCoordBuffer(0).position(0);
/* 753 */           triangleMesh.getTextureCoordBuffer(0).limit(thisVertexCount * numTextureCoords0);
/* 754 */           resultTextureBuffer0.put(triangleMesh.getTextureCoordBuffer(0));
/*     */         } 
/*     */ 
/*     */         
/* 758 */         if (resultTextureBuffer1 != null && triangleMesh.getTextureCoordBuffer(1) != null) {
/*     */           
/* 760 */           resultTextureBuffer1.position(vertexCount * numTextureCoords1);
/* 761 */           triangleMesh.getTextureCoordBuffer(1).position(0);
/* 762 */           triangleMesh.getTextureCoordBuffer(1).limit(thisVertexCount * numTextureCoords1);
/* 763 */           resultTextureBuffer1.put(triangleMesh.getTextureCoordBuffer(1));
/*     */         } 
/*     */         
/* 766 */         vertexCount += thisVertexCount;
/*     */       }  }
/*     */     
/* 769 */     if (vertexCount != vertexBufferSize) {
/* 770 */       throw GameCrashedException.forCrash("Triangle mesh bake failure, vertex count mismatch");
/*     */     }
/* 772 */     TriangleMesh resultMesh = new TriangleMesh("__bakedMesh__");
/* 773 */     resultMesh.setColladaMaterial(new ColladaMaterial("__bakedMeshMaterial__", "none", null, null, null, null, null, null, null, null, 0.0F, false));
/* 774 */     resultMesh.setHasMaterial(true);
/*     */     
/* 776 */     resultVertextBuffer.rewind();
/* 777 */     resultMesh.setOriginalVertexBuffer(originalVertexBuffer);
/* 778 */     resultMesh.setVertexBuffer(resultVertextBuffer);
/*     */     
/* 780 */     if (resultWeightBuffer != null) {
/*     */       
/* 782 */       resultWeightBuffer.rewind();
/* 783 */       resultMesh.setWeightBuffer(resultWeightBuffer);
/* 784 */       resultMesh.setHasWeightBuffer(true);
/*     */     } 
/*     */     
/* 787 */     if (resultNormalBuffer != null) {
/*     */       
/* 789 */       resultNormalBuffer.rewind();
/* 790 */       resultMesh.setOriginalNormalBuffer(originalNormalBuffer);
/* 791 */       resultMesh.setNormalBuffer(resultNormalBuffer);
/* 792 */       resultMesh.setHasNormalBuffer(true);
/*     */     } 
/*     */     
/* 795 */     if (resultColorBuffer != null) {
/*     */       
/* 797 */       resultColorBuffer.rewind();
/* 798 */       resultMesh.setColorBuffer(resultColorBuffer);
/* 799 */       resultMesh.setHasColorBuffer(true);
/*     */     } 
/*     */     
/* 802 */     if (resultBoneBuffer != null) {
/*     */       
/* 804 */       resultBoneBuffer.rewind();
/* 805 */       resultMesh.setBoneBuffer(resultBoneBuffer);
/*     */     } 
/*     */     
/* 808 */     if (resultTextureBuffer0 != null) {
/*     */       
/* 810 */       resultTextureBuffer0.rewind();
/* 811 */       resultMesh.setTextureCoordBuffer(resultTextureBuffer0, 0, numTextureCoords0);
/*     */     } 
/*     */     
/* 814 */     if (resultTextureBuffer1 != null) {
/*     */       
/* 816 */       resultTextureBuffer1.rewind();
/* 817 */       resultMesh.setTextureCoordBuffer(resultTextureBuffer1, 0, numTextureCoords1);
/*     */     } 
/*     */     
/* 820 */     if (resultMaterial == null) {
/* 821 */       resultMesh.setDefaultMaterial();
/*     */     } else {
/*     */       
/* 824 */       resultMesh.setMaterialInstance(resultMaterial);
/* 825 */       resultMesh.setMaterialDeferredInstance(resultMaterialDeferred);
/* 826 */       resultMesh.setMaterialDeferredRareInstance(resultMaterialDeferredRare);
/* 827 */       resultMesh.setMaterialSolidInstance(resultMaterialSolid);
/* 828 */       resultMesh.setMaterialSolidSimpleInstance(resultMaterialSolidSimple);
/* 829 */       resultMesh.setMaterialRareInstance(resultMaterialRare);
/* 830 */       resultMesh.setMaterialReflectionInstance(resultMaterialReflection);
/*     */     } 
/*     */     
/* 833 */     resultMesh.setIndexBuffer(resultIndexBuffer);
/*     */     
/* 835 */     resultMesh.optimize();
/* 836 */     resultMesh.setAllowSlim(true);
/* 837 */     resultMesh.setBones(bones);
/*     */     
/* 839 */     resultMesh.getVBO(false);
/* 840 */     resultMesh.getIBO();
/* 841 */     resultMesh.slim();
/*     */     
/* 843 */     BufferUtil.deallocate(resultVertextBuffer);
/* 844 */     if (resultWeightBuffer != null) BufferUtil.deallocate(resultWeightBuffer); 
/* 845 */     if (resultNormalBuffer != null) BufferUtil.deallocate(resultNormalBuffer); 
/* 846 */     if (resultColorBuffer != null) BufferUtil.deallocate(resultColorBuffer); 
/* 847 */     if (resultBoneBuffer != null) BufferUtil.deallocate(resultBoneBuffer); 
/* 848 */     if (resultTextureBuffer0 != null) BufferUtil.deallocate(resultTextureBuffer0); 
/* 849 */     if (resultTextureBuffer1 != null) BufferUtil.deallocate(resultTextureBuffer1);
/*     */     
/* 851 */     BufferUtil.deallocate(resultIndexBuffer);
/*     */     
/* 853 */     return resultMesh;
/*     */   }
/*     */ 
/*     */   
/*     */   private TriangleMesh getMesh(String meshName) {
/* 858 */     for (ColladaGeometry geometry : getModel().getGeometryArray()) {
/*     */       
/* 860 */       for (TriangleMesh triangleMesh : geometry.getTriangleMeshArray()) {
/*     */         
/* 862 */         if (triangleMesh.getName().contains(meshName))
/*     */         {
/* 864 */           return triangleMesh;
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 869 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public void initializeModel(World world) {
/* 874 */     if (getModel() != null) {
/*     */       
/* 876 */       ColladaAnimation idle = getModel().getColladaAnimation("idle");
/* 877 */       if (idle != null) {
/*     */         
/* 879 */         world.getForwardKinematics().calculateForwardKinematics(1.0E-4F, idle, false, false, false);
/* 880 */         world.getForwardKinematics().updateBoneTransformations(getModel(), 
/* 881 */             getModel().getJoint(getModel().getRootJointName()), null, false);
/*     */         
/* 883 */         calculateSkins(TriangleMesh.LODLevel.NONE);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void destroyBakedMeshes() {
/* 893 */     if (this.bakedMeshes != null) for (TriangleMesh mesh : this.bakedMeshes) {
/*     */         
/* 895 */         if (mesh != null)
/* 896 */           mesh.destroy(); 
/*     */       }  
/* 898 */     this.bakedMeshes.clear();
/* 899 */     this.bakedMeshesTexture.clear();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addBakedMeshToList(TriangleMesh mesh, Texture texture) {
/* 910 */     this.bakedMeshes.add(mesh);
/* 911 */     this.bakedMeshesTexture.add(texture);
/*     */   }
/*     */ 
/*     */   
/*     */   public List<Texture> getBakedMeshTextures() {
/* 916 */     return this.bakedMeshesTexture;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean getCantBeBaked() {
/* 922 */     return this.model.getCantBeBaked();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\model\collada\ColladaModelData.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */