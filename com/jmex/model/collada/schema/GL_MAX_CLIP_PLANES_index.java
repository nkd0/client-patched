package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaInteger;
import com.jmex.xml.xml.XmlException;

public class GL_MAX_CLIP_PLANES_index extends SchemaInteger {
  public GL_MAX_CLIP_PLANES_index() {}
  
  public GL_MAX_CLIP_PLANES_index(String paramString) {
    super(paramString);
    validate();
  }
  
  public GL_MAX_CLIP_PLANES_index(SchemaInteger paramSchemaInteger) {
    super(paramSchemaInteger);
    validate();
  }
  
  public void validate() {
    if (compareTo(getMinInclusive()) < 0)
      throw new XmlException("Value of GL_MAX_CLIP_PLANES_index is out of range."); 
  }
  
  public SchemaInteger getMinInclusive() {
    return new SchemaInteger("0");
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\GL_MAX_CLIP_PLANES_index.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */