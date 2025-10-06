/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.GameCrashedException;
/*     */ import com.wurmonline.client.game.SkillListener;
/*     */ import com.wurmonline.client.game.SkillLogic;
/*     */ import com.wurmonline.client.game.SkillLogicSet;
/*     */ import com.wurmonline.client.renderer.PickData;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ 
/*     */ final class SkillWindowComponent
/*     */   extends WWindow
/*     */   implements SkillListener {
/*     */   private final WurmTreeList<SkillTreeListItem> skillList;
/*     */   private final SkillLogicSet skillSet;
/*     */   private final Map<SkillLogic, SkillTreeListItem> skillTreeListItems;
/*     */   
/*     */   protected static final class SkillTreeListItem extends TreeListItem {
/*     */     private static final int SKILL = 0;
/*     */     private String valueString;
/*     */     private String nameString;
/*     */     private final List<String> hoverStrings;
/*     */     private final SkillLogic skill;
/*  26 */     private float fadeFactor = 0.0F;
/*     */ 
/*     */     
/*     */     SkillTreeListItem(SkillLogic skill) {
/*  30 */       this.skill = skill;
/*  31 */       this.hoverStrings = new ArrayList<>();
/*  32 */       update();
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     final void setIncreased() {
/*  40 */       setCustomColor(0.3F, 0.9F, 0.3F);
/*  41 */       setCustomSecondaryColor(0.3F, 0.9F, 0.3F);
/*  42 */       this.fadeFactor = 5.0E-4F;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     final void setDecreased() {
/*  50 */       setCustomColor(0.9F, 0.3F, 0.3F);
/*  51 */       setCustomSecondaryColor(0.9F, 0.3F, 0.3F);
/*  52 */       this.fadeFactor = 2.5E-4F;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     final void isBeingRenderered() {
/*  58 */       if (this.fadeFactor != 0.0F) {
/*     */ 
/*     */         
/*  61 */         this.customRed += this.fadeFactor;
/*  62 */         this.customGreen += this.fadeFactor;
/*  63 */         this.customBlue += this.fadeFactor;
/*  64 */         this.secondaryRed += this.fadeFactor;
/*  65 */         this.secondaryGreen += this.fadeFactor;
/*  66 */         this.secondaryBlue += this.fadeFactor;
/*     */ 
/*     */         
/*  69 */         if (this.customRed >= 1.0F && this.customGreen >= 1.0F && this.customBlue >= 1.0F) {
/*     */           
/*  71 */           unsetCustomColor();
/*  72 */           unsetCustomSecondaryColor();
/*  73 */           this.fadeFactor = 0.0F;
/*     */         } 
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/*     */     void update() {
/*  80 */       boolean belowMax = (this.skill.getValue() < this.skill.getMaxValue());
/*     */       
/*  82 */       this.valueString = (this.skill.getValue() == 0.0F) ? "" : decimalFormat.format(this.skill.getValue());
/*     */       
/*  84 */       StringBuilder nameBuffer = new StringBuilder();
/*     */       
/*  86 */       nameBuffer.append(this.skill.getName());
/*  87 */       if (this.skill.getAffinities() > 0) {
/*     */ 
/*     */         
/*  90 */         nameBuffer.append(" ");
/*  91 */         for (int i = 0; i < this.skill.getAffinities(); i++)
/*  92 */           nameBuffer.append("*"); 
/*     */       } 
/*  94 */       if (!this.skill.hasNoMaxValue() && belowMax)
/*  95 */         nameBuffer.append(" [3x]"); 
/*  96 */       this.nameString = nameBuffer.toString();
/*     */       
/*  98 */       getHoverStrings(this.hoverStrings, this.skill);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public static void getHoverStrings(List<String> hoverStrings, SkillLogic skill) {
/* 108 */       boolean belowMax = (skill.getValue() < skill.getMaxValue());
/* 109 */       float delta = skill.getTotalValueChange();
/*     */       
/* 111 */       hoverStrings.clear();
/*     */       
/* 113 */       if (skill.getValue() == 0.0F) {
/*     */         
/* 115 */         hoverStrings.add(skill.getName());
/*     */       }
/*     */       else {
/*     */         
/* 119 */         hoverStrings.add(skill.getName() + ": " + longDecimalFormat.format(skill.getValue()));
/*     */         
/* 121 */         if (skill.hasEffectiveValue()) {
/* 122 */           hoverStrings.add("Effective: " + longDecimalFormat.format(skill.getEffectiveValue()));
/*     */         }
/*     */       } 
/* 125 */       if (delta != 0.0F) {
/* 126 */         hoverStrings.add("Change: " + longDecimalFormat.format(delta));
/*     */       }
/* 128 */       if (belowMax) {
/* 129 */         hoverStrings.add("Highest: " + longDecimalFormat.format(skill.getMaxValue()));
/*     */       }
/* 131 */       if (skill.getAffinities() > 0) {
/* 132 */         hoverStrings.add("Affinities: " + skill.getAffinities());
/*     */       }
/*     */     }
/*     */ 
/*     */     
/*     */     String getName() {
/* 138 */       return this.nameString;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     String getParameter(int param) {
/* 144 */       switch (param) {
/*     */         
/*     */         case 0:
/* 147 */           return this.valueString;
/*     */       } 
/* 149 */       GameCrashedException.warn("Unexpected SkTLI parameter " + param);
/* 150 */       return null;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     void rightClick(int xMouse, int yMouse) {
/* 157 */       WurmComponent.hud.popupRequested(xMouse, yMouse, this.skill.getName(), this.skill.getId());
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public void getHoverDescription(PickData pd) {
/* 163 */       for (String line : this.hoverStrings)
/*     */       {
/* 165 */         pd.addText(line);
/*     */       }
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     int compareTo(TreeListItem item, int sortOn) {
/* 172 */       if (!(item instanceof SkillTreeListItem)) {
/*     */         
/* 174 */         GameCrashedException.warn("Incompatible SkTLI comparison");
/* 175 */         return 0;
/*     */       } 
/*     */       
/* 178 */       SkillTreeListItem other = (SkillTreeListItem)item;
/*     */       
/* 180 */       switch (sortOn) {
/*     */         
/*     */         case -2:
/* 183 */           return this.skill.getName().compareToIgnoreCase(other.skill.getName());
/*     */         case 0:
/* 185 */           return Float.compare(this.skill.getValue(), other.skill.getValue());
/*     */       } 
/* 187 */       GameCrashedException.warn("Unexpected SkTLI sort " + sortOn);
/* 188 */       return 0;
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
/*     */   SkillWindowComponent(SkillLogicSet skillSet) {
/* 200 */     super("Skill window", true);
/* 201 */     setTitle("Skills");
/*     */     
/* 203 */     int colWidth = this.text.getWidth("100.00") + 4;
/* 204 */     int[] cols = { colWidth };
/* 205 */     String[] colNames = { "Level" };
/* 206 */     this.skillList = new WurmTreeList<>("Skill treelist", cols, colNames);
/* 207 */     this.skillTreeListItems = new HashMap<>();
/* 208 */     setComponent(this.skillList);
/*     */     
/* 210 */     skillSet.addSkillListener(this);
/* 211 */     this.skillSet = skillSet;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void skillGained(SkillLogic skill) {
/* 219 */     if (this.skillTreeListItems.containsKey(skill)) {
/*     */       
/* 221 */       SkillTreeListItem existingstli = this.skillTreeListItems.get(skill);
/* 222 */       this.skillTreeListItems.remove(skill);
/* 223 */       if (this.skillList.containsNode(existingstli))
/*     */       {
/* 225 */         this.skillList.removeTreeListItem(existingstli);
/*     */       }
/*     */     } 
/*     */     
/* 229 */     SkillTreeListItem stli = new SkillTreeListItem(skill);
/* 230 */     this.skillTreeListItems.put(skill, stli);
/* 231 */     SkillLogic parentSkill = this.skillSet.getParentSkill(skill.getId());
/* 232 */     SkillTreeListItem parentStli = this.skillTreeListItems.get(parentSkill);
/* 233 */     this.skillList.addTreeListItem(stli, parentStli);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void skillUpdated(SkillLogic skill) {
/* 242 */     SkillTreeListItem stli = this.skillTreeListItems.get(skill);
/*     */ 
/*     */     
/* 245 */     if (!skill.isSilentUpdate())
/*     */     {
/*     */       
/* 248 */       if (skill.getValueChange() > 0.0F) {
/*     */         
/* 250 */         stli.setIncreased();
/*     */       }
/* 252 */       else if (skill.getValueChange() < 0.0F) {
/*     */         
/* 254 */         stli.setDecreased();
/*     */       } 
/*     */     }
/*     */     
/* 258 */     stli.update();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void closePressed() {
/* 264 */     hud.toggleSkillsVisible();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void skillsCleared() {
/* 270 */     this.skillList.clear();
/* 271 */     this.skillTreeListItems.clear();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\SkillWindowComponent.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */