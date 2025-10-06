/*    */ package com.mojang.joxsi.loader;
/*    */ 
/*    */ import java.util.Iterator;
/*    */ 
/*    */ 
/*    */ public class SI_Cluster
/*    */   extends Template
/*    */ {
/*    */   public String referencedModel;
/*    */   public String weighting;
/*    */   public String clusterCenterReference;
/*    */   public int nbVertices;
/*    */   public int[] vertexIndexes;
/*    */   
/*    */   public void parse(RawTemplate rawtemplate) {
/* 16 */     Iterator iterator = rawtemplate.values.iterator();
/* 17 */     this.referencedModel = iterator.next();
/* 18 */     this.weighting = iterator.next();
/* 19 */     this.clusterCenterReference = iterator.next();
/* 20 */     this.nbVertices = ((Integer)iterator.next()).intValue();
/* 21 */     this.vertexIndexes = new int[this.nbVertices];
/* 22 */     for (int i = 0; i < this.nbVertices; i++)
/* 23 */       this.vertexIndexes[i] = ((Integer)iterator.next()).intValue(); 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\mojang\joxsi\loader\SI_Cluster.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */