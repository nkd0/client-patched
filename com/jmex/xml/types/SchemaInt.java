package com.jmex.xml.types;

import java.math.BigDecimal;
import java.math.BigInteger;

public class SchemaInt implements SchemaTypeNumber {
  protected int value;
  
  protected boolean isempty;
  
  protected boolean isnull;
  
  public SchemaInt() {
    setEmpty();
  }
  
  public SchemaInt(SchemaInt paramSchemaInt) {
    this.value = paramSchemaInt.value;
    this.isempty = paramSchemaInt.isempty;
    this.isnull = paramSchemaInt.isnull;
  }
  
  public SchemaInt(int paramInt) {
    setValue(paramInt);
  }
  
  public SchemaInt(String paramString) {
    parse(paramString);
  }
  
  public SchemaInt(SchemaType paramSchemaType) {
    assign(paramSchemaType);
  }
  
  public SchemaInt(SchemaTypeNumber paramSchemaTypeNumber) {
    assign(paramSchemaTypeNumber);
  }
  
  public int getValue() {
    return this.value;
  }
  
  public void setValue(int paramInt) {
    this.value = paramInt;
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
      try {
        this.value = Integer.parseInt(str);
        this.isempty = false;
        this.isnull = false;
      } catch (NumberFormatException numberFormatException) {
        throw new StringParseException(numberFormatException);
      } 
    } 
  }
  
  public void assign(SchemaType paramSchemaType) {
    if (paramSchemaType == null || paramSchemaType.isNull()) {
      setNull();
    } else if (paramSchemaType.isEmpty()) {
      setEmpty();
    } else if (paramSchemaType instanceof SchemaTypeNumber) {
      this.value = ((SchemaTypeNumber)paramSchemaType).intValue();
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
    return !(paramObject instanceof SchemaInt) ? false : ((this.value == ((SchemaInt)paramObject).value));
  }
  
  public Object clone() {
    return new SchemaInt(this);
  }
  
  public String toString() {
    return (this.isempty || this.isnull) ? "" : Integer.toString(this.value);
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
    return compareTo((SchemaInt)paramObject);
  }
  
  public int compareTo(SchemaInt paramSchemaInt) {
    return (new Integer(this.value)).compareTo(new Integer(paramSchemaInt.value));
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


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\xml\types\SchemaInt.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */