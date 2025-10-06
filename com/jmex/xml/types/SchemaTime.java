package com.jmex.xml.types;

import java.util.Calendar;
import java.util.SimpleTimeZone;

public class SchemaTime extends SchemaCalendarBase {
  public SchemaTime() {}
  
  public SchemaTime(SchemaTime paramSchemaTime) {
    setInternalValues(1, 1, 1, paramSchemaTime.hour, paramSchemaTime.minute, paramSchemaTime.second, paramSchemaTime.partsecond, paramSchemaTime.hasTZ, paramSchemaTime.offsetTZ);
    this.isempty = paramSchemaTime.isempty;
  }
  
  public SchemaTime(SchemaDateTime paramSchemaDateTime) {
    setInternalValues(1, 1, 1, paramSchemaDateTime.hour, paramSchemaDateTime.minute, paramSchemaDateTime.second, paramSchemaDateTime.partsecond, paramSchemaDateTime.hasTZ, paramSchemaDateTime.offsetTZ);
    this.isempty = paramSchemaDateTime.isempty;
  }
  
  public SchemaTime(int paramInt1, int paramInt2, int paramInt3, double paramDouble, int paramInt4) {
    setInternalValues(1, 1, 1, paramInt1, paramInt2, paramInt3, paramDouble, 2, paramInt4);
    this.isempty = false;
  }
  
  public SchemaTime(int paramInt1, int paramInt2, int paramInt3, double paramDouble) {
    setInternalValues(1, 1, 1, paramInt1, paramInt2, paramInt3, paramDouble, 0, 0);
    this.isempty = false;
  }
  
  public SchemaTime(Calendar paramCalendar) {
    setValue(paramCalendar);
  }
  
  public SchemaTime(String paramString) {
    parse(paramString);
  }
  
  public SchemaTime(SchemaType paramSchemaType) {
    assign(paramSchemaType);
  }
  
  public SchemaTime(SchemaTypeCalendar paramSchemaTypeCalendar) {
    assign(paramSchemaTypeCalendar);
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
    calendar.set(11, this.hour);
    calendar.set(12, this.minute);
    calendar.set(13, this.second);
    calendar.set(14, getMillisecond());
    this.hasTZ = 2;
    calendar.setTimeZone(new SimpleTimeZone(this.offsetTZ * 60000, ""));
    return calendar;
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
      setNull();
    } else {
      this.hour = paramCalendar.get(11);
      this.minute = paramCalendar.get(12);
      this.second = paramCalendar.get(13);
      setMillisecond(paramCalendar.get(14));
      this.hasTZ = 0;
      this.isempty = false;
    } 
  }
  
  public void parse(String paramString) {
    String str = SchemaNormalizedString.normalize((byte)3, paramString);
    if (str == null || str.length() == 0) {
      setEmpty();
    } else if (!parseDateTime(str, 8)) {
      throw new StringParseException(str + " cannot be converted to a time value", 0);
    } 
  }
  
  public void assign(SchemaType paramSchemaType) {
    if (paramSchemaType == null || paramSchemaType.isNull() || paramSchemaType.isEmpty()) {
      setEmpty();
    } else if (paramSchemaType instanceof SchemaTime) {
      setInternalValues(1, 1, 1, ((SchemaTime)paramSchemaType).hour, ((SchemaTime)paramSchemaType).minute, ((SchemaTime)paramSchemaType).second, ((SchemaTime)paramSchemaType).partsecond, ((SchemaTime)paramSchemaType).hasTZ, ((SchemaTime)paramSchemaType).offsetTZ);
    } else if (paramSchemaType instanceof SchemaDateTime) {
      setInternalValues(1, 1, 1, ((SchemaDateTime)paramSchemaType).hour, ((SchemaDateTime)paramSchemaType).minute, ((SchemaDateTime)paramSchemaType).second, ((SchemaDateTime)paramSchemaType).partsecond, ((SchemaDateTime)paramSchemaType).hasTZ, ((SchemaDateTime)paramSchemaType).offsetTZ);
    } else if (paramSchemaType instanceof SchemaString) {
      parse(paramSchemaType.toString());
    } else {
      throw new TypesIncompatibleException(paramSchemaType, this);
    } 
  }
  
  public Object clone() {
    return new SchemaTime(this);
  }
  
  public String toString() {
    return this.isempty ? "" : toTimeString();
  }
  
  public static SchemaTime now() {
    return new SchemaTime(Calendar.getInstance());
  }
  
  public int calendarType() {
    return 3;
  }
  
  public SchemaDateTime dateTimeValue() {
    throw new TypesIncompatibleException(this, new SchemaDateTime("2003-07-28T12:00:00"));
  }
  
  public SchemaDate dateValue() {
    throw new TypesIncompatibleException(this, new SchemaDate("2003-07-28"));
  }
  
  public SchemaTime timeValue() {
    return new SchemaTime(this);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\xml\types\SchemaTime.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */