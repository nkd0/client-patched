/*      */ package com.wurmonline.client.collision.simple3d;
/*      */ 
/*      */ import com.wurmonline.client.collision.CollisionManager;
/*      */ import com.wurmonline.client.game.CaveDataBuffer;
/*      */ import com.wurmonline.client.game.World;
/*      */ import com.wurmonline.client.renderer.backend.Queue;
/*      */ import com.wurmonline.client.renderer.cell.Cell;
/*      */ import com.wurmonline.client.renderer.cell.TreePosition;
/*      */ import com.wurmonline.client.renderer.model.collada.importer.TriangleMesh;
/*      */ import com.wurmonline.client.renderer.structures.BridgePartData;
/*      */ import com.wurmonline.client.renderer.structures.FenceData;
/*      */ import com.wurmonline.client.renderer.structures.FloorData;
/*      */ import com.wurmonline.client.renderer.structures.RoofData;
/*      */ import com.wurmonline.client.renderer.structures.StructureData;
/*      */ import com.wurmonline.client.renderer.structures.WallData;
/*      */ import com.wurmonline.mesh.Tiles;
/*      */ import com.wurmonline.shared.constants.BridgeConstants;
/*      */ import com.wurmonline.shared.constants.StructureConstantsEnum;
/*      */ import com.wurmonline.shared.constants.WallConstants;
/*      */ import java.util.ArrayList;
/*      */ import java.util.HashMap;
/*      */ import java.util.HashSet;
/*      */ import java.util.Iterator;
/*      */ import java.util.List;
/*      */ import java.util.Map;
/*      */ import java.util.Set;
/*      */ import javax.vecmath.Tuple3f;
/*      */ import javax.vecmath.Vector3f;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class CollisionManagerSimple3D
/*      */   implements CollisionManager
/*      */ {
/*   55 */   private Vector3f newPos = new Vector3f();
/*   56 */   private Vector3f oldPos = new Vector3f();
/*   57 */   private Vector3f reqPos = new Vector3f();
/*      */   
/*   59 */   private Vector3f collisionVector = new Vector3f();
/*   60 */   private final int layer = 0;
/*   61 */   private final CollisionRaster3d surfaceCollisionRaster = new CollisionRaster3d();
/*      */   private BoundingSphere3d playerBoundingSphere;
/*   63 */   private final List<Collideable3d> collideables = new ArrayList<>();
/*   64 */   private final CollisionRaster3d caveCollisionRaster = new CollisionRaster3d();
/*      */ 
/*      */   
/*   67 */   private final Map<Integer, CollisionLine3d> northCollisionLines = new HashMap<>();
/*   68 */   private final Map<Integer, CollisionLine3d> westCollisionLines = new HashMap<>();
/*      */ 
/*      */ 
/*      */   
/*      */   private boolean onFloor = false;
/*      */ 
/*      */   
/*      */   private final World world;
/*      */ 
/*      */ 
/*      */   
/*      */   public CollisionManagerSimple3D(World theworld) {
/*   80 */     this.world = theworld;
/*   81 */     this.playerBoundingSphere = new BoundingSphere3d(-1L, 0.3F);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void moveObject(long wurmId, Vector3f requestedPosition) {
/*   92 */     if (wurmId != -1L) {
/*      */       return;
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  101 */     this.oldPos = this.playerBoundingSphere.getPos();
/*  102 */     this.reqPos = requestedPosition;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public CollisionRaster3d getCaveCollisionRaster() {
/*  111 */     return this.caveCollisionRaster;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public CollisionRaster3d getSurfaceCollisionRaster() {
/*  119 */     return this.surfaceCollisionRaster;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void clear() {
/*  125 */     this.surfaceCollisionRaster.clear();
/*  126 */     this.caveCollisionRaster.clear();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Vector3f getObjectPosition(long wurmId) {
/*  132 */     return this.newPos;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void stepSimulation(boolean ignoreCollisions, float terrainHeight) {
/*  150 */     Vector3f offset = checkCollisions(this.reqPos, this.oldPos, this.collideables);
/*  151 */     this.newPos.add((Tuple3f)offset);
/*  152 */     if (offset.z == 0.0F) {
/*  153 */       this.onFloor = true;
/*      */     } else {
/*  155 */       this.onFloor = false;
/*  156 */     }  this.playerBoundingSphere.setPos(this.newPos);
/*      */   }
/*      */ 
/*      */   
/*      */   private Vector3f checkCollisions(Vector3f reqPos, Vector3f oldPos, List<Collideable3d> collideables) {
/*  161 */     List<Collideable3d> candidates = new ArrayList<>();
/*  162 */     BoundingSphere3d testSphere = new BoundingSphere3d(-1L, 0.3F);
/*  163 */     Vector3f localCollisionVector = new Vector3f();
/*  164 */     Vector3f localNewPos = new Vector3f();
/*  165 */     for (Collideable3d c : collideables) {
/*      */       
/*  167 */       testSphere.setPos(reqPos);
/*  168 */       Collideable3d.CollisionResult res = c.intersects(testSphere);
/*  169 */       if (res == Collideable3d.CollisionResult.INTERSECTS) {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  175 */         System.out.println(" checkCollisions: INTERSECTS ");
/*  176 */         candidates.add(c); continue;
/*      */       } 
/*  178 */       if (res == Collideable3d.CollisionResult.INSIDE)
/*      */       {
/*      */ 
/*      */         
/*  182 */         System.out.print(" Freewalk ");
/*      */       }
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  192 */     if (candidates.isEmpty()) {
/*      */       
/*  194 */       this.collisionVector.sub((Tuple3f)reqPos, (Tuple3f)oldPos);
/*  195 */       return this.collisionVector;
/*      */     } 
/*      */     
/*  198 */     System.out.println(candidates.size() + " Candidates");
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  205 */     for (Collideable3d c : candidates)
/*      */     {
/*      */       
/*  208 */       localCollisionVector.add((Tuple3f)c.collide(testSphere, oldPos, reqPos));
/*      */     }
/*  210 */     return localCollisionVector;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void addCollidable(Collideable3d collidable, int tilex, int tiley, int rasterlayer) {
/*  358 */     CollisionRaster3d raster = (rasterlayer == -1) ? getCaveCollisionRaster() : getSurfaceCollisionRaster();
/*  359 */     raster.add(collidable, tilex, tiley);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private void removeCollidable(long wurmId) {
/*  365 */     CollisionRaster3d raster = getSurfaceCollisionRaster();
/*  366 */     raster.remove(wurmId);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean removeStructure(FloorData floor) {
/*  372 */     removeCollidable(floor.getId());
/*  373 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean removeStructure(RoofData roof) {
/*  379 */     removeCollidable(roof.getId());
/*  380 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void addTree(TreePosition tree) {
/*  387 */     float r1 = Math.max(tree.getScaleX(), tree.getScaleY()) * tree.getBaseRadius();
/*  388 */     BoundingSphere3d sphere = new BoundingSphere3d(Tiles.getTileId(tree.getTileX(), tree.getTileY(), 0), r1, true);
/*  389 */     sphere.getPos().set(tree.getX(), tree.getY(), tree.getH() + 0.5F);
/*  390 */     addCollidable(sphere, tree.getTileX(), tree.getTileY(), 0);
/*      */   }
/*      */ 
/*      */   
/*      */   public void removeTree(TreePosition tree) {
/*  395 */     removeCollidable(Tiles.getTileId(tree.getTileX(), tree.getTileY(), 0));
/*      */   }
/*      */ 
/*      */   
/*      */   private List<Collideable3d> getAllAround(int x, int y, int rasterlayer) {
/*  400 */     if (rasterlayer >= 0)
/*  401 */       return getSurfaceCollisionRaster().getAllAround(x, y); 
/*  402 */     return getCaveCollisionRaster().getAllAround(x, y);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean addStructure(WallData wall) {
/*  408 */     List<CollisionBox3d> cs = calculateCollisionBoxes(wall);
/*  409 */     for (CollisionBox3d c : cs)
/*      */     {
/*  411 */       addCollidable(c, wall.getTileX(), wall.getTileY(), wall.getLayer());
/*      */     }
/*  413 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean removeStructure(WallData wall) {
/*  420 */     if (wall == null) {
/*  421 */       return false;
/*      */     }
/*  423 */     removeCollidable(wall.getId());
/*  424 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean addStructure(FloorData floor) {
/*  430 */     List<CollisionBox3d> cs = calculateCollisionBoxes(floor);
/*  431 */     for (CollisionBox3d c : cs)
/*      */     {
/*  433 */       addCollidable(c, floor.getTileX(), floor.getTileY(), floor.getLayer());
/*      */     }
/*  435 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean addStructure(RoofData roof) {
/*  443 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean addStructure(StructureData structure) {
/*  453 */     if (structure instanceof WallData)
/*      */     {
/*      */       
/*  456 */       return addStructure((WallData)structure);
/*      */     }
/*      */     
/*  459 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void removeStructure(StructureData structure) {
/*  465 */     if (structure instanceof WallData)
/*      */     {
/*  467 */       removeStructure((WallData)structure);
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setMayPass(WallData wall, boolean passable) {
/*  475 */     if (passable) {
/*  476 */       removeStructure(wall);
/*      */     } else {
/*  478 */       addStructure(wall);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void setMayPass(FloorData floor, boolean passable) {
/*  484 */     if (passable) {
/*  485 */       removeStructure(floor);
/*      */     } else {
/*  487 */       addStructure(floor);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void setMayPass(BridgePartData bridgePart, boolean passable) {
/*  493 */     if (passable) {
/*  494 */       removeStructure(bridgePart);
/*      */     } else {
/*  496 */       addStructure(bridgePart);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void rigCollidables(float lastX, float lastY, int theLayer, boolean onStartTile, boolean isFlying, int heightOffset, Vector3f newPosition) {
/*  502 */     this.collideables.clear();
/*  503 */     if (theLayer >= 0) {
/*      */       
/*  505 */       this.collideables.addAll(getAllAround((int)Math.floor((lastX / 4.0F)), 
/*  506 */             (int)Math.floor((lastY / 4.0F)), theLayer));
/*  507 */       if (onStartTile) {
/*      */         
/*  509 */         BoundingSphere3d treeOnCurrentTile = null;
/*  510 */         int s = this.collideables.size();
/*  511 */         for (int i = 0; i < s; i++) {
/*      */           
/*  513 */           if (this.collideables.get(i) instanceof BoundingSphere3d) {
/*      */             
/*  515 */             BoundingSphere3d sphere = (BoundingSphere3d)this.collideables.get(i);
/*  516 */             if (Math.floor(((sphere.getPos()).x / 4.0F)) == Math.floor((lastX / 4.0F)) || 
/*  517 */               Math.floor(((sphere.getPos()).y / 4.0F)) == Math.floor((lastY / 4.0F)))
/*      */             {
/*  519 */               treeOnCurrentTile = sphere;
/*      */             }
/*      */           } 
/*      */         } 
/*  523 */         if (treeOnCurrentTile != null)
/*  524 */           this.collideables.remove(treeOnCurrentTile); 
/*      */       } 
/*  526 */       if (isFlying) {
/*      */         
/*  528 */         Iterator<Collideable3d> it = this.collideables.iterator();
/*  529 */         while (it.hasNext())
/*      */         {
/*  531 */           Collideable3d collide = it.next();
/*  532 */           if (collide instanceof BoundingSphere3d)
/*      */           {
/*  534 */             if (((BoundingSphere3d)collide).canDevPass())
/*      */             {
/*  536 */               it.remove();
/*      */             }
/*      */           }
/*      */         }
/*      */       
/*      */       } 
/*      */     } else {
/*      */       
/*  544 */       int playerTileX = this.world.getPlayerCurrentTileX();
/*  545 */       int playerTileY = this.world.getPlayerCurrentTileY();
/*      */       
/*  547 */       addWallsAroundCaveExit(lastX, lastY, playerTileX, playerTileY);
/*  548 */       int s = this.collideables.size();
/*  549 */       for (int i = 0; i < s; i++) {
/*      */         
/*  551 */         if (this.collideables.get(i) instanceof CollisionLine3d) {
/*      */           
/*  553 */           CollisionLine3d line = (CollisionLine3d)this.collideables.get(i);
/*  554 */           this.collideables.add(line.getSphere0());
/*  555 */           this.collideables.add(line.getSphere1());
/*      */         } 
/*      */       } 
/*  558 */       List<Collideable3d> caveCollisions = getAllAround(
/*  559 */           (int)Math.floor((lastX / 4.0F)), (int)Math.floor((lastY / 4.0F)), theLayer);
/*      */ 
/*      */       
/*  562 */       this.collideables.addAll(caveCollisions);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void addWallsAroundCaveExit(float xPosUsed, float yPosUsed, int playerTileX, int playerTileY) {
/*  576 */     Set<Cell> cells = new HashSet<>(4);
/*  577 */     for (int xOff = -8; xOff < 9; xOff += 8) {
/*      */       
/*  579 */       for (int yOff = -8; yOff < 9; yOff += 8)
/*      */       {
/*  581 */         cells.add(this.world.getCellRenderer().findCell(xPosUsed + xOff, yPosUsed + yOff, 0));
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private boolean near(float a, float b, float delta) {
/*  598 */     return (a <= b + delta && a + delta >= b);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setPlayerSize(float newSize) {
/*  605 */     this.playerBoundingSphere = new BoundingSphere3d(-1L, newSize);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean addMesh(long wurmId, TriangleMesh[] mesh) {
/*  611 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void removeMesh(long wurmId) {}
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void removeCaveLines() {
/*  623 */     for (CollisionLine3d line : this.northCollisionLines.values())
/*      */     {
/*  625 */       this.caveCollisionRaster.remove(line, (int)(line.getV0()).x / 4, 
/*  626 */           (int)(line.getV0()).y / 4);
/*      */     }
/*  628 */     for (CollisionLine3d line : this.westCollisionLines.values())
/*      */     {
/*  630 */       this.caveCollisionRaster.remove(line, (int)(line.getV0()).x / 4, 
/*  631 */           (int)(line.getV0()).y / 4);
/*      */     }
/*      */     
/*  634 */     this.northCollisionLines.clear();
/*  635 */     this.westCollisionLines.clear();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void addOrRemoveCaveWall(CaveDataBuffer b, int x, int y) {
/*  644 */     Integer key = Integer.valueOf(this.world.getCaveBuffer().getOffset(x, y));
/*  645 */     CollisionLine3d northline = this.northCollisionLines.get(key);
/*  646 */     CollisionLine3d westline = this.westCollisionLines.get(key);
/*  647 */     long wurmId = Tiles.getTileId(x, y, 0);
/*      */     
/*  649 */     if (b.shouldHaveNorthWall(x, y) && northline == null) {
/*      */       
/*  651 */       northline = new CollisionLine3d(wurmId, (x * 4), (y * 4), ((x + 1) * 4), (y * 4));
/*      */       
/*  653 */       this.northCollisionLines.put(key, northline);
/*  654 */       this.caveCollisionRaster.add(northline, x, y);
/*      */     }
/*  656 */     else if (!b.shouldHaveNorthWall(x, y) && northline != null) {
/*      */       
/*  658 */       this.caveCollisionRaster.remove(northline, (int)(northline.getV0()).x / 4, 
/*  659 */           (int)(northline.getV0()).y / 4);
/*  660 */       this.northCollisionLines.remove(key);
/*      */     } 
/*      */ 
/*      */     
/*  664 */     if (b.shouldHaveWestWall(x, y) && westline == null) {
/*      */       
/*  666 */       westline = new CollisionLine3d(wurmId, (x * 4), (y * 4), (x * 4), ((y + 1) * 4));
/*      */       
/*  668 */       this.westCollisionLines.put(key, westline);
/*  669 */       this.caveCollisionRaster.add(westline, x, y);
/*      */     }
/*  671 */     else if (!b.shouldHaveWestWall(x, y) && westline != null) {
/*      */       
/*  673 */       this.caveCollisionRaster.remove(westline, (int)(westline.getV0()).x / 4, 
/*  674 */           (int)(westline.getV0()).y / 4);
/*  675 */       this.westCollisionLines.remove(key);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void addCaveCeiling(CaveDataBuffer cave, int x, int y) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void removeCaveCeiling(CaveDataBuffer cave, int x, int y) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void renderDebug(Queue queue, int height, int width) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void drawText(Vector3f at, String text) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void drawLine(Vector3f from, Vector3f to) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void drawSphere(float radius) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void drawPoint(Vector3f point, float radius) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void drawBox(Vector3f max) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static List<CollisionBox3d> calculateCollisionBoxes(FenceData fence) {
/*  897 */     int dir = fence.getDir();
/*  898 */     int heightOffset = fence.getRealHeight();
/*      */     
/*  900 */     StructureConstantsEnum type = fence.getType();
/*      */     
/*  902 */     float wallThickness = WallConstants.getCollisionThickness(type);
/*  903 */     float wallHeight = WallConstants.getCollisionHeight(type);
/*  904 */     float wallWidth = 4.0F;
/*  905 */     int xTile = fence.getTileX();
/*  906 */     int yTile = fence.getTileY();
/*  907 */     float xFrom = (xTile * 4);
/*  908 */     float yFrom = (yTile * 4);
/*  909 */     List<CollisionBox3d> collisionLines = new ArrayList<>();
/*      */     
/*  911 */     if (!WallConstants.isBlocking(type))
/*      */     {
/*  913 */       return collisionLines;
/*      */     }
/*      */     
/*  916 */     Vector3f min = new Vector3f(xFrom, yFrom, fence.getHPos());
/*  917 */     Vector3f max = new Vector3f(xFrom, yFrom, fence.getHPos() + wallHeight);
/*      */     
/*  919 */     if (dir == 0) {
/*      */ 
/*      */       
/*  922 */       max.x += 4.0F;
/*  923 */       max.y += wallThickness / 2.0F;
/*  924 */       min.y -= wallThickness / 2.0F;
/*      */     
/*      */     }
/*      */     else {
/*      */       
/*  929 */       max.x += wallThickness;
/*  930 */       min.x -= wallThickness;
/*  931 */       max.y += 4.0F;
/*      */     } 
/*  933 */     collisionLines.add(new CollisionBox3d(fence.getId(), min, max));
/*      */     
/*  935 */     return collisionLines;
/*      */   }
/*      */ 
/*      */   
/*      */   public static List<CollisionBox3d> calculateCollisionBoxes(FloorData floor) {
/*  940 */     List<CollisionBox3d> collisionBoxes = new ArrayList<>();
/*  941 */     int wTile = 4;
/*  942 */     float xTile = (floor.getTileX() * 4);
/*  943 */     float yTile = (floor.getTileY() * 4);
/*      */     
/*  945 */     if (!floor.isCompleted()) {
/*      */ 
/*      */ 
/*      */       
/*  949 */       float hAbove = 0.25F;
/*  950 */       float hMin = floor.getHPos() - 0.5F - hAbove;
/*  951 */       float hMax = floor.getHPos() + hAbove;
/*      */       
/*  953 */       Vector3f min = new Vector3f(xTile + 1.0F, yTile, hMin);
/*  954 */       Vector3f max = new Vector3f(xTile + 1.5F, yTile + 4.0F, hMax);
/*  955 */       collisionBoxes.add(new CollisionBox3d(floor.getId(), min, max));
/*      */       
/*  957 */       Vector3f min2 = new Vector3f(xTile + 2.5F, yTile, hMin);
/*  958 */       Vector3f max2 = new Vector3f(xTile + 3.0F, yTile + 4.0F, hMax);
/*  959 */       collisionBoxes.add(new CollisionBox3d(floor.getId(), min2, max2));
/*      */     
/*      */     }
/*      */     else {
/*      */       
/*  964 */       Vector3f min = new Vector3f(xTile, yTile, floor.getHPos());
/*  965 */       Vector3f max = new Vector3f(xTile + 4.0F, yTile + 4.0F, floor.getHPos() + 0.25F);
/*  966 */       collisionBoxes.add(new CollisionBox3d(floor.getId(), min, max));
/*      */     } 
/*  968 */     return collisionBoxes;
/*      */   }
/*      */ 
/*      */   
/*      */   public static List<CollisionBox3d> calculateCollisionBoxes(BridgePartData bridgePart) {
/*  973 */     List<CollisionBox3d> collisionBoxes = new ArrayList<>();
/*  974 */     int wTile = 4;
/*  975 */     float xTile = (bridgePart.getTileX() * 4);
/*  976 */     float yTile = (bridgePart.getTileY() * 4);
/*      */     
/*  978 */     if (bridgePart.isCompleted()) {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  985 */       float wallHeight = (bridgePart.getMaterial() == BridgeConstants.BridgeMaterial.WOOD) ? 1.0F : ((bridgePart.getMaterial() == BridgeConstants.BridgeMaterial.ROPE) ? 1.1F : 1.2F);
/*      */       
/*  987 */       float wallWidth = (bridgePart.getMaterial() == BridgeConstants.BridgeMaterial.WOOD) ? 0.125F : ((bridgePart.getMaterial() == BridgeConstants.BridgeMaterial.ROPE) ? 0.0625F : 0.25F);
/*      */ 
/*      */       
/*  990 */       if (bridgePart.getType().isSupportType()) {
/*      */ 
/*      */         
/*  993 */         Vector3f vector3f1 = new Vector3f(xTile, yTile, bridgePart.getLowestCorner());
/*  994 */         Vector3f vector3f2 = new Vector3f(xTile + 4.0F, yTile + 4.0F, bridgePart.getMaxCollisionHeight());
/*  995 */         collisionBoxes.add(new CollisionBox3d(bridgePart.getId(), vector3f1, vector3f2));
/*      */       } 
/*  997 */       if (bridgePart.getType().isLeft() || (bridgePart
/*  998 */         .getType().isSide() && (bridgePart.getDir() == 0 || bridgePart.getDir() == 2))) {
/*      */ 
/*      */         
/* 1001 */         float xFrom = xTile;
/* 1002 */         float yFrom = yTile;
/* 1003 */         float xTo = xTile;
/* 1004 */         float yTo = yTile;
/*      */         
/* 1006 */         if (bridgePart.getDir() == 0) {
/*      */           
/* 1008 */           xTo = xTile + wallWidth;
/* 1009 */           yTo = yTile + 4.0F;
/*      */         }
/* 1011 */         else if (bridgePart.getDir() == 2) {
/*      */           
/* 1013 */           yTo = yTile + 4.0F;
/* 1014 */           yFrom = yTo - wallWidth;
/* 1015 */           xTo = xTile + 4.0F;
/*      */         }
/* 1017 */         else if (bridgePart.getDir() == 4) {
/*      */           
/* 1019 */           xTo = xTile + 4.0F;
/* 1020 */           xFrom = xTo - wallWidth;
/* 1021 */           yTo = yTile + 4.0F;
/*      */         }
/*      */         else {
/*      */           
/* 1025 */           xTo = xTile + 4.0F;
/* 1026 */           yTo = yTile + wallWidth;
/*      */         } 
/*      */         
/* 1029 */         Vector3f vector3f1 = new Vector3f(xFrom, yFrom, bridgePart.getHPos());
/* 1030 */         Vector3f vector3f2 = new Vector3f(xTo, yTo, bridgePart.getHPos() + wallHeight);
/* 1031 */         collisionBoxes.add(new CollisionBox3d(bridgePart.getId(), vector3f1, vector3f2));
/*      */       } 
/* 1033 */       if (bridgePart.getType().isRight() || (bridgePart
/* 1034 */         .getType().isSide() && (bridgePart.getDir() == 4 || bridgePart.getDir() == 6))) {
/*      */ 
/*      */         
/* 1037 */         float xFrom = xTile;
/* 1038 */         float yFrom = yTile;
/* 1039 */         float xTo = xTile;
/* 1040 */         float yTo = yTile;
/*      */         
/* 1042 */         if (bridgePart.getDir() == 0) {
/*      */           
/* 1044 */           xTo = xTile + wallWidth;
/* 1045 */           yTo = yTile + 4.0F;
/*      */         }
/* 1047 */         else if (bridgePart.getDir() == 6) {
/*      */           
/* 1049 */           xTo = xTile + 4.0F;
/* 1050 */           yTo = yTile + wallWidth;
/*      */         }
/* 1052 */         else if (bridgePart.getDir() == 4) {
/*      */           
/* 1054 */           xTo = xTile + 4.0F;
/* 1055 */           xFrom = xTo - wallWidth;
/* 1056 */           yTo = yTile + 4.0F;
/*      */         }
/*      */         else {
/*      */           
/* 1060 */           yTo = yTile + 4.0F;
/* 1061 */           yFrom = yTo - wallWidth;
/* 1062 */           xTo = xTile + 4.0F;
/*      */         } 
/*      */         
/* 1065 */         Vector3f vector3f1 = new Vector3f(xFrom, yFrom, bridgePart.getHPos());
/* 1066 */         Vector3f vector3f2 = new Vector3f(xTo, yTo, bridgePart.getHPos() + wallHeight);
/* 1067 */         collisionBoxes.add(new CollisionBox3d(bridgePart.getId(), vector3f1, vector3f2));
/*      */       } 
/*      */       
/* 1070 */       Vector3f min = new Vector3f(xTile, yTile, bridgePart.getHPos() - 0.25F);
/* 1071 */       Vector3f max = new Vector3f(xTile + 4.0F, yTile + 4.0F, bridgePart.getHPos());
/* 1072 */       collisionBoxes.add(new CollisionBox3d(bridgePart.getId(), min, max));
/*      */     } 
/* 1074 */     return collisionBoxes;
/*      */   }
/*      */ 
/*      */   
/*      */   public static List<CollisionBox3d> calculateCollisionBoxes(WallData wall) {
/* 1079 */     int dir = wall.getDir();
/* 1080 */     boolean mayPass = wall.getMayPass();
/* 1081 */     StructureConstantsEnum type = wall.getType();
/*      */     
/* 1083 */     float wallThickness = WallConstants.getCollisionThickness(type) * 1.5F;
/* 1084 */     float wallHeight = WallConstants.getCollisionHeight(type);
/* 1085 */     float wallWidth = 4.2F;
/* 1086 */     int xTile = wall.getTileX();
/* 1087 */     int yTile = wall.getTileY();
/*      */     
/* 1089 */     float xFrom = (xTile * 4);
/* 1090 */     float yFrom = (yTile * 4);
/*      */     
/* 1092 */     List<CollisionBox3d> collisionLines = new ArrayList<>();
/*      */     
/* 1094 */     if (!WallConstants.isBlocking(type))
/*      */     {
/* 1096 */       return collisionLines;
/*      */     }
/*      */ 
/*      */     
/* 1100 */     Vector3f min = new Vector3f(xFrom, yFrom, wall.getHPos());
/* 1101 */     Vector3f max = new Vector3f(xFrom, yFrom, wall.getHPos() + wallHeight);
/*      */     
/* 1103 */     if (dir == 0) {
/*      */ 
/*      */       
/* 1106 */       max.x += 4.2F;
/* 1107 */       min.x -= 0.1F;
/* 1108 */       max.y += wallThickness;
/*      */     
/*      */     }
/*      */     else {
/*      */       
/* 1113 */       max.x += wallThickness;
/* 1114 */       max.y += 4.2F;
/* 1115 */       min.y -= 0.1F;
/*      */     } 
/* 1117 */     collisionLines.add(new CollisionBox3d(wall.getId(), min, max));
/*      */     
/* 1119 */     return collisionLines;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean addStructure(FenceData fence) {
/* 1126 */     List<CollisionBox3d> cs = calculateCollisionBoxes(fence);
/* 1127 */     for (CollisionBox3d c : cs)
/*      */     {
/* 1129 */       addCollidable(c, fence.getTileX(), fence.getTileY(), fence.getLayer());
/*      */     }
/* 1131 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean removeStructure(FenceData fence) {
/* 1137 */     removeCollidable(fence.getId());
/* 1138 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void setMayPass(FenceData fence, boolean passable) {
/* 1144 */     if (passable) {
/* 1145 */       removeCollidable(fence.getId());
/*      */     } else {
/* 1147 */       addStructure(fence);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public Vector3f getCollisionVector() {
/* 1153 */     return this.collisionVector;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isOnFloor() {
/* 1159 */     return this.onFloor;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean addStructure(BridgePartData bridgePart) {
/* 1171 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean removeStructure(BridgePartData bridgePart) {
/* 1183 */     return false;
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\collision\simple3d\CollisionManagerSimple3D.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */