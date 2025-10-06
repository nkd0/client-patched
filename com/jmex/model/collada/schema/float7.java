package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaString;

public class float7 extends ListOfFloats {
  public float7() {}
  
  public float7(String paramString) {
    super(paramString);
    validate();
  }
  
  public float7(SchemaString paramSchemaString) {
    super(paramSchemaString);
    validate();
  }
  
  public void validate() {}
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\float7.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */