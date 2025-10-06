/*    */ package com.wurmonline.client.renderer.model.collada;
/*    */ 
/*    */ import com.wurmonline.client.renderer.cell.CellRenderable;
/*    */ import com.wurmonline.client.renderer.model.collada.importer.ColladaModel;
/*    */ 
/*    */ public class ColladaAnimationJobArg
/*    */ {
/*  8 */   public CellRenderable[] renderable = new CellRenderable[32];
/*  9 */   public ColladaModel[] model = new ColladaModel[32];
/* 10 */   public ColladaModelData[] modelData = new ColladaModelData[32];
/*    */   public int num;
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\model\collada\ColladaAnimationJobArg.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */