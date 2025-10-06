package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaString;

public class glsl_ListOfBool extends SchemaString {
  public glsl_ListOfBool() {}
  
  public glsl_ListOfBool(String paramString) {
    super(paramString);
    validate();
  }
  
  public glsl_ListOfBool(SchemaString paramSchemaString) {
    super(paramSchemaString);
    validate();
  }
  
  public void validate() {}
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\glsl_ListOfBool.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */