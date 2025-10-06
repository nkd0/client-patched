/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.gui.text.TextFont;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class LookingForVillageItem
/*     */   extends FlexComponent
/*     */   implements ButtonListener, InputFieldListener
/*     */ {
/*     */   private final WurmImage image;
/*     */   private final WurmTextPanel nameTextPanel;
/*     */   private final WurmTextPanel descriptionTextPanel;
/*     */   private final WurmTextPanel creatorTextPanel;
/*     */   private final int nameTextHeight;
/*     */   private final int nameDescriptionHeight;
/*     */   private final WButton sendPmButton;
/*     */   private final WurmInputField inputField;
/*     */   private final String creator;
/*     */   private final WurmArrayPanel<FlexComponent> villageNameTextPanel;
/*     */   private final WurmArrayPanel<FlexComponent> descriptionPanel;
/*     */   private static final int L_BORDER = 12;
/*     */   private static final int T_BORDER = 13;
/*     */   private static final int B_BORDER = 16;
/*     */   private static final int R_BORDER = 16;
/*     */   
/*     */   public LookingForVillageItem(String villageName, String description, String creator, boolean isOnline) {
/*  36 */     super(villageName);
/*     */     
/*  38 */     this.creator = creator;
/*  39 */     int componentWidht = 600;
/*  40 */     this.width = 600;
/*  41 */     this.height = 200;
/*     */     
/*  43 */     this.villageNameTextPanel = new WurmArrayPanel<>(0);
/*  44 */     this.descriptionPanel = new WurmArrayPanel<>(0);
/*     */     
/*  46 */     this.nameTextPanel = new WurmTextPanel(true);
/*  47 */     this.nameTextPanel.newLineInset = "";
/*  48 */     this.nameTextPanel.addLine("Village name: " + villageName);
/*  49 */     this.nameTextPanel.text = TextFont.getStaticSizeText();
/*  50 */     this.nameTextPanel.width = this.width;
/*  51 */     this.nameTextPanel.gameTick();
/*     */     
/*  53 */     this.creatorTextPanel = new WurmTextPanel(true);
/*  54 */     this.creatorTextPanel.newLineInset = "";
/*  55 */     this.creatorTextPanel.addLine("Contact: " + creator);
/*  56 */     this.creatorTextPanel.text = TextFont.getStaticSizeText();
/*  57 */     this.creatorTextPanel.width = this.width;
/*  58 */     this.creatorTextPanel.gameTick();
/*     */ 
/*     */     
/*  61 */     if (isOnline) {
/*     */       
/*  63 */       this.image = new WurmImage("AnnotationIcon11", "Online");
/*  64 */       this.image.width = 16;
/*  65 */       this.image.height = 16;
/*     */     }
/*     */     else {
/*     */       
/*  69 */       this.image = new WurmImage("AnnotationIcon12", "Offline");
/*  70 */       this.image.width = 16;
/*  71 */       this.image.height = 16;
/*     */     } 
/*     */     
/*  74 */     WurmArrayPanel<FlexComponent> creatorFlex = new WurmArrayPanel<>(1);
/*  75 */     creatorFlex.addComponent(new WurmPanel(3, 0, false));
/*  76 */     creatorFlex.addComponent(this.image);
/*  77 */     creatorFlex.addComponent(this.creatorTextPanel);
/*     */     
/*  79 */     this.villageNameTextPanel.addComponent(this.nameTextPanel);
/*  80 */     this.villageNameTextPanel.addComponent(creatorFlex);
/*  81 */     this.villageNameTextPanel.setSize(this.width, 50);
/*  82 */     this.nameTextHeight = this.villageNameTextPanel.calcHeight();
/*     */     
/*  84 */     this.descriptionTextPanel = new WurmTextPanel(true);
/*  85 */     this.descriptionTextPanel.newLineInset = "";
/*  86 */     this.descriptionTextPanel.addLine("Description: " + description);
/*  87 */     this.descriptionTextPanel.text = TextFont.getStaticSizeText();
/*  88 */     this.descriptionTextPanel.width = this.width;
/*  89 */     this.descriptionTextPanel.gameTick();
/*  90 */     this.descriptionPanel.addComponent(this.descriptionTextPanel);
/*     */     
/*  92 */     String startText = "Hi, I'm interested in joining your village";
/*  93 */     this.inputField = new WurmInputField("inputField", this);
/*  94 */     this.inputField.setText("Hi, I'm interested in joining your village");
/*  95 */     this.inputField.text = TextFont.getStaticSizeText();
/*  96 */     this.inputField.width = TextFont.getStaticSizeText().getWidth("Hi, I'm interested in joining your village") + 32;
/*  97 */     this.inputField.height = 20;
/*  98 */     this.inputField.setLineHeight(20);
/*  99 */     this.inputField.setMaxLines(1);
/*     */     
/* 101 */     this.inputField.gameTick();
/* 102 */     this.inputField.sizeFlags = 3;
/*     */     
/* 104 */     this.sendPmButton = new WButton("Send pm", this);
/* 105 */     this.sendPmButton.text = TextFont.getStaticSizeText();
/* 106 */     this.sendPmButton.width = TextFont.getStaticSizeText().getWidth("Send pm") + 12;
/* 107 */     this.sendPmButton.height = 20;
/* 108 */     this.sendPmButton.sizeFlags = 3;
/*     */     
/* 110 */     WurmArrayPanel<FlexComponent> buttonFlex = new WurmArrayPanel<>(1);
/* 111 */     buttonFlex.addComponent(new WurmPanel(10, 0, false));
/* 112 */     buttonFlex.addComponent(this.inputField);
/* 113 */     buttonFlex.addComponent(new WurmPanel(10, 0, false));
/* 114 */     buttonFlex.addComponent(this.sendPmButton);
/*     */     
/* 116 */     this.descriptionPanel.addComponent(new WurmPanel(10, 10, false));
/* 117 */     this.descriptionPanel.addComponent(buttonFlex);
/* 118 */     this.descriptionPanel.setSize(this.width, 50);
/* 119 */     this.nameDescriptionHeight = this.descriptionPanel.calcHeight();
/*     */     
/* 121 */     int descriptionWidth = this.descriptionPanel.calcWidth();
/* 122 */     int nameWidth = this.villageNameTextPanel.calcWidth();
/*     */     
/* 124 */     int result = Math.min(Math.max(nameWidth, descriptionWidth), 600);
/*     */     
/* 126 */     setSize(result, this.nameTextHeight + this.nameDescriptionHeight + 40);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void renderComponent(Queue queue, float frac) {
/* 133 */     renderBackground(queue);
/*     */     
/* 135 */     this.villageNameTextPanel.setPosition(this.x + 7, this.y + 10);
/* 136 */     this.villageNameTextPanel.render(queue, frac);
/*     */     
/* 138 */     this.descriptionPanel.setPosition(this.x + 7, this.y + this.nameTextHeight + 20);
/* 139 */     this.descriptionPanel.render(queue, frac);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void renderBackground(Queue queue) {
/* 145 */     drawTexTilingH(queue, (Texture)panelTextureTilingH, this.r, this.g, this.b, 1.0F, this.x + 12, this.y, this.width - 12 - 16, 13, 128, 13);
/* 146 */     drawTexTilingH(queue, (Texture)panelTextureTilingH, this.r, this.g, this.b, 1.0F, this.x + 12, this.y + this.height - 16, this.width - 12 - 16, 16, 141, 16);
/*     */ 
/*     */     
/* 149 */     drawTexTilingV(queue, (Texture)panelTextureTilingV, this.r, this.g, this.b, 1.0F, this.x, this.y + 13, 12, this.height - 13 - 16, 32, 12);
/* 150 */     drawTexTilingV(queue, (Texture)panelTextureTilingV, this.r, this.g, this.b, 1.0F, this.x + this.width - 16, this.y + 13, 16, this.height - 13 - 16, 44, 16);
/*     */ 
/*     */     
/* 153 */     drawTexture(queue, (Texture)panelTexture, this.r, this.g, this.b, 1.0F, this.x, this.y, 12, 13, 4, 19, 12, 13);
/* 154 */     drawTexture(queue, (Texture)panelTexture, this.r, this.g, this.b, 1.0F, this.x + this.width - 16, this.y, 16, 13, 16, 19, 16, 13);
/*     */     
/* 156 */     drawTexture(queue, (Texture)panelTexture, this.r, this.g, this.b, 1.0F, this.x, this.y + this.height - 16, 12, 16, 4, 32, 12, 16);
/* 157 */     drawTexture(queue, (Texture)panelTexture, this.r, this.g, this.b, 1.0F, this.x + this.width - 16, this.y + this.height - 16, 16, 16, 16, 32, 16, 16);
/*     */ 
/*     */     
/* 160 */     int wBg = this.width - 12 - 16;
/* 161 */     int hBg = this.height - 13 - 16;
/* 162 */     float u = wBg / 64.0F;
/* 163 */     float v = hBg / 64.0F;
/*     */     
/* 165 */     Renderer.texturedQuadAlphaBlend(queue, (Texture)backgroundTexture2, this.r, this.g, this.b, 1.0F, (this.x + 12), (this.y + 13), wBg, hBg, 0.0F, 0.0F, u, v);
/*     */ 
/*     */     
/* 168 */     drawTexTilingH(queue, (Texture)panelTextureTilingH, this.r, this.g, this.b, 1.0F, this.x + 12, this.y + this.nameTextHeight + 20, this.width - 12 - 16, 3, 136, 3);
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
/* 180 */     if (this.inputField != null && !this.inputField.getText().isEmpty()) {
/* 181 */       hud.handleInput("/tell " + this.creator + " " + this.inputField.getText());
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void handleInput(String input) {
/* 187 */     hud.handleInput("/tell " + this.creator + " " + input);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void handleInputChanged(WurmInputField field, String input) {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void handleEscape(WurmInputField field) {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public FlexComponent getComponentAt(int xMouse, int yMouse) {
/* 205 */     if (this.inputField.contains(xMouse, yMouse))
/*     */     {
/* 207 */       return this.inputField;
/*     */     }
/* 209 */     if (this.sendPmButton.contains(xMouse, yMouse))
/*     */     {
/* 211 */       return this.sendPmButton;
/*     */     }
/* 213 */     if (this.image.contains(xMouse, yMouse))
/*     */     {
/* 215 */       return this.image;
/*     */     }
/*     */     
/* 218 */     return null;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\LookingForVillageItem.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */