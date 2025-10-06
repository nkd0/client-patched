package com.jmex.xml.types;

public class StringParseException extends SchemaTypeException {
  int position;
  
  public StringParseException(String paramString, int paramInt) {
    super(paramString);
    this.position = paramInt;
  }
  
  public StringParseException(Exception paramException) {
    super(paramException);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\xml\types\StringParseException.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */