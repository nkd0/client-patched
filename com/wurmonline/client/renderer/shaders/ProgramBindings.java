/*     */ package com.wurmonline.client.renderer.shaders;
/*     */ 
/*     */ import com.wurmonline.client.GameCrashedException;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.backend.Primitive;
/*     */ import com.wurmonline.client.util.GLHelper;
/*     */ import java.nio.FloatBuffer;
/*     */ import org.lwjgl.opengl.ARBShaderObjects;
/*     */ import org.lwjgl.opengl.GL20;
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
/*     */ public class ProgramBindings
/*     */ {
/*     */   public class UniformBindingFloat
/*     */   {
/*     */     public int location;
/*     */     public int size;
/*     */     public int type;
/*     */     public FloatBuffer values;
/*     */     public int builtin;
/*     */     
/*     */     public UniformBindingFloat(int location, int size, int type, FloatBuffer values, int builtin) {
/*  32 */       this.location = location;
/*  33 */       this.size = size;
/*  34 */       this.type = type;
/*  35 */       this.values = values;
/*  36 */       this.builtin = builtin;
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public class UniformBindingInteger
/*     */   {
/*     */     public int location;
/*     */     
/*     */     public int value;
/*     */     public int builtin;
/*     */     
/*     */     public UniformBindingInteger(int location, int value) {
/*  49 */       this.location = location;
/*  50 */       this.value = value;
/*     */     }
/*     */   }
/*     */   
/*     */   public class UniformBindingSampler
/*     */   {
/*     */     public int location;
/*     */     public int unit;
/*     */     public int builtin;
/*     */     
/*     */     public UniformBindingSampler(int location, int unit) {
/*  61 */       this.location = location;
/*  62 */       this.unit = unit;
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  69 */   private UniformBindingFloat[] bindingsFloat = null;
/*  70 */   private UniformBindingFloat[] bindingsMatrix = null;
/*  71 */   private UniformBindingSampler[] bindingsSampler = null;
/*  72 */   private UniformBindingInteger[] bindingsInteger = null;
/*     */   
/*     */   private boolean cloneFloat = false;
/*     */   
/*     */   private boolean cloneMatrix = false;
/*     */   private boolean cloneSampler = false;
/*     */   private boolean cloneInteger = false;
/*     */   
/*     */   public ProgramBindings() {
/*  81 */     this.bindingsFloat = new UniformBindingFloat[8];
/*  82 */     this.bindingsMatrix = new UniformBindingFloat[4];
/*  83 */     this.bindingsSampler = new UniformBindingSampler[2];
/*  84 */     this.bindingsInteger = new UniformBindingInteger[2];
/*     */   }
/*     */ 
/*     */   
/*     */   public ProgramBindings(ProgramBindings source) {
/*  89 */     this.bindingsFloat = source.bindingsFloat;
/*  90 */     this.bindingsMatrix = source.bindingsMatrix;
/*  91 */     this.bindingsSampler = source.bindingsSampler;
/*  92 */     this.bindingsInteger = source.bindingsInteger;
/*     */     
/*  94 */     this.cloneFloat = true;
/*  95 */     this.cloneMatrix = true;
/*  96 */     this.cloneSampler = true;
/*  97 */     this.cloneInteger = true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void bindUniformFloat(Uniform uniform, FloatBuffer values) {
/* 103 */     if (uniform.getDimension() != values.limit()) {
/* 104 */       throw GameCrashedException.forFailure("Binding float uniform size mismatch, wanted " + uniform.getDimension() + " elements, buffer has " + values.limit());
/*     */     }
/* 106 */     UniformBindingFloat bindFloat = bindUniformFloat(uniform.getLocation(), uniform.getDimension(), uniform.getType());
/* 107 */     if (bindFloat != null) {
/*     */       
/* 109 */       bindFloat.values = values;
/* 110 */       bindFloat.builtin = 0;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public final UniformBindingFloat bindUniformFloat(int location, int dimension, int type) {
/* 116 */     if (this.cloneFloat) {
/*     */       
/* 118 */       UniformBindingFloat[] oldBindings = this.bindingsFloat;
/* 119 */       this.bindingsFloat = new UniformBindingFloat[oldBindings.length];
/* 120 */       for (int j = 0; j < oldBindings.length; j++)
/* 121 */         this.bindingsFloat[j] = (oldBindings[j] != null) ? new UniformBindingFloat((oldBindings[j]).location, (oldBindings[j]).size, (oldBindings[j]).type, (oldBindings[j]).values, (oldBindings[j]).builtin) : null; 
/* 122 */       this.cloneFloat = false;
/*     */     } 
/*     */     
/* 125 */     for (int ibind = 0; ibind < this.bindingsFloat.length; ibind++) {
/*     */       
/* 127 */       if (this.bindingsFloat[ibind] == null) {
/*     */         
/* 129 */         this.bindingsFloat[ibind] = new UniformBindingFloat(location, dimension, type, null, 0);
/* 130 */         return this.bindingsFloat[ibind];
/*     */       } 
/* 132 */       if ((this.bindingsFloat[ibind]).location == location) {
/* 133 */         return this.bindingsFloat[ibind];
/*     */       }
/*     */     } 
/* 136 */     UniformBindingFloat[] newBindings = new UniformBindingFloat[this.bindingsFloat.length + 4];
/* 137 */     for (int i = 0; i < this.bindingsFloat.length; i++)
/* 138 */       newBindings[i] = this.bindingsFloat[i]; 
/* 139 */     UniformBindingFloat newBind = new UniformBindingFloat(location, dimension, type, null, 0);
/* 140 */     newBindings[this.bindingsFloat.length] = newBind;
/* 141 */     this.bindingsFloat = newBindings;
/*     */     
/* 143 */     return newBind;
/*     */   }
/*     */ 
/*     */   
/*     */   public final UniformBindingFloat bindUniformMatrix(int location, int dimension, int type) {
/* 148 */     if (this.cloneMatrix) {
/*     */       
/* 150 */       UniformBindingFloat[] oldBindings = this.bindingsMatrix;
/* 151 */       this.bindingsMatrix = new UniformBindingFloat[oldBindings.length];
/* 152 */       for (int j = 0; j < oldBindings.length; j++)
/* 153 */         this.bindingsMatrix[j] = (oldBindings[j] != null) ? new UniformBindingFloat((oldBindings[j]).location, (oldBindings[j]).size, type, (oldBindings[j]).values, (oldBindings[j]).builtin) : null; 
/* 154 */       this.cloneMatrix = false;
/*     */     } 
/*     */     
/* 157 */     for (int ibind = 0; ibind < this.bindingsMatrix.length; ibind++) {
/*     */       
/* 159 */       if (this.bindingsMatrix[ibind] == null) {
/*     */         
/* 161 */         this.bindingsMatrix[ibind] = new UniformBindingFloat(location, dimension, type, null, 0);
/* 162 */         return this.bindingsMatrix[ibind];
/*     */       } 
/* 164 */       if ((this.bindingsMatrix[ibind]).location == location)
/*     */       {
/* 166 */         return this.bindingsMatrix[ibind];
/*     */       }
/*     */     } 
/*     */     
/* 170 */     UniformBindingFloat[] newBindings = new UniformBindingFloat[this.bindingsMatrix.length + 2];
/* 171 */     for (int i = 0; i < this.bindingsMatrix.length; i++)
/* 172 */       newBindings[i] = this.bindingsMatrix[i]; 
/* 173 */     UniformBindingFloat newBind = new UniformBindingFloat(location, dimension, type, null, 0);
/* 174 */     newBindings[this.bindingsMatrix.length] = newBind;
/* 175 */     this.bindingsMatrix = newBindings;
/*     */     
/* 177 */     return newBind;
/*     */   }
/*     */ 
/*     */   
/*     */   public final UniformBindingSampler bindUniformSampler(int location) {
/* 182 */     return bindUniformSampler(location, -1);
/*     */   }
/*     */ 
/*     */   
/*     */   public final UniformBindingSampler bindUniformSampler(int location, int unit) {
/* 187 */     if (this.cloneSampler) {
/*     */       
/* 189 */       UniformBindingSampler[] oldBindings = this.bindingsSampler;
/* 190 */       this.bindingsSampler = new UniformBindingSampler[oldBindings.length];
/* 191 */       for (int j = 0; j < oldBindings.length; j++)
/* 192 */         this.bindingsSampler[j] = (oldBindings[j] != null) ? new UniformBindingSampler((oldBindings[j]).location, (oldBindings[j]).unit) : null; 
/* 193 */       this.cloneSampler = false;
/*     */     } 
/*     */     int ibind;
/* 196 */     for (ibind = 0; ibind < this.bindingsSampler.length; ibind++) {
/*     */       
/* 198 */       if (this.bindingsSampler[ibind] != null && (this.bindingsSampler[ibind]).location == location)
/*     */       {
/* 200 */         return this.bindingsSampler[ibind];
/*     */       }
/*     */     } 
/*     */     
/* 204 */     for (ibind = 0; ibind < this.bindingsSampler.length; ibind++) {
/*     */       
/* 206 */       if (this.bindingsSampler[ibind] == null) {
/*     */         
/* 208 */         this.bindingsSampler[ibind] = new UniformBindingSampler(location, unit);
/* 209 */         return this.bindingsSampler[ibind];
/*     */       } 
/*     */     } 
/*     */     
/* 213 */     UniformBindingSampler[] newBindings = new UniformBindingSampler[this.bindingsSampler.length + 2];
/* 214 */     for (int i = 0; i < this.bindingsSampler.length; i++)
/* 215 */       newBindings[i] = this.bindingsSampler[i]; 
/* 216 */     UniformBindingSampler newBind = new UniformBindingSampler(location, unit);
/* 217 */     newBindings[this.bindingsSampler.length] = newBind;
/* 218 */     this.bindingsSampler = newBindings;
/*     */     
/* 220 */     return newBind;
/*     */   }
/*     */ 
/*     */   
/*     */   public final UniformBindingInteger bindUniformInteger(int location, int unit) {
/* 225 */     if (this.cloneInteger) {
/*     */       
/* 227 */       UniformBindingInteger[] oldBindings = this.bindingsInteger;
/* 228 */       this.bindingsInteger = new UniformBindingInteger[oldBindings.length];
/* 229 */       for (int j = 0; j < oldBindings.length; j++)
/* 230 */         this.bindingsInteger[j] = (oldBindings[j] != null) ? new UniformBindingInteger((oldBindings[j]).location, (oldBindings[j]).value) : null; 
/* 231 */       this.cloneInteger = false;
/*     */     } 
/*     */     int ibind;
/* 234 */     for (ibind = 0; ibind < this.bindingsInteger.length; ibind++) {
/*     */       
/* 236 */       if (this.bindingsInteger[ibind] != null && (this.bindingsInteger[ibind]).location == location) {
/*     */         
/* 238 */         (this.bindingsInteger[ibind]).value = unit;
/* 239 */         return this.bindingsInteger[ibind];
/*     */       } 
/*     */     } 
/*     */     
/* 243 */     for (ibind = 0; ibind < this.bindingsInteger.length; ibind++) {
/*     */       
/* 245 */       if (this.bindingsInteger[ibind] == null) {
/*     */         
/* 247 */         this.bindingsInteger[ibind] = new UniformBindingInteger(location, unit);
/* 248 */         return this.bindingsInteger[ibind];
/*     */       } 
/*     */     } 
/*     */     
/* 252 */     UniformBindingInteger[] newBindings = new UniformBindingInteger[this.bindingsInteger.length + 2];
/* 253 */     for (int i = 0; i < this.bindingsInteger.length; i++)
/* 254 */       newBindings[i] = this.bindingsInteger[i]; 
/* 255 */     UniformBindingInteger newBind = new UniformBindingInteger(location, unit);
/* 256 */     newBindings[this.bindingsInteger.length] = newBind;
/* 257 */     this.bindingsInteger = newBindings;
/*     */     
/* 259 */     return newBind;
/*     */   }
/*     */ 
/*     */   
/*     */   public final void bind(Primitive p, int numLights) {
/* 264 */     Program program = p.program; int ibind;
/* 265 */     for (ibind = 0; ibind < this.bindingsFloat.length; ibind++) {
/*     */       
/* 267 */       if (this.bindingsFloat[ibind] == null) {
/*     */         break;
/*     */       }
/* 270 */       Object cache = program.getUniformCache((this.bindingsFloat[ibind]).location);
/* 271 */       if ((this.bindingsFloat[ibind]).builtin == 8) {
/*     */         
/* 273 */         if (program.setUniformCache((this.bindingsFloat[ibind]).location, numLights))
/*     */         {
/* 275 */           GL20.glUniform1i((this.bindingsFloat[ibind]).location, numLights);
/*     */         
/*     */         }
/*     */       }
/* 279 */       else if ((this.bindingsFloat[ibind]).builtin == 11) {
/*     */         
/* 281 */         if (GLHelper.useNormalMaps())
/*     */         {
/*     */           
/* 284 */           int target = (p.texture[3] == null) ? 0 : 1;
/* 285 */           if (program.setUniformCache((this.bindingsFloat[ibind]).location, target))
/*     */           {
/* 287 */             GL20.glUniform1i((this.bindingsFloat[ibind]).location, target);
/*     */           }
/*     */         }
/*     */       
/* 291 */       } else if ((this.bindingsFloat[ibind]).builtin == 13) {
/*     */         
/* 293 */         if (program.setUniformCache((this.bindingsFloat[ibind]).location, p.r, p.g, p.b, p.a))
/*     */         {
/* 295 */           StateUniformManager.get().setColor(p.r, p.g, p.b, p.a);
/* 296 */           GL20.glUniform4((this.bindingsFloat[ibind]).location, StateUniformManager.get().getColor());
/*     */         }
/*     */       
/*     */       }
/* 300 */       else if ((this.bindingsFloat[ibind]).builtin == 10) {
/*     */         
/* 302 */         float r = 1.0F, g = 1.0F, b = 1.0F, a = 1.0F;
/* 303 */         if (p.materialColor != null) {
/*     */           
/* 305 */           r = p.materialColor.r;
/* 306 */           g = p.materialColor.g;
/* 307 */           b = p.materialColor.b;
/* 308 */           a = p.materialColor.a;
/*     */         } 
/* 310 */         if (program.setUniformCache((this.bindingsFloat[ibind]).location, r, g, b, a))
/*     */         {
/* 312 */           StateUniformManager.get().setMaterialColor(r, g, b, a);
/* 313 */           GL20.glUniform4((this.bindingsFloat[ibind]).location, StateUniformManager.get().getMaterialColor());
/*     */         }
/*     */       
/*     */       }
/* 317 */       else if ((this.bindingsFloat[ibind]).builtin == 9) {
/*     */         
/* 319 */         float r = 1.0F, g = 1.0F, b = 1.0F, a = 1.0F;
/* 320 */         if (p.secondaryColor != null) {
/*     */           
/* 322 */           r = p.secondaryColor.r;
/* 323 */           g = p.secondaryColor.g;
/* 324 */           b = p.secondaryColor.b;
/* 325 */           a = p.secondaryColor.a;
/*     */         } 
/* 327 */         if (program.setUniformCache((this.bindingsFloat[ibind]).location, r, g, b, a))
/*     */         {
/* 329 */           StateUniformManager.get().setSecondaryColor(r, g, b, a);
/* 330 */           GL20.glUniform4((this.bindingsFloat[ibind]).location, StateUniformManager.get().getSecondaryColor());
/*     */         }
/*     */       
/*     */       }
/* 334 */       else if ((this.bindingsFloat[ibind]).builtin == 14) {
/*     */         
/* 336 */         float x = (p.specular == null) ? 0.0F : p.specular.r;
/* 337 */         float y = p.shininess;
/* 338 */         float z = (p.emissive == null) ? 0.0F : p.emissive.r;
/* 339 */         if (program.setUniformCache((this.bindingsFloat[ibind]).location, x, y, z, 1.0F))
/*     */         {
/* 341 */           StateUniformManager.get().setSSE(x, y, z);
/* 342 */           GL20.glUniform4((this.bindingsFloat[ibind]).location, StateUniformManager.get().getSSE());
/*     */         }
/*     */       
/*     */       }
/* 346 */       else if ((this.bindingsFloat[ibind]).builtin == 15) {
/*     */         
/* 348 */         if (program.setUniformCache((this.bindingsFloat[ibind]).location, p.rarity) && p.materialInstance != null)
/*     */         {
/* 350 */           GL20.glUniform4((this.bindingsFloat[ibind]).location, p.materialInstance.makeRarityBuffer(p.rarity));
/*     */         
/*     */         }
/*     */       }
/* 354 */       else if ((this.bindingsFloat[ibind]).builtin == 16) {
/*     */         
/* 356 */         if (cache == null)
/*     */         {
/* 358 */           GL20.glUniform1((this.bindingsFloat[ibind]).location, StateUniformManager.get().getStippleMap());
/* 359 */           program.setUniformCache((this.bindingsFloat[ibind]).location, new Object());
/*     */         }
/*     */       
/*     */       }
/* 363 */       else if ((this.bindingsFloat[ibind]).builtin == 17) {
/*     */         
/* 365 */         if (cache != StateUniformManager.get().getSunDataLastUpdate()) {
/*     */           
/* 367 */           GL20.glUniform4((this.bindingsFloat[ibind]).location, StateUniformManager.get().getSunData());
/* 368 */           program.setUniformCache((this.bindingsFloat[ibind]).location, StateUniformManager.get().getSunDataLastUpdate());
/*     */         } 
/*     */       } else {
/*     */         
/* 372 */         FloatBuffer values = (this.bindingsFloat[ibind]).values;
/* 373 */         values.clear();
/*     */         
/* 375 */         if (values.capacity() > (this.bindingsFloat[ibind]).size * 4) {
/* 376 */           values.limit((this.bindingsFloat[ibind]).size * 4);
/*     */         }
/*     */         
/* 379 */         if ((this.bindingsFloat[ibind]).type == 35664) {
/*     */           
/* 381 */           if (Options.useGLSL.inCore()) {
/* 382 */             GL20.glUniform2((this.bindingsFloat[ibind]).location, values);
/*     */           } else {
/* 384 */             ARBShaderObjects.glUniform2ARB((this.bindingsFloat[ibind]).location, values);
/*     */           
/*     */           }
/*     */         
/*     */         }
/* 389 */         else if (Options.useGLSL.inCore()) {
/* 390 */           GL20.glUniform4((this.bindingsFloat[ibind]).location, (this.bindingsFloat[ibind]).values);
/*     */         } else {
/* 392 */           ARBShaderObjects.glUniform4ARB((this.bindingsFloat[ibind]).location, (this.bindingsFloat[ibind]).values);
/*     */         } 
/*     */       } 
/*     */     } 
/* 396 */     for (ibind = 0; ibind < this.bindingsInteger.length; ibind++) {
/*     */       
/* 398 */       if (this.bindingsInteger[ibind] == null)
/*     */         break; 
/* 400 */       if (Options.useGLSL.inCore()) {
/* 401 */         GL20.glUniform1i((this.bindingsInteger[ibind]).location, (this.bindingsInteger[ibind]).value);
/*     */       } else {
/* 403 */         ARBShaderObjects.glUniform1iARB((this.bindingsInteger[ibind]).location, (this.bindingsInteger[ibind]).value);
/*     */       } 
/*     */     } 
/*     */     
/* 407 */     for (ibind = 0; ibind < this.bindingsMatrix.length; ibind++) {
/*     */       
/* 409 */       if (this.bindingsMatrix[ibind] == null) {
/*     */         break;
/*     */       }
/* 412 */       FloatBuffer values = ((this.bindingsMatrix[ibind]).builtin == 6) ? p.model.getBuffer() : (((this.bindingsMatrix[ibind]).builtin == 12) ? p.mvp.getBuffer() : (this.bindingsMatrix[ibind]).values);
/*     */       
/* 414 */       values.clear();
/* 415 */       if (values.capacity() > (this.bindingsMatrix[ibind]).size * 16)
/* 416 */         values.limit((this.bindingsMatrix[ibind]).size * 16); 
/* 417 */       if (Options.useGLSL.inCore()) {
/* 418 */         GL20.glUniformMatrix4((this.bindingsMatrix[ibind]).location, false, values);
/*     */       } else {
/* 420 */         ARBShaderObjects.glUniformMatrix4ARB((this.bindingsMatrix[ibind]).location, false, values);
/*     */       } 
/*     */     } 
/* 423 */     for (ibind = 0; ibind < this.bindingsSampler.length; ibind++) {
/*     */       
/* 425 */       if (this.bindingsSampler[ibind] == null) {
/*     */         break;
/*     */       }
/* 428 */       if (Options.useGLSL.inCore()) {
/* 429 */         GL20.glUniform1i((this.bindingsSampler[ibind]).location, (this.bindingsSampler[ibind]).unit);
/*     */       } else {
/* 431 */         ARBShaderObjects.glUniform1iARB((this.bindingsSampler[ibind]).location, (this.bindingsSampler[ibind]).unit);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\shaders\ProgramBindings.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */