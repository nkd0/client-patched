/*    */ package com.wurmonline.client.resources.textures;
/*    */ 
/*    */ import java.awt.image.BufferedImage;
/*    */ import java.io.IOException;
/*    */ import java.net.URL;
/*    */ import javax.imageio.ImageIO;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class HttpTextureBuilder
/*    */   implements ComputeTextureTask
/*    */ {
/*    */   private final String imageUrl;
/*    */   
/*    */   public HttpTextureBuilder(String url) {
/* 42 */     this.imageUrl = url;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public PreProcessedTextureData call() throws IOException {
/* 48 */     URL url = new URL(this.imageUrl);
/* 49 */     BufferedImage image = ImageIO.read(url);
/*    */     
/* 51 */     return TextureLoader.preprocessImage(image, true);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public String getKey() {
/* 57 */     return this.imageUrl;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\resources\textures\HttpTextureBuilder.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */