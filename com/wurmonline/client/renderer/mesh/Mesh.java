/*     */ package com.wurmonline.client.renderer.mesh;
/*     */ import com.wurmonline.client.renderer.Color;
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
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ import com.wurmonline.client.util.GLHelper;
/*     */ 
/*     */ public class Mesh {
/*     */   private VertexBuffer vertex;
/*     */   private IndexBuffer index;
/*     */   private MaterialInstance material;
/*     */   private MaterialInstance materialDeferred;
/*     */   private MaterialInstance materialSolid;
/*     */   private MaterialInstance materialRare;
/*     */   private MaterialInstance materialReflection;
/*     */   private MaterialInstance shadowMaterial;
/*     */   private ColladaMaterial colladaMaterial;
/*     */   private Texture texture;
/*     */   private Texture normalmap;
/*     */   private Matrix modelMatrix;
/*     */   private final RenderState renderState;
/*     */   
/*     */   public enum LODLevel {
/*  32 */     FULLDETAIL,
/*  33 */     LOD1,
/*  34 */     LOD2,
/*  35 */     LOD3;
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
/*  53 */   private final Volume volume = new Volume();
/*     */   
/*     */   private VolumeLightManager lightManager;
/*     */   
/*     */   public Mesh(World world) {
/*  58 */     this.modelMatrix = Matrix.createIdentity();
/*     */     
/*  60 */     this.renderState = new RenderState();
/*  61 */     this.renderState.alphatest = Primitive.TestFunc.GREATEREQUAL;
/*  62 */     this.renderState.alphaval = 0.7F;
/*  63 */     this.renderState.depthwrite = true;
/*  64 */     this.renderState.depthtest = Primitive.TestFunc.LESSEQUAL;
/*  65 */     if (GLHelper.useDeferredShading()) {
/*  66 */       this.renderState.blendmode = Primitive.BlendMode.OPAQUE;
/*     */     } else {
/*  68 */       this.renderState.blendmode = Primitive.BlendMode.ALPHABLEND;
/*     */     } 
/*  70 */     if (Options.useGLSL.inCore())
/*     */     {
/*  72 */       if (GLHelper.useDeferredShading()) {
/*  73 */         this.shadowMaterial = Material.load("material.vsm.modern").instance();
/*     */       } else {
/*  75 */         this.shadowMaterial = Material.load("material.vsm").instance();
/*     */       } 
/*     */     }
/*     */   }
/*     */   
/*     */   public Mesh(World world, LightManager masterLightManager) {
/*  81 */     this.modelMatrix = Matrix.createIdentity();
/*     */     
/*  83 */     this.renderState = new RenderState();
/*  84 */     this.renderState.alphatest = Primitive.TestFunc.GREATEREQUAL;
/*  85 */     this.renderState.alphaval = 0.7F;
/*  86 */     this.renderState.depthwrite = true;
/*  87 */     this.renderState.depthtest = Primitive.TestFunc.LESSEQUAL;
/*  88 */     this.renderState.blendmode = Primitive.BlendMode.ALPHABLEND;
/*     */     
/*  90 */     if (Options.useGLSL.inCore())
/*     */     {
/*  92 */       if (GLHelper.useDeferredShading()) {
/*  93 */         this.shadowMaterial = Material.load("material.vsm.modern").instance();
/*     */       } else {
/*  95 */         this.shadowMaterial = Material.load("material.vsm").instance();
/*     */       } 
/*     */     }
/*  98 */     this.lightManager = new VolumeLightManager(masterLightManager, world, this.volume, false);
/*     */   }
/*     */ 
/*     */   
/*     */   void updateLightManagerVolume() {
/* 103 */     this.lightManager.volumeChanged();
/*     */   }
/*     */ 
/*     */   
/*     */   public void render(Queue queue) {
/* 108 */     render(queue, this.modelMatrix, null, null, this.renderState, ModelRenderMode.RENDER_NORMAL, 0, 0.0F, LODLevel.FULLDETAIL);
/*     */   }
/*     */ 
/*     */   
/*     */   public void renderSoftShadow(Queue queue) {
/* 113 */     if (this.shadowMaterial == null) {
/*     */       return;
/*     */     }
/* 116 */     Primitive primitive = queue.reservePrimitive();
/*     */     
/* 118 */     primitive.copyStateFrom(this.renderState);
/* 119 */     primitive.vertex = this.vertex;
/* 120 */     primitive.type = Primitive.Type.TRIANGLES;
/* 121 */     primitive.offset = 0;
/*     */     
/* 123 */     primitive.texture[0] = null;
/* 124 */     primitive.texture[1] = null;
/*     */     
/* 126 */     primitive.texenv[0] = Primitive.TexEnv.MODULATE;
/* 127 */     primitive.texturematrix = null;
/*     */     
/* 129 */     if (this.index != null) {
/*     */       
/* 131 */       primitive.index = this.index;
/* 132 */       primitive.num = this.index.getNumIndex() / 3;
/*     */     }
/*     */     else {
/*     */       
/* 136 */       primitive.index = null;
/* 137 */       primitive.num = this.vertex.getNumVertex() / 3;
/*     */     } 
/*     */     
/* 140 */     primitive.lightManager = null;
/* 141 */     primitive.program = this.shadowMaterial.getProgram();
/* 142 */     primitive.bindings = this.shadowMaterial.getProgramBindings(primitive.program);
/*     */     
/* 144 */     queue.queue(primitive, this.modelMatrix);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void render(Queue queue, Matrix matrix, Color color, Color emissive, RenderState state, ModelRenderMode mode, int rarity, float fraction, LODLevel lodLevel) {
/* 150 */     boolean isRare = (rarity > 0);
/* 151 */     MaterialInstance currentMaterial = (mode == ModelRenderMode.RENDER_SOLID) ? this.materialSolid : (queue.isDeferred() ? this.materialDeferred : (queue.isReflection() ? this.materialReflection : (isRare ? this.materialRare : this.material)));
/*     */     
/* 153 */     Primitive primitive = queue.reservePrimitive();
/*     */     
/* 155 */     primitive.copyStateFrom(state);
/* 156 */     primitive.setColor(color);
/* 157 */     primitive.vertex = this.vertex;
/* 158 */     primitive.type = Primitive.Type.TRIANGLES;
/* 159 */     primitive.offset = 0;
/*     */     
/* 161 */     if (mode == ModelRenderMode.RENDER_NORMAL) {
/*     */       
/* 163 */       primitive.rarity = ((isRare && currentMaterial != null) || queue.isDeferred()) ? 0 : rarity;
/* 164 */       primitive.materialInstance = currentMaterial;
/*     */       
/* 166 */       primitive.texture[0] = this.texture;
/*     */ 
/*     */       
/* 169 */       if (!queue.isDeferred() && primitive.texture[0] != null && primitive.texture[0].hasAlpha() && primitive.blendmode == Primitive.BlendMode.OPAQUE) {
/*     */         
/* 171 */         primitive.blendmode = Primitive.BlendMode.ALPHABLEND;
/* 172 */         primitive.alphatest = Primitive.TestFunc.GREATER;
/* 173 */         primitive.alphaval = 0.5F;
/*     */       } 
/*     */       
/* 176 */       primitive.emissive = emissive;
/*     */       
/* 178 */       if (currentMaterial != null) {
/* 179 */         primitive.texture[1] = StateUniformManager.get().getShadowMap();
/*     */       } else {
/* 181 */         primitive.texture[1] = null;
/*     */       } 
/* 183 */       primitive.lightManager = (LightManager)queue.getPrimaryLightManager();
/*     */       
/* 185 */       if (GLHelper.useNormalMaps())
/*     */       {
/* 187 */         primitive.texture[3] = this.normalmap;
/*     */       }
/*     */     }
/*     */     else {
/*     */       
/* 192 */       primitive.texture[0] = null;
/* 193 */       primitive.texture[1] = null;
/* 194 */       primitive.lightManager = null;
/*     */     } 
/*     */     
/* 197 */     if (this.colladaMaterial != null) {
/*     */       
/* 199 */       if (this.colladaMaterial.getEmissive() != null)
/*     */       {
/* 201 */         primitive.emissive = this.colladaMaterial.getEmissive();
/*     */       }
/* 203 */       if (this.colladaMaterial.getSpecular() != null && this.colladaMaterial.getShininess() > 0.0F) {
/*     */         
/* 205 */         primitive.specular = this.colladaMaterial.getSpecular();
/* 206 */         primitive.shininess = this.colladaMaterial.getShininess();
/*     */       } 
/*     */     } 
/*     */     
/* 210 */     primitive.texenv[0] = Primitive.TexEnv.MODULATE;
/* 211 */     primitive.texturematrix = null;
/*     */     
/* 213 */     if (this.index != null) {
/*     */       
/* 215 */       primitive.index = this.index;
/* 216 */       primitive.num = this.index.getNumIndex() / 3;
/*     */     }
/*     */     else {
/*     */       
/* 220 */       primitive.index = null;
/* 221 */       primitive.num = this.vertex.getNumVertex() / 3;
/*     */     } 
/*     */     
/* 224 */     primitive.program = (currentMaterial != null) ? currentMaterial.getProgram() : null;
/* 225 */     primitive.bindings = (currentMaterial != null) ? currentMaterial.getProgramBindings(primitive.program) : null;
/*     */     
/* 227 */     if (mode == ModelRenderMode.RENDER_WORLD_NORMALS) {
/*     */       
/* 229 */       primitive.program = ItemPlacer.placingProgram;
/* 230 */       primitive.bindings = null;
/*     */     } 
/*     */     
/* 233 */     if (primitive.lightManager != null)
/*     */     {
/* 235 */       primitive.numSecondaryLights = LightManager.getMaxSecondaryLights(primitive.lightManager, 0, primitive.program);
/*     */     }
/* 237 */     queue.queue(primitive, matrix);
/*     */   }
/*     */ 
/*     */   
/*     */   public VertexBuffer getVertexBuffer() {
/* 242 */     return this.vertex;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVertexBuffer(VertexBuffer vertex) {
/* 247 */     if (this.vertex != null)
/* 248 */       this.vertex.delete(); 
/* 249 */     this.vertex = vertex;
/* 250 */     if (this.vertex != null) {
/* 251 */       this.vertex.reference();
/*     */     }
/*     */   }
/*     */   
/*     */   public IndexBuffer getIndexBuffer() {
/* 256 */     return this.index;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setIndexBuffer(IndexBuffer index) {
/* 261 */     if (this.index != null)
/* 262 */       this.index.delete(); 
/* 263 */     this.index = index;
/* 264 */     if (this.index != null) {
/* 265 */       this.index.reference();
/*     */     }
/*     */   }
/*     */   
/*     */   public Material getMaterial() {
/* 270 */     return this.material.getMaterial();
/*     */   }
/*     */ 
/*     */   
/*     */   public void setMaterial(Material material, Material deferred, Material solid, Material rare, Material reflection) {
/* 275 */     this.material = (material != null) ? material.instance() : null;
/* 276 */     this.materialDeferred = (deferred != null) ? deferred.instance() : null;
/* 277 */     this.materialSolid = (solid != null) ? solid.instance() : null;
/* 278 */     this.materialRare = (rare != null) ? rare.instance() : null;
/* 279 */     this.materialReflection = (reflection != null) ? reflection.instance() : null;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setColladaMaterial(ColladaMaterial colladaMaterial) {
/* 284 */     this.colladaMaterial = colladaMaterial;
/*     */   }
/*     */ 
/*     */   
/*     */   public Texture getTexture() {
/* 289 */     return this.texture;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setTexture(Texture texture) {
/* 294 */     this.texture = texture;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setNormalmap(Texture normalmap) {
/* 299 */     this.normalmap = normalmap;
/*     */   }
/*     */ 
/*     */   
/*     */   public Matrix getMatrix() {
/* 304 */     return this.modelMatrix;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setMatrix(Matrix matrix) {
/* 309 */     this.modelMatrix = new Matrix(matrix);
/*     */   }
/*     */ 
/*     */   
/*     */   public final Volume getVolume() {
/* 314 */     return this.volume;
/*     */   }
/*     */ 
/*     */   
/*     */   public final boolean isVisible(Frustum frustum) {
/* 319 */     return getVolume().isVisible(frustum);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setLightManager(VolumeLightManager lightManager) {
/* 324 */     this.lightManager = lightManager;
/*     */   }
/*     */ 
/*     */   
/*     */   public LightManager getLightManager() {
/* 329 */     return (LightManager)this.lightManager;
/*     */   }
/*     */ 
/*     */   
/*     */   public void free() {
/* 334 */     if (this.vertex != null)
/* 335 */       this.vertex.delete(); 
/* 336 */     if (this.index != null)
/* 337 */       this.index.delete(); 
/* 338 */     if (this.material != null) {
/* 339 */       this.material.destroy();
/*     */     }
/* 341 */     this.vertex = null;
/* 342 */     this.index = null;
/* 343 */     this.material = null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void finalize() throws Throwable {
/* 349 */     free();
/* 350 */     super.finalize();
/*     */   }
/*     */ 
/*     */   
/*     */   public void renderPlacing(Queue queue) {
/* 355 */     render(queue, this.modelMatrix, null, null, this.renderState, ModelRenderMode.RENDER_WORLD_NORMALS, 0, 0.0F, LODLevel.FULLDETAIL);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\mesh\Mesh.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */