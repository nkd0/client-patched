/*    */ package com.wurmonline.client.renderer.gui.StatusEffect;
/*    */ 
/*    */ import com.wurmonline.client.WurmClientBase;
/*    */ import com.wurmonline.client.options.Options;
/*    */ import com.wurmonline.shared.xml.XmlNode;
/*    */ import com.wurmonline.shared.xml.XmlParser;
/*    */ import java.io.InputStream;
/*    */ import java.util.HashMap;
/*    */ import java.util.List;
/*    */ import java.util.Map;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class StatusEffectXmlParser
/*    */ {
/*    */   public static Map<Integer, StatusEffectInfo> loadXml() {
/* 25 */     XmlNode rootNode = null;
/*    */     
/*    */     try {
/* 28 */       InputStream input = WurmClientBase.getResourceManager().getResourceAsStream("buff.xml");
/* 29 */       rootNode = XmlParser.parse(input);
/*    */     }
/* 31 */     catch (Exception e) {
/*    */       
/* 33 */       if (Options.USE_DEV_DEBUG);
/*    */     } 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 39 */     Map<Integer, StatusEffectInfo> statusEffecResource = new HashMap<>();
/*    */     
/* 41 */     if (rootNode != null) {
/*    */       
/* 43 */       List<XmlNode> statusEffects = rootNode.getChildren();
/* 44 */       for (XmlNode statusEffect : statusEffects) {
/*    */         
/* 46 */         String name = "";
/* 47 */         int typeId = 0;
/* 48 */         short iconId = 0;
/* 49 */         String description = "";
/*    */         
/* 51 */         List<XmlNode> statusEffectProperties = statusEffect.getChildren();
/* 52 */         for (XmlNode propertie : statusEffectProperties) {
/*    */           
/* 54 */           String propertieName = propertie.getName();
/* 55 */           if (propertieName.equalsIgnoreCase("name")) {
/*    */             
/* 57 */             name = propertie.getText(); continue;
/*    */           } 
/* 59 */           if (propertieName.equalsIgnoreCase("typeId")) {
/*    */             
/* 61 */             typeId = Integer.parseInt(propertie.getText()); continue;
/*    */           } 
/* 63 */           if (propertieName.equalsIgnoreCase("icon")) {
/*    */             
/* 65 */             iconId = Short.parseShort(propertie.getText()); continue;
/*    */           } 
/* 67 */           if (propertieName.equalsIgnoreCase("description"))
/*    */           {
/* 69 */             description = propertie.getText();
/*    */           }
/*    */         } 
/*    */         
/* 73 */         StatusEffectInfo info = new StatusEffectInfo(name, iconId, description);
/*    */         
/* 75 */         statusEffecResource.put(Integer.valueOf(typeId), info);
/*    */       } 
/*    */     } 
/*    */     
/* 79 */     return statusEffecResource;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\StatusEffect\StatusEffectXmlParser.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */