package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaString;

public class fx_color_common extends float4 {
  public fx_color_common() {}
  
  public fx_color_common(String paramString) {
    super(paramString);
    validate();
  }
  
  public fx_color_common(SchemaString paramSchemaString) {
    super(paramSchemaString);
    validate();
  }
  
  public void validate() {}
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\fx_color_common.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */