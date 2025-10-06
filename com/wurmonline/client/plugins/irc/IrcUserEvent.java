/*    */ package com.wurmonline.client.plugins.irc;
/*    */ 
/*    */ import com.wurmonline.client.renderer.gui.IrcWindowComponent;
/*    */ 
/*    */ public class IrcUserEvent
/*    */   implements IrcEvent
/*    */ {
/*    */   private final String channel;
/*    */   private final IrcUser user;
/*    */   private final boolean add;
/*    */   
/*    */   public IrcUserEvent(String channel, IrcUser user, boolean add) {
/* 13 */     this.channel = channel;
/* 14 */     this.user = user;
/* 15 */     this.add = add;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void process(IrcWindowComponent window) {
/* 21 */     if (this.add) {
/* 22 */       window.addUser(this.channel, this.user);
/*    */     } else {
/* 24 */       window.removeUser(this.channel, this.user);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\plugins\irc\IrcUserEvent.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */