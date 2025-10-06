package com.bulletphysics.collision.broadphase;

public abstract class OverlappingPairCallback {
  public abstract BroadphasePair addOverlappingPair(BroadphaseProxy paramBroadphaseProxy1, BroadphaseProxy paramBroadphaseProxy2);
  
  public abstract Object removeOverlappingPair(BroadphaseProxy paramBroadphaseProxy1, BroadphaseProxy paramBroadphaseProxy2, Dispatcher paramDispatcher);
  
  public abstract void removeOverlappingPairsContainingProxy(BroadphaseProxy paramBroadphaseProxy, Dispatcher paramDispatcher);
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\bulletphysics\collision\broadphase\OverlappingPairCallback.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */