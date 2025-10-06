/*     */ package com.wurmonline.client.game;
/*     */ 
/*     */ import java.text.DateFormat;
/*     */ import java.util.Date;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Mission
/*     */ {
/*     */   private static final float COMPLETE_STATE = 100.0F;
/*     */   private long id;
/*     */   private String name;
/*     */   private String creator;
/*     */   private String description;
/*     */   private String rewards;
/*     */   private byte difficulty;
/*     */   private long startTime;
/*     */   private long endTime;
/*     */   private long expireTime;
/*     */   private float state;
/*     */   private boolean restartable;
/*     */   private String startTimeString;
/*     */   private String endTimeString;
/*     */   private String expireTimeString;
/*     */   
/*     */   Mission(long wurmid, String name, String creator, String description, long startTime, long endTime, long expireTime, float state, boolean restartable, byte difficulty, String rewards) {
/*  33 */     this.id = wurmid;
/*  34 */     update(name, creator, description, startTime, endTime, expireTime, state, restartable, difficulty, rewards);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isCompleted() {
/*  39 */     return (this.state >= 100.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isFailed() {
/*  44 */     return (this.state < 0.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isActive() {
/*  49 */     return (this.state < 100.0F && this.state >= 0.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   public float getProgress() {
/*  54 */     return this.state;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void update(String name, String creator, String description, long startTime, long endTime, long expireTime, float state, boolean restartable, byte difficulty, String rewards) {
/*  63 */     this.name = name;
/*  64 */     this.creator = creator;
/*  65 */     this.description = description;
/*  66 */     this.difficulty = difficulty;
/*  67 */     this.rewards = rewards;
/*     */     
/*  69 */     this.startTime = startTime;
/*  70 */     this.endTime = endTime;
/*  71 */     this.expireTime = expireTime;
/*     */     
/*  73 */     this.state = state;
/*  74 */     this.restartable = restartable;
/*     */     
/*  76 */     DateFormat df = DateFormat.getDateTimeInstance(3, 3);
/*     */     
/*  78 */     this.startTimeString = df.format(new Date(startTime));
/*  79 */     if (isActive()) {
/*     */       
/*  81 */       this.expireTimeString = df.format(new Date(expireTime));
/*  82 */       this.endTimeString = "N/A";
/*     */     }
/*     */     else {
/*     */       
/*  86 */       this.endTimeString = df.format(new Date(endTime));
/*  87 */       this.expireTimeString = "N/A";
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public long getId() {
/*  93 */     return this.id;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getName() {
/*  98 */     return this.name;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getCreator() {
/* 103 */     return this.creator;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getDescription() {
/* 108 */     return this.description;
/*     */   }
/*     */ 
/*     */   
/*     */   public long getStartTime() {
/* 113 */     return this.startTime;
/*     */   }
/*     */ 
/*     */   
/*     */   public long getEndTime() {
/* 118 */     return this.endTime;
/*     */   }
/*     */ 
/*     */   
/*     */   public long getExpireTime() {
/* 123 */     return this.expireTime;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getState() {
/* 128 */     return this.state;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isRestartable() {
/* 133 */     return this.restartable;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getStartTimeString() {
/* 138 */     return this.startTimeString;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getEndTimeString() {
/* 143 */     return this.endTimeString;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getExpireTimeString() {
/* 148 */     return this.expireTimeString;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getDifficulty() {
/* 153 */     return this.difficulty + " / 7";
/*     */   }
/*     */ 
/*     */   
/*     */   public String getRewards() {
/* 158 */     return this.rewards;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 164 */     if (this.description.length() > 100)
/* 165 */       return this.description.substring(0, 100) + "..."; 
/* 166 */     return this.description;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\game\Mission.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */