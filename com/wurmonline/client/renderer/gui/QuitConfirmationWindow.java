/*    */ package com.wurmonline.client.renderer.gui;
/*    */ 
/*    */ import com.wurmonline.client.WurmClientBase;
/*    */ import java.util.Random;
/*    */ 
/*    */ final class QuitConfirmationWindow
/*    */   extends WWindow
/*    */   implements ButtonListener
/*    */ {
/* 10 */   private final String[] quitQuestions = new String[] { "Are you sure you want to quit?", "Wait, you're saying you want to LEAVE Wurm Unlimited?", "Quit? Now!? Are you CRAZY!?", "Ahh, real life is calling, eh?", "Aww.. Do you have to quit now?", "Surely you didn't mean that?", "Have you really thought this through?" };
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private final WButton yesButton;
/*    */ 
/*    */ 
/*    */   
/*    */   private final WButton noButton;
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   protected void closePressed() {
/* 25 */     hud.removeComponent(this);
/*    */   }
/*    */ 
/*    */   
/*    */   QuitConfirmationWindow() {
/* 30 */     super("Quit confirmation window");
/* 31 */     setTitle("Really quit?");
/*    */     
/* 33 */     this.resizable = false;
/*    */     
/* 35 */     String quitQuestion = this.quitQuestions[(new Random()).nextInt(this.quitQuestions.length)];
/* 36 */     WurmTextPanel textPanel = new WurmTextPanel(true);
/* 37 */     textPanel.addLine(quitQuestion);
/* 38 */     textPanel.newLineInset = "";
/*    */     
/* 40 */     this.yesButton = new WButton("Yes", this);
/* 41 */     this.noButton = new WButton("No", this);
/* 42 */     WurmPanel spacer = new WurmPanel(16, this.yesButton.height + 8, false);
/*    */     
/* 44 */     WurmArrayPanel<FlexComponent> array = new WurmArrayPanel<>(1, this.yesButton.width + spacer.width + this.noButton.width, spacer.height);
/*    */     
/* 46 */     array.addComponent(this.yesButton);
/* 47 */     array.addComponent(spacer);
/* 48 */     array.addComponent(this.noButton);
/*    */     
/* 50 */     WurmDecorator buttonPanel = new WurmDecorator(array);
/* 51 */     buttonPanel.align = 3;
/* 52 */     buttonPanel.pack();
/*    */     
/* 54 */     WurmBorderPanel borderPanel = new WurmBorderPanel("Quit window main panel");
/* 55 */     borderPanel.setComponent(textPanel, 4);
/* 56 */     borderPanel.setComponent(buttonPanel, 2);
/*    */     
/* 58 */     setComponent(borderPanel);
/*    */ 
/*    */     
/* 61 */     setSize(this.text.getWidth("Wait, you're saying you want to LEAVE Wurm Unlimited?"), 3 * this.yesButton.height + 32);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void buttonPressed(WButton button) {}
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void buttonClicked(WButton button) {
/* 73 */     if (button == this.yesButton) {
/*    */       
/* 75 */       WurmClientBase.performShutdown();
/*    */     }
/*    */     else {
/*    */       
/* 79 */       hud.removeComponent(this);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\QuitConfirmationWindow.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */