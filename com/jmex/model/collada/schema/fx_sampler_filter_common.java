package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaNMToken;
import com.jmex.xml.xml.XmlException;

public class fx_sampler_filter_common extends SchemaNMToken {
  public static final int ENONE = 0;
  
  public static final int ENEAREST = 1;
  
  public static final int ELINEAR = 2;
  
  public static final int ENEAREST_MIPMAP_NEAREST = 3;
  
  public static final int ELINEAR_MIPMAP_NEAREST = 4;
  
  public static final int ENEAREST_MIPMAP_LINEAR = 5;
  
  public static final int ELINEAR_MIPMAP_LINEAR = 6;
  
  public static String[] sEnumValues = new String[] { "NONE", "NEAREST", "LINEAR", "NEAREST_MIPMAP_NEAREST", "LINEAR_MIPMAP_NEAREST", "NEAREST_MIPMAP_LINEAR", "LINEAR_MIPMAP_LINEAR" };
  
  public fx_sampler_filter_common() {}
  
  public fx_sampler_filter_common(String paramString) {
    super(paramString);
    validate();
  }
  
  public fx_sampler_filter_common(SchemaNMToken paramSchemaNMToken) {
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
      throw new XmlException("Value of fx_sampler_filter_common is invalid."); 
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\fx_sampler_filter_common.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */