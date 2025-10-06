/*     */ package com.wurmonline.client.renderer.model.collada;
/*     */ 
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.Color;
/*     */ import com.wurmonline.client.renderer.ItemPlacer;
/*     */ import com.wurmonline.client.renderer.Material;
/*     */ import com.wurmonline.client.renderer.MaterialInstance;
/*     */ import com.wurmonline.client.renderer.Matrix;
/*     */ import com.wurmonline.client.renderer.ModelRenderMode;
/*     */ import com.wurmonline.client.renderer.backend.IndexBuffer;
/*     */ import com.wurmonline.client.renderer.backend.Primitive;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.backend.RenderState;
/*     */ import com.wurmonline.client.renderer.backend.VertexBuffer;
/*     */ import com.wurmonline.client.renderer.light.LightManager;
/*     */ import com.wurmonline.client.renderer.model.collada.animation.Joint;
/*     */ import com.wurmonline.client.renderer.model.collada.importer.ColladaGeometry;
/*     */ import com.wurmonline.client.renderer.model.collada.importer.ColladaModel;
/*     */ import com.wurmonline.client.renderer.model.collada.importer.TriangleMesh;
/*     */ import com.wurmonline.client.renderer.model.collada.material.ColladaMaterial;
/*     */ import com.wurmonline.client.renderer.shaders.StateUniformManager;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ import com.wurmonline.client.util.GLHelper;
/*     */ import com.wurmonline.math.Vector3f;
/*     */ import java.nio.FloatBuffer;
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
/*     */ public final class ColladaModelRender
/*     */ {
/*     */   public void renderJoints(Queue queue, ColladaModel modelData, Matrix matrix) {
/*  54 */     VertexBuffer vbo = VertexBuffer.create(VertexBuffer.Usage.DEBUG, 2, true, false, false, false, false, 0, 0, false, false);
/*     */     
/*  56 */     for (Map.Entry<String, Joint> joint : (Iterable<Map.Entry<String, Joint>>)modelData.getJoints().entrySet()) {
/*     */       
/*  58 */       if (((Joint)joint.getValue()).getParent() == null) {
/*     */         continue;
/*     */       }
/*     */       
/*  62 */       Vector3f translate = new Vector3f();
/*  63 */       ((Joint)joint.getValue()).getBindMatrix().toTranslationVector(translate);
/*  64 */       Vector3f parent = ((Joint)joint.getValue()).getParent().getBindMatrix().toTranslationVector();
/*  65 */       Vector3f length = parent.subtract(translate);
/*     */       
/*  67 */       Matrix jointMatrix = new Matrix();
/*  68 */       jointMatrix.fromColladaMatrix(((Joint)joint.getValue()).getBindMatrix());
/*  69 */       Matrix parentMatrix = new Matrix();
/*  70 */       parentMatrix.fromColladaMatrix(((Joint)joint.getValue()).getParent().getBindMatrix());
/*     */       
/*  72 */       FloatBuffer v = vbo.lock();
/*  73 */       v.put(0.0F); v.put(0.0F); v.put(0.0F);
/*  74 */       v.put(length.x); v.put(length.y); v.put(length.z);
/*  75 */       vbo.unlock();
/*     */       
/*  77 */       if (((Joint)joint.getValue()).getParent() != null) {
/*     */         
/*  79 */         Primitive p = queue.reservePrimitive();
/*  80 */         p.vertex = vbo;
/*  81 */         p.type = Primitive.Type.LINES;
/*  82 */         p.num = 1;
/*  83 */         p.nolight = true;
/*  84 */         p.depthtest = Primitive.TestFunc.ALWAYS;
/*  85 */         p.texture[0] = null;
/*  86 */         p.setColor(Color.BLUE);
/*  87 */         p.twosided = true;
/*     */         
/*  89 */         Matrix result = new Matrix();
/*  90 */         Matrix translateMatrix = new Matrix();
/*  91 */         translateMatrix.fromTranslationAndNonUniformScale(translate.x, translate.y, translate.z, 0.0F, 0.0F, 0.0F);
/*  92 */         Matrix.mult(matrix, translateMatrix, result);
/*  93 */         queue.queue(p, result);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void renderSpecificMesh(Queue queue, Matrix model, Color color, Color emissive, Color secondaryColor, Color materialColor, RenderState state, AbstractColladaModelData currentModel, ModelRenderMode mode, int rarity, String meshName) {
/* 100 */     TriangleMesh mesh = null;
/*     */ 
/*     */     
/* 103 */     for (ColladaGeometry geometry : currentModel.getModel().getGeometryArray()) {
/*     */       
/* 105 */       for (TriangleMesh triangleMesh : geometry.getTriangleMeshArray()) {
/*     */         
/* 107 */         if (triangleMesh.getName().contains(meshName)) {
/*     */           
/* 109 */           mesh = triangleMesh;
/*     */           
/*     */           break;
/*     */         } 
/*     */       } 
/* 114 */       if (mesh != null) {
/*     */         break;
/*     */       }
/*     */     } 
/* 118 */     if (mesh == null) {
/*     */       return;
/*     */     }
/*     */ 
/*     */     
/* 123 */     renderTriangleList(queue, model, color, emissive, secondaryColor, materialColor, state, currentModel, mesh, null, mode, rarity);
/*     */   }
/*     */ 
/*     */   
/*     */   public void renderModel(Queue queue, Matrix model, Color color, Color emissive, Color secondaryColor, Color materialColor, RenderState state, AbstractColladaModelData currentModel, ModelRenderMode mode, TriangleMesh.LODLevel currentLodLevel, int rarity) {
/* 128 */     for (ColladaGeometry geometry : currentModel.getModel().getGeometryArray()) {
/*     */       
/* 130 */       for (TriangleMesh mesh : geometry.getTriangleMeshArray()) {
/*     */         
/* 132 */         if (mesh.shouldRender && mesh.enableRender && mesh.getMeshType() != TriangleMesh.MeshType.BoundingBox && mesh
/* 133 */           .getMeshType() != TriangleMesh.MeshType.PickingBox && mesh.getMeshType() != TriangleMesh.MeshType.Collision)
/*     */         {
/*     */           
/* 136 */           if (shouldWeRenderThisLODMesh(currentLodLevel, mesh))
/*     */           {
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 142 */             renderTriangleList(queue, model, color, emissive, secondaryColor, materialColor, state, currentModel, mesh, (Texture)mesh.getOverridedTexture(), mode, rarity);
/*     */           }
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
/*     */ 
/*     */ 
/*     */   
/*     */   public void renderTriangleList(Queue queue, Matrix modelMatrix, Color color, Color emissive, Color secondaryColor, Color materialColor, RenderState state, AbstractColladaModelData currentModel, TriangleMesh triangleMesh, Texture overrideTexture, ModelRenderMode mode, int rarity) {
/*     */     Matrix finalModelMatrix;
/* 160 */     if (!triangleMesh.hasIdentityBindMatrix() && triangleMesh.getBindmatrix() != null) {
/*     */       
/* 162 */       finalModelMatrix = new Matrix();
/* 163 */       Matrix.mult(modelMatrix, triangleMesh.getBindmatrixForRender(), finalModelMatrix);
/*     */     }
/*     */     else {
/*     */       
/* 167 */       finalModelMatrix = modelMatrix;
/*     */     } 
/*     */     
/* 170 */     triangleMesh.slim();
/*     */     
/* 172 */     if (triangleMesh.hasGPUSkinning()) {
/*     */       
/* 174 */       renderGPUSkinningTriangleList(queue, finalModelMatrix, color, emissive, secondaryColor, materialColor, state, currentModel, triangleMesh, overrideTexture, mode, rarity);
/*     */       
/*     */       return;
/*     */     } 
/* 178 */     if (triangleMesh.getVertexCount() <= 0) {
/*     */       return;
/*     */     }
/* 181 */     Primitive primitive = queue.reservePrimitive();
/*     */     
/* 183 */     boolean isRare = (rarity > 0);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 189 */     MaterialInstance materialInstance = (mode == ModelRenderMode.RENDER_SHADOW || mode == ModelRenderMode.RENDER_SHADOW_ALPHATEST) ? triangleMesh.getMaterialShadowInstance(mode) : ((mode == ModelRenderMode.RENDER_SOLID) ? (queue.isModern() ? triangleMesh.getMaterialSolidSimpleInstance() : triangleMesh.getMaterialSolidInstance()) : (queue.isReflection() ? triangleMesh.getMaterialReflectionInstance() : (queue.isDeferred() ? (isRare ? triangleMesh.getMaterialDeferredRareInstance() : triangleMesh.getMaterialDeferredInstance()) : (isRare ? triangleMesh.getMaterialRareInstance() : triangleMesh.getMaterialInstance()))));
/* 190 */     ColladaMaterial materialCollada = triangleMesh.hasMaterial() ? triangleMesh.getColladaMaterial() : null;
/* 191 */     VertexBuffer vbo = triangleMesh.getVBO(true);
/*     */     
/* 193 */     if (vbo == null) {
/*     */       return;
/*     */     }
/* 196 */     primitive.vertex = vbo;
/*     */     
/* 198 */     primitive.copyStateFrom(state);
/* 199 */     primitive.setColor(color);
/* 200 */     primitive.type = Primitive.Type.TRIANGLES;
/* 201 */     primitive.offset = 0;
/*     */     
/* 203 */     if (mode == ModelRenderMode.RENDER_NORMAL) {
/*     */       
/* 205 */       primitive.materialInstance = materialInstance;
/*     */       
/* 207 */       if (queue.isDeferred()) {
/*     */         
/* 209 */         primitive.materialInstanceInstanced = triangleMesh.getMaterialDeferredInstancingInstance();
/*     */       }
/* 211 */       else if (queue.isReflection()) {
/*     */         
/* 213 */         primitive.materialInstanceInstanced = triangleMesh.getMaterialReflectionInstancingInstance();
/*     */       } 
/*     */       
/* 216 */       primitive.rarity = ((isRare && materialInstance != null) || queue.isDeferred()) ? rarity : 0;
/*     */       
/* 218 */       if (overrideTexture != null) {
/*     */         
/* 220 */         primitive.texture[0] = overrideTexture;
/*     */       }
/* 222 */       else if (materialCollada != null) {
/*     */         
/* 224 */         if (materialCollada.getTextureName() != null) {
/* 225 */           primitive.texture[0] = (Texture)currentModel.getLoadedTextures().get(materialCollada);
/*     */         } else {
/* 227 */           primitive.texture[0] = null;
/*     */         } 
/*     */       } else {
/*     */         
/* 231 */         primitive.texture[0] = null;
/*     */       } 
/*     */ 
/*     */       
/* 235 */       if (!queue.isDeferred() && primitive.texture[0] != null && primitive.texture[0].hasAlpha() && primitive.blendmode == Primitive.BlendMode.OPAQUE) {
/*     */         
/* 237 */         primitive.blendmode = Primitive.BlendMode.ALPHABLEND;
/* 238 */         primitive.alphatest = Primitive.TestFunc.GREATER;
/* 239 */         primitive.alphaval = 0.5F;
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 249 */       if (materialCollada != null) {
/*     */         
/* 251 */         if (materialCollada.getEmissive() != null)
/*     */         {
/* 253 */           primitive.emissive = materialCollada.getEmissive();
/*     */         }
/* 255 */         if (materialCollada.getSpecular() != null && materialCollada.getShininess() > 0.0F && triangleMesh.getNormalMap() != null) {
/*     */           
/* 257 */           primitive.specular = materialCollada.getSpecular();
/* 258 */           primitive.shininess = materialCollada.getShininess();
/*     */         } 
/*     */       } 
/*     */       
/* 262 */       if (materialInstance != null) {
/* 263 */         primitive.texture[1] = StateUniformManager.get().getShadowMap();
/*     */       } else {
/* 265 */         primitive.texture[1] = null;
/*     */       } 
/* 267 */       if (triangleMesh.isMasked() && !Options.useGLSL.disabled() && !queue.isReflection()) {
/*     */         
/* 269 */         if (materialColor == null) {
/* 270 */           primitive.materialColor = Color.ONE;
/*     */         } else {
/* 272 */           primitive.materialColor = materialColor;
/*     */         } 
/* 274 */         if (secondaryColor == null) {
/* 275 */           primitive.secondaryColor = Color.ONE;
/*     */         } else {
/* 277 */           primitive.secondaryColor = secondaryColor;
/* 278 */         }  primitive.texture[2] = triangleMesh.getMaskTexture();
/*     */       } 
/* 280 */       if (GLHelper.useNormalMaps())
/*     */       {
/* 282 */         if (triangleMesh.getNormalMap() != null)
/*     */         {
/* 284 */           primitive.texture[3] = (Texture)triangleMesh.getNormalMap();
/*     */         }
/*     */       }
/*     */     }
/* 288 */     else if (mode == ModelRenderMode.RENDER_SHADOW_ALPHATEST) {
/*     */       
/* 290 */       primitive.materialInstanceInstanced = triangleMesh.getMaterialShadowInstancedInstance();
/* 291 */       if (overrideTexture != null) {
/*     */         
/* 293 */         primitive.texture[0] = overrideTexture;
/*     */       }
/* 295 */       else if (materialCollada != null) {
/*     */         
/* 297 */         if (materialCollada.getTextureName() != null) {
/* 298 */           primitive.texture[0] = (Texture)currentModel.getLoadedTextures().get(materialCollada);
/*     */         } else {
/* 300 */           primitive.texture[0] = null;
/*     */         } 
/*     */       } else {
/*     */         
/* 304 */         primitive.texture[0] = null;
/*     */       } 
/*     */       
/* 307 */       primitive.texture[1] = null;
/*     */     }
/*     */     else {
/*     */       
/* 311 */       primitive.texture[0] = null;
/* 312 */       primitive.texture[1] = null;
/*     */     } 
/*     */     
/* 315 */     primitive.texenv[0] = Primitive.TexEnv.MODULATE;
/* 316 */     primitive.texturematrix = null;
/*     */ 
/*     */     
/* 319 */     if (triangleMesh.isOptimized()) {
/*     */       
/* 321 */       IndexBuffer ibo = triangleMesh.getIBO();
/* 322 */       if (ibo == null) {
/*     */         return;
/*     */       }
/* 325 */       primitive.index = ibo;
/* 326 */       primitive.num = triangleMesh.getIndexCount() / 3;
/*     */     }
/*     */     else {
/*     */       
/* 330 */       primitive.index = null;
/* 331 */       primitive.num = triangleMesh.getVertexCount() / 3;
/*     */     } 
/*     */     
/* 334 */     boolean renderDebug = false;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 344 */     if (mode == ModelRenderMode.RENDER_NORMAL) {
/*     */       
/* 346 */       primitive.lightManager = (LightManager)queue.getPrimaryLightManager();
/* 347 */       primitive.program = (materialInstance != null) ? materialInstance.getProgram() : null;
/* 348 */       primitive.bindings = (materialInstance != null) ? materialInstance.getProgramBindings(primitive.program) : null;
/*     */     }
/* 350 */     else if (mode == ModelRenderMode.RENDER_WORLD_NORMALS) {
/*     */       
/* 352 */       primitive.program = ItemPlacer.placingProgram;
/* 353 */       primitive.bindings = null;
/*     */     }
/*     */     else {
/*     */       
/* 357 */       primitive.lightManager = null;
/* 358 */       primitive.materialInstance = materialInstance;
/* 359 */       primitive.program = (materialInstance != null) ? materialInstance.getProgram() : null;
/* 360 */       primitive.bindings = (materialInstance != null) ? materialInstance.getProgramBindings(primitive.program) : null;
/*     */     } 
/*     */     
/* 363 */     if (primitive.lightManager != null)
/*     */     {
/* 365 */       primitive.numSecondaryLights = LightManager.getMaxSecondaryLights(primitive.lightManager, 0, primitive.program);
/*     */     }
/*     */     
/* 368 */     if (primitive.nolight && mode != ModelRenderMode.RENDER_SOLID)
/*     */     {
/* 370 */       if (queue.isModern() && materialInstance != null) {
/*     */         
/* 372 */         primitive.materialInstance = materialSimple;
/* 373 */         primitive.program = materialSimple.getProgram();
/* 374 */         primitive.bindings = materialSimple.getProgramBindings();
/*     */       }
/*     */       else {
/*     */         
/* 378 */         primitive.program = null;
/* 379 */         primitive.bindings = null;
/*     */         
/* 381 */         primitive.materialInstance = null;
/* 382 */         primitive.texture[1] = null;
/* 383 */         primitive.texture[2] = null;
/* 384 */         primitive.texture[3] = null;
/*     */       } 
/*     */     }
/*     */     
/* 388 */     queue.queue(primitive, finalModelMatrix);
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
/*     */   public void renderGPUSkinningTriangleList(Queue queue, Matrix modelMatrix, Color color, Color emissive, Color secondaryColor, Color materialColor, RenderState state, AbstractColladaModelData currentModel, TriangleMesh triangleMesh, Texture overrideTexture, ModelRenderMode mode, int rarity) {
/* 402 */     boolean isRare = (rarity > 0);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 408 */     MaterialInstance materialInstance = (mode == ModelRenderMode.RENDER_SHADOW || mode == ModelRenderMode.RENDER_SHADOW_ALPHATEST) ? triangleMesh.getMaterialShadowInstance(mode) : ((mode == ModelRenderMode.RENDER_SOLID) ? (queue.isModern() ? triangleMesh.getMaterialSolidSimpleInstance() : triangleMesh.getMaterialSolidInstance()) : (queue.isReflection() ? triangleMesh.getMaterialReflectionInstance() : (queue.isDeferred() ? (isRare ? triangleMesh.getMaterialDeferredRareInstance() : triangleMesh.getMaterialDeferredInstance()) : (isRare ? triangleMesh.getMaterialRareInstance() : triangleMesh.getMaterialInstance()))));
/* 409 */     ColladaMaterial materialCollada = triangleMesh.hasMaterial() ? triangleMesh.getColladaMaterial() : null;
/*     */     
/* 411 */     VertexBuffer vbo = triangleMesh.getVBO(false);
/*     */     
/* 413 */     if (vbo == null) {
/*     */       return;
/*     */     }
/* 416 */     Primitive primitive = queue.reservePrimitive();
/*     */     
/* 418 */     primitive.copyStateFrom(state);
/* 419 */     primitive.setColor(color);
/* 420 */     primitive.vertex = vbo;
/* 421 */     primitive.type = Primitive.Type.TRIANGLES;
/* 422 */     primitive.offset = 0;
/*     */     
/* 424 */     if (mode == ModelRenderMode.RENDER_NORMAL) {
/*     */       
/* 426 */       primitive.materialInstance = materialInstance;
/*     */       
/* 428 */       primitive.rarity = ((isRare && materialInstance != null) || queue.isDeferred()) ? rarity : 0;
/*     */       
/* 430 */       if (overrideTexture != null) {
/* 431 */         primitive.texture[0] = overrideTexture;
/* 432 */       } else if (materialCollada != null) {
/*     */         
/* 434 */         if (materialCollada.getTextureName() != null) {
/* 435 */           primitive.texture[0] = (Texture)currentModel.getLoadedTextures().get(materialCollada);
/*     */         } else {
/* 437 */           primitive.texture[0] = null;
/*     */         } 
/*     */       } else {
/* 440 */         primitive.texture[0] = null;
/*     */       } 
/*     */       
/* 443 */       if (primitive.texture[0] != null && primitive.texture[0].hasAlpha() && primitive.blendmode == Primitive.BlendMode.OPAQUE)
/*     */       {
/* 445 */         if (!queue.isDeferred()) {
/*     */           
/* 447 */           primitive.blendmode = Primitive.BlendMode.ALPHABLEND;
/* 448 */           primitive.alphatest = Primitive.TestFunc.GREATER;
/* 449 */           primitive.alphaval = 0.5F;
/*     */         } 
/*     */       }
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
/* 467 */       if (materialCollada != null) {
/*     */         
/* 469 */         if (materialCollada.getEmissive() != null)
/* 470 */           primitive.emissive = materialCollada.getEmissive(); 
/* 471 */         if (materialCollada.getSpecular() != null && materialCollada.getShininess() > 0.0F && triangleMesh.getNormalMap() != null) {
/*     */           
/* 473 */           primitive.specular = materialCollada.getSpecular();
/* 474 */           primitive.shininess = materialCollada.getShininess();
/*     */         } 
/*     */       } 
/* 477 */       primitive.texture[1] = StateUniformManager.get().getShadowMap();
/*     */       
/* 479 */       if (triangleMesh.isMasked() && !Options.useGLSL.disabled() && !queue.isReflection()) {
/*     */         
/* 481 */         if (materialColor == null) {
/* 482 */           primitive.materialColor = Color.ONE;
/*     */         } else {
/* 484 */           primitive.materialColor = materialColor;
/*     */         } 
/* 486 */         if (secondaryColor == null) {
/* 487 */           primitive.secondaryColor = Color.ONE;
/*     */         } else {
/* 489 */           primitive.secondaryColor = secondaryColor;
/* 490 */         }  primitive.texture[2] = triangleMesh.getMaskTexture();
/*     */       } 
/* 492 */       if (GLHelper.useNormalMaps())
/*     */       {
/* 494 */         if (triangleMesh.getNormalMap() != null)
/*     */         {
/* 496 */           primitive.texture[3] = (Texture)triangleMesh.getNormalMap();
/*     */         }
/*     */       }
/*     */     }
/* 500 */     else if (mode == ModelRenderMode.RENDER_SHADOW_ALPHATEST) {
/*     */       
/* 502 */       if (overrideTexture != null) {
/*     */         
/* 504 */         primitive.texture[0] = overrideTexture;
/*     */       }
/* 506 */       else if (materialCollada != null) {
/*     */         
/* 508 */         if (materialCollada.getTextureName() != null) {
/* 509 */           primitive.texture[0] = (Texture)currentModel.getLoadedTextures().get(materialCollada);
/*     */         } else {
/* 511 */           primitive.texture[0] = null;
/*     */         } 
/*     */       } else {
/*     */         
/* 515 */         primitive.texture[0] = null;
/*     */       } 
/*     */ 
/*     */       
/* 519 */       if (primitive.texture[0] != null && primitive.texture[0].hasAlpha() && primitive.blendmode == Primitive.BlendMode.OPAQUE)
/*     */       {
/* 521 */         if (!queue.isDeferred()) {
/*     */           
/* 523 */           primitive.blendmode = Primitive.BlendMode.ALPHABLEND;
/* 524 */           primitive.alphatest = Primitive.TestFunc.GREATER;
/* 525 */           primitive.alphaval = 0.5F;
/*     */         } 
/*     */       }
/* 528 */       primitive.texture[1] = null;
/*     */     }
/*     */     else {
/*     */       
/* 532 */       primitive.texture[0] = null;
/* 533 */       primitive.texture[1] = null;
/*     */     } 
/*     */     
/* 536 */     primitive.texenv[0] = Primitive.TexEnv.MODULATE;
/* 537 */     primitive.texturematrix = null;
/*     */ 
/*     */     
/* 540 */     if (triangleMesh.isOptimized()) {
/*     */       
/* 542 */       IndexBuffer ibo = triangleMesh.getIBO();
/* 543 */       if (ibo == null) {
/*     */         return;
/*     */       }
/* 546 */       primitive.index = ibo;
/* 547 */       primitive.num = triangleMesh.getIndexCount() / 3;
/*     */     }
/*     */     else {
/*     */       
/* 551 */       primitive.index = triangleMesh.getIBO();
/* 552 */       primitive.num = (primitive.index != null) ? (triangleMesh.getIndexCount() / 3) : (triangleMesh.getVertexCount() / 3);
/*     */     } 
/*     */     
/* 555 */     boolean renderDebug = false;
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
/* 566 */     if (mode == ModelRenderMode.RENDER_NORMAL) {
/*     */       
/* 568 */       primitive.lightManager = (LightManager)queue.getPrimaryLightManager();
/* 569 */       primitive.program = (materialInstance != null) ? materialInstance.getProgram() : null;
/* 570 */       primitive.bindings = (materialInstance != null) ? materialInstance.getProgramBindings(primitive.program) : null;
/*     */     }
/* 572 */     else if (mode == ModelRenderMode.RENDER_WORLD_NORMALS) {
/*     */ 
/*     */       
/* 575 */       primitive.program = ItemPlacer.placingProgram;
/* 576 */       primitive.bindings = null;
/*     */     }
/*     */     else {
/*     */       
/* 580 */       primitive.lightManager = null;
/* 581 */       primitive.program = (materialInstance != null) ? materialInstance.getProgram() : null;
/* 582 */       primitive.bindings = (materialInstance != null) ? materialInstance.getProgramBindings(primitive.program) : null;
/*     */     } 
/*     */     
/* 585 */     if (primitive.lightManager != null)
/*     */     {
/* 587 */       primitive.numSecondaryLights = LightManager.getMaxSecondaryLights(primitive.lightManager, 0, primitive.program);
/*     */     }
/*     */     
/* 590 */     queue.queue(primitive, modelMatrix);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/* 595 */   static VertexBuffer vboDebugBox = VertexBuffer.create(VertexBuffer.Usage.DEBUG, 36, true, false, false, false, false, 0, 0, false, true); static {
/* 596 */     FloatBuffer vdata = vboDebugBox.lock();
/*     */     
/* 598 */     vdata.put(new float[] { -1.0F, 1.0F, 1.0F });
/* 599 */     vdata.put(new float[] { -1.0F, -1.0F, 1.0F });
/* 600 */     vdata.put(new float[] { 1.0F, -1.0F, 1.0F });
/* 601 */     vdata.put(new float[] { -1.0F, 1.0F, 1.0F });
/* 602 */     vdata.put(new float[] { 1.0F, -1.0F, 1.0F });
/* 603 */     vdata.put(new float[] { 1.0F, 1.0F, 1.0F });
/*     */     
/* 605 */     vdata.put(new float[] { 1.0F, 1.0F, 1.0F });
/* 606 */     vdata.put(new float[] { 1.0F, -1.0F, 1.0F });
/* 607 */     vdata.put(new float[] { 1.0F, -1.0F, -1.0F });
/* 608 */     vdata.put(new float[] { 1.0F, 1.0F, 1.0F });
/* 609 */     vdata.put(new float[] { 1.0F, -1.0F, -1.0F });
/* 610 */     vdata.put(new float[] { 1.0F, 1.0F, -1.0F });
/*     */     
/* 612 */     vdata.put(new float[] { 1.0F, 1.0F, -1.0F });
/* 613 */     vdata.put(new float[] { 1.0F, -1.0F, -1.0F });
/* 614 */     vdata.put(new float[] { -1.0F, -1.0F, -1.0F });
/* 615 */     vdata.put(new float[] { 1.0F, 1.0F, -1.0F });
/* 616 */     vdata.put(new float[] { -1.0F, -1.0F, -1.0F });
/* 617 */     vdata.put(new float[] { -1.0F, 1.0F, -1.0F });
/*     */     
/* 619 */     vdata.put(new float[] { -1.0F, 1.0F, -1.0F });
/* 620 */     vdata.put(new float[] { -1.0F, -1.0F, -1.0F });
/* 621 */     vdata.put(new float[] { -1.0F, -1.0F, 1.0F });
/* 622 */     vdata.put(new float[] { -1.0F, 1.0F, -1.0F });
/* 623 */     vdata.put(new float[] { -1.0F, -1.0F, 1.0F });
/* 624 */     vdata.put(new float[] { -1.0F, 1.0F, 1.0F });
/*     */     
/* 626 */     vdata.put(new float[] { -1.0F, 1.0F, -1.0F });
/* 627 */     vdata.put(new float[] { -1.0F, 1.0F, 1.0F });
/* 628 */     vdata.put(new float[] { 1.0F, 1.0F, 1.0F });
/* 629 */     vdata.put(new float[] { -1.0F, 1.0F, -1.0F });
/* 630 */     vdata.put(new float[] { 1.0F, 1.0F, 1.0F });
/* 631 */     vdata.put(new float[] { 1.0F, 1.0F, -1.0F });
/*     */     
/* 633 */     vdata.put(new float[] { -1.0F, -1.0F, 1.0F });
/* 634 */     vdata.put(new float[] { -1.0F, -1.0F, -1.0F });
/* 635 */     vdata.put(new float[] { 1.0F, -1.0F, -1.0F });
/* 636 */     vdata.put(new float[] { -1.0F, -1.0F, 1.0F });
/* 637 */     vdata.put(new float[] { 1.0F, -1.0F, -1.0F });
/* 638 */     vdata.put(new float[] { 1.0F, -1.0F, 1.0F });
/*     */     
/* 640 */     vboDebugBox.unlock();
/*     */   }
/*     */   static MaterialInstance materialSimple;
/*     */   
/*     */   public static void init() {
/* 645 */     if (GLHelper.useDeferredShading()) {
/* 646 */       materialSimple = Material.load("material.simple").instance();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   private boolean shouldWeRenderThisLODMesh(TriangleMesh.LODLevel currentLod, TriangleMesh mesh) {
/* 652 */     if (currentLod == TriangleMesh.LODLevel.NONE) {
/*     */       
/* 654 */       if (mesh.lodLevel == TriangleMesh.LODLevel.LOD1)
/*     */       {
/* 656 */         return false;
/*     */       }
/*     */       
/* 659 */       if (mesh.lodLevel == TriangleMesh.LODLevel.LOD2)
/*     */       {
/* 661 */         return false;
/*     */       }
/*     */       
/* 664 */       if (mesh.lodLevel == TriangleMesh.LODLevel.LOD3)
/*     */       {
/* 666 */         return false;
/*     */       
/*     */       }
/*     */     }
/*     */     else {
/*     */       
/* 672 */       if (mesh.lodLevel == TriangleMesh.LODLevel.NONE)
/*     */       {
/* 674 */         return false;
/*     */       }
/*     */       
/* 677 */       if (currentLod == TriangleMesh.LODLevel.LOD1)
/*     */       {
/* 679 */         if (mesh.lodLevel != TriangleMesh.LODLevel.LOD1)
/*     */         {
/* 681 */           return false;
/*     */         }
/*     */       }
/*     */       
/* 685 */       if (currentLod == TriangleMesh.LODLevel.LOD2)
/*     */       {
/* 687 */         if (mesh.lodLevel != TriangleMesh.LODLevel.LOD2)
/*     */         {
/* 689 */           return false;
/*     */         }
/*     */       }
/*     */       
/* 693 */       if (currentLod == TriangleMesh.LODLevel.LOD3)
/*     */       {
/* 695 */         if (mesh.lodLevel != TriangleMesh.LODLevel.LOD3)
/*     */         {
/* 697 */           return false;
/*     */         }
/*     */       }
/*     */     } 
/*     */     
/* 702 */     return true;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\model\collada\ColladaModelRender.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */