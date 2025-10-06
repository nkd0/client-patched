/*    */ package com.wurmonline.client.console;
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class KeyBinding
/*    */ {
/*    */   public final String strName;
/*    */   public final String strCommand;
/*    */   final ActionClass action;
/*    */   private final String rawCommand;
/*    */   
/*    */   public KeyBinding(String name, String command) {
/* 13 */     this(name, command, null);
/*    */   }
/*    */ 
/*    */   
/*    */   public KeyBinding(String name, String command, ActionClass act) {
/* 18 */     this.strName = name;
/* 19 */     this.action = act;
/*    */     
/* 21 */     if (this.action != null) {
/*    */       
/* 23 */       this.strCommand = command;
/* 24 */       this.rawCommand = command;
/*    */     }
/*    */     else {
/*    */       
/* 28 */       int endQuote = command.indexOf('"', 1);
/*    */       
/* 30 */       if (endQuote == -1) endQuote = command.length();
/*    */       
/* 32 */       this.strCommand = command.substring(1, endQuote);
/* 33 */       this.rawCommand = '"' + this.strCommand + '"';
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public String getStrName() {
/* 44 */     return this.strName;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public String getStrCommand() {
/* 54 */     return this.strCommand;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public ActionClass getAction() {
/* 64 */     return this.action;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public String toString() {
/* 70 */     return "bind " + this.strName + " " + this.rawCommand;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\console\KeyBinding.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */