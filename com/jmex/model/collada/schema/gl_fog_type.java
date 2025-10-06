package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaString;
import com.jmex.xml.xml.XmlException;

public class gl_fog_type extends SchemaString {
  public static final int ELINEAR = 0;
  
  public static final int EEXP = 1;
  
  public static final int EEXP2 = 2;
  
  public static String[] sEnumValues = new String[] { "LINEAR", "EXP", "EXP2" };
  
  public gl_fog_type() {}
  
  public gl_fog_type(String paramString) {
    super(paramString);
    validate();
  }
  
  public gl_fog_type(SchemaString paramSchemaString) {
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
      throw new XmlException("Value of gl_fog_type is invalid."); 
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\gl_fog_type.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */