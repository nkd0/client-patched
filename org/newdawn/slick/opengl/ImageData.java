package org.newdawn.slick.opengl;

import java.nio.ByteBuffer;

public interface ImageData {
  int getDepth();
  
  int getWidth();
  
  int getHeight();
  
  int getTexWidth();
  
  int getTexHeight();
  
  ByteBuffer getImageBufferData();
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\newdawn\slick\opengl\ImageData.class
 * Java compiler version: 4 (48.0)
 * JD-Core Version:       1.1.3
 */