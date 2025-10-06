/*      */ package com.wurmonline.client.collision.advanced;
/*      */ 
/*      */ import com.wurmonline.client.collision.CollisionManager;
/*      */ import com.wurmonline.client.game.CaveDataBuffer;
/*      */ import com.wurmonline.client.game.World;
/*      */ import com.wurmonline.client.renderer.Matrix;
/*      */ import com.wurmonline.client.renderer.backend.Primitive;
/*      */ import com.wurmonline.client.renderer.backend.Queue;
/*      */ import com.wurmonline.client.renderer.backend.RenderState;
/*      */ import com.wurmonline.client.renderer.backend.VertexBuffer;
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
/*      */ import com.wurmonline.shared.constants.StructureConstants;
/*      */ import com.wurmonline.shared.constants.WallConstants;
/*      */ import java.nio.FloatBuffer;
/*      */ import javax.vecmath.Matrix4f;
/*      */ import javax.vecmath.Point3f;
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
/*      */ public class CollisionManagerAdvanced
/*      */   implements CollisionManager
/*      */ {
/*      */   private static final int NORTH = 0;
/*      */   private static final int EAST = 2;
/*      */   private static final int SOUTH = 4;
/*      */   private static final int WEST = 6;
/*      */   private World world;
/*   48 */   private final CollisionView collisionView = new CollisionView();
/*      */   
/*   50 */   private final Vector3f curPos = new Vector3f();
/*   51 */   private final Vector3f reqPos = new Vector3f();
/*      */   
/*      */   private Shape bodyShape;
/*      */   private Shape bodyShape2;
/*      */   private float bodyOffset;
/*      */   private Sphere heightTestShape;
/*      */   private boolean onFloor = false;
/*   58 */   private long lastBridgeId = -10L;
/*      */   
/*      */   long counter;
/*      */   
/*      */   boolean justPrinted = false;
/*      */   
/*      */   boolean falling = false;
/*   65 */   String lastS = "";
/*      */   
/*      */   boolean lastBlocked = false;
/*      */   
/*      */   public CollisionManagerAdvanced(World world) {
/*   70 */     this.world = world;
/*      */     
/*   72 */     this.bodyShape = Capsule.createY(1.0F, 0.25F, 0);
/*   73 */     this.bodyShape2 = Capsule.createY(1.0F, 0.23F, 0);
/*   74 */     this.bodyOffset = 1.0F;
/*   75 */     this.heightTestShape = new Sphere(0.25F, 0);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void rigCollidables(float xPosUsed, float yPosUsed, int layer, boolean onStartTile, boolean isFlying, int heightOffset, Vector3f newPosition) {
/*   82 */     this.collisionView.updatePosition((int)Math.floor((xPosUsed / 4.0F)), 
/*   83 */         (int)Math.floor((yPosUsed / 4.0F)));
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void moveObject(long wurmId, Vector3f pos) {
/*   89 */     this.reqPos.set((Tuple3f)pos);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void stepSimulation(boolean ignoreCollisions, float terrainHeight) {
/*   95 */     this.onFloor = false;
/*      */     
/*   97 */     if (ignoreCollisions) {
/*      */       
/*   99 */       this.curPos.set((Tuple3f)this.reqPos);
/*      */       
/*      */       return;
/*      */     } 
/*  103 */     Transform tr = new Transform();
/*  104 */     Vector3f vec = new Vector3f();
/*  105 */     Vector3f velocity = new Vector3f();
/*  106 */     CollisionResult result = new CollisionResult();
/*      */ 
/*      */     
/*  109 */     vec.sub((Tuple3f)this.reqPos, (Tuple3f)this.curPos);
/*  110 */     if (vec.length() > 2.0F) {
/*  111 */       this.curPos.set((Tuple3f)this.reqPos);
/*      */     }
/*      */     
/*  114 */     if (this.world.getPlayer().getOffZ() > 0.0F) {
/*      */       
/*  116 */       this.bodyOffset = 0.0F;
/*      */     }
/*      */     else {
/*      */       
/*  120 */       this.bodyOffset = 1.0F;
/*      */     } 
/*      */     
/*  123 */     this.bodyShape.setLayer(this.world.getPlayerLayer());
/*  124 */     this.bodyShape2.setLayer(this.world.getPlayerLayer());
/*  125 */     this.heightTestShape.setLayer(this.world.getPlayerLayer());
/*      */     
/*  127 */     tr.setIdentity();
/*  128 */     tr.origin.set(this.curPos.x, this.curPos.z + this.bodyOffset, this.curPos.y);
/*      */     
/*  130 */     velocity.set(this.reqPos.x - this.curPos.x, this.reqPos.z - this.curPos.z, this.reqPos.y - this.curPos.y);
/*  131 */     float sideWaysBlockOffz = -10000.0F;
/*  132 */     float dist = 0.0F;
/*  133 */     if (velocity.lengthSquared() > 1.0E-6F) {
/*      */ 
/*      */ 
/*      */       
/*  137 */       dist = this.collisionView.calcImpact(this.bodyShape, tr, velocity, result, null, -0.06F / velocity.length(), false);
/*      */       
/*  139 */       if (dist < 1.0F)
/*      */       {
/*      */         
/*  142 */         for (CollisionObject obj : result.getCollisionSet()) {
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*  147 */           if (obj.getData() instanceof StructureData)
/*      */           {
/*  149 */             if (obj.getData() instanceof WallData)
/*      */             {
/*  151 */               if (this.world.getPlayer().getHOffset() == ((WallData)obj.getData()).getHeightOffset())
/*  152 */                 sideWaysBlockOffz = ((WallData)obj.getData()).getHeightOffset(); 
/*      */             }
/*      */           }
/*  155 */           this.curPos.x += dist * velocity.x;
/*  156 */           this.curPos.y += dist * velocity.z;
/*  157 */           this.curPos.z += dist * velocity.y;
/*      */           
/*  159 */           if (result.normal.lengthSquared() > 0.01F) {
/*      */             
/*  161 */             velocity.scale(1.0F - dist, (Tuple3f)velocity);
/*  162 */             vec.scale(-velocity.dot(result.normal), (Tuple3f)result.normal);
/*  163 */             velocity.add((Tuple3f)vec);
/*      */             
/*  165 */             if (velocity.lengthSquared() > 1.0E-6F) {
/*      */               
/*  167 */               tr.setIdentity();
/*  168 */               tr.origin.set(this.reqPos.x, this.reqPos.z + this.bodyOffset, this.reqPos.y);
/*      */ 
/*      */               
/*  171 */               dist = this.collisionView.calcImpact(this.bodyShape2, tr, velocity, null, null, -0.06F / velocity.length(), true);
/*      */ 
/*      */               
/*  174 */               boolean doNormalMove = true;
/*      */ 
/*      */               
/*  177 */               float nextHeightMove = this.reqPos.z + dist * velocity.y;
/*  178 */               if (nextHeightMove < terrainHeight && Math.abs(nextHeightMove - terrainHeight) > 1.0E-4F)
/*      */               {
/*  180 */                 if (obj.getData() instanceof BridgePartData) {
/*      */                   
/*  182 */                   BridgePartData bridgePart = (BridgePartData)obj.getData();
/*      */ 
/*      */                   
/*  185 */                   if (bridgePart.getDir() == 0 || bridgePart.getDir() == 4) {
/*      */                     
/*  187 */                     doNormalMove = false;
/*  188 */                     this.reqPos.x += dist * velocity.x;
/*  189 */                     this.reqPos.z = terrainHeight;
/*      */                   
/*      */                   }
/*  192 */                   else if (bridgePart.getDir() == 6 || bridgePart.getDir() == 2) {
/*      */ 
/*      */ 
/*      */                     
/*  196 */                     doNormalMove = false;
/*  197 */                     this.reqPos.y += dist * velocity.z;
/*  198 */                     this.reqPos.z = terrainHeight;
/*      */                   } 
/*      */                 } 
/*      */               }
/*      */               
/*  203 */               if (doNormalMove) {
/*      */                 
/*  205 */                 this.reqPos.x += dist * velocity.x;
/*  206 */                 this.reqPos.y += dist * velocity.z;
/*  207 */                 this.reqPos.z += dist * velocity.y;
/*      */               } 
/*      */ 
/*      */ 
/*      */ 
/*      */               
/*  213 */               tr.setIdentity();
/*  214 */               tr.origin.set(this.reqPos.x, this.reqPos.z + this.bodyOffset, this.reqPos.y);
/*      */               
/*  216 */               velocity.scale(1.0F - dist, (Tuple3f)velocity);
/*  217 */               vec.scale(-velocity.dot(result.normal), (Tuple3f)result.normal);
/*  218 */               velocity.add((Tuple3f)vec);
/*      */ 
/*      */               
/*  221 */               float dist2 = this.collisionView.calcImpact(this.bodyShape2, tr, velocity, null, null, -0.06F / velocity
/*  222 */                   .length(), true);
/*  223 */               if (dist2 >= dist) {
/*      */                 continue;
/*      */               }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */               
/*  232 */               this.reqPos.set((Tuple3f)this.curPos);
/*      */             } 
/*      */           } 
/*      */         } 
/*      */       }
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/*  241 */     float heightAbove = 0.25F + this.heightTestShape.getRadius();
/*  242 */     float checkHeight = (this.world.getPlayer().getCarrierCreature() == null) ? 2.8F : 5.0F;
/*  243 */     tr.setIdentity();
/*  244 */     tr.origin.set(this.reqPos.x, this.curPos.z + heightAbove, this.reqPos.y);
/*      */     
/*  246 */     boolean print = false;
/*      */ 
/*      */     
/*  249 */     if (this.world.getPlayer().getHOffset() > 0.0F)
/*      */     {
/*  251 */       heightAbove += this.world.getPlayer().getHOffset();
/*      */     }
/*      */     
/*  254 */     this.justPrinted = false;
/*      */ 
/*      */     
/*  257 */     velocity.set(0.0F, -checkHeight, 0.0F);
/*      */     
/*  259 */     float minLimit = -0.1F / checkHeight;
/*      */ 
/*      */     
/*  262 */     dist = this.collisionView.calcImpact(this.heightTestShape, tr, velocity, result, null, minLimit, false);
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  267 */     boolean belowWall = false;
/*  268 */     if (dist < 1.0F) {
/*      */       
/*  270 */       this.lastBlocked = true;
/*  271 */       float height = dist * checkHeight;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  277 */       for (CollisionObject obj : result.getCollisionSet()) {
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  282 */         if (obj.getData() instanceof StructureData) {
/*      */           
/*  284 */           if (obj.getData() instanceof WallData)
/*      */           {
/*  286 */             if (((WallData)obj.getData()).getHeightOffset() < sideWaysBlockOffz)
/*      */             {
/*  288 */               belowWall = true;
/*      */             }
/*      */           }
/*  291 */           if (obj.getData() instanceof FloorData) {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*  302 */             if (this.world.getPlayer().getCarrierCreature() != null) {
/*      */               
/*  304 */               if (Math.abs(((FloorData)obj.getData()).getHPos() - this.world
/*  305 */                   .getPlayer().getCarrierCreature().getHPos()) < 1.0F) {
/*  306 */                 this.onFloor = true;
/*      */               
/*      */               }
/*      */             
/*      */             }
/*  311 */             else if (Math.abs(((FloorData)obj.getData()).getHPos() + 0.25F - this.world.getPlayer().getPos().getH()) < 0.01D) {
/*  312 */               this.onFloor = true;
/*      */ 
/*      */             
/*      */             }
/*      */ 
/*      */           
/*      */           }
/*  319 */           else if (obj.getData() instanceof BridgePartData) {
/*      */ 
/*      */ 
/*      */             
/*  323 */             if (this.world.getPlayer().getCarrierCreature() != null)
/*      */             {
/*  325 */               this.onFloor = true;
/*      */             }
/*      */           } 
/*      */         } 
/*      */ 
/*      */         
/*  331 */         if (height < heightAbove && this.reqPos.z - this.curPos.z < 0.25F) {
/*      */           
/*  333 */           this.reqPos.z = this.curPos.z + heightAbove - height - this.heightTestShape.getRadius() - 1.0E-4F;
/*      */ 
/*      */           
/*  336 */           if (this.reqPos.z < terrainHeight)
/*      */           {
/*  338 */             this.reqPos.z = terrainHeight;
/*      */           }
/*  340 */           this.onFloor = true;
/*      */         } 
/*      */       } 
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  355 */     if (this.world.getServerConnection() != null) {
/*      */       
/*  357 */       int oldHOffset = this.world.getPlayer().getGroundOffset();
/*  358 */       int hoffSet = 0;
/*  359 */       long bridgeId = -10L;
/*  360 */       float bridgeHeight = -10.0F;
/*      */       
/*  362 */       for (CollisionObject obj : result.getCollisionSet()) {
/*      */         
/*  364 */         if (this.onFloor && obj.getData() instanceof FloorData) {
/*      */           
/*  366 */           FloorData floor = (FloorData)obj.getData();
/*      */           
/*  368 */           if (floor.getType().isStair())
/*      */           {
/*  370 */             hoffSet = floor.getHeightOffset();
/*  371 */             hoffSet = (int)(hoffSet - (floor.getHPos() - this.curPos.z - 0.1F) * 10.0F);
/*      */           
/*      */           }
/*      */           else
/*      */           {
/*      */             
/*  377 */             hoffSet = floor.getHeightOffset();
/*      */ 
/*      */ 
/*      */           
/*      */           }
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*      */         }
/*  387 */         else if (this.onFloor && obj.getData() instanceof WallData) {
/*      */           
/*  389 */           WallData wall = (WallData)obj.getData();
/*  390 */           if (wall.getHeightOffset() + 30 <= oldHOffset)
/*      */           {
/*  392 */             hoffSet = wall.getHeightOffset() + 30;
/*      */           }
/*      */         }
/*  395 */         else if (this.onFloor) {
/*      */ 
/*      */           
/*  398 */           hoffSet = -1;
/*      */         } 
/*      */ 
/*      */         
/*  402 */         if (obj.getData() instanceof FloorData) {
/*      */           
/*  404 */           FloorData floor = (FloorData)obj.getData();
/*      */           
/*  406 */           if (floor.getType().isStair())
/*      */           {
/*  408 */             if (this.world.getPlayer().getCarrierCreature() != null) {
/*      */               
/*  410 */               hoffSet = oldHOffset;
/*  411 */               this.reqPos.set((Tuple3f)this.curPos);
/*      */             } 
/*      */           }
/*      */         } 
/*      */       } 
/*      */       
/*  417 */       for (CollisionObject obj : result.getCollisionSet()) {
/*      */         
/*  419 */         if (this.onFloor && obj.getData() instanceof BridgePartData) {
/*      */           
/*  421 */           BridgePartData bridgePart = (BridgePartData)obj.getData();
/*  422 */           bridgeId = bridgePart.getBridgeId();
/*  423 */           hoffSet = 0;
/*  424 */           bridgeHeight = bridgePart.getHPos();
/*      */         } 
/*      */       } 
/*      */ 
/*      */       
/*  429 */       if (oldHOffset - hoffSet > 10)
/*      */       {
/*  431 */         if (this.world.getPlayer().getCarrierCreature() != null)
/*      */         {
/*      */           
/*  434 */           if (bridgeId > 0L && this.lastBridgeId != bridgeId && this.curPos.z - this.world.getPlayer().getOffZ() - bridgeHeight > 3.0F) {
/*      */             
/*  436 */             this.reqPos.set((Tuple3f)this.curPos);
/*  437 */             hoffSet = oldHOffset;
/*  438 */             bridgeId = -10L;
/*      */           
/*      */           }
/*  441 */           else if (bridgeId <= 0L || (bridgeId > 0L && this.lastBridgeId != bridgeId)) {
/*      */ 
/*      */             
/*  444 */             if (bridgeId <= 0L)
/*      */             {
/*  446 */               hoffSet = oldHOffset;
/*      */             }
/*      */             
/*  449 */             this.reqPos.set((Tuple3f)this.curPos);
/*      */           } 
/*      */         }
/*      */       }
/*      */       
/*  454 */       this.world.getPlayer().setOnFloorOverride(this.onFloor);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  467 */       if (hoffSet != 0 && this.reqPos.z > terrainHeight && Math.abs(this.reqPos.z - terrainHeight) > 0.001F && !this.onFloor) {
/*      */         
/*  469 */         this.world.getPlayer().setFalling(true);
/*  470 */         this.falling = true;
/*      */ 
/*      */       
/*      */       }
/*  474 */       else if (this.falling) {
/*      */         
/*  476 */         boolean skip = false;
/*  477 */         for (CollisionObject obj : result.getCollisionSet()) {
/*      */           
/*  479 */           if (obj != null && obj.getData() instanceof WallData)
/*      */           {
/*  481 */             if ((result.normal.x == 0.0F && result.normal.z != 0.0F && result.normal.y != 0.0F) || (result.normal.x != 0.0F && result.normal.z == 0.0F && result.normal.y != 0.0F))
/*      */             {
/*      */               
/*  484 */               skip = true;
/*      */             }
/*      */           }
/*      */         } 
/*      */         
/*  489 */         if (!skip) {
/*      */           
/*  491 */           this.world.getPlayer().setFalling(false);
/*  492 */           this.falling = false;
/*      */         } 
/*      */       } 
/*      */ 
/*      */ 
/*      */       
/*  498 */       if (hoffSet >= 0 && hoffSet != oldHOffset)
/*      */       {
/*  500 */         this.world.getPlayer().setGroundOffset(hoffSet, true, true);
/*      */       }
/*      */ 
/*      */ 
/*      */       
/*  505 */       if (bridgeId != this.lastBridgeId) {
/*      */         
/*  507 */         this.world.getPlayer().setBridgeId(bridgeId);
/*  508 */         this.lastBridgeId = bridgeId;
/*      */       } 
/*      */     } 
/*      */     
/*  512 */     this.curPos.set((Tuple3f)this.reqPos);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void clear() {
/*  518 */     this.collisionView.clear();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Vector3f getObjectPosition(long wurmId) {
/*  524 */     return this.curPos;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void removeTree(TreePosition tree) {
/*  530 */     long treeId = Tiles.getTileId(tree.getTileX(), tree.getTileY(), 0);
/*  531 */     this.collisionView.remove(treeId);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean addStructure(WallData wall) {
/*  537 */     int wTile = 4;
/*  538 */     float eTile = 0.25F;
/*  539 */     int floorX = wall.getTileX();
/*  540 */     int floorY = wall.getTileY();
/*  541 */     float thick = wall.getCollisionThickness();
/*  542 */     float halfThick = thick / 2.0F;
/*      */     
/*  544 */     Matrix4f slopeMat = wall.getSlopeMatrix();
/*      */     
/*  546 */     if (wall.isComplete()) {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  552 */       float xFrom = 0.0F;
/*  553 */       float yFrom = 0.0F;
/*  554 */       float xTo = 0.0F;
/*  555 */       float yTo = 0.0F;
/*      */ 
/*      */       
/*  558 */       if (wall.getTileY() == wall.getTileYEnd()) {
/*      */         
/*  560 */         xFrom = -0.25F;
/*  561 */         yFrom = 0.0F - halfThick;
/*  562 */         xTo = 4.25F;
/*  563 */         yTo = halfThick;
/*      */       }
/*      */       else {
/*      */         
/*  567 */         xFrom = 0.0F - halfThick;
/*  568 */         yFrom = -0.25F;
/*  569 */         xTo = halfThick;
/*  570 */         yTo = 4.25F;
/*      */       } 
/*      */       
/*  573 */       Point3f min = new Point3f(xFrom, 0.0F, yFrom);
/*  574 */       Point3f max = new Point3f(xTo, wall.getCollisionHeight(), yTo);
/*  575 */       addBox((StructureData)wall, min, max, slopeMat, floorX, floorY, wall.getLayer());
/*      */     } 
/*  577 */     return true;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean addPassebleDoor(WallData wall) {
/*  582 */     int wTile = 4;
/*      */     
/*  584 */     int floorX = wall.getTileX();
/*  585 */     int floorY = wall.getTileY();
/*  586 */     float thick = wall.getCollisionThickness();
/*  587 */     float halfThick = thick / 2.0F;
/*      */ 
/*      */ 
/*      */     
/*  591 */     float opening = WallConstants.getOpening(wall.getType());
/*      */     
/*  593 */     Matrix4f slopeMat = wall.getSlopeMatrix();
/*      */     
/*  595 */     if (wall.isComplete())
/*      */     {
/*      */ 
/*      */       
/*  599 */       if (opening != 1.0F) {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  605 */         float xFrom = 0.0F;
/*  606 */         float yFrom = 0.0F;
/*  607 */         float xTo = 0.0F;
/*  608 */         float yTo = 0.0F;
/*      */         
/*  610 */         float doorSize = 4.0F * opening;
/*  611 */         float sideSize = (4.0F - doorSize) / 2.0F;
/*      */ 
/*      */         
/*  614 */         if (wall.getTileY() == wall.getTileYEnd()) {
/*      */           
/*  616 */           xFrom = 0.0F;
/*  617 */           yFrom = 0.0F - halfThick;
/*  618 */           xTo = sideSize;
/*  619 */           yTo = halfThick;
/*      */         }
/*      */         else {
/*      */           
/*  623 */           xFrom = 0.0F - halfThick;
/*  624 */           yFrom = 0.0F;
/*  625 */           xTo = halfThick;
/*  626 */           yTo = sideSize;
/*      */         } 
/*      */         
/*  629 */         Point3f min = new Point3f(xFrom, 0.0F, yFrom);
/*  630 */         Point3f max = new Point3f(xTo, wall.getCollisionHeight(), yTo);
/*  631 */         addBox((StructureData)wall, min, max, slopeMat, floorX, floorY, wall.getLayer());
/*      */         
/*  633 */         xFrom = 0.0F;
/*  634 */         yFrom = 0.0F;
/*  635 */         xTo = 0.0F;
/*  636 */         yTo = 0.0F;
/*      */ 
/*      */         
/*  639 */         if (wall.getTileY() == wall.getTileYEnd()) {
/*      */           
/*  641 */           xFrom = sideSize + doorSize;
/*  642 */           yFrom = 0.0F - halfThick;
/*  643 */           xTo = sideSize * 2.0F + doorSize;
/*  644 */           yTo = halfThick;
/*      */         }
/*      */         else {
/*      */           
/*  648 */           xFrom = 0.0F - halfThick;
/*  649 */           yFrom = sideSize + doorSize;
/*  650 */           xTo = halfThick;
/*  651 */           yTo = sideSize * 2.0F + doorSize;
/*      */         } 
/*      */         
/*  654 */         min = new Point3f(xFrom, 0.0F, yFrom);
/*  655 */         max = new Point3f(xTo, wall.getCollisionHeight(), yTo);
/*  656 */         addBox((StructureData)wall, min, max, slopeMat, floorX, floorY, wall.getLayer());
/*      */       }  } 
/*  658 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean removeStructure(WallData wall) {
/*  664 */     return this.collisionView.remove(wall.getId());
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean addStructure(FloorData floor) {
/*  670 */     int width = 4;
/*  671 */     float thickness = 0.25F;
/*  672 */     float ledge = 0.8F;
/*  673 */     float stairWidth = 1.4F;
/*  674 */     float banisterThickness = 0.08F;
/*  675 */     float banisterHeight = 1.2F;
/*  676 */     float banisterOffset = 0.1F;
/*  677 */     int x = floor.getTileX();
/*  678 */     int y = floor.getTileY();
/*      */     
/*  680 */     if (floor.isCompleted())
/*      */     {
/*      */ 
/*      */       
/*  684 */       if (floor.getType() == StructureConstants.FloorType.CLOCKWISE_STAIRCASE || floor
/*  685 */         .getType() == StructureConstants.FloorType.ANTICLOCKWISE_STAIRCASE || floor
/*  686 */         .getType() == StructureConstants.FloorType.CLOCKWISE_STAIRCASE_WITH || floor
/*  687 */         .getType() == StructureConstants.FloorType.ANTICLOCKWISE_STAIRCASE_WITH) {
/*      */ 
/*      */         
/*  690 */         boolean anti = (floor.getType() == StructureConstants.FloorType.ANTICLOCKWISE_STAIRCASE || floor.getType() == StructureConstants.FloorType.ANTICLOCKWISE_STAIRCASE_WITH);
/*      */         
/*  692 */         float leftStairs = 1.5F;
/*  693 */         float column = 1.0F;
/*  694 */         float rightStairs = 2.5F;
/*      */         
/*  696 */         Matrix4f stairMat = floor.getSlopeMatrix();
/*  697 */         float xFrom = 1.5F;
/*  698 */         float xTo = 2.5F;
/*  699 */         float yFrom = 1.5F;
/*  700 */         float yTo = 2.5F;
/*  701 */         Point3f min1 = new Point3f(xFrom, -3.0F, yFrom);
/*  702 */         Point3f max1 = new Point3f(xTo, 0.0F, yTo);
/*  703 */         addBox((StructureData)floor, min1, max1, stairMat, x, y, floor.getLayer());
/*      */         
/*  705 */         for (int ramp = 0; ramp < 4; ramp++) {
/*      */           
/*  707 */           stairMat = floor.getSpiralRampMatrix(anti, ramp);
/*  708 */           if ((!anti && ((floor
/*  709 */             .getDir() == 0 && ramp == 0) || (floor
/*  710 */             .getDir() == 6 && ramp == 1) || (floor
/*  711 */             .getDir() == 4 && ramp == 2) || (floor
/*  712 */             .getDir() == 2 && ramp == 3))) || (anti && ((floor
/*      */             
/*  714 */             .getDir() == 0 && ramp == 2) || (floor
/*  715 */             .getDir() == 2 && ramp == 3) || (floor
/*  716 */             .getDir() == 4 && ramp == 0) || (floor
/*  717 */             .getDir() == 6 && ramp == 1)))) {
/*      */             
/*  719 */             xFrom = 2.5F;
/*  720 */             xTo = 4.0F;
/*  721 */             yFrom = 1.5F;
/*  722 */             yTo = 2.5F;
/*      */           } 
/*  724 */           if ((!anti && ((floor
/*  725 */             .getDir() == 2 && ramp == 0) || (floor
/*  726 */             .getDir() == 0 && ramp == 1) || (floor
/*  727 */             .getDir() == 6 && ramp == 2) || (floor
/*  728 */             .getDir() == 4 && ramp == 3))) || (anti && ((floor
/*      */             
/*  730 */             .getDir() == 2 && ramp == 2) || (floor
/*  731 */             .getDir() == 4 && ramp == 3) || (floor
/*  732 */             .getDir() == 6 && ramp == 0) || (floor
/*  733 */             .getDir() == 0 && ramp == 1)))) {
/*      */             
/*  735 */             xFrom = 1.5F;
/*  736 */             xTo = 2.5F;
/*  737 */             yFrom = 2.5F;
/*  738 */             yTo = 4.0F;
/*      */           } 
/*  740 */           if ((!anti && ((floor
/*  741 */             .getDir() == 4 && ramp == 0) || (floor
/*  742 */             .getDir() == 2 && ramp == 1) || (floor
/*  743 */             .getDir() == 0 && ramp == 2) || (floor
/*  744 */             .getDir() == 6 && ramp == 3))) || (anti && ((floor
/*      */             
/*  746 */             .getDir() == 4 && ramp == 2) || (floor
/*  747 */             .getDir() == 6 && ramp == 3) || (floor
/*  748 */             .getDir() == 0 && ramp == 0) || (floor
/*  749 */             .getDir() == 2 && ramp == 1)))) {
/*      */             
/*  751 */             xFrom = 0.0F;
/*  752 */             xTo = 1.5F;
/*  753 */             yFrom = 1.5F;
/*  754 */             yTo = 2.5F;
/*      */           } 
/*  756 */           if ((!anti && ((floor
/*  757 */             .getDir() == 6 && ramp == 0) || (floor
/*  758 */             .getDir() == 4 && ramp == 1) || (floor
/*  759 */             .getDir() == 2 && ramp == 2) || (floor
/*  760 */             .getDir() == 0 && ramp == 3))) || (anti && ((floor
/*      */             
/*  762 */             .getDir() == 6 && ramp == 2) || (floor
/*  763 */             .getDir() == 0 && ramp == 3) || (floor
/*  764 */             .getDir() == 2 && ramp == 0) || (floor
/*  765 */             .getDir() == 4 && ramp == 1)))) {
/*      */             
/*  767 */             xFrom = 1.5F;
/*  768 */             xTo = 2.5F;
/*  769 */             yFrom = 0.0F;
/*  770 */             yTo = 1.5F;
/*      */           } 
/*  772 */           min1 = new Point3f(xFrom, 0.0F, yFrom);
/*  773 */           max1 = new Point3f(xTo, 0.25F, yTo);
/*  774 */           addBox((StructureData)floor, min1, max1, stairMat, x, y, floor.getLayer());
/*      */           
/*  776 */           if (floor.getType() == StructureConstants.FloorType.CLOCKWISE_STAIRCASE_WITH || floor
/*  777 */             .getType() == StructureConstants.FloorType.ANTICLOCKWISE_STAIRCASE_WITH) {
/*      */ 
/*      */             
/*  780 */             if ((!anti && ((floor
/*  781 */               .getDir() == 0 && ramp == 0) || (floor
/*  782 */               .getDir() == 6 && ramp == 1) || (floor
/*  783 */               .getDir() == 4 && ramp == 2) || (floor
/*  784 */               .getDir() == 2 && ramp == 3))) || (anti && ((floor
/*      */               
/*  786 */               .getDir() == 0 && ramp == 2) || (floor
/*  787 */               .getDir() == 2 && ramp == 3) || (floor
/*  788 */               .getDir() == 4 && ramp == 0) || (floor
/*  789 */               .getDir() == 6 && ramp == 1)))) {
/*      */               
/*  791 */               xFrom = 3.8200002F;
/*  792 */               xTo = 3.9F;
/*  793 */               yFrom = 1.5F;
/*  794 */               yTo = 2.5F;
/*      */             } 
/*  796 */             if ((!anti && ((floor
/*  797 */               .getDir() == 2 && ramp == 0) || (floor
/*  798 */               .getDir() == 0 && ramp == 1) || (floor
/*  799 */               .getDir() == 6 && ramp == 2) || (floor
/*  800 */               .getDir() == 4 && ramp == 3))) || (anti && ((floor
/*      */               
/*  802 */               .getDir() == 2 && ramp == 2) || (floor
/*  803 */               .getDir() == 4 && ramp == 3) || (floor
/*  804 */               .getDir() == 6 && ramp == 0) || (floor
/*  805 */               .getDir() == 0 && ramp == 1)))) {
/*      */               
/*  807 */               xFrom = 1.5F;
/*  808 */               xTo = 2.5F;
/*  809 */               yFrom = 3.8200002F;
/*  810 */               yTo = 3.9F;
/*      */             } 
/*  812 */             if ((!anti && ((floor
/*  813 */               .getDir() == 4 && ramp == 0) || (floor
/*  814 */               .getDir() == 2 && ramp == 1) || (floor
/*  815 */               .getDir() == 0 && ramp == 2) || (floor
/*  816 */               .getDir() == 6 && ramp == 3))) || (anti && ((floor
/*      */               
/*  818 */               .getDir() == 4 && ramp == 2) || (floor
/*  819 */               .getDir() == 6 && ramp == 3) || (floor
/*  820 */               .getDir() == 0 && ramp == 0) || (floor
/*  821 */               .getDir() == 2 && ramp == 1)))) {
/*      */               
/*  823 */               xFrom = 0.1F;
/*  824 */               xTo = 0.18F;
/*  825 */               yFrom = 1.5F;
/*  826 */               yTo = 2.5F;
/*      */             } 
/*  828 */             if ((!anti && ((floor
/*  829 */               .getDir() == 6 && ramp == 0) || (floor
/*  830 */               .getDir() == 4 && ramp == 1) || (floor
/*  831 */               .getDir() == 2 && ramp == 2) || (floor
/*  832 */               .getDir() == 0 && ramp == 3))) || (anti && ((floor
/*      */               
/*  834 */               .getDir() == 6 && ramp == 2) || (floor
/*  835 */               .getDir() == 0 && ramp == 3) || (floor
/*  836 */               .getDir() == 2 && ramp == 0) || (floor
/*  837 */               .getDir() == 4 && ramp == 1)))) {
/*      */               
/*  839 */               xFrom = 1.5F;
/*  840 */               xTo = 2.5F;
/*  841 */               yFrom = 0.1F;
/*  842 */               yTo = 0.18F;
/*      */             } 
/*  844 */             if (ramp < 4) {
/*      */               
/*  846 */               min1 = new Point3f(xFrom, 0.0F, yFrom);
/*  847 */               max1 = new Point3f(xTo, 1.2F, yTo);
/*  848 */               addBox((StructureData)floor, min1, max1, stairMat, x, y, floor.getLayer());
/*      */             } 
/*      */           } 
/*      */         } 
/*      */         
/*  853 */         for (int platform = 0; platform < 4; platform++) {
/*      */           
/*  855 */           stairMat = floor.getSpiralPlatformMatrix(platform);
/*  856 */           if ((!anti && ((floor
/*  857 */             .getDir() == 0 && platform == 0) || (floor
/*  858 */             .getDir() == 6 && platform == 1) || (floor
/*  859 */             .getDir() == 4 && platform == 2) || (floor
/*  860 */             .getDir() == 2 && platform == 3))) || (anti && ((floor
/*      */             
/*  862 */             .getDir() == 0 && platform == 1) || (floor
/*  863 */             .getDir() == 2 && platform == 2) || (floor
/*  864 */             .getDir() == 4 && platform == 3) || (floor
/*  865 */             .getDir() == 6 && platform == 0)))) {
/*      */             
/*  867 */             xFrom = 2.5F;
/*  868 */             xTo = 4.0F;
/*  869 */             yFrom = 2.5F;
/*  870 */             yTo = 4.0F;
/*      */           } 
/*  872 */           if ((!anti && ((floor
/*  873 */             .getDir() == 2 && platform == 0) || (floor
/*  874 */             .getDir() == 0 && platform == 1) || (floor
/*  875 */             .getDir() == 6 && platform == 2) || (floor
/*  876 */             .getDir() == 4 && platform == 3))) || (anti && ((floor
/*      */             
/*  878 */             .getDir() == 2 && platform == 1) || (floor
/*  879 */             .getDir() == 4 && platform == 2) || (floor
/*  880 */             .getDir() == 6 && platform == 3) || (floor
/*  881 */             .getDir() == 0 && platform == 0)))) {
/*      */             
/*  883 */             xFrom = 0.0F;
/*  884 */             xTo = 1.5F;
/*  885 */             yFrom = 2.5F;
/*  886 */             yTo = 4.0F;
/*      */           } 
/*  888 */           if ((!anti && ((floor
/*  889 */             .getDir() == 4 && platform == 0) || (floor
/*  890 */             .getDir() == 2 && platform == 1) || (floor
/*  891 */             .getDir() == 0 && platform == 2) || (floor
/*  892 */             .getDir() == 6 && platform == 3))) || (anti && ((floor
/*      */             
/*  894 */             .getDir() == 4 && platform == 1) || (floor
/*  895 */             .getDir() == 6 && platform == 2) || (floor
/*  896 */             .getDir() == 0 && platform == 3) || (floor
/*  897 */             .getDir() == 2 && platform == 0)))) {
/*      */             
/*  899 */             xFrom = 0.0F;
/*  900 */             xTo = 1.5F;
/*  901 */             yFrom = 0.0F;
/*  902 */             yTo = 1.5F;
/*      */           } 
/*  904 */           if ((!anti && ((floor
/*  905 */             .getDir() == 6 && platform == 0) || (floor
/*  906 */             .getDir() == 4 && platform == 1) || (floor
/*  907 */             .getDir() == 2 && platform == 2) || (floor
/*  908 */             .getDir() == 0 && platform == 3))) || (anti && ((floor
/*      */             
/*  910 */             .getDir() == 6 && platform == 1) || (floor
/*  911 */             .getDir() == 0 && platform == 2) || (floor
/*  912 */             .getDir() == 2 && platform == 3) || (floor
/*  913 */             .getDir() == 4 && platform == 0)))) {
/*      */             
/*  915 */             xFrom = 2.5F;
/*  916 */             xTo = 4.0F;
/*  917 */             yFrom = 0.0F;
/*  918 */             yTo = 1.5F;
/*      */           } 
/*  920 */           min1 = new Point3f(xFrom, 0.0F, yFrom);
/*  921 */           max1 = new Point3f(xTo, 0.25F, yTo);
/*  922 */           addBox((StructureData)floor, min1, max1, stairMat, x, y, floor.getLayer());
/*      */           
/*  924 */           if (floor.getType() == StructureConstants.FloorType.CLOCKWISE_STAIRCASE_WITH || floor
/*  925 */             .getType() == StructureConstants.FloorType.ANTICLOCKWISE_STAIRCASE_WITH) {
/*      */ 
/*      */             
/*  928 */             float iFrom = 0.0F;
/*  929 */             float iTo = 0.0F;
/*  930 */             float jFrom = 0.0F;
/*  931 */             float jTo = 0.0F;
/*  932 */             if ((!anti && ((floor
/*  933 */               .getDir() == 0 && platform == 0) || (floor
/*  934 */               .getDir() == 6 && platform == 1) || (floor
/*  935 */               .getDir() == 4 && platform == 2) || (floor
/*  936 */               .getDir() == 2 && platform == 3))) || (anti && ((floor
/*      */               
/*  938 */               .getDir() == 0 && platform == 1) || (floor
/*  939 */               .getDir() == 2 && platform == 2) || (floor
/*  940 */               .getDir() == 4 && platform == 3) || (floor
/*  941 */               .getDir() == 6 && platform == 0)))) {
/*      */               
/*  943 */               xFrom = 3.8200002F;
/*  944 */               xTo = 3.9F;
/*  945 */               yFrom = 2.5F;
/*  946 */               yTo = 3.9F;
/*      */               
/*  948 */               iFrom = 3.9F;
/*  949 */               iTo = 2.5F;
/*  950 */               jFrom = 3.8200002F;
/*  951 */               jTo = 3.9F;
/*      */             } 
/*  953 */             if ((!anti && ((floor
/*  954 */               .getDir() == 2 && platform == 0) || (floor
/*  955 */               .getDir() == 0 && platform == 1) || (floor
/*  956 */               .getDir() == 6 && platform == 2) || (floor
/*  957 */               .getDir() == 4 && platform == 3))) || (anti && ((floor
/*      */               
/*  959 */               .getDir() == 2 && platform == 1) || (floor
/*  960 */               .getDir() == 4 && platform == 2) || (floor
/*  961 */               .getDir() == 6 && platform == 3) || (floor
/*  962 */               .getDir() == 0 && platform == 0)))) {
/*      */               
/*  964 */               xFrom = 1.5F;
/*  965 */               xTo = 0.1F;
/*  966 */               yFrom = 3.8200002F;
/*  967 */               yTo = 3.9F;
/*      */               
/*  969 */               iFrom = 0.1F;
/*  970 */               iTo = 0.18F;
/*  971 */               jFrom = 2.5F;
/*  972 */               jTo = 3.9F;
/*      */             } 
/*  974 */             if ((!anti && ((floor
/*  975 */               .getDir() == 4 && platform == 0) || (floor
/*  976 */               .getDir() == 2 && platform == 1) || (floor
/*  977 */               .getDir() == 0 && platform == 2) || (floor
/*  978 */               .getDir() == 6 && platform == 3))) || (anti && ((floor
/*      */               
/*  980 */               .getDir() == 4 && platform == 1) || (floor
/*  981 */               .getDir() == 6 && platform == 2) || (floor
/*  982 */               .getDir() == 0 && platform == 3) || (floor
/*  983 */               .getDir() == 2 && platform == 0)))) {
/*      */               
/*  985 */               xFrom = 0.1F;
/*  986 */               xTo = 0.18F;
/*  987 */               yFrom = 0.1F;
/*  988 */               yTo = 1.5F;
/*      */               
/*  990 */               iFrom = 0.1F;
/*  991 */               iTo = 1.5F;
/*  992 */               jFrom = 0.1F;
/*  993 */               jTo = 0.18F;
/*      */             } 
/*  995 */             if ((!anti && ((floor
/*  996 */               .getDir() == 6 && platform == 0) || (floor
/*  997 */               .getDir() == 4 && platform == 1) || (floor
/*  998 */               .getDir() == 2 && platform == 2) || (floor
/*  999 */               .getDir() == 0 && platform == 3))) || (anti && ((floor
/*      */               
/* 1001 */               .getDir() == 6 && platform == 1) || (floor
/* 1002 */               .getDir() == 0 && platform == 2) || (floor
/* 1003 */               .getDir() == 2 && platform == 3) || (floor
/* 1004 */               .getDir() == 4 && platform == 0)))) {
/*      */               
/* 1006 */               xFrom = 2.5F;
/* 1007 */               xTo = 3.9F;
/* 1008 */               yFrom = 0.1F;
/* 1009 */               yTo = 0.18F;
/*      */               
/* 1011 */               iFrom = 3.8200002F;
/* 1012 */               iTo = 3.9F;
/* 1013 */               jFrom = 0.1F;
/* 1014 */               jTo = 1.5F;
/*      */             } 
/*      */             
/* 1017 */             if (platform < 3)
/*      */             {
/* 1019 */               min1 = new Point3f(xFrom, 0.0F, yFrom);
/* 1020 */               max1 = new Point3f(xTo, 1.2F, yTo);
/* 1021 */               addBox((StructureData)floor, min1, max1, stairMat, x, y, floor.getLayer());
/* 1022 */               min1 = new Point3f(iFrom, 0.0F, jFrom);
/* 1023 */               max1 = new Point3f(iTo, 1.2F, jTo);
/* 1024 */               addBox((StructureData)floor, min1, max1, stairMat, x, y, floor.getLayer());
/*      */             }
/*      */           
/*      */           } 
/*      */         } 
/* 1029 */       } else if (floor.getType() == StructureConstants.FloorType.STAIRCASE || floor
/* 1030 */         .getType() == StructureConstants.FloorType.WIDE_STAIRCASE || floor
/* 1031 */         .getType() == StructureConstants.FloorType.WIDE_STAIRCASE_LEFT || floor
/* 1032 */         .getType() == StructureConstants.FloorType.WIDE_STAIRCASE_RIGHT || floor
/* 1033 */         .getType() == StructureConstants.FloorType.WIDE_STAIRCASE_BOTH || floor
/* 1034 */         .getType() == StructureConstants.FloorType.RIGHT_STAIRCASE || floor
/* 1035 */         .getType() == StructureConstants.FloorType.LEFT_STAIRCASE) {
/*      */ 
/*      */         
/* 1038 */         float leftOffset = 1.3F;
/* 1039 */         float rightOffset = 4.0F - leftOffset;
/* 1040 */         if (floor.getType() == StructureConstants.FloorType.WIDE_STAIRCASE || floor
/* 1041 */           .getType() == StructureConstants.FloorType.WIDE_STAIRCASE_LEFT || floor
/* 1042 */           .getType() == StructureConstants.FloorType.WIDE_STAIRCASE_RIGHT || floor
/* 1043 */           .getType() == StructureConstants.FloorType.WIDE_STAIRCASE_BOTH) {
/*      */           
/* 1045 */           leftOffset = 0.0F;
/* 1046 */           rightOffset = 4.0F;
/*      */         } 
/* 1048 */         if (floor.getType() == StructureConstants.FloorType.RIGHT_STAIRCASE)
/*      */         {
/* 1050 */           if (floor.getDir() == 0 || floor.getDir() == 2) {
/*      */             
/* 1052 */             leftOffset = 0.3F;
/* 1053 */             rightOffset = 1.7F;
/*      */           }
/*      */           else {
/*      */             
/* 1057 */             leftOffset = 2.3F;
/* 1058 */             rightOffset = 3.7F;
/*      */           } 
/*      */         }
/* 1061 */         if (floor.getType() == StructureConstants.FloorType.LEFT_STAIRCASE)
/*      */         {
/* 1063 */           if (floor.getDir() == 0 || floor.getDir() == 2) {
/*      */             
/* 1065 */             leftOffset = 2.3F;
/* 1066 */             rightOffset = 3.7F;
/*      */           }
/*      */           else {
/*      */             
/* 1070 */             leftOffset = 0.3F;
/* 1071 */             rightOffset = 1.7F;
/*      */           } 
/*      */         }
/* 1074 */         if (floor.getMaterial() != StructureConstants.FloorMaterial.STANDALONE) {
/*      */           
/* 1076 */           Matrix4f slopeMat = floor.getSlopeMatrix();
/*      */           
/* 1078 */           if (floor.getDir() == 0 || floor.getDir() == 4) {
/*      */             
/* 1080 */             float yFrom = 0.0F;
/* 1081 */             float yTo = 4.0F;
/* 1082 */             float xFrom = 0.0F;
/* 1083 */             float xTo = leftOffset;
/*      */             
/* 1085 */             if (floor.getType() == StructureConstants.FloorType.STAIRCASE || (floor
/* 1086 */               .getType() == StructureConstants.FloorType.RIGHT_STAIRCASE && floor.getDir() == 4) || (floor
/* 1087 */               .getType() == StructureConstants.FloorType.LEFT_STAIRCASE && floor.getDir() == 0)) {
/*      */               
/* 1089 */               Point3f min1 = new Point3f(xFrom, 0.0F, yFrom);
/* 1090 */               Point3f max1 = new Point3f(xTo, 0.25F, yTo);
/* 1091 */               addBox((StructureData)floor, min1, max1, slopeMat, x, y, floor.getLayer());
/*      */             } 
/* 1093 */             if (floor.getType() == StructureConstants.FloorType.STAIRCASE || (floor
/* 1094 */               .getType() == StructureConstants.FloorType.RIGHT_STAIRCASE && floor.getDir() == 0) || (floor
/* 1095 */               .getType() == StructureConstants.FloorType.LEFT_STAIRCASE && floor.getDir() == 4)) {
/*      */               
/* 1097 */               xFrom = rightOffset;
/* 1098 */               xTo = 4.0F;
/* 1099 */               Point3f min2 = new Point3f(xFrom, 0.0F, yFrom);
/* 1100 */               Point3f max2 = new Point3f(xTo, 0.25F, yTo);
/* 1101 */               addBox((StructureData)floor, min2, max2, slopeMat, x, y, floor.getLayer());
/*      */             } 
/*      */             
/* 1104 */             if (floor.getType() == StructureConstants.FloorType.STAIRCASE)
/*      */             {
/*      */               
/* 1107 */               xFrom = leftOffset;
/* 1108 */               xTo = rightOffset;
/* 1109 */               if (floor.getDir() == 0) {
/*      */                 
/* 1111 */                 yFrom = 0.0F;
/* 1112 */                 yTo = 0.8F;
/*      */               
/*      */               }
/*      */               else {
/*      */                 
/* 1117 */                 yFrom = 3.2F;
/* 1118 */                 yTo = 4.0F;
/*      */               } 
/* 1120 */               Point3f min3 = new Point3f(xFrom, 0.0F, yFrom);
/* 1121 */               Point3f max3 = new Point3f(xTo, 0.25F, yTo);
/* 1122 */               addBox((StructureData)floor, min3, max3, slopeMat, x, y, floor.getLayer());
/*      */             }
/*      */           
/*      */           } else {
/*      */             
/* 1127 */             float xFrom = 0.0F;
/* 1128 */             float xTo = 4.0F;
/* 1129 */             float yFrom = 0.0F;
/* 1130 */             float yTo = leftOffset;
/* 1131 */             if (floor.getType() == StructureConstants.FloorType.STAIRCASE || (floor
/* 1132 */               .getType() == StructureConstants.FloorType.RIGHT_STAIRCASE && floor.getDir() == 6) || (floor
/* 1133 */               .getType() == StructureConstants.FloorType.LEFT_STAIRCASE && floor.getDir() == 2)) {
/*      */               
/* 1135 */               Point3f min1 = new Point3f(xFrom, 0.0F, yFrom);
/* 1136 */               Point3f max1 = new Point3f(xTo, 0.25F, yTo);
/* 1137 */               addBox((StructureData)floor, min1, max1, slopeMat, x, y, floor.getLayer());
/*      */             } 
/* 1139 */             if (floor.getType() == StructureConstants.FloorType.STAIRCASE || (floor
/* 1140 */               .getType() == StructureConstants.FloorType.RIGHT_STAIRCASE && floor.getDir() == 2) || (floor
/* 1141 */               .getType() == StructureConstants.FloorType.LEFT_STAIRCASE && floor.getDir() == 6)) {
/*      */               
/* 1143 */               yFrom = rightOffset;
/* 1144 */               yTo = 4.0F;
/* 1145 */               Point3f min2 = new Point3f(xFrom, 0.0F, yFrom);
/* 1146 */               Point3f max2 = new Point3f(xTo, 0.25F, yTo);
/* 1147 */               addBox((StructureData)floor, min2, max2, slopeMat, x, y, floor.getLayer());
/*      */             } 
/*      */             
/* 1150 */             if (floor.getType() == StructureConstants.FloorType.STAIRCASE) {
/*      */ 
/*      */               
/* 1153 */               yFrom = leftOffset;
/* 1154 */               yTo = rightOffset;
/* 1155 */               if (floor.getDir() == 6) {
/*      */                 
/* 1157 */                 xFrom = 0.0F;
/* 1158 */                 xTo = 0.8F;
/*      */               
/*      */               }
/*      */               else {
/*      */                 
/* 1163 */                 xFrom = 3.2F;
/* 1164 */                 xTo = 4.0F;
/*      */               } 
/* 1166 */               Point3f min3 = new Point3f(xFrom, 0.0F, yFrom);
/* 1167 */               Point3f max3 = new Point3f(xTo, 0.25F, yTo);
/* 1168 */               addBox((StructureData)floor, min3, max3, slopeMat, x, y, floor.getLayer());
/*      */             } 
/*      */           } 
/*      */         } 
/*      */ 
/*      */         
/* 1174 */         Matrix4f stairMat = floor.getStaircaseMatrix();
/* 1175 */         if (floor.getDir() == 0 || floor.getDir() == 4) {
/*      */           
/* 1177 */           float xFrom = leftOffset;
/* 1178 */           float xTo = rightOffset;
/* 1179 */           float yFrom = 0.0F;
/* 1180 */           float yTo = 4.0F;
/* 1181 */           Point3f min1 = new Point3f(xFrom, 0.0F, yFrom);
/* 1182 */           Point3f max1 = new Point3f(xTo, 0.25F, yTo);
/* 1183 */           addBox((StructureData)floor, min1, max1, stairMat, x, y, floor.getLayer());
/*      */           
/* 1185 */           if (floor.getDir() == 0) {
/* 1186 */             yFrom = 0.4F;
/*      */           } else {
/* 1188 */             yTo = 3.6F;
/*      */           } 
/* 1190 */           if (floor.getType() != StructureConstants.FloorType.WIDE_STAIRCASE && floor
/* 1191 */             .getType() != StructureConstants.FloorType.WIDE_STAIRCASE_LEFT) {
/*      */             
/* 1193 */             if (floor.getDir() == 0) {
/*      */               
/* 1195 */               xFrom = leftOffset;
/* 1196 */               xTo = leftOffset + 0.08F;
/*      */             }
/*      */             else {
/*      */               
/* 1200 */               xFrom = rightOffset - 0.08F;
/* 1201 */               xTo = rightOffset;
/*      */             } 
/* 1203 */             Point3f min2 = new Point3f(xFrom, 0.0F, yFrom);
/* 1204 */             Point3f max2 = new Point3f(xTo, 1.2F, yTo);
/* 1205 */             addBox((StructureData)floor, min2, max2, stairMat, x, y, floor.getLayer());
/*      */           } 
/*      */           
/* 1208 */           if (floor.getType() != StructureConstants.FloorType.WIDE_STAIRCASE && floor
/* 1209 */             .getType() != StructureConstants.FloorType.WIDE_STAIRCASE_RIGHT)
/*      */           {
/* 1211 */             if (floor.getDir() == 0) {
/*      */               
/* 1213 */               xFrom = rightOffset - 0.08F;
/* 1214 */               xTo = rightOffset;
/*      */             }
/*      */             else {
/*      */               
/* 1218 */               xFrom = leftOffset;
/* 1219 */               xTo = leftOffset + 0.08F;
/*      */             } 
/* 1221 */             Point3f min3 = new Point3f(xFrom, 0.0F, yFrom);
/* 1222 */             Point3f max3 = new Point3f(xTo, 1.2F, yTo);
/* 1223 */             addBox((StructureData)floor, min3, max3, stairMat, x, y, floor.getLayer());
/*      */           }
/*      */         
/*      */         } else {
/*      */           
/* 1228 */           float xFrom = 0.0F;
/* 1229 */           float xTo = 4.0F;
/* 1230 */           float yFrom = leftOffset;
/* 1231 */           float yTo = rightOffset;
/* 1232 */           Point3f min1 = new Point3f(xFrom, 0.0F, yFrom);
/* 1233 */           Point3f max1 = new Point3f(xTo, 0.25F, yTo);
/* 1234 */           addBox((StructureData)floor, min1, max1, stairMat, x, y, floor.getLayer());
/*      */           
/* 1236 */           if (floor.getDir() == 6) {
/* 1237 */             xFrom = 0.4F;
/*      */           } else {
/* 1239 */             xTo = 3.6F;
/*      */           } 
/* 1241 */           if (floor.getType() != StructureConstants.FloorType.WIDE_STAIRCASE && floor
/* 1242 */             .getType() != StructureConstants.FloorType.WIDE_STAIRCASE_LEFT) {
/*      */             
/* 1244 */             if (floor.getDir() == 6) {
/*      */               
/* 1246 */               yFrom = rightOffset - 0.08F;
/* 1247 */               yTo = rightOffset;
/*      */             }
/*      */             else {
/*      */               
/* 1251 */               yFrom = leftOffset;
/* 1252 */               yTo = leftOffset + 0.08F;
/*      */             } 
/* 1254 */             Point3f min2 = new Point3f(xFrom, 0.0F, yFrom);
/* 1255 */             Point3f max2 = new Point3f(xTo, 1.2F, yTo);
/* 1256 */             addBox((StructureData)floor, min2, max2, stairMat, x, y, floor.getLayer());
/*      */           } 
/*      */           
/* 1259 */           if (floor.getType() != StructureConstants.FloorType.WIDE_STAIRCASE && floor
/* 1260 */             .getType() != StructureConstants.FloorType.WIDE_STAIRCASE_RIGHT)
/*      */           {
/* 1262 */             if (floor.getDir() == 6) {
/*      */               
/* 1264 */               yFrom = leftOffset;
/* 1265 */               yTo = leftOffset + 0.08F;
/*      */             }
/*      */             else {
/*      */               
/* 1269 */               yFrom = rightOffset - 0.08F;
/* 1270 */               yTo = rightOffset;
/*      */             } 
/* 1272 */             Point3f min3 = new Point3f(xFrom, 0.0F, yFrom);
/* 1273 */             Point3f max3 = new Point3f(xTo, 1.2F, yTo);
/* 1274 */             addBox((StructureData)floor, min3, max3, stairMat, x, y, floor.getLayer());
/*      */           }
/*      */         
/*      */         } 
/*      */       } else {
/*      */         
/* 1280 */         Matrix4f slopeMat = floor.getSlopeMatrix();
/* 1281 */         if (floor.getMaterial() != StructureConstants.FloorMaterial.STANDALONE) {
/*      */ 
/*      */           
/* 1284 */           Point3f min = new Point3f(0.0F, 0.0F, 0.0F);
/* 1285 */           Point3f max = new Point3f(4.0F, 0.25F, 4.0F);
/* 1286 */           addBox((StructureData)floor, min, max, slopeMat, x, y, floor.getLayer());
/*      */         }
/*      */         else {
/*      */           
/* 1290 */           float xFrom = 0.0F;
/* 1291 */           float xTo = 4.0F;
/* 1292 */           float yFrom = 0.0F;
/* 1293 */           float yTo = 4.0F;
/*      */           
/* 1295 */           if (floor.getDir() == 0) {
/*      */             
/* 1297 */             xFrom = 1.0F;
/* 1298 */             xTo = 3.0F;
/* 1299 */             yFrom = 3.0F;
/* 1300 */             yTo = 4.0F;
/*      */           }
/* 1302 */           else if (floor.getDir() == 4) {
/*      */             
/* 1304 */             xFrom = 1.0F;
/* 1305 */             xTo = 3.0F;
/* 1306 */             yFrom = 0.0F;
/* 1307 */             yTo = 1.0F;
/*      */           }
/* 1309 */           else if (floor.getDir() == 6) {
/*      */             
/* 1311 */             xFrom = 3.0F;
/* 1312 */             xTo = 4.0F;
/* 1313 */             yFrom = 1.0F;
/* 1314 */             yTo = 3.0F;
/*      */           }
/*      */           else {
/*      */             
/* 1318 */             xFrom = 0.0F;
/* 1319 */             xTo = 1.0F;
/* 1320 */             yFrom = 1.0F;
/* 1321 */             yTo = 3.0F;
/*      */           } 
/*      */           
/* 1324 */           Point3f min1 = new Point3f(xFrom, 0.0F, yFrom);
/* 1325 */           Point3f max1 = new Point3f(xTo, 0.25F, yTo);
/* 1326 */           addBox((StructureData)floor, min1, max1, slopeMat, x, y, floor.getLayer());
/*      */         } 
/*      */       }  } 
/* 1329 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean addStructure(BridgePartData bridgePart) {
/* 1335 */     int x = bridgePart.getTileX();
/* 1336 */     int y = bridgePart.getTileY();
/* 1337 */     float xFrom = 0.0F;
/* 1338 */     float xTo = 0.0F;
/* 1339 */     float yFrom = 0.0F;
/* 1340 */     float yTo = 0.0F;
/* 1341 */     float walkwayDepth = 0.25F;
/*      */     
/* 1343 */     Matrix4f slopeMat = bridgePart.getSlopeMatrix();
/*      */     
/* 1345 */     if (bridgePart.isCompleted()) {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1353 */       float width = 4.0F;
/*      */       
/* 1355 */       float offset = 0.0F;
/* 1356 */       float wallHeight = 1.0F;
/* 1357 */       float wallOffset = 0.0F;
/* 1358 */       float thickness = 0.125F;
/* 1359 */       if (bridgePart.getMaterial() == BridgeConstants.BridgeMaterial.ROPE) {
/*      */         
/* 1361 */         offset = 1.0F;
/* 1362 */         wallHeight = 1.1F;
/*      */       
/*      */       }
/* 1365 */       else if (bridgePart.getMaterial() == BridgeConstants.BridgeMaterial.MARBLE) {
/*      */         
/* 1367 */         wallHeight = 1.1F;
/* 1368 */         thickness = 0.2F;
/*      */       }
/* 1370 */       else if (bridgePart.getMaterial() == BridgeConstants.BridgeMaterial.BRICK || bridgePart
/* 1371 */         .getMaterial() == BridgeConstants.BridgeMaterial.SLATE || bridgePart
/* 1372 */         .getMaterial() == BridgeConstants.BridgeMaterial.ROUNDED_STONE || bridgePart
/* 1373 */         .getMaterial() == BridgeConstants.BridgeMaterial.POTTERY || bridgePart
/* 1374 */         .getMaterial() == BridgeConstants.BridgeMaterial.SANDSTONE || bridgePart
/* 1375 */         .getMaterial() == BridgeConstants.BridgeMaterial.RENDERED) {
/*      */         
/* 1377 */         wallHeight = 1.2F;
/* 1378 */         wallOffset = 0.1F;
/* 1379 */         thickness = 0.35F;
/*      */       } 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1385 */       if (bridgePart.getType().isSupportType()) {
/*      */ 
/*      */         
/* 1388 */         walkwayDepth = bridgePart.getMaxCollisionHeight() - bridgePart.getLowestCorner();
/*      */       }
/* 1390 */       else if (bridgePart.getMaterial() == BridgeConstants.BridgeMaterial.BRICK || bridgePart
/* 1391 */         .getMaterial() == BridgeConstants.BridgeMaterial.SLATE || bridgePart
/* 1392 */         .getMaterial() == BridgeConstants.BridgeMaterial.ROUNDED_STONE || bridgePart
/* 1393 */         .getMaterial() == BridgeConstants.BridgeMaterial.POTTERY || bridgePart
/* 1394 */         .getMaterial() == BridgeConstants.BridgeMaterial.SANDSTONE || bridgePart
/* 1395 */         .getMaterial() == BridgeConstants.BridgeMaterial.RENDERED || bridgePart
/* 1396 */         .getMaterial() == BridgeConstants.BridgeMaterial.MARBLE) {
/*      */         
/* 1398 */         if (bridgePart.getType().isDoubleAbutment()) {
/* 1399 */           walkwayDepth = 3.0F;
/* 1400 */         } else if (bridgePart.getType().isAbutment()) {
/* 1401 */           walkwayDepth = 2.0F;
/* 1402 */         } else if (bridgePart.getType().isDoubleBracing()) {
/* 1403 */           walkwayDepth = 1.3F;
/* 1404 */         } else if (bridgePart.getType().isBracing()) {
/* 1405 */           walkwayDepth = 0.8F;
/*      */         } 
/*      */       } 
/* 1408 */       float xWWFrom = 0.0F;
/* 1409 */       float xWWTo = 0.0F;
/* 1410 */       float yWWFrom = 0.0F;
/* 1411 */       float yWWTo = 0.0F;
/* 1412 */       if (bridgePart.getDir() == 0 || bridgePart.getDir() == 4) {
/*      */         
/* 1414 */         xWWFrom = offset;
/* 1415 */         xWWTo = 4.0F - offset;
/* 1416 */         yWWFrom = 0.0F;
/* 1417 */         yWWTo = 4.0F;
/*      */       }
/*      */       else {
/*      */         
/* 1421 */         xWWFrom = 0.0F;
/* 1422 */         xWWTo = 4.0F;
/* 1423 */         yWWFrom = offset;
/* 1424 */         yWWTo = 4.0F - offset;
/*      */       } 
/*      */ 
/*      */       
/* 1428 */       if ((bridgePart.getType().isLeft() && (bridgePart.getDir() == 4 || bridgePart.getDir() == 6)) || (bridgePart
/* 1429 */         .getType().isRight() && (bridgePart.getDir() == 0 || bridgePart.getDir() == 2)) || (bridgePart
/* 1430 */         .getType().isSide() && (bridgePart.getDir() == 0 || bridgePart.getDir() == 2)) || bridgePart
/* 1431 */         .getType().isNarrow()) {
/*      */ 
/*      */         
/* 1434 */         if (bridgePart.getDir() == 0 || bridgePart.getDir() == 4) {
/*      */           
/* 1436 */           xFrom = offset - wallOffset;
/* 1437 */           xTo = offset + thickness;
/* 1438 */           yFrom = 0.0F;
/* 1439 */           yTo = 4.0F;
/* 1440 */           xWWFrom = offset + thickness;
/*      */         }
/*      */         else {
/*      */           
/* 1444 */           xFrom = 0.0F;
/* 1445 */           xTo = 4.0F;
/* 1446 */           yFrom = 4.0F - offset - thickness;
/* 1447 */           yTo = 4.0F - offset + wallOffset;
/* 1448 */           yWWTo = 4.0F - offset - thickness;
/*      */         } 
/*      */         
/* 1451 */         Point3f min = new Point3f(xFrom, -walkwayDepth, yFrom);
/* 1452 */         Point3f max = new Point3f(xTo, wallHeight, yTo);
/* 1453 */         addBox((StructureData)bridgePart, min, max, slopeMat, x, y, bridgePart.getLayer());
/*      */       } 
/*      */ 
/*      */       
/* 1457 */       if ((bridgePart.getType().isLeft() && (bridgePart.getDir() == 0 || bridgePart.getDir() == 2)) || (bridgePart
/* 1458 */         .getType().isRight() && (bridgePart.getDir() == 4 || bridgePart.getDir() == 6)) || (bridgePart
/* 1459 */         .getType().isSide() && (bridgePart.getDir() == 4 || bridgePart.getDir() == 6)) || bridgePart
/* 1460 */         .getType().isNarrow()) {
/*      */ 
/*      */ 
/*      */         
/* 1464 */         if (bridgePart.getDir() == 0 || bridgePart.getDir() == 4) {
/*      */           
/* 1466 */           xFrom = 4.0F - offset - thickness;
/* 1467 */           xTo = 4.0F - offset + wallOffset;
/* 1468 */           yFrom = 0.0F;
/* 1469 */           yTo = 4.0F;
/* 1470 */           xWWTo = 4.0F - offset - thickness;
/*      */         }
/*      */         else {
/*      */           
/* 1474 */           xFrom = 0.0F;
/* 1475 */           xTo = 4.0F;
/* 1476 */           yFrom = offset - wallOffset;
/* 1477 */           yTo = offset + thickness;
/* 1478 */           yWWFrom = offset + thickness;
/*      */         } 
/*      */         
/* 1481 */         Point3f min = new Point3f(xFrom, -walkwayDepth, yFrom);
/* 1482 */         Point3f max = new Point3f(xTo, wallHeight, yTo);
/* 1483 */         addBox((StructureData)bridgePart, min, max, slopeMat, x, y, bridgePart.getLayer());
/*      */       } 
/*      */ 
/*      */       
/* 1487 */       Point3f minWWW = new Point3f(xWWFrom, -walkwayDepth, yWWFrom);
/* 1488 */       Point3f maxWWW = new Point3f(xWWTo, 0.0F, yWWTo);
/* 1489 */       addBox((StructureData)bridgePart, minWWW, maxWWW, slopeMat, x, y, bridgePart.getLayer());
/*      */     } 
/* 1491 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private void addBox(StructureData data, Point3f min, Point3f max, Matrix4f slopeMat, int x, int y, int layer) {
/* 1497 */     Transform tr = new Transform();
/* 1498 */     tr.setIdentity();
/* 1499 */     tr.origin.set((x * 4), data.getHPos(), (y * 4));
/*      */     
/* 1501 */     ConvexHull ch = ConvexHull.createBox(min, max, layer);
/* 1502 */     ch.transform(slopeMat);
/* 1503 */     this.collisionView.add(new CollisionObject(data.getId(), data, tr, ch), x, y);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean removeStructure(FloorData floor) {
/* 1509 */     return this.collisionView.remove(floor.getId());
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean removeStructure(BridgePartData bridgePart) {
/* 1515 */     return this.collisionView.remove(bridgePart.getId());
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean addStructure(RoofData roof) {
/* 1521 */     if (roof.roofState == StructureConstants.FloorState.COMPLETED) {
/*      */       
/* 1523 */       int width = 4;
/* 1524 */       float thickness = 1000.0F;
/* 1525 */       int x = roof.getTileX();
/* 1526 */       int y = roof.getTileY();
/*      */       
/* 1528 */       Point3f min = new Point3f(0.0F, 0.0F, 0.0F);
/* 1529 */       Point3f max = new Point3f(4.0F, 1000.0F, 4.0F);
/* 1530 */       Matrix4f slope = new Matrix4f();
/* 1531 */       slope.setIdentity();
/* 1532 */       addBox((StructureData)roof, min, max, slope, x, y, roof.getLayer());
/*      */     } 
/*      */     
/* 1535 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean removeStructure(RoofData roof) {
/* 1541 */     return this.collisionView.remove(roof.getId());
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean addStructure(FenceData fence) {
/* 1547 */     int wTile = 4;
/* 1548 */     float eTile = 0.25F;
/* 1549 */     int floorX = fence.getTileX();
/* 1550 */     int floorY = fence.getTileY();
/* 1551 */     float thick = fence.getCollisionThickness();
/* 1552 */     float halfThickness = thick / 2.0F;
/*      */     
/* 1554 */     Matrix4f slopeMat = fence.getSlopeMatrix();
/*      */     
/* 1556 */     if (fence.isComplete()) {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1562 */       float xFrom = 0.0F;
/* 1563 */       float yFrom = 0.0F;
/* 1564 */       float xTo = 0.0F;
/* 1565 */       float yTo = 0.0F;
/*      */       
/* 1567 */       if (fence.getTileY() == fence.getTileYEnd()) {
/*      */         
/* 1569 */         xFrom = -0.25F;
/* 1570 */         xTo = 4.25F;
/* 1571 */         yFrom = 0.0F - halfThickness;
/* 1572 */         yTo = halfThickness;
/*      */       }
/*      */       else {
/*      */         
/* 1576 */         xFrom = 0.0F - halfThickness;
/* 1577 */         xTo = halfThickness;
/* 1578 */         yFrom = -0.25F;
/* 1579 */         yTo = 4.25F;
/*      */       } 
/*      */       
/* 1582 */       Point3f min = new Point3f(xFrom, 0.0F, yFrom);
/* 1583 */       Point3f max = new Point3f(xTo, fence.getCollisionHeight(), yTo);
/* 1584 */       addBox((StructureData)fence, min, max, slopeMat, floorX, floorY, fence.getLayer());
/*      */     } 
/* 1586 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean removeStructure(FenceData fence) {
/* 1592 */     return this.collisionView.remove(fence.getId());
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean addStructure(StructureData structure) {
/* 1598 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void removeStructure(StructureData structure) {
/* 1604 */     this.collisionView.remove(structure.getId());
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean addMesh(long wurmId, TriangleMesh[] mesh) {
/* 1610 */     return false;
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
/*      */   public void setMayPass(FenceData fence, boolean passable) {
/* 1622 */     if (passable) {
/*      */       
/* 1624 */       removeStructure(fence);
/*      */     }
/*      */     else {
/*      */       
/* 1628 */       removeStructure(fence);
/* 1629 */       addStructure(fence);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setMayPass(WallData wall, boolean passable) {
/* 1637 */     if (passable) {
/*      */ 
/*      */       
/* 1640 */       removeStructure(wall);
/* 1641 */       addPassebleDoor(wall);
/*      */     
/*      */     }
/*      */     else {
/*      */ 
/*      */       
/* 1647 */       removeStructure(wall);
/* 1648 */       addStructure(wall);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void setMayPass(FloorData floor, boolean passable) {
/* 1655 */     if (passable) {
/*      */       
/* 1657 */       removeStructure(floor);
/*      */     }
/*      */     else {
/*      */       
/* 1661 */       addStructure(floor);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void setMayPass(BridgePartData bridgePart, boolean passable) {
/* 1668 */     if (passable) {
/*      */       
/* 1670 */       removeStructure(bridgePart);
/*      */     }
/*      */     else {
/*      */       
/* 1674 */       addStructure(bridgePart);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setPlayerSize(float f) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void addTree(TreePosition tree) {
/* 1692 */     if (!tree.willCollide()) {
/*      */       return;
/*      */     }
/*      */     
/* 1696 */     float treeRadius = Math.max(tree.getScaleX(), tree.getScaleY()) * tree.getBaseRadius();
/* 1697 */     float treeHeight = tree.getCollideHeight();
/* 1698 */     Capsule treeCapsule = Capsule.createY2(treeHeight, treeRadius, 0);
/*      */     
/* 1700 */     Transform tr = new Transform();
/* 1701 */     tr.setIdentity();
/* 1702 */     tr.origin.set(tree.getX(), tree.getH(), tree.getY());
/* 1703 */     long treeId = Tiles.getTileId(tree.getTileX(), tree.getTileY(), 0);
/* 1704 */     this.collisionView.add(new CollisionObject(treeId, tree, tr, treeCapsule), tree.getTileX(), tree.getTileY());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void removeCaveLines() {}
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void removeCaveCeiling(CaveDataBuffer cave, int x, int y) {
/* 1717 */     long id = Tiles.getTileId(x, y, 0, false);
/* 1718 */     this.collisionView.remove(id);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void addCaveCeiling(CaveDataBuffer cave, int x, int y) {
/* 1729 */     int width = 4;
/* 1730 */     long id = Tiles.getTileId(x, y, 0, false);
/*      */     
/* 1732 */     float hcNW = cave.getAdjustedCeiling(x, y);
/* 1733 */     float hcNE = cave.getAdjustedCeiling(x + 1, y + 1);
/* 1734 */     float hcSW = cave.getAdjustedCeiling(x, y + 1);
/* 1735 */     float hcSE = cave.getAdjustedCeiling(x + 1, y);
/*      */     
/* 1737 */     float minC = Math.min(Math.min(hcNW, hcNE), Math.min(hcSW, hcSE));
/* 1738 */     float maxC = Math.max(Math.max(hcNW, hcNE), Math.max(hcSW, hcSE)) + 0.1F;
/*      */     
/* 1740 */     float thickness = maxC - minC;
/* 1741 */     Matrix4f slopeMat = cave.getSlopeMatrix();
/* 1742 */     Point3f min = new Point3f(0.0F, 0.0F, 0.0F);
/* 1743 */     Point3f max = new Point3f(4.0F, thickness, 4.0F);
/*      */     
/* 1745 */     Transform tr = new Transform();
/* 1746 */     tr.setIdentity();
/* 1747 */     tr.origin.set((x * 4), minC, (y * 4));
/*      */     
/* 1749 */     ConvexHull ch = ConvexHull.createBox(min, max, -1);
/* 1750 */     ch.transform(slopeMat);
/* 1751 */     this.collisionView.add(new CollisionObject(id, cave, tr, ch), x, y);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void addOrRemoveCaveWall(CaveDataBuffer b, int x, int y) {
/* 1757 */     caveWall(b, x, y, Tiles.getBorderObjectId(x, y, 0, (byte)-1, 0, (byte)17), true, b.shouldHaveNorthWall(x, y));
/* 1758 */     caveWall(b, x, y, Tiles.getBorderObjectId(x, y, 0, (byte)-1, 1, (byte)17), false, b.shouldHaveWestWall(x, y));
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private void caveWall(CaveDataBuffer b, int x, int y, long caveWallId, boolean isNorth, boolean shouldHaveWall) {
/* 1764 */     this.collisionView.remove(caveWallId);
/* 1765 */     int wTile = 4;
/*      */     
/* 1767 */     if (shouldHaveWall) {
/*      */ 
/*      */       
/* 1770 */       float hf2 = 0.0F;
/* 1771 */       float hc2 = 0.0F;
/* 1772 */       float hf1 = b.getAdjustedFloor(x, y);
/* 1773 */       float hc1 = b.getAdjustedCeiling(x, y);
/*      */ 
/*      */       
/* 1776 */       hc1++;
/*      */       
/* 1778 */       float wThick = 0.25F;
/* 1779 */       float half = 0.125F;
/*      */       
/* 1781 */       float xFrom = 0.0F;
/* 1782 */       float yFrom = 0.0F;
/* 1783 */       float xTo = 0.0F;
/* 1784 */       float yTo = 0.0F;
/*      */       
/* 1786 */       if (isNorth) {
/*      */         
/* 1788 */         xTo = 4.0F;
/* 1789 */         yFrom = -0.125F;
/* 1790 */         yTo = 0.25F;
/* 1791 */         hf2 = b.getAdjustedFloor(x + 1, y);
/* 1792 */         hc2 = b.getAdjustedCeiling(x + 1, y);
/*      */       }
/*      */       else {
/*      */         
/* 1796 */         xFrom = -0.125F;
/* 1797 */         xTo = 0.25F;
/* 1798 */         yTo = 4.0F;
/* 1799 */         hf2 = b.getAdjustedFloor(x, y + 1);
/* 1800 */         hc2 = b.getAdjustedCeiling(x, y + 1);
/*      */       } 
/*      */ 
/*      */       
/* 1804 */       float maxDiff = Math.max(hc1 - hf1, hc2 - hf2);
/* 1805 */       float hf = hc1 - maxDiff;
/* 1806 */       float hc = hc1;
/* 1807 */       Matrix4f slopeMat = b.getSlopeMatrix(x, y, isNorth);
/*      */       
/* 1809 */       Point3f min = new Point3f(xFrom, hf, yFrom);
/* 1810 */       Point3f max = new Point3f(xTo, hc, yTo);
/*      */ 
/*      */       
/* 1813 */       Transform tr = new Transform();
/* 1814 */       tr.setIdentity();
/* 1815 */       tr.origin.set((x * 4), 0.0F, (y * 4));
/*      */       
/* 1817 */       ConvexHull ch = ConvexHull.createBox(min, max, -1);
/* 1818 */       ch.transform(slopeMat);
/* 1819 */       this.collisionView.add(new CollisionObject(caveWallId, this, tr, ch), x, y);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void renderDebug(Queue queue, int height, int width) {
/* 1826 */     Primitive p = queue.reservePrimitive();
/* 1827 */     setupSphere(p);
/* 1828 */     p.r = 0.0F; p.g = 1.0F; p.b = 0.0F; p.a = 1.0F;
/* 1829 */     queue.queue(p, Matrix.createIdentity().setTranslation(this.curPos.x - this.world.getRenderOriginX(), this.curPos.z, this.curPos.y - this.world.getRenderOriginY()).scale(0.1F));
/*      */     
/* 1831 */     Transform tr = new Transform();
/* 1832 */     Matrix4f mat = new Matrix4f();
/*      */     
/* 1834 */     for (CollisionObject obj : this.collisionView.getCurrentObjects()) {
/*      */       
/* 1836 */       if (obj.getShape() instanceof ConvexHull) {
/*      */         
/* 1838 */         ConvexHull ch = (ConvexHull)obj.getShape();
/* 1839 */         obj.getTransform(tr);
/* 1840 */         tr.getMatrix(mat);
/*      */         
/* 1842 */         p = queue.reservePrimitive();
/* 1843 */         setupConvexHull(p, ch);
/* 1844 */         p.b = 0.0F;
/* 1845 */         if (obj.getShape().getLayer() == this.world.getPlayerLayer()) {
/* 1846 */           p.r = 0.0F;
/* 1847 */           p.g = 1.0F;
/*      */         } else {
/*      */           
/* 1850 */           p.r = 1.0F;
/* 1851 */           p.g = 0.0F;
/*      */         } 
/* 1853 */         queue.queue(p, Matrix.createIdentity().fromMatrix4f(mat));
/*      */         
/*      */         continue;
/*      */       } 
/* 1857 */       obj.getTransform(tr);
/* 1858 */       renderShape(queue, obj.getShape(), tr.origin.x - this.world.getRenderOriginX(), tr.origin.y, tr.origin.z - this.world.getRenderOriginY(), 1.0F, 1.0F, 0.0F);
/*      */     } 
/*      */ 
/*      */     
/* 1862 */     renderShape(queue, this.bodyShape, this.curPos.x - this.world.getRenderOriginX(), this.curPos.z + this.bodyOffset, this.curPos.y - this.world.getRenderOriginY(), 1.0F, 0.0F, 0.0F);
/*      */   }
/*      */ 
/*      */   
/*      */   public void setupSphere(Primitive p) {
/* 1867 */     Primitive.setupLineIcosahedron(p);
/*      */   }
/*      */ 
/*      */   
/*      */   public void setupBox(Primitive p) {
/* 1872 */     Primitive.setupLineBox(p);
/*      */   }
/*      */ 
/*      */   
/*      */   public void setupConvexHull(Primitive p, ConvexHull ch) {
/* 1877 */     p.vertex = VertexBuffer.create(VertexBuffer.Usage.DEBUG, ch.pointEdges.length * 2, true, false, false, false, false, 0, 0, false, false);
/* 1878 */     p.index = null;
/* 1879 */     p.num = ch.pointEdges.length;
/* 1880 */     p.type = Primitive.Type.LINES;
/* 1881 */     p.copyStateFrom(RenderState.RENDERSTATE_DEFAULT);
/* 1882 */     p.nolight = true;
/* 1883 */     p.nofog = true;
/* 1884 */     p.texture[0] = null;
/* 1885 */     p.destroyBuffers = true;
/*      */     
/* 1887 */     FloatBuffer vbuf = p.vertex.lock();
/* 1888 */     for (int i = 0; i < ch.pointEdges.length / 2; i++) {
/*      */       
/* 1890 */       Point3f p1 = ch.pointEdges[i * 2 + 0];
/* 1891 */       Point3f p2 = ch.pointEdges[i * 2 + 1];
/* 1892 */       vbuf.put(p1.x - this.world.getRenderOriginX());
/* 1893 */       vbuf.put(p1.y);
/* 1894 */       vbuf.put(p1.z - this.world.getRenderOriginY());
/* 1895 */       vbuf.put(p2.x - this.world.getRenderOriginX());
/* 1896 */       vbuf.put(p2.y);
/* 1897 */       vbuf.put(p2.z - this.world.getRenderOriginY());
/*      */     } 
/* 1899 */     vbuf.clear();
/* 1900 */     p.vertex.unlock();
/*      */   }
/*      */ 
/*      */   
/*      */   public void renderShape(Queue queue, Shape shape, float x, float y, float z, float r, float g, float b) {
/* 1905 */     Matrix modelMatrix = Matrix.createIdentity().setTranslation(x, y, z);
/* 1906 */     if (shape instanceof ConvexHull) {
/*      */       
/* 1908 */       Primitive p = queue.reservePrimitive();
/* 1909 */       setupConvexHull(p, (ConvexHull)shape);
/* 1910 */       p.r = r; p.g = g; p.b = b; p.a = 1.0F;
/* 1911 */       queue.queue(p, modelMatrix);
/*      */     }
/* 1913 */     else if (shape instanceof Sphere) {
/*      */       
/* 1915 */       Sphere sphere = (Sphere)shape;
/* 1916 */       Primitive p = queue.reservePrimitive();
/* 1917 */       setupSphere(p);
/* 1918 */       p.r = r; p.g = g; p.b = b; p.a = 1.0F;
/* 1919 */       modelMatrix.scale(sphere.getRadius());
/* 1920 */       queue.queue(p, modelMatrix);
/*      */     }
/* 1922 */     else if (shape instanceof Capsule) {
/*      */       
/* 1924 */       Capsule capsule = (Capsule)shape;
/* 1925 */       Point3f p1 = capsule.getPoint1(new Point3f());
/* 1926 */       Point3f p2 = capsule.getPoint2(new Point3f());
/*      */       
/* 1928 */       Primitive p = queue.reservePrimitive();
/* 1929 */       setupSphere(p);
/* 1930 */       p.r = r; p.g = g; p.b = b; p.a = 1.0F;
/* 1931 */       modelMatrix.setTranslation(x + p1.x, y + p1.y, z + p1.z);
/* 1932 */       modelMatrix.scale(capsule.getRadius());
/* 1933 */       queue.queue(p, modelMatrix);
/*      */       
/* 1935 */       p = queue.reservePrimitive();
/* 1936 */       setupSphere(p);
/* 1937 */       p.r = r; p.g = g; p.b = b; p.a = 1.0F;
/* 1938 */       modelMatrix = Matrix.createIdentity();
/* 1939 */       modelMatrix.setTranslation(x + p2.x, y + p2.y, z + p2.z);
/* 1940 */       modelMatrix.scale(capsule.getRadius());
/* 1941 */       queue.queue(p, modelMatrix);
/*      */     }
/*      */     else {
/*      */       
/* 1945 */       BoundingBox bbox = shape.getBoundingBox(new BoundingBox());
/* 1946 */       Point3f min = bbox.getMin(new Point3f());
/* 1947 */       Point3f max = bbox.getMax(new Point3f());
/* 1948 */       Primitive p = queue.reservePrimitive();
/* 1949 */       setupBox(p);
/* 1950 */       max.sub((Tuple3f)min);
/* 1951 */       p.r = r; p.g = g; p.b = b; p.a = 1.0F;
/* 1952 */       modelMatrix.scaleNonUniform(max.x, max.y, max.z);
/* 1953 */       queue.queue(p, modelMatrix);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Vector3f getCollisionVector() {
/* 1960 */     return new Vector3f();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isOnFloor() {
/* 1966 */     return this.onFloor;
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\collision\advanced\CollisionManagerAdvanced.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */