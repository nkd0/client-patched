package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaString;
import com.jmex.xml.xml.XmlException;

public class fx_surface_format_hint_precision_enum extends SchemaString {
  public static final int ELOW = 0;
  
  public static final int EMID = 1;
  
  public static final int EHIGH = 2;
  
  public static String[] sEnumValues = new String[] { "LOW", "MID", "HIGH" };
  
  public fx_surface_format_hint_precision_enum() {}
  
  public fx_surface_format_hint_precision_enum(String paramString) {
    super(paramString);
    validate();
  }
  
  public fx_surface_format_hint_precision_enum(SchemaString paramSchemaString) {
    super(paramSchemaString);
    validate();
  }
  
  public static int getEnumerationCount() {
    return sEnumValues.length;
  }
  
  public static String getEnumerationValue(int paramInt) {
    return sEnumValues[paramInt];
  }
  
  public static boolean isValidEnumerationValue(String paramString) {
    for (byte b = 0; b < sEnumValues.length; b++) {
      if (paramString.equals(sEnumValues[b]))
        return true; 
    } 
    return false;
  }
  
  public void validate() {
    if (!isValidEnumerationValue(toString()))
      throw new XmlException("Value of fx_surface_format_hint_precision_enum is invalid."); 
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\fx_surface_format_hint_precision_enum.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */