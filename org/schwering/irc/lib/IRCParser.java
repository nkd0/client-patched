/*     */ package org.schwering.irc.lib;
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
/*     */ public class IRCParser
/*     */ {
/*     */   private StringBuffer buf;
/*     */   private int len;
/*     */   private String prefix;
/*     */   private String command;
/*     */   private String middle;
/*     */   private String trailing;
/*     */   private String[] parameters;
/*     */   
/*     */   public IRCParser(String line) {
/* 133 */     this(line, false);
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
/*     */   public IRCParser(String line, boolean colorsEnabled) {
/* 146 */     int index = 0;
/*     */ 
/*     */     
/* 149 */     this.buf = new StringBuffer(line);
/* 150 */     if (!colorsEnabled)
/* 151 */       this.buf = IRCUtil.parseColors(this.buf); 
/* 152 */     this.len = this.buf.length();
/*     */ 
/*     */     
/* 155 */     if (this.buf.charAt(0) == ':') {
/* 156 */       this.prefix = this.buf.substring(1, index = indexOf(32, index));
/* 157 */       index++;
/*     */     } 
/*     */     
/* 160 */     while (this.buf.charAt(index) == ' ') {
/* 161 */       index++;
/*     */     }
/*     */     
/* 164 */     this
/* 165 */       .command = this.buf.substring(index, ((index = indexOf(32, index)) != -1) ? index : (index = this.len));
/*     */     
/* 167 */     while (index < this.len && this.buf.charAt(index) == ' ')
/* 168 */       index++; 
/* 169 */     index--;
/*     */     
/*     */     int trail;
/* 172 */     if ((trail = indexOf(" :", index)) != -1) {
/* 173 */       this.trailing = this.buf.substring(trail + 2, this.len);
/* 174 */     } else if ((trail = lastIndexOf(32)) != -1 && trail >= index) {
/* 175 */       this.trailing = this.buf.substring(trail + 1, this.len);
/* 176 */     }  this.middle = (index < trail) ? this.buf.substring(index + 1, trail) : "";
/*     */ 
/*     */     
/* 179 */     this.prefix = (this.prefix != null) ? this.prefix : "";
/* 180 */     this.command = (this.command != null) ? this.command : "";
/* 181 */     this.middle = (this.middle != null) ? this.middle : "";
/* 182 */     this.trailing = (this.trailing != null) ? this.trailing : "";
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
/*     */   private int indexOf(int c, int i) {
/* 195 */     while (i < this.len) {
/* 196 */       if (this.buf.charAt(i++) == c)
/* 197 */         return --i; 
/* 198 */     }  return -1;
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
/*     */   private int indexOf(String str, int i) {
/* 211 */     int sublen = str.length();
/* 212 */     int index = -1;
/*     */     
/* 214 */     for (; i < this.len; i++) {
/* 215 */       int j; for (index = i, j = 0; i < this.len && j < sublen && 
/* 216 */         this.buf.charAt(i) == str.charAt(j); i++, j++)
/*     */       
/* 218 */       { if (j + 1 == sublen)
/* 219 */           return index;  } 
/* 220 */     }  return -1;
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
/*     */   private int lastIndexOf(int c) {
/* 240 */     int i = this.len;
/* 241 */     boolean ok = false;
/* 242 */     while (i > 0) {
/* 243 */       if (this.buf.charAt(--i) != c) {
/* 244 */         ok = true; continue;
/* 245 */       }  if (ok)
/* 246 */         return i; 
/* 247 */     }  return -1;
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
/*     */   private void initParameters() {
/* 262 */     this.parameters = IRCUtil.split(this.middle, 32, this.trailing);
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
/*     */   public String getPrefix() {
/* 274 */     return this.prefix;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getCommand() {
/* 284 */     return this.command;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getMiddle() {
/* 294 */     return this.middle;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getTrailing() {
/* 304 */     return this.trailing;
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
/*     */   public String getLine() {
/* 316 */     return this.buf.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getParameters() {
/* 327 */     return String.valueOf(this.middle) + ((
/* 328 */       this.middle.length() != 0 && this.trailing.length() != 0) ? " " : "") + 
/* 329 */       this.trailing;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getNick() {
/* 359 */     int i = this.prefix.indexOf('!');
/* 360 */     if (i != -1 || (i = this.prefix.indexOf('@')) != -1)
/* 361 */       return this.prefix.substring(0, i); 
/* 362 */     return (this.prefix.length() != 0) ? this.prefix : null;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getServername() {
/* 390 */     return getNick();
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
/*     */ 
/*     */ 
/*     */   
/*     */   public String getUsername() {
/* 415 */     int i = this.prefix.indexOf('!') + 1;
/* 416 */     if (i != 0) {
/* 417 */       int j = this.prefix.indexOf('@', i);
/* 418 */       return this.prefix.substring(i, (j != -1) ? j : this.prefix.length());
/*     */     } 
/* 420 */     return null;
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
/*     */ 
/*     */ 
/*     */   
/*     */   public String getHost() {
/* 445 */     int i = this.prefix.indexOf('@') + 1;
/* 446 */     if (i != 0)
/* 447 */       return this.prefix.substring(i, this.prefix.length()); 
/* 448 */     return null;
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
/*     */   public IRCUser getUser() {
/* 466 */     return new IRCUser(getNick(), getUsername(), getHost());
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
/*     */   public int getParameterCount() {
/* 478 */     if (this.parameters == null)
/* 479 */       initParameters(); 
/* 480 */     return this.parameters.length;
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
/*     */   public String getParameter(int i) {
/* 495 */     if (this.parameters == null)
/* 496 */       initParameters(); 
/* 497 */     i--;
/* 498 */     if (i >= 0 && i < this.parameters.length) {
/* 499 */       return this.parameters[i];
/*     */     }
/* 501 */     return "";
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
/*     */   public String getParametersFrom(int i) {
/* 516 */     if (this.parameters == null)
/* 517 */       initParameters(); 
/* 518 */     StringBuffer params = new StringBuffer();
/* 519 */     for (; --i < this.parameters.length; i++)
/* 520 */       params.append(String.valueOf(this.parameters[i]) + " "); 
/* 521 */     return params.toString();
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
/*     */   public String getParametersTo(int i) {
/* 537 */     if (this.parameters == null)
/* 538 */       initParameters(); 
/* 539 */     StringBuffer params = new StringBuffer();
/* 540 */     int max = (i < this.parameters.length) ? i : this.parameters.length;
/* 541 */     for (i = 0; i < max; i++)
/* 542 */       params.append(String.valueOf(this.parameters[i]) + " "); 
/* 543 */     return params.toString();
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
/*     */   public String toString() {
/* 555 */     return String.valueOf(getClass().getName()) + "[" + this.prefix + "," + this.command + "," + this.middle + "," + 
/* 556 */       this.trailing + "]";
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\schwering\irc\lib\IRCParser.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */