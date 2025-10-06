package com.jmex.xml.types;

import java.math.BigDecimal;
import java.math.BigInteger;

public class SchemaString implements SchemaTypeNumber, SchemaTypeCalendar {
  protected String value;
  
  protected boolean isempty;
  
  protected boolean isnull;
  
  public SchemaString() {
    setEmpty();
  }
  
  public SchemaString(SchemaString paramSchemaString) {
    this.value = paramSchemaString.value;
    this.isempty = paramSchemaString.isempty;
    this.isnull = paramSchemaString.isnull;
  }
  
  public SchemaString(String paramString) {
    setValue(paramString);
  }
  
  public SchemaString(SchemaType paramSchemaType) {
    assign(paramSchemaType);
  }
  
  public SchemaString(SchemaTypeNumber paramSchemaTypeNumber) {
    assign(paramSchemaTypeNumber);
  }
  
  public SchemaString(SchemaTypeCalendar paramSchemaTypeCalendar) {
    assign(paramSchemaTypeCalendar);
  }
  
  public String getValue() {
    return this.value;
  }
  
  public void setValue(String paramString) {
    if (paramString == null) {
      this.isempty = true;
      this.isnull = true;
      this.value = "";
      return;
    } 
    this.value = paramString;
    this.isempty = (this.value.length() == 0);
  }
  
  public void parse(String paramString) {
    if (paramString == null) {
      setNull();
    } else if (paramString.length() == 0) {
      setEmpty();
    } else {
      setValue(paramString);
    } 
  }
  
  public void assign(SchemaType paramSchemaType) {
    if (paramSchemaType == null || paramSchemaType.isNull()) {
      setNull();
    } else if (paramSchemaType.isEmpty()) {
      setEmpty();
    } else {
      this.value = paramSchemaType.toString();
      this.isempty = (this.value.length() == 0);
      this.isnull = false;
    } 
  }
  
  public void setNull() {
    this.isnull = true;
    this.isempty = true;
    this.value = "";
  }
  
  public void setEmpty() {
    this.isnull = false;
    this.isempty = true;
    this.value = "";
  }
  
  public int hashCode() {
    return this.value.hashCode();
  }
  
  public boolean equals(Object paramObject) {
    return !(paramObject instanceof SchemaString) ? false : this.value.equals(((SchemaString)paramObject).value);
  }
  
  public Object clone() {
    if (this.isnull) {
      SchemaString schemaString = new SchemaString();
      schemaString.setNull();
      return schemaString;
    } 
    return this.isempty ? new SchemaString() : new SchemaString(new String(this.value));
  }
  
  public String toString() {
    return (this.isempty || this.isnull) ? "" : this.value;
  }
  
  public int length() {
    return this.value.length();
  }
  
  public boolean booleanValue() {
    return (this.value == null || this.value.length() == 0 || this.value.compareToIgnoreCase("false") == 0) ? false : (isValueNumeric() ? ((bigDecimalValue().compareTo(BigDecimal.valueOf(0L)) != 0)) : true);
  }
  
  public boolean isEmpty() {
    return this.isempty;
  }
  
  public boolean isNull() {
    return this.isnull;
  }
  
  public int compareTo(Object paramObject) {
    return compareTo((SchemaString)paramObject);
  }
  
  public int compareTo(SchemaString paramSchemaString) {
    return this.value.compareTo(paramSchemaString.value);
  }
  
  public boolean isValueNumeric() {
    try {
      BigDecimal bigDecimal = new BigDecimal(this.value.trim());
    } catch (NumberFormatException numberFormatException) {
      return false;
    } 
    return true;
  }
  
  public int numericType() {
    return 6;
  }
  
  public int intValue() {
    if (this.isnull || this.isempty || this.value.length() == 0)
      return 0; 
    try {
      return Integer.parseInt(this.value);
    } catch (NumberFormatException numberFormatException) {
      throw new ValuesNotConvertableException(this, new SchemaInt(0));
    } 
  }
  
  public long longValue() {
    if (this.isnull || this.isempty || this.value.length() == 0)
      return 0L; 
    try {
      return Long.parseLong(this.value);
    } catch (NumberFormatException numberFormatException) {
      throw new ValuesNotConvertableException(this, new SchemaLong(0L));
    } 
  }
  
  public BigInteger bigIntegerValue() {
    if (this.isnull || this.isempty || this.value.length() == 0)
      return new BigInteger("0"); 
    try {
      return new BigInteger(this.value.trim());
    } catch (NumberFormatException numberFormatException) {
      throw new ValuesNotConvertableException(this, new SchemaInteger(0L));
    } 
  }
  
  public float floatValue() {
    if (this.isnull || this.isempty || this.value.length() == 0)
      return 0.0F; 
    try {
      return Float.parseFloat(this.value);
    } catch (NumberFormatException numberFormatException) {
      throw new ValuesNotConvertableException(this, new SchemaFloat(0.0F));
    } 
  }
  
  public double doubleValue() {
    if (this.isnull || this.isempty || this.value.length() == 0)
      return 0.0D; 
    try {
      return Double.parseDouble(this.value);
    } catch (NumberFormatException numberFormatException) {
      throw new ValuesNotConvertableException(this, new SchemaDouble(0.0D));
    } 
  }
  
  public BigDecimal bigDecimalValue() {
    if (this.isnull || this.isempty || this.value.length() == 0)
      return new BigDecimal(0); 
    try {
      return new BigDecimal(this.value.trim());
    } catch (NumberFormatException numberFormatException) {
      throw new ValuesNotConvertableException(this, new SchemaDecimal(0.0D));
    } 
  }
  
  public int calendarType() {
    return -1;
  }
  
  public SchemaDuration durationValue() {
    try {
      return new SchemaDuration(this.value);
    } catch (StringParseException stringParseException) {
      throw new ValuesNotConvertableException(this, new SchemaDuration("PT"));
    } 
  }
  
  public SchemaDateTime dateTimeValue() {
    try {
      return new SchemaDateTime(this.value);
    } catch (StringParseException stringParseException) {
      throw new ValuesNotConvertableException(this, new SchemaDateTime("2003-08-06T00:00:00"));
    } 
  }
  
  public SchemaDate dateValue() {
    try {
      return new SchemaDate(this.value);
    } catch (StringParseException stringParseException) {
      throw new ValuesNotConvertableException(this, new SchemaDate("2003-08-06"));
    } 
  }
  
  public SchemaTime timeValue() {
    try {
      return new SchemaTime(this.value);
    } catch (StringParseException stringParseException) {
      throw new ValuesNotConvertableException(this, new SchemaTime("00:00:00"));
    } 
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\xml\types\SchemaString.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */