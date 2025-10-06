/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.game.Mission;
/*     */ import com.wurmonline.client.game.MissionListener;
/*     */ import com.wurmonline.client.game.PlayerObj;
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.client.renderer.PickData;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.resources.textures.ResourceTexture;
/*     */ import com.wurmonline.client.resources.textures.ResourceTextureLoader;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ import com.wurmonline.client.settings.WindowPosition;
/*     */ import com.wurmonline.client.timing.IFloat;
/*     */ import java.util.Iterator;
/*     */ import java.util.LinkedHashMap;
/*     */ import java.util.Map;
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
/*     */ public final class MissionBar
/*     */   extends StaticComponent
/*     */   implements WindowSerializer, MissionListener
/*     */ {
/*     */   private static final int FIXED_WIDTH = 122;
/*     */   private static final int BAR_HEIGHT = 6;
/*     */   private static final int MISSION_COLOR = 16771216;
/*     */   private static final int MISSION_COLOR_RIFT = 12320768;
/*     */   private static final String TUTORIAL_MARKER = "Tutorial";
/*     */   private static final String RIFT_MARKER = "Rift";
/*     */   private static final String MISSION_HEADER = "Mission progress:";
/*     */   private static final String TUTORIAL_HEADER = "Tutorial progress:";
/*     */   private static final int TUTORIAL_BUTTON_WIDTH = 128;
/*     */   private static final int TUTORIAL_BUTTON_HEIGHT = 64;
/*     */   private final PlayerObj player;
/*     */   private final World world;
/*     */   private final DragController dragger;
/*  44 */   private final Map<Mission, IFloat> activeMissions = new LinkedHashMap<>();
/*  45 */   private final Map<Mission, IFloat> tutorialMissions = new LinkedHashMap<>();
/*     */   
/*  47 */   private Map<Mission, IFloat> shownMissions = new LinkedHashMap<>();
/*     */   
/*  49 */   private String missionHeader = "Mission progress:";
/*     */ 
/*     */   
/*  52 */   private int missionWidth = 122;
/*     */   
/*     */   private boolean highlightTutButton = false;
/*     */   
/*     */   private int yTutorialButtonOffset;
/*     */ 
/*     */   
/*     */   MissionBar(World world) {
/*  60 */     super("Mission progress");
/*  61 */     this.player = world.getPlayer();
/*  62 */     this.world = world;
/*  63 */     this.dragger = new DragController(this);
/*  64 */     this.player.getMissions().addMissionListener(this);
/*  65 */     updatePosition();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void renderComponent(Queue queue, float alpha) {
/*  71 */     int yPos = this.y;
/*     */     
/*  73 */     if (!this.shownMissions.isEmpty()) {
/*     */       
/*  75 */       this.text.moveTo(this.x, yPos + this.text.getHeight());
/*  76 */       this.text.paint(queue, this.missionHeader);
/*  77 */       yPos += this.text.getHeight() + 1;
/*     */       
/*  79 */       for (Mission m : this.shownMissions.keySet()) {
/*     */         
/*  81 */         if (m.isActive()) {
/*     */           
/*  83 */           renderBar(queue, this.x, yPos, this.missionWidth, 5, m.getName().startsWith("Rift") ? 12320768 : 16771216, m
/*  84 */               .getProgress() / 100.0F, 16771216, 1.0F);
/*  85 */           yPos += 6;
/*     */         } 
/*     */       } 
/*     */       
/*  89 */       if (!this.tutorialMissions.isEmpty()) {
/*     */         ResourceTexture resourceTexture;
/*     */         
/*  92 */         yPos += 10;
/*  93 */         if (this.highlightTutButton) {
/*  94 */           resourceTexture = ResourceTextureLoader.getNowrapLinearTexture("img.gui.tutbut.over");
/*     */         } else {
/*  96 */           resourceTexture = ResourceTextureLoader.getNowrapLinearTexture("img.gui.tutbut");
/*  97 */         }  Renderer.texturedQuadAlphaBlend(queue, (Texture)resourceTexture, 1.0F, 1.0F, 1.0F, 1.0F, this.x, yPos, 128.0F, 64.0F, 0.0F, 0.0F, 1.0F, 1.0F);
/*     */       } 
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void renderBar(Queue queue, int aX, int aY, int aWidth, int aHeight, int color, float val, int color2, float val2) {
/* 119 */     float r1 = (color >> 16 & 0xFF) / 255.0F;
/* 120 */     float g1 = (color >> 8 & 0xFF) / 255.0F;
/* 121 */     float b1 = (color >> 0 & 0xFF) / 255.0F;
/*     */     
/* 123 */     float r2 = (color2 >> 16 & 0xFF) / 255.0F;
/* 124 */     float g2 = (color2 >> 8 & 0xFF) / 255.0F;
/* 125 */     float b2 = (color2 >> 0 & 0xFF) / 255.0F;
/*     */     
/* 127 */     int mid = (int)(val * aWidth);
/* 128 */     int mid2 = (int)(val2 * aWidth);
/*     */     
/* 130 */     float br1 = 0.8F;
/* 131 */     float br2 = 0.3F;
/*     */ 
/*     */     
/* 134 */     fillRect(queue, r1 * 0.8F, g1 * 0.8F, b1 * 0.8F, 0.8F, aX + 1, aY + 1, mid, aHeight - 1);
/* 135 */     fillRect(queue, 1.0F, 1.0F, 1.0F, 0.7F, aX + 1, aY + 2, mid, 1);
/*     */ 
/*     */     
/* 138 */     fillRect(queue, r2 * 0.8F, g2 * 0.8F, b2 * 0.8F, 0.8F, aX + 1 + mid2, aY + 1, aWidth - 1 - mid2, aHeight - 1);
/*     */     
/* 140 */     fillRect(queue, 1.0F, 1.0F, 1.0F, 0.7F, aX + 1 + mid2, aY + 2, aWidth - 1 - mid2, 1);
/*     */ 
/*     */     
/* 143 */     fillRect(queue, r1 * 0.3F, g1 * 0.3F, b1 * 0.3F, 0.8F, aX + 1 + mid, aY + 1, mid2 - mid, aHeight - 1);
/*     */     
/* 145 */     fillRect(queue, 0.0F, 0.0F, 0.0F, 0.3F, aX + 1 + mid, aY + 1, mid2 - mid, 2);
/*     */ 
/*     */     
/* 148 */     fillRect(queue, 0.0F, 0.0F, 0.0F, 0.3F, aX + 1 + mid, aY + 3, 2, aHeight - 3);
/*     */     
/* 150 */     drawRect(queue, 0.0F, 0.0F, 0.0F, 1.0F, aX, aY, aWidth, aHeight);
/*     */   }
/*     */ 
/*     */   
/*     */   private void drawRect(Queue queue, float cr, float cg, float cb, float ca, int aX, int aY, int aWidth, int aHeight) {
/* 155 */     fillRect(queue, cr, cg, cb, ca, aX, aY, aWidth, 1);
/* 156 */     fillRect(queue, cr, cg, cb, ca, aX, aY + 1, 1, aHeight);
/* 157 */     fillRect(queue, cr, cg, cb, ca, aX + 1, aY + aHeight, aWidth, 1);
/* 158 */     fillRect(queue, cr, cg, cb, ca, aX + aWidth, aY, 1, aHeight);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void gameTick() {
/* 164 */     this.highlightTutButton = false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void pick(PickData pickData, int xMouse, int yMouse) {
/* 175 */     int xM = xMouse - this.x;
/* 176 */     int yM = yMouse - this.y;
/* 177 */     if (xM < 0)
/*     */       return; 
/* 179 */     if (yM < 0)
/*     */       return; 
/* 181 */     if (xM > this.width)
/*     */       return; 
/* 183 */     if (yM > this.height) {
/*     */       return;
/*     */     }
/*     */     
/* 187 */     int yOffset = 0;
/*     */     
/* 189 */     if (!this.shownMissions.isEmpty()) {
/*     */       
/* 191 */       yOffset += this.text.getHeight() + 1;
/* 192 */       if (yM < yOffset && xM < this.missionWidth) {
/*     */         
/* 194 */         String identifier = this.tutorialMissions.isEmpty() ? "mission" : "tutorial";
/* 195 */         pickData.addText("Your current " + identifier + " progress.");
/*     */         
/*     */         return;
/*     */       } 
/* 199 */       yOffset += this.shownMissions.size() * 6;
/* 200 */       if (yM < yOffset && xM < this.missionWidth) {
/*     */         
/* 202 */         if (this.tutorialMissions.isEmpty())
/*     */         {
/* 204 */           pickData.addText("Click on the progress bar".concat((this.shownMissions.size() > 1) ? "s" : "") + " to toggle mission details.");
/*     */         }
/*     */         
/* 207 */         Iterator<Mission> itr = this.shownMissions.keySet().iterator();
/* 208 */         while (itr.hasNext()) {
/*     */           
/* 210 */           Mission aMission = itr.next();
/*     */           
/* 212 */           pickData.addText(aMission.getName() + ": " + Math.round(aMission.getProgress()) + "%");
/*     */           
/* 214 */           String desc = aMission.getDescription();
/* 215 */           if (!desc.isEmpty())
/*     */           {
/* 217 */             pickData.addText("    " + desc);
/*     */           }
/*     */         } 
/*     */         
/*     */         return;
/*     */       } 
/* 223 */       yOffset += 10;
/* 224 */       if (!this.tutorialMissions.isEmpty() && yM > yOffset && xM < 128) {
/*     */ 
/*     */         
/* 227 */         pickData.addText("Click to receive the last tutorial instructions again.");
/* 228 */         this.highlightTutButton = true;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void leftPressed(int xMouse, int yMouse, int clickCount) {
/* 236 */     int xM = xMouse - this.x;
/* 237 */     int yM = yMouse - this.y;
/*     */     
/* 239 */     if (!this.tutorialMissions.isEmpty()) {
/*     */ 
/*     */       
/* 242 */       if (yM > this.yTutorialButtonOffset && xM < 128) {
/*     */         
/* 244 */         this.world.getServerConnection().sendmessage5(":Local", "/mission");
/*     */ 
/*     */         
/*     */         return;
/*     */       } 
/*     */     } else {
/* 250 */       int yStart = this.text.getHeight() + 1;
/* 251 */       int yEnd = yStart + this.shownMissions.size() * 6;
/* 252 */       if (yM > yStart && yM < yEnd && xM < this.missionWidth)
/*     */       {
/* 254 */         this.world.getHud().toggleMissionsVisible();
/*     */       }
/*     */     } 
/*     */     
/* 258 */     this.dragger.leftPressed(xMouse, yMouse, clickCount);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void mouseDragged(int xMouse, int yMouse) {
/* 264 */     this.dragger.mouseDragged(xMouse, yMouse);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void leftReleased(int xMouse, int yMouse) {
/* 270 */     this.dragger.leftReleased(xMouse, yMouse);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void rightPressed(int xMouse, int yMouse, int clickCount) {
/* 276 */     WurmPopup popup = new WurmPopup("healthBarMenu", "Options", xMouse, yMouse);
/*     */     
/* 278 */     popup.addSeparator();
/*     */     
/* 280 */     this.dragger.addContextMenuEntry(popup);
/*     */     
/* 282 */     popup.getClass(); popup.addButton(new WurmPopup.WPopupLiveButton(popup, "Hide mission progress", null)
/*     */         {
/*     */           
/*     */           protected void handleLeftClick()
/*     */           {
/* 287 */             hud.toggleTutorialVisible();
/*     */           }
/*     */         });
/*     */     
/* 291 */     hud.showPopupComponent(popup);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public WindowPosition createPositionHints() {
/* 297 */     int flags = 0;
/* 298 */     if (this.dragger.isDisabled()) flags |= 0x4; 
/* 299 */     if (!hud.isComponentEnabled(this)) flags |= 0x8; 
/* 300 */     return new WindowPosition(this.x, this.y, flags);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void restorePositionHints(WindowPosition pos) {
/* 306 */     this.dragger.setDisabled(((pos.flags & 0x4) > 0));
/* 307 */     boolean isHidden = ((pos.flags & 0x8) > 0);
/* 308 */     this.x = pos.x;
/* 309 */     this.y = pos.y;
/*     */     
/* 311 */     updatePosition();
/*     */     
/* 313 */     hud.toggleComponent(this, !isHidden);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void missionAdded(Mission mission) {
/* 319 */     if (mission.isActive()) {
/*     */       
/* 321 */       IFloat progress = new IFloat(mission.getProgress() / 100.0F);
/*     */       
/* 323 */       if (mission.getName().contains("Tutorial")) {
/* 324 */         this.tutorialMissions.put(mission, progress);
/*     */       } else {
/* 326 */         this.activeMissions.put(mission, progress);
/*     */       } 
/*     */     } 
/* 329 */     updateShownMissions();
/* 330 */     updatePosition();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void missionUpdated(Mission mission) {
/* 336 */     if (mission.isActive()) {
/* 337 */       missionAdded(mission);
/*     */     } else {
/* 339 */       missionRemoved(mission);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void missionRemoved(Mission mission) {
/* 345 */     this.tutorialMissions.remove(mission);
/* 346 */     this.activeMissions.remove(mission);
/*     */     
/* 348 */     updateShownMissions();
/* 349 */     updatePosition();
/*     */   }
/*     */ 
/*     */   
/*     */   private void updateShownMissions() {
/* 354 */     if (this.tutorialMissions.isEmpty()) {
/*     */       
/* 356 */       this.shownMissions = this.activeMissions;
/* 357 */       this.missionHeader = "Mission progress:";
/*     */     }
/*     */     else {
/*     */       
/* 361 */       this.shownMissions = this.tutorialMissions;
/* 362 */       this.missionHeader = "Tutorial progress:";
/*     */     } 
/* 364 */     this.missionWidth = this.text.getWidth(this.missionHeader);
/*     */   }
/*     */ 
/*     */   
/*     */   private void updatePosition() {
/* 369 */     int titleHeight = this.text.getHeight() + 1;
/* 370 */     int missionProgressHeight = this.shownMissions.size() * 6;
/* 371 */     int tutorialButtonHeight = this.tutorialMissions.isEmpty() ? 0 : 74;
/* 372 */     int h = titleHeight + missionProgressHeight + tutorialButtonHeight;
/* 373 */     this.yTutorialButtonOffset = titleHeight + missionProgressHeight + 10;
/*     */     
/* 375 */     setSize(122, h);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\MissionBar.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */