/*     */ package com.wurmonline.client.collision.simple;
/*     */ 
/*     */ import com.wurmonline.client.collision.CollisionManager;
/*     */ import com.wurmonline.client.game.CaveDataBuffer;
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.cell.TreePosition;
/*     */ import com.wurmonline.client.renderer.model.collada.importer.TriangleMesh;
/*     */ import com.wurmonline.client.renderer.structures.BridgePartData;
/*     */ import com.wurmonline.client.renderer.structures.FenceData;
/*     */ import com.wurmonline.client.renderer.structures.FloorData;
/*     */ import com.wurmonline.client.renderer.structures.RoofData;
/*     */ import com.wurmonline.client.renderer.structures.StructureData;
/*     */ import com.wurmonline.client.renderer.structures.WallData;
/*     */ import com.wurmonline.mesh.Tiles;
/*     */ import com.wurmonline.shared.constants.StructureConstantsEnum;
/*     */ import com.wurmonline.shared.constants.WallConstants;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Map;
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
/*     */ public class CollisionManagerSimple
/*     */   implements CollisionManager
/*     */ {
/*  36 */   private Vector3f movement = new Vector3f();
/*  37 */   private Vector3f moved = new Vector3f();
/*  38 */   private int layer = 0;
/*  39 */   private final CollisionRaster surfaceCollisionRaster = new CollisionRaster();
/*     */   private BoundingSphere playerBoundingSphere;
/*  41 */   private List<Collideable> collideables = new ArrayList<>();
/*     */   
/*  43 */   private final CollisionRaster caveCollisionRaster = new CollisionRaster();
/*     */ 
/*     */   
/*  46 */   private final Map<Integer, CollisionLine> northCollisionLines = new HashMap<>();
/*  47 */   private final Map<Integer, CollisionLine> westCollisionLines = new HashMap<>();
/*     */ 
/*     */ 
/*     */   
/*     */   private World world;
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean onFloor = false;
/*     */ 
/*     */ 
/*     */   
/*     */   public CollisionManagerSimple(World theworld) {
/*  60 */     this.world = theworld;
/*  61 */     this.playerBoundingSphere = new BoundingSphere(-1L, 0.3F);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void moveObject(long wurmId, Vector3f newPos) {
/*  71 */     if (wurmId != -1L) {
/*     */       return;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*  77 */     float oldPosX = (this.playerBoundingSphere.getPos()).x;
/*  78 */     float oldPosY = (this.playerBoundingSphere.getPos()).y;
/*     */ 
/*     */ 
/*     */     
/*  82 */     Vec movementResult = this.playerBoundingSphere.move(oldPosX, oldPosY, newPos.x, newPos.y, this.collideables);
/*  83 */     this.moved.x = movementResult.x;
/*  84 */     this.moved.y = movementResult.y;
/*  85 */     this.moved.z = newPos.z;
/*     */     
/*  87 */     this.movement.x = (this.playerBoundingSphere.getMotion()).x;
/*  88 */     this.movement.y = (this.playerBoundingSphere.getMotion()).y;
/*  89 */     this.movement.z = 0.0F;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public CollisionRaster getCaveCollisionRaster() {
/*  98 */     return this.caveCollisionRaster;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public CollisionRaster getSurfaceCollisionRaster() {
/* 106 */     return this.surfaceCollisionRaster;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void clear() {
/* 112 */     this.surfaceCollisionRaster.clear();
/* 113 */     this.caveCollisionRaster.clear();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Vector3f getObjectPosition(long wurmId) {
/* 120 */     return this.moved;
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
/*     */   public void stepSimulation(boolean ignoreCollisions, float terrainHeight) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void addCollidable(Collideable collidable, int tilex, int tiley, int rasterlayer) {
/* 178 */     CollisionRaster raster = (rasterlayer == -1) ? getCaveCollisionRaster() : getSurfaceCollisionRaster();
/* 179 */     raster.add(collidable, tilex, tiley);
/*     */   }
/*     */ 
/*     */   
/*     */   private void removeCollidable(long wurmId) {
/* 184 */     CollisionRaster raster = (this.layer == -1) ? getCaveCollisionRaster() : getSurfaceCollisionRaster();
/* 185 */     raster.remove(wurmId);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean removeStructure(FloorData floor) {
/* 191 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean removeStructure(RoofData roof) {
/* 198 */     if (roof == null)
/* 199 */       return false; 
/* 200 */     removeCollidable(roof.getId());
/* 201 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addTree(TreePosition tree) {
/* 208 */     float r1 = Math.max(tree.getScaleX(), tree.getScaleY()) * tree.getBaseRadius();
/* 209 */     BoundingSphere sphere = new BoundingSphere(Tiles.getTileId(tree.getTileX(), tree.getTileY(), 0), r1, true);
/* 210 */     sphere.getPos().set(tree.getX(), tree.getY());
/* 211 */     addCollidable(sphere, tree.getTileX(), tree.getTileY(), 0);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void removeTree(TreePosition tree) {
/* 217 */     removeCollidable(Tiles.getTileId(tree.getTileX(), tree.getTileY(), 0));
/*     */   }
/*     */ 
/*     */   
/*     */   private List<Collideable> getAllAround(int x, int y, int onLayer) {
/* 222 */     if (onLayer >= 0)
/* 223 */       return getSurfaceCollisionRaster().getAllAround(x, y); 
/* 224 */     return getCaveCollisionRaster().getAllAround(x, y);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean addStructure(WallData wall) {
/* 230 */     List<CollisionLine> cs = calculateCollisionLines(wall);
/* 231 */     for (CollisionLine c : cs)
/*     */     {
/* 233 */       addCollidable(c, wall.getTileX(), wall.getTileY(), wall.getLayer());
/*     */     }
/* 235 */     cs = null;
/* 236 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean removeStructure(WallData wall) {
/* 243 */     removeCollidable(wall.getId());
/* 244 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean addStructure(FloorData floor) {
/* 251 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean addStructure(RoofData roof) {
/* 261 */     List<CollisionLine> cs = calculateCollisionLines(roof);
/* 262 */     for (CollisionLine c : cs)
/*     */     {
/* 264 */       addCollidable(c, roof.getTileX(), roof.getTileY(), roof.getLayer());
/*     */     }
/* 266 */     cs = null;
/* 267 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean addStructure(FenceData fence) {
/* 273 */     List<CollisionLine> cs = calculateCollisionLines(fence);
/* 274 */     for (CollisionLine c : cs)
/*     */     {
/* 276 */       addCollidable(c, fence.getTileX(), fence.getTileY(), fence.getLayer());
/*     */     }
/* 278 */     cs = null;
/* 279 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean removeStructure(FenceData fence) {
/* 285 */     removeCollidable(fence.getId());
/* 286 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean addStructure(StructureData structure) {
/* 292 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void removeStructure(StructureData structure) {
/* 298 */     removeCollidable(structure.getId());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setMayPass(FenceData fence, boolean passable) {
/* 304 */     if (passable) {
/* 305 */       removeStructure(fence);
/*     */     } else {
/* 307 */       addStructure(fence);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void setMayPass(WallData wall, boolean passable) {
/* 313 */     if (passable) {
/* 314 */       removeStructure(wall);
/*     */     } else {
/* 316 */       addStructure(wall);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void setMayPass(FloorData floor, boolean passable) {
/* 322 */     if (passable) {
/* 323 */       removeStructure(floor);
/*     */     } else {
/* 325 */       addStructure(floor);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void setMayPass(BridgePartData bridgePart, boolean passable) {
/* 331 */     if (passable) {
/* 332 */       removeStructure(bridgePart);
/*     */     } else {
/* 334 */       addStructure(bridgePart);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void rigCollidables(float lastX, float lastY, int theLayer, boolean onStartTile, boolean isFlying, int heightOffset, Vector3f newPosition) {
/* 342 */     this.playerBoundingSphere.setHeightOffset(heightOffset);
/*     */     
/* 344 */     this.collideables.clear();
/* 345 */     if (theLayer >= 0) {
/*     */       
/* 347 */       this.collideables.addAll(getAllAround((int)Math.floor((lastX / 4.0F)), 
/* 348 */             (int)Math.floor((lastY / 4.0F)), theLayer));
/* 349 */       if (onStartTile) {
/*     */         
/* 351 */         BoundingSphere treeOnCurrentTile = null;
/* 352 */         int s = this.collideables.size();
/* 353 */         for (int i = 0; i < s; i++) {
/*     */           
/* 355 */           if (this.collideables.get(i) instanceof BoundingSphere) {
/*     */             
/* 357 */             BoundingSphere sphere = (BoundingSphere)this.collideables.get(i);
/* 358 */             if (Math.floor(((sphere.getPos()).x / 4.0F)) == Math.floor((lastX / 4.0F)) || 
/* 359 */               Math.floor(((sphere.getPos()).y / 4.0F)) == Math.floor((lastY / 4.0F)))
/*     */             {
/* 361 */               treeOnCurrentTile = sphere;
/*     */             }
/*     */           } 
/*     */         } 
/* 365 */         if (treeOnCurrentTile != null)
/* 366 */           this.collideables.remove(treeOnCurrentTile); 
/*     */       } 
/* 368 */       if (isFlying) {
/*     */         
/* 370 */         Iterator<Collideable> it = this.collideables.iterator();
/* 371 */         while (it.hasNext())
/*     */         {
/* 373 */           Collideable collide = it.next();
/* 374 */           if (collide instanceof BoundingSphere)
/*     */           {
/* 376 */             if (((BoundingSphere)collide).canDevPass())
/*     */             {
/* 378 */               it.remove();
/*     */             }
/*     */           }
/*     */         }
/*     */       
/*     */       } 
/*     */     } else {
/*     */       
/* 386 */       int playerTileX = this.world.getPlayerCurrentTileX();
/* 387 */       int playerTileY = this.world.getPlayerCurrentTileY();
/*     */       
/* 389 */       addWallsInFrontOfCaveExit(playerTileX, playerTileY);
/*     */       
/* 391 */       List<Collideable> caveCollisions = getAllAround(
/* 392 */           (int)Math.floor((lastX / 4.0F)), 
/* 393 */           (int)Math.floor((lastY / 4.0F)), theLayer);
/*     */       
/* 395 */       stripWallsIfStuckInCaveEntranceWall(newPosition, caveCollisions, lastX, lastY);
/* 396 */       this.collideables.addAll(caveCollisions);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void addWallsInFrontOfCaveExit(int playerTileX, int playerTileY) {
/* 406 */     int x0, y0, tileX = playerTileX;
/* 407 */     int tileY = playerTileY;
/*     */ 
/*     */     
/* 410 */     int entranceBorder = this.world.getCaveBuffer().getCaveEntranceBorder(playerTileX, playerTileY);
/*     */     
/* 412 */     if (entranceBorder == -1) {
/*     */       return;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 420 */     if (entranceBorder == 0) {
/*     */       
/* 422 */       x0 = tileX;
/* 423 */       y0 = tileY + 1;
/*     */     }
/* 425 */     else if (entranceBorder == 3) {
/*     */       
/* 427 */       x0 = tileX;
/* 428 */       y0 = tileY;
/*     */     }
/* 430 */     else if (entranceBorder == 2) {
/*     */       
/* 432 */       x0 = tileX;
/* 433 */       y0 = tileY;
/*     */     }
/* 435 */     else if (entranceBorder == 1) {
/*     */       
/* 437 */       x0 = tileX + 1;
/* 438 */       y0 = tileY;
/*     */     } else {
/*     */       return;
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 446 */     List<Collideable> entranceStructures = this.surfaceCollisionRaster.getAllAround(tileX, tileY);
/*     */     
/* 448 */     for (Collideable collideable : entranceStructures) {
/*     */ 
/*     */       
/* 451 */       long wurmId = collideable.getWurmId();
/* 452 */       if (x0 == Tiles.decodeTileX(wurmId) && y0 == Tiles.decodeTileY(wurmId))
/*     */       {
/* 454 */         this.collideables.add(collideable);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void stripWallsIfStuckInCaveEntranceWall(Vector3f newPosition, List<Collideable> list, float xPosUsed, float yPosUsed) {
/* 462 */     int targetx = (int)(newPosition.x / 4.0F);
/* 463 */     int targety = (int)(newPosition.y / 4.0F);
/* 464 */     int sourcex = (int)(xPosUsed / 4.0F);
/* 465 */     int sourcey = (int)(yPosUsed / 4.0F);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 471 */     float cavewallcollisiondelta = 0.12F;
/*     */     
/* 473 */     if ((near((sourcex * 4), xPosUsed, 0.12F) || 
/* 474 */       near((sourcey * 4), yPosUsed, 0.12F) || 
/* 475 */       near(((sourcex + 1) * 4), xPosUsed, 0.12F) || 
/* 476 */       near(((sourcey + 1) * 4), yPosUsed, 0.12F)) && this.world
/* 477 */       .getCaveBuffer().getTileType(targetx, targety) == Tiles.Tile.TILE_CAVE_EXIT) {
/*     */ 
/*     */       
/* 480 */       BoundingSphere bs = this.playerBoundingSphere;
/* 481 */       (bs.getPos()).x = xPosUsed;
/* 482 */       (bs.getPos()).y = yPosUsed;
/* 483 */       int i = 0;
/* 484 */       while (i < list.size()) {
/*     */         
/* 486 */         Collideable collideable = list.get(i);
/* 487 */         if (collideable.isInside(bs)) {
/*     */           
/* 489 */           list.remove(collideable); continue;
/*     */         } 
/* 491 */         if (collideable instanceof CollisionLine) {
/*     */           
/* 493 */           CollisionLine line = (CollisionLine)list.get(i);
/* 494 */           if (line.getSphere0().isInside(bs) || line.getSphere1().isInside(bs)) {
/*     */             
/* 496 */             list.remove(collideable);
/*     */             
/*     */             continue;
/*     */           } 
/* 500 */           i++;
/*     */           
/*     */           continue;
/*     */         } 
/*     */         
/* 505 */         i++;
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
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean near(float a, float b, float delta) {
/* 522 */     return (a <= b + delta && a + delta >= b);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPlayerSize(float newSize) {
/* 528 */     this.playerBoundingSphere.setRadius(newSize);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean addMesh(long wurmId, TriangleMesh[] mesh) {
/* 534 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void removeMesh(long wurmId) {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void removeCaveLines() {
/* 546 */     for (CollisionLine line : this.northCollisionLines.values())
/*     */     {
/* 548 */       this.caveCollisionRaster.remove(line, (int)(line.getV0()).x / 4, 
/* 549 */           (int)(line.getV0()).y / 4);
/*     */     }
/* 551 */     for (CollisionLine line : this.westCollisionLines.values())
/*     */     {
/* 553 */       this.caveCollisionRaster.remove(line, (int)(line.getV0()).x / 4, 
/* 554 */           (int)(line.getV0()).y / 4);
/*     */     }
/*     */     
/* 557 */     this.northCollisionLines.clear();
/* 558 */     this.westCollisionLines.clear();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addOrRemoveCaveWall(CaveDataBuffer b, int x, int y) {
/* 567 */     Integer key = Integer.valueOf(this.world.getCaveBuffer().getOffset(x, y));
/* 568 */     CollisionLine northline = this.northCollisionLines.get(key);
/* 569 */     CollisionLine westline = this.westCollisionLines.get(key);
/* 570 */     long wurmId = Tiles.getTileId(x, y, 0);
/*     */     
/* 572 */     if (b.shouldHaveNorthWall(x, y) && northline == null) {
/*     */       
/* 574 */       northline = new CollisionLine(wurmId, (x * 4), (y * 4), ((x + 1) * 4), (y * 4), 0);
/*     */       
/* 576 */       this.northCollisionLines.put(key, northline);
/* 577 */       this.caveCollisionRaster.add(northline, x, y);
/*     */     }
/* 579 */     else if (!b.shouldHaveNorthWall(x, y) && northline != null) {
/*     */       
/* 581 */       this.caveCollisionRaster.remove(northline, (int)(northline.getV0()).x / 4, 
/* 582 */           (int)(northline.getV0()).y / 4);
/* 583 */       this.northCollisionLines.remove(key);
/*     */     } 
/*     */ 
/*     */     
/* 587 */     if (b.shouldHaveWestWall(x, y) && westline == null) {
/*     */       
/* 589 */       westline = new CollisionLine(wurmId, (x * 4), (y * 4), (x * 4), ((y + 1) * 4), 0);
/*     */       
/* 591 */       this.westCollisionLines.put(key, westline);
/* 592 */       this.caveCollisionRaster.add(westline, x, y);
/*     */     }
/* 594 */     else if (!b.shouldHaveWestWall(x, y) && westline != null) {
/*     */       
/* 596 */       this.caveCollisionRaster.remove(westline, (int)(westline.getV0()).x / 4, 
/* 597 */           (int)(westline.getV0()).y / 4);
/* 598 */       this.westCollisionLines.remove(key);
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addCaveCeiling(CaveDataBuffer cave, int x, int y) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void removeCaveCeiling(CaveDataBuffer cave, int x, int y) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void renderDebug(Queue queue, int height, int width) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void drawLine(Vector3f from, Vector3f to) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void drawSphere(float radius) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static List<CollisionLine> calculateCollisionLines(FenceData fence) {
/*     */     float xThick, yThick, xBorder, yBorder;
/* 719 */     boolean mayPass = fence.getMayPass();
/* 720 */     StructureConstantsEnum type = fence.getType();
/* 721 */     float collisionOpening = WallConstants.getOpening(type);
/* 722 */     float collisionWidth = WallConstants.getCollisionWidth(type);
/* 723 */     int xTile = fence.getTileX();
/* 724 */     int yTile = fence.getTileY();
/* 725 */     int xEnd = fence.getTileXEnd();
/* 726 */     int yEnd = fence.getTileYEnd();
/* 727 */     float xFrom = (xTile * 4);
/* 728 */     float yFrom = (yTile * 4);
/* 729 */     float xTo = (xEnd * 4);
/* 730 */     float yTo = (yEnd * 4);
/* 731 */     int heightOffset = fence.getRealHeight();
/*     */     
/* 733 */     List<CollisionLine> collisionLines = new ArrayList<>();
/*     */     
/* 735 */     float gap = (1.0F - collisionOpening) / 2.0F * 4.0F;
/*     */     
/* 737 */     float thickness = collisionWidth * 4.0F;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 743 */     if (fence.getDir() == 0) {
/*     */       
/* 745 */       xThick = 0.0F;
/* 746 */       yThick = thickness;
/* 747 */       xBorder = gap;
/* 748 */       yBorder = 0.0F;
/*     */     }
/*     */     else {
/*     */       
/* 752 */       xThick = thickness;
/* 753 */       yThick = 0.0F;
/* 754 */       xBorder = 0.0F;
/* 755 */       yBorder = gap;
/*     */     } 
/*     */     
/* 758 */     if (!WallConstants.isBlocking(type))
/*     */     {
/* 760 */       return collisionLines;
/*     */     }
/*     */ 
/*     */     
/* 764 */     int numberOfVerticalStacks = (fence.getRealHeight() <= 0) ? 3 : 0;
/* 765 */     for (int i = 0; i <= 30 * numberOfVerticalStacks; i += 30) {
/*     */       
/* 767 */       if (mayPass == true) {
/*     */         
/* 769 */         if (collisionOpening == 1.0F)
/*     */         {
/*     */           
/* 772 */           return collisionLines;
/*     */         }
/*     */         
/* 775 */         if (collisionWidth > 0.0F)
/*     */         {
/*     */ 
/*     */           
/* 779 */           collisionLines.add(new CollisionLine(fence.getId(), xFrom - xThick, yFrom - yThick, xFrom + xBorder - xThick, yFrom + yBorder - yThick, heightOffset + i));
/* 780 */           collisionLines.add(new CollisionLine(fence.getId(), xFrom - xThick, yFrom - yThick, xFrom + xThick, yFrom + yThick, heightOffset + i));
/* 781 */           collisionLines.add(new CollisionLine(fence.getId(), xFrom + xThick, yFrom + yThick, xFrom + xBorder + xThick, yFrom + yBorder + yThick, heightOffset + i));
/* 782 */           collisionLines.add(new CollisionLine(fence.getId(), xFrom + xBorder - xThick, yFrom + yBorder - yThick, xFrom + xBorder + xThick, yFrom + yBorder + yThick, heightOffset + i));
/*     */ 
/*     */           
/* 785 */           collisionLines.add(new CollisionLine(fence.getId(), xTo - xBorder - xThick, yTo - yBorder - yThick, xTo - xThick, yTo - yThick, heightOffset + i));
/* 786 */           collisionLines.add(new CollisionLine(fence.getId(), xTo - xBorder - xThick, yTo - yBorder - yThick, xTo - xBorder + xThick, yTo - yBorder + yThick, heightOffset + i));
/* 787 */           collisionLines.add(new CollisionLine(fence.getId(), xTo - xBorder + xThick, yTo - yBorder + yThick, xTo + xThick, yTo + yThick, heightOffset + i));
/* 788 */           collisionLines.add(new CollisionLine(fence.getId(), xTo - xThick, yTo - yThick, xTo + xThick, yTo + yThick, heightOffset));
/*     */         
/*     */         }
/*     */         else
/*     */         {
/* 793 */           collisionLines.add(new CollisionLine(fence.getId(), xFrom, yFrom, xFrom + xBorder, yFrom + yBorder, heightOffset + i));
/* 794 */           collisionLines.add(new CollisionLine(fence.getId(), xTo - xBorder, yTo - yBorder, xTo, yTo, heightOffset + i));
/*     */         
/*     */         }
/*     */       
/*     */       }
/* 799 */       else if (collisionWidth > 0.0F) {
/*     */ 
/*     */         
/* 802 */         collisionLines.add(new CollisionLine(fence.getId(), xFrom - xThick, yFrom - yThick, xTo - xThick, yTo - yThick, heightOffset + i));
/* 803 */         collisionLines.add(new CollisionLine(fence.getId(), xFrom - xThick, yFrom - yThick, xFrom + xThick, yFrom + yThick, heightOffset + i));
/* 804 */         collisionLines.add(new CollisionLine(fence.getId(), xFrom + xThick, yFrom + yThick, xTo + xThick, yTo + yThick, heightOffset + i));
/* 805 */         collisionLines.add(new CollisionLine(fence.getId(), xTo - xThick, yTo - yThick, xTo + xThick, yTo + yThick, heightOffset + i));
/*     */       
/*     */       }
/*     */       else {
/*     */         
/* 810 */         collisionLines.add(new CollisionLine(fence.getId(), xFrom, yFrom, xTo, yTo, heightOffset + i));
/*     */       } 
/*     */     } 
/*     */     
/* 814 */     return collisionLines;
/*     */   }
/*     */ 
/*     */   
/*     */   public static List<CollisionLine> calculateCollisionLines(RoofData roof) {
/* 819 */     List<CollisionLine> collisionLines = new ArrayList<>();
/*     */     
/* 821 */     float xFrom = (roof.getTileX() * 4);
/* 822 */     float yFrom = (roof.getTileY() * 4);
/* 823 */     float thickness = 4.0F;
/* 824 */     int heightOffset = roof.getRealHeight();
/*     */     
/* 826 */     for (int i = 0; i <= 90; i += 30) {
/*     */       
/* 828 */       collisionLines.add(new CollisionLine(roof.getId(), xFrom, yFrom, xFrom, yFrom + 4.0F, heightOffset + i));
/* 829 */       collisionLines.add(new CollisionLine(roof.getId(), xFrom, yFrom, xFrom + 4.0F, yFrom, heightOffset + i));
/* 830 */       collisionLines.add(new CollisionLine(roof.getId(), xFrom + 4.0F, yFrom, xFrom + 4.0F, yFrom + 4.0F, heightOffset + i));
/* 831 */       collisionLines.add(new CollisionLine(roof.getId(), xFrom, yFrom + 4.0F, xFrom + 4.0F, yFrom + 4.0F, heightOffset + i));
/*     */     } 
/* 833 */     return collisionLines;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static List<CollisionLine> calculateCollisionLines(WallData wall) {
/*     */     float xThick, yThick, xBorder, yBorder;
/* 842 */     boolean mayPass = wall.getMayPass();
/* 843 */     StructureConstantsEnum type = wall.getType();
/* 844 */     float collisionOpening = WallConstants.getOpening(type);
/* 845 */     float collisionWidth = WallConstants.getCollisionWidth(type);
/* 846 */     int xTile = wall.getTileX();
/* 847 */     int yTile = wall.getTileY();
/* 848 */     int xEnd = wall.getTileXEnd();
/* 849 */     int yEnd = wall.getTileYEnd();
/* 850 */     float xFrom = (xTile * 4);
/* 851 */     float yFrom = (yTile * 4);
/* 852 */     float xTo = (xEnd * 4);
/* 853 */     float yTo = (yEnd * 4);
/* 854 */     int heightOffset = wall.getRealHeight();
/*     */     
/* 856 */     List<CollisionLine> collisionLines = new ArrayList<>();
/*     */     
/* 858 */     float gap = (1.0F - collisionOpening) / 2.0F * 4.0F;
/*     */     
/* 860 */     float thickness = collisionWidth * 4.0F;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 866 */     if (wall.getDir() == 0) {
/*     */       
/* 868 */       xThick = 0.0F;
/* 869 */       yThick = thickness;
/* 870 */       xBorder = gap;
/* 871 */       yBorder = 0.0F;
/*     */     }
/*     */     else {
/*     */       
/* 875 */       xThick = thickness;
/* 876 */       yThick = 0.0F;
/* 877 */       xBorder = 0.0F;
/* 878 */       yBorder = gap;
/*     */     } 
/*     */     
/* 881 */     if (!WallConstants.isBlocking(type))
/*     */     {
/* 883 */       return collisionLines;
/*     */     }
/*     */     
/* 886 */     if (mayPass == true) {
/*     */       
/* 888 */       if (collisionOpening == 1.0F)
/*     */       {
/*     */         
/* 891 */         return collisionLines;
/*     */       }
/*     */       
/* 894 */       if (collisionWidth > 0.0F)
/*     */       {
/*     */ 
/*     */         
/* 898 */         collisionLines.add(new CollisionLine(wall.getId(), xFrom - xThick, yFrom - yThick, xFrom + xBorder - xThick, yFrom + yBorder - yThick, heightOffset));
/* 899 */         collisionLines.add(new CollisionLine(wall.getId(), xFrom - xThick, yFrom - yThick, xFrom + xThick, yFrom + yThick, heightOffset));
/* 900 */         collisionLines.add(new CollisionLine(wall.getId(), xFrom + xThick, yFrom + yThick, xFrom + xBorder + xThick, yFrom + yBorder + yThick, heightOffset));
/* 901 */         collisionLines.add(new CollisionLine(wall.getId(), xFrom + xBorder - xThick, yFrom + yBorder - yThick, xFrom + xBorder + xThick, yFrom + yBorder + yThick, heightOffset));
/*     */ 
/*     */         
/* 904 */         collisionLines.add(new CollisionLine(wall.getId(), xTo - xBorder - xThick, yTo - yBorder - yThick, xTo - xThick, yTo - yThick, heightOffset));
/* 905 */         collisionLines.add(new CollisionLine(wall.getId(), xTo - xBorder - xThick, yTo - yBorder - yThick, xTo - xBorder + xThick, yTo - yBorder + yThick, heightOffset));
/* 906 */         collisionLines.add(new CollisionLine(wall.getId(), xTo - xBorder + xThick, yTo - yBorder + yThick, xTo + xThick, yTo + yThick, heightOffset));
/* 907 */         collisionLines.add(new CollisionLine(wall.getId(), xTo - xThick, yTo - yThick, xTo + xThick, yTo + yThick, heightOffset));
/*     */       
/*     */       }
/*     */       else
/*     */       {
/* 912 */         collisionLines.add(new CollisionLine(wall.getId(), xFrom, yFrom, xFrom + xBorder, yFrom + yBorder, heightOffset));
/* 913 */         collisionLines.add(new CollisionLine(wall.getId(), xTo - xBorder, yTo - yBorder, xTo, yTo, heightOffset));
/*     */       
/*     */       }
/*     */     
/*     */     }
/* 918 */     else if (collisionWidth > 0.0F) {
/*     */ 
/*     */       
/* 921 */       collisionLines.add(new CollisionLine(wall.getId(), xFrom - xThick, yFrom - yThick, xTo - xThick, yTo - yThick, heightOffset));
/* 922 */       collisionLines.add(new CollisionLine(wall.getId(), xFrom - xThick, yFrom - yThick, xFrom + xThick, yFrom + yThick, heightOffset));
/* 923 */       collisionLines.add(new CollisionLine(wall.getId(), xFrom + xThick, yFrom + yThick, xTo + xThick, yTo + yThick, heightOffset));
/* 924 */       collisionLines.add(new CollisionLine(wall.getId(), xTo - xThick, yTo - yThick, xTo + xThick, yTo + yThick, heightOffset));
/*     */     
/*     */     }
/*     */     else {
/*     */       
/* 929 */       collisionLines.add(new CollisionLine(wall.getId(), xFrom, yFrom, xTo, yTo, heightOffset));
/*     */     } 
/*     */ 
/*     */     
/* 933 */     return collisionLines;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Vector3f getCollisionVector() {
/* 939 */     return new Vector3f();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isOnFloor() {
/* 945 */     return this.onFloor;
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
/*     */   public boolean addStructure(BridgePartData bridgePart) {
/* 957 */     return false;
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
/*     */   public boolean removeStructure(BridgePartData bridgePart) {
/* 969 */     return false;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\collision\simple\CollisionManagerSimple.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */