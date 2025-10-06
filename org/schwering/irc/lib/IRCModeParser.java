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
/*     */ public class IRCModeParser
/*     */ {
/*     */   private String line;
/*     */   private char[] operatorsArr;
/*     */   private char[] modesArr;
/*     */   private String[] argsArr;
/*     */   
/*     */   public IRCModeParser(String line) {
/*  81 */     line = line.trim();
/*  82 */     this.line = line;
/*  83 */     int index = line.indexOf(' ');
/*  84 */     if (index >= 2) {
/*  85 */       String modes = line.substring(0, index);
/*  86 */       String args = line.substring(index + 1);
/*  87 */       parse(modes, args);
/*  88 */     } else if (line.length() >= 2) {
/*  89 */       String modes = line;
/*  90 */       String args = "";
/*  91 */       parse(modes, args);
/*     */     } else {
/*  93 */       this.argsArr = new String[0];
/*  94 */       this.operatorsArr = new char[0];
/*  95 */       this.modesArr = new char[0];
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
/*     */   public IRCModeParser(String modes, String args) {
/* 110 */     this.line = String.valueOf(modes) + " " + args;
/* 111 */     parse(modes, args);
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
/*     */   private void parse(String modes, String args) {
/* 128 */     String[] argsTmp = IRCUtil.split(args, 32);
/* 129 */     int modesLen = modes.length();
/* 130 */     int modesCount = getModesCount(modes);
/*     */     
/* 132 */     char operator = '+';
/* 133 */     this.operatorsArr = new char[modesCount];
/* 134 */     this.modesArr = new char[modesCount];
/* 135 */     this.argsArr = new String[modesCount];
/*     */     
/* 137 */     for (int i = 0, j = 0, n = 0; i < modesLen; i++) {
/* 138 */       char c = modes.charAt(i);
/* 139 */       if (c == '+' || c == '-') {
/* 140 */         operator = c;
/*     */       } else {
/*     */         
/* 143 */         this.operatorsArr[n] = operator;
/* 144 */         this.modesArr[n] = c;
/* 145 */         if (c == 'o' || c == 'v' || c == 'b' || c == 'k' || (
/* 146 */           c == 'l' && operator == '+')) {
/* 147 */           this.argsArr[n] = (j < argsTmp.length) ? argsTmp[j++] : "";
/*     */         } else {
/* 149 */           this.argsArr[n] = "";
/*     */         } 
/* 151 */         n++;
/*     */       } 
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
/*     */   private int getModesCount(String modes) {
/* 165 */     int count = 0;
/* 166 */     for (int i = 0, len = modes.length(); i < len; i++) {
/* 167 */       int c; if ((c = modes.charAt(i)) != 43 && c != 45)
/* 168 */         count++; 
/* 169 */     }  return count;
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
/*     */   public int getCount() {
/* 182 */     return this.operatorsArr.length;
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
/*     */   public char getOperatorAt(int i) {
/* 197 */     return this.operatorsArr[i - 1];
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
/*     */   public char getModeAt(int i) {
/* 214 */     return this.modesArr[i - 1];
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
/*     */   public String getArgAt(int i) {
/* 231 */     return this.argsArr[i - 1];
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
/* 243 */     return this.line;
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
/* 255 */     return String.valueOf(getClass().getName()) + "[" + getLine() + "]";
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\schwering\irc\lib\IRCModeParser.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */