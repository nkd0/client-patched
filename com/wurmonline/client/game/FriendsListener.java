package com.wurmonline.client.game;

public interface FriendsListener {
  void friendUpdated(Friend paramFriend);
  
  void friendRemoved(Friend paramFriend);
  
  void friendAdded(Friend paramFriend);
  
  void clearFriendsList();
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\game\FriendsListener.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */