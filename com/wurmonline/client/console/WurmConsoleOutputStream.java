/*     */ package com.wurmonline.client.console;
/*     */ 
/*     */ import java.io.ByteArrayOutputStream;
/*     */ import java.io.PrintStream;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public final class WurmConsoleOutputStream
/*     */   extends PrintStream
/*     */ {
/*     */   private final PrintStream mainCopy;
/*  12 */   private final List<ConsoleListenerClass> outCopies = new ArrayList<>();
/*     */   private static final String EMPTY_STRING = "";
/*  14 */   private String str = "";
/*     */ 
/*     */   
/*     */   public WurmConsoleOutputStream(PrintStream primary) {
/*  18 */     super(new ByteArrayOutputStream());
/*  19 */     this.mainCopy = primary;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void print(boolean b) {
/*  30 */     print(Boolean.toString(b));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void print(char c) {
/*  41 */     print(Character.toString(c));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void print(char[] s) {
/*  52 */     print(new String(s));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void print(double d) {
/*  63 */     print(Double.toString(d));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void print(float f) {
/*  74 */     print(Float.toString(f));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void print(int i) {
/*  85 */     print(Integer.toString(i));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void print(long l) {
/*  96 */     print(Long.toString(l));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void print(Object obj) {
/* 107 */     if (obj == null) {
/* 108 */       print("NULL");
/*     */     } else {
/* 110 */       print(obj.toString());
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void print(String s) {
/* 121 */     if (s == null)
/*     */       return; 
/* 123 */     int i = s.indexOf("\r\n");
/* 124 */     if (i >= 0) {
/*     */       
/* 126 */       String pre = s.substring(0, i);
/* 127 */       String post = s.substring(i + 2);
/* 128 */       println(pre);
/* 129 */       print(post);
/* 130 */       s = "";
/*     */     } 
/*     */     
/* 133 */     i = s.indexOf('\r');
/* 134 */     if (i >= 0) {
/*     */       
/* 136 */       String pre = s.substring(0, i);
/* 137 */       String post = s.substring(i + 1);
/* 138 */       println(pre);
/* 139 */       print(post);
/* 140 */       s = "";
/*     */     } 
/*     */     
/* 143 */     i = s.indexOf('\n');
/* 144 */     if (i >= 0) {
/*     */       
/* 146 */       String pre = s.substring(0, i);
/* 147 */       String post = s.substring(i + 1);
/* 148 */       println(pre);
/* 149 */       print(post);
/* 150 */       s = "";
/*     */     } 
/* 152 */     this.str += s;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void println() {
/* 163 */     this.mainCopy.println(this.str);
/* 164 */     for (ConsoleListenerClass copyOut : this.outCopies)
/*     */     {
/* 166 */       copyOut.consoleOutput(this.str);
/*     */     }
/* 168 */     this.str = "";
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void println(boolean x) {
/* 179 */     print(x);
/* 180 */     println();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void println(char x) {
/* 191 */     print(x);
/* 192 */     println();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void println(char[] x) {
/* 203 */     print(x);
/* 204 */     println();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void println(double x) {
/* 215 */     print(x);
/* 216 */     println();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void println(float x) {
/* 227 */     print(x);
/* 228 */     println();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void println(int x) {
/* 239 */     print(x);
/* 240 */     println();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void println(long x) {
/* 251 */     print(x);
/* 252 */     println();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void println(Object x) {
/* 263 */     print(x);
/* 264 */     println();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void println(String x) {
/* 275 */     print(x);
/* 276 */     println();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void write(byte[] buf, int off, int len) {
/* 287 */     print(new String(buf, off, len));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void write(int b) {
/* 298 */     print((byte)b);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void close() {
/* 309 */     this.mainCopy.close();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addCopy(ConsoleListenerClass newCopy) {
/* 319 */     this.outCopies.add(newCopy);
/*     */   }
/*     */ 
/*     */   
/*     */   public void removeCopy(ConsoleListenerClass oldCopy) {
/* 324 */     this.outCopies.remove(oldCopy);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\console\WurmConsoleOutputStream.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */