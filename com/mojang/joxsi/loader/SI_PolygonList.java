/*    */ package com.mojang.joxsi.loader;
/*    */ 
/*    */ import java.io.Serializable;
/*    */ import java.util.ListIterator;
/*    */ 
/*    */ public class SI_PolygonList
/*    */   extends Template {
/*    */   public static final String NORMAL = "NORMAL";
/*    */   public static final String COLOR = "COLOR";
/*    */   public static final String TEX_COORD_UV = "TEX_COORD_UV";
/*    */   public boolean newVersion;
/*    */   public int nbPolygons;
/*    */   public String elements;
/*    */   public String material;
/*    */   public int nbTotalVertices;
/*    */   public Polygon[] polygons;
/*    */   
/*    */   public class Polygon implements Serializable {
/*    */     public Polygon(SI_PolygonList this$0) {
/* 20 */       this.this$0 = this$0;
/*    */     }
/*    */     public int nbVertices;
/*    */     public int[] v;
/*    */     public int[] n;
/*    */     public int[] c;
/*    */     public int[][] uv;
/*    */     final SI_PolygonList this$0; }
/*    */   
/*    */   public void parse(RawTemplate rawtemplate) {
/* 30 */     ListIterator listiterator = rawtemplate.values.listIterator();
/* 31 */     this.nbPolygons = ((Integer)listiterator.next()).intValue();
/* 32 */     this.elements = (String)listiterator.next();
/* 33 */     Object object = listiterator.next();
/* 34 */     listiterator.previous();
/* 35 */     if (object instanceof String)
/* 36 */       this.material = (String)listiterator.next(); 
/* 37 */     this.nbTotalVertices = ((Integer)listiterator.next()).intValue();
/* 38 */     this.polygons = new Polygon[this.nbPolygons]; int i;
/* 39 */     for (i = 0; i < this.nbPolygons; i++) {
/* 40 */       this.polygons[i] = new Polygon(this);
/* 41 */       (this.polygons[i]).nbVertices = (
/* 42 */         (Integer)listiterator.next()).intValue();
/*    */     } 
/* 44 */     for (i = 0; i < this.nbPolygons; i++) {
/* 45 */       (this.polygons[i]).v = new int[(this.polygons[i]).nbVertices];
/* 46 */       for (int i_0_ = 0; i_0_ < (this.polygons[i]).nbVertices; i_0_++)
/* 47 */         (this.polygons[i]).v[i_0_] = (
/* 48 */           (Integer)listiterator.next()).intValue(); 
/*    */     } 
/* 50 */     if (this.elements.indexOf("NORMAL") >= 0) {
/* 51 */       for (i = 0; i < this.nbPolygons; i++) {
/* 52 */         (this.polygons[i]).n = new int[(this.polygons[i]).nbVertices];
/* 53 */         for (int i_1_ = 0; i_1_ < (this.polygons[i]).nbVertices; i_1_++) {
/* 54 */           (this.polygons[i]).n[i_1_] = (
/* 55 */             (Integer)listiterator.next()).intValue();
/*    */         }
/*    */       } 
/*    */     }
/* 59 */     for (i = 0; this.elements.indexOf("TEX_COORD_UV" + i) >= 0; i++);
/*    */ 
/*    */     
/* 62 */     if (i == 0 && this.elements.indexOf("TEX_COORD_UV") >= 0)
/* 63 */       i++; 
/* 64 */     for (int i_2_ = 0; i_2_ < this.nbPolygons; i_2_++)
/* 65 */       (this.polygons[i_2_]).uv = new int[i][]; 
/* 66 */     for (int i_3_ = 0; i_3_ < i; i_3_++) {
/* 67 */       for (int i_4_ = 0; i_4_ < this.nbPolygons; i_4_++) {
/* 68 */         (this.polygons[i_4_]).uv[i_3_] = new int[(this.polygons[i_4_]).nbVertices];
/* 69 */         for (int i_5_ = 0; i_5_ < (this.polygons[i_4_]).nbVertices; i_5_++)
/* 70 */           (this.polygons[i_4_]).uv[i_3_][i_5_] = (
/* 71 */             (Integer)listiterator.next()).intValue(); 
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\mojang\joxsi\loader\SI_PolygonList.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */