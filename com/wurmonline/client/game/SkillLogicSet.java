/*     */ package com.wurmonline.client.game;
/*     */ 
/*     */ import com.wurmonline.client.WurmClientBase;
/*     */ import com.wurmonline.client.util.Computer;
/*     */ import java.io.File;
/*     */ import java.io.FileNotFoundException;
/*     */ import java.io.PrintStream;
/*     */ import java.text.DateFormat;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class SkillLogicSet
/*     */ {
/*  19 */   private static final Map<String, SkillLogic> global_names_skills = new HashMap<>();
/*     */   
/*  21 */   private final Map<Long, SkillLogic> skills = new HashMap<>();
/*  22 */   private final List<SkillListener> skillListeners = new ArrayList<>();
/*     */ 
/*     */   
/*     */   SkillLogicSet() {
/*  26 */     WurmClientBase.getProfileManager().registerSkillSet(this);
/*     */   }
/*     */ 
/*     */   
/*     */   public void addSkillListener(SkillListener skillListener) {
/*  31 */     this.skillListeners.add(skillListener);
/*     */   }
/*     */ 
/*     */   
/*     */   SkillLogic getSkill(long id) {
/*  36 */     return this.skills.get(Long.valueOf(id));
/*     */   }
/*     */ 
/*     */   
/*     */   public SkillLogic getParentSkill(long id) {
/*  41 */     SkillLogic skill = this.skills.get(Long.valueOf(id));
/*  42 */     return this.skills.get(Long.valueOf(skill.getParentId()));
/*     */   }
/*     */ 
/*     */   
/*     */   public SkillLogic getRootSkill(SkillLogic skill) {
/*  47 */     SkillLogic parent = this.skills.get(Long.valueOf(skill.getParentId()));
/*  48 */     SkillLogic lastParent = null;
/*     */     
/*  50 */     while (parent != null) {
/*     */       
/*  52 */       lastParent = parent;
/*  53 */       parent = this.skills.get(Long.valueOf(parent.getParentId()));
/*     */     } 
/*     */     
/*  56 */     return lastParent;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float getSkillValue(String name) {
/*  66 */     if (global_names_skills.containsKey(name.toLowerCase()))
/*  67 */       return ((SkillLogic)global_names_skills.get(name.toLowerCase())).getValue(); 
/*  68 */     return 0.0F;
/*     */   }
/*     */ 
/*     */   
/*     */   public void addSkill(SkillLogic skill) {
/*  73 */     this.skills.put(Long.valueOf(skill.getId()), skill);
/*  74 */     global_names_skills.put(skill.getName().toLowerCase(), skill);
/*  75 */     for (int i = 0; i < this.skillListeners.size(); i++)
/*     */     {
/*  77 */       ((SkillListener)this.skillListeners.get(i)).skillGained(skill);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   void clear() {
/*  83 */     this.skills.clear();
/*  84 */     global_names_skills.clear();
/*  85 */     for (int i = 0; i < this.skillListeners.size(); i++)
/*     */     {
/*  87 */       ((SkillListener)this.skillListeners.get(i)).skillsCleared();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateSkill(long id, float newValue, byte newAfinities) {
/*  93 */     SkillLogic skill = getSkill(id);
/*  94 */     if (skill != null) {
/*     */       
/*  96 */       skill.setValue(newValue);
/*  97 */       skill.setAffinities(newAfinities);
/*  98 */       for (int i = 0; i < this.skillListeners.size(); i++)
/*     */       {
/* 100 */         ((SkillListener)this.skillListeners.get(i)).skillUpdated(skill);
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public void dumpToFile() {
/*     */     PrintStream ps;
/* 107 */     File skillDumpFile = WurmClientBase.getProfileManager().getSkillDumpFile();
/*     */ 
/*     */     
/*     */     try {
/* 111 */       ps = new PrintStream(skillDumpFile);
/*     */     }
/* 113 */     catch (FileNotFoundException e) {
/*     */       
/* 115 */       System.out.println("Could not access skill file for writing: " + e.toString());
/*     */       return;
/*     */     } 
/* 118 */     ps.println("Skills dumped at " + DateFormat.getDateInstance().format(new Date()));
/* 119 */     ps.println("-----");
/*     */     
/* 121 */     List<SkillLogic> allSkills = new ArrayList<>(this.skills.values());
/* 122 */     dumpRecursive(ps, 18L, allSkills, "");
/*     */     
/* 124 */     ps.close();
/* 125 */     System.out.println("Dumped skills to " + Computer.filterUsername(skillDumpFile.toString()));
/*     */   }
/*     */ 
/*     */   
/*     */   private void dumpRecursive(PrintStream ps, long parentId, List<SkillLogic> allSkills, String indent) {
/* 130 */     for (SkillLogic skill : allSkills) {
/*     */       
/* 132 */       if (skill.getParentId() == parentId) {
/*     */         
/* 134 */         ps.println(indent + skill.toString());
/* 135 */         dumpRecursive(ps, skill.getId(), allSkills, indent + "   ");
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static SkillLogic getSkill(String skillName) {
/* 142 */     return global_names_skills.get(skillName.toLowerCase());
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\game\SkillLogicSet.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */