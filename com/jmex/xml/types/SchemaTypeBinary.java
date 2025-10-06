package com.jmex.xml.types;

public interface SchemaTypeBinary extends SchemaType {
  public static final int BINARY_VALUE_UNDEFINED = -1;
  
  public static final int BINARY_VALUE_BASE64 = 0;
  
  public static final int BINARY_VALUE_HEX = 1;
  
  int binaryType();
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\xml\types\SchemaTypeBinary.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */