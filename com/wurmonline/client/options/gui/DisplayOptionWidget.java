/*     */ package com.wurmonline.client.options.gui;
/*     */ import com.wurmonline.client.GameCrashedException;
/*     */ import com.wurmonline.client.options.DisplayOption;
/*     */ import com.wurmonline.client.options.screenres.DisplayDevice;
/*     */ import com.wurmonline.client.options.screenres.DisplayResolution;
/*     */ import com.wurmonline.client.options.screenres.FrameRate;
/*     */ import java.awt.event.ActionEvent;
/*     */ import java.awt.event.ActionListener;
/*     */ import javax.swing.DefaultComboBoxModel;
/*     */ import javax.swing.JCheckBox;
/*     */ import javax.swing.JComboBox;
/*     */ import javax.swing.JComponent;
/*     */ import javax.swing.JPanel;
/*     */ import javax.swing.JTextField;
/*     */ import javax.swing.text.AttributeSet;
/*     */ import javax.swing.text.BadLocationException;
/*     */ import javax.swing.text.PlainDocument;
/*     */ 
/*     */ public final class DisplayOptionWidget extends OptionWidget implements ActionListener {
/*     */   private final DisplayOption option;
/*     */   private boolean iMaximized;
/*     */   private boolean iResizable;
/*     */   private int iWidth;
/*     */   private int iHeight;
/*     */   private int iHz;
/*     */   private boolean iFullscreen;
/*     */   private JComboBox<WindowMode> windowModeBox;
/*     */   private JComboBox<DisplayResolution> resolutionBox;
/*     */   private JPanel customPanel;
/*     */   private JCheckBox customBox;
/*     */   private JTextField customWidth;
/*     */   private JTextField customHeight;
/*     */   private JComboBox<FrameRate> refreshRateBox;
/*     */   
/*     */   private enum WindowMode {
/*  36 */     REGULAR("Windowed"), RESIZABLE("Windowed Resizable"), MAXIMIZED("Windowed Fullscreen"), FULLSCREEN("Fullscreen");
/*     */     
/*     */     private final String name;
/*     */     
/*     */     WindowMode(String name) {
/*  41 */       this.name = name;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public String toString() {
/*  47 */       return this.name;
/*     */     }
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  68 */   private DisplayResolution maximizedWindowResolution = null;
/*     */ 
/*     */ 
/*     */   
/*     */   public DisplayOptionWidget(DisplayOption option) {
/*  73 */     super("NOT FOR DIRECT DISPLAY", null);
/*  74 */     this.option = option;
/*     */     
/*  76 */     buildComponent();
/*  77 */     forgetChanges();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public JComponent getComponent() {
/*  83 */     throw GameCrashedException.forFailure("Display widget should not be accessed directly.");
/*     */   }
/*     */ 
/*     */   
/*     */   public JComponent getWindowModeComponent() {
/*  88 */     return this.windowModeBox;
/*     */   }
/*     */ 
/*     */   
/*     */   public JComponent getResolutionComponent() {
/*  93 */     return this.resolutionBox;
/*     */   }
/*     */ 
/*     */   
/*     */   public JComponent getCustomResolutionComponent() {
/*  98 */     return this.customPanel;
/*     */   }
/*     */ 
/*     */   
/*     */   public JComponent getRefreshRateComponent() {
/* 103 */     return this.refreshRateBox;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveChangesIndirectly() {
/* 109 */     saveChanges();
/* 110 */     WurmClientBase.getGameWindow().updateWindow();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveChanges() {
/* 116 */     storeWidgetState();
/* 117 */     this.option.set(this.iMaximized, this.iWidth, this.iHeight, this.iHz, this.iFullscreen, this.iResizable);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void forgetChanges() {
/* 123 */     this.iMaximized = this.option.maximized;
/* 124 */     this.iResizable = this.option.resizable;
/* 125 */     this.iWidth = this.option.width;
/* 126 */     this.iHeight = this.option.height;
/* 127 */     this.iHz = this.option.hz;
/* 128 */     this.iFullscreen = this.option.fullscreen;
/*     */     
/* 130 */     DisplayDevice device = DisplayDevice.getInstance();
/* 131 */     if (this.iFullscreen) {
/* 132 */       this.windowModeBox.setSelectedItem(WindowMode.FULLSCREEN);
/* 133 */     } else if (this.iMaximized) {
/* 134 */       this.windowModeBox.setSelectedItem(WindowMode.MAXIMIZED);
/* 135 */     } else if (this.iResizable) {
/* 136 */       this.windowModeBox.setSelectedItem(WindowMode.RESIZABLE);
/*     */     } else {
/* 138 */       this.windowModeBox.setSelectedItem(WindowMode.REGULAR);
/*     */     } 
/* 140 */     if (this.iResizable && this.iWidth == 0 && this.iHeight == 0) {
/*     */       
/* 142 */       this.resolutionBox.setSelectedItem(this.maximizedWindowResolution);
/*     */     }
/*     */     else {
/*     */       
/* 146 */       this.resolutionBox.setSelectedItem(device.getResolution(this.iWidth, this.iHeight));
/*     */     } 
/*     */     
/* 149 */     DisplayResolution resolution = (DisplayResolution)this.resolutionBox.getSelectedItem();
/*     */     
/* 151 */     if (resolution.width != this.iWidth || resolution.height != this.iHeight) {
/*     */       
/* 153 */       this.customBox.setSelected(true);
/* 154 */       this.customWidth.setText(Integer.toString(this.iWidth));
/* 155 */       this.customHeight.setText(Integer.toString(this.iHeight));
/*     */     }
/*     */     else {
/*     */       
/* 159 */       this.customBox.setSelected(false);
/* 160 */       this.customWidth.setText("");
/* 161 */       this.customHeight.setText("");
/*     */     } 
/*     */     
/* 164 */     FrameRate rate = resolution.getRate(this.iHz);
/* 165 */     if (rate != null)
/*     */     {
/* 167 */       this.refreshRateBox.setSelectedItem(rate);
/*     */     }
/*     */     
/* 170 */     updateMode();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean hasChanges() {
/* 176 */     storeWidgetState();
/* 177 */     return (this.iMaximized != this.option.maximized || this.iResizable != this.option.resizable || this.iWidth != this.option.width || this.iHeight != this.option.height || this.iHz != this.option.hz || this.iFullscreen != this.option.fullscreen);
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
/*     */   void disableIfReadonly() {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void buildComponent() {
/* 198 */     this.windowModeBox = new JComboBox<>();
/* 199 */     this.windowModeBox.setEditable(false);
/* 200 */     this.resolutionBox = new JComboBox<>();
/* 201 */     this.resolutionBox.setEditable(false);
/* 202 */     this.refreshRateBox = new JComboBox<>();
/* 203 */     this.refreshRateBox.setEditable(false);
/*     */     
/* 205 */     this.customPanel = new JPanel();
/* 206 */     this.customBox = new JCheckBox("Custom");
/* 207 */     this.customBox.addActionListener(this);
/* 208 */     this.customWidth = makeFourDigitTextField();
/* 209 */     this.customHeight = makeFourDigitTextField();
/* 210 */     this.customPanel.add(this.customBox);
/* 211 */     this.customPanel.add(this.customWidth);
/* 212 */     this.customPanel.add(new JLabel(" x "));
/* 213 */     this.customPanel.add(this.customHeight);
/*     */ 
/*     */     
/* 216 */     DisplayDevice device = DisplayDevice.getInstance();
/*     */     
/* 218 */     this.windowModeBox.addItem(WindowMode.REGULAR);
/* 219 */     this.windowModeBox.addItem(WindowMode.RESIZABLE);
/* 220 */     this.windowModeBox.addItem(WindowMode.MAXIMIZED);
/* 221 */     this.windowModeBox.addItem(WindowMode.FULLSCREEN);
/*     */     
/* 223 */     this.resolutionBox.setModel(new DefaultComboBoxModel<>(device.resolutions));
/*     */     
/* 225 */     constrainRefreshRate();
/* 226 */     constrainWindowResolutionMaximized(true);
/*     */ 
/*     */     
/* 229 */     this.resolutionBox.addActionListener(this);
/* 230 */     this.refreshRateBox.addActionListener(this);
/* 231 */     this.windowModeBox.addActionListener(this);
/*     */   }
/*     */ 
/*     */   
/*     */   private JTextField makeFourDigitTextField() {
/* 236 */     return new JTextField(new PlainDocument()
/*     */         {
/*     */           
/*     */           public void insertString(int offs, String str, AttributeSet a) throws BadLocationException
/*     */           {
/* 241 */             if (getLength() + str.length() > 4)
/*     */               return; 
/* 243 */             super.insertString(offs, str.replaceAll("[^0-9]", ""), a);
/*     */           }
/*     */         }null, 4);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionPerformed(ActionEvent e) {
/* 251 */     Object src = e.getSource();
/*     */     
/* 253 */     if (src == this.windowModeBox) {
/*     */       
/* 255 */       updateMode();
/*     */     }
/* 257 */     else if (src == this.resolutionBox) {
/*     */       
/* 259 */       constrainRefreshRate();
/*     */     }
/* 261 */     else if (src == this.customBox) {
/*     */       
/* 263 */       constrainCustom();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void updateMode() {
/* 269 */     WindowMode mode = (WindowMode)this.windowModeBox.getSelectedItem();
/*     */     
/* 271 */     this.resolutionBox.setEnabled(false);
/* 272 */     this.customBox.setEnabled(false);
/* 273 */     this.customWidth.setEnabled(false);
/* 274 */     this.customHeight.setEnabled(false);
/* 275 */     this.refreshRateBox.setEnabled(false);
/*     */     
/* 277 */     switch (mode) {
/*     */       
/*     */       case REGULAR:
/* 280 */         this.resolutionBox.setEnabled(true);
/* 281 */         this.customBox.setEnabled(true);
/* 282 */         constrainCustom();
/* 283 */         constrainWindowResolutionMaximized(false);
/*     */         break;
/*     */       case FULLSCREEN:
/* 286 */         this.resolutionBox.setEnabled(true);
/* 287 */         this.refreshRateBox.setEnabled(true);
/* 288 */         constrainWindowResolutionMaximized(false);
/*     */         break;
/*     */       case MAXIMIZED:
/* 291 */         constrainWindowResolutionMaximized(false);
/*     */         break;
/*     */       case RESIZABLE:
/* 294 */         this.resolutionBox.setEnabled(true);
/* 295 */         this.customBox.setEnabled(true);
/* 296 */         constrainCustom();
/* 297 */         constrainWindowResolutionMaximized(true);
/*     */         break;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void constrainWindowResolutionMaximized(boolean present) {
/* 306 */     if (this.maximizedWindowResolution == null) {
/*     */       
/* 308 */       this.maximizedWindowResolution = new DisplayResolution(0, 0)
/*     */         {
/*     */           
/*     */           public String toString()
/*     */           {
/* 313 */             return "Maximized window";
/*     */           }
/*     */         };
/* 316 */       this.maximizedWindowResolution.addRate(0);
/*     */     } 
/*     */     
/* 319 */     boolean alreadyAdded = false;
/*     */     
/* 321 */     for (int i = 0; i < this.resolutionBox.getItemCount(); i++) {
/*     */       
/* 323 */       DisplayResolution item = this.resolutionBox.getItemAt(i);
/* 324 */       if (item == this.maximizedWindowResolution) {
/*     */         
/* 326 */         alreadyAdded = true;
/*     */         
/*     */         break;
/*     */       } 
/*     */     } 
/* 331 */     if (present) {
/*     */       
/* 333 */       if (!alreadyAdded) {
/* 334 */         this.resolutionBox.addItem(this.maximizedWindowResolution);
/*     */       
/*     */       }
/*     */     }
/* 338 */     else if (alreadyAdded) {
/* 339 */       this.resolutionBox.removeItem(this.maximizedWindowResolution);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void constrainRefreshRate() {
/* 345 */     DisplayResolution res = (DisplayResolution)this.resolutionBox.getSelectedItem();
/* 346 */     if (res != null && res.rates != null)
/*     */     {
/* 348 */       this.refreshRateBox.setModel(new DefaultComboBoxModel<>(res.rates));
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   private void constrainCustom() {
/* 354 */     boolean to = this.customBox.isSelected();
/* 355 */     this.resolutionBox.setEnabled(!to);
/* 356 */     this.customWidth.setEnabled(to);
/* 357 */     this.customHeight.setEnabled(to);
/*     */   }
/*     */   
/*     */   private void storeWidgetState() {
/*     */     FrameRate rate;
/* 362 */     WindowMode windowMode = (WindowMode)this.windowModeBox.getSelectedItem();
/* 363 */     DisplayResolution resolution = (DisplayResolution)this.resolutionBox.getSelectedItem();
/* 364 */     this.iWidth = resolution.width;
/* 365 */     this.iHeight = resolution.height;
/* 366 */     this.iHz = -1;
/* 367 */     this.iResizable = false;
/*     */     
/* 369 */     switch (windowMode) {
/*     */       
/*     */       case FULLSCREEN:
/* 372 */         this.iMaximized = false;
/* 373 */         this.iFullscreen = true;
/* 374 */         rate = (FrameRate)this.refreshRateBox.getSelectedItem();
/* 375 */         this.iHz = rate.rate;
/*     */         break;
/*     */       case MAXIMIZED:
/* 378 */         this.iMaximized = true;
/* 379 */         this.iFullscreen = false;
/*     */         break;
/*     */       case RESIZABLE:
/* 382 */         this.iResizable = true;
/*     */       
/*     */       case REGULAR:
/* 385 */         this.iMaximized = false;
/* 386 */         this.iFullscreen = false;
/* 387 */         if (this.customBox.isSelected())
/*     */           
/*     */           try {
/*     */             
/* 391 */             this.iWidth = Integer.parseInt(this.customWidth.getText());
/* 392 */             this.iHeight = Integer.parseInt(this.customHeight.getText());
/*     */           }
/* 394 */           catch (NumberFormatException e) {
/*     */             
/* 396 */             GameCrashedException.warn("Unable to parse resolution");
/*     */           }  
/*     */         break;
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\options\gui\DisplayOptionWidget.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */