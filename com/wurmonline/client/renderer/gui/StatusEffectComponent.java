/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.PickData;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.gui.StatusEffect.StatusEffectInfo;
/*     */ import com.wurmonline.client.renderer.gui.StatusEffect.StatusEffectItem;
/*     */ import com.wurmonline.client.renderer.gui.StatusEffect.StatusEffectXmlParser;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ import com.wurmonline.client.settings.WindowPosition;
/*     */ import java.util.HashMap;
/*     */ import java.util.Map;
/*     */ 
/*     */ public class StatusEffectComponent
/*     */   extends StaticComponent implements WindowSerializer {
/*     */   private final DragController dragger;
/*     */   private Map<Long, StatusEffectItem> statusButtonList;
/*  18 */   private StatusEffectSize currentSize = StatusEffectSize.BIG;
/*     */ 
/*     */   
/*     */   private Map<Integer, StatusEffectInfo> statusEffectLibrary;
/*     */   
/*     */   private boolean showTimerText = false;
/*     */ 
/*     */   
/*     */   private enum StatusEffectSize
/*     */   {
/*  28 */     SMALL(16, 5, 2, 15),
/*  29 */     BIG(32, 3, 0, 15);
/*     */     
/*     */     private final int iconSize;
/*     */     
/*     */     private final int paddingSize;
/*     */     private final int textWidthOffset;
/*     */     private final int textHeightOffset;
/*     */     
/*     */     StatusEffectSize(int iconSize, int paddingSize, int textWidthOffset, int textHeightOffset) {
/*  38 */       this.iconSize = iconSize;
/*  39 */       this.paddingSize = paddingSize;
/*  40 */       this.textWidthOffset = textWidthOffset;
/*  41 */       this.textHeightOffset = textHeightOffset;
/*     */     }
/*     */ 
/*     */     
/*     */     public int getIconSize() {
/*  46 */       return this.iconSize;
/*     */     }
/*     */ 
/*     */     
/*     */     public int getPaddingSize() {
/*  51 */       return this.paddingSize;
/*     */     }
/*     */ 
/*     */     
/*     */     public int getTextWidthSize() {
/*  56 */       return this.textWidthOffset;
/*     */     }
/*     */ 
/*     */     
/*     */     public int getTextHeightSize() {
/*  61 */       return this.textHeightOffset;
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public StatusEffectComponent() {
/*  67 */     super("status");
/*  68 */     this.dragger = new DragController(this);
/*  69 */     this.statusButtonList = new HashMap<>();
/*  70 */     setInitialSize(100, 100, false, 1.0F, 0.0F);
/*     */     
/*  72 */     this.statusEffectLibrary = StatusEffectXmlParser.loadXml();
/*     */   }
/*     */ 
/*     */   
/*     */   public void addStatusEffect(long id, int typeId, int duration, String name) {
/*  77 */     StatusEffectInfo info = this.statusEffectLibrary.get(Integer.valueOf(typeId));
/*  78 */     if (info != null)
/*     */     {
/*  80 */       if (this.statusButtonList.containsKey(Long.valueOf(id))) {
/*     */         
/*  82 */         StatusEffectItem item = this.statusButtonList.get(Long.valueOf(id));
/*  83 */         item.setDuration(duration);
/*  84 */         item.setName((name.length() == 0) ? info.getName() : name);
/*     */       
/*     */       }
/*     */       else {
/*     */         
/*  89 */         StatusEffectItem item = new StatusEffectItem((name.length() == 0) ? info.getName() : name, info.getIconId(), duration, this.currentSize.getIconSize(), info.getDescription());
/*  90 */         this.statusButtonList.put(Long.valueOf(id), item);
/*     */       } 
/*     */     }
/*     */     
/*  94 */     updateSize();
/*     */   }
/*     */ 
/*     */   
/*     */   public void removeStatusEffect(long id) {
/*  99 */     this.statusButtonList.remove(Long.valueOf(id));
/* 100 */     updateSize();
/*     */   }
/*     */ 
/*     */   
/*     */   private void updateSize() {
/* 105 */     int row = (this.statusButtonList.size() - 1) / 10;
/*     */     
/* 107 */     if (this.showTimerText) {
/*     */       
/* 109 */       this.width = Math.min(10, this.statusButtonList.size()) * (this.currentSize.getIconSize() + this.currentSize.getPaddingSize() + this.currentSize.getTextWidthSize());
/* 110 */       this.height = (row + 1) * (this.currentSize.getIconSize() + this.currentSize.getPaddingSize() + this.currentSize.getTextHeightSize());
/*     */     }
/*     */     else {
/*     */       
/* 114 */       this.width = Math.min(10, this.statusButtonList.size()) * (this.currentSize.getIconSize() + this.currentSize.getPaddingSize());
/* 115 */       this.height = (row + 1) * (this.currentSize.getIconSize() + this.currentSize.getPaddingSize());
/*     */     } 
/*     */     
/* 118 */     ensureVisible();
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateButtonPosition() {
/* 123 */     int i = 0;
/* 124 */     int j = 0;
/* 125 */     for (StatusEffectItem statusButton : this.statusButtonList.values()) {
/*     */       
/* 127 */       if (i >= 10) {
/*     */         
/* 129 */         i = 0;
/* 130 */         j++;
/*     */       } 
/*     */       
/* 133 */       if (this.showTimerText) {
/*     */         
/* 135 */         statusButton.gameTick(this.x + i * (this.currentSize.getIconSize() + this.currentSize.getPaddingSize() + this.currentSize.getTextWidthSize()), this.y + j * (this.currentSize.getIconSize() + this.currentSize.getPaddingSize() + this.currentSize.getTextHeightSize()));
/*     */       }
/*     */       else {
/*     */         
/* 139 */         statusButton.gameTick(this.x + i * (this.currentSize.getIconSize() + this.currentSize.getPaddingSize()), this.y + j * (this.currentSize.getIconSize() + this.currentSize.getPaddingSize()));
/*     */       } 
/*     */       
/* 142 */       i++;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void pick(PickData pickData, int xMouse, int yMouse) {
/* 149 */     for (StatusEffectItem statusButton : this.statusButtonList.values())
/*     */     {
/* 151 */       statusButton.pick(pickData, xMouse, yMouse);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void renderComponent(Queue queue, float alpha) {
/* 158 */     updateButtonPosition();
/*     */     
/* 160 */     for (StatusEffectItem statusButton : this.statusButtonList.values())
/*     */     {
/* 162 */       statusButton.render(queue, alpha);
/*     */     }
/*     */     
/* 165 */     if (this.showTimerText)
/*     */     {
/* 167 */       for (StatusEffectItem statusButton : this.statusButtonList.values())
/*     */       {
/* 169 */         statusButton.renderText(queue, (this.currentSize == StatusEffectSize.BIG));
/*     */       }
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   private void renderBackground(Queue queue) {
/* 176 */     float bgAlpha = Options.guiTransparancy.value() * 0.25F;
/* 177 */     Renderer.texturedQuadAlphaBlend(queue, (Texture)backgroundTexture, this.r, this.g, this.b, bgAlpha, this.x, this.y, this.width, this.height, 0.0F, 0.0F, 1.0F, 1.0F);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void rightPressed(int xMouse, int yMouse, int clickCount) {
/* 184 */     WurmPopup popup = new WurmPopup("toolbeltMenu", "Options", xMouse, yMouse);
/*     */     
/* 186 */     popup.addSeparator();
/*     */     
/* 188 */     this.dragger.addContextMenuEntry(popup);
/*     */     
/* 190 */     popup.getClass(); popup.addButton(new WurmPopup.WPopupLiveButton(popup, "Toggle timer text", null)
/*     */         {
/*     */           
/*     */           protected void handleLeftClick()
/*     */           {
/* 195 */             StatusEffectComponent.this.toggleTimerText();
/*     */           }
/*     */         });
/*     */     
/* 199 */     popup.getClass(); popup.addButton(new WurmPopup.WPopupLiveButton(popup, "Toggle size", null)
/*     */         {
/*     */           
/*     */           protected void handleLeftClick()
/*     */           {
/* 204 */             StatusEffectComponent.this.toggleSize();
/*     */           }
/*     */         });
/*     */ 
/*     */     
/* 209 */     popup.getClass(); popup.addButton(new WurmPopup.WPopupLiveButton(popup, "Hide status effect", null)
/*     */         {
/*     */           
/*     */           protected void handleLeftClick()
/*     */           {
/* 214 */             hud.toggleStatusEffectComponentVisible();
/*     */           }
/*     */         });
/*     */     
/* 218 */     hud.showPopupComponent(popup);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void leftPressed(int xMouse, int yMouse, int clickCount) {
/* 224 */     this.dragger.leftPressed(xMouse, yMouse, clickCount);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void mouseDragged(int xMouse, int yMouse) {
/* 230 */     this.dragger.mouseDragged(xMouse, yMouse);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void leftReleased(int xMouse, int yMouse) {
/* 236 */     this.dragger.leftReleased(xMouse, yMouse);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void toggleSize() {
/* 241 */     this.currentSize = (this.currentSize == StatusEffectSize.SMALL) ? StatusEffectSize.BIG : StatusEffectSize.SMALL;
/*     */     
/* 243 */     for (StatusEffectItem statusButton : this.statusButtonList.values()) {
/*     */       
/* 245 */       statusButton.setWidth(this.currentSize.getIconSize());
/* 246 */       statusButton.setHeight(this.currentSize.getIconSize());
/*     */     } 
/*     */     
/* 249 */     updateSize();
/*     */   }
/*     */ 
/*     */   
/*     */   protected void toggleTimerText() {
/* 254 */     this.showTimerText = !this.showTimerText;
/* 255 */     updateSize();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void restorePositionHints(WindowPosition pos) {
/* 261 */     boolean isHidden = ((pos.flags & 0x1) > 0);
/* 262 */     this.dragger.setDisabled(((pos.flags & 0x2) > 0));
/* 263 */     setPosition(pos.x, pos.y);
/* 264 */     boolean isBig = ((pos.flags & 0x4) > 0);
/*     */     
/* 266 */     if (isBig) {
/*     */       
/* 268 */       this.currentSize = StatusEffectSize.BIG;
/*     */     }
/*     */     else {
/*     */       
/* 272 */       this.currentSize = StatusEffectSize.SMALL;
/*     */     } 
/*     */     
/* 275 */     this.showTimerText = ((pos.flags & 0x8) > 0);
/*     */     
/* 277 */     for (StatusEffectItem statusButton : this.statusButtonList.values()) {
/*     */       
/* 279 */       statusButton.setWidth(this.currentSize.getIconSize());
/* 280 */       statusButton.setHeight(this.currentSize.getIconSize());
/*     */     } 
/*     */     
/* 283 */     updateSize();
/*     */     
/* 285 */     hud.toggleComponent(this, !isHidden);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public WindowPosition createPositionHints() {
/* 291 */     int flags = 0;
/* 292 */     if (!hud.isComponentEnabled(this)) flags |= 0x1; 
/* 293 */     if (this.dragger.isDisabled()) flags |= 0x2; 
/* 294 */     if (this.currentSize == StatusEffectSize.BIG) flags |= 0x4; 
/* 295 */     if (this.showTimerText) flags |= 0x8; 
/* 296 */     return new WindowPosition(this.x, this.y, flags);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\StatusEffectComponent.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */