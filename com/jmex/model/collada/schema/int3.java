package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaString;

public class int3 extends ListOfInts {
  public int3() {}
  
  public int3(String paramString) {
    super(paramString);
    validate();
  }
  
  public int3(SchemaString paramSchemaString) {
    super(paramSchemaString);
    validate();
  }
  
  public void validate() {}
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\int3.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */