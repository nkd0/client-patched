package com.jmex.xml.types;

import java.math.BigDecimal;
import java.math.BigInteger;

public class SchemaShort implements SchemaTypeNumber {
  protected short value;
  
  protected boolean isempty;
  
  protected boolean isnull;
  
  public SchemaShort() {
    setEmpty();
  }
  
  public SchemaShort(SchemaShort paramSchemaShort) {
    this.value = paramSchemaShort.value;
    this.isempty = paramSchemaShort.isempty;
    this.isnull = paramSchemaShort.isnull;
  }
  
  public SchemaShort(short paramShort) {
    setValue(paramShort);
  }
  
  public SchemaShort(int paramInt) {
    setValue((short)paramInt);
  }
  
  public SchemaShort(String paramString) {
    parse(paramString);
  }
  
  public SchemaShort(SchemaType paramSchemaType) {
    assign(paramSchemaType);
  }
  
  public SchemaShort(SchemaTypeNumber paramSchemaTypeNumber) {
    assign(paramSchemaTypeNumber);
  }
  
  public short getValue() {
    return this.value;
  }
  
  public void setValue(short paramShort) {
    this.value = paramShort;
    this.isempty = false;
  }
  
  public void parse(String paramString) {
    String str = SchemaNormalizedString.normalize((byte)3, paramString);
    if (str == null) {
      setNull();
    } else if (str.length() == 0) {
      setEmpty();
    } else {
      this.value = Short.parseShort(str);
      this.isempty = false;
      this.isnull = false;
    } 
  }
  
  public void assign(SchemaType paramSchemaType) {
    if (paramSchemaType == null || paramSchemaType.isNull()) {
      setNull();
    } else if (paramSchemaType.isEmpty()) {
      setEmpty();
    } else if (paramSchemaType instanceof SchemaTypeNumber) {
      this.value = (short)((SchemaTypeNumber)paramSchemaType).intValue();
      this.isempty = false;
      this.isnull = false;
    } else {
      throw new TypesIncompatibleException(paramSchemaType, this);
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
    return !(paramObject instanceof SchemaShort) ? false : ((this.value == ((SchemaShort)paramObject).value));
  }
  
  public Object clone() {
    return new SchemaShort(this);
  }
  
  public String toString() {
    return (this.isempty || this.isnull) ? "" : Short.toString(this.value);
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
    return compareTo((SchemaShort)paramObject);
  }
  
  public int compareTo(SchemaShort paramSchemaShort) {
    return (new Short(this.value)).compareTo(new Short(paramSchemaShort.value));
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


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\xml\types\SchemaShort.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */