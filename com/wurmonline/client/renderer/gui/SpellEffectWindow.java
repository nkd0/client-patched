/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.GameCrashedException;
/*     */ import com.wurmonline.client.game.SpellEffect;
/*     */ import com.wurmonline.client.game.SpellEffectListener;
/*     */ import com.wurmonline.client.game.SpellEffectSet;
/*     */ import com.wurmonline.client.renderer.PickData;
/*     */ import java.util.HashMap;
/*     */ import java.util.Map;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class SpellEffectWindow
/*     */   extends WWindow
/*     */   implements SpellEffectListener
/*     */ {
/*     */   private final WurmTreeList<SpellEffectTreeListItem> spelleffectList;
/*     */   private final Map<SpellEffect, SpellEffectTreeListItem> spelleffectTreeListItems;
/*     */   
/*     */   private static final class SpellEffectTreeListItem
/*     */     extends TreeListItem
/*     */   {
/*  25 */     private static final float[] beneficalColor = new float[] { 0.6F, 1.0F, 0.6F };
/*  26 */     private static final float[] neutralColor = new float[] { 1.0F, 1.0F, 1.0F };
/*  27 */     private static final float[] harmfulColor = new float[] { 1.0F, 0.6F, 0.6F };
/*     */     
/*     */     private static final int DURATION = 0;
/*     */     
/*     */     private static final int POWER = 1;
/*     */     
/*     */     private final SpellEffect spelleffect;
/*     */     private final float[] myColor;
/*     */     
/*     */     SpellEffectTreeListItem(SpellEffect spelleffect) {
/*  37 */       this.spelleffect = spelleffect;
/*     */       
/*  39 */       if (spelleffect.getInfluence() == 0) {
/*  40 */         this.myColor = beneficalColor;
/*  41 */       } else if (spelleffect.getInfluence() == 1) {
/*  42 */         this.myColor = harmfulColor;
/*     */       } else {
/*  44 */         this.myColor = neutralColor;
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/*     */     String getName() {
/*  50 */       return this.spelleffect.getName();
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     String getParameter(int param) {
/*  56 */       switch (param) {
/*     */         
/*     */         case 0:
/*  59 */           return this.spelleffect.getRemainingTimeString();
/*     */         case 1:
/*  61 */           return decimalFormat.format(this.spelleffect.getPower());
/*     */       } 
/*  63 */       GameCrashedException.warn("Unexpected SpTLI parameter " + param);
/*  64 */       return null;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public void getHoverDescription(PickData pd) {
/*  71 */       pd.addText(this.spelleffect.getName() + " is a " + this.spelleffect.getInfluenceString().toLowerCase() + " effect caused by " + this.spelleffect.getTypeString().toLowerCase());
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     void rightClick(int xMouse, int yMouse) {}
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     int compareTo(TreeListItem item, int sortOn) {
/*     */       long delta;
/*  84 */       if (!(item instanceof SpellEffectTreeListItem)) {
/*     */         
/*  86 */         GameCrashedException.warn("Incompatible SpTLI comparison");
/*  87 */         return 0;
/*     */       } 
/*     */       
/*  90 */       SpellEffectTreeListItem other = (SpellEffectTreeListItem)item;
/*     */       
/*  92 */       switch (sortOn) {
/*     */         
/*     */         case -2:
/*  95 */           return this.spelleffect.getName().compareToIgnoreCase(other.spelleffect.getName());
/*     */         case 0:
/*  97 */           delta = this.spelleffect.getEndTime() - other.spelleffect.getEndTime();
/*  98 */           return (delta > 0L) ? 1 : ((delta < 0L) ? -1 : 0);
/*     */         case 1:
/* 100 */           return Float.compare(this.spelleffect.getPower(), other.spelleffect.getPower());
/*     */       } 
/* 102 */       GameCrashedException.warn("Unexpected SpTLI sort " + sortOn);
/* 103 */       return 0;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public float getR() {
/* 110 */       return this.myColor[0];
/*     */     }
/*     */ 
/*     */     
/*     */     public float getG() {
/* 115 */       return this.myColor[1];
/*     */     }
/*     */ 
/*     */     
/*     */     public float getB() {
/* 120 */       return this.myColor[2];
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   SpellEffectWindow(SpellEffectSet spellSet) {
/* 130 */     super("Spell effect window");
/* 131 */     setTitle("Spell Effects");
/*     */     
/* 133 */     int pwrWidth = this.text.getWidth("100000.00") + 4;
/* 134 */     int durWidth = this.text.getWidth("222h 22m") + 4;
/* 135 */     int[] cols = { durWidth, pwrWidth };
/*     */     
/* 137 */     String[] colNames = { "Duration", "Power" };
/*     */     
/* 139 */     this.spelleffectList = new WurmTreeList<>("Spell treelist", cols, colNames);
/* 140 */     this.spelleffectTreeListItems = new HashMap<>();
/* 141 */     setComponent(this.spelleffectList);
/*     */     
/* 143 */     spellSet.addSpellEffectListener(this);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void spelleffectAdded(SpellEffect spelleffect) {
/* 149 */     SpellEffectTreeListItem stli = new SpellEffectTreeListItem(spelleffect);
/*     */     
/* 151 */     this.spelleffectTreeListItems.put(spelleffect, stli);
/* 152 */     this.spelleffectList.addTreeListItem(stli, null);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void spelleffectRemoved(SpellEffect spelleffect) {
/* 158 */     this.spelleffectList.removeTreeListItem(this.spelleffectTreeListItems.get(spelleffect));
/* 159 */     this.spelleffectTreeListItems.remove(spelleffect);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void closePressed() {
/* 165 */     hud.toggleSpellEffectsVisible();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void spelleffectsCleared() {
/* 171 */     this.spelleffectList.clear();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\SpellEffectWindow.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */