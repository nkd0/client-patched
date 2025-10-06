package org.lwjgl.util.glu;

public interface GLUtessellatorCallback {
  void begin(int paramInt);
  
  void beginData(int paramInt, Object paramObject);
  
  void edgeFlag(boolean paramBoolean);
  
  void edgeFlagData(boolean paramBoolean, Object paramObject);
  
  void vertex(Object paramObject);
  
  void vertexData(Object paramObject1, Object paramObject2);
  
  void end();
  
  void endData(Object paramObject);
  
  void combine(double[] paramArrayOfdouble, Object[] paramArrayOfObject1, float[] paramArrayOffloat, Object[] paramArrayOfObject2);
  
  void combineData(double[] paramArrayOfdouble, Object[] paramArrayOfObject1, float[] paramArrayOffloat, Object[] paramArrayOfObject2, Object paramObject);
  
  void error(int paramInt);
  
  void errorData(int paramInt, Object paramObject);
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\lwjg\\util\glu\GLUtessellatorCallback.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */