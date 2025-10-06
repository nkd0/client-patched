package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaToken;

public class glsl_identifier extends SchemaToken {
  public glsl_identifier() {}
  
  public glsl_identifier(String paramString) {
    super(paramString);
    validate();
  }
  
  public glsl_identifier(SchemaToken paramSchemaToken) {
    super(paramSchemaToken);
    validate();
  }
  
  public void validate() {}
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\glsl_identifier.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */