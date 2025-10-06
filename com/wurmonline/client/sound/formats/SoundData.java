package com.wurmonline.client.sound.formats;

import java.nio.ByteBuffer;

public interface SoundData {
  ByteBuffer getData();
  
  int getRate();
  
  int getChannels();
  
  void clear();
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\sound\formats\SoundData.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */