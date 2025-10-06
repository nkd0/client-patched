/*    */ package com.wurmonline.client.renderer.gui.valreifight;
/*    */ 
/*    */ public class FightActions
/*    */ {
/*    */   public static abstract class FightAction
/*    */   {
/*    */     public long duration;
/*    */   }
/*    */   
/*    */   public static class MoveAction
/*    */     extends FightAction {
/*    */     public long fighterId;
/*    */     public int xPos;
/*    */     public int yPos;
/*    */     
/*    */     public MoveAction(long fighterId, int xPos, int yPos) {
/* 17 */       this.fighterId = fighterId;
/* 18 */       this.xPos = xPos;
/* 19 */       this.yPos = yPos;
/* 20 */       this.duration = 1000L;
/*    */     }
/*    */   }
/*    */   
/*    */   public static class MeleeAction extends FightAction {
/*    */     public long fighterId;
/*    */     public long defenderId;
/*    */     public byte success;
/*    */     public float damage;
/*    */     
/*    */     public MeleeAction(long fighterId, long defenderId, byte success, float damage) {
/* 31 */       this.fighterId = fighterId;
/* 32 */       this.defenderId = defenderId;
/* 33 */       this.success = success;
/* 34 */       this.damage = damage;
/* 35 */       this.duration = 3000L;
/*    */     }
/*    */   }
/*    */   
/*    */   public static class RangedAction extends FightAction {
/*    */     public long fighterId;
/*    */     public long defenderId;
/*    */     public byte success;
/*    */     public float damage;
/*    */     
/*    */     public RangedAction(long fighterId, long defenderId, byte success, float damage) {
/* 46 */       this.fighterId = fighterId;
/* 47 */       this.defenderId = defenderId;
/* 48 */       this.success = success;
/* 49 */       this.damage = damage;
/* 50 */       this.duration = 3000L;
/*    */     }
/*    */   }
/*    */   
/*    */   public static class SpellAction extends FightAction {
/*    */     public long fighterId;
/*    */     public long defenderId;
/*    */     public byte spellType;
/*    */     public byte success;
/*    */     public float damage;
/*    */     
/*    */     public SpellAction(long fighterId, long defenderId, byte spellType, byte success, float damage) {
/* 62 */       this.fighterId = fighterId;
/* 63 */       this.defenderId = defenderId;
/* 64 */       this.spellType = spellType;
/* 65 */       this.success = success;
/* 66 */       this.damage = damage;
/* 67 */       this.duration = 2000L;
/*    */     }
/*    */   }
/*    */   
/*    */   public static class StartTurnAction extends FightAction {
/*    */     public long fighterId;
/*    */     public long defenderId;
/*    */     public byte spellType;
/*    */     public byte success;
/*    */     public float damage;
/*    */     
/*    */     public StartTurnAction(long fighterId, long defenderId, byte spellType, byte success, float damage) {
/* 79 */       this.fighterId = fighterId;
/* 80 */       this.defenderId = defenderId;
/* 81 */       this.spellType = spellType;
/* 82 */       this.success = success;
/* 83 */       this.damage = damage;
/*    */     }
/*    */   }
/*    */   
/*    */   public static class EndFightAction extends FightAction {
/*    */     public long winnerId;
/*    */     
/*    */     public EndFightAction(long winnerId) {
/* 91 */       this.winnerId = winnerId;
/* 92 */       this.duration = 1000L;
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\valreifight\FightActions.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */