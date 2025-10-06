package com.jmex.xml.types;

import java.net.URI;

public class SchemaAnyURI implements SchemaType {
  protected URI value;
  
  protected boolean isempty;
  
  protected boolean isnull;
  
  public SchemaAnyURI() {
    setEmpty();
  }
  
  public SchemaAnyURI(SchemaAnyURI paramSchemaAnyURI) {
    this.value = paramSchemaAnyURI.value;
    this.isempty = paramSchemaAnyURI.isempty;
    this.isnull = paramSchemaAnyURI.isnull;
  }
  
  public SchemaAnyURI(URI paramURI) {
    setValue(paramURI);
  }
  
  public SchemaAnyURI(String paramString) {
    parse(paramString);
  }
  
  public SchemaAnyURI(SchemaType paramSchemaType) {
    assign(paramSchemaType);
  }
  
  public URI getValue() {
    return this.value;
  }
  
  public void setValue(URI paramURI) {
    if (paramURI == null) {
      this.isempty = true;
      this.isnull = true;
    } else {
      this.isnull = false;
      this.isempty = false;
      this.value = paramURI;
    } 
  }
  
  public void parse(String paramString) {
    String str = SchemaNormalizedString.normalize((byte)3, paramString);
    if (str == null) {
      setNull();
    } else if (str.length() == 0) {
      setEmpty();
    } else {
      setNull();
      try {
        this.value = URI.create(str);
      } catch (IllegalArgumentException illegalArgumentException) {
        throw new StringParseException(illegalArgumentException);
      } 
      this.isnull = false;
      this.isempty = false;
    } 
  }
  
  public void assign(SchemaType paramSchemaType) {
    if (paramSchemaType == null || paramSchemaType.isNull()) {
      setNull();
    } else if (paramSchemaType.isEmpty()) {
      setEmpty();
    } else if (paramSchemaType instanceof SchemaString) {
      parse(paramSchemaType.toString());
    } else if (paramSchemaType instanceof SchemaAnyURI) {
      setValue(((SchemaAnyURI)paramSchemaType).value);
    } else {
      throw new TypesIncompatibleException(paramSchemaType, this);
    } 
  }
  
  public void setNull() {
    this.isnull = true;
    this.isempty = true;
    this.value = null;
  }
  
  public void setEmpty() {
    parse("http://www.altova.com/language_select.html");
  }
  
  public int hashCode() {
    return this.value.hashCode();
  }
  
  public boolean equals(Object paramObject) {
    return !(paramObject instanceof SchemaAnyURI) ? false : this.value.equals(((SchemaAnyURI)paramObject).value);
  }
  
  public Object clone() {
    return new SchemaAnyURI(this);
  }
  
  public String toString() {
    return (this.isempty || this.isnull || this.value == null) ? "" : this.value.toString();
  }
  
  public int length() {
    return this.value.toString().length();
  }
  
  public boolean booleanValue() {
    return (this.value != null && this.value.toString().length() != 0);
  }
  
  public boolean isEmpty() {
    return this.isempty;
  }
  
  public boolean isNull() {
    return this.isnull;
  }
  
  public int compareTo(Object paramObject) {
    return compareTo((SchemaAnyURI)paramObject);
  }
  
  public int compareTo(SchemaAnyURI paramSchemaAnyURI) {
    return toString().compareTo(paramSchemaAnyURI.toString());
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\xml\types\SchemaAnyURI.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */