/*    */ package com.mojang.joxsi.loader;
/*    */ 
/*    */ import java.io.Serializable;
/*    */ import java.util.Iterator;
/*    */ 
/*    */ public class SI_Envelope
/*    */   extends Template {
/*    */   public String envelope;
/*    */   public String deformer;
/*    */   public int nVertices;
/*    */   public VertexWeight[] vertexWeights;
/*    */   
/*    */   public class VertexWeight implements Serializable {
/*    */     public VertexWeight(SI_Envelope this$0) {
/* 15 */       this.this$0 = this$0;
/*    */     }
/*    */     public int vertexIndex;
/*    */     public float weight;
/*    */     final SI_Envelope this$0; }
/*    */   
/*    */   public void parse(RawTemplate rawtemplate) {
/* 22 */     Iterator iterator = rawtemplate.values.iterator();
/* 23 */     this.envelope = iterator.next();
/* 24 */     this.deformer = iterator.next();
/* 25 */     this.nVertices = ((Integer)iterator.next()).intValue();
/* 26 */     this.vertexWeights = new VertexWeight[this.nVertices];
/* 27 */     for (int i = 0; i < this.nVertices; i++) {
/* 28 */       this.vertexWeights[i] = new VertexWeight(this);
/* 29 */       (this.vertexWeights[i]).vertexIndex = (
/* 30 */         (Integer)iterator.next()).intValue();
/* 31 */       (this.vertexWeights[i]).weight = ((Float)iterator.next()).floatValue();
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\mojang\joxsi\loader\SI_Envelope.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */