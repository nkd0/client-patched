package org.newdawn.slick.loading;

import java.io.IOException;

public interface DeferredResource {
  void load() throws IOException;
  
  String getDescription();
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\newdawn\slick\loading\DeferredResource.class
 * Java compiler version: 4 (48.0)
 * JD-Core Version:       1.1.3
 */