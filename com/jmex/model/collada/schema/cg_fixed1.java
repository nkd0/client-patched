package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaFloat;
import com.jmex.xml.xml.XmlException;

public class cg_fixed1 extends SchemaFloat {
  public cg_fixed1() {}
  
  public cg_fixed1(String paramString) {
    super(paramString);
    validate();
  }
  
  public cg_fixed1(SchemaFloat paramSchemaFloat) {
    super(paramSchemaFloat);
    validate();
  }
  
  public void validate() {
    if (compareTo(getMaxInclusive()) > 0)
      throw new XmlException("Value of cg_fixed1 is out of range."); 
    if (compareTo(getMinInclusive()) < 0)
      throw new XmlException("Value of cg_fixed1 is out of range."); 
  }
  
  public SchemaFloat getMaxInclusive() {
    return new SchemaFloat("2.0");
  }
  
  public SchemaFloat getMinInclusive() {
    return new SchemaFloat("-2.0");
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\cg_fixed1.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */