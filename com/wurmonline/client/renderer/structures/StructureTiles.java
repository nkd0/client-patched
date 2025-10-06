/*     */ package com.wurmonline.client.renderer.structures;
/*     */ 
/*     */ import java.util.HashSet;
/*     */ import java.util.Map;
/*     */ import java.util.concurrent.ConcurrentHashMap;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class StructureTiles
/*     */ {
/*     */   public class StructureTile
/*     */   {
/*     */     private final int x;
/*     */     private final int y;
/*     */     private final long id;
/*     */     
/*     */     StructureTile(long id, int x, int y) {
/*  42 */       this.id = id;
/*  43 */       this.x = x;
/*  44 */       this.y = y;
/*     */     }
/*     */ 
/*     */     
/*     */     public int getX() {
/*  49 */       return this.x;
/*     */     }
/*     */ 
/*     */     
/*     */     public int getY() {
/*  54 */       return this.y;
/*     */     }
/*     */ 
/*     */     
/*     */     long getId() {
/*  59 */       return this.id;
/*     */     }
/*     */   }
/*     */   
/*  63 */   private static final Map<Integer, ConcurrentHashMap<Integer, StructureTile>> tileXSurface = new ConcurrentHashMap<>();
/*     */   
/*  65 */   private static final Map<Integer, ConcurrentHashMap<Integer, StructureTile>> tileXCave = new ConcurrentHashMap<>();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void add(long id, int x, int y, byte aLayer) {
/*  82 */     StructureTile st = new StructureTile(id, x, y);
/*  83 */     if (aLayer == 0) {
/*     */       
/*  85 */       ConcurrentHashMap<Integer, StructureTile> yMap = tileXSurface.get(Integer.valueOf(st.getX()));
/*  86 */       if (yMap == null) {
/*     */         
/*  88 */         yMap = new ConcurrentHashMap<>();
/*  89 */         tileXSurface.put(Integer.valueOf(st.getX()), yMap);
/*     */       } 
/*  91 */       yMap.put(Integer.valueOf(st.getY()), st);
/*     */     }
/*     */     else {
/*     */       
/*  95 */       ConcurrentHashMap<Integer, StructureTile> yMap = tileXCave.get(Integer.valueOf(st.getX()));
/*  96 */       if (yMap == null) {
/*     */         
/*  98 */         yMap = new ConcurrentHashMap<>();
/*  99 */         tileXCave.put(Integer.valueOf(st.getX()), yMap);
/*     */       } 
/* 101 */       yMap.put(Integer.valueOf(st.getY()), st);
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
/*     */   public void remove(long id, int x, int y, byte aLayer) {
/* 115 */     if (aLayer == 0) {
/*     */       
/* 117 */       Map<Integer, StructureTile> yMap = tileXSurface.get(Integer.valueOf(x));
/* 118 */       if (yMap == null) {
/*     */         return;
/*     */       }
/*     */ 
/*     */       
/* 123 */       yMap.remove(Integer.valueOf(y));
/*     */       
/* 125 */       if (yMap.isEmpty()) {
/* 126 */         tileXSurface.remove(Integer.valueOf(x));
/*     */       }
/*     */     } else {
/*     */       
/* 130 */       Map<Integer, StructureTile> yMap = tileXCave.get(Integer.valueOf(x));
/* 131 */       if (yMap == null) {
/*     */         return;
/*     */       }
/*     */ 
/*     */       
/* 136 */       yMap.remove(Integer.valueOf(y));
/*     */       
/* 138 */       if (yMap.isEmpty()) {
/* 139 */         tileXCave.remove(Integer.valueOf(x));
/*     */       }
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
/*     */   public StructureTile[] removeStructure(long id, byte aLayer) {
/* 152 */     HashSet<StructureTile> tileSet = new HashSet<>();
/*     */     
/* 154 */     if (aLayer == 0) {
/*     */       
/* 156 */       for (Map<Integer, StructureTile> yMap : tileXSurface.values()) {
/*     */         
/* 158 */         for (StructureTile st : yMap.values()) {
/*     */           
/* 160 */           if (st.getId() == id) {
/*     */             
/* 162 */             tileSet.add(st);
/* 163 */             yMap.remove(Integer.valueOf(st.getY()));
/*     */             
/* 165 */             if (yMap.isEmpty()) {
/* 166 */               tileXSurface.remove(Integer.valueOf(st.getX()));
/*     */             }
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } else {
/*     */       
/* 173 */       for (Map<Integer, StructureTile> yMap : tileXCave.values()) {
/*     */         
/* 175 */         for (StructureTile st : yMap.values()) {
/*     */           
/* 177 */           if (st.getId() == id) {
/*     */             
/* 179 */             tileSet.add(st);
/* 180 */             yMap.remove(Integer.valueOf(st.getY()));
/*     */             
/* 182 */             if (yMap.isEmpty())
/* 183 */               tileXCave.remove(Integer.valueOf(st.getX())); 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/* 188 */     return tileSet.<StructureTile>toArray(new StructureTile[tileSet.size()]);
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
/*     */   public boolean covers(int x, int y, byte aLayer) {
/* 201 */     if (aLayer == 0) {
/*     */       
/* 203 */       Map<Integer, StructureTile> map = tileXSurface.get(Integer.valueOf(x));
/* 204 */       if (map == null)
/* 205 */         return false; 
/* 206 */       return (map.get(Integer.valueOf(y)) != null);
/*     */     } 
/*     */     
/* 209 */     Map<Integer, StructureTile> yMap = tileXCave.get(Integer.valueOf(x));
/* 210 */     if (yMap == null)
/* 211 */       return false; 
/* 212 */     return (yMap.get(Integer.valueOf(y)) != null);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\structures\StructureTiles.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */