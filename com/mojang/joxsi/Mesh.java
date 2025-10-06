/*    */ package com.mojang.joxsi;
/*    */ 
/*    */ import com.mojang.joxsi.loader.SI_Mesh;
/*    */ import com.mojang.joxsi.loader.SI_PolygonList;
/*    */ import com.mojang.joxsi.loader.SI_Shape;
/*    */ import com.mojang.joxsi.loader.SI_TriangleList;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class Mesh
/*    */ {
/*    */   public TriangleList[] triangleLists;
/*    */   
/*    */   public Mesh(Scene scene, SI_Mesh si_mesh) {
/* 18 */     Shape shape = new Shape((SI_Shape)si_mesh.get("SI_Shape"));
/* 19 */     List list = si_mesh.getAll("SI_TriangleList");
/* 20 */     List list_0_ = si_mesh.getAll("SI_PolygonList");
/* 21 */     this.triangleLists = new TriangleList[list.size() + list_0_.size()]; int i;
/* 22 */     for (i = 0; i < list.size(); i++)
/* 23 */       this.triangleLists[i] = new TriangleList(scene, shape, 
/* 24 */           list.get(i)); 
/* 25 */     for (i = 0; i < list_0_.size(); i++)
/* 26 */       this.triangleLists[list.size() + i] = 
/* 27 */         new TriangleList(scene, shape, 
/* 28 */           tesselate(list_0_.get(i))); 
/*    */   }
/*    */   
/*    */   private SI_TriangleList tesselate(SI_PolygonList si_polygonlist) {
/* 32 */     ArrayList arraylist = new ArrayList();
/* 33 */     for (int i = 0; i < si_polygonlist.polygons.length; i++)
/* 34 */       Tesselator.tesselate(si_polygonlist.polygons[i], arraylist); 
/* 35 */     SI_TriangleList si_trianglelist = new SI_TriangleList();
/* 36 */     si_trianglelist.nbTriangles = arraylist.size();
/* 37 */     si_trianglelist.elements = si_polygonlist.elements;
/* 38 */     si_trianglelist.material = si_polygonlist.material;
/* 39 */     si_trianglelist.triangles = 
/*    */       
/* 41 */       (SI_TriangleList.Triangle[])arraylist
/* 42 */       .toArray((Object[])new SI_TriangleList.Triangle[arraylist.size()]);
/* 43 */     return si_trianglelist;
/*    */   }
/*    */   
/*    */   public void setEnvelopes(Envelope[] envelopes) {
/* 47 */     for (int i = 0; i < this.triangleLists.length; i++)
/* 48 */       this.triangleLists[i].setEnvelopes(envelopes); 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\mojang\joxsi\Mesh.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */