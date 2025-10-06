package org.newdawn.slick.openal;

import java.io.IOException;

interface AudioInputStream {
  int getChannels();
  
  int getRate();
  
  int read() throws IOException;
  
  int read(byte[] paramArrayOfbyte) throws IOException;
  
  int read(byte[] paramArrayOfbyte, int paramInt1, int paramInt2) throws IOException;
  
  boolean atEnd();
  
  void close() throws IOException;
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\newdawn\slick\openal\AudioInputStream.class
 * Java compiler version: 4 (48.0)
 * JD-Core Version:       1.1.3
 */