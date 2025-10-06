/*     */ package com.wurmonline.client.game;
/*     */ 
/*     */ import com.wurmonline.client.util.SecureStrings;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class TicketData
/*     */ {
/*     */   private final long wurmId;
/*     */   private final int actionNo;
/*     */   private SecureStrings message;
/*     */   byte colourCode;
/*     */   private SecureStrings description;
/*     */   
/*     */   public TicketData(long wurmId, int actionNo, String aMessage, String aDescription) {
/*  38 */     this.colourCode = 0;
/*  39 */     this.wurmId = wurmId;
/*  40 */     this.actionNo = actionNo;
/*  41 */     this.message = new SecureStrings(aMessage);
/*  42 */     this.description = new SecureStrings(aDescription);
/*     */   }
/*     */ 
/*     */   
/*     */   public void update(String aMessage, String aDescription) {
/*  47 */     this.message = new SecureStrings(aMessage);
/*  48 */     this.description = new SecureStrings(aDescription);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public long getWurmId() {
/*  56 */     return this.wurmId;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getTicketNo() {
/*  61 */     return (int)(this.wurmId >> 8L & 0xFFFFFFFFFFFFFFFFL);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getActionNo() {
/*  66 */     return this.actionNo;
/*     */   }
/*     */ 
/*     */   
/*     */   public byte getColourCode() {
/*  71 */     return this.colourCode;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean doFlash() {
/*  76 */     return (this.colourCode != 14);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getDescription() {
/*  82 */     return this.description.toString();
/*     */   }
/*     */ 
/*     */   
/*     */   public String getKey() {
/*  87 */     if (this.actionNo < 0)
/*     */     {
/*  89 */       return "G" + Math.abs(this.actionNo);
/*     */     }
/*  91 */     return "T" + getTicketNo() + ((this.actionNo > 0) ? ("A" + this.actionNo) : "");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getName() {
/*  99 */     return "Ticket #" + String.valueOf(getTicketNo());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getMessage() {
/* 107 */     return this.message.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 113 */     int hash = 1;
/* 114 */     hash = hash * 31 + getKey().hashCode();
/* 115 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 121 */     return getName() + " Key:" + getKey() + " Msg:" + getMessage();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\game\TicketData.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */