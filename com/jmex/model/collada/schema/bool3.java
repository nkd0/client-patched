package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaString;

public class bool3 extends ListOfBools {
  public bool3() {}
  
  public bool3(String paramString) {
    super(paramString);
    validate();
  }
  
  public bool3(SchemaString paramSchemaString) {
    super(paramSchemaString);
    validate();
  }
  
  public void validate() {}
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\bool3.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */