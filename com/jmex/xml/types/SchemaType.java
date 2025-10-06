package com.jmex.xml.types;

import java.io.Serializable;

public interface SchemaType extends Cloneable, Comparable, Serializable {
  void parse(String paramString);
  
  void setNull();
  
  void setEmpty();
  
  boolean booleanValue();
  
  boolean isEmpty();
  
  boolean isNull();
  
  String toString();
  
  int length();
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\xml\types\SchemaType.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */