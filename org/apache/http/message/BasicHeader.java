/*    */ package org.apache.http.message;
/*    */ 
/*    */ import java.io.Serializable;
/*    */ import org.apache.http.Header;
/*    */ import org.apache.http.HeaderElement;
/*    */ import org.apache.http.ParseException;
/*    */ import org.apache.http.annotation.Contract;
/*    */ import org.apache.http.annotation.ThreadingBehavior;
/*    */ import org.apache.http.util.Args;
/*    */ import org.apache.http.util.CharArrayBuffer;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ @Contract(threading = ThreadingBehavior.IMMUTABLE)
/*    */ public class BasicHeader
/*    */   implements Header, Cloneable, Serializable
/*    */ {
/*    */   private static final long serialVersionUID = -5427236326487562174L;
/*    */   private final String name;
/*    */   private final String value;
/*    */   
/*    */   public BasicHeader(String name, String value) {
/* 60 */     this.name = (String)Args.notNull(name, "Name");
/* 61 */     this.value = value;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getName() {
/* 66 */     return this.name;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getValue() {
/* 71 */     return this.value;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public String toString() {
/* 77 */     return BasicLineFormatter.INSTANCE.formatHeader((CharArrayBuffer)null, this).toString();
/*    */   }
/*    */ 
/*    */   
/*    */   public HeaderElement[] getElements() throws ParseException {
/* 82 */     if (this.value != null)
/*    */     {
/* 84 */       return BasicHeaderValueParser.parseElements(this.value, (HeaderValueParser)null);
/*    */     }
/* 86 */     return new HeaderElement[0];
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public Object clone() throws CloneNotSupportedException {
/* 92 */     return super.clone();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\apache\http\message\BasicHeader.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */