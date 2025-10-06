package com.wurmonline.client.renderer.gui;

public interface ChatManager {
  String getName();
  
  void gameTick();
  
  void clearCurrentWindow();
  
  void clearAllWindows();
  
  AbstractTab getActiveTab();
  
  void setActiveTab(AbstractTab paramAbstractTab, boolean paramBoolean);
  
  AbstractTab getTab(String paramString);
  
  void openTab(AbstractTab paramAbstractTab);
  
  void closeTab(AbstractTab paramAbstractTab);
  
  void tabClosing(AbstractTab paramAbstractTab);
  
  boolean isMinimized();
  
  void selectDefault();
  
  void handleInput(String paramString);
  
  void unselectManager();
  
  HeadsUpDisplay getHud();
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\ChatManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */