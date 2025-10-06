/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.renderer.PickData;
/*     */ 
/*     */ public class ValreiFightListWindow
/*     */   extends WWindow
/*     */   implements ButtonListener {
/*     */   private WurmTreeList<FightListItem> fightList;
/*     */   private final WButton previousPage;
/*     */   private final WButton nextPage;
/*     */   private final WurmTextPanel pageNumber;
/*     */   final WurmArrayPanel<FlexComponent> south;
/*     */   
/*     */   private static final class FightListItem
/*     */     extends TreeListItem {
/*     */     private static final int TITLE = 0;
/*     */     private static final int LOCATION = 0;
/*     */     private static final int TIME = 1;
/*     */     
/*     */     FightListItem(long fightId, String string) {
/*  21 */       String[] tmp1 = string.split(" at ");
/*  22 */       String[] tmp2 = tmp1[1].split(" on ");
/*  23 */       this.title = tmp1[0];
/*  24 */       this.location = tmp2[0];
/*  25 */       this.wurmTime = tmp2[1];
/*     */       
/*  27 */       this.fightId = fightId;
/*  28 */       update();
/*     */     }
/*     */     private long fightId; private String title; private String location; private String wurmTime;
/*     */     
/*     */     public long getId() {
/*  33 */       return this.fightId;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     String getName() {
/*  39 */       return this.title;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public void getHoverDescription(PickData pd) {
/*  45 */       pd.addText(this.title);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     void rightClick(int xMouse, int yMouse) {
/*  51 */       WurmPopup popup = new WurmPopup("listitemMenu", "Options", xMouse, yMouse);
/*     */       
/*  53 */       popup.addSeparator();
/*     */       
/*  55 */       popup.getClass(); popup.addButton(new WurmPopup.WPopupLiveButton(popup, "Replay Fight", null)
/*     */           {
/*     */             
/*     */             protected void handleLeftClick()
/*     */             {
/*  60 */               hud.getWorld().getServerConnection().sendValreiFightDetailRequest(ValreiFightListWindow.FightListItem.this.fightId);
/*     */             }
/*     */           });
/*     */       
/*  64 */       WurmComponent.hud.showPopupComponent(popup);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     void doubleClick(int xMouse, int yMouse) {
/*  70 */       WurmComponent.hud.getWorld().getServerConnection().sendValreiFightDetailRequest(this.fightId);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     void update() {}
/*     */ 
/*     */ 
/*     */     
/*     */     int compareTo(TreeListItem item, int sortOn) {
/*  80 */       return 0;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     String getParameter(int param) {
/*  86 */       switch (param) {
/*     */         
/*     */         case 0:
/*  89 */           return this.location;
/*     */         case 1:
/*  91 */           return this.wurmTime;
/*     */       } 
/*  93 */       return "";
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 105 */   private int currentPage = 0;
/*     */   
/*     */   ValreiFightListWindow() {
/* 108 */     super("Valrei Fight List");
/* 109 */     setTitle("Valrei Fights");
/*     */     
/* 111 */     this.resizable = false;
/*     */     
/* 113 */     int fightersWidth = this.text.getWidth("The Dirtmaw Giant vs The Dirtmaw Giant") + 4;
/* 114 */     int locationWidth = this.text.getWidth("Home Of The Treekeeper") + 20;
/* 115 */     int timeWidth = this.text.getWidth("Wrath day, week 1 of the starfall of the Digging, 988.") + 20;
/*     */     
/* 117 */     int totalWidth = fightersWidth + locationWidth + timeWidth + 40;
/* 118 */     setSize(totalWidth, this.text.getHeight() * 14);
/*     */     
/* 120 */     int[] cols = { locationWidth, timeWidth };
/* 121 */     String[] colNames = { "Location", "Time" };
/*     */     
/* 123 */     this.fightList = new WurmTreeList<>("Valrei Fight List", cols, colNames);
/* 124 */     this.fightList.changeText(this.text);
/*     */     
/* 126 */     WurmBorderPanel mainPanel = new WurmBorderPanel("test");
/* 127 */     mainPanel.setSize(totalWidth, this.text.getHeight() * 13);
/* 128 */     mainPanel.setComponent(this.fightList, 4);
/*     */     
/* 130 */     this.south = new WurmArrayPanel<>(1);
/*     */     
/* 132 */     this.previousPage = new WButton("Previous 10 fights");
/* 133 */     this.nextPage = new WButton("Next 10 fights");
/*     */     
/* 135 */     this.previousPage.setButtonListener(this);
/* 136 */     this.nextPage.setButtonListener(this);
/*     */     
/* 138 */     int pageNumberWidth = this.text.getWidth("Page 10");
/* 139 */     WurmPanel spacer1 = new WurmPanel(this.width / 2 - this.previousPage.width - pageNumberWidth / 2, 10, false);
/*     */     
/* 141 */     this.south.setSize(totalWidth, this.previousPage.height);
/*     */     
/* 143 */     this.south.addComponent(spacer1);
/* 144 */     this.south.addComponent(this.previousPage);
/*     */     
/* 146 */     this.pageNumber = new WurmTextPanel("Page", false);
/* 147 */     this.south.addComponent(this.pageNumber);
/* 148 */     this.south.addComponent(this.nextPage);
/* 149 */     mainPanel.setComponent(this.south, 2);
/* 150 */     setComponent(mainPanel);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void buttonPressed(WButton button) {}
/*     */ 
/*     */ 
/*     */   
/*     */   public void addFight(long fightId, String data) {
/* 161 */     FightListItem item = new FightListItem(fightId, data);
/* 162 */     this.fightList.addTreeListItem(item, null);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void closePressed() {
/* 168 */     hud.toggleComponent(hud.getValreiFightListWindow(), false);
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateFights(long[] fightIds, String[] fightTitles) {
/* 173 */     this.fightList.clear();
/* 174 */     for (int i = 0; i < fightIds.length; i++)
/*     */     {
/* 176 */       addFight(fightIds[i], fightTitles[i]);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void setPage(int p) {
/* 182 */     hud.getWorld().getServerConnection().sendValreiFightListRequest(p);
/* 183 */     this.currentPage = p;
/* 184 */     this.pageNumber.removeAllLines();
/* 185 */     this.pageNumber.addLine("Page " + (p + 1));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void buttonClicked(WButton button) {
/* 191 */     if (button == this.nextPage) {
/*     */       
/* 193 */       setPage(this.currentPage + 1);
/*     */     }
/* 195 */     else if (button == this.previousPage) {
/*     */       
/* 197 */       setPage(Math.max(0, this.currentPage - 1));
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\ValreiFightListWindow.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */