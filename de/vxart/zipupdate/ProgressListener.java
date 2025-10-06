package de.vxart.zipupdate;

public interface ProgressListener {
  void init(String paramString);
  
  void init(String paramString, int paramInt1, int paramInt2);
  
  void update(int paramInt);
  
  int getProgress();
  
  void label(String paramString);
  
  void finish();
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\de\vxart\zipupdate\ProgressListener.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */