package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaNMToken;
import com.jmex.xml.xml.XmlException;

public class fx_modifier_enum_common extends SchemaNMToken {
  public static final int ECONST = 0;
  
  public static final int EUNIFORM = 1;
  
  public static final int EVARYING = 2;
  
  public static final int ESTATIC = 3;
  
  public static final int EVOLATILE = 4;
  
  public static final int EEXTERN = 5;
  
  public static final int ESHARED = 6;
  
  public static String[] sEnumValues = new String[] { "CONST", "UNIFORM", "VARYING", "STATIC", "VOLATILE", "EXTERN", "SHARED" };
  
  public fx_modifier_enum_common() {}
  
  public fx_modifier_enum_common(String paramString) {
    super(paramString);
    validate();
  }
  
  public fx_modifier_enum_common(SchemaNMToken paramSchemaNMToken) {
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
      throw new XmlException("Value of fx_modifier_enum_common is invalid."); 
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\fx_modifier_enum_common.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */