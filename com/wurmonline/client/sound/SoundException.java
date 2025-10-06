/*    */ package com.wurmonline.client.sound;
/*    */ 
/*    */ import com.wurmonline.shared.exceptions.WurmClientException;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class SoundException
/*    */   extends WurmClientException
/*    */ {
/*    */   public SoundException(String aMessage, Throwable aCause) {
/* 13 */     super(aMessage, aCause);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public SoundException(Throwable aCause) {
/* 21 */     super(aCause);
/*    */   }
/*    */ 
/*    */   
/*    */   public SoundException(String reason) {
/* 26 */     super(reason);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\sound\SoundException.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */