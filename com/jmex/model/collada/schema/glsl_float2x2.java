package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaString;

public class glsl_float2x2 extends glsl_ListOfFloat {
  public glsl_float2x2() {}
  
  public glsl_float2x2(String paramString) {
    super(paramString);
    validate();
  }
  
  public glsl_float2x2(SchemaString paramSchemaString) {
    super(paramSchemaString);
    validate();
  }
  
  public void validate() {}
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\glsl_float2x2.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */