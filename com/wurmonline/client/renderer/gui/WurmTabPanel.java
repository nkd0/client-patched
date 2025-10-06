/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import java.util.ArrayList;
/*     */ import java.util.LinkedList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class WurmTabPanel
/*     */   extends ContainerComponent
/*     */ {
/*     */   private TabbedTopBar tabbedTopBar;
/*  13 */   private List<TabButton> tabs = new ArrayList<>();
/*  14 */   private LinkedList<TabButton> tabsReversed = new LinkedList<>();
/*     */   
/*  16 */   private final int tabWidthOffset = -8;
/*     */ 
/*     */   
/*     */   WurmTabPanel(String _name, TabbedTopBar tabbedTopBar) {
/*  20 */     super(_name, 0, 0, 16, 16);
/*  21 */     this.tabbedTopBar = tabbedTopBar;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   void childResized(FlexComponent child) {
/*  27 */     layout();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   void performLayout() {
/*  33 */     int rowWidth = this.tabbedTopBar.width - 16;
/*     */     
/*  35 */     int curX = 0;
/*  36 */     int curY = 0;
/*  37 */     int rows = 1;
/*  38 */     int rowHeight = (this.text.getHeight() < 16) ? 16 : this.text.getHeight();
/*     */ 
/*     */ 
/*     */     
/*  42 */     for (TabButton tab : this.tabs) {
/*     */       
/*  44 */       if (tab.tab.isHidden()) {
/*     */         continue;
/*     */       }
/*  47 */       int endX = curX + tab.width;
/*     */       
/*  49 */       if ((((endX >= rowWidth) ? 1 : 0) & ((curX != 0) ? 1 : 0)) != 0) {
/*     */         
/*  51 */         curX = 0;
/*  52 */         rows++;
/*     */       } 
/*     */       
/*  55 */       curX += tab.width + -8;
/*     */     } 
/*     */     
/*  58 */     curX = 0;
/*  59 */     curY = (rows - 1) * rowHeight;
/*     */     
/*  61 */     int currentRow = 0;
/*     */     
/*  63 */     for (TabButton tab : this.tabs) {
/*     */       
/*  65 */       if (tab.tab.isHidden()) {
/*     */         continue;
/*     */       }
/*     */ 
/*     */       
/*  70 */       int endX = curX + tab.width;
/*     */       
/*  72 */       if ((((endX >= rowWidth) ? 1 : 0) & ((curX != 0) ? 1 : 0)) != 0) {
/*     */         
/*  74 */         curX = 0;
/*  75 */         curY -= rowHeight;
/*  76 */         currentRow++;
/*     */       } 
/*     */       
/*  79 */       tab.x = this.x + curX;
/*  80 */       tab.y = this.y + curY;
/*     */       
/*  82 */       tab.setBottomOverflow(currentRow * rowHeight);
/*     */       
/*  84 */       curX += tab.width + -8;
/*     */     } 
/*     */     
/*  87 */     setSize(rowWidth, rows * rowHeight);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void gameTick() {
/*  93 */     for (TabButton tab : this.tabs)
/*     */     {
/*  95 */       tab.gameTick();
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public FlexComponent getComponentAt(int xMouse, int yMouse) {
/* 102 */     if (!contains(xMouse, yMouse))
/*     */     {
/* 104 */       return null;
/*     */     }
/*     */     
/* 107 */     for (TabButton tab : this.tabs) {
/*     */       
/* 109 */       if (tab.contains(xMouse, yMouse) && !tab.tab.isHidden())
/*     */       {
/* 111 */         return tab;
/*     */       }
/*     */     } 
/* 114 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void renderComponent(Queue queue, float alpha) {
/* 120 */     for (TabButton tab : this.tabsReversed) {
/* 121 */       if (!tab.tab.isHidden()) {
/* 122 */         tab.renderComponent(queue, alpha);
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   void addTab(TabButton tab) {
/* 128 */     this.tabs.add(tab);
/* 129 */     this.tabsReversed.addFirst(tab);
/* 130 */     tab.parent = this;
/* 131 */     tab.setColor(this.r, this.g, this.b);
/*     */     
/* 133 */     layout();
/*     */   }
/*     */ 
/*     */   
/*     */   void removeTab(TabButton tab) {
/* 138 */     this.tabs.remove(tab);
/* 139 */     this.tabsReversed.remove(tab);
/* 140 */     tab.parent = null;
/*     */     
/* 142 */     layout();
/*     */   }
/*     */ 
/*     */   
/*     */   boolean containsTab(TabButton tab) {
/* 147 */     return this.tabs.contains(tab);
/*     */   }
/*     */ 
/*     */   
/*     */   boolean hasTabs() {
/* 152 */     return !this.tabs.isEmpty();
/*     */   }
/*     */ 
/*     */   
/*     */   TabButton getTabAfter(TabButton target) {
/* 157 */     TabButton previous = null;
/* 158 */     for (TabButton current : this.tabs) {
/*     */       
/* 160 */       if (previous == target) {
/*     */         
/* 162 */         if (!current.tab.isHidden())
/* 163 */           return current; 
/*     */         continue;
/*     */       } 
/* 166 */       previous = current;
/*     */     } 
/* 168 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   TabButton getTabBefore(TabButton target) {
/* 173 */     TabButton previous = null;
/* 174 */     TabButton current = null;
/*     */     
/* 176 */     for (int i = this.tabs.size() - 1; i >= 0; i--) {
/*     */       
/* 178 */       current = this.tabs.get(i);
/* 179 */       if (previous == target) {
/*     */         
/* 181 */         if (!current.tab.isHidden()) {
/* 182 */           return current;
/*     */         }
/*     */       } else {
/* 185 */         previous = current;
/*     */       } 
/* 187 */     }  return null;
/*     */   }
/*     */ 
/*     */   
/*     */   TabButton getFirstComponent() {
/* 192 */     for (int i = 0; i < this.tabs.size(); i++) {
/*     */       
/* 194 */       if (this.tabs.get(i) != null && !((TabButton)this.tabs.get(i)).tab.isHidden())
/* 195 */         return this.tabs.get(i); 
/*     */     } 
/* 197 */     return this.tabs.get(0);
/*     */   }
/*     */ 
/*     */   
/*     */   TabButton getLastComponent() {
/* 202 */     for (int i = this.tabs.size() - 1; i >= 0; i--) {
/*     */       
/* 204 */       if (this.tabs.get(i) != null && !((TabButton)this.tabs.get(i)).tab.isHidden())
/* 205 */         return this.tabs.get(i); 
/*     */     } 
/* 207 */     return this.tabs.get(this.tabs.size() - 1);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void setColor(float r, float g, float b) {
/* 213 */     super.setColor(r, g, b);
/* 214 */     for (TabButton tab : this.tabs)
/*     */     {
/* 216 */       tab.setColor(r, g, b);
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\WurmTabPanel.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */