/*     */ package com.wurmonline.client.collision.advanced;
/*     */ 
/*     */ import com.wurmonline.client.renderer.structures.WallData;
/*     */ import com.wurmonline.mesh.Tiles;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collection;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Map;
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
/*     */ public class CollisionView
/*     */ {
/*  25 */   private int curX = Integer.MIN_VALUE;
/*  26 */   private int curY = Integer.MIN_VALUE;
/*     */   
/*  28 */   private final List<CollisionObject> currentObjects = new ArrayList<>();
/*     */   
/*  30 */   private final Map<Long, Collection<CollisionObject>> allObjects = new HashMap<>();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<CollisionObject> getCurrentObjects() {
/*  38 */     return this.currentObjects;
/*     */   }
/*     */ 
/*     */   
/*     */   public void add(CollisionObject obj, int x, int y) {
/*  43 */     Long key = Long.valueOf(Tiles.getTileId(x, y, 0));
/*  44 */     Collection<CollisionObject> list = this.allObjects.get(key);
/*  45 */     if (list == null) {
/*     */       
/*  47 */       list = new ArrayList<>(1);
/*  48 */       this.allObjects.put(key, list);
/*     */     } 
/*  50 */     list.add(obj);
/*     */     
/*  52 */     if (x - 2 < this.curX && x + 2 > this.curX && y - 2 < this.curY && y + 2 > this.curY)
/*     */     {
/*  54 */       this.currentObjects.add(obj);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean exists(long id) {
/*  60 */     int x = Tiles.decodeTileX(id);
/*  61 */     int y = Tiles.decodeTileY(id);
/*  62 */     Long key = Long.valueOf(Tiles.getTileId(x, y, 0));
/*  63 */     Collection<CollisionObject> list = this.allObjects.get(key);
/*  64 */     if (list != null)
/*     */     {
/*  66 */       for (Iterator<CollisionObject> it = list.iterator(); it.hasNext(); ) {
/*     */         
/*  68 */         CollisionObject obj = it.next();
/*  69 */         if (obj.getId() == id)
/*  70 */           return true; 
/*     */       } 
/*     */     }
/*  73 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean remove(long id) {
/*  78 */     int x = Tiles.decodeTileX(id);
/*  79 */     int y = Tiles.decodeTileY(id);
/*  80 */     Long key = Long.valueOf(Tiles.getTileId(x, y, 0));
/*  81 */     Collection<CollisionObject> list = this.allObjects.get(key);
/*  82 */     boolean ret = false;
/*  83 */     if (list != null) {
/*     */       
/*  85 */       for (Iterator<CollisionObject> iterator = list.iterator(); iterator.hasNext(); ) {
/*     */         
/*  87 */         CollisionObject obj = iterator.next();
/*  88 */         if (obj.getId() == id) {
/*     */           
/*  90 */           iterator.remove();
/*  91 */           ret = true;
/*     */         } 
/*     */       } 
/*     */       
/*  95 */       if (list.isEmpty()) {
/*  96 */         this.allObjects.remove(key);
/*     */       }
/*     */     } 
/*  99 */     for (Iterator<CollisionObject> it = this.currentObjects.iterator(); it.hasNext(); ) {
/*     */       
/* 101 */       CollisionObject obj = it.next();
/* 102 */       if (obj.getId() == id)
/* 103 */         it.remove(); 
/*     */     } 
/* 105 */     return ret;
/*     */   }
/*     */ 
/*     */   
/*     */   public void updatePosition(int x, int y) {
/* 110 */     if (this.curX == x && this.curY == y) {
/*     */       return;
/*     */     }
/* 113 */     this.currentObjects.clear();
/* 114 */     for (int i = x - 1; i < x + 2; i++) {
/*     */       
/* 116 */       for (int j = y - 1; j < y + 2; j++) {
/*     */         
/* 118 */         Long key = Long.valueOf(Tiles.getTileId(i, j, 0));
/* 119 */         Collection<CollisionObject> list = this.allObjects.get(key);
/* 120 */         if (list != null)
/*     */         {
/* 122 */           this.currentObjects.addAll(list);
/*     */         }
/*     */       } 
/*     */     } 
/* 126 */     this.curX = x;
/* 127 */     this.curY = y;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float calcImpact(Shape shape, Transform tr, Vector3f velocity, CollisionResult result, ContactInfo info, float minLimit, boolean useSimple) {
/* 138 */     BoundingBox bbox = shape.getBoundingBox(new BoundingBox());
/* 139 */     bbox.addMargin(0.01F);
/* 140 */     bbox.transform(tr);
/* 141 */     bbox.sweep(velocity);
/*     */     
/* 143 */     Vector3f normal = new Vector3f();
/* 144 */     ContactInfo curInfo = (info != null) ? new ContactInfo() : null;
/* 145 */     float bestDist = 1.0F;
/*     */     
/* 147 */     WallData lastWall = null;
/* 148 */     Vector3f wallNormal = null;
/*     */     
/* 150 */     boolean debug = false;
/* 151 */     if (useSimple) {
/*     */       
/* 153 */       for (CollisionObject obj : this.currentObjects) {
/*     */         
/* 155 */         if (obj.getShape().getLayer() == shape.getLayer() && obj.isInside(bbox)) {
/*     */ 
/*     */           
/* 158 */           float dist = obj.calcImpact(shape, tr, velocity, normal, curInfo);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 177 */           if (dist < 1.0F)
/*     */           {
/* 179 */             if (dist < bestDist && dist > minLimit)
/*     */             {
/* 181 */               bestDist = dist;
/* 182 */               if (result != null) {
/*     */                 
/* 184 */                 result.normal.set((Tuple3f)normal);
/* 185 */                 result.clearCollision();
/* 186 */                 result.addCollision(obj);
/*     */               } 
/* 188 */               if (info != null) {
/* 189 */                 info.set(curInfo);
/*     */               }
/*     */             }
/*     */           
/*     */           }
/*     */         } 
/*     */       } 
/*     */     } else {
/*     */       
/* 198 */       for (CollisionObject obj : this.currentObjects) {
/*     */         
/* 200 */         if (obj.getData() instanceof WallData)
/*     */         {
/*     */ 
/*     */           
/* 204 */           if (obj.getShape().getLayer() == shape.getLayer() && obj.isInside(bbox)) {
/*     */             
/* 206 */             float dist = obj.calcImpact(shape, tr, velocity, normal, curInfo);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 227 */             if (dist < 1.1F)
/*     */             {
/* 229 */               if (dist > minLimit) {
/*     */                 
/* 231 */                 if (dist < bestDist)
/* 232 */                   bestDist = dist; 
/* 233 */                 if (result != null) {
/*     */ 
/*     */                   
/* 236 */                   WallData w = (WallData)obj.getData();
/*     */ 
/*     */                   
/* 239 */                   if (lastWall == null) {
/*     */                     
/* 241 */                     lastWall = w;
/* 242 */                     wallNormal = new Vector3f();
/* 243 */                     wallNormal.set((Tuple3f)normal);
/*     */                     
/* 245 */                     result.addCollision(obj);
/*     */ 
/*     */                   
/*     */                   }
/* 249 */                   else if (w.getDir() == lastWall.getDir()) {
/*     */ 
/*     */                     
/* 252 */                     if (normal.x == 1.0F || normal.x == -1.0F || normal.y == 1.0F || normal.y == -1.0F || normal.z == 1.0F || normal.z == -1.0F)
/*     */                     {
/*     */ 
/*     */ 
/*     */                       
/* 257 */                       wallNormal = normal;
/*     */                     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                     
/* 265 */                     result.clearCollision();
/* 266 */                     result.addCollision(obj);
/*     */                   
/*     */                   }
/*     */                   else {
/*     */ 
/*     */                     
/* 272 */                     wallNormal.add((Tuple3f)normal);
/*     */                     
/* 274 */                     result.clearCollision();
/* 275 */                     result.addCollision(obj);
/*     */                     
/* 277 */                     wallNormal.normalize();
/*     */                   } 
/*     */                 } 
/*     */                 
/* 281 */                 if (info != null) {
/* 282 */                   info.set(curInfo);
/*     */                 }
/*     */               } 
/*     */             }
/*     */           } 
/*     */         }
/*     */       } 
/* 289 */       if (wallNormal != null)
/*     */       {
/* 291 */         if (result != null)
/* 292 */           result.normal.set((Tuple3f)wallNormal); 
/*     */       }
/* 294 */       for (CollisionObject obj : this.currentObjects) {
/*     */         
/* 296 */         if (obj.getShape().getLayer() == shape.getLayer() && obj.isInside(bbox))
/*     */         {
/* 298 */           if (!(obj.getData() instanceof WallData)) {
/*     */             
/* 300 */             float dist = obj.calcImpact(shape, tr, velocity, normal, curInfo);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 318 */             if (dist < bestDist && dist < 1.0F)
/*     */             {
/* 320 */               if (dist > minLimit) {
/*     */                 
/* 322 */                 bestDist = dist;
/* 323 */                 if (result != null) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                   
/* 330 */                   result.normal.set((Tuple3f)normal);
/* 331 */                   result.clearCollision();
/* 332 */                   result.addCollision(obj);
/*     */                 } 
/*     */                 
/* 335 */                 if (info != null)
/* 336 */                   info.set(curInfo); 
/*     */               } 
/*     */             }
/*     */           } 
/*     */         }
/*     */       } 
/*     */     } 
/* 343 */     return bestDist;
/*     */   }
/*     */ 
/*     */   
/*     */   public void clear() {
/* 348 */     this.allObjects.clear();
/* 349 */     this.currentObjects.clear();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\collision\advanced\CollisionView.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */