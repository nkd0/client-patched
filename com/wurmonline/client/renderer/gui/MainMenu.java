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
/*     */ public class MainMenu
/*     */   extends WWindow
/*     */   implements ButtonListener
/*     */ {
/*     */   private final WurmArrayPanel<WurmArrayPanel<WButton>> columns;
/*     */   private final WurmArrayPanel<WButton> columnOne;
/*     */   private final Map<WButton, WurmComponent> buttonMap;
/*     */   private final Map<WurmComponent, WButton> reverseMap;
/*     */   
/*     */   public MainMenu() {
/*  24 */     super("Main menu");
/*  25 */     setTitle("Options");
/*  26 */     this.shrinkWrap = true;
/*  27 */     this.resizable = false;
/*     */     
/*  29 */     this.columns = new WurmArrayPanel<>("Main menu button columns", 1);
/*     */     
/*  31 */     this.buttonMap = new LinkedHashMap<>();
/*  32 */     this.reverseMap = new LinkedHashMap<>();
/*     */     
/*  34 */     this.columnOne = new WurmArrayPanel<>("Main menu button column 1", 0);
/*  35 */     this.columns.addComponent(this.columnOne);
/*     */     
/*  37 */     setComponent(this.columns);
/*     */   }
/*     */ 
/*     */   
/*     */   public Set<Map.Entry<WButton, WurmComponent>> getMenuSet() {
/*  42 */     return this.buttonMap.entrySet();
/*     */   }
/*     */ 
/*     */   
/*     */   public void registerComponent(String compName, WurmComponent comp) {
/*  47 */     String themeName = Options.guiSkins.options[Options.guiSkins.value()].toLowerCase(Locale.ENGLISH).replace(" ", "");
/*  48 */     ResourceTexture texture = ResourceTextureLoader.getTexture("img.gui.button.mainmenu." + themeName);
/*  49 */     WTextureButton button = new WTextureButton(compName, compName, texture, this);
/*     */     
/*  51 */     this.buttonMap.put(button, comp);
/*  52 */     this.reverseMap.put(comp, button);
/*     */     
/*  54 */     layoutColumns();
/*     */   }
/*     */ 
/*     */   
/*     */   private void layoutColumns() {
/*  59 */     this.columnOne.removeAllComponents();
/*     */     
/*  61 */     int totalComponents = this.buttonMap.size();
/*     */     
/*  63 */     WButton[] buttons = (WButton[])this.buttonMap.keySet().toArray((Object[])new WButton[this.buttonMap.keySet().size()]);
/*     */     
/*  65 */     for (int i = 0; i < totalComponents; i++) {
/*  66 */       this.columnOne.addComponent(buttons[i]);
/*     */     }
/*     */     
/*  69 */     int optionsWidth = this.text.getWidth("Options") + 70;
/*     */     
/*  71 */     int colWidth = (this.columnOne.width < optionsWidth) ? optionsWidth : this.columnOne.width;
/*     */     
/*  73 */     this.columnOne.setSize(colWidth, this.columnOne.height);
/*     */     
/*  75 */     for (WButton button : buttons) {
/*  76 */       button.width = colWidth;
/*     */     }
/*  78 */     layout();
/*     */   }
/*     */ 
/*     */   
/*     */   public void setInitialEnabled(List<WurmComponent> components) {
/*  83 */     for (WurmComponent comp : components)
/*     */     {
/*  85 */       setEnabled(comp, true);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void setEnabled(WurmComponent comp, boolean isEnabled) {
/*  91 */     WButton button = this.reverseMap.get(comp);
/*  92 */     if (button != null) {
/*     */       
/*  94 */       float c = isEnabled ? 1.0F : 0.0F;
/*  95 */       button.setTextColor(c, c, c);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void setAvailable(WurmComponent comp, boolean isAvailable) {
/* 101 */     WButton button = this.reverseMap.get(comp);
/* 102 */     if (button != null)
/*     */     {
/* 104 */       button.setEnabled(isAvailable);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void closePressed() {
/* 111 */     hud.toggleMainMenu();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void buttonClicked(WButton button) {
/* 117 */     WurmComponent comp = this.buttonMap.get(button);
/* 118 */     if (comp != null)
/*     */     {
/* 120 */       hud.toggleComponent(comp);
/*     */     }
/*     */   }
/*     */   
/*     */   public void buttonPressed(WButton button) {}
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\MainMenu.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */