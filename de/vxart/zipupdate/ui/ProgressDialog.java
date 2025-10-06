/*    */ package de.vxart.zipupdate.ui;
/*    */ 
/*    */ import de.vxart.zipupdate.ProgressListener;
/*    */ import java.awt.Dimension;
/*    */ import javax.swing.JDialog;
/*    */ import javax.swing.JOptionPane;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ProgressDialog
/*    */   implements ProgressListener
/*    */ {
/* 38 */   private ProgressPanel panel = new ProgressPanel();
/*    */   
/* 40 */   private JOptionPane pane = new JOptionPane(
/* 41 */       this.panel, 
/* 42 */       1, 
/* 43 */       -1, 
/* 44 */       null, 
/* 45 */       new Object[0]);
/*    */   
/* 47 */   private JDialog dialog = this.pane.createDialog(null, "Updating"); public ProgressDialog() {
/* 48 */     Dimension size = this.dialog.getSize();
/* 49 */     this.dialog.setSize(size.width * 3 / 2, size.height);
/* 50 */     this.dialog.setModal(false);
/*    */   }
/*    */ 
/*    */   
/*    */   public void init(String message) {
/* 55 */     this.panel.init(message);
/* 56 */     this.dialog.setVisible(true);
/*    */   }
/*    */ 
/*    */   
/*    */   public void init(String message, int min, int max) {
/* 61 */     this.panel.init(message, min, max);
/* 62 */     this.dialog.setVisible(true);
/*    */   }
/*    */ 
/*    */   
/*    */   public void update(int value) {
/* 67 */     this.panel.update(value);
/*    */   }
/*    */ 
/*    */   
/*    */   public void label(String message) {
/* 72 */     this.panel.label(message);
/*    */   }
/*    */ 
/*    */   
/*    */   public int getProgress() {
/* 77 */     return this.panel.getProgress();
/*    */   }
/*    */ 
/*    */   
/*    */   public void finish() {
/* 82 */     this.panel.finish();
/* 83 */     this.dialog.setVisible(false);
/* 84 */     this.dialog.dispose();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\de\vxart\zipupdat\\ui\ProgressDialog.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */