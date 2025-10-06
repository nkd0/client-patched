package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaDouble;

public class float2 extends SchemaDouble {
  public float2() {}
  
  public float2(String paramString) {
    super(paramString);
    validate();
  }
  
  public float2(SchemaDouble paramSchemaDouble) {
    super(paramSchemaDouble);
    validate();
  }
  
  public void validate() {}
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\float2.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */