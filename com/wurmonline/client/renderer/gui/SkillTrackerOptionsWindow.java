/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.game.SkillLogic;
/*     */ import com.wurmonline.client.renderer.gui.text.TextFont;
/*     */ import com.wurmonline.client.settings.PlayerData;
/*     */ 
/*     */ 
/*     */ public class SkillTrackerOptionsWindow
/*     */   extends WWindow
/*     */   implements InputFieldListener, ButtonListener
/*     */ {
/*     */   public class Entity
/*     */   {
/*     */     private WurmTextPanel textPanel;
/*     */     private WurmDropDown drop;
/*     */     private WurmTextPanel textPaneldecimals;
/*     */     private WurmDropDown dropDecimals;
/*     */     private WCheckBox check;
/*     */     private WurmArrayPanel<FlexComponent> array;
/*  20 */     private String[] decimalsOptionList = new String[] { "all", "0", "0.1", "0.01", "0.001" };
/*     */ 
/*     */     
/*     */     public Entity(String text) {
/*  24 */       this.textPanel = new WurmTextPanel(text, false);
/*  25 */       this.textPanel.addLine(text);
/*  26 */       this.drop = new WurmDropDown("drop", 0, new String[0]);
/*  27 */       this.dropDecimals = new WurmDropDown("dropDecimalsOptions", 3, this.decimalsOptionList);
/*  28 */       this.textPaneldecimals = new WurmTextPanel("dropDecimalsOptionsText", false);
/*  29 */       this.textPaneldecimals.addLine("Decimals: ");
/*  30 */       this.check = new WCheckBox("active");
/*  31 */       this.check.setSize(105, 10);
/*  32 */       this.array = new WurmArrayPanel<>(1);
/*  33 */       this.array.addComponent(this.textPanel);
/*  34 */       this.array.addComponent(this.drop);
/*  35 */       this.array.addComponent(this.dropDecimals);
/*  36 */       this.array.addComponent(this.check);
/*     */     }
/*     */ 
/*     */     
/*     */     public void update(int number, String[] allSkills) {
/*  41 */       int value = 0;
/*  42 */       int decimalsValue = 3;
/*  43 */       boolean isActive = false;
/*     */       
/*  45 */       if (number < (SkillTrackerOptionsWindow.this.skillTracker.getTrackedSkills()).length)
/*     */       {
/*  47 */         if (SkillTrackerOptionsWindow.this.skillTracker.getTrackedSkills()[number] != null) {
/*     */           
/*  49 */           value = getValueFromList(SkillTrackerOptionsWindow.this.skillTracker.getTrackedSkills()[number].getName(), allSkills);
/*  50 */           decimalsValue = SkillTrackerOptionsWindow.this.skillTracker.getTrackedSkills()[number].getDecimalsOptions();
/*  51 */           isActive = SkillTrackerOptionsWindow.this.skillTracker.getTrackedSkills()[number].getIsActive();
/*     */         } 
/*     */       }
/*     */       
/*  55 */       this.drop = new WurmDropDown("drop", value, allSkills);
/*  56 */       this.dropDecimals = new WurmDropDown("dropSkillGain", decimalsValue, this.decimalsOptionList);
/*  57 */       this.array.removeAllComponents();
/*  58 */       this.array.addComponent(this.textPanel);
/*  59 */       this.array.addComponent(SkillTrackerOptionsWindow.this.spacer);
/*  60 */       this.array.addComponent(this.drop);
/*  61 */       this.array.addComponent(SkillTrackerOptionsWindow.this.spacer);
/*  62 */       this.array.addComponent(this.textPaneldecimals);
/*  63 */       this.array.addComponent(SkillTrackerOptionsWindow.this.spacer);
/*  64 */       this.array.addComponent(this.dropDecimals);
/*  65 */       this.array.addComponent(SkillTrackerOptionsWindow.this.spacer);
/*  66 */       this.check.checked = isActive;
/*  67 */       this.array.addComponent(this.check);
/*     */     }
/*     */ 
/*     */     
/*     */     private int getValueFromList(String skillName, String[] allSkills) {
/*  72 */       for (int i = 0; i < allSkills.length; i++) {
/*     */         
/*  74 */         if (skillName.equals(allSkills[i]))
/*     */         {
/*  76 */           return i;
/*     */         }
/*     */       } 
/*     */       
/*  80 */       return 0;
/*     */     }
/*     */ 
/*     */     
/*     */     public WurmArrayPanel<FlexComponent> getArray() {
/*  85 */       return this.array;
/*     */     }
/*     */ 
/*     */     
/*     */     public WCheckBox getCheckBox() {
/*  90 */       return this.check;
/*     */     }
/*     */ 
/*     */     
/*     */     public WurmDropDown getDropDown() {
/*  95 */       return this.drop;
/*     */     }
/*     */ 
/*     */     
/*     */     public WurmDropDown getDropDecimals() {
/* 100 */       return this.dropDecimals;
/*     */     }
/*     */     public WurmInputField getSkillTrackerName() {
/* 103 */       return SkillTrackerOptionsWindow.this.skillTrackerName;
/*     */     } public WurmTextPanel getTextPanel() {
/* 105 */       return this.textPanel;
/*     */     } public WurmTextPanel getTextPaneldecimals() {
/* 107 */       return this.textPaneldecimals;
/*     */     }
/*     */   }
/* 110 */   private Entity[] entityList = new Entity[10];
/*     */   
/*     */   private WurmArrayPanel<FlexComponent> okeyCancelArray;
/*     */   
/*     */   private WurmArrayPanel<FlexComponent> arrayResult;
/*     */   private WButton cancel;
/*     */   private WButton ok;
/*     */   private WCheckBox checkShowProgToLevel;
/* 118 */   private WurmBorderPanel main = new WurmBorderPanel("Main");
/*     */   
/*     */   protected final SkillTracker skillTracker;
/* 121 */   protected final WurmPanel spacer = new WurmPanel(10, 10, false);
/* 122 */   protected final WurmPanel bigspacer = new WurmPanel(100, 10, false);
/*     */   
/*     */   private WurmArrayPanel<FlexComponent> skilltrackerNameArray;
/*     */   
/*     */   private WurmTextPanel skillTrackerNamePanel;
/*     */   
/*     */   private WurmInputField skillTrackerName;
/*     */   private int currentArrangement;
/*     */   public static final int MAX_CHARACTERS = 24;
/*     */   
/*     */   public SkillTrackerOptionsWindow(SkillTracker skillProgression) {
/* 133 */     super("SkillTrackerOptionsWindow");
/* 134 */     setTitle("Skill Tracker Options");
/* 135 */     setInitialSize(380, 360, false);
/* 136 */     this.skillTracker = skillProgression;
/*     */     
/* 138 */     this.ok = new WButton("Ok", this);
/* 139 */     this.cancel = new WButton("Cancel", this);
/* 140 */     this.checkShowProgToLevel = new WCheckBox("Show progress to next level");
/* 141 */     this.checkShowProgToLevel.setSize(200, 10);
/*     */     
/* 143 */     this.skilltrackerNameArray = new WurmArrayPanel<>(1);
/* 144 */     this.skillTrackerNamePanel = new WurmTextPanel("Skill tracker name", false);
/* 145 */     this.skillTrackerNamePanel.text = TextFont.getBoldText();
/* 146 */     this.skillTrackerNamePanel.addLine("Skill tracker name");
/* 147 */     this.skillTrackerName = new WurmInputField("Skill tracker name", this, 1, 24);
/* 148 */     this.skillTrackerName.prompt = "";
/*     */     int i;
/* 150 */     for (i = 0; i < this.entityList.length; i++)
/*     */     {
/* 152 */       this.entityList[i] = new Entity((i + 1) + ": Skill");
/*     */     }
/*     */     
/* 155 */     this.okeyCancelArray = new WurmArrayPanel<>(1);
/* 156 */     this.okeyCancelArray.addComponent(this.spacer);
/* 157 */     this.okeyCancelArray.addComponent(this.ok);
/* 158 */     this.okeyCancelArray.addComponent(this.spacer);
/* 159 */     this.okeyCancelArray.addComponent(this.cancel);
/*     */     
/* 161 */     this.okeyCancelArray.addComponent(this.bigspacer);
/* 162 */     this.checkShowProgToLevel.checked = this.skillTracker.getIsShowingProgToLevel();
/* 163 */     this.okeyCancelArray.addComponent(this.checkShowProgToLevel);
/*     */ 
/*     */     
/* 166 */     this.arrayResult = new WurmArrayPanel<>(0);
/* 167 */     this.arrayResult.addComponent(this.spacer);
/* 168 */     for (i = 0; i < this.entityList.length; i++) {
/*     */       
/* 170 */       this.arrayResult.addComponent(this.entityList[i].getArray());
/* 171 */       this.arrayResult.addComponent(this.spacer);
/*     */     } 
/*     */     
/* 174 */     this.arrayResult.addComponent(this.okeyCancelArray);
/*     */     
/* 176 */     this.main.setComponent(this.arrayResult, 0);
/*     */     
/* 178 */     setComponent(this.main);
/*     */   }
/*     */ 
/*     */   
/*     */   private WurmArrayPanel<FlexComponent> generateEntityPanels() {
/* 183 */     WurmArrayPanel<FlexComponent> skillLabels = new WurmArrayPanel<>(0);
/* 184 */     WurmArrayPanel<FlexComponent> skillDropdown = new WurmArrayPanel<>(0);
/* 185 */     WurmArrayPanel<FlexComponent> skillDecimalLabel = new WurmArrayPanel<>(0);
/* 186 */     WurmArrayPanel<FlexComponent> skillDecimalDropdown = new WurmArrayPanel<>(0);
/* 187 */     WurmArrayPanel<FlexComponent> skillActive = new WurmArrayPanel<>(0);
/*     */     
/* 189 */     for (int i = 0; i < this.entityList.length; i++) {
/*     */       
/* 191 */       skillLabels.addComponent(this.entityList[i].getTextPanel());
/* 192 */       skillLabels.addComponent(this.spacer);
/*     */       
/* 194 */       skillDropdown.addComponent(this.entityList[i].getDropDown());
/* 195 */       skillDropdown.addComponent(this.spacer);
/*     */       
/* 197 */       skillDecimalLabel.addComponent(this.entityList[i].getTextPaneldecimals());
/* 198 */       skillDecimalLabel.addComponent(this.spacer);
/*     */       
/* 200 */       skillDecimalDropdown.addComponent(this.entityList[i].getDropDecimals());
/* 201 */       skillDecimalDropdown.addComponent(this.spacer);
/*     */       
/* 203 */       skillActive.addComponent(this.entityList[i].getCheckBox());
/* 204 */       skillActive.addComponent(this.spacer);
/*     */     } 
/*     */     
/* 207 */     WurmArrayPanel<FlexComponent> allEntities = new WurmArrayPanel<>(1);
/* 208 */     allEntities.addComponent(skillLabels);
/* 209 */     allEntities.addComponent(this.spacer);
/* 210 */     allEntities.addComponent(skillDropdown);
/* 211 */     allEntities.addComponent(this.spacer);
/* 212 */     allEntities.addComponent(skillDecimalLabel);
/* 213 */     allEntities.addComponent(this.spacer);
/* 214 */     allEntities.addComponent(skillDecimalDropdown);
/* 215 */     allEntities.addComponent(this.spacer);
/* 216 */     allEntities.addComponent(skillActive);
/*     */     
/* 218 */     return allEntities;
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateSkillList(String[] allSkills, int currentArrangement) {
/* 223 */     this.currentArrangement = currentArrangement;
/*     */     
/* 225 */     if (allSkills != null) {
/*     */       
/* 227 */       this.okeyCancelArray.removeAllComponents();
/* 228 */       this.arrayResult.removeAllComponents();
/* 229 */       this.skilltrackerNameArray.removeAllComponents();
/*     */       
/* 231 */       for (int i = 0; i < this.entityList.length; i++)
/*     */       {
/* 233 */         this.entityList[i].update(i, allSkills);
/*     */       }
/*     */ 
/*     */       
/* 237 */       this.skillTrackerName.setText(PlayerData.skillTrackerNames[currentArrangement]);
/* 238 */       this.arrayResult.addComponent(this.spacer);
/* 239 */       this.skilltrackerNameArray.addComponent(this.skillTrackerNamePanel);
/* 240 */       this.skilltrackerNameArray.addComponent(this.spacer);
/* 241 */       this.skilltrackerNameArray.addComponent(this.skillTrackerName);
/* 242 */       this.arrayResult.addComponent(this.skilltrackerNameArray);
/* 243 */       this.arrayResult.addComponent(this.spacer);
/*     */ 
/*     */       
/* 246 */       this.arrayResult.addComponent(generateEntityPanels());
/*     */ 
/*     */       
/* 249 */       this.okeyCancelArray.addComponent(this.ok);
/* 250 */       this.okeyCancelArray.addComponent(this.spacer);
/* 251 */       this.okeyCancelArray.addComponent(this.cancel);
/* 252 */       this.okeyCancelArray.addComponent(this.spacer);
/* 253 */       this.okeyCancelArray.addComponent(this.checkShowProgToLevel);
/* 254 */       this.arrayResult.addComponent(this.okeyCancelArray);
/*     */       
/* 256 */       this.main.setComponent(this.arrayResult, 0);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void buttonPressed(WButton button) {}
/*     */ 
/*     */ 
/*     */   
/*     */   private void setSkills(int addToid, WurmDropDown currentDrop, int position, boolean isActive, WurmDropDown decimalsDropDown) {
/* 268 */     SkillLogic currentSkill = this.skillTracker.getSkills().get(currentDrop.getValue());
/* 269 */     if (currentSkill != null)
/*     */     {
/* 271 */       if (addToid >= 0 && addToid < (this.skillTracker.getTrackedSkills()).length)
/*     */       {
/* 273 */         if (this.skillTracker.getTrackedSkills()[addToid] == null) {
/*     */           
/* 275 */           this.skillTracker.getTrackedSkills()[addToid] = new SkillTrackerInfo(currentSkill, position, isActive, decimalsDropDown.getValue());
/* 276 */           this.skillTracker.getTrackedSkills()[addToid].setSkillRenderText(this.skillTracker.getSkillText(this.skillTracker.getTrackedSkills()[addToid]));
/*     */         }
/*     */         else {
/*     */           
/* 280 */           this.skillTracker.getTrackedSkills()[addToid].setSkill(currentSkill);
/* 281 */           this.skillTracker.getTrackedSkills()[addToid].setPosition(position);
/* 282 */           this.skillTracker.getTrackedSkills()[addToid].setDecimalsOptions(decimalsDropDown.getValue());
/* 283 */           this.skillTracker.getTrackedSkills()[addToid].setSkillRenderText(this.skillTracker.getSkillText(this.skillTracker.getTrackedSkills()[addToid]));
/*     */         } 
/*     */       }
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   private void removeAllSkill() {
/* 291 */     for (int i = 0; i < (this.skillTracker.getTrackedSkills()).length; i++)
/*     */     {
/* 293 */       this.skillTracker.getTrackedSkills()[i] = null;
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void saveSkilltrackerName(String input) {
/* 300 */     PlayerData.skillTrackerNames[this.currentArrangement] = input;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void buttonClicked(WButton button) {
/* 306 */     if (button.equals(this.ok)) {
/*     */       
/* 308 */       okClicked("");
/*     */     }
/* 310 */     else if (button.equals(this.cancel)) {
/*     */       
/* 312 */       cancelClicked();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void okClicked(String input) {
/* 319 */     removeAllSkill();
/*     */     
/* 321 */     int skillsToShow = 0;
/* 322 */     for (int i = 0; i < this.entityList.length; i++) {
/*     */       
/* 324 */       setSkills(i, this.entityList[i].getDropDown(), skillsToShow, (this.entityList[i].getCheckBox()).checked, this.entityList[i].getDropDecimals());
/* 325 */       if ((this.entityList[i].getCheckBox()).checked)
/*     */       {
/* 327 */         skillsToShow++;
/*     */       }
/*     */     } 
/* 330 */     this.skillTracker.setIsShowingProgToLevel(this.checkShowProgToLevel.checked);
/*     */     
/* 332 */     this.skillTracker.changeSkillsToShow(skillsToShow);
/*     */     
/* 334 */     this.skillTracker.reloadSkills();
/*     */     
/* 336 */     this.skillTracker.updateGauges(null, true);
/*     */     
/* 338 */     PlayerData.skillTrackerShowProgressToLevel = Boolean.valueOf(this.checkShowProgToLevel.checked).toString();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 344 */     if (this.skillTrackerName.getText().isEmpty()) {
/* 345 */       saveSkilltrackerName(input);
/*     */     } else {
/* 347 */       saveSkilltrackerName(this.skillTrackerName.getText());
/*     */     } 
/* 349 */     hud.removeComponent(this);
/*     */   }
/*     */ 
/*     */   
/*     */   private void cancelClicked() {
/* 354 */     hud.removeComponent(this);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void closePressed() {
/* 360 */     hud.removeComponent(this);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void handleEscape(WurmInputField input) {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void handleInput(String input) {
/* 372 */     okClicked(input);
/*     */   }
/*     */   
/*     */   public void handleInputChanged(WurmInputField field, String input) {}
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\SkillTrackerOptionsWindow.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */