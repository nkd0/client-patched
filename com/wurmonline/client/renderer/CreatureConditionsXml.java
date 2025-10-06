/*     */ package com.wurmonline.client.renderer;
/*     */ 
/*     */ import com.wurmonline.client.WurmClientBase;
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.shared.xml.XmlNode;
/*     */ import com.wurmonline.shared.xml.XmlParser;
/*     */ import java.io.InputStream;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.logging.Level;
/*     */ import java.util.logging.Logger;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class CreatureConditionsXml
/*     */ {
/*  19 */   private static final Logger logger = Logger.getLogger(CreatureConditionsXml.class.getName());
/*     */   
/*     */   private static Map<String, Color> conditionColors;
/*     */ 
/*     */   
/*     */   static {
/*  25 */     loadConditionColors();
/*     */   }
/*     */ 
/*     */   
/*     */   public static void loadConditionColors() {
/*  30 */     conditionColors = new HashMap<>();
/*  31 */     XmlNode rootNode = null;
/*     */     
/*     */     try {
/*  34 */       InputStream xmlStream = WurmClientBase.getResourceManager().getResourceAsStream("conditions.xml");
/*  35 */       rootNode = XmlParser.parse(xmlStream);
/*     */     }
/*  37 */     catch (Exception e) {
/*     */ 
/*     */ 
/*     */       
/*  41 */       logger.log(Level.WARNING, "Could not load conditions xml due to " + e);
/*     */       
/*     */       return;
/*     */     } 
/*     */     
/*  46 */     if (rootNode != null) {
/*     */       
/*  48 */       List<XmlNode> items = rootNode.getChildren();
/*     */       
/*  50 */       for (XmlNode item : items) {
/*     */         
/*  52 */         String name = item.getName();
/*     */         
/*  54 */         Color conditionColor = loadConditionColor(item);
/*     */         
/*  56 */         conditionColors.put(name, conditionColor);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static Color loadConditionColor(XmlNode item) {
/*  64 */     XmlNode colorNode = item.getChildren().get(0);
/*  65 */     float r = Float.parseFloat(((XmlNode)colorNode.getChildren().get(0)).getText());
/*  66 */     float g = Float.parseFloat(((XmlNode)colorNode.getChildren().get(1)).getText());
/*  67 */     float b = Float.parseFloat(((XmlNode)colorNode.getChildren().get(2)).getText());
/*  68 */     return new Color(r, g, b);
/*     */   }
/*     */ 
/*     */   
/*     */   public static Color findConditionColor(byte condition) {
/*  73 */     String conditionName = conditionToString(condition);
/*  74 */     if (conditionName == null) {
/*  75 */       return null;
/*     */     }
/*     */     
/*     */     try {
/*  79 */       return conditionColors.get(conditionName);
/*     */     }
/*  81 */     catch (Exception e) {
/*     */       
/*  83 */       return null;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static String conditionToString(byte condition) {
/*  89 */     switch (condition) {
/*     */       
/*     */       case 1:
/*  92 */         return "fierce";
/*     */       case 2:
/*  94 */         return "angry";
/*     */       case 3:
/*  96 */         return "raging";
/*     */       case 4:
/*  98 */         return "slow";
/*     */       case 5:
/* 100 */         return "alert";
/*     */       case 6:
/* 102 */         return "greenish";
/*     */       case 7:
/* 104 */         return "lurking";
/*     */       case 8:
/* 106 */         return "sly";
/*     */       case 9:
/* 108 */         return "hardened";
/*     */       case 10:
/* 110 */         return "scared";
/*     */       case 11:
/* 112 */         return "diseased";
/*     */     } 
/* 114 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void reloadConditionColors(World world) {
/* 120 */     loadConditionColors();
/* 121 */     world.getCellRenderer().reloadItemColors();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\CreatureConditionsXml.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */