package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaString;
import com.jmex.xml.xml.XmlException;

public class gles_texcombiner_operandRGB_enums extends gl_blend_type {
  public static final int ESRC_COLOR = 0;
  
  public static final int EONE_MINUS_SRC_COLOR = 1;
  
  public static final int ESRC_ALPHA = 2;
  
  public static final int EONE_MINUS_SRC_ALPHA = 3;
  
  public static String[] sEnumValues = new String[] { "SRC_COLOR", "ONE_MINUS_SRC_COLOR", "SRC_ALPHA", "ONE_MINUS_SRC_ALPHA" };
  
  public gles_texcombiner_operandRGB_enums() {}
  
  public gles_texcombiner_operandRGB_enums(String paramString) {
    super(paramString);
    validate();
  }
  
  public gles_texcombiner_operandRGB_enums(SchemaString paramSchemaString) {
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
      throw new XmlException("Value of gles_texcombiner_operandRGB_enums is invalid."); 
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\gles_texcombiner_operandRGB_enums.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */