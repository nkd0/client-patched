package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaNMToken;
import com.jmex.xml.xml.XmlException;

public class Common_profile_param extends SchemaNMToken {
  public static final int EA = 0;
  
  public static final int EANGLE = 1;
  
  public static final int EB = 2;
  
  public static final int EDOUBLE_SIDED = 3;
  
  public static final int EG = 4;
  
  public static final int EP = 5;
  
  public static final int EQ = 6;
  
  public static final int ER = 7;
  
  public static final int ES = 8;
  
  public static final int ET = 9;
  
  public static final int ETIME = 10;
  
  public static final int EU = 11;
  
  public static final int EV = 12;
  
  public static final int EW = 13;
  
  public static final int EX = 14;
  
  public static final int EY = 15;
  
  public static final int EZ = 16;
  
  public static String[] sEnumValues = new String[] { 
      "A", "ANGLE", "B", "DOUBLE_SIDED", "G", "P", "Q", "R", "S", "T", 
      "TIME", "U", "V", "W", "X", "Y", "Z" };
  
  public Common_profile_param() {}
  
  public Common_profile_param(String paramString) {
    super(paramString);
    validate();
  }
  
  public Common_profile_param(SchemaNMToken paramSchemaNMToken) {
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
      throw new XmlException("Value of Common_profile_param is invalid."); 
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\Common_profile_param.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */