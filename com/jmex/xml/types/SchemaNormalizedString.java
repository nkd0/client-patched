package com.jmex.xml.types;

public class SchemaNormalizedString extends SchemaString {
  public static final byte WHITESPACE_PRESERVE = 1;
  
  public static final byte WHITESPACE_REPLACE = 2;
  
  public static final byte WHITESPACE_COLLAPSE = 3;
  
  public SchemaNormalizedString() {}
  
  public SchemaNormalizedString(String paramString) {
    super(paramString);
  }
  
  public SchemaNormalizedString(SchemaNormalizedString paramSchemaNormalizedString) {
    super(paramSchemaNormalizedString);
  }
  
  public static final String normalize(byte paramByte, String paramString) {
    return (paramString == null) ? null : ((paramByte == 3) ? paramString.replaceAll("\\s{2,}", "").trim() : ((paramByte == 2) ? paramString.replace('\n', ' ').replace('\r', ' ').replace('\t', ' ') : paramString));
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\xml\types\SchemaNormalizedString.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */