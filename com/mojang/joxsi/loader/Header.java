package com.mojang.joxsi.loader;

import java.io.Serializable;

public class Header implements Serializable {
  public int majorVersion;
  
  public int minorVersion;
  
  public String formatType;
  
  public String compressionType;
  
  public int floatSize;
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\mojang\joxsi\loader\Header.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */