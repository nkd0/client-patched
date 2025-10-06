/*    */ package com.wurmonline.client.renderer.gui;
/*    */ 
/*    */ import com.wurmonline.client.renderer.backend.Queue;
/*    */ 
/*    */ final class WurmDropdownPopup
/*    */   extends WurmDecorator {
/*    */   final WurmDropDown dropDown;
/*    */   
/*    */   private final class WDropdownPopupButton extends WButton {
/*    */     private final int value;
/*    */     
/*    */     WDropdownPopupButton(String title, int value) {
/* 13 */       super(title);
/* 14 */       this.value = value;
/* 15 */       this.hoverMode = true;
/* 16 */       setTextColor(1.0F, 1.0F, 1.0F);
/*    */     }
/*    */ 
/*    */ 
/*    */     
/*    */     protected void renderComponent(Queue queue, float alpha) {
/* 22 */       if (!this.hoverMode || this.hovered) {
/*    */         
/* 24 */         fillRect(queue, 0.0F, 0.0F, 1.0F, 0.2F, this.x, this.y, this.width, this.height);
/*    */         
/* 26 */         fillRect(queue, 0.0F, 0.0F, 1.0F, 0.2F, this.x, this.y, this.width, 2);
/* 27 */         fillRect(queue, 1.0F, 1.0F, 1.0F, 0.2F, this.x, this.y, this.width, 1);
/*    */         
/* 29 */         fillRect(queue, 0.0F, 0.0F, 1.0F, 0.2F, this.x, this.y + this.height - 2, this.width, 2);
/* 30 */         fillRect(queue, 1.0F, 1.0F, 1.0F, 0.2F, this.x, this.y + this.height - 1, this.width, 1);
/*    */       } 
/*    */       
/* 33 */       this.text.moveTo(this.x + 4, this.y + this.text.getHeight());
/* 34 */       this.text.paint(queue, this.label, this.rText, this.gText, this.bText, 1.0F);
/*    */     }
/*    */ 
/*    */ 
/*    */     
/*    */     protected void leftPressed(int xMouse, int yMouse, int clickCount) {
/* 40 */       if (yMouse >= this.y && yMouse < this.y + this.height && xMouse >= this.x && xMouse < this.x + this.width) {
/*    */         
/* 42 */         hud.clearAllPopups();
/* 43 */         WurmDropdownPopup.this.dropDown.setValue(this.value);
/*    */       } 
/*    */     }
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public WurmDropdownPopup(WurmDropDown dropDown, int x, int y, int desiredWidth, String[] options, int selectedOption) {
/* 53 */     super((FlexComponent)null);
/*    */     
/* 55 */     this.dropDown = dropDown;
/* 56 */     setPosition(x, y);
/*    */     
/* 58 */     boolean seenSelection = false;
/* 59 */     int scrollDist = 0;
/* 60 */     WurmArrayPanel<WDropdownPopupButton> arrayPanel = new WurmArrayPanel<>(0, desiredWidth - 16, 16);
/* 61 */     for (int i = 0; i < options.length; i++) {
/*    */       
/* 63 */       WDropdownPopupButton button = new WDropdownPopupButton(options[i], i);
/* 64 */       arrayPanel.addComponent(button);
/*    */       
/* 66 */       if (!seenSelection)
/*    */       {
/* 68 */         if (selectedOption == i) {
/* 69 */           seenSelection = true;
/*    */         } else {
/* 71 */           scrollDist += button.height;
/*    */         } 
/*    */       }
/*    */     } 
/* 75 */     WurmScrollPanel scrollPanel = new WurmScrollPanel(arrayPanel, false, true);
/* 76 */     arrayPanel.setSize(desiredWidth - 16, arrayPanel.height);
/* 77 */     setSize(desiredWidth, Math.min(512, arrayPanel.height));
/*    */     
/* 79 */     this.component = scrollPanel;
/* 80 */     scrollPanel.parent = this;
/*    */     
/* 82 */     layout();
/*    */     
/* 84 */     scrollPanel.scrollDownTo(scrollDist);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected void renderComponent(Queue queue, float alpha) {
/* 90 */     fillRect(queue, this.r * 0.0F, this.g * 0.0F, this.b * 0.0F, 0.6F, this.x, this.y, this.width, this.height);
/* 91 */     fillRect(queue, this.r * 0.6F, this.g * 0.6F, this.b * 0.6F, 0.5F, this.x + 1, this.y + 1, this.width - 2, this.height - 2);
/*    */     
/* 93 */     super.renderComponent(queue, alpha);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   boolean isPopup() {
/* 99 */     return true;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\WurmDropdownPopup.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */