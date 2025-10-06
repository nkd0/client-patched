/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.console.KeyBinding;
/*     */ import com.wurmonline.client.console.WurmConsole;
/*     */ import com.wurmonline.client.settings.WindowPosition;
/*     */ import java.util.Locale;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class MenuWindow
/*     */   extends WurmArrayPanel<WButton>
/*     */   implements WindowSerializer
/*     */ {
/*  15 */   private static final int[] menuKeys = new int[] { 1, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 87, 88 };
/*     */ 
/*     */   
/*     */   private final WButton[] menuButtons;
/*     */ 
/*     */   
/*     */   private final WurmConsole console;
/*     */ 
/*     */   
/*     */   private boolean shouldRebuild;
/*     */ 
/*     */   
/*     */   MenuWindow(WurmConsole console) {
/*  28 */     super(1);
/*  29 */     this.sizeFlags = 3;
/*     */     
/*  31 */     this.console = console;
/*  32 */     this.menuButtons = new WButton[menuKeys.length];
/*     */     
/*  34 */     for (int i = 0; i < this.menuButtons.length; i++) {
/*     */       
/*  36 */       WButton oButton = new WButton("---");
/*  37 */       oButton.setTextColor(1.0F, 1.0F, 1.0F);
/*  38 */       this.menuButtons[i] = oButton;
/*  39 */       addComponent(oButton);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void gameTick() {
/*  46 */     if (this.shouldRebuild) {
/*     */       
/*  48 */       rebuild();
/*  49 */       this.shouldRebuild = false;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void metaKeysChanged() {
/*  55 */     this.shouldRebuild = true;
/*     */   }
/*     */ 
/*     */   
/*     */   private void rebuild() {
/*  60 */     this.inLayout = true;
/*     */     
/*  62 */     for (int i = 0; i < this.menuButtons.length; i++) {
/*     */       
/*  64 */       WButton oButton = this.menuButtons[i];
/*  65 */       final int keyCode = menuKeys[i];
/*  66 */       KeyBinding binding = this.console.getCurrentBinding(keyCode);
/*     */       
/*  68 */       if (binding == null) {
/*     */         
/*  70 */         oButton.setButtonListener((ButtonListener)null);
/*  71 */         oButton.setLabel("---");
/*  72 */         oButton.setHoverString("Unassigned");
/*     */       }
/*     */       else {
/*     */         
/*  76 */         String sCommand = binding.strCommand;
/*     */         
/*  78 */         sCommand = sCommand.replaceAll("\"", "");
/*  79 */         sCommand = sCommand.replaceFirst("say /", "");
/*  80 */         sCommand = sCommand.replaceFirst("say ", "");
/*  81 */         sCommand = sCommand.replaceFirst("toggle ", "");
/*  82 */         sCommand = sCommand.replaceAll("_", " ");
/*  83 */         sCommand = sCommand.substring(0, 1).toUpperCase(Locale.ENGLISH) + sCommand.substring(1).toLowerCase(Locale.ENGLISH);
/*  84 */         sCommand = " " + sCommand + "  ";
/*     */         
/*  86 */         oButton.setButtonListener(new ButtonListener()
/*     */             {
/*     */               public void buttonPressed(WButton button) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */               
/*     */               public void buttonClicked(WButton button) {
/*  95 */                 MenuWindow.this.console.toggleKey(keyCode, true);
/*     */               }
/*     */             });
/*  98 */         oButton.setLabel(sCommand);
/*  99 */         oButton.setHoverString(sCommand + "[" + binding.strName + "]");
/*     */       } 
/*     */     } 
/*     */     
/* 103 */     this.inLayout = false;
/*     */     
/* 105 */     this.width = calcWidth();
/* 106 */     this.height = (this.menuButtons[0]).height;
/*     */     
/* 108 */     int xx = (SCREEN_WIDTH - this.width) / 2;
/* 109 */     int yy = 0;
/*     */     
/* 111 */     setPosition(xx, 0);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void rightPressed(int xMouse, int yMouse, int clickCount) {
/* 117 */     WurmPopup popup = new WurmPopup("menuWindowMenu", "Options", xMouse, yMouse);
/*     */     
/* 119 */     popup.addSeparator();
/*     */     
/* 121 */     popup.getClass(); popup.addButton(new WurmPopup.WPopupLiveButton(popup, "Hide menu bar", null)
/*     */         {
/*     */           
/*     */           protected void handleLeftClick()
/*     */           {
/* 126 */             hud.toggleMenuWindow();
/*     */           }
/*     */         });
/*     */     
/* 130 */     hud.showPopupComponent(popup);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public WindowPosition createPositionHints() {
/* 136 */     int flags = 0;
/* 137 */     if (!hud.isComponentEnabled(this)) flags |= 0x1; 
/* 138 */     return new WindowPosition(flags);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void restorePositionHints(WindowPosition pos) {
/* 144 */     boolean isHidden = ((pos.flags & 0x1) > 0);
/*     */     
/* 146 */     hud.toggleComponent(this, !isHidden);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\MenuWindow.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */