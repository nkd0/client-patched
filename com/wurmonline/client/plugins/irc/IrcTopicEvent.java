/*    */ package com.wurmonline.client.plugins.irc;
/*    */ 
/*    */ import com.wurmonline.client.renderer.gui.IrcWindowComponent;
/*    */ 
/*    */ public class IrcTopicEvent
/*    */   implements IrcEvent
/*    */ {
/*    */   private final String channel;
/*    */   private final String topic;
/*    */   
/*    */   public IrcTopicEvent(String channel, String topic) {
/* 12 */     this.channel = channel;
/* 13 */     this.topic = topic;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void process(IrcWindowComponent window) {
/* 19 */     window.setTopic(this.channel, this.topic);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\plugins\irc\IrcTopicEvent.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */