/*     */ package com.wurmonline.client.renderer.cave;
/*     */ 
/*     */ import com.wurmonline.client.options.Options;
/*     */ import javax.vecmath.Point2f;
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
/*     */ final class CaveTriangle
/*     */ {
/*     */   final Point2f texCoords0;
/*     */   final Point2f texCoords1;
/*     */   final Point2f texCoords2;
/*     */   final CaveCorner corner0;
/*     */   final CaveCorner corner1;
/*     */   final CaveCorner corner2;
/*     */   final int xTile;
/*     */   final int yTile;
/*     */   final int wallSide;
/*     */   final String texture;
/*     */   private final Vector3f baseNormal;
/*     */   Vector3f normal0;
/*     */   Vector3f normal1;
/*     */   Vector3f normal2;
/*     */   
/*     */   CaveTriangle(String texture, int xTile, int yTile, int wallSide, CaveCorner c0, CaveCorner c1, CaveCorner c2, Point2f t0, Point2f t1, Point2f t2) {
/*  69 */     this.texture = texture;
/*  70 */     this.xTile = xTile;
/*  71 */     this.yTile = yTile;
/*  72 */     this.wallSide = wallSide;
/*  73 */     this.corner0 = c0;
/*  74 */     this.corner1 = c1;
/*  75 */     this.corner2 = c2;
/*  76 */     this.texCoords0 = t0;
/*  77 */     this.texCoords1 = t1;
/*  78 */     this.texCoords2 = t2;
/*     */     
/*  80 */     Vector3f v0 = new Vector3f(c1.point.x - c0.point.x, c1.point.y - c0.point.y, c1.point.z - c0.point.z);
/*  81 */     Vector3f v1 = new Vector3f(c2.point.x - c0.point.x, c2.point.y - c0.point.y, c2.point.z - c0.point.z);
/*     */     
/*  83 */     v0.normalize();
/*  84 */     v1.normalize();
/*     */     
/*  86 */     this.baseNormal = new Vector3f();
/*  87 */     this.baseNormal.cross(v1, v0);
/*  88 */     this.baseNormal.normalize();
/*     */     
/*  90 */     c0.addNormal(this.baseNormal);
/*  91 */     c1.addNormal(this.baseNormal);
/*  92 */     c2.addNormal(this.baseNormal);
/*     */   }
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
/*     */   void normalize() {
/* 106 */     this.normal0 = new Vector3f(this.baseNormal);
/* 107 */     this.normal1 = new Vector3f(this.baseNormal);
/* 108 */     this.normal2 = new Vector3f(this.baseNormal);
/*     */     
/* 110 */     this.normal0.scale(0.5F);
/* 111 */     this.normal1.scale(0.5F);
/* 112 */     this.normal2.scale(0.5F);
/*     */     
/* 114 */     this.normal0.add((Tuple3f)this.corner0.normal);
/* 115 */     this.normal1.add((Tuple3f)this.corner1.normal);
/* 116 */     this.normal2.add((Tuple3f)this.corner2.normal);
/*     */     
/* 118 */     this.normal0.normalize();
/* 119 */     this.normal1.normalize();
/* 120 */     this.normal2.normalize();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 126 */     if (Options.USE_DEV_DEBUG)
/*     */     {
/* 128 */       return "CaveTriangle@" + hashCode() + " for (" + this.xTile + "," + this.yTile + ") @" + this.wallSide + " using\n\t" + this.corner0 + "\n\t" + this.corner1 + "\n\t" + this.corner2;
/*     */     }
/*     */     
/* 131 */     return super.toString();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\cave\CaveTriangle.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */