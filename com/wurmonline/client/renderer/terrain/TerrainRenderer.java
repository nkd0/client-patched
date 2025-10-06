/*     */ package com.wurmonline.client.renderer.terrain;
/*     */ 
/*     */ import com.wurmonline.client.WurmClientBase;
/*     */ import com.wurmonline.client.debug.Debugs;
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.client.job.Job;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.Frustum;
/*     */ import com.wurmonline.client.renderer.WorldRender;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class TerrainRenderer
/*     */   implements Job
/*     */ {
/*     */   private final TerrainLod[] terrainLods;
/*  42 */   private final int detailLevel = 3 - Options.terrainDetail.value(); public TerrainRenderer(World world, WorldRender worldRenderer, WurmClientBase client) {
/*  43 */     int dist = Options.renderDistant.value() ? 12 : 8;
/*     */     
/*  45 */     this.terrainLods = new TerrainLod[dist - this.detailLevel];
/*     */     
/*  47 */     int minLodWidth = 32;
/*  48 */     int maxLodWidth = 256 >> this.detailLevel;
/*     */     
/*  50 */     for (int i = 0; i < this.terrainLods.length; i++) {
/*     */       int size, width;
/*     */       boolean bool1, bool2;
/*  53 */       int lodDetail = i + this.detailLevel;
/*  54 */       int defWidth = 2 << lodDetail;
/*     */ 
/*     */       
/*  57 */       TerrainLod innerLod = (i == 0) ? null : this.terrainLods[i - 1];
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  68 */       client.updateStartupProgress(i / this.terrainLods.length);
/*     */ 
/*     */       
/*  71 */       if (defWidth < 32) {
/*     */         
/*  73 */         size = 16 * defWidth / 32;
/*  74 */         width = 32;
/*  75 */         bool1 = true;
/*  76 */         bool2 = true;
/*     */       
/*     */       }
/*  79 */       else if (defWidth > maxLodWidth) {
/*     */         
/*  81 */         size = 16 * defWidth / maxLodWidth;
/*  82 */         width = maxLodWidth;
/*  83 */         bool1 = true;
/*  84 */         bool2 = true;
/*     */       
/*     */       }
/*     */       else {
/*     */         
/*  89 */         size = 16;
/*  90 */         width = defWidth;
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*  95 */         bool1 = (defWidth == maxLodWidth) ? true : false;
/*  96 */         bool2 = (defWidth == 32) ? true : false;
/*     */       } 
/*     */ 
/*     */       
/* 100 */       if (Options.terrainDetail.value() == Options.terrainDetail.high)
/*     */       {
/* 102 */         if (i == 0) {
/*     */           
/* 104 */           size *= 2;
/* 105 */           width /= 2;
/* 106 */           bool2 = false;
/* 107 */           bool1 = false;
/*     */         }
/* 109 */         else if (i == 1) {
/*     */           
/* 111 */           bool2 = false;
/* 112 */           bool1 = false;
/*     */         }
/* 114 */         else if (i == 2) {
/*     */           
/* 116 */           size /= 2;
/* 117 */           width *= 2;
/* 118 */           bool2 = false;
/* 119 */           bool1 = false;
/*     */         }
/* 121 */         else if (i == 3) {
/*     */           
/* 123 */           size /= 4;
/* 124 */           width *= 4;
/* 125 */           bool2 = false;
/* 126 */           bool1 = true;
/*     */         }
/* 128 */         else if (i == 4) {
/*     */           
/* 130 */           size /= 2;
/* 131 */           width *= 2;
/* 132 */           bool2 = true;
/* 133 */           bool1 = true;
/*     */         }
/* 135 */         else if (i == 5) {
/*     */           
/* 137 */           bool2 = true;
/*     */         } 
/*     */       }
/* 140 */       this.terrainLods[i] = new TerrainLod(lodDetail, size, width, bool1, bool2, innerLod, world, worldRenderer);
/*     */     } 
/*     */   }
/*     */   
/*     */   private Texture shadowMap;
/*     */   
/*     */   public void execute(Object arg) {
/* 147 */     Queue queue = (Queue)arg;
/*     */     
/* 149 */     Debugs.beginDebugTimer(queue.timeDebug);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 158 */     for (int i = 0; i < this.terrainLods.length; i++)
/*     */     {
/* 160 */       this.terrainLods[i].render(queue, this.shadowMap);
/*     */     }
/*     */     
/* 163 */     Debugs.endDebugTimer(queue.timeDebug);
/*     */   }
/*     */ 
/*     */   
/*     */   public final void refresh() {
/* 168 */     for (int i = 0; i < this.terrainLods.length; i++) {
/* 169 */       this.terrainLods[i].refresh();
/*     */     }
/*     */   }
/*     */   
/*     */   public final void tesselate() {
/* 174 */     for (int i = 0; i < this.terrainLods.length; i++) {
/* 175 */       this.terrainLods[i].scheduleTesselation();
/*     */     }
/*     */   }
/*     */   
/*     */   public final void finalizeTesselation() {
/* 180 */     for (int i = 0; i < this.terrainLods.length; i++) {
/* 181 */       this.terrainLods[i].finalizeTesselation();
/*     */     }
/*     */   }
/*     */   
/*     */   public final boolean isCavesVisible() {
/* 186 */     for (int i = 0; i < this.terrainLods.length; i++) {
/*     */ 
/*     */ 
/*     */       
/* 190 */       if (!(this.terrainLods[i]).caveHolesAreTransparent) {
/*     */         break;
/*     */       }
/*     */       
/* 194 */       if ((this.terrainLods[i]).isCavesVisible) {
/* 195 */         return true;
/*     */       }
/*     */     } 
/* 198 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void renderTerrainTextures(int textureSize) {
/* 207 */     for (int i = 0; i < this.terrainLods.length; i++) {
/* 208 */       this.terrainLods[i].updateTerrainTextures(textureSize, Frustum.mainFrustum, Frustum.reflectionFrustum);
/*     */     }
/* 210 */     TerrainTexture.processPending();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void finalizeTerrainTextures(boolean force) {
/*     */     do {
/* 218 */       boolean hasPending = TerrainTexture.processPending();
/*     */       
/* 220 */       for (int i = 0; i < this.terrainLods.length; i++) {
/* 221 */         this.terrainLods[i].finalizeTerrainTextures(force);
/*     */       }
/* 223 */       if (!hasPending)
/*     */         break; 
/* 225 */     } while (force);
/*     */   }
/*     */ 
/*     */   
/*     */   public final void patchTerrainPrimitiveTextures(Queue queue) {
/* 230 */     for (int i = 0; i < this.terrainLods.length; i++)
/*     */     {
/* 232 */       this.terrainLods[i].patchTerrainPrimitiveTextures(queue);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public final TerrainLod getInnerLod() {
/* 238 */     return this.terrainLods[0];
/*     */   }
/*     */ 
/*     */   
/*     */   public final TerrainLod getLodForTile(int xTile, int yTile) {
/* 243 */     int xLod = xTile * 16;
/* 244 */     int yLod = yTile * 16;
/* 245 */     for (TerrainLod lod : this.terrainLods) {
/*     */       
/* 247 */       if (lod != null && lod.xLodStart <= xLod && lod.xLodStart + lod.lodSize >= xLod && lod.yLodStart <= yLod && lod.yLodStart + lod.lodSize >= yLod)
/*     */       {
/*     */         
/* 250 */         return lod; } 
/*     */     } 
/* 252 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public final TerrainLod getLeastDetailedLodForTiles(int xTileStart, int yTileStart, int xTileEnd, int yTileEnd) {
/* 257 */     int xLodStart = xTileStart * 16;
/* 258 */     int yLodStart = yTileStart * 16;
/* 259 */     int xLodEnd = xTileEnd * 16;
/* 260 */     int yLodEnd = yTileEnd * 16;
/* 261 */     TerrainLod lodStart = null;
/* 262 */     TerrainLod lodEnd = null;
/* 263 */     for (TerrainLod lod : this.terrainLods) {
/*     */       
/* 265 */       if (lod != null) {
/*     */         
/* 267 */         if (lodStart == null && lod.xLodStart <= xLodStart && lod.xLodStart + lod.lodSize >= xLodStart && lod.yLodStart <= yLodStart && lod.yLodStart + lod.lodSize >= yLodStart)
/*     */         {
/*     */           
/* 270 */           lodStart = lod; } 
/* 271 */         if (lodEnd == null && lod.xLodStart <= xLodEnd && lod.xLodStart + lod.lodSize >= xLodEnd && lod.yLodStart <= yLodEnd && lod.yLodStart + lod.lodSize >= yLodEnd)
/*     */         {
/*     */           
/* 274 */           lodEnd = lod; } 
/* 275 */         if (lodStart != null && lodEnd != null)
/*     */           break; 
/*     */       } 
/* 278 */     }  if (lodStart != lodEnd && lodStart != null && lodEnd != null)
/* 279 */       return (lodStart.getDetail() < lodEnd.getDetail()) ? lodEnd : lodStart; 
/* 280 */     return lodStart;
/*     */   }
/*     */ 
/*     */   
/*     */   public final void setShadowMap(Texture texture) {
/* 285 */     this.shadowMap = texture;
/*     */   }
/*     */   
/* 288 */   public SoftShadowRenderer rendererSoftShadows = new SoftShadowRenderer();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public class SoftShadowRenderer
/*     */     implements Job
/*     */   {
/*     */     public void execute(Object arg) {
/* 300 */       Queue queue = (Queue)arg;
/*     */       
/* 302 */       if (queue.timeDebug != null) {
/* 303 */         Debugs.beginDebugTimer(queue.timeDebug);
/*     */       }
/* 305 */       for (int i = 0; i < TerrainRenderer.this.terrainLods.length; i++)
/*     */       {
/* 307 */         TerrainRenderer.this.terrainLods[i].renderSoftShadows(queue);
/*     */       }
/*     */       
/* 310 */       if (queue.timeDebug != null)
/* 311 */         Debugs.endDebugTimer(queue.timeDebug); 
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\terrain\TerrainRenderer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */