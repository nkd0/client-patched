/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.game.inventory.InventoryMetaWindowManager;
/*     */ import com.wurmonline.client.game.inventory.InventoryMetaWindowView;
/*     */ 
/*     */ 
/*     */ 
/*     */ class TradeWindow
/*     */   extends WWindow
/*     */ {
/*     */   private final InventoryListComponent[] tradeWindowComponents;
/*     */   private final WurmBorderPanel[] tradeWindowPanels;
/*     */   private final WCheckBox selfCheckBox;
/*     */   private final WCheckBox otherCheckBox;
/*  15 */   private int tradeId = 0;
/*     */   private boolean wasChecked = false;
/*  17 */   private long enableTime = -1L;
/*     */ 
/*     */   
/*     */   TradeWindow() {
/*  21 */     super("Trade window");
/*     */     
/*  23 */     InventoryMetaWindowManager inventoryManager = hud.world.getInventoryManager();
/*  24 */     long[] tradeWindowIds = { 1L, 2L, 3L, 4L };
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  31 */     this.tradeWindowComponents = new InventoryListComponent[4];
/*  32 */     this.tradeWindowPanels = new WurmBorderPanel[4];
/*     */     
/*  34 */     WurmGridPanel gridPanel = new WurmGridPanel("Trade window grid", 2, 2);
/*  35 */     for (int i = 0; i < 4; i++) {
/*     */       
/*  37 */       InventoryMetaWindowView tradeWindow = inventoryManager.getTradeWindow(tradeWindowIds[i]);
/*  38 */       this.tradeWindowComponents[i] = new InventoryListComponent(tradeWindow, true, false, false);
/*  39 */       this.tradeWindowPanels[i] = new WurmBorderPanel("Trade panel " + i);
/*  40 */       gridPanel.addComponent(this.tradeWindowPanels[i], i % 2, i / 2);
/*     */     } 
/*     */     
/*  43 */     WurmGridPanel gridPanel1 = new WurmGridPanel("Trade window accepts", 2, 1);
/*     */     
/*  45 */     this.selfCheckBox = new WCheckBox("You accept");
/*  46 */     this.otherCheckBox = new WCheckBox("Trader accepts");
/*  47 */     this.otherCheckBox.enabled = false;
/*  48 */     gridPanel1.setSize(this.selfCheckBox.width + this.otherCheckBox.width, this.selfCheckBox.height);
/*  49 */     gridPanel1.addComponent(this.selfCheckBox, 0, 0);
/*  50 */     gridPanel1.addComponent(this.otherCheckBox, 1, 0);
/*     */     
/*  52 */     WurmGridPanel gridPanel2 = new WurmGridPanel("Trade window footer", 1, 2);
/*  53 */     WurmLabel noteLabel = new WurmLabel("NOTE: Only the contents of the two lower panels will be exchanged.");
/*  54 */     gridPanel2.setSize(this.width, noteLabel.height + gridPanel1.height);
/*  55 */     gridPanel2.addComponent(noteLabel, 0, 0);
/*  56 */     gridPanel2.addComponent(gridPanel1, 0, 1);
/*     */ 
/*     */     
/*  59 */     WurmBorderPanel borderPanel = new WurmBorderPanel("Trade window main panel");
/*  60 */     borderPanel.setComponent(gridPanel, 4);
/*  61 */     borderPanel.setComponent(gridPanel2, 2);
/*     */     
/*  63 */     setComponent(borderPanel);
/*     */   }
/*     */   
/*     */   void setTrader(String traderName, boolean playerInitiated) {
/*     */     int[] pos;
/*  68 */     setTitle("Trading with " + traderName);
/*  69 */     this.otherCheckBox.setLabel(traderName + " accepts");
/*     */ 
/*     */     
/*  72 */     if (playerInitiated) {
/*     */       
/*  74 */       pos = new int[] { 0, 1, 2, 3 };
/*     */     }
/*     */     else {
/*     */       
/*  78 */       pos = new int[] { 1, 0, 3, 2 };
/*     */     } 
/*     */     
/*  81 */     this.tradeWindowPanels[0].setComponent(new WurmLabel(traderName + "'s offer"), 0);
/*  82 */     this.tradeWindowPanels[1].setComponent(new WurmLabel("Your offer"), 0);
/*  83 */     this.tradeWindowPanels[2].setComponent(new WurmLabel("Your demand"), 0);
/*  84 */     this.tradeWindowPanels[3].setComponent(new WurmLabel(traderName + "'s demand"), 0);
/*     */     
/*  86 */     this.tradeWindowPanels[0].setComponent(this.tradeWindowComponents[pos[0]], 4);
/*  87 */     this.tradeWindowPanels[1].setComponent(this.tradeWindowComponents[pos[1]], 4);
/*  88 */     this.tradeWindowPanels[2].setComponent(this.tradeWindowComponents[pos[2]], 4);
/*  89 */     this.tradeWindowPanels[3].setComponent(this.tradeWindowComponents[pos[3]], 4);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void gameTick() {
/*  95 */     super.gameTick();
/*     */     
/*  97 */     if (this.enableTime >= 0L)
/*     */     {
/*  99 */       if (System.currentTimeMillis() > this.enableTime) {
/*     */         
/* 101 */         this.enableTime = -1L;
/* 102 */         this.selfCheckBox.enabled = true;
/*     */       } 
/*     */     }
/*     */     
/* 106 */     if (this.selfCheckBox.checked != this.wasChecked) {
/*     */       
/* 108 */       hud.world.getServerConnection().sendTradeAgree(this.selfCheckBox.checked, this.tradeId);
/* 109 */       this.wasChecked = this.selfCheckBox.checked;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   void setAgree(boolean isAgree) {
/* 115 */     this.otherCheckBox.checked = isAgree;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void closePressed() {
/* 121 */     hud.closeTradeWindow();
/* 122 */     hud.world.getServerConnection().sendTradeWindowClosed();
/*     */   }
/*     */ 
/*     */   
/*     */   void tradeChanged(int changeId) {
/* 127 */     this.selfCheckBox.enabled = false;
/* 128 */     this.selfCheckBox.checked = false;
/* 129 */     this.tradeId = changeId;
/* 130 */     this.wasChecked = false;
/* 131 */     hud.world.getServerConnection().sendTradeAgree(false, this.tradeId);
/* 132 */     this.enableTime = System.currentTimeMillis() + 1000L;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\TradeWindow.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */