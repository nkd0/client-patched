/*    */ package com.wurmonline.client.stats;
/*    */ 
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ public final class Stats
/*    */ {
/*  8 */   public static final List<Stat> stats = new ArrayList<>();
/*    */   
/* 10 */   public static final CounterStat rightClicks = new CounterStat("right_clicks", "Right click menus");
/* 11 */   public static final CounterStat actions = new CounterStat("actions", "Actions performed");
/* 12 */   public static final TimeStat playTime = new TimeStat("playtime", "Time in game");
/* 13 */   public static final TimeStat waitOnProgressBar = new TimeStat("wait_on_progress", "ActionClass time");
/* 14 */   public static final CounterStat gameLaunches = new CounterStat("played", "Game launches");
/* 15 */   public static final CounterStat failedLogins = new CounterStat("failed_logins", "Failed logins");
/* 16 */   public static final CounterStat disconnects = new CounterStat("disconnects", "Disconnects");
/* 17 */   public static final CounterStat crashes = new CounterStat("crashes", "Client crashes");
/* 18 */   public static final CounterStat falls = new CounterStat("falls", "Falls");
/* 19 */   public static final SpeedStat speed = new SpeedStat("Current speed");
/* 20 */   public static final DistanceStat distanceMoved = new DistanceStat("distance_moved", "Distance moved");
/*    */   
/* 22 */   public static final CounterStat messagesReceived = new CounterStat("messages_received", "Messages received");
/* 23 */   public static final CounterStat messagesSent = new CounterStat("messages_sent", "Messages sent");
/*    */   
/* 25 */   public static final MeterStat fps = new MeterStat("Frames per second");
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   static {
/* 37 */     stats.add(fps);
/*    */ 
/*    */     
/* 40 */     StatGroup group = new StatGroup("Game");
/* 41 */     group.addChild(gameLaunches);
/* 42 */     group.addChild(playTime);
/* 43 */     group.addChild(failedLogins);
/* 44 */     group.addChild(disconnects);
/* 45 */     group.addChild(crashes);
/* 46 */     stats.add(group);
/*    */ 
/*    */ 
/*    */     
/* 50 */     group = new StatGroup("Interface");
/* 51 */     group.addChild(rightClicks);
/* 52 */     group.addChild(actions);
/* 53 */     group.addChild(waitOnProgressBar);
/* 54 */     stats.add(group);
/*    */ 
/*    */ 
/*    */     
/* 58 */     group = new StatGroup("Player");
/* 59 */     group.addChild(speed);
/* 60 */     group.addChild(distanceMoved);
/* 61 */     group.addChild(falls);
/* 62 */     stats.add(group);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\stats\Stats.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */