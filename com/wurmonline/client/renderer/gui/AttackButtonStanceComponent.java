/*    */ package com.wurmonline.client.renderer.gui;
/*    */ 
/*    */ import com.wurmonline.client.GameCrashedException;
/*    */ import com.wurmonline.client.renderer.PickData;
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class AttackButtonStanceComponent
/*    */   extends AttackButtonComponent
/*    */ {
/*    */   private static final int ACTIVE_COLOR = 7961567;
/*    */   private static final int GOOD_COLOR = 4826431;
/*    */   private static final int BAD_COLOR = 13271040;
/*    */   private static final int HORRIBLE_COLOR = 13772840;
/*    */   private static final int UNAVAILABLE_COLOR = 13772840;
/*    */   private static final byte STANCES_UNAVAILABLE = -1;
/*    */   private byte difficulty;
/*    */   private boolean isCurrent;
/*    */   
/*    */   public AttackButtonStanceComponent(String resourceName, String commandName, short command) {
/* 21 */     super(resourceName, commandName, command);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void pick(PickData pickData, int xMouse, int yMouse) {
/* 27 */     if (this.isCurrent) {
/*    */       
/* 29 */       pickData.addText(this.commandName + " (current)");
/*    */     }
/* 31 */     else if (this.difficulty == -1) {
/*    */       
/* 33 */       pickData.addText(this.commandName + " (unknown)");
/*    */     }
/*    */     else {
/*    */       
/* 37 */       pickData.addText(this.commandName + " (" + this.difficulty + "%)");
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   private void updateColor() {
/* 43 */     this.hidden = false;
/*    */     
/* 45 */     if (this.isCurrent) {
/*    */       
/* 47 */       this.colorMode = 7961567;
/*    */     }
/* 49 */     else if (this.difficulty == -1) {
/*    */       
/* 51 */       this.colorMode = 13772840;
/*    */ 
/*    */     
/*    */     }
/* 55 */     else if (this.difficulty > 70) {
/* 56 */       this.colorMode = 4826431;
/* 57 */     } else if (this.difficulty > 40) {
/* 58 */       this.colorMode = 16777215;
/* 59 */     } else if (this.difficulty > 10) {
/* 60 */       this.colorMode = 13271040;
/* 61 */     } else if (this.difficulty > 0) {
/* 62 */       this.colorMode = 13772840;
/*    */     } else {
/*    */       
/* 65 */       this.hidden = true;
/* 66 */       this.colorMode = 16777215;
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void setCurrent(boolean current) {
/* 73 */     if (this.isCurrent != current) {
/*    */       
/* 75 */       this.isCurrent = current;
/* 76 */       updateColor();
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public void updateDifficulty(byte[] options) {
/* 82 */     int index = this.command - 287;
/*    */     
/* 84 */     if (options.length == 0) {
/*    */       
/* 86 */       this.difficulty = -1;
/*    */     }
/* 88 */     else if (index >= options.length) {
/*    */       
/* 90 */       GameCrashedException.warn("WARNING: Not enough stance data (" + index + " vs " + options.length + ")");
/* 91 */       this.difficulty = -1;
/*    */     }
/*    */     else {
/*    */       
/* 95 */       this.difficulty = options[index];
/*    */     } 
/*    */     
/* 98 */     updateColor();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\AttackButtonStanceComponent.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */