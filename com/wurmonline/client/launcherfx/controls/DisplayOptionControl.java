/*     */ package com.wurmonline.client.launcherfx.controls;public class DisplayOptionControl extends OptionControl<DisplayOption> {
/*     */   private boolean maximized;
/*     */   private boolean resizable;
/*     */   private int width;
/*     */   private int height;
/*     */   private int hz;
/*     */   private boolean fullscreen;
/*     */   private final VBox innerControls;
/*     */   private final HBox customControls;
/*     */   private final ComboBox<WindowMode> modeBox;
/*     */   private final ComboBox<DisplayResolution> resolutionBox;
/*     */   private final ComboBox<FrameRate> framerateBox;
/*     */   private final TextField customWidthBox;
/*     */   private final TextField customHeightBox;
/*     */   private final Label customLabel;
/*     */   private final Label customLabel1;
/*     */   private final CheckBox customCheckBox;
/*     */   
/*     */   private enum WindowMode {
/*  20 */     REGULAR("Windowed"), RESIZABLE("Windowed Resizable"), MAXIMIZED("Windowed Fullscreen"), FULLSCREEN("Fullscreen");
/*     */     
/*     */     private final String name;
/*     */     
/*     */     WindowMode(String name) {
/*  25 */       this.name = name;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public String toString() {
/*  31 */       return this.name;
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
/*     */   
/*     */   public DisplayOptionControl(DisplayOption option, String description, String toolTip, boolean runtimeEditable) {
/*  54 */     super(option, description, toolTip, runtimeEditable);
/*     */     
/*  56 */     DisplayDevice device = DisplayDevice.getInstance();
/*     */     
/*  58 */     this.innerControls = new VBox(5.0D);
/*  59 */     this.customControls = new HBox(5.0D);
/*     */     
/*  61 */     this.modeBox = new ComboBox();
/*  62 */     this.modeBox.getItems().addAll((Object[])WindowMode.values());
/*     */     
/*  64 */     this.resolutionBox = new ComboBox();
/*  65 */     this.resolutionBox.getItems().addAll((Object[])device.resolutions);
/*     */     
/*  67 */     this.framerateBox = new ComboBox();
/*     */     
/*  69 */     this.modeBox.getSelectionModel().selectedItemProperty().addListener(evt -> updateState());
/*  70 */     this.resolutionBox.getSelectionModel().selectedItemProperty().addListener(evt -> updateState());
/*     */     
/*  72 */     this.customWidthBox = new TextField();
/*  73 */     this.customWidthBox.setMaxWidth(50.0D);
/*  74 */     this.customWidthBox.onActionProperty().addListener(evt -> updateState());
/*  75 */     this.customWidthBox.setDisable(true);
/*     */     
/*  77 */     this.customLabel = new Label("Custom Size: ");
/*  78 */     this.customLabel1 = new Label(" x ");
/*  79 */     this.customCheckBox = new CheckBox();
/*  80 */     this.customCheckBox.selectedProperty().addListener(evt -> updateState());
/*     */     
/*  82 */     this.customHeightBox = new TextField();
/*  83 */     this.customHeightBox.setMaxWidth(50.0D);
/*  84 */     this.customHeightBox.onActionProperty().addListener(evt -> updateState());
/*  85 */     this.customHeightBox.setDisable(true);
/*     */     
/*  87 */     this.customControls.getChildren().addAll((Object[])new Node[] { (Node)this.customLabel, (Node)this.customCheckBox, (Node)this.customWidthBox, (Node)this.customLabel1, (Node)this.customHeightBox });
/*  88 */     this.innerControls.getChildren().addAll((Object[])new Node[] { (Node)this.modeBox, (Node)this.resolutionBox, (Node)this.framerateBox, (Node)this.customControls });
/*  89 */     setToDefault();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Node getControl() {
/*  95 */     return (Node)this.innerControls;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveChanges() {
/* 101 */     updateState();
/* 102 */     this.option.set(this.maximized, this.width, this.height, this.hz, this.fullscreen, this.resizable);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setToDefault() {
/* 108 */     DisplayDevice device = DisplayDevice.getInstance();
/*     */     
/* 110 */     int iWidth = this.option.width;
/* 111 */     int iHeight = this.option.height;
/*     */     
/* 113 */     if (this.option.fullscreen) {
/* 114 */       this.modeBox.setValue(WindowMode.FULLSCREEN);
/* 115 */     } else if (this.option.maximized) {
/* 116 */       this.modeBox.setValue(WindowMode.MAXIMIZED);
/* 117 */     } else if (this.option.resizable) {
/* 118 */       this.modeBox.setValue(WindowMode.RESIZABLE);
/*     */     } else {
/* 120 */       this.modeBox.setValue(WindowMode.REGULAR);
/*     */     } 
/* 122 */     DisplayResolution resolution = device.getResolution(this.option.width, this.option.height);
/*     */     
/* 124 */     if (this.option.maximized || this.option.fullscreen) {
/* 125 */       this.customCheckBox.setDisable(true);
/*     */     } else {
/* 127 */       this.customCheckBox.setDisable(false);
/*     */     } 
/* 129 */     if (!this.option.maximized && !this.option.fullscreen && (iWidth != resolution.width || iHeight != resolution.height)) {
/*     */       
/* 131 */       this.customCheckBox.setSelected(true);
/* 132 */       this.customWidthBox.setDisable(false);
/* 133 */       this.customHeightBox.setDisable(false);
/* 134 */       this.customWidthBox.setText(Integer.toString(iWidth));
/* 135 */       this.customHeightBox.setText(Integer.toString(iHeight));
/*     */     }
/*     */     else {
/*     */       
/* 139 */       this.customCheckBox.setSelected(false);
/* 140 */       this.customWidthBox.setDisable(true);
/* 141 */       this.customHeightBox.setDisable(true);
/* 142 */       this.customWidthBox.setText("");
/* 143 */       this.customHeightBox.setText("");
/*     */     } 
/*     */     
/* 146 */     this.resolutionBox.setValue(resolution);
/*     */     
/* 148 */     FrameRate rate = resolution.getRate(this.option.hz);
/* 149 */     if (rate != null)
/*     */     {
/* 151 */       this.framerateBox.setValue(rate);
/*     */     }
/*     */     
/* 154 */     updateState();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isChanged() {
/* 160 */     return (this.maximized != this.option.maximized || this.resizable != this.option.resizable || this.width != this.option.width || this.height != this.option.height || this.hz != this.option.hz || this.fullscreen != this.option.fullscreen);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setEnabled(boolean state) {
/* 171 */     this.modeBox.setDisable(!state);
/* 172 */     this.resolutionBox.setDisable(!state);
/* 173 */     this.framerateBox.setDisable(!state);
/*     */   }
/*     */   private void updateState() {
/*     */     FrameRate rate;
/* 177 */     WindowMode windowMode = (WindowMode)this.modeBox.getSelectionModel().getSelectedItem();
/* 178 */     DisplayResolution resolution = (DisplayResolution)this.resolutionBox.getSelectionModel().getSelectedItem();
/*     */     
/* 180 */     if (resolution == null) {
/*     */       return;
/*     */     }
/* 183 */     this.width = resolution.width;
/* 184 */     this.height = resolution.height;
/* 185 */     this.hz = -1;
/* 186 */     this.resizable = false;
/*     */     
/* 188 */     this.customCheckBox.setDisable(true);
/* 189 */     switch (windowMode) {
/*     */       case FULLSCREEN:
/* 191 */         this.maximized = false;
/* 192 */         this.fullscreen = true;
/* 193 */         rate = (FrameRate)this.framerateBox.getSelectionModel().getSelectedItem();
/* 194 */         this.hz = rate.rate;
/* 195 */         this.customCheckBox.setSelected(false);
/*     */         break;
/*     */       case MAXIMIZED:
/* 198 */         this.maximized = true;
/* 199 */         this.fullscreen = false;
/* 200 */         this.customCheckBox.setSelected(false);
/*     */         break;
/*     */       case RESIZABLE:
/* 203 */         this.resizable = true;
/*     */       
/*     */       case REGULAR:
/* 206 */         this.maximized = false;
/* 207 */         this.fullscreen = false;
/* 208 */         this.customCheckBox.setDisable(false);
/*     */         break;
/*     */     } 
/*     */     
/* 212 */     this.customWidthBox.setDisable(!this.customCheckBox.isSelected());
/* 213 */     this.customHeightBox.setDisable(!this.customCheckBox.isSelected());
/*     */     
/* 215 */     if (this.customCheckBox.isSelected()) {
/*     */ 
/*     */       
/*     */       try {
/* 219 */         int w = Integer.parseInt(this.customWidthBox.getText());
/* 220 */         int h = Integer.parseInt(this.customHeightBox.getText());
/* 221 */         this.width = w;
/* 222 */         this.height = h;
/*     */       }
/* 224 */       catch (NumberFormatException numberFormatException) {}
/*     */ 
/*     */     
/*     */     }
/*     */     else {
/*     */ 
/*     */       
/* 231 */       this.customWidthBox.setText("");
/* 232 */       this.customHeightBox.setText("");
/*     */     } 
/*     */     
/* 235 */     this.framerateBox.getItems().clear();
/* 236 */     this.framerateBox.getItems().addAll((Object[])((DisplayResolution)this.resolutionBox.getSelectionModel().getSelectedItem()).rates);
/* 237 */     this.framerateBox.setValue(resolution.getRate(this.hz));
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\launcherfx\controls\DisplayOptionControl.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */