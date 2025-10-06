/*     */ package com.wurmonline.client.collision.simple;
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
/*     */ public final class CollisionRaster
/*     */ {
/*  25 */   private static final Logger logger = Logger.getLogger(CollisionRaster.class.getName());
/*  26 */   private final List<Collideable> cachedList = new ArrayList<>(120);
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
/*  45 */   private final Map<Long, Collection<Collideable>> raster = new HashMap<>();
/*  46 */   private final List<CollisionLine> linesToDelete = new ArrayList<>();
/*  47 */   private final List<BoundingSphere> spheresToDelete = new ArrayList<>();
/*     */ 
/*     */   
/*     */   public void add(long wurmId, Collideable collideable) {
/*  51 */     int x = Tiles.decodeTileX(wurmId);
/*  52 */     int y = Tiles.decodeTileY(wurmId);
/*  53 */     add(collideable, x, y);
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
/*     */   public void add(Collideable collideable, int x, int y) {
/*  69 */     Long key = Long.valueOf(Tiles.getTileId(x, y, 0));
/*  70 */     Collection<Collideable> list = this.raster.get(key);
/*  71 */     if (list == null) {
/*     */       
/*  73 */       list = new ArrayList<>(1);
/*  74 */       this.raster.put(key, list);
/*     */     } 
/*     */     
/*  77 */     list.add(collideable);
/*     */ 
/*     */     
/*  80 */     if (x - 2 < this.cachedX && x + 2 > this.cachedX && y - 2 < this.cachedY && y + 2 > this.cachedY)
/*     */     {
/*  82 */       this.cachedList.add(collideable);
/*     */     }
/*     */     
/*  85 */     if (collideable instanceof CollisionLine) {
/*     */       
/*  87 */       CollisionLine line = (CollisionLine)collideable;
/*     */       
/*  89 */       addSphere(line.getSphere0());
/*  90 */       addSphere(line.getSphere1());
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void addSphere(BoundingSphere sphere) {
/*  96 */     add(sphere, (int)(sphere.getPos()).x / 4, (int)(sphere.getPos()).y / 4);
/*     */   }
/*     */ 
/*     */   
/*     */   private boolean removeSphere(BoundingSphere sphere) {
/* 101 */     return remove(sphere, (int)(sphere.getPos()).x / 4, (int)(sphere.getPos()).y / 4);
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
/*     */   public List<Collideable> getAllAround(int x, int y) {
/* 116 */     if (this.cachedX == x && this.cachedY == y)
/*     */     {
/*     */       
/* 119 */       return this.cachedList;
/*     */     }
/* 121 */     this.cachedList.clear();
/* 122 */     for (int i = x - 1; i < x + 2; i++) {
/*     */       
/* 124 */       for (int j = y - 1; j < y + 2; j++) {
/*     */ 
/*     */         
/* 127 */         Long key = Long.valueOf(Tiles.getTileId(i, j, 0));
/* 128 */         Collection<Collideable> list = this.raster.get(key);
/* 129 */         if (list != null)
/*     */         {
/* 131 */           this.cachedList.addAll(list);
/*     */         }
/*     */       } 
/*     */     } 
/* 135 */     this.cachedX = x;
/* 136 */     this.cachedY = y;
/*     */ 
/*     */     
/* 139 */     return this.cachedList;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void remove(long wurmId) {
/* 145 */     int tileX = Tiles.decodeTileX(wurmId);
/* 146 */     int tileY = Tiles.decodeTileY(wurmId);
/*     */ 
/*     */     
/* 149 */     Long key = Long.valueOf(Tiles.getTileId(tileX, tileY, 0));
/* 150 */     Collection<Collideable> list = this.raster.get(key);
/* 151 */     if (list == null) {
/*     */       return;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 159 */     Iterator<Collideable> iter = list.iterator();
/* 160 */     while (iter.hasNext()) {
/*     */       
/* 162 */       Collideable col = iter.next();
/* 163 */       if (col.getWurmId() == wurmId) {
/*     */         
/* 165 */         if (col instanceof CollisionLine) {
/*     */           
/* 167 */           this.linesToDelete.add((CollisionLine)col); continue;
/*     */         } 
/* 169 */         if (col instanceof BoundingSphere)
/*     */         {
/* 171 */           this.spheresToDelete.add((BoundingSphere)col);
/*     */         }
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 177 */     for (CollisionLine cl : this.linesToDelete) {
/*     */       
/* 179 */       int tX = Tiles.decodeTileX(wurmId);
/* 180 */       int tY = Tiles.decodeTileY(wurmId);
/* 181 */       remove(cl, tX, tY);
/*     */     } 
/*     */     
/* 184 */     for (BoundingSphere bs : this.spheresToDelete) {
/*     */       
/* 186 */       int tX = Tiles.decodeTileX(wurmId);
/* 187 */       int tY = Tiles.decodeTileY(wurmId);
/* 188 */       remove(bs, tX, tY);
/*     */     } 
/*     */     
/* 191 */     this.linesToDelete.clear();
/* 192 */     this.spheresToDelete.clear();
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
/*     */   public boolean remove(Collideable collideable, int x, int y) {
/* 208 */     Long key = Long.valueOf(Tiles.getTileId(x, y, 0));
/* 209 */     Collection<Collideable> list = this.raster.get(key);
/* 210 */     if (list == null || !list.remove(collideable))
/*     */     {
/*     */ 
/*     */ 
/*     */       
/* 215 */       return false;
/*     */     }
/*     */ 
/*     */     
/* 219 */     if (x - 2 < this.cachedX && x + 2 > this.cachedX && y - 2 < this.cachedY && y + 2 > this.cachedY)
/*     */     {
/* 221 */       this.cachedList.remove(collideable);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 230 */     if (collideable instanceof CollisionLine) {
/*     */       
/* 232 */       CollisionLine line = (CollisionLine)collideable;
/* 233 */       removeSphere(line.getSphere0());
/* 234 */       removeSphere(line.getSphere1());
/*     */     } 
/* 236 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void clear() {
/* 244 */     this.raster.clear();
/* 245 */     this.cachedList.clear();
/*     */ 
/*     */     
/* 248 */     if (Options.USE_DEV_DEBUG && logger.isLoggable(Level.FINE))
/*     */     {
/* 250 */       logger.fine("clearing collision raster");
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\collision\simple\CollisionRaster.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */