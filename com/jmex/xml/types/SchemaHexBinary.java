package com.jmex.xml.types;

public class SchemaHexBinary extends SchemaBinaryBase {
  protected final char[] FINAL_ENCODE = new char[] { 
      '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 
      'A', 'B', 'C', 'D', 'E', 'F' };
  
  protected final byte[] FINAL_DECODE = new byte[] { 
      -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 
      -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 
      -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 
      -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 
      -1, -1, -1, -1, -1, -1, -1, -1, 0, 1, 
      2, 3, 4, 5, 6, 7, 8, 9, -1, -1, 
      -1, -1, -1, -1, -1, 10, 11, 12, 13, 14, 
      15, -1, -1, -1, -1, -1, -1, -1, -1, -1, 
      -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 
      -1, -1, -1, -1, -1, -1, -1, 10, 11, 12, 
      13, 14, 15, -1, -1, -1, -1, -1, -1, -1, 
      -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 
      -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 
      -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 
      -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 
      -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 
      -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 
      -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 
      -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 
      -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 
      -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 
      -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 
      -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 
      -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 
      -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 
      -1, -1, -1, -1, -1, -1 };
  
  public SchemaHexBinary() {}
  
  public SchemaHexBinary(SchemaHexBinary paramSchemaHexBinary) {
    this.value = paramSchemaHexBinary.value;
    this.isempty = paramSchemaHexBinary.isempty;
    this.isnull = paramSchemaHexBinary.isnull;
  }
  
  public SchemaHexBinary(byte[] paramArrayOfbyte) {
    setValue(paramArrayOfbyte);
  }
  
  public SchemaHexBinary(String paramString) {
    parse(paramString);
  }
  
  public SchemaHexBinary(SchemaType paramSchemaType) {
    assign(paramSchemaType);
  }
  
  public SchemaHexBinary(SchemaTypeBinary paramSchemaTypeBinary) {
    assign(paramSchemaTypeBinary);
  }
  
  public void parse(String paramString) {
    String str = SchemaNormalizedString.normalize((byte)3, paramString);
    if (str == null) {
      setNull();
    } else if (str.length() == 0) {
      setEmpty();
    } else {
      char[] arrayOfChar = str.toCharArray();
      this.value = new byte[arrayOfChar.length >> 1];
      byte b1 = 0;
      byte b2 = 0;
      while (b1 < arrayOfChar.length) {
        byte b = this.FINAL_DECODE[arrayOfChar[b1++]];
        if (b != -1) {
          this.value[b2 >> 1] = (byte)(this.value[b2 >> 1] | (byte)(((b2 & 0x1) == 1) ? b : (b << 4)));
          b2++;
        } 
      } 
      this.isnull = false;
      this.isempty = (this.value.length == 0);
    } 
  }
  
  public int hashCode() {
    return this.value.hashCode();
  }
  
  public boolean equals(Object paramObject) {
    return !(paramObject instanceof SchemaHexBinary) ? false : ((this.value == ((SchemaHexBinary)paramObject).value));
  }
  
  public Object clone() {
    return new SchemaHexBinary(this);
  }
  
  public String toString() {
    if (this.isempty || this.isnull || this.value == null)
      return ""; 
    char[] arrayOfChar = new char[this.value.length << 1];
    for (byte b = 0; b < this.value.length; b++) {
      arrayOfChar[b << 1] = this.FINAL_ENCODE[this.value[b] >> 4 & 0xF];
      arrayOfChar[(b << 1) + 1] = this.FINAL_ENCODE[this.value[b] & 0xF];
    } 
    return new String(arrayOfChar);
  }
  
  public int binaryType() {
    return 1;
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\xml\types\SchemaHexBinary.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */