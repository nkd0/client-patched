/*    */ package com.wurmonline.client.renderer.gui;
/*    */ 
/*    */ import com.wurmonline.client.WurmClientBase;
/*    */ import com.wurmonline.client.options.Options;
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
/*    */ public class SelectBarXml
/*    */ {
/* 17 */   private static final Logger logger = Logger.getLogger(SelectBarXml.class.getName());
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
/*    */   public static Map<Short, SelectBarButtonProperty> load() {
/* 29 */     XmlNode rootNode = null;
/*    */     
/*    */     try {
/* 32 */       InputStream input = WurmClientBase.getResourceManager().getResourceAsStream("selectbar.xml");
/* 33 */       rootNode = XmlParser.parse(input);
/*    */     }
/* 35 */     catch (Exception e) {
/*    */       
/* 37 */       if (Options.USE_DEV_DEBUG)
/*    */       {
/* 39 */         logger.log(Level.WARNING, "Could not parse selectbar xml");
/*    */       }
/*    */     } 
/*    */     
/* 43 */     if (rootNode != null)
/*    */     {
/* 45 */       return loadFromRootNode(rootNode);
/*    */     }
/*    */     
/* 48 */     return new HashMap<>();
/*    */   }
/*    */ 
/*    */   
/*    */   private static Map<Short, SelectBarButtonProperty> loadFromRootNode(XmlNode rootNode) {
/* 53 */     Map<Short, SelectBarButtonProperty> result = new HashMap<>();
/*    */     
/* 55 */     List<XmlNode> actionButtons = rootNode.getChildren();
/*    */     
/* 57 */     for (XmlNode button : actionButtons) {
/*    */       
/* 59 */       List<XmlNode> propertyList = button.getChildren();
/*    */       
/* 61 */       SelectBarButtonProperty selectBarButtonProperty = loadButton(propertyList);
/* 62 */       result.put(Short.valueOf(selectBarButtonProperty.getId()), selectBarButtonProperty);
/*    */     } 
/*    */     
/* 65 */     return result;
/*    */   }
/*    */ 
/*    */   
/*    */   private static SelectBarButtonProperty loadButton(List<XmlNode> propertyList) {
/* 70 */     short id = 0;
/* 71 */     String name = "";
/* 72 */     int x = 0;
/* 73 */     int y = 0;
/*    */     
/* 75 */     for (XmlNode property : propertyList) {
/*    */       
/* 77 */       String buttonPropertyName = property.getName();
/*    */       
/* 79 */       if (buttonPropertyName.equalsIgnoreCase("id")) {
/*    */         
/* 81 */         id = Short.parseShort(property.getText()); continue;
/*    */       } 
/* 83 */       if (buttonPropertyName.equalsIgnoreCase("name")) {
/*    */         
/* 85 */         name = property.getText(); continue;
/*    */       } 
/* 87 */       if (buttonPropertyName.equalsIgnoreCase("x")) {
/*    */         
/* 89 */         x = Integer.parseInt(property.getText()); continue;
/*    */       } 
/* 91 */       if (buttonPropertyName.equalsIgnoreCase("y"))
/*    */       {
/* 93 */         y = Integer.parseInt(property.getText());
/*    */       }
/*    */     } 
/*    */     
/* 97 */     return new SelectBarButtonProperty(id, name, x, y);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\SelectBarXml.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */