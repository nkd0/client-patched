package com.bulletphysics.collision.dispatch;

import com.bulletphysics.collision.broadphase.BroadphasePair;
import com.bulletphysics.collision.broadphase.DispatcherInfo;

public abstract class NearCallback {
  public abstract void handleCollision(BroadphasePair paramBroadphasePair, CollisionDispatcher paramCollisionDispatcher, DispatcherInfo paramDispatcherInfo);
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\bulletphysics\collision\dispatch\NearCallback.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */