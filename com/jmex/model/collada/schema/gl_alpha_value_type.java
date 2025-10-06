package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaFloat;
import com.jmex.xml.xml.XmlException;

public class gl_alpha_value_type extends SchemaFloat {
  public gl_alpha_value_type() {}
  
  public gl_alpha_value_type(String paramString) {
    super(paramString);
    validate();
  }
  
  public gl_alpha_value_type(SchemaFloat paramSchemaFloat) {
    super(paramSchemaFloat);
    validate();
  }
  
  public void validate() {
    if (compareTo(getMaxInclusive()) > 0)
      throw new XmlException("Value of gl_alpha_value_type is out of range."); 
    if (compareTo(getMinInclusive()) < 0)
      throw new XmlException("Value of gl_alpha_value_type is out of range."); 
  }
  
  public SchemaFloat getMaxInclusive() {
    return new SchemaFloat("1.0");
  }
  
  public SchemaFloat getMinInclusive() {
    return new SchemaFloat("0.0");
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\gl_alpha_value_type.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */