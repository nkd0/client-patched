package com.jmex.xml.types;

import java.math.BigDecimal;
import java.math.BigInteger;

public class SchemaByte implements SchemaTypeNumber {
  protected byte value;
  
  protected boolean isempty;
  
  protected boolean isnull;
  
  public SchemaByte() {
    setEmpty();
  }
  
  public SchemaByte(SchemaByte paramSchemaByte) {
    this.value = paramSchemaByte.value;
    this.isempty = paramSchemaByte.isempty;
    this.isnull = paramSchemaByte.isnull;
  }
  
  public SchemaByte(int paramInt) {
    setValue(paramInt);
  }
  
  public SchemaByte(String paramString) {
    parse(paramString);
  }
  
  public SchemaByte(SchemaType paramSchemaType) {
    assign(paramSchemaType);
  }
  
  public SchemaByte(SchemaTypeNumber paramSchemaTypeNumber) {
    assign(paramSchemaTypeNumber);
  }
  
  public byte getValue() {
    return this.value;
  }
  
  public void setValue(int paramInt) {
    this.value = (byte)paramInt;
    this.isempty = false;
    this.isnull = false;
  }
  
  public void parse(String paramString) {
    String str = SchemaNormalizedString.normalize((byte)3, paramString);
    if (str == null) {
      setNull();
    } else if (str.length() == 0) {
      setEmpty();
    } else {
      this.isempty = false;
      this.isnull = false;
      this.value = Byte.parseByte(str);
    } 
  }
  
  public void assign(SchemaType paramSchemaType) {
    if (paramSchemaType == null || paramSchemaType.isNull()) {
      setNull();
    } else if (paramSchemaType.isEmpty()) {
      setEmpty();
    } else {
      this.isnull = false;
      this.isempty = false;
      if (paramSchemaType instanceof SchemaTypeNumber) {
        this.value = (byte)((SchemaTypeNumber)paramSchemaType).intValue();
      } else {
        throw new TypesIncompatibleException(paramSchemaType, this);
      } 
    } 
  }
  
  public void setNull() {
    this.isnull = true;
    this.isempty = true;
    this.value = 0;
  }
  
  public void setEmpty() {
    this.isnull = false;
    this.isempty = true;
    this.value = 0;
  }
  
  public int hashCode() {
    return this.value;
  }
  
  public boolean equals(Object paramObject) {
    return !(paramObject instanceof SchemaByte) ? false : ((this.value == ((SchemaByte)paramObject).value));
  }
  
  public Object clone() {
    return new SchemaByte(this);
  }
  
  public String toString() {
    return (this.isempty || this.isnull) ? "" : Byte.toString(this.value);
  }
  
  public int length() {
    return toString().length();
  }
  
  public boolean booleanValue() {
    return (this.value != 0);
  }
  
  public boolean isEmpty() {
    return this.isempty;
  }
  
  public boolean isNull() {
    return this.isnull;
  }
  
  public int compareTo(Object paramObject) {
    return compareTo((SchemaByte)paramObject);
  }
  
  public int compareTo(SchemaByte paramSchemaByte) {
    return (new Byte(this.value)).compareTo(new Byte(paramSchemaByte.value));
  }
  
  public int numericType() {
    return 1;
  }
  
  public int intValue() {
    return this.value;
  }
  
  public long longValue() {
    return this.value;
  }
  
  public BigInteger bigIntegerValue() {
    return BigInteger.valueOf(this.value);
  }
  
  public float floatValue() {
    return this.value;
  }
  
  public double doubleValue() {
    return this.value;
  }
  
  public BigDecimal bigDecimalValue() {
    return BigDecimal.valueOf(this.value);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\xml\types\SchemaByte.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */