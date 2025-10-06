/*    */ package com.wurmonline.client.renderer.gui;
/*    */ 
/*    */ import org.w3c.dom.Document;
/*    */ 
/*    */ public class PlonkViewer
/*    */   extends WWindow
/*    */ {
/*    */   private BmlWindowComponent bmlWindow;
/*  9 */   private final String defaultBml = "border { center { text{  text='' }};  null; null; null; null;}";
/* 10 */   private final int borderOffsetWidth = 18;
/* 11 */   private final int borderOffsetHeight = 37;
/*    */   
/*    */   private boolean isFirstTimeOpened = true;
/*    */ 
/*    */   
/*    */   public PlonkViewer() {
/* 17 */     super("plonkViewer");
/*    */     
/* 19 */     this.bmlWindow = new BmlWindowComponent("Notification Viewer", "border { center { text{  text='' }};  null; null; null; null;}", new BmlWindowListener()
/*    */         {
/*    */           
/*    */           public void cancel(BmlWindowComponent window)
/*    */           {
/* 24 */             WurmComponent.hud.removeDynamicComponent(window);
/*    */           }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */           
/*    */           public void submit(BmlWindowComponent window, String buttonName) {}
/*    */         });
/* 34 */     this.bmlWindow.closeable = true;
/* 35 */     this.bmlWindow.setInitialSize(400, 300, true);
/*    */   }
/*    */ 
/*    */   
/*    */   public void showPlonk(String title, String bml, int windowWidth, int windowHeight) {
/* 40 */     if (this.isFirstTimeOpened) {
/*    */       
/* 42 */       this.bmlWindow.setInitialSize(400, 300, true, 0.5F, 0.2F);
/* 43 */       this.isFirstTimeOpened = false;
/*    */     } 
/*    */     
/* 46 */     ensureVisible();
/*    */     
/* 48 */     this.bmlWindow.setTitle(title);
/*    */ 
/*    */     
/*    */     try {
/* 52 */       Document root = hud.xmlParser.parseBMLString(bml);
/* 53 */       this.bmlWindow.setComponent(this.bmlWindow.parseRoot(root));
/*    */     }
/* 55 */     catch (Exception e) {
/*    */       
/* 57 */       WurmTextPanel errorPanel = new WurmTextPanel();
/* 58 */       errorPanel.addLine("<input error>");
/* 59 */       setComponent(errorPanel);
/* 60 */       e.printStackTrace();
/*    */     } 
/*    */     
/* 63 */     this.bmlWindow.setSize(windowWidth + 18, windowHeight + 37);
/* 64 */     this.bmlWindow.minimized = false;
/* 65 */     hud.addDynamicComponent(this.bmlWindow);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\PlonkViewer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */