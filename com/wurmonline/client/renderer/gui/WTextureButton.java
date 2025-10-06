/*    */ package com.wurmonline.client.renderer.gui;
/*    */ 
/*    */ import com.wurmonline.client.renderer.PickData;
/*    */ import com.wurmonline.client.renderer.backend.Queue;
/*    */ import com.wurmonline.client.resources.textures.ResourceTexture;
/*    */ import com.wurmonline.client.resources.textures.Texture;
/*    */ 
/*    */ public class WTextureButton
/*    */   extends WButton
/*    */ {
/*    */   private static final int TPOS_TILING_H = 61;
/*    */   private static final int TEX_HEIGHT = 16;
/* 13 */   private final int hPadding = 0;
/* 14 */   private final int vPadding = 0;
/*    */ 
/*    */   
/*    */   private final ResourceTexture texture;
/*    */   
/*    */   private boolean isTileable = false;
/*    */ 
/*    */   
/*    */   public WTextureButton(String aLabel, String hoverString, ResourceTexture texture, ButtonListener buttonListener) {
/* 23 */     super(aLabel, buttonListener);
/* 24 */     if (!hoverString.isEmpty())
/*    */     {
/* 26 */       setHoverString(hoverString);
/*    */     }
/* 28 */     this.texture = texture;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected void renderComponent(Queue queue, float alpha) {
/* 34 */     if (!this.hoverMode || this.hovered) {
/*    */       
/* 36 */       float r2 = this.r;
/* 37 */       float g2 = this.g;
/* 38 */       float b2 = this.b;
/*    */       
/* 40 */       if ((this.isCloseHovered || this.isDown) && isEnabled()) {
/*    */         
/* 42 */         r2 /= 2.0F;
/* 43 */         g2 /= 2.0F;
/* 44 */         b2 /= 2.0F;
/*    */       } 
/* 46 */       int i = ((this.isCloseHovered || this.isDown) && isEnabled()) ? 16 : 0;
/*    */       
/* 48 */       if (this.texture != null)
/*    */       {
/* 50 */         if (this.isTileable) {
/*    */ 
/*    */           
/* 53 */           drawTexture(queue, (Texture)panelTexture, r2, g2, b2, 1.0F, this.x, this.y, 8, this.height, 64, 16 + i, 8, 16);
/*    */ 
/*    */           
/* 56 */           drawTexture(queue, (Texture)panelTexture, r2, g2, b2, 1.0F, this.x + this.width - 8, this.y, 8, this.height, 88, 16 + i, 8, 16);
/*    */ 
/*    */           
/* 59 */           if (this.width > 16)
/*    */           {
/* 61 */             drawTexTilingH(queue, (Texture)panelTextureTilingH, r2, g2, b2, 1.0F, this.x + 8, this.y, this.width - 16, this.height, 61 + i, 16);
/*    */           }
/*    */         }
/*    */         else {
/*    */           
/* 66 */           drawTexture(queue, (Texture)this.texture, r2, g2, b2, 1.0F, this.x, this.y, this.width, this.height, 0, 0, 256, 256);
/*    */         } 
/*    */       }
/*    */     } 
/*    */     
/* 71 */     int yo = ((this.isCloseHovered || this.isDown) && isEnabled()) ? 1 : 0;
/* 72 */     float c = ((this.isCloseHovered || this.isDown) && isEnabled()) ? 0.8F : 1.0F;
/* 73 */     this.text.moveTo(this.x + 4 + 0, this.y + this.text.getHeight() + yo + 0);
/* 74 */     this.text.paint(queue, this.label, this.rText * c, this.gText * c, this.bText * c, 1.0F);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\WTextureButton.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */