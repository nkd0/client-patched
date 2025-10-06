/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ class WurmArrayPanel<T extends FlexComponent>
/*     */   extends ContainerComponent
/*     */ {
/*     */   static final int DIR_VERTICAL = 0;
/*     */   static final int DIR_HORIZONTAL = 1;
/*     */   static final int DIR_VERTICAL_INV = 2;
/*  15 */   final List<T> components = new ArrayList<>();
/*     */   private int dir;
/*     */   private boolean fixedSize = false;
/*  18 */   int componentWidthOffset = 0;
/*     */   
/*     */   private boolean autoWidth = false;
/*     */   private boolean resizing = false;
/*     */   
/*     */   WurmArrayPanel(int dir, int w, int h) {
/*  24 */     this((String)null, dir, w, h);
/*     */   }
/*     */ 
/*     */   
/*     */   WurmArrayPanel(String _name, int dir, int w, int h) {
/*  29 */     super(_name, 0, 0, w, h);
/*  30 */     this.dir = dir;
/*  31 */     this.fixedSize = true;
/*     */   }
/*     */ 
/*     */   
/*     */   WurmArrayPanel(int dir) {
/*  36 */     this((String)null, dir);
/*     */   }
/*     */ 
/*     */   
/*     */   WurmArrayPanel(String _name, int dir, boolean doAutoWidth) {
/*  41 */     this(_name, dir);
/*  42 */     this.autoWidth = doAutoWidth;
/*     */   }
/*     */ 
/*     */   
/*     */   WurmArrayPanel(String _name, int dir) {
/*  47 */     super(_name, 0, 0, 0, 0);
/*  48 */     this.dir = dir;
/*  49 */     this.fixedSize = false;
/*     */   }
/*     */ 
/*     */   
/*     */   void addComponent(T component) {
/*  54 */     this.components.add(component);
/*  55 */     ((FlexComponent)component).parent = this;
/*  56 */     component.setColor(this.r, this.g, this.b);
/*     */     
/*  58 */     layout();
/*     */   }
/*     */ 
/*     */   
/*     */   void addComponents(T... newComponents) {
/*  63 */     for (T component : newComponents) {
/*     */       
/*  65 */       this.components.add(component);
/*  66 */       ((FlexComponent)component).parent = this;
/*  67 */       component.setColor(this.r, this.g, this.b);
/*     */     } 
/*  69 */     layout();
/*     */   }
/*     */ 
/*     */   
/*     */   final void removeComponent(T component) {
/*  74 */     ((FlexComponent)component).parent = null;
/*  75 */     this.components.remove(component);
/*     */     
/*  77 */     layout();
/*     */   }
/*     */ 
/*     */   
/*     */   final boolean hasComponents() {
/*  82 */     return !this.components.isEmpty();
/*     */   }
/*     */ 
/*     */   
/*     */   final int calcWidth() {
/*  87 */     int w = 0;
/*     */     
/*  89 */     if (this.dir == 1) {
/*     */       
/*  91 */       for (FlexComponent flexComponent : this.components)
/*     */       {
/*  93 */         w += flexComponent.width;
/*     */       }
/*     */     }
/*  96 */     else if (this.dir == 0 || this.dir == 2) {
/*     */       
/*  98 */       if (this.resizing) {
/*     */         
/* 100 */         w = this.width;
/*     */       }
/*     */       else {
/*     */         
/* 104 */         for (FlexComponent flexComponent : this.components) {
/*     */           
/* 106 */           if (flexComponent.width > w) {
/* 107 */             w = flexComponent.width;
/*     */           }
/*     */         } 
/*     */       } 
/*     */     } 
/* 112 */     return w;
/*     */   }
/*     */ 
/*     */   
/*     */   final int calcHeight() {
/* 117 */     int h = 0;
/*     */     
/* 119 */     if (this.dir == 1) {
/*     */       
/* 121 */       for (FlexComponent flexComponent : this.components) {
/*     */         
/* 123 */         if (flexComponent.height > h) {
/* 124 */           h = flexComponent.height;
/*     */         }
/*     */       } 
/* 127 */     } else if (this.dir == 0 || this.dir == 2) {
/*     */       
/* 129 */       for (FlexComponent flexComponent : this.components)
/*     */       {
/* 131 */         h += flexComponent.height;
/*     */       }
/*     */     } 
/*     */     
/* 135 */     return h;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   void childResized(FlexComponent child) {
/* 141 */     layout();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   void performLayout() {
/* 147 */     int w = 0;
/* 148 */     int h = 0;
/*     */     
/* 150 */     if (this.dir == 1) {
/*     */       
/* 152 */       for (FlexComponent flexComponent : this.components) {
/*     */         
/* 154 */         w += flexComponent.width + this.componentWidthOffset;
/* 155 */         if (flexComponent.height > h) {
/* 156 */           h = flexComponent.height;
/*     */         }
/*     */       } 
/* 159 */       if (this.fixedSize)
/*     */       {
/* 161 */         h = this.height;
/*     */       }
/*     */     }
/* 164 */     else if (this.dir == 0 || this.dir == 2) {
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 169 */       if (this.parent instanceof WurmScrollPanel && this.parent.parent != null)
/*     */       {
/* 171 */         w = this.parent.parent.width - 24;
/*     */       }
/*     */       
/* 174 */       for (FlexComponent flexComponent : this.components) {
/*     */         
/* 176 */         if (this.resizing) {
/*     */           
/* 178 */           w = this.width;
/*     */           
/*     */           continue;
/*     */         } 
/* 182 */         h += flexComponent.height;
/* 183 */         if (flexComponent.width > w) {
/* 184 */           w = flexComponent.width;
/*     */         }
/*     */       } 
/*     */       
/* 188 */       if (this.fixedSize)
/*     */       {
/* 190 */         w = this.width;
/*     */       }
/*     */     } 
/*     */     
/* 194 */     setSize(w, h);
/*     */     
/* 196 */     if (this.dir == 1) {
/*     */       
/* 198 */       w = 0;
/* 199 */       for (FlexComponent flexComponent : this.components)
/*     */       {
/* 201 */         flexComponent.setLocation(this.x + w, this.y, flexComponent.width, h);
/* 202 */         w += flexComponent.width + this.componentWidthOffset;
/*     */       }
/*     */     
/* 205 */     } else if (this.dir == 0) {
/*     */       
/* 207 */       h = 0;
/* 208 */       for (FlexComponent flexComponent : this.components)
/*     */       {
/* 210 */         flexComponent.setLocation(this.x, this.y + h, w, flexComponent.height);
/* 211 */         h += flexComponent.height;
/*     */       }
/*     */     
/*     */     }
/*     */     else {
/*     */       
/* 217 */       for (FlexComponent flexComponent : this.components) {
/*     */         
/* 219 */         h -= flexComponent.height;
/* 220 */         flexComponent.setLocation(this.x, this.y + h, w, flexComponent.height);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void gameTick() {
/* 228 */     for (FlexComponent flexComponent : this.components)
/*     */     {
/* 230 */       flexComponent.gameTick();
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void renderComponent(Queue queue, float alpha) {
/* 237 */     for (FlexComponent flexComponent : this.components)
/*     */     {
/*     */       
/* 240 */       flexComponent.render(queue, alpha);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public FlexComponent getComponentAt(int xMouse, int yMouse) {
/* 247 */     if (!contains(xMouse, yMouse))
/*     */     {
/* 249 */       return null;
/*     */     }
/*     */     
/* 252 */     for (FlexComponent flexComponent1 : this.components) {
/*     */       
/* 254 */       FlexComponent res = flexComponent1.getComponentAt(xMouse, yMouse);
/* 255 */       if (res != null) {
/* 256 */         return res;
/*     */       }
/*     */     } 
/* 259 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void setColor(float r, float g, float b) {
/* 265 */     super.setColor(r, g, b);
/* 266 */     for (FlexComponent flexComponent : this.components)
/*     */     {
/* 268 */       flexComponent.setColor(r, g, b);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   T getComponentAfter(T target) {
/* 281 */     T previous = null;
/* 282 */     for (FlexComponent flexComponent2 : this.components) {
/*     */       
/* 284 */       if (previous == target)
/*     */       {
/* 286 */         return (T)flexComponent2;
/*     */       }
/* 288 */       FlexComponent flexComponent1 = flexComponent2;
/*     */     } 
/* 290 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   T getComponentBefore(T target) {
/* 302 */     T previous = null;
/* 303 */     for (FlexComponent flexComponent2 : this.components) {
/*     */       
/* 305 */       if (flexComponent2 == target)
/*     */       {
/* 307 */         return previous;
/*     */       }
/* 309 */       FlexComponent flexComponent1 = flexComponent2;
/*     */     } 
/* 311 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   T getFirstComponent() {
/* 316 */     return this.components.get(0);
/*     */   }
/*     */ 
/*     */   
/*     */   T getLastComponent() {
/* 321 */     return this.components.get(this.components.size() - 1);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   boolean isCenterable() {
/* 327 */     return !this.fixedSize;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void removeAllComponents() {
/* 335 */     for (FlexComponent flexComponent : this.components) {
/* 336 */       flexComponent.parent = null;
/*     */     }
/* 338 */     this.components.clear();
/*     */     
/* 340 */     layout();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   void componentResized() {
/* 346 */     if (this.autoWidth && this.dir == 0) {
/*     */       
/* 348 */       this.resizing = true;
/* 349 */       for (FlexComponent flexComponent : this.components) {
/*     */         
/* 351 */         if (flexComponent.width != this.width)
/*     */         {
/* 353 */           flexComponent.setSize(this.width, flexComponent.height);
/*     */         }
/*     */       } 
/* 356 */       this.resizing = false;
/*     */     } 
/* 358 */     layout();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\WurmArrayPanel.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */