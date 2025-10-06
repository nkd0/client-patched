package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaString;
import com.jmex.xml.xml.XmlException;

public class gl_stencil_op_type extends SchemaString {
  public static final int EKEEP = 0;
  
  public static final int EZERO = 1;
  
  public static final int EREPLACE = 2;
  
  public static final int EINCR = 3;
  
  public static final int EDECR = 4;
  
  public static final int EINVERT = 5;
  
  public static final int EINCR_WRAP = 6;
  
  public static final int EDECR_WRAP = 7;
  
  public static String[] sEnumValues = new String[] { "KEEP", "ZERO", "REPLACE", "INCR", "DECR", "INVERT", "INCR_WRAP", "DECR_WRAP" };
  
  public gl_stencil_op_type() {}
  
  public gl_stencil_op_type(String paramString) {
    super(paramString);
    validate();
  }
  
  public gl_stencil_op_type(SchemaString paramSchemaString) {
    super(paramSchemaString);
    validate();
  }
  
  public static int getEnumerationCount() {
    return sEnumValues.length;
  }
  
  public static String getEnumerationValue(int paramInt) {
    return sEnumValues[paramInt];
  }
  
  public static boolean isValidEnumerationValue(String paramString) {
    for (byte b = 0; b < sEnumValues.length; b++) {
      if (paramString.equals(sEnumValues[b]))
        return true; 
    } 
    return false;
  }
  
  public void validate() {
    if (!isValidEnumerationValue(toString()))
      throw new XmlException("Value of gl_stencil_op_type is invalid."); 
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\gl_stencil_op_type.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */