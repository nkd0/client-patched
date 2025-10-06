package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaString;

public class URIFragmentType extends SchemaString {
  public static String[] sPatternValues = new String[] { "(#(.*))" };
  
  public URIFragmentType() {}
  
  public URIFragmentType(String paramString) {
    super(paramString);
    validate();
  }
  
  public URIFragmentType(SchemaString paramSchemaString) {
    super(paramSchemaString);
    validate();
  }
  
  public static int getPatternCount() {
    return sPatternValues.length;
  }
  
  public static String getPatternValue(int paramInt) {
    return sPatternValues[paramInt];
  }
  
  public void validate() {}
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\URIFragmentType.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */