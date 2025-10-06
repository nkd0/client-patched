package com.bulletphysics.collision.broadphase;

import com.bulletphysics.util.ObjectArrayList;

public abstract class OverlappingPairCache extends OverlappingPairCallback {
  public abstract ObjectArrayList<BroadphasePair> getOverlappingPairArray();
  
  public abstract void cleanOverlappingPair(BroadphasePair paramBroadphasePair, Dispatcher paramDispatcher);
  
  public abstract int getNumOverlappingPairs();
  
  public abstract void cleanProxyFromPairs(BroadphaseProxy paramBroadphaseProxy, Dispatcher paramDispatcher);
  
  public abstract void setOverlapFilterCallback(OverlapFilterCallback paramOverlapFilterCallback);
  
  public abstract void processAllOverlappingPairs(OverlapCallback paramOverlapCallback, Dispatcher paramDispatcher);
  
  public abstract BroadphasePair findPair(BroadphaseProxy paramBroadphaseProxy1, BroadphaseProxy paramBroadphaseProxy2);
  
  public abstract boolean hasDeferredRemoval();
  
  public abstract void setInternalGhostPairCallback(OverlappingPairCallback paramOverlappingPairCallback);
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\bulletphysics\collision\broadphase\OverlappingPairCache.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */