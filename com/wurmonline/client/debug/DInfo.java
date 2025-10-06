package com.wurmonline.client.debug;

import java.util.List;

public interface DInfo {
  String getCurrent();
  
  String getAverage();
  
  String getMaximum();
  
  String getDescription();
  
  List<DInfo> getChildren();
  
  int compareToByCurrent(DInfo paramDInfo);
  
  int compareToByAverage(DInfo paramDInfo);
  
  int compareToByMaximum(DInfo paramDInfo);
  
  void addChild(DInfo paramDInfo);
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\debug\DInfo.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */