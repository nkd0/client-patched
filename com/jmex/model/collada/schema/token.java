package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaToken;

public class token extends SchemaToken {
  public token() {}
  
  public token(String paramString) {
    super(paramString);
    validate();
  }
  
  public token(SchemaToken paramSchemaToken) {
    super(paramSchemaToken);
    validate();
  }
  
  public void validate() {}
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\token.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */