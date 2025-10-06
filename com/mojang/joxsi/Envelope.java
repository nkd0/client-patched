/*    */ package com.mojang.joxsi;
/*    */ 
/*    */ import com.mojang.joxsi.loader.SI_Envelope;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class Envelope
/*    */ {
/*    */   public SI_Envelope.VertexWeight[] vertexWeights;
/*    */   public Model envelopeModel;
/*    */   public Model deformerModel;
/* 12 */   public float[] deformationMatrix = new float[16];
/*    */ 
/*    */   
/*    */   public Envelope(SI_Envelope.VertexWeight[] vertexweights, Model model, Model model_0_) {
/* 16 */     this.vertexWeights = vertexweights;
/* 17 */     this.envelopeModel = model;
/* 18 */     this.deformerModel = model_0_;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\mojang\joxsi\Envelope.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */