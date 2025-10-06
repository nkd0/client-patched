/*    */ package com.mojang.joxsi.loader;
/*    */ 
/*    */ import java.io.Serializable;
/*    */ import java.util.ListIterator;
/*    */ 
/*    */ public class SI_TriangleList
/*    */   extends Template
/*    */ {
/*    */   public static final String NORMAL = "NORMAL";
/*    */   public static final String COLOR = "COLOR";
/*    */   public static final String TEX_COORD_UV = "TEX_COORD_UV";
/*    */   public boolean newVersion;
/*    */   public int nbTriangles;
/*    */   public String elements;
/*    */   public String material;
/*    */   public Triangle[] triangles;
/*    */   
/*    */   public static class Triangle
/*    */     implements Serializable
/*    */   {
/*    */     public int[] v;
/*    */     public int[] n;
/*    */     public int[] c;
/*    */     public int[][] uv;
/*    */   }
/*    */   
/*    */   public void parse(RawTemplate rawtemplate) {
/* 28 */     ListIterator listiterator = rawtemplate.values.listIterator();
/* 29 */     this.nbTriangles = ((Integer)listiterator.next()).intValue();
/* 30 */     this.elements = (String)listiterator.next();
/* 31 */     Object object = listiterator.next();
/* 32 */     listiterator.previous();
/* 33 */     if (object instanceof String)
/* 34 */       this.material = (String)listiterator.next(); 
/* 35 */     this.triangles = new Triangle[this.nbTriangles]; int i;
/* 36 */     for (i = 0; i < this.nbTriangles; i++) {
/* 37 */       this.triangles[i] = new Triangle();
/* 38 */       (this.triangles[i]).v = new int[3];
/* 39 */       for (int i_0_ = 0; i_0_ < 3; i_0_++)
/* 40 */         (this.triangles[i]).v[i_0_] = (
/* 41 */           (Integer)listiterator.next()).intValue(); 
/*    */     } 
/* 43 */     if (this.elements.indexOf("NORMAL") >= 0) {
/* 44 */       for (i = 0; i < this.nbTriangles; i++) {
/* 45 */         (this.triangles[i]).n = new int[3];
/* 46 */         for (int i_1_ = 0; i_1_ < 3; i_1_++) {
/* 47 */           (this.triangles[i]).n[i_1_] = (
/* 48 */             (Integer)listiterator.next()).intValue();
/*    */         }
/*    */       } 
/*    */     }
/* 52 */     for (i = 0; this.elements.indexOf("TEX_COORD_UV" + i) >= 0; i++);
/*    */ 
/*    */     
/* 55 */     if (i == 0 && this.elements.indexOf("TEX_COORD_UV") >= 0)
/* 56 */       i++; 
/* 57 */     for (int i_2_ = 0; i_2_ < this.nbTriangles; i_2_++)
/* 58 */       (this.triangles[i_2_]).uv = new int[i][]; 
/* 59 */     for (int i_3_ = 0; i_3_ < i; i_3_++) {
/* 60 */       for (int i_4_ = 0; i_4_ < this.nbTriangles; i_4_++) {
/* 61 */         (this.triangles[i_4_]).uv[i_3_] = new int[3];
/* 62 */         for (int i_5_ = 0; i_5_ < 3; i_5_++)
/* 63 */           (this.triangles[i_4_]).uv[i_3_][i_5_] = (
/* 64 */             (Integer)listiterator.next()).intValue(); 
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\mojang\joxsi\loader\SI_TriangleList.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */