/*     */ package com.wurmonline.client.renderer;
/*     */ 
/*     */ import com.wurmonline.client.WurmClientBase;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.shaders.Program;
/*     */ import java.util.HashMap;
/*     */ import java.util.Map;
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class Material
/*     */ {
/*  13 */   private int refs = 0;
/*     */   
/*     */   private String name;
/*     */   private Program program;
/*     */   private boolean hasGPUSkinning;
/*     */   private String customDefines;
/*  19 */   private static final Map<String, Material> materials = new HashMap<>();
/*     */ 
/*     */   
/*     */   private Material(String name, String customDefines) {
/*  23 */     this.name = name;
/*  24 */     this.customDefines = customDefines;
/*  25 */     materials.put(this.name + ":" + customDefines, this);
/*     */   }
/*     */ 
/*     */   
/*     */   public void ref() {
/*  30 */     this.refs++;
/*     */   }
/*     */ 
/*     */   
/*     */   public void unref() {
/*  35 */     if (--this.refs == 0) {
/*  36 */       delete();
/*     */     }
/*     */   }
/*     */   
/*     */   protected void delete() {
/*  41 */     materials.remove(this.name + ":" + this.customDefines);
/*  42 */     if (this.program != null) {
/*  43 */       this.program.unref();
/*     */     }
/*  45 */     this.program = null;
/*     */   }
/*     */ 
/*     */   
/*     */   public static void preload() {
/*  50 */     if (Options.useGLSL.disabled()) {
/*     */       return;
/*     */     }
/*  53 */     System.out.println("Preloading builtin materials");
/*     */     
/*  55 */     String def = WurmClientBase.getResourceManager().getResourceAsString("material.preload");
/*  56 */     if (def.length() == 0) {
/*     */       return;
/*     */     }
/*  59 */     String[] lines = def.split("\\r?\\n");
/*  60 */     for (int line = 0; line < lines.length; line++) {
/*  61 */       load(lines[line]);
/*     */     }
/*  63 */     System.out.println("Preloading builtin materials done");
/*     */   }
/*     */ 
/*     */   
/*     */   public static Material load(String name) {
/*  68 */     return load(name, "");
/*     */   }
/*     */ 
/*     */   
/*     */   public static Material load(String name, String customDefines) {
/*  73 */     if (name == null || name.length() <= 0) {
/*  74 */       return null;
/*     */     }
/*  76 */     Material material = materials.get(name + ":" + customDefines);
/*  77 */     if (material != null) {
/*     */       
/*  79 */       material.ref();
/*  80 */       return material;
/*     */     } 
/*     */     
/*  83 */     material = new Material(name, customDefines);
/*  84 */     material.ref();
/*     */     
/*  86 */     material.readResource();
/*  87 */     if (!material.valid()) {
/*  88 */       return null;
/*     */     }
/*  90 */     return material;
/*     */   }
/*     */ 
/*     */   
/*     */   public static Material create(String name) {
/*  95 */     Material material = materials.get(name);
/*  96 */     if (material != null) {
/*     */       
/*  98 */       material.ref();
/*  99 */       return material;
/*     */     } 
/*     */     
/* 102 */     material = new Material(name, "");
/* 103 */     material.ref();
/*     */     
/* 105 */     return material;
/*     */   }
/*     */ 
/*     */   
/*     */   public MaterialInstance instance() {
/* 110 */     return MaterialInstance.create(this);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void readResource() {
/* 116 */     this.hasGPUSkinning = false;
/*     */     
/* 118 */     String def = WurmClientBase.getResourceManager().getResourceAsString(this.name);
/* 119 */     if (def.length() == 0) {
/*     */       return;
/*     */     }
/* 122 */     String[] lines = def.split("\\r?\\n");
/* 123 */     for (int line = 0; line < lines.length; line++) {
/*     */       
/* 125 */       String[] tokens = lines[line].split("\\s+");
/* 126 */       if (tokens.length < 2) {
/*     */         
/* 128 */         if (tokens.length > 0) {
/* 129 */           System.out.println("Invalid declaration in material '" + this.name + "': " + lines[line]);
/*     */         }
/*     */       } else {
/*     */         
/* 133 */         String programName = null;
/* 134 */         int lightVariation = -1;
/*     */         
/* 136 */         if (tokens[0].length() < 2 || tokens[1].length() == 0) {
/*     */           
/* 138 */           System.out.println("Invalid declaration in material '" + this.name + "': " + lines[line]);
/*     */         }
/*     */         else {
/*     */           
/* 142 */           if (tokens[0].equalsIgnoreCase("program")) {
/*     */             
/* 144 */             programName = tokens[1];
/* 145 */             lightVariation = -1;
/*     */           }
/* 147 */           else if (tokens[0].equalsIgnoreCase("program_lightvariation")) {
/*     */             
/* 149 */             lightVariation = Integer.parseInt(tokens[1]);
/* 150 */             programName = tokens[2];
/*     */           }
/* 152 */           else if (tokens[0].equalsIgnoreCase("gpuskin")) {
/* 153 */             this.hasGPUSkinning = Boolean.parseBoolean(tokens[1]);
/*     */           } 
/* 155 */           if (programName != null && !Options.useGLSL.disabled()) {
/*     */ 
/*     */             
/* 158 */             Program loadedProgram = Program.load(programName, this.customDefines);
/* 159 */             if (loadedProgram == null)
/*     */             
/* 161 */             { System.out.println("Unable to load material program: " + this.name + " : " + programName);
/*     */                }
/*     */             
/* 164 */             else if (!loadedProgram.isValidated())
/*     */             
/* 166 */             { System.out.println("Skipping unvalidated material program: " + this.name + " : " + programName); }
/*     */             else
/*     */             
/* 169 */             { this.program = loadedProgram; } 
/*     */           } 
/*     */         } 
/*     */       } 
/* 173 */     }  if (Options.glslDebugLoading.value()) {
/* 174 */       System.out.println("Loaded material " + this.name);
/*     */     }
/*     */   }
/*     */   
/*     */   public final boolean valid() {
/* 179 */     return (this.program != null);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setProgram(Program program) {
/* 184 */     if (this.program != null)
/* 185 */       this.program.unref(); 
/* 186 */     this.program = program;
/* 187 */     if (this.program != null) {
/* 188 */       this.program.ref();
/*     */     }
/*     */   }
/*     */   
/*     */   public final Program getProgram() {
/* 193 */     return this.program;
/*     */   }
/*     */ 
/*     */   
/*     */   public final boolean hasGPUSkinning() {
/* 198 */     return this.hasGPUSkinning;
/*     */   }
/*     */ 
/*     */   
/*     */   public static boolean gpuSkinningSupported() {
/* 203 */     return (Options.gpuSkinning.value() && !Options.useGLSL.disabled() && !Options.useVBO.disabled());
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\Material.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */