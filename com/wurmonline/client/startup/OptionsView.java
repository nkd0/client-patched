/*     */ package com.wurmonline.client.startup;
/*     */ 
/*     */ import com.wurmonline.client.options.gui.OptionWidget;
/*     */ import com.wurmonline.client.options.keybinding.KeybindProperties;
/*     */ import com.wurmonline.client.options.keybinding.KeybindWidget;
/*     */ import com.wurmonline.client.settings.Profile;
/*     */ import java.awt.BorderLayout;
/*     */ import java.awt.FlowLayout;
/*     */ import java.awt.GridBagConstraints;
/*     */ import java.awt.GridBagLayout;
/*     */ import java.awt.Insets;
/*     */ import java.awt.event.ActionEvent;
/*     */ import java.awt.event.ActionListener;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import javax.swing.DefaultComboBoxModel;
/*     */ import javax.swing.JButton;
/*     */ import javax.swing.JComboBox;
/*     */ import javax.swing.JLabel;
/*     */ import javax.swing.JOptionPane;
/*     */ import javax.swing.JPanel;
/*     */ import javax.swing.JScrollPane;
/*     */ import javax.swing.JTabbedPane;
/*     */ import javax.swing.border.EmptyBorder;
/*     */ 
/*     */ class OptionsView
/*     */   extends JPanel
/*     */   implements ActionListener {
/*     */   private final LoginFramesCallback owner;
/*     */   private final Profile profile;
/*     */   private JButton saveButton;
/*     */   
/*     */   static JPanel buildValuesPanel(Map<String, List<OptionWidget>> options) {
/*  34 */     JTabbedPane tabbedPane = new JTabbedPane();
/*     */     
/*  36 */     JPanel wrapPanel = new JPanel();
/*  37 */     wrapPanel.setLayout(new BorderLayout());
/*  38 */     wrapPanel.add(tabbedPane, "Center");
/*     */     
/*  40 */     GridBagConstraints cLabel = new GridBagConstraints();
/*  41 */     cLabel.gridwidth = 1;
/*  42 */     cLabel.anchor = 13;
/*     */     
/*  44 */     GridBagConstraints cField = new GridBagConstraints();
/*  45 */     cField.gridwidth = 1;
/*  46 */     cField.fill = 2;
/*  47 */     cField.insets = new Insets(1, 0, 1, 0);
/*     */     
/*  49 */     GridBagConstraints cFiller = new GridBagConstraints();
/*  50 */     cFiller.gridwidth = 0;
/*  51 */     cFiller.weightx = 1.0D;
/*     */     
/*  53 */     for (Map.Entry<String, List<OptionWidget>> entry : options.entrySet()) {
/*     */       
/*  55 */       JPanel panel = new JPanel();
/*  56 */       panel.setLayout(new GridBagLayout());
/*     */       
/*  58 */       if ("Compatibility".equals(entry.getKey())) {
/*     */         
/*  60 */         panel.add(new JLabel("Do not change these options unless told to!"), cFiller);
/*  61 */         panel.add(new JLabel(" "), cFiller);
/*     */       } 
/*     */       
/*  64 */       for (OptionWidget option : entry.getValue()) {
/*     */         
/*  66 */         panel.add(option.getLabel(), cLabel);
/*  67 */         panel.add(option.getComponent(), cField);
/*  68 */         panel.add(new JLabel(), cFiller);
/*     */       } 
/*     */       
/*  71 */       JScrollPane scrollPane = new JScrollPane(panel);
/*  72 */       scrollPane.setBorder(new EmptyBorder(0, 0, 0, 0));
/*  73 */       scrollPane.setViewportBorder(new EmptyBorder(8, 8, 8, 8));
/*     */       
/*  75 */       tabbedPane.addTab(entry.getKey(), scrollPane);
/*     */     } 
/*     */     
/*  78 */     KeybindWidget keybindingWidget = new KeybindWidget();
/*  79 */     JTabbedPane keybindScroll = keybindingWidget.buildOptions();
/*  80 */     tabbedPane.addTab("Keybindings", keybindScroll);
/*     */     
/*  82 */     return wrapPanel;
/*     */   }
/*     */   private JButton cancelButton; private JComboBox<String> selectBox; private boolean noEvents;
/*     */   
/*     */   static JPanel buildKeybindValuesPanel() {
/*  87 */     JTabbedPane tabbedPane = new JTabbedPane();
/*     */     
/*  89 */     JPanel wrapPanel = new JPanel();
/*  90 */     wrapPanel.setLayout(new BorderLayout());
/*  91 */     wrapPanel.add(tabbedPane, "Center");
/*     */     
/*  93 */     GridBagConstraints cLabel = new GridBagConstraints();
/*  94 */     cLabel.gridwidth = 1;
/*  95 */     cLabel.anchor = 13;
/*     */     
/*  97 */     GridBagConstraints cField = new GridBagConstraints();
/*  98 */     cField.gridwidth = 1;
/*  99 */     cField.fill = 2;
/* 100 */     cField.insets = new Insets(1, 0, 1, 0);
/*     */     
/* 102 */     GridBagConstraints cFiller = new GridBagConstraints();
/* 103 */     cFiller.gridwidth = 0;
/* 104 */     cFiller.weightx = 1.0D;
/*     */     
/* 106 */     KeybindWidget keybindingWidget = new KeybindWidget();
/* 107 */     JTabbedPane keybindScroll = keybindingWidget.buildOptions();
/* 108 */     tabbedPane.addTab("Keybindings", keybindScroll);
/*     */     
/* 110 */     return wrapPanel;
/*     */   }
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
/*     */   OptionsView(LoginFramesCallback owner) {
/* 123 */     this.owner = owner;
/* 124 */     this.profile = Profile.getProfile();
/*     */     
/* 126 */     JPanel panel = this;
/* 127 */     panel.setLayout(new BorderLayout());
/*     */     
/* 129 */     panel.add(buildValuesPanel(OptionWidget.getOptionsMap()), "Center");
/* 130 */     panel.add(buildButtonRow(), "South");
/* 131 */     panel.setBorder(new EmptyBorder(4, 4, 4, 4));
/*     */   }
/*     */ 
/*     */   
/*     */   private JPanel buildButtonRow() {
/* 136 */     JPanel panel = new JPanel();
/* 137 */     panel.setLayout(new FlowLayout(2));
/*     */     
/* 139 */     JLabel selectLabel = new JLabel("Config name: ");
/* 140 */     this.selectBox = new JComboBox<>();
/* 141 */     this.selectBox.setEditable(true);
/* 142 */     this.selectBox.setModel(new DefaultComboBoxModel<>(this.profile.getConfigList()));
/* 143 */     this.selectBox.setSelectedItem(this.profile.getConfig());
/* 144 */     this.selectBox.addActionListener(this);
/*     */     
/* 146 */     this.saveButton = new JButton("Save changes");
/* 147 */     this.saveButton.addActionListener(this);
/*     */     
/* 149 */     this.cancelButton = new JButton("Undo changes");
/* 150 */     this.cancelButton.addActionListener(this);
/*     */     
/* 152 */     panel.add(this.cancelButton);
/* 153 */     panel.add(this.saveButton);
/* 154 */     panel.add(selectLabel);
/* 155 */     panel.add(this.selectBox);
/*     */     
/* 157 */     return panel;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void saveState() {
/* 165 */     for (OptionWidget opt : OptionWidget.getAllOptions())
/*     */     {
/* 167 */       opt.saveChanges();
/*     */     }
/* 169 */     this.profile.storeConfig();
/*     */   }
/*     */ 
/*     */   
/*     */   private void resetState() {
/* 174 */     for (OptionWidget opt : OptionWidget.getAllOptions())
/*     */     {
/* 176 */       opt.forgetChanges();
/*     */     }
/*     */     
/* 179 */     KeybindProperties.resetKeybinds();
/*     */   }
/*     */ 
/*     */   
/*     */   private void resetSelection() {
/* 184 */     this.noEvents = true;
/* 185 */     this.selectBox.setSelectedItem(this.profile.getConfig());
/* 186 */     this.noEvents = false;
/*     */   }
/*     */ 
/*     */   
/*     */   private boolean hasChanges() {
/* 191 */     for (OptionWidget opt : OptionWidget.getAllOptions()) {
/*     */       
/* 193 */       if (opt.hasChanges()) return true; 
/*     */     } 
/* 195 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   boolean prepareConfigChange() {
/* 205 */     if (!hasChanges())
/*     */     {
/* 207 */       return true;
/*     */     }
/*     */     
/* 210 */     int answer = JOptionPane.showConfirmDialog(this, new String[] { "There are unsaved changes to the game settings.", "Would you like to save them before switching?", "(Press cancel to return to where you were without changing anything.)" }, "Unsaved changes", 1);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 219 */     if (answer == 0)
/*     */     {
/* 221 */       saveState();
/*     */     }
/*     */     
/* 224 */     return (answer == 0 || answer == 1);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean prepareConfigCreate(String newConfig) {
/* 232 */     int answer = JOptionPane.showConfirmDialog(this, "Save the current settings as the new config '" + newConfig + "'?", "Create new config?", 0);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 237 */     return (answer == 0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void save() {
/* 246 */     saveState();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void load() {
/* 255 */     resetSelection();
/* 256 */     resetState();
/*     */     
/* 258 */     this.owner.configChanged();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionPerformed(ActionEvent evt) {
/* 268 */     if (this.noEvents)
/*     */       return; 
/* 270 */     if (evt.getSource() == this.selectBox) {
/*     */ 
/*     */       
/* 273 */       if (!prepareConfigChange()) {
/*     */         
/* 275 */         resetSelection();
/*     */         
/*     */         return;
/*     */       } 
/*     */       
/* 280 */       String newConfig = (String)this.selectBox.getSelectedItem();
/* 281 */       this.profile.loadConfig(newConfig);
/*     */       
/* 283 */       this.owner.configChanged();
/*     */       
/* 285 */       resetState();
/*     */       
/*     */       return;
/*     */     } 
/* 289 */     if (evt.getSource() == this.saveButton) {
/*     */ 
/*     */       
/* 292 */       if (this.selectBox.getSelectedIndex() == -1) {
/*     */         
/* 294 */         String newConfig = (String)this.selectBox.getSelectedItem();
/*     */ 
/*     */         
/* 297 */         if (!prepareConfigCreate(newConfig)) {
/*     */           return;
/*     */         }
/*     */ 
/*     */ 
/*     */         
/* 303 */         this.profile.loadConfig(newConfig);
/*     */         
/* 305 */         saveState();
/*     */         
/* 307 */         this.owner.configChanged();
/*     */         
/* 309 */         DefaultComboBoxModel<String> newModel = new DefaultComboBoxModel<>(this.profile.getConfigList());
/* 310 */         newModel.setSelectedItem(newConfig);
/* 311 */         this.selectBox.setModel(newModel);
/*     */       }
/*     */       else {
/*     */         
/* 315 */         saveState();
/*     */       } 
/*     */       return;
/*     */     } 
/* 319 */     if (evt.getSource() == this.cancelButton) {
/*     */       
/* 321 */       resetState();
/*     */       return;
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\startup\OptionsView.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */