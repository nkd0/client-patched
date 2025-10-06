package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaString;
import com.jmex.xml.xml.XmlException;

public class fx_surface_type_enum extends SchemaString {
  public static final int EUNTYPED = 0;
  
  public static final int E1D = 1;
  
  public static final int E2D = 2;
  
  public static final int E3D = 3;
  
  public static final int ERECT = 4;
  
  public static final int ECUBE = 5;
  
  public static final int EDEPTH = 6;
  
  public static String[] sEnumValues = new String[] { "UNTYPED", "1D", "2D", "3D", "RECT", "CUBE", "DEPTH" };
  
  public fx_surface_type_enum() {}
  
  public fx_surface_type_enum(String paramString) {
    super(paramString);
    validate();
  }
  
  public fx_surface_type_enum(SchemaString paramSchemaString) {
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
      throw new XmlException("Value of fx_surface_type_enum is invalid."); 
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\fx_surface_type_enum.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */