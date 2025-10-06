package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaString;

public class cg_ListOfFloat extends SchemaString {
  public cg_ListOfFloat() {}
  
  public cg_ListOfFloat(String paramString) {
    super(paramString);
    validate();
  }
  
  public cg_ListOfFloat(SchemaString paramSchemaString) {
    super(paramSchemaString);
    validate();
  }
  
  public void validate() {}
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\cg_ListOfFloat.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */