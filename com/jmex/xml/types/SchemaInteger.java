package com.jmex.xml.types;

import java.math.BigDecimal;
import java.math.BigInteger;

public class SchemaInteger implements SchemaTypeNumber {
  protected BigInteger value;
  
  protected boolean isempty;
  
  protected boolean isnull;
  
  public SchemaInteger() {
    setEmpty();
  }
  
  public SchemaInteger(SchemaInteger paramSchemaInteger) {
    this.value = paramSchemaInteger.value;
    this.isempty = paramSchemaInteger.isempty;
    this.isnull = paramSchemaInteger.isnull;
  }
  
  public SchemaInteger(BigInteger paramBigInteger) {
    setValue(paramBigInteger);
  }
  
  public SchemaInteger(long paramLong) {
    setValue(paramLong);
  }
  
  public SchemaInteger(String paramString) {
    parse(paramString);
  }
  
  public SchemaInteger(SchemaType paramSchemaType) {
    assign(paramSchemaType);
  }
  
  public SchemaInteger(SchemaTypeNumber paramSchemaTypeNumber) {
    assign(paramSchemaTypeNumber);
  }
  
  public BigInteger getValue() {
    return this.value;
  }
  
  public void setValue(BigInteger paramBigInteger) {
    if (paramBigInteger == null) {
      this.isempty = true;
      this.isnull = true;
      this.value = BigInteger.valueOf(0L);
      return;
    } 
    this.value = paramBigInteger;
    this.isempty = false;
    this.isnull = false;
  }
  
  public void setValue(long paramLong) {
    this.value = BigInteger.valueOf(paramLong);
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
        this.value = new BigInteger(str);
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
      this.value = ((SchemaTypeNumber)paramSchemaType).bigIntegerValue();
      this.isempty = false;
      this.isnull = false;
    } else {
      throw new TypesIncompatibleException(paramSchemaType, this);
    } 
  }
  
  public void setNull() {
    this.isnull = true;
    this.isempty = true;
    this.value = BigInteger.valueOf(0L);
  }
  
  public void setEmpty() {
    this.isnull = false;
    this.isempty = true;
    this.value = BigInteger.valueOf(0L);
  }
  
  public int hashCode() {
    return this.value.hashCode();
  }
  
  public boolean equals(Object paramObject) {
    return !(paramObject instanceof SchemaInteger) ? false : this.value.equals(((SchemaInteger)paramObject).value);
  }
  
  public Object clone() {
    return new SchemaInteger(this);
  }
  
  public String toString() {
    return (this.isempty || this.isnull) ? "" : this.value.toString();
  }
  
  public int length() {
    return toString().length();
  }
  
  public boolean booleanValue() {
    return (this.value.compareTo(BigInteger.valueOf(0L)) != 0);
  }
  
  public boolean isEmpty() {
    return this.isempty;
  }
  
  public boolean isNull() {
    return this.isnull;
  }
  
  public int compareTo(Object paramObject) {
    return compareTo((SchemaInteger)paramObject);
  }
  
  public int compareTo(SchemaInteger paramSchemaInteger) {
    return this.value.compareTo(paramSchemaInteger.value);
  }
  
  public int numericType() {
    return 3;
  }
  
  public int intValue() {
    if (this.value.compareTo(new BigInteger("2147483647")) > 0 || this.value.compareTo(new BigInteger("-2147483648")) < 0)
      throw new SchemaTypeException("Overflow: value " + this.value + " cannot be converted to int"); 
    return this.value.intValue();
  }
  
  public long longValue() {
    if (this.value.compareTo(new BigInteger("9223372036854775807")) > 0 || this.value.compareTo(new BigInteger("-9223372036854775808")) < 0)
      throw new SchemaTypeException("Overflow: value " + this.value + " cannot be converted to long"); 
    return this.value.longValue();
  }
  
  public BigInteger bigIntegerValue() {
    return this.value;
  }
  
  public float floatValue() {
    float f = this.value.floatValue();
    if (f == Float.NEGATIVE_INFINITY || f == Float.POSITIVE_INFINITY)
      throw new SchemaTypeException("Overflow: value " + this.value + " cannot be converted to float"); 
    return f;
  }
  
  public double doubleValue() {
    double d = this.value.doubleValue();
    if (d == Double.NEGATIVE_INFINITY || d == Double.POSITIVE_INFINITY)
      throw new SchemaTypeException("Overflow: value " + this.value + " cannot be converted to double"); 
    return d;
  }
  
  public BigDecimal bigDecimalValue() {
    try {
      return new BigDecimal(this.value.toString());
    } catch (NumberFormatException numberFormatException) {
      throw new ValuesNotConvertableException(this, new SchemaDecimal(0.0D));
    } 
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\xml\types\SchemaInteger.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */