/*    */ package com.wurmonline.client.plugins.irc;
/*    */ 
/*    */ import com.wurmonline.client.renderer.gui.IrcWindowComponent;
/*    */ import com.wurmonline.shared.util.MulticolorLineSegment;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class IrcColoredMessageEvent
/*    */   implements IrcEvent
/*    */ {
/*    */   private final String channel;
/*    */   private final List<MulticolorLineSegment> segments;
/*    */   private final boolean isChatMessage;
/*    */   
/*    */   IrcColoredMessageEvent(String channel, List<MulticolorLineSegment> segments, boolean isChatMessage) {
/* 17 */     this.channel = channel;
/* 18 */     this.segments = segments;
/* 19 */     this.isChatMessage = isChatMessage;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void process(IrcWindowComponent window) {
/* 25 */     if (!this.channel.equalsIgnoreCase("nickserv"))
/* 26 */       window.addMessage(this.channel, this.segments, this.isChatMessage); 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\plugins\irc\IrcColoredMessageEvent.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */