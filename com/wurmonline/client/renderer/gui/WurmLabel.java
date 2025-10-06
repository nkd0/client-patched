/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.renderer.PickData;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class WurmLabel
/*     */   extends FlexComponent
/*     */ {
/*     */   private String label;
/*     */   private String toolTip;
/*     */   private boolean filledBg = true;
/*     */   private final int maxHeight;
/*     */   
/*     */   WurmLabel(String label) {
/*  22 */     this(label, (String)null, true);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   WurmLabel(String label, String tooltip) {
/*  32 */     this(label, tooltip, true);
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
/*     */   WurmLabel(String label, String tooltip, boolean bg) {
/*  44 */     super("Label " + label);
/*  45 */     this.label = label;
/*  46 */     this.toolTip = tooltip;
/*  47 */     setSize(this.text.getWidth(label) + 8, this.text.getHeight() + 1);
/*  48 */     this.maxHeight = this.height;
/*  49 */     this.filledBg = bg;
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
/*     */ 
/*     */   
/*     */   WurmLabel(String label, String tooltip, boolean bg, FlexComponent parent) {
/*  63 */     this(label, tooltip, bg);
/*  64 */     this.parent = parent;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void setLabel(String label) {
/*  73 */     setLabel(label, (String)null);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void setLabel(String label, String toolTip) {
/*  83 */     this.label = label;
/*  84 */     this.toolTip = toolTip;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void renderComponent(Queue queue, float alpha) {
/*  90 */     if (this.filledBg);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  98 */     this.text.moveTo(this.x + 4, this.y + this.maxHeight);
/*  99 */     this.text.paint(queue, this.label, 1.0F, 1.0F, 1.0F, 1.0F);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void pick(PickData pickData, int xMouse, int yMouse) {
/* 105 */     if (this.toolTip != null)
/*     */     {
/* 107 */       pickData.addText(this.toolTip);
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\WurmLabel.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */