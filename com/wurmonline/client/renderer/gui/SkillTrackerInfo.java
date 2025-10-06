/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.game.SkillLogic;
/*     */ import com.wurmonline.client.game.SkillLogicSet;
/*     */ 
/*     */ 
/*     */ public class SkillTrackerInfo
/*     */ {
/*     */   private SkillLogic skill;
/*     */   private int position;
/*     */   private boolean isActive;
/*     */   private int decimalsOptions;
/*     */   private boolean showUpdateColour;
/*  14 */   private float colourTime = 0.0F;
/*  15 */   private final int colourShowTime = 3;
/*     */   
/*     */   private boolean isIncrease;
/*     */   
/*     */   private String skillRenderText;
/*     */   
/*     */   public SkillTrackerInfo(SkillLogic skill, int position, boolean isActive, int decimalsOptions) {
/*  22 */     this.skill = skill;
/*  23 */     this.position = position;
/*  24 */     this.isActive = isActive;
/*  25 */     this.decimalsOptions = decimalsOptions;
/*  26 */     this.showUpdateColour = false;
/*  27 */     this.isIncrease = true;
/*  28 */     this.skillRenderText = "";
/*     */   }
/*     */ 
/*     */   
/*     */   public String getName() {
/*  33 */     return this.skill.getName();
/*     */   }
/*     */ 
/*     */   
/*     */   public float getValue() {
/*  38 */     return this.skill.getValue();
/*     */   }
/*     */ 
/*     */   
/*     */   public float getChangedValue() {
/*  43 */     return this.skill.getTotalValueChange();
/*     */   }
/*     */ 
/*     */   
/*     */   public void setPosition(int position) {
/*  48 */     this.position = position;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getPosition() {
/*  53 */     return this.position;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setIsActive(boolean isActive) {
/*  58 */     this.isActive = isActive;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean getIsActive() {
/*  63 */     return this.isActive;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setDecimalsOptions(int decimalsOptions) {
/*  68 */     this.decimalsOptions = decimalsOptions;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getDecimalsOptions() {
/*  73 */     return this.decimalsOptions;
/*     */   }
/*     */ 
/*     */   
/*     */   public void startShowUpdateColour() {
/*  78 */     this.showUpdateColour = true;
/*  79 */     this.colourTime = 0.0F;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean getShowUpdateColour() {
/*  84 */     return this.showUpdateColour;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setIsIncrease(boolean isIncrease) {
/*  89 */     this.isIncrease = isIncrease;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isIncrease() {
/*  94 */     return this.isIncrease;
/*     */   }
/*     */ 
/*     */   
/*     */   public void gameTick() {
/*  99 */     if (this.colourTime != -1.0F) {
/*     */       
/* 101 */       this.colourTime += 0.041666668F;
/*     */       
/* 103 */       if (this.colourTime >= 3.0F) {
/*     */         
/* 105 */         this.colourTime = -1.0F;
/* 106 */         this.showUpdateColour = false;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 114 */     return getName() + "|" + getIsActive() + "|" + getDecimalsOptions();
/*     */   }
/*     */ 
/*     */   
/*     */   public static SkillTrackerInfo toSkillTrackerInfo(int pos, String data) {
/* 119 */     String name = "";
/* 120 */     boolean isActive = false;
/* 121 */     int decimalOptions = 0;
/* 122 */     String[] parts = data.split("\\|");
/* 123 */     if (parts.length == 3) {
/*     */       
/* 125 */       name = parts[0];
/* 126 */       isActive = Boolean.parseBoolean(parts[1]);
/*     */       
/*     */       try {
/* 129 */         decimalOptions = Integer.parseInt(parts[2]);
/*     */       }
/* 131 */       catch (Exception e) {
/*     */         
/* 133 */         decimalOptions = 0;
/*     */       } 
/*     */     } 
/* 136 */     SkillLogic skill = null;
/*     */     
/* 138 */     if ((skill = SkillLogicSet.getSkill(name)) == null) {
/*     */       
/* 140 */       System.out.println("Invalid skill: " + name + " in the skill tracker, defaulted to Fighting Skill");
/* 141 */       skill = SkillLogicSet.getSkill("Fighting");
/*     */     } 
/*     */     
/* 144 */     return new SkillTrackerInfo(skill, pos, isActive, decimalOptions);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public SkillLogic getSkill() {
/* 150 */     return this.skill;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setSkill(SkillLogic skill) {
/* 155 */     this.skill = skill;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getSkillRenderText() {
/* 160 */     return this.skillRenderText;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setSkillRenderText(String skillRenderText) {
/* 165 */     this.skillRenderText = skillRenderText;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\SkillTrackerInfo.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */