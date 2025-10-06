package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaNMToken;
import com.jmex.xml.xml.XmlException;

public class fx_sampler_wrap_common extends SchemaNMToken {
  public static final int ENONE = 0;
  
  public static final int EWRAP = 1;
  
  public static final int EMIRROR = 2;
  
  public static final int ECLAMP = 3;
  
  public static final int EBORDER = 4;
  
  public static String[] sEnumValues = new String[] { "NONE", "WRAP", "MIRROR", "CLAMP", "BORDER" };
  
  public fx_sampler_wrap_common() {}
  
  public fx_sampler_wrap_common(String paramString) {
    super(paramString);
    validate();
  }
  
  public fx_sampler_wrap_common(SchemaNMToken paramSchemaNMToken) {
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
      throw new XmlException("Value of fx_sampler_wrap_common is invalid."); 
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\fx_sampler_wrap_common.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */