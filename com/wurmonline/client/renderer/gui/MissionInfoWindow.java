/*    */ package com.wurmonline.client.renderer.gui;
/*    */ 
/*    */ import com.wurmonline.client.game.Mission;
/*    */ 
/*    */ 
/*    */ public class MissionInfoWindow
/*    */   extends WWindow
/*    */ {
/*    */   private final Mission mission;
/*    */   
/*    */   MissionInfoWindow(Mission mission) {
/* 12 */     super("Mission info window");
/* 13 */     setTitle("Mission: " + mission.getName());
/*    */     
/* 15 */     this.mission = mission;
/*    */     
/* 17 */     updateValues();
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected void closePressed() {
/* 23 */     hud.toggleComponent(this, false);
/*    */   }
/*    */ 
/*    */   
/*    */   public void updateValues() {
/* 28 */     WurmTextPanel textPanel = new WurmTextPanel("Mission info", true);
/*    */     
/* 30 */     textPanel.addLine("Name: " + this.mission.getName());
/* 31 */     textPanel.addLine("Creator: " + this.mission.getCreator());
/* 32 */     textPanel.addLine("Started: " + this.mission.getStartTimeString());
/*    */     
/* 34 */     if (this.mission.isCompleted()) {
/*    */       
/* 36 */       textPanel.addLine("Completed: " + this.mission.getEndTimeString(), 0.7F, 1.0F, 0.7F);
/*    */     }
/* 38 */     else if (this.mission.isActive()) {
/*    */       
/* 40 */       textPanel.addLine("Progress: " + this.mission.getProgress() + "%");
/* 41 */       textPanel.addLine("Expires: " + this.mission.getExpireTimeString());
/*    */     }
/* 43 */     else if (this.mission.isFailed()) {
/*    */       
/* 45 */       textPanel.addLine("Failed: " + this.mission.getEndTimeString(), 1.0F, 0.7F, 0.7F);
/*    */     } 
/*    */     
/* 48 */     if (this.mission.getId() >= 0L)
/*    */     {
/* 50 */       textPanel.addLine("Restartable: " + (this.mission.isRestartable() ? "Yes" : "No"));
/*    */     }
/* 52 */     textPanel.addLine("");
/* 53 */     if (this.mission.getId() < 0L)
/* 54 */       textPanel.addLine("Difficulty: " + this.mission.getDifficulty()); 
/* 55 */     textPanel.addLine("Description: " + this.mission.getDescription());
/* 56 */     if (this.mission.getId() < 0L) {
/* 57 */       textPanel.addLine("Rewards: " + this.mission.getRewards());
/*    */     }
/* 59 */     setInitialSize(250, 300, true);
/* 60 */     setComponent(textPanel);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\MissionInfoWindow.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */