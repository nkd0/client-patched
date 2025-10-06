package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaString;

public class cg_float2x2 extends cg_ListOfFloat {
  public cg_float2x2() {}
  
  public cg_float2x2(String paramString) {
    super(paramString);
    validate();
  }
  
  public cg_float2x2(SchemaString paramSchemaString) {
    super(paramSchemaString);
    validate();
  }
  
  public void validate() {}
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\cg_float2x2.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */