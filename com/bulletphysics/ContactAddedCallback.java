package com.bulletphysics;

import com.bulletphysics.collision.dispatch.CollisionObject;
import com.bulletphysics.collision.narrowphase.ManifoldPoint;

public abstract class ContactAddedCallback {
  public abstract boolean contactAdded(ManifoldPoint paramManifoldPoint, CollisionObject paramCollisionObject1, int paramInt1, int paramInt2, CollisionObject paramCollisionObject2, int paramInt3, int paramInt4);
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\bulletphysics\ContactAddedCallback.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */