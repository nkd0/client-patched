/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.renderer.PickData;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.settings.PlayerData;
/*     */ import com.wurmonline.client.settings.WindowPosition;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class CustomTimerComponent
/*     */   extends StaticComponent
/*     */   implements WindowSerializer
/*     */ {
/*     */   public static final int MAX_TIMERS = 5;
/*     */   private final DragController dragger;
/*     */   protected TimerInput timerInput;
/*  20 */   private Timer[] customTimers = new Timer[5];
/*  21 */   private int timerCount = 0;
/*     */   
/*     */   private boolean loadTimers = true;
/*     */ 
/*     */   
/*     */   public CustomTimerComponent(String _name) {
/*  27 */     super(_name);
/*     */     
/*  29 */     this.dragger = new DragController(this);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void gameTick() {
/*  35 */     if (this.loadTimers) {
/*  36 */       loadTimers();
/*     */     }
/*  38 */     for (int i = 0; i < 5; i++) {
/*  39 */       if (this.customTimers[i] != null) {
/*  40 */         this.customTimers[i].tick();
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public void renderComponent(Queue queue, float delta) {
/*  46 */     this.text.moveTo(this.x, this.y + this.text.getHeight());
/*  47 */     this.text.paint(queue, "Custom Timers");
/*     */     
/*  49 */     for (int i = 0; i < 5; i++) {
/*  50 */       if (this.customTimers[i] != null) {
/*  51 */         this.customTimers[i].getProgressBar().renderComponent(queue, delta);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void consoleCommand(String[] data) {
/*     */     Timer t;
/*     */     try {
/*  60 */       t = this.customTimers[Integer.parseInt(data[2]) - 1];
/*     */     }
/*  62 */     catch (Exception e) {
/*     */       
/*  64 */       System.out.println("Timer id must be a number (1-5)");
/*     */       
/*     */       return;
/*     */     } 
/*  68 */     if (t == null) {
/*     */       
/*  70 */       System.out.println("Timer does not exist: " + data[2]);
/*     */       
/*     */       return;
/*     */     } 
/*  74 */     if (data[1].equals("start")) {
/*  75 */       t.start();
/*  76 */     } else if (data[1].equals("stop")) {
/*  77 */       t.stop();
/*  78 */     } else if (data[1].equals("pause")) {
/*  79 */       t.setPaused(!t.isPaused());
/*     */     } else {
/*  81 */       System.out.println("Timer command not recognised: " + data[1]);
/*     */     } 
/*     */   }
/*     */   
/*     */   public boolean addTimer(String _name, long time, boolean start) {
/*  86 */     if (this.timerCount >= 5) {
/*  87 */       return false;
/*     */     }
/*  89 */     if (this.customTimers[this.timerCount] == null) {
/*     */       
/*  91 */       this.customTimers[this.timerCount] = new Timer(_name, time, 0);
/*     */       
/*  93 */       if (start) this.customTimers[this.timerCount].start();
/*     */       
/*  95 */       verifyTimers();
/*  96 */       return true;
/*     */     } 
/*     */     
/*  99 */     verifyTimers();
/* 100 */     return addTimer(_name, time, start);
/*     */   }
/*     */ 
/*     */   
/*     */   public void removeTimer(int id) {
/* 105 */     if (this.customTimers[id] != null) {
/* 106 */       this.customTimers[id] = null;
/*     */     }
/* 108 */     verifyTimers();
/*     */   }
/*     */ 
/*     */   
/*     */   private void loadTimers() {
/* 113 */     for (int i = 0; i < PlayerData.customTimers.length; i++) {
/*     */       
/* 115 */       if (!PlayerData.customTimers[i].contains("|")) {
/* 116 */         PlayerData.customTimers[i] = "-1|-1|0";
/*     */       }
/* 118 */       if (!PlayerData.customTimers[i].startsWith("-1")) {
/*     */ 
/*     */ 
/*     */         
/* 122 */         String[] parts = PlayerData.customTimers[i].split("\\|");
/*     */ 
/*     */         
/*     */         try {
/* 126 */           if (parts.length < 3) {
/*     */             
/* 128 */             if (parts.length == 2) {
/* 129 */               this.customTimers[i] = new Timer(parts[0], Long.parseLong(parts[1]), 0);
/*     */             } else {
/* 131 */               throw new Exception("weird timer format");
/*     */             } 
/*     */           } else {
/* 134 */             this.customTimers[i] = new Timer(parts[0], Long.parseLong(parts[1]), Integer.parseInt(parts[2]));
/*     */           } 
/* 136 */         } catch (Exception e) {
/*     */           
/* 138 */           System.err.println("Error in parsing timer data.");
/*     */         } 
/*     */       } 
/*     */     } 
/* 142 */     verifyTimers();
/*     */     
/* 144 */     this.loadTimers = false;
/*     */   }
/*     */ 
/*     */   
/*     */   private void verifyTimers() {
/* 149 */     int count = 0;
/* 150 */     Timer[] tempTimers = new Timer[5];
/*     */     
/* 152 */     for (int i = 0; i < 5; i++) {
/* 153 */       if (this.customTimers[i] != null)
/* 154 */         tempTimers[count++] = this.customTimers[i]; 
/*     */     } 
/* 156 */     this.customTimers = tempTimers;
/*     */     
/* 158 */     this.timerCount = count;
/* 159 */     updateTimerLocations();
/*     */     
/* 161 */     saveTimers();
/*     */   }
/*     */ 
/*     */   
/*     */   void saveTimers() {
/* 166 */     for (int i = 0; i < 5; i++)
/*     */     {
/* 168 */       PlayerData.customTimers[i] = (this.customTimers[i] == null) ? "-1|-1|0" : ((this.customTimers[i]).timerName + "|" + (this.customTimers[i]).timerLength + "|" + (this.customTimers[i]).numberOfRestarts);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void updateTimerLocations() {
/* 175 */     setSize(150, this.text.getHeight() + this.timerCount * (this.text.getHeight() + 5));
/*     */     
/* 177 */     for (int i = 0; i < this.timerCount; i++)
/*     */     {
/* 179 */       this.customTimers[i].getProgressBar().setPosition(this.x, this.y + this.text
/* 180 */           .getHeight() + i * ((this.customTimers[i].getProgressBar()).height + 2));
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void leftPressed(int xMouse, int yMouse, int clickCount) {
/* 187 */     if (clickCount == 2) {
/*     */       
/* 189 */       for (int i = 0; i < this.timerCount; i++) {
/* 190 */         if ((this.customTimers[i]).progressBar.contains(xMouse, yMouse)) {
/*     */           
/* 192 */           if (!this.customTimers[i].isFinished() && (this.customTimers[i]).started) {
/* 193 */             this.customTimers[i].setPaused(!this.customTimers[i].isPaused());
/*     */             break;
/*     */           } 
/* 196 */           this.customTimers[i].start();
/* 197 */           this.customTimers[i].incrementNumberOfRestarts();
/*     */ 
/*     */           
/*     */           break;
/*     */         } 
/*     */       } 
/*     */     } else {
/* 204 */       this.dragger.leftPressed(xMouse, yMouse, clickCount);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void mouseDragged(int xMouse, int yMouse) {
/* 210 */     this.dragger.mouseDragged(xMouse, yMouse);
/* 211 */     updateTimerLocations();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void leftReleased(int xMouse, int yMouse) {
/* 217 */     this.dragger.leftReleased(xMouse, yMouse);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void rightPressed(final int xMouse, final int yMouse, int clickCount) {
/* 223 */     WurmPopup popup = new WurmPopup("timerMenu", "Options", xMouse, yMouse);
/*     */     
/* 225 */     popup.addSeparator();
/*     */     
/* 227 */     this.dragger.addContextMenuEntry(popup);
/*     */     
/* 229 */     popup.getClass(); popup.addButton(new WurmPopup.WPopupLiveButton(popup, "Hide timers", null)
/*     */         {
/*     */           
/*     */           protected void handleLeftClick()
/*     */           {
/* 234 */             hud.toggleTimersVisible();
/*     */           }
/*     */         });
/*     */     
/* 238 */     popup.getClass(); popup.addButton(new WurmPopup.WPopupLiveButton(popup, "Add Timer", null)
/*     */         {
/*     */           
/*     */           protected void handleLeftClick()
/*     */           {
/* 243 */             hud.toggleComponent(CustomTimerComponent.this.timerInput = new CustomTimerComponent.TimerInput(), true);
/* 244 */             CustomTimerComponent.this.timerInput.setPosition(xMouse + 5, yMouse + 5);
/*     */           }
/*     */         });
/*     */     
/* 248 */     for (int i = 0; i < this.timerCount; i++) {
/*     */       
/* 250 */       if ((this.customTimers[i]).progressBar.contains(xMouse, yMouse)) {
/*     */         
/* 252 */         WurmPopup timerOptions = getTimerOptions(i, xMouse, yMouse);
/*     */         
/* 254 */         popup.getClass(); popup.addButton(new WurmPopup.WPopupLiveButton(popup, (this.customTimers[i]).timerName, timerOptions)
/*     */             {
/*     */               protected void handleLeftClick() {}
/*     */             });
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 265 */     hud.showPopupComponent(popup);
/*     */   }
/*     */ 
/*     */   
/*     */   private WurmPopup getTimerOptions(final int timerId, int xMouse, int yMouse) {
/* 270 */     final Timer timer = this.customTimers[timerId];
/* 271 */     WurmPopup subPopup = new WurmPopup("timerOptions[" + timerId + "]", "Timer: " + timer.timerName, xMouse, yMouse);
/*     */     
/* 273 */     subPopup.addSeparator();
/*     */     
/* 275 */     subPopup.getClass(); subPopup.addButton(new WurmPopup.WPopupLiveButton(subPopup, timer.started ? "Restart" : "Start", null)
/*     */         {
/*     */           
/*     */           protected void handleLeftClick()
/*     */           {
/* 280 */             timer.start();
/* 281 */             timer.incrementNumberOfRestarts();
/*     */           }
/*     */         });
/*     */     
/* 285 */     subPopup.getClass(); subPopup.addButton(new WurmPopup.WPopupLiveButton(subPopup, timer.isPaused() ? "Resume" : "Pause", null)
/*     */         {
/*     */           
/*     */           protected void handleLeftClick()
/*     */           {
/* 290 */             timer.setPaused(!timer.isPaused());
/*     */           }
/*     */         });
/*     */     
/* 294 */     if (!timer.isFinished()) {
/* 295 */       subPopup.getClass(); subPopup.addButton(new WurmPopup.WPopupLiveButton(subPopup, "Stop", null)
/*     */           {
/*     */             
/*     */             protected void handleLeftClick()
/*     */             {
/* 300 */               timer.stop();
/*     */             }
/*     */           });
/*     */     } 
/* 304 */     subPopup.getClass(); subPopup.addButton(new WurmPopup.WPopupLiveButton(subPopup, "Reset counter", null)
/*     */         {
/*     */           
/*     */           protected void handleLeftClick()
/*     */           {
/* 309 */             timer.resetNumberOfRestarts();
/*     */           }
/*     */         });
/*     */     
/* 313 */     subPopup.getClass(); subPopup.addButton(new WurmPopup.WPopupLiveButton(subPopup, "Remove", null)
/*     */         {
/*     */           
/*     */           protected void handleLeftClick()
/*     */           {
/* 318 */             CustomTimerComponent.this.removeTimer(timerId);
/*     */           }
/*     */         });
/*     */     
/* 322 */     return subPopup;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void restorePositionHints(WindowPosition pos) {
/* 328 */     boolean isHidden = ((pos.flags & 0x1) > 0);
/* 329 */     this.dragger.setDisabled(((pos.flags & 0x2) > 0));
/* 330 */     setPosition(pos.x, pos.y);
/*     */     
/* 332 */     hud.toggleComponent(this, !isHidden);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public WindowPosition createPositionHints() {
/* 338 */     int flags = 0;
/* 339 */     if (!hud.isComponentEnabled(this)) flags |= 0x1; 
/* 340 */     if (this.dragger.isDisabled()) flags |= 0x2; 
/* 341 */     return new WindowPosition(this.x, this.y, flags);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void pick(PickData pickData, int xMouse, int yMouse) {
/* 347 */     pickData.addText("User defined timers");
/*     */     
/* 349 */     for (int i = 0; i < this.timerCount; i++) {
/* 350 */       if ((this.customTimers[i]).progressBar.contains(xMouse, yMouse)) {
/*     */         
/* 352 */         pickData.addText("Timer " + (this.customTimers[i]).timerName);
/* 353 */         pickData.addText(this.customTimers[i].isFinished() ? "completed" : (this.customTimers[i].getTimeRemainingString() + " remaining"));
/* 354 */         pickData.addText("Total timer starts: " + this.customTimers[i].getNumberOfRestarts());
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private class Timer
/*     */   {
/*     */     private static final int TIMER_WIDTH = 150;
/*     */     
/*     */     final String timerName;
/*     */     
/*     */     private long startTime;
/*     */     
/*     */     private long completedTime;
/*     */     final long timerLength;
/*     */     private long pausedTime;
/*     */     private boolean paused = false;
/*     */     boolean started = false;
/*     */     private boolean finished = false;
/* 374 */     int numberOfRestarts = 0;
/*     */     
/*     */     final WurmProgressBar progressBar;
/*     */ 
/*     */     
/*     */     Timer(String _name, long time, int numberOfRestarts) {
/* 380 */       if (_name.isEmpty()) {
/* 381 */         this.timerName = "null";
/*     */       } else {
/* 383 */         this.timerName = _name;
/*     */       } 
/* 385 */       this.timerLength = time;
/* 386 */       this.numberOfRestarts = numberOfRestarts;
/* 387 */       this.progressBar = new WurmProgressBar(this.timerName);
/* 388 */       this.progressBar.setSize(150, WurmComponent.fontSize + 5);
/*     */     }
/*     */ 
/*     */     
/*     */     void tick() {
/* 393 */       if (this.finished)
/* 394 */         this.completedTime = this.timerLength; 
/* 395 */       this.progressBar.setProgress(getPercentRemaining(), this.timerName + ": " + getTimeRemainingString() + (isPaused() ? "(P)" : ""), this.finished);
/*     */       
/* 397 */       if (!this.started || this.finished) {
/*     */         return;
/*     */       }
/* 400 */       if (!this.paused) {
/* 401 */         this.completedTime = System.currentTimeMillis() - this.startTime;
/*     */       }
/* 403 */       if (this.completedTime >= this.timerLength) {
/* 404 */         this.finished = true;
/*     */       }
/*     */     }
/*     */     
/*     */     void start() {
/* 409 */       this.startTime = System.currentTimeMillis();
/* 410 */       this.pausedTime = this.startTime;
/* 411 */       this.started = true;
/* 412 */       this.paused = false;
/* 413 */       this.finished = false;
/*     */     }
/*     */ 
/*     */     
/*     */     void stop() {
/* 418 */       this.finished = true;
/*     */     }
/*     */ 
/*     */     
/*     */     boolean isFinished() {
/* 423 */       return this.finished;
/*     */     }
/*     */ 
/*     */     
/*     */     boolean isPaused() {
/* 428 */       return this.paused;
/*     */     }
/*     */ 
/*     */     
/*     */     void setPaused(boolean pause) {
/* 433 */       if (pause) {
/* 434 */         this.pausedTime = System.currentTimeMillis();
/*     */       } else {
/* 436 */         this.startTime += System.currentTimeMillis() - this.pausedTime;
/*     */       } 
/* 438 */       this.paused = pause;
/*     */     }
/*     */ 
/*     */     
/*     */     long getTimeRemaining() {
/* 443 */       return this.timerLength - this.completedTime;
/*     */     }
/*     */ 
/*     */     
/*     */     float getPercentRemaining() {
/* 448 */       return 1.0F / (float)this.timerLength * (float)(this.timerLength - this.completedTime);
/*     */     }
/*     */ 
/*     */     
/*     */     String getTimeRemainingString() {
/* 453 */       long seconds = getTimeRemaining() / 1000L;
/* 454 */       long minutes = seconds / 60L;
/* 455 */       long hours = minutes / 60L;
/*     */       
/* 457 */       seconds -= minutes * 60L;
/* 458 */       minutes -= hours * 60L;
/*     */       
/* 460 */       String remaining = "";
/*     */       
/* 462 */       if (hours > 0L)
/* 463 */         remaining = remaining + hours + "h "; 
/* 464 */       if (minutes > 0L)
/* 465 */         remaining = remaining + ((minutes < 10L) ? ("0" + minutes) : (String)Long.valueOf(minutes)) + "m "; 
/* 466 */       remaining = remaining + ((seconds < 10L) ? ("0" + seconds) : (String)Long.valueOf(seconds)) + "s";
/*     */       
/* 468 */       return remaining;
/*     */     }
/*     */ 
/*     */     
/*     */     WurmProgressBar getProgressBar() {
/* 473 */       return this.progressBar;
/*     */     }
/*     */ 
/*     */     
/*     */     int getNumberOfRestarts() {
/* 478 */       return this.numberOfRestarts;
/*     */     }
/*     */ 
/*     */     
/*     */     void incrementNumberOfRestarts() {
/* 483 */       this.numberOfRestarts++;
/* 484 */       CustomTimerComponent.this.saveTimers();
/*     */     }
/*     */ 
/*     */     
/*     */     void resetNumberOfRestarts() {
/* 489 */       this.numberOfRestarts = 0;
/* 490 */       CustomTimerComponent.this.saveTimers();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   private class TimerInput
/*     */     extends WWindow
/*     */     implements ButtonListener
/*     */   {
/*     */     private WurmInputField nameInput;
/*     */     
/*     */     private WurmInputField hoursInput;
/*     */     
/*     */     private WurmInputField minutesInput;
/*     */     private WurmInputField secondsInput;
/*     */     private WButton confirmButton;
/*     */     private WCheckBox startCheck;
/*     */     
/*     */     protected void closePressed() {
/* 509 */       hud.removeComponent(this);
/*     */     }
/*     */ 
/*     */     
/*     */     TimerInput() {
/* 514 */       super("Add Timer window");
/* 515 */       setTitle("Add Timer");
/*     */       
/* 517 */       this.resizable = false;
/*     */       
/* 519 */       this.nameInput = new WurmInputField("timer name input", null);
/* 520 */       this.nameInput.setMaxInput(10);
/* 521 */       this.nameInput.prompt = "";
/* 522 */       this.hoursInput = new WurmInputField("timer hours input", null);
/* 523 */       this.hoursInput.setMaxInput(2);
/* 524 */       this.hoursInput.prompt = "";
/* 525 */       this.minutesInput = new WurmInputField("timer minutes input", null);
/* 526 */       this.minutesInput.setMaxInput(2);
/* 527 */       this.minutesInput.prompt = "";
/* 528 */       this.secondsInput = new WurmInputField("timer seconds input", null);
/* 529 */       this.secondsInput.setMaxInput(2);
/* 530 */       this.secondsInput.prompt = "";
/*     */       
/* 532 */       this.startCheck = new WCheckBox("Start Timer");
/* 533 */       this.startCheck.checked = true;
/*     */       
/* 535 */       WurmGridPanel gridPanel = new WurmGridPanel("Add timer main panel", 1, 5);
/* 536 */       gridPanel.addComponent(getInputField("Name:", this.nameInput), 0, 0);
/* 537 */       gridPanel.addComponent(getInputField("Hours:", this.hoursInput), 0, 1);
/* 538 */       gridPanel.addComponent(getInputField("Minutes:", this.minutesInput), 0, 2);
/* 539 */       gridPanel.addComponent(getInputField("Seconds:", this.secondsInput), 0, 3);
/* 540 */       gridPanel.addComponent(this.startCheck, 0, 4);
/*     */       
/* 542 */       this.confirmButton = new WButton("Add Timer", this);
/*     */       
/* 544 */       WurmBorderPanel p = new WurmBorderPanel("timerinput");
/* 545 */       p.setComponent(gridPanel, 4);
/* 546 */       p.setComponent(this.confirmButton, 2);
/*     */       
/* 548 */       setComponent(p);
/*     */       
/* 550 */       setSize(150, 150);
/*     */     }
/*     */ 
/*     */     
/*     */     private WurmDecorator getInputField(String title, WurmInputField inputField) {
/* 555 */       WurmTextPanel textPanel = new WurmTextPanel(false);
/* 556 */       textPanel.addLine(title);
/*     */       
/* 558 */       WurmBorderPanel p = new WurmBorderPanel("timerinput " + title);
/* 559 */       p.setComponent(textPanel, 3);
/* 560 */       p.setComponent(inputField, 4);
/*     */       
/* 562 */       WurmDecorator inputPanel = new WurmDecorator(p);
/* 563 */       inputPanel.align = 0;
/* 564 */       inputPanel.pack();
/*     */       
/* 566 */       return inputPanel;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public void buttonPressed(WButton button) {}
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public void buttonClicked(WButton button) {
/* 578 */       if (button == this.confirmButton) {
/*     */         
/* 580 */         int hours = 0;
/* 581 */         int minutes = 0;
/* 582 */         int seconds = 0;
/*     */         
/*     */         try {
/* 585 */           if (!this.hoursInput.getText().isEmpty())
/* 586 */             hours = Integer.parseInt(this.hoursInput.getText()); 
/* 587 */           if (!this.minutesInput.getText().isEmpty())
/* 588 */             minutes = Integer.parseInt(this.minutesInput.getText()); 
/* 589 */           if (!this.secondsInput.getText().isEmpty()) {
/* 590 */             seconds = Integer.parseInt(this.secondsInput.getText());
/*     */           }
/* 592 */         } catch (Exception e) {
/*     */           
/* 594 */           System.out.println("Unable to add timer. Invalid input.");
/* 595 */           hud.removeComponent(this);
/*     */           
/*     */           return;
/*     */         } 
/* 599 */         long time = hours * 1000L * 60L * 60L;
/* 600 */         time += minutes * 1000L * 60L;
/* 601 */         time += seconds * 1000L;
/*     */         
/* 603 */         CustomTimerComponent.this.addTimer(this.nameInput.getText(), time, this.startCheck.checked);
/*     */       } 
/*     */       
/* 606 */       hud.removeComponent(this);
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\CustomTimerComponent.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */