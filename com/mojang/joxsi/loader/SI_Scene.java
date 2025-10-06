/*    */ package com.mojang.joxsi.loader;
/*    */ 
/*    */ import java.util.Iterator;
/*    */ 
/*    */ 
/*    */ public class SI_Scene
/*    */   extends Template
/*    */ {
/*    */   public String timing;
/*    */   public float start;
/*    */   public float end;
/*    */   public float frameRate;
/*    */   
/*    */   public void parse(RawTemplate rawtemplate) {
/* 15 */     Iterator iterator = rawtemplate.values.iterator();
/* 16 */     this.timing = iterator.next();
/* 17 */     this.start = ((Number)iterator.next()).floatValue();
/* 18 */     this.end = ((Number)iterator.next()).floatValue();
/* 19 */     this.frameRate = ((Number)iterator.next()).floatValue();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\mojang\joxsi\loader\SI_Scene.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */