package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaNMToken;
import com.jmex.xml.xml.XmlException;

public class SpringType extends SchemaNMToken {
  public static final int ELINEAR = 0;
  
  public static final int EANGULAR = 1;
  
  public static String[] sEnumValues = new String[] { "LINEAR", "ANGULAR" };
  
  public SpringType() {}
  
  public SpringType(String paramString) {
    super(paramString);
    validate();
  }
  
  public SpringType(SchemaNMToken paramSchemaNMToken) {
    super(paramSchemaNMToken);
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
      throw new XmlException("Value of SpringType is invalid."); 
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\SpringType.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */