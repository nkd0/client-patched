/*    */ package com.wurmonline.client.renderer.gui;
/*    */ 
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ final class RadioButtonGroup
/*    */ {
/*  9 */   private final List<WurmRadioButton> radioButtons = new ArrayList<>();
/*    */ 
/*    */   
/*    */   void click(WurmRadioButton clickedButton) {
/* 13 */     for (int i = 0; i < this.radioButtons.size(); i++) {
/*    */       
/* 15 */       WurmRadioButton radioButton = this.radioButtons.get(i);
/* 16 */       radioButton.checked = (radioButton == clickedButton);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   void add(WurmRadioButton radioButton) {
/* 22 */     this.radioButtons.add(radioButton);
/*    */   }
/*    */ 
/*    */   
/*    */   WurmRadioButton getCheckedRadioButton() {
/* 27 */     for (int i = 0; i < this.radioButtons.size(); i++) {
/*    */       
/* 29 */       WurmRadioButton radioButton = this.radioButtons.get(i);
/* 30 */       if (radioButton.checked) return radioButton; 
/*    */     } 
/* 32 */     return this.radioButtons.get(0);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\RadioButtonGroup.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */