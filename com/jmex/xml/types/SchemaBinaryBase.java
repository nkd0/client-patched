package com.jmex.xml.types;

public abstract class SchemaBinaryBase implements SchemaTypeBinary {
  protected byte[] value;
  
  protected boolean isempty;
  
  protected boolean isnull;
  
  public SchemaBinaryBase() {
    setEmpty();
  }
  
  public boolean equals(Object paramObject) {
    if (!(paramObject instanceof SchemaBinaryBase))
      return false; 
    SchemaBinaryBase schemaBinaryBase = (SchemaBinaryBase)paramObject;
    if (this.value.length != schemaBinaryBase.value.length)
      return false; 
    for (byte b = 0; b < this.value.length; b++) {
      if (this.value[b] != schemaBinaryBase.value[b])
        return false; 
    } 
    return true;
  }
  
  public void assign(SchemaType paramSchemaType) {
    if (paramSchemaType == null || paramSchemaType.isNull()) {
      setNull();
    } else if (paramSchemaType.isEmpty()) {
      setEmpty();
    } else if (paramSchemaType instanceof SchemaBinaryBase) {
      this.value = ((SchemaBinaryBase)paramSchemaType).value;
      this.isempty = ((SchemaBinaryBase)paramSchemaType).isempty;
    } else if (paramSchemaType instanceof SchemaString) {
      parse(paramSchemaType.toString());
    } else {
      throw new TypesIncompatibleException(paramSchemaType, this);
    } 
  }
  
  public byte[] getValue() {
    return this.value;
  }
  
  public void setValue(byte[] paramArrayOfbyte) {
    this.value = paramArrayOfbyte;
    this.isnull = (paramArrayOfbyte == null);
    this.isempty = (paramArrayOfbyte.length == 0);
  }
  
  public abstract void parse(String paramString);
  
  public void setNull() {
    this.isnull = true;
    this.isempty = true;
    this.value = null;
  }
  
  public void setEmpty() {
    this.isnull = false;
    this.isempty = true;
    this.value = null;
  }
  
  public int hashCode() {
    return (this.value == null) ? 0 : this.value[0];
  }
  
  public int length() {
    return this.value.length;
  }
  
  public boolean booleanValue() {
    return true;
  }
  
  public boolean isEmpty() {
    return this.isempty;
  }
  
  public boolean isNull() {
    return this.isnull;
  }
  
  public int compareTo(Object paramObject) {
    return compareTo((SchemaBinaryBase)paramObject);
  }
  
  public int compareTo(SchemaBinaryBase paramSchemaBinaryBase) {
    if (this.value.length != paramSchemaBinaryBase.value.length)
      return (new Integer(this.value.length)).compareTo(new Integer(paramSchemaBinaryBase.value.length)); 
    for (byte b = 0; b < this.value.length; b++) {
      if (this.value[b] != paramSchemaBinaryBase.value[b])
        return (new Integer(this.value[b])).compareTo(new Integer(paramSchemaBinaryBase.value[b])); 
    } 
    return 0;
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\xml\types\SchemaBinaryBase.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */