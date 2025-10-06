package com.bulletphysics.dynamics;

import com.bulletphysics.collision.dispatch.CollisionWorld;
import com.bulletphysics.linearmath.IDebugDraw;

public abstract class ActionInterface {
  public abstract void updateAction(CollisionWorld paramCollisionWorld, float paramFloat);
  
  public abstract void debugDraw(IDebugDraw paramIDebugDraw);
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\bulletphysics\dynamics\ActionInterface.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */