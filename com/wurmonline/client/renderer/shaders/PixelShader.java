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
/*    */ public final class PixelShader
/*    */   extends Shader
/*    */ {
/*    */   private PixelShader(String name) {
/* 15 */     super(name, 1);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void compile(String shaderSource, String customDefines) throws ShaderCompilationError {
/* 21 */     super.compile(shaderSource, customDefines);
/*    */   }
/*    */ 
/*    */   
/*    */   public static PixelShader createShader(String name) {
/* 26 */     return createShader(name, "");
/*    */   }
/*    */ 
/*    */   
/*    */   public static PixelShader createShader(String name, String customDefines) {
/* 31 */     if (!name.isEmpty()) {
/*    */       
/* 33 */       Shader prev = Shader.lookupPixelShader(name, customDefines);
/* 34 */       if (prev != null) {
/* 35 */         return (PixelShader)prev;
/*    */       }
/*    */     } 
/* 38 */     PixelShader shader = new PixelShader(name);
/*    */     
/* 40 */     if (!name.isEmpty()) {
/*    */       
/* 42 */       String source = WurmClientBase.getResourceManager().getResourceAsString(name);
/* 43 */       if (source != null && !source.isEmpty()) {
/*    */         
/*    */         try
/*    */         {
/* 47 */           shader.compile(source, customDefines);
/*    */         }
/* 49 */         catch (ShaderCompilationError err)
/*    */         {
/* 51 */           GameCrashedException.warn("Unable to compile pixel shader (" + name + "): " + err.toString());
/* 52 */           return null;
/*    */         }
/*    */       
/*    */       } else {
/*    */         
/* 57 */         GameCrashedException.warn("No resource for named pixel shader: " + name);
/* 58 */         return null;
/*    */       } 
/*    */       
/* 61 */       if (Options.glslDebugLoading.value()) {
/* 62 */         System.out.println("Loaded pixel shader " + name);
/*    */       }
/*    */     } 
/* 65 */     Shader.storePixelShader(shader, customDefines);
/*    */     
/* 67 */     return shader;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\shaders\PixelShader.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */