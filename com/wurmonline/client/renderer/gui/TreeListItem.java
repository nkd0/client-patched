/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.renderer.PickData;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ import java.text.DecimalFormat;
/*     */ import java.util.HashMap;
/*     */ import java.util.Map;
/*     */ 
/*     */ 
/*     */ 
/*     */ abstract class TreeListItem
/*     */   implements DraggableComponent
/*     */ {
/*     */   static final int IMPROVE = -3;
/*     */   static final int NAME = -2;
/*     */   static final int NO_SORT = -1;
/*  17 */   static final DecimalFormat decimalFormat = new DecimalFormat("##0.00");
/*  18 */   static final DecimalFormat bigdecimalFormat = new DecimalFormat("###0.00##");
/*  19 */   static final DecimalFormat longDecimalFormat = new DecimalFormat("##0.000000");
/*  20 */   static final DecimalFormat intFormat = new DecimalFormat("##0");
/*     */   
/*  22 */   float defaultRed = 1.0F;
/*  23 */   float defaultGreen = 1.0F;
/*  24 */   float defaultBlue = 1.0F;
/*     */   
/*     */   boolean customColor = false;
/*  27 */   float customRed = 1.0F;
/*  28 */   float customGreen = 1.0F;
/*  29 */   float customBlue = 1.0F;
/*     */ 
/*     */   
/*     */   boolean customSecondaryColor = false;
/*     */ 
/*     */   
/*  35 */   float secondaryRed = 1.0F;
/*  36 */   float secondaryGreen = 1.0F;
/*  37 */   float secondaryBlue = 1.0F;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  43 */   Map<Integer, Float> columnRed = new HashMap<>();
/*  44 */   Map<Integer, Float> columnGreen = new HashMap<>();
/*  45 */   Map<Integer, Float> columnBlue = new HashMap<>();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   final void setCustomColor(float r, float g, float b) {
/*  56 */     this.customColor = true;
/*  57 */     this.customRed = r;
/*  58 */     this.customGreen = g;
/*  59 */     this.customBlue = b;
/*     */   }
/*     */ 
/*     */   
/*     */   final void unsetCustomColor() {
/*  64 */     this.customColor = false;
/*  65 */     this.customRed = 1.0F;
/*  66 */     this.customGreen = 1.0F;
/*  67 */     this.customBlue = 1.0F;
/*     */   }
/*     */ 
/*     */   
/*     */   final void setCustomSecondaryColor(float r, float g, float b) {
/*  72 */     this.customSecondaryColor = true;
/*  73 */     this.secondaryRed = r;
/*  74 */     this.secondaryGreen = g;
/*  75 */     this.secondaryBlue = b;
/*     */   }
/*     */ 
/*     */   
/*     */   final void unsetCustomSecondaryColor() {
/*  80 */     this.customSecondaryColor = false;
/*  81 */     this.secondaryRed = 1.0F;
/*  82 */     this.secondaryGreen = 1.0F;
/*  83 */     this.secondaryBlue = 1.0F;
/*     */   }
/*     */ 
/*     */   
/*     */   final void setColumnColor(int index, float r, float g, float b) {
/*  88 */     this.columnRed.put(Integer.valueOf(index), Float.valueOf(r));
/*  89 */     this.columnGreen.put(Integer.valueOf(index), Float.valueOf(g));
/*  90 */     this.columnBlue.put(Integer.valueOf(index), Float.valueOf(b));
/*     */   }
/*     */ 
/*     */   
/*     */   final void unsetColumnColor(int index) {
/*  95 */     this.columnRed.remove(Integer.valueOf(index));
/*  96 */     this.columnGreen.remove(Integer.valueOf(index));
/*  97 */     this.columnBlue.remove(Integer.valueOf(index));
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
/*     */   public int getTemperatureIndex() {
/* 109 */     return 0;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   abstract String getName();
/*     */ 
/*     */ 
/*     */   
/*     */   abstract String getParameter(int paramInt);
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean getChecked(int param) {
/* 124 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setChecked(int param, boolean checked) {}
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean hasCheckbox(int param) {
/* 135 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void hasCheckbox(int param, boolean hasCheckBox) {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void opening() {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void closing() {}
/*     */ 
/*     */ 
/*     */   
/*     */   public void getHoverDescription(PickData pd) {
/* 156 */     pd.addText(getName());
/*     */   }
/*     */ 
/*     */   
/*     */   abstract int compareTo(TreeListItem paramTreeListItem, int paramInt);
/*     */   
/*     */   Texture getImpIcon() {
/* 163 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Texture getIcon() {
/* 169 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getIconSize() {
/* 175 */     return 16;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void rightClick(int xMouse, int yMouse) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   DraggableComponent getDraggable() {
/* 189 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void doubleClick(int xMouse, int yMouse) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void orderChanged() {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void isBeingRenderered() {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void leftClick(int xMouse, int yMouse) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   boolean isContainer() {
/* 229 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   float getR() {
/* 234 */     if (this.customColor) {
/* 235 */       return this.customRed;
/*     */     }
/* 237 */     return this.defaultRed;
/*     */   }
/*     */ 
/*     */   
/*     */   float getG() {
/* 242 */     if (this.customColor) {
/* 243 */       return this.customGreen;
/*     */     }
/* 245 */     return this.defaultGreen;
/*     */   }
/*     */ 
/*     */   
/*     */   float getB() {
/* 250 */     if (this.customColor) {
/* 251 */       return this.customBlue;
/*     */     }
/* 253 */     return this.defaultBlue;
/*     */   }
/*     */ 
/*     */   
/*     */   float getSecondaryR(int column) {
/* 258 */     if (this.customSecondaryColor) {
/* 259 */       return this.secondaryRed;
/*     */     }
/* 261 */     if (this.columnRed.containsKey(Integer.valueOf(column))) {
/* 262 */       return ((Float)this.columnRed.get(Integer.valueOf(column))).floatValue();
/*     */     }
/* 264 */     return this.defaultRed;
/*     */   }
/*     */ 
/*     */   
/*     */   float getSecondaryG(int column) {
/* 269 */     if (this.customSecondaryColor) {
/* 270 */       return this.secondaryGreen;
/*     */     }
/* 272 */     if (this.columnGreen.containsKey(Integer.valueOf(column))) {
/* 273 */       return ((Float)this.columnGreen.get(Integer.valueOf(column))).floatValue();
/*     */     }
/* 275 */     return this.defaultGreen;
/*     */   }
/*     */ 
/*     */   
/*     */   float getSecondaryB(int column) {
/* 280 */     if (this.customSecondaryColor) {
/* 281 */       return this.secondaryBlue;
/*     */     }
/* 283 */     if (this.columnBlue.containsKey(Integer.valueOf(column))) {
/* 284 */       return ((Float)this.columnBlue.get(Integer.valueOf(column))).floatValue();
/*     */     }
/* 286 */     return this.defaultBlue;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\TreeListItem.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */