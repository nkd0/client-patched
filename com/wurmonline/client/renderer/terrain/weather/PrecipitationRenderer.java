package com.wurmonline.client.renderer.terrain.weather;

import com.wurmonline.client.game.World;
import com.wurmonline.client.renderer.backend.Queue;

public interface PrecipitationRenderer {
  void render(Queue paramQueue, World paramWorld);
  
  void setPrecipAmount(float paramFloat);
  
  void cleanup();
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\terrain\weather\PrecipitationRenderer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */