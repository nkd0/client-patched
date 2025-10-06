package com.jmex.xml.types;

import java.math.BigDecimal;
import java.math.BigInteger;

public class SchemaBoolean implements SchemaTypeNumber {
  protected boolean value;
  
  protected boolean isempty;
  
  protected boolean isnull;
  
  public SchemaBoolean() {
    setEmpty();
  }
  
  public SchemaBoolean(SchemaBoolean paramSchemaBoolean) {
    this.value = paramSchemaBoolean.value;
    this.isempty = paramSchemaBoolean.isempty;
    this.isnull = paramSchemaBoolean.isnull;
  }
  
  public SchemaBoolean(boolean paramBoolean) {
    setValue(paramBoolean);
  }
  
  public SchemaBoolean(String paramString) {
    parse(paramString);
  }
  
  public SchemaBoolean(SchemaType paramSchemaType) {
    assign(paramSchemaType);
  }
  
  public SchemaBoolean(SchemaTypeNumber paramSchemaTypeNumber) {
    assign(paramSchemaTypeNumber);
  }
  
  public boolean getValue() {
    return this.value;
  }
  
  public void setValue(boolean paramBoolean) {
    this.isnull = false;
    this.isempty = false;
    this.value = paramBoolean;
  }
  
  public void parse(String paramString) {
    String str = SchemaNormalizedString.normalize((byte)3, paramString);
    if (str == null) {
      setNull();
    } else if (str.length() == 0) {
      setEmpty();
    } else {
      setValue((new SchemaString(str)).booleanValue());
    } 
  }
  
  public void assign(SchemaType paramSchemaType) {
    if (paramSchemaType == null || paramSchemaType.isNull()) {
      setNull();
    } else if (paramSchemaType.isEmpty()) {
      setEmpty();
    } else {
      parse(paramSchemaType.toString());
    } 
  }
  
  public void setNull() {
    this.isnull = true;
    this.isempty = true;
    this.value = false;
  }
  
  public void setEmpty() {
    this.isnull = false;
    this.isempty = true;
    this.value = false;
  }
  
  public int hashCode() {
    return this.value ? 1231 : 1237;
  }
  
  public boolean equals(Object paramObject) {
    return !(paramObject instanceof SchemaBoolean) ? false : ((this.value == ((SchemaBoolean)paramObject).value));
  }
  
  public Object clone() {
    return new SchemaBoolean(this);
  }
  
  public String toString() {
    return (this.isempty || this.isnull) ? "" : (this.value ? "true" : "false");
  }
  
  public int length() {
    return 1;
  }
  
  public boolean booleanValue() {
    return this.value;
  }
  
  public boolean isEmpty() {
    return this.isempty;
  }
  
  public boolean isNull() {
    return this.isnull;
  }
  
  public int compareTo(Object paramObject) {
    return compareTo((SchemaBoolean)paramObject);
  }
  
  public int compareTo(SchemaBoolean paramSchemaBoolean) {
    return (this.value == paramSchemaBoolean.value) ? 0 : (!this.value ? -1 : 1);
  }
  
  public int numericType() {
    return 1;
  }
  
  public void setValue(int paramInt) {
    this.isnull = false;
    this.isempty = false;
    this.value = (paramInt != 0);
  }
  
  public void setValue(long paramLong) {
    this.isnull = false;
    this.isempty = false;
    this.value = (paramLong != 0L);
  }
  
  public void setValue(BigInteger paramBigInteger) {
    this.isnull = false;
    this.isempty = false;
    this.value = (paramBigInteger.compareTo(BigInteger.valueOf(0L)) != 0);
  }
  
  public void setValue(float paramFloat) {
    this.isnull = false;
    this.isempty = false;
    this.value = (paramFloat != 0.0F);
  }
  
  public void setValue(double paramDouble) {
    this.isnull = false;
    this.isempty = false;
    this.value = (paramDouble != 0.0D);
  }
  
  public void setValue(BigDecimal paramBigDecimal) {
    this.isnull = false;
    this.isempty = false;
    this.value = (paramBigDecimal.compareTo(BigDecimal.valueOf(0L)) != 0);
  }
  
  public int intValue() {
    return this.value ? 1 : 0;
  }
  
  public long longValue() {
    return this.value ? 1L : 0L;
  }
  
  public BigInteger bigIntegerValue() {
    return this.value ? BigInteger.valueOf(1L) : BigInteger.valueOf(0L);
  }
  
  public float floatValue() {
    return this.value ? 1.0F : 0.0F;
  }
  
  public double doubleValue() {
    return this.value ? 1.0D : 0.0D;
  }
  
  public BigDecimal bigDecimalValue() {
    return this.value ? BigDecimal.valueOf(1L) : BigDecimal.valueOf(0L);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\xml\types\SchemaBoolean.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */