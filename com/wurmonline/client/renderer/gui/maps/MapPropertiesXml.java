/*     */ package com.wurmonline.client.renderer.gui.maps;
/*     */ 
/*     */ import com.wurmonline.client.WurmClientBase;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.gui.TextureButton;
/*     */ import com.wurmonline.client.renderer.gui.WorldMapXml;
/*     */ import com.wurmonline.shared.xml.XmlNode;
/*     */ import com.wurmonline.shared.xml.XmlParser;
/*     */ import java.io.InputStream;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.logging.Level;
/*     */ import java.util.logging.Logger;
/*     */ 
/*     */ 
/*     */ public class MapPropertiesXml
/*     */ {
/*  18 */   private static final Logger logger = Logger.getLogger(WorldMapXml.class.getName());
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
/*     */   public static List<MapProperties> load(boolean loadEpic) {
/*  30 */     XmlNode rootNode = null;
/*     */     
/*     */     try {
/*  33 */       InputStream input = WurmClientBase.getResourceManager().getResourceAsStream("map.xml");
/*  34 */       rootNode = XmlParser.parse(input);
/*     */     }
/*  36 */     catch (Exception e) {
/*     */       
/*  38 */       if (Options.USE_DEV_DEBUG)
/*     */       {
/*  40 */         logger.log(Level.WARNING, "Could not parse map properties xml");
/*     */       }
/*     */     } 
/*     */     
/*  44 */     if (rootNode != null)
/*     */     {
/*  46 */       return loadFromRootNode(rootNode, loadEpic);
/*     */     }
/*     */     
/*  49 */     return new ArrayList<>();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static List<MapProperties> loadFromRootNode(XmlNode rootNode, boolean loadEpic) {
/*  55 */     List<MapProperties> result = new ArrayList<>();
/*  56 */     List<XmlNode> cluster = rootNode.getChildren();
/*     */ 
/*     */     
/*  59 */     for (XmlNode clusteryNode : cluster) {
/*     */       
/*  61 */       boolean isEpic = clusteryNode.getName().equalsIgnoreCase("epic");
/*  62 */       List<XmlNode> buttons = clusteryNode.getChildren();
/*     */       
/*  64 */       if (loadEpic) {
/*     */         
/*  66 */         if (isEpic)
/*     */         {
/*     */           
/*  69 */           for (XmlNode buttonsNode : buttons)
/*     */           {
/*  71 */             result.add(loadButton(buttonsNode));
/*     */           }
/*     */         }
/*     */         
/*     */         continue;
/*     */       } 
/*  77 */       if (!isEpic)
/*     */       {
/*     */         
/*  80 */         for (XmlNode buttonsNode : buttons)
/*     */         {
/*  82 */           result.add(loadButton(buttonsNode));
/*     */         }
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/*  88 */     return result;
/*     */   }
/*     */ 
/*     */   
/*     */   private static MapProperties loadButton(XmlNode buttonsNode) {
/*  93 */     String mapTextureName = "";
/*  94 */     String mapName = "";
/*  95 */     int width = 0;
/*  96 */     int height = 0;
/*  97 */     int xPosition = 0;
/*  98 */     int yPosition = 0;
/*  99 */     int id = -1;
/* 100 */     boolean hasSubmap = false;
/*     */     
/* 102 */     List<XmlNode> buttonProperties = buttonsNode.getChildren();
/* 103 */     for (int i = 0; i < buttonProperties.size(); i++) {
/*     */       
/* 105 */       XmlNode buttonProperty = buttonProperties.get(i);
/* 106 */       String buttonPropertyName = buttonProperty.getName();
/*     */       
/* 108 */       if (buttonPropertyName.equalsIgnoreCase("mapTextureName"))
/*     */       {
/* 110 */         mapTextureName = buttonProperty.getText();
/*     */       }
/* 112 */       if (buttonPropertyName.equalsIgnoreCase("mapName")) {
/*     */         
/* 114 */         mapName = buttonProperty.getText();
/*     */       }
/* 116 */       else if (buttonPropertyName.equalsIgnoreCase("width")) {
/*     */         
/* 118 */         width = Integer.parseInt(buttonProperty.getText());
/*     */       }
/* 120 */       else if (buttonPropertyName.equalsIgnoreCase("height")) {
/*     */         
/* 122 */         height = Integer.parseInt(buttonProperty.getText());
/*     */       }
/* 124 */       else if (buttonPropertyName.equalsIgnoreCase("xPosition")) {
/*     */         
/* 126 */         xPosition = Integer.parseInt(buttonProperty.getText());
/*     */       }
/* 128 */       else if (buttonPropertyName.equalsIgnoreCase("yPosition")) {
/*     */         
/* 130 */         yPosition = Integer.parseInt(buttonProperty.getText());
/*     */       }
/* 132 */       else if (buttonPropertyName.equalsIgnoreCase("server")) {
/*     */         
/* 134 */         id = Integer.parseInt(buttonProperty.getText());
/*     */       }
/* 136 */       else if (buttonPropertyName.equalsIgnoreCase("hassubmap")) {
/*     */         
/* 138 */         hasSubmap = Boolean.parseBoolean(buttonProperty.getText());
/*     */       } 
/*     */     } 
/*     */     
/* 142 */     TextureButton textureButton = new TextureButton(mapTextureName, width, height, xPosition, yPosition, mapName, 3, 21);
/* 143 */     TextureButton glowButton = new TextureButton(mapTextureName + ".glow", width, height, xPosition, yPosition, mapName, 3, 21);
/*     */     
/* 145 */     return new MapProperties(id, mapName, hasSubmap, textureButton, glowButton, new ArrayList<>());
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\maps\MapPropertiesXml.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */