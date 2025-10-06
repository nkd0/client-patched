/*    */ package com.wurmonline.client.options.gui.colorselector;
/*    */ 
/*    */ import com.wurmonline.client.startup.TabbedLoginFrame;
/*    */ import java.awt.BorderLayout;
/*    */ import java.awt.Color;
/*    */ import java.awt.event.ActionEvent;
/*    */ import java.awt.event.ActionListener;
/*    */ import java.awt.event.MouseAdapter;
/*    */ import java.awt.event.MouseEvent;
/*    */ import javax.swing.BorderFactory;
/*    */ import javax.swing.JButton;
/*    */ import javax.swing.JFrame;
/*    */ import javax.swing.JPanel;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ColorSelector
/*    */   extends JPanel
/*    */   implements ActionListener
/*    */ {
/*    */   private Color color;
/*    */   private JPanel colorPanel;
/*    */   private Color defaultColor;
/*    */   private JButton selectBtn;
/*    */   private String aDescription;
/*    */   
/*    */   public ColorSelector(String aDescription, Color inColor, Color inDefaultColor) {
/* 29 */     this.aDescription = aDescription;
/* 30 */     this.color = inColor;
/* 31 */     this.defaultColor = inDefaultColor;
/* 32 */     setLayout(new BorderLayout());
/* 33 */     setBorder(
/* 34 */         BorderFactory.createEtchedBorder(1));
/* 35 */     this.colorPanel = new JPanel();
/* 36 */     this.colorPanel.setBackground(this.color);
/* 37 */     add(this.colorPanel, "Center");
/* 38 */     this.selectBtn = new JButton("+");
/* 39 */     this.selectBtn.addActionListener(this);
/* 40 */     add(this.selectBtn, "After");
/*    */ 
/*    */     
/* 43 */     addMouseListener(new MouseAdapter()
/*    */         {
/*    */ 
/*    */           
/*    */           public void mouseClicked(MouseEvent e)
/*    */           {
/* 49 */             ColorSelector.this.performSelectColor();
/*    */           }
/*    */         });
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void actionPerformed(ActionEvent e) {
/* 57 */     if (e.getSource() == this.selectBtn)
/*    */     {
/* 59 */       performSelectColor();
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   public Color getColor() {
/* 65 */     return this.color;
/*    */   }
/*    */ 
/*    */   
/*    */   private void performSelectColor() {
/* 70 */     if (isEnabled()) {
/*    */ 
/*    */       
/* 73 */       ColorSelectorDialog dialog = new ColorSelectorDialog((JFrame)TabbedLoginFrame.instance, "Color Selector: " + this.aDescription, this.color, this.defaultColor);
/*    */       
/* 75 */       dialog.setVisible(true);
/* 76 */       Color newColor = dialog.getSelectedColor();
/* 77 */       dialog.dispose();
/* 78 */       if (newColor != null) {
/*    */ 
/*    */         
/* 81 */         this.color = newColor;
/* 82 */         this.colorPanel.setBackground(this.color);
/*    */       } 
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public void setColor(Color color) {
/* 89 */     this.color = color;
/* 90 */     this.colorPanel.setBackground(color);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void setEnabled(boolean enabled) {
/* 96 */     super.setEnabled(enabled);
/* 97 */     this.selectBtn.setEnabled(enabled);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\options\gui\colorselector\ColorSelector.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */