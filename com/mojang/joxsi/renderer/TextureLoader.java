/*    */ package com.mojang.joxsi.renderer;
/*    */ 
/*    */ import com.sun.opengl.util.BufferUtil;
/*    */ import java.awt.AlphaComposite;
/*    */ import java.awt.Graphics2D;
/*    */ import java.awt.image.BufferedImage;
/*    */ import java.awt.image.ImageObserver;
/*    */ import java.io.IOException;
/*    */ import java.nio.ByteBuffer;
/*    */ import java.util.HashMap;
/*    */ import java.util.Map;
/*    */ import javax.imageio.ImageIO;
/*    */ import javax.media.opengl.GL;
/*    */ import javax.media.opengl.glu.GLU;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class TextureLoader
/*    */ {
/*    */   private GL gl;
/*    */   private GLU glu;
/* 23 */   private Map loadedTextures = new HashMap();
/*    */   
/*    */   public TextureLoader(GL gl, GLU glu) {
/* 26 */     this.gl = gl;
/* 27 */     this.glu = glu;
/*    */   }
/*    */   public int loadTexture(String string) {
/*    */     int i;
/* 31 */     Integer integer = (Integer)this.loadedTextures.get(string);
/* 32 */     if (integer != null) {
/* 33 */       return integer.intValue();
/*    */     }
/*    */     try {
/* 36 */       BufferedImage bufferedimage = 
/*    */         
/* 38 */         ImageIO.read(getClass().getResourceAsStream("/" + string));
/* 39 */       ByteBuffer bytebuffer = ripImage(bufferedimage);
/* 40 */       int[] is = new int[1];
/* 41 */       this.gl.glGenTextures(1, is, 0);
/* 42 */       int i_0_ = is[0];
/* 43 */       boolean bool = bufferedimage.getColorModel().hasAlpha();
/* 44 */       int i_1_ = bufferedimage.getWidth();
/* 45 */       int i_2_ = bufferedimage.getHeight();
/* 46 */       this.gl.glBindTexture(3553, i_0_);
/* 47 */       this.gl.glTexParameteri(3553, 10240, 9729);
/* 48 */       this.gl.glTexParameteri(3553, 10241, 9985);
/* 49 */       if (bool) {
/* 50 */         this.glu.gluBuild2DMipmaps(3553, 4, i_1_, i_2_, 6408, 5121, 
/* 51 */             bytebuffer.position(0));
/*    */       } else {
/* 53 */         this.glu.gluBuild2DMipmaps(3553, 3, i_1_, i_2_, 6407, 5121, 
/* 54 */             bytebuffer.position(0));
/* 55 */       }  this.loadedTextures.put(string, new Integer(i_0_));
/* 56 */       i = i_0_;
/* 57 */     } catch (IOException ioexception) {
/* 58 */       ioexception.printStackTrace();
/* 59 */       this.loadedTextures.put(string, new Integer(-1));
/* 60 */       return -1;
/*    */     } 
/* 62 */     return i;
/*    */   }
/*    */   private ByteBuffer ripImage(BufferedImage bufferedimage) {
/*    */     BufferedImage bufferedimage_4_;
/* 66 */     boolean bool = bufferedimage.getColorModel().hasAlpha();
/* 67 */     int i = bufferedimage.getWidth();
/* 68 */     int i_3_ = bufferedimage.getHeight();
/*    */     
/* 70 */     if (bool) {
/* 71 */       bufferedimage_4_ = new BufferedImage(i, i_3_, 6);
/*    */     } else {
/* 73 */       bufferedimage_4_ = new BufferedImage(i, i_3_, 5);
/* 74 */     }  Graphics2D graphics2d = (Graphics2D)bufferedimage_4_.getGraphics();
/* 75 */     graphics2d.scale(1.0D, -1.0D);
/* 76 */     graphics2d.translate(0, -i_3_);
/* 77 */     graphics2d.setComposite(AlphaComposite.Src);
/* 78 */     graphics2d.drawImage(bufferedimage, 0, 0, (ImageObserver)null);
/* 79 */     graphics2d.dispose();
/* 80 */     byte[] is = 
/* 81 */       (byte[])bufferedimage_4_.getRaster().getDataElements(0, 0, i, 
/* 82 */         i_3_, null);
/* 83 */     ByteBuffer bytebuffer = BufferUtil.newByteBuffer(is.length);
/* 84 */     bytebuffer.put(is);
/* 85 */     return bytebuffer;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\mojang\joxsi\renderer\TextureLoader.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */