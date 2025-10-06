package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaFloat;

public class glsl_float extends SchemaFloat {
  public glsl_float() {}
  
  public glsl_float(String paramString) {
    super(paramString);
    validate();
  }
  
  public glsl_float(SchemaFloat paramSchemaFloat) {
    super(paramSchemaFloat);
    validate();
  }
  
  public void validate() {}
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\glsl_float.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */