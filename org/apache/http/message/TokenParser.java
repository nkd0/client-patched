/*     */ package org.apache.http.message;
/*     */ 
/*     */ import java.util.BitSet;
/*     */ import org.apache.http.annotation.Contract;
/*     */ import org.apache.http.annotation.ThreadingBehavior;
/*     */ import org.apache.http.util.CharArrayBuffer;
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
/*     */ 
/*     */ @Contract(threading = ThreadingBehavior.IMMUTABLE)
/*     */ public class TokenParser
/*     */ {
/*     */   public static final char CR = '\r';
/*     */   public static final char LF = '\n';
/*     */   public static final char SP = ' ';
/*     */   public static final char HT = '\t';
/*     */   public static final char DQUOTE = '"';
/*     */   public static final char ESCAPE = '\\';
/*     */   
/*     */   public static BitSet INIT_BITSET(int... b) {
/*  48 */     BitSet bitset = new BitSet();
/*  49 */     for (int aB : b) {
/*  50 */       bitset.set(aB);
/*     */     }
/*  52 */     return bitset;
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
/*     */   public static boolean isWhitespace(char ch) {
/*  74 */     return (ch == ' ' || ch == '\t' || ch == '\r' || ch == '\n');
/*     */   }
/*     */   
/*  77 */   public static final TokenParser INSTANCE = new TokenParser();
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
/*     */   public String parseToken(CharArrayBuffer buf, ParserCursor cursor, BitSet delimiters) {
/*  89 */     StringBuilder dst = new StringBuilder();
/*  90 */     boolean whitespace = false;
/*  91 */     while (!cursor.atEnd()) {
/*  92 */       char current = buf.charAt(cursor.getPos());
/*  93 */       if (delimiters != null && delimiters.get(current))
/*     */         break; 
/*  95 */       if (isWhitespace(current)) {
/*  96 */         skipWhiteSpace(buf, cursor);
/*  97 */         whitespace = true; continue;
/*     */       } 
/*  99 */       if (whitespace && dst.length() > 0) {
/* 100 */         dst.append(' ');
/*     */       }
/* 102 */       copyContent(buf, cursor, delimiters, dst);
/* 103 */       whitespace = false;
/*     */     } 
/*     */     
/* 106 */     return dst.toString();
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
/*     */   public String parseValue(CharArrayBuffer buf, ParserCursor cursor, BitSet delimiters) {
/* 120 */     StringBuilder dst = new StringBuilder();
/* 121 */     boolean whitespace = false;
/* 122 */     while (!cursor.atEnd()) {
/* 123 */       char current = buf.charAt(cursor.getPos());
/* 124 */       if (delimiters != null && delimiters.get(current))
/*     */         break; 
/* 126 */       if (isWhitespace(current)) {
/* 127 */         skipWhiteSpace(buf, cursor);
/* 128 */         whitespace = true; continue;
/* 129 */       }  if (current == '"') {
/* 130 */         if (whitespace && dst.length() > 0) {
/* 131 */           dst.append(' ');
/*     */         }
/* 133 */         copyQuotedContent(buf, cursor, dst);
/* 134 */         whitespace = false; continue;
/*     */       } 
/* 136 */       if (whitespace && dst.length() > 0) {
/* 137 */         dst.append(' ');
/*     */       }
/* 139 */       copyUnquotedContent(buf, cursor, delimiters, dst);
/* 140 */       whitespace = false;
/*     */     } 
/*     */     
/* 143 */     return dst.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void skipWhiteSpace(CharArrayBuffer buf, ParserCursor cursor) {
/* 154 */     int pos = cursor.getPos();
/* 155 */     int indexFrom = cursor.getPos();
/* 156 */     int indexTo = cursor.getUpperBound();
/* 157 */     for (int i = indexFrom; i < indexTo; i++) {
/* 158 */       char current = buf.charAt(i);
/* 159 */       if (!isWhitespace(current)) {
/*     */         break;
/*     */       }
/* 162 */       pos++;
/*     */     } 
/*     */     
/* 165 */     cursor.updatePos(pos);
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
/*     */   public void copyContent(CharArrayBuffer buf, ParserCursor cursor, BitSet delimiters, StringBuilder dst) {
/* 180 */     int pos = cursor.getPos();
/* 181 */     int indexFrom = cursor.getPos();
/* 182 */     int indexTo = cursor.getUpperBound();
/* 183 */     for (int i = indexFrom; i < indexTo; i++) {
/* 184 */       char current = buf.charAt(i);
/* 185 */       if ((delimiters != null && delimiters.get(current)) || isWhitespace(current)) {
/*     */         break;
/*     */       }
/* 188 */       pos++;
/* 189 */       dst.append(current);
/*     */     } 
/*     */     
/* 192 */     cursor.updatePos(pos);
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
/*     */   public void copyUnquotedContent(CharArrayBuffer buf, ParserCursor cursor, BitSet delimiters, StringBuilder dst) {
/* 207 */     int pos = cursor.getPos();
/* 208 */     int indexFrom = cursor.getPos();
/* 209 */     int indexTo = cursor.getUpperBound();
/* 210 */     for (int i = indexFrom; i < indexTo; i++) {
/* 211 */       char current = buf.charAt(i);
/* 212 */       if ((delimiters != null && delimiters.get(current)) || isWhitespace(current) || current == '"') {
/*     */         break;
/*     */       }
/*     */       
/* 216 */       pos++;
/* 217 */       dst.append(current);
/*     */     } 
/*     */     
/* 220 */     cursor.updatePos(pos);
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
/*     */   public void copyQuotedContent(CharArrayBuffer buf, ParserCursor cursor, StringBuilder dst) {
/* 232 */     if (cursor.atEnd()) {
/*     */       return;
/*     */     }
/* 235 */     int pos = cursor.getPos();
/* 236 */     int indexFrom = cursor.getPos();
/* 237 */     int indexTo = cursor.getUpperBound();
/* 238 */     char current = buf.charAt(pos);
/* 239 */     if (current != '"') {
/*     */       return;
/*     */     }
/* 242 */     pos++;
/* 243 */     indexFrom++;
/* 244 */     boolean escaped = false;
/* 245 */     for (int i = indexFrom; i < indexTo; i++, pos++) {
/* 246 */       current = buf.charAt(i);
/* 247 */       if (escaped) {
/* 248 */         if (current != '"' && current != '\\') {
/* 249 */           dst.append('\\');
/*     */         }
/* 251 */         dst.append(current);
/* 252 */         escaped = false;
/*     */       } else {
/* 254 */         if (current == '"') {
/* 255 */           pos++;
/*     */           break;
/*     */         } 
/* 258 */         if (current == '\\') {
/* 259 */           escaped = true;
/* 260 */         } else if (current != '\r' && current != '\n') {
/* 261 */           dst.append(current);
/*     */         } 
/*     */       } 
/*     */     } 
/* 265 */     cursor.updatePos(pos);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\apache\http\message\TokenParser.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */