/*      */ package com.wurmonline.client.renderer.model.collada.importer;
/*      */ 
/*      */ import com.wurmonline.client.GameCrashedException;
/*      */ import com.wurmonline.client.options.Options;
/*      */ import com.wurmonline.client.renderer.DualQuaternionBuffer;
/*      */ import com.wurmonline.client.renderer.Material;
/*      */ import com.wurmonline.client.renderer.MaterialInstance;
/*      */ import com.wurmonline.client.renderer.Matrix;
/*      */ import com.wurmonline.client.renderer.ModelRenderMode;
/*      */ import com.wurmonline.client.renderer.backend.IndexBuffer;
/*      */ import com.wurmonline.client.renderer.backend.VertexBuffer;
/*      */ import com.wurmonline.client.renderer.model.collada.animation.Joint;
/*      */ import com.wurmonline.client.renderer.model.collada.material.ColladaMaterial;
/*      */ import com.wurmonline.client.renderer.model.collada.math.Matrix4f;
/*      */ import com.wurmonline.client.renderer.model.collada.math.Quaternion;
/*      */ import com.wurmonline.client.renderer.model.collada.util.BufferUtils;
/*      */ import com.wurmonline.client.renderer.shaders.StateUniformManager;
/*      */ import com.wurmonline.client.resources.textures.ResourceTexture;
/*      */ import com.wurmonline.client.resources.textures.Texture;
/*      */ import com.wurmonline.client.util.BufferUtil;
/*      */ import com.wurmonline.client.util.GLHelper;
/*      */ import com.wurmonline.client.util.SharedFloatBuffer;
/*      */ import com.wurmonline.client.util.SharedIntBuffer;
/*      */ import com.wurmonline.client.util.SharedShortBuffer;
/*      */ import com.wurmonline.math.Vector3f;
/*      */ import java.nio.FloatBuffer;
/*      */ import java.nio.IntBuffer;
/*      */ import java.nio.ShortBuffer;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public final class TriangleMesh
/*      */ {
/*      */   private static boolean DEBUG_MEMORY = false;
/*      */   private String name;
/*      */   private SharedFloatBuffer vertBuffer;
/*      */   private float[] originalVertBuffer;
/*      */   private SharedFloatBuffer normalBuffer;
/*      */   private float[] originalNormalBuffer;
/*      */   private SharedFloatBuffer colorBuffer;
/*      */   private SharedFloatBuffer weightBuffer;
/*      */   private SharedShortBuffer boneBuffer;
/*      */   private SharedFloatBuffer textureBuffer0;
/*      */   private SharedFloatBuffer textureBuffer1;
/*      */   private boolean hasColorBuffer = false;
/*      */   private boolean hasWeightBuffer = false;
/*      */   private boolean hasNormalBuffer = false;
/*   58 */   private int numTexLayer0 = 0;
/*   59 */   private int numTexLayer1 = 0;
/*      */   
/*      */   private ColladaMaterial material;
/*      */   
/*      */   private boolean hasMaterial = false;
/*      */   private SharedIntBuffer indexBuffer;
/*   65 */   private Mode mode = Mode.Triangles;
/*      */   
/*      */   int vertexCount;
/*      */   
/*      */   int indexCount;
/*      */   
/*      */   private Joint[] bones;
/*      */   
/*      */   private Matrix4f bindMatrix;
/*      */   
/*      */   private Matrix4f invertBindMatrix;
/*      */   
/*      */   private boolean identityBindMatrix = true;
/*      */   private Matrix bindMatrixForRender;
/*      */   public boolean shouldRender = true;
/*      */   public boolean enableRender = true;
/*   81 */   private MeshType meshType = MeshType.Normal;
/*   82 */   public LODLevel lodLevel = LODLevel.NONE;
/*      */   
/*   84 */   private IndexBuffer ibo = null;
/*      */   
/*      */   private boolean needUpdateIBO = false;
/*      */   
/*      */   private boolean clonedIBO = false;
/*   89 */   private VertexBuffer vbo = null;
/*      */   
/*      */   private boolean needUpdateVBO = false;
/*      */   private boolean clonedVBO = false;
/*      */   private boolean delayUpdateCloneVBO = false;
/*   94 */   private MaterialInstance materialInstance = null;
/*   95 */   private MaterialInstance materialSolidInstance = null;
/*   96 */   private MaterialInstance materialSolidSimpleInstance = null;
/*   97 */   private MaterialInstance materialRareInstance = null;
/*   98 */   private MaterialInstance materialShadowInstance = null;
/*   99 */   private MaterialInstance materialShadowAlphaTestInstance = null;
/*  100 */   private MaterialInstance materialShadowInstancedInstance = null;
/*      */   
/*  102 */   private MaterialInstance materialDeferredInstance = null;
/*  103 */   private MaterialInstance materialDeferredInstancingInstance = null;
/*  104 */   private MaterialInstance materialDeferredRareInstance = null;
/*      */   
/*  106 */   private MaterialInstance materialReflectionInstance = null;
/*  107 */   private MaterialInstance materialReflectionInstancingInstance = null;
/*      */   private boolean hasGPUSkinning = false;
/*  109 */   private DualQuaternionBuffer boneDQ = null;
/*      */ 
/*      */   
/*      */   private boolean isOptimized = false;
/*      */   
/*      */   private boolean allowSlim = false;
/*      */   
/*      */   private boolean isSlimmed = false;
/*      */   
/*  118 */   private final Vector3f resultVertex = new Vector3f();
/*  119 */   private final Vector3f resultNormal = new Vector3f();
/*  120 */   private final Vector3f calcVertex = new Vector3f();
/*  121 */   private final Vector3f calcNormal = new Vector3f();
/*  122 */   private final Matrix4f skinningMatrix = new Matrix4f();
/*      */   
/*  124 */   private Object lockIBO = new Object();
/*  125 */   private Object lockVBO = new Object();
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  130 */   private ResourceTexture overridedTexture = null;
/*  131 */   private Texture maskTexture = null;
/*  132 */   private ResourceTexture normalMap = null;
/*      */   
/*      */   private boolean masked = false;
/*      */   
/*      */   public enum MeshType
/*      */   {
/*  138 */     NoRender,
/*  139 */     PickingBox,
/*  140 */     BoundingBox,
/*  141 */     SubMesh,
/*  142 */     Normal,
/*  143 */     Collision;
/*      */   }
/*      */   
/*      */   public enum LODLevel
/*      */   {
/*  148 */     NONE,
/*  149 */     LOD1,
/*  150 */     LOD2,
/*  151 */     LOD3;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   enum Mode
/*      */   {
/*  159 */     Triangles,
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  164 */     Strip,
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  169 */     Fan;
/*      */   }
/*      */ 
/*      */   
/*      */   public TriangleMesh() {
/*  174 */     this.bindMatrix = new Matrix4f();
/*  175 */     this.invertBindMatrix = new Matrix4f();
/*  176 */     this.shouldRender = true;
/*  177 */     this.hasGPUSkinning = false;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public TriangleMesh(String name) {
/*  187 */     this.name = name;
/*  188 */     this.bindMatrix = new Matrix4f();
/*  189 */     this.invertBindMatrix = new Matrix4f();
/*  190 */     this.shouldRender = true;
/*      */     
/*  192 */     this.lodLevel = LODLevel.NONE;
/*      */     
/*  194 */     if (name.toLowerCase().contains("pickingbox")) {
/*      */       
/*  196 */       this.meshType = MeshType.PickingBox;
/*      */     }
/*  198 */     else if (name.toLowerCase().contains("boundingbox")) {
/*      */       
/*  200 */       this.meshType = MeshType.BoundingBox;
/*      */     }
/*  202 */     else if (name.toLowerCase().contains("submesh")) {
/*      */       
/*  204 */       this.meshType = MeshType.SubMesh;
/*      */     }
/*  206 */     else if (name.toLowerCase().contains("collisionmesh")) {
/*      */       
/*  208 */       this.meshType = MeshType.Collision;
/*      */     }
/*  210 */     else if (name.toLowerCase().contains("lod1")) {
/*      */       
/*  212 */       this.meshType = MeshType.Normal;
/*  213 */       this.lodLevel = LODLevel.LOD1;
/*      */     }
/*  215 */     else if (name.toLowerCase().contains("lod2")) {
/*      */       
/*  217 */       this.meshType = MeshType.Normal;
/*  218 */       this.lodLevel = LODLevel.LOD2;
/*      */     }
/*  220 */     else if (name.toLowerCase().contains("lod3")) {
/*      */       
/*  222 */       this.meshType = MeshType.Normal;
/*  223 */       this.lodLevel = LODLevel.LOD3;
/*      */     }
/*      */     else {
/*      */       
/*  227 */       this.meshType = MeshType.Normal;
/*      */     } 
/*      */     
/*  230 */     this.hasGPUSkinning = false;
/*      */     
/*  232 */     if (DEBUG_MEMORY) {
/*  233 */       System.out.println("Created triangle mesh: " + name);
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public TriangleMesh(TriangleMesh orig) {
/*  244 */     this.name = orig.name;
/*      */ 
/*      */     
/*  247 */     this.vertBuffer = orig.vertBuffer;
/*  248 */     if (this.vertBuffer != null) {
/*  249 */       this.vertBuffer.reference();
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  256 */     this.normalBuffer = orig.normalBuffer;
/*  257 */     if (this.normalBuffer != null) {
/*  258 */       this.normalBuffer.reference();
/*      */     }
/*  260 */     this.weightBuffer = orig.weightBuffer;
/*  261 */     if (this.weightBuffer != null) {
/*  262 */       this.weightBuffer.reference();
/*      */     }
/*  264 */     this.boneBuffer = orig.boneBuffer;
/*  265 */     if (this.boneBuffer != null) {
/*  266 */       this.boneBuffer.reference();
/*      */     }
/*  268 */     this.textureBuffer0 = orig.textureBuffer0;
/*  269 */     if (this.textureBuffer0 != null) {
/*  270 */       this.textureBuffer0.reference();
/*      */     }
/*  272 */     this.textureBuffer1 = orig.textureBuffer1;
/*  273 */     if (this.textureBuffer1 != null) {
/*  274 */       this.textureBuffer1.reference();
/*      */     }
/*  276 */     this.hasWeightBuffer = orig.hasWeightBuffer;
/*  277 */     this.hasColorBuffer = false;
/*  278 */     this.hasNormalBuffer = orig.hasNormalBuffer;
/*  279 */     this.numTexLayer0 = orig.numTexLayer0;
/*  280 */     this.numTexLayer1 = orig.numTexLayer1;
/*      */     
/*  282 */     this.indexBuffer = orig.indexBuffer;
/*  283 */     if (this.indexBuffer != null) {
/*  284 */       this.indexBuffer.reference();
/*      */     }
/*      */     
/*  287 */     this.originalVertBuffer = orig.originalVertBuffer;
/*  288 */     this.originalNormalBuffer = orig.originalNormalBuffer;
/*      */     
/*  290 */     this.mode = orig.mode;
/*      */     
/*  292 */     this.bones = orig.bones;
/*      */     
/*  294 */     this.bindMatrix = new Matrix4f(orig.bindMatrix);
/*  295 */     this.invertBindMatrix = new Matrix4f(orig.invertBindMatrix);
/*  296 */     this.identityBindMatrix = orig.identityBindMatrix;
/*  297 */     if (!this.identityBindMatrix) {
/*  298 */       this.bindMatrixForRender = (new Matrix()).set(orig.bindMatrixForRender);
/*      */     }
/*  300 */     this.shouldRender = true;
/*      */     
/*  302 */     this.meshType = orig.meshType;
/*  303 */     this.lodLevel = orig.lodLevel;
/*      */     
/*  305 */     this.vertexCount = orig.vertexCount;
/*  306 */     this.indexCount = orig.indexCount;
/*      */     
/*  308 */     this.vbo = orig.vbo;
/*  309 */     this.ibo = orig.ibo;
/*      */     
/*  311 */     if (this.vbo != null) {
/*      */       
/*  313 */       this.vbo.reference();
/*  314 */       this.clonedVBO = true;
/*      */     } 
/*  316 */     if (this.ibo != null) {
/*      */       
/*  318 */       this.ibo.reference();
/*  319 */       this.clonedIBO = true;
/*      */     } 
/*      */     
/*  322 */     this.allowSlim = orig.allowSlim;
/*  323 */     this.isSlimmed = orig.isSlimmed;
/*  324 */     this.isOptimized = orig.isOptimized;
/*      */     
/*  326 */     if (this.isSlimmed) {
/*      */       
/*  328 */       this.needUpdateVBO = false;
/*  329 */       this.needUpdateIBO = false;
/*      */     }
/*      */     else {
/*      */       
/*  333 */       this.needUpdateVBO = orig.needUpdateVBO;
/*  334 */       this.needUpdateIBO = orig.needUpdateIBO;
/*      */     } 
/*      */     
/*  337 */     if (orig.material != null) {
/*  338 */       this.material = new ColladaMaterial(orig.material);
/*      */     }
/*  340 */     this.hasMaterial = orig.hasMaterial;
/*      */     
/*  342 */     if (orig.materialInstance != null) {
/*      */       
/*  344 */       this.materialInstance = orig.materialInstance.duplicate();
/*  345 */       this.hasGPUSkinning = this.materialInstance.hasGPUSkinning();
/*      */     } 
/*      */     
/*  348 */     if (orig.materialDeferredInstance != null)
/*      */     {
/*  350 */       this.materialDeferredInstance = orig.materialDeferredInstance.duplicate();
/*      */     }
/*      */     
/*  353 */     if (orig.materialDeferredInstancingInstance != null)
/*      */     {
/*  355 */       this.materialDeferredInstancingInstance = orig.materialDeferredInstancingInstance.duplicate();
/*      */     }
/*      */     
/*  358 */     if (orig.materialDeferredRareInstance != null)
/*      */     {
/*  360 */       this.materialDeferredRareInstance = orig.materialDeferredRareInstance.duplicate();
/*      */     }
/*      */     
/*  363 */     if (orig.materialSolidInstance != null)
/*      */     {
/*  365 */       this.materialSolidInstance = orig.materialSolidInstance.duplicate();
/*      */     }
/*      */     
/*  368 */     if (orig.materialSolidSimpleInstance != null)
/*      */     {
/*  370 */       this.materialSolidSimpleInstance = orig.materialSolidSimpleInstance.duplicate();
/*      */     }
/*      */     
/*  373 */     if (orig.materialRareInstance != null)
/*      */     {
/*  375 */       this.materialRareInstance = orig.materialRareInstance.duplicate();
/*      */     }
/*      */     
/*  378 */     if (orig.materialShadowInstance != null)
/*      */     {
/*  380 */       this.materialShadowInstance = orig.materialShadowInstance.duplicate();
/*      */     }
/*      */     
/*  383 */     if (orig.materialShadowAlphaTestInstance != null)
/*      */     {
/*  385 */       this.materialShadowAlphaTestInstance = orig.materialShadowAlphaTestInstance.duplicate();
/*      */     }
/*      */     
/*  388 */     if (orig.materialShadowInstancedInstance != null)
/*      */     {
/*  390 */       this.materialShadowInstancedInstance = orig.materialShadowInstancedInstance.duplicate();
/*      */     }
/*      */     
/*  393 */     if (orig.materialReflectionInstance != null)
/*      */     {
/*  395 */       this.materialReflectionInstance = orig.materialReflectionInstance.duplicate();
/*      */     }
/*      */     
/*  398 */     if (orig.materialReflectionInstancingInstance != null)
/*      */     {
/*  400 */       this.materialReflectionInstancingInstance = orig.materialReflectionInstancingInstance.duplicate();
/*      */     }
/*  402 */     this.masked = orig.masked;
/*      */     
/*  404 */     this.maskTexture = orig.maskTexture;
/*  405 */     if (hasGPUSkinning()) {
/*  406 */       updateBoneBuffers();
/*      */     }
/*  408 */     if (DEBUG_MEMORY) {
/*  409 */       System.out.println("Cloned triangle mesh: " + this.name);
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public IntBuffer getIndexBuffer() {
/*  424 */     return (this.indexBuffer != null) ? this.indexBuffer.buffer : null;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setIndexBuffer(IntBuffer indices) {
/*  429 */     if (this.indexBuffer != null && this.indexBuffer.buffer == indices) {
/*      */       return;
/*      */     }
/*  432 */     if (this.isSlimmed)
/*  433 */       throw GameCrashedException.forFailure("TriangleMesh setIndexBuffer when already slimmed"); 
/*  434 */     if (this.isOptimized) {
/*  435 */       throw GameCrashedException.forFailure("TriangleMesh setIndexBuffer when already optimized");
/*      */     }
/*  437 */     if (this.indexBuffer != null) {
/*      */       
/*  439 */       if (this.indexBuffer.buffer != null)
/*  440 */         BufferUtil.deallocate(this.indexBuffer.buffer); 
/*  441 */       this.indexBuffer.buffer = indices;
/*      */     }
/*      */     else {
/*      */       
/*  445 */       this.indexBuffer = new SharedIntBuffer(indices);
/*      */     } 
/*      */     
/*  448 */     this.indexCount = (indices != null) ? indices.capacity() : 0;
/*      */     
/*  450 */     if (this.indexCount % 3 != 0) {
/*  451 */       throw GameCrashedException.forFailure("TriangleMesh setIndexBuffer with capacity not a multiple of three");
/*      */     }
/*  453 */     freeIBO();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int getTriangleCount() {
/*  461 */     if (this.vertexCount <= 0) {
/*  462 */       return 0;
/*      */     }
/*  464 */     switch (this.mode) {
/*      */       
/*      */       case Triangles:
/*  467 */         return this.indexCount / 3;
/*      */       case Strip:
/*      */       case Fan:
/*  470 */         return this.indexCount - 2;
/*      */     } 
/*      */ 
/*      */     
/*  474 */     return 0;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setAllowSlim(boolean allow) {
/*  479 */     this.allowSlim = false;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public synchronized void freeVertexBuffers() {
/*  487 */     if (this.vertBuffer != null) this.vertBuffer.release(); 
/*  488 */     if (this.normalBuffer != null) this.normalBuffer.release(); 
/*  489 */     if (this.colorBuffer != null) this.colorBuffer.release(); 
/*  490 */     if (this.weightBuffer != null) this.weightBuffer.release(); 
/*  491 */     if (this.boneBuffer != null) this.boneBuffer.release(); 
/*  492 */     if (this.textureBuffer0 != null) this.textureBuffer0.release(); 
/*  493 */     if (this.textureBuffer1 != null) this.textureBuffer1.release(); 
/*  494 */     this.vertBuffer = null;
/*  495 */     this.normalBuffer = null;
/*  496 */     this.colorBuffer = null;
/*  497 */     this.weightBuffer = null;
/*  498 */     this.boneBuffer = null;
/*  499 */     this.textureBuffer0 = null;
/*  500 */     this.textureBuffer1 = null;
/*      */     
/*  502 */     this.originalVertBuffer = null;
/*  503 */     this.originalNormalBuffer = null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public synchronized void freeIndexBuffers() {
/*  511 */     if (this.indexBuffer != null)
/*  512 */       this.indexBuffer.release(); 
/*  513 */     this.indexBuffer = null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void slim() {
/*  521 */     if (this.isSlimmed)
/*      */       return; 
/*  523 */     if (this.allowSlim && !this.needUpdateIBO && this.ibo != null && this.ibo
/*  524 */       .canRender() && !this.needUpdateVBO && this.vbo != null && this.vbo
/*  525 */       .canRender()) {
/*      */       
/*  527 */       freeVertexBuffers();
/*  528 */       freeIndexBuffers();
/*      */       
/*  530 */       this.isSlimmed = true;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void destroy() {
/*  539 */     freeIndexBuffers();
/*  540 */     freeVertexBuffers();
/*      */     
/*  542 */     this.bones = null;
/*      */     
/*  544 */     freeVBO();
/*  545 */     freeIBO();
/*      */     
/*  547 */     if (this.materialInstance != null)
/*  548 */       this.materialInstance.destroy(); 
/*  549 */     this.materialInstance = null;
/*      */     
/*  551 */     if (this.materialSolidInstance != null)
/*  552 */       this.materialSolidInstance.destroy(); 
/*  553 */     this.materialSolidInstance = null;
/*      */     
/*  555 */     if (this.materialRareInstance != null)
/*  556 */       this.materialRareInstance.destroy(); 
/*  557 */     this.materialRareInstance = null;
/*      */     
/*  559 */     if (this.materialShadowInstance != null)
/*  560 */       this.materialShadowInstance.destroy(); 
/*  561 */     this.materialShadowInstance = null;
/*      */     
/*  563 */     if (this.materialShadowAlphaTestInstance != null)
/*  564 */       this.materialShadowAlphaTestInstance.destroy(); 
/*  565 */     this.materialShadowAlphaTestInstance = null;
/*      */     
/*  567 */     if (this.boneDQ != null)
/*  568 */       this.boneDQ.destroy(); 
/*  569 */     this.boneDQ = null;
/*      */     
/*  571 */     if (DEBUG_MEMORY) {
/*  572 */       System.out.println("Destroyed triangle mesh: " + this.name);
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public void finalize() throws Throwable {
/*  578 */     destroy();
/*  579 */     super.finalize();
/*      */   }
/*      */ 
/*      */   
/*      */   public final boolean isOptimized() {
/*  584 */     return this.isOptimized;
/*      */   }
/*      */ 
/*      */   
/*      */   public final boolean isSlimmed() {
/*  589 */     return this.isSlimmed;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setBones(Joint[] bones) {
/*  594 */     this.bones = bones;
/*      */     
/*  596 */     if (this.boneDQ != null)
/*  597 */       this.boneDQ.destroy(); 
/*  598 */     this.boneDQ = null;
/*      */     
/*  600 */     if (hasGPUSkinning()) {
/*  601 */       updateBoneBuffers();
/*      */     }
/*      */   }
/*      */   
/*      */   public final Joint[] getBones() {
/*  606 */     return this.bones;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void getTriangle(int index, int[] storage) {
/*  620 */     if (this.isSlimmed) {
/*  621 */       throw GameCrashedException.forFailure("Trying to getTriangle from slimmed TriangleMesh");
/*      */     }
/*  623 */     if (getIndexBuffer() == null)
/*      */       return; 
/*  625 */     if (index < getTriangleCount() && storage.length >= 3) {
/*      */       
/*  627 */       IntBuffer indices = getIndexBuffer();
/*  628 */       storage[0] = indices.get(getVertexIndex(index, 0));
/*  629 */       storage[1] = indices.get(getVertexIndex(index, 1));
/*  630 */       storage[2] = indices.get(getVertexIndex(index, 2));
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void getTriangle(int i, Vector3f[] vertices) {
/*  643 */     if (this.isSlimmed) {
/*  644 */       throw GameCrashedException.forFailure("Trying to getTriangle from slimmed TriangleMesh");
/*      */     }
/*  646 */     if (getVertexBuffer() == null || getIndexBuffer() == null)
/*      */       return; 
/*  648 */     if (vertices == null)
/*      */     {
/*  650 */       vertices = new Vector3f[3];
/*      */     }
/*  652 */     if (i < getTriangleCount() && i >= 0)
/*      */     {
/*  654 */       for (int x = 0; x < 3; x++) {
/*      */         
/*  656 */         if (vertices[x] == null)
/*      */         {
/*  658 */           vertices[x] = new Vector3f();
/*      */         }
/*      */         
/*  661 */         BufferUtils.populateFromBuffer(vertices[x], getVertexBuffer(), getIndexBuffer().get(getVertexIndex(i, x)));
/*      */       } 
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Vector3f[] getMeshAsTrianglesVertices(Vector3f[] verts) {
/*  675 */     if (this.isSlimmed) {
/*  676 */       throw GameCrashedException.forFailure("Trying to getMeshAsTrianglesVertices from slimmed TriangleMesh");
/*      */     }
/*  678 */     if (getVertexBuffer() == null || getIndexBuffer() == null) {
/*  679 */       return null;
/*      */     }
/*  681 */     int maxCount = getTriangleCount() * 3;
/*  682 */     if (verts == null || verts.length != maxCount)
/*  683 */       verts = new Vector3f[maxCount]; 
/*  684 */     getIndexBuffer().rewind();
/*      */     
/*  686 */     for (int i = 0; i < maxCount; i++) {
/*      */       
/*  688 */       if (verts[i] == null)
/*  689 */         verts[i] = new Vector3f(); 
/*  690 */       int index = getVertexIndex(i / 3, i % 3);
/*  691 */       BufferUtils.populateFromBuffer(verts[i], getVertexBuffer(), getIndexBuffer().get(index));
/*      */     } 
/*  693 */     return verts;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   protected int getVertexIndex(int triangle, int point) {
/*  699 */     int i = triangle * 3 + point;
/*  700 */     switch (this.mode)
/*      */     
/*      */     { case Triangles:
/*  703 */         index = i;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  722 */         return index;case Strip: index = i / 3 + i % 3; return index;case Fan: if (i % 3 == 0) { index = 0; } else { index = i % 3; index = (i - index) / 3 + index; }  return index; }  int index = 0; return index;
/*      */   }
/*      */ 
/*      */   
/*      */   private void uploadDataToVBO(FloatBuffer target) {
/*  727 */     if (this.isSlimmed) {
/*  728 */       throw GameCrashedException.forFailure("Upload TriangleMesh VBO when already slimmed");
/*      */     }
/*  730 */     int numVerts = this.vertexCount;
/*      */     
/*  732 */     synchronized (this.vertBuffer) {
/*  733 */       FloatBuffer vertBufferReal = this.vertBuffer.buffer;
/*  734 */       FloatBuffer weightBufferReal = (this.weightBuffer != null) ? this.weightBuffer.buffer : null;
/*  735 */       FloatBuffer normalBufferReal = (this.normalBuffer != null) ? this.normalBuffer.buffer : null;
/*  736 */       FloatBuffer colorBufferReal = (this.colorBuffer != null) ? this.colorBuffer.buffer : null;
/*  737 */       ShortBuffer boneBufferReal = (this.boneBuffer != null) ? this.boneBuffer.buffer : null;
/*  738 */       FloatBuffer textureBuffer0Real = (this.textureBuffer0 != null) ? this.textureBuffer0.buffer : null;
/*  739 */       FloatBuffer textureBuffer1Real = (this.textureBuffer1 != null) ? this.textureBuffer1.buffer : null;
/*      */ 
/*      */       
/*  742 */       for (int ivert = 0; ivert < numVerts; ivert++) {
/*      */         
/*  744 */         target.put(vertBufferReal.get(ivert * 3));
/*  745 */         target.put(vertBufferReal.get(ivert * 3 + 1));
/*  746 */         target.put(vertBufferReal.get(ivert * 3 + 2));
/*  747 */         if (this.hasWeightBuffer && this.hasGPUSkinning && weightBufferReal != null) {
/*      */           
/*  749 */           target.put(weightBufferReal.get(ivert * 4));
/*  750 */           target.put(weightBufferReal.get(ivert * 4 + 1));
/*  751 */           target.put(weightBufferReal.get(ivert * 4 + 2));
/*  752 */           target.put(weightBufferReal.get(ivert * 4 + 3));
/*      */         } 
/*  754 */         if (this.hasNormalBuffer && normalBufferReal != null) {
/*      */           
/*  756 */           target.put(normalBufferReal.get(ivert * 3));
/*  757 */           target.put(normalBufferReal.get(ivert * 3 + 1));
/*  758 */           target.put(normalBufferReal.get(ivert * 3 + 2));
/*      */         } 
/*  760 */         if (this.hasColorBuffer && colorBufferReal != null) {
/*      */           
/*  762 */           target.put(colorBufferReal.get(ivert * 3));
/*  763 */           target.put(colorBufferReal.get(ivert * 3 + 1));
/*  764 */           target.put(colorBufferReal.get(ivert * 3 + 2));
/*      */         } 
/*  766 */         if (this.hasWeightBuffer && this.hasGPUSkinning && boneBufferReal != null) {
/*      */           
/*  768 */           target.put(boneBufferReal.get(ivert * 4));
/*  769 */           target.put(boneBufferReal.get(ivert * 4 + 1));
/*  770 */           target.put(boneBufferReal.get(ivert * 4 + 2));
/*  771 */           target.put(boneBufferReal.get(ivert * 4 + 3));
/*      */         } 
/*  773 */         if (this.numTexLayer0 > 0 && textureBuffer0Real != null)
/*      */         {
/*  775 */           for (int ic = 0; ic < this.numTexLayer0; ic++)
/*  776 */             target.put(textureBuffer0Real.get(ivert * this.numTexLayer0 + ic)); 
/*      */         }
/*  778 */         if (this.numTexLayer1 > 0 && textureBuffer1Real != null)
/*      */         {
/*  780 */           for (int ic = 0; ic < this.numTexLayer1; ic++) {
/*  781 */             target.put(textureBuffer1Real.get(ivert * this.numTexLayer1 + ic));
/*      */           }
/*      */         }
/*      */       } 
/*      */     } 
/*  786 */     this.needUpdateVBO = false;
/*      */   }
/*      */ 
/*      */   
/*      */   public VertexBuffer getVBO(boolean force) {
/*  791 */     if (this.delayUpdateCloneVBO) {
/*      */       
/*  793 */       this.delayUpdateCloneVBO = false;
/*  794 */       if (this.clonedVBO) {
/*  795 */         freeVBO();
/*      */       } else {
/*  797 */         updateVBO();
/*      */       } 
/*      */     } 
/*  800 */     if (this.vbo != null) {
/*      */       
/*  802 */       if (this.needUpdateVBO) synchronized (this.lockVBO) { if (this.needUpdateVBO) {
/*      */             
/*  804 */             FloatBuffer vbuffer = this.vbo.lock();
/*  805 */             uploadDataToVBO(vbuffer);
/*  806 */             this.vbo.unlock();
/*      */           }  }
/*  808 */           return this.vbo;
/*      */     } 
/*      */     
/*  811 */     synchronized (this.lockVBO) {
/*      */       
/*  813 */       if (!this.shouldRender && !force) {
/*  814 */         return null;
/*      */       }
/*  816 */       if (this.vertexCount == 0) {
/*  817 */         return null;
/*      */       }
/*  819 */       if (this.meshType != MeshType.Normal && this.meshType != MeshType.SubMesh) {
/*  820 */         return null;
/*      */       }
/*  822 */       this.shouldRender = false;
/*      */       
/*  824 */       int numVerts = this.vertexCount;
/*      */       
/*  826 */       VertexBuffer newvbo = VertexBuffer.create(VertexBuffer.Usage.MODEL, numVerts, true, (this.hasWeightBuffer && this.hasGPUSkinning), this.hasNormalBuffer, this.hasColorBuffer, (this.hasWeightBuffer && this.hasGPUSkinning), this.numTexLayer0, this.numTexLayer1, false, true);
/*  827 */       if (newvbo != null) {
/*      */         
/*  829 */         FloatBuffer vbuffer = newvbo.lock();
/*  830 */         uploadDataToVBO(vbuffer);
/*  831 */         newvbo.unlock();
/*      */       } 
/*  833 */       this.vbo = newvbo;
/*      */       
/*  835 */       this.shouldRender = true;
/*      */     } 
/*      */     
/*  838 */     return this.vbo;
/*      */   }
/*      */ 
/*      */   
/*      */   public void freeVBO() {
/*  843 */     synchronized (this.lockVBO) {
/*      */       
/*  845 */       if (this.vbo != null)
/*  846 */         this.vbo.delete(); 
/*  847 */       this.vbo = null;
/*  848 */       this.needUpdateVBO = true;
/*  849 */       this.clonedVBO = false;
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void updateVBO() {
/*  855 */     if (this.isSlimmed)
/*  856 */       throw GameCrashedException.forFailure("Trigger TriangleMesh VBO update when slimmed"); 
/*  857 */     this.needUpdateVBO = true;
/*      */   }
/*      */ 
/*      */   
/*      */   private void uploadDataToIBO(IntBuffer target) {
/*  862 */     if (this.isSlimmed) {
/*  863 */       throw GameCrashedException.forFailure("Upload TriangleMesh IBO when already slimmed");
/*      */     }
/*  865 */     if (this.indexBuffer == null || this.indexBuffer.buffer == null) {
/*      */       return;
/*      */     }
/*  868 */     int numIndex = this.indexCount;
/*      */     
/*  870 */     synchronized (this.indexBuffer) {
/*  871 */       this.indexBuffer.buffer.rewind();
/*  872 */       for (int ii = 0; ii < numIndex; ii++)
/*  873 */         target.put(this.indexBuffer.buffer.get()); 
/*  874 */       this.indexBuffer.buffer.rewind();
/*      */     } 
/*      */     
/*  877 */     this.needUpdateIBO = false;
/*      */   }
/*      */ 
/*      */   
/*      */   private void uploadDataToNewIBO() {
/*  882 */     if (!this.shouldRender) {
/*      */       return;
/*      */     }
/*  885 */     this.shouldRender = false;
/*      */     
/*  887 */     int numIndex = this.indexCount;
/*      */     
/*  889 */     IndexBuffer newibo = IndexBuffer.create(numIndex, false, true);
/*  890 */     if (newibo != null) {
/*      */       
/*  892 */       IntBuffer ibuffer = newibo.lock();
/*  893 */       uploadDataToIBO(ibuffer);
/*  894 */       newibo.unlock();
/*      */     } 
/*  896 */     this.ibo = newibo;
/*      */     
/*  898 */     this.shouldRender = true;
/*      */   }
/*      */ 
/*      */   
/*      */   public IndexBuffer getIBO() {
/*  903 */     if (this.indexBuffer == null) {
/*  904 */       return this.ibo;
/*      */     }
/*  906 */     if (this.ibo != null) {
/*      */       
/*  908 */       if (this.needUpdateIBO) synchronized (this.lockIBO) { if (this.needUpdateIBO) {
/*      */             
/*  910 */             IntBuffer ibuffer = this.ibo.lock();
/*  911 */             uploadDataToIBO(ibuffer);
/*  912 */             this.ibo.unlock();
/*      */           }  }
/*  914 */           return this.ibo;
/*      */     } 
/*      */     
/*  917 */     if (!this.shouldRender) {
/*  918 */       return null;
/*      */     }
/*  920 */     if (this.indexCount == 0) {
/*  921 */       return null;
/*      */     }
/*  923 */     if (this.meshType != MeshType.Normal && this.meshType != MeshType.SubMesh) {
/*  924 */       return null;
/*      */     }
/*  926 */     synchronized (this.lockIBO) {
/*  927 */       uploadDataToNewIBO();
/*      */     } 
/*      */     
/*  930 */     return this.ibo;
/*      */   }
/*      */ 
/*      */   
/*      */   public void freeIBO() {
/*  935 */     synchronized (this.lockIBO) {
/*      */       
/*  937 */       if (this.ibo != null)
/*  938 */         this.ibo.delete(); 
/*  939 */       this.ibo = null;
/*  940 */       this.needUpdateIBO = true;
/*  941 */       this.clonedIBO = false;
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void updateIBO() {
/*  947 */     if (this.isSlimmed)
/*  948 */       throw GameCrashedException.forFailure("Trigger TriangleMesh IBO update when slimmed"); 
/*  949 */     this.needUpdateIBO = true;
/*      */   }
/*      */ 
/*      */   
/*      */   public void normalizeBoneWeights() {
/*  954 */     if (this.weightBuffer == null || this.weightBuffer.buffer == null) {
/*      */       return;
/*      */     }
/*  957 */     FloatBuffer weightBufferReal = this.weightBuffer.buffer;
/*  958 */     ShortBuffer boneBufferReal = this.boneBuffer.buffer;
/*      */     
/*  960 */     weightBufferReal.rewind();
/*  961 */     boneBufferReal.rewind();
/*      */     
/*  963 */     int numInVertex = this.vertBuffer.buffer.capacity() / 3;
/*  964 */     for (int iInVertex = 0; iInVertex < numInVertex; iInVertex++) {
/*      */       
/*  966 */       int numInfluence = 0;
/*  967 */       float sum = 0.0F;
/*  968 */       for (; numInfluence < 4; numInfluence++) {
/*      */         
/*  970 */         float weight = weightBufferReal.get(iInVertex * 4 + numInfluence);
/*  971 */         if (weight <= 0.0F)
/*      */           break; 
/*  973 */         sum += weight;
/*      */       } 
/*      */       
/*  976 */       if (numInfluence == 0) {
/*      */         
/*  978 */         for (int iInf = 0; iInf < 4; iInf++)
/*      */         {
/*  980 */           weightBufferReal.put(iInVertex * 4 + iInf, 0.0F);
/*  981 */           boneBufferReal.put(iInVertex * 4 + iInf, (short)0);
/*      */         }
/*      */       
/*  984 */       } else if (numInfluence == 1) {
/*      */         
/*  986 */         weightBufferReal.put(iInVertex * 4, 1.0F);
/*      */         
/*  988 */         for (int iInf = 1; iInf < 4; iInf++)
/*      */         {
/*  990 */           weightBufferReal.put(iInVertex * 4 + iInf, 0.0F);
/*  991 */           boneBufferReal.put(iInVertex * 4 + iInf, (short)0);
/*      */         }
/*      */       
/*      */       } else {
/*      */         
/*  996 */         float oosum = 1.0F / sum; int iInf;
/*  997 */         for (iInf = 0; iInf < numInfluence; iInf++) {
/*      */           
/*  999 */           float weight = weightBufferReal.get(iInVertex * 4 + numInfluence);
/* 1000 */           weightBufferReal.put(iInVertex * 4 + numInfluence, weight * oosum);
/*      */         } 
/* 1002 */         for (iInf = numInfluence; iInf < 4; iInf++) {
/*      */           
/* 1004 */           weightBufferReal.put(iInVertex * 4 + iInf, 0.0F);
/* 1005 */           boneBufferReal.put(iInVertex * 4 + iInf, (short)0);
/*      */         } 
/*      */       } 
/*      */     } 
/*      */     
/* 1010 */     weightBufferReal.rewind();
/* 1011 */     boneBufferReal.rewind();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void optimize() {
/* 1017 */     if (this.vertBuffer == null || this.vertBuffer.buffer == null) {
/*      */       return;
/*      */     }
/* 1020 */     if (isOptimized()) {
/*      */       return;
/*      */     }
/* 1023 */     if (this.vertBuffer.getRefCount() > 1) {
/* 1024 */       System.out.println("Memory waste, optimizing already shared mesh: " + this.name);
/*      */     }
/* 1026 */     FloatBuffer vertBufferReal = this.vertBuffer.buffer;
/* 1027 */     FloatBuffer weightBufferReal = (this.weightBuffer != null) ? this.weightBuffer.buffer : null;
/* 1028 */     FloatBuffer normalBufferReal = (this.normalBuffer != null) ? this.normalBuffer.buffer : null;
/* 1029 */     FloatBuffer colorBufferReal = (this.colorBuffer != null) ? this.colorBuffer.buffer : null;
/* 1030 */     ShortBuffer boneBufferReal = (this.boneBuffer != null) ? this.boneBuffer.buffer : null;
/* 1031 */     FloatBuffer textureBuffer0Real = (this.textureBuffer0 != null) ? this.textureBuffer0.buffer : null;
/* 1032 */     FloatBuffer textureBuffer1Real = (this.textureBuffer1 != null) ? this.textureBuffer1.buffer : null;
/*      */     
/* 1034 */     int numInVertex = this.vertexCount;
/* 1035 */     if (numInVertex == 0) {
/*      */       return;
/*      */     }
/* 1038 */     IntBuffer indexBufferReal = (this.indexBuffer != null) ? this.indexBuffer.buffer : null;
/* 1039 */     if (indexBufferReal != null)
/*      */     {
/*      */       
/* 1042 */       numInVertex = this.indexCount;
/*      */     }
/*      */     
/* 1045 */     if (numInVertex % 3 != 0) {
/* 1046 */       throw GameCrashedException.forFailure("TriangleMesh vertex count is not even multiple of 3 (" + numInVertex + ")");
/*      */     }
/* 1048 */     float[] outVertex = new float[23 * numInVertex];
/* 1049 */     int[] outIndex = new int[numInVertex];
/*      */     
/* 1051 */     float[] curVertex = new float[23];
/*      */     
/* 1053 */     int numOutVertex = 0;
/* 1054 */     int numOutIndex = 0;
/* 1055 */     for (int iInVertex = 0; iInVertex < numInVertex; iInVertex++) {
/*      */       
/* 1057 */       for (int ic = 0; ic < 23; ic++) {
/* 1058 */         curVertex[ic] = 0.0F;
/*      */       }
/* 1060 */       int iVert = iInVertex;
/* 1061 */       if (indexBufferReal != null) {
/* 1062 */         iVert = indexBufferReal.get(iInVertex);
/*      */       }
/*      */       
/* 1065 */       if (this.originalVertBuffer != null && this.originalVertBuffer.length >= (iVert + 1) * 3) {
/*      */         
/* 1067 */         curVertex[0] = this.originalVertBuffer[iVert * 3];
/* 1068 */         curVertex[1] = this.originalVertBuffer[iVert * 3 + 1];
/* 1069 */         curVertex[2] = this.originalVertBuffer[iVert * 3 + 2];
/*      */       }
/* 1071 */       else if (vertBufferReal.capacity() >= (iVert + 1) * 3) {
/*      */         
/* 1073 */         curVertex[0] = vertBufferReal.get(iVert * 3);
/* 1074 */         curVertex[1] = vertBufferReal.get(iVert * 3 + 1);
/* 1075 */         curVertex[2] = vertBufferReal.get(iVert * 3 + 2);
/*      */       } 
/* 1077 */       if (this.hasWeightBuffer && weightBufferReal != null && weightBufferReal.capacity() >= (iVert + 1) * 4) {
/*      */         
/* 1079 */         curVertex[3] = weightBufferReal.get(iVert * 4);
/* 1080 */         curVertex[4] = weightBufferReal.get(iVert * 4 + 1);
/* 1081 */         curVertex[5] = weightBufferReal.get(iVert * 4 + 2);
/* 1082 */         curVertex[6] = weightBufferReal.get(iVert * 4 + 3);
/*      */       } 
/* 1084 */       if (this.hasNormalBuffer && this.originalNormalBuffer != null && this.originalNormalBuffer.length >= (iVert + 1) * 3) {
/*      */         
/* 1086 */         curVertex[7] = this.originalNormalBuffer[iVert * 3];
/* 1087 */         curVertex[8] = this.originalNormalBuffer[iVert * 3 + 1];
/* 1088 */         curVertex[9] = this.originalNormalBuffer[iVert * 3 + 2];
/*      */       }
/* 1090 */       else if (normalBufferReal != null && normalBufferReal.capacity() >= (iVert + 1) * 3) {
/*      */         
/* 1092 */         curVertex[7] = normalBufferReal.get(iVert * 3);
/* 1093 */         curVertex[8] = normalBufferReal.get(iVert * 3 + 1);
/* 1094 */         curVertex[9] = normalBufferReal.get(iVert * 3 + 2);
/*      */       } 
/* 1096 */       if (this.hasColorBuffer && colorBufferReal != null && colorBufferReal.capacity() >= (iVert + 1) * 3) {
/*      */         
/* 1098 */         curVertex[10] = colorBufferReal.get(iVert * 3);
/* 1099 */         curVertex[11] = colorBufferReal.get(iVert * 3 + 1);
/* 1100 */         curVertex[12] = colorBufferReal.get(iVert * 3 + 2);
/*      */       } 
/* 1102 */       if (this.hasWeightBuffer && boneBufferReal != null && boneBufferReal.capacity() >= (iVert + 1) * 4) {
/*      */         
/* 1104 */         curVertex[13] = boneBufferReal.get(iVert * 4);
/* 1105 */         curVertex[14] = boneBufferReal.get(iVert * 4 + 1);
/* 1106 */         curVertex[15] = boneBufferReal.get(iVert * 4 + 2);
/* 1107 */         curVertex[16] = boneBufferReal.get(iVert * 4 + 3);
/*      */       } 
/* 1109 */       if (this.numTexLayer0 > 0 && textureBuffer0Real != null && textureBuffer0Real.capacity() >= (iVert + 1) * this.numTexLayer0)
/*      */       {
/* 1111 */         for (int j = 0; j < this.numTexLayer0; j++) {
/* 1112 */           curVertex[17 + j] = textureBuffer0Real.get(iVert * this.numTexLayer0 + j);
/*      */         }
/*      */       }
/* 1115 */       if (this.numTexLayer1 > 0 && textureBuffer1Real != null && textureBuffer1Real.capacity() >= (iVert + 1) * this.numTexLayer1)
/*      */       {
/* 1117 */         for (int j = 0; j < this.numTexLayer1; j++) {
/* 1118 */           curVertex[20 + j] = textureBuffer1Real.get(iVert * this.numTexLayer1 + j);
/*      */         }
/*      */       }
/*      */       
/* 1122 */       boolean isEqual = false;
/* 1123 */       for (int i = 0; !isEqual && i < numOutVertex; i++) {
/*      */         
/* 1125 */         int outOffset = i * 23;
/*      */         
/* 1127 */         isEqual = true;
/*      */         int j;
/* 1129 */         for (j = 0; j < 3 && isEqual; j++) {
/*      */           
/* 1131 */           if (Math.abs(curVertex[j] - outVertex[outOffset + j]) > 0.0025F)
/* 1132 */             isEqual = false; 
/*      */         } 
/* 1134 */         for (j = 3; j < 7 && isEqual; j++) {
/*      */           
/* 1136 */           if (Math.abs(curVertex[j] - outVertex[outOffset + j]) > 0.005F)
/* 1137 */             isEqual = false; 
/*      */         } 
/* 1139 */         for (j = 7; j < 10 && isEqual; j++) {
/*      */           
/* 1141 */           if (Math.abs(curVertex[j] - outVertex[outOffset + j]) > 0.0025F)
/* 1142 */             isEqual = false; 
/*      */         } 
/* 1144 */         for (j = 10; j < 13 && isEqual; j++) {
/*      */           
/* 1146 */           if (Math.abs(curVertex[j] - outVertex[outOffset + j]) > 0.005F)
/* 1147 */             isEqual = false; 
/*      */         } 
/* 1149 */         for (j = 13; j < 17 && isEqual; j++) {
/*      */           
/* 1151 */           if (Math.abs(curVertex[j] - outVertex[outOffset + j]) > 0.1F)
/* 1152 */             isEqual = false; 
/*      */         } 
/* 1154 */         for (j = 17; j < 23 && isEqual; j++) {
/*      */           
/* 1156 */           if (Math.abs(curVertex[j] - outVertex[outOffset + j]) > 0.002F) {
/* 1157 */             isEqual = false;
/*      */           }
/*      */         } 
/* 1160 */         if (isEqual) {
/*      */           
/* 1162 */           outIndex[numOutIndex] = i;
/* 1163 */           numOutIndex++;
/*      */         } 
/*      */       } 
/*      */       
/* 1167 */       if (!isEqual) {
/*      */         
/* 1169 */         int outOffset = numOutVertex * 23;
/*      */         
/* 1171 */         for (int j = 0; j < 23; j++) {
/* 1172 */           outVertex[outOffset + j] = curVertex[j];
/*      */         }
/* 1174 */         outIndex[numOutIndex] = numOutVertex;
/*      */         
/* 1176 */         numOutVertex++;
/* 1177 */         numOutIndex++;
/*      */         
/* 1179 */         if (numOutVertex > 65535) {
/* 1180 */           throw GameCrashedException.forFailure("TriangleMesh optimize 16-bit index overflow");
/*      */         }
/*      */       } 
/*      */     } 
/* 1184 */     if (numOutIndex != numInVertex)
/* 1185 */       throw GameCrashedException.forFailure("TriangleMesh optimize internal failure"); 
/* 1186 */     if (numOutIndex % 3 != 0) {
/* 1187 */       throw GameCrashedException.forFailure("TriangleMesh optimize internal failure");
/*      */     }
/*      */     
/* 1190 */     FloatBuffer newVerts = BufferUtil.newFloatBuffer(numOutVertex * 3);
/* 1191 */     FloatBuffer newWeight = this.hasWeightBuffer ? BufferUtil.newFloatBuffer(numOutVertex * 4) : null;
/* 1192 */     FloatBuffer newNormal = this.hasNormalBuffer ? BufferUtil.newFloatBuffer(numOutVertex * 3) : null;
/* 1193 */     FloatBuffer newColor = this.hasColorBuffer ? BufferUtil.newFloatBuffer(numOutVertex * 3) : null;
/* 1194 */     ShortBuffer newBone = this.hasWeightBuffer ? BufferUtil.newShortBuffer(numOutVertex * 4) : null;
/* 1195 */     FloatBuffer newTex0 = (this.numTexLayer0 > 0) ? BufferUtil.newFloatBuffer(numOutVertex * this.numTexLayer0) : null;
/* 1196 */     FloatBuffer newTex1 = (this.numTexLayer1 > 0) ? BufferUtil.newFloatBuffer(numOutVertex * this.numTexLayer1) : null;
/* 1197 */     IntBuffer newIndexBuffer = BufferUtil.newIntBuffer(numOutIndex);
/*      */     
/* 1199 */     float[] newOriginalVertBuffer = new float[numOutVertex * 3];
/* 1200 */     float[] newOriginalNormalBuffer = this.hasNormalBuffer ? new float[numOutVertex * 3] : null;
/*      */     
/* 1202 */     for (int iOutVertex = 0; iOutVertex < numOutVertex; iOutVertex++) {
/*      */       
/* 1204 */       int offset = iOutVertex * 23;
/*      */       
/* 1206 */       newVerts.put(outVertex[offset + 0]);
/* 1207 */       newVerts.put(outVertex[offset + 1]);
/* 1208 */       newVerts.put(outVertex[offset + 2]);
/*      */       
/* 1210 */       newOriginalVertBuffer[iOutVertex * 3 + 0] = outVertex[offset + 0];
/* 1211 */       newOriginalVertBuffer[iOutVertex * 3 + 1] = outVertex[offset + 1];
/* 1212 */       newOriginalVertBuffer[iOutVertex * 3 + 2] = outVertex[offset + 2];
/*      */       
/* 1214 */       if (newWeight != null) {
/*      */         
/* 1216 */         newWeight.put(outVertex[offset + 3]);
/* 1217 */         newWeight.put(outVertex[offset + 4]);
/* 1218 */         newWeight.put(outVertex[offset + 5]);
/* 1219 */         newWeight.put(outVertex[offset + 6]);
/*      */       } 
/* 1221 */       if (newNormal != null) {
/*      */         
/* 1223 */         newNormal.put(outVertex[offset + 7]);
/* 1224 */         newNormal.put(outVertex[offset + 8]);
/* 1225 */         newNormal.put(outVertex[offset + 9]);
/*      */         
/* 1227 */         if (newOriginalNormalBuffer != null) {
/*      */           
/* 1229 */           newOriginalNormalBuffer[iOutVertex * 3 + 0] = outVertex[offset + 7];
/* 1230 */           newOriginalNormalBuffer[iOutVertex * 3 + 1] = outVertex[offset + 8];
/* 1231 */           newOriginalNormalBuffer[iOutVertex * 3 + 2] = outVertex[offset + 9];
/*      */         } 
/*      */       } 
/* 1234 */       if (newColor != null) {
/*      */         
/* 1236 */         newColor.put(outVertex[offset + 10]);
/* 1237 */         newColor.put(outVertex[offset + 11]);
/* 1238 */         newColor.put(outVertex[offset + 12]);
/*      */       } 
/* 1240 */       if (newBone != null) {
/*      */         
/* 1242 */         newBone.put((short)(int)outVertex[offset + 13]);
/* 1243 */         newBone.put((short)(int)outVertex[offset + 14]);
/* 1244 */         newBone.put((short)(int)outVertex[offset + 15]);
/* 1245 */         newBone.put((short)(int)outVertex[offset + 16]);
/*      */       } 
/* 1247 */       if (newTex0 != null)
/*      */       {
/* 1249 */         for (int ic = 0; ic < this.numTexLayer0; ic++)
/* 1250 */           newTex0.put(outVertex[offset + 17 + ic]); 
/*      */       }
/* 1252 */       if (newTex1 != null)
/*      */       {
/* 1254 */         for (int ic = 0; ic < this.numTexLayer1; ic++) {
/* 1255 */           newTex1.put(outVertex[offset + 20 + ic]);
/*      */         }
/*      */       }
/*      */     } 
/* 1259 */     for (int iOutIndex = 0; iOutIndex < numOutIndex; iOutIndex++)
/*      */     {
/* 1261 */       newIndexBuffer.put(outIndex[iOutIndex]);
/*      */     }
/*      */     
/* 1264 */     if (newVerts != null)
/* 1265 */       newVerts.rewind(); 
/* 1266 */     if (newWeight != null)
/* 1267 */       newWeight.rewind(); 
/* 1268 */     if (newNormal != null)
/* 1269 */       newNormal.rewind(); 
/* 1270 */     if (newColor != null)
/* 1271 */       newColor.rewind(); 
/* 1272 */     if (newBone != null)
/* 1273 */       newBone.rewind(); 
/* 1274 */     if (newTex0 != null)
/* 1275 */       newTex0.rewind(); 
/* 1276 */     if (newTex1 != null) {
/* 1277 */       newTex1.rewind();
/*      */     }
/* 1279 */     this.vertBuffer.release();
/* 1280 */     this.vertBuffer = new SharedFloatBuffer(newVerts);
/*      */     
/* 1282 */     if (this.hasWeightBuffer) {
/*      */       
/* 1284 */       if (this.weightBuffer != null)
/* 1285 */         this.weightBuffer.release(); 
/* 1286 */       this.weightBuffer = new SharedFloatBuffer(newWeight);
/*      */     } 
/* 1288 */     if (this.hasNormalBuffer) {
/*      */       
/* 1290 */       if (this.normalBuffer != null)
/* 1291 */         this.normalBuffer.release(); 
/* 1292 */       this.normalBuffer = new SharedFloatBuffer(newNormal);
/*      */     } 
/* 1294 */     if (this.hasColorBuffer) {
/*      */       
/* 1296 */       if (this.colorBuffer != null)
/* 1297 */         this.colorBuffer.release(); 
/* 1298 */       this.colorBuffer = new SharedFloatBuffer(newColor);
/*      */     } 
/* 1300 */     if (this.hasWeightBuffer) {
/*      */       
/* 1302 */       if (this.boneBuffer != null)
/* 1303 */         this.boneBuffer.release(); 
/* 1304 */       this.boneBuffer = new SharedShortBuffer(newBone);
/*      */     } 
/* 1306 */     if (this.numTexLayer0 > 0) {
/*      */       
/* 1308 */       if (this.textureBuffer0 != null)
/* 1309 */         this.textureBuffer0.release(); 
/* 1310 */       this.textureBuffer0 = new SharedFloatBuffer(newTex0);
/*      */     } 
/* 1312 */     if (this.numTexLayer1 > 0) {
/*      */       
/* 1314 */       if (this.textureBuffer1 != null)
/* 1315 */         this.textureBuffer1.release(); 
/* 1316 */       this.textureBuffer1 = new SharedFloatBuffer(newTex1);
/*      */     } 
/*      */     
/* 1319 */     this.originalVertBuffer = newOriginalVertBuffer;
/* 1320 */     this.originalNormalBuffer = newOriginalNormalBuffer;
/*      */     
/* 1322 */     if (newIndexBuffer != null) {
/* 1323 */       newIndexBuffer.rewind();
/*      */     }
/* 1325 */     if (this.indexBuffer != null)
/* 1326 */       this.indexBuffer.release(); 
/* 1327 */     this.indexBuffer = new SharedIntBuffer(newIndexBuffer);
/*      */     
/* 1329 */     this.indexCount = numOutIndex;
/* 1330 */     this.vertexCount = numOutVertex;
/*      */     
/* 1332 */     freeVBO();
/* 1333 */     freeIBO();
/*      */     
/* 1335 */     this.isOptimized = true;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int getVertexCount() {
/* 1343 */     return this.vertexCount;
/*      */   }
/*      */ 
/*      */   
/*      */   public int getIndexCount() {
/* 1348 */     return this.indexCount;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setName(String name) {
/* 1353 */     this.name = name;
/*      */   }
/*      */ 
/*      */   
/*      */   public String getName() {
/* 1358 */     return this.name;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setColladaMaterial(ColladaMaterial material) {
/* 1363 */     this.material = material;
/*      */   }
/*      */ 
/*      */   
/*      */   public ColladaMaterial getColladaMaterial() {
/* 1368 */     return this.material;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setOverridedTexture(ResourceTexture overridedTexture) {
/* 1373 */     this.overridedTexture = overridedTexture;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public ResourceTexture getOverridedTexture() {
/* 1382 */     return this.overridedTexture;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setMaskTexture(Texture maskTexture) {
/* 1387 */     this.maskTexture = maskTexture;
/*      */   }
/*      */ 
/*      */   
/*      */   public Texture getMaskTexture() {
/* 1392 */     return this.maskTexture;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setNormalMap(ResourceTexture normalMap) {
/* 1397 */     this.normalMap = normalMap;
/*      */   }
/*      */ 
/*      */   
/*      */   public ResourceTexture getNormalMap() {
/* 1402 */     return this.normalMap;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final float[] getOriginalVertexBuffer() {
/* 1413 */     return this.originalVertBuffer;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setOriginalVertexBuffer(float[] vertBuf) {
/* 1418 */     this.originalVertBuffer = vertBuf;
/*      */   }
/*      */ 
/*      */   
/*      */   public final float[] getOriginalNormalBuffer() {
/* 1423 */     return this.originalNormalBuffer;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setOriginalNormalBuffer(float[] originalNormalBuffer) {
/* 1428 */     this.originalNormalBuffer = originalNormalBuffer;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final FloatBuffer getVertexBuffer() {
/* 1438 */     return this.vertBuffer.buffer;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setVertexBuffer(FloatBuffer vertBuf) {
/* 1450 */     if (this.vertBuffer != null && this.vertBuffer.buffer == vertBuf) {
/*      */       return;
/*      */     }
/* 1453 */     if (this.isSlimmed)
/* 1454 */       throw GameCrashedException.forFailure("TriangleMesh setVertexBuffer when already slimmed"); 
/* 1455 */     if (this.isOptimized) {
/* 1456 */       throw GameCrashedException.forFailure("TriangleMesh setVertexBuffer when already optimized");
/*      */     }
/* 1458 */     if (this.vertBuffer != null) {
/*      */       
/* 1460 */       if (this.vertBuffer.buffer != null)
/* 1461 */         BufferUtil.deallocate(this.vertBuffer.buffer); 
/* 1462 */       this.vertBuffer.buffer = vertBuf;
/*      */     }
/*      */     else {
/*      */       
/* 1466 */       this.vertBuffer = new SharedFloatBuffer(vertBuf);
/*      */     } 
/*      */     
/* 1469 */     this.vertexCount = (vertBuf != null) ? (vertBuf.capacity() / 3) : 0;
/*      */     
/* 1471 */     freeVBO();
/*      */   }
/*      */ 
/*      */   
/*      */   public final FloatBuffer getWeightBuffer() {
/* 1476 */     return (this.weightBuffer != null) ? this.weightBuffer.buffer : null;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setWeightBuffer(FloatBuffer aWeightBuffer) {
/* 1481 */     if (this.weightBuffer != null && this.weightBuffer.buffer == aWeightBuffer) {
/*      */       return;
/*      */     }
/* 1484 */     if (this.isSlimmed)
/* 1485 */       throw GameCrashedException.forFailure("TriangleMesh setWeightBuffer when already slimmed"); 
/* 1486 */     if (this.isOptimized) {
/* 1487 */       throw GameCrashedException.forFailure("TriangleMesh setWeightBuffer when already optimized");
/*      */     }
/* 1489 */     if (this.weightBuffer != null) {
/*      */       
/* 1491 */       if (this.weightBuffer.buffer != null)
/* 1492 */         BufferUtil.deallocate(this.weightBuffer.buffer); 
/* 1493 */       this.weightBuffer.buffer = aWeightBuffer;
/*      */     }
/*      */     else {
/*      */       
/* 1497 */       this.weightBuffer = new SharedFloatBuffer(aWeightBuffer);
/*      */     } 
/*      */     
/* 1500 */     freeVBO();
/*      */   }
/*      */ 
/*      */   
/*      */   public final FloatBuffer getNormalBuffer() {
/* 1505 */     return (this.normalBuffer != null) ? this.normalBuffer.buffer : null;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setNormalBuffer(FloatBuffer normalBuffer) {
/* 1510 */     if (this.normalBuffer != null && this.normalBuffer.buffer == normalBuffer) {
/*      */       return;
/*      */     }
/* 1513 */     if (this.isSlimmed)
/* 1514 */       throw GameCrashedException.forFailure("TriangleMesh setNormalBuffer when already slimmed"); 
/* 1515 */     if (this.isOptimized) {
/* 1516 */       throw GameCrashedException.forFailure("TriangleMesh setNormalBuffer when already optimized");
/*      */     }
/* 1518 */     if (this.normalBuffer != null) {
/*      */       
/* 1520 */       if (this.normalBuffer.buffer != null)
/* 1521 */         BufferUtil.deallocate(this.normalBuffer.buffer); 
/* 1522 */       this.normalBuffer.buffer = normalBuffer;
/*      */     }
/*      */     else {
/*      */       
/* 1526 */       this.normalBuffer = new SharedFloatBuffer(normalBuffer);
/*      */     } 
/*      */     
/* 1529 */     freeVBO();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final FloatBuffer getColorBuffer() {
/* 1539 */     return (this.colorBuffer != null) ? this.colorBuffer.buffer : null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setColorBuffer(FloatBuffer aColorBuffer) {
/* 1551 */     BufferUtil.deallocate(aColorBuffer);
/*      */   }
/*      */ 
/*      */   
/*      */   public final ShortBuffer getBoneBuffer() {
/* 1556 */     return (this.boneBuffer != null) ? this.boneBuffer.buffer : null;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setBoneBuffer(ShortBuffer aBoneBuffer) {
/* 1561 */     if (this.boneBuffer != null && this.boneBuffer.buffer == aBoneBuffer) {
/*      */       return;
/*      */     }
/* 1564 */     if (this.isSlimmed)
/* 1565 */       throw GameCrashedException.forFailure("TriangleMesh setBoneBuffer when already slimmed"); 
/* 1566 */     if (this.isOptimized) {
/* 1567 */       throw GameCrashedException.forFailure("TriangleMesh setBoneBuffer when already optimized");
/*      */     }
/* 1569 */     if (this.boneBuffer != null) {
/*      */       
/* 1571 */       if (this.boneBuffer.buffer != null)
/* 1572 */         BufferUtil.deallocate(this.boneBuffer.buffer); 
/* 1573 */       this.boneBuffer.buffer = aBoneBuffer;
/*      */     }
/*      */     else {
/*      */       
/* 1577 */       this.boneBuffer = new SharedShortBuffer(aBoneBuffer);
/*      */     } 
/*      */     
/* 1580 */     freeVBO();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final FloatBuffer getTextureCoordBuffer(int unit) {
/* 1590 */     if (unit == 0)
/* 1591 */       return (this.textureBuffer0 != null) ? this.textureBuffer0.buffer : null; 
/* 1592 */     if (unit == 1)
/* 1593 */       return (this.textureBuffer1 != null) ? this.textureBuffer1.buffer : null; 
/* 1594 */     return null;
/*      */   }
/*      */ 
/*      */   
/*      */   public final void setTextureCoordBuffer(FloatBuffer texCoords, int unit, int numCoords) {
/* 1599 */     if (this.isSlimmed)
/* 1600 */       throw GameCrashedException.forFailure("TriangleMesh setTextureCoordBuffer when already slimmed"); 
/* 1601 */     if (this.isOptimized)
/* 1602 */       throw GameCrashedException.forFailure("TriangleMesh setTextureCoordBuffer when already optimized"); 
/* 1603 */     if (unit > 1 || unit < 0)
/* 1604 */       throw GameCrashedException.forFailure("TriangleMesh setTextureCoordBuffer invalid unit"); 
/* 1605 */     if (numCoords > 3 || numCoords < 1) {
/* 1606 */       throw GameCrashedException.forFailure("TriangleMesh setTextureCoordBuffer invalid number of coords");
/*      */     }
/* 1608 */     if (unit == 0) {
/*      */       
/* 1610 */       if (this.textureBuffer0 != null && this.textureBuffer0.buffer == texCoords) {
/*      */         return;
/*      */       }
/* 1613 */       if (this.textureBuffer0 != null) {
/*      */         
/* 1615 */         if (this.textureBuffer0.buffer != null)
/* 1616 */           BufferUtil.deallocate(this.textureBuffer0.buffer); 
/* 1617 */         this.textureBuffer0.buffer = texCoords;
/*      */       }
/*      */       else {
/*      */         
/* 1621 */         this.textureBuffer0 = new SharedFloatBuffer(texCoords);
/*      */       } 
/*      */       
/* 1624 */       this.numTexLayer0 = numCoords;
/*      */     }
/* 1626 */     else if (unit == 1) {
/*      */       
/* 1628 */       if (this.textureBuffer1 != null && this.textureBuffer1.buffer == texCoords) {
/*      */         return;
/*      */       }
/* 1631 */       if (this.textureBuffer1 != null) {
/*      */         
/* 1633 */         if (this.textureBuffer1.buffer != null)
/* 1634 */           BufferUtil.deallocate(this.textureBuffer1.buffer); 
/* 1635 */         this.textureBuffer1.buffer = texCoords;
/*      */       }
/*      */       else {
/*      */         
/* 1639 */         this.textureBuffer1 = new SharedFloatBuffer(texCoords);
/*      */       } 
/*      */       
/* 1642 */       this.numTexLayer1 = numCoords;
/*      */     } 
/*      */     
/* 1645 */     freeVBO();
/*      */   }
/*      */ 
/*      */   
/*      */   public final int getNumTextureCoords(int unit) {
/* 1650 */     if (unit == 0)
/* 1651 */       return this.numTexLayer0; 
/* 1652 */     if (unit == 1)
/* 1653 */       return this.numTexLayer1; 
/* 1654 */     return 0;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean hasColorBuffer() {
/* 1664 */     return this.hasColorBuffer;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setHasColorBuffer(boolean aHasColorBuffer) {
/* 1684 */     this.hasColorBuffer = false;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean hasWeightBuffer() {
/* 1694 */     return this.hasWeightBuffer;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setHasWeightBuffer(boolean aHasWeightBuffer) {
/* 1705 */     if (this.isSlimmed)
/* 1706 */       throw GameCrashedException.forFailure("TriangleMesh setHasWeightBuffer when already slimmed"); 
/* 1707 */     if (this.isOptimized) {
/* 1708 */       throw GameCrashedException.forFailure("TriangleMesh setHasWeightBuffer when already optimized");
/*      */     }
/* 1710 */     if (this.hasWeightBuffer != aHasWeightBuffer)
/* 1711 */       freeVBO(); 
/* 1712 */     this.hasWeightBuffer = aHasWeightBuffer;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean hasNormalBuffer() {
/* 1722 */     return this.hasNormalBuffer;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setHasNormalBuffer(boolean aHasNormalBuffer) {
/* 1733 */     if (this.isSlimmed)
/* 1734 */       throw GameCrashedException.forFailure("TriangleMesh setHasNormals when already slimmed"); 
/* 1735 */     if (this.isOptimized) {
/* 1736 */       throw GameCrashedException.forFailure("TriangleMesh setHasNormals when already optimized");
/*      */     }
/* 1738 */     if (this.hasNormalBuffer != aHasNormalBuffer)
/* 1739 */       freeVBO(); 
/* 1740 */     this.hasNormalBuffer = aHasNormalBuffer;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean hasMaterial() {
/* 1750 */     return this.hasMaterial;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setHasMaterial(boolean aHasMaterial) {
/* 1761 */     this.hasMaterial = aHasMaterial;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix4f getBindmatrix() {
/* 1771 */     return this.bindMatrix;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix getBindmatrixForRender() {
/* 1781 */     return this.bindMatrixForRender;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   void setBindMatrix(Matrix4f bindMatrix) {
/* 1792 */     this.bindMatrix = bindMatrix;
/* 1793 */     this.identityBindMatrix = this.bindMatrix.isIdentity();
/* 1794 */     if (!this.identityBindMatrix) {
/* 1795 */       this.bindMatrixForRender = (new Matrix()).fromColladaMatrix(bindMatrix);
/*      */     }
/*      */   }
/*      */   
/*      */   public final boolean hasIdentityBindMatrix() {
/* 1800 */     return (this.bindMatrix == null || this.identityBindMatrix);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix4f getInvertBindmatrix() {
/* 1810 */     return this.invertBindMatrix;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   void setInvertBindMatrix(Matrix4f invertBindMatrix) {
/* 1821 */     this.invertBindMatrix = invertBindMatrix;
/*      */   }
/*      */ 
/*      */   
/*      */   public MeshType getMeshType() {
/* 1826 */     return this.meshType;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setMaterialInstance(MaterialInstance instance) {
/* 1831 */     boolean hadGPUSkinning = this.hasGPUSkinning;
/*      */     
/* 1833 */     if (this.materialInstance != null)
/* 1834 */       this.materialInstance.destroy(); 
/* 1835 */     if (instance != null) {
/*      */       
/* 1837 */       this.materialInstance = instance.duplicate();
/* 1838 */       this.hasGPUSkinning = this.materialInstance.hasGPUSkinning();
/*      */     }
/*      */     else {
/*      */       
/* 1842 */       this.materialInstance = null;
/* 1843 */       this.hasGPUSkinning = false;
/*      */     } 
/*      */     
/* 1846 */     if (this.materialShadowInstance != null)
/* 1847 */       this.materialShadowInstance.destroy(); 
/* 1848 */     if (this.materialShadowAlphaTestInstance != null) {
/* 1849 */       this.materialShadowAlphaTestInstance.destroy();
/*      */     }
/* 1851 */     if (this.hasGPUSkinning) {
/*      */       
/* 1853 */       if (GLHelper.useDeferredShading())
/*      */       {
/* 1855 */         this.materialShadowInstance = Material.load("material.vsm_skin.modern").instance();
/* 1856 */         this.materialShadowAlphaTestInstance = Material.load("material.vsm_skin.modern").instance();
/*      */       }
/*      */       else
/*      */       {
/* 1860 */         this.materialShadowInstance = Material.load("material.vsm_skin").instance();
/* 1861 */         this.materialShadowAlphaTestInstance = Material.load("material.vsm_skin_alphatest").instance();
/*      */       
/*      */       }
/*      */     
/*      */     }
/* 1866 */     else if (GLHelper.useDeferredShading()) {
/*      */       
/* 1868 */       this.materialShadowInstance = Material.load("material.vsm.modern").instance();
/* 1869 */       this.materialShadowAlphaTestInstance = Material.load("material.vsm.modern").instance();
/* 1870 */       this.materialShadowInstancedInstance = Material.load("material.vsm.modern", "#define USE_INSTANCING").instance();
/*      */     }
/*      */     else {
/*      */       
/* 1874 */       this.materialShadowInstance = Material.load("material.vsm_alphatest").instance();
/* 1875 */       this.materialShadowAlphaTestInstance = Material.load("material.vsm_alphatest").instance();
/*      */     } 
/*      */ 
/*      */     
/* 1879 */     if (hadGPUSkinning != this.hasGPUSkinning) {
/* 1880 */       freeVBO();
/*      */     }
/* 1882 */     if (this.hasGPUSkinning && this.bones != null) {
/* 1883 */       updateBoneBuffers();
/*      */     }
/*      */   }
/*      */   
/*      */   public void setMaterialDeferredInstance(MaterialInstance instance) {
/* 1888 */     if (this.materialDeferredInstance != null)
/* 1889 */       this.materialDeferredInstance.destroy(); 
/* 1890 */     if (instance != null) {
/*      */       
/* 1892 */       this.materialDeferredInstance = instance.duplicate();
/*      */     }
/*      */     else {
/*      */       
/* 1896 */       this.materialDeferredInstance = null;
/*      */     } 
/*      */     
/* 1899 */     if (this.hasGPUSkinning && this.bones != null) {
/* 1900 */       updateBoneBuffers();
/*      */     }
/*      */   }
/*      */   
/*      */   public void setMaterialDeferredInstancingInstance(MaterialInstance instance) {
/* 1905 */     if (this.materialDeferredInstancingInstance != null)
/* 1906 */       this.materialDeferredInstancingInstance.destroy(); 
/* 1907 */     if (instance != null) {
/*      */       
/* 1909 */       this.materialDeferredInstancingInstance = instance.duplicate();
/*      */     }
/*      */     else {
/*      */       
/* 1913 */       this.materialDeferredInstancingInstance = null;
/*      */     } 
/*      */     
/* 1916 */     if (this.hasGPUSkinning && this.bones != null) {
/* 1917 */       updateBoneBuffers();
/*      */     }
/*      */   }
/*      */   
/*      */   public void setMaterialDeferredRareInstance(MaterialInstance instance) {
/* 1922 */     if (this.materialDeferredRareInstance != null)
/* 1923 */       this.materialDeferredRareInstance.destroy(); 
/* 1924 */     if (instance != null) {
/*      */       
/* 1926 */       this.materialDeferredRareInstance = instance.duplicate();
/*      */     }
/*      */     else {
/*      */       
/* 1930 */       this.materialDeferredRareInstance = null;
/*      */     } 
/*      */     
/* 1933 */     if (this.hasGPUSkinning && this.bones != null) {
/* 1934 */       updateBoneBuffers();
/*      */     }
/*      */   }
/*      */   
/*      */   public void setMaterialReflectionInstance(MaterialInstance instance) {
/* 1939 */     if (this.materialReflectionInstance != null)
/* 1940 */       this.materialReflectionInstance.destroy(); 
/* 1941 */     if (instance != null) {
/*      */       
/* 1943 */       this.materialReflectionInstance = instance.duplicate();
/*      */     }
/*      */     else {
/*      */       
/* 1947 */       this.materialReflectionInstance = null;
/*      */     } 
/*      */     
/* 1950 */     if (this.hasGPUSkinning && this.bones != null) {
/* 1951 */       updateBoneBuffers();
/*      */     }
/*      */   }
/*      */   
/*      */   public void setMaterialReflectionInstancingInstance(MaterialInstance instance) {
/* 1956 */     if (this.materialReflectionInstancingInstance != null)
/* 1957 */       this.materialReflectionInstancingInstance.destroy(); 
/* 1958 */     if (instance != null) {
/*      */       
/* 1960 */       this.materialReflectionInstancingInstance = instance.duplicate();
/*      */     }
/*      */     else {
/*      */       
/* 1964 */       this.materialReflectionInstancingInstance = null;
/*      */     } 
/*      */     
/* 1967 */     if (this.hasGPUSkinning && this.bones != null) {
/* 1968 */       updateBoneBuffers();
/*      */     }
/*      */   }
/*      */   
/*      */   public void setMaterialSolidInstance(MaterialInstance instanceSolid) {
/* 1973 */     if (this.materialSolidInstance != null)
/* 1974 */       this.materialSolidInstance.destroy(); 
/* 1975 */     if (instanceSolid != null) {
/*      */       
/* 1977 */       this.materialSolidInstance = instanceSolid.duplicate();
/*      */     }
/*      */     else {
/*      */       
/* 1981 */       this.materialSolidInstance = null;
/*      */     } 
/*      */     
/* 1984 */     if (this.hasGPUSkinning && this.bones != null) {
/* 1985 */       updateBoneBuffers();
/*      */     }
/*      */   }
/*      */   
/*      */   public void setMaterialSolidSimpleInstance(MaterialInstance instanceSolid) {
/* 1990 */     if (this.materialSolidSimpleInstance != null)
/* 1991 */       this.materialSolidSimpleInstance.destroy(); 
/* 1992 */     if (instanceSolid != null) {
/*      */       
/* 1994 */       this.materialSolidSimpleInstance = instanceSolid.duplicate();
/*      */     }
/*      */     else {
/*      */       
/* 1998 */       this.materialSolidSimpleInstance = null;
/*      */     } 
/*      */     
/* 2001 */     if (this.hasGPUSkinning && this.bones != null) {
/* 2002 */       updateBoneBuffers();
/*      */     }
/*      */   }
/*      */   
/*      */   public void setMaterialRareInstance(MaterialInstance instanceRare) {
/* 2007 */     if (this.materialRareInstance != null)
/* 2008 */       this.materialRareInstance.destroy(); 
/* 2009 */     if (instanceRare != null) {
/*      */       
/* 2011 */       this.materialRareInstance = instanceRare.duplicate();
/*      */     }
/*      */     else {
/*      */       
/* 2015 */       this.materialRareInstance = null;
/*      */     } 
/*      */     
/* 2018 */     if (this.hasGPUSkinning && this.bones != null) {
/* 2019 */       updateBoneBuffers();
/*      */     }
/*      */   }
/*      */   
/*      */   public final MaterialInstance getMaterialInstance() {
/* 2024 */     return this.materialInstance;
/*      */   }
/*      */ 
/*      */   
/*      */   public final MaterialInstance getMaterialDeferredInstance() {
/* 2029 */     return this.materialDeferredInstance;
/*      */   }
/*      */ 
/*      */   
/*      */   public final MaterialInstance getMaterialDeferredInstancingInstance() {
/* 2034 */     return this.materialDeferredInstancingInstance;
/*      */   }
/*      */ 
/*      */   
/*      */   public final MaterialInstance getMaterialDeferredRareInstance() {
/* 2039 */     return this.materialDeferredRareInstance;
/*      */   }
/*      */ 
/*      */   
/*      */   public final MaterialInstance getMaterialSolidInstance() {
/* 2044 */     return this.materialSolidInstance;
/*      */   }
/*      */ 
/*      */   
/*      */   public final MaterialInstance getMaterialSolidSimpleInstance() {
/* 2049 */     return this.materialSolidSimpleInstance;
/*      */   }
/*      */ 
/*      */   
/*      */   public final MaterialInstance getMaterialReflectionInstance() {
/* 2054 */     return this.materialReflectionInstance;
/*      */   }
/*      */ 
/*      */   
/*      */   public final MaterialInstance getMaterialReflectionInstancingInstance() {
/* 2059 */     return this.materialReflectionInstancingInstance;
/*      */   }
/*      */ 
/*      */   
/*      */   public final MaterialInstance getMaterialRareInstance() {
/* 2064 */     return (this.materialRareInstance != null) ? this.materialRareInstance : this.materialInstance;
/*      */   }
/*      */ 
/*      */   
/*      */   public final MaterialInstance getMaterialShadowInstance(ModelRenderMode mode) {
/* 2069 */     return (mode == ModelRenderMode.RENDER_SHADOW) ? this.materialShadowInstance : this.materialShadowAlphaTestInstance;
/*      */   }
/*      */ 
/*      */   
/*      */   public final MaterialInstance getMaterialShadowInstancedInstance() {
/* 2074 */     return this.materialShadowInstancedInstance;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setDefaultMaterial() {
/* 2079 */     if (this.materialInstance != null)
/*      */       return; 
/* 2081 */     if (Options.useGLSL.disabled())
/*      */       return; 
/* 2083 */     if (this.hasWeightBuffer && Material.gpuSkinningSupported()) {
/*      */       
/* 2085 */       if (GLHelper.useDeferredShading())
/*      */       {
/* 2087 */         setMaterialDeferredInstance(Material.load("material.gbuffer.skin").instance());
/* 2088 */         setMaterialDeferredRareInstance(Material.load("material.gbuffer.skin", "#define USE_RARITY").instance());
/*      */         
/* 2090 */         setMaterialInstance(Material.load("material.forward_dirlight_skin").instance());
/* 2091 */         setMaterialRareInstance(Material.load("material.forward_dirlight_skin").instance());
/*      */         
/* 2093 */         setMaterialReflectionInstance(Material.load("material.forward_dirlight_skin", "#define PLANE_REFLECTION").instance());
/*      */         
/* 2095 */         setMaterialSolidInstance(Material.load("material.mesh.skin_solid").instance());
/* 2096 */         setMaterialSolidSimpleInstance(Material.load("material.simple.solid_skin").instance());
/*      */       }
/*      */       else
/*      */       {
/* 2100 */         setMaterialInstance(Material.load("material.mesh.skin").instance());
/* 2101 */         setMaterialSolidInstance(Material.load("material.mesh.skin_solid").instance());
/* 2102 */         setMaterialRareInstance(Material.load("material.mesh.skin_rare").instance());
/*      */       }
/*      */     
/* 2105 */     } else if (!this.hasWeightBuffer) {
/*      */       
/* 2107 */       if (GLHelper.useDeferredShading()) {
/*      */         
/* 2109 */         setMaterialDeferredInstance(Material.load("material.gbuffer.static").instance());
/* 2110 */         if (GLHelper.useInstancing())
/* 2111 */           setMaterialDeferredInstancingInstance(Material.load("material.gbuffer.static", "#define USE_INSTANCING").instance()); 
/* 2112 */         setMaterialDeferredRareInstance(Material.load("material.gbuffer.static", "#define USE_RARITY").instance());
/*      */         
/* 2114 */         setMaterialInstance(Material.load("material.forward_dirlight").instance());
/* 2115 */         setMaterialRareInstance(Material.load("material.forward_dirlight").instance());
/*      */         
/* 2117 */         setMaterialReflectionInstance(Material.load("material.forward_dirlight", "#define PLANE_REFLECTION").instance());
/* 2118 */         setMaterialReflectionInstancingInstance(Material.load("material.forward_dirlight", "#define PLANE_REFLECTION \n#define USE_INSTANCING").instance());
/*      */         
/* 2120 */         setMaterialSolidInstance(Material.load("material.mesh.static_solid").instance());
/* 2121 */         setMaterialSolidSimpleInstance(Material.load("material.simple.solid").instance());
/*      */       }
/*      */       else {
/*      */         
/* 2125 */         setMaterialInstance(Material.load("material.mesh.static").instance());
/* 2126 */         setMaterialSolidInstance(Material.load("material.mesh.static_solid").instance());
/* 2127 */         setMaterialRareInstance(Material.load("material.mesh.static_rare").instance());
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void setMaskedMaterial() {
/* 2134 */     if (this.materialInstance != null)
/*      */       return; 
/* 2136 */     if (Options.useGLSL.disabled())
/*      */       return; 
/* 2138 */     this.masked = true;
/* 2139 */     if (this.hasWeightBuffer && Material.gpuSkinningSupported()) {
/*      */       
/* 2141 */       if (GLHelper.useDeferredShading())
/*      */       {
/* 2143 */         setMaterialDeferredInstance(Material.load("material.gbuffer.skin_mask").instance());
/* 2144 */         setMaterialDeferredRareInstance(Material.load("material.gbuffer.skin_mask", "#define USE_RARITY").instance());
/*      */         
/* 2146 */         setMaterialInstance(Material.load("material.forward_dirlight_skin").instance());
/* 2147 */         setMaterialRareInstance(Material.load("material.forward_dirlight_skin").instance());
/*      */         
/* 2149 */         setMaterialReflectionInstance(Material.load("material.forward_dirlight_skin", "#define PLANE_REFLECTION").instance());
/*      */         
/* 2151 */         setMaterialSolidInstance(Material.load("material.mesh.skin_solid").instance());
/* 2152 */         setMaterialSolidSimpleInstance(Material.load("material.simple.solid_skin").instance());
/*      */       }
/*      */       else
/*      */       {
/* 2156 */         setMaterialInstance(Material.load("material.mesh.masked.skin").instance());
/* 2157 */         setMaterialSolidInstance(Material.load("material.mesh.skin_solid").instance());
/* 2158 */         setMaterialRareInstance(Material.load("material.mesh.masked.skin_rare").instance());
/*      */       }
/*      */     
/* 2161 */     } else if (!this.hasWeightBuffer) {
/*      */       
/* 2163 */       if (GLHelper.useDeferredShading()) {
/*      */         
/* 2165 */         setMaterialDeferredInstance(Material.load("material.gbuffer.mask").instance());
/* 2166 */         if (GLHelper.useInstancing())
/* 2167 */           setMaterialDeferredInstancingInstance(Material.load("material.gbuffer.mask", "#define USE_INSTANCING").instance()); 
/* 2168 */         setMaterialDeferredRareInstance(Material.load("material.gbuffer.mask", "#define USE_RARITY").instance());
/*      */         
/* 2170 */         setMaterialInstance(Material.load("material.forward_dirlight").instance());
/* 2171 */         setMaterialRareInstance(Material.load("material.forward_dirlight").instance());
/*      */         
/* 2173 */         setMaterialReflectionInstance(Material.load("material.forward_dirlight", "#define PLANE_REFLECTION").instance());
/* 2174 */         setMaterialReflectionInstancingInstance(Material.load("material.forward_dirlight", "#define PLANE_REFLECTION \n#define USE_INSTANCING").instance());
/*      */         
/* 2176 */         setMaterialSolidInstance(Material.load("material.mesh.static_solid").instance());
/* 2177 */         setMaterialSolidSimpleInstance(Material.load("material.simple.solid").instance());
/*      */       }
/*      */       else {
/*      */         
/* 2181 */         setMaterialInstance(Material.load("material.mesh.masked.static").instance());
/* 2182 */         setMaterialSolidInstance(Material.load("material.mesh.static_solid").instance());
/* 2183 */         setMaterialRareInstance(Material.load("material.mesh.masked_rare").instance());
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void setVegetationMaterial() {
/* 2190 */     if (Options.useGLSL.disabled())
/*      */       return; 
/* 2192 */     setMaterialInstance(Material.load("material.mesh.vegetation").instance());
/* 2193 */     setMaterialSolidInstance(Material.load("material.mesh.static_solid").instance());
/* 2194 */     setMaterialRareInstance(null);
/*      */   }
/*      */ 
/*      */   
/*      */   public void setOptimized(boolean optimized) {
/* 2199 */     this.isOptimized = optimized;
/*      */   }
/*      */ 
/*      */   
/*      */   public final boolean hasGPUSkinning() {
/* 2204 */     return this.hasGPUSkinning;
/*      */   }
/*      */ 
/*      */   
/*      */   public final boolean isMasked() {
/* 2209 */     return this.masked;
/*      */   }
/*      */ 
/*      */   
/*      */   public final void updateBoneBuffers() {
/* 2214 */     if (this.materialInstance == null) {
/*      */       return;
/*      */     }
/* 2217 */     int numBoneParams = this.materialInstance.getUniformDimension(StateUniformManager.UNIFORM_NAME_BONES) / 8;
/* 2218 */     if (numBoneParams == 0) {
/* 2219 */       numBoneParams = (this.bones.length > 100) ? this.bones.length : 100;
/*      */     }
/* 2221 */     Joint[] bonesArray = this.bones;
/* 2222 */     DualQuaternionBuffer boneBuffer = this.boneDQ;
/* 2223 */     if (boneBuffer == null)
/* 2224 */       this.boneDQ = boneBuffer = new DualQuaternionBuffer(numBoneParams); 
/* 2225 */     boneBuffer.setNumNodes(numBoneParams);
/*      */     
/* 2227 */     Quaternion curRotation = new Quaternion();
/* 2228 */     Quaternion invBindRotation = new Quaternion();
/* 2229 */     Vector3f translation = new Vector3f();
/*      */     
/* 2231 */     if (bonesArray != null) for (Joint joint : bonesArray) {
/*      */         
/* 2233 */         if (joint.getBoneIndex() < numBoneParams) {
/*      */ 
/*      */           
/* 2236 */           Matrix4f curMatrix = joint.getBindMatrix();
/* 2237 */           Matrix4f invbindMatrix = joint.getOriginalInvertBindMatrix();
/*      */           
/* 2239 */           curRotation.fromRotationMatrix(curMatrix.m00, curMatrix.m01, curMatrix.m02, curMatrix.m10, curMatrix.m11, curMatrix.m12, curMatrix.m20, curMatrix.m21, curMatrix.m22);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 2245 */           invBindRotation.fromRotationMatrix(invbindMatrix.m00, invbindMatrix.m01, invbindMatrix.m02, invbindMatrix.m10, invbindMatrix.m11, invbindMatrix.m12, invbindMatrix.m20, invbindMatrix.m21, invbindMatrix.m22);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 2251 */           translation.set(invbindMatrix.m03, invbindMatrix.m13, invbindMatrix.m23);
/* 2252 */           curRotation.mult(translation, translation);
/*      */           
/* 2254 */           translation.x += curMatrix.m03;
/* 2255 */           translation.y += curMatrix.m13;
/* 2256 */           translation.z += curMatrix.m23;
/*      */           
/* 2258 */           curRotation.mult(invBindRotation, invBindRotation);
/*      */           
/* 2260 */           boneBuffer.setNodeTransform(joint.getBoneIndex(), invBindRotation.x, invBindRotation.y, invBindRotation.z, invBindRotation.w, translation.x, translation.y, translation.z);
/*      */         } 
/*      */       } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2268 */     boneBuffer.buffer.clear();
/*      */     
/* 2270 */     if (this.materialInstance != null)
/* 2271 */       this.materialInstance.bindUniformFloat(StateUniformManager.UNIFORM_NAME_BONES, boneBuffer.buffer); 
/* 2272 */     if (this.materialDeferredInstance != null)
/* 2273 */       this.materialDeferredInstance.bindUniformFloat(StateUniformManager.UNIFORM_NAME_BONES, boneBuffer.buffer); 
/* 2274 */     if (this.materialDeferredRareInstance != null)
/* 2275 */       this.materialDeferredRareInstance.bindUniformFloat(StateUniformManager.UNIFORM_NAME_BONES, boneBuffer.buffer); 
/* 2276 */     if (this.materialReflectionInstance != null)
/* 2277 */       this.materialReflectionInstance.bindUniformFloat(StateUniformManager.UNIFORM_NAME_BONES, boneBuffer.buffer); 
/* 2278 */     if (this.materialSolidInstance != null)
/* 2279 */       this.materialSolidInstance.bindUniformFloat(StateUniformManager.UNIFORM_NAME_BONES, boneBuffer.buffer); 
/* 2280 */     if (this.materialSolidSimpleInstance != null)
/* 2281 */       this.materialSolidSimpleInstance.bindUniformFloat(StateUniformManager.UNIFORM_NAME_BONES, boneBuffer.buffer); 
/* 2282 */     if (this.materialRareInstance != null)
/* 2283 */       this.materialRareInstance.bindUniformFloat(StateUniformManager.UNIFORM_NAME_BONES, boneBuffer.buffer); 
/* 2284 */     if (this.materialShadowInstance != null)
/* 2285 */       this.materialShadowInstance.bindUniformFloat(StateUniformManager.UNIFORM_NAME_BONES, boneBuffer.buffer); 
/* 2286 */     if (this.materialShadowAlphaTestInstance != null) {
/* 2287 */       this.materialShadowAlphaTestInstance.bindUniformFloat(StateUniformManager.UNIFORM_NAME_BONES, boneBuffer.buffer);
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public void calculateSkin() {
/* 2293 */     if (hasGPUSkinning()) {
/*      */       
/* 2295 */       updateBoneBuffers();
/*      */       
/*      */       return;
/*      */     } 
/* 2299 */     if (this.vertBuffer == null || this.vertBuffer.buffer == null || this.bones == null || this.weightBuffer == null || this.weightBuffer.buffer == null) {
/*      */       return;
/*      */     }
/* 2302 */     if (this.vertBuffer.getRefCount() > 1) {
/*      */ 
/*      */       
/* 2305 */       SharedFloatBuffer oldBuffer = this.vertBuffer;
/* 2306 */       this.vertBuffer = new SharedFloatBuffer(BufferUtil.clone(oldBuffer.buffer));
/* 2307 */       oldBuffer.release();
/*      */     } 
/*      */     
/* 2310 */     boolean doNormals = false;
/* 2311 */     if (this.hasNormalBuffer && this.normalBuffer != null && this.normalBuffer.getRefCount() > 1) {
/*      */ 
/*      */       
/* 2314 */       SharedFloatBuffer oldBuffer = this.normalBuffer;
/* 2315 */       this.normalBuffer = new SharedFloatBuffer(BufferUtil.clone(oldBuffer.buffer));
/* 2316 */       oldBuffer.release();
/*      */       
/* 2318 */       doNormals = true;
/*      */     } 
/*      */     
/* 2321 */     FloatBuffer vertBufferReal = this.vertBuffer.buffer;
/* 2322 */     FloatBuffer normalBufferReal = doNormals ? this.normalBuffer.buffer : null;
/*      */     
/* 2324 */     int numVertex = getVertexCount();
/* 2325 */     for (int i = 0; i < numVertex; i++) {
/*      */       
/* 2327 */       this.resultVertex.x = 0.0F;
/* 2328 */       this.resultVertex.y = 0.0F;
/* 2329 */       this.resultVertex.z = 0.0F;
/*      */       
/* 2331 */       this.calcVertex.x = this.originalVertBuffer[i * 3 + 0];
/* 2332 */       this.calcVertex.y = this.originalVertBuffer[i * 3 + 1];
/* 2333 */       this.calcVertex.z = this.originalVertBuffer[i * 3 + 2];
/*      */       
/* 2335 */       getBindmatrix().mult(this.calcVertex, this.calcVertex);
/*      */       
/* 2337 */       if (doNormals) {
/*      */         
/* 2339 */         this.calcNormal.x = this.originalNormalBuffer[i * 3 + 0];
/* 2340 */         this.calcNormal.y = this.originalNormalBuffer[i * 3 + 1];
/* 2341 */         this.calcNormal.z = this.originalNormalBuffer[i * 3 + 2];
/*      */       } 
/*      */       
/* 2344 */       this.resultNormal.x = 0.0F;
/* 2345 */       this.resultNormal.y = 0.0F;
/* 2346 */       this.resultNormal.z = 0.0F;
/*      */       
/* 2348 */       for (int x = 0; x < 4; x++) {
/*      */         
/* 2350 */         float jointWeight = this.weightBuffer.buffer.get(i * 4 + x);
/* 2351 */         if (jointWeight <= 0.0F) {
/*      */           break;
/*      */         }
/* 2354 */         short jointIdx = this.boneBuffer.buffer.get(i * 4 + x);
/* 2355 */         Joint joint = this.bones[jointIdx];
/*      */         
/* 2357 */         joint.getBindMatrix().mult(joint.getOriginalInvertBindMatrix(), this.skinningMatrix);
/*      */         
/* 2359 */         this.resultVertex.x += (this.skinningMatrix.m00 * this.calcVertex.x + this.skinningMatrix.m01 * this.calcVertex.y + this.skinningMatrix.m02 * this.calcVertex.z + this.skinningMatrix.m03) * jointWeight;
/* 2360 */         this.resultVertex.y += (this.skinningMatrix.m10 * this.calcVertex.x + this.skinningMatrix.m11 * this.calcVertex.y + this.skinningMatrix.m12 * this.calcVertex.z + this.skinningMatrix.m13) * jointWeight;
/* 2361 */         this.resultVertex.z += (this.skinningMatrix.m20 * this.calcVertex.x + this.skinningMatrix.m21 * this.calcVertex.y + this.skinningMatrix.m22 * this.calcVertex.z + this.skinningMatrix.m23) * jointWeight;
/*      */         
/* 2363 */         if (doNormals) {
/*      */           
/* 2365 */           this.resultNormal.x += (this.skinningMatrix.m00 * this.calcNormal.x + this.skinningMatrix.m01 * this.calcNormal.y + this.skinningMatrix.m02 * this.calcNormal.z) * jointWeight;
/* 2366 */           this.resultNormal.y += (this.skinningMatrix.m10 * this.calcNormal.x + this.skinningMatrix.m11 * this.calcNormal.y + this.skinningMatrix.m12 * this.calcNormal.z) * jointWeight;
/* 2367 */           this.resultNormal.z += (this.skinningMatrix.m20 * this.calcNormal.x + this.skinningMatrix.m21 * this.calcNormal.y + this.skinningMatrix.m22 * this.calcNormal.z) * jointWeight;
/*      */         } 
/*      */         
/* 2370 */         if (jointWeight >= 1.0F) {
/*      */           break;
/*      */         }
/*      */       } 
/* 2374 */       getInvertBindmatrix().mult(this.resultVertex, this.resultVertex);
/*      */       
/* 2376 */       vertBufferReal.put(i * 3 + 0, this.resultVertex.x);
/* 2377 */       vertBufferReal.put(i * 3 + 1, this.resultVertex.y);
/* 2378 */       vertBufferReal.put(i * 3 + 2, this.resultVertex.z);
/*      */       
/* 2380 */       if (doNormals) {
/*      */         
/* 2382 */         this.resultNormal.normalizeLocal();
/* 2383 */         normalBufferReal.put(i * 3 + 0, this.resultNormal.x);
/* 2384 */         normalBufferReal.put(i * 3 + 1, this.resultNormal.y);
/* 2385 */         normalBufferReal.put(i * 3 + 2, this.resultNormal.z);
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/* 2390 */     vertBufferReal.rewind();
/* 2391 */     if (doNormals) {
/* 2392 */       normalBufferReal.rewind();
/*      */     }
/* 2394 */     this.delayUpdateCloneVBO = true;
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\model\collada\importer\TriangleMesh.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */