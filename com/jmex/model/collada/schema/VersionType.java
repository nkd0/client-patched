package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaString;
import com.jmex.xml.xml.XmlException;

public class VersionType extends SchemaString {
  public static final int E1_4_0 = 0;
  
  public static final int E1_4_1 = 1;
  
  public static String[] sEnumValues = new String[] { "1.4.0", "1.4.1" };
  
  public VersionType() {}
  
  public VersionType(String paramString) {
    super(paramString);
    validate();
  }
  
  public VersionType(SchemaString paramSchemaString) {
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
      throw new XmlException("Value of VersionType is invalid."); 
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\VersionType.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */