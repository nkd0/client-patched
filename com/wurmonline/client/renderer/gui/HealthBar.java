/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.game.PlayerObj;
/*     */ import com.wurmonline.client.game.PlayerTitleChangeListener;
/*     */ import com.wurmonline.client.game.SkillListener;
/*     */ import com.wurmonline.client.game.SkillLogic;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.PickData;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.settings.WindowPosition;
/*     */ import com.wurmonline.client.timing.IFloat;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class HealthBar
/*     */   extends StaticComponent
/*     */   implements WindowSerializer, SkillListener, PlayerTitleChangeListener
/*     */ {
/*     */   private static final float FAITH_LIMIT = 30.0F;
/*     */   protected static final int MAX_SB = 18000;
/*     */   protected PlayerObj player;
/*     */   protected boolean showName = true;
/*     */   protected boolean showSpeed = true;
/*     */   protected boolean showFps = true;
/*     */   protected boolean showSB = true;
/*  28 */   protected final IFloat stamina = new IFloat(0.0F);
/*  29 */   protected final IFloat damage = new IFloat(0.0F);
/*  30 */   protected final IFloat water = new IFloat(0.0F);
/*  31 */   protected final IFloat food = new IFloat(0.0F);
/*  32 */   protected final IFloat nutrition = new IFloat(0.0F);
/*  33 */   protected final IFloat calories = new IFloat(0.0F);
/*  34 */   protected final IFloat carbs = new IFloat(0.0F);
/*  35 */   protected final IFloat fats = new IFloat(0.0F);
/*  36 */   protected final IFloat proteins = new IFloat(0.0F);
/*     */   
/*     */   protected boolean isPriest = false;
/*     */   
/*  40 */   protected float faithValue = 0.0F;
/*  41 */   protected float favorValue = 0.0F;
/*     */ 
/*     */   
/*  44 */   protected String normalTitle = "";
/*  45 */   protected String meditationTitle = "";
/*     */   
/*     */   private HealthBarRenderer renderer;
/*     */   
/*     */   private DragController dragger;
/*     */ 
/*     */   
/*     */   public HealthBar(PlayerObj player) {
/*  53 */     super("Health bar");
/*  54 */     this.player = player;
/*  55 */     player.getSkillSet().addSkillListener(this);
/*  56 */     player.registerPlayerTitleListener(this);
/*     */     
/*  58 */     this.dragger = new DragController(this);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void renderComponent(Queue queue, float alpha) {
/*  64 */     this.renderer.renderComponent(queue, alpha);
/*     */   }
/*     */ 
/*     */   
/*     */   public void createRenderer() {
/*  69 */     if (Options.guiSkins.value() == 1) {
/*     */       
/*  71 */       this.renderer = new HealthBarIronRenderer(this);
/*     */     } else {
/*  73 */       this.renderer = new HealthBarClassicRenderer(this);
/*     */     } 
/*  75 */     this.renderer.init();
/*  76 */     this.renderer.updatePosition();
/*     */   }
/*     */ 
/*     */   
/*     */   public void toggleName() {
/*  81 */     this.showName = !this.showName;
/*  82 */     this.renderer.updatePosition();
/*     */   }
/*     */ 
/*     */   
/*     */   public void toggleSpeed() {
/*  87 */     this.showSpeed = !this.showSpeed;
/*  88 */     this.renderer.updatePosition();
/*     */   }
/*     */ 
/*     */   
/*     */   public void toggleFps() {
/*  93 */     this.showFps = !this.showFps;
/*  94 */     this.renderer.updatePosition();
/*     */   }
/*     */ 
/*     */   
/*     */   public void toggleSB() {
/*  99 */     this.showSB = !this.showSB;
/* 100 */     this.renderer.updatePosition();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean showCCFP() {
/* 105 */     return this.player.usingCCFP();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void gameTick() {
/* 111 */     float s = this.stamina.getValue() * 0.8F + this.player.getStamina() * 0.2F;
/* 112 */     float d = this.damage.getValue() * 0.8F + this.player.getDamage() * 0.2F;
/* 113 */     float w = this.water.getValue() * 0.8F + (1.0F - this.player.getThirst()) * 0.2F;
/* 114 */     float h = this.food.getValue() * 0.8F + (1.0F - this.player.getHunger()) * 0.2F;
/* 115 */     float n = this.nutrition.getValue() * 0.8F + (1.0F - this.player.getNutritionLevel()) * 0.2F;
/* 116 */     float a = this.calories.getValue() * 0.8F + this.player.getCalories() * 0.2F;
/* 117 */     float c = this.carbs.getValue() * 0.8F + this.player.getCarbs() * 0.2F;
/* 118 */     float f = this.fats.getValue() * 0.8F + this.player.getFats() * 0.2F;
/* 119 */     float p = this.proteins.getValue() * 0.8F + this.player.getProteins() * 0.2F;
/*     */     
/* 121 */     this.stamina.setValue(s);
/* 122 */     this.damage.setValue(d);
/* 123 */     this.water.setValue(w);
/* 124 */     this.food.setValue(h);
/* 125 */     this.nutrition.setValue(n);
/* 126 */     this.calories.setValue(a);
/* 127 */     this.carbs.setValue(c);
/* 128 */     this.fats.setValue(f);
/* 129 */     this.proteins.setValue(p);
/*     */   }
/*     */   
/*     */   public void pick(PickData pickData, int xMouse, int yMouse) {
/*     */     String sbString;
/* 134 */     int xM = xMouse - this.x;
/* 135 */     int yM = yMouse - this.y;
/* 136 */     if (xM < 0)
/*     */       return; 
/* 138 */     if (yM < 0)
/*     */       return; 
/* 140 */     if (xM > this.width)
/*     */       return; 
/* 142 */     if (yM > this.height) {
/*     */       return;
/*     */     }
/* 145 */     pickData.addText(this.player.getPlayerName() + (this.normalTitle.isEmpty() ? "" : (" [" + this.normalTitle + "]")));
/* 146 */     if (!this.meditationTitle.isEmpty())
/* 147 */       pickData.addText(this.meditationTitle); 
/* 148 */     pickData.addText("Stamina: " + (int)(this.player.getStamina() * 100.0F) + "%, Health: " + (int)(100.0F - this.player.getDamage() * 100.0F) + "%");
/* 149 */     pickData.addText("Water: " + (int)(100.0F - this.player.getThirst() * 100.0F) + "%, Food: " + (int)(100.0F - this.player.getHunger() * 100.0F) + "%, Nutrition: " + (int)(this.player.getNutritionLevel() * 100.0F) + "%");
/* 150 */     if (this.player.usingCCFP())
/*     */     {
/* 152 */       pickData.addText("Calories: " + (int)(this.player.getCalories() * 100.0F) + "%, Carbs: " + (int)(this.player.getCarbs() * 100.0F) + "%, Fats: " + 
/* 153 */           (int)(this.player.getFats() * 100.0F) + "%, Proteins: " + (int)(this.player.getProteins() * 100.0F) + "%");
/*     */     }
/*     */     
/* 156 */     int secs = this.player.getSleepBonusSecondsLeft();
/*     */     
/* 158 */     if (secs <= 0) {
/* 159 */       sbString = "none";
/*     */     } else {
/*     */       
/* 162 */       int hrs = secs / 3600;
/* 163 */       secs %= 3600;
/* 164 */       int mins = secs / 60;
/* 165 */       secs %= 60;
/* 166 */       sbString = ((hrs > 0) ? (hrs + " hours ") : "") + mins + " minutes " + secs + " seconds";
/*     */     } 
/*     */     
/* 169 */     pickData.addText("Sleep bonus(" + (this.player.isSleepBonusActive() ? "ACTIVE" : "frozen") + "): " + sbString);
/*     */     
/* 171 */     pickData.addText("Favor: " + String.format("%3.2f/%3.2f", new Object[] { Float.valueOf(this.favorValue), Float.valueOf(this.faithValue) }));
/*     */   }
/*     */ 
/*     */   
/*     */   public WindowPosition createPositionHints() {
/* 176 */     int flags = 0;
/* 177 */     if (this.showName) flags |= 0x1; 
/* 178 */     if (this.showFps) flags |= 0x2; 
/* 179 */     if (this.dragger.isDisabled()) flags |= 0x4; 
/* 180 */     if (!hud.isComponentEnabled(this)) flags |= 0x8; 
/* 181 */     if (this.showSpeed) flags |= 0x10; 
/* 182 */     if (this.showSB) flags |= 0x20; 
/* 183 */     return new WindowPosition(this.x, this.y, flags);
/*     */   }
/*     */ 
/*     */   
/*     */   public void restorePositionHints(WindowPosition pos) {
/* 188 */     this.showName = ((pos.flags & 0x1) > 0);
/* 189 */     this.showFps = ((pos.flags & 0x2) > 0);
/* 190 */     this.dragger.setDisabled(((pos.flags & 0x4) > 0));
/* 191 */     boolean isHidden = ((pos.flags & 0x8) > 0);
/* 192 */     this.showSpeed = ((pos.flags & 0x10) > 0);
/* 193 */     this.showSB = ((pos.flags & 0x20) > 0);
/* 194 */     this.x = pos.x;
/* 195 */     this.y = pos.y;
/*     */     
/* 197 */     this.renderer.updatePosition();
/*     */     
/* 199 */     hud.toggleComponent(this, !isHidden);
/*     */   }
/*     */ 
/*     */   
/*     */   public void refreshPosition() {
/* 204 */     this.renderer.updatePosition();
/*     */   }
/*     */ 
/*     */   
/*     */   public void skillGained(SkillLogic skill) {
/* 209 */     if (skill.getName().equalsIgnoreCase("faith"))
/* 210 */       setFaith(skill.getValue()); 
/* 211 */     if (skill.getName().equalsIgnoreCase("favor")) {
/* 212 */       setFavor(skill.getValue());
/*     */     }
/*     */   }
/*     */   
/*     */   public void skillUpdated(SkillLogic skill) {
/* 217 */     if (skill.getName().equalsIgnoreCase("faith"))
/* 218 */       setFaith(skill.getValue()); 
/* 219 */     if (skill.getName().equalsIgnoreCase("favor")) {
/* 220 */       setFavor(skill.getValue());
/*     */     }
/*     */   }
/*     */   
/*     */   public void skillsCleared() {
/* 225 */     setFaith(0.0F);
/* 226 */     setFavor(0.0F);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void playerNormalTitleChanged(String newTitle) {
/* 232 */     this.normalTitle = newTitle;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void playerMeditationTitleChanged(String newTitle) {
/* 238 */     this.meditationTitle = newTitle;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getNormalTitle() {
/* 243 */     return this.normalTitle;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getMeditationTitle() {
/* 248 */     return this.meditationTitle;
/*     */   }
/*     */ 
/*     */   
/*     */   private void setFavor(float newValue) {
/* 253 */     this.favorValue = newValue;
/*     */   }
/*     */ 
/*     */   
/*     */   private void setFaith(float newValue) {
/* 258 */     this.faithValue = newValue;
/* 259 */     boolean wasPriest = this.isPriest;
/* 260 */     this.isPriest = (this.faithValue > 30.0F);
/* 261 */     if (wasPriest != this.isPriest) {
/* 262 */       this.renderer.updatePosition();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected void leftPressed(int xMouse, int yMouse, int clickCount) {
/* 268 */     if (clickCount == 2) {
/*     */       
/* 270 */       hud.togglePaperdollInventoryVisible();
/*     */     }
/*     */     else {
/*     */       
/* 274 */       this.dragger.leftPressed(xMouse, yMouse, clickCount);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void mouseDragged(int xMouse, int yMouse) {
/* 281 */     this.dragger.mouseDragged(xMouse, yMouse);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void leftReleased(int xMouse, int yMouse) {
/* 287 */     this.dragger.leftReleased(xMouse, yMouse);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void rightPressed(int xMouse, int yMouse, int clickCount) {
/* 293 */     WurmPopup popup = new WurmPopup("healthBarMenu", "Options", xMouse, yMouse);
/*     */     
/* 295 */     popup.addSeparator();
/*     */     
/* 297 */     this.dragger.addContextMenuEntry(popup);
/*     */     
/* 299 */     popup.getClass(); popup.addButton(new WurmPopup.WPopupLiveButton(popup, "Toggle name display", null)
/*     */         {
/*     */           
/*     */           protected void handleLeftClick()
/*     */           {
/* 304 */             HealthBar.this.toggleName();
/*     */           }
/*     */         });
/*     */     
/* 308 */     popup.getClass(); popup.addButton(new WurmPopup.WPopupLiveButton(popup, "Toggle FPS", null)
/*     */         {
/*     */           
/*     */           protected void handleLeftClick()
/*     */           {
/* 313 */             HealthBar.this.toggleFps();
/*     */           }
/*     */         });
/*     */     
/* 317 */     popup.getClass(); popup.addButton(new WurmPopup.WPopupLiveButton(popup, "Toggle SB", null)
/*     */         {
/*     */           
/*     */           protected void handleLeftClick()
/*     */           {
/* 322 */             HealthBar.this.toggleSB();
/*     */           }
/*     */         });
/*     */     
/* 326 */     popup.getClass(); popup.addButton(new WurmPopup.WPopupLiveButton(popup, "Toggle Speed", null)
/*     */         {
/*     */           
/*     */           protected void handleLeftClick()
/*     */           {
/* 331 */             HealthBar.this.toggleSpeed();
/*     */           }
/*     */         });
/*     */     
/* 335 */     hud.showPopupComponent(popup);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\HealthBar.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */