package com.jmex.xml.types;

import java.math.BigDecimal;
import java.math.BigInteger;

public class SchemaLong implements SchemaTypeNumber {
  protected long value;
  
  protected boolean isempty;
  
  protected boolean isnull;
  
  public SchemaLong() {
    setEmpty();
  }
  
  public SchemaLong(SchemaLong paramSchemaLong) {
    this.value = paramSchemaLong.value;
    this.isempty = paramSchemaLong.isempty;
    this.isnull = paramSchemaLong.isnull;
  }
  
  public SchemaLong(long paramLong) {
    setValue(paramLong);
  }
  
  public SchemaLong(String paramString) {
    parse(paramString);
  }
  
  public SchemaLong(SchemaType paramSchemaType) {
    assign(paramSchemaType);
  }
  
  public SchemaLong(SchemaTypeNumber paramSchemaTypeNumber) {
    assign(paramSchemaTypeNumber);
  }
  
  public long getValue() {
    return this.value;
  }
  
  public void setValue(long paramLong) {
    this.value = paramLong;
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
        this.value = Long.parseLong(str);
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
      this.value = ((SchemaTypeNumber)paramSchemaType).longValue();
      this.isempty = false;
      this.isnull = false;
    } else {
      throw new TypesIncompatibleException(paramSchemaType, this);
    } 
  }
  
  public void setNull() {
    this.isnull = true;
    this.isempty = true;
    this.value = 0L;
  }
  
  public void setEmpty() {
    this.isnull = false;
    this.isempty = true;
    this.value = 0L;
  }
  
  public int hashCode() {
    return (int)this.value;
  }
  
  public boolean equals(Object paramObject) {
    return !(paramObject instanceof SchemaLong) ? false : ((this.value == ((SchemaLong)paramObject).value));
  }
  
  public Object clone() {
    return new SchemaLong(this);
  }
  
  public String toString() {
    return (this.isempty || this.isnull) ? "" : Long.toString(this.value);
  }
  
  public int length() {
    return toString().length();
  }
  
  public boolean booleanValue() {
    return (this.value != 0L);
  }
  
  public boolean isEmpty() {
    return this.isempty;
  }
  
  public boolean isNull() {
    return this.isnull;
  }
  
  public int compareTo(Object paramObject) {
    return compareTo((SchemaLong)paramObject);
  }
  
  public int compareTo(SchemaLong paramSchemaLong) {
    return (new Long(this.value)).compareTo(new Long(paramSchemaLong.value));
  }
  
  public int numericType() {
    return 2;
  }
  
  public int intValue() {
    if (this.value > 2147483647L || this.value < -2147483648L)
      throw new SchemaTypeException("Overflow: value " + this.value + "cannot be converted to int"); 
    return (int)this.value;
  }
  
  public long longValue() {
    return this.value;
  }
  
  public BigInteger bigIntegerValue() {
    return BigInteger.valueOf(this.value);
  }
  
  public float floatValue() {
    return (float)this.value;
  }
  
  public double doubleValue() {
    return this.value;
  }
  
  public BigDecimal bigDecimalValue() {
    return BigDecimal.valueOf(this.value);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\xml\types\SchemaLong.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */