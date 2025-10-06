package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaString;

public class float3x4 extends ListOfFloats {
  public float3x4() {}
  
  public float3x4(String paramString) {
    super(paramString);
    validate();
  }
  
  public float3x4(SchemaString paramSchemaString) {
    super(paramSchemaString);
    validate();
  }
  
  public void validate() {}
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\float3x4.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */