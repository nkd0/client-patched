/*    */ package com.wurmonline.client.renderer.mesh;
/*    */ 
/*    */ import com.wurmonline.client.renderer.Color;
/*    */ import com.wurmonline.client.renderer.Matrix;
/*    */ import com.wurmonline.client.renderer.ModelRenderMode;
/*    */ import com.wurmonline.client.renderer.backend.Queue;
/*    */ import com.wurmonline.client.renderer.backend.RenderState;
/*    */ 
/*    */ 
/*    */ public class MeshInstance
/*    */ {
/*    */   private final MeshInstanceManager manager;
/*    */   private final Mesh mesh;
/*    */   
/*    */   public MeshInstance(MeshInstanceManager manager, Mesh mesh) {
/* 16 */     this.manager = manager;
/* 17 */     this.mesh = mesh;
/*    */   }
/*    */ 
/*    */   
/*    */   public final MeshInstanceManager getManager() {
/* 22 */     return this.manager;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public final void render(Queue queue, Matrix modelMatrix, Color color, Color emissive, RenderState state, ModelRenderMode mode, int rarity, float fraction, Mesh.LODLevel lodLevel) {
/* 28 */     this.mesh.render(queue, modelMatrix, color, emissive, state, mode, rarity, fraction, lodLevel);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\mesh\MeshInstance.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */