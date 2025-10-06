/*     */ package com.wurmonline.client.game;
/*     */ 
/*     */ import com.wurmonline.client.options.Options;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class MissionManager
/*     */ {
/*  17 */   private final Map<Long, Mission> missions = new HashMap<>();
/*  18 */   private final List<MissionListener> listeners = new ArrayList<>();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addMission(long wurmid, String name, String creator, String description, long startTime, long endTime, long expireTime, float state, boolean restartable, byte difficulty, String rewards) {
/*  26 */     if (this.missions.containsKey(Long.valueOf(wurmid))) {
/*     */       
/*  28 */       updateMission(wurmid, name, creator, description, startTime, endTime, expireTime, state, restartable, difficulty, rewards);
/*     */       
/*     */       return;
/*     */     } 
/*     */     
/*  33 */     Mission mission = new Mission(wurmid, name, creator, description, startTime, endTime, expireTime, state, restartable, difficulty, rewards);
/*     */     
/*  35 */     this.missions.put(Long.valueOf(wurmid), mission);
/*     */     
/*  37 */     for (MissionListener listener : this.listeners)
/*     */     {
/*  39 */       listener.missionAdded(mission);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void removeMission(long wurmid) {
/*  45 */     Mission mission = this.missions.remove(Long.valueOf(wurmid));
/*  46 */     if (mission == null) {
/*     */       
/*  48 */       if (Options.logExtraErrors.value())
/*     */       {
/*  50 */         System.out.println("Could not remove invalid mission " + wurmid);
/*     */       }
/*     */       
/*     */       return;
/*     */     } 
/*  55 */     for (MissionListener listener : this.listeners)
/*     */     {
/*  57 */       listener.missionRemoved(mission);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateMission(long wurmid, String name, String creator, String description, long startTime, long endTime, long expireTime, float state, boolean restartable, byte difficulty, String rewards) {
/*  66 */     Mission mission = this.missions.get(Long.valueOf(wurmid));
/*  67 */     if (mission == null) {
/*     */       
/*  69 */       if (Options.logExtraErrors.value())
/*     */       {
/*  71 */         System.out.println("Could not update invalid mission " + wurmid);
/*     */       }
/*     */       
/*     */       return;
/*     */     } 
/*  76 */     mission.update(name, creator, description, startTime, endTime, expireTime, state, restartable, difficulty, rewards);
/*     */     
/*  78 */     for (MissionListener listener : this.listeners)
/*     */     {
/*  80 */       listener.missionUpdated(mission);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   void clear() {
/*  86 */     List<Long> keys = new ArrayList<>(this.missions.keySet());
/*  87 */     for (Long key : keys)
/*     */     {
/*  89 */       removeMission(key.longValue());
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void addMissionListener(MissionListener listener) {
/*  95 */     this.listeners.add(listener);
/*     */   }
/*     */ 
/*     */   
/*     */   public void removeMissionListener(MissionListener listener) {
/* 100 */     this.listeners.remove(listener);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\game\MissionManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */