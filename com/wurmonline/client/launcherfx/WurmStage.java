/*    */ package com.wurmonline.client.launcherfx;
/*    */ 
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import javafx.scene.image.Image;
/*    */ import javafx.stage.Stage;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class WurmStage
/*    */   extends Stage
/*    */ {
/*    */   static {
/* 15 */     String[] iconNames = getIconNames();
/* 16 */   } private static final List<Image> iconsList = new ArrayList<>(); static {
/* 17 */     for (String iconName : iconNames) {
/*    */       
/* 19 */       String url = WurmMain.imageResources + iconName;
/*    */       try {
/* 21 */         Image img = new Image(url);
/* 22 */         iconsList.add(img);
/*    */       }
/* 24 */       catch (Exception e) {
/*    */         
/* 26 */         System.out.println("Exception [" + url + "]: " + e.getMessage());
/*    */       } 
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public static final String[] getIconNames() {
/* 34 */     return new String[] { "/icon2_128.png", "/icon2_64.png", "/icon2_32.png", "/icon2_16.png" };
/*    */   }
/*    */ 
/*    */   
/*    */   public WurmStage() {
/* 39 */     getIcons().addAll(iconsList);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\launcherfx\WurmStage.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */