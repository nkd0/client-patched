/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.WurmClientBase;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.shared.xml.XmlNode;
/*     */ import com.wurmonline.shared.xml.XmlParser;
/*     */ import java.io.InputStream;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.logging.Level;
/*     */ import java.util.logging.Logger;
/*     */ 
/*     */ 
/*     */ public final class WorldMapXml
/*     */ {
/*  16 */   private static final Logger logger = Logger.getLogger(WorldMapXml.class.getName());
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
/*     */   public static List<TextureButton> load(boolean loadEpic, boolean isPickingGlow, boolean isPortal) {
/*  28 */     XmlNode rootNode = null;
/*     */     
/*     */     try {
/*  31 */       InputStream input = WurmClientBase.getResourceManager().getResourceAsStream("map.xml");
/*  32 */       rootNode = XmlParser.parse(input);
/*     */     }
/*  34 */     catch (Exception e) {
/*     */       
/*  36 */       if (Options.USE_DEV_DEBUG)
/*     */       {
/*  38 */         logger.log(Level.WARNING, "Could not parse map xml");
/*     */       }
/*     */     } 
/*     */     
/*  42 */     if (rootNode != null)
/*     */     {
/*  44 */       return loadFromRootNode(rootNode, loadEpic, isPickingGlow, isPortal);
/*     */     }
/*     */     
/*  47 */     return new ArrayList<>();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static List<TextureButton> loadFromRootNode(XmlNode rootNode, boolean loadEpic, boolean isPickingGlow, boolean isPortal) {
/*  53 */     List<TextureButton> result = new ArrayList<>();
/*  54 */     List<XmlNode> cluster = rootNode.getChildren();
/*     */ 
/*     */     
/*  57 */     for (XmlNode clusteryNode : cluster) {
/*     */       
/*  59 */       boolean isEpic = clusteryNode.getName().equalsIgnoreCase("epic");
/*  60 */       List<XmlNode> buttons = clusteryNode.getChildren();
/*     */       
/*  62 */       if (loadEpic) {
/*     */         
/*  64 */         if (isEpic)
/*     */         {
/*     */           
/*  67 */           for (XmlNode buttonsNode : buttons)
/*     */           {
/*  69 */             result.add(loadButton(buttonsNode, isPickingGlow, isPortal));
/*     */           }
/*     */         }
/*     */         
/*     */         continue;
/*     */       } 
/*  75 */       if (!isEpic)
/*     */       {
/*     */         
/*  78 */         for (XmlNode buttonsNode : buttons)
/*     */         {
/*  80 */           result.add(loadButton(buttonsNode, isPickingGlow, isPortal));
/*     */         }
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/*  86 */     return result;
/*     */   }
/*     */ 
/*     */   
/*     */   private static TextureButton loadButton(XmlNode buttonsNode, boolean isPickingGlow, boolean isPortal) {
/*  91 */     String mapTextureName = "";
/*  92 */     String mapName = "";
/*  93 */     int width = 0;
/*  94 */     int height = 0;
/*  95 */     int xPosition = 0;
/*  96 */     int yPosition = 0;
/*  97 */     String description = "";
/*     */     
/*  99 */     List<XmlNode> buttonProperties = buttonsNode.getChildren();
/* 100 */     for (int i = 0; i < buttonProperties.size(); i++) {
/*     */       
/* 102 */       XmlNode buttonProperty = buttonProperties.get(i);
/* 103 */       String buttonPropertyName = buttonProperty.getName();
/*     */       
/* 105 */       if (buttonPropertyName.equalsIgnoreCase("mapTextureName"))
/*     */       {
/* 107 */         mapTextureName = buttonProperty.getText();
/*     */       }
/* 109 */       if (buttonPropertyName.equalsIgnoreCase("mapName")) {
/*     */         
/* 111 */         mapName = buttonProperty.getText();
/*     */       }
/* 113 */       else if (buttonPropertyName.equalsIgnoreCase("width")) {
/*     */         
/* 115 */         width = Integer.parseInt(buttonProperty.getText());
/*     */       }
/* 117 */       else if (buttonPropertyName.equalsIgnoreCase("height")) {
/*     */         
/* 119 */         height = Integer.parseInt(buttonProperty.getText());
/*     */       }
/* 121 */       else if (buttonPropertyName.equalsIgnoreCase("xPosition")) {
/*     */         
/* 123 */         xPosition = Integer.parseInt(buttonProperty.getText());
/*     */       }
/* 125 */       else if (buttonPropertyName.equalsIgnoreCase("yPosition")) {
/*     */         
/* 127 */         yPosition = Integer.parseInt(buttonProperty.getText());
/*     */       }
/* 129 */       else if (buttonPropertyName.equalsIgnoreCase("description")) {
/*     */         
/* 131 */         description = buttonProperty.getText();
/*     */       } 
/*     */     } 
/*     */     
/* 135 */     if (isPickingGlow)
/*     */     {
/* 137 */       mapTextureName = mapTextureName + ".glow";
/*     */     }
/*     */     
/* 140 */     if (isPortal)
/*     */     {
/* 142 */       mapName = mapName + '\n' + description;
/*     */     }
/*     */     
/* 145 */     return new TextureButton(mapTextureName, width, height, xPosition, yPosition, mapName, 3, 21);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\WorldMapXml.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */