package org.schwering.irc.lib.ssl;

import java.security.cert.X509Certificate;

public interface SSLTrustManager {
  boolean isTrusted(X509Certificate[] paramArrayOfX509Certificate);
  
  X509Certificate[] getAcceptedIssuers();
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\schwering\irc\lib\ssl\SSLTrustManager.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */