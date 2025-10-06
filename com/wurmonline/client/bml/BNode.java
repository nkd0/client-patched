/*     */ package com.wurmonline.client.bml;
/*     */ 
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collections;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Map;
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
/*     */ public final class BNode
/*     */ {
/*     */   private final String type;
/*  22 */   private final List<BNode> nodes = new ArrayList<>();
/*     */   
/*  24 */   private final Map<String, String> attributes = new HashMap<>();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   BNode(String aType) {
/*  33 */     this.type = aType;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getType() {
/*  43 */     return this.type;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BNode[] getNodes() {
/*  53 */     return this.nodes.<BNode>toArray(new BNode[this.nodes.size()]);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   List<BNode> getNodesReadOnly() {
/*  64 */     return Collections.unmodifiableList(this.nodes);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void addNode(BNode node) {
/*  73 */     this.nodes.add(node);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void print() {
/*  82 */     print("");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void print(String prefix) {
/*  93 */     if (this.nodes.size() > 0 || this.attributes.size() > 0) {
/*     */       
/*  95 */       System.out.println(prefix + this.type);
/*  96 */       System.out.println(prefix + "{");
/*  97 */       for (Iterator<String> it = this.attributes.keySet().iterator(); it.hasNext(); ) {
/*     */         
/*  99 */         String identifier = it.next();
/* 100 */         System.out.println(prefix + "   " + identifier + "=\"" + (String)this.attributes.get(identifier) + "\";");
/*     */       } 
/* 102 */       for (int i = 0; i < this.nodes.size(); i++) {
/*     */         
/* 104 */         BNode node = this.nodes.get(i);
/* 105 */         node.print(prefix + "   ");
/*     */       } 
/* 107 */       System.out.println(prefix + "}");
/*     */     }
/*     */     else {
/*     */       
/* 111 */       System.out.println(prefix + this.type + ";");
/*     */     } 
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
/*     */   public String getAttribute(String identifier) {
/* 124 */     return this.attributes.get(identifier);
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
/*     */   void setAttribute(String identifier, String value) {
/* 138 */     this.attributes.put(identifier, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   Map<String, String> getAttributesReadOnly() {
/* 149 */     return Collections.unmodifiableMap(this.attributes);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 158 */     return super.toString();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\bml\BNode.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */