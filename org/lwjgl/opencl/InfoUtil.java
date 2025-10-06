package org.lwjgl.opencl;

interface InfoUtil<T extends CLObject> {
  int getInfoInt(T paramT, int paramInt);
  
  long getInfoSize(T paramT, int paramInt);
  
  long[] getInfoSizeArray(T paramT, int paramInt);
  
  long getInfoLong(T paramT, int paramInt);
  
  String getInfoString(T paramT, int paramInt);
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\lwjgl\opencl\InfoUtil.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */