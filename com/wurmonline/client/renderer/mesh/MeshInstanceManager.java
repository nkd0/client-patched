/*    */ package com.wurmonline.client.renderer.mesh;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class MeshInstanceManager
/*    */ {
/*    */   public final MeshInstance createInstance(Mesh mesh) {
/* 11 */     return new MeshInstance(this, mesh);
/*    */   }
/*    */ 
/*    */   
/*    */   public final void destroyInstance(MeshInstance instance) {
/* 16 */     if (instance == null)
/*    */       return; 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\mesh\MeshInstanceManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */