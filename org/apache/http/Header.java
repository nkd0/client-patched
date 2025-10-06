package org.apache.http;

public interface Header {
  String getName();
  
  String getValue();
  
  HeaderElement[] getElements() throws ParseException;
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\apache\http\Header.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */