/*     */ package com.wurmonline.client.collision.simple3d;
/*     */ 
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.mesh.Tiles;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collection;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.logging.Level;
/*     */ import java.util.logging.Logger;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class CollisionRaster3d
/*     */ {
/*  25 */   private static final Logger logger = Logger.getLogger(CollisionRaster3d.class.getName());
/*  26 */   private final List<Collideable3d> cachedList = new ArrayList<>(120);
/*  27 */   private int cachedX = -1;
/*  28 */   private int cachedY = -1;
/*     */ 
/*     */   
/*     */   private static final boolean USE_DEBUGGING_COUNTERS = false;
/*     */ 
/*     */   
/*     */   private int items;
/*     */ 
/*     */   
/*     */   private int lists;
/*     */   
/*     */   private long accCacheSize;
/*     */   
/*     */   private int clears;
/*     */   
/*     */   private int hits;
/*     */   
/*  45 */   private final Map<Long, Collection<Collideable3d>> raster = new HashMap<>();
/*     */ 
/*     */   
/*     */   public void add(long wurmId, Collideable3d collideable) {
/*  49 */     int x = Tiles.decodeTileX(wurmId);
/*  50 */     int y = Tiles.decodeTileY(wurmId);
/*  51 */     add(collideable, x, y);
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
/*     */   public void add(Collideable3d collideable, int x, int y) {
/*  66 */     Long key = Long.valueOf(Tiles.getTileId(x, y, 0));
/*  67 */     Collection<Collideable3d> list = this.raster.get(key);
/*  68 */     if (list == null) {
/*     */       
/*  70 */       list = new ArrayList<>(1);
/*  71 */       this.raster.put(key, list);
/*     */     } 
/*     */     
/*  74 */     list.add(collideable);
/*     */ 
/*     */     
/*  77 */     if (x - 2 < this.cachedX && x + 2 > this.cachedX && y - 2 < this.cachedY && y + 2 > this.cachedY)
/*     */     {
/*  79 */       this.cachedList.add(collideable);
/*     */     }
/*     */     
/*  82 */     if (collideable instanceof CollisionLine3d) {
/*     */       
/*  84 */       CollisionLine3d line = (CollisionLine3d)collideable;
/*     */       
/*  86 */       addSphere(line.getSphere0());
/*  87 */       addSphere(line.getSphere1());
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void addSphere(BoundingSphere3d sphere) {
/*  93 */     add(sphere, (int)(sphere.getPos()).x / 4, (int)(sphere.getPos()).y / 4);
/*     */   }
/*     */ 
/*     */   
/*     */   private boolean removeSphere(BoundingSphere3d sphere) {
/*  98 */     return remove(sphere, (int)(sphere.getPos()).x / 4, (int)(sphere.getPos()).y / 4);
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
/*     */   public List<Collideable3d> getAllAround(int x, int y) {
/* 113 */     if (this.cachedX == x && this.cachedY == y)
/*     */     {
/*     */       
/* 116 */       return this.cachedList;
/*     */     }
/* 118 */     this.cachedList.clear();
/* 119 */     for (int i = x - 1; i < x + 2; i++) {
/*     */       
/* 121 */       for (int j = y - 1; j < y + 2; j++) {
/*     */ 
/*     */         
/* 124 */         Long key = Long.valueOf(Tiles.getTileId(i, j, 0));
/* 125 */         Collection<Collideable3d> list = this.raster.get(key);
/* 126 */         if (list != null)
/*     */         {
/* 128 */           this.cachedList.addAll(list);
/*     */         }
/*     */       } 
/*     */     } 
/* 132 */     this.cachedX = x;
/* 133 */     this.cachedY = y;
/*     */ 
/*     */     
/* 136 */     return this.cachedList;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void remove(long wurmId) {
/* 142 */     int tileX = Tiles.decodeTileX(wurmId);
/* 143 */     int tileY = Tiles.decodeTileY(wurmId);
/*     */ 
/*     */     
/* 146 */     Long key = Long.valueOf(Tiles.getTileId(tileX, tileY, 0));
/* 147 */     Collection<Collideable3d> list = this.raster.get(key);
/* 148 */     if (list == null) {
/*     */       return;
/*     */     }
/* 151 */     if (list.isEmpty())
/*     */     {
/* 153 */       this.raster.remove(key);
/*     */     }
/*     */     
/* 156 */     List<CollisionBox3d> boxesToDelete = new ArrayList<>();
/* 157 */     List<CollisionLine3d> linesToDelete = new ArrayList<>();
/* 158 */     List<BoundingSphere3d> spheresToDelete = new ArrayList<>();
/* 159 */     Iterator<Collideable3d> iter = list.iterator();
/* 160 */     while (iter.hasNext()) {
/*     */       
/* 162 */       Collideable3d col = iter.next();
/* 163 */       if (col.getWurmId() == wurmId) {
/*     */         
/* 165 */         if (col instanceof CollisionBox3d) {
/*     */           
/* 167 */           boxesToDelete.add((CollisionBox3d)col); continue;
/*     */         } 
/* 169 */         if (col instanceof CollisionLine3d) {
/*     */           
/* 171 */           linesToDelete.add((CollisionLine3d)col); continue;
/*     */         } 
/* 173 */         if (col instanceof BoundingSphere3d)
/*     */         {
/* 175 */           spheresToDelete.add((BoundingSphere3d)col);
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 180 */     for (CollisionBox3d cl : boxesToDelete) {
/*     */       
/* 182 */       int tX = Tiles.decodeTileX(wurmId);
/* 183 */       int tY = Tiles.decodeTileY(wurmId);
/* 184 */       remove(cl, tX, tY);
/*     */     } 
/*     */     
/* 187 */     for (CollisionLine3d cl : linesToDelete) {
/*     */       
/* 189 */       int tX = Tiles.decodeTileX(wurmId);
/* 190 */       int tY = Tiles.decodeTileY(wurmId);
/* 191 */       remove(cl, tX, tY);
/*     */     } 
/*     */     
/* 194 */     for (BoundingSphere3d bs : spheresToDelete) {
/*     */       
/* 196 */       int tX = Tiles.decodeTileX(wurmId);
/* 197 */       int tY = Tiles.decodeTileY(wurmId);
/* 198 */       remove(bs, tX, tY);
/*     */     } 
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
/*     */   public boolean remove(Collideable3d collideable, int x, int y) {
/* 215 */     Long key = Long.valueOf(Tiles.getTileId(x, y, 0));
/* 216 */     Collection<Collideable3d> list = this.raster.get(key);
/* 217 */     if (list == null || !list.remove(collideable)) {
/*     */       
/* 219 */       if (Options.USE_DEV_DEBUG && logger.isLoggable(Level.WARNING)) {
/* 220 */         logger.log(Level.WARNING, "DEV_DEBUG: Can not remove collideable", new Throwable("collideable " + collideable + " not found " + x + ", " + y));
/*     */       }
/* 222 */       return false;
/*     */     } 
/*     */ 
/*     */     
/* 226 */     if (x - 2 < this.cachedX && x + 2 > this.cachedX && y - 2 < this.cachedY && y + 2 > this.cachedY)
/*     */     {
/* 228 */       this.cachedList.remove(collideable);
/*     */     }
/*     */     
/* 231 */     if (list.isEmpty())
/*     */     {
/* 233 */       this.raster.remove(key);
/*     */     }
/*     */ 
/*     */     
/* 237 */     if (collideable instanceof CollisionLine3d) {
/*     */       
/* 239 */       CollisionLine3d line = (CollisionLine3d)collideable;
/* 240 */       removeSphere(line.getSphere0());
/* 241 */       removeSphere(line.getSphere1());
/*     */     } 
/* 243 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void clear() {
/* 251 */     this.raster.clear();
/* 252 */     this.cachedList.clear();
/*     */ 
/*     */     
/* 255 */     if (Options.USE_DEV_DEBUG && logger.isLoggable(Level.FINE))
/*     */     {
/* 257 */       logger.fine("clearing collision raster");
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\collision\simple3d\CollisionRaster3d.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */