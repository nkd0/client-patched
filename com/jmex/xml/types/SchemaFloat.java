package com.jmex.xml.types;

import java.math.BigDecimal;
import java.math.BigInteger;

public class SchemaFloat implements SchemaTypeNumber {
  protected float value;
  
  protected boolean isempty;
  
  protected boolean isnull;
  
  public SchemaFloat() {
    setEmpty();
  }
  
  public SchemaFloat(SchemaFloat paramSchemaFloat) {
    this.value = paramSchemaFloat.value;
    this.isempty = paramSchemaFloat.isempty;
    this.isnull = paramSchemaFloat.isnull;
  }
  
  public SchemaFloat(float paramFloat) {
    setValue(paramFloat);
  }
  
  public SchemaFloat(double paramDouble) {
    setValue((float)paramDouble);
  }
  
  public SchemaFloat(String paramString) {
    parse(paramString);
  }
  
  public SchemaFloat(SchemaType paramSchemaType) {
    assign(paramSchemaType);
  }
  
  public SchemaFloat(SchemaTypeNumber paramSchemaTypeNumber) {
    assign(paramSchemaTypeNumber);
  }
  
  public float getValue() {
    return this.value;
  }
  
  public void setValue(float paramFloat) {
    this.value = paramFloat;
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
        this.value = Float.parseFloat(str);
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
      this.value = ((SchemaTypeNumber)paramSchemaType).floatValue();
      this.isempty = false;
    } else {
      throw new TypesIncompatibleException(paramSchemaType, this);
    } 
  }
  
  public void setNull() {
    this.isnull = true;
    this.isempty = true;
    this.value = 0.0F;
  }
  
  public void setEmpty() {
    this.isnull = false;
    this.isempty = true;
    this.value = 0.0F;
  }
  
  public int hashCode() {
    return Float.floatToIntBits(this.value);
  }
  
  public boolean equals(Object paramObject) {
    return !(paramObject instanceof SchemaFloat) ? false : ((this.value == ((SchemaFloat)paramObject).value));
  }
  
  public Object clone() {
    return new SchemaFloat(this);
  }
  
  public String toString() {
    if (this.isempty || this.isnull)
      return ""; 
    String str = Float.toString(this.value);
    return (str.length() > 2 && str.substring(str.length() - 2, str.length()).equals(".0")) ? str.substring(0, str.length() - 2) : str;
  }
  
  public int length() {
    return toString().length();
  }
  
  public boolean booleanValue() {
    return (this.value != 0.0F && this.value != Float.NaN);
  }
  
  public boolean isEmpty() {
    return this.isempty;
  }
  
  public boolean isNull() {
    return this.isnull;
  }
  
  public int compareTo(Object paramObject) {
    return compareTo((SchemaFloat)paramObject);
  }
  
  public int compareTo(SchemaFloat paramSchemaFloat) {
    return Float.compare(this.value, paramSchemaFloat.value);
  }
  
  public int numericType() {
    return 4;
  }
  
  public int intValue() {
    return (int)this.value;
  }
  
  public long longValue() {
    return (long)this.value;
  }
  
  public BigInteger bigIntegerValue() {
    try {
      return new BigInteger(toString());
    } catch (NumberFormatException numberFormatException) {
      throw new ValuesNotConvertableException(this, new SchemaInteger(0L));
    } 
  }
  
  public float floatValue() {
    return this.value;
  }
  
  public double doubleValue() {
    return this.value;
  }
  
  public BigDecimal bigDecimalValue() {
    return new BigDecimal(this.value);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\xml\types\SchemaFloat.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */