/*     */ package com.wurmonline.client.renderer.gui.maps.portal;
/*     */ 
/*     */ import com.wurmonline.client.WurmClientBase;
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.gui.TextureButton;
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
/*     */ public class PortalMapXml
/*     */ {
/*  20 */   private static final Logger logger = Logger.getLogger(PortalMapXml.class.getName());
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
/*     */   public static Map<Integer, PortalClusterMap> load(World world) {
/*  32 */     XmlNode rootNode = null;
/*     */     
/*     */     try {
/*  35 */       InputStream input = WurmClientBase.getResourceManager().getResourceAsStream("map.xml");
/*  36 */       rootNode = XmlParser.parse(input);
/*     */     }
/*  38 */     catch (Exception e) {
/*     */       
/*  40 */       if (Options.USE_DEV_DEBUG)
/*     */       {
/*  42 */         logger.log(Level.WARNING, "Could not parse portal map xml");
/*     */       }
/*     */     } 
/*     */     
/*  46 */     if (rootNode != null)
/*     */     {
/*  48 */       return loadFromRootNode(rootNode, world);
/*     */     }
/*     */     
/*  51 */     return new HashMap<>();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static Map<Integer, PortalClusterMap> loadFromRootNode(XmlNode rootNode, World world) {
/*  57 */     Map<Integer, PortalClusterMap> result = new HashMap<>();
/*  58 */     List<XmlNode> cluster = rootNode.getChildren();
/*     */ 
/*     */     
/*  61 */     for (XmlNode clusteryNode : cluster) {
/*     */       
/*  63 */       String clusterMapping = "map." + clusteryNode.getName();
/*  64 */       List<PortalServerMapButton> portalServerMapButton = new ArrayList<>();
/*  65 */       TextureButton clusterButton = new TextureButton("", 0, 0, 0, 0, "", 0, 0);
/*  66 */       int id = 0;
/*     */       
/*  68 */       List<XmlNode> tags = clusteryNode.getChildren();
/*  69 */       for (XmlNode tag : tags) {
/*     */         
/*  71 */         if (tag.getName().equalsIgnoreCase("buttons")) {
/*     */           
/*  73 */           loadAllButtons(tag, portalServerMapButton); continue;
/*     */         } 
/*  75 */         if (tag.getName().equalsIgnoreCase("clusterbutton")) {
/*     */           
/*  77 */           clusterButton = loadClusterButton(tag); continue;
/*     */         } 
/*  79 */         if (tag.getName().equalsIgnoreCase("id"))
/*     */         {
/*  81 */           id = Integer.parseInt(tag.getText());
/*     */         }
/*     */       } 
/*     */       
/*  85 */       PortalClusterMap portalClusterMap = new PortalClusterMap(world, clusterMapping, clusterButton, portalServerMapButton);
/*  86 */       result.put(Integer.valueOf(id), portalClusterMap);
/*     */     } 
/*     */     
/*  89 */     return result;
/*     */   }
/*     */ 
/*     */   
/*     */   private static void loadAllButtons(XmlNode node, List<PortalServerMapButton> portalServerMapButton) {
/*  94 */     List<XmlNode> buttons = node.getChildren();
/*     */     
/*  96 */     for (XmlNode buttonsNode : buttons)
/*     */     {
/*  98 */       portalServerMapButton.add(loadButton(buttonsNode));
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   private static TextureButton loadClusterButton(XmlNode buttonsNode) {
/* 104 */     String description = "";
/* 105 */     int width = 0;
/* 106 */     int height = 0;
/* 107 */     int xPosition = 0;
/* 108 */     int yPosition = 0;
/* 109 */     String mapTextureName = "";
/*     */     
/* 111 */     List<XmlNode> buttonProperties = buttonsNode.getChildren();
/* 112 */     for (int i = 0; i < buttonProperties.size(); i++) {
/*     */       
/* 114 */       XmlNode buttonProperty = buttonProperties.get(i);
/* 115 */       String buttonPropertyName = buttonProperty.getName();
/*     */       
/* 117 */       if (buttonPropertyName.equalsIgnoreCase("width")) {
/*     */         
/* 119 */         width = Integer.parseInt(buttonProperty.getText());
/*     */       }
/* 121 */       else if (buttonPropertyName.equalsIgnoreCase("height")) {
/*     */         
/* 123 */         height = Integer.parseInt(buttonProperty.getText());
/*     */       }
/* 125 */       else if (buttonPropertyName.equalsIgnoreCase("xPosition")) {
/*     */         
/* 127 */         xPosition = Integer.parseInt(buttonProperty.getText());
/*     */       }
/* 129 */       else if (buttonPropertyName.equalsIgnoreCase("yPosition")) {
/*     */         
/* 131 */         yPosition = Integer.parseInt(buttonProperty.getText());
/*     */       }
/* 133 */       else if (buttonPropertyName.equalsIgnoreCase("description")) {
/*     */         
/* 135 */         description = buttonProperty.getText();
/*     */       }
/* 137 */       else if (buttonPropertyName.equalsIgnoreCase("mapTextureName")) {
/*     */         
/* 139 */         mapTextureName = buttonProperty.getText();
/*     */       } 
/*     */     } 
/*     */     
/* 143 */     return new TextureButton(mapTextureName, width, height, xPosition, yPosition, description, 3, 21);
/*     */   }
/*     */ 
/*     */   
/*     */   private static PortalServerMapButton loadButton(XmlNode buttonsNode) {
/* 148 */     String mapTextureName = "";
/* 149 */     String mapName = "";
/* 150 */     int width = 0;
/* 151 */     int height = 0;
/* 152 */     int xPosition = 0;
/* 153 */     int yPosition = 0;
/* 154 */     String description = "";
/*     */     
/* 156 */     int serverId = -1;
/*     */     
/* 158 */     List<XmlNode> buttonProperties = buttonsNode.getChildren();
/* 159 */     for (int i = 0; i < buttonProperties.size(); i++) {
/*     */       
/* 161 */       XmlNode buttonProperty = buttonProperties.get(i);
/* 162 */       String buttonPropertyName = buttonProperty.getName();
/*     */       
/* 164 */       if (buttonPropertyName.equalsIgnoreCase("mapTextureName"))
/*     */       {
/* 166 */         mapTextureName = buttonProperty.getText();
/*     */       }
/* 168 */       if (buttonPropertyName.equalsIgnoreCase("mapName")) {
/*     */         
/* 170 */         mapName = buttonProperty.getText();
/*     */       }
/* 172 */       else if (buttonPropertyName.equalsIgnoreCase("width")) {
/*     */         
/* 174 */         width = Integer.parseInt(buttonProperty.getText());
/*     */       }
/* 176 */       else if (buttonPropertyName.equalsIgnoreCase("height")) {
/*     */         
/* 178 */         height = Integer.parseInt(buttonProperty.getText());
/*     */       }
/* 180 */       else if (buttonPropertyName.equalsIgnoreCase("xPosition")) {
/*     */         
/* 182 */         xPosition = Integer.parseInt(buttonProperty.getText());
/*     */       }
/* 184 */       else if (buttonPropertyName.equalsIgnoreCase("yPosition")) {
/*     */         
/* 186 */         yPosition = Integer.parseInt(buttonProperty.getText());
/*     */       }
/* 188 */       else if (buttonPropertyName.equalsIgnoreCase("description")) {
/*     */         
/* 190 */         description = buttonProperty.getText();
/*     */       }
/* 192 */       else if (buttonPropertyName.equalsIgnoreCase("server")) {
/*     */         
/* 194 */         serverId = Integer.parseInt(buttonProperty.getText());
/*     */       } 
/*     */     } 
/*     */     
/* 198 */     TextureButton textureButton = new TextureButton(mapTextureName, width, height, xPosition, yPosition, mapName + '\n' + description, 3, 21);
/* 199 */     TextureButton textureGlowButton = new TextureButton(mapTextureName + ".glow", width, height, xPosition, yPosition, mapName + '\n' + description, 3, 21);
/*     */     
/* 201 */     return new PortalServerMapButton(serverId, textureButton, textureGlowButton);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\maps\portal\PortalMapXml.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */