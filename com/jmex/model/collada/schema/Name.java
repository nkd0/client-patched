package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaName;

public class Name extends SchemaName {
  public Name() {}
  
  public Name(String paramString) {
    super(paramString);
    validate();
  }
  
  public Name(SchemaName paramSchemaName) {
    super(paramSchemaName);
    validate();
  }
  
  public void validate() {}
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\Name.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */