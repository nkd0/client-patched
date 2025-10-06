/*     */ package com.wurmonline.client.renderer;
/*     */ 
/*     */ import com.wurmonline.client.GameCrashedException;
/*     */ import com.wurmonline.client.renderer.shaders.Program;
/*     */ import com.wurmonline.client.renderer.shaders.ProgramBindings;
/*     */ import com.wurmonline.client.renderer.shaders.StateUniformManager;
/*     */ import com.wurmonline.client.renderer.shaders.Uniform;
/*     */ import java.nio.FloatBuffer;
/*     */ import org.lwjgl.BufferUtils;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class MaterialInstance
/*     */ {
/*  18 */   private Material material = null;
/*  19 */   private ProgramBindings bindings = null;
/*  20 */   private FloatBuffer rarity = null;
/*     */ 
/*     */ 
/*     */   
/*     */   private MaterialInstance() {}
/*     */ 
/*     */   
/*     */   private MaterialInstance(Material material) {
/*  28 */     this.material = material;
/*  29 */     this.material.ref();
/*     */     
/*  31 */     bindDefaults();
/*  32 */     bindBuiltins();
/*     */   }
/*     */ 
/*     */   
/*     */   private void bindDefaults() {
/*  37 */     Program program = this.material.getProgram();
/*  38 */     if (program != null) {
/*  39 */       bindDefaultsByProgram(program);
/*     */     }
/*     */   }
/*     */   
/*     */   private void bindDefaultsByProgram(Program program) {
/*  44 */     Uniform[] uniforms = program.getUniforms();
/*  45 */     ProgramBindings bind = this.bindings;
/*  46 */     if (bind == null) {
/*     */       
/*  48 */       bind = new ProgramBindings();
/*  49 */       this.bindings = bind;
/*     */     } 
/*  51 */     for (Uniform uniform : uniforms) {
/*     */       
/*  53 */       if (uniform != null)
/*     */       {
/*  55 */         if (uniform.getName().equalsIgnoreCase(StateUniformManager.UNIFORM_NAME_TEX0)) {
/*  56 */           bind.bindUniformSampler(uniform.getLocation(), 0);
/*  57 */         } else if (uniform.getName().equalsIgnoreCase(StateUniformManager.UNIFORM_NAME_TEX1)) {
/*  58 */           bind.bindUniformSampler(uniform.getLocation(), 1);
/*  59 */         } else if (uniform.getName().equalsIgnoreCase(StateUniformManager.UNIFORM_NAME_TEX2)) {
/*  60 */           bind.bindUniformSampler(uniform.getLocation(), 2);
/*  61 */         } else if (uniform.getName().equalsIgnoreCase(StateUniformManager.UNIFORM_NAME_TEX3)) {
/*  62 */           bind.bindUniformSampler(uniform.getLocation(), 3);
/*     */         }  } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private void bindBuiltins() {
/*  68 */     Program program = this.material.getProgram();
/*  69 */     if (program != null) {
/*  70 */       bindBuiltinsByProgram(program);
/*     */     }
/*     */   }
/*     */   
/*     */   private void bindBuiltinsByProgram(Program program) {
/*  75 */     Uniform[] uniforms = program.getUniforms();
/*  76 */     ProgramBindings bind = this.bindings;
/*  77 */     if (bind == null) {
/*     */       
/*  79 */       bind = new ProgramBindings();
/*  80 */       this.bindings = bind;
/*     */     } 
/*  82 */     for (Uniform uniform : uniforms) {
/*     */       
/*  84 */       if (uniform != null)
/*     */       {
/*  86 */         if (uniform.getName().equalsIgnoreCase(StateUniformManager.UNIFORM_NAME_SYSTEM)) {
/*     */           
/*  88 */           ProgramBindings.UniformBindingFloat bindFloat = bind.bindUniformFloat(uniform.getLocation(), uniform.getDimension(), uniform.getType());
/*  89 */           if (bindFloat != null)
/*     */           {
/*  91 */             bindFloat.builtin = 1;
/*  92 */             bindFloat.values = StateUniformManager.get().getSystem();
/*     */           }
/*     */         
/*  95 */         } else if (uniform.getName().equalsIgnoreCase(StateUniformManager.UNIFORM_NAME_TIME)) {
/*     */           
/*  97 */           ProgramBindings.UniformBindingFloat bindFloat = bind.bindUniformFloat(uniform.getLocation(), uniform.getDimension(), uniform.getType());
/*  98 */           if (bindFloat != null)
/*     */           {
/* 100 */             bindFloat.builtin = 2;
/* 101 */             bindFloat.values = StateUniformManager.get().getTime();
/*     */           }
/*     */         
/* 104 */         } else if (uniform.getName().equalsIgnoreCase(StateUniformManager.UNIFORM_NAME_WIND)) {
/*     */           
/* 106 */           ProgramBindings.UniformBindingFloat bindFloat = bind.bindUniformFloat(uniform.getLocation(), uniform.getDimension(), uniform.getType());
/* 107 */           if (bindFloat != null)
/*     */           {
/* 109 */             bindFloat.builtin = 2;
/* 110 */             bindFloat.values = StateUniformManager.get().getWind();
/*     */           }
/*     */         
/* 113 */         } else if (uniform.getName().equalsIgnoreCase(StateUniformManager.UNIFORM_NAME_SHADOWVIEW)) {
/*     */           
/* 115 */           ProgramBindings.UniformBindingFloat bindFloat = bind.bindUniformMatrix(uniform.getLocation(), uniform.getDimension(), uniform.getType());
/* 116 */           if (bindFloat != null)
/*     */           {
/* 118 */             bindFloat.builtin = 3;
/* 119 */             bindFloat.values = StateUniformManager.get().getShadowViewMatrix();
/*     */           }
/*     */         
/* 122 */         } else if (uniform.getName().equalsIgnoreCase(StateUniformManager.UNIFORM_NAME_SHADOWPROJ)) {
/*     */           
/* 124 */           ProgramBindings.UniformBindingFloat bindFloat = bind.bindUniformMatrix(uniform.getLocation(), uniform.getDimension(), uniform.getType());
/* 125 */           if (bindFloat != null)
/*     */           {
/* 127 */             bindFloat.builtin = 4;
/* 128 */             bindFloat.values = StateUniformManager.get().getShadowProjectionMatrix();
/*     */           }
/*     */         
/* 131 */         } else if (uniform.getName().equalsIgnoreCase(StateUniformManager.UNIFORM_NAME_SHADOWPARAMS)) {
/*     */           
/* 133 */           ProgramBindings.UniformBindingFloat bindFloat = bind.bindUniformFloat(uniform.getLocation(), uniform.getDimension(), uniform.getType());
/* 134 */           if (bindFloat != null)
/*     */           {
/* 136 */             bindFloat.builtin = 5;
/* 137 */             bindFloat.values = StateUniformManager.get().getShadowParams();
/*     */           }
/*     */         
/* 140 */         } else if (uniform.getName().equalsIgnoreCase(StateUniformManager.UNIFORM_NAME_MODELMATRIX)) {
/*     */           
/* 142 */           ProgramBindings.UniformBindingFloat bindFloat = bind.bindUniformMatrix(uniform.getLocation(), uniform.getDimension(), uniform.getType());
/* 143 */           if (bindFloat != null)
/*     */           {
/* 145 */             bindFloat.builtin = 6;
/* 146 */             bindFloat.values = null;
/*     */           }
/*     */         
/* 149 */         } else if (uniform.getName().equalsIgnoreCase(StateUniformManager.UNIFORM_NAME_PLAYERPOS)) {
/*     */           
/* 151 */           ProgramBindings.UniformBindingFloat bindFloat = bind.bindUniformFloat(uniform.getLocation(), uniform.getDimension(), uniform.getType());
/* 152 */           if (bindFloat != null)
/*     */           {
/* 154 */             bindFloat.builtin = 7;
/* 155 */             bindFloat.values = StateUniformManager.get().getPlayerPos();
/*     */           }
/*     */         
/* 158 */         } else if (uniform.getName().equalsIgnoreCase(StateUniformManager.UNIFORM_NAME_NUMLIGHTS)) {
/*     */           
/* 160 */           ProgramBindings.UniformBindingFloat bindFloat = bind.bindUniformFloat(uniform.getLocation(), uniform.getDimension(), uniform.getType());
/* 161 */           if (bindFloat != null)
/*     */           {
/* 163 */             bindFloat.builtin = 8;
/* 164 */             bindFloat.values = null;
/*     */           }
/*     */         
/* 167 */         } else if (uniform.getName().equalsIgnoreCase(StateUniformManager.UNIFORM_NAME_SECONDARYCOLOR)) {
/*     */           
/* 169 */           ProgramBindings.UniformBindingFloat bindFloat = bind.bindUniformFloat(uniform.getLocation(), uniform.getDimension(), uniform.getType());
/* 170 */           if (bindFloat != null)
/*     */           {
/* 172 */             bindFloat.builtin = 9;
/* 173 */             bindFloat.values = StateUniformManager.get().getSecondaryColor();
/*     */           }
/*     */         
/* 176 */         } else if (uniform.getName().equalsIgnoreCase(StateUniformManager.UNIFORM_NAME_MATERIALCOLOR)) {
/*     */           
/* 178 */           ProgramBindings.UniformBindingFloat bindFloat = bind.bindUniformFloat(uniform.getLocation(), uniform.getDimension(), uniform.getType());
/* 179 */           if (bindFloat != null)
/*     */           {
/* 181 */             bindFloat.builtin = 10;
/* 182 */             bindFloat.values = StateUniformManager.get().getMaterialColor();
/*     */           }
/*     */         
/* 185 */         } else if (uniform.getName().equalsIgnoreCase(StateUniformManager.UNIFORM_NAME_USENORMALMAP)) {
/*     */           
/* 187 */           ProgramBindings.UniformBindingFloat bindFloat = bind.bindUniformFloat(uniform.getLocation(), uniform.getDimension(), uniform.getType());
/* 188 */           if (bindFloat != null)
/*     */           {
/* 190 */             bindFloat.builtin = 11;
/* 191 */             bindFloat.values = StateUniformManager.get().getMaterialColor();
/*     */           }
/*     */         
/* 194 */         } else if (uniform.getName().equalsIgnoreCase(StateUniformManager.UNIFORM_NAME_MVPMATRIX)) {
/*     */           
/* 196 */           ProgramBindings.UniformBindingFloat bindFloat = bind.bindUniformMatrix(uniform.getLocation(), uniform.getDimension(), uniform.getType());
/* 197 */           if (bindFloat != null)
/*     */           {
/* 199 */             bindFloat.builtin = 12;
/* 200 */             bindFloat.values = null;
/*     */           }
/*     */         
/* 203 */         } else if (uniform.getName().equalsIgnoreCase(StateUniformManager.UNIFORM_NAME_COLOR)) {
/*     */           
/* 205 */           ProgramBindings.UniformBindingFloat bindFloat = bind.bindUniformFloat(uniform.getLocation(), uniform.getDimension(), uniform.getType());
/* 206 */           if (bindFloat != null)
/*     */           {
/* 208 */             bindFloat.builtin = 13;
/* 209 */             bindFloat.values = null;
/*     */           }
/*     */         
/* 212 */         } else if (uniform.getName().equalsIgnoreCase(StateUniformManager.UNIFORM_NAME_SSE)) {
/*     */           
/* 214 */           ProgramBindings.UniformBindingFloat bindFloat = bind.bindUniformFloat(uniform.getLocation(), uniform.getDimension(), uniform.getType());
/* 215 */           if (bindFloat != null)
/*     */           {
/* 217 */             bindFloat.builtin = 14;
/* 218 */             bindFloat.values = null;
/*     */           }
/*     */         
/* 221 */         } else if (uniform.getName().equalsIgnoreCase(StateUniformManager.UNIFORM_NAME_RARITY)) {
/*     */           
/* 223 */           ProgramBindings.UniformBindingFloat bindFloat = bind.bindUniformFloat(uniform.getLocation(), uniform.getDimension(), uniform.getType());
/* 224 */           if (bindFloat != null)
/*     */           {
/* 226 */             bindFloat.builtin = 15;
/* 227 */             bindFloat.values = null;
/*     */           }
/*     */         
/* 230 */         } else if (uniform.getName().equalsIgnoreCase(StateUniformManager.UNIFORM_NAME_STIPPLE)) {
/*     */           
/* 232 */           ProgramBindings.UniformBindingFloat bindFloat = bind.bindUniformFloat(uniform.getLocation(), uniform.getDimension(), uniform.getType());
/* 233 */           if (bindFloat != null)
/*     */           {
/* 235 */             bindFloat.builtin = 16;
/* 236 */             bindFloat.values = StateUniformManager.get().getStippleMap();
/*     */           }
/*     */         
/* 239 */         } else if (uniform.getName().equalsIgnoreCase(StateUniformManager.UNIFORM_NAME_SUNLIGHT)) {
/*     */           
/* 241 */           ProgramBindings.UniformBindingFloat bindFloat = bind.bindUniformFloat(uniform.getLocation(), uniform.getDimension(), uniform.getType());
/* 242 */           if (bindFloat != null) {
/*     */             
/* 244 */             bindFloat.builtin = 17;
/* 245 */             bindFloat.values = StateUniformManager.get().getSunData();
/*     */           } 
/*     */         } 
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public Program getProgram() {
/* 253 */     return this.material.getProgram();
/*     */   }
/*     */ 
/*     */   
/*     */   public ProgramBindings getProgramBindings(Program program) {
/* 258 */     return this.bindings;
/*     */   }
/*     */ 
/*     */   
/*     */   public ProgramBindings getProgramBindings() {
/* 263 */     return this.bindings;
/*     */   }
/*     */ 
/*     */   
/*     */   public static MaterialInstance create(Material material) {
/* 268 */     return new MaterialInstance(material);
/*     */   }
/*     */ 
/*     */   
/*     */   public void destroy() {
/* 273 */     this.material.unref();
/* 274 */     this.material = null;
/*     */   }
/*     */ 
/*     */   
/*     */   public MaterialInstance duplicate() {
/* 279 */     MaterialInstance dup = new MaterialInstance();
/*     */     
/* 281 */     dup.material = this.material;
/* 282 */     dup.material.ref();
/*     */     
/* 284 */     dup.bindings = new ProgramBindings(this.bindings);
/*     */     
/* 286 */     return dup;
/*     */   }
/*     */ 
/*     */   
/*     */   private Uniform getUniform(String name) {
/* 291 */     if (this.material == null)
/* 292 */       return null; 
/* 293 */     Program program = this.material.getProgram();
/* 294 */     if (program != null) {
/*     */       
/* 296 */       Uniform uniform = program.getUniformByName(name);
/* 297 */       if (uniform != null) {
/* 298 */         return uniform;
/*     */       }
/*     */     } 
/* 301 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getUniformDimension(String name) {
/* 306 */     if (this.material == null || this.material.getProgram() == null) {
/* 307 */       return 0;
/*     */     }
/* 309 */     Uniform uniform = getUniform(name);
/* 310 */     if (uniform == null) {
/* 311 */       return 0;
/*     */     }
/* 313 */     return uniform.getDimension();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void bindUniformFloat(String name, FloatBuffer values) {
/* 319 */     if (this.material == null || this.material.getProgram() == null) {
/*     */       return;
/*     */     }
/* 322 */     Program program = this.material.getProgram();
/* 323 */     ProgramBindings bind = this.bindings;
/* 324 */     if (bind != null && program != null) {
/*     */       
/* 326 */       Uniform uniform = program.getUniformByName(name);
/* 327 */       if (uniform == null) {
/*     */         return;
/*     */       }
/*     */       
/* 331 */       if (uniform.getDimension() != values.limit()) {
/* 332 */         throw GameCrashedException.forFailure("Binding float uniform size mismatch, wanted " + uniform.getDimension() + " elements, buffer has " + values.limit());
/*     */       }
/* 334 */       ProgramBindings.UniformBindingFloat bindFloat = bind.bindUniformFloat(uniform.getLocation(), uniform.getDimension(), uniform.getType());
/* 335 */       if (bindFloat != null) {
/*     */         
/* 337 */         bindFloat.values = values;
/* 338 */         bindFloat.builtin = 0;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void bindUniformMatrix(String name, FloatBuffer values) {
/* 345 */     if (this.material == null || this.material.getProgram() == null) {
/*     */       return;
/*     */     }
/* 348 */     Program program = this.material.getProgram();
/* 349 */     ProgramBindings bind = this.bindings;
/* 350 */     if (bind != null && program != null) {
/*     */       
/* 352 */       Uniform uniform = program.getUniformByName(name);
/*     */ 
/*     */       
/* 355 */       if (uniform.getDimension() * 4 * 4 != values.limit()) {
/* 356 */         throw GameCrashedException.forFailure("Binding float uniform size mismatch, wanted " + (uniform.getDimension() * 4) + " elements, buffer has " + values.limit());
/*     */       }
/* 358 */       ProgramBindings.UniformBindingFloat bindMatrix = bind.bindUniformMatrix(uniform.getLocation(), uniform.getDimension(), uniform.getType());
/* 359 */       if (bindMatrix != null) {
/*     */         
/* 361 */         bindMatrix.values = values;
/* 362 */         bindMatrix.builtin = 0;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void bindUniformSampler(String name, int unit) {
/* 369 */     if (this.material == null || this.material.getProgram() == null) {
/*     */       return;
/*     */     }
/* 372 */     Program program = this.material.getProgram();
/* 373 */     ProgramBindings bind = this.bindings;
/* 374 */     if (bind != null && program != null) {
/*     */       
/* 376 */       Uniform uniform = program.getUniformByName(name);
/* 377 */       ProgramBindings.UniformBindingSampler bindSampler = (uniform != null) ? bind.bindUniformSampler(uniform.getLocation()) : null;
/* 378 */       if (bindSampler != null) {
/*     */         
/* 380 */         bindSampler.unit = unit;
/* 381 */         bindSampler.builtin = 0;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public final boolean hasGPUSkinning() {
/* 388 */     return (this.material != null) ? this.material.hasGPUSkinning() : false;
/*     */   }
/*     */ 
/*     */   
/*     */   public final Material getMaterial() {
/* 393 */     return this.material;
/*     */   }
/*     */ 
/*     */   
/*     */   public final FloatBuffer makeRarityBuffer(int rarityValue) {
/* 398 */     synchronized (this) {
/*     */       
/* 400 */       if (this.rarity == null)
/* 401 */         this.rarity = BufferUtils.createFloatBuffer(4); 
/* 402 */       this.rarity.rewind();
/* 403 */       if (rarityValue > 2) {
/*     */ 
/*     */         
/* 406 */         this.rarity.put(0.83F);
/* 407 */         this.rarity.put(0.69F);
/* 408 */         this.rarity.put(0.22F);
/* 409 */         this.rarity.put(3.0F);
/*     */       }
/* 411 */       else if (rarityValue > 1) {
/*     */ 
/*     */         
/* 414 */         this.rarity.put(0.25F);
/* 415 */         this.rarity.put(0.35F);
/* 416 */         this.rarity.put(0.95F);
/* 417 */         this.rarity.put(3.0F);
/*     */       
/*     */       }
/*     */       else {
/*     */         
/* 422 */         this.rarity.put(0.98F);
/* 423 */         this.rarity.put(0.98F);
/* 424 */         this.rarity.put(0.98F);
/* 425 */         this.rarity.put((rarityValue > 0) ? 3.0F : 0.0F);
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 434 */       this.rarity.rewind();
/*     */     } 
/* 436 */     return this.rarity;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\MaterialInstance.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */