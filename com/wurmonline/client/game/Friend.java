/*     */ package com.wurmonline.client.game;
/*     */ 
/*     */ import com.wurmonline.client.util.SecureStrings;
/*     */ import com.wurmonline.shared.constants.PlayerOnlineStatus;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class Friend
/*     */ {
/*     */   private SecureStrings playerName;
/*     */   private PlayerOnlineStatus onlineStatus;
/*     */   private long lastSeen;
/*  20 */   private SecureStrings currentServer = new SecureStrings("unknown");
/*     */   
/*     */   private SecureStrings note;
/*     */   
/*     */   public Friend(String playerName) {
/*  25 */     this.playerName = new SecureStrings(playerName);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void set(PlayerOnlineStatus status, long lastSeen, String server, String note) {
/*  33 */     this.currentServer = new SecureStrings(server);
/*  34 */     this.lastSeen = lastSeen;
/*  35 */     this.onlineStatus = status;
/*  36 */     this.note = new SecureStrings(note);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getName() {
/*  44 */     return this.playerName.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public long getLastSeen() {
/*  52 */     return this.lastSeen;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PlayerOnlineStatus getStatus() {
/*  60 */     return this.onlineStatus;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getServerName() {
/*  68 */     return this.currentServer.toString();
/*     */   }
/*     */ 
/*     */   
/*     */   public String getNote() {
/*  73 */     return this.note.toString();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isInactive() {
/*  78 */     long secDiff = Math.max(0L, (System.currentTimeMillis() - this.lastSeen) / 1000L);
/*  79 */     return (secDiff > 31536000L);
/*     */   }
/*     */ 
/*     */   
/*     */   public String getLastLoginAsText() {
/*  84 */     long secDiff = Math.max(0L, (System.currentTimeMillis() - this.lastSeen) / 1000L);
/*     */     
/*  86 */     if (secDiff < 60L)
/*  87 */       return secDiff + " seconds ago"; 
/*  88 */     if (secDiff < 3600L)
/*  89 */       return (int)(secDiff / 60L) + " minutes ago"; 
/*  90 */     if (secDiff < 172800L) {
/*  91 */       return (int)(secDiff / 60L / 60L) + " hours ago";
/*     */     }
/*  93 */     return (int)(secDiff / 60L / 60L / 24L) + " days ago";
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int hashCode() {
/*  99 */     int hash = 1;
/* 100 */     hash = hash * 31 + getName().hashCode();
/* 101 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object other) {
/* 107 */     if (other instanceof Friend)
/*     */     {
/* 109 */       return getName().equalsIgnoreCase(((Friend)other).getName());
/*     */     }
/*     */     
/* 112 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 118 */     return getName();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\game\Friend.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */