package com.jmex.xml.types;

import java.io.IOException;
import sun.misc.BASE64Decoder;
import sun.misc.BASE64Encoder;

public class SchemaBase64Binary extends SchemaBinaryBase {
  public SchemaBase64Binary() {}
  
  public SchemaBase64Binary(SchemaBase64Binary paramSchemaBase64Binary) {
    this.value = paramSchemaBase64Binary.value;
    this.isempty = paramSchemaBase64Binary.isempty;
    this.isnull = paramSchemaBase64Binary.isnull;
  }
  
  public SchemaBase64Binary(byte[] paramArrayOfbyte) {
    setValue(paramArrayOfbyte);
  }
  
  public SchemaBase64Binary(String paramString) {
    parse(paramString);
  }
  
  public SchemaBase64Binary(SchemaType paramSchemaType) {
    assign(paramSchemaType);
  }
  
  public SchemaBase64Binary(SchemaTypeBinary paramSchemaTypeBinary) {
    assign(paramSchemaTypeBinary);
  }
  
  public void parse(String paramString) {
    String str = SchemaNormalizedString.normalize((byte)3, paramString);
    if (str == null) {
      setNull();
    } else if (str.length() == 0) {
      setEmpty();
    } else {
      setNull();
      try {
        this.value = (new BASE64Decoder()).decodeBuffer(str);
        this.isnull = false;
        this.isempty = (this.value.length == 0);
      } catch (IOException iOException) {
        this.value = null;
      } 
    } 
  }
  
  public int hashCode() {
    return this.value.hashCode();
  }
  
  public boolean equals(Object paramObject) {
    return !(paramObject instanceof SchemaBase64Binary) ? false : this.value.equals(((SchemaBase64Binary)paramObject).value);
  }
  
  public Object clone() {
    return new SchemaBase64Binary(this);
  }
  
  public String toString() {
    if (this.isempty || this.isnull || this.value == null)
      return ""; 
    String str = (new BASE64Encoder()).encode(this.value);
    return str.replaceAll("\r", "");
  }
  
  public int binaryType() {
    return 0;
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\xml\types\SchemaBase64Binary.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */