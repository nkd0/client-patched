/*     */ package com.wurmonline.client.renderer.gui.maps;
/*     */ 
/*     */ import com.wurmonline.client.WurmClientBase;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.gui.TextureButton;
/*     */ import com.wurmonline.client.renderer.gui.WorldMap;
/*     */ import com.wurmonline.shared.xml.XmlNode;
/*     */ import com.wurmonline.shared.xml.XmlParser;
/*     */ import java.io.InputStream;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.logging.Level;
/*     */ import java.util.logging.Logger;
/*     */ 
/*     */ 
/*     */ public class MapXml
/*     */ {
/*  20 */   private static final Logger logger = Logger.getLogger(MapXml.class.getName());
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
/*     */   public static Map<Integer, ClusterMap> load(WorldMap worldMap) {
/*  32 */     XmlNode rootNode = null;
/*     */     
/*     */     try {
/*  35 */       InputStream input = WurmClientBase.getResourceManager().getResourceAsStream("mapunlimited.xml");
/*  36 */       rootNode = XmlParser.parse(input);
/*     */     }
/*  38 */     catch (Exception e) {
/*     */       
/*  40 */       if (Options.USE_DEV_DEBUG)
/*     */       {
/*  42 */         logger.log(Level.WARNING, "Could not parse map properties xml");
/*     */       }
/*     */     } 
/*     */     
/*  46 */     if (rootNode != null)
/*     */     {
/*  48 */       return loadFromRootNode(rootNode, worldMap);
/*     */     }
/*     */     
/*  51 */     return new HashMap<>();
/*     */   }
/*     */ 
/*     */   
/*     */   private static Map<Integer, ClusterMap> loadFromRootNode(XmlNode rootNode, WorldMap worldMap) {
/*  56 */     Map<Integer, ClusterMap> result = new HashMap<>();
/*  57 */     List<XmlNode> cluster = rootNode.getChildren();
/*     */ 
/*     */     
/*  60 */     for (XmlNode clusteryNode : cluster) {
/*     */       
/*  62 */       String clusterMapping = "map." + clusteryNode.getName();
/*  63 */       String clusterName = "";
/*  64 */       List<MapProperties> mapPropertiesList = new ArrayList<>();
/*  65 */       int id = 0;
/*     */       
/*  67 */       List<XmlNode> tags = clusteryNode.getChildren();
/*  68 */       for (XmlNode tag : tags) {
/*     */         
/*  70 */         if (tag.getName().equalsIgnoreCase("clustername")) {
/*     */           
/*  72 */           clusterName = tag.getText(); continue;
/*     */         } 
/*  74 */         if (tag.getName().equalsIgnoreCase("buttons")) {
/*     */           
/*  76 */           loadAllButtons(tag, mapPropertiesList); continue;
/*     */         } 
/*  78 */         if (tag.getName().equalsIgnoreCase("id"))
/*     */         {
/*  80 */           id = Integer.parseInt(tag.getText());
/*     */         }
/*     */       } 
/*     */       
/*  84 */       ClusterMap newCluster = new ClusterMap(worldMap, clusterName, clusterMapping, mapPropertiesList);
/*  85 */       result.put(Integer.valueOf(id), newCluster);
/*     */     } 
/*     */     
/*  88 */     return result;
/*     */   }
/*     */ 
/*     */   
/*     */   private static void loadAllButtons(XmlNode node, List<MapProperties> mapPropertiesList) {
/*  93 */     List<XmlNode> buttons = node.getChildren();
/*     */     
/*  95 */     for (XmlNode buttonsNode : buttons)
/*     */     {
/*  97 */       mapPropertiesList.add(loadButton(buttonsNode));
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   private static MapProperties loadButton(XmlNode buttonsNode) {
/* 103 */     String mapTextureName = "";
/* 104 */     String mapName = "";
/* 105 */     int width = 0;
/* 106 */     int height = 0;
/* 107 */     int xPosition = 0;
/* 108 */     int yPosition = 0;
/* 109 */     int id = -1;
/* 110 */     boolean hasSubmap = false;
/* 111 */     List<MapAnnotation> starterTownList = new ArrayList<>();
/*     */     
/* 113 */     List<XmlNode> buttonProperties = buttonsNode.getChildren();
/* 114 */     for (int i = 0; i < buttonProperties.size(); i++) {
/*     */       
/* 116 */       XmlNode buttonProperty = buttonProperties.get(i);
/* 117 */       String buttonPropertyName = buttonProperty.getName();
/*     */       
/* 119 */       if (buttonPropertyName.equalsIgnoreCase("mapTextureName"))
/*     */       {
/* 121 */         mapTextureName = buttonProperty.getText();
/*     */       }
/* 123 */       if (buttonPropertyName.equalsIgnoreCase("mapName")) {
/*     */         
/* 125 */         mapName = buttonProperty.getText();
/*     */       }
/* 127 */       else if (buttonPropertyName.equalsIgnoreCase("width")) {
/*     */         
/* 129 */         width = Integer.parseInt(buttonProperty.getText());
/*     */       }
/* 131 */       else if (buttonPropertyName.equalsIgnoreCase("height")) {
/*     */         
/* 133 */         height = Integer.parseInt(buttonProperty.getText());
/*     */       }
/* 135 */       else if (buttonPropertyName.equalsIgnoreCase("xPosition")) {
/*     */         
/* 137 */         xPosition = Integer.parseInt(buttonProperty.getText());
/*     */       }
/* 139 */       else if (buttonPropertyName.equalsIgnoreCase("yPosition")) {
/*     */         
/* 141 */         yPosition = Integer.parseInt(buttonProperty.getText());
/*     */       }
/* 143 */       else if (buttonPropertyName.equalsIgnoreCase("server")) {
/*     */         
/* 145 */         id = Integer.parseInt(buttonProperty.getText());
/*     */       }
/* 147 */       else if (buttonPropertyName.equalsIgnoreCase("hassubmap")) {
/*     */         
/* 149 */         hasSubmap = Boolean.parseBoolean(buttonProperty.getText());
/*     */       }
/* 151 */       else if (buttonPropertyName.equalsIgnoreCase("towns")) {
/*     */         
/* 153 */         loadAllStarterTownButtons(buttonProperty, starterTownList);
/*     */       } 
/*     */     } 
/*     */     
/* 157 */     TextureButton textureButton = new TextureButton(mapTextureName, width, height, xPosition, yPosition, mapName, 3, 21);
/* 158 */     TextureButton glowButton = new TextureButton(mapTextureName + ".glow", width, height, xPosition, yPosition, mapName, 3, 21);
/*     */     
/* 160 */     return new MapProperties(id, mapName, hasSubmap, textureButton, glowButton, starterTownList);
/*     */   }
/*     */ 
/*     */   
/*     */   private static void loadAllStarterTownButtons(XmlNode node, List<MapAnnotation> starterTownList) {
/* 165 */     List<XmlNode> starterTowns = node.getChildren();
/*     */     
/* 167 */     int number = 0;
/* 168 */     for (XmlNode starterTownNode : starterTowns) {
/*     */       
/* 170 */       starterTownList.add(loadStarterTownButton(number, starterTownNode));
/* 171 */       number++;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private static MapAnnotation loadStarterTownButton(int number, XmlNode serverNode) {
/* 177 */     String name = "";
/* 178 */     String textureName = "";
/* 179 */     int xPosition = 0;
/* 180 */     int yPosition = 0;
/*     */     
/* 182 */     List<XmlNode> buttonProperties = serverNode.getChildren();
/* 183 */     for (int i = 0; i < buttonProperties.size(); i++) {
/*     */       
/* 185 */       XmlNode buttonProperty = buttonProperties.get(i);
/* 186 */       String buttonPropertyName = buttonProperty.getName();
/*     */       
/* 188 */       if (buttonPropertyName.equalsIgnoreCase("texture")) {
/*     */         
/* 190 */         textureName = buttonProperty.getText();
/*     */       }
/* 192 */       else if (buttonPropertyName.equalsIgnoreCase("name")) {
/*     */         
/* 194 */         name = buttonProperty.getText();
/*     */       }
/* 196 */       else if (buttonPropertyName.equalsIgnoreCase("xpos")) {
/*     */         
/* 198 */         xPosition = Integer.parseInt(buttonProperty.getText());
/*     */       }
/* 200 */       else if (buttonPropertyName.equalsIgnoreCase("ypos")) {
/*     */         
/* 202 */         yPosition = Integer.parseInt(buttonProperty.getText());
/*     */       } 
/*     */     } 
/*     */     
/* 206 */     return new MapAnnotation(number, textureName, name, xPosition, yPosition);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\maps\MapXml.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */