package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaString;

public class ListOfFloats extends SchemaString {
  public ListOfFloats() {}
  
  public ListOfFloats(String paramString) {
    super(paramString);
    validate();
  }
  
  public ListOfFloats(SchemaString paramSchemaString) {
    super(paramSchemaString);
    validate();
  }
  
  public void validate() {}
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\ListOfFloats.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */