package com.jmex.xml.types;

import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public abstract class SchemaCalendarBase implements SchemaTypeCalendar {
  public static final int TZ_MISSING = 0;
  
  public static final int TZ_UTC = 1;
  
  public static final int TZ_OFFSET = 2;
  
  protected int year;
  
  protected int month;
  
  protected int day;
  
  protected int hour;
  
  protected int minute;
  
  protected int second;
  
  protected double partsecond;
  
  protected int hasTZ;
  
  protected int offsetTZ;
  
  protected boolean isempty;
  
  protected final int DateTimePart_Year = 1;
  
  protected final int DateTimePart_Month = 2;
  
  protected final int DateTimePart_Day = 4;
  
  protected final int DateTimePart_Date = 7;
  
  protected final int DateTimePart_Time = 8;
  
  static int[] monthStart = new int[] { 
      0, 31, 59, 90, 120, 151, 181, 212, 243, 273, 
      304, 334, 365 };
  
  static int[] monthStartLeap = new int[] { 
      0, 31, 60, 91, 121, 152, 182, 213, 244, 274, 
      305, 335, 366 };
  
  public SchemaCalendarBase() {
    setEmpty();
  }
  
  public void setNull() {
    setEmpty();
  }
  
  public void setEmpty() {
    setInternalValues(1, 1, 1, 0, 0, 0, 0.0D, 0, 0);
    this.isempty = true;
  }
  
  public boolean equals(Object paramObject) {
    if (!(paramObject instanceof SchemaCalendarBase))
      return false; 
    SchemaCalendarBase schemaCalendarBase = (SchemaCalendarBase)paramObject;
    return (this.year != schemaCalendarBase.year) ? false : ((this.month != schemaCalendarBase.month) ? false : ((this.day != schemaCalendarBase.day) ? false : ((this.hour != schemaCalendarBase.hour) ? false : ((this.minute != schemaCalendarBase.minute) ? false : ((this.second != schemaCalendarBase.second) ? false : ((this.partsecond != schemaCalendarBase.partsecond) ? false : ((this.hasTZ != schemaCalendarBase.hasTZ) ? false : (!(this.offsetTZ != schemaCalendarBase.offsetTZ)))))))));
  }
  
  public int hashCode() {
    return (int)Double.doubleToLongBits(getApproximatedTotal());
  }
  
  public String toDateString() {
    StringBuffer stringBuffer = new StringBuffer();
    stringBuffer.append((new DecimalFormat("0000")).format(this.year));
    stringBuffer.append("-");
    stringBuffer.append((new DecimalFormat("00")).format(this.month));
    stringBuffer.append("-");
    stringBuffer.append((new DecimalFormat("00")).format(this.day));
    return stringBuffer.toString();
  }
  
  public String toTimeString() {
    StringBuffer stringBuffer = new StringBuffer();
    stringBuffer.append((new DecimalFormat("00")).format(this.hour));
    stringBuffer.append(":");
    stringBuffer.append((new DecimalFormat("00")).format(this.minute));
    stringBuffer.append(":");
    stringBuffer.append((new DecimalFormat("00")).format(this.second));
    if (this.partsecond > 0.0D && this.partsecond < 1.0D) {
      String str = (new DecimalFormat("0.0###############")).format(this.partsecond);
      stringBuffer.append(".");
      stringBuffer.append(str.substring(2, str.length()));
    } 
    if (this.hasTZ == 1) {
      stringBuffer.append("Z");
    } else if (this.hasTZ == 2) {
      int i = this.offsetTZ;
      if (this.offsetTZ < 0) {
        stringBuffer.append("-");
        i = -this.offsetTZ;
      } else {
        stringBuffer.append("+");
      } 
      stringBuffer.append((new DecimalFormat("00")).format((i / 60)));
      stringBuffer.append(":");
      stringBuffer.append((new DecimalFormat("00")).format((i % 60)));
    } 
    return stringBuffer.toString();
  }
  
  public int length() {
    return toString().length();
  }
  
  public boolean booleanValue() {
    return true;
  }
  
  public boolean isEmpty() {
    return this.isempty;
  }
  
  public boolean isNull() {
    return isEmpty();
  }
  
  public int compareTo(Object paramObject) {
    return compareTo((SchemaCalendarBase)paramObject);
  }
  
  public int compareTo(SchemaCalendarBase paramSchemaCalendarBase) {
    return (int)(getApproximatedTotal() - paramSchemaCalendarBase.getApproximatedTotal());
  }
  
  protected void parseDate(String paramString) throws StringParseException {
    if (paramString.length() == 0) {
      this.isempty = true;
    } else {
      if (paramString.length() < 10)
        throw new StringParseException("date-part of string is too short", 0); 
      try {
        byte b = 0;
        if (paramString.substring(0, 1).equals("-"))
          b = 1; 
        this.year = Integer.parseInt(paramString.substring(0, b + 4));
        if (!paramString.substring(b + 4, b + 5).equals("-"))
          throw new StringParseException("invalid date format", 2); 
        this.month = Integer.parseInt(paramString.substring(b + 5, b + 7));
        if (!paramString.substring(b + 7, b + 8).equals("-"))
          throw new StringParseException("invalid date format", 2); 
        this.day = Integer.parseInt(paramString.substring(b + 8, paramString.length()));
      } catch (NumberFormatException numberFormatException) {
        throw new StringParseException("invalid date format", 2);
      } 
      this.isempty = false;
    } 
  }
  
  protected void parseTime(String paramString) throws StringParseException {
    if (paramString.length() < 8)
      throw new StringParseException("time-part of string is too short", 0); 
    try {
      int i = 0;
      this.hour = Integer.parseInt(paramString.substring(i, i + 2));
      if (!paramString.substring(i + 2, i + 3).equals(":"))
        throw new StringParseException("invalid date format", 2); 
      this.minute = Integer.parseInt(paramString.substring(i + 3, i + 5));
      if (!paramString.substring(i + 5, i + 6).equals(":"))
        throw new StringParseException("invalid date format", 2); 
      this.second = Integer.parseInt(paramString.substring(i + 6, i + 8));
      int j = i + 8;
      this.partsecond = 0.0D;
      if (paramString.length() > i + 8) {
        i = j;
        int k = paramString.length();
        int m = paramString.indexOf("Z", i);
        if (m > -1 && m < k)
          k = m; 
        m = paramString.indexOf("+", i);
        if (m > -1 && m < k)
          k = m; 
        m = paramString.indexOf("-", i);
        if (m > -1 && m < k)
          k = m; 
        j = k;
        this.partsecond = Double.parseDouble("0" + paramString.substring(i, k));
      } 
      this.hasTZ = 0;
      this.offsetTZ = 0;
      if (paramString.length() > j && paramString.substring(j, j + 1).equals("Z")) {
        this.hasTZ = 1;
      } else if (paramString.length() == j + 6) {
        this.hasTZ = 2;
        this.offsetTZ = Integer.parseInt(paramString.substring(j + 1, j + 3)) * 60 + Integer.parseInt(paramString.substring(j + 4, j + 6));
        if (paramString.substring(j, j + 1).equals("-"))
          this.offsetTZ = -this.offsetTZ; 
      } 
    } catch (NumberFormatException numberFormatException) {
      throw new StringParseException("invalid number format", 2);
    } 
    this.isempty = false;
  }
  
  protected boolean parseDateTime(String paramString, int paramInt) {
    ParseContext parseContext = new ParseContext(paramString);
    boolean bool1 = ((paramInt & 0x7) != 0) ? true : false;
    boolean bool2 = ((paramInt & 0x8) != 0) ? true : false;
    RefInt refInt1 = new RefInt(0);
    RefInt refInt2 = new RefInt(0);
    RefInt refInt3 = new RefInt(0);
    RefInt refInt4 = new RefInt(0);
    RefInt refInt5 = new RefInt(0);
    double d = 0.0D;
    this.hasTZ = 0;
    this.offsetTZ = 0;
    if (bool1) {
      boolean bool = parseContext.checkAndAdvance('-');
      if ((paramInt & 0x1) != 0) {
        byte b = 0;
        RefInt refInt = new RefInt(0);
        while (parseContext.readDigitAndAdvance(refInt, 1, 9)) {
          refInt1.value = refInt1.value * 10 + refInt.value;
          b++;
          refInt.value = 0;
          if (b >= 8)
            return false; 
        } 
        if (b < 4)
          return false; 
        if (b > 4 && refInt1.value < 10000)
          return false; 
        if (bool)
          refInt1.value = -refInt1.value; 
      } 
      if ((paramInt & 0x6) != 0) {
        if (!parseContext.checkAndAdvance('-'))
          return false; 
        if ((paramInt & 0x2) != 0) {
          if (!parseContext.readDigitAndAdvance(refInt2, 10, 1))
            return false; 
          if (!parseContext.readDigitAndAdvance(refInt2, 1, (refInt2.value < 10) ? 9 : 2))
            return false; 
          if (refInt2.value == 0)
            return false; 
        } 
        if ((paramInt & 0x4) != 0) {
          if (!parseContext.checkAndAdvance('-'))
            return false; 
          byte b = (refInt2.value != 2) ? 3 : 2;
          if (!parseContext.readDigitAndAdvance(refInt3, 10, b))
            return false; 
          if (!parseContext.readDigitAndAdvance(refInt3, 1, 9))
            return false; 
          if (refInt3.value == 0 || refInt3.value > 31)
            return false; 
          if ((paramInt & 0x2) != 0) {
            boolean bool3 = (refInt2.value <= 7) ? true : false;
            boolean bool4 = ((refInt2.value & 0x1) == 0) ? true : false;
            if (bool3 == bool4 && refInt3.value > 30)
              return false; 
            if (refInt2.value == 2 && refInt3.value > 29)
              return false; 
            if (refInt2.value == 2 && (paramInt & 0x1) != 0 && (refInt1.value % 4 != 0 || refInt1.value % 100 == 0) && refInt1.value % 400 != 0 && refInt3.value > 28)
              return false; 
          } 
        } 
      } 
      if (bool2 && !parseContext.checkAndAdvance('T'))
        return false; 
    } 
    if (bool2) {
      if (!parseContext.readDigitAndAdvance(refInt4, 10, 2))
        return false; 
      if (!parseContext.readDigitAndAdvance(refInt4, 1, (refInt4.value < 20) ? 9 : 4))
        return false; 
      if (!parseContext.checkAndAdvance(':'))
        return false; 
      boolean bool3 = (refInt4.value == 24) ? false : true;
      boolean bool4 = (refInt4.value == 24) ? false : true;
      if (!parseContext.readDigitAndAdvance(refInt5, 10, bool3))
        return false; 
      if (!parseContext.readDigitAndAdvance(refInt5, 1, bool4))
        return false; 
      if (!parseContext.checkAndAdvance(':'))
        return false; 
      RefInt refInt = new RefInt(0);
      if (!parseContext.readDigitAndAdvance(refInt, 10, bool3))
        return false; 
      if (!parseContext.readDigitAndAdvance(refInt, 1, bool4))
        return false; 
      d = refInt.value;
      if (parseContext.checkAndAdvance('.')) {
        RefInt refInt6 = new RefInt(0);
        byte b = 0;
        while (parseContext.readDigitAndAdvance(refInt6, 1, 9)) {
          refInt6.value *= 10;
          if (++b >= 8)
            break; 
        } 
        if (b == 0)
          return false; 
        d += refInt6.value * Math.pow(10.0D, (-b - 1));
        while (parseContext.readDigitAndAdvance(refInt6, 0, 9));
      } 
    } 
    if (parseContext.checkAndAdvance('Z')) {
      this.hasTZ = 1;
      this.offsetTZ = 0;
    } else if (parseContext.check('+') || parseContext.check('-')) {
      boolean bool = parseContext.check('-');
      parseContext.advance();
      RefInt refInt = new RefInt(0);
      if (!parseContext.readDigitAndAdvance(refInt, 600, 9))
        return false; 
      if (!parseContext.readDigitAndAdvance(refInt, 60, 9))
        return false; 
      if (!parseContext.checkAndAdvance(':'))
        return false; 
      if (!parseContext.readDigitAndAdvance(refInt, 10, 5))
        return false; 
      if (!parseContext.readDigitAndAdvance(refInt, 1, 9))
        return false; 
      this.hasTZ = 2;
      this.offsetTZ = bool ? -refInt.value : refInt.value;
    } 
    if (parseContext.isValid())
      return false; 
    setInternalValues(refInt1.value, refInt2.value, refInt3.value, refInt4.value, refInt5.value, (int)d, d * 1000.0D % 1000.0D / 1000.0D, this.hasTZ, this.offsetTZ);
    return true;
  }
  
  public double getApproximatedTotal() {
    return this.second + 60.0D * (this.minute + 60.0D * (this.hour + 24.0D * (this.day + 31.0D * (this.month + 12.0D * this.year)))) + this.partsecond;
  }
  
  public long getTimeValue() {
    null = 0L;
    int i = this.year;
    int j = (this.month - 1) % 12;
    if (j < 0)
      j += 12; 
    i += (this.month - j - 1) / 12;
    int k = i - 1;
    int m = k % 400;
    if (m < 0)
      m += 400; 
    null += ((k - m) / 400 * 146097);
    null += (m / 100 * 36524);
    m %= 100;
    null += (m / 4 * 1461);
    m %= 4;
    null += (m * 365);
    if (i % 4 == 0 && (i % 100 != 0 || i % 400 == 0)) {
      null += monthStartLeap[j];
    } else {
      null += monthStart[j];
    } 
    null += (this.day - 1);
    null = null * 24L + this.hour;
    null = null * 60L + this.minute - this.offsetTZ;
    return (long)(((null * 60L + this.second) + this.partsecond) * 1000.0D);
  }
  
  public void setTimeFromTimeValue(long paramLong) {
    paramLong %= 86400000L;
    if (paramLong < 0L)
      paramLong += 86400000L; 
    this.partsecond = (paramLong % 1000L) / 1000.0D;
    paramLong /= 1000L;
    this.second = (int)(paramLong % 60L);
    paramLong /= 60L;
    this.minute = (int)(paramLong % 60L);
    paramLong /= 60L;
    this.hour = (int)(paramLong % 24L);
  }
  
  public void setDateFromTimeValue(long paramLong) {
    int[] arrayOfInt;
    long l = paramLong % 86400000L;
    int i = (int)(paramLong / 86400000L);
    if (l < 0L)
      i--; 
    this.year = (i < 0) ? -1 : 1;
    this.month = 1;
    this.day = 1;
    this.year += 400 * i / 146097;
    i %= 146097;
    if (i == 146096) {
      this.year += 399;
      i = 365;
    } else {
      this.year += 100 * i / 36524;
      i %= 36524;
      this.year += 4 * i / 1461;
      i %= 1461;
      if (i == 1460) {
        this.year += 3;
        i = 365;
      } else {
        this.year += i / 365;
        i %= 365;
      } 
    } 
    if (i < 0)
      i += 365; 
    if (this.year % 4 == 0 && (this.year % 100 != 0 || this.year % 400 == 0)) {
      arrayOfInt = monthStartLeap;
    } else {
      arrayOfInt = monthStart;
    } 
    while (i >= arrayOfInt[this.month])
      this.month++; 
    this.day = i - arrayOfInt[this.month - 1] + 1;
  }
  
  public Date getDate() {
    String str = toDateString() + " " + toTimeString();
    try {
      return (new SimpleDateFormat("yyyy-MM-dd HH:mm:ss")).parse(str);
    } catch (ParseException parseException) {
      throw new StringParseException("Could not convert to date.", 0);
    } 
  }
  
  protected void setInternalValues(int paramInt1, int paramInt2, int paramInt3, int paramInt4, int paramInt5, int paramInt6, double paramDouble, int paramInt7, int paramInt8) {
    this.year = paramInt1;
    this.month = paramInt2;
    this.day = paramInt3;
    this.hour = paramInt4;
    this.minute = paramInt5;
    this.second = paramInt6;
    this.partsecond = paramDouble;
    this.hasTZ = paramInt7;
    this.offsetTZ = paramInt8;
    this.isempty = false;
  }
  
  public SchemaDuration durationValue() {
    throw new TypesIncompatibleException(this, new SchemaDuration("PT"));
  }
  
  class ParseContext {
    String source;
    
    int index;
    
    public ParseContext(String param1String) {
      this.source = param1String;
      this.index = 0;
    }
    
    public boolean isValid() {
      return (this.index < this.source.length());
    }
    
    public boolean check(char param1Char) {
      return !isValid() ? false : ((this.source.charAt(this.index) == param1Char));
    }
    
    public boolean checkAndAdvance(char param1Char) {
      if (!check(param1Char))
        return false; 
      advance();
      return true;
    }
    
    public void advance() {
      this.index++;
    }
    
    public boolean readDigitAndAdvance(SchemaCalendarBase.RefInt param1RefInt, int param1Int1, int param1Int2) {
      if (!isValid())
        return false; 
      char c = this.source.charAt(this.index);
      if (c < '0' || c > '9')
        return false; 
      int i = c - 48;
      if (i > param1Int2)
        return false; 
      param1RefInt.value += i * param1Int1;
      advance();
      return true;
    }
  }
  
  class RefInt {
    public int value;
    
    RefInt(int param1Int) {
      this.value = param1Int;
    }
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\xml\types\SchemaCalendarBase.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */