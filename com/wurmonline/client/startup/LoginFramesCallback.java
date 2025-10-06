package com.wurmonline.client.startup;

import java.awt.Frame;
import java.util.List;

public interface LoginFramesCallback {
  void setPacksReady(List<String> paramList);
  
  void checkEnabled();
  
  Frame getFrame();
  
  void configChanged();
  
  void setPackChangelog(String paramString);
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\startup\LoginFramesCallback.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */