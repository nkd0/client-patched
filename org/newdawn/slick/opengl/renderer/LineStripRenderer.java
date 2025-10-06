package org.newdawn.slick.opengl.renderer;

public interface LineStripRenderer {
  void start();
  
  void end();
  
  void vertex(float paramFloat1, float paramFloat2);
  
  void color(float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4);
  
  void setWidth(float paramFloat);
  
  void setAntiAlias(boolean paramBoolean);
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\newdawn\slick\opengl\renderer\LineStripRenderer.class
 * Java compiler version: 4 (48.0)
 * JD-Core Version:       1.1.3
 */