/*    */ package com.wurmonline.client.renderer.gui;
/*    */ 
/*    */ import com.wurmonline.client.renderer.PickData;
/*    */ import com.wurmonline.client.renderer.backend.Queue;
/*    */ import com.wurmonline.client.resources.textures.ResourceTextureLoader;
/*    */ import com.wurmonline.client.resources.textures.Texture;
/*    */ 
/*    */ public final class DistMeterComponent
/*    */   extends StaticComponent
/*    */ {
/* 11 */   private static final String[] leftcolor = new String[] { "img.texture.gui.fight.distmeterl", "img.texture.gui.fight.distmeterl.small" };
/* 12 */   private static final String[] centercolor = new String[] { "img.texture.gui.fight.distmeterc", "img.texture.gui.fight.distmeterc.small" };
/* 13 */   private static final String[] rightcolor = new String[] { "img.texture.gui.fight.distmeterr", "img.texture.gui.fight.distmeterr.small" };
/* 14 */   private int iconsize = 0;
/*    */   
/* 16 */   private static float[] icontexsize = new float[] { 1.0F, 0.625F };
/*    */   
/* 18 */   float dist = 0.0F;
/*    */   
/*    */   private static final float TOOCLOSE = 10.0F;
/*    */   
/*    */   private static final float TOOFAR = -10.0F;
/*    */   
/*    */   public DistMeterComponent() {
/* 25 */     super("Distance meter");
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected void renderComponent(Queue queue, float alpha) {
/*    */     String imagename;
/* 32 */     if (this.dist < -10.0F) {
/* 33 */       imagename = leftcolor[this.iconsize];
/* 34 */     } else if (this.dist > 10.0F) {
/* 35 */       imagename = rightcolor[this.iconsize];
/*    */     } else {
/* 37 */       imagename = centercolor[this.iconsize];
/*    */     } 
/* 39 */     Renderer.texturedQuadAlphaBlend(queue, (Texture)ResourceTextureLoader.getNowrapLinearTexture(imagename), 1.0F, 1.0F, 1.0F, 1.0F, this.x, this.y, this.width, this.height, 0.0F, 0.0F, icontexsize[this.iconsize], icontexsize[this.iconsize]);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void pick(PickData pickData, int _x, int _y) {
/*    */     String distString;
/* 47 */     if (this.dist < -10.0F) {
/* 48 */       distString = "is too far away";
/* 49 */     } else if (this.dist > 10.0F) {
/* 50 */       distString = "is too close";
/*    */     } else {
/* 52 */       distString = "is good";
/*    */     } 
/* 54 */     pickData.addText("Target distance " + distString);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void setSize(boolean small) {
/* 60 */     this.iconsize = small ? 1 : 0;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\DistMeterComponent.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */