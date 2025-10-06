package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaString;

public class gl_enumeration extends SchemaString {
  public gl_enumeration() {}
  
  public gl_enumeration(String paramString) {
    super(paramString);
    validate();
  }
  
  public gl_enumeration(SchemaString paramSchemaString) {
    super(paramSchemaString);
    validate();
  }
  
  public void validate() {}
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\gl_enumeration.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */