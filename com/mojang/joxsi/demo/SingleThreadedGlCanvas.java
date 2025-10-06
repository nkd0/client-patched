/*    */ package com.mojang.joxsi.demo;
/*    */ 
/*    */ import java.awt.Canvas;
/*    */ import java.awt.Graphics;
/*    */ import java.awt.GraphicsConfiguration;
/*    */ import java.awt.GraphicsDevice;
/*    */ import javax.media.opengl.AWTGraphicsConfiguration;
/*    */ import javax.media.opengl.AWTGraphicsDevice;
/*    */ import javax.media.opengl.AbstractGraphicsDevice;
/*    */ import javax.media.opengl.GL;
/*    */ import javax.media.opengl.GLCapabilities;
/*    */ import javax.media.opengl.GLCapabilitiesChooser;
/*    */ import javax.media.opengl.GLContext;
/*    */ import javax.media.opengl.GLDrawable;
/*    */ import javax.media.opengl.GLDrawableFactory;
/*    */ import javax.media.opengl.glu.GLU;
/*    */ 
/*    */ public abstract class SingleThreadedGlCanvas
/*    */   extends Canvas
/*    */   implements Runnable
/*    */ {
/*    */   private GLDrawable drawable;
/*    */   private GLContext context;
/*    */   private boolean ok = false;
/*    */   
/*    */   public SingleThreadedGlCanvas() {
/* 27 */     this(null);
/*    */   }
/*    */   
/*    */   public SingleThreadedGlCanvas(GLCapabilities glcapabilities) {
/* 31 */     this(glcapabilities, null, null, null);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public SingleThreadedGlCanvas(GLCapabilities glcapabilities, GLCapabilitiesChooser glcapabilitieschooser, GLContext glcontext, GraphicsDevice graphicsdevice) {
/* 40 */     super(unwrap((AWTGraphicsConfiguration)GLDrawableFactory.getFactory().chooseGraphicsConfiguration(
/* 41 */             glcapabilities, glcapabilitieschooser, 
/* 42 */             (AbstractGraphicsDevice)new AWTGraphicsDevice(graphicsdevice))));
/* 43 */     this.drawable = 
/* 44 */       GLDrawableFactory.getFactory()
/* 45 */       .getGLDrawable(this, glcapabilities, glcapabilitieschooser);
/* 46 */     this.context = this.drawable.createContext(glcontext);
/*    */   }
/*    */   
/*    */   public void addNotify() {
/* 50 */     super.addNotify();
/* 51 */     this.drawable.setRealized(true);
/* 52 */     this.ok = true;
/*    */   }
/*    */ 
/*    */   
/*    */   public void update(Graphics graphics) {}
/*    */ 
/*    */   
/*    */   public void paint(Graphics graphics) {}
/*    */ 
/*    */   
/*    */   protected abstract void renderLoop(GL paramGL, GLU paramGLU);
/*    */ 
/*    */   
/*    */   protected void swapBuffers() {
/* 66 */     this.drawable.swapBuffers();
/*    */   }
/*    */   
/*    */   public void run() {
/*    */     try {
/* 71 */       while (!this.ok || !isVisible())
/* 72 */         Thread.sleep(100L); 
/* 73 */       while (this.context.makeCurrent() == 0)
/* 74 */         Thread.sleep(100L); 
/* 75 */     } catch (InterruptedException interruptedexception) {
/* 76 */       interruptedexception.printStackTrace();
/*    */     } 
/* 78 */     GL gl = this.context.getGL();
/* 79 */     GLU glu = new GLU();
/* 80 */     renderLoop(gl, glu);
/* 81 */     this.context.release();
/* 82 */     this.context.destroy();
/* 83 */     System.exit(0);
/*    */   }
/*    */ 
/*    */   
/*    */   private static GraphicsConfiguration unwrap(AWTGraphicsConfiguration awtgraphicsconfiguration) {
/* 88 */     if (awtgraphicsconfiguration == null)
/* 89 */       return null; 
/* 90 */     return awtgraphicsconfiguration.getGraphicsConfiguration();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\mojang\joxsi\demo\SingleThreadedGlCanvas.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */