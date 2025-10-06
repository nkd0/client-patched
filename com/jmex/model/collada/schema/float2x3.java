package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaString;

public class float2x3 extends ListOfFloats {
  public float2x3() {}
  
  public float2x3(String paramString) {
    super(paramString);
    validate();
  }
  
  public float2x3(SchemaString paramSchemaString) {
    super(paramSchemaString);
    validate();
  }
  
  public void validate() {}
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\float2x3.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */