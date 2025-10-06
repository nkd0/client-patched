/*     */ package com.bulletphysics.collision.shapes;
/*     */ 
/*     */ import com.bulletphysics.collision.broadphase.BroadphaseNativeType;
/*     */ import javax.vecmath.Tuple3f;
/*     */ import javax.vecmath.Vector3f;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BU_Simplex1to4
/*     */   extends PolyhedralConvexShape
/*     */ {
/*  37 */   protected int numVertices = 0;
/*  38 */   protected Vector3f[] vertices = new Vector3f[4];
/*     */ 
/*     */   
/*     */   public BU_Simplex1to4() {}
/*     */   
/*     */   public BU_Simplex1to4(Vector3f pt0) {
/*  44 */     addVertex(pt0);
/*     */   }
/*     */   
/*     */   public BU_Simplex1to4(Vector3f pt0, Vector3f pt1) {
/*  48 */     addVertex(pt0);
/*  49 */     addVertex(pt1);
/*     */   }
/*     */   
/*     */   public BU_Simplex1to4(Vector3f pt0, Vector3f pt1, Vector3f pt2) {
/*  53 */     addVertex(pt0);
/*  54 */     addVertex(pt1);
/*  55 */     addVertex(pt2);
/*     */   }
/*     */   
/*     */   public BU_Simplex1to4(Vector3f pt0, Vector3f pt1, Vector3f pt2, Vector3f pt3) {
/*  59 */     addVertex(pt0);
/*  60 */     addVertex(pt1);
/*  61 */     addVertex(pt2);
/*  62 */     addVertex(pt3);
/*     */   }
/*     */   
/*     */   public void reset() {
/*  66 */     this.numVertices = 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public BroadphaseNativeType getShapeType() {
/*  71 */     return BroadphaseNativeType.TETRAHEDRAL_SHAPE_PROXYTYPE;
/*     */   }
/*     */   
/*     */   public void addVertex(Vector3f pt) {
/*  75 */     if (this.vertices[this.numVertices] == null) {
/*  76 */       this.vertices[this.numVertices] = new Vector3f();
/*     */     }
/*     */     
/*  79 */     this.vertices[this.numVertices++] = pt;
/*     */     
/*  81 */     recalcLocalAabb();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getNumVertices() {
/*  87 */     return this.numVertices;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getNumEdges() {
/*  94 */     switch (this.numVertices) { case 0:
/*  95 */         return 0;
/*  96 */       case 1: return 0;
/*  97 */       case 2: return 1;
/*  98 */       case 3: return 3;
/*  99 */       case 4: return 6; }
/*     */ 
/*     */     
/* 102 */     return 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public void getEdge(int i, Vector3f pa, Vector3f pb) {
/* 107 */     switch (this.numVertices) {
/*     */       case 2:
/* 109 */         pa.set((Tuple3f)this.vertices[0]);
/* 110 */         pb.set((Tuple3f)this.vertices[1]);
/*     */         break;
/*     */       case 3:
/* 113 */         switch (i) {
/*     */           case 0:
/* 115 */             pa.set((Tuple3f)this.vertices[0]);
/* 116 */             pb.set((Tuple3f)this.vertices[1]);
/*     */             break;
/*     */           case 1:
/* 119 */             pa.set((Tuple3f)this.vertices[1]);
/* 120 */             pb.set((Tuple3f)this.vertices[2]);
/*     */             break;
/*     */           case 2:
/* 123 */             pa.set((Tuple3f)this.vertices[2]);
/* 124 */             pb.set((Tuple3f)this.vertices[0]);
/*     */             break;
/*     */         } 
/*     */         break;
/*     */       case 4:
/* 129 */         switch (i) {
/*     */           case 0:
/* 131 */             pa.set((Tuple3f)this.vertices[0]);
/* 132 */             pb.set((Tuple3f)this.vertices[1]);
/*     */             break;
/*     */           case 1:
/* 135 */             pa.set((Tuple3f)this.vertices[1]);
/* 136 */             pb.set((Tuple3f)this.vertices[2]);
/*     */             break;
/*     */           case 2:
/* 139 */             pa.set((Tuple3f)this.vertices[2]);
/* 140 */             pb.set((Tuple3f)this.vertices[0]);
/*     */             break;
/*     */           case 3:
/* 143 */             pa.set((Tuple3f)this.vertices[0]);
/* 144 */             pb.set((Tuple3f)this.vertices[3]);
/*     */             break;
/*     */           case 4:
/* 147 */             pa.set((Tuple3f)this.vertices[1]);
/* 148 */             pb.set((Tuple3f)this.vertices[3]);
/*     */             break;
/*     */           case 5:
/* 151 */             pa.set((Tuple3f)this.vertices[2]);
/* 152 */             pb.set((Tuple3f)this.vertices[3]);
/*     */             break;
/*     */         } 
/*     */         break;
/*     */     } 
/*     */   }
/*     */   
/*     */   public void getVertex(int i, Vector3f vtx) {
/* 160 */     vtx.set((Tuple3f)this.vertices[i]);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getNumPlanes() {
/* 165 */     switch (this.numVertices) { case 0:
/* 166 */         return 0;
/* 167 */       case 1: return 0;
/* 168 */       case 2: return 0;
/* 169 */       case 3: return 2;
/* 170 */       case 4: return 4; }
/*     */     
/* 172 */     return 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public void getPlane(Vector3f planeNormal, Vector3f planeSupport, int i) {}
/*     */ 
/*     */   
/*     */   public int getIndex(int i) {
/* 180 */     return 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isInside(Vector3f pt, float tolerance) {
/* 185 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getName() {
/* 190 */     return "BU_Simplex1to4";
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\bulletphysics\collision\shapes\BU_Simplex1to4.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */