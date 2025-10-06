package com.jmex.xml.types;

import java.util.Calendar;

public class SchemaDateTime extends SchemaCalendarBase {
  public SchemaDateTime() {
    setEmpty();
  }
  
  public SchemaDateTime(SchemaDateTime paramSchemaDateTime) {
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
  
  public SchemaDateTime(int paramInt1, int paramInt2, int paramInt3, int paramInt4, int paramInt5, int paramInt6, double paramDouble, int paramInt7) {
    setInternalValues(paramInt1, paramInt2, paramInt3, paramInt4, paramInt5, paramInt6, paramDouble, 2, paramInt7);
    this.isempty = false;
  }
  
  public SchemaDateTime(int paramInt1, int paramInt2, int paramInt3, int paramInt4, int paramInt5, int paramInt6, double paramDouble) {
    setInternalValues(paramInt1, paramInt2, paramInt3, paramInt4, paramInt5, paramInt6, paramDouble, 0, 0);
    this.isempty = false;
  }
  
  public SchemaDateTime(Calendar paramCalendar) {
    setValue(paramCalendar);
  }
  
  public SchemaDateTime(String paramString) {
    parse(paramString);
  }
  
  public SchemaDateTime(SchemaType paramSchemaType) {
    assign(paramSchemaType);
  }
  
  public SchemaDateTime(SchemaTypeCalendar paramSchemaTypeCalendar) {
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
  
  public int getHour() {
    return this.hour;
  }
  
  public int getMinute() {
    return this.minute;
  }
  
  public int getSecond() {
    return this.second;
  }
  
  public double getPartSecond() {
    return this.partsecond;
  }
  
  public int getMillisecond() {
    return (int)Math.round(this.partsecond * 1000.0D);
  }
  
  public int hasTimezone() {
    return this.hasTZ;
  }
  
  public int getTimezoneOffset() {
    return (this.hasTZ != 2) ? 0 : this.offsetTZ;
  }
  
  public Calendar getValue() {
    Calendar calendar = Calendar.getInstance();
    calendar.set(this.year, this.month - 1, this.day, this.hour, this.minute, this.second);
    calendar.set(14, getMillisecond());
    this.hasTZ = 2;
    calendar.set(15, this.offsetTZ * 60000);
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
  
  public void setHour(int paramInt) {
    this.hour = paramInt;
    this.isempty = false;
  }
  
  public void setMinute(int paramInt) {
    this.minute = paramInt;
    this.isempty = false;
  }
  
  public void setSecond(int paramInt) {
    this.second = paramInt;
    this.isempty = false;
  }
  
  public void setPartSecond(double paramDouble) {
    this.partsecond = paramDouble;
    this.isempty = false;
  }
  
  public void setMillisecond(int paramInt) {
    this.partsecond = paramInt / 1000.0D;
    this.isempty = false;
  }
  
  public void setTimezone(int paramInt1, int paramInt2) {
    this.hasTZ = paramInt1;
    this.offsetTZ = paramInt2;
    this.isempty = false;
  }
  
  public void setValue(Calendar paramCalendar) {
    if (paramCalendar == null) {
      setEmpty();
      return;
    } 
    this.year = paramCalendar.get(1);
    this.month = paramCalendar.get(2) + 1;
    this.day = paramCalendar.get(5);
    this.hour = paramCalendar.get(11);
    this.minute = paramCalendar.get(12);
    this.second = paramCalendar.get(13);
    setMillisecond(paramCalendar.get(14));
    this.hasTZ = 0;
    this.isempty = false;
  }
  
  public void parse(String paramString) {
    String str = SchemaNormalizedString.normalize((byte)3, paramString);
    if (str == null || str.length() == 0) {
      setEmpty();
    } else if (!parseDateTime(str, 15)) {
      throw new StringParseException(str + " cannot be converted to a dateTime value", 0);
    } 
  }
  
  public void assign(SchemaType paramSchemaType) {
    if (paramSchemaType == null || paramSchemaType.isNull() || paramSchemaType.isEmpty()) {
      setEmpty();
    } else if (paramSchemaType instanceof SchemaDateTime) {
      setInternalValues(((SchemaDateTime)paramSchemaType).year, ((SchemaDateTime)paramSchemaType).month, ((SchemaDateTime)paramSchemaType).day, ((SchemaDateTime)paramSchemaType).hour, ((SchemaDateTime)paramSchemaType).minute, ((SchemaDateTime)paramSchemaType).second, ((SchemaDateTime)paramSchemaType).partsecond, ((SchemaDateTime)paramSchemaType).hasTZ, ((SchemaDateTime)paramSchemaType).offsetTZ);
      this.isempty = false;
    } else if (paramSchemaType instanceof SchemaDate) {
      setInternalValues(((SchemaDate)paramSchemaType).year, ((SchemaDate)paramSchemaType).month, ((SchemaDate)paramSchemaType).day, 0, 0, 0, 0.0D, 0, 0);
      this.isempty = false;
    } else if (paramSchemaType instanceof SchemaString) {
      parse(paramSchemaType.toString());
    } else {
      throw new TypesIncompatibleException(paramSchemaType, this);
    } 
  }
  
  public Object clone() {
    return new SchemaDateTime(this);
  }
  
  public String toString() {
    if (this.isempty)
      return ""; 
    StringBuffer stringBuffer = new StringBuffer();
    stringBuffer.append(toDateString());
    stringBuffer.append("T");
    stringBuffer.append(toTimeString());
    return stringBuffer.toString();
  }
  
  public static SchemaDateTime now() {
    return new SchemaDateTime(Calendar.getInstance());
  }
  
  public int calendarType() {
    return 1;
  }
  
  public SchemaDateTime dateTimeValue() {
    return new SchemaDateTime(this);
  }
  
  public SchemaDate dateValue() {
    return new SchemaDate(this);
  }
  
  public SchemaTime timeValue() {
    return new SchemaTime(this);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\xml\types\SchemaDateTime.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */