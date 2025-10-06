/*     */ package com.wurmonline.client.game;
/*     */ 
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.shared.constants.PlayerOnlineStatus;
/*     */ import java.util.ArrayList;
/*     */ import java.util.LinkedList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class FriendsManager
/*     */ {
/*  18 */   private static final FriendsManager instance = new FriendsManager();
/*     */   
/*  20 */   private final List<Friend> friends = new ArrayList<>();
/*  21 */   private final List<FriendsListener> listeners = new LinkedList<>();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static FriendsManager getInstance() {
/*  36 */     return instance;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void registerListener(FriendsListener listener) {
/*  44 */     this.listeners.add(listener);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void unregisterListener(FriendsListener listener) {
/*  52 */     if (this.listeners.contains(listener)) {
/*  53 */       this.listeners.remove(listener);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final List<Friend> getFriends() {
/*  61 */     return this.friends;
/*     */   }
/*     */ 
/*     */   
/*     */   public final void clearFriendsList() {
/*  66 */     this.friends.clear();
/*  67 */     for (FriendsListener listener : this.listeners) {
/*  68 */       listener.clearFriendsList();
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void updateFriend(Friend friend, boolean hasNote) {
/*  76 */     if (friend.getStatus() == PlayerOnlineStatus.DELETE_ME) {
/*     */       
/*  78 */       if (this.friends.contains(friend))
/*     */       {
/*  80 */         this.friends.remove(friend);
/*     */         
/*  82 */         for (FriendsListener listener : this.listeners) {
/*  83 */           listener.friendRemoved(friend);
/*     */ 
/*     */         
/*     */         }
/*     */       
/*     */       }
/*     */ 
/*     */     
/*     */     }
/*  92 */     else if (this.friends.contains(friend)) {
/*     */       String newNote;
/*  94 */       Friend oFriend = this.friends.get(this.friends.indexOf(friend));
/*     */       
/*  96 */       if (hasNote) {
/*  97 */         newNote = friend.getNote();
/*     */       } else {
/*  99 */         newNote = oFriend.getNote();
/* 100 */       }  oFriend.set(friend.getStatus(), friend.getLastSeen(), friend
/* 101 */           .getServerName(), newNote);
/* 102 */       for (FriendsListener listener : this.listeners) {
/* 103 */         listener.friendUpdated(this.friends.get(this.friends.indexOf(friend)));
/*     */       }
/* 105 */     } else if (!Options.hideInactiveFriendsFromList.value() || !friend.isInactive()) {
/*     */       
/* 107 */       this.friends.add(friend);
/* 108 */       for (FriendsListener listener : this.listeners)
/* 109 */         listener.friendAdded(friend); 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\game\FriendsManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */