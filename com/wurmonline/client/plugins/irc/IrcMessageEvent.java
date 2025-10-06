/*    */ package com.wurmonline.client.plugins.irc;
/*    */ 
/*    */ import com.wurmonline.client.renderer.gui.IrcWindowComponent;
/*    */ 
/*    */ public class IrcMessageEvent
/*    */   implements IrcEvent
/*    */ {
/*    */   private final String channel;
/*    */   private final float[] color;
/*    */   private final String string;
/*    */   private final boolean isChatMessage;
/*    */   private final boolean isQuery;
/*    */   
/*    */   IrcMessageEvent(String channel, float[] color, String string, boolean isChatMessage, boolean isQuery) {
/* 15 */     this.channel = channel;
/* 16 */     this.color = color;
/* 17 */     this.string = string;
/* 18 */     this.isChatMessage = isChatMessage;
/* 19 */     this.isQuery = isQuery;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void process(IrcWindowComponent window) {
/* 25 */     if (!this.channel.equalsIgnoreCase("nickserv"))
/* 26 */       window.addMessage(this.color, this.channel, this.string, this.isChatMessage, this.isQuery); 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\plugins\irc\IrcMessageEvent.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */