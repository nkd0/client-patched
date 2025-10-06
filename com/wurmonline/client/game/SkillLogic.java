/*     */ package com.wurmonline.client.game;
/*     */ 
/*     */ import com.wurmonline.client.options.Options;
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
/*     */ public final class SkillLogic
/*     */ {
/*     */   static final int ROOT_SKILL_PARENT_ID = 18;
/*     */   private final long id;
/*     */   private final long parentId;
/*     */   private final String name;
/*     */   private float value;
/*     */   private float epicEffectiveValue;
/*     */   private float valueChange;
/*     */   private float latestStaggeredValue;
/*     */   private final float initialValue;
/*     */   private float maxValue;
/*     */   private byte affinities;
/*     */   private final World world;
/*     */   private final boolean isFavor;
/*     */   private final boolean isAlignment;
/*     */   private final boolean isFighting;
/*     */   private final boolean isFaith;
/*     */   
/*     */   public SkillLogic(World aWorld, long aId, long aParentId, String aName, float aValue, float aMaxValue, byte aAffinities) {
/*  60 */     this.world = aWorld;
/*  61 */     this.id = aId;
/*  62 */     this.parentId = aParentId;
/*  63 */     this.name = aName;
/*  64 */     this.value = aValue;
/*  65 */     this.epicEffectiveValue = 2.0F * this.value - this.value * this.value / 100.0F;
/*  66 */     this.initialValue = aValue;
/*  67 */     this.latestStaggeredValue = aValue;
/*  68 */     this.maxValue = aMaxValue;
/*  69 */     this.affinities = aAffinities;
/*     */     
/*  71 */     this.isFavor = "favor".equalsIgnoreCase(this.name);
/*  72 */     this.isFighting = "fighting".equalsIgnoreCase(this.name);
/*  73 */     this.isAlignment = "alignment".equalsIgnoreCase(this.name);
/*  74 */     this.isFaith = "faith".equalsIgnoreCase(this.name);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void setValue(float newValue) {
/*  84 */     if (this.value == newValue) {
/*     */       return;
/*     */     }
/*     */ 
/*     */     
/*  89 */     float oldValue = this.value;
/*  90 */     this.valueChange = newValue - oldValue;
/*  91 */     this.value = newValue;
/*  92 */     this.epicEffectiveValue = Math.min(2.0F * newValue - newValue * newValue / 100.0F, 100.0F);
/*     */     
/*  94 */     if (this.value > this.maxValue)
/*     */     {
/*     */       
/*  97 */       this.maxValue = this.value;
/*     */     }
/*     */     
/* 100 */     checkStaggeredUpdate(); } private void checkStaggeredUpdate() {
/*     */     int newInt, oldInt;
/*     */     float delta;
/*     */     String change;
/*     */     int skillprec, prec;
/* 105 */     if (isSilentUpdate()) {
/*     */       return;
/*     */     }
/*     */ 
/*     */     
/* 110 */     String notif = null;
/* 111 */     boolean increase = true;
/*     */     
/* 113 */     float floatDelta = this.value - this.latestStaggeredValue;
/*     */     
/* 115 */     switch (Options.skillgainMinimum.value()) {
/*     */ 
/*     */ 
/*     */       
/*     */       case 1:
/* 120 */         newInt = (int)this.value;
/* 121 */         oldInt = (int)this.latestStaggeredValue;
/* 122 */         if (newInt != oldInt) {
/*     */           
/* 124 */           notif = " to " + newInt;
/* 125 */           increase = (newInt > oldInt);
/*     */         } 
/*     */         break;
/*     */       case 2:
/* 129 */         if (Math.abs(floatDelta) < 0.1D) {
/*     */           break;
/*     */         }
/*     */ 
/*     */       
/*     */       case 3:
/* 135 */         if (Math.abs(floatDelta) < 0.01D) {
/*     */           break;
/*     */         }
/*     */ 
/*     */       
/*     */       case 4:
/* 141 */         if (Math.abs(floatDelta) < 0.001D) {
/*     */           break;
/*     */         }
/*     */ 
/*     */       
/*     */       case 5:
/* 147 */         delta = Math.abs(floatDelta);
/*     */ 
/*     */ 
/*     */         
/* 151 */         if (delta > 1.0E-4D) {
/*     */           
/* 153 */           change = String.format("%.4f", new Object[] { Float.valueOf(delta) });
/* 154 */           skillprec = 4;
/*     */         }
/*     */         else {
/*     */           
/* 158 */           change = String.format("%.6f", new Object[] { Float.valueOf(delta) });
/* 159 */           skillprec = 6;
/*     */         } 
/*     */         
/* 162 */         prec = (skillprec >= 3) ? skillprec : 3;
/* 163 */         notif = String.format("by " + change + " to %." + prec + "f", new Object[] { Float.valueOf(this.value) });
/* 164 */         increase = (floatDelta > 0.0F);
/*     */         break;
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 170 */     if (notif != null) {
/*     */       
/* 172 */       this.latestStaggeredValue = this.value;
/* 173 */       if (increase) {
/*     */         
/* 175 */         this.world.getHud().textMessage(":Skills", 0.8F, 1.0F, 0.8F, 
/* 176 */             String.format("%s increased %s", new Object[] { getName(), notif }));
/*     */       }
/*     */       else {
/*     */         
/* 180 */         this.world.getHud().textMessage(":Skills", 1.0F, 0.8F, 0.8F, 
/* 181 */             String.format("%s decreased %s", new Object[] { getName(), notif }));
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public float getValue() {
/* 188 */     return this.value;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setAffinities(byte newAffinities) {
/* 198 */     if (this.affinities == newAffinities) {
/*     */       return;
/*     */     }
/*     */ 
/*     */     
/* 203 */     if (this.affinities < newAffinities) {
/*     */       
/* 205 */       this.world.getHud().textMessage(":Skills", 0.8F, 1.0F, 0.8F, 
/* 206 */           String.format("%s has increased to rank %d affinity", new Object[] { getName(), Byte.valueOf(newAffinities) }));
/*     */     }
/*     */     else {
/*     */       
/* 210 */       this.world.getHud().textMessage(":Skills", 1.0F, 0.8F, 0.8F, 
/* 211 */           String.format("%s has decreased to rank %d affinity", new Object[] { getName(), Byte.valueOf(newAffinities) }));
/*     */     } 
/*     */     
/* 214 */     this.affinities = newAffinities;
/*     */   }
/*     */ 
/*     */   
/*     */   public short getAffinities() {
/* 219 */     return (short)this.affinities;
/*     */   }
/*     */ 
/*     */   
/*     */   public long getId() {
/* 224 */     return this.id;
/*     */   }
/*     */ 
/*     */   
/*     */   long getParentId() {
/* 229 */     return this.parentId;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getName() {
/* 234 */     return this.name;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getMaxValue() {
/* 239 */     return this.maxValue;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public float getValueChange() {
/* 245 */     return this.valueChange;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public float getTotalValueChange() {
/* 251 */     return this.value - this.initialValue;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isSilentUpdate() {
/* 256 */     return ((this.isFavor && Options.hideFavorSkillgain.value()) || (this.isAlignment && Options.hideAlignmentSkillgain
/* 257 */       .value()));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean hasEffectiveValue() {
/* 262 */     if (this.world.isServerEpic() && !this.isFighting) {
/*     */       
/* 264 */       SkillLogic skillLogic = this.world.getPlayer().getSkillSet().getRootSkill(this);
/* 265 */       if (skillLogic != null)
/*     */       {
/* 267 */         return "skills".equalsIgnoreCase(skillLogic.getName());
/*     */       }
/*     */     } 
/*     */     
/* 271 */     return false;
/*     */   }
/*     */   
/*     */   public boolean hasNoMaxValue() {
/* 275 */     return (this.isAlignment || this.isFaith || this.isFavor || this.isFighting);
/*     */   }
/*     */ 
/*     */   
/*     */   public float getEffectiveValue() {
/* 280 */     return this.world.isServerEpic() ? this.epicEffectiveValue : this.value;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 286 */     return this.name + ": " + this.value + " " + this.maxValue + " " + this.affinities;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object o) {
/* 292 */     if (o instanceof SkillLogic)
/*     */     {
/* 294 */       return (((SkillLogic)o).id == this.id && ((SkillLogic)o).name.equalsIgnoreCase(this.name));
/*     */     }
/* 296 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 302 */     return (this.name != null) ? this.name.hashCode() : 0;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\game\SkillLogic.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */