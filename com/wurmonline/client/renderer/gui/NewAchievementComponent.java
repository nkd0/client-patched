/*    */ package com.wurmonline.client.renderer.gui;
/*    */ 
/*    */ import com.wurmonline.client.renderer.backend.Queue;
/*    */ import com.wurmonline.client.renderer.gui.text.TextFont;
/*    */ import com.wurmonline.client.resources.textures.ResourceTextureLoader;
/*    */ import com.wurmonline.client.resources.textures.Texture;
/*    */ 
/*    */ public class NewAchievementComponent
/*    */   extends StaticComponent
/*    */ {
/*    */   public static final byte A_TYPE_DIAMOND = 5;
/*    */   public static final byte A_TYPE_GOLD = 4;
/*    */   public static final byte A_TYPE_SILVER = 3;
/*    */   public static final byte A_TYPE_STEEL = 2;
/*    */   private String textureName;
/* 16 */   private float fadeAlpha = 1.0F;
/*    */   
/*    */   private final WurmTextPanel textPanel;
/*    */ 
/*    */   
/*    */   public NewAchievementComponent() {
/* 22 */     super("New Achievement");
/*    */     
/* 24 */     this.textureName = "";
/*    */     
/* 26 */     this.height = 95;
/* 27 */     this.width = 311;
/*    */     
/* 29 */     this.textPanel = new WurmTextPanel();
/*    */   }
/*    */ 
/*    */   
/*    */   public void addNewAchievement(String achievementName, byte type) {
/* 34 */     switch (type) {
/*    */       
/*    */       case 5:
/* 37 */         this.textureName = "achievement.diamond";
/*    */         break;
/*    */       case 4:
/* 40 */         this.textureName = "achievement.gold";
/*    */         break;
/*    */       case 3:
/* 43 */         this.textureName = "achievement.silver";
/*    */         break;
/*    */       case 2:
/* 46 */         this.textureName = "achievement.steel";
/*    */         break;
/*    */       default:
/* 49 */         this.textureName = "achievement.steel";
/*    */         break;
/*    */     } 
/* 52 */     this.x = hud.getWidth() - this.width + 10;
/* 53 */     this.y = 30;
/*    */     
/* 55 */     this.textPanel.removeAllLines();
/* 56 */     this.textPanel.gameTick();
/* 57 */     this.textPanel.setSize(100, 100);
/* 58 */     this.textPanel.addLine(achievementName, 0.0F, 0.0F, 0.0F);
/*    */     
/* 60 */     this.textPanel.text = TextFont.getAchievementText();
/* 61 */     int textWidth = this.textPanel.text.getWidth(achievementName);
/* 62 */     int textPosX = this.x + this.width / 2 - textWidth / 2 - 4;
/* 63 */     int textPosY = this.y + this.height / 2 - 4;
/* 64 */     this.textPanel.setPosition(textPosX, textPosY);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected void renderComponent(Queue queue, float alpha) {
/* 70 */     renderPicture(queue);
/* 71 */     renderText(queue);
/*    */   }
/*    */ 
/*    */   
/*    */   private void renderPicture(Queue queue) {
/* 76 */     Renderer.texturedQuadAlphaBlend(queue, (Texture)ResourceTextureLoader.getNowrapLinearTexture(this.textureName), 1.0F, 1.0F, 1.0F, this.fadeAlpha, this.x, this.y, this.width, this.height, 0.0F, 0.0F, 1.0F, 1.0F);
/*    */   }
/*    */ 
/*    */   
/*    */   private void renderText(Queue queue) {
/* 81 */     this.textPanel.renderComponentWithAplha(queue, this.fadeAlpha);
/*    */   }
/*    */ 
/*    */   
/*    */   public void setFadeAlpha(float fadeAlpha) {
/* 86 */     this.fadeAlpha = fadeAlpha;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\NewAchievementComponent.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */