package com.jmex.xml.types;

public class TypesIncompatibleException extends SchemaTypeException {
  protected SchemaType object1;
  
  protected SchemaType object2;
  
  public TypesIncompatibleException(SchemaType paramSchemaType1, SchemaType paramSchemaType2) {
    super("Incompatible schema-types");
    this.object1 = paramSchemaType1;
    this.object2 = paramSchemaType2;
  }
  
  public TypesIncompatibleException(Exception paramException) {
    super(paramException);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\xml\types\TypesIncompatibleException.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */