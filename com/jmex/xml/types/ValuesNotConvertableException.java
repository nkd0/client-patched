package com.jmex.xml.types;

public class ValuesNotConvertableException extends SchemaTypeException {
  protected SchemaType object1;
  
  protected SchemaType object2;
  
  public ValuesNotConvertableException(SchemaType paramSchemaType1, SchemaType paramSchemaType2) {
    super("Value '" + paramSchemaType1.toString() + "' could not be converted to type " + paramSchemaType2.getClass().getName());
    this.object1 = paramSchemaType1;
    this.object2 = paramSchemaType2;
  }
  
  public ValuesNotConvertableException(Exception paramException) {
    super(paramException);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\xml\types\ValuesNotConvertableException.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */