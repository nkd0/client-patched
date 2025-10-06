/*    */ package com.wurmonline.client.renderer.gui;
/*    */ 
/*    */ import com.wurmonline.client.console.WurmConsole;
/*    */ import com.wurmonline.client.renderer.gui.text.TextFont;
/*    */ 
/*    */ final class ConsoleComponent
/*    */   extends WWindow
/*    */   implements InputFieldListener {
/*  9 */   private final WurmTextPanel textPanel = new WurmTextPanel(true);
/*    */   
/*    */   private final WurmInputField inputField;
/*    */   private final WurmConsole console;
/*    */   
/*    */   ConsoleComponent(WurmConsole console) {
/* 15 */     super("Console window");
/*    */     
/* 17 */     this.console = console;
/* 18 */     this.textPanel.maxLines = 800;
/* 19 */     this.textPanel.text = TextFont.getMonospaced();
/*    */     
/* 21 */     WurmScrollPanel textListScrollPanel = new WurmScrollPanel(this.textPanel, false, true);
/* 22 */     textListScrollPanel.setColor(this.r, this.g, this.b);
/*    */     
/* 24 */     textListScrollPanel.stickyBottom = true;
/*    */     
/* 26 */     this.inputField = new WurmInputField("Console text input", this);
/* 27 */     WurmBorderPanel contents = new WurmBorderPanel("Console main panel");
/*    */     
/* 29 */     contents.setComponent(textListScrollPanel, 4);
/* 30 */     contents.setComponent(this.inputField, 2);
/* 31 */     setComponent(contents);
/*    */   }
/*    */ 
/*    */   
/*    */   public void addLine(String aText, float aRed, float aGreen, float aBlue) {
/* 36 */     this.textPanel.addLine(aText, aRed, aGreen, aBlue);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void handleInput(String input) {
/* 42 */     this.console.handleInput(input, false);
/*    */     
/* 44 */     this.inputField.setKbFocus(true);
/* 45 */     hud.startTyping();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void handleInputChanged(WurmInputField field, String input) {}
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   void closePressed() {
/* 57 */     hud.toggleConsoleVisible();
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void handleEscape(WurmInputField field) {
/* 63 */     hud.stopTyping();
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean hasInputField() {
/* 69 */     return true;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public WurmInputField getInputField() {
/* 75 */     return this.inputField;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\ConsoleComponent.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */