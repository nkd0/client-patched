package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaLong;

public class int2 extends SchemaLong {
  public int2() {}
  
  public int2(String paramString) {
    super(paramString);
    validate();
  }
  
  public int2(SchemaLong paramSchemaLong) {
    super(paramSchemaLong);
    validate();
  }
  
  public void validate() {}
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\int2.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */