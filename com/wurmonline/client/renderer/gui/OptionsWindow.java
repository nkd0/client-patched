/*    */ package com.wurmonline.client.renderer.gui;
/*    */ 
/*    */ import com.wurmonline.client.options.gui.OptionWidget;
/*    */ import com.wurmonline.client.startup.SwingOptionsWindow;
/*    */ 
/*    */ public class OptionsWindow
/*    */   extends StaticComponent
/*    */   implements SwingOptionsWindow.SwingOptionsWindowListener
/*    */ {
/*    */   private SwingOptionsWindow window;
/*    */   private boolean optionsChanged;
/*    */   
/*    */   public OptionsWindow() {
/* 14 */     super("Options window");
/*    */   }
/*    */ 
/*    */   
/*    */   public void open() {
/* 19 */     if (this.window == null)
/*    */     {
/* 21 */       this.window = new SwingOptionsWindow(this, false);
/*    */     }
/* 23 */     this.window.setAlwaysOnTop(true);
/*    */   }
/*    */ 
/*    */   
/*    */   public void open(boolean isKeybindWindow) {
/* 28 */     if (this.window == null)
/*    */     {
/* 30 */       this.window = new SwingOptionsWindow(this, isKeybindWindow);
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   public void close() {
/* 36 */     if (this.window != null) {
/*    */       
/* 38 */       this.window.setAlwaysOnTop(false);
/* 39 */       this.window.close();
/* 40 */       this.window = null;
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public void checkForUpdates() {
/* 46 */     if (this.window != null && !this.window.isVisible()) {
/*    */       
/* 48 */       this.window = null;
/* 49 */       if (hud != null)
/*    */       {
/* 51 */         hud.removeComponent(this);
/*    */       }
/*    */     } 
/*    */     
/* 55 */     if (this.optionsChanged) {
/*    */       
/* 57 */       this.optionsChanged = false;
/* 58 */       for (OptionWidget opt : OptionWidget.getAllOptions()) {
/*    */         
/* 60 */         if (opt.hasChanges())
/*    */         {
/* 62 */           opt.saveChangesIndirectly();
/*    */         }
/*    */       } 
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void optionsChanged() {
/* 71 */     this.optionsChanged = true;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\OptionsWindow.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */