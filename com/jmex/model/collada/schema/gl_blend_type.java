package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaString;
import com.jmex.xml.xml.XmlException;

public class gl_blend_type extends SchemaString {
  public static final int EZERO = 0;
  
  public static final int EONE = 1;
  
  public static final int ESRC_COLOR = 2;
  
  public static final int EONE_MINUS_SRC_COLOR = 3;
  
  public static final int EDEST_COLOR = 4;
  
  public static final int EONE_MINUS_DEST_COLOR = 5;
  
  public static final int ESRC_ALPHA = 6;
  
  public static final int EONE_MINUS_SRC_ALPHA = 7;
  
  public static final int EDST_ALPHA = 8;
  
  public static final int EONE_MINUS_DST_ALPHA = 9;
  
  public static final int ECONSTANT_COLOR = 10;
  
  public static final int EONE_MINUS_CONSTANT_COLOR = 11;
  
  public static final int ECONSTANT_ALPHA = 12;
  
  public static final int EONE_MINUS_CONSTANT_ALPHA = 13;
  
  public static final int ESRC_ALPHA_SATURATE = 14;
  
  public static String[] sEnumValues = new String[] { 
      "ZERO", "ONE", "SRC_COLOR", "ONE_MINUS_SRC_COLOR", "DEST_COLOR", "ONE_MINUS_DEST_COLOR", "SRC_ALPHA", "ONE_MINUS_SRC_ALPHA", "DST_ALPHA", "ONE_MINUS_DST_ALPHA", 
      "CONSTANT_COLOR", "ONE_MINUS_CONSTANT_COLOR", "CONSTANT_ALPHA", "ONE_MINUS_CONSTANT_ALPHA", "SRC_ALPHA_SATURATE" };
  
  public gl_blend_type() {}
  
  public gl_blend_type(String paramString) {
    super(paramString);
    validate();
  }
  
  public gl_blend_type(SchemaString paramSchemaString) {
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
      throw new XmlException("Value of gl_blend_type is invalid."); 
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\gl_blend_type.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */