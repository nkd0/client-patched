package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaInteger;

public class uint extends SchemaInteger {
  public uint() {}
  
  public uint(String paramString) {
    super(paramString);
    validate();
  }
  
  public uint(SchemaInteger paramSchemaInteger) {
    super(paramSchemaInteger);
    validate();
  }
  
  public void validate() {}
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schem\\uint.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */