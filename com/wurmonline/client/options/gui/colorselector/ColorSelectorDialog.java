/*    */ package com.wurmonline.client.options.gui.colorselector;
/*    */ 
/*    */ import java.awt.BorderLayout;
/*    */ import java.awt.Color;
/*    */ import java.awt.FlowLayout;
/*    */ import java.awt.event.ActionEvent;
/*    */ import java.awt.event.ActionListener;
/*    */ import javax.swing.JButton;
/*    */ import javax.swing.JColorChooser;
/*    */ import javax.swing.JDialog;
/*    */ import javax.swing.JFrame;
/*    */ import javax.swing.JPanel;
/*    */ 
/*    */ 
/*    */ public class ColorSelectorDialog
/*    */   extends JDialog
/*    */   implements ActionListener
/*    */ {
/*    */   private JButton cancelButton;
/*    */   private JColorChooser chooser;
/*    */   private Color defaultColor;
/*    */   private Color initialColor;
/*    */   private JButton okButton;
/*    */   private JButton resetButton;
/*    */   private Color selectedColor;
/*    */   private JButton useDefaultButton;
/*    */   
/*    */   public ColorSelectorDialog(JFrame parent, String title, Color initialColor, Color defaultColor) {
/* 29 */     super(parent, title, true);
/* 30 */     this.initialColor = initialColor;
/* 31 */     this.defaultColor = defaultColor;
/*    */     
/* 33 */     JPanel mainPanel = new JPanel(new BorderLayout());
/* 34 */     setContentPane(mainPanel);
/*    */     
/* 36 */     this.chooser = new JColorChooser();
/* 37 */     this.chooser.setColor(initialColor);
/* 38 */     mainPanel.add(this.chooser, "Center");
/*    */     
/* 40 */     JPanel buttonPanel = new JPanel();
/* 41 */     buttonPanel.setLayout(new FlowLayout(4));
/* 42 */     mainPanel.add(buttonPanel, "Last");
/* 43 */     this.okButton = new JButton("Ok");
/* 44 */     this.okButton.setToolTipText("Set current color for setting.");
/* 45 */     this.okButton.addActionListener(this);
/* 46 */     buttonPanel.add(this.okButton);
/* 47 */     this.cancelButton = new JButton("Cancel");
/* 48 */     this.cancelButton.setToolTipText("Cancel changing color.");
/* 49 */     this.cancelButton.addActionListener(this);
/* 50 */     buttonPanel.add(this.cancelButton);
/* 51 */     this.resetButton = new JButton("Reset");
/* 52 */     this.resetButton.setToolTipText("Reset to current setting color.");
/* 53 */     this.resetButton.addActionListener(this);
/* 54 */     buttonPanel.add(this.resetButton);
/* 55 */     this.useDefaultButton = new JButton("Default");
/* 56 */     this.useDefaultButton.setToolTipText("Set color to default value.");
/* 57 */     this.useDefaultButton.addActionListener(this);
/* 58 */     buttonPanel.add(this.useDefaultButton);
/*    */     
/* 60 */     pack();
/*    */     
/* 62 */     setLocationRelativeTo(parent);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void actionPerformed(ActionEvent e) {
/* 68 */     if (e.getSource() == this.okButton) {
/*    */       
/* 70 */       this.selectedColor = this.chooser.getColor();
/* 71 */       setVisible(false);
/*    */     }
/* 73 */     else if (e.getSource() == this.cancelButton) {
/*    */       
/* 75 */       setVisible(false);
/*    */     }
/* 77 */     else if (e.getSource() == this.resetButton) {
/*    */       
/* 79 */       this.chooser.setColor(this.initialColor);
/*    */     }
/* 81 */     else if (e.getSource() == this.useDefaultButton) {
/*    */       
/* 83 */       this.chooser.setColor(this.defaultColor);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public Color getSelectedColor() {
/* 89 */     return this.selectedColor;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\options\gui\colorselector\ColorSelectorDialog.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */