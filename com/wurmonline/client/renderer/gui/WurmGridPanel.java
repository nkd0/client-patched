/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ 
/*     */ 
/*     */ final class WurmGridPanel
/*     */   extends ContainerComponent
/*     */ {
/*     */   private final FlexComponent[][] components;
/*     */   
/*     */   WurmGridPanel(String name, int w, int h) {
/*  12 */     super(name);
/*  13 */     this.components = new FlexComponent[w][h];
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   void addComponent(FlexComponent component, int x, int y) {
/*  19 */     this.components[x][y] = component;
/*  20 */     component.parent = this;
/*  21 */     component.setColor(this.r, this.g, this.b);
/*     */     
/*  23 */     layout();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void childResized(FlexComponent child) {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void performLayout() {
/*  35 */     for (int i = 0; i < this.components.length; i++) {
/*     */       
/*  37 */       FlexComponent[] row = this.components[i];
/*  38 */       for (int j = 0; j < row.length; j++) {
/*     */         
/*  40 */         int xx = this.width * i / this.components.length;
/*  41 */         int yy = this.height * j / row.length;
/*  42 */         int ww = this.width * (i + 1) / this.components.length - xx;
/*  43 */         int hh = this.height * (j + 1) / row.length - yy;
/*  44 */         FlexComponent component = row[j];
/*  45 */         if (component != null) {
/*  46 */           component.setLocation(this.x + xx, this.y + yy, ww, hh);
/*     */         }
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void gameTick() {
/*  54 */     for (FlexComponent[] row : this.components) {
/*     */       
/*  56 */       for (FlexComponent component : row) {
/*     */         
/*  58 */         if (component != null) component.gameTick();
/*     */       
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void renderComponent(Queue queue, float alpha) {
/*  66 */     for (FlexComponent[] row : this.components) {
/*     */       
/*  68 */       for (FlexComponent component : row) {
/*     */         
/*  70 */         if (component != null) component.render(queue, alpha);
/*     */       
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public FlexComponent getComponentAt(int xMouse, int yMouse) {
/*  78 */     if (!contains(xMouse, yMouse))
/*     */     {
/*  80 */       return null;
/*     */     }
/*     */     
/*  83 */     for (FlexComponent[] row : this.components) {
/*     */       
/*  85 */       for (FlexComponent component : row) {
/*     */         
/*  87 */         if (component != null) {
/*     */           
/*  89 */           FlexComponent res = component.getComponentAt(xMouse, yMouse);
/*  90 */           if (res != null) {
/*  91 */             return res;
/*     */           }
/*     */         } 
/*     */       } 
/*     */     } 
/*  96 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void setColor(float r, float g, float b) {
/* 102 */     for (FlexComponent[] row : this.components) {
/*     */       
/* 104 */       for (FlexComponent component : row) {
/*     */         
/* 106 */         if (component != null)
/*     */         {
/* 108 */           component.setColor(r, g, b);
/*     */         }
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\WurmGridPanel.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */