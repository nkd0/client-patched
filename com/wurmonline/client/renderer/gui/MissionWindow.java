/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.GameCrashedException;
/*     */ import com.wurmonline.client.game.Mission;
/*     */ import com.wurmonline.client.game.MissionListener;
/*     */ import com.wurmonline.client.game.MissionManager;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.PickData;
/*     */ import java.text.DecimalFormat;
/*     */ import java.util.HashMap;
/*     */ import java.util.Map;
/*     */ 
/*     */ public final class MissionWindow extends WWindow implements MissionListener {
/*     */   private final WurmTreeList<MissionTreeListItem> missionList;
/*     */   private final Map<Mission, MissionTreeListItem> missionTreeListItems;
/*     */   
/*     */   private static final class MissionTreeListItem extends TreeListItem {
/*  18 */     private static final DecimalFormat NUM_FORMAT = new DecimalFormat("#.##");
/*     */     
/*     */     private static final int CREATOR = 0;
/*     */     
/*     */     private static final int STARTDATE = 1;
/*     */     
/*     */     private static final int ENDDATE = 2;
/*     */     private static final int EXPIREDATE = 3;
/*     */     private static final int STATE = 4;
/*     */     private static final int RESTARTABLE = 5;
/*     */     private final Mission mission;
/*     */     final MissionInfoWindow missionInfo;
/*     */     
/*     */     MissionTreeListItem(Mission mission) {
/*  32 */       this.mission = mission;
/*  33 */       this.missionInfo = new MissionInfoWindow(mission);
/*     */       
/*  35 */       update();
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     String getName() {
/*  41 */       return this.mission.getName();
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     String getParameter(int param) {
/*  47 */       switch (param) {
/*     */         
/*     */         case 0:
/*  50 */           return this.mission.getCreator();
/*     */         case 1:
/*  52 */           return this.mission.getStartTimeString();
/*     */         case 2:
/*  54 */           return this.mission.getEndTimeString();
/*     */         case 3:
/*  56 */           return this.mission.getExpireTimeString();
/*     */         case 4:
/*  58 */           if (this.mission.isCompleted())
/*  59 */             return "Done"; 
/*  60 */           if (this.mission.isFailed())
/*  61 */             return "FAIL"; 
/*  62 */           return NUM_FORMAT.format(this.mission.getProgress()) + "%";
/*     */         case 5:
/*  64 */           return this.mission.isRestartable() ? "Yes" : "No";
/*     */       } 
/*  66 */       GameCrashedException.warn("Unexpected MTLI parameter " + param);
/*  67 */       return null;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public void getHoverDescription(PickData pd) {
/*  74 */       pd.addText(this.mission.toString());
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     void rightClick(int xMouse, int yMouse) {
/*  80 */       WurmPopup popup = new WurmPopup("listitemMenu", "Options", xMouse, yMouse);
/*     */       
/*  82 */       popup.addSeparator();
/*     */       
/*  84 */       popup.getClass(); popup.addButton(new WurmPopup.WPopupLiveButton(popup, "View Details", null)
/*     */           {
/*     */             
/*     */             protected void handleLeftClick()
/*     */             {
/*  89 */               MissionWindow.MissionTreeListItem.this.missionInfo.updateValues();
/*  90 */               hud.toggleComponent(MissionWindow.MissionTreeListItem.this.missionInfo, true);
/*     */             }
/*     */           });
/*     */       
/*  94 */       WurmComponent.hud.showPopupComponent(popup);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     void doubleClick(int xMouse, int yMouse) {
/* 101 */       this.missionInfo.updateValues();
/* 102 */       WurmComponent.hud.toggleComponent(this.missionInfo, true);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     int compareTo(TreeListItem item, int sortOn) {
/* 108 */       if (!(item instanceof MissionTreeListItem)) {
/*     */         
/* 110 */         GameCrashedException.warn("Incompatible MTLI comparison");
/* 111 */         return 0;
/*     */       } 
/*     */       
/* 114 */       MissionTreeListItem other = (MissionTreeListItem)item;
/*     */       
/* 116 */       switch (sortOn) {
/*     */         
/*     */         case -2:
/* 119 */           return this.mission.getName().compareToIgnoreCase(other.mission.getName());
/*     */         case 0:
/* 121 */           return this.mission.getCreator().compareToIgnoreCase(other.mission.getCreator());
/*     */         case 1:
/* 123 */           return Long.signum(this.mission.getStartTime() - other.mission.getStartTime());
/*     */         case 2:
/* 125 */           return Long.signum(this.mission.getEndTime() - other.mission.getEndTime());
/*     */         case 3:
/* 127 */           return Long.signum(this.mission.getExpireTime() - other.mission.getExpireTime());
/*     */         case 4:
/* 129 */           return (int)(this.mission.getState() * 100.0F - other.mission.getState() * 100.0F);
/*     */         case 5:
/* 131 */           return (this.mission.isRestartable() ? 1 : -1) - (other.mission.isRestartable() ? 1 : -1);
/*     */       } 
/* 133 */       GameCrashedException.warn("Unexpected MTLI sort " + sortOn);
/* 134 */       return 0;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     void update() {
/* 140 */       if (this.mission.isCompleted()) {
/*     */         
/* 142 */         setCustomColor(0.7F, 1.0F, 0.7F);
/*     */       }
/* 144 */       else if (this.mission.isFailed()) {
/*     */         
/* 146 */         setCustomColor(1.0F, 0.7F, 0.7F);
/*     */       }
/*     */       else {
/*     */         
/* 150 */         unsetCustomColor();
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   MissionWindow(MissionManager missions) {
/* 161 */     super("Mission list window");
/* 162 */     setTitle("Missions");
/*     */     
/* 164 */     int colWidth = this.text.getWidth("December 31, 2010") + 4;
/* 165 */     int smallWidth = this.text.getWidth("Repeat") + 4;
/* 166 */     int stateWidth = this.text.getWidth("www.ww");
/* 167 */     int[] cols = { colWidth, colWidth, colWidth, colWidth, stateWidth, smallWidth };
/* 168 */     String[] colNames = { "Creator", "Started", "Completed", "Expires", "State", "Repeat" };
/* 169 */     this.missionList = new WurmTreeList<>("Mission treelist", cols, colNames);
/* 170 */     this.missionTreeListItems = new HashMap<>();
/* 171 */     setComponent(this.missionList);
/*     */     
/* 173 */     missions.addMissionListener(this);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void missionAdded(Mission mission) {
/* 179 */     MissionTreeListItem mtli = new MissionTreeListItem(mission);
/*     */     
/* 181 */     this.missionTreeListItems.put(mission, mtli);
/* 182 */     this.missionList.addTreeListItem(mtli, null);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void missionRemoved(Mission mission) {
/* 188 */     this.missionList.removeTreeListItem(this.missionTreeListItems.get(mission));
/* 189 */     this.missionTreeListItems.remove(mission);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void missionUpdated(Mission mission) {
/* 195 */     MissionTreeListItem mtli = this.missionTreeListItems.get(mission);
/* 196 */     if (mtli == null) {
/*     */       
/* 198 */       if (Options.logExtraErrors.value())
/*     */       {
/* 200 */         System.out.println("Update called on missing MTLI " + mission);
/*     */       }
/*     */       
/*     */       return;
/*     */     } 
/* 205 */     mtli.update();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void closePressed() {
/* 211 */     hud.toggleMissionsVisible();
/*     */   }
/*     */ 
/*     */   
/*     */   public void missionsCleared() {
/* 216 */     this.missionList.clear();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\MissionWindow.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */