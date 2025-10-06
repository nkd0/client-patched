/*    */ package com.wurmonline.client.renderer.model.collada.util;
/*    */ 
/*    */ import com.jmex.model.collada.schema.colorType;
/*    */ import com.wurmonline.client.renderer.Color;
/*    */ import java.util.StringTokenizer;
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
/*    */ public final class Util
/*    */ {
/*    */   public static Color getColor(colorType color) {
/* 27 */     Color out = new Color();
/* 28 */     StringTokenizer st = new StringTokenizer(color.getValue().toString());
/* 29 */     out.r = Float.parseFloat(st.nextToken());
/* 30 */     out.g = Float.parseFloat(st.nextToken());
/* 31 */     out.b = Float.parseFloat(st.nextToken());
/* 32 */     out.a = Float.parseFloat(st.nextToken());
/* 33 */     return out;
/*    */   }
/*    */ 
/*    */   
/*    */   public static String clip(String string, char first, char last) {
/* 38 */     return string.substring(string.lastIndexOf(first) + 1, string.lastIndexOf(last));
/*    */   }
/*    */ 
/*    */   
/*    */   public static String removeFirstIfSign(String string, String sign) {
/* 43 */     if (string.startsWith(sign))
/*    */     {
/* 45 */       string = string.substring(1);
/*    */     }
/*    */     
/* 48 */     return string;
/*    */   }
/*    */   
/*    */   public enum ColorType
/*    */   {
/* 53 */     PHONG,
/* 54 */     LAMBERT,
/* 55 */     BLINN;
/*    */   }
/*    */   
/*    */   public enum Axle
/*    */   {
/* 60 */     X_AXLE,
/* 61 */     Y_AXLE,
/* 62 */     Z_AXLE;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\model\collad\\util\Util.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */