/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.renderer.PickData;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.resources.textures.ResourceTextureLoader;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ 
/*     */ public class AttackButtonComponent
/*     */   extends StaticComponent
/*     */ {
/*     */   static final int NO_COLOR = 16777215;
/*  12 */   private final String[] resourceName = new String[2];
/*  13 */   private int iconsize = 0;
/*     */   
/*  15 */   private static float[] icontexsize = new float[] { 1.0F, 0.625F };
/*     */ 
/*     */   
/*     */   boolean hidden;
/*     */   
/*     */   private static final float HIDDEN_ALPHA = 0.4F;
/*     */   
/*     */   String commandName;
/*     */   
/*     */   short command;
/*     */   
/*     */   int colorMode;
/*     */ 
/*     */   
/*     */   public AttackButtonComponent(String resourceName, String commandName, short command) {
/*  30 */     super("Attack button " + commandName);
/*  31 */     this.resourceName[0] = resourceName;
/*  32 */     this.resourceName[1] = resourceName + ".small";
/*  33 */     this.commandName = commandName;
/*  34 */     this.command = command;
/*  35 */     this.colorMode = 16777215;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final StaticComponent getComponentAt(int xMouse, int yMouse) {
/*  41 */     if (this.hidden)
/*     */     {
/*  43 */       return null;
/*     */     }
/*     */     
/*  46 */     return super.getComponentAt(xMouse, yMouse);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected final void renderComponent(Queue queue, float alpha) {
/*     */     float r, g, b, a;
/*  54 */     if (this.colorMode != 16777215) {
/*     */       
/*  56 */       r = (this.colorMode >> 16 & 0xFF) / 255.0F;
/*  57 */       g = (this.colorMode >> 8 & 0xFF) / 255.0F;
/*  58 */       b = (this.colorMode >> 0 & 0xFF) / 255.0F;
/*  59 */       a = 1.0F;
/*     */ 
/*     */     
/*     */     }
/*  63 */     else if (this.hidden) {
/*     */       
/*  65 */       r = g = b = 1.0F;
/*  66 */       a = 0.4F;
/*     */     }
/*     */     else {
/*     */       
/*  70 */       r = g = b = a = 1.0F;
/*     */     } 
/*     */ 
/*     */     
/*  74 */     Renderer.texturedQuadAlphaBlend(queue, (Texture)ResourceTextureLoader.getNowrapLinearTexture(this.resourceName[this.iconsize]), r, g, b, a, this.x, this.y, this.width, this.height, 0.0F, 0.0F, icontexsize[this.iconsize], icontexsize[this.iconsize]);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected final void leftReleased(int xMouse, int yMouse) {
/*  81 */     if (this.hidden) {
/*     */       return;
/*     */     }
/*     */ 
/*     */     
/*  86 */     sendCommand();
/*     */   }
/*     */ 
/*     */   
/*     */   void sendCommand() {
/*  91 */     hud.sendCombatAction(this.command);
/*     */   }
/*     */ 
/*     */   
/*     */   final void setBinding(short command, String moveName) {
/*  96 */     this.command = command;
/*  97 */     this.commandName = moveName;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void pick(PickData pickData, int xMouse, int yMouse) {
/* 103 */     pickData.addText(this.commandName);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void setSize(boolean small) {
/* 109 */     this.iconsize = small ? 1 : 0;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\AttackButtonComponent.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */