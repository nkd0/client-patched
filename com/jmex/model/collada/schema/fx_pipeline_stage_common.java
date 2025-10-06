package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaString;
import com.jmex.xml.xml.XmlException;

public class fx_pipeline_stage_common extends SchemaString {
  public static final int EVERTEXPROGRAM = 0;
  
  public static final int EFRAGMENTPROGRAM = 1;
  
  public static final int EVERTEXSHADER = 2;
  
  public static final int EPIXELSHADER = 3;
  
  public static String[] sEnumValues = new String[] { "VERTEXPROGRAM", "FRAGMENTPROGRAM", "VERTEXSHADER", "PIXELSHADER" };
  
  public fx_pipeline_stage_common() {}
  
  public fx_pipeline_stage_common(String paramString) {
    super(paramString);
    validate();
  }
  
  public fx_pipeline_stage_common(SchemaString paramSchemaString) {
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
      throw new XmlException("Value of fx_pipeline_stage_common is invalid."); 
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\fx_pipeline_stage_common.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */