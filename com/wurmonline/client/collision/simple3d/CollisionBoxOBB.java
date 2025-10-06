/*     */ package com.wurmonline.client.collision.simple3d;
/*     */ 
/*     */ import javax.vecmath.Tuple3f;
/*     */ import javax.vecmath.Vector3f;
/*     */ 
/*     */ public final class CollisionBoxOBB extends Collideable3d {
/*   7 */   private final Vector3f[] vectorStore = new Vector3f[8];
/*   8 */   private Vector3f center = new Vector3f();
/*     */   
/*  10 */   private Vector3f closestPoint = new Vector3f();
/*  11 */   private Vector3f collisionVector = new Vector3f();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public CollisionBoxOBB(long wurmId, Vector3f aV0, Vector3f aV1, Vector3f aV2, Vector3f aV3, Vector3f aV4, Vector3f aV5, Vector3f aV6, Vector3f aV7) {
/*  19 */     super(wurmId);
/*     */     
/*  21 */     this.vectorStore[0] = aV0;
/*  22 */     this.vectorStore[1] = aV1;
/*  23 */     this.vectorStore[2] = aV2;
/*  24 */     this.vectorStore[3] = aV3;
/*  25 */     this.vectorStore[4] = aV4;
/*  26 */     this.vectorStore[5] = aV5;
/*  27 */     this.vectorStore[6] = aV6;
/*  28 */     this.vectorStore[7] = aV7;
/*     */     
/*  30 */     int x = 0;
/*  31 */     int y = 0;
/*  32 */     int z = 0;
/*  33 */     for (int i = 0; i < 7; i++) {
/*     */       
/*  35 */       x = (int)(x + (this.vectorStore[i]).x);
/*  36 */       y = (int)(y + (this.vectorStore[i]).y);
/*  37 */       z = (int)(z + (this.vectorStore[i]).z);
/*     */     } 
/*  39 */     this.center = new Vector3f((x / 8), (y / 8), (z / 8));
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
/*     */   private static Vector3f closestPointOnAABB(Vector3f point, CollisionBoxOBB box) {
/* 261 */     Vector3f closestPoint = new Vector3f();
/* 262 */     closestPoint.x = (box.getCenter()).x;
/* 263 */     closestPoint.y = (box.getCenter()).y;
/* 264 */     closestPoint.z = (box.getCenter()).z;
/*     */     
/* 266 */     return closestPoint;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   boolean isPtInsideBox(Vector3f point) {
/* 272 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   Vector3f collide(BoundingSphere3d b, Vector3f oldPos, Vector3f reqPos) {
/*     */     Collideable3d.CollisionResult res;
/* 284 */     Vector3f vDist = new Vector3f();
/* 285 */     vDist.sub((Tuple3f)reqPos, (Tuple3f)oldPos);
/* 286 */     float maxDistance = vDist.length();
/*     */     
/* 288 */     BoundingSphere3d chkSphere = new BoundingSphere3d(-1L, 0.3F);
/*     */     
/* 290 */     float fragment = (float)Math.max(0.001D, (maxDistance / 100.0F));
/*     */     
/* 292 */     Vector3f testPos = new Vector3f();
/* 293 */     testPos.set((Tuple3f)reqPos);
/*     */ 
/*     */     
/* 296 */     if (intersects(b) == Collideable3d.CollisionResult.INSIDE) {
/*     */       
/* 298 */       this.collisionVector.sub((Tuple3f)oldPos, (Tuple3f)reqPos);
/* 299 */       if (this.collisionVector.z != 0.0F) {
/* 300 */         return this.collisionVector;
/*     */       }
/*     */     } 
/* 303 */     boolean found = false;
/*     */     
/* 305 */     float distanceLeft = maxDistance;
/*     */ 
/*     */     
/*     */     do {
/* 309 */       Vector3f normal = new Vector3f();
/* 310 */       normal.set((Tuple3f)vDist);
/* 311 */       normal.normalize();
/* 312 */       normal.scale(fragment);
/*     */       
/* 314 */       testPos.sub((Tuple3f)normal);
/* 315 */       chkSphere.setPos(testPos);
/* 316 */       res = intersects(chkSphere);
/* 317 */       if (res == Collideable3d.CollisionResult.NONE) {
/*     */ 
/*     */ 
/*     */         
/* 321 */         found = true;
/*     */         break;
/*     */       } 
/* 324 */       if (res == Collideable3d.CollisionResult.INSIDE) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 332 */         this.collisionVector.sub((Tuple3f)oldPos, (Tuple3f)reqPos);
/* 333 */         return this.collisionVector;
/*     */       } 
/* 335 */       if (res == Collideable3d.CollisionResult.INTERSECTS);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 343 */       distanceLeft -= fragment;
/*     */     }
/* 345 */     while (distanceLeft > -fragment);
/*     */     
/* 347 */     if (!found) {
/*     */       
/* 349 */       if (res == Collideable3d.CollisionResult.INSIDE) {
/*     */         
/* 351 */         System.out.println("INSIDE/NOTFOUND distanceLeft=" + distanceLeft + " oldPos=" + oldPos + " testPos=" + testPos + " reqPos=" + reqPos + " ");
/*     */         
/* 353 */         return new Vector3f(0.0F, 0.0F, 0.0F);
/*     */       } 
/* 355 */       if (res == Collideable3d.CollisionResult.INTERSECTS)
/*     */       {
/* 357 */         System.out.println("Intersect");
/*     */       }
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 365 */     Vector3f vec = new Vector3f();
/*     */ 
/*     */     
/* 368 */     this.closestPoint = closestPointOnAABB(testPos, this);
/* 369 */     vec.sub((Tuple3f)this.closestPoint, (Tuple3f)testPos);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 375 */     Vector3f slide = new Vector3f();
/* 376 */     slide.set((Tuple3f)getSlideVector(vDist, vec));
/* 377 */     this.collisionVector.set((Tuple3f)slide);
/* 378 */     return this.collisionVector;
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
/*     */ 
/*     */ 
/*     */   
/*     */   private static Vector3f getSlideVector(Vector3f vDist, Vector3f collisionVector) {
/* 395 */     Vector3f slide = new Vector3f();
/*     */     
/* 397 */     float dotp = collisionVector.dot(vDist);
/*     */ 
/*     */     
/* 400 */     if (dotp >= 0.0F)
/*     */     {
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 406 */       if (dotp > 0.0F);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 417 */     float multiplier = dotp / collisionVector.length() * collisionVector.length();
/*     */ 
/*     */ 
/*     */     
/* 421 */     collisionVector.scale(multiplier);
/* 422 */     slide.set((Tuple3f)vDist);
/* 423 */     slide.sub((Tuple3f)collisionVector);
/*     */     
/* 425 */     return slide;
/*     */   }
/*     */ 
/*     */   
/*     */   public Vector3f getClosestPoint() {
/* 430 */     return this.closestPoint;
/*     */   }
/*     */ 
/*     */   
/*     */   public Vector3f getCenter() {
/* 435 */     return this.center;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean intersectsSphereOBB(BoundingSphere3d s, CollisionBoxOBB b) {
/* 440 */     Vector3f p = closestPointOnAABB(s.getPos(), b);
/* 441 */     Vector3f retVal = new Vector3f();
/* 442 */     retVal.sub((Tuple3f)p, (Tuple3f)s.getPos());
/* 443 */     return (retVal.dot(retVal) <= s.getRadius() * s.getRadius());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Collideable3d.CollisionResult intersects(BoundingSphere3d p) {
/* 452 */     if (isPtInsideBox(p.getPos()))
/* 453 */       return Collideable3d.CollisionResult.INSIDE; 
/* 454 */     if (intersectsSphereOBB(p, this))
/* 455 */       return Collideable3d.CollisionResult.INTERSECTS; 
/* 456 */     return Collideable3d.CollisionResult.NONE;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Vector3f getCollisionVector() {
/* 462 */     return this.collisionVector;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setCollisionVector(Vector3f v) {
/* 467 */     this.collisionVector = v;
/*     */   }
/*     */ 
/*     */   
/*     */   public Vector3f getNormal(Vector3f point, CollisionBoxOBB box) {
/* 472 */     return this.collisionVector;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Collideable3d.Type getType() {
/* 483 */     return Collideable3d.Type.OBB;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\collision\simple3d\CollisionBoxOBB.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */