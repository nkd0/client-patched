/*     */ package com.wurmonline.client.bml;
/*     */ 
/*     */ import com.sun.org.apache.xml.internal.serialize.XMLSerializer;
/*     */ import com.wurmonline.client.GameCrashedException;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import java.io.IOException;
/*     */ import java.io.StringReader;
/*     */ import java.io.StringWriter;
/*     */ import java.util.NoSuchElementException;
/*     */ import java.util.StringTokenizer;
/*     */ import javax.xml.parsers.DocumentBuilder;
/*     */ import javax.xml.parsers.DocumentBuilderFactory;
/*     */ import javax.xml.parsers.ParserConfigurationException;
/*     */ import org.w3c.dom.DOMException;
/*     */ import org.w3c.dom.Document;
/*     */ import org.w3c.dom.Element;
/*     */ import org.w3c.dom.Node;
/*     */ import org.xml.sax.InputSource;
/*     */ import org.xml.sax.SAXException;
/*     */ 
/*     */ 
/*     */ public class XMLParser
/*     */ {
/*     */   private static final boolean DEBUG_BML = false;
/*     */   private final DocumentBuilder builder;
/*     */   private static final String BML_SPECIAL_CHARACTERS = "{}=;\"'";
/*     */   private static final String BML_SPECIAL_CHARACTERS_WITHOUT_SINGLE_QUOTE = "{}=;\"";
/*     */   private static final String SINGLE_QUOTE = "'";
/*     */   
/*     */   public XMLParser() {
/*  31 */     DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
/*     */     
/*     */     try {
/*  34 */       this.builder = factory.newDocumentBuilder();
/*     */     }
/*  36 */     catch (ParserConfigurationException e) {
/*     */       
/*  38 */       throw GameCrashedException.forCrash("Could not create XML parser", e);
/*     */     } 
/*     */   }
/*     */   private static final String DOUBLE_QUOTE = "\""; private static final String SEMI_COLON = ";"; private static final String EQUALS_SIGN = "="; private static final String CLOSE_BRACKET = "}"; private static final String OPEN_BRACKET = "{";
/*     */   
/*     */   private Document createErrorDocument() {
/*  44 */     Document document = this.builder.newDocument();
/*     */     
/*  46 */     Element rootNode = document.createElement("text");
/*  47 */     rootNode.setAttribute("text", "<Error while parsing markup>");
/*  48 */     document.appendChild(rootNode);
/*     */     
/*  50 */     return document;
/*     */   }
/*     */ 
/*     */   
/*     */   private String serializeDocument(Document document) {
/*  55 */     XMLSerializer ser = new XMLSerializer();
/*  56 */     StringWriter sw = new StringWriter();
/*  57 */     ser.setOutputCharStream(sw);
/*     */     
/*     */     try {
/*  60 */       ser.serialize(document);
/*     */     }
/*  62 */     catch (IOException e) {
/*     */       
/*  64 */       e.printStackTrace();
/*     */     } 
/*  66 */     return sw.toString();
/*     */   }
/*     */   
/*     */   public Document parseString(String xmlSource) {
/*     */     Document document;
/*  71 */     StringReader sr = new StringReader(xmlSource);
/*  72 */     InputSource is = new InputSource(sr);
/*     */ 
/*     */     
/*     */     try {
/*  76 */       document = this.builder.parse(is);
/*     */     }
/*  78 */     catch (SAXException e) {
/*     */       
/*  80 */       System.out.println("SAX error while parsing markup.");
/*  81 */       e.printStackTrace();
/*  82 */       document = createErrorDocument();
/*     */     }
/*  84 */     catch (IOException e) {
/*     */       
/*  86 */       System.out.println("IO error while parsing markup.");
/*  87 */       e.printStackTrace();
/*  88 */       document = createErrorDocument();
/*     */     } 
/*     */     
/*  91 */     return document;
/*     */   }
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Document parseBMLString(String bmlSource) {
/* 120 */     StringTokenizer st = new StringTokenizer(bmlSource, "{}=;\"'", true);
/*     */     
/* 122 */     Document document = this.builder.newDocument();
/*     */ 
/*     */     
/*     */     try {
/* 126 */       parseBML(document, st);
/* 127 */       if (Options.USE_DEV_DEBUG);
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 132 */       return document;
/*     */     }
/* 134 */     catch (DOMException e) {
/*     */       
/* 136 */       System.out.println("Error parsing BML");
/* 137 */       e.printStackTrace();
/*     */     }
/* 139 */     catch (NoSuchElementException e) {
/*     */       
/* 141 */       System.out.println("Error parsing BML");
/* 142 */       e.printStackTrace();
/*     */     } 
/*     */     
/* 145 */     if (Options.USE_DEV_DEBUG) {
/*     */       
/* 147 */       System.out.println("BML was <" + bmlSource + ">");
/* 148 */       System.out.println(serializeDocument(document));
/*     */     } 
/* 150 */     return createErrorDocument();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void parseBML(Document document, StringTokenizer st) throws DOMException {
/* 156 */     Node currentNode = document;
/* 157 */     String currentToken = null;
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/*     */       while (true) {
/* 163 */         if (!st.hasMoreElements()) {
/*     */           
/* 165 */           if (currentNode != document)
/*     */           {
/* 167 */             System.out.println("PARSER WARNING: Parsing ended inside tree.");
/*     */           }
/*     */           
/*     */           return;
/*     */         } 
/* 172 */         String token = currentToken = st.nextToken("{}=;\"'").trim();
/* 173 */         if (token.length() == 0) {
/*     */           continue;
/*     */         }
/*     */ 
/*     */         
/* 178 */         if (token.equals("{")) {
/*     */           
/* 180 */           System.out.println("PARSER WARNING: Misplaced open brace"); continue;
/*     */         } 
/* 182 */         if (token.equals("}")) {
/*     */           
/* 184 */           currentNode = currentNode.getParentNode();
/* 185 */           if (currentNode == null)
/*     */           {
/* 187 */             throw new DOMException((short)0, "Closed element that didn't exist"); } 
/*     */           continue;
/*     */         } 
/* 190 */         if (token.equals("=")) {
/*     */           
/* 192 */           System.out.println("PARSER WARNING: Misplaced equals sign"); continue;
/*     */         } 
/* 194 */         if (token.equals(";")) {
/*     */           continue;
/*     */         }
/*     */         
/* 198 */         if (token.equals("\"")) {
/*     */           
/* 200 */           System.out.println("PARSER WARNING: Misplaced double quote");
/* 201 */           st.nextToken("\"");
/* 202 */           st.nextToken("{}=;\""); continue;
/*     */         } 
/* 204 */         if (token.equals("'")) {
/*     */           
/* 206 */           System.out.println("PARSER WARNING: Misplaced single quote");
/* 207 */           st.nextToken("'");
/* 208 */           st.nextToken("{}=;\"");
/*     */           
/*     */           continue;
/*     */         } 
/* 212 */         String separatorToken = st.nextToken();
/*     */         
/* 214 */         if (separatorToken.equals("{") || separatorToken.equals(";")) {
/*     */           
/* 216 */           Element newNode = document.createElement(token);
/* 217 */           currentNode.appendChild(newNode);
/*     */           
/* 219 */           if (!separatorToken.equals(";"))
/*     */           {
/* 221 */             currentNode = newNode;
/*     */           }
/*     */           
/* 224 */           if (Options.USE_DEV_DEBUG);
/*     */           
/*     */           continue;
/*     */         } 
/*     */         
/* 229 */         if (separatorToken.equals("=")) {
/*     */           String attributeDelim;
/* 231 */           if (!(currentNode instanceof Element))
/*     */           {
/* 233 */             throw new DOMException((short)0, "Attempt to set attribute on document itself.");
/*     */           }
/*     */           
/* 236 */           Element currentElement = (Element)currentNode;
/*     */ 
/*     */           
/*     */           while (true) {
/* 240 */             attributeDelim = st.nextToken().trim();
/* 241 */             if (attributeDelim.length() == 0) {
/*     */               continue;
/*     */             }
/*     */             break;
/*     */           } 
/* 246 */           if (attributeDelim.equals("\"") || attributeDelim.equals("'")) {
/*     */             
/* 248 */             String attributeValue = st.nextToken(attributeDelim);
/* 249 */             if (attributeValue.equals(attributeDelim))
/*     */             {
/* 251 */               currentElement.setAttribute(token, "");
/*     */             }
/*     */             else
/*     */             {
/* 255 */               currentElement.setAttribute(token, attributeValue);
/*     */               
/* 257 */               st.nextToken();
/*     */             }
/*     */           
/*     */           }
/*     */           else {
/*     */             
/* 263 */             throw new DOMException((short)0, "Attributes have to be string constants!");
/*     */           } 
/*     */ 
/*     */           
/* 267 */           if (Options.USE_DEV_DEBUG);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           continue;
/*     */         } 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 279 */         System.out.println("PARSER WARNING: Invalid character after identifier.");
/*     */       
/*     */       }
/*     */     
/*     */     }
/* 284 */     catch (DOMException e) {
/*     */       
/* 286 */       if (Options.USE_DEV_DEBUG) {
/*     */         
/* 288 */         System.out.println("Current node is " + ((currentNode != null) ? currentNode.getNodeName() : "<null>") + " and current token is " + currentToken);
/*     */         
/* 290 */         System.out.println("Remaining markup <" + st.nextToken("") + ">");
/*     */       } 
/* 292 */       throw e;
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\bml\XMLParser.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */