package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaDateTime;

public class dateTime extends SchemaDateTime {
  public dateTime() {}
  
  public dateTime(String paramString) {
    super(paramString);
    validate();
  }
  
  public dateTime(SchemaDateTime paramSchemaDateTime) {
    super(paramSchemaDateTime);
    validate();
  }
  
  public void validate() {}
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\dateTime.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */