package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaToken;
import com.jmex.xml.xml.XmlException;

public class gles_texcombiner_source_enums extends SchemaToken {
  public static final int ETEXTURE = 0;
  
  public static final int ECONSTANT = 1;
  
  public static final int EPRIMARY = 2;
  
  public static final int EPREVIOUS = 3;
  
  public static String[] sEnumValues = new String[] { "TEXTURE", "CONSTANT", "PRIMARY", "PREVIOUS" };
  
  public gles_texcombiner_source_enums() {}
  
  public gles_texcombiner_source_enums(String paramString) {
    super(paramString);
    validate();
  }
  
  public gles_texcombiner_source_enums(SchemaToken paramSchemaToken) {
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
      throw new XmlException("Value of gles_texcombiner_source_enums is invalid."); 
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\gles_texcombiner_source_enums.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */