package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaString;
import com.jmex.xml.xml.XmlException;

public class fx_surface_face_enum extends SchemaString {
  public static final int EPOSITIVE_X = 0;
  
  public static final int ENEGATIVE_X = 1;
  
  public static final int EPOSITIVE_Y = 2;
  
  public static final int ENEGATIVE_Y = 3;
  
  public static final int EPOSITIVE_Z = 4;
  
  public static final int ENEGATIVE_Z = 5;
  
  public static String[] sEnumValues = new String[] { "POSITIVE_X", "NEGATIVE_X", "POSITIVE_Y", "NEGATIVE_Y", "POSITIVE_Z", "NEGATIVE_Z" };
  
  public fx_surface_face_enum() {}
  
  public fx_surface_face_enum(String paramString) {
    super(paramString);
    validate();
  }
  
  public fx_surface_face_enum(SchemaString paramSchemaString) {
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
      throw new XmlException("Value of fx_surface_face_enum is invalid."); 
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\fx_surface_face_enum.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */