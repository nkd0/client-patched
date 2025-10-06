package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaString;
import com.jmex.xml.xml.XmlException;

public class gl_front_face_type extends SchemaString {
  public static final int ECW = 0;
  
  public static final int ECCW = 1;
  
  public static String[] sEnumValues = new String[] { "CW", "CCW" };
  
  public gl_front_face_type() {}
  
  public gl_front_face_type(String paramString) {
    super(paramString);
    validate();
  }
  
  public gl_front_face_type(SchemaString paramSchemaString) {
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
      throw new XmlException("Value of gl_front_face_type is invalid."); 
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\gl_front_face_type.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */