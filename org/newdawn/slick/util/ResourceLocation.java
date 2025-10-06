package org.newdawn.slick.util;

import java.io.InputStream;
import java.net.URL;

public interface ResourceLocation {
  InputStream getResourceAsStream(String paramString);
  
  URL getResource(String paramString);
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\newdawn\slic\\util\ResourceLocation.class
 * Java compiler version: 4 (48.0)
 * JD-Core Version:       1.1.3
 */