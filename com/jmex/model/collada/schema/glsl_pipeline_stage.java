package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaString;
import com.jmex.xml.xml.XmlException;

public class glsl_pipeline_stage extends SchemaString {
  public static final int EVERTEXPROGRAM = 0;
  
  public static final int EFRAGMENTPROGRAM = 1;
  
  public static String[] sEnumValues = new String[] { "VERTEXPROGRAM", "FRAGMENTPROGRAM" };
  
  public glsl_pipeline_stage() {}
  
  public glsl_pipeline_stage(String paramString) {
    super(paramString);
    validate();
  }
  
  public glsl_pipeline_stage(SchemaString paramSchemaString) {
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
      throw new XmlException("Value of glsl_pipeline_stage is invalid."); 
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\glsl_pipeline_stage.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */