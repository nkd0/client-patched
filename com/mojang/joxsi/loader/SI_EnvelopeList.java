/*    */ package com.mojang.joxsi.loader;
/*    */ 
/*    */ import java.util.Iterator;
/*    */ 
/*    */ 
/*    */ public class SI_EnvelopeList
/*    */   extends Template
/*    */ {
/*    */   public int nEnvelopes;
/*    */   public SI_Envelope[] envelopes;
/*    */   
/*    */   public void parse(RawTemplate rawtemplate) {
/* 13 */     Iterator iterator = rawtemplate.values.iterator();
/* 14 */     this.nEnvelopes = ((Integer)iterator.next()).intValue();
/* 15 */     this.envelopes = new SI_Envelope[this.nEnvelopes];
/* 16 */     for (int i = 0; i < this.nEnvelopes; i++)
/* 17 */       this.envelopes[i] = (SI_Envelope)iterator.next(); 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\mojang\joxsi\loader\SI_EnvelopeList.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */