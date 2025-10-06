/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.cell.CreatureCellRenderable;
/*     */ import com.wurmonline.client.settings.WindowPosition;
/*     */ 
/*     */ public class TargetWindow
/*     */   extends StaticComponent
/*     */   implements WindowSerializer
/*     */ {
/*     */   protected static final long NO_TARGET = -1L;
/*  13 */   protected long targetId = -1L;
/*  14 */   protected String targetName = "";
/*  15 */   protected CreatureCellRenderable creature = null;
/*  16 */   protected float targetHealth = 0.0F;
/*     */   
/*     */   protected final DragController dragger;
/*     */   
/*     */   private TargetWindowRenderer renderer;
/*     */   
/*     */   public TargetWindow() {
/*  23 */     super("Target window");
/*  24 */     this.dragger = new DragController(this);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void gameTick() {
/*  30 */     this.renderer.gameTick();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void renderComponent(Queue queue, float alpha) {
/*  36 */     this.renderer.renderComponent(queue, alpha);
/*     */   }
/*     */ 
/*     */   
/*     */   public void createRenderer() {
/*  41 */     if (Options.guiSkins.value() == 1) {
/*     */       
/*  43 */       this.renderer = new TargetIronRenderer(this);
/*     */     } else {
/*  45 */       this.renderer = new TargetClassicRenderer(this);
/*     */     } 
/*  47 */     this.renderer.init();
/*  48 */     this.renderer.updatePosition();
/*     */   }
/*     */ 
/*     */   
/*     */   public void clearTarget() {
/*  53 */     setTarget(-1L, "", (CreatureCellRenderable)null);
/*  54 */     this.renderer.updatePosition();
/*     */   }
/*     */ 
/*     */   
/*     */   public void setTarget(long id, String name, CreatureCellRenderable creature) {
/*  59 */     this.targetId = id;
/*  60 */     this.targetName = name;
/*  61 */     this.creature = creature;
/*     */     
/*  63 */     this.renderer.updatePosition();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void restorePositionHints(WindowPosition pos) {
/*  69 */     setPosition(pos.x, pos.y);
/*     */     
/*  71 */     if ((pos.flags & 0x1) > 0) {
/*  72 */       this.dragger.setDisabled(true);
/*     */     } else {
/*  74 */       this.dragger.setDisabled(false);
/*     */     } 
/*  76 */     boolean isHidden = ((pos.flags & 0x2) > 0);
/*  77 */     hud.toggleComponent(this, !isHidden);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public WindowPosition createPositionHints() {
/*  83 */     int flags = 0;
/*  84 */     if (this.dragger.isDisabled())
/*     */     {
/*  86 */       flags |= 0x1;
/*     */     }
/*     */     
/*  89 */     if (!hud.isComponentEnabled(this))
/*     */     {
/*  91 */       flags |= 0x2;
/*     */     }
/*     */     
/*  94 */     return new WindowPosition(this.x, this.y, flags);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void leftPressed(int xMouse, int yMouse, int clickCount) {
/* 100 */     this.dragger.leftPressed(xMouse, yMouse, clickCount);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void mouseDragged(int xMouse, int yMouse) {
/* 106 */     this.dragger.mouseDragged(xMouse, yMouse);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void leftReleased(int xMouse, int yMouse) {
/* 112 */     this.dragger.leftReleased(xMouse, yMouse);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void rightPressed(int xMouse, int yMouse, int clickCount) {
/* 118 */     this.renderer.rightPressed(xMouse, yMouse, clickCount);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\TargetWindow.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */