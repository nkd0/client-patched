/*    */ package com.wurmonline.client.renderer.light;
/*    */ 
/*    */ import com.wurmonline.client.game.World;
/*    */ import com.wurmonline.client.renderer.Color;
/*    */ import com.wurmonline.client.util.BufferUtil;
/*    */ import com.wurmonline.math.Vector;
/*    */ import java.nio.FloatBuffer;
/*    */ import org.lwjgl.opengl.GL11;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ValreiFightLightManager
/*    */   extends MasterLightManager
/*    */ {
/* 34 */   private final Color ambientColor = new Color(0.2F, 0.2F, 0.2F, 1.0F);
/* 35 */   private final Color diffuseColor = new Color(0.9F, 0.9F, 0.9F, 1.0F);
/*    */   
/* 37 */   private final Vector lightDirection = new Vector();
/*    */ 
/*    */   
/*    */   public ValreiFightLightManager(World world) {
/* 41 */     super(world, 0);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void setupDominantLight() {
/* 47 */     GL11.glLight(16384, 4608, BufferUtil.wrap(this.ambientColor.r, this.ambientColor.g, this.ambientColor.b, this.ambientColor.a));
/* 48 */     GL11.glLight(16384, 4609, BufferUtil.wrap(this.diffuseColor.r, this.diffuseColor.g, this.diffuseColor.b, this.diffuseColor.a));
/*    */     
/* 50 */     FloatBuffer nullBuffer = BufferUtil.wrap(0.0F, 1.0F, 1.0F, 0.0F);
/* 51 */     GL11.glLight(16384, 4610, nullBuffer);
/* 52 */     GL11.glLight(16384, 4611, nullBuffer);
/*    */     
/* 54 */     GL11.glLightModel(2899, Color.BLACK_BUFFER);
/* 55 */     GL11.glLightModeli(33272, 33273);
/*    */     
/* 57 */     GL11.glMaterial(1032, 4608, Color.WHITE_BUFFER);
/* 58 */     GL11.glMaterial(1032, 4609, Color.WHITE_BUFFER);
/* 59 */     GL11.glMaterial(1032, 5632, Color.BLACK_BUFFER);
/* 60 */     GL11.glMaterial(1032, 4610, Color.BLACK_BUFFER);
/* 61 */     GL11.glMaterialf(1032, 5633, 0.0F);
/*    */     
/* 63 */     GL11.glLightf(16384, 4615, 1.0F);
/* 64 */     GL11.glLightf(16384, 4616, 0.0F);
/* 65 */     GL11.glLightf(16384, 4617, 0.0F);
/*    */     
/* 67 */     GL11.glEnable(16384);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public Vector getLightDirection() {
/* 73 */     return this.lightDirection;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public final Color getDiffuseColor() {
/* 79 */     return this.diffuseColor;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public final Color getAmbientColor() {
/* 85 */     return this.ambientColor;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\light\ValreiFightLightManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */