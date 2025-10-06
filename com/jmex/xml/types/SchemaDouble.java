package com.jmex.xml.types;

import java.math.BigDecimal;
import java.math.BigInteger;

public class SchemaDouble implements SchemaTypeNumber {
  protected double value;
  
  protected boolean isempty;
  
  protected boolean isnull;
  
  public SchemaDouble() {
    setEmpty();
  }
  
  public SchemaDouble(SchemaDouble paramSchemaDouble) {
    this.value = paramSchemaDouble.value;
    this.isempty = paramSchemaDouble.isempty;
    this.isnull = paramSchemaDouble.isnull;
  }
  
  public SchemaDouble(double paramDouble) {
    setValue(paramDouble);
  }
  
  public SchemaDouble(String paramString) {
    parse(paramString);
  }
  
  public SchemaDouble(SchemaType paramSchemaType) {
    assign(paramSchemaType);
  }
  
  public SchemaDouble(SchemaTypeNumber paramSchemaTypeNumber) {
    assign(paramSchemaTypeNumber);
  }
  
  public double getValue() {
    return this.value;
  }
  
  public void setValue(double paramDouble) {
    this.value = paramDouble;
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
        this.value = Double.parseDouble(str);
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
      this.value = ((SchemaTypeNumber)paramSchemaType).doubleValue();
    } else {
      throw new TypesIncompatibleException(paramSchemaType, this);
    } 
    this.isempty = false;
  }
  
  public void setNull() {
    this.isnull = true;
    this.isempty = true;
    this.value = 0.0D;
  }
  
  public void setEmpty() {
    this.isnull = false;
    this.isempty = true;
    this.value = 0.0D;
  }
  
  public int hashCode() {
    return (int)Double.doubleToLongBits(this.value);
  }
  
  public boolean equals(Object paramObject) {
    return !(paramObject instanceof SchemaDouble) ? false : ((this.value == ((SchemaDouble)paramObject).value));
  }
  
  public Object clone() {
    return new SchemaDouble(this);
  }
  
  public String toString() {
    if (this.isempty || this.isnull)
      return ""; 
    String str = Double.toString(this.value);
    return (str.length() > 2 && str.substring(str.length() - 2, str.length()).equals(".0")) ? str.substring(0, str.length() - 2) : str;
  }
  
  public int length() {
    return toString().length();
  }
  
  public boolean booleanValue() {
    return (this.value != 0.0D && this.value != Double.NaN);
  }
  
  public boolean isEmpty() {
    return this.isempty;
  }
  
  public boolean isNull() {
    return this.isnull;
  }
  
  public int compareTo(Object paramObject) {
    return compareTo((SchemaDouble)paramObject);
  }
  
  public int compareTo(SchemaDouble paramSchemaDouble) {
    return Double.compare(this.value, paramSchemaDouble.value);
  }
  
  public int numericType() {
    return 5;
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
    return (float)this.value;
  }
  
  public double doubleValue() {
    return this.value;
  }
  
  public BigDecimal bigDecimalValue() {
    return new BigDecimal(this.value);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\xml\types\SchemaDouble.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */