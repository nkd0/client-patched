package com.wurmonline.client.sound.sonar;

import com.wurmonline.client.sound.sonar.sample.SonarSample;

public interface SoundProducer {
  float read(float[] paramArrayOffloat, int paramInt);
  
  void skip(int paramInt1, int paramInt2);
  
  boolean isLive();
  
  boolean isMusic();
  
  boolean isLooping();
  
  void stop();
  
  float getFadeRate();
  
  SonarSample getSample();
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\sound\sonar\SoundProducer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */