package com.wurmonline.client.renderer.terrain.sky;

import com.wurmonline.client.renderer.backend.Queue;

public interface CloudRenderer {
  void render(Queue paramQueue);
  
  void renderCloudShadows();
  
  void tick();
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\terrain\sky\CloudRenderer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */