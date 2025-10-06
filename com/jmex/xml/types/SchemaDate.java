package com.jmex.xml.types;

import java.util.Calendar;

public class SchemaDate extends SchemaCalendarBase {
  public SchemaDate() {
    setEmpty();
  }
  
  public SchemaDate(SchemaDate paramSchemaDate) {
    this.year = paramSchemaDate.year;
    this.month = paramSchemaDate.month;
    this.day = paramSchemaDate.day;
    this.hour = paramSchemaDate.hour;
    this.minute = paramSchemaDate.minute;
    this.second = paramSchemaDate.second;
    this.partsecond = paramSchemaDate.partsecond;
    this.hasTZ = paramSchemaDate.hasTZ;
    this.offsetTZ = paramSchemaDate.offsetTZ;
    this.isempty = paramSchemaDate.isempty;
  }
  
  public SchemaDate(SchemaDateTime paramSchemaDateTime) {
    this.year = paramSchemaDateTime.year;
    this.month = paramSchemaDateTime.month;
    this.day = paramSchemaDateTime.day;
    this.hour = paramSchemaDateTime.hour;
    this.minute = paramSchemaDateTime.minute;
    this.second = paramSchemaDateTime.second;
    this.partsecond = paramSchemaDateTime.partsecond;
    this.hasTZ = paramSchemaDateTime.hasTZ;
    this.offsetTZ = paramSchemaDateTime.offsetTZ;
    this.isempty = paramSchemaDateTime.isempty;
  }
  
  public SchemaDate(int paramInt1, int paramInt2, int paramInt3) {
    setInternalValues(paramInt1, paramInt2, paramInt3, 0, 0, 0, 0.0D, 0, 0);
    this.isempty = false;
  }
  
  public SchemaDate(Calendar paramCalendar) {
    setValue(paramCalendar);
  }
  
  public SchemaDate(String paramString) {
    parse(paramString);
  }
  
  public SchemaDate(SchemaType paramSchemaType) {
    assign(paramSchemaType);
  }
  
  public SchemaDate(SchemaTypeCalendar paramSchemaTypeCalendar) {
    assign(paramSchemaTypeCalendar);
  }
  
  public int getYear() {
    return this.year;
  }
  
  public int getMonth() {
    return this.month;
  }
  
  public int getDay() {
    return this.day;
  }
  
  public Calendar getValue() {
    Calendar calendar = Calendar.getInstance();
    calendar.set(this.year, this.month - 1, this.day);
    return calendar;
  }
  
  public void setYear(int paramInt) {
    this.year = paramInt;
    this.isempty = false;
  }
  
  public void setMonth(int paramInt) {
    this.month = paramInt;
    this.isempty = false;
  }
  
  public void setDay(int paramInt) {
    this.day = paramInt;
    this.isempty = false;
  }
  
  public void setValue(Calendar paramCalendar) {
    if (paramCalendar == null) {
      setEmpty();
    } else {
      setInternalValues(paramCalendar.get(1), paramCalendar.get(2) + 1, paramCalendar.get(5), 0, 0, 0, 0.0D, 0, 0);
      this.isempty = false;
    } 
  }
  
  public void parse(String paramString) throws StringParseException {
    String str = SchemaNormalizedString.normalize((byte)3, paramString);
    if (str == null || str.length() == 0) {
      setEmpty();
    } else if (!parseDateTime(str, 7)) {
      throw new StringParseException(str + " cannot be converted to a date value", 0);
    } 
  }
  
  public void assign(SchemaType paramSchemaType) {
    if (paramSchemaType == null || paramSchemaType.isNull() || paramSchemaType.isEmpty()) {
      setEmpty();
    } else {
      this.isempty = false;
      if (paramSchemaType instanceof SchemaDate) {
        this.year = ((SchemaDate)paramSchemaType).year;
        this.month = ((SchemaDate)paramSchemaType).month;
        this.day = ((SchemaDate)paramSchemaType).day;
      } else if (paramSchemaType instanceof SchemaDateTime) {
        this.year = ((SchemaDateTime)paramSchemaType).year;
        this.month = ((SchemaDateTime)paramSchemaType).month;
        this.day = ((SchemaDateTime)paramSchemaType).day;
      } else if (paramSchemaType instanceof SchemaString) {
        parse(paramSchemaType.toString());
      } else {
        throw new TypesIncompatibleException(paramSchemaType, this);
      } 
    } 
  }
  
  public Object clone() {
    return new SchemaDate(this);
  }
  
  public String toString() {
    return isEmpty() ? "" : toDateString();
  }
  
  public static SchemaDate now() {
    return new SchemaDate(Calendar.getInstance());
  }
  
  public int calendarType() {
    return 2;
  }
  
  public SchemaDateTime dateTimeValue() {
    return new SchemaDateTime(this);
  }
  
  public SchemaDate dateValue() {
    return new SchemaDate(this);
  }
  
  public SchemaTime timeValue() {
    throw new TypesIncompatibleException(this, new SchemaTime("2003-07-28"));
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\xml\types\SchemaDate.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */