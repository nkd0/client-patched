/*     */ package com.wurmonline.client.renderer.gui.maps;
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
/*     */ public final class StarterTownXml
/*     */ {
/*  16 */   private static final Logger logger = Logger.getLogger(StarterTownXml.class.getName());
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
/*     */   public static List<MapAnnotation> load(boolean loadEpic, String mapName) {
/*  28 */     XmlNode rootNode = null;
/*     */     
/*     */     try {
/*  31 */       InputStream input = WurmClientBase.getResourceManager().getResourceAsStream("starterTown.xml");
/*  32 */       rootNode = XmlParser.parse(input);
/*     */     }
/*  34 */     catch (Exception e) {
/*     */       
/*  36 */       if (Options.USE_DEV_DEBUG)
/*     */       {
/*  38 */         logger.log(Level.WARNING, "Could not parse starter town xml");
/*     */       }
/*     */     } 
/*     */     
/*  42 */     if (rootNode != null)
/*     */     {
/*  44 */       return loadFromRootNode(rootNode, loadEpic, mapName);
/*     */     }
/*     */     
/*  47 */     return new ArrayList<>();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static List<MapAnnotation> loadFromRootNode(XmlNode rootNode, boolean loadEpic, String mapName) {
/*  53 */     List<MapAnnotation> result = new ArrayList<>();
/*  54 */     List<XmlNode> cluster = rootNode.getChildren();
/*     */ 
/*     */     
/*  57 */     for (XmlNode clusteryNode : cluster) {
/*     */       
/*  59 */       boolean isEpic = clusteryNode.getName().equalsIgnoreCase("epic");
/*  60 */       List<XmlNode> servers = clusteryNode.getChildren();
/*     */       
/*  62 */       if (loadEpic) {
/*     */         
/*  64 */         if (isEpic)
/*     */         {
/*     */           
/*  67 */           for (XmlNode serversNode : servers) {
/*     */             
/*  69 */             if (serversNode.getName().equalsIgnoreCase(mapName)) {
/*     */               
/*  71 */               List<XmlNode> towns = serversNode.getChildren();
/*  72 */               int i = 0;
/*  73 */               for (XmlNode townButtons : towns) {
/*     */                 
/*  75 */                 result.add(loadButton(i, townButtons));
/*  76 */                 i++;
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         }
/*     */ 
/*     */         
/*     */         continue;
/*     */       } 
/*     */ 
/*     */       
/*  87 */       if (!isEpic)
/*     */       {
/*     */         
/*  90 */         for (XmlNode serversNode : servers) {
/*     */           
/*  92 */           if (serversNode.getName().equalsIgnoreCase(mapName)) {
/*     */             
/*  94 */             List<XmlNode> towns = serversNode.getChildren();
/*  95 */             int i = 0;
/*  96 */             for (XmlNode townButtons : towns) {
/*     */               
/*  98 */               result.add(loadButton(i, townButtons));
/*  99 */               i++;
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       }
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 110 */     return result;
/*     */   }
/*     */ 
/*     */   
/*     */   private static MapAnnotation loadButton(int number, XmlNode serverNode) {
/* 115 */     String name = "";
/* 116 */     String textureName = "";
/* 117 */     int xPosition = 0;
/* 118 */     int yPosition = 0;
/*     */     
/* 120 */     List<XmlNode> buttonProperties = serverNode.getChildren();
/* 121 */     for (int i = 0; i < buttonProperties.size(); i++) {
/*     */       
/* 123 */       XmlNode buttonProperty = buttonProperties.get(i);
/* 124 */       String buttonPropertyName = buttonProperty.getName();
/*     */       
/* 126 */       if (buttonPropertyName.equalsIgnoreCase("texture")) {
/*     */         
/* 128 */         textureName = buttonProperty.getText();
/*     */       }
/* 130 */       else if (buttonPropertyName.equalsIgnoreCase("name")) {
/*     */         
/* 132 */         name = buttonProperty.getText();
/*     */       }
/* 134 */       else if (buttonPropertyName.equalsIgnoreCase("xpos")) {
/*     */         
/* 136 */         xPosition = Integer.parseInt(buttonProperty.getText());
/*     */       }
/* 138 */       else if (buttonPropertyName.equalsIgnoreCase("ypos")) {
/*     */         
/* 140 */         yPosition = Integer.parseInt(buttonProperty.getText());
/*     */       } 
/*     */     } 
/*     */     
/* 144 */     return new MapAnnotation(number, textureName, name, xPosition, yPosition);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\maps\StarterTownXml.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */