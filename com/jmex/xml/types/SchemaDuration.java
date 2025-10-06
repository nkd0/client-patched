package com.jmex.xml.types;

import java.text.DecimalFormat;

public class SchemaDuration extends SchemaCalendarBase {
  protected boolean bNegative;
  
  public SchemaDuration() {
    setEmpty();
  }
  
  public SchemaDuration(SchemaDuration paramSchemaDuration) {
    this.year = paramSchemaDuration.year;
    this.month = paramSchemaDuration.month;
    this.day = paramSchemaDuration.day;
    this.hour = paramSchemaDuration.hour;
    this.minute = paramSchemaDuration.minute;
    this.second = paramSchemaDuration.second;
    this.partsecond = paramSchemaDuration.partsecond;
    this.hasTZ = paramSchemaDuration.hasTZ;
    this.offsetTZ = paramSchemaDuration.offsetTZ;
    this.bNegative = paramSchemaDuration.isNegative();
    this.isempty = paramSchemaDuration.isempty;
  }
  
  public SchemaDuration(int paramInt1, int paramInt2, int paramInt3, int paramInt4, int paramInt5, int paramInt6, double paramDouble, boolean paramBoolean) {
    setYear(paramInt1);
    setMonth(paramInt2);
    setDay(paramInt3);
    setHour(paramInt4);
    setMinute(paramInt5);
    setSecond(paramInt6);
    setPartSecond(paramDouble);
    this.bNegative = paramBoolean;
    this.isempty = false;
  }
  
  public SchemaDuration(String paramString) {
    parse(paramString);
  }
  
  public SchemaDuration(SchemaType paramSchemaType) {
    assign(paramSchemaType);
  }
  
  public SchemaDuration(SchemaTypeCalendar paramSchemaTypeCalendar) {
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
  
  public boolean isNegative() {
    return this.bNegative;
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
    int i = paramInt;
    if (i < 0) {
      int j = paramInt / 1000 + 1;
      i = j * 1000 + paramInt;
      if (!this.bNegative) {
        this.second -= j;
      } else {
        this.second += j - 1;
      } 
    } 
    if (i >= 1000) {
      int j = i / 1000;
      i %= 1000;
      if (!this.bNegative) {
        this.second += j;
      } else {
        this.second -= j;
      } 
    } 
    this.partsecond = i / 1000.0D;
    this.isempty = false;
  }
  
  public void setNegative(boolean paramBoolean) {
    this.bNegative = paramBoolean;
    this.isempty = false;
  }
  
  public void assign(SchemaType paramSchemaType) {
    if (paramSchemaType == null || paramSchemaType.isNull() || paramSchemaType.isEmpty()) {
      setEmpty();
    } else if (paramSchemaType instanceof SchemaDuration) {
      setInternalValues(((SchemaDuration)paramSchemaType).year, ((SchemaDuration)paramSchemaType).month, ((SchemaDuration)paramSchemaType).day, ((SchemaDuration)paramSchemaType).hour, ((SchemaDuration)paramSchemaType).minute, ((SchemaDuration)paramSchemaType).second, ((SchemaDuration)paramSchemaType).partsecond, 0, 0);
      this.bNegative = ((SchemaDuration)paramSchemaType).bNegative;
    } else if (paramSchemaType instanceof SchemaString) {
      parse(paramSchemaType.toString());
    } else {
      throw new TypesIncompatibleException(paramSchemaType, this);
    } 
  }
  
  public void setEmpty() {
    setInternalValues(0, 0, 0, 0, 0, 0, 0.0D, 0, 0);
    this.bNegative = false;
    this.isempty = true;
  }
  
  public Object clone() {
    return new SchemaDuration(this);
  }
  
  public String toString() {
    if (this.isempty)
      return ""; 
    StringBuffer stringBuffer = new StringBuffer();
    if (this.bNegative)
      stringBuffer.append("-"); 
    stringBuffer.append("P");
    if (this.year != 0) {
      stringBuffer.append((new DecimalFormat("0")).format(this.year));
      stringBuffer.append("Y");
    } 
    if (this.month != 0) {
      stringBuffer.append((new DecimalFormat("0")).format(this.month));
      stringBuffer.append("M");
    } 
    if (this.day != 0) {
      stringBuffer.append((new DecimalFormat("0")).format(this.day));
      stringBuffer.append("D");
    } 
    if (this.hour != 0 || this.minute != 0 || this.second != 0 || this.partsecond > 0.0D) {
      stringBuffer.append("T");
      if (this.hour != 0) {
        stringBuffer.append((new DecimalFormat("0")).format(this.hour));
        stringBuffer.append("H");
      } 
      if (this.minute != 0) {
        stringBuffer.append((new DecimalFormat("0")).format(this.minute));
        stringBuffer.append("M");
      } 
      if (this.second != 0)
        stringBuffer.append((new DecimalFormat("0")).format(this.second)); 
      if (this.partsecond > 0.0D && this.partsecond < 1.0D) {
        String str = (new DecimalFormat("0.0###############")).format(this.partsecond);
        stringBuffer.append(".");
        stringBuffer.append(str.substring(2, str.length()));
      } 
      if (this.second != 0 || (this.partsecond > 0.0D && this.partsecond < 1.0D))
        stringBuffer.append("S"); 
    } 
    if (stringBuffer.length() == 1)
      stringBuffer.append("T0S"); 
    return stringBuffer.toString();
  }
  
  public boolean booleanValue() {
    return true;
  }
  
  public void parse(String paramString) {
    String str = SchemaNormalizedString.normalize((byte)3, paramString);
    if (str == null) {
      this.isempty = true;
      return;
    } 
    if (str.length() == 0) {
      this.isempty = true;
      return;
    } 
    byte b = 0;
    this.bNegative = false;
    this.day = 0;
    this.hour = 0;
    this.minute = 0;
    this.second = 0;
    this.partsecond = 0.0D;
    this.month = 0;
    this.year = 0;
    if (str.charAt(b) == '-') {
      this.bNegative = true;
      b++;
    } 
    if (b == str.length() || str.charAt(b) != 'P')
      throw new StringParseException("Duration must start with P or -P followed by a duration value.", 2); 
    b++;
    int i;
    for (i = 0; b != str.length(); i = b2 + 1) {
      if (i == 8)
        throw new StringParseException("Extra data after duration value.", 2); 
      if (str.charAt(b) == 'T') {
        if (i >= 4)
          throw new StringParseException("Multiple Ts inside duration value.", 2); 
        i = 4;
        b++;
      } 
      if (i == 3)
        throw new StringParseException("Extra data after duration value.", 2); 
      if (b == str.length() || str.charAt(b) < '0' || str.charAt(b) > '9')
        throw new StringParseException("Invalid numeric data in duration value.", 2); 
      int j = 0;
      byte b1 = 0;
      while (b != str.length() && str.charAt(b) >= '0' && str.charAt(b) <= '9') {
        if (j >= 100000000)
          throw new StringParseException("Numeric overflow in duration value.", 2); 
        j = j * 10 + str.charAt(b) - 48;
        b1++;
        b++;
      } 
      if (b == str.length())
        throw new StringParseException("Duration value missing component designator.", 2); 
      byte b2 = 8;
      switch (str.charAt(b)) {
        case 'Y':
          if (i >= 4) {
            b2 = 8;
            break;
          } 
          b2 = 0;
          break;
        case 'M':
          if (i >= 4) {
            b2 = 5;
            break;
          } 
          b2 = 1;
          break;
        case 'D':
          if (i >= 4) {
            b2 = 8;
            break;
          } 
          b2 = 2;
          break;
        case 'H':
          if (i >= 4) {
            b2 = 4;
            break;
          } 
          b2 = 8;
          break;
        case 'S':
          if (i >= 7) {
            b2 = 7;
            break;
          } 
          if (i >= 4) {
            b2 = 6;
            break;
          } 
          b2 = 8;
          break;
        case '.':
          if (i >= 4) {
            b2 = 6;
            break;
          } 
          b2 = 8;
          break;
      } 
      if (b2 == 8 || b2 < i)
        throw new StringParseException("Invalid or duplicate component designator.", 2); 
      b++;
      switch (b2) {
        case 0:
          this.year = j;
          break;
        case 1:
          this.month = j;
          break;
        case 2:
          this.day = j;
          break;
        case 4:
          this.hour = j;
          break;
        case 5:
          this.minute = j;
          break;
        case 6:
          this.second = j;
          break;
        case 7:
          this.partsecond = j * Math.pow(0.1D, b1);
          break;
      } 
    } 
    if (i == 0)
      throw new StringParseException("No components given after P in duration value.", 2); 
    this.isempty = false;
  }
  
  public int calendarType() {
    return 0;
  }
  
  public SchemaDuration durationValue() {
    return new SchemaDuration(this);
  }
  
  public SchemaDateTime dateTimeValue() {
    throw new TypesIncompatibleException(this, new SchemaDateTime("2003-07-28T12:00:00"));
  }
  
  public SchemaDate dateValue() {
    throw new TypesIncompatibleException(this, new SchemaDate("2003-07-28"));
  }
  
  public SchemaTime timeValue() {
    throw new TypesIncompatibleException(this, new SchemaTime("12:00:00"));
  }
  
  public long getDayTimeValue() {
    boolean bool = this.bNegative ? true : true;
    return (long)(((((this.day * 24L + this.hour) * 60L + this.minute) * 60L + this.second) + this.partsecond) * 1000.0D) * bool;
  }
  
  public int getYearMonthValue() {
    byte b = this.bNegative ? -1 : 1;
    return (this.year * 12 + this.month) * b;
  }
  
  public void setYearMonthValue(int paramInt) {
    if (paramInt < 0) {
      this.bNegative = true;
      paramInt = -paramInt;
    } else {
      this.bNegative = false;
    } 
    this.year = paramInt / 12;
    this.month = paramInt % 12;
  }
  
  public void setDayTimeValue(long paramLong) {
    if (paramLong < 0L) {
      this.bNegative = true;
      paramLong = -paramLong;
    } else {
      this.bNegative = false;
    } 
    this.day = (int)(paramLong / 86400000L);
    paramLong %= 86400000L;
    this.hour = (int)(paramLong / 3600000L);
    paramLong %= 3600000L;
    this.minute = (int)(paramLong / 60000L);
    paramLong %= 60000L;
    this.second = (int)(paramLong / 1000L);
    paramLong %= 1000L;
    this.partsecond = paramLong / 1000.0D;
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\xml\types\SchemaDuration.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */