package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaInteger;
import com.jmex.xml.xml.XmlException;

public class GLES_MAX_TEXTURE_IMAGE_UNITS_index extends SchemaInteger {
  public GLES_MAX_TEXTURE_IMAGE_UNITS_index() {}
  
  public GLES_MAX_TEXTURE_IMAGE_UNITS_index(String paramString) {
    super(paramString);
    validate();
  }
  
  public GLES_MAX_TEXTURE_IMAGE_UNITS_index(SchemaInteger paramSchemaInteger) {
    super(paramSchemaInteger);
    validate();
  }
  
  public void validate() {
    if (compareTo(getMaxExclusive()) >= 0)
      throw new XmlException("Value of GLES_MAX_TEXTURE_IMAGE_UNITS_index is out of range."); 
    if (compareTo(getMinInclusive()) < 0)
      throw new XmlException("Value of GLES_MAX_TEXTURE_IMAGE_UNITS_index is out of range."); 
  }
  
  public SchemaInteger getMaxExclusive() {
    return new SchemaInteger("31");
  }
  
  public SchemaInteger getMinInclusive() {
    return new SchemaInteger("0");
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\GLES_MAX_TEXTURE_IMAGE_UNITS_index.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */