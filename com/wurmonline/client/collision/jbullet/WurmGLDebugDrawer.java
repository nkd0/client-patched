/*     */ package com.wurmonline.client.collision.jbullet;
/*     */ 
/*     */ import com.bulletphysics.linearmath.IDebugDraw;
/*     */ import javax.vecmath.Vector3f;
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
/*     */ 
/*     */ 
/*     */ public class WurmGLDebugDrawer
/*     */   extends IDebugDraw
/*     */ {
/*     */   private int debugDrawMode;
/*     */   
/*     */   public void drawLine(Vector3f from, Vector3f to, Vector3f color) {}
/*     */   
/*     */   public void drawContactPoint(Vector3f pointOnB, Vector3f normalOnB, float distance, int lifeTime, Vector3f color) {}
/*     */   
/*     */   public void reportErrorWarning(String warningString) {
/*  83 */     System.out.println(warningString);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void draw3dText(Vector3f location, String textString) {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setDebugMode(int debugMode) {
/*  96 */     this.debugDrawMode = debugMode;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getDebugMode() {
/* 103 */     return this.debugDrawMode;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\collision\jbullet\WurmGLDebugDrawer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */