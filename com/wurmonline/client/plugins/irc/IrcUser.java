/*     */ package com.wurmonline.client.plugins.irc;
/*     */ 
/*     */ import com.wurmonline.client.settings.ColorDefinitions;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class IrcUser
/*     */ {
/*     */   private static final int MODE_NONE = 0;
/*     */   private static final int MODE_VOICE = 1;
/*     */   private static final int MODE_HOP = 2;
/*     */   private static final int MODE_OP = 4;
/*     */   private static final int MODE_PROTECTED = 8;
/*     */   private static final int MODE_OWNER = 16;
/*     */   private static final String MODE_DISPLAY = " +%@&~";
/*     */   private static final String MODE_DISPLAY_HEAD = " +%$#-";
/*     */   private String userNick;
/*     */   private int userMode;
/*     */   private char displayMode;
/*     */   private char displayModeHead;
/*     */   
/*     */   public IrcUser(String nick) {
/*  24 */     this.userNick = nick;
/*  25 */     while (!Character.isLetter(this.userNick.charAt(0))) {
/*     */       
/*  27 */       int mode = getModeFromSymbol(this.userNick.charAt(0));
/*  28 */       this.userMode |= mode;
/*  29 */       this.userNick = this.userNick.substring(1);
/*     */     } 
/*  31 */     updateDisplayMode();
/*     */   }
/*     */ 
/*     */   
/*     */   public String getNick() {
/*  36 */     return this.userNick;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setNick(String nick) {
/*  41 */     this.userNick = nick;
/*     */   }
/*     */ 
/*     */   
/*     */   public void addMode(char modeChar) {
/*  46 */     int mode = getModeFromCode(modeChar);
/*  47 */     if (mode != 0) {
/*     */       
/*  49 */       this.userMode |= mode;
/*  50 */       updateDisplayMode();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void removeMode(char modeChar) {
/*  56 */     int mode = getModeFromCode(modeChar);
/*  57 */     if (mode != 0) {
/*     */       
/*  59 */       this.userMode &= mode ^ 0xFFFFFFFF;
/*  60 */       updateDisplayMode();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private int getModeFromSymbol(char modeSymbol) {
/*  66 */     int pos = " +%@&~".indexOf(modeSymbol);
/*  67 */     if (pos == -1) {
/*     */       
/*  69 */       System.out.println("Unrecognized user mode '" + modeSymbol + "'");
/*  70 */       return 0;
/*     */     } 
/*  72 */     return 1 << pos - 1;
/*     */   }
/*     */ 
/*     */   
/*     */   private int getModeFromCode(char modeChar) {
/*  77 */     switch (modeChar) {
/*     */       
/*     */       case 'q':
/*  80 */         return 16;
/*     */       case 'a':
/*     */       case 'p':
/*  83 */         return 8;
/*     */       case 'o':
/*  85 */         return 4;
/*     */       case 'h':
/*  87 */         return 2;
/*     */       case 'v':
/*  89 */         return 1;
/*     */     } 
/*  91 */     System.out.println("Unrecognized user mode '" + modeChar + "'");
/*  92 */     return 0;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void updateDisplayMode() {
/*  98 */     int pos = 32 - Integer.numberOfLeadingZeros(this.userMode);
/*  99 */     this.displayMode = " +%@&~".charAt(pos);
/* 100 */     this.displayModeHead = " +%$#-".charAt(pos);
/*     */   }
/*     */ 
/*     */   
/*     */   public String getName() {
/* 105 */     if (this.userMode != 0)
/* 106 */       return this.displayModeHead + this.userNick; 
/* 107 */     return this.userNick;
/*     */   }
/*     */ 
/*     */   
/*     */   public float[] getColor() {
/* 112 */     if ((this.userMode & 0x10) > 0 || (this.userMode & 0x8) > 0)
/* 113 */       return ColorDefinitions.getColor((byte)4); 
/* 114 */     if ((this.userMode & 0x4) > 0)
/* 115 */       return ColorDefinitions.getColor((byte)8); 
/* 116 */     if ((this.userMode & 0x2) > 0)
/* 117 */       return ColorDefinitions.getColor((byte)3); 
/* 118 */     if ((this.userMode & 0x1) > 0) {
/* 119 */       return ColorDefinitions.getColor((byte)9);
/*     */     }
/* 121 */     return ColorDefinitions.getColor((byte)0);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\plugins\irc\IrcUser.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */