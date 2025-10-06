/*     */ package com.wurmonline.client.bml;
/*     */ 
/*     */ import java.io.IOException;
/*     */ import java.util.StringTokenizer;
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
/*     */ public final class BParser
/*     */ {
/*     */   private static final String BML_SPECIAL_CHARACTERS = "{}=;\"'";
/*     */   private static final String BML_SPECIAL_CHARACTERS_WITHOUT_SINGLE_QUOTE = "{}=;\"";
/*     */   private static final String EMPTY_STRING = "";
/*     */   private static final String SINGLE_QUOTE = "'";
/*     */   private static final String DOUBLE_QUOTE = "\"";
/*     */   private static final String SEMI_COLON = ";";
/*     */   private static final String EQUALS_SIGN = "=";
/*     */   private static final String CLOSE_BRACKET = "}";
/*     */   private static final String OPEN_BRACKET = "{";
/*     */   
/*     */   public static BNode parse(String input) throws IOException {
/*  60 */     StringTokenizer st = new StringTokenizer(input, "{}=;\"'", true);
/*     */     
/*  62 */     BNode rootNode = new BNode("root");
/*     */     
/*  64 */     while (st.hasMoreTokens())
/*     */     {
/*  66 */       parseField(rootNode, st);
/*     */     }
/*  68 */     return rootNode;
/*     */   }
/*     */ 
/*     */   
/*     */   private static boolean parseField(BNode currentNode, StringTokenizer st) throws IOException {
/*  73 */     String identifier = null;
/*     */ 
/*     */     
/*     */     while (true) {
/*  77 */       if (!st.hasMoreElements()) {
/*     */         
/*  79 */         if (identifier != null && identifier.trim().length() > 0) {
/*     */           
/*  81 */           currentNode.addNode(new BNode(identifier.trim()));
/*  82 */           identifier = null;
/*     */         } 
/*  84 */         return true;
/*     */       } 
/*     */       
/*  87 */       String token = st.nextToken("{}=;\"'");
/*  88 */       if (token.equals("{")) {
/*     */         
/*  90 */         if (identifier == null) identifier = ""; 
/*  91 */         currentNode.addNode(parseNode(identifier.trim(), st));
/*  92 */         identifier = null; continue;
/*     */       } 
/*  94 */       if (token.equals("}")) {
/*     */         
/*  96 */         if (identifier != null && identifier.trim().length() > 0) {
/*     */           
/*  98 */           currentNode.addNode(new BNode(identifier.trim()));
/*  99 */           identifier = null;
/*     */         } 
/* 101 */         return true;
/*     */       } 
/* 103 */       if (token.equals("=")) {
/*     */         
/* 105 */         if (identifier != null) {
/* 106 */           parseAttribute(currentNode, identifier.trim(), st);
/*     */         } else {
/* 108 */           throw new IOException("Attributes require an identifier.");
/* 109 */         }  identifier = null; continue;
/*     */       } 
/* 111 */       if (token.equals(";")) {
/*     */         
/* 113 */         if (identifier != null && identifier.trim().length() > 0) {
/*     */           
/* 115 */           currentNode.addNode(new BNode(identifier.trim()));
/* 116 */           identifier = null;
/*     */         } 
/* 118 */         return false;
/*     */       } 
/* 120 */       if (token.equals("\"")) {
/*     */         
/* 122 */         st.nextToken("\"");
/* 123 */         st.nextToken("{}=;\""); continue;
/*     */       } 
/* 125 */       if (token.equals("'")) {
/*     */         
/* 127 */         st.nextToken("'");
/* 128 */         st.nextToken("{}=;\"");
/*     */         
/*     */         continue;
/*     */       } 
/* 132 */       identifier = token;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static void parseAttribute(BNode currentNode, String identifier, StringTokenizer st) throws IOException {
/*     */     String token;
/*     */     while (true) {
/* 142 */       token = st.nextToken("{}=;\"'");
/* 143 */       if (token.trim().length() == 0)
/*     */         continue; 
/*     */       break;
/*     */     } 
/* 147 */     if (token.equals("\"")) {
/*     */       
/* 149 */       String stringConstant = st.nextToken("\"");
/* 150 */       if (stringConstant.equals("\"")) {
/*     */         
/* 152 */         currentNode.setAttribute(identifier, "");
/*     */       }
/*     */       else {
/*     */         
/* 156 */         st.nextToken("{}=;\"");
/* 157 */         currentNode.setAttribute(identifier, stringConstant);
/*     */       } 
/*     */       return;
/*     */     } 
/* 161 */     if (token.equals("'")) {
/*     */       
/* 163 */       String stringConstant = st.nextToken("'");
/* 164 */       if (stringConstant.equals("'")) {
/*     */         
/* 166 */         currentNode.setAttribute(identifier, "");
/*     */       }
/*     */       else {
/*     */         
/* 170 */         st.nextToken("{}=;\"");
/* 171 */         currentNode.setAttribute(identifier, stringConstant);
/*     */       } 
/*     */       
/*     */       return;
/*     */     } 
/*     */     
/* 177 */     throw new IOException("Attributes have to be string constants!");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static BNode parseNode(String type, StringTokenizer st) throws IOException {
/* 184 */     BNode currentNode = new BNode(type);
/* 185 */     while (!parseField(currentNode, st));
/*     */ 
/*     */ 
/*     */     
/* 189 */     return currentNode;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\bml\BParser.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */