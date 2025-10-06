/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.renderer.gui.text.TextFont;
/*     */ import com.wurmonline.client.resources.textures.ResourceTexture;
/*     */ import com.wurmonline.client.resources.textures.ResourceTextureLoader;
/*     */ import java.util.Collections;
/*     */ import java.util.Comparator;
/*     */ 
/*     */ public class PlonkLibraryCategory
/*     */   extends WurmBorderPanel
/*     */   implements ButtonListener
/*     */ {
/*     */   private static final int CATEGORY_WIDTH = 330;
/*     */   private static final int CATEGORY_HEIGHT = 20;
/*     */   private final WTextureButton buttton;
/*  16 */   private final WurmArrayPanel<FlexComponent> verticalArrayPanel = new WurmArrayPanel<>(0);
/*  17 */   private final WurmArrayPanel<FlexComponent> itemArrayPanel = new WurmArrayPanel<>(0);
/*     */   
/*     */   private final int buttonWidth;
/*     */   private final String title;
/*     */   
/*  22 */   private final Comparator<FlexComponent> comp = new Comparator<FlexComponent>()
/*     */     {
/*     */       
/*     */       public int compare(FlexComponent component1, FlexComponent component2)
/*     */       {
/*  27 */         if (component1 instanceof PlonkLibraryItem && component2 instanceof PlonkLibraryItem) {
/*     */           
/*  29 */           String title1 = ((PlonkLibraryItem)component1).getTitle();
/*  30 */           String title2 = ((PlonkLibraryItem)component2).getTitle();
/*     */           
/*  32 */           return title1.compareTo(title2);
/*     */         } 
/*     */         
/*  35 */         return 0;
/*     */       }
/*     */     };
/*     */ 
/*     */   
/*     */   public PlonkLibraryCategory(String title) {
/*  41 */     super(title);
/*  42 */     this.title = title;
/*     */     
/*  44 */     setSize(330, 20);
/*     */     
/*  46 */     WurmTextPanel titlePanel = new WurmTextPanel("title", false);
/*  47 */     titlePanel.addLine(title);
/*  48 */     titlePanel.width = this.width - 32;
/*  49 */     titlePanel.gameTick();
/*  50 */     titlePanel.text = TextFont.getStaticSizeText();
/*     */     
/*  52 */     ResourceTexture texture = ResourceTextureLoader.getTexture("img.categoryButton");
/*  53 */     this.buttton = new WTextureButton("+ " + title, "", texture, this);
/*  54 */     this.buttton.text = TextFont.getStaticSizeText();
/*  55 */     this.buttton.width = this.width - 32;
/*  56 */     this.buttton.height = 20;
/*  57 */     this.buttton.gameTick();
/*     */     
/*  59 */     this.buttonWidth = this.buttton.width;
/*     */     
/*  61 */     WurmArrayPanel<FlexComponent> horizontalArraypanel = new WurmArrayPanel<>(1);
/*     */     
/*  63 */     horizontalArraypanel.addComponent(new WurmPanel(3, 0, false));
/*  64 */     horizontalArraypanel.addComponent(this.buttton);
/*  65 */     this.verticalArrayPanel.addComponent(horizontalArraypanel);
/*     */     
/*  67 */     setComponent(this.verticalArrayPanel, 0);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void addItem(PlonkLibraryItem item) {
/*  73 */     this.itemArrayPanel.addComponent(item);
/*     */   }
/*     */ 
/*     */   
/*     */   public void removeAllItems() {
/*  78 */     this.itemArrayPanel.removeAllComponents();
/*     */   }
/*     */ 
/*     */   
/*     */   public void sortList() {
/*  83 */     Collections.sort(this.itemArrayPanel.components, this.comp);
/*  84 */     this.itemArrayPanel.layout();
/*  85 */     this.verticalArrayPanel.layout();
/*  86 */     setSize(330, this.verticalArrayPanel.calcHeight());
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
/*  98 */     if (button.label.equals("+ " + this.title)) {
/*     */       
/* 100 */       button.setLabel("- " + this.title);
/* 101 */       this.buttton.text = TextFont.getStaticSizeText();
/* 102 */       this.buttton.width = this.buttonWidth;
/* 103 */       this.buttton.gameTick();
/*     */       
/* 105 */       this.verticalArrayPanel.addComponent(this.itemArrayPanel);
/* 106 */       setSize(330, this.verticalArrayPanel.calcHeight());
/*     */     }
/*     */     else {
/*     */       
/* 110 */       button.setLabel("+ " + this.title);
/* 111 */       this.buttton.text = TextFont.getStaticSizeText();
/* 112 */       this.buttton.width = this.buttonWidth;
/* 113 */       this.buttton.gameTick();
/* 114 */       this.verticalArrayPanel.removeComponent(this.itemArrayPanel);
/* 115 */       setSize(330, 20);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public FlexComponent getComponentAt(int xMouse, int yMouse) {
/* 123 */     return this.verticalArrayPanel.getComponentAt(xMouse, yMouse);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\PlonkLibraryCategory.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */