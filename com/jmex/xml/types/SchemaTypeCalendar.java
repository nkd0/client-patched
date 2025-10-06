package com.jmex.xml.types;

public interface SchemaTypeCalendar extends SchemaType {
  public static final int CALENDAR_VALUE_UNDEFINED = -1;
  
  public static final int CALENDAR_VALUE_DURATION = 0;
  
  public static final int CALENDAR_VALUE_DATETIME = 1;
  
  public static final int CALENDAR_VALUE_DATE = 2;
  
  public static final int CALENDAR_VALUE_TIME = 3;
  
  int calendarType();
  
  SchemaDuration durationValue();
  
  SchemaDateTime dateTimeValue();
  
  SchemaDate dateValue();
  
  SchemaTime timeValue();
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\xml\types\SchemaTypeCalendar.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */