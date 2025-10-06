package com.wurmonline.client.collision;

import com.wurmonline.client.game.CaveDataBuffer;
import com.wurmonline.client.renderer.backend.Queue;
import com.wurmonline.client.renderer.cell.TreePosition;
import com.wurmonline.client.renderer.model.collada.importer.TriangleMesh;
import com.wurmonline.client.renderer.structures.BridgePartData;
import com.wurmonline.client.renderer.structures.FenceData;
import com.wurmonline.client.renderer.structures.FloorData;
import com.wurmonline.client.renderer.structures.RoofData;
import com.wurmonline.client.renderer.structures.StructureData;
import com.wurmonline.client.renderer.structures.WallData;
import javax.vecmath.Vector3f;

public interface CollisionManager {
  void rigCollidables(float paramFloat1, float paramFloat2, int paramInt1, boolean paramBoolean1, boolean paramBoolean2, int paramInt2, Vector3f paramVector3f);
  
  void moveObject(long paramLong, Vector3f paramVector3f);
  
  void stepSimulation(boolean paramBoolean, float paramFloat);
  
  void clear();
  
  Vector3f getObjectPosition(long paramLong);
  
  void removeTree(TreePosition paramTreePosition);
  
  boolean addStructure(WallData paramWallData);
  
  boolean removeStructure(WallData paramWallData);
  
  boolean addStructure(FloorData paramFloorData);
  
  boolean removeStructure(FloorData paramFloorData);
  
  boolean addStructure(BridgePartData paramBridgePartData);
  
  boolean removeStructure(BridgePartData paramBridgePartData);
  
  boolean addStructure(RoofData paramRoofData);
  
  boolean removeStructure(RoofData paramRoofData);
  
  boolean addStructure(FenceData paramFenceData);
  
  boolean removeStructure(FenceData paramFenceData);
  
  boolean addStructure(StructureData paramStructureData);
  
  void removeStructure(StructureData paramStructureData);
  
  boolean addMesh(long paramLong, TriangleMesh[] paramArrayOfTriangleMesh);
  
  void removeMesh(long paramLong);
  
  void addCaveCeiling(CaveDataBuffer paramCaveDataBuffer, int paramInt1, int paramInt2);
  
  void removeCaveCeiling(CaveDataBuffer paramCaveDataBuffer, int paramInt1, int paramInt2);
  
  void setMayPass(FenceData paramFenceData, boolean paramBoolean);
  
  void setMayPass(WallData paramWallData, boolean paramBoolean);
  
  void setMayPass(FloorData paramFloorData, boolean paramBoolean);
  
  void setMayPass(BridgePartData paramBridgePartData, boolean paramBoolean);
  
  void setPlayerSize(float paramFloat);
  
  void addTree(TreePosition paramTreePosition);
  
  void removeCaveLines();
  
  void addOrRemoveCaveWall(CaveDataBuffer paramCaveDataBuffer, int paramInt1, int paramInt2);
  
  void renderDebug(Queue paramQueue, int paramInt1, int paramInt2);
  
  Vector3f getCollisionVector();
  
  boolean isOnFloor();
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\collision\CollisionManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */