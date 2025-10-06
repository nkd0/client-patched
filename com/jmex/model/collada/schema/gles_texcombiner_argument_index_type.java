package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaInteger;
import com.jmex.xml.xml.XmlException;

public class gles_texcombiner_argument_index_type extends SchemaInteger {
  public gles_texcombiner_argument_index_type() {}
  
  public gles_texcombiner_argument_index_type(String paramString) {
    super(paramString);
    validate();
  }
  
  public gles_texcombiner_argument_index_type(SchemaInteger paramSchemaInteger) {
    super(paramSchemaInteger);
    validate();
  }
  
  public void validate() {
    if (compareTo(getMaxInclusive()) > 0)
      throw new XmlException("Value of gles_texcombiner_argument_index_type is out of range."); 
    if (compareTo(getMinInclusive()) < 0)
      throw new XmlException("Value of gles_texcombiner_argument_index_type is out of range."); 
  }
  
  public SchemaInteger getMaxInclusive() {
    return new SchemaInteger("2");
  }
  
  public SchemaInteger getMinInclusive() {
    return new SchemaInteger("0");
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\gles_texcombiner_argument_index_type.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */