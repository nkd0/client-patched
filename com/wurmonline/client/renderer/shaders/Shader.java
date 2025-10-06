/*     */ package com.wurmonline.client.renderer.shaders;
/*     */ 
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.util.GLHelper;
/*     */ import java.util.HashMap;
/*     */ import java.util.Map;
/*     */ import org.lwjgl.opengl.ARBShaderObjects;
/*     */ import org.lwjgl.opengl.GL11;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Shader
/*     */ {
/*     */   public static final int SHADERTYPE_VERTEX = 0;
/*     */   public static final int SHADERTYPE_PIXEL = 1;
/*  31 */   private static final Map<String, Shader> vertexShaders = new HashMap<>();
/*  32 */   private static final Map<String, Shader> pixelShaders = new HashMap<>();
/*     */   
/*     */   private String name;
/*  35 */   private int shaderObject = 0;
/*     */   private int shaderType;
/*     */   private boolean compiled = false;
/*  38 */   private int refs = 0;
/*     */   
/*  40 */   private static String shaderDefines = "";
/*  41 */   public static int maxLights = 8;
/*     */ 
/*     */   
/*     */   protected Shader(String name, int shaderType) {
/*  45 */     this.name = name.isEmpty() ? "_unnamed" : name;
/*  46 */     this.shaderType = shaderType;
/*     */   }
/*     */ 
/*     */   
/*     */   public final String getName() {
/*  51 */     return this.name;
/*     */   }
/*     */ 
/*     */   
/*     */   public final int getObject() {
/*  56 */     return this.shaderObject;
/*     */   }
/*     */ 
/*     */   
/*     */   public final boolean isCompiled() {
/*  61 */     return this.compiled;
/*     */   }
/*     */ 
/*     */   
/*     */   public void ref() {
/*  66 */     this.refs++;
/*     */   }
/*     */ 
/*     */   
/*     */   public void unref() {
/*  71 */     if (--this.refs == 0) {
/*  72 */       delete();
/*     */     }
/*     */   }
/*     */   
/*     */   protected void create() {
/*  77 */     if (this.shaderObject == 0)
/*     */     {
/*  79 */       if (Options.useGLSL.inCore()) {
/*  80 */         this.shaderObject = GL20.glCreateShader((this.shaderType == 0) ? 35633 : 35632);
/*     */       } else {
/*  82 */         this.shaderObject = ARBShaderObjects.glCreateShaderObjectARB((this.shaderType == 0) ? 35633 : 35632);
/*     */       } 
/*     */     }
/*     */   }
/*     */   
/*     */   protected void delete() {
/*  88 */     if (this.shaderType == 0)
/*  89 */       vertexShaders.remove(this.name); 
/*  90 */     if (this.shaderType == 1)
/*  91 */       pixelShaders.remove(this.name); 
/*  92 */     if (this.shaderObject != 0) {
/*     */       
/*  94 */       if (Options.useGLSL.inCore()) {
/*  95 */         GL20.glDeleteShader(this.shaderObject);
/*     */       } else {
/*  97 */         ARBShaderObjects.glDeleteObjectARB(this.shaderObject);
/*  98 */       }  this.shaderObject = 0;
/*  99 */       this.compiled = false;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void compile(String shaderSource, String customDefines) throws ShaderCompilationError {
/* 105 */     if (this.shaderObject == 0) {
/* 106 */       create();
/*     */     }
/* 108 */     this.compiled = false;
/*     */     
/* 110 */     if (Options.useGLSL.inCore()) {
/*     */ 
/*     */       
/* 113 */       String[] shaderParts = shaderSource.split("\n", 2);
/* 114 */       GL20.glShaderSource(this.shaderObject, shaderParts[0] + "\n" + shaderDefines + "\n" + customDefines + "\n" + shaderParts[1]);
/* 115 */       GL20.glCompileShader(this.shaderObject);
/*     */       
/* 117 */       int compileStatus = GL20.glGetShaderi(this.shaderObject, 35713);
/* 118 */       String compileLog = (Options.glslDebugLoading.value() || compileStatus == 0) ? GL20.glGetShaderInfoLog(this.shaderObject, 2048) : "<no message>";
/* 119 */       if (compileStatus == 0) {
/* 120 */         throw new ShaderCompilationError(compileLog);
/*     */       }
/* 122 */       if (Options.glslDebugLoading.value() && compileLog != null && compileLog.length() > 0) {
/* 123 */         System.out.println("Shader '" + this.name + "' log: " + compileLog);
/*     */       }
/*     */     } else {
/*     */       
/* 127 */       String[] shaderParts = shaderSource.split("\n", 2);
/* 128 */       ARBShaderObjects.glShaderSourceARB(this.shaderObject, shaderParts[0] + "\n" + shaderDefines + "\n" + customDefines + "\n" + shaderParts[1]);
/* 129 */       ARBShaderObjects.glCompileShaderARB(this.shaderObject);
/*     */       
/* 131 */       int compileStatus = ARBShaderObjects.glGetObjectParameteriARB(this.shaderObject, 35713);
/* 132 */       String compileLog = (Options.glslDebugLoading.value() || compileStatus == 0) ? ARBShaderObjects.glGetInfoLogARB(this.shaderObject, 2048) : "<no message>";
/* 133 */       if (compileStatus == 0) {
/* 134 */         throw new ShaderCompilationError(compileLog);
/*     */       }
/* 136 */       if (Options.glslDebugLoading.value() && compileLog != null && compileLog.length() > 0) {
/* 137 */         System.out.println("Shader '" + this.name + "' log: " + compileLog);
/*     */       }
/*     */     } 
/* 140 */     this.compiled = true;
/*     */   }
/*     */ 
/*     */   
/*     */   protected static Shader lookupVertexShader(String name, String customDefines) {
/* 145 */     if (vertexShaders == null)
/* 146 */       return null; 
/* 147 */     return vertexShaders.get(name + ":" + customDefines);
/*     */   }
/*     */ 
/*     */   
/*     */   protected static void storeVertexShader(Shader shader, String customDefines) {
/* 152 */     vertexShaders.put(shader.getName() + ":" + customDefines, shader);
/*     */   }
/*     */ 
/*     */   
/*     */   protected static Shader lookupPixelShader(String name, String customDefines) {
/* 157 */     if (pixelShaders == null)
/* 158 */       return null; 
/* 159 */     return pixelShaders.get(name + ":" + customDefines);
/*     */   }
/*     */ 
/*     */   
/*     */   protected static void storePixelShader(Shader shader, String customDefines) {
/* 164 */     pixelShaders.put(shader.getName() + ":" + customDefines, shader);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void initializeDefines(int maxLights) {
/* 169 */     String renderer = GL11.glGetString(7937);
/* 170 */     String glslVersion = GL11.glGetString(35724);
/* 171 */     int dot = glslVersion.indexOf('.');
/* 172 */     int space = glslVersion.indexOf(' ', dot);
/*     */     
/* 174 */     int major = Integer.parseInt(glslVersion.substring(0, dot));
/* 175 */     int minor = Integer.parseInt(glslVersion.substring(dot + 1, (space > 0) ? space : glslVersion.length()));
/*     */     
/* 177 */     if (minor > 10) {
/* 178 */       minor /= 10;
/*     */     }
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
/* 192 */     shaderDefines = "#define USE_CLIP_VERTEX 1\n";
/* 193 */     System.out.println("GLSL defines (" + major + "." + minor + "): " + shaderDefines);
/*     */     
/* 195 */     shaderDefines += "#define MAX_LIGHTS " + maxLights + "\n";
/*     */     
/* 197 */     if (GLHelper.useNormalMaps())
/*     */     {
/* 199 */       shaderDefines += "#define USE_NORMAL_MAPS 1\n";
/*     */     }
/* 201 */     if (GLHelper.useInstancing())
/*     */     {
/* 203 */       shaderDefines += "#define MAX_INSTANCES " + GLHelper.getMaxInstances() + "\n";
/*     */     }
/*     */     
/* 206 */     Shader.maxLights = maxLights;
/*     */   }
/*     */ 
/*     */   
/*     */   public static int getMaxLights() {
/* 211 */     return maxLights;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\shaders\Shader.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */