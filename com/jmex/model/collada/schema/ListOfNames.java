package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaString;

public class ListOfNames extends SchemaString {
  public ListOfNames() {}
  
  public ListOfNames(String paramString) {
    super(paramString);
    validate();
  }
  
  public ListOfNames(SchemaString paramSchemaString) {
    super(paramSchemaString);
    validate();
  }
  
  public void validate() {}
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\ListOfNames.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */