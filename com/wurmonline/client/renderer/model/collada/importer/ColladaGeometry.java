/*    */ package com.wurmonline.client.renderer.model.collada.importer;
/*    */ 
/*    */ 
/*    */ public final class ColladaGeometry
/*    */ {
/*    */   private TriangleMesh[] triangleMeshList;
/*    */   private final String name;
/*    */   
/*    */   public ColladaGeometry(String name) {
/* 10 */     this.name = name;
/*    */   }
/*    */ 
/*    */   
/*    */   public ColladaGeometry(ColladaGeometry orig) {
/* 15 */     this.name = orig.name;
/*    */     
/* 17 */     if (orig.triangleMeshList != null) {
/*    */       
/* 19 */       this.triangleMeshList = new TriangleMesh[orig.triangleMeshList.length];
/*    */       
/* 21 */       for (int x = 0; x < orig.triangleMeshList.length; x++)
/*    */       {
/* 23 */         this.triangleMeshList[x] = new TriangleMesh(orig.triangleMeshList[x]);
/*    */       }
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public TriangleMesh[] getTriangleMeshArray() {
/* 30 */     return this.triangleMeshList;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void setTriangleMeshArray(TriangleMesh[] aTriangleMeshList) {
/* 41 */     this.triangleMeshList = aTriangleMeshList;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\model\collada\importer\ColladaGeometry.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */