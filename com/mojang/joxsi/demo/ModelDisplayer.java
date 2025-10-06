/*     */ package com.mojang.joxsi.demo;
/*     */ 
/*     */ import com.mojang.joxsi.Action;
/*     */ import com.mojang.joxsi.Scene;
/*     */ import com.mojang.joxsi.loader.ParseException;
/*     */ import com.mojang.joxsi.loader.Template;
/*     */ import com.mojang.joxsi.renderer.JoglSceneRenderer;
/*     */ import com.mojang.joxsi.renderer.TextureLoader;
/*     */ import java.awt.event.MouseEvent;
/*     */ import java.awt.event.MouseListener;
/*     */ import java.awt.event.MouseMotionListener;
/*     */ import java.awt.event.MouseWheelEvent;
/*     */ import java.awt.event.MouseWheelListener;
/*     */ import java.awt.event.WindowAdapter;
/*     */ import java.awt.event.WindowEvent;
/*     */ import java.io.IOException;
/*     */ import javax.media.opengl.GL;
/*     */ import javax.media.opengl.glu.GLU;
/*     */ import javax.swing.JFrame;
/*     */ import javax.swing.JScrollPane;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ModelDisplayer
/*     */   extends SingleThreadedGlCanvas
/*     */   implements MouseListener, MouseMotionListener, MouseWheelListener
/*     */ {
/*     */   private Scene scene;
/*     */   private int xDragStart;
/*     */   private int yDragStart;
/*     */   private float xRot;
/*     */   private float yRot;
/*     */   private float xCamera;
/*     */   private float yCamera;
/*     */   private float zCamera;
/*  36 */   private float zoomDistance = 4.1F;
/*     */   private static boolean stop = false;
/*     */   private JoglSceneRenderer sceneRenderer;
/*     */   static Class class$com$mojang$joxsi$demo$ModelDisplayer;
/*     */   
/*     */   public ModelDisplayer(Scene scene) {
/*  42 */     this.scene = scene;
/*  43 */     addMouseListener(this);
/*  44 */     addMouseMotionListener(this);
/*  45 */     addMouseWheelListener(this);
/*  46 */     this.yCamera = -1.0F;
/*     */   }
/*     */ 
/*     */   
/*     */   public void mouseClicked(MouseEvent mouseevent) {}
/*     */ 
/*     */   
/*     */   public void mousePressed(MouseEvent mouseevent) {
/*  54 */     this.xDragStart = mouseevent.getX();
/*  55 */     this.yDragStart = mouseevent.getY();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void mouseReleased(MouseEvent mouseevent) {}
/*     */ 
/*     */ 
/*     */   
/*     */   public void mouseEntered(MouseEvent mouseevent) {}
/*     */ 
/*     */   
/*     */   public void mouseExited(MouseEvent mouseevent) {}
/*     */ 
/*     */   
/*     */   public void mouseWheelMoved(MouseWheelEvent mousewheelevent) {
/*  71 */     this.zoomDistance += mousewheelevent.getUnitsToScroll() * 0.1F;
/*  72 */     if (this.zoomDistance < 0.5F)
/*  73 */       this.zoomDistance = 0.5F; 
/*     */   }
/*     */   
/*     */   public void mouseDragged(MouseEvent mouseevent) {
/*  77 */     int i = mouseevent.getX() - this.xDragStart;
/*  78 */     int i_0_ = mouseevent.getY() - this.yDragStart;
/*  79 */     if ((mouseevent.getModifiersEx() & 0x400) > 0) {
/*  80 */       this.xRot += i;
/*  81 */       this.yRot += i_0_;
/*  82 */       if (this.yRot < -90.0F)
/*  83 */         this.yRot = -90.0F; 
/*  84 */       if (this.yRot > 90.0F)
/*  85 */         this.yRot = 90.0F; 
/*     */     } 
/*  87 */     if ((mouseevent.getModifiersEx() & 0x1000) > 0) {
/*  88 */       float f = 
/*  89 */         (float)Math.sin(this.xRot * Math.PI / 180.0D);
/*  90 */       float f_1_ = 
/*  91 */         (float)Math.cos(this.xRot * Math.PI / 180.0D);
/*  92 */       float f_2_ = 
/*  93 */         (float)Math.sin(this.yRot * Math.PI / 180.0D);
/*  94 */       float f_3_ = 
/*  95 */         (float)Math.cos(this.yRot * Math.PI / 180.0D);
/*  96 */       this.xCamera -= i * f_1_ * this.zoomDistance * this.zoomDistance / 100.0F;
/*  97 */       this.zCamera -= i * f * this.zoomDistance * this.zoomDistance / 100.0F;
/*  98 */       this.yCamera += i_0_ * this.zoomDistance * this.zoomDistance / 100.0F;
/*     */     } 
/* 100 */     this.xDragStart = mouseevent.getX();
/* 101 */     this.yDragStart = mouseevent.getY();
/*     */   }
/*     */ 
/*     */   
/*     */   public void mouseMoved(MouseEvent mouseevent) {}
/*     */ 
/*     */   
/*     */   protected void renderLoop(GL gl, GLU glu) {
/* 109 */     int i = 0;
/* 110 */     long l = System.currentTimeMillis();
/* 111 */     Action action = null;
/* 112 */     Action action_4_ = null;
/* 113 */     for (int i_5_ = 0; i_5_ < this.scene.models.length; i_5_++) {
/* 114 */       for (int i_6_ = 0; i_6_ < (this.scene.models[i_5_]).actions.length; 
/* 115 */         i_6_++) {
/* 116 */         Action action_7_ = (this.scene.models[i_5_]).actions[i_6_];
/* 117 */         if (action == null) {
/* 118 */           action = action_7_;
/*     */         } else {
/* 120 */           action_4_ = action_7_;
/* 121 */         }  System.out.println(String.valueOf(action_7_.getName()) + ": " + 
/* 122 */             action_7_.getLength());
/*     */       } 
/*     */     } 
/* 125 */     this.sceneRenderer = new JoglSceneRenderer(gl, new TextureLoader(gl, glu));
/* 126 */     while (!stop) {
/* 127 */       int i_8_ = getWidth();
/* 128 */       int i_9_ = getHeight();
/* 129 */       float f = i_8_ / i_9_;
/* 130 */       gl.glViewport(0, 0, i_8_, i_9_);
/* 131 */       gl.glDepthMask(true);
/* 132 */       gl.glEnable(2929);
/* 133 */       gl.glClear(16640);
/* 134 */       gl.glMatrixMode(5889);
/* 135 */       gl.glLoadIdentity();
/* 136 */       glu.gluPerspective(70.0D, f, 0.10000000149011612D, 1000.0D);
/* 137 */       gl.glMatrixMode(5888);
/* 138 */       gl.glLoadIdentity();
/* 139 */       gl.glTranslatef(0.0F, 0.0F, -(this.zoomDistance * this.zoomDistance));
/* 140 */       gl.glRotatef(this.yRot, 1.0F, 0.0F, 0.0F);
/* 141 */       gl.glRotatef(this.xRot, 0.0F, 1.0F, 0.0F);
/* 142 */       gl.glTranslatef(this.xCamera, this.yCamera, this.zCamera);
/* 143 */       gl.glBegin(1);
/* 144 */       float f_10_ = 10.0F;
/* 145 */       for (int i_11_ = -32; i_11_ <= 32; i_11_++) {
/* 146 */         if ((i_11_ & 0x3) == 0) {
/* 147 */           gl.glColor3f(0.5F, 0.5F, 0.5F);
/*     */         } else {
/* 149 */           gl.glColor3f(0.25F, 0.25F, 0.25F);
/* 150 */         }  gl.glVertex3f(i_11_ * f_10_, 0.0F, -32.0F * f_10_);
/* 151 */         gl.glVertex3f(i_11_ * f_10_, 0.0F, 32.0F * f_10_);
/* 152 */         gl.glVertex3f(-32.0F * f_10_, 0.0F, i_11_ * f_10_);
/* 153 */         gl.glVertex3f(32.0F * f_10_, 0.0F, i_11_ * f_10_);
/*     */       } 
/* 155 */       gl.glEnd();
/* 156 */       gl.glLightfv(16384, 4609, new float[] { 1.0F, 1.0F, 1.0F, 1.0F
/* 157 */           }, 0);
/* 158 */       gl.glLightfv(16384, 4608, 
/* 159 */           new float[] { 0.25F, 0.25F, 0.25F, 1.0F }, 0);
/* 160 */       gl.glLightfv(16384, 4611, new float[] { 0.0F, 0.7F, 0.7F, 0.0F
/* 161 */           }, 0);
/* 162 */       gl.glEnable(16384);
/* 163 */       gl.glEnable(2896);
/* 164 */       if (action != null)
/* 165 */         action.apply((float)(System.currentTimeMillis() - l) / 4000.0F * 
/* 166 */             action.getLength()); 
/* 167 */       if (Math.random() < 0.01D) {
/* 168 */         System.out.println("Swapping action");
/* 169 */         Action action_12_ = action;
/* 170 */         action = action_4_;
/* 171 */         action_4_ = action_12_;
/*     */       } 
/* 173 */       this.sceneRenderer.render(this.scene);
/* 174 */       gl.glDisable(2896);
/* 175 */       i++;
/* 176 */       long l_13_ = System.currentTimeMillis();
/* 177 */       if (l_13_ - l > 4000L) {
/* 178 */         l += 4000L;
/* 179 */         System.out.println(String.valueOf(i / 4) + " fps");
/* 180 */         i = 0;
/*     */       } 
/*     */       try {
/* 183 */         Thread.sleep(2L);
/* 184 */       } catch (InterruptedException interruptedexception) {
/* 185 */         interruptedexception.printStackTrace();
/*     */       } 
/* 187 */       swapBuffers();
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void main(String[] strings) throws IOException, ParseException {
/*     */     Scene scene;
/* 193 */     Object object = null;
/*     */     
/* 195 */     if (strings.length == 0) {
/*     */       
/* 197 */       if (class$com$mojang$joxsi$demo$ModelDisplayer == null) {  }
/*     */       else
/*     */       {  }
/* 200 */        scene = Scene.load(class$com$mojang$joxsi$demo$ModelDisplayer
/* 201 */           .getResourceAsStream("/DanceMagic.xsi"));
/*     */     } else {
/*     */       
/* 204 */       if (class$com$mojang$joxsi$demo$ModelDisplayer == null) {  }
/*     */       else
/*     */       {  }
/* 207 */        scene = Scene.load(class$com$mojang$joxsi$demo$ModelDisplayer
/* 208 */           .getResourceAsStream("/" + strings[0]));
/* 209 */     }  JFrame jframe = new JFrame("Templates");
/* 210 */     jframe.setSize(200, 500);
/* 211 */     jframe.add(new JScrollPane(new TemplateTree((Template)scene.root)));
/* 212 */     jframe.setVisible(true);
/* 213 */     JFrame jframe_14_ = new JFrame("Model Displayer");
/* 214 */     ModelDisplayer modeldisplayer = new ModelDisplayer(scene);
/* 215 */     jframe_14_.add(modeldisplayer);
/* 216 */     (new Thread(modeldisplayer)).start();
/* 217 */     jframe_14_.setLocation(200, 0);
/* 218 */     jframe_14_.setSize(512, 384);
/* 219 */     jframe_14_.setVisible(true);
/* 220 */     jframe_14_.addWindowListener(new WindowAdapter() {
/*     */           public void windowClosing(WindowEvent windowevent) {
/* 222 */             ModelDisplayer.stop = true;
/*     */           }
/*     */         });
/*     */   }
/*     */   
/*     */   static Class class$(String string) {
/*     */     Class var_class;
/*     */     try {
/* 230 */       var_class = Class.forName(string);
/* 231 */     } catch (ClassNotFoundException classnotfoundexception) {
/* 232 */       throw new NoClassDefFoundError(
/* 233 */           classnotfoundexception.getMessage());
/*     */     } 
/* 235 */     return var_class;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\mojang\joxsi\demo\ModelDisplayer.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */