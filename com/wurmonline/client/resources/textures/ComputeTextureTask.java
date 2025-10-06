package com.wurmonline.client.resources.textures;

import java.util.concurrent.Callable;

public interface ComputeTextureTask extends Callable<PreProcessedTextureData> {
  String getKey();
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\resources\textures\ComputeTextureTask.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */