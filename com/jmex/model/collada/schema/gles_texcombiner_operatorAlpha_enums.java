package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaToken;
import com.jmex.xml.xml.XmlException;

public class gles_texcombiner_operatorAlpha_enums extends SchemaToken {
  public static final int EREPLACE = 0;
  
  public static final int EMODULATE = 1;
  
  public static final int EADD = 2;
  
  public static final int EADD_SIGNED = 3;
  
  public static final int EINTERPOLATE = 4;
  
  public static final int ESUBTRACT = 5;
  
  public static String[] sEnumValues = new String[] { "REPLACE", "MODULATE", "ADD", "ADD_SIGNED", "INTERPOLATE", "SUBTRACT" };
  
  public gles_texcombiner_operatorAlpha_enums() {}
  
  public gles_texcombiner_operatorAlpha_enums(String paramString) {
    super(paramString);
    validate();
  }
  
  public gles_texcombiner_operatorAlpha_enums(SchemaToken paramSchemaToken) {
    super(paramSchemaToken);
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
      throw new XmlException("Value of gles_texcombiner_operatorAlpha_enums is invalid."); 
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\gles_texcombiner_operatorAlpha_enums.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */