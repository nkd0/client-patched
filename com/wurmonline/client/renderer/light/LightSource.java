package com.wurmonline.client.renderer.light;

import com.wurmonline.client.renderer.Color;
import org.lwjgl.util.vector.Vector4f;

public interface LightSource {
  Color getLightColor(float paramFloat);
  
  Vector4f getLightPosition(float paramFloat);
  
  float getLightSize(float paramFloat);
  
  int getLightModifier(float paramFloat);
  
  boolean gameTick();
  
  int getLayer();
  
  boolean isAlive();
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\light\LightSource.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */