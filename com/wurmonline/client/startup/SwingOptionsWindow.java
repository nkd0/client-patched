/*     */ package com.wurmonline.client.startup;
/*     */ 
/*     */ import com.wurmonline.client.launcherfx.WurmStage;
/*     */ import com.wurmonline.client.options.gui.OptionWidget;
/*     */ import com.wurmonline.client.options.keybinding.KeybindProperties;
/*     */ import com.wurmonline.client.util.Computer;
/*     */ import java.awt.BorderLayout;
/*     */ import java.awt.Dimension;
/*     */ import java.awt.FlowLayout;
/*     */ import java.awt.event.ActionEvent;
/*     */ import java.awt.event.ActionListener;
/*     */ import java.awt.image.BufferedImage;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import javax.swing.JButton;
/*     */ import javax.swing.JComponent;
/*     */ import javax.swing.JFrame;
/*     */ import javax.swing.JPanel;
/*     */ import javax.swing.border.EmptyBorder;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class SwingOptionsWindow
/*     */   extends JFrame
/*     */ {
/*     */   private final SwingOptionsWindowListener listener;
/*     */   
/*     */   public SwingOptionsWindow(SwingOptionsWindowListener listener, boolean isKeybindWindow) {
/*  34 */     this.listener = listener;
/*     */     
/*  36 */     JComponent panel = new JPanel();
/*  37 */     panel.setLayout(new BorderLayout());
/*     */     
/*  39 */     OptionWidget.prepareOptionsForIngameChanges();
/*  40 */     if (isKeybindWindow) {
/*     */       
/*  42 */       panel.add(OptionsView.buildKeybindValuesPanel(), "Center");
/*     */     }
/*     */     else {
/*     */       
/*  46 */       panel.add(OptionsView.buildValuesPanel(OptionWidget.getOptionsMap()), "Center");
/*     */     } 
/*     */     
/*  49 */     panel.add(buildButtonRow(), "South");
/*  50 */     panel.setBorder(new EmptyBorder(4, 4, 4, 4));
/*     */     
/*  52 */     getContentPane().add(panel);
/*     */     
/*  54 */     String[] iconNames = WurmStage.getIconNames();
/*  55 */     List<BufferedImage> icons = new ArrayList<>();
/*  56 */     for (String iconName : iconNames)
/*     */     {
/*  58 */       icons.add(Computer.loadIcon(iconName));
/*     */     }
/*  60 */     setIconImages((List)icons);
/*     */     
/*  62 */     setTitle("Wurm game settings");
/*  63 */     setPreferredSize(new Dimension(550, 600));
/*  64 */     pack();
/*  65 */     setVisible(true);
/*     */   }
/*     */ 
/*     */   
/*     */   private JPanel buildButtonRow() {
/*  70 */     JPanel panel = new JPanel();
/*  71 */     panel.setLayout(new FlowLayout(2));
/*     */     
/*  73 */     JButton saveButton = new JButton("Save changes");
/*  74 */     saveButton.addActionListener(new ActionListener()
/*     */         {
/*     */           
/*     */           public void actionPerformed(ActionEvent e)
/*     */           {
/*  79 */             SwingOptionsWindow.this.saveChanges();
/*     */           }
/*     */         });
/*     */     
/*  83 */     JButton cancelButton = new JButton("Cancel");
/*  84 */     cancelButton.addActionListener(new ActionListener()
/*     */         {
/*     */           
/*     */           public void actionPerformed(ActionEvent e)
/*     */           {
/*  89 */             SwingOptionsWindow.this.close();
/*     */           }
/*     */         });
/*     */     
/*  93 */     panel.add(cancelButton);
/*  94 */     panel.add(saveButton);
/*     */     
/*  96 */     return panel;
/*     */   }
/*     */ 
/*     */   
/*     */   void saveChanges() {
/* 101 */     boolean changes = false;
/* 102 */     for (OptionWidget opt : OptionWidget.getAllOptions()) {
/*     */       
/* 104 */       if (opt.hasChanges()) {
/*     */         
/* 106 */         changes = true;
/*     */         
/*     */         break;
/*     */       } 
/*     */     } 
/* 111 */     if (changes)
/*     */     {
/* 113 */       this.listener.optionsChanged();
/*     */     }
/*     */     
/* 116 */     if (KeybindProperties.hasKeybindsChange())
/*     */     {
/* 118 */       KeybindProperties.setShouldSaveKeybinds(true);
/*     */     }
/*     */     
/* 121 */     close();
/*     */   }
/*     */ 
/*     */   
/*     */   public void close() {
/* 126 */     setVisible(false);
/* 127 */     dispose();
/*     */   }
/*     */   
/*     */   public static interface SwingOptionsWindowListener {
/*     */     void optionsChanged();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\startup\SwingOptionsWindow.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */