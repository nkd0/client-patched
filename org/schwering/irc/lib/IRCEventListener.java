package org.schwering.irc.lib;

import java.util.EventListener;

public interface IRCEventListener extends EventListener, IRCConstants {
  void onRegistered();
  
  void onDisconnected();
  
  void onError(String paramString);
  
  void onError(int paramInt, String paramString);
  
  void onInvite(String paramString1, IRCUser paramIRCUser, String paramString2);
  
  void onJoin(String paramString, IRCUser paramIRCUser);
  
  void onKick(String paramString1, IRCUser paramIRCUser, String paramString2, String paramString3);
  
  void onMode(String paramString, IRCUser paramIRCUser, IRCModeParser paramIRCModeParser);
  
  void onMode(IRCUser paramIRCUser, String paramString1, String paramString2);
  
  void onNick(IRCUser paramIRCUser, String paramString);
  
  void onNotice(String paramString1, IRCUser paramIRCUser, String paramString2);
  
  void onPart(String paramString1, IRCUser paramIRCUser, String paramString2);
  
  void onPing(String paramString);
  
  void onPrivmsg(String paramString1, IRCUser paramIRCUser, String paramString2);
  
  void onQuit(IRCUser paramIRCUser, String paramString);
  
  void onReply(int paramInt, String paramString1, String paramString2);
  
  void onTopic(String paramString1, IRCUser paramIRCUser, String paramString2);
  
  void unknown(String paramString1, String paramString2, String paramString3, String paramString4);
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\schwering\irc\lib\IRCEventListener.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */