/*    */ package com.wurmonline.client.game;
/*    */ 
/*    */ import java.util.ArrayList;
/*    */ import java.util.HashMap;
/*    */ import java.util.List;
/*    */ import java.util.Map;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class SpellEffectSet
/*    */ {
/* 16 */   private final Map<Long, SpellEffect> spelleffects = new HashMap<>();
/* 17 */   private final List<SpellEffectListener> spelleffectListeners = new ArrayList<>();
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void addSpellEffectListener(SpellEffectListener spelleffectListener) {
/* 25 */     this.spelleffectListeners.add(spelleffectListener);
/*    */   }
/*    */ 
/*    */   
/*    */   public SpellEffect getSpellEffect(long id) {
/* 30 */     return this.spelleffects.get(Long.valueOf(id));
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean containsSpellEffect(long id) {
/* 35 */     if (this.spelleffects.containsKey(Long.valueOf(id))) {
/* 36 */       return true;
/*    */     }
/* 38 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean containsSpellEffectType(byte type) {
/* 43 */     for (SpellEffect e : this.spelleffects.values()) {
/*    */       
/* 45 */       if (e.getType() == type) {
/* 46 */         return true;
/*    */       }
/*    */     } 
/* 49 */     return false;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void addSpellEffect(SpellEffect spelleffect) {
/* 55 */     if (this.spelleffects.containsKey(Long.valueOf(spelleffect.getId())))
/*    */     {
/* 57 */       removeSpellEffect(spelleffect.getId());
/*    */     }
/*    */     
/* 60 */     this.spelleffects.put(Long.valueOf(spelleffect.getId()), spelleffect);
/* 61 */     for (int i = 0; i < this.spelleffectListeners.size(); i++)
/*    */     {
/* 63 */       ((SpellEffectListener)this.spelleffectListeners.get(i)).spelleffectAdded(spelleffect);
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   public void removeSpellEffect(long id) {
/* 69 */     SpellEffect spelleffect = getSpellEffect(id);
/* 70 */     if (spelleffect != null) {
/*    */       
/* 72 */       this.spelleffects.remove(Long.valueOf(id));
/* 73 */       for (int i = 0; i < this.spelleffectListeners.size(); i++)
/*    */       {
/* 75 */         ((SpellEffectListener)this.spelleffectListeners.get(i)).spelleffectRemoved(spelleffect);
/*    */       }
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   void clear() {
/* 82 */     this.spelleffects.clear();
/* 83 */     for (int i = 0; i < this.spelleffectListeners.size(); i++)
/*    */     {
/* 85 */       ((SpellEffectListener)this.spelleffectListeners.get(i)).spelleffectsCleared();
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\game\SpellEffectSet.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */