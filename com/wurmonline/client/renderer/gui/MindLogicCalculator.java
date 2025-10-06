/*    */ package com.wurmonline.client.renderer.gui;
/*    */ 
/*    */ import com.wurmonline.client.game.SkillListener;
/*    */ import com.wurmonline.client.game.SkillLogic;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class MindLogicCalculator
/*    */   implements SkillListener
/*    */ {
/*    */   private static final String MIND_LOGIC_SKILL = "mind logic";
/*    */   private static final int MIN_ACTIONS = 2;
/*    */   private final HeadsUpDisplay hud;
/*    */   private int maxNumberOfActions;
/*    */   
/*    */   public MindLogicCalculator(HeadsUpDisplay hud) {
/* 23 */     this.hud = hud;
/* 24 */     this.maxNumberOfActions = 2;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public MindLogicCalculator init() {
/* 33 */     this.hud.getWorld().getPlayer().getSkillSet().addSkillListener(this);
/* 34 */     calculateMaxNumberOfActions();
/* 35 */     return this;
/*    */   }
/*    */ 
/*    */   
/*    */   private int calculateMaxNumberOfActions() {
/* 40 */     float mindLogic = this.hud.getWorld().getPlayer().getSkillSet().getSkillValue("mind logic");
/* 41 */     float howManyActions = Math.max(2.0F, mindLogic / 10.0F) + 1.0F;
/* 42 */     return (int)howManyActions;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getMaxNumberOfActions() {
/* 47 */     return this.maxNumberOfActions;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void skillGained(SkillLogic skill) {
/* 53 */     skillUpdated(skill);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void skillUpdated(SkillLogic skill) {
/* 59 */     if (skill.getName().equalsIgnoreCase("mind logic")) {
/*    */       
/* 61 */       int oldMaxNumberOfActions = this.maxNumberOfActions;
/* 62 */       this.maxNumberOfActions = calculateMaxNumberOfActions();
/* 63 */       onMaxNumberOfActionsChanged(oldMaxNumberOfActions, this.maxNumberOfActions);
/*    */     } 
/*    */   }
/*    */   
/*    */   public void skillsCleared() {}
/*    */   
/*    */   public void onMaxNumberOfActionsChanged(int oldNumber, int newNumber) {}
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\MindLogicCalculator.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */