package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaNMToken;
import com.jmex.xml.xml.XmlException;

public class gles_sampler_wrap extends SchemaNMToken {
  public static final int EREPEAT = 0;
  
  public static final int ECLAMP = 1;
  
  public static final int ECLAMP_TO_EDGE = 2;
  
  public static final int EMIRRORED_REPEAT = 3;
  
  public static String[] sEnumValues = new String[] { "REPEAT", "CLAMP", "CLAMP_TO_EDGE", "MIRRORED_REPEAT" };
  
  public gles_sampler_wrap() {}
  
  public gles_sampler_wrap(String paramString) {
    super(paramString);
    validate();
  }
  
  public gles_sampler_wrap(SchemaNMToken paramSchemaNMToken) {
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
      throw new XmlException("Value of gles_sampler_wrap is invalid."); 
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\gles_sampler_wrap.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */