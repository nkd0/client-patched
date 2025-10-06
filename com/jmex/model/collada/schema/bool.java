package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaBoolean;

public class bool extends SchemaBoolean {
  public bool() {}
  
  public bool(String paramString) {
    super(paramString);
    validate();
  }
  
  public bool(SchemaBoolean paramSchemaBoolean) {
    super(paramSchemaBoolean);
    validate();
  }
  
  public void validate() {}
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\bool.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */