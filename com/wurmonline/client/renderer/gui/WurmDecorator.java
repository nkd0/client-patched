/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ 
/*     */ 
/*     */ class WurmDecorator
/*     */   extends ContainerComponent
/*     */ {
/*     */   static final int ALIGN_FILL = 0;
/*     */   static final int ALIGN_LEFT = 1;
/*     */   static final int ALIGN_RIGHT = 2;
/*     */   static final int ALIGN_CENTER = 3;
/*     */   FlexComponent component;
/*  14 */   int align = 0;
/*     */ 
/*     */   
/*     */   WurmDecorator(FlexComponent _component) {
/*  18 */     this((String)null, _component);
/*     */   }
/*     */ 
/*     */   
/*     */   WurmDecorator(String _name, FlexComponent _component) {
/*  23 */     super(_name, 0, 0, 0, 0);
/*  24 */     this.component = _component;
/*  25 */     if (this.component != null) {
/*  26 */       this.component.parent = this;
/*     */     }
/*     */   }
/*     */   
/*     */   final void pack() {
/*  31 */     setLocation(this.component.x, this.component.y, this.component.width, this.component.height);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void gameTick() {
/*  37 */     if (this.component != null) {
/*  38 */       this.component.gameTick();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   void performLayout() {
/*  44 */     if (this.component != null)
/*     */     {
/*  46 */       if (this.align == 0) {
/*     */         
/*  48 */         this.component.setLocation(this.x, this.y, this.width, this.height);
/*     */       }
/*  50 */       else if (this.align == 1) {
/*     */         
/*  52 */         this.component.setLocation(this.x, this.y, this.component.width, this.height);
/*     */       }
/*  54 */       else if (this.align == 2) {
/*     */         
/*  56 */         this.component.setLocation(this.x + this.width - this.component.width, this.y, this.component.width, this.height);
/*     */       }
/*  58 */       else if (this.align == 3) {
/*     */         
/*  60 */         this.component.setLocation(this.x + (this.width - this.component.width) / 2, this.y, this.component.width, this.height);
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   void childResized(FlexComponent child) {
/*  68 */     if (!this.inLayout) {
/*  69 */       setLocation(this.x, this.y, Math.max(this.width, child.width), Math.max(this.height, child.height));
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public FlexComponent getComponentAt(int xMouse, int yMouse) {
/*  75 */     if (!contains(xMouse, yMouse))
/*     */     {
/*  77 */       return null;
/*     */     }
/*     */     
/*  80 */     if (this.component != null) {
/*     */       
/*  82 */       FlexComponent res = this.component.getComponentAt(xMouse, yMouse);
/*  83 */       if (res != null) {
/*  84 */         return res;
/*     */       }
/*     */     } 
/*  87 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setColor(float r, float g, float b) {
/*  93 */     super.setColor(r, g, b);
/*  94 */     if (this.component != null) {
/*  95 */       this.component.setColor(r, g, b);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected void renderComponent(Queue queue, float alpha) {
/* 101 */     if (this.component != null)
/* 102 */       this.component.renderComponent(queue, alpha); 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\WurmDecorator.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */