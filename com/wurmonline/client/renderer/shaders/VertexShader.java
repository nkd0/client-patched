/*    */ package com.wurmonline.client.renderer.shaders;
/*    */ 
/*    */ import com.wurmonline.client.GameCrashedException;
/*    */ import com.wurmonline.client.WurmClientBase;
/*    */ import com.wurmonline.client.options.Options;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class VertexShader
/*    */   extends Shader
/*    */ {
/*    */   private VertexShader(String name) {
/* 15 */     super(name, 0);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void compile(String shaderSource, String customDefines) throws ShaderCompilationError {
/* 21 */     super.compile(shaderSource, customDefines);
/*    */   }
/*    */   
/*    */   public static VertexShader createShader(String name) {
/* 25 */     return createShader(name, "");
/*    */   }
/*    */   
/*    */   public static VertexShader createShader(String name, String customDefines) {
/* 29 */     if (!name.isEmpty()) {
/*    */       
/* 31 */       Shader prev = Shader.lookupVertexShader(name, customDefines);
/* 32 */       if (prev != null) {
/* 33 */         return (VertexShader)prev;
/*    */       }
/*    */     } 
/* 36 */     VertexShader shader = new VertexShader(name);
/*    */     
/* 38 */     if (!name.isEmpty()) {
/*    */       
/* 40 */       String source = WurmClientBase.getResourceManager().getResourceAsString(name);
/* 41 */       if (source != null && !source.isEmpty()) {
/*    */         
/*    */         try
/*    */         {
/* 45 */           shader.compile(source, customDefines);
/*    */         }
/* 47 */         catch (ShaderCompilationError err)
/*    */         {
/* 49 */           GameCrashedException.warn("Unable to compile vertex shader (" + name + "): " + err.toString());
/* 50 */           return null;
/*    */         }
/*    */       
/*    */       } else {
/*    */         
/* 55 */         GameCrashedException.warn("No resource for named vertex shader: " + name);
/* 56 */         return null;
/*    */       } 
/*    */       
/* 59 */       if (Options.glslDebugLoading.value()) {
/* 60 */         System.out.println("Loaded vertex shader " + name);
/*    */       }
/*    */     } 
/* 63 */     Shader.storeVertexShader(shader, customDefines);
/*    */     
/* 65 */     return shader;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\shaders\VertexShader.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */