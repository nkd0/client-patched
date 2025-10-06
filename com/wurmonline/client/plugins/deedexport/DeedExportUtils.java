/*     */ package com.wurmonline.client.plugins.deedexport;
/*     */ 
/*     */ import com.wurmonline.client.comm.ServerConnectionListenerClass;
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.client.renderer.structures.FenceData;
/*     */ import com.wurmonline.client.renderer.structures.FloorData;
/*     */ import com.wurmonline.client.renderer.structures.HouseData;
/*     */ import com.wurmonline.client.renderer.structures.RoofData;
/*     */ import com.wurmonline.client.renderer.structures.StructureData;
/*     */ import com.wurmonline.client.renderer.structures.WallData;
/*     */ import java.util.HashMap;
/*     */ import java.util.Map;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class DeedExportUtils
/*     */ {
/*     */   public static StructureData[] getStructures(World world) {
/*  24 */     ServerConnectionListenerClass scListener = world.getServerConnection().getServerConnectionListener();
/*  25 */     Map<Long, StructureData> structures = new HashMap<>();
/*  26 */     if (scListener != null) {
/*  27 */       structures = scListener.getStructures();
/*     */     }
/*  29 */     return (StructureData[])structures.values().toArray((Object[])new StructureData[structures.size()]);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static WallData getHorizontalWall(StructureData[] structures, int x, int y, byte layer, int floor) {
/*  35 */     return getWall(structures, x, y, x + 1, y, layer, floor);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static WallData getVerticalWall(StructureData[] structures, int x, int y, byte layer, int floor) {
/*  41 */     return getWall(structures, x, y, x, y + 1, layer, floor);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static FenceData getHorizontalFence(StructureData[] structures, int x, int y, byte layer, int floor) {
/*  47 */     return getFence(structures, x, y, x + 1, y, layer, floor);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static FenceData getVerticalFence(StructureData[] structures, int x, int y, byte layer, int floor) {
/*  53 */     return getFence(structures, x, y, x, y + 1, layer, floor);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static StructureData getHorizontalWallOrFence(StructureData[] structures, int x, int y, byte layer, int floor) {
/*  59 */     return getWallOrFence(structures, x, y, x + 1, y, layer, floor);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static StructureData getVerticalWallOrFence(StructureData[] structures, int x, int y, byte layer, int floor) {
/*  65 */     return getWallOrFence(structures, x, y, x, y + 1, layer, floor);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static StructureData getWallOrFence(StructureData[] structures, int xx, int yy, int endX, int endY, byte layer, int floor) {
/*  71 */     WallData wallData = getWall(structures, xx, yy, endX, endY, layer, floor);
/*  72 */     if (wallData != null)
/*     */     {
/*  74 */       return (StructureData)wallData;
/*     */     }
/*     */     
/*  77 */     return (StructureData)getFence(structures, xx, yy, endX, endY, layer, floor);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static WallData getWall(StructureData[] structures, int xx, int yy, int endX, int endY, byte layer, int floor) {
/*  84 */     for (StructureData structure : structures) {
/*     */       
/*  86 */       if (structure instanceof HouseData) {
/*     */         
/*  88 */         HouseData house = (HouseData)structure;
/*  89 */         WallData wall = house.getWallAt(xx, yy, endX, endY, layer, floor * 30);
/*  90 */         if (wall != null) {
/*  91 */           return wall;
/*     */         }
/*     */       } 
/*     */     } 
/*  95 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static FenceData getFence(StructureData[] structures, int xx, int yy, int endX, int endY, byte layer, int floor) {
/* 102 */     for (StructureData structure : structures) {
/*     */       
/* 104 */       if (structure instanceof FenceData) {
/*     */         
/* 106 */         FenceData fence = (FenceData)structure;
/* 107 */         if (fence.getTileX() == xx && fence.getTileY() == yy && fence
/* 108 */           .getTileXEnd() == endX && fence.getTileYEnd() == endY && fence
/* 109 */           .getHeightOffset() == floor * 30 && fence
/* 110 */           .getLayer() == layer)
/*     */         {
/* 112 */           return fence;
/*     */         }
/*     */       } 
/*     */     } 
/* 116 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static FloorData getFloor(StructureData[] structures, int xx, int yy, byte layer, int floor) {
/* 122 */     for (StructureData structure : structures) {
/*     */       
/* 124 */       if (structure instanceof HouseData) {
/*     */         
/* 126 */         HouseData house = (HouseData)structure;
/* 127 */         FloorData floorData = house.getFloorAt(xx, yy, layer, floor * 30);
/* 128 */         if (floorData != null) {
/* 129 */           return floorData;
/*     */         }
/*     */       } 
/*     */     } 
/* 133 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static RoofData getRoof(StructureData[] structures, int xx, int yy, byte layer, int floor) {
/* 139 */     for (StructureData structure : structures) {
/*     */       
/* 141 */       if (structure instanceof HouseData) {
/*     */         
/* 143 */         HouseData house = (HouseData)structure;
/* 144 */         RoofData roofData = house.getRoofAt(xx, yy, layer, floor * 30);
/* 145 */         if (roofData != null) {
/* 146 */           return roofData;
/*     */         }
/*     */       } 
/*     */     } 
/* 150 */     return null;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\plugins\deedexport\DeedExportUtils.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */