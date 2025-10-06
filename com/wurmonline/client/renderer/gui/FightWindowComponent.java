/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.GameCrashedException;
/*     */ import com.wurmonline.client.renderer.PickData;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.gui.text.TextFont;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ import com.wurmonline.client.settings.WindowPosition;
/*     */ import com.wurmonline.shared.constants.FightConstants;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class FightWindowComponent
/*     */   extends StaticComponent
/*     */   implements WindowSerializer, FightConstants
/*     */ {
/*     */   private static final String RESOURCE_ATTACK_UP = "img.texture.gui.fight.pointer0";
/*     */   private static final String RESOURCE_ATTACK_UPPER_RIGHT = "img.texture.gui.fight.pointer1";
/*     */   private static final String RESOURCE_ATTACK_RIGHT = "img.texture.gui.fight.pointer2";
/*     */   private static final String RESOURCE_ATTACK_LOWER_RIGHT = "img.texture.gui.fight.pointer3";
/*     */   private static final String RESOURCE_ATTACK_LOW = "img.texture.gui.fight.pointer4";
/*     */   private static final String RESOURCE_ATTACK_LOWER_LEFT = "img.texture.gui.fight.pointer5";
/*     */   private static final String RESOURCE_ATTACK_LEFT = "img.texture.gui.fight.pointer6";
/*     */   private static final String RESOURCE_ATTACK_UPPER_LEFT = "img.texture.gui.fight.pointer7";
/*     */   private static final String RESOURCE_ATTACK_CENTER = "img.texture.gui.fight.pointer8";
/*     */   private static final String RESOURCE_FIGHT_AGGRESSIVE = "img.texture.gui.fight.hithard";
/*     */   private static final String RESOURCE_FIGHT_NORMAL = "img.texture.gui.fight.hitnormal";
/*     */   private static final String RESOURCE_FIGHT_DEFENSIVE = "img.texture.gui.fight.hitfast";
/*     */   private static final String RESOURCE_DEFEND_UP = "img.texture.gui.fight.defendhigh";
/*     */   private static final String RESOURCE_DEFEND_RIGHT = "img.texture.gui.fight.defendright";
/*     */   private static final String RESOURCE_DEFEND_DOWN = "img.texture.gui.fight.defendlow";
/*     */   private static final String RESOURCE_DEFEND_LEFT = "img.texture.gui.fight.defendleft";
/*     */   private static final String RESOURCE_ACTION_SPECIAL_1 = "img.texture.gui.fight.move1";
/*     */   private static final String RESOURCE_ACTION_SPECIAL_2 = "img.texture.gui.fight.move2";
/*     */   private static final String RESOURCE_ACTION_SPECIAL_3 = "img.texture.gui.fight.move3";
/*     */   private static final String RESOURCE_ACTION_SPECIAL_4 = "img.texture.gui.fight.move4";
/*     */   private static final String RESOURCE_ACTION_SPECIAL_5 = "img.texture.gui.fight.move5";
/*     */   private static final String RESOURCE_ACTION_FOCUS = "img.texture.gui.fight.focus";
/*     */   private static final String RESOURCE_ACTION_SHIELD_BASH = "img.texture.gui.fight.shieldbash";
/*     */   private static final String RESOURCE_TOGGLE_RANGED = "img.texture.gui.fight.throw";
/*     */   static final int L_BORDER = 12;
/*     */   static final int T_BORDER = 13;
/*     */   static final int B_BORDER = 16;
/*     */   static final int R_BORDER = 16;
/*  93 */   private final int TEXT_HEIGHT = this.text.getHeight();
/*     */   
/*     */   private int ICON_SIZE;
/*     */   
/*     */   private int PADDED_ICON_SIZE;
/*     */   
/*     */   private static final int ICON_SPACING = 5;
/*     */   
/*     */   private int FIXED_WIDTH;
/*     */   
/*     */   private int FIXED_HEIGHT;
/*     */   
/* 105 */   private final List<StaticComponent> basicComponents = new ArrayList<>();
/*     */   
/* 107 */   private final List<StaticComponent> advancedComponents = new ArrayList<>();
/*     */   
/*     */   private boolean smallSize;
/*     */   
/* 111 */   private int spacing = 0;
/*     */   
/*     */   private boolean inverted;
/*     */   
/*     */   private boolean fighting;
/*     */   
/*     */   private boolean stunned;
/*     */   
/*     */   private final AttackButtonComponent fightAgressive;
/*     */   
/*     */   private final AttackButtonComponent fightDefensive;
/*     */   
/*     */   private final AttackButtonComponent fightNormal;
/*     */   
/*     */   public final AttackButtonRangedComponent toggleRanged;
/*     */   
/*     */   private final FocusButtonComponent focusB;
/*     */   
/*     */   private final AttackButtonComponent shieldBash;
/*     */   
/*     */   private final AttackButtonStanceComponent[] combatStances;
/*     */   
/*     */   private final AttackButtonComponent[] specialMoves;
/*     */   
/*     */   private int specialMovesEnabled;
/*     */   
/*     */   private final DistMeterComponent distanceMeter;
/*     */   
/*     */   private final FootingIndicatorComponent balanceMeter;
/*     */   private final DragController dragger;
/*     */   
/*     */   protected static class FocusButtonComponent
/*     */     extends AttackButtonComponent
/*     */   {
/* 145 */     private int focusLevel = 0;
/*     */     
/* 147 */     private String focusLevelMessage = "";
/*     */ 
/*     */     
/*     */     FocusButtonComponent(String resourceName, String commandName, short command) {
/* 151 */       super(resourceName, commandName, command);
/*     */     }
/*     */ 
/*     */     
/*     */     public void setFocusLevel(byte fl, String msg) {
/* 156 */       if (fl != this.focusLevel)
/*     */       {
/*     */         
/* 159 */         WurmComponent.hud.textMessage(":Combat", 1.0F, 1.0F, 1.0F, msg);
/*     */       }
/* 161 */       this.focusLevel = fl;
/* 162 */       this.focusLevelMessage = msg;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public void pick(PickData pickData, int xMouse, int yMouse) {
/* 168 */       pickData.addText("Focus");
/* 169 */       pickData.addText(this.focusLevelMessage);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public FightWindowComponent() {
/* 176 */     super("Fight window", 0, 0, 1, 1);
/* 177 */     this.text = TextFont.getFixedSizeText();
/* 178 */     this.dragger = new DragController(this);
/*     */     
/* 180 */     this.fightAgressive = new AttackButtonComponent("img.texture.gui.fight.hithard", "Aggressive", (short)157);
/* 181 */     this.fightNormal = new AttackButtonComponent("img.texture.gui.fight.hitnormal", "Normal", (short)158);
/* 182 */     this.fightDefensive = new AttackButtonComponent("img.texture.gui.fight.hitfast", "Defensive", (short)159);
/* 183 */     this.toggleRanged = new AttackButtonRangedComponent("img.texture.gui.fight.throw", "Ranged", (short)342);
/*     */     
/* 185 */     addBasicComponent(this.fightAgressive);
/* 186 */     addBasicComponent(this.fightDefensive);
/* 187 */     addBasicComponent(this.fightNormal);
/* 188 */     addBasicComponent(this.toggleRanged);
/*     */     
/* 190 */     this.combatStances = new AttackButtonStanceComponent[15];
/* 191 */     this.combatStances[6] = new AttackButtonStanceComponent("img.texture.gui.fight.pointer7", "Attack high left", (short)288);
/*     */     
/* 193 */     this.combatStances[7] = new AttackButtonStanceComponent("img.texture.gui.fight.pointer0", "Attack high", (short)300);
/* 194 */     this.combatStances[1] = new AttackButtonStanceComponent("img.texture.gui.fight.pointer1", "Attack high right", (short)306);
/*     */     
/* 196 */     this.combatStances[5] = new AttackButtonStanceComponent("img.texture.gui.fight.pointer6", "Attack left", (short)291);
/* 197 */     this.combatStances[0] = new AttackButtonStanceComponent("img.texture.gui.fight.pointer8", "Attack center", (short)303);
/*     */     
/* 199 */     this.combatStances[2] = new AttackButtonStanceComponent("img.texture.gui.fight.pointer2", "Attack right", (short)309);
/* 200 */     this.combatStances[4] = new AttackButtonStanceComponent("img.texture.gui.fight.pointer5", "Attack low left", (short)294);
/*     */     
/* 202 */     this.combatStances[10] = new AttackButtonStanceComponent("img.texture.gui.fight.pointer4", "Attack low", (short)297);
/* 203 */     this.combatStances[3] = new AttackButtonStanceComponent("img.texture.gui.fight.pointer3", "Attack low right", (short)312);
/*     */     
/* 205 */     this.combatStances[14] = new AttackButtonStanceComponent("img.texture.gui.fight.defendleft", "Defend left", (short)315);
/* 206 */     this.combatStances[12] = new AttackButtonStanceComponent("img.texture.gui.fight.defendhigh", "Defend high", (short)314);
/* 207 */     this.combatStances[11] = new AttackButtonStanceComponent("img.texture.gui.fight.defendlow", "Defend low", (short)316);
/* 208 */     this.combatStances[13] = new AttackButtonStanceComponent("img.texture.gui.fight.defendright", "Defend right", (short)317);
/*     */     
/* 210 */     for (AttackButtonComponent comp : this.combatStances) {
/*     */       
/* 212 */       if (comp != null)
/*     */       {
/* 214 */         addAdvancedComponent(comp);
/*     */       }
/*     */     } 
/*     */     
/* 218 */     this.focusB = new FocusButtonComponent("img.texture.gui.fight.focus", "Focus", (short)340);
/* 219 */     this.shieldBash = new AttackButtonComponent("img.texture.gui.fight.shieldbash", "Shieldbash", (short)105);
/* 220 */     this.balanceMeter = new FootingIndicatorComponent();
/* 221 */     this.distanceMeter = new DistMeterComponent();
/*     */     
/* 223 */     addAdvancedComponent(this.focusB);
/*     */ 
/*     */     
/* 226 */     addAdvancedComponent(this.distanceMeter);
/* 227 */     addAdvancedComponent(this.balanceMeter);
/*     */     
/* 229 */     this.specialMoves = new AttackButtonComponent[5];
/* 230 */     this.specialMoves[0] = new AttackButtonComponent("img.texture.gui.fight.move1", "Unavailable", (short)-1);
/* 231 */     this.specialMoves[1] = new AttackButtonComponent("img.texture.gui.fight.move2", "Unavailable", (short)-1);
/* 232 */     this.specialMoves[2] = new AttackButtonComponent("img.texture.gui.fight.move3", "Unavailable", (short)-1);
/* 233 */     this.specialMoves[3] = new AttackButtonComponent("img.texture.gui.fight.move4", "Unavailable", (short)-1);
/* 234 */     this.specialMoves[4] = new AttackButtonComponent("img.texture.gui.fight.move5", "Unavailable", (short)-1);
/*     */ 
/*     */ 
/*     */     
/* 238 */     setHitMode(0);
/*     */     
/* 240 */     resize();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void layout() {
/* 246 */     int yy = this.y + 13;
/*     */     
/* 248 */     if (!this.inverted) {
/*     */ 
/*     */       
/* 251 */       yy += this.TEXT_HEIGHT;
/*     */       
/* 253 */       this.fightAgressive.setLocation(this.x + 12 + this.PADDED_ICON_SIZE * 0, yy, this.ICON_SIZE, this.ICON_SIZE);
/* 254 */       this.fightDefensive.setLocation(this.x + 12 + this.PADDED_ICON_SIZE * 1, yy, this.ICON_SIZE, this.ICON_SIZE);
/* 255 */       this.fightNormal.setLocation(this.x + 12 + this.PADDED_ICON_SIZE * 2, yy, this.ICON_SIZE, this.ICON_SIZE);
/* 256 */       this.toggleRanged.setLocation(this.x + 12 + this.PADDED_ICON_SIZE * 3, yy, this.ICON_SIZE, this.ICON_SIZE);
/* 257 */       yy += this.ICON_SIZE;
/*     */     } 
/*     */     
/* 260 */     if (this.fighting) {
/*     */       
/* 262 */       if (!this.inverted) {
/* 263 */         yy += this.spacing;
/*     */       }
/* 265 */       this.combatStances[14].setLocation(this.x + 12 + this.PADDED_ICON_SIZE * 0, yy, this.ICON_SIZE, this.ICON_SIZE);
/* 266 */       this.combatStances[12].setLocation(this.x + 12 + this.PADDED_ICON_SIZE * 1, yy, this.ICON_SIZE, this.ICON_SIZE);
/* 267 */       this.combatStances[11].setLocation(this.x + 12 + this.PADDED_ICON_SIZE * 2, yy, this.ICON_SIZE, this.ICON_SIZE);
/* 268 */       this.combatStances[13].setLocation(this.x + 12 + this.PADDED_ICON_SIZE * 3, yy, this.ICON_SIZE, this.ICON_SIZE);
/* 269 */       yy += this.PADDED_ICON_SIZE;
/*     */       
/* 271 */       this.combatStances[6].setLocation(this.x + 12 + this.PADDED_ICON_SIZE * 0, yy, this.ICON_SIZE, this.ICON_SIZE);
/* 272 */       this.combatStances[7].setLocation(this.x + 12 + this.PADDED_ICON_SIZE * 1, yy, this.ICON_SIZE, this.ICON_SIZE);
/* 273 */       this.combatStances[1].setLocation(this.x + 12 + this.PADDED_ICON_SIZE * 2, yy, this.ICON_SIZE, this.ICON_SIZE);
/* 274 */       this.specialMoves[0].setLocation(this.x + 12 + this.PADDED_ICON_SIZE * 3, yy, this.ICON_SIZE, this.ICON_SIZE);
/* 275 */       yy += this.PADDED_ICON_SIZE;
/*     */       
/* 277 */       this.combatStances[5].setLocation(this.x + 12 + this.PADDED_ICON_SIZE * 0, yy, this.ICON_SIZE, this.ICON_SIZE);
/* 278 */       this.combatStances[0].setLocation(this.x + 12 + this.PADDED_ICON_SIZE * 1, yy, this.ICON_SIZE, this.ICON_SIZE);
/* 279 */       this.combatStances[2].setLocation(this.x + 12 + this.PADDED_ICON_SIZE * 2, yy, this.ICON_SIZE, this.ICON_SIZE);
/* 280 */       this.specialMoves[1].setLocation(this.x + 12 + this.PADDED_ICON_SIZE * 3, yy, this.ICON_SIZE, this.ICON_SIZE);
/* 281 */       yy += this.PADDED_ICON_SIZE;
/*     */       
/* 283 */       this.combatStances[4].setLocation(this.x + 12 + this.PADDED_ICON_SIZE * 0, yy, this.ICON_SIZE, this.ICON_SIZE);
/* 284 */       this.combatStances[10].setLocation(this.x + 12 + this.PADDED_ICON_SIZE * 1, yy, this.ICON_SIZE, this.ICON_SIZE);
/* 285 */       this.combatStances[3].setLocation(this.x + 12 + this.PADDED_ICON_SIZE * 2, yy, this.ICON_SIZE, this.ICON_SIZE);
/* 286 */       this.specialMoves[2].setLocation(this.x + 12 + this.PADDED_ICON_SIZE * 3, yy, this.ICON_SIZE, this.ICON_SIZE);
/* 287 */       yy += this.PADDED_ICON_SIZE;
/*     */       
/* 289 */       this.focusB.setLocation(this.x + 12 + this.PADDED_ICON_SIZE * 0, yy, this.ICON_SIZE, this.ICON_SIZE);
/* 290 */       this.shieldBash.setLocation(this.x + 12 + this.PADDED_ICON_SIZE * 1, yy, this.ICON_SIZE, this.ICON_SIZE);
/* 291 */       this.balanceMeter.setLocation(this.x + 12 + this.PADDED_ICON_SIZE * 2, yy, this.ICON_SIZE, this.ICON_SIZE);
/* 292 */       this.specialMoves[3].setLocation(this.x + 12 + this.PADDED_ICON_SIZE * 3, yy, this.ICON_SIZE, this.ICON_SIZE);
/* 293 */       yy += this.PADDED_ICON_SIZE;
/*     */       
/* 295 */       this.specialMoves[4].setLocation(this.x + 12 + this.PADDED_ICON_SIZE * 3, yy, this.ICON_SIZE, this.ICON_SIZE);
/* 296 */       yy += this.PADDED_ICON_SIZE;
/*     */       
/* 298 */       this.distanceMeter.setLocation(this.x + 12 + 3 * this.spacing / 2, yy, this.ICON_SIZE * 4, this.ICON_SIZE);
/* 299 */       yy += this.ICON_SIZE;
/*     */       
/* 301 */       if (this.inverted) {
/* 302 */         yy += this.spacing;
/*     */       }
/*     */     } 
/* 305 */     if (this.inverted) {
/*     */       
/* 307 */       this.fightAgressive.setLocation(this.x + 12 + this.PADDED_ICON_SIZE * 0, yy, this.ICON_SIZE, this.ICON_SIZE);
/* 308 */       this.fightDefensive.setLocation(this.x + 12 + this.PADDED_ICON_SIZE * 1, yy, this.ICON_SIZE, this.ICON_SIZE);
/* 309 */       this.fightNormal.setLocation(this.x + 12 + this.PADDED_ICON_SIZE * 2, yy, this.ICON_SIZE, this.ICON_SIZE);
/* 310 */       this.toggleRanged.setLocation(this.x + 12 + this.PADDED_ICON_SIZE * 3, yy, this.ICON_SIZE, this.ICON_SIZE);
/* 311 */       yy += this.ICON_SIZE;
/*     */ 
/*     */       
/* 314 */       yy += this.TEXT_HEIGHT;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void renderComponent(Queue queue, float frac) {
/* 322 */     drawTexTilingH(queue, (Texture)panelTextureTilingH, this.r, this.g, this.b, 1.0F, this.x + 12, this.y, this.width - 12 - 16, 13, 128, 13);
/* 323 */     drawTexTilingH(queue, (Texture)panelTextureTilingH, this.r, this.g, this.b, 1.0F, this.x + 12, this.y + this.height - 16, this.width - 12 - 16, 16, 141, 16);
/*     */ 
/*     */     
/* 326 */     drawTexTilingV(queue, (Texture)panelTextureTilingV, this.r, this.g, this.b, 1.0F, this.x, this.y + 13, 12, this.height - 13 - 16, 32, 12);
/* 327 */     drawTexTilingV(queue, (Texture)panelTextureTilingV, this.r, this.g, this.b, 1.0F, this.x + this.width - 16, this.y + 13, 16, this.height - 13 - 16, 44, 16);
/*     */ 
/*     */     
/* 330 */     drawTexture(queue, (Texture)panelTexture, this.r, this.g, this.b, 1.0F, this.x, this.y, 12, 13, 4, 19, 12, 13);
/* 331 */     drawTexture(queue, (Texture)panelTexture, this.r, this.g, this.b, 1.0F, this.x + this.width - 16, this.y, 16, 13, 16, 19, 16, 13);
/*     */     
/* 333 */     drawTexture(queue, (Texture)panelTexture, this.r, this.g, this.b, 1.0F, this.x, this.y + this.height - 16, 12, 16, 4, 32, 12, 16);
/* 334 */     drawTexture(queue, (Texture)panelTexture, this.r, this.g, this.b, 1.0F, this.x + this.width - 16, this.y + this.height - 16, 16, 16, 16, 32, 16, 16);
/*     */ 
/*     */     
/* 337 */     int wBg = this.width - 12 - 16;
/* 338 */     int hBg = this.height - 13 - 16;
/* 339 */     float u = wBg / 64.0F;
/* 340 */     float v = hBg / 64.0F;
/* 341 */     Renderer.texturedQuadAlphaBlend(queue, (Texture)backgroundTexture2, this.r, this.g, this.b, 1.0F, (this.x + 12), (this.y + 13), wBg, hBg, 0.0F, 0.0F, u, v);
/*     */     
/* 343 */     if (!this.inverted) {
/*     */       
/* 345 */       this.text.moveTo(this.x + 12 + 4, this.y + 13 + this.text.getHeight());
/* 346 */       this.text.paint(queue, this.stunned ? "Stunned" : "Fight options");
/*     */     } 
/*     */     
/* 349 */     if (!this.stunned) {
/*     */       
/* 351 */       for (StaticComponent component : this.basicComponents)
/*     */       {
/* 353 */         component.render(queue, frac);
/*     */       }
/* 355 */       if (this.fighting)
/*     */       {
/* 357 */         for (StaticComponent component : this.advancedComponents)
/*     */         {
/* 359 */           component.render(queue, frac);
/*     */         }
/*     */       }
/*     */     } 
/*     */     
/* 364 */     if (this.inverted) {
/*     */       
/* 366 */       this.text.moveTo(this.x + 12 + 4, this.y + this.height - 16);
/* 367 */       this.text.paint(queue, this.stunned ? "Stunned" : "Fight options");
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void triggerMove(int move) {
/* 373 */     if (move < 0 || move > this.specialMoves.length) {
/*     */       
/* 375 */       GameCrashedException.warn("WARNING: Invalid special move <" + move + "> triggered.");
/*     */       
/*     */       return;
/*     */     } 
/* 379 */     if (move > this.specialMovesEnabled) {
/*     */       
/* 381 */       System.out.println("Special move not available.");
/*     */       
/*     */       return;
/*     */     } 
/* 385 */     this.specialMoves[move].sendCommand();
/*     */   }
/*     */ 
/*     */   
/*     */   public void addMove(short command, String moveName) {
/* 390 */     if (command == -1) {
/*     */       
/* 392 */       for (AttackButtonComponent attackButtonComponent : this.specialMoves)
/*     */       {
/* 394 */         removeAdvancedComponent(attackButtonComponent);
/*     */       }
/*     */       
/* 397 */       this.specialMovesEnabled = 0;
/*     */       
/*     */       return;
/*     */     } 
/* 401 */     if (this.specialMovesEnabled == this.specialMoves.length) {
/*     */       
/* 403 */       GameCrashedException.warn("WARNING: Special move overflow.");
/*     */       
/*     */       return;
/*     */     } 
/* 407 */     AttackButtonComponent comp = this.specialMoves[this.specialMovesEnabled];
/* 408 */     comp.setBinding(command, moveName);
/* 409 */     comp.setSize(this.smallSize);
/* 410 */     addAdvancedComponent(comp);
/* 411 */     this.specialMovesEnabled++;
/*     */   }
/*     */ 
/*     */   
/*     */   public void toggleShield(boolean visible) {
/* 416 */     removeAdvancedComponent(this.shieldBash);
/*     */     
/* 418 */     if (visible) {
/*     */       
/* 420 */       addAdvancedComponent(this.shieldBash);
/* 421 */       layout();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void setOptions(byte[] options) {
/* 427 */     for (AttackButtonStanceComponent comp : this.combatStances) {
/*     */       
/* 429 */       if (comp != null)
/*     */       {
/* 431 */         comp.updateDifficulty(options);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void setHitMode(int mode) {
/* 438 */     this.fightNormal.hidden = (mode == 0);
/* 439 */     this.fightDefensive.hidden = (mode == 2);
/* 440 */     this.fightAgressive.hidden = (mode == 1);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void reconnected() {
/* 446 */     this.specialMovesEnabled = 0;
/* 447 */     this.fighting = false;
/* 448 */     this.stunned = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void updatePosition(float distance, float footing, byte playerStance) {
/* 453 */     this.distanceMeter.dist = distance;
/* 454 */     this.balanceMeter.footing = footing;
/*     */     
/* 456 */     for (int i = 0; i < this.combatStances.length; i++) {
/*     */       
/* 458 */       if (this.combatStances[i] != null)
/*     */       {
/* 460 */         this.combatStances[i].setCurrent((i == playerStance));
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void setLocation(int newX, int newY, int newWidth, int newHeight) {
/* 468 */     if (newX + this.FIXED_WIDTH > SCREEN_WIDTH)
/* 469 */       newX = SCREEN_WIDTH - this.FIXED_WIDTH; 
/* 470 */     if (newY + this.FIXED_HEIGHT > SCREEN_HEIGHT)
/* 471 */       newY = SCREEN_HEIGHT - this.FIXED_HEIGHT; 
/* 472 */     if (newX < 0)
/* 473 */       newX = 0; 
/* 474 */     if (newY < 0) {
/* 475 */       newY = 0;
/*     */     }
/* 477 */     super.setLocation(newX, newY, this.FIXED_WIDTH, this.FIXED_HEIGHT);
/*     */     
/* 479 */     layout();
/*     */   }
/*     */ 
/*     */   
/*     */   private final void resize() {
/* 484 */     this.ICON_SIZE = this.smallSize ? 20 : 32;
/* 485 */     this.PADDED_ICON_SIZE = this.ICON_SIZE + this.spacing;
/* 486 */     this.FIXED_WIDTH = 4 * this.PADDED_ICON_SIZE - this.spacing + 12 + 16;
/* 487 */     int rows = this.fighting ? 8 : 1;
/* 488 */     this.FIXED_HEIGHT = this.TEXT_HEIGHT + this.PADDED_ICON_SIZE * rows - this.spacing + 13 + 16 + 3;
/*     */ 
/*     */     
/* 491 */     if (this.inverted)
/*     */     {
/* 493 */       this.y += this.height - this.FIXED_HEIGHT;
/*     */     }
/*     */ 
/*     */     
/* 497 */     setLocation(this.x, this.y, 0, 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public final void toggleSize() {
/* 502 */     this.smallSize = !this.smallSize;
/*     */     
/* 504 */     toggleComponentSizes();
/*     */     
/* 506 */     resize();
/*     */   }
/*     */ 
/*     */   
/*     */   public final void toggleSpacing() {
/* 511 */     this.spacing = (this.spacing > 0) ? 0 : 5;
/* 512 */     resize();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private final void toggleComponentSizes() {
/* 520 */     for (StaticComponent component : this.basicComponents)
/*     */     {
/* 522 */       component.setSize(this.smallSize);
/*     */     }
/*     */     
/* 525 */     for (StaticComponent component : this.advancedComponents)
/*     */     {
/* 527 */       component.setSize(this.smallSize);
/*     */     }
/*     */ 
/*     */     
/* 531 */     this.shieldBash.setSize(this.smallSize);
/*     */   }
/*     */ 
/*     */   
/*     */   public final void toggleInverted() {
/* 536 */     this.inverted = !this.inverted;
/*     */     
/* 538 */     layout();
/*     */   }
/*     */ 
/*     */   
/*     */   public final void toggleFighting(boolean isFighting) {
/* 543 */     this.fighting = isFighting;
/* 544 */     resize();
/*     */   }
/*     */ 
/*     */   
/*     */   public final boolean getFighting() {
/* 549 */     return this.fighting;
/*     */   }
/*     */ 
/*     */   
/*     */   public final void toggleStunned(boolean _stunned) {
/* 554 */     this.stunned = _stunned;
/* 555 */     if (this.stunned) {
/*     */       
/* 557 */       setColor(0.8F, 0.2F, 0.2F);
/*     */     }
/*     */     else {
/*     */       
/* 561 */       setColor(1.0F, 1.0F, 1.0F);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void leftPressed(int xMouse, int yMouse, int clickCount) {
/* 568 */     this.dragger.leftPressed(xMouse, yMouse, clickCount);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void mouseDragged(int xMouse, int yMouse) {
/* 574 */     this.dragger.mouseDragged(xMouse, yMouse);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void leftReleased(int xMouse, int yMouse) {
/* 580 */     this.dragger.leftReleased(xMouse, yMouse);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void rightPressed(int xMouse, int yMouse, int clickCount) {
/* 586 */     WurmPopup popup = new WurmPopup("fight_menu", "Options", xMouse, yMouse);
/*     */     
/* 588 */     popup.addSeparator();
/*     */     
/* 590 */     this.dragger.addContextMenuEntry(popup);
/*     */     
/* 592 */     popup.getClass(); popup.addButton(new WurmPopup.WPopupLiveButton(popup, "Toggle size", null)
/*     */         {
/*     */           
/*     */           protected void handleLeftClick()
/*     */           {
/* 597 */             FightWindowComponent.this.toggleSize();
/*     */           }
/*     */         });
/*     */     
/* 601 */     popup.getClass(); popup.addButton(new WurmPopup.WPopupLiveButton(popup, "Toggle spacing", null)
/*     */         {
/*     */           
/*     */           protected void handleLeftClick()
/*     */           {
/* 606 */             FightWindowComponent.this.toggleSpacing();
/*     */           }
/*     */         });
/*     */     
/* 610 */     popup.getClass(); popup.addButton(new WurmPopup.WPopupLiveButton(popup, "Toggle anchor", null)
/*     */         {
/*     */           
/*     */           protected void handleLeftClick()
/*     */           {
/* 615 */             FightWindowComponent.this.toggleInverted();
/*     */           }
/*     */         });
/*     */     
/* 619 */     hud.showPopupComponent(popup);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void gameTick() {
/* 625 */     for (StaticComponent component : this.basicComponents)
/*     */     {
/* 627 */       component.gameTick();
/*     */     }
/* 629 */     for (StaticComponent component : this.advancedComponents)
/*     */     {
/* 631 */       component.gameTick();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public final void addBasicComponent(AttackButtonComponent component) {
/* 637 */     component.parent = this;
/* 638 */     this.basicComponents.add(component);
/*     */   }
/*     */ 
/*     */   
/*     */   public final void addAdvancedComponent(StaticComponent component) {
/* 643 */     component.parent = this;
/* 644 */     this.advancedComponents.add(component);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final StaticComponent getComponentAt(int xMouse, int yMouse) {
/* 651 */     if (!this.stunned) {
/*     */       
/* 653 */       for (StaticComponent component : this.basicComponents) {
/*     */         
/* 655 */         StaticComponent res = component.getComponentAt(xMouse, yMouse);
/* 656 */         if (res != null)
/* 657 */           return res; 
/*     */       } 
/* 659 */       if (this.fighting)
/*     */       {
/* 661 */         for (StaticComponent component : this.advancedComponents) {
/*     */           
/* 663 */           StaticComponent res = component.getComponentAt(xMouse, yMouse);
/* 664 */           if (res != null) {
/* 665 */             return res;
/*     */           }
/*     */         } 
/*     */       }
/*     */     } 
/* 670 */     return super.getComponentAt(xMouse, yMouse);
/*     */   }
/*     */ 
/*     */   
/*     */   public final void removeAdvancedComponent(AttackButtonComponent component) {
/* 675 */     component.parent = null;
/* 676 */     this.advancedComponents.remove(component);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public WindowPosition createPositionHints() {
/* 682 */     int flags = 0;
/* 683 */     if (this.inverted)
/* 684 */       flags |= 0x1; 
/* 685 */     if (this.smallSize)
/* 686 */       flags |= 0x2; 
/* 687 */     if (this.dragger.isDisabled())
/* 688 */       flags |= 0x4; 
/* 689 */     if (!hud.isComponentEnabled(this))
/* 690 */       flags |= 0x8; 
/* 691 */     if (this.spacing > 0)
/* 692 */       flags |= 0x10; 
/* 693 */     return new WindowPosition(this.x, this.y, flags);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void restorePositionHints(WindowPosition pos) {
/* 699 */     boolean isInverted = ((pos.flags & 0x1) > 0);
/* 700 */     this.smallSize = ((pos.flags & 0x2) > 0);
/* 701 */     this.dragger.setDisabled(((pos.flags & 0x4) > 0));
/* 702 */     boolean isHidden = ((pos.flags & 0x8) > 0);
/* 703 */     this.spacing = ((pos.flags & 0x10) > 0) ? 5 : 0;
/* 704 */     this.x = pos.x;
/* 705 */     this.y = pos.y;
/*     */     
/* 707 */     if (this.smallSize)
/*     */     {
/*     */       
/* 710 */       toggleComponentSizes();
/*     */     }
/*     */     
/* 713 */     resize();
/*     */ 
/*     */ 
/*     */     
/* 717 */     if (this.inverted != isInverted)
/*     */     {
/* 719 */       toggleInverted();
/*     */     }
/*     */     
/* 722 */     hud.toggleComponent(this, !isHidden);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setFocusLevel(byte fl, String msg) {
/* 727 */     this.focusB.setFocusLevel(fl, msg);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\FightWindowComponent.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */