/*    */ package com.wurmonline.client.renderer.gui;
/*    */ 
/*    */ import com.wurmonline.client.util.Computer;
/*    */ 
/*    */ 
/*    */ final class WikiSearchComponent
/*    */   extends WWindow
/*    */   implements InputFieldListener
/*    */ {
/*    */   private static final String WIKI_URL_PREFIX = "https://www.wurmpedia.com/index.php?search=";
/*    */   private final WurmInputField inputField;
/*    */   
/*    */   WikiSearchComponent() {
/* 14 */     super("Wiki search");
/*    */     
/* 16 */     WurmBorderPanel contents = new WurmBorderPanel("Wiki search main panel");
/* 17 */     this.inputField = new WurmInputField("Wiki search input", this);
/* 18 */     this.resizable = false;
/*    */     
/* 20 */     contents.setComponent(this.inputField, 2);
/* 21 */     setComponent(contents);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void handleInput(String input) {
/* 27 */     if (input.length() > 0)
/*    */     {
/* 29 */       openWiki(input);
/*    */     }
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private void openWiki(String input) {
/* 37 */     Computer.openURL("https://www.wurmpedia.com/index.php?search=" + input.replace(' ', '_'));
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
/* 49 */     hud.toggleWikiSearchVisible();
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void handleEscape(WurmInputField field) {
/* 55 */     hud.stopTyping();
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean hasInputField() {
/* 61 */     return true;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public WurmInputField getInputField() {
/* 67 */     return this.inputField;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\WikiSearchComponent.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */