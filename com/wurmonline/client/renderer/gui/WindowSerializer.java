package com.wurmonline.client.renderer.gui;

import com.wurmonline.client.settings.WindowPosition;

public interface WindowSerializer {
  void restorePositionHints(WindowPosition paramWindowPosition);
  
  WindowPosition createPositionHints();
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\WindowSerializer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */