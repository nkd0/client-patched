/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.GameCrashedException;
/*     */ import com.wurmonline.client.game.Ticket;
/*     */ import com.wurmonline.client.game.TicketData;
/*     */ import com.wurmonline.client.game.TicketListener;
/*     */ import com.wurmonline.client.game.TicketsManager;
/*     */ import com.wurmonline.client.renderer.PickData;
/*     */ import com.wurmonline.client.settings.LiveLog;
/*     */ import com.wurmonline.client.util.Computer;
/*     */ import com.wurmonline.shared.constants.TicketGroup;
/*     */ import com.wurmonline.shared.util.ColorDefinitions;
/*     */ import java.util.List;
/*     */ import java.util.TreeMap;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ final class SupportTab
/*     */   extends AbstractTab
/*     */   implements TicketListener
/*     */ {
/*     */   private final WurmTreeList<TicketTreeListItem> listComponent;
/*     */   private final TreeMap<String, TicketTreeListItem> listMap;
/*     */   private final TreeMap<String, TicketTreeListItem> containerMap;
/*     */   private boolean hasNewMessages;
/*  29 */   private int blinkTicks = 0;
/*  30 */   private static TicketData currentTicketData = null;
/*  31 */   static int MAXBLINKCOUNT = 24;
/*  32 */   static int MAXFADECOUNT = 40;
/*     */ 
/*     */   
/*     */   protected SupportTab(ChatManager owner, String name, boolean closeable) {
/*  36 */     this.owner = owner;
/*  37 */     this.name = name;
/*  38 */     this.closeable = closeable;
/*  39 */     this.closed = true;
/*  40 */     this.floatable = true;
/*     */     
/*  42 */     this.tabButton = new TabButton(this, name);
/*  43 */     this.tabButton.setNormalColor();
/*  44 */     this.tabButton.setButtonListener(this);
/*     */     
/*  46 */     int[] colWidths = new int[0];
/*  47 */     String[] colNames = new String[0];
/*  48 */     this.listComponent = new WurmTreeList<>("Tickets treelist", colWidths, colNames, true);
/*  49 */     this.listComponent.hasImpColumn = false;
/*  50 */     this.listComponent.setKeepAutoSorted(true);
/*  51 */     this.listComponent.setSortOn(-2);
/*     */     
/*  53 */     this.panel = new WurmBorderPanel(name + " tab's wrapper");
/*  54 */     this.panel.setComponent(this.listComponent, 4);
/*  55 */     this.listComponent.setSize(200, 0);
/*     */     
/*  57 */     this.listMap = new TreeMap<>();
/*  58 */     this.containerMap = new TreeMap<>();
/*     */     
/*  60 */     reloadTickets();
/*  61 */     TicketsManager.getInstance().registerListener(this);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void select() {
/*  67 */     if (this.owner.getActiveTab() == this) {
/*     */       return;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*  73 */     if (this.closed)
/*     */     {
/*  75 */       open();
/*     */     }
/*     */     
/*  78 */     this.owner.setActiveTab(this, this.closeable);
/*     */     
/*  80 */     this.tabButton.setDown(true);
/*     */     
/*  82 */     if (this.hasNewMessages && !this.owner.isMinimized())
/*     */     {
/*  84 */       this.hasNewMessages = false;
/*     */     }
/*     */     
/*  87 */     if (!this.hasNewMessages)
/*     */     {
/*  89 */       this.tabButton.setNormalColor();
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void unselect() {
/*  96 */     if (this.owner.getActiveTab() != this) {
/*     */       
/*  98 */       GameCrashedException.warn("Tab " + this.name + " unselected while inactive.");
/*     */       
/*     */       return;
/*     */     } 
/* 102 */     this.tabButton.setDown(false);
/*     */     
/* 104 */     if (!this.hasNewMessages)
/*     */     {
/* 106 */       this.tabButton.setNormalColor();
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void open() {
/* 113 */     if (this.listMap.isEmpty()) {
/*     */       return;
/*     */     }
/* 116 */     this.owner.openTab(this);
/* 117 */     this.closed = false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void close() {
/* 123 */     this.closed = true;
/* 124 */     this.hasNewMessages = false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void gameTick() {
/* 130 */     if (this.hasNewMessages && this.tabButton.isDown && !this.owner.isMinimized()) {
/*     */       
/* 132 */       this.hasNewMessages = false;
/* 133 */       this.tabButton.setNormalColor();
/*     */     } 
/*     */     
/* 136 */     if (this.hasNewMessages && this.blinkTicks > 0) {
/*     */       
/* 138 */       this.blinkTicks--;
/*     */       
/* 140 */       if ((this.blinkTicks >>> 3 & 0x1) == 0) {
/*     */         
/* 142 */         this.tabButton.setAttentionColor();
/*     */       }
/*     */       else {
/*     */         
/* 146 */         this.tabButton.setNormalColor();
/*     */       } 
/*     */     } 
/*     */     
/* 150 */     for (TicketTreeListItem ttli : this.listMap.values())
/*     */     {
/* 152 */       ttli.gameTick();
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isCloseable() {
/* 159 */     return this.closeable;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setHeading(String text) {
/* 165 */     this.panel.setComponent(new WurmLabel(text), 0);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void buttonPressed(WButton button) {
/* 171 */     select();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void buttonClicked(WButton button) {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isOpened() {
/* 183 */     return !this.closed;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void clearTab() {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void toggleFloat() {
/* 195 */     this.owner.getHud().toggleFloatSupport();
/* 196 */     this.floating = !this.floating;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void changeOwner(ChatManager cm, boolean aClosable) {
/* 202 */     this.owner = cm;
/* 203 */     this.owner.setActiveTab(this, aClosable);
/* 204 */     this.tabButton.setDown(true);
/* 205 */     this.tabButton.setNormalColor();
/*     */   }
/*     */ 
/*     */   
/*     */   private void showTab() {
/* 210 */     if (!isOpened()) {
/* 211 */       open();
/*     */     }
/*     */   }
/*     */   
/*     */   private TicketTreeListItem getParent(Ticket ticket) {
/* 216 */     if (ticket.getTicketGroup().getId() != TicketGroup.NONE.getId()) {
/*     */       
/* 218 */       String strId = ticket.getTicketGroup().getKey();
/* 219 */       if (!this.containerMap.containsKey(strId)) {
/*     */ 
/*     */         
/* 222 */         TicketData td = new TicketData(ticket.getTicketGroup().getId(), ticket.getTicketGroup().getId(), ticket.getTicketGroup().getName(), "");
/* 223 */         TicketTreeListItem parent = new TicketTreeListItem(this.owner.getHud(), td);
/* 224 */         this.containerMap.put(strId, parent);
/* 225 */         this.listMap.put(strId, parent);
/* 226 */         this.listComponent.addTreeListItem(parent, (TicketTreeListItem)null);
/* 227 */         return parent;
/*     */       } 
/* 229 */       return this.containerMap.get(strId);
/*     */     } 
/* 231 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   private void reloadTickets() {
/* 236 */     this.listComponent.clear();
/* 237 */     this.listMap.clear();
/*     */     
/* 239 */     this.containerMap.clear();
/* 240 */     List<Ticket> tickets = TicketsManager.getInstance().getTickets();
/*     */     
/* 242 */     for (Ticket t : tickets) {
/*     */       
/* 244 */       TicketTreeListItem parent = getParent(t);
/* 245 */       TicketTreeListItem item = new TicketTreeListItem(this.owner.getHud(), (TicketData)t);
/* 246 */       this.listMap.put(t.getKey(), item);
/* 247 */       this.listComponent.addTreeListItem(item, parent);
/* 248 */       for (TicketData td : t.getTicketData()) {
/*     */         
/* 250 */         TicketTreeListItem itemData = new TicketTreeListItem(this.owner.getHud(), td);
/* 251 */         this.listMap.put(td.getKey(), itemData);
/* 252 */         this.listComponent.addTreeListItem(itemData, item);
/*     */       } 
/*     */     } 
/* 255 */     if (tickets.size() > 0) {
/* 256 */       showTab();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void ticketUpdated(Ticket ticket) {
/* 262 */     TicketTreeListItem item = this.listMap.get(ticket.getKey());
/* 263 */     float[] color = ColorDefinitions.getColor(ticket.getColourCode());
/* 264 */     item.setCustomColor(color[0], color[1], color[2]);
/* 265 */     TicketTreeListItem newParent = getParent(ticket);
/* 266 */     if (newParent != null && ticket.getTicketGroup().getId() != item.getTicketGroup().getId())
/*     */     {
/* 268 */       if (this.listComponent.changeParent(item, newParent))
/*     */       {
/*     */         
/* 271 */         this.containerMap.remove(item.getTicketGroup().getKey());
/*     */       }
/*     */     }
/*     */     
/* 275 */     item.setTicketGroup(ticket.getTicketGroup());
/*     */     
/* 277 */     this.listComponent.recalcLines();
/*     */     
/* 279 */     if (ticket.doFlash()) {
/*     */       
/* 281 */       this.hasNewMessages = true;
/* 282 */       this.blinkTicks = MAXBLINKCOUNT;
/*     */       
/* 284 */       if (isOpened()) {
/*     */         
/* 286 */         item.flash();
/* 287 */         if (newParent != null) {
/* 288 */           newParent.flash();
/*     */         }
/*     */       } 
/*     */     } 
/* 292 */     showTab();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void ticketRemoved(Ticket ticket) {
/* 299 */     if (this.listMap.containsKey(ticket.getKey())) {
/*     */       
/* 301 */       TicketTreeListItem item = this.listMap.get(ticket.getKey());
/* 302 */       this.listComponent.removeTreeListItem(item);
/* 303 */       this.listMap.remove(ticket.getKey());
/*     */ 
/*     */       
/* 306 */       LiveLog.getEventLogger(":Support").println(ChatManagerManager.getTimePrefix() + ticket.getName() + " has been archived.");
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void ticketAdded(Ticket ticket) {
/* 314 */     TicketTreeListItem parent = getParent(ticket);
/* 315 */     TicketTreeListItem item = new TicketTreeListItem(this.owner.getHud(), (TicketData)ticket);
/* 316 */     this.listMap.put(ticket.getKey(), item);
/* 317 */     this.listComponent.addTreeListItem(item, parent);
/* 318 */     item.setTicketGroup(ticket.getTicketGroup());
/*     */     
/* 320 */     if (ticket.doFlash()) {
/*     */       
/* 322 */       this.hasNewMessages = true;
/* 323 */       this.blinkTicks = MAXBLINKCOUNT;
/*     */       
/* 325 */       if (isOpened()) {
/*     */         
/* 327 */         item.flash();
/* 328 */         if (parent != null) {
/* 329 */           parent.flash();
/*     */         }
/*     */       } 
/*     */     } 
/* 333 */     showTab();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void ticketDataAdded(TicketData ticketData) {
/* 340 */     Ticket ticket = TicketsManager.getInstance().getTicket(ticketData.getTicketNo());
/* 341 */     TicketTreeListItem item = this.listMap.get(ticket.getKey());
/*     */     
/* 343 */     TicketTreeListItem itemData = new TicketTreeListItem(this.owner.getHud(), ticketData);
/* 344 */     this.listMap.put(ticketData.getKey(), itemData);
/* 345 */     this.listComponent.addTreeListItem(itemData, item);
/*     */     
/* 347 */     if (TicketsManager.getInstance().size() > 0) {
/* 348 */       showTab();
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void copyTicket() {
/* 355 */     Ticket ticket = (Ticket)currentTicketData;
/*     */     
/* 357 */     StringBuilder buf = new StringBuilder();
/* 358 */     buf.append(ticket.getMessage() + "\n");
/* 359 */     buf.append(ticket.getDescription() + "\n");
/* 360 */     for (TicketData td : ticket.getTicketData()) {
/*     */       
/* 362 */       buf.append(" " + td.getMessage() + "\n");
/* 363 */       if (td.getDescription().length() > 0)
/* 364 */         buf.append("  " + td.getDescription() + "\n"); 
/*     */     } 
/* 366 */     Computer.setClipboardContents(buf.toString());
/*     */   }
/*     */ 
/*     */   
/*     */   public static final void setCurrent(TicketData ticketData) {
/* 371 */     currentTicketData = ticketData;
/*     */   }
/*     */   
/*     */   private static final class TicketTreeListItem
/*     */     extends TreeListItem {
/*     */     protected final TicketData ticketData;
/*     */     private final HeadsUpDisplay hud;
/* 378 */     private int blinkTicks = 0;
/* 379 */     private float fadeR = 0.0F;
/* 380 */     private float fadeG = 0.0F;
/* 381 */     private float fadeB = 0.0F;
/* 382 */     private int fadeCount = 0;
/* 383 */     private float r = 0.0F;
/* 384 */     private float g = 0.0F;
/* 385 */     private float b = 0.0F;
/* 386 */     private TicketGroup tg = TicketGroup.NONE;
/*     */ 
/*     */     
/*     */     public TicketTreeListItem(HeadsUpDisplay hud, TicketData ticketData) {
/* 390 */       this.ticketData = ticketData;
/* 391 */       this.hud = hud;
/* 392 */       float[] color = ColorDefinitions.getColor(this.ticketData.getColourCode());
/* 393 */       setCustomColor(color[0], color[1], color[2]);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public String getName() {
/* 399 */       return this.ticketData.getMessage();
/*     */     }
/*     */ 
/*     */     
/*     */     public String getKey() {
/* 404 */       return this.ticketData.getKey();
/*     */     }
/*     */ 
/*     */     
/*     */     public TicketGroup getTicketGroup() {
/* 409 */       return this.tg;
/*     */     }
/*     */ 
/*     */     
/*     */     public void setTicketGroup(TicketGroup ticketGroup) {
/* 414 */       this.tg = ticketGroup;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     String getParameter(int param) {
/* 420 */       return "";
/*     */     }
/*     */ 
/*     */     
/*     */     public TicketData getTicketData() {
/* 425 */       return this.ticketData;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public int compareTo(TreeListItem item, int sortOn) {
/* 431 */       if (!(item instanceof TicketTreeListItem)) {
/*     */         
/* 433 */         GameCrashedException.warn("Incompatible ITLI comparison");
/* 434 */         return 0;
/*     */       } 
/*     */       
/* 437 */       TicketTreeListItem other = (TicketTreeListItem)item;
/*     */       
/* 439 */       String key1 = getKey();
/* 440 */       String key2 = other.getKey();
/*     */ 
/*     */       
/* 443 */       if (key1.substring(0, 1).equals(key2.substring(0, 1))) {
/*     */ 
/*     */         
/* 446 */         if (key1.startsWith("G") || key2.startsWith("G")) {
/* 447 */           return key1.compareTo(key2);
/*     */         }
/*     */ 
/*     */         
/* 451 */         String[] key1parts = key1.substring(1).split("A");
/* 452 */         String[] key2parts = key2.substring(1).split("A");
/* 453 */         int act1 = (key1parts.length == 1) ? 0 : Integer.parseInt(key1parts[1]);
/* 454 */         int act2 = (key2parts.length == 1) ? 0 : Integer.parseInt(key2parts[1]);
/* 455 */         int tno1 = Integer.parseInt(key1parts[0]);
/* 456 */         int tno2 = Integer.parseInt(key2parts[0]);
/*     */ 
/*     */         
/* 459 */         if (tno1 == tno2) {
/* 460 */           return (act1 < act2) ? -1 : 1;
/*     */         }
/*     */         
/* 463 */         if (act1 == 0 && act2 == 0) {
/*     */ 
/*     */           
/* 466 */           if (other.getTicketData().getColourCode() == this.ticketData.getColourCode())
/* 467 */             return key1.compareTo(key2); 
/* 468 */           return (getTicketData().getColourCode() < other.ticketData.getColourCode()) ? -1 : 1;
/*     */         } 
/*     */         
/* 471 */         return (tno1 < tno2) ? -1 : 1;
/*     */       } 
/* 473 */       return key1.compareTo(key2);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public void getHoverDescription(PickData pickData) {
/* 479 */       if (this.ticketData.getActionNo() == 0) {
/*     */         
/* 481 */         String desc = this.ticketData.getName() + ":" + ((Ticket)this.ticketData).getDescription();
/*     */         
/* 483 */         pickData.addText(desc);
/*     */       }
/* 485 */       else if (this.ticketData.getActionNo() > 0) {
/*     */         
/* 487 */         if (this.ticketData.getDescription().length() > 0) {
/* 488 */           pickData.addText(this.ticketData.getDescription());
/*     */         }
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/*     */     public void rightClick(int xMouse, int yMouse) {
/* 495 */       SupportTab.setCurrent(this.ticketData);
/* 496 */       if (this.ticketData.getWurmId() > 0L)
/*     */       {
/* 498 */         this.hud.popupRequested(xMouse, yMouse, this.ticketData.getName(), this.ticketData.getWurmId(), true, 
/* 499 */             (this.ticketData.getActionNo() == 0), this.ticketData
/* 500 */             .getMessage() + " " + this.ticketData.getDescription());
/*     */       }
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     void doubleClick(int xMouse, int yMouse) {
/* 508 */       this.hud.sendDefaultAction(this.ticketData.getWurmId());
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     final void isBeingRenderered() {
/* 514 */       if (this.blinkTicks == 0 && this.fadeCount > 0) {
/*     */         
/* 516 */         this.fadeCount--;
/*     */         
/* 518 */         if (this.fadeCount == 0) {
/* 519 */           setCustomColor(this.r, this.g, this.b);
/* 520 */         } else if ((this.fadeCount >> 3 & 0x1) == 0) {
/*     */ 
/*     */           
/* 523 */           float newR = this.r + (this.fadeR - this.r) / SupportTab.MAXFADECOUNT * this.fadeCount;
/* 524 */           float newG = this.g + (this.fadeG - this.g) / SupportTab.MAXFADECOUNT * this.fadeCount;
/* 525 */           float newB = this.b + (this.fadeB - this.b) / SupportTab.MAXFADECOUNT * this.fadeCount;
/* 526 */           setCustomColor(newR, newG, newB);
/*     */         } 
/*     */       } 
/*     */     }
/*     */     
/*     */     public void flash() {
/* 532 */       this.blinkTicks = SupportTab.MAXBLINKCOUNT;
/* 533 */       float[] color = ColorDefinitions.getColor(this.ticketData.getColourCode());
/* 534 */       this.r = color[0];
/* 535 */       this.g = color[1];
/* 536 */       this.b = color[2];
/* 537 */       this.fadeR = 0.8F;
/* 538 */       this.fadeG = 0.1F;
/* 539 */       this.fadeB = 0.2F;
/* 540 */       this.fadeCount = SupportTab.MAXFADECOUNT;
/*     */     }
/*     */ 
/*     */     
/*     */     public void gameTick() {
/* 545 */       if (this.blinkTicks > 0) {
/*     */         
/* 547 */         this.blinkTicks--;
/*     */         
/* 549 */         if ((this.blinkTicks >>> 3 & 0x1) == 0) {
/*     */           
/* 551 */           setCustomColor(this.r, this.g, this.b);
/*     */         }
/*     */         else {
/*     */           
/* 555 */           setCustomColor(0.8F, 0.1F, 0.2F);
/*     */         } 
/*     */       } 
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\SupportTab.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */