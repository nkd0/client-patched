package com.jmex.xml;

public class AltovaException extends RuntimeException {
  protected Exception innerException = null;
  
  protected String message;
  
  public AltovaException(String paramString) {
    this.message = paramString;
  }
  
  public AltovaException(Exception paramException) {
    this.message = paramException.getMessage();
  }
  
  public String getMessage() {
    return this.message;
  }
  
  public Exception getInnerException() {
    return this.innerException;
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\xml\AltovaException.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */