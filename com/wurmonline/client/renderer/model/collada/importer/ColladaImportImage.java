/*    */ package com.wurmonline.client.renderer.model.collada.importer;
/*    */ 
/*    */ import com.jmex.model.collada.schema.imageType;
/*    */ import com.jmex.model.collada.schema.library_imagesType;
/*    */ import java.util.logging.Logger;
/*    */ 
/*    */ 
/*    */ public final class ColladaImportImage
/*    */ {
/* 10 */   private static final Logger logger = Logger.getLogger(ColladaImportImage.class.getName());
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
/*    */   public static final void processImageLibrary(library_imagesType libraryImage) throws Exception {
/* 30 */     if (libraryImage.hasimage())
/*    */     {
/* 32 */       for (int i = 0; i < libraryImage.getimageCount(); i++)
/*    */       {
/* 34 */         processImage(libraryImage.getimageAt(i));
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
/*    */   
/*    */   private static final void processImage(imageType image) throws Exception {
/* 49 */     if (image.hasdata())
/*    */     {
/* 51 */       logger.warning("Raw data images not supported.");
/*    */     }
/* 53 */     if (image.hasinit_from())
/*    */     {
/* 55 */       ColladaImporter.put(image.getid().toString(), image.getinit_from().toString());
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\model\collada\importer\ColladaImportImage.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */