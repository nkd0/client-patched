package com.jmex.xml.types;

import java.math.BigDecimal;
import java.math.BigInteger;

public class SchemaDecimal implements SchemaTypeNumber {
  protected BigDecimal value;
  
  protected boolean isempty;
  
  protected boolean isnull;
  
  public SchemaDecimal() {
    setEmpty();
  }
  
  public SchemaDecimal(SchemaDecimal paramSchemaDecimal) {
    this.value = paramSchemaDecimal.value;
    this.isempty = paramSchemaDecimal.isempty;
    this.isnull = paramSchemaDecimal.isnull;
  }
  
  public SchemaDecimal(BigDecimal paramBigDecimal) {
    setValue(paramBigDecimal);
  }
  
  public SchemaDecimal(double paramDouble) {
    setValue(paramDouble);
  }
  
  public SchemaDecimal(String paramString) {
    parse(paramString);
  }
  
  public SchemaDecimal(SchemaType paramSchemaType) {
    assign(paramSchemaType);
  }
  
  public SchemaDecimal(SchemaTypeNumber paramSchemaTypeNumber) {
    assign(paramSchemaTypeNumber);
  }
  
  public BigDecimal getValue() {
    return this.value;
  }
  
  public void setValue(BigDecimal paramBigDecimal) {
    if (paramBigDecimal == null) {
      setNull();
    } else {
      this.value = paramBigDecimal;
      this.isempty = false;
      this.isnull = false;
    } 
  }
  
  public void setValue(double paramDouble) {
    this.value = new BigDecimal(paramDouble);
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
        this.value = new BigDecimal(str);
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
      this.value = ((SchemaTypeNumber)paramSchemaType).bigDecimalValue();
      this.isempty = false;
      this.isnull = false;
    } else {
      throw new TypesIncompatibleException(paramSchemaType, this);
    } 
  }
  
  public void setNull() {
    this.isnull = true;
    this.isempty = true;
    this.value = BigDecimal.valueOf(0L);
  }
  
  public void setEmpty() {
    this.isnull = false;
    this.isempty = true;
    this.value = BigDecimal.valueOf(0L);
  }
  
  public int hashCode() {
    return this.value.hashCode();
  }
  
  public boolean equals(Object paramObject) {
    return !(paramObject instanceof SchemaDecimal) ? false : ((this.value.compareTo(((SchemaDecimal)paramObject).value) == 0));
  }
  
  public Object clone() {
    return new SchemaDecimal(this);
  }
  
  public String toString() {
    if (this.isempty || this.isnull)
      return ""; 
    String str = this.value.toString();
    int i = str.indexOf('.');
    if (str.length() <= 0 || i <= 0)
      return str; 
    int j = str.length();
    for (j = str.length() - 1; j > i && str.charAt(j) == '0'; j--);
    if (str.charAt(j) == '.')
      j--; 
    return str.substring(0, j + 1);
  }
  
  public int length() {
    return toString().length();
  }
  
  public boolean booleanValue() {
    return (this.value.compareTo(new BigDecimal(0)) != 0);
  }
  
  public boolean isEmpty() {
    return this.isempty;
  }
  
  public boolean isNull() {
    return this.isnull;
  }
  
  public int compareTo(Object paramObject) {
    return compareTo((SchemaDecimal)paramObject);
  }
  
  public int compareTo(SchemaDecimal paramSchemaDecimal) {
    return this.value.compareTo(paramSchemaDecimal.value);
  }
  
  public void reduceScale() {
    if (this.value.scale() <= 0)
      return; 
    String str = this.value.toString();
    int i = str.length() - 1;
    byte b;
    for (b = 0; i >= 0 && str.substring(i, i + 1).equals("0"); b++)
      i--; 
    this.value = this.value.setScale(this.value.scale() - b);
  }
  
  public int numericType() {
    return 6;
  }
  
  public int intValue() {
    return this.value.intValue();
  }
  
  public long longValue() {
    return this.value.longValue();
  }
  
  public BigInteger bigIntegerValue() {
    return this.value.toBigInteger();
  }
  
  public float floatValue() {
    return this.value.floatValue();
  }
  
  public double doubleValue() {
    return this.value.doubleValue();
  }
  
  public BigDecimal bigDecimalValue() {
    return this.value;
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\xml\types\SchemaDecimal.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */