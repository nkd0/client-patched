package com.wurmonline.client.renderer.model;

public interface ModelLoadListener {
  boolean wantNewModelCopy();
  
  void modelLoaded(ModelResourceWrapper paramModelResourceWrapper);
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\model\ModelLoadListener.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */