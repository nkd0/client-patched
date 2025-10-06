package com.bulletphysics.collision.shapes;

import java.nio.ByteBuffer;

public class IndexedMesh {
  public int numTriangles;
  
  public ByteBuffer triangleIndexBase;
  
  public int triangleIndexStride;
  
  public int numVertices;
  
  public ByteBuffer vertexBase;
  
  public int vertexStride;
  
  public ScalarType indexType;
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\bulletphysics\collision\shapes\IndexedMesh.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */