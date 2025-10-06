/*     */ package org.schwering.irc.lib;
/*     */ 
/*     */ import java.util.Vector;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class IRCUtil
/*     */   implements IRCConstants
/*     */ {
/*  36 */   public static char colorIndicator = '\003';
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  43 */   public static char boldIndicator = '\037';
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  50 */   public static char underlinedIndicator = '\002';
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  58 */   public static char colorEndIndicator = '\017';
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  66 */   public static char colorReverseIndicator = '\026';
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  74 */   public static char actionIndicator = '\001';
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean isChan(String str) {
/*     */     int c;
/* 103 */     if (str.length() >= 2 && ((
/* 104 */       c = str.charAt(0)) == 35 || c == 38 || c == 33 || c == 43)) return true;
/*     */     
/*     */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int parseInt(String str) {
/*     */     try {
/* 119 */       return Integer.parseInt(str);
/* 120 */     } catch (NumberFormatException exc) {
/* 121 */       return -1;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String parseColors(String str) {
/* 138 */     return parseColors(new StringBuffer(str)).toString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static StringBuffer parseColors(StringBuffer buf) {
/* 154 */     int len = buf.length();
/*     */     
/* 156 */     for (int i = 0, j = 0; i < len; j = ++i) {
/* 157 */       int c = buf.charAt(i);
/*     */ 
/*     */       
/*     */       try {
/* 161 */         if (c == 3) {
/* 162 */           c = buf.charAt(++j);
/* 163 */           if (48 <= c && c <= 57) {
/* 164 */             c = buf.charAt(++j);
/* 165 */             if (48 <= c && c <= 57)
/* 166 */               c = buf.charAt(++j); 
/*     */           } 
/* 168 */           if (c == 44)
/* 169 */             c = buf.charAt(++j); 
/* 170 */           if (48 <= c && c <= 57) {
/* 171 */             c = buf.charAt(++j);
/* 172 */             if (48 <= c && c <= 57) {
/* 173 */               c = buf.charAt(++j);
/*     */             }
/*     */           }
/*     */         
/* 177 */         } else if (c == 1 || c == 31 || 
/* 178 */           c == 2 || c == 15 || 
/* 179 */           c == 22) {
/* 180 */           j++;
/*     */         } 
/* 182 */       } catch (StringIndexOutOfBoundsException stringIndexOutOfBoundsException) {}
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 187 */       if (j > i) {
/* 188 */         buf = buf.delete(i, j);
/* 189 */         len -= j - i;
/* 190 */         i -= j - i;
/*     */       } 
/*     */     } 
/* 193 */     return buf;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String[] split(String str, int delim, String trailing) {
/* 215 */     Vector items = new Vector(15);
/* 216 */     int last = 0;
/* 217 */     int index = 0;
/* 218 */     int len = str.length();
/* 219 */     while (index < len) {
/* 220 */       if (str.charAt(index) == delim) {
/* 221 */         items.add(str.substring(last, index));
/* 222 */         last = index + 1;
/*     */       } 
/* 224 */       index++;
/*     */     } 
/* 226 */     if (last != len)
/* 227 */       items.add(str.substring(last)); 
/* 228 */     if (trailing != null && trailing.length() != 0)
/* 229 */       items.add(trailing); 
/* 230 */     String[] result = new String[items.size()];
/* 231 */     items.copyInto((Object[])result);
/* 232 */     return result;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String[] split(String str, int delim) {
/* 246 */     return split(str, delim, null);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\schwering\irc\lib\IRCUtil.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */