package com.bulletphysics.collision.dispatch;

import com.bulletphysics.collision.broadphase.CollisionAlgorithm;
import com.bulletphysics.collision.broadphase.CollisionAlgorithmConstructionInfo;

public abstract class CollisionAlgorithmCreateFunc {
  public boolean swapped;
  
  public abstract CollisionAlgorithm createCollisionAlgorithm(CollisionAlgorithmConstructionInfo paramCollisionAlgorithmConstructionInfo, CollisionObject paramCollisionObject1, CollisionObject paramCollisionObject2);
  
  public abstract void releaseCollisionAlgorithm(CollisionAlgorithm paramCollisionAlgorithm);
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\bulletphysics\collision\dispatch\CollisionAlgorithmCreateFunc.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */