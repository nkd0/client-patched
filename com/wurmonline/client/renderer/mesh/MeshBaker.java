/*     */ package com.wurmonline.client.renderer.mesh;
/*     */ 
/*     */ import com.wurmonline.client.GameCrashedException;
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.client.job.Job;
/*     */ import com.wurmonline.client.renderer.MaterialInstance;
/*     */ import com.wurmonline.client.renderer.Matrix;
/*     */ import com.wurmonline.client.renderer.backend.IndexBuffer;
/*     */ import com.wurmonline.client.renderer.backend.VertexBuffer;
/*     */ import com.wurmonline.client.renderer.model.collada.animation.Joint;
/*     */ import com.wurmonline.client.renderer.model.collada.importer.TriangleMesh;
/*     */ import com.wurmonline.client.renderer.model.collada.material.ColladaMaterial;
/*     */ import com.wurmonline.client.resources.textures.ResourceTexture;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ import com.wurmonline.client.util.BufferUtil;
/*     */ import com.wurmonline.math.Vector3f;
/*     */ import java.nio.FloatBuffer;
/*     */ import java.nio.IntBuffer;
/*     */ import java.nio.ShortBuffer;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collection;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class MeshBaker
/*     */   implements Job
/*     */ {
/*     */   private final World world;
/*  29 */   private List<TriangleMesh> meshes = new ArrayList<>();
/*  30 */   private List<Matrix> matrices = new ArrayList<>();
/*  31 */   private List<Texture> textures = new ArrayList<>();
/*  32 */   private List<Texture> normalmaps = new ArrayList<>();
/*     */   
/*  34 */   private List<TriangleMesh> unmergedMeshes = new ArrayList<>();
/*     */   
/*  36 */   private final List<Mesh> output = new ArrayList<>();
/*     */ 
/*     */   
/*     */   public MeshBaker(World world) {
/*  40 */     this.world = world;
/*     */   }
/*     */ 
/*     */   
/*     */   public void add(TriangleMesh mesh, Matrix modelMatrix, Texture texture, Texture normalmap) {
/*  45 */     this.meshes.add(mesh);
/*  46 */     this.matrices.add(modelMatrix);
/*  47 */     this.textures.add(texture);
/*  48 */     this.normalmaps.add(normalmap);
/*     */   }
/*     */ 
/*     */   
/*     */   public void bake() {
/*  53 */     if (this.meshes.size() == 0)
/*     */       return; 
/*  55 */     this.output.clear();
/*  56 */     List<TriangleMesh> currentMeshes = new ArrayList<>();
/*  57 */     List<Matrix> currentMatrices = new ArrayList<>();
/*     */     
/*  59 */     boolean setTexture = true;
/*  60 */     Texture currentTexture = null;
/*  61 */     Texture normalmapTexture = null;
/*     */     
/*     */     do {
/*     */       ResourceTexture resourceTexture;
/*  65 */       currentMeshes.clear();
/*  66 */       currentMatrices.clear();
/*  67 */       currentTexture = null;
/*  68 */       setTexture = true;
/*     */       
/*  70 */       MaterialInstance resultMaterial = null;
/*  71 */       MaterialInstance resultMaterialDeferred = null;
/*  72 */       MaterialInstance resultMaterialSolid = null;
/*  73 */       MaterialInstance resultMaterialRare = null;
/*  74 */       MaterialInstance resultMaterialReflection = null;
/*     */       
/*  76 */       ColladaMaterial resultColladaMaterial = null;
/*     */       
/*  78 */       boolean hasWeightBuffer = false;
/*  79 */       boolean hasNormalBuffer = false;
/*  80 */       boolean hasColorBuffer = false;
/*  81 */       int numTextureCoords0 = 0;
/*  82 */       int numTextureCoords1 = 0;
/*     */       
/*  84 */       Joint[] bones = null;
/*     */       
/*  86 */       float minX = Float.MAX_VALUE;
/*  87 */       float minY = Float.MAX_VALUE;
/*  88 */       float minZ = Float.MAX_VALUE;
/*     */       
/*  90 */       float maxX = -3.4028235E38F;
/*  91 */       float maxY = -3.4028235E38F;
/*  92 */       float maxZ = -3.4028235E38F;
/*     */       
/*  94 */       int vertexBufferSize = 0;
/*  95 */       int indexBufferSize = 0;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 102 */       for (int i = 0; i < this.meshes.size(); i++) {
/*     */         
/* 104 */         TriangleMesh triangleMesh = this.meshes.get(i);
/*     */         
/* 106 */         if (triangleMesh != null) {
/*     */ 
/*     */           
/* 109 */           if (setTexture) {
/*     */             
/* 111 */             currentTexture = this.textures.get(i);
/* 112 */             resourceTexture = triangleMesh.getNormalMap();
/* 113 */             setTexture = false;
/*     */           } 
/*     */           
/* 116 */           if (currentTexture == this.textures.get(i)) {
/*     */ 
/*     */             
/* 119 */             if (resultMaterial == null) {
/*     */               
/* 121 */               resultMaterial = triangleMesh.getMaterialInstance();
/* 122 */               resultMaterialDeferred = triangleMesh.getMaterialDeferredInstance();
/* 123 */               resultMaterialSolid = triangleMesh.getMaterialSolidInstance();
/* 124 */               resultMaterialRare = triangleMesh.getMaterialRareInstance();
/* 125 */               resultMaterialReflection = triangleMesh.getMaterialReflectionInstance();
/*     */               
/* 127 */               resultColladaMaterial = triangleMesh.getColladaMaterial();
/*     */             } 
/*     */             
/* 130 */             if (bones == null) {
/* 131 */               bones = triangleMesh.getBones();
/*     */             }
/* 133 */             if (!triangleMesh.isSlimmed() && triangleMesh
/* 134 */               .getOriginalVertexBuffer() != null && (
/* 135 */               !triangleMesh.hasNormalBuffer() || triangleMesh.getOriginalNormalBuffer() != null) && triangleMesh
/* 136 */               .getBones() == bones)
/*     */             
/*     */             { 
/* 139 */               triangleMesh.optimize();
/*     */               
/* 141 */               if (vertexBufferSize + triangleMesh.getVertexCount() > 65535) {
/*     */                 break;
/*     */               }
/* 144 */               vertexBufferSize += triangleMesh.getVertexCount();
/*     */               
/* 146 */               if (triangleMesh.hasWeightBuffer())
/* 147 */                 hasWeightBuffer = true; 
/* 148 */               if (triangleMesh.hasNormalBuffer())
/* 149 */                 hasNormalBuffer = true; 
/* 150 */               if (triangleMesh.hasColorBuffer())
/* 151 */                 hasColorBuffer = true; 
/* 152 */               if (triangleMesh.getNumTextureCoords(0) > numTextureCoords0)
/* 153 */                 numTextureCoords0 = triangleMesh.getNumTextureCoords(0); 
/* 154 */               if (triangleMesh.getNumTextureCoords(1) > numTextureCoords1) {
/* 155 */                 numTextureCoords1 = triangleMesh.getNumTextureCoords(1);
/*     */               }
/* 157 */               if (triangleMesh.getIndexBuffer() != null) {
/* 158 */                 indexBufferSize += triangleMesh.getIndexCount();
/*     */               } else {
/* 160 */                 indexBufferSize += triangleMesh.getVertexCount();
/*     */               } 
/* 162 */               currentMeshes.add(triangleMesh);
/* 163 */               currentMatrices.add(this.matrices.get(i));
/*     */               
/* 165 */               this.meshes.set(i, null); } 
/*     */           } 
/*     */         } 
/* 168 */       }  if (currentMeshes.size() == 0) {
/*     */         continue;
/*     */       }
/*     */       
/* 172 */       FloatBuffer resultVertextBuffer = BufferUtil.newFloatBuffer(vertexBufferSize * 3);
/* 173 */       FloatBuffer resultWeightBuffer = hasWeightBuffer ? BufferUtil.newFloatBuffer(vertexBufferSize * 4) : null;
/* 174 */       FloatBuffer resultNormalBuffer = hasNormalBuffer ? BufferUtil.newFloatBuffer(vertexBufferSize * 3) : null;
/* 175 */       FloatBuffer resultColorBuffer = hasColorBuffer ? BufferUtil.newFloatBuffer(vertexBufferSize * 3) : null;
/* 176 */       ShortBuffer resultBoneBuffer = hasWeightBuffer ? BufferUtil.newShortBuffer(vertexBufferSize * 4) : null;
/* 177 */       FloatBuffer resultTextureBuffer0 = (numTextureCoords0 > 0) ? BufferUtil.newFloatBuffer(vertexBufferSize * numTextureCoords0) : null;
/* 178 */       FloatBuffer resultTextureBuffer1 = (numTextureCoords1 > 0) ? BufferUtil.newFloatBuffer(vertexBufferSize * numTextureCoords1) : null;
/*     */       
/* 180 */       IntBuffer resultIndexBuffer = BufferUtil.newIntBuffer(indexBufferSize);
/*     */       
/* 182 */       int vertexCount = 0;
/* 183 */       int indexCount = 0;
/*     */       
/* 185 */       Vector3f trn = new Vector3f();
/*     */       
/* 187 */       for (int j = 0; j < currentMeshes.size(); j++) {
/*     */         
/* 189 */         TriangleMesh triangleMesh = currentMeshes.get(j);
/* 190 */         Matrix matrix = currentMatrices.get(j);
/*     */         
/* 192 */         int thisVertexCount = triangleMesh.getVertexCount();
/* 193 */         if (vertexCount + thisVertexCount > vertexBufferSize) {
/* 194 */           throw GameCrashedException.forCrash("Triangle mesh bake failure, vertex count overflow");
/*     */         }
/*     */ 
/*     */         
/* 198 */         if (triangleMesh.getIndexBuffer() != null) {
/*     */           
/* 200 */           int thisIndexCount = triangleMesh.getIndexCount();
/* 201 */           IntBuffer meshIndexBuffer = triangleMesh.getIndexBuffer();
/* 202 */           meshIndexBuffer.rewind();
/*     */           
/* 204 */           int in = 0;
/* 205 */           for (int iin = 0; iin < thisIndexCount; iin++) {
/* 206 */             resultIndexBuffer.put(vertexCount + meshIndexBuffer.get(in++));
/*     */           }
/* 208 */           indexCount += thisIndexCount;
/*     */         }
/*     */         else {
/*     */           
/* 212 */           for (int iv = 0; iv < thisVertexCount; iv++)
/* 213 */             resultIndexBuffer.put(vertexCount + iv); 
/* 214 */           indexCount += thisVertexCount;
/*     */         } 
/*     */ 
/*     */         
/* 218 */         resultVertextBuffer.position(vertexCount * 3); int v;
/* 219 */         for (v = 0; v < thisVertexCount; v++) {
/*     */           
/* 221 */           trn.x = triangleMesh.getOriginalVertexBuffer()[v * 3];
/* 222 */           trn.y = triangleMesh.getOriginalVertexBuffer()[v * 3 + 1];
/* 223 */           trn.z = triangleMesh.getOriginalVertexBuffer()[v * 3 + 2];
/*     */           
/* 225 */           if (matrix != null) {
/* 226 */             matrix.transformInPlace(trn);
/*     */           }
/* 228 */           resultVertextBuffer.put(trn.x);
/* 229 */           resultVertextBuffer.put(trn.y);
/* 230 */           resultVertextBuffer.put(trn.z);
/*     */           
/* 232 */           minX = Math.min(trn.x, minX);
/* 233 */           minY = Math.min(trn.y, minY);
/* 234 */           minZ = Math.min(trn.z, minZ);
/*     */           
/* 236 */           maxX = Math.max(trn.x, maxX);
/* 237 */           maxY = Math.max(trn.y, maxY);
/* 238 */           maxZ = Math.max(trn.z, maxZ);
/*     */         } 
/*     */ 
/*     */         
/* 242 */         if (resultWeightBuffer != null && triangleMesh.getWeightBuffer() != null) {
/*     */           
/* 244 */           resultWeightBuffer.position(vertexCount * 4);
/* 245 */           triangleMesh.getWeightBuffer().position(0);
/* 246 */           triangleMesh.getWeightBuffer().limit(thisVertexCount * 4);
/* 247 */           resultWeightBuffer.put(triangleMesh.getWeightBuffer());
/*     */         } 
/*     */ 
/*     */         
/* 251 */         if (resultNormalBuffer != null && triangleMesh.getOriginalNormalBuffer() != null)
/*     */         {
/* 253 */           for (v = 0; v < thisVertexCount; v++) {
/*     */             
/* 255 */             trn.x = triangleMesh.getOriginalNormalBuffer()[v * 3];
/* 256 */             trn.y = triangleMesh.getOriginalNormalBuffer()[v * 3 + 1];
/* 257 */             trn.z = triangleMesh.getOriginalNormalBuffer()[v * 3 + 2];
/*     */             
/* 259 */             if (matrix != null) {
/* 260 */               matrix.rotateInPlace(trn);
/*     */             }
/* 262 */             resultNormalBuffer.put(trn.x);
/* 263 */             resultNormalBuffer.put(trn.y);
/* 264 */             resultNormalBuffer.put(trn.z);
/*     */           } 
/*     */         }
/*     */ 
/*     */         
/* 269 */         if (resultColorBuffer != null && triangleMesh.getColorBuffer() != null) {
/*     */           
/* 271 */           resultColorBuffer.position(vertexCount * 3);
/* 272 */           triangleMesh.getColorBuffer().position(0);
/* 273 */           triangleMesh.getColorBuffer().limit(thisVertexCount * 3);
/* 274 */           resultColorBuffer.put(triangleMesh.getColorBuffer());
/*     */         } 
/*     */ 
/*     */         
/* 278 */         if (resultBoneBuffer != null && triangleMesh.getBoneBuffer() != null) {
/*     */           
/* 280 */           resultBoneBuffer.position(vertexCount * 4);
/* 281 */           triangleMesh.getBoneBuffer().position(0);
/* 282 */           triangleMesh.getBoneBuffer().limit(thisVertexCount * 4);
/* 283 */           resultBoneBuffer.put(triangleMesh.getBoneBuffer());
/*     */         } 
/*     */ 
/*     */         
/* 287 */         if (resultTextureBuffer0 != null && triangleMesh.getTextureCoordBuffer(0) != null) {
/*     */           
/* 289 */           resultTextureBuffer0.position(vertexCount * numTextureCoords0);
/* 290 */           triangleMesh.getTextureCoordBuffer(0).position(0);
/* 291 */           triangleMesh.getTextureCoordBuffer(0).limit(thisVertexCount * numTextureCoords0);
/* 292 */           resultTextureBuffer0.put(triangleMesh.getTextureCoordBuffer(0));
/*     */         } 
/*     */ 
/*     */         
/* 296 */         if (resultTextureBuffer1 != null && triangleMesh.getTextureCoordBuffer(1) != null) {
/*     */           
/* 298 */           resultTextureBuffer1.position(vertexCount * numTextureCoords1);
/* 299 */           triangleMesh.getTextureCoordBuffer(1).position(0);
/* 300 */           triangleMesh.getTextureCoordBuffer(1).limit(thisVertexCount * numTextureCoords1);
/* 301 */           resultTextureBuffer1.put(triangleMesh.getTextureCoordBuffer(1));
/*     */         } 
/*     */         
/* 304 */         vertexCount += thisVertexCount;
/*     */       } 
/*     */       
/* 307 */       if (vertexCount != vertexBufferSize) {
/* 308 */         throw GameCrashedException.forCrash("Triangle mesh bake failure, vertex count mismatch");
/*     */       }
/* 310 */       if (vertexCount == 0) {
/*     */         return;
/*     */       }
/*     */ 
/*     */       
/* 315 */       float midX = minX + (maxX - minX) / 2.0F;
/* 316 */       float midY = minY + (maxY - minY) / 2.0F;
/* 317 */       float midZ = minZ + (maxZ - minZ) / 2.0F;
/*     */       
/* 319 */       VertexBuffer vbo = VertexBuffer.create(VertexBuffer.Usage.STRUCTURE, vertexCount, true, hasWeightBuffer, hasNormalBuffer, hasColorBuffer, hasWeightBuffer, numTextureCoords0, numTextureCoords1, false, true);
/* 320 */       IndexBuffer ibo = IndexBuffer.create(indexCount, false, true);
/*     */       
/* 322 */       FloatBuffer vboBuffer = vbo.lock();
/* 323 */       for (int ivert = 0; ivert < vertexCount; ivert++) {
/*     */         
/* 325 */         vboBuffer.put(resultVertextBuffer.get(ivert * 3) - midX);
/* 326 */         vboBuffer.put(resultVertextBuffer.get(ivert * 3 + 1) - midY);
/* 327 */         vboBuffer.put(resultVertextBuffer.get(ivert * 3 + 2) - midZ);
/* 328 */         if (hasWeightBuffer && resultWeightBuffer != null) {
/*     */           
/* 330 */           vboBuffer.put(resultWeightBuffer.get(ivert * 4));
/* 331 */           vboBuffer.put(resultWeightBuffer.get(ivert * 4 + 1));
/* 332 */           vboBuffer.put(resultWeightBuffer.get(ivert * 4 + 2));
/* 333 */           vboBuffer.put(resultWeightBuffer.get(ivert * 4 + 3));
/*     */         } 
/* 335 */         if (hasNormalBuffer && resultNormalBuffer != null) {
/*     */           
/* 337 */           vboBuffer.put(resultNormalBuffer.get(ivert * 3));
/* 338 */           vboBuffer.put(resultNormalBuffer.get(ivert * 3 + 1));
/* 339 */           vboBuffer.put(resultNormalBuffer.get(ivert * 3 + 2));
/*     */         } 
/* 341 */         if (hasColorBuffer && resultColorBuffer != null) {
/*     */           
/* 343 */           vboBuffer.put(resultColorBuffer.get(ivert * 3));
/* 344 */           vboBuffer.put(resultColorBuffer.get(ivert * 3 + 1));
/* 345 */           vboBuffer.put(resultColorBuffer.get(ivert * 3 + 2));
/*     */         } 
/* 347 */         if (hasWeightBuffer && resultBoneBuffer != null) {
/*     */           
/* 349 */           vboBuffer.put(resultBoneBuffer.get(ivert * 4));
/* 350 */           vboBuffer.put(resultBoneBuffer.get(ivert * 4 + 1));
/* 351 */           vboBuffer.put(resultBoneBuffer.get(ivert * 4 + 2));
/* 352 */           vboBuffer.put(resultBoneBuffer.get(ivert * 4 + 3));
/*     */         } 
/* 354 */         if (numTextureCoords0 > 0 && resultTextureBuffer0 != null)
/*     */         {
/* 356 */           for (int ic = 0; ic < numTextureCoords0; ic++)
/* 357 */             vboBuffer.put(resultTextureBuffer0.get(ivert * numTextureCoords0 + ic)); 
/*     */         }
/* 359 */         if (numTextureCoords1 > 0 && resultTextureBuffer1 != null)
/*     */         {
/* 361 */           for (int ic = 0; ic < numTextureCoords1; ic++)
/* 362 */             vboBuffer.put(resultTextureBuffer1.get(ivert * numTextureCoords1 + ic)); 
/*     */         }
/*     */       } 
/* 365 */       vbo.unlock();
/*     */       
/* 367 */       IntBuffer iboBuffer = ibo.lock();
/* 368 */       resultIndexBuffer.clear();
/* 369 */       resultIndexBuffer.limit(indexCount);
/* 370 */       iboBuffer.put(resultIndexBuffer);
/* 371 */       ibo.unlock();
/*     */       
/* 373 */       Mesh mesh = new Mesh(this.world);
/*     */       
/* 375 */       mesh.setVertexBuffer(vbo);
/* 376 */       mesh.setIndexBuffer(ibo);
/* 377 */       mesh.setMaterial((resultMaterial != null) ? resultMaterial
/* 378 */           .getMaterial() : null, (resultMaterialDeferred != null) ? resultMaterialDeferred
/* 379 */           .getMaterial() : null, (resultMaterialSolid != null) ? resultMaterialSolid
/* 380 */           .getMaterial() : null, (resultMaterialRare != null) ? resultMaterialRare
/* 381 */           .getMaterial() : null, (resultMaterialReflection != null) ? resultMaterialReflection
/* 382 */           .getMaterial() : null);
/*     */       
/* 384 */       mesh.setColladaMaterial(resultColladaMaterial);
/* 385 */       mesh.setTexture(currentTexture);
/* 386 */       mesh.setNormalmap((Texture)resourceTexture);
/* 387 */       mesh.setMatrix(Matrix.createIdentity().setTranslation(midX, midY, midZ));
/*     */       
/* 389 */       mesh.getVolume().set(minX + this.world.getRenderOriginX(), minY, minZ + this.world.getRenderOriginY(), maxX + this.world.getRenderOriginX(), maxY, maxZ + this.world.getRenderOriginY());
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 394 */       this.output.add(mesh);
/*     */       
/* 396 */       vbo.delete();
/* 397 */       ibo.delete();
/*     */       
/* 399 */       BufferUtil.deallocate(resultVertextBuffer);
/* 400 */       if (resultWeightBuffer != null) BufferUtil.deallocate(resultWeightBuffer); 
/* 401 */       if (resultNormalBuffer != null) BufferUtil.deallocate(resultNormalBuffer); 
/* 402 */       if (resultColorBuffer != null) BufferUtil.deallocate(resultColorBuffer); 
/* 403 */       if (resultBoneBuffer != null) BufferUtil.deallocate(resultBoneBuffer); 
/* 404 */       if (resultTextureBuffer0 != null) BufferUtil.deallocate(resultTextureBuffer0); 
/* 405 */       if (resultTextureBuffer1 != null) BufferUtil.deallocate(resultTextureBuffer1);
/*     */       
/* 407 */       BufferUtil.deallocate(resultIndexBuffer);
/*     */     }
/* 409 */     while (currentMeshes.size() > 0);
/*     */ 
/*     */     
/* 412 */     this.meshes.clear();
/* 413 */     this.matrices.clear();
/* 414 */     this.textures.clear();
/* 415 */     this.normalmaps.clear();
/*     */   }
/*     */ 
/*     */   
/*     */   public List<TriangleMesh> getUnmergedMeshes() {
/* 420 */     return this.unmergedMeshes;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void execute(Object arg) {
/* 426 */     bake();
/*     */   }
/*     */   
/*     */   public Collection<? extends Mesh> getOutput() {
/* 430 */     return this.output;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\mesh\MeshBaker.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */