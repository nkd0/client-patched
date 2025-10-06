/*     */ package com.wurmonline.client.renderer.terrain.decorator;
/*     */ 
/*     */ import com.wurmonline.client.debug.Debugs;
/*     */ import com.wurmonline.client.game.TerrainChangeListener;
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.client.job.Job;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class DecorationRenderer
/*     */   implements TerrainChangeListener, Job
/*     */ {
/*     */   private static final int CHUNK_RANGE = 15;
/*     */   private final World world;
/*     */   private int xOffset;
/*     */   private int yOffset;
/*  21 */   private final DecorationChunk[][] decorationChunks = new DecorationChunk[15][15];
/*     */   
/*     */   private boolean dirty = true;
/*     */   
/*  25 */   private int lastPlayerX = 0;
/*  26 */   private int lastPlayerY = 0;
/*     */ 
/*     */   
/*     */   public DecorationRenderer(World world) {
/*  30 */     for (int x = 0; x < 15; x++) {
/*     */       
/*  32 */       for (int y = 0; y < 15; y++)
/*     */       {
/*  34 */         this.decorationChunks[x][y] = new DecorationChunk(world);
/*     */       }
/*     */     } 
/*  37 */     this.world = world;
/*     */   }
/*     */ 
/*     */   
/*     */   private void shiftChunks(int dx, int dy) {
/*  42 */     int center = 7;
/*  43 */     int xPlayer = this.world.getPlayerCurrentTileX();
/*  44 */     int yPlayer = this.world.getPlayerCurrentTileY();
/*     */     
/*  46 */     if (dx == 0 && dy == 0) {
/*     */       return;
/*     */     }
/*  49 */     DecorationChunk[][] copy = new DecorationChunk[15][15]; int x;
/*  50 */     for (x = 0; x < 15; x++) {
/*     */       
/*  52 */       for (int y = 0; y < 15; y++)
/*     */       {
/*  54 */         copy[x][y] = this.decorationChunks[x][y];
/*     */       }
/*     */     } 
/*     */     
/*  58 */     for (x = 0; x < 15; x++) {
/*     */       
/*  60 */       for (int y = 0; y < 15; y++) {
/*     */         
/*  62 */         int shiftX = x + dx;
/*  63 */         int shiftY = y + dy;
/*  64 */         int xC = xPlayer + x - 7;
/*  65 */         int yC = yPlayer + y - 7;
/*  66 */         if (shiftX >= 0 && shiftY >= 0 && shiftX < 15 && shiftY < 15) {
/*     */           
/*  68 */           this.decorationChunks[x][y] = copy[shiftX][shiftY];
/*     */         }
/*     */         else {
/*     */           
/*  72 */           this.decorationChunks[x][y] = new DecorationChunk(this.world);
/*  73 */           this.decorationChunks[x][y].setOffsetAndUpdateSprites(xC, yC, true);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void gameTick() {
/*  81 */     int xPlayer = this.world.getPlayerCurrentTileX();
/*  82 */     int yPlayer = this.world.getPlayerCurrentTileY();
/*     */     
/*  84 */     if (this.lastPlayerX == 0)
/*  85 */       this.lastPlayerX = xPlayer; 
/*  86 */     if (this.lastPlayerY == 0) {
/*  87 */       this.lastPlayerY = yPlayer;
/*     */     }
/*  89 */     int xDelta = xPlayer - this.lastPlayerX;
/*  90 */     int yDelta = yPlayer - this.lastPlayerY;
/*     */     
/*  92 */     this.lastPlayerX = xPlayer;
/*  93 */     this.lastPlayerY = yPlayer;
/*     */     
/*  95 */     if (!this.dirty) {
/*     */       
/*  97 */       shiftChunks(xDelta, yDelta);
/*     */     }
/*     */     else {
/*     */       
/* 101 */       int center = 7;
/* 102 */       for (int x = 0; x < 15; x++) {
/*     */         
/* 104 */         for (int y = 0; y < 15; y++) {
/*     */           
/* 106 */           int xC = xPlayer + x - 7;
/* 107 */           int yC = yPlayer + y - 7;
/* 108 */           this.decorationChunks[x][y].setOffsetAndUpdateSprites(xC, yC, true);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 113 */     this.dirty = false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void execute(Object arg) {
/* 119 */     Queue queue = (Queue)arg;
/*     */     
/* 121 */     Debugs.beginDebugTimer(queue.timeDebug);
/*     */     
/* 123 */     int xPlayer = this.world.getPlayerCurrentTileX();
/* 124 */     int yPlayer = this.world.getPlayerCurrentTileY();
/*     */     
/* 126 */     this.xOffset = xPlayer;
/* 127 */     this.yOffset = yPlayer;
/*     */ 
/*     */ 
/*     */     
/* 131 */     int centerIdx = 7;
/* 132 */     int x = 7;
/* 133 */     int y = 7;
/* 134 */     int dh = 0;
/* 135 */     int dv = -1;
/*     */     
/* 137 */     while (dh < 15) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 144 */       if (dh == 0) {
/*     */ 
/*     */         
/* 147 */         int i = (dv > 0) ? 1 : -1;
/* 148 */         int j = dv * i;
/* 149 */         while (j > 0) {
/*     */           
/* 151 */           this.decorationChunks[x][y].render(queue);
/* 152 */           y += i;
/* 153 */           j--;
/*     */         } 
/*     */ 
/*     */         
/* 157 */         dh = -dv;
/* 158 */         dv = 0;
/*     */         
/*     */         continue;
/*     */       } 
/*     */       
/* 163 */       int sign = (dh > 0) ? 1 : -1;
/* 164 */       int abs = dh * sign;
/* 165 */       while (abs > 0) {
/*     */         
/* 167 */         this.decorationChunks[x][y].render(queue);
/* 168 */         x += sign;
/* 169 */         abs--;
/*     */       } 
/*     */ 
/*     */       
/* 173 */       dv = dh + sign;
/* 174 */       dh = 0;
/*     */     } 
/*     */ 
/*     */     
/* 178 */     Debugs.endDebugTimer(queue.timeDebug);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void terrainUpdated(int x0, int y0, int x1, int y1, boolean heightsChanged, boolean rowsReceived) {
/* 185 */     int xd0 = x0 - this.xOffset;
/* 186 */     int yd0 = y0 - this.yOffset;
/* 187 */     int xd1 = x1 - this.xOffset;
/* 188 */     int yd1 = y1 - this.yOffset;
/* 189 */     if (xd1 < -8 || yd1 < -8 || xd0 > 8 || yd0 > 8)
/*     */       return; 
/* 191 */     this.dirty = true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setAllDirty() {
/* 196 */     this.dirty = true;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\terrain\decorator\DecorationRenderer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */