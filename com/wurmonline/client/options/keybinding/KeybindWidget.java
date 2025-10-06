/*    */ package com.wurmonline.client.options.keybinding;
/*    */ 
/*    */ import java.awt.GridBagConstraints;
/*    */ import java.awt.GridBagLayout;
/*    */ import java.awt.Insets;
/*    */ import java.util.Arrays;
/*    */ import java.util.List;
/*    */ import java.util.Map;
/*    */ import javax.swing.JLabel;
/*    */ import javax.swing.JPanel;
/*    */ import javax.swing.JScrollPane;
/*    */ import javax.swing.JTabbedPane;
/*    */ import javax.swing.border.EmptyBorder;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class KeybindWidget
/*    */ {
/*    */   public JTabbedPane buildOptions() {
/* 24 */     GridBagConstraints cLabel = new GridBagConstraints();
/* 25 */     cLabel.gridwidth = 1;
/* 26 */     cLabel.anchor = 13;
/*    */     
/* 28 */     GridBagConstraints cField = new GridBagConstraints();
/* 29 */     cField.gridwidth = 1;
/* 30 */     cField.fill = 2;
/* 31 */     cField.insets = new Insets(1, 0, 1, 0);
/*    */     
/* 33 */     GridBagConstraints cFiller = new GridBagConstraints();
/* 34 */     cFiller.gridwidth = 0;
/* 35 */     cFiller.weightx = 1.0D;
/*    */     
/* 37 */     List<PlayerKeybindCategory> categoryList = Arrays.asList(PlayerKeybindCategory.values());
/* 38 */     JTabbedPane tabbedPane = new JTabbedPane();
/*    */ 
/*    */     
/* 41 */     for (PlayerKeybindCategory playerKeybindCategory : categoryList) {
/*    */ 
/*    */       
/* 44 */       if (!playerKeybindCategory.getIsVisible()) {
/*    */         continue;
/*    */       }
/*    */ 
/*    */ 
/*    */       
/* 50 */       JPanel categoryPanel = new JPanel();
/* 51 */       categoryPanel.setLayout(new GridBagLayout());
/*    */ 
/*    */       
/* 54 */       for (Map.Entry<String, KeybindItem> iterator : KeybindProperties.getKeybindItemList().entrySet()) {
/*    */         
/* 56 */         KeybindItem item = iterator.getValue();
/*    */ 
/*    */         
/* 59 */         if (item.getCategory() == playerKeybindCategory) {
/*    */ 
/*    */           
/* 62 */           categoryPanel.add(item.getName(), cLabel);
/* 63 */           categoryPanel.add(item.getSelectionBox(), cField);
/* 64 */           categoryPanel.add(item.getModifier(), cLabel);
/* 65 */           categoryPanel.add(item.getModifierSelectionBox(), cField);
/* 66 */           categoryPanel.add(new JLabel(), cFiller);
/*    */         } 
/*    */       } 
/*    */ 
/*    */       
/* 71 */       addCategory(playerKeybindCategory.getName(), tabbedPane, categoryPanel);
/*    */     } 
/*    */     
/* 74 */     return tabbedPane;
/*    */   }
/*    */ 
/*    */   
/*    */   private void addCategory(String categoryName, JTabbedPane tabbedPane, JPanel categoryPanel) {
/* 79 */     JScrollPane categoryScrollPane = new JScrollPane(categoryPanel);
/* 80 */     categoryScrollPane.setBorder(new EmptyBorder(0, 0, 0, 0));
/* 81 */     categoryScrollPane.setViewportBorder(new EmptyBorder(8, 8, 8, 8));
/*    */     
/* 83 */     tabbedPane.addTab(categoryName, categoryScrollPane);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\options\keybinding\KeybindWidget.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */