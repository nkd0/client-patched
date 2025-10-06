/*    */ package javax.vecmath;
/*    */ 
/*    */ import java.util.MissingResourceException;
/*    */ import java.util.ResourceBundle;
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
/*    */ class VecMathI18N
/*    */ {
/*    */   static String getString(String key) {
/*    */     String s;
/*    */     try {
/* 42 */       s = ResourceBundle.getBundle("javax.vecmath.ExceptionStrings").getString(key);
/*    */     }
/* 44 */     catch (MissingResourceException e) {
/* 45 */       System.err.println("VecMathI18N: Error looking up: " + key);
/* 46 */       s = key;
/*    */     } 
/* 48 */     return s;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\javax\vecmath\VecMathI18N.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */