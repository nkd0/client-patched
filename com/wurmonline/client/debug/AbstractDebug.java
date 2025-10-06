/*     */ package com.wurmonline.client.debug;
/*     */ 
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public abstract class AbstractDebug
/*     */   implements DInfo
/*     */ {
/*  10 */   private static List<DInfo> allDebugs = new ArrayList<>(); private static final int historyLength = 500; private long current;
/*     */   
/*     */   public static int getCount() {
/*  13 */     return allDebugs.size();
/*     */   }
/*     */   private long average; private long maximum; private long sum;
/*     */   public static List<DInfo> getDebugs() {
/*  17 */     return allDebugs;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  27 */   private long[] values = new long[500];
/*     */   
/*  29 */   private int which = -1;
/*     */   
/*  31 */   private int size = 0;
/*     */ 
/*     */   
/*     */   public final int id;
/*     */   
/*     */   private final String description;
/*     */   
/*  38 */   private final List<DInfo> children = new ArrayList<>();
/*     */ 
/*     */   
/*     */   AbstractDebug(String aDescription) {
/*  42 */     this.description = aDescription;
/*  43 */     this.current = 0L;
/*  44 */     this.average = 0L;
/*     */     
/*  46 */     this.id = allDebugs.size();
/*  47 */     allDebugs.add(this);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final String getDescription() {
/*  53 */     return this.description;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final String getCurrent() {
/*  59 */     return formatValue(this.current);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final String getAverage() {
/*  65 */     return formatValue(this.average);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final String getMaximum() {
/*  71 */     return formatValue(this.maximum);
/*     */   }
/*     */ 
/*     */   
/*     */   abstract String formatValue(long paramLong);
/*     */ 
/*     */   
/*     */   public final List<DInfo> getChildren() {
/*  79 */     return this.children;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void addChild(DInfo info) {
/*  89 */     this.children.add(info);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int compareToByCurrent(DInfo other) {
/*  95 */     if (other instanceof AbstractDebug) {
/*     */       
/*  97 */       long delta = ((AbstractDebug)other).current - this.current;
/*  98 */       return (delta > 0L) ? 1 : ((delta < 0L) ? -1 : 0);
/*     */     } 
/* 100 */     return 0;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int compareToByAverage(DInfo other) {
/* 106 */     if (other instanceof AbstractDebug) {
/*     */       
/* 108 */       long delta = ((AbstractDebug)other).average - this.average;
/* 109 */       return (delta > 0L) ? 1 : ((delta < 0L) ? -1 : 0);
/*     */     } 
/* 111 */     return 0;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int compareToByMaximum(DInfo other) {
/* 117 */     if (other instanceof AbstractDebug) {
/*     */       
/* 119 */       long delta = ((AbstractDebug)other).maximum - this.maximum;
/* 120 */       return (delta > 0L) ? 1 : ((delta < 0L) ? -1 : 0);
/*     */     } 
/* 122 */     return 0;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void set(long val) {
/* 128 */     this.which = (this.which + 1) % 500;
/* 129 */     long oldVal = this.values[this.which];
/* 130 */     this.values[this.which] = val;
/*     */ 
/*     */     
/* 133 */     if (this.size < 500) {
/* 134 */       this.size++;
/*     */     } else {
/*     */       
/* 137 */       this.sum -= oldVal;
/*     */     } 
/*     */     
/* 140 */     this.sum += val;
/* 141 */     this.average = this.sum / this.size;
/*     */ 
/*     */     
/* 144 */     if (val >= this.maximum) {
/* 145 */       this.maximum = val;
/* 146 */     } else if (oldVal == this.maximum) {
/*     */       
/* 148 */       this.maximum = 0L;
/* 149 */       for (long time : this.values) {
/*     */         
/* 151 */         if (time > this.maximum) {
/* 152 */           this.maximum = time;
/*     */         }
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   final void updateCurrent() {
/* 159 */     this.current = this.values[this.which];
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 165 */     return this.description;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\debug\AbstractDebug.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */