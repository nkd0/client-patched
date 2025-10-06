/*     */ package com.wurmonline.client.game;
/*     */ 
/*     */ import com.wurmonline.shared.constants.SpellEffectConstants;
/*     */ import java.text.DecimalFormat;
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
/*     */ public final class SpellEffect
/*     */ {
/*     */   private static final int ROOT_SPELLEFFECT_PARENT_ID = 18;
/*     */   private final long id;
/*     */   private String name;
/*     */   private byte type;
/*     */   private byte effectType;
/*     */   private byte influence;
/*     */   private float power;
/*     */   private boolean isTimed;
/*     */   private long endTime;
/*  48 */   private static final DecimalFormat decimalFormat = new DecimalFormat("##0.00");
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
/*     */   public SpellEffect(long aId, String aName, byte aType, byte aEffectType, byte aInfluence, int aDuration, float aPower) {
/*  61 */     this.id = aId;
/*  62 */     updateEffect(aId, aName, aType, aEffectType, aInfluence, aDuration, aPower);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateEffect(long aId, String aName, byte aType, byte aEffectType, byte aInfluence, int aDuration, float aPower) {
/*  68 */     this.name = aName;
/*  69 */     this.type = aType;
/*  70 */     this.effectType = aEffectType;
/*  71 */     this.influence = aInfluence;
/*  72 */     this.power = aPower;
/*  73 */     this.isTimed = SpellEffectConstants.isTimed(aDuration);
/*     */     
/*  75 */     this.endTime = System.currentTimeMillis() / 1000L + aDuration;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   long getId() {
/*  83 */     return this.id;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getName() {
/*  91 */     return this.name;
/*     */   }
/*     */ 
/*     */   
/*     */   public byte getType() {
/*  96 */     return this.type;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public byte getEffectType() {
/* 104 */     return this.effectType;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getTypeString() {
/* 109 */     return SpellEffectConstants.getTypeName(this.effectType);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public byte getInfluence() {
/* 117 */     return this.influence;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getInfluenceString() {
/* 122 */     return SpellEffectConstants.getInfluenceName(this.influence);
/*     */   }
/*     */ 
/*     */   
/*     */   public String getInfluenceSymbol() {
/* 127 */     return SpellEffectConstants.getInfluenceSymbol(this.influence);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float getPower() {
/* 135 */     return this.power;
/*     */   }
/*     */ 
/*     */   
/*     */   public long getEndTime() {
/* 140 */     return this.endTime;
/*     */   }
/*     */ 
/*     */   
/*     */   private int getRemainingTime() {
/* 145 */     if (!this.isTimed)
/*     */     {
/* 147 */       return 0;
/*     */     }
/*     */     
/* 150 */     long delta = this.endTime - System.currentTimeMillis() / 1000L;
/* 151 */     return (int)delta;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getRemainingTimeString() {
/* 156 */     if (!this.isTimed)
/*     */     {
/* 158 */       return "N/A";
/*     */     }
/*     */     
/* 161 */     int time = getRemainingTime();
/*     */     
/* 163 */     int seconds = time % 60;
/* 164 */     time /= 60;
/*     */     
/* 166 */     int minutes = time % 60;
/* 167 */     time /= 60;
/*     */     
/* 169 */     int hours = time % 24;
/* 170 */     time /= 24;
/*     */     
/* 172 */     int days = time;
/*     */     
/* 174 */     if (days > 0)
/*     */     {
/* 176 */       return days + "d " + hours + "h";
/*     */     }
/*     */     
/* 179 */     if (hours > 0)
/*     */     {
/* 181 */       return hours + "h " + minutes + "m";
/*     */     }
/*     */     
/* 184 */     if (minutes > 0)
/*     */     {
/* 186 */       return minutes + "m " + seconds + "s";
/*     */     }
/*     */     
/* 189 */     return seconds + "s";
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 195 */     if (this.isTimed)
/*     */     {
/* 197 */       return this.name + ": " + getInfluenceString() + " effect caused by " + getTypeString() + ". " + getRemainingTimeString() + "  remaining at power: " + decimalFormat.format(this.power);
/*     */     }
/*     */     
/* 200 */     return this.name + ": " + getInfluenceString() + " effect caused by " + getTypeString() + ".  power: " + decimalFormat.format(this.power);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\game\SpellEffect.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */