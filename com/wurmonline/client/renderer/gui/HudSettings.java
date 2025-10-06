/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.resources.textures.ResourceTexture;
/*     */ import com.wurmonline.client.resources.textures.ResourceTextureLoader;
/*     */ import java.util.LinkedHashMap;
/*     */ import java.util.List;
/*     */ import java.util.Locale;
/*     */ import java.util.Map;
/*     */ import java.util.Set;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class HudSettings
/*     */   extends WWindow
/*     */   implements ButtonListener
/*     */ {
/*     */   private final WurmArrayPanel<WurmArrayPanel<WButton>> columns;
/*     */   private final WurmArrayPanel<WButton> columnOne;
/*     */   private final WurmArrayPanel<WButton> columnTwo;
/*     */   private final Map<WButton, WurmComponent> buttonMap;
/*     */   private final Map<WurmComponent, WButton> reverseMap;
/*     */   
/*     */   public HudSettings() {
/*  25 */     super("Hud Settings menu");
/*  26 */     setTitle("Hud Settings");
/*  27 */     this.shrinkWrap = true;
/*  28 */     this.resizable = false;
/*     */     
/*  30 */     this.buttonMap = new LinkedHashMap<>();
/*  31 */     this.reverseMap = new LinkedHashMap<>();
/*     */     
/*  33 */     this.columns = new WurmArrayPanel<>("Hud settings column", 1);
/*  34 */     this.columnOne = new WurmArrayPanel<>("Hud settings column 1", 0);
/*  35 */     this.columnTwo = new WurmArrayPanel<>("Hud settings column 2", 0);
/*     */     
/*  37 */     this.columns.addComponent(this.columnOne);
/*  38 */     this.columns.addComponent(this.columnTwo);
/*     */     
/*  40 */     setComponent(this.columns);
/*     */   }
/*     */ 
/*     */   
/*     */   public Set<Map.Entry<WButton, WurmComponent>> getMenuSet() {
/*  45 */     return this.buttonMap.entrySet();
/*     */   }
/*     */ 
/*     */   
/*     */   public void registerComponent(String compName, WurmComponent comp) {
/*  50 */     String themeName = Options.guiSkins.options[Options.guiSkins.value()].toLowerCase(Locale.ENGLISH).replace(" ", "");
/*  51 */     ResourceTexture texture = ResourceTextureLoader.getTexture("img.gui.button.mainmenu." + themeName);
/*  52 */     WTextureButton button = new WTextureButton(compName, compName, texture, this);
/*     */     
/*  54 */     this.buttonMap.put(button, comp);
/*  55 */     this.reverseMap.put(comp, button);
/*     */     
/*  57 */     layoutColumns();
/*     */   }
/*     */ 
/*     */   
/*     */   private void layoutColumns() {
/*  62 */     this.columnOne.removeAllComponents();
/*  63 */     this.columnTwo.removeAllComponents();
/*     */     
/*  65 */     int totalComponents = this.buttonMap.size();
/*  66 */     int componentsInTheFirst = (int)Math.ceil(totalComponents / 2.0D);
/*     */     
/*  68 */     WButton[] buttons = (WButton[])this.buttonMap.keySet().toArray((Object[])new WButton[this.buttonMap.keySet().size()]);
/*     */     int i;
/*  70 */     for (i = 0; i < componentsInTheFirst; i++)
/*  71 */       this.columnOne.addComponent(buttons[i]); 
/*  72 */     for (i = componentsInTheFirst; i < totalComponents; i++) {
/*  73 */       this.columnTwo.addComponent(buttons[i]);
/*     */     }
/*  75 */     int colWidth = (this.columnOne.width > this.columnTwo.width) ? this.columnOne.width : this.columnTwo.width;
/*     */     
/*  77 */     this.columnOne.setSize(colWidth, this.columnOne.height);
/*  78 */     this.columnTwo.setSize(colWidth, this.columnTwo.height);
/*     */     
/*  80 */     for (WButton button : buttons) {
/*  81 */       button.width = colWidth;
/*     */     }
/*  83 */     layout();
/*     */   }
/*     */ 
/*     */   
/*     */   public void setInitialEnabled(List<WurmComponent> components) {
/*  88 */     for (WurmComponent comp : components)
/*     */     {
/*  90 */       setEnabled(comp, true);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void buttonPressed(WButton button) {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void buttonClicked(WButton button) {
/* 103 */     WurmComponent comp = this.buttonMap.get(button);
/* 104 */     if (comp != null)
/*     */     {
/* 106 */       hud.toggleComponent(comp);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void closePressed() {
/* 113 */     hud.toggleHudSettings();
/*     */   }
/*     */ 
/*     */   
/*     */   public void setEnabled(WurmComponent comp, boolean isEnabled) {
/* 118 */     WButton button = this.reverseMap.get(comp);
/* 119 */     if (button != null) {
/*     */       
/* 121 */       float c = isEnabled ? 1.0F : 0.0F;
/* 122 */       button.setTextColor(c, c, c);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void setAvailable(WurmComponent comp, boolean isAvailable) {
/* 128 */     WButton button = this.reverseMap.get(comp);
/* 129 */     if (button != null)
/*     */     {
/* 131 */       button.setEnabled(isAvailable);
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\HudSettings.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */