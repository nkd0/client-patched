/*     */ package com.wurmonline.client.renderer.shaders;
/*     */ 
/*     */ import com.wurmonline.client.GameCrashedException;
/*     */ import com.wurmonline.client.WurmClientBase;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.util.BufferUtil;
/*     */ import com.wurmonline.client.util.GLHelper;
/*     */ import java.nio.IntBuffer;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.concurrent.atomic.AtomicInteger;
/*     */ import javax.vecmath.Vector4f;
/*     */ import org.lwjgl.opengl.ARBProgram;
/*     */ import org.lwjgl.opengl.ARBShaderObjects;
/*     */ import org.lwjgl.opengl.ARBVertexShader;
/*     */ import org.lwjgl.opengl.GL11;
/*     */ import org.lwjgl.opengl.GL20;
/*     */ import org.lwjgl.opengl.GL31;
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
/*     */ public class Program
/*     */ {
/*     */   private final String name;
/*  65 */   private VertexShader vertexShader = null;
/*  66 */   private PixelShader pixelShader = null;
/*  67 */   private int programObject = 0;
/*  68 */   private int refs = 0;
/*     */   private boolean linked = false;
/*     */   private boolean validated = false;
/*  71 */   private Uniform[] uniforms = null;
/*  72 */   private Object[] cache = new Object[2048];
/*  73 */   private int id = 0;
/*     */   
/*     */   public static final int VERTEXATTRIBUTE_POSITION = 0;
/*     */   
/*     */   public static final int VERTEXATTRIBUTE_WEIGHT = 1;
/*     */   public static final int VERTEXATTRIBUTE_NORMAL = 2;
/*     */   public static final int VERTEXATTRIBUTE_PRIMARYCOLOR = 3;
/*     */   public static final int VERTEXATTRIBUTE_SECONDARYCOLOR = 4;
/*     */   public static final int VERTEXATTRIBUTE_UNNAMED_05 = 5;
/*     */   public static final int VERTEXATTRIBUTE_UNNAMED_06 = 6;
/*     */   public static final int VERTEXATTRIBUTE_INDEX = 7;
/*     */   public static final int VERTEXATTRIBUTE_TEXCOORD0 = 8;
/*     */   public static final int VERTEXATTRIBUTE_TEXCOORD1 = 9;
/*     */   public static final int VERTEXATTRIBUTE_TEXCOORD2 = 10;
/*     */   public static final int VERTEXATTRIBUTE_TEXCOORD3 = 11;
/*     */   public static final int VERTEXATTRIBUTE_TEXCOORD4 = 12;
/*     */   public static final int VERTEXATTRIBUTE_TEXCOORD5 = 13;
/*     */   public static final int VERTEXATTRIBUTE_TANGENT = 14;
/*     */   public static final int VERTEXATTRIBUTE_BITANGENT = 15;
/*  92 */   private static final Map<String, Program> programs = new HashMap<>();
/*  93 */   private static int idCounter = 0;
/*     */   
/*  95 */   private int numLights = 8;
/*     */ 
/*     */   
/*     */   private Program(String name, String customDefines) {
/*  99 */     this.name = name;
/* 100 */     if (Options.useGLSL.disabled())
/*     */     {
/* 102 */       throw GameCrashedException.forFailure("Program created with GLSL disabled.");
/*     */     }
/*     */     
/* 105 */     programs.put(this.name + ":" + customDefines, this);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final int getId() {
/* 116 */     return this.id;
/*     */   }
/*     */ 
/*     */   
/*     */   public void ref() {
/* 121 */     this.refs++;
/*     */   }
/*     */ 
/*     */   
/*     */   public void unref() {
/* 126 */     if (--this.refs == 0) {
/* 127 */       delete();
/*     */     }
/*     */   }
/*     */   
/*     */   public static Program load(String name) {
/* 132 */     return load(name, "");
/*     */   }
/*     */ 
/*     */   
/*     */   public static Program load(String name, String customDefines) {
/* 137 */     if (Options.useGLSL.disabled()) {
/* 138 */       return null;
/*     */     }
/* 140 */     Program program = programs.get(name + ":" + customDefines);
/* 141 */     if (program != null) {
/*     */       
/* 143 */       program.ref();
/* 144 */       return program;
/*     */     } 
/*     */     
/* 147 */     program = new Program(name, customDefines);
/* 148 */     program.ref();
/*     */     
/* 150 */     program.readResource(customDefines);
/* 151 */     if (!program.isValidated()) {
/*     */       
/* 153 */       program.unref();
/* 154 */       return null;
/*     */     } 
/*     */     
/* 157 */     return program;
/*     */   }
/*     */ 
/*     */   
/*     */   public static Program create(String name) {
/* 162 */     if (Options.useGLSL.disabled()) {
/* 163 */       return null;
/*     */     }
/* 165 */     Program program = programs.get(name);
/* 166 */     if (program != null) {
/*     */       
/* 168 */       program.ref();
/* 169 */       return program;
/*     */     } 
/*     */     
/* 172 */     program = new Program(name, "");
/* 173 */     program.ref();
/*     */     
/* 175 */     return program;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void delete() {
/* 180 */     programs.remove(this.name);
/* 181 */     if (this.programObject != 0) {
/*     */       
/* 183 */       if (Options.useGLSL.inCore()) {
/* 184 */         GL20.glDeleteProgram(this.programObject);
/*     */       } else {
/* 186 */         ARBShaderObjects.glDeleteObjectARB(this.programObject);
/* 187 */       }  this.programObject = 0;
/*     */     } 
/* 189 */     setShaders(null, null);
/* 190 */     this.linked = false;
/* 191 */     this.validated = false;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readResource(String customDefines) {
/* 196 */     String def = WurmClientBase.getResourceManager().getResourceAsString(this.name);
/* 197 */     if (def.length() == 0) {
/*     */       return;
/*     */     }
/* 200 */     String vertexShaderName = null;
/* 201 */     String pixelShaderName = null;
/*     */     
/* 203 */     String[] lines = def.split("\\r?\\n");
/* 204 */     for (int line = 0; line < lines.length; line++) {
/*     */       
/* 206 */       String[] tokens = lines[line].split("\\s+");
/* 207 */       if (tokens.length >= 2)
/*     */       {
/*     */         
/* 210 */         if (tokens[0].equalsIgnoreCase("vertexshader")) {
/* 211 */           vertexShaderName = tokens[1];
/* 212 */         } else if (tokens[0].equalsIgnoreCase("pixelshader") || tokens[0].equalsIgnoreCase("fragmentshader")) {
/* 213 */           pixelShaderName = tokens[1];
/*     */         }  } 
/*     */     } 
/* 216 */     if (pixelShaderName != null && vertexShaderName != null) {
/*     */       
/* 218 */       VertexShader vshader = VertexShader.createShader(vertexShaderName, customDefines);
/* 219 */       PixelShader pshader = PixelShader.createShader(pixelShaderName, customDefines);
/*     */       
/* 221 */       if (vshader != null && pshader != null) {
/*     */         
/* 223 */         setShaders(vshader, pshader);
/*     */         
/*     */         try {
/* 226 */           link();
/*     */         }
/* 228 */         catch (ProgramLinkException err) {
/*     */           
/* 230 */           this.linked = false;
/* 231 */           this.validated = false;
/*     */           
/* 233 */           throw GameCrashedException.forFailure("Unable to link program (" + this.name + "): " + err.toString());
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 238 */     if (Options.glslDebugLoading.value() && this.linked && this.validated) {
/* 239 */       System.out.println("Loaded program " + this.name);
/*     */     }
/* 241 */     GL11.glGetError();
/*     */   }
/*     */ 
/*     */   
/*     */   public void setShaders(VertexShader aVertexShader, PixelShader aPixelShader) {
/* 246 */     setVertexShader(aVertexShader);
/* 247 */     setPixelShader(aPixelShader);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVertexShader(VertexShader vertexShader) {
/* 252 */     if (this.vertexShader != null)
/* 253 */       this.vertexShader.unref(); 
/* 254 */     this.vertexShader = vertexShader;
/* 255 */     if (this.vertexShader != null) {
/* 256 */       this.vertexShader.ref();
/*     */     }
/*     */   }
/*     */   
/*     */   public void setPixelShader(PixelShader pixelShader) {
/* 261 */     if (this.pixelShader != null)
/* 262 */       this.pixelShader.unref(); 
/* 263 */     this.pixelShader = pixelShader;
/* 264 */     if (this.pixelShader != null) {
/* 265 */       this.pixelShader.ref();
/*     */     }
/*     */   }
/*     */   
/*     */   public void link() throws ProgramLinkException {
/* 270 */     if (Options.glslDebugLoading.value()) {
/* 271 */       System.out.println("Link program " + getName());
/*     */     }
/* 273 */     if (this.linked)
/*     */     {
/* 275 */       throw new ProgramLinkException("Can't link a linked program");
/*     */     }
/*     */     
/* 278 */     if (this.vertexShader == null || this.pixelShader == null)
/*     */     {
/* 280 */       throw new ProgramLinkException("Can't link a program with missing shaders");
/*     */     }
/*     */     
/* 283 */     if (!this.vertexShader.isCompiled() || !this.pixelShader.isCompiled())
/*     */     {
/* 285 */       throw new ProgramLinkException("Can't link a program with uncompiled shaders");
/*     */     }
/*     */     
/* 288 */     if (Options.useGLSL.inCore()) {
/*     */       
/* 290 */       this.programObject = GL20.glCreateProgram();
/*     */       
/* 292 */       if (Options.glslDebugLoading.value()) {
/* 293 */         System.out.println("Attaching shaders");
/*     */       }
/* 295 */       GL20.glAttachShader(this.programObject, this.vertexShader.getObject());
/* 296 */       GL20.glAttachShader(this.programObject, this.pixelShader.getObject());
/*     */       
/* 298 */       if (Options.glslDebugLoading.value()) {
/* 299 */         System.out.println("Linking program");
/*     */       }
/* 301 */       GL20.glLinkProgram(this.programObject);
/* 302 */       int linkStatus = GL20.glGetProgrami(this.programObject, 35714);
/* 303 */       if (linkStatus == 0) {
/*     */         
/* 305 */         System.out.println("Failed linking program: " + this.name);
/* 306 */         throw new ProgramLinkException(!Options.glslDebugLoading.value() ? "<no message>" : GL20.glGetProgramInfoLog(this.programObject, 35000).trim());
/*     */       } 
/*     */       
/* 309 */       if (Options.glslDebugLoading.value()) {
/* 310 */         System.out.println("Validating program");
/*     */       }
/* 312 */       GL20.glValidateProgram(this.programObject);
/* 313 */       int validateStatus = GL20.glGetProgrami(this.programObject, 35715);
/* 314 */       if (validateStatus == 0)
/*     */       {
/* 316 */         System.out.println("Failed validating program: " + this.name);
/* 317 */         throw new ProgramLinkException(!Options.glslDebugLoading.value() ? "<no message>" : GL20.glGetProgramInfoLog(this.programObject, 35000).trim());
/*     */       }
/*     */     
/*     */     } else {
/*     */       
/* 322 */       this.programObject = ARBShaderObjects.glCreateProgramObjectARB();
/*     */       
/* 324 */       if (Options.glslDebugLoading.value()) {
/* 325 */         System.out.println("Attaching shaders (ARB)");
/*     */       }
/* 327 */       ARBShaderObjects.glAttachObjectARB(this.programObject, this.vertexShader.getObject());
/* 328 */       ARBShaderObjects.glAttachObjectARB(this.programObject, this.pixelShader.getObject());
/*     */       
/* 330 */       if (Options.glslDebugLoading.value()) {
/* 331 */         System.out.println("Linking program (ARB)");
/*     */       }
/* 333 */       ARBShaderObjects.glLinkProgramARB(this.programObject);
/* 334 */       int linkStatus = ARBProgram.glGetProgramiARB(this.programObject, 35714);
/* 335 */       if (linkStatus == 0) {
/*     */         
/* 337 */         System.out.println("Failed linking program: " + this.name);
/* 338 */         throw new ProgramLinkException(!Options.glslDebugLoading.value() ? "<no message>" : ARBShaderObjects.glGetInfoLogARB(this.programObject, 35000).trim());
/*     */       } 
/*     */       
/* 341 */       if (Options.glslDebugLoading.value()) {
/* 342 */         System.out.println("Validating program (ARB)");
/*     */       }
/* 344 */       ARBShaderObjects.glValidateProgramARB(this.programObject);
/* 345 */       int validateStatus = ARBProgram.glGetProgramiARB(this.programObject, 35715);
/* 346 */       if (validateStatus == 0) {
/*     */         
/* 348 */         System.out.println("Failed validating program: " + this.name);
/* 349 */         throw new ProgramLinkException(!Options.glslDebugLoading.value() ? "<no message>" : ARBShaderObjects.glGetInfoLogARB(this.programObject, 35000).trim());
/*     */       } 
/*     */     } 
/*     */     
/* 353 */     if (Options.glslDebugLoading.value()) {
/* 354 */       System.out.println("Updating attributes and uniforms");
/*     */     }
/* 356 */     updateAttributes();
/* 357 */     updateUniforms();
/*     */ 
/*     */     
/* 360 */     if (Options.useGLSL.inCore()) {
/*     */       
/* 362 */       if (Options.glslDebugLoading.value()) {
/* 363 */         System.out.println("Final linking program");
/*     */       }
/* 365 */       GL20.glLinkProgram(this.programObject);
/* 366 */       int linkStatus = GL20.glGetProgrami(this.programObject, 35714);
/* 367 */       if (linkStatus == 0)
/*     */       {
/* 369 */         System.out.println("Failed linking program post update: " + this.name);
/* 370 */         throw new ProgramLinkException(!Options.glslDebugLoading.value() ? "<no message>" : GL20.glGetProgramInfoLog(this.programObject, 35000).trim());
/*     */       }
/*     */     
/*     */     } else {
/*     */       
/* 375 */       if (Options.glslDebugLoading.value()) {
/* 376 */         System.out.println("Final linking program (ARB)");
/*     */       }
/* 378 */       ARBShaderObjects.glLinkProgramARB(this.programObject);
/* 379 */       int linkStatus = ARBProgram.glGetProgramiARB(this.programObject, 35714);
/* 380 */       if (linkStatus == 0) {
/*     */         
/* 382 */         System.out.println("Failed linking program post update: " + this.name);
/* 383 */         throw new ProgramLinkException(!Options.glslDebugLoading.value() ? "<no message>" : ARBShaderObjects.glGetInfoLogARB(this.programObject, 35000).trim());
/*     */       } 
/*     */     } 
/*     */     
/* 387 */     this.validated = true;
/* 388 */     this.linked = true;
/* 389 */     this.id = ++idCounter;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isValidated() {
/* 394 */     return this.validated;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getObject() {
/* 399 */     return this.programObject;
/*     */   }
/*     */ 
/*     */   
/*     */   public final void bind() {
/* 404 */     if (Options.useGLSL.inCore()) {
/*     */       
/* 406 */       GL20.glUseProgram(this.programObject);
/*     */     }
/*     */     else {
/*     */       
/* 410 */       ARBShaderObjects.glUseProgramObjectARB(this.programObject);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public final void unbind() {
/* 416 */     if (Options.useGLSL.inCore()) {
/*     */       
/* 418 */       GL20.glUseProgram(0);
/*     */     }
/*     */     else {
/*     */       
/* 422 */       ARBShaderObjects.glUseProgramObjectARB(0);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private final void bindAttribByName(String attribName) {
/* 430 */     if (attribName.equalsIgnoreCase("position") || attribName.equalsIgnoreCase("vPos") || attribName.equalsIgnoreCase("vAttrib0")) {
/*     */       
/* 432 */       if (Options.useGLSL.inCore()) {
/* 433 */         GL20.glBindAttribLocation(this.programObject, 0, attribName);
/*     */       } else {
/* 435 */         ARBVertexShader.glBindAttribLocationARB(this.programObject, 0, attribName);
/*     */       } 
/* 437 */     } else if (attribName.equalsIgnoreCase("weights") || attribName.equalsIgnoreCase("vWeight") || attribName.equalsIgnoreCase("vAttrib1")) {
/*     */       
/* 439 */       if (Options.useGLSL.inCore()) {
/* 440 */         GL20.glBindAttribLocation(this.programObject, 1, attribName);
/*     */       } else {
/* 442 */         ARBVertexShader.glBindAttribLocationARB(this.programObject, 1, attribName);
/*     */       } 
/* 444 */     } else if (attribName.equalsIgnoreCase("normal") || attribName.equalsIgnoreCase("vNormal") || attribName.equalsIgnoreCase("vAttrib2")) {
/*     */       
/* 446 */       if (Options.useGLSL.inCore()) {
/* 447 */         GL20.glBindAttribLocation(this.programObject, 2, attribName);
/*     */       } else {
/* 449 */         ARBVertexShader.glBindAttribLocationARB(this.programObject, 2, attribName);
/*     */       } 
/* 451 */     } else if (attribName.equalsIgnoreCase("color") || attribName.equalsIgnoreCase("color0") || attribName.equalsIgnoreCase("vPrimaryColor") || attribName.equalsIgnoreCase("vAttrib3")) {
/*     */       
/* 453 */       if (Options.useGLSL.inCore()) {
/* 454 */         GL20.glBindAttribLocation(this.programObject, 3, attribName);
/*     */       } else {
/* 456 */         ARBVertexShader.glBindAttribLocationARB(this.programObject, 3, attribName);
/*     */       } 
/* 458 */     } else if (attribName.equalsIgnoreCase("color1") || attribName.equalsIgnoreCase("vSecondaryColor") || attribName.equalsIgnoreCase("vAttrib4")) {
/*     */       
/* 460 */       if (Options.useGLSL.inCore()) {
/* 461 */         GL20.glBindAttribLocation(this.programObject, 4, attribName);
/*     */       } else {
/* 463 */         ARBVertexShader.glBindAttribLocationARB(this.programObject, 4, attribName);
/*     */       } 
/* 465 */     } else if (attribName.equalsIgnoreCase("vAttrib5")) {
/*     */       
/* 467 */       if (Options.useGLSL.inCore()) {
/* 468 */         GL20.glBindAttribLocation(this.programObject, 5, attribName);
/*     */       } else {
/* 470 */         ARBVertexShader.glBindAttribLocationARB(this.programObject, 5, attribName);
/*     */       } 
/* 472 */     } else if (attribName.equalsIgnoreCase("vAttrib6")) {
/*     */       
/* 474 */       if (Options.useGLSL.inCore()) {
/* 475 */         GL20.glBindAttribLocation(this.programObject, 6, attribName);
/*     */       } else {
/* 477 */         ARBVertexShader.glBindAttribLocationARB(this.programObject, 6, attribName);
/*     */       } 
/* 479 */     } else if (attribName.equalsIgnoreCase("indices") || attribName.equalsIgnoreCase("vIndex") || attribName.equalsIgnoreCase("vAttrib7")) {
/*     */       
/* 481 */       if (Options.useGLSL.inCore()) {
/* 482 */         GL20.glBindAttribLocation(this.programObject, 7, attribName);
/*     */       } else {
/* 484 */         ARBVertexShader.glBindAttribLocationARB(this.programObject, 7, attribName);
/*     */       } 
/* 486 */     } else if (attribName.equalsIgnoreCase("texcoord") || attribName.equalsIgnoreCase("texcoord0") || attribName.equalsIgnoreCase("vTexCoord0") || attribName.equalsIgnoreCase("vAttrib8")) {
/*     */       
/* 488 */       if (Options.useGLSL.inCore()) {
/* 489 */         GL20.glBindAttribLocation(this.programObject, 8, attribName);
/*     */       } else {
/* 491 */         ARBVertexShader.glBindAttribLocationARB(this.programObject, 8, attribName);
/*     */       } 
/* 493 */     } else if (attribName.equalsIgnoreCase("texcoord1") || attribName.equalsIgnoreCase("vTexCoord1") || attribName.equalsIgnoreCase("vAttrib9")) {
/*     */       
/* 495 */       if (Options.useGLSL.inCore()) {
/* 496 */         GL20.glBindAttribLocation(this.programObject, 9, attribName);
/*     */       } else {
/* 498 */         ARBVertexShader.glBindAttribLocationARB(this.programObject, 9, attribName);
/*     */       } 
/* 500 */     } else if (attribName.equalsIgnoreCase("texcoord2") || attribName.equalsIgnoreCase("vTexCoord2") || attribName.equalsIgnoreCase("vAttrib10")) {
/*     */       
/* 502 */       if (Options.useGLSL.inCore()) {
/* 503 */         GL20.glBindAttribLocation(this.programObject, 10, attribName);
/*     */       } else {
/* 505 */         ARBVertexShader.glBindAttribLocationARB(this.programObject, 10, attribName);
/*     */       } 
/* 507 */     } else if (attribName.equalsIgnoreCase("texcoord3") || attribName.equalsIgnoreCase("vTexCoord3") || attribName.equalsIgnoreCase("vAttrib11")) {
/*     */       
/* 509 */       if (Options.useGLSL.inCore()) {
/* 510 */         GL20.glBindAttribLocation(this.programObject, 11, attribName);
/*     */       } else {
/* 512 */         ARBVertexShader.glBindAttribLocationARB(this.programObject, 11, attribName);
/*     */       } 
/* 514 */     } else if (attribName.equalsIgnoreCase("texcoord4") || attribName.equalsIgnoreCase("vTexCoord4") || attribName.equalsIgnoreCase("vAttrib12")) {
/*     */       
/* 516 */       if (Options.useGLSL.inCore()) {
/* 517 */         GL20.glBindAttribLocation(this.programObject, 12, attribName);
/*     */       } else {
/* 519 */         ARBVertexShader.glBindAttribLocationARB(this.programObject, 12, attribName);
/*     */       } 
/* 521 */     } else if (attribName.equalsIgnoreCase("texcoord5") || attribName.equalsIgnoreCase("vTexCoord5") || attribName.equalsIgnoreCase("vAttrib13")) {
/*     */       
/* 523 */       if (Options.useGLSL.inCore()) {
/* 524 */         GL20.glBindAttribLocation(this.programObject, 13, attribName);
/*     */       } else {
/* 526 */         ARBVertexShader.glBindAttribLocationARB(this.programObject, 13, attribName);
/*     */       } 
/* 528 */     } else if (attribName.equalsIgnoreCase("tangent") || attribName.equalsIgnoreCase("vTangent") || attribName.equalsIgnoreCase("vAttrib14")) {
/*     */       
/* 530 */       if (Options.useGLSL.inCore()) {
/* 531 */         GL20.glBindAttribLocation(this.programObject, 14, attribName);
/*     */       } else {
/* 533 */         ARBVertexShader.glBindAttribLocationARB(this.programObject, 14, attribName);
/*     */       } 
/* 535 */     } else if (attribName.equalsIgnoreCase("bitangent") || attribName.equalsIgnoreCase("vBitangent") || attribName.equalsIgnoreCase("vAttrib15")) {
/*     */       
/* 537 */       if (Options.useGLSL.inCore()) {
/* 538 */         GL20.glBindAttribLocation(this.programObject, 15, attribName);
/*     */       } else {
/* 540 */         ARBVertexShader.glBindAttribLocationARB(this.programObject, 15, attribName);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private final void updateAttributes() {
/* 546 */     boolean inCore = Options.useGLSL.inCore();
/*     */     
/* 548 */     int numAttributes = inCore ? GL20.glGetProgrami(this.programObject, 35721) : ARBProgram.glGetProgramiARB(this.programObject, 35721);
/* 549 */     for (int ia = 0; ia < numAttributes; ia++) {
/*     */       
/* 551 */       String attribName = inCore ? GL20.glGetActiveAttrib(this.programObject, ia, 128) : ARBVertexShader.glGetActiveAttribARB(this.programObject, ia, 128);
/*     */       
/* 553 */       if (attribName != null && attribName.length() > 0 && !attribName.startsWith("gl_")) {
/* 554 */         bindAttribByName(attribName);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void updateUniforms() {
/* 564 */     boolean inCore = Options.useGLSL.inCore();
/*     */     
/* 566 */     int numUniform = inCore ? GL20.glGetProgrami(this.programObject, 35718) : ARBProgram.glGetProgramiARB(this.programObject, 35718);
/*     */     
/* 568 */     List<Uniform> listUniforms = new ArrayList<>();
/*     */     
/* 570 */     IntBuffer sizeType = BufferUtil.newIntBuffer(4);
/*     */     int iu;
/* 572 */     for (iu = 0; iu < numUniform; iu++) {
/*     */       
/* 574 */       sizeType.clear();
/* 575 */       String uniformName = inCore ? GL20.glGetActiveUniform(this.programObject, iu, 128, sizeType) : ARBShaderObjects.glGetActiveUniformARB(this.programObject, iu, 128, sizeType);
/*     */       
/* 577 */       if (uniformName != null && uniformName.length() > 0)
/*     */       {
/* 579 */         if (!uniformName.startsWith("gl_")) {
/*     */ 
/*     */           
/* 582 */           int location = inCore ? GL20.glGetUniformLocation(this.programObject, uniformName) : ARBShaderObjects.glGetUniformLocationARB(this.programObject, uniformName);
/* 583 */           if (location >= 0) {
/*     */ 
/*     */             
/* 586 */             int glsize = sizeType.get(0);
/* 587 */             int gltype = sizeType.get(1);
/* 588 */             if (gltype != 5126 && gltype != 35664 && gltype != 35665 && gltype != 35666 && gltype != 35676 && gltype != 35678 && gltype != 5124) {
/*     */ 
/*     */ 
/*     */               
/* 592 */               System.out.println("Unsupported type for uniform '" + uniformName + "': " + gltype);
/*     */             }
/*     */             else {
/*     */               
/* 596 */               int arrpos = uniformName.indexOf("[");
/* 597 */               if (arrpos >= 0)
/*     */               {
/* 599 */                 uniformName = uniformName.substring(0, arrpos);
/*     */               }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 607 */               if (gltype == 35664)
/*     */               {
/* 609 */                 glsize *= 2;
/*     */               }
/* 611 */               if (gltype == 35665)
/*     */               {
/* 613 */                 glsize *= 3;
/*     */               }
/* 615 */               if (gltype == 35666)
/*     */               {
/* 617 */                 glsize *= 4;
/*     */               }
/*     */               
/* 620 */               listUniforms.add(new Uniform(uniformName, location, gltype, glsize));
/*     */             } 
/*     */           } 
/*     */         }  } 
/* 624 */     }  this.uniforms = new Uniform[listUniforms.size()];
/*     */     
/* 626 */     for (iu = 0; iu < listUniforms.size(); iu++) {
/* 627 */       this.uniforms[iu] = listUniforms.get(iu);
/*     */     }
/* 629 */     if (GLHelper.useInstancing()) {
/*     */       
/* 631 */       int blockIndex = GL31.glGetUniformBlockIndex(this.programObject, "block0");
/* 632 */       if (blockIndex != -1)
/*     */       {
/* 634 */         GL31.glUniformBlockBinding(this.programObject, blockIndex, 0);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public final Uniform[] getUniforms() {
/* 641 */     return this.uniforms;
/*     */   }
/*     */ 
/*     */   
/*     */   public final Uniform getUniformByName(String uniformName) {
/* 646 */     if (this.uniforms == null)
/* 647 */       return null; 
/* 648 */     for (int iu = 0; iu < this.uniforms.length; iu++) {
/*     */       
/* 650 */       if (this.uniforms[iu] != null && this.uniforms[iu].getName().equalsIgnoreCase(uniformName))
/* 651 */         return this.uniforms[iu]; 
/*     */     } 
/* 653 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public final String getName() {
/* 658 */     return this.name;
/*     */   }
/*     */ 
/*     */   
/*     */   public final void setNumLights(int lights) {
/* 663 */     this.numLights = lights;
/*     */   }
/*     */ 
/*     */   
/*     */   public final int getNumLights() {
/* 668 */     return this.numLights;
/*     */   }
/*     */ 
/*     */   
/*     */   public Object getUniformCache(int location) {
/* 673 */     return this.cache[location];
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean setUniformCache(int location, float x, float y, float z, float w) {
/* 678 */     Object obj = getUniformCache(location);
/* 679 */     Vector4f vec = (obj instanceof Vector4f) ? (Vector4f)obj : new Vector4f();
/* 680 */     boolean ret = (!(obj instanceof Vector4f) || vec.x != x || vec.y != y || vec.z != z || vec.w != w);
/* 681 */     vec.set(x, y, z, w);
/* 682 */     setUniformCache(location, vec);
/* 683 */     return ret;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean setUniformCache(int location, int value) {
/* 688 */     Object obj = getUniformCache(location);
/* 689 */     AtomicInteger i = (obj instanceof AtomicInteger) ? (AtomicInteger)obj : new AtomicInteger();
/* 690 */     boolean ret = (!(obj instanceof AtomicInteger) || value != i.intValue());
/* 691 */     i.set(value);
/* 692 */     setUniformCache(location, i);
/* 693 */     return ret;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setUniformCache(int location, Object obj) {
/* 698 */     this.cache[location] = obj;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\shaders\Program.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */