package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaString;

public class ListOfTokens extends SchemaString {
  public ListOfTokens() {}
  
  public ListOfTokens(String paramString) {
    super(paramString);
    validate();
  }
  
  public ListOfTokens(SchemaString paramSchemaString) {
    super(paramSchemaString);
    validate();
  }
  
  public void validate() {}
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\ListOfTokens.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */