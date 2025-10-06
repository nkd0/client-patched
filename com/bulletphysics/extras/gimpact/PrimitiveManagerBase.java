package com.bulletphysics.extras.gimpact;

abstract class PrimitiveManagerBase {
  public abstract boolean is_trimesh();
  
  public abstract int get_primitive_count();
  
  public abstract void get_primitive_box(int paramInt, BoxCollision.AABB paramAABB);
  
  public abstract void get_primitive_triangle(int paramInt, PrimitiveTriangle paramPrimitiveTriangle);
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\bulletphysics\extras\gimpact\PrimitiveManagerBase.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */