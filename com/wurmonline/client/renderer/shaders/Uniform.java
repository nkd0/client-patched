/*    */ package com.wurmonline.client.renderer.shaders;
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
/*    */ public class Uniform
/*    */ {
/*    */   public static final int INVALIDTYPE = -1;
/*    */   public static final int FLOATARR = 0;
/*    */   public static final int MATRIXARR = 1;
/*    */   public static final int SAMPLER = 2;
/*    */   private String name;
/*    */   private int location;
/*    */   private int type;
/*    */   private int dimension;
/*    */   
/*    */   public Uniform(String name, int location, int type, int dimension) {
/* 25 */     this.name = (name != null) ? name : new String();
/* 26 */     this.location = location;
/* 27 */     this.type = type;
/* 28 */     this.dimension = dimension;
/*    */   }
/*    */ 
/*    */   
/*    */   public final String getName() {
/* 33 */     return this.name;
/*    */   }
/*    */ 
/*    */   
/*    */   public final int getLocation() {
/* 38 */     return this.location;
/*    */   }
/*    */ 
/*    */   
/*    */   public final int getType() {
/* 43 */     return this.type;
/*    */   }
/*    */ 
/*    */   
/*    */   public final int getDimension() {
/* 48 */     return this.dimension;
/*    */   }
/*    */ 
/*    */   
/*    */   public static int getTypeFromGL(int gltype) {
/* 53 */     if (gltype == 35664 || gltype == 35665 || gltype == 35666 || gltype == 5126)
/* 54 */       return 0; 
/* 55 */     if (gltype == 35676)
/* 56 */       return 1; 
/* 57 */     if (gltype == 35678)
/* 58 */       return 2; 
/* 59 */     return -1;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\shaders\Uniform.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */