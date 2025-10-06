package com.wurmonline.client.renderer.gui;

interface InputFieldListener {
  void handleInput(String paramString);
  
  void handleInputChanged(WurmInputField paramWurmInputField, String paramString);
  
  void handleEscape(WurmInputField paramWurmInputField);
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\InputFieldListener.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */