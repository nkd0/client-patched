/*    */ package com.wurmonline.client.resources.textures;
/*    */ 
/*    */ import com.wurmonline.client.GameCrashedException;
/*    */ import com.wurmonline.client.WurmClientBase;
/*    */ import com.wurmonline.shared.constants.IconConstants;
/*    */ import java.awt.AlphaComposite;
/*    */ import java.awt.Graphics2D;
/*    */ import java.awt.Image;
/*    */ import java.awt.image.BufferedImage;
/*    */ import java.awt.image.ImageObserver;
/*    */ import java.io.IOException;
/*    */ import java.util.HashMap;
/*    */ import java.util.Map;
/*    */ import javax.imageio.ImageIO;
/*    */ 
/*    */ 
/*    */ public final class IconLoader
/*    */ {
/*    */   private static Image[] itemIconImages;
/* 20 */   private static final Map<Short, ImageTexture> loadedImages = new HashMap<>();
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static void initIcons() {
/* 31 */     itemIconImages = new Image[IconConstants.ICON_SHEET_FILE_NAMES.length];
/*    */ 
/*    */     
/*    */     try {
/* 35 */       for (int i = 0; i < itemIconImages.length; i++)
/*    */       {
/*    */ 
/*    */ 
/*    */         
/* 40 */         itemIconImages[i] = ImageIO.read(WurmClientBase.getResourceManager().getResourceAsStream(IconConstants.ICON_SHEET_FILE_NAMES[i]));
/*    */       }
/*    */     }
/* 43 */     catch (IOException e) {
/*    */       
/* 45 */       throw GameCrashedException.forCrash("Could not load icons");
/*    */     } 
/*    */   }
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
/*    */   public static ImageTexture getIcon(Short image_id) {
/* 61 */     ImageTexture texture = loadedImages.get(image_id);
/* 62 */     if (texture == null) {
/*    */       
/* 64 */       int iconSize = 32;
/* 65 */       int sheet = image_id.intValue() / 240;
/* 66 */       int subImage = image_id.intValue() % 240;
/* 67 */       int xOff = subImage % 20;
/* 68 */       int yOff = subImage / 20;
/*    */       
/* 70 */       BufferedImage targetImage = new BufferedImage(32, 32, 6);
/*    */       
/* 72 */       Graphics2D g = (Graphics2D)targetImage.getGraphics();
/* 73 */       g.setComposite(AlphaComposite.Src);
/* 74 */       g.drawImage(itemIconImages[sheet], -xOff * 32, -yOff * 32, (ImageObserver)null);
/* 75 */       g.dispose();
/*    */       
/* 77 */       texture = ImageTextureLoader.loadNowrapNearestTexture(targetImage, false);
/* 78 */       loadedImages.put(image_id, texture);
/*    */     } 
/* 80 */     return texture;
/*    */   }
/*    */ 
/*    */   
/*    */   public static void clear() {
/* 85 */     loadedImages.clear();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\resources\textures\IconLoader.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */