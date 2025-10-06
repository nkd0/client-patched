/*    */ package com.wurmonline.client.renderer.gui;
/*    */ 
/*    */ import com.wurmonline.client.renderer.PickData;
/*    */ import com.wurmonline.client.renderer.backend.Queue;
/*    */ import com.wurmonline.client.resources.textures.ResourceTextureLoader;
/*    */ import com.wurmonline.client.resources.textures.Texture;
/*    */ 
/*    */ public final class FootingIndicatorComponent
/*    */   extends StaticComponent {
/* 10 */   private static final String[] bootgreen = new String[] { "img.texture.gui.fight.bootgreen", "img.texture.gui.fight.bootgreen.small" };
/* 11 */   private static final String[] bootred = new String[] { "img.texture.gui.fight.bootred", "img.texture.gui.fight.bootred.small" };
/* 12 */   private static final String[] bootnormal = new String[] { "img.texture.gui.fight.bootnormal", "img.texture.gui.fight.bootnorma.smalll" };
/* 13 */   private int iconsize = 0;
/*    */   
/* 15 */   private static float[] icontexsize = new float[] { 1.0F, 0.625F };
/*    */   
/*    */   float footing;
/*    */ 
/*    */   
/*    */   public FootingIndicatorComponent() {
/* 21 */     super("Footing indicator");
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected void renderComponent(Queue queue, float alpha) {
/*    */     String imagename;
/* 28 */     if (this.footing < 1.0F) {
/* 29 */       imagename = bootred[this.iconsize];
/* 30 */     } else if (this.footing > 1.0F) {
/* 31 */       imagename = bootgreen[this.iconsize];
/*    */     } else {
/* 33 */       imagename = bootnormal[this.iconsize];
/*    */     } 
/* 35 */     Renderer.texturedQuadAlphaBlend(queue, (Texture)ResourceTextureLoader.getNowrapLinearTexture(imagename), 1.0F, 1.0F, 1.0F, 1.0F, this.x, this.y, this.width, this.height, 0.0F, 0.0F, icontexsize[this.iconsize], icontexsize[this.iconsize]);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void pick(PickData pickData, int _x, int _y) {
/*    */     String footingString;
/* 43 */     if (this.footing < 1.0F) {
/* 44 */       footingString = "is unbalanced";
/* 45 */     } else if (this.footing > 1.0F) {
/* 46 */       footingString = "gives an advantage";
/*    */     } else {
/* 48 */       footingString = "is normal";
/*    */     } 
/* 50 */     pickData.addText("Your footing " + footingString);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public final void setSize(boolean small) {
/* 56 */     this.iconsize = small ? 1 : 0;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\FootingIndicatorComponent.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */