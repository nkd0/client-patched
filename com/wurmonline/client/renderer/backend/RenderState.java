/*    */ package com.wurmonline.client.renderer.backend;
/*    */ 
/*    */ import com.wurmonline.client.renderer.shaders.Program;
/*    */ import com.wurmonline.client.renderer.shaders.ProgramBindings;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class RenderState
/*    */ {
/* 52 */   public static final RenderState RENDERSTATE_DEFAULT = new RenderState();
/*    */   
/* 54 */   public static final RenderState RENDERSTATE_ALPHABLEND = new RenderState(); static {
/* 55 */     RENDERSTATE_ALPHABLEND.blendmode = Primitive.BlendMode.ALPHABLEND;
/* 56 */     RENDERSTATE_ALPHABLEND.depthwrite = false;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/* 64 */   public Primitive.BlendMode blendmode = Primitive.BlendMode.OPAQUE;
/* 65 */   public Primitive.TestFunc alphatest = Primitive.TestFunc.ALWAYS;
/* 66 */   public float alphaval = 0.0F;
/*    */   public boolean depthwrite = true;
/* 68 */   public Primitive.TestFunc depthtest = Primitive.TestFunc.LESSEQUAL;
/* 69 */   public float depthOffset = 0.0F;
/*    */   public boolean twosided = false;
/*    */   public boolean nolight = false;
/*    */   public boolean nofog = false;
/* 73 */   public Primitive.CustomPrimitive customstate = null;
/*    */   public Program program;
/*    */   public ProgramBindings bindings;
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\backend\RenderState.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */