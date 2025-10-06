package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaString;

public class glsl_float4x4 extends glsl_ListOfFloat {
  public glsl_float4x4() {}
  
  public glsl_float4x4(String paramString) {
    super(paramString);
    validate();
  }
  
  public glsl_float4x4(SchemaString paramSchemaString) {
    super(paramSchemaString);
    validate();
  }
  
  public void validate() {}
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\glsl_float4x4.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */