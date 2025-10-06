package com.jmex.xml.types;

import java.math.BigDecimal;

public class SchemaTypeFactory {
  public static SchemaType createInstanceByString(String paramString) {
    if (paramString == null) {
      SchemaString schemaString = new SchemaString();
      schemaString.setNull();
      return schemaString;
    } 
    if (paramString.length() == 0)
      return new SchemaString(); 
    if (paramString.compareToIgnoreCase("false") == 0)
      return new SchemaBoolean(false); 
    if (paramString.compareToIgnoreCase("true") == 0)
      return new SchemaBoolean(true); 
    try {
      return new SchemaDateTime(paramString);
    } catch (StringParseException stringParseException) {
      try {
        return new SchemaDuration(paramString);
      } catch (StringParseException stringParseException1) {
        try {
          return new SchemaDate(paramString);
        } catch (StringParseException stringParseException2) {
          try {
            return new SchemaTime(paramString);
          } catch (StringParseException stringParseException3) {
            try {
              BigDecimal bigDecimal = new BigDecimal(paramString);
              return (SchemaType)((bigDecimal.scale() <= 0) ? ((bigDecimal.compareTo(new BigDecimal(2147483647)) <= 0 && bigDecimal.compareTo(new BigDecimal(-2147483648)) >= 0) ? new SchemaInt(bigDecimal.intValue()) : new SchemaInteger(bigDecimal.toBigInteger())) : new SchemaDecimal(bigDecimal));
            } catch (NumberFormatException numberFormatException) {
              return new SchemaString(paramString);
            } 
          } 
        } 
      } 
    } 
  }
  
  public static SchemaType createInstanceByObject(Object paramObject) {
    return (SchemaType)((paramObject instanceof Boolean) ? new SchemaBoolean(((Boolean)paramObject).booleanValue()) : ((paramObject instanceof Byte) ? new SchemaByte(((Byte)paramObject).byteValue()) : new SchemaString(paramObject.toString())));
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\xml\types\SchemaTypeFactory.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */