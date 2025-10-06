/*     */ package de.vxart.zipupdate.ui;
/*     */ 
/*     */ import de.vxart.zipupdate.MultiProgressListener;
/*     */ import de.vxart.zipupdate.ProgressListener;
/*     */ import java.awt.Dimension;
/*     */ import javax.swing.Box;
/*     */ import javax.swing.JDialog;
/*     */ import javax.swing.JOptionPane;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class MultiProgressDialog
/*     */   implements MultiProgressListener
/*     */ {
/*     */   private ProgressPanel overallProgress;
/*     */   private ProgressPanel panel;
/*     */   private JOptionPane pane;
/*     */   JDialog dialog;
/*     */   
/*     */   public MultiProgressDialog() {
/*  43 */     this.panel = new ProgressPanel();
/*     */     
/*  45 */     this.overallProgress = new ProgressPanel()
/*     */       {
/*     */         
/*     */         public void finish()
/*     */         {
/*  50 */           super.finish();
/*  51 */           MultiProgressDialog.this.dialog.setVisible(false);
/*  52 */           MultiProgressDialog.this.dialog.dispose();
/*     */         }
/*     */       };
/*  55 */     this.overallProgress.setSpeedShown(false);
/*  56 */     this.overallProgress.setTimeShown(false);
/*     */     
/*  58 */     Box multiPanel = new Box(1);
/*  59 */     multiPanel.add(this.overallProgress);
/*  60 */     multiPanel.add(this.panel);
/*     */     
/*  62 */     this.pane = new JOptionPane(
/*  63 */         multiPanel, 
/*  64 */         1, 
/*  65 */         -1, 
/*  66 */         null, 
/*  67 */         new Object[0]);
/*     */     
/*  69 */     this.overallProgress.init("Initializing...");
/*     */     
/*  71 */     this.dialog = this.pane.createDialog(null, "Updating");
/*  72 */     Dimension size = this.dialog.getSize();
/*  73 */     this.dialog.setSize(size.width * 3 / 2, size.height);
/*  74 */     this.dialog.setModal(false);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void init(String message) {
/*  80 */     this.panel.init(message);
/*  81 */     this.dialog.setVisible(true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void init(String message, int min, int max) {
/*  86 */     this.panel.init(message, min, max);
/*  87 */     this.dialog.setVisible(true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void update(int value) {
/*  92 */     this.panel.update(value);
/*     */   }
/*     */ 
/*     */   
/*     */   public void label(String message) {
/*  97 */     this.panel.label(message);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getProgress() {
/* 102 */     return this.panel.getProgress();
/*     */   }
/*     */ 
/*     */   
/*     */   public void finish() {
/* 107 */     this.panel.finish();
/*     */   }
/*     */ 
/*     */   
/*     */   public ProgressListener getOverallProgressListener() {
/* 112 */     return this.overallProgress;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\de\vxart\zipupdat\\ui\MultiProgressDialog.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */