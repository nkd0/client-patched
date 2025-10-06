/*    */ package com.wurmonline.client.renderer.model.collada.importer;
/*    */ 
/*    */ import com.jmex.model.collada.schema.library_materialsType;
/*    */ import com.jmex.model.collada.schema.materialType;
/*    */ import com.wurmonline.client.renderer.model.collada.material.ColladaMaterial;
/*    */ import com.wurmonline.client.renderer.model.collada.util.Util;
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
/*    */ public final class ColladaImportMaterial
/*    */ {
/*    */   public static void processMaterialLibrary(library_materialsType libraryMaterial) throws Exception {
/* 20 */     if (libraryMaterial.hasmaterial())
/*    */     {
/* 22 */       for (int i = 0; i < libraryMaterial.getmaterialCount(); i++)
/*    */       {
/* 24 */         processMaterial(libraryMaterial.getmaterialAt(i));
/*    */       }
/*    */     }
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private static void processMaterial(materialType material) throws Exception {
/* 38 */     ColladaMaterial colladaMaterial = new ColladaMaterial();
/* 39 */     String url = null;
/*    */     
/* 41 */     if (material.hasinstance_effect()) {
/*    */       
/* 43 */       url = Util.removeFirstIfSign(material.getinstance_effect().geturl().toString(), "#");
/* 44 */       String matName = material.getname().getValue().toString();
/* 45 */       colladaMaterial.setName(matName);
/* 46 */       ColladaImporter.put(url, colladaMaterial);
/* 47 */       ColladaImporter.put(matName, url);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\model\collada\importer\ColladaImportMaterial.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */