/*    */ package com.wurmonline.client.renderer.gui;
/*    */ 
/*    */ import com.wurmonline.client.renderer.PickData;
/*    */ import java.util.regex.Matcher;
/*    */ import java.util.regex.Pattern;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ final class UserListPanel
/*    */   extends WurmTextPanel
/*    */ {
/*    */   private WurmTextPanel.Line selectedLine;
/*    */   
/*    */   public UserListPanel() {
/* 19 */     super(false);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void pick(PickData pickData, int xMouse, int yMouse) {
/* 25 */     WurmTextPanel.Line line = getLineAt(yMouse);
/* 26 */     if (line != null) {
/*    */       
/* 28 */       pickData.addText(line.text);
/*    */     }
/*    */     else {
/*    */       
/* 32 */       super.pick(pickData, xMouse, yMouse);
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected void leftPressed(int xMouse, int yMouse, int clickCount) {
/* 39 */     WurmTextPanel.Line clickedLine = getLineAt(yMouse);
/* 40 */     if (clickedLine != null) {
/*    */       
/* 42 */       if (this.selectedLine != clickedLine) {
/*    */         
/* 44 */         if (this.selectedLine != null)
/*    */         {
/* 46 */           this.selectedLine.selected = false;
/*    */         }
/* 48 */         this.selectedLine = clickedLine;
/* 49 */         if (this.selectedLine != null)
/*    */         {
/* 51 */           this.selectedLine.selected = true;
/*    */         }
/*    */       } 
/*    */       
/* 55 */       Pattern nickPattern = Pattern.compile("([a-zA-Z0-9]{3,})");
/* 56 */       Matcher nickMatcher = nickPattern.matcher(clickedLine.text);
/*    */       
/* 58 */       if (nickMatcher.find()) {
/*    */         
/* 60 */         String playerNick = nickMatcher.group(1);
/* 61 */         hud.setChatInput("/tell " + playerNick + " ");
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\UserListPanel.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */