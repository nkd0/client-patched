/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.renderer.PickData;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.resources.textures.ResourceTexture;
/*     */ import com.wurmonline.client.resources.textures.ResourceTextureLoader;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ import com.wurmonline.client.settings.WindowPosition;
/*     */ import com.wurmonline.client.sound.SoundSource;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class PlonkComponent
/*     */   extends WurmBorderPanel
/*     */   implements WindowSerializer {
/*     */   private final DragController dragger1;
/*     */   private final List<Plonk> plonkList;
/*     */   private final WurmArrayPanel<FlexComponent> plonks;
/*     */   private final WurmScrollPanel scroll;
/*  20 */   final WurmBorderPanel main = new WurmBorderPanel("main");
/*     */   ResourceTexture backgroundPlonkTexture;
/*     */   private final TextureButton togglePlonkLibraryButton; private final TextureButton togglePlonkLibraryButtonGlow; boolean glow; float alphacolour; public void initialize() { this.backgroundPlonkTexture = ResourceTextureLoader.getNearestTexture("img.plonk.background"); this.togglePlonkLibraryButton.loadTexture(); this.togglePlonkLibraryButtonGlow.loadTexture(); } public void addPlonk(short plonkId, String title, String mapping, String iconMapping, int windowWidth, int windowHeight) { if (!isAlreadyInTheList(plonkId)) {
/*     */       Plonk plonk = new Plonk(plonkId, iconMapping, title, mapping, windowWidth, windowHeight); this.plonks.addComponent(plonk); this.plonkList.add(plonk); for (int i = 0; i < this.plonkList.size(); i++)
/*     */         ((Plonk)this.plonkList.get(i)).setUseGlow(false);  plonk.setUseGlow(true); this.scroll.scrollDownToBottom(); this.glow = true; this.alphacolour = 3.0F;
/*     */       if (hud.isComponentEnabled(this))
/*     */         hud.world.getSoundEngine().play("sound.notification", (SoundSource)hud.world.getPlayer().getPos(), 1.0F, 1.0F, 1.0F, true, false); 
/*  27 */     }  } public PlonkComponent() { super("plonk component");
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
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 165 */     this.glow = false;
/* 166 */     this.alphacolour = 3.0F; this.dragger1 = new DragController(this); this.plonkList = new ArrayList<>(); this.plonks = new WurmArrayPanel<>(0); this.plonks.addComponent(new WurmPanel(0, 5, false)); WurmArrayPanel<FlexComponent> horizontal = new WurmArrayPanel<>(1); horizontal.addComponent(new WurmPanel(11, 0, false)); horizontal.addComponent(this.plonks); this.scroll = new WurmScrollPanel(horizontal, false, true); this.scroll.setSize(60, 148); this.scroll.stickyBottom = false; WurmArrayPanel<FlexComponent> horizontal2 = new WurmArrayPanel<>(0); horizontal2.addComponent(new WurmPanel(20, 9, false)); horizontal2.addComponent(this.scroll); this.main.setComponent(horizontal2, 4); setComponent(this.main, 4); setInitialSize(60, 193, false); this.togglePlonkLibraryButton = new TextureButton("img.plonkLibrary", 49, 32, 7, 159, "Toggle Book of Wisdom", 0, 0); this.togglePlonkLibraryButtonGlow = new TextureButton("img.plonkLibrary.glow", 49, 32, 7, 159, "Toggle Book of Wisdom", 0, 0); }
/*     */   public void gameTick() { if (this.glow) { this.alphacolour -= 0.1F; if (this.alphacolour < 0.0F)
/*     */         this.glow = false;  }  for (int i = 0; i < this.plonkList.size(); i++)
/*     */       ((Plonk)this.plonkList.get(i)).updateAlpha();  int indexToremove = -1; for (int j = 0; j < this.plonkList.size(); j++) { if (((Plonk)this.plonkList.get(j)).getRemoveMe()) { indexToremove = j; break; }  }
/*     */      if (indexToremove != -1) { Plonk plonkToRemove = this.plonkList.remove(indexToremove); this.plonks.removeComponent(plonkToRemove); }
/* 171 */      } protected void renderComponent(Queue queue, float alpha) { renderResourceTexture(queue, this.x, this.y, 60, 193, this.backgroundPlonkTexture);
/*     */     
/* 173 */     this.togglePlonkLibraryButton.gameTick(this.x, this.y);
/* 174 */     this.togglePlonkLibraryButtonGlow.gameTick(this.x, this.y);
/*     */     
/* 176 */     this.togglePlonkLibraryButton.render(queue, this.togglePlonkLibraryButton.getIsToggled());
/*     */     
/* 178 */     if (this.glow) {
/*     */       
/* 180 */       this.togglePlonkLibraryButtonGlow.render(queue, this.togglePlonkLibraryButtonGlow.getIsToggled());
/* 181 */       this.togglePlonkLibraryButtonGlow.setColourAlpha(this.alphacolour);
/*     */     } 
/*     */     
/* 184 */     this.main.render(queue, alpha); } protected void mouseDragged(int xMouse, int yMouse) { this.dragger1.mouseDragged(xMouse, yMouse); }
/*     */   protected void leftPressed(int xMouse, int yMouse, int clickCount) { if (this.togglePlonkLibraryButton.checkIfHovered(xMouse, yMouse)) this.togglePlonkLibraryButton.setIsToggled(true);  this.dragger1.leftPressed(xMouse, yMouse, clickCount); }
/*     */   public void pick(PickData pickData, int xMouse, int yMouse) { this.togglePlonkLibraryButton.pick(pickData, xMouse, yMouse); }
/*     */   protected void leftReleased(int xMouse, int yMouse) { if (this.togglePlonkLibraryButton.checkIfHovered(xMouse, yMouse))
/*     */       if (this.togglePlonkLibraryButton.getIsToggled())
/*     */         hud.togglePlonkLibraryVisible();   this.togglePlonkLibraryButton.setIsToggled(false); this.dragger1.leftReleased(xMouse, yMouse); }
/* 190 */   public void rightPressed(int xMouse, int yMouse, int clickCount) { WurmPopup popup = new WurmPopup("Notification", "Options", xMouse, yMouse);
/*     */     
/* 192 */     popup.addSeparator();
/*     */     
/* 194 */     this.dragger1.addContextMenuEntry(popup);
/*     */     
/* 196 */     popup.getClass(); popup.addButton(new WurmPopup.WPopupLiveButton(popup, "Hide notification", null)
/*     */         {
/*     */           
/*     */           protected void handleLeftClick()
/*     */           {
/* 201 */             hud.togglePlonkComponentVisible();
/*     */           }
/*     */         });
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
/* 216 */     hud.showPopupComponent(popup); }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void restorePositionHints(WindowPosition pos) {
/* 222 */     boolean isHidden = ((pos.flags & 0x2) > 0);
/* 223 */     this.dragger1.setDisabled(((pos.flags & 0x4) > 0));
/* 224 */     this.x = pos.x;
/* 225 */     this.y = pos.y;
/* 226 */     this.main.setPosition(this.x, this.y);
/*     */     
/* 228 */     hud.toggleComponent(this, !isHidden);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public WindowPosition createPositionHints() {
/* 234 */     int flags = 0;
/* 235 */     if (!hud.isComponentEnabled(this))
/* 236 */       flags |= 0x2; 
/* 237 */     if (this.dragger1.isDisabled())
/* 238 */       flags |= 0x4; 
/* 239 */     return new WindowPosition(this.x, this.y, flags);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void renderResourceTexture(Queue queue, int xPosition, int yPosition, int width1, int height1, ResourceTexture texture) {
/* 245 */     if (texture != null) {
/* 246 */       Renderer.texturedQuadAlphaBlend(queue, (Texture)texture, 1.0F, 1.0F, 1.0F, 1.0F, xPosition, yPosition, width1, height1, 0.0F, 0.0F, 1.0F, 1.0F);
/*     */     }
/*     */   }
/*     */   
/*     */   private boolean isAlreadyInTheList(short plonkId) {
/* 251 */     for (int i = 0; i < this.plonkList.size(); i++) {
/*     */       
/* 253 */       if (((Plonk)this.plonkList.get(i)).getPlonkId() == plonkId)
/*     */       {
/* 255 */         return true;
/*     */       }
/*     */     } 
/*     */     
/* 259 */     return false;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\PlonkComponent.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */