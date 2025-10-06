package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaBoolean;

public class glsl_bool extends SchemaBoolean {
  public glsl_bool() {}
  
  public glsl_bool(String paramString) {
    super(paramString);
    validate();
  }
  
  public glsl_bool(SchemaBoolean paramSchemaBoolean) {
    super(paramSchemaBoolean);
    validate();
  }
  
  public void validate() {}
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\glsl_bool.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */