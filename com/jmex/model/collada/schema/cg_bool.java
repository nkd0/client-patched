package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaBoolean;

public class cg_bool extends SchemaBoolean {
  public cg_bool() {}
  
  public cg_bool(String paramString) {
    super(paramString);
    validate();
  }
  
  public cg_bool(SchemaBoolean paramSchemaBoolean) {
    super(paramSchemaBoolean);
    validate();
  }
  
  public void validate() {}
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\cg_bool.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */