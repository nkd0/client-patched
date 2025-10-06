/*    */ package com.wurmonline.client.renderer;
/*    */ 
/*    */ import com.wurmonline.client.WurmClientBase;
/*    */ import com.wurmonline.client.game.World;
/*    */ import com.wurmonline.shared.xml.XmlNode;
/*    */ import com.wurmonline.shared.xml.XmlParser;
/*    */ import java.io.InputStream;
/*    */ import java.util.HashMap;
/*    */ import java.util.List;
/*    */ import java.util.Map;
/*    */ import java.util.logging.Level;
/*    */ import java.util.logging.Logger;
/*    */ 
/*    */ 
/*    */ public class ItemColorsXml
/*    */ {
/* 17 */   private static final Logger logger = Logger.getLogger(ItemColorsXml.class.getName());
/*    */   
/*    */   private static Map<String, Color> itemColors;
/*    */ 
/*    */   
/*    */   static {
/* 23 */     loadItemColors();
/*    */   }
/*    */ 
/*    */   
/*    */   public static void loadItemColors() {
/* 28 */     itemColors = new HashMap<>();
/* 29 */     XmlNode rootNode = null;
/*    */     
/*    */     try {
/* 32 */       InputStream xmlStream = WurmClientBase.getResourceManager().getResourceAsStream("itemcolors.xml");
/* 33 */       rootNode = XmlParser.parse(xmlStream);
/*    */     }
/* 35 */     catch (Exception e) {
/*    */ 
/*    */ 
/*    */       
/* 39 */       logger.log(Level.WARNING, "Could not load itemcolors xml due to " + e);
/*    */       
/*    */       return;
/*    */     } 
/*    */     
/* 44 */     if (rootNode != null) {
/*    */       
/* 46 */       List<XmlNode> items = rootNode.getChildren();
/*    */       
/* 48 */       for (XmlNode item : items) {
/*    */         
/* 50 */         String name = item.getName();
/*    */         
/* 52 */         Color itemColor = loadItemColor(item);
/*    */         
/* 54 */         itemColors.put(name, itemColor);
/*    */       } 
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   private static Color loadItemColor(XmlNode item) {
/* 62 */     XmlNode colorNode = item.getChildren().get(0);
/* 63 */     float r = Float.parseFloat(((XmlNode)colorNode.getChildren().get(0)).getText());
/* 64 */     float g = Float.parseFloat(((XmlNode)colorNode.getChildren().get(1)).getText());
/* 65 */     float b = Float.parseFloat(((XmlNode)colorNode.getChildren().get(2)).getText());
/* 66 */     return new Color(r, g, b);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static Color findItemColor(String modelName) {
/*    */     try {
/* 74 */       String[] tokens = modelName.split("\\.");
/* 75 */       Color col = null;
/* 76 */       for (int i = tokens.length - 1; i >= 0; i--) {
/*    */         
/* 78 */         if ((col = itemColors.get(tokens[i])) != null)
/*    */           break; 
/*    */       } 
/* 81 */       return col;
/*    */     }
/* 83 */     catch (Exception e) {
/*    */       
/* 85 */       return null;
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public static void reloadItemColors(World world) {
/* 91 */     loadItemColors();
/* 92 */     world.getCellRenderer().reloadItemColors();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\ItemColorsXml.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */