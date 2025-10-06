/*    */ package com.mojang.joxsi;
/*    */ 
/*    */ import com.mojang.joxsi.loader.SI_PolygonList;
/*    */ import com.mojang.joxsi.loader.SI_TriangleList;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class Tesselator
/*    */ {
/*    */   public static void tesselate(SI_PolygonList.Polygon polygon, List list) {
/* 13 */     if (polygon.nbVertices == 3) {
/* 14 */       SI_TriangleList.Triangle triangle = new SI_TriangleList.Triangle();
/* 15 */       triangle.v = 
/* 16 */         new int[] { polygon.v[0], polygon.v[1], polygon.v[2] };
/* 17 */       if (polygon.n != null)
/* 18 */         triangle.n = 
/* 19 */           new int[] { polygon.n[0], polygon.n[1], polygon.n[2] }; 
/* 20 */       if (polygon.c != null)
/* 21 */         triangle.c = 
/* 22 */           new int[] { polygon.c[0], polygon.c[1], polygon.c[2] }; 
/* 23 */       if (polygon.uv != null) {
/* 24 */         triangle.uv = new int[polygon.uv.length][];
/* 25 */         for (int i = 0; i < polygon.uv.length; 
/* 26 */           triangle.uv[i] = 
/* 27 */           new int[3], i++) { (new int[3])[0] = polygon.uv[i][0]; (new int[3])[1] = polygon.uv[i][1]; (new int[3])[2] = 
/* 28 */             polygon.uv[i][2]; }
/*    */       
/* 30 */       }  list.add(triangle);
/* 31 */     } else if (polygon.nbVertices == 4) {
/* 32 */       SI_TriangleList.Triangle triangle = new SI_TriangleList.Triangle();
/* 33 */       SI_TriangleList.Triangle triangle_0_ = 
/* 34 */         new SI_TriangleList.Triangle();
/* 35 */       triangle.v = 
/* 36 */         new int[] { polygon.v[0], polygon.v[1], polygon.v[2] };
/* 37 */       triangle_0_.v = 
/* 38 */         new int[] { polygon.v[2], polygon.v[3], polygon.v[0] };
/* 39 */       if (polygon.n != null) {
/* 40 */         triangle.n = 
/* 41 */           new int[] { polygon.n[0], polygon.n[1], polygon.n[2] };
/* 42 */         triangle_0_.n = 
/* 43 */           new int[] { polygon.n[2], polygon.n[3], polygon.n[0] };
/*    */       } 
/* 45 */       if (polygon.c != null) {
/* 46 */         triangle.c = 
/* 47 */           new int[] { polygon.c[0], polygon.c[1], polygon.c[2] };
/* 48 */         triangle_0_.c = 
/* 49 */           new int[] { polygon.c[2], polygon.c[3], polygon.c[0] };
/*    */       } 
/* 51 */       if (polygon.uv != null) {
/* 52 */         triangle.uv = new int[polygon.uv.length][];
/* 53 */         triangle_0_.uv = new int[polygon.uv.length][];
/* 54 */         for (int i = 0; i < polygon.uv.length; i++) {
/*    */           
/* 56 */           (new int[3])[0] = polygon.uv[i][0]; (new int[3])[1] = polygon.uv[i][1]; (new int[3])[2] = 
/* 57 */             polygon.uv[i][2];
/*    */           triangle.uv[i] = new int[3];
/* 59 */           (new int[3])[0] = polygon.uv[i][2]; (new int[3])[1] = polygon.uv[i][3]; (new int[3])[2] = 
/* 60 */             polygon.uv[i][0]; triangle_0_.uv[i] = new int[3];
/*    */         } 
/*    */       } 
/* 63 */       list.add(triangle);
/* 64 */       list.add(triangle_0_);
/*    */     } else {
/* 66 */       System.out.println(
/* 67 */           "Only three or four sides polygons are supported yet!");
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\mojang\joxsi\Tesselator.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */