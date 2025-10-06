/*     */ package org.newdawn.slick.tests;
/*     */ 
/*     */ import java.io.File;
/*     */ import java.io.FileInputStream;
/*     */ import java.io.IOException;
/*     */ import org.lwjgl.LWJGLException;
/*     */ import org.lwjgl.input.Keyboard;
/*     */ import org.lwjgl.opengl.Display;
/*     */ import org.lwjgl.opengl.DisplayMode;
/*     */ import org.lwjgl.opengl.GL11;
/*     */ import org.newdawn.slick.openal.Audio;
/*     */ import org.newdawn.slick.openal.AudioLoader;
/*     */ import org.newdawn.slick.openal.SoundStore;
/*     */ import org.newdawn.slick.opengl.Texture;
/*     */ import org.newdawn.slick.opengl.TextureLoader;
/*     */ import org.newdawn.slick.util.Log;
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
/*     */ public class TestUtils
/*     */ {
/*     */   private Texture texture;
/*     */   private Audio oggEffect;
/*     */   private Audio wavEffect;
/*     */   private Audio aifEffect;
/*     */   private Audio oggStream;
/*     */   private Audio modStream;
/*     */   
/*     */   public void start() {
/*  43 */     initGL(800, 600);
/*  44 */     init();
/*     */     
/*     */     while (true) {
/*  47 */       update();
/*  48 */       GL11.glClear(16384);
/*  49 */       render();
/*     */       
/*  51 */       Display.update();
/*  52 */       Display.sync(100);
/*     */       
/*  54 */       if (Display.isCloseRequested()) {
/*  55 */         System.exit(0);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void initGL(int width, int height) {
/*     */     try {
/*  68 */       Display.setDisplayMode(new DisplayMode(width, height));
/*  69 */       Display.create();
/*  70 */       Display.setVSyncEnabled(true);
/*  71 */     } catch (LWJGLException e) {
/*  72 */       e.printStackTrace();
/*  73 */       System.exit(0);
/*     */     } 
/*     */     
/*  76 */     GL11.glEnable(3553);
/*  77 */     GL11.glShadeModel(7425);
/*  78 */     GL11.glDisable(2929);
/*  79 */     GL11.glDisable(2896);
/*     */     
/*  81 */     GL11.glClearColor(0.0F, 0.0F, 0.0F, 0.0F);
/*  82 */     GL11.glClearDepth(1.0D);
/*     */     
/*  84 */     GL11.glEnable(3042);
/*  85 */     GL11.glBlendFunc(770, 771);
/*     */     
/*  87 */     GL11.glViewport(0, 0, width, height);
/*  88 */     GL11.glMatrixMode(5888);
/*     */     
/*  90 */     GL11.glMatrixMode(5889);
/*  91 */     GL11.glLoadIdentity();
/*  92 */     GL11.glOrtho(0.0D, width, height, 0.0D, 1.0D, -1.0D);
/*  93 */     GL11.glMatrixMode(5888);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void init() {
/* 101 */     Log.setVerbose(false);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 107 */       this.texture = TextureLoader.getTexture("PNG", new FileInputStream("testdata/rocks.png"));
/*     */       
/* 109 */       System.out.println("Texture loaded: " + this.texture);
/* 110 */       System.out.println(">> Image width: " + this.texture.getImageWidth());
/* 111 */       System.out.println(">> Image height: " + this.texture.getImageWidth());
/* 112 */       System.out.println(">> Texture width: " + this.texture.getTextureWidth());
/* 113 */       System.out.println(">> Texture height: " + this.texture.getTextureHeight());
/* 114 */       System.out.println(">> Texture ID: " + this.texture.getTextureID());
/* 115 */     } catch (IOException e) {
/* 116 */       e.printStackTrace();
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 122 */       this.oggEffect = AudioLoader.getAudio("OGG", new FileInputStream("testdata/restart.ogg"));
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 127 */       this.oggStream = AudioLoader.getStreamingAudio("OGG", (new File("testdata/bongos.ogg")).toURL());
/*     */ 
/*     */ 
/*     */       
/* 131 */       this.oggStream.playAsMusic(1.0F, 1.0F, true);
/*     */ 
/*     */ 
/*     */       
/* 135 */       this.modStream = AudioLoader.getStreamingAudio("MOD", (new File("testdata/SMB-X.XM")).toURL());
/*     */ 
/*     */ 
/*     */       
/* 139 */       this.aifEffect = AudioLoader.getAudio("AIF", new FileInputStream("testdata/burp.aif"));
/*     */ 
/*     */ 
/*     */       
/* 143 */       this.wavEffect = AudioLoader.getAudio("WAV", new FileInputStream("testdata/cbrown01.wav"));
/* 144 */     } catch (IOException e) {
/* 145 */       e.printStackTrace();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void update() {
/* 153 */     while (Keyboard.next()) {
/* 154 */       if (Keyboard.getEventKeyState()) {
/* 155 */         if (Keyboard.getEventKey() == 16)
/*     */         {
/* 157 */           this.oggEffect.playAsSoundEffect(1.0F, 1.0F, false);
/*     */         }
/* 159 */         if (Keyboard.getEventKey() == 17)
/*     */         {
/*     */           
/* 162 */           this.oggStream.playAsMusic(1.0F, 1.0F, true);
/*     */         }
/* 164 */         if (Keyboard.getEventKey() == 18)
/*     */         {
/*     */           
/* 167 */           this.modStream.playAsMusic(1.0F, 1.0F, true);
/*     */         }
/* 169 */         if (Keyboard.getEventKey() == 19)
/*     */         {
/* 171 */           this.aifEffect.playAsSoundEffect(1.0F, 1.0F, false);
/*     */         }
/* 173 */         if (Keyboard.getEventKey() == 20)
/*     */         {
/* 175 */           this.wavEffect.playAsSoundEffect(1.0F, 1.0F, false);
/*     */         }
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 182 */     SoundStore.get().poll(0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void render() {
/* 189 */     this.texture.bind();
/*     */     
/* 191 */     GL11.glBegin(7);
/* 192 */     GL11.glTexCoord2f(0.0F, 0.0F);
/* 193 */     GL11.glVertex2f(100.0F, 100.0F);
/* 194 */     GL11.glTexCoord2f(1.0F, 0.0F);
/* 195 */     GL11.glVertex2f((100 + this.texture.getTextureWidth()), 100.0F);
/* 196 */     GL11.glTexCoord2f(1.0F, 1.0F);
/* 197 */     GL11.glVertex2f((100 + this.texture.getTextureWidth()), (100 + this.texture.getTextureHeight()));
/* 198 */     GL11.glTexCoord2f(0.0F, 1.0F);
/* 199 */     GL11.glVertex2f(100.0F, (100 + this.texture.getTextureHeight()));
/* 200 */     GL11.glEnd();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void main(String[] argv) {
/* 209 */     TestUtils utils = new TestUtils();
/* 210 */     utils.start();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\newdawn\slick\tests\TestUtils.class
 * Java compiler version: 4 (48.0)
 * JD-Core Version:       1.1.3
 */