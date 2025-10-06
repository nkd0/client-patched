/*     */ package com.wurmonline.client.renderer.cell;
/*     */ 
/*     */ import com.wurmonline.client.renderer.SubPickableUnit;
/*     */ import com.wurmonline.client.renderer.model.collada.AbstractColladaModelData;
/*     */ import com.wurmonline.client.renderer.model.collada.importer.ColladaGeometry;
/*     */ import com.wurmonline.client.renderer.model.collada.importer.ColladaModel;
/*     */ import com.wurmonline.client.renderer.model.collada.importer.TriangleMesh;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Map;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class WaystoneData
/*     */ {
/*     */   private ColladaModel model;
/*     */   private boolean shouldUpdate = true;
/*  20 */   private String baseName = "Waystone";
/*  21 */   private String basePointerName = "pointer0";
/*  22 */   private String baseArrowName = "pointerArrow0";
/*  23 */   private String baseRedGemName = "glowRed0";
/*  24 */   private String baseBlueGemName = "glowBlue0";
/*  25 */   private String baseGreenGemName = "glowGreen0";
/*     */   
/*  27 */   private WaystonePointerData[] waystonePointers = new WaystonePointerData[8];
/*     */   
/*     */   final GroundItemCellRenderable waystone;
/*     */   
/*     */   public WaystoneData(GroundItemCellRenderable waystone) {
/*  32 */     this.waystone = waystone;
/*  33 */     for (int i = 0; i < 8; i++)
/*     */     {
/*  35 */       this.waystonePointers[i] = new WaystonePointerData(false, false, false, false, false, "", 0);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setData(byte[] dirs, byte[] glows, String[] villages, int[] distances) {
/*     */     int i;
/*  44 */     for (i = 0; i < 8; i++)
/*     */     {
/*  46 */       this.waystonePointers[i] = new WaystonePointerData(false, false, false, false, false, "", 0);
/*     */     }
/*     */     
/*  49 */     for (i = 0; i < dirs.length; i++) {
/*     */       
/*  51 */       int ptr = dirs[i];
/*  52 */       boolean pointer = ((glows[i] & 0x10) == 0);
/*  53 */       boolean arrow = ((glows[i] & 0x10) != 0);
/*  54 */       boolean gemRed = ((glows[i] & 0xF) == 1);
/*  55 */       boolean gemBlue = ((glows[i] & 0xF) == 2);
/*  56 */       boolean gemGreen = ((glows[i] & 0xF) == 3);
/*  57 */       String village = villages[i];
/*  58 */       int distance = distances[i];
/*     */       
/*  60 */       this.waystonePointers[ptr] = new WaystonePointerData(pointer, arrow, gemRed, gemBlue, gemGreen, village, distance);
/*     */     } 
/*     */     
/*  63 */     this.shouldUpdate = true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void update() {
/*  68 */     if (this.shouldUpdate) {
/*     */ 
/*     */       
/*  71 */       if (this.model == null)
/*     */       {
/*  73 */         if (this.waystone.getModelWrapper() != null)
/*     */         {
/*  75 */           if (this.waystone.getModelWrapper().isLoaded())
/*     */           {
/*  77 */             this.model = ((AbstractColladaModelData)this.waystone.getModelWrapper().getModelData()).getModel();
/*     */           }
/*     */         }
/*     */       }
/*     */       
/*  82 */       if (this.model != null) {
/*     */ 
/*     */         
/*  85 */         calculate();
/*  86 */         this.shouldUpdate = false;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private int getMeshValFromName(String name, String base) {
/*  95 */     int start = name.indexOf(base);
/*     */ 
/*     */     
/*  98 */     if (start == -1) {
/*  99 */       return -1;
/*     */     }
/*     */     
/* 102 */     return Integer.parseInt(name.substring(start + base.length(), start + base.length() + 1)) - 1;
/*     */   }
/*     */ 
/*     */   
/*     */   private void calculate() {
/* 107 */     reset();
/*     */ 
/*     */ 
/*     */     
/* 111 */     if (this.model.getGeometryArray() != null) {
/*     */       
/* 113 */       ColladaGeometry[] garray = this.model.getGeometryArray();
/* 114 */       for (int i = 0; i < garray.length; i++) {
/*     */         
/* 116 */         TriangleMesh[] tmesh = garray[i].getTriangleMeshArray();
/* 117 */         if (tmesh != null)
/*     */         {
/* 119 */           for (int j = 0; j < tmesh.length; j++) {
/*     */             
/* 121 */             String name = tmesh[j].getName();
/* 122 */             if (name.contains(this.baseName)) {
/* 123 */               (tmesh[j]).enableRender = true;
/* 124 */             } else if (hasPointer(name)) {
/* 125 */               (tmesh[j]).enableRender = true;
/* 126 */             } else if (hasArrow(name)) {
/* 127 */               (tmesh[j]).enableRender = true;
/* 128 */             } else if (hasRedGem(name)) {
/* 129 */               (tmesh[j]).enableRender = true;
/* 130 */             } else if (hasBlueGem(name)) {
/* 131 */               (tmesh[j]).enableRender = true;
/* 132 */             } else if (hasGreenGem(name)) {
/* 133 */               (tmesh[j]).enableRender = true;
/*     */             } 
/*     */           } 
/*     */         }
/*     */       } 
/*     */     } 
/* 139 */     this.waystone.subPickableUnitList = new ArrayList<>();
/* 140 */     if (this.waystone.model.getModelData() != null && this.waystone.model.getModelData() instanceof AbstractColladaModelData) {
/*     */       
/* 142 */       AbstractColladaModelData colladaModelData = (AbstractColladaModelData)this.waystone.model.getModelData();
/*     */       
/* 144 */       if ((colladaModelData.getModel()).subSelectionProperties != null)
/*     */       {
/* 146 */         for (Map.Entry<String, Integer> subSelection : (Iterable<Map.Entry<String, Integer>>)(colladaModelData.getModel()).subSelectionProperties.entrySet()) {
/*     */           
/* 148 */           String name = subSelection.getKey();
/* 149 */           int direction = ((Integer)subSelection.getValue()).intValue();
/*     */           
/* 151 */           int ptr = getMeshValFromName(name, this.basePointerName);
/* 152 */           if (this.waystonePointers[ptr].getPointer() || this.waystonePointers[ptr].getArrow())
/*     */           {
/*     */             
/* 155 */             this.waystone.subPickableUnitList.add(new SubPickableUnit(CellRenderable.getWorld(), this.waystone, this.waystone.model, name, ptr, 
/* 156 */                   (int)this.waystone.getHPos()));
/*     */           }
/*     */         } 
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private boolean hasPointer(String name) {
/* 165 */     int ptr = getMeshValFromName(name, this.basePointerName);
/* 166 */     return (ptr >= 0 && name.contains(this.basePointerName) && this.waystonePointers[ptr]
/* 167 */       .getPointer());
/*     */   }
/*     */ 
/*     */   
/*     */   private boolean hasArrow(String name) {
/* 172 */     int ptr = getMeshValFromName(name, this.baseArrowName);
/* 173 */     return (ptr >= 0 && name.contains(this.baseArrowName) && this.waystonePointers[ptr]
/* 174 */       .getArrow());
/*     */   }
/*     */ 
/*     */   
/*     */   private boolean hasRedGem(String name) {
/* 179 */     int ptr = getMeshValFromName(name, this.baseRedGemName);
/* 180 */     return (ptr >= 0 && name.contains(this.baseRedGemName) && this.waystonePointers[ptr]
/* 181 */       .getGemRed());
/*     */   }
/*     */ 
/*     */   
/*     */   private boolean hasBlueGem(String name) {
/* 186 */     int ptr = getMeshValFromName(name, this.baseBlueGemName);
/* 187 */     return (ptr >= 0 && name.contains(this.baseBlueGemName) && this.waystonePointers[ptr]
/* 188 */       .getGemBlue());
/*     */   }
/*     */ 
/*     */   
/*     */   private boolean hasGreenGem(String name) {
/* 193 */     int ptr = getMeshValFromName(name, this.baseGreenGemName);
/* 194 */     return (ptr >= 0 && name.contains(this.baseGreenGemName) && this.waystonePointers[ptr]
/* 195 */       .getGemGreen());
/*     */   }
/*     */ 
/*     */   
/*     */   private void reset() {
/* 200 */     if (this.model.getGeometryArray() != null) {
/*     */       
/* 202 */       ColladaGeometry[] garray = this.model.getGeometryArray();
/* 203 */       for (int i = 0; i < garray.length; i++) {
/*     */         
/* 205 */         TriangleMesh[] tmesh = garray[i].getTriangleMeshArray();
/* 206 */         if (tmesh != null)
/*     */         {
/* 208 */           for (int j = 0; j < tmesh.length; j++)
/*     */           {
/* 210 */             (tmesh[j]).enableRender = false;
/*     */           }
/*     */         }
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public String getVillage(int pointer) {
/* 219 */     return this.waystonePointers[pointer].getVillage();
/*     */   }
/*     */ 
/*     */   
/*     */   public int getDistance(int pointer) {
/* 224 */     return this.waystonePointers[pointer].getDistance();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean getRedGem(int pointer) {
/* 229 */     return this.waystonePointers[pointer].getGemRed();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean getBlueGem(int pointer) {
/* 234 */     return this.waystonePointers[pointer].getGemBlue();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean getGreenGem(int pointer) {
/* 239 */     return this.waystonePointers[pointer].getGemGreen();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\cell\WaystoneData.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */