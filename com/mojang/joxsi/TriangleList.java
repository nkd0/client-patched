/*    */ package com.mojang.joxsi;
/*    */ 
/*    */ import com.mojang.joxsi.loader.SI_TriangleList;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class TriangleList
/*    */ {
/*    */   private static final int MAX_ENVELOPES = 4;
/*    */   private static final int MAX_TEXTURES = 4;
/*    */   public Shape shape;
/*    */   public int vertices;
/*    */   public int[] vertexIndexes;
/*    */   public int[] normalIndexes;
/*    */   public int[] colorIndexes;
/*    */   public int[][] texCoordIndexes;
/*    */   public int[][] envelopeIndexes;
/*    */   public int[] envelopeCounts;
/*    */   public float[][] envelopeWeights;
/*    */   public Envelope[] envelopes;
/*    */   public boolean hasNormals;
/*    */   public boolean hasColors;
/* 23 */   public boolean[] hasTexCoords = new boolean[4];
/*    */   
/*    */   public String material;
/*    */   public Scene scene;
/*    */   
/*    */   public TriangleList(Scene scene, Shape shape, SI_TriangleList si_trianglelist) {
/* 29 */     this.scene = scene;
/* 30 */     this.shape = shape;
/* 31 */     this.material = si_trianglelist.material;
/* 32 */     this.vertices = si_trianglelist.nbTriangles * 3;
/* 33 */     String string = String.valueOf(si_trianglelist.elements) + "|";
/* 34 */     this.hasNormals = (string.indexOf("NORMAL|") >= 0);
/* 35 */     this.hasColors = (string.indexOf("COLOR|") >= 0);
/* 36 */     this.vertexIndexes = new int[this.vertices];
/* 37 */     if (this.hasNormals)
/* 38 */       this.normalIndexes = new int[this.vertices]; 
/* 39 */     if (this.hasColors)
/* 40 */       this.colorIndexes = new int[this.vertices]; 
/* 41 */     this.texCoordIndexes = new int[4][]; int i;
/* 42 */     for (i = 0; i < 4; i++) {
/* 43 */       this.hasTexCoords[i] = (string.indexOf("TEX_COORD_UV" + i + "|") >= 0);
/* 44 */       if (this.hasTexCoords[i])
/* 45 */         this.texCoordIndexes[i] = new int[this.vertices]; 
/*    */     } 
/* 47 */     for (i = 0; i < si_trianglelist.nbTriangles; i++) {
/* 48 */       SI_TriangleList.Triangle triangle = si_trianglelist.triangles[i];
/* 49 */       for (int i_0_ = 0; i_0_ < 3; i_0_++) {
/* 50 */         this.vertexIndexes[i * 3 + i_0_] = triangle.v[i_0_];
/* 51 */         if (this.hasNormals)
/* 52 */           this.normalIndexes[i * 3 + i_0_] = triangle.n[i_0_]; 
/* 53 */         if (this.hasColors)
/* 54 */           this.colorIndexes[i * 3 + i_0_] = triangle.c[i_0_]; 
/* 55 */         for (int i_1_ = 0; i_1_ < 4; i_1_++) {
/* 56 */           if (this.hasTexCoords[i_1_])
/* 57 */             this.texCoordIndexes[i_1_][i * 3 + i_0_] = 
/* 58 */               triangle.uv[i_1_][i_0_]; 
/*    */         } 
/*    */       } 
/*    */     } 
/*    */   }
/*    */   
/*    */   public void setEnvelopes(Envelope[] envelopes) {
/* 65 */     this.envelopes = envelopes;
/* 66 */     this.envelopeIndexes = new int[4][this.vertices];
/* 67 */     this.envelopeWeights = new float[4][this.vertices];
/* 68 */     this.envelopeCounts = new int[this.vertices];
/* 69 */     for (int i = 0; i < envelopes.length; i++) {
/* 70 */       Envelope envelope = envelopes[i];
/* 71 */       for (int i_2_ = 0; i_2_ < envelope.vertexWeights.length; i_2_++) {
/* 72 */         int i_3_ = (envelope.vertexWeights[i_2_]).vertexIndex;
/* 73 */         float f = (envelope.vertexWeights[i_2_]).weight / 100.0F;
/* 74 */         if (i_3_ < this.vertices)
/* 75 */           if (this.envelopeCounts[i_3_] == 4) {
/* 76 */             System.out.println("Warning: More than 4 on vertex " + 
/* 77 */                 i_3_ + "!");
/*    */           } else {
/* 79 */             int i_4_ = this.envelopeCounts[i_3_];
/* 80 */             this.envelopeIndexes[i_4_][i_3_] = i;
/* 81 */             this.envelopeWeights[i_4_][i_3_] = f;
/* 82 */             this.envelopeCounts[i_3_] = this.envelopeCounts[i_3_] + 1;
/*    */           }  
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\mojang\joxsi\TriangleList.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */