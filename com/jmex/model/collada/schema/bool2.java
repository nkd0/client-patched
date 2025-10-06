package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaString;

public class bool2 extends ListOfBools {
  public bool2() {}
  
  public bool2(String paramString) {
    super(paramString);
    validate();
  }
  
  public bool2(SchemaString paramSchemaString) {
    super(paramSchemaString);
    validate();
  }
  
  public void validate() {}
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\bool2.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */