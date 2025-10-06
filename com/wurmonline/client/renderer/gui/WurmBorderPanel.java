/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ 
/*     */ 
/*     */ 
/*     */ class WurmBorderPanel
/*     */   extends ContainerComponent
/*     */ {
/*     */   static final int NORTH = 0;
/*     */   static final int EAST = 1;
/*     */   static final int SOUTH = 2;
/*     */   static final int WEST = 3;
/*     */   static final int CENTER = 4;
/*     */   static final int FULL_WIDTH = 0;
/*     */   static final int FULL_HEIGHT = 1;
/*     */   boolean shrinkWrap;
/*  18 */   int overlapOrder = 0;
/*  19 */   private final FlexComponent[] components = new FlexComponent[5];
/*     */   
/*     */   private int wCenter;
/*     */   
/*     */   private int hCenter;
/*     */   
/*     */   private int xCenter;
/*     */   
/*     */   private int yCenter;
/*     */ 
/*     */   
/*     */   @Deprecated
/*     */   WurmBorderPanel() {
/*  32 */     this((String)null);
/*     */   }
/*     */ 
/*     */   
/*     */   WurmBorderPanel(String _name) {
/*  37 */     this(_name, 0, 0, 64, 64);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Deprecated
/*     */   WurmBorderPanel(int x, int y, int width, int height) {
/*  46 */     this((String)null, x, y, width, height);
/*     */   }
/*     */ 
/*     */   
/*     */   WurmBorderPanel(String _name, int x, int y, int width, int height) {
/*  51 */     super(_name, x, y, width, height);
/*     */   }
/*     */ 
/*     */   
/*     */   void setComponent(FlexComponent component, int dir) {
/*  56 */     this.components[dir] = component;
/*  57 */     if (component != null) {
/*     */       
/*  59 */       component.parent = this;
/*  60 */       component.setColor(this.r, this.g, this.b);
/*     */     } 
/*     */     
/*  63 */     layout();
/*     */   }
/*     */ 
/*     */   
/*     */   private void layoutNorthSouth(int x0, int y0, int w, int h) {
/*  68 */     if (this.components[0] != null) {
/*     */       
/*  70 */       FlexComponent c = this.components[0];
/*  71 */       c.setLocation(x0, y0, w, c.height);
/*     */       
/*  73 */       this.hCenter -= c.height;
/*  74 */       this.yCenter += c.height;
/*     */     } 
/*     */     
/*  77 */     if (this.components[2] != null) {
/*     */       
/*  79 */       FlexComponent c = this.components[2];
/*  80 */       c.setLocation(x0, y0 + h - c.height, w, c.height);
/*     */       
/*  82 */       this.hCenter -= c.height;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void layoutEastWest(int x0, int y0, int w, int h) {
/*  88 */     if (this.components[3] != null) {
/*     */       
/*  90 */       FlexComponent c = this.components[3];
/*  91 */       c.setLocation(x0, y0, c.width, h);
/*     */       
/*  93 */       this.wCenter -= c.width;
/*  94 */       this.xCenter += c.width;
/*     */     } 
/*     */     
/*  97 */     if (this.components[1] != null) {
/*     */       
/*  99 */       FlexComponent c = this.components[1];
/* 100 */       c.setLocation(x0 + w - c.width, y0, c.width, h);
/*     */       
/* 102 */       this.wCenter -= c.width;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   void childResized(FlexComponent child) {
/* 109 */     layout();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   void performLayout() {
/* 115 */     if (this.shrinkWrap) {
/*     */       
/* 117 */       int w = 0;
/* 118 */       int h = 0;
/*     */       
/* 120 */       if (this.components[0] != null)
/* 121 */         h += (this.components[0]).height; 
/* 122 */       if (this.components[2] != null)
/* 123 */         h += (this.components[2]).height; 
/* 124 */       if (this.components[3] != null)
/* 125 */         w += (this.components[3]).width; 
/* 126 */       if (this.components[1] != null) {
/* 127 */         w += (this.components[1]).width;
/*     */       }
/* 129 */       if (this.components[4] != null) {
/*     */         
/* 131 */         w += (this.components[4]).width;
/* 132 */         h += (this.components[4]).height;
/*     */       } 
/*     */       
/* 135 */       setSize(w, h);
/*     */     } 
/*     */     
/* 138 */     this.xCenter = this.x;
/* 139 */     this.yCenter = this.y;
/* 140 */     this.wCenter = this.width;
/* 141 */     this.hCenter = this.height;
/*     */     
/* 143 */     if (DEBUG_LAYOUT) System.out.println("   <<< Start layout of " + this);
/*     */     
/* 145 */     if (this.overlapOrder == 0) {
/*     */       
/* 147 */       layoutNorthSouth(this.xCenter, this.yCenter, this.wCenter, this.hCenter);
/* 148 */       layoutEastWest(this.xCenter, this.yCenter, this.wCenter, this.hCenter);
/*     */     }
/*     */     else {
/*     */       
/* 152 */       layoutEastWest(this.xCenter, this.yCenter, this.wCenter, this.hCenter);
/* 153 */       layoutNorthSouth(this.xCenter, this.yCenter, this.wCenter, this.hCenter);
/*     */     } 
/* 155 */     if (this.components[4] != null)
/*     */     {
/* 157 */       this.components[4].setLocation(this.xCenter, this.yCenter, this.wCenter, this.hCenter);
/*     */     }
/*     */     
/* 160 */     if (DEBUG_LAYOUT) System.out.println("   >>> End layout of " + this);
/*     */   
/*     */   }
/*     */ 
/*     */   
/*     */   public void gameTick() {
/* 166 */     for (int i = 0; i < this.components.length; i++) {
/*     */       
/* 168 */       if (this.components[i] != null) {
/* 169 */         this.components[i].gameTick();
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void renderComponent(Queue queue, float alpha) {
/* 176 */     for (int i = 0; i < this.components.length; i++) {
/*     */       
/* 178 */       if (this.components[i] != null) {
/*     */ 
/*     */         
/*     */         try { 
/* 182 */           if (i != 4 || HeadsUpDisplay.scissor.pushClip(this.xCenter, this.yCenter, this.wCenter, this.hCenter)) {
/* 183 */             this.components[i].render(queue, alpha);
/*     */           }
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 189 */           if (i == 4) HeadsUpDisplay.scissor.popClip();  } finally { if (i == 4) HeadsUpDisplay.scissor.popClip();
/*     */            }
/*     */       
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public FlexComponent getComponentAt(int xMouse, int yMouse) {
/* 198 */     if (!contains(xMouse, yMouse))
/*     */     {
/* 200 */       return null;
/*     */     }
/*     */     
/* 203 */     for (int i = 0; i < this.components.length; i++) {
/*     */       
/* 205 */       if (this.components[i] != null) {
/*     */         
/* 207 */         FlexComponent res = this.components[i].getComponentAt(xMouse, yMouse);
/* 208 */         if (res != null) return res;
/*     */       
/*     */       } 
/*     */     } 
/* 212 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void setColor(float r, float g, float b) {
/* 218 */     super.setColor(r, g, b);
/* 219 */     for (int i = 0; i < this.components.length; i++) {
/*     */       
/* 221 */       if (this.components[i] != null) this.components[i].setColor(r, g, b); 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\WurmBorderPanel.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */