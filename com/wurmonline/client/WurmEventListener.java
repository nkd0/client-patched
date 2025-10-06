package com.wurmonline.client;

public interface WurmEventListener {
  void keyPressed(int paramInt, char paramChar);
  
  void keyTyped(char paramChar);
  
  void keyReleased(int paramInt, char paramChar);
  
  boolean mousePressed(int paramInt1, int paramInt2, int paramInt3, int paramInt4);
  
  void mouseReleased(int paramInt1, int paramInt2, int paramInt3);
  
  void mouseDragged(int paramInt1, int paramInt2);
  
  void mouseMoved(int paramInt1, int paramInt2);
  
  void mouseExited();
  
  void mouseWheeled(int paramInt1, int paramInt2, int paramInt3);
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\WurmEventListener.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */