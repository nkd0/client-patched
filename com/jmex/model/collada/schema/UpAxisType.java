package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaString;
import com.jmex.xml.xml.XmlException;

public class UpAxisType extends SchemaString {
  public static final int EX_UP = 0;
  
  public static final int EY_UP = 1;
  
  public static final int EZ_UP = 2;
  
  public static String[] sEnumValues = new String[] { "X_UP", "Y_UP", "Z_UP" };
  
  public UpAxisType() {}
  
  public UpAxisType(String paramString) {
    super(paramString);
    validate();
  }
  
  public UpAxisType(SchemaString paramSchemaString) {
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
      throw new XmlException("Value of UpAxisType is invalid."); 
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\UpAxisType.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */