/*     */ package com.wurmonline.client.settings;
/*     */ 
/*     */ import com.wurmonline.client.WurmClientBase;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.util.Computer;
/*     */ import java.io.File;
/*     */ import java.io.FileNotFoundException;
/*     */ import java.io.FileOutputStream;
/*     */ import java.io.OutputStream;
/*     */ import java.io.PrintStream;
/*     */ import java.text.SimpleDateFormat;
/*     */ import java.util.Calendar;
/*     */ import java.util.GregorianCalendar;
/*     */ import java.util.HashMap;
/*     */ import java.util.Map;
/*     */ import java.util.regex.Pattern;
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class LiveLog
/*     */ {
/*     */   private enum logTypes
/*     */   {
/*  24 */     IRC_LOG, EVENT_LOG, OTHER_LOG;
/*     */   }
/*     */   
/*  27 */   private static final Map<String, LiveLog> cache = new HashMap<>();
/*     */   
/*  29 */   private static final Pattern nameFilter = Pattern.compile("[^\\p{L}\\p{N}\\-_.]");
/*     */ 
/*     */   
/*  32 */   private static final SimpleDateFormat monthFormat = new SimpleDateFormat("yyyy-MM");
/*  33 */   private static final SimpleDateFormat dayFormat = new SimpleDateFormat("yyyy-MM-dd");
/*     */   
/*     */   public static final int NO_LOG = 0;
/*     */   
/*     */   public static final int ONE_LOG = 1;
/*     */   
/*     */   public static final int MONTHLY_LOG = 2;
/*     */   
/*     */   public static final int DAILY_LOG = 3;
/*     */   
/*     */   private final String logName;
/*     */   private final int logRotation;
/*     */   private final String logPattern;
/*     */   private Calendar nextSwitch;
/*     */   private PrintStream printStream;
/*     */   
/*     */   public LiveLog(String logName, int logRotation) {
/*  50 */     this.logName = logName;
/*  51 */     this.logRotation = logRotation;
/*     */     
/*  53 */     if (logRotation == 3) {
/*  54 */       this.logPattern = this.logName + ".%s.txt";
/*  55 */     } else if (logRotation == 2) {
/*  56 */       this.logPattern = this.logName + ".%s.txt";
/*  57 */     } else if (logRotation == 1) {
/*  58 */       this.logPattern = this.logName + ".txt";
/*     */     } else {
/*  60 */       this.logPattern = null;
/*     */     } 
/*  62 */     if (this.logRotation > 0) {
/*  63 */       openStream();
/*     */     }
/*     */   }
/*     */   
/*     */   private static LiveLog getLogger(String logName, logTypes logType) {
/*  68 */     if (!cache.containsKey(logName)) {
/*     */       
/*  70 */       int logRotation = 0;
/*     */       
/*  72 */       switch (logType) {
/*     */         
/*     */         case IRC_LOG:
/*  75 */           logRotation = Options.ircLogRotation.value();
/*     */           break;
/*     */         case EVENT_LOG:
/*  78 */           logRotation = Options.eventLogRotation.value();
/*     */           break;
/*     */         case OTHER_LOG:
/*  81 */           logRotation = Options.otherLogRotation.value();
/*     */           break;
/*     */       } 
/*     */       
/*  85 */       String friendlyName = nameFilter.matcher(logName).replaceAll("_");
/*  86 */       cache.put(logName, new LiveLog(friendlyName, logRotation));
/*     */     } 
/*  88 */     return cache.get(logName);
/*     */   }
/*     */ 
/*     */   
/*     */   public static LiveLog getIrcLogger(String logName) {
/*  93 */     return getLogger(logName, logTypes.IRC_LOG);
/*     */   }
/*     */ 
/*     */   
/*     */   public static LiveLog getEventLogger(String logName) {
/*  98 */     return getLogger(logName, logTypes.EVENT_LOG);
/*     */   }
/*     */ 
/*     */   
/*     */   public static LiveLog getOtherLogger(String logName) {
/* 103 */     return getLogger(logName, logTypes.OTHER_LOG);
/*     */   }
/*     */ 
/*     */   
/*     */   private static final synchronized String getMonthlyString(Calendar cal) {
/* 108 */     return monthFormat.format(cal.getTime());
/*     */   }
/*     */ 
/*     */   
/*     */   private static final synchronized String getDailyString(Calendar cal) {
/* 113 */     return dayFormat.format(cal.getTime());
/*     */   }
/*     */ 
/*     */   
/*     */   public void println(String line) {
/* 118 */     if (this.logRotation == 0) {
/*     */       return;
/*     */     }
/* 121 */     Calendar now = new GregorianCalendar();
/* 122 */     if (now.getTimeInMillis() >= this.nextSwitch.getTimeInMillis())
/* 123 */       openStream(); 
/* 124 */     this.printStream.println(line);
/*     */   }
/*     */ 
/*     */   
/*     */   private void openStream() {
/* 129 */     Calendar now = new GregorianCalendar();
/* 130 */     String fName = null;
/*     */     
/* 132 */     if (this.logRotation == 1) {
/*     */       
/* 134 */       this.nextSwitch = new GregorianCalendar();
/* 135 */       fName = this.logPattern;
/* 136 */       this.nextSwitch.add(1, 5);
/*     */     }
/* 138 */     else if (this.logRotation == 2) {
/*     */       
/* 140 */       this.nextSwitch = new GregorianCalendar(now.get(1), now.get(2), 1);
/* 141 */       fName = String.format(this.logPattern, new Object[] { getMonthlyString(this.nextSwitch) });
/* 142 */       this.nextSwitch.add(2, 1);
/*     */     }
/* 144 */     else if (this.logRotation == 3) {
/*     */       
/* 146 */       this.nextSwitch = new GregorianCalendar(now.get(1), now.get(2), now.get(5));
/* 147 */       fName = String.format(this.logPattern, new Object[] { getDailyString(this.nextSwitch) });
/* 148 */       this.nextSwitch.add(5, 1);
/*     */     } 
/*     */     
/* 151 */     File newLog = WurmClientBase.getProfileManager().getLogFile(fName);
/*     */     
/* 153 */     if (this.printStream != null) {
/* 154 */       this.printStream.close();
/*     */     }
/*     */     
/*     */     try {
/* 158 */       this.printStream = new PrintStream(new FileOutputStream(newLog, true));
/* 159 */       this.printStream.println("Logging started " + getDailyString(now));
/* 160 */       System.out.println("Writing to " + Computer.filterUsername(newLog.toString()));
/*     */     }
/* 162 */     catch (FileNotFoundException e) {
/*     */ 
/*     */       
/* 165 */       this.printStream = new PrintStream(new OutputStream()
/*     */           {
/*     */             public void write(int b) {}
/*     */           });
/*     */ 
/*     */ 
/*     */       
/* 172 */       System.out.println("Unable to open logfile " + Computer.filterUsername(newLog.toString()));
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\settings\LiveLog.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */