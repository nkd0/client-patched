/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.console.ActionClass;
/*     */ import com.wurmonline.client.renderer.Matrix;
/*     */ import com.wurmonline.client.renderer.PickData;
/*     */ import com.wurmonline.client.renderer.backend.Primitive;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.backend.VertexBuffer;
/*     */ import com.wurmonline.client.renderer.cell.CreatureCellRenderable;
/*     */ import com.wurmonline.client.renderer.gui.text.TextFont;
/*     */ import com.wurmonline.client.resources.textures.IconLoader;
/*     */ import com.wurmonline.client.resources.textures.ResourceTextureLoader;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ import com.wurmonline.shared.constants.PlayerAction;
/*     */ import java.nio.FloatBuffer;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ 
/*     */ 
/*     */ public final class SelectBarIronRenderer
/*     */   extends SelectBarRenderer
/*     */ {
/*     */   private Texture unitframes;
/*     */   private final VertexBuffer vbo;
/*     */   private final Matrix matrix;
/*  28 */   private final int bgSizeWidth = 276;
/*  29 */   private final int bgUpperSizeHeight = 40;
/*  30 */   private final int bgButtonSizeHeight = 42;
/*     */   
/*  32 */   private final int bgTotalSizeHeight = 82;
/*     */   
/*  34 */   private final int bgBarWidth = 159;
/*  35 */   private final int bgBarHeight = 7;
/*     */   
/*  37 */   private final int buttonWidth = 32;
/*  38 */   private final int buttonHeight = 32;
/*  39 */   private final int buttonYPositionInWindow = 45;
/*     */ 
/*     */   
/*     */   private float bgScale;
/*     */   
/*  44 */   private float lastSelectedUnitHealth = 0.0F;
/*  45 */   private long lastSelectedId = -1L;
/*     */   
/*     */   private List<SelectBarButton> showingButtonList;
/*     */   
/*     */   private Map<Short, SelectBarButton> buttonList;
/*     */   
/*     */   private TextureButton hideButtonsHotkeyButton;
/*     */   
/*     */   private TextureButton hideButtonsButton;
/*     */   
/*     */   private TextureButton rightClickMenuButton;
/*     */   
/*     */   private Map<Short, SelectBarButtonProperty> buttonPropertyList;
/*     */   private WurmProgressBar progressBar;
/*     */   private final TextFont text;
/*     */   
/*     */   public SelectBarIronRenderer(SelectBar selectBar) {
/*  62 */     super(selectBar);
/*     */     
/*  64 */     this.showingButtonList = new ArrayList<>();
/*  65 */     this.buttonList = new HashMap<>();
/*     */     
/*  67 */     this.buttonPropertyList = SelectBarXml.load();
/*     */     
/*  69 */     this.hideButtonsButton = new TextureButton("img.openclose", 15, 17, 259, 22, "Toggle the button bar", 0, 0, 0, 0, 15, 34, false);
/*  70 */     this.hideButtonsHotkeyButton = new TextureButton("img.toggle.hotkey", 15, 17, 241, 22, "Toggle button hotkey text", 0, 0, 0, 0, 15, 34, false);
/*  71 */     this.rightClickMenuButton = new TextureButton("img.rightclicklist", 15, 17, 223, 22, "Open action menu", 0, 0);
/*     */     
/*  73 */     this.progressBar = new WurmProgressBar("");
/*  74 */     this.progressBar.setRenderbackground(false);
/*  75 */     this.progressBar.text = TextFont.getStaticSizeText();
/*  76 */     this.progressBar.width = 159;
/*  77 */     this.progressBar.setCustomHeight(6);
/*     */     
/*  79 */     this.text = TextFont.getStaticSizeText();
/*     */     
/*  81 */     this.vbo = VertexBuffer.create(VertexBuffer.Usage.GUI, 16, true, false, false, false, false, 2, 0, true, true);
/*  82 */     this.matrix = new Matrix();
/*     */   }
/*     */ 
/*     */   
/*     */   public void addButton(PlayerAction action) {
/*  87 */     SelectBarButton button = this.buttonList.get(Short.valueOf(action.getId()));
/*     */ 
/*     */     
/*  90 */     if (button != null) {
/*     */       
/*  92 */       this.showingButtonList.add(button);
/*     */     }
/*     */     else {
/*     */       
/*  96 */       SelectBarButtonProperty property = this.buttonPropertyList.get(Short.valueOf(action.getId()));
/*     */       
/*  98 */       String buttonName = "";
/*  99 */       int xTile = 0;
/* 100 */       int yTile = 0;
/*     */       
/* 102 */       if (property != null) {
/*     */         
/* 104 */         buttonName = property.getName();
/* 105 */         xTile = property.getX();
/* 106 */         yTile = property.getY();
/*     */       } 
/*     */       
/* 109 */       SelectBarButton newButton = new SelectBarButton(action, "img.select", 32, 32, 0, 0, buttonName, 0, 0, xTile, yTile, 512, 512, false);
/*     */ 
/*     */       
/* 112 */       newButton.loadTexture();
/* 113 */       newButton.setLocalPositionY(45);
/*     */       
/* 115 */       this.buttonList.put(Short.valueOf(action.getId()), newButton);
/* 116 */       this.showingButtonList.add(newButton);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void init() {
/* 123 */     this.bgScale = 1.0F;
/*     */     
/* 125 */     this.unitframes = (Texture)ResourceTextureLoader.getNowrapLinearTexture("img.texture.gui.unitframes");
/*     */     
/* 127 */     updatePosition();
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 132 */     FloatBuffer uniBuffer = this.vbo.lock();
/*     */ 
/*     */     
/* 135 */     float[] tex = GaugeComponent.TranslateLocationtoUV(0, 220, 276, 40, 512, 512);
/* 136 */     uniBuffer.put(new float[] { 0.0F, 40.0F, 0.0F });
/* 137 */     uniBuffer.put(new float[] { tex[2], tex[3] });
/* 138 */     uniBuffer.put(new float[] { 276.0F, 40.0F, 0.0F });
/* 139 */     uniBuffer.put(new float[] { tex[4], tex[5] });
/* 140 */     uniBuffer.put(new float[] { 276.0F, 0.0F, 0.0F });
/* 141 */     uniBuffer.put(new float[] { tex[6], tex[7] });
/* 142 */     uniBuffer.put(new float[] { 0.0F, 0.0F, 0.0F });
/* 143 */     uniBuffer.put(new float[] { tex[0], tex[1] });
/*     */ 
/*     */     
/* 146 */     tex = GaugeComponent.TranslateLocationtoUV(0, 260, 276, 42, 512, 512);
/* 147 */     uniBuffer.put(new float[] { 0.0F, 42.0F, 0.0F });
/* 148 */     uniBuffer.put(new float[] { tex[2], tex[3] });
/* 149 */     uniBuffer.put(new float[] { 276.0F, 42.0F, 0.0F });
/* 150 */     uniBuffer.put(new float[] { tex[4], tex[5] });
/* 151 */     uniBuffer.put(new float[] { 276.0F, 0.0F, 0.0F });
/* 152 */     uniBuffer.put(new float[] { tex[6], tex[7] });
/* 153 */     uniBuffer.put(new float[] { 0.0F, 0.0F, 0.0F });
/* 154 */     uniBuffer.put(new float[] { tex[0], tex[1] });
/*     */ 
/*     */     
/* 157 */     tex = GaugeComponent.TranslateLocationtoUV(1, 159, 159, 7, 512, 512);
/* 158 */     uniBuffer.put(new float[] { 0.0F, 7.0F, 0.0F });
/* 159 */     uniBuffer.put(new float[] { tex[2], tex[3] });
/* 160 */     uniBuffer.put(new float[] { 159.0F, 7.0F, 0.0F });
/* 161 */     uniBuffer.put(new float[] { tex[4], tex[5] });
/* 162 */     uniBuffer.put(new float[] { 159.0F, 0.0F, 0.0F });
/* 163 */     uniBuffer.put(new float[] { tex[6], tex[7] });
/* 164 */     uniBuffer.put(new float[] { 0.0F, 0.0F, 0.0F });
/* 165 */     uniBuffer.put(new float[] { tex[0], tex[1] });
/*     */ 
/*     */     
/* 168 */     tex = GaugeComponent.TranslateLocationtoUV(1, 131, 159, 7, 512, 512);
/* 169 */     uniBuffer.put(new float[] { 0.0F, 7.0F, 0.0F });
/* 170 */     uniBuffer.put(new float[] { tex[2], tex[3] });
/* 171 */     uniBuffer.put(new float[] { 159.0F, 7.0F, 0.0F });
/* 172 */     uniBuffer.put(new float[] { tex[4], tex[5] });
/* 173 */     uniBuffer.put(new float[] { 159.0F, 0.0F, 0.0F });
/* 174 */     uniBuffer.put(new float[] { tex[6], tex[7] });
/* 175 */     uniBuffer.put(new float[] { 0.0F, 0.0F, 0.0F });
/* 176 */     uniBuffer.put(new float[] { tex[0], tex[1] });
/*     */     
/* 178 */     this.vbo.unlock();
/*     */     
/* 180 */     this.rightClickMenuButton.loadTexture();
/* 181 */     this.hideButtonsButton.loadTexture();
/* 182 */     this.hideButtonsHotkeyButton.loadTexture();
/*     */     
/* 184 */     this.rightClickMenuButton.loadTexture();
/* 185 */     this.hideButtonsButton.loadTexture();
/* 186 */     this.hideButtonsHotkeyButton.loadTexture();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void renderComponent(Queue queue, float alpha) {
/* 194 */     Primitive p = queue.reservePrimitive();
/* 195 */     p.copyStateFrom(Renderer.stateAlphaBlend);
/* 196 */     p.num = 1;
/* 197 */     p.type = Primitive.Type.QUADS;
/* 198 */     p.texture[0] = this.unitframes;
/* 199 */     p.vertex = this.vbo;
/* 200 */     this.matrix.fromTranslationAndNonUniformScale(this.selectBar.x, this.selectBar.y, 0.0F, this.bgScale, this.bgScale, 1.0F);
/* 201 */     queue.queue(p, this.matrix);
/*     */     
/* 203 */     if (shouldRenderActionButtons()) {
/*     */ 
/*     */       
/* 206 */       p = queue.reservePrimitive();
/* 207 */       p.copyStateFrom(Renderer.stateAlphaBlend);
/* 208 */       p.num = 1;
/* 209 */       p.type = Primitive.Type.QUADS;
/* 210 */       p.texture[0] = this.unitframes;
/* 211 */       p.vertex = this.vbo;
/* 212 */       p.offset = 4;
/* 213 */       this.matrix.fromTranslationAndNonUniformScale(this.selectBar.x, this.selectBar.y + 40.0F, 0.0F, this.bgScale, this.bgScale, 1.0F);
/* 214 */       queue.queue(p, this.matrix);
/*     */     } 
/*     */     
/* 217 */     if (this.selectBar.showHealth) {
/*     */       
/* 219 */       p = queue.reservePrimitive();
/* 220 */       p.copyStateFrom(Renderer.stateAlphaBlend);
/* 221 */       p.num = 2;
/* 222 */       p.type = Primitive.Type.QUADS;
/* 223 */       p.texture[0] = this.unitframes;
/* 224 */       p.vertex = this.vbo;
/* 225 */       p.offset = 8;
/* 226 */       this.matrix.fromTranslationAndNonUniformScale((this.selectBar.x + 42), this.selectBar.y + 30.0F, 0.0F, this.bgScale, this.bgScale, 1.0F);
/* 227 */       queue.queue(p, this.matrix);
/*     */     } 
/*     */     
/* 230 */     this.hideButtonsButton.gameTick(this.selectBar.x, this.selectBar.y);
/* 231 */     this.hideButtonsButton.render(queue, false);
/*     */     
/* 233 */     this.hideButtonsHotkeyButton.gameTick(this.selectBar.x, this.selectBar.y);
/* 234 */     this.hideButtonsHotkeyButton.render(queue, false);
/*     */     
/* 236 */     this.rightClickMenuButton.gameTick(this.selectBar.x, this.selectBar.y);
/* 237 */     this.rightClickMenuButton.render(queue, this.rightClickMenuButton.getIsToggled());
/*     */     
/* 239 */     renderButtons(queue);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 244 */     this.progressBar.setPosition(this.selectBar.x + 38, this.selectBar.y + 22);
/* 245 */     this.progressBar.render(queue, alpha);
/*     */     
/* 247 */     this.text.moveTo(this.selectBar.x + 58, this.selectBar.y + this.text.getHeight() + 2);
/*     */     
/* 249 */     if (this.selectBar.selectedUnit != null) {
/* 250 */       this.text.paint(queue, this.selectBar.selectedUnitName);
/*     */     } else {
/* 252 */       this.text.paint(queue, "Nothing selected");
/*     */     } 
/* 254 */     renderButtonsText(queue);
/*     */   }
/*     */ 
/*     */   
/*     */   private void updateDamageVBO() {
/* 259 */     if (this.selectBar.showHealth && this.selectBar.selectedUnit != null && (this.lastSelectedUnitHealth != this.selectBar.selectedUnitHealth || this.lastSelectedId == this.selectBar.selectedUnit
/*     */       
/* 261 */       .getId())) {
/*     */ 
/*     */       
/* 264 */       int newW = (int)(this.selectBar.selectedUnitHealth / 100.0F * 159.0F);
/* 265 */       float[] tex = GaugeComponent.TranslateLocationtoUV(1, 131, newW, 7, 512, 512);
/*     */       
/* 267 */       FloatBuffer uniBuffer = this.vbo.lock();
/*     */ 
/*     */       
/* 270 */       uniBuffer.put(65, newW);
/* 271 */       uniBuffer.put(70, newW);
/*     */       
/* 273 */       uniBuffer.put(68, tex[4]);
/* 274 */       uniBuffer.put(73, tex[4]);
/*     */       
/* 276 */       this.vbo.unlock();
/*     */       
/* 278 */       this.lastSelectedUnitHealth = this.selectBar.selectedUnitHealth;
/* 279 */       this.lastSelectedId = this.selectBar.selectedUnit.getId();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void updatePosition() {
/* 287 */     if (shouldRenderActionButtons()) {
/*     */       
/* 289 */       int newWidth = (int)(276.0F * this.bgScale);
/* 290 */       int newHeight = (int)(82.0F * this.bgScale);
/* 291 */       this.selectBar.setSize(newWidth, newHeight);
/*     */     
/*     */     }
/*     */     else {
/*     */       
/* 296 */       int newWidth = (int)(276.0F * this.bgScale);
/* 297 */       int newHeight = (int)(40.0F * this.bgScale);
/* 298 */       this.selectBar.setSize(newWidth, newHeight);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void rightPressed(int xMouse, int yMouse, int clickCount) {
/* 305 */     if (xMouse < this.selectBar.x + 276.0F * this.bgScale - 4.0F && this.selectBar.selectedUnit != null) {
/*     */       
/* 307 */       WurmComponent.hud.popupRequested(xMouse, yMouse, this.selectBar.selectedUnit.getHoverName(), this.selectBar.selectedUnit.getId());
/*     */     }
/*     */     else {
/*     */       
/* 311 */       WurmPopup popup = new WurmPopup("selectedBar", "Options", xMouse, yMouse);
/*     */       
/* 313 */       popup.addSeparator();
/*     */       
/* 315 */       this.selectBar.dragger.addContextMenuEntry(popup);
/*     */       
/* 317 */       popup.getClass(); popup.addButton(new WurmPopup.WPopupLiveButton(popup, "Hide window", null)
/*     */           {
/*     */             
/*     */             protected void handleLeftClick()
/*     */             {
/* 322 */               hud.toggleSelectedBarVisible();
/*     */             }
/*     */           });
/*     */       
/* 326 */       WurmComponent.hud.showPopupComponent(popup);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void gameTick() {
/* 333 */     if (this.selectBar.selectedUnit != null)
/*     */     {
/* 335 */       if (this.selectBar.selectedUnit instanceof CreatureCellRenderable) {
/* 336 */         this.selectBar.selectedUnitHealth = this.selectBar.selectedUnitHealth * 0.8F + 0.2F * ((CreatureCellRenderable)this.selectBar.selectedUnit).getPercentHealth();
/*     */       }
/*     */     }
/* 339 */     updateDamageVBO();
/*     */   }
/*     */ 
/*     */   
/*     */   private void renderButtons(Queue queue) {
/* 344 */     if (shouldRenderActionButtons())
/*     */     {
/* 346 */       for (int i = 0; i < this.showingButtonList.size(); i++) {
/*     */         
/* 348 */         ((SelectBarButton)this.showingButtonList.get(i)).gameTick(3 + this.selectBar.x + i * 34, this.selectBar.y);
/* 349 */         ((SelectBarButton)this.showingButtonList.get(i)).render(queue, ((SelectBarButton)this.showingButtonList.get(i)).getIsToggled());
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void renderIcon(Queue queue) {
/* 357 */     if (this.selectBar.selectedIconTexture == null)
/*     */     {
/* 359 */       if (this.selectBar.selectedIconId != -1)
/*     */       {
/* 361 */         this.selectBar.selectedIconTexture = (Texture)IconLoader.getIcon(Short.valueOf(this.selectBar.selectedIconId));
/*     */       }
/*     */     }
/*     */     
/* 365 */     if (this.selectBar.selectedIconTexture != null)
/*     */     {
/* 367 */       Renderer.texturedQuadAlphaBlend(queue, this.selectBar.selectedIconTexture, 1.0F, 1.0F, 1.0F, 1.0F, (this.selectBar.x + 4), (this.selectBar.y + 4), 32.0F, 32.0F, 0.0F, 0.0F, 1.0F, 1.0F);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   private void renderButtonsText(Queue queue) {
/* 373 */     if (shouldRenderActionButtons() && shouldRenderActionHotkeyText())
/*     */     {
/* 375 */       for (int i = 0; i < this.showingButtonList.size(); i++)
/*     */       {
/* 377 */         ((SelectBarButton)this.showingButtonList.get(i)).renderText(queue);
/*     */       }
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean leftPressed(int xMouse, int yMouse, int clickCount) {
/* 385 */     if (shouldRenderActionButtons())
/*     */     {
/* 387 */       for (int i = 0; i < this.showingButtonList.size(); i++) {
/*     */         
/* 389 */         if (((SelectBarButton)this.showingButtonList.get(i)).checkIfHovered(xMouse, yMouse)) {
/*     */           
/* 391 */           ((SelectBarButton)this.showingButtonList.get(i)).setIsToggled(true);
/* 392 */           return true;
/*     */         } 
/*     */       } 
/*     */     }
/*     */     
/* 397 */     if (this.hideButtonsButton.checkIfHovered(xMouse, yMouse))
/*     */     {
/* 399 */       toggleButtonBar();
/*     */     }
/* 401 */     if (this.hideButtonsHotkeyButton.checkIfHovered(xMouse, yMouse)) {
/*     */       
/* 403 */       this.hideButtonsHotkeyButton.setIsToggled(!this.hideButtonsHotkeyButton.getIsToggled());
/*     */     }
/* 405 */     else if (this.rightClickMenuButton.checkIfHovered(xMouse, yMouse)) {
/*     */       
/* 407 */       this.rightClickMenuButton.setIsToggled(true);
/*     */     } 
/*     */     
/* 410 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void leftReleased(int xMouse, int yMouse) {
/* 416 */     if (shouldRenderActionButtons())
/*     */     {
/* 418 */       for (int i = 0; i < this.showingButtonList.size(); i++) {
/*     */         
/* 420 */         if (((SelectBarButton)this.showingButtonList.get(i)).getIsToggled())
/*     */         {
/* 422 */           if (((SelectBarButton)this.showingButtonList.get(i)).checkIfHovered(xMouse, yMouse))
/*     */           {
/* 424 */             sendAction(this.showingButtonList.get(i));
/*     */           }
/*     */         }
/*     */         
/* 428 */         ((SelectBarButton)this.showingButtonList.get(i)).setIsToggled(false);
/*     */       } 
/*     */     }
/*     */     
/* 432 */     if (this.rightClickMenuButton.getIsToggled())
/*     */     {
/* 434 */       if (this.rightClickMenuButton.checkIfHovered(xMouse, yMouse))
/*     */       {
/* 436 */         if (this.selectBar.selectedUnit != null)
/*     */         {
/* 438 */           WurmComponent.hud.popupRequested(xMouse, yMouse, this.selectBar.selectedUnit.getHoverName(), this.selectBar.selectedUnit.getId());
/*     */         }
/*     */       }
/*     */     }
/*     */     
/* 443 */     this.rightClickMenuButton.setIsToggled(false);
/*     */   }
/*     */ 
/*     */   
/*     */   private void sendAction(SelectBarButton selectBarButton) {
/* 448 */     if (this.selectBar.selectedUnit != null)
/*     */     {
/* 450 */       WurmComponent.hud.sendAction(selectBarButton.getAction(), this.selectBar.selectedUnit.getId());
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void pick(PickData pickData, int xMouse, int yMouse) {
/* 457 */     this.hideButtonsButton.pick(pickData, xMouse, yMouse);
/* 458 */     this.hideButtonsHotkeyButton.pick(pickData, xMouse, yMouse);
/* 459 */     this.rightClickMenuButton.pick(pickData, xMouse, yMouse);
/*     */     
/* 461 */     if (shouldRenderActionButtons())
/*     */     {
/* 463 */       for (int i = 0; i < this.showingButtonList.size(); i++) {
/*     */         
/* 465 */         if (((SelectBarButton)this.showingButtonList.get(i)).checkIfHovered(xMouse, yMouse)) {
/*     */           
/* 467 */           pickData.addText(((SelectBarButton)this.showingButtonList.get(i)).getPickDataText());
/* 468 */           pickData.addText(((SelectBarButton)this.showingButtonList.get(i)).getHotkey());
/*     */           return;
/*     */         } 
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void addActions(List<PlayerAction> actionList) {
/* 478 */     this.showingButtonList.clear();
/*     */     
/* 480 */     addButton(PlayerAction.EXAMINE);
/*     */     
/* 482 */     for (int i = 0; i < actionList.size(); i++)
/*     */     {
/* 484 */       addButton(actionList.get(i));
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 491 */     initializeButtons();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void clearActions() {
/* 497 */     this.showingButtonList.clear();
/*     */   }
/*     */ 
/*     */   
/*     */   private void initializeButtons() {
/* 502 */     for (int i = 0; i < this.showingButtonList.size(); i++) {
/*     */       String button;
/* 504 */       switch (i) {
/*     */ 
/*     */         
/*     */         case 0:
/* 508 */           button = WurmComponent.hud.console.getFirstBinding(ActionClass.SELECT_BUTTON_1);
/* 509 */           ((SelectBarButton)this.showingButtonList.get(i)).setHotkeyText(button);
/*     */           break;
/*     */ 
/*     */         
/*     */         case 1:
/* 514 */           button = WurmComponent.hud.console.getFirstBinding(ActionClass.SELECT_BUTTON_2);
/* 515 */           ((SelectBarButton)this.showingButtonList.get(i)).setHotkeyText(button);
/*     */           break;
/*     */ 
/*     */         
/*     */         case 2:
/* 520 */           button = WurmComponent.hud.console.getFirstBinding(ActionClass.SELECT_BUTTON_3);
/* 521 */           ((SelectBarButton)this.showingButtonList.get(i)).setHotkeyText(button);
/*     */           break;
/*     */ 
/*     */         
/*     */         case 3:
/* 526 */           button = WurmComponent.hud.console.getFirstBinding(ActionClass.SELECT_BUTTON_4);
/* 527 */           ((SelectBarButton)this.showingButtonList.get(i)).setHotkeyText(button);
/*     */           break;
/*     */ 
/*     */         
/*     */         case 4:
/* 532 */           button = WurmComponent.hud.console.getFirstBinding(ActionClass.SELECT_BUTTON_5);
/* 533 */           ((SelectBarButton)this.showingButtonList.get(i)).setHotkeyText(button);
/*     */           break;
/*     */ 
/*     */         
/*     */         case 5:
/* 538 */           button = WurmComponent.hud.console.getFirstBinding(ActionClass.SELECT_BUTTON_6);
/* 539 */           ((SelectBarButton)this.showingButtonList.get(i)).setHotkeyText(button);
/*     */           break;
/*     */ 
/*     */         
/*     */         case 6:
/* 544 */           button = WurmComponent.hud.console.getFirstBinding(ActionClass.SELECT_BUTTON_7);
/* 545 */           ((SelectBarButton)this.showingButtonList.get(i)).setHotkeyText(button);
/*     */           break;
/*     */ 
/*     */         
/*     */         case 7:
/* 550 */           button = WurmComponent.hud.console.getFirstBinding(ActionClass.SELECT_BUTTON_8);
/* 551 */           ((SelectBarButton)this.showingButtonList.get(i)).setHotkeyText(button);
/*     */           break;
/*     */ 
/*     */         
/*     */         default:
/* 556 */           ((SelectBarButton)this.showingButtonList.get(i)).setHotkeyText("");
/*     */           break;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void pressButton(int buttonIndex) {
/* 566 */     if (this.showingButtonList.size() > buttonIndex) {
/*     */       
/* 568 */       SelectBarButton button = this.showingButtonList.get(buttonIndex);
/* 569 */       sendAction(button);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateButtons() {
/* 576 */     initializeButtons();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean shouldRenderActionButtons() {
/* 582 */     return !this.hideButtonsButton.getIsToggled();
/*     */   }
/*     */ 
/*     */   
/*     */   private boolean shouldRenderActionHotkeyText() {
/* 587 */     return !this.hideButtonsHotkeyButton.getIsToggled();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setProgress(float progress, String actionMessage, boolean changeColor) {
/* 594 */     this.progressBar.setProgress(progress, "", changeColor);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean getButtonsEnabled() {
/* 600 */     return !this.hideButtonsButton.getIsToggled();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void toggleButtonBar() {
/* 606 */     this.hideButtonsButton.setIsToggled(!this.hideButtonsButton.getIsToggled());
/* 607 */     updatePosition();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\SelectBarIronRenderer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */