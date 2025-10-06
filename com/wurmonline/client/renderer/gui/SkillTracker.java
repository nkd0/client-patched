/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.game.SkillListener;
/*     */ import com.wurmonline.client.game.SkillLogic;
/*     */ import com.wurmonline.client.game.SkillLogicSet;
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.Matrix;
/*     */ import com.wurmonline.client.renderer.PickData;
/*     */ import com.wurmonline.client.renderer.backend.Primitive;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.backend.VertexBuffer;
/*     */ import com.wurmonline.client.resources.textures.ResourceTextureLoader;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ import com.wurmonline.client.settings.PlayerData;
/*     */ import com.wurmonline.client.settings.WindowPosition;
/*     */ import java.nio.FloatBuffer;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Arrays;
/*     */ import java.util.Collections;
/*     */ import java.util.Comparator;
/*     */ import java.util.LinkedList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class SkillTracker
/*     */   extends StaticComponent
/*     */   implements SkillListener, WindowSerializer
/*     */ {
/*     */   private static final int bgImageWidth = 166;
/*     */   private static final int positiveGaugeY = 123;
/*     */   private static final int negativeGaugeY = 71;
/*  33 */   private final int GAUGE_X_OFFSET = 3;
/*  34 */   private final int GAUGE_Y_OFFSET = 3;
/*  35 */   private final int GAUGE_HEIGHT = 6;
/*  36 */   private final int GAUGE_WIDTH = 160;
/*  37 */   private final int BACKGROUND_HEIGHT = 13;
/*     */   
/*     */   private VertexBuffer VBObackground;
/*     */   
/*     */   private VertexBuffer VBOgauges;
/*     */   
/*     */   private Texture unitframes;
/*     */   
/*     */   private Matrix matrix;
/*     */   private final DragController dragger;
/*     */   private final int textHeight;
/*     */   private SkillTrackerOptionsWindow skillTrackerOptionsWindow;
/*     */   private final SkillTrackerInfo[] trackedSkills;
/*  50 */   private final List<String> skillsNames = new ArrayList<>();
/*  51 */   private final List<SkillLogic> skills = new ArrayList<>();
/*     */   
/*  53 */   private int numberOfSkillToShow = 0;
/*  54 */   private int oldnumberOfSkillToShow = 0;
/*     */   
/*     */   private boolean isShowingProgToLevel = false;
/*     */   
/*     */   public static final int MAX_SKILLTRACKERS = 10;
/*     */   public static final int MAX_ARRANGEMENTS = 10;
/*     */   
/*  61 */   private final Comparator<SkillLogic> skillLogicNameComperator = new Comparator<SkillLogic>()
/*     */     {
/*     */       
/*     */       public int compare(SkillLogic skillLogic1, SkillLogic skillLogic2)
/*     */       {
/*  66 */         return skillLogic1.getName().compareTo(skillLogic2.getName());
/*     */       }
/*     */     };
/*     */ 
/*     */   
/*     */   private boolean updateGauges = false;
/*     */   
/*     */   public SkillTracker(World world) {
/*  74 */     super("Skill Tracker");
/*  75 */     this.dragger = new DragController(this);
/*     */     
/*  77 */     this.trackedSkills = new SkillTrackerInfo[10];
/*  78 */     this.textHeight = this.text.getHeight();
/*  79 */     this.unitframes = (Texture)ResourceTextureLoader.getNowrapLinearTexture("img.texture.gui.unitframes");
/*  80 */     this.matrix = Matrix.createIdentity();
/*     */     
/*  82 */     setInitialSize(getWidth(), getHeight(), false);
/*     */     
/*  84 */     world.getPlayer().getSkillSet().addSkillListener(this);
/*     */     
/*  86 */     initializeSkills();
/*     */ 
/*     */     
/*  89 */     this.skillTrackerOptionsWindow = new SkillTrackerOptionsWindow(this);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private int getWidth() {
/*  95 */     int lenght = this.text.getWidth("Skill Tracker");
/*     */ 
/*     */     
/*  98 */     for (int i = 0; i < this.trackedSkills.length; i++) {
/*     */       
/* 100 */       if (this.trackedSkills[i] != null) {
/*     */         
/* 102 */         int currentLenght = this.text.getWidth(getSkillText(this.trackedSkills[i]));
/*     */         
/* 104 */         if (this.trackedSkills[i].getIsActive())
/*     */         {
/* 106 */           if (currentLenght > lenght)
/*     */           {
/* 108 */             lenght = currentLenght;
/*     */           }
/*     */         }
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 115 */     if (lenght < 166)
/*     */     {
/* 117 */       return 166;
/*     */     }
/*     */     
/* 120 */     return lenght;
/*     */   }
/*     */ 
/*     */   
/*     */   private int getHeight() {
/* 125 */     int result = this.textHeight * this.numberOfSkillToShow;
/* 126 */     result += 13 * this.numberOfSkillToShow;
/* 127 */     result += this.textHeight;
/* 128 */     return result;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void init() {
/* 134 */     this.VBObackground = VertexBuffer.create(VertexBuffer.Usage.GUI, 40, true, false, false, false, false, 2, 0, false, true);
/* 135 */     FloatBuffer interleavedBuffer = this.VBObackground.lock();
/*     */     int i;
/* 137 */     for (i = 0; i < 10; i++) {
/* 138 */       fillFloatBuffers(interleavedBuffer, 1, 109, 166, 13, 512, 512, 0, this.textHeight * (i + 1) + 13 * i);
/*     */     }
/* 140 */     this.VBObackground.unlock();
/*     */     
/* 142 */     this.VBOgauges = VertexBuffer.create(VertexBuffer.Usage.GUI, 40, true, false, false, false, false, 2, 0, true, true);
/* 143 */     interleavedBuffer = this.VBOgauges.lock();
/*     */     
/* 145 */     for (i = 0; i < 10; i++) {
/* 146 */       fillFloatBuffers(interleavedBuffer, 1, 123, 160, 6, 512, 512, 0, this.textHeight * (i + 1) + 13 * i);
/*     */     }
/* 148 */     this.VBOgauges.unlock();
/*     */   }
/*     */ 
/*     */   
/*     */   private void renderBackground(Queue queue) {
/* 153 */     float bgAlpha = Options.guiTransparancy.value() * 0.25F;
/* 154 */     drawTexture(queue, (Texture)backgroundTexture, this.r, this.g, this.b, bgAlpha, this.x, this.y, this.width, this.height, 0, 0, 2 * this.width, 2 * this.height);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void renderComponent(Queue queue, float alpha) {
/* 160 */     renderBackground(queue);
/*     */     
/* 162 */     if (this.numberOfSkillToShow != this.oldnumberOfSkillToShow) {
/*     */       
/* 164 */       setSize(getWidth(), getHeight());
/* 165 */       this.oldnumberOfSkillToShow = this.numberOfSkillToShow;
/*     */     } 
/*     */     
/* 168 */     Primitive p = queue.reservePrimitive();
/* 169 */     p.copyStateFrom(Renderer.stateAlphaBlend);
/* 170 */     p.num = this.numberOfSkillToShow;
/* 171 */     p.type = Primitive.Type.QUADS;
/* 172 */     p.texture[0] = this.unitframes;
/* 173 */     p.vertex = this.VBObackground;
/* 174 */     this.matrix.setTranslation(this.x, (this.y + this.textHeight), 0.0F);
/* 175 */     queue.queue(p, this.matrix);
/*     */     
/* 177 */     p = queue.reservePrimitive();
/* 178 */     p.copyStateFrom(Renderer.stateAlphaBlend);
/* 179 */     p.num = this.numberOfSkillToShow;
/* 180 */     p.type = Primitive.Type.QUADS;
/* 181 */     p.texture[0] = this.unitframes;
/* 182 */     p.vertex = this.VBOgauges;
/* 183 */     this.matrix.setTranslation((this.x + 3), (this.y + this.textHeight + 3), 0.0F);
/* 184 */     queue.queue(p, this.matrix);
/*     */ 
/*     */     
/* 187 */     renderText(queue);
/*     */   }
/*     */ 
/*     */   
/*     */   private void renderText(Queue queue) {
/* 192 */     this.text.moveTo(this.x, this.y + this.textHeight);
/* 193 */     this.text.paint(queue, PlayerData.skillTrackerNames[PlayerData.lastSkillTrackerArrangement]);
/*     */     
/* 195 */     for (int i = 0; i < this.trackedSkills.length; i++) {
/*     */       
/* 197 */       if (this.trackedSkills[i] != null)
/*     */       {
/* 199 */         if (this.trackedSkills[i].getIsActive()) {
/*     */           
/* 201 */           this.text.moveTo(this.x, this.y + this.textHeight + this.textHeight * (this.trackedSkills[i].getPosition() + 1) + 13 * this.trackedSkills[i].getPosition());
/* 202 */           float r = 1.0F, g = 1.0F, b = 1.0F;
/* 203 */           if (this.trackedSkills[i].getShowUpdateColour())
/*     */           {
/* 205 */             if (this.trackedSkills[i].isIncrease()) {
/*     */               
/* 207 */               r = b = 0.3F;
/* 208 */               g = 0.9F;
/*     */             }
/*     */             else {
/*     */               
/* 212 */               g = b = 0.3F;
/* 213 */               r = 0.9F;
/*     */             } 
/*     */           }
/* 216 */           this.text.paint(queue, this.trackedSkills[i].getSkillRenderText(), r, g, b, 1.0F);
/*     */         } 
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void gameTick() {
/* 225 */     for (int i = 0; i < this.trackedSkills.length; i++) {
/*     */       
/* 227 */       if (this.trackedSkills[i] != null)
/*     */       {
/* 229 */         this.trackedSkills[i].gameTick();
/*     */       }
/*     */     } 
/* 232 */     if (this.updateGauges) {
/*     */       
/* 234 */       initializeSkills();
/* 235 */       this.updateGauges = false;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setSize(int newWidth, int newHeight) {
/* 242 */     int oldHeight = this.height;
/*     */     
/* 244 */     super.setSize(newWidth, newHeight);
/*     */     
/* 246 */     boolean bottomLeftAnchor = Boolean.parseBoolean(PlayerData.skillTrackerAnchorBottomLeft);
/* 247 */     if (!bottomLeftAnchor)
/*     */       return; 
/* 249 */     int heightDifference = oldHeight - newHeight;
/*     */     
/* 251 */     setPosition(this.x, this.y + heightDifference);
/*     */   }
/*     */ 
/*     */   
/*     */   public String getSkillText(SkillTrackerInfo skill) {
/* 256 */     switch (skill.getDecimalsOptions()) {
/*     */ 
/*     */       
/*     */       case 0:
/* 260 */         return skill.getName() + " " + String.format("%.6f", new Object[] { Float.valueOf(skill.getValue()) }) + " (" + String.format("%.6f", new Object[] { Float.valueOf(skill.getChangedValue()) }) + ") ";
/*     */       
/*     */       case 1:
/* 263 */         return skill.getName() + " " + String.format("%.0f", new Object[] { Float.valueOf(skill.getValue()) }) + " (" + String.format("%.0f", new Object[] { Float.valueOf(skill.getChangedValue()) }) + ") ";
/*     */       
/*     */       case 2:
/* 266 */         return skill.getName() + " " + String.format("%.1f", new Object[] { Float.valueOf(skill.getValue()) }) + " (" + String.format("%.1f", new Object[] { Float.valueOf(skill.getChangedValue()) }) + ") ";
/*     */ 
/*     */       
/*     */       case 3:
/* 270 */         return skill.getName() + " " + String.format("%.2f", new Object[] { Float.valueOf(skill.getValue()) }) + " (" + String.format("%.2f", new Object[] { Float.valueOf(skill.getChangedValue()) }) + ") ";
/*     */ 
/*     */       
/*     */       case 4:
/* 274 */         return skill.getName() + " " + String.format("%.3f", new Object[] { Float.valueOf(skill.getValue()) }) + " (" + String.format("%.3f", new Object[] { Float.valueOf(skill.getChangedValue()) }) + ") ";
/*     */     } 
/*     */     
/* 277 */     return skill.getName() + " " + skill.getValue() + " (" + skill.getChangedValue() + ") ";
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void UpdateSkill(SkillLogic skill) {
/* 283 */     for (int i = 0; i < this.trackedSkills.length; i++) {
/*     */       
/* 285 */       if (this.trackedSkills[i] != null)
/*     */       {
/* 287 */         if (this.trackedSkills[i].getName().equals(skill.getName())) {
/*     */           
/* 289 */           float deltavalue = skill.getValueChange();
/* 290 */           boolean increase = (deltavalue >= 0.0F);
/* 291 */           this.trackedSkills[i].setIsIncrease(increase);
/*     */           
/* 293 */           if (deltavalue != 0.0F)
/*     */           {
/* 295 */             this.trackedSkills[i].startShowUpdateColour();
/*     */           }
/*     */           
/* 298 */           updateGauges(this.trackedSkills[i], false);
/*     */           
/* 300 */           this.trackedSkills[i].setSkillRenderText(getSkillText(this.trackedSkills[i]));
/*     */         } 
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
/*     */   protected void updateGauges(SkillTrackerInfo skill, boolean updateAllgagues) {
/* 318 */     float[] newskills = new float[10];
/* 319 */     Arrays.fill(newskills, -10.0F);
/*     */     
/* 321 */     if (updateAllgagues) {
/*     */       
/* 323 */       Arrays.fill(newskills, 0.0F);
/* 324 */       for (int j = 0; j < this.trackedSkills.length; j++) {
/*     */         
/* 326 */         if (this.trackedSkills[j] != null && this.trackedSkills[j].getIsActive())
/*     */         {
/* 328 */           for (int k = 0; k < 10; k++) {
/*     */             
/* 330 */             if (this.trackedSkills[j].getPosition() == k) {
/*     */               
/* 332 */               if (this.isShowingProgToLevel == true) {
/* 333 */                 newskills[k] = this.trackedSkills[j].getValue() % 1.0F; break;
/*     */               } 
/* 335 */               newskills[k] = this.trackedSkills[j].getValue() / 100.0F;
/*     */ 
/*     */ 
/*     */               
/*     */               break;
/*     */             } 
/*     */           } 
/*     */         }
/*     */       } 
/* 344 */     } else if (skill != null && skill.getIsActive()) {
/*     */       
/* 346 */       for (int j = 0; j < 10; j++) {
/*     */         
/* 348 */         if (skill.getPosition() == j) {
/*     */           
/* 350 */           if (this.isShowingProgToLevel == true) {
/* 351 */             newskills[j] = skill.getValue() % 1.0F; break;
/*     */           } 
/* 353 */           newskills[j] = skill.getValue() / 100.0F;
/*     */           
/*     */           break;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 360 */     FloatBuffer uniBuffer = this.VBOgauges.lock();
/*     */     
/* 362 */     for (int i = 0; i < 10; i++) {
/*     */       
/* 364 */       if (newskills[i] != -10.0F) {
/*     */         
/* 366 */         int textureGaugeY = 123;
/* 367 */         if (newskills[i] < 0.0F)
/*     */         {
/* 369 */           textureGaugeY = 71;
/*     */         }
/* 371 */         int newW = (int)(Math.abs(newskills[i]) * 160.0F);
/*     */         
/* 373 */         float[] tex = GaugeComponent.TranslateLocationtoUV(1, textureGaugeY, newW, 6, 512, 512);
/*     */         
/* 375 */         int val = i * 4;
/*     */         
/* 377 */         uniBuffer.put((val + 1) * 5, newW);
/* 378 */         uniBuffer.put((val + 2) * 5, newW);
/*     */ 
/*     */         
/* 381 */         uniBuffer.put((val + 1) * 5 + 3, tex[4]);
/* 382 */         uniBuffer.put((val + 2) * 5 + 3, tex[4]);
/*     */ 
/*     */         
/* 385 */         uniBuffer.put((val + 0) * 5 + 4, tex[3]);
/* 386 */         uniBuffer.put((val + 1) * 5 + 4, tex[3]);
/* 387 */         uniBuffer.put((val + 2) * 5 + 4, tex[1]);
/* 388 */         uniBuffer.put((val + 3) * 5 + 4, tex[1]);
/*     */       } 
/*     */     } 
/*     */     
/* 392 */     this.VBOgauges.unlock();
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
/*     */ 
/*     */ 
/*     */   
/*     */   private void fillFloatBuffers(FloatBuffer vertex, int tx, int ty, int bgWidth, int bgHeight, int canvasW, int canvasH, int translX, int translY) {
/* 415 */     float[] tex = GaugeComponent.TranslateLocationtoUV(tx, ty, bgWidth, bgHeight, canvasW, canvasH);
/* 416 */     vertex.put(new float[] { translX, (translY + bgHeight), 0.0F });
/* 417 */     vertex.put(new float[] { tex[2], tex[3] });
/*     */     
/* 419 */     vertex.put(new float[] { (translX + bgWidth), (translY + bgHeight), 0.0F });
/* 420 */     vertex.put(new float[] { tex[4], tex[5] });
/*     */     
/* 422 */     vertex.put(new float[] { (translX + bgWidth), translY, 0.0F });
/* 423 */     vertex.put(new float[] { tex[6], tex[7] });
/*     */     
/* 425 */     vertex.put(new float[] { translX, translY, 0.0F });
/* 426 */     vertex.put(new float[] { tex[0], tex[1] });
/*     */   }
/*     */ 
/*     */   
/*     */   private void initializeSkills() {
/* 431 */     this.isShowingProgToLevel = Boolean.parseBoolean(PlayerData.skillTrackerShowProgressToLevel);
/*     */     int i;
/* 433 */     for (i = 0; i < 10; i++) {
/* 434 */       this.trackedSkills[i] = null;
/*     */     }
/* 436 */     for (i = 0; i < 10; i++) {
/*     */       
/* 438 */       String[] parts = PlayerData.skillTrackerData[PlayerData.lastSkillTrackerArrangement][i].split("\\|");
/* 439 */       String loadedName = "";
/* 440 */       boolean loadedIsActive = false;
/* 441 */       int decimalsOptions = 0;
/*     */       
/* 443 */       if (parts.length == 3) {
/*     */         
/* 445 */         loadedName = parts[0];
/* 446 */         loadedIsActive = Boolean.parseBoolean(parts[1]);
/*     */ 
/*     */         
/*     */         try {
/* 450 */           decimalsOptions = Integer.parseInt(parts[2]);
/*     */         }
/* 452 */         catch (Exception e) {
/*     */ 
/*     */           
/* 455 */           decimalsOptions = 0;
/*     */         } 
/*     */       } 
/*     */       
/* 459 */       SkillLogic skill = null;
/*     */       
/* 461 */       if ((skill = SkillLogicSet.getSkill(loadedName)) != null)
/*     */       {
/* 463 */         if (i <= this.trackedSkills.length)
/*     */         {
/* 465 */           if (this.trackedSkills[i] == null) {
/*     */             
/* 467 */             this.trackedSkills[i] = new SkillTrackerInfo(skill, i, loadedIsActive, decimalsOptions);
/* 468 */             this.trackedSkills[i].setSkillRenderText(getSkillText(this.trackedSkills[i]));
/*     */           } 
/*     */         }
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 475 */     int numberOftrackingSkills = 0;
/*     */     
/* 477 */     for (int j = 0; j < 10; j++) {
/*     */       
/* 479 */       if (this.trackedSkills[j] != null)
/*     */       {
/* 481 */         if (this.trackedSkills[j].getIsActive()) {
/*     */           
/* 483 */           this.trackedSkills[j].setPosition(numberOftrackingSkills);
/* 484 */           updateGauges(this.trackedSkills[j], true);
/* 485 */           numberOftrackingSkills++;
/*     */         } 
/*     */       }
/*     */     } 
/*     */     
/* 490 */     if (numberOftrackingSkills > 0) {
/* 491 */       changeSkillsToShow(numberOftrackingSkills);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean checkValidSkillToTrack(SkillLogic skill) {
/* 502 */     if (skill.getValue() == 0.0F)
/*     */     {
/* 504 */       return false;
/*     */     }
/*     */     
/* 507 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void skillGained(SkillLogic skill) {
/* 513 */     if (checkValidSkillToTrack(skill)) {
/*     */       
/* 515 */       if (!this.skillsNames.contains(skill.getName()))
/*     */       {
/* 517 */         this.skillsNames.add(skill.getName());
/*     */       }
/* 519 */       if (!this.skills.contains(skill))
/*     */       {
/* 521 */         this.skills.add(skill);
/*     */       }
/*     */       
/* 524 */       initializeSkills();
/* 525 */       UpdateSkill(skill);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void skillUpdated(SkillLogic skill) {
/* 533 */     if (checkValidSkillToTrack(skill)) {
/*     */       
/* 535 */       UpdateSkill(skill);
/* 536 */       setSize(getWidth(), getHeight());
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void skillsCleared() {
/* 544 */     this.skillsNames.clear();
/* 545 */     this.skills.clear();
/* 546 */     initializeSkills();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void pick(PickData pickData, int xMouse, int yMouse) {
/* 552 */     int xM = xMouse - this.x;
/* 553 */     int yM = yMouse - this.y;
/* 554 */     if (xM < 0)
/*     */       return; 
/* 556 */     if (yM < 0)
/*     */       return; 
/* 558 */     if (xM > this.width)
/*     */       return; 
/* 560 */     if (yM > this.height) {
/*     */       return;
/*     */     }
/* 563 */     for (int i = 0; i < this.trackedSkills.length; i++) {
/*     */       
/* 565 */       if (this.trackedSkills[i] != null)
/*     */       {
/* 567 */         if (this.trackedSkills[i].getIsActive()) {
/*     */ 
/*     */ 
/*     */           
/* 571 */           int yPosMin = this.textHeight * (this.trackedSkills[i].getPosition() + 1) + 13 * this.trackedSkills[i].getPosition();
/* 572 */           int yPosMax = yPosMin + this.textHeight + 13;
/*     */           
/* 574 */           if (yM > yPosMin && yM < yPosMax) {
/*     */             
/* 576 */             List<String> hoverStrings = new LinkedList<>();
/* 577 */             SkillWindowComponent.SkillTreeListItem.getHoverStrings(hoverStrings, this.trackedSkills[i].getSkill());
/* 578 */             for (String hoverString : hoverStrings)
/*     */             {
/* 580 */               pickData.addText(hoverString);
/*     */             }
/*     */           } 
/*     */         } 
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void leftPressed(int xMouse, int yMouse, int clickCount) {
/* 590 */     this.dragger.leftPressed(xMouse, yMouse, clickCount);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void mouseDragged(int xMouse, int yMouse) {
/* 596 */     this.dragger.mouseDragged(xMouse, yMouse);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void leftReleased(int xMouse, int yMouse) {
/* 602 */     this.dragger.leftReleased(xMouse, yMouse);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void sortSkillNames() {
/* 607 */     Collections.sort(this.skillsNames);
/* 608 */     Collections.sort(this.skills, this.skillLogicNameComperator);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void rightPressed(int xMouse, int yMouse, int clickCount) {
/* 614 */     WurmPopup popup = new WurmPopup("Skill Tracker", "Options", xMouse, yMouse);
/*     */     
/* 616 */     popup.addSeparator();
/*     */     
/* 618 */     this.dragger.addContextMenuEntry(popup);
/*     */     
/* 620 */     popup.getClass(); popup.addButton(new WurmPopup.WPopupLiveButton(popup, "Hide window", null)
/*     */         {
/*     */           
/*     */           protected void handleLeftClick()
/*     */           {
/* 625 */             hud.toggleSkillTrackerVisible();
/*     */           }
/*     */         });
/*     */     
/* 629 */     popup.getClass(); popup.addButton(new WurmPopup.WPopupLiveButton(popup, "Skill tracker options", null)
/*     */         {
/*     */           
/*     */           protected void handleLeftClick()
/*     */           {
/* 634 */             SkillTracker.this.sortSkillNames();
/* 635 */             SkillTracker.this.getSkillChooserWindow().updateSkillList(SkillTracker.this.getSkillNames().<String>toArray(new String[SkillTracker.this.getSkillNames().size()]), PlayerData.lastSkillTrackerArrangement);
/* 636 */             hud.addDynamicComponent(SkillTracker.this.getSkillChooserWindow());
/*     */           }
/*     */         });
/*     */     
/* 640 */     popup.getClass(); popup.addButton(new WurmPopup.WPopupLiveButton(popup, "Load skill tracker", buildLoadMenu())
/*     */         {
/*     */           protected void handleLeftClick() {}
/*     */         });
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 649 */     popup.getClass(); popup.addButton(new WurmPopup.WPopupLiveButton(popup, "Next skill tracker", null)
/*     */         {
/*     */           
/*     */           protected void handleLeftClick()
/*     */           {
/* 654 */             SkillTracker.this.nextArrangement();
/*     */           }
/*     */         });
/*     */     
/* 658 */     popup.getClass(); popup.addButton(new WurmPopup.WPopupLiveButton(popup, "Previous skill tracker", null)
/*     */         {
/*     */           
/*     */           protected void handleLeftClick()
/*     */           {
/* 663 */             SkillTracker.this.prevArrangement();
/*     */           }
/*     */         });
/*     */     
/* 667 */     popup.getClass(); popup.addButton(new WurmPopup.WPopupLiveButton(popup, "Save current skill tracker", null)
/*     */         {
/*     */           
/*     */           protected void handleLeftClick()
/*     */           {
/* 672 */             SkillTracker.this.saveArrangement(PlayerData.lastSkillTrackerArrangement);
/*     */           }
/*     */         });
/*     */     
/* 676 */     popup.getClass(); popup.addButton(new WurmPopup.WPopupLiveButton(popup, "Save to...", buildSaveMenu())
/*     */         {
/*     */           protected void handleLeftClick() {}
/*     */         });
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 685 */     final boolean bottomLeftAnchor = Boolean.parseBoolean(PlayerData.skillTrackerAnchorBottomLeft);
/* 686 */     String anchorText = bottomLeftAnchor ? "Enable top left anchor" : "Enable bottom left anchor";
/* 687 */     popup.getClass(); popup.addButton(new WurmPopup.WPopupLiveButton(popup, anchorText, null)
/*     */         {
/*     */           
/*     */           protected void handleLeftClick()
/*     */           {
/* 692 */             Boolean newAnchorValue = Boolean.valueOf(!bottomLeftAnchor);
/* 693 */             PlayerData.skillTrackerAnchorBottomLeft = newAnchorValue.toString();
/*     */           }
/*     */         });
/*     */     
/* 697 */     hud.showPopupComponent(popup);
/*     */   }
/*     */ 
/*     */   
/*     */   private WurmPopup buildLoadMenu() {
/* 702 */     WurmPopup loadMenu = new WurmPopup("SkillTrackerLoadMenu");
/* 703 */     for (int i = 0; i < 10; i++) {
/*     */       
/* 705 */       final int arrangement = i;
/* 706 */       loadMenu.getClass(); loadMenu.addButton(new WurmPopup.WPopupLiveButton(loadMenu, PlayerData.skillTrackerNames[arrangement])
/*     */           {
/*     */             
/*     */             protected void handleLeftClick()
/*     */             {
/* 711 */               SkillTracker.this.loadArrangement(arrangement);
/*     */             }
/*     */           });
/*     */     } 
/* 715 */     return loadMenu;
/*     */   }
/*     */ 
/*     */   
/*     */   private WurmPopup buildSaveMenu() {
/* 720 */     WurmPopup saveMenu = new WurmPopup("SkillTrackerSaveMenu");
/* 721 */     for (int i = 0; i < 10; i++) {
/*     */       
/* 723 */       final int arrangement = i;
/* 724 */       saveMenu.getClass(); saveMenu.addButton(new WurmPopup.WPopupLiveButton(saveMenu, PlayerData.skillTrackerNames[arrangement])
/*     */           {
/*     */             
/*     */             protected void handleLeftClick()
/*     */             {
/* 729 */               SkillTracker.this.saveArrangement(arrangement);
/*     */             }
/*     */           });
/*     */     } 
/* 733 */     return saveMenu;
/*     */   }
/*     */ 
/*     */   
/*     */   public void saveArrangement(int arrangementIndex) {
/* 738 */     for (int i = 0; i < 10; i++)
/* 739 */       PlayerData.skillTrackerData[arrangementIndex][i] = this.trackedSkills[i].toString(); 
/* 740 */     hud.textMessage(":Event", 1.0F, 1.0F, 1.0F, "Skill tracker arrangement " + (arrangementIndex + 1) + " saved.");
/*     */   }
/*     */ 
/*     */   
/*     */   public void saveArrangement() {
/* 745 */     saveArrangement(PlayerData.lastSkillTrackerArrangement);
/*     */   }
/*     */ 
/*     */   
/*     */   public void loadArrangement(int arrangementIndex) {
/* 750 */     for (int i = 0; i < 10; i++)
/* 751 */       this.trackedSkills[i] = SkillTrackerInfo.toSkillTrackerInfo(i, PlayerData.skillTrackerData[arrangementIndex][i]); 
/* 752 */     PlayerData.lastSkillTrackerArrangement = arrangementIndex;
/* 753 */     this.updateGauges = true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void nextArrangement() {
/* 758 */     PlayerData.lastSkillTrackerArrangement = (PlayerData.lastSkillTrackerArrangement + 1) % 10;
/* 759 */     loadArrangement(PlayerData.lastSkillTrackerArrangement);
/*     */   }
/*     */ 
/*     */   
/*     */   public void prevArrangement() {
/* 764 */     PlayerData.lastSkillTrackerArrangement = (PlayerData.lastSkillTrackerArrangement + 10 - 1) % 10;
/* 765 */     loadArrangement(PlayerData.lastSkillTrackerArrangement);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void changeSkillsToShow(int numberofSkillsToShow) {
/* 770 */     this.numberOfSkillToShow = numberofSkillsToShow;
/* 771 */     setSize(getWidth(), getHeight());
/*     */   }
/*     */ 
/*     */   
/*     */   protected List<String> getSkillNames() {
/* 776 */     return this.skillsNames;
/*     */   }
/*     */ 
/*     */   
/*     */   protected List<SkillLogic> getSkills() {
/* 781 */     return this.skills;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SkillTrackerInfo[] getTrackedSkills() {
/* 786 */     return this.trackedSkills;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SkillTrackerOptionsWindow getSkillChooserWindow() {
/* 791 */     return this.skillTrackerOptionsWindow;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void restorePositionHints(WindowPosition pos) {
/* 797 */     boolean isHidden = ((pos.flags & 0x2) > 0);
/* 798 */     this.dragger.setDisabled(((pos.flags & 0x4) > 0));
/* 799 */     this.x = pos.x;
/* 800 */     this.y = pos.y;
/*     */     
/* 802 */     hud.toggleComponent(this, !isHidden);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public WindowPosition createPositionHints() {
/* 808 */     int flags = 0;
/* 809 */     if (!hud.isComponentEnabled(this)) flags |= 0x2; 
/* 810 */     if (this.dragger.isDisabled()) flags |= 0x4; 
/* 811 */     return new WindowPosition(this.x, this.y, flags);
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean getIsShowingProgToLevel() {
/* 816 */     return this.isShowingProgToLevel;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setIsShowingProgToLevel(boolean IsShowingProgToLevel) {
/* 821 */     this.isShowingProgToLevel = IsShowingProgToLevel;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void reloadSkills() {
/* 830 */     for (int i = 0; i < this.trackedSkills.length; i++) {
/*     */       
/* 832 */       SkillLogic currentSkill = this.trackedSkills[i].getSkill();
/* 833 */       currentSkill = SkillLogicSet.getSkill(currentSkill.getName());
/* 834 */       this.trackedSkills[i].setSkill(currentSkill);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\SkillTracker.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */