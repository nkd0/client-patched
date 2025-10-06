package com.bulletphysics.collision.narrowphase;

import com.bulletphysics.collision.shapes.ConvexShape;
import com.bulletphysics.linearmath.IDebugDraw;
import com.bulletphysics.linearmath.Transform;
import javax.vecmath.Vector3f;

public abstract class ConvexPenetrationDepthSolver {
  public abstract boolean calcPenDepth(SimplexSolverInterface paramSimplexSolverInterface, ConvexShape paramConvexShape1, ConvexShape paramConvexShape2, Transform paramTransform1, Transform paramTransform2, Vector3f paramVector3f1, Vector3f paramVector3f2, Vector3f paramVector3f3, IDebugDraw paramIDebugDraw);
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\bulletphysics\collision\narrowphase\ConvexPenetrationDepthSolver.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */