package com.wurmonline.client.renderer.model;

public interface AnimationData {
  String getName();
  
  float getLength();
  
  void apply(float paramFloat);
  
  void addToModel();
  
  void removeFromModel();
  
  boolean shouldLoop();
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\model\AnimationData.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */