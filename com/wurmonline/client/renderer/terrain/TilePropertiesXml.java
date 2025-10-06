/*     */ package com.wurmonline.client.renderer.terrain;
/*     */ 
/*     */ import com.wurmonline.client.WurmClientBase;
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
/*     */ public class TilePropertiesXml
/*     */ {
/*  16 */   private static final Logger logger = Logger.getLogger(TilePropertiesXml.class.getName());
/*     */   
/*     */   private static Map<String, TileProperties> tiles;
/*     */   
/*     */   public static class TileProperties
/*     */   {
/*     */     public float specularLowest;
/*     */     public float specularHighest;
/*     */     public float heightmapScale;
/*     */     public float specularRange;
/*     */     
/*     */     public TileProperties(float specularLowest, float specularHighest, float heightmapScale) {
/*  28 */       this.specularLowest = specularLowest;
/*  29 */       this.specularHighest = specularHighest;
/*  30 */       this.heightmapScale = heightmapScale;
/*     */       
/*  32 */       this.specularRange = specularHighest - specularLowest;
/*     */     }
/*     */ 
/*     */     
/*     */     public void copyFrom(TileProperties tile) {
/*  37 */       this.specularLowest = tile.specularLowest;
/*  38 */       this.specularHighest = tile.specularHighest;
/*  39 */       this.heightmapScale = tile.heightmapScale;
/*     */       
/*  41 */       this.specularRange = this.specularHighest - this.specularLowest;
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static {
/*  49 */     loadTileProperties();
/*  50 */   } private static TileProperties plainProperties = new TileProperties(0.0F, 0.0F, 1.0F);
/*     */ 
/*     */ 
/*     */   
/*     */   public static void loadTileProperties() {
/*  55 */     tiles = new HashMap<>();
/*  56 */     XmlNode rootNode = null;
/*     */     
/*     */     try {
/*  59 */       InputStream xmlStream = WurmClientBase.getResourceManager().getResourceAsStream("tileproperties.xml");
/*  60 */       rootNode = XmlParser.parse(xmlStream);
/*     */     }
/*  62 */     catch (Exception e) {
/*     */ 
/*     */ 
/*     */       
/*  66 */       logger.log(Level.WARNING, "Could not load tileproperties xml due to " + e);
/*     */       
/*     */       return;
/*     */     } 
/*     */     
/*  71 */     if (rootNode != null) {
/*     */       
/*  73 */       List<XmlNode> items = rootNode.getChildren();
/*     */       
/*  75 */       for (XmlNode item : items) {
/*     */         
/*  77 */         String name = item.getName();
/*     */         
/*  79 */         TileProperties tile = loadTile(item);
/*     */         
/*  81 */         TileProperties existingTile = tiles.get(name);
/*  82 */         if (existingTile != null) {
/*     */           
/*  84 */           existingTile.copyFrom(tile);
/*     */           continue;
/*     */         } 
/*  87 */         tiles.put(name, tile);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private static TileProperties loadTile(XmlNode item) {
/*  94 */     float specularLowest = 0.0F;
/*  95 */     float specularHighest = 1.0F;
/*  96 */     float heightmapScale = 1.0F;
/*  97 */     for (XmlNode node : item.getChildren()) {
/*     */       
/*  99 */       if (node.getName().equals("specularLowest")) {
/* 100 */         specularLowest = Float.parseFloat(node.getText()); continue;
/* 101 */       }  if (node.getName().equals("specularHighest")) {
/* 102 */         specularHighest = Float.parseFloat(node.getText()); continue;
/* 103 */       }  if (node.getName().equals("heightmapScale")) {
/* 104 */         heightmapScale = Float.parseFloat(node.getText());
/*     */       }
/*     */     } 
/* 107 */     TileProperties tile = new TileProperties(specularLowest, specularHighest, heightmapScale);
/* 108 */     return tile;
/*     */   }
/*     */ 
/*     */   
/*     */   public static TileProperties findTile(String mapping) {
/* 113 */     TileProperties ret = tiles.get(mapping);
/* 114 */     if (ret == null && mapping.lastIndexOf('.') >= 0)
/*     */     {
/* 116 */       ret = tiles.get(mapping.substring(0, mapping.lastIndexOf('.')));
/*     */     }
/*     */     
/* 119 */     if (ret == null)
/*     */     {
/* 121 */       ret = tiles.get("default");
/*     */     }
/*     */     
/* 124 */     if (ret == null)
/*     */     {
/* 126 */       ret = plainProperties;
/*     */     }
/* 128 */     return ret;
/*     */   }
/*     */ 
/*     */   
/*     */   public static void reloadTiles() {
/* 133 */     loadTileProperties();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\terrain\TilePropertiesXml.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */