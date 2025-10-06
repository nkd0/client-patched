/*    */ package com.wurmonline.client.renderer.gui;
/*    */ 
/*    */ import com.wurmonline.client.renderer.PickData;
/*    */ import com.wurmonline.client.renderer.backend.Queue;
/*    */ import com.wurmonline.client.renderer.gui.maps.valrei.fights.ValreiFightRenderer;
/*    */ import com.wurmonline.client.resources.textures.ResourceTexture;
/*    */ import com.wurmonline.client.resources.textures.Texture;
/*    */ import java.nio.ByteBuffer;
/*    */ 
/*    */ public class ValreiFightWindow
/*    */   extends WWindow
/*    */ {
/*    */   private final WurmBorderPanel mainPanel;
/* 14 */   private final int windowSizeWidth = 520;
/* 15 */   private int windowSizeHeight = 320;
/*    */   
/* 17 */   private final int renderHeight = 320;
/*    */   
/*    */   private ValreiFightRenderer renderer;
/*    */ 
/*    */   
/*    */   public ValreiFightWindow(long fighter1, String fighterName1, long fighter2, String fighterName2, short[] actionIds, ByteBuffer[] actions) {
/* 23 */     super(fighterName1 + " vs " + fighterName2);
/* 24 */     String windowName = fighterName1 + " vs " + fighterName2;
/* 25 */     setTitle(windowName);
/*    */     
/* 27 */     this.mainPanel = new WurmBorderPanel(windowName);
/* 28 */     setComponent(this.mainPanel);
/* 29 */     this.resizable = true;
/*    */     
/* 31 */     this.windowSizeHeight += this.text.getHeight() + 5;
/*    */     
/* 33 */     setInitialSize(526, this.windowSizeHeight + 25, false);
/* 34 */     setSize(526, this.windowSizeHeight + 25);
/*    */     
/* 36 */     this.renderer = new ValreiFightRenderer(hud.world);
/*    */     
/* 38 */     this.renderer.addEntity(fighter1, fighterName1);
/* 39 */     this.renderer.addEntity(fighter2, fighterName2);
/*    */     
/* 41 */     this.renderer.loadActions(actionIds, actions);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void load() {}
/*    */ 
/*    */ 
/*    */   
/*    */   void componentResized() {
/* 51 */     if (this.renderer != null && this.height > 55)
/* 52 */       this.renderer.setSize(this.width, this.height - 25); 
/* 53 */     layout();
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected void renderComponent(Queue queue, float alpha) {
/* 59 */     super.renderComponent(queue, alpha);
/*    */     
/* 61 */     renderResult(queue);
/*    */     
/* 63 */     if (this.height < 55)
/*    */       return; 
/* 65 */     String action = this.renderer.getActionText();
/* 66 */     this.text.moveTo(this.x + this.width / 2 - this.text.getWidth(action) / 2, this.y + this.height - 18);
/* 67 */     this.text.paint(queue, action);
/*    */   }
/*    */ 
/*    */   
/*    */   private void renderResult(Queue queue) {
/* 72 */     Renderer.texturedQuadAlphaBlend(queue, this.renderer.getTexture(), 1.0F, 1.0F, 1.0F, 1.0F, (this.x + 3), (this.y + 22), this.renderer.getWidth(), this.renderer.getHeight(), 0.0F, 0.0F, 1.0F, 1.0F);
/*    */   }
/*    */ 
/*    */   
/*    */   public void renderFight() {
/* 77 */     if (hud.isComponentEnabled(this))
/* 78 */       this.renderer.tick(); 
/* 79 */     this.renderer.renderFight();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void pick(PickData pickData, int xMouse, int yMouse) {}
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   protected void renderResourceTexture(Queue queue, int xPosition, int yPosition, int width1, int height1, ResourceTexture texture) {
/* 91 */     if (texture != null) {
/* 92 */       Renderer.texturedQuadAlphaBlend(queue, (Texture)texture, this.r, this.g, this.b, 1.0F, xPosition, yPosition, width1, height1, 0.0F, 0.0F, 1.0F, 1.0F);
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   public void closePressed() {
/* 98 */     hud.toggleComponent(this);
/*    */   }
/*    */   
/*    */   public void reset() {}
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\ValreiFightWindow.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */