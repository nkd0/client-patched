/*     */ package com.wurmonline.client.renderer.cell;
/*     */ 
/*     */ import com.wurmonline.client.WurmClientBase;
/*     */ import com.wurmonline.client.options.Options;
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
/*     */ public final class ArmorXmlParser
/*     */ {
/*  17 */   private static final Logger logger = Logger.getLogger(ArmorXmlParser.class.getName());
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
/*     */   public static Map<String, ArmorMeshData> parse() {
/*  29 */     Map<String, ArmorMeshData> armorData = new HashMap<>();
/*     */     
/*  31 */     XmlNode rootNode = null;
/*     */     
/*     */     try {
/*  34 */       InputStream input = WurmClientBase.getResourceManager().getResourceAsStream("armor.xml");
/*  35 */       rootNode = XmlParser.parse(input);
/*     */     }
/*  37 */     catch (Exception e) {
/*     */       
/*  39 */       if (Options.USE_DEV_DEBUG)
/*     */       {
/*  41 */         logger.log(Level.WARNING, "Could not parse Armor xml");
/*     */       }
/*     */     } 
/*     */     
/*  45 */     if (rootNode != null) {
/*     */       
/*  47 */       List<XmlNode> categorys = rootNode.getChildren();
/*     */ 
/*     */       
/*  50 */       for (XmlNode categoryNode : categorys) {
/*     */         
/*  52 */         List<XmlNode> items = categoryNode.getChildren();
/*     */ 
/*     */         
/*  55 */         for (XmlNode itemNode : items) {
/*     */           
/*  57 */           String itemName = itemNode.getName();
/*     */           
/*  59 */           List<XmlNode> kingdom = itemNode.getChildren();
/*     */ 
/*     */           
/*  62 */           for (XmlNode kingdomNode : kingdom) {
/*     */             
/*  64 */             String kingdomName = kingdomNode.getName();
/*  65 */             List<XmlNode> genders = kingdomNode.getChildren();
/*     */             
/*  67 */             for (XmlNode genderNode : genders) {
/*     */               
/*  69 */               String genderName = genderNode.getName();
/*     */ 
/*     */               
/*  72 */               String[] meshPlaces = getValueFromXmlTag(genderNode, "meshPlace");
/*  73 */               String[] meshNames = getValueFromXmlTag(genderNode, "meshName");
/*     */               
/*  75 */               if (meshPlaces.length != meshNames.length)
/*     */               {
/*  77 */                 if (Options.USE_DEV_DEBUG)
/*     */                 {
/*  79 */                   logger.log(Level.WARNING, itemName + ": meshPlaces and meshNames is not equal in length");
/*     */                 }
/*     */               }
/*     */ 
/*     */               
/*  84 */               String[] texturePlaces = getValueFromXmlTag(genderNode, "texturePlace");
/*  85 */               String[] meshTextureNames = getValueFromXmlTag(genderNode, "texture");
/*     */               
/*  87 */               if (texturePlaces.length != meshTextureNames.length)
/*     */               {
/*  89 */                 if (Options.USE_DEV_DEBUG)
/*     */                 {
/*  91 */                   logger.log(Level.WARNING, itemName + ": TexturePlace and TexturNames is not equal in lenght");
/*     */                 }
/*     */               }
/*     */ 
/*     */               
/*  96 */               boolean[] textureHasAlpha = new boolean[meshTextureNames.length];
/*  97 */               for (int i = 0; i < textureHasAlpha.length; i++)
/*     */               {
/*  99 */                 textureHasAlpha[i] = meshTextureNames[i].contains("hasAlpha");
/*     */               }
/*     */ 
/*     */ 
/*     */               
/* 104 */               boolean boolean1 = (genderNode.getFirst("isSkirt") != null);
/* 105 */               boolean1 = (genderNode.getFirst("showHair") != null) ? true : boolean1;
/* 106 */               boolean1 = (genderNode.getFirst("isBelt") != null) ? true : boolean1;
/* 107 */               boolean1 = (genderNode.getFirst("isWeapon") != null) ? true : boolean1;
/*     */ 
/*     */ 
/*     */               
/* 111 */               boolean boolean2 = (genderNode.getFirst("removeHead") != null);
/* 112 */               boolean2 = (genderNode.getFirst("isTwoHander") != null) ? true : boolean2;
/*     */ 
/*     */               
/* 115 */               boolean boolean3 = !(genderNode.getFirst("removeMask") != null);
/*     */               
/* 117 */               ArmorMeshData itemData = new ArmorMeshData(itemName, meshPlaces, meshNames, texturePlaces, meshTextureNames, textureHasAlpha, boolean1, boolean2, boolean3);
/*     */               
/* 119 */               armorData.put(itemName + "_" + kingdomName + "_" + genderName, itemData);
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 126 */     return armorData;
/*     */   }
/*     */ 
/*     */   
/*     */   private static String[] getValueFromXmlTag(XmlNode xmlNode, String xmlTag) {
/* 131 */     List<XmlNode> childeren = xmlNode.getAll(xmlTag);
/* 132 */     String[] valueArray = new String[childeren.size()];
/*     */     
/* 134 */     for (int i = 0; i < childeren.size(); i++) {
/*     */       
/* 136 */       String text = ((XmlNode)childeren.get(i)).getText();
/* 137 */       valueArray[i] = text;
/*     */     } 
/*     */     
/* 140 */     return valueArray;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\cell\ArmorXmlParser.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */