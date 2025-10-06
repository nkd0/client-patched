/*     */ package com.wurmonline.client.util;
/*     */ 
/*     */ import java.net.URL;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import javax.xml.parsers.DocumentBuilder;
/*     */ import javax.xml.parsers.DocumentBuilderFactory;
/*     */ import javax.xml.xpath.XPath;
/*     */ import javax.xml.xpath.XPathConstants;
/*     */ import javax.xml.xpath.XPathExpression;
/*     */ import javax.xml.xpath.XPathFactory;
/*     */ import org.w3c.dom.Document;
/*     */ import org.w3c.dom.Element;
/*     */ import org.w3c.dom.NodeList;
/*     */ 
/*     */ 
/*     */ public class WurmXMLStats
/*     */ {
/*  19 */   private String statsFile = "http://jenn001.game.wurmonline.com/battles/stats.xml";
/*  20 */   private long timestamp = 0L;
/*     */   
/*     */   private String wurmTime;
/*     */   private String weather;
/*     */   private String status;
/*  25 */   private List<ServerStatus> servers = new ArrayList<>();
/*     */   private boolean loaded = false;
/*     */   
/*     */   WurmXMLStats(String statsFile) {
/*  29 */     this.statsFile = statsFile;
/*  30 */     fetch();
/*     */   }
/*     */   
/*     */   boolean fetch() {
/*  34 */     this.loaded = false;
/*     */     try {
/*  36 */       DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
/*  37 */       DocumentBuilder db = dbf.newDocumentBuilder();
/*  38 */       Document doc = db.parse((new URL(this.statsFile)).openStream());
/*  39 */       doc.normalize();
/*  40 */       XPathFactory xPathfactory = XPathFactory.newInstance();
/*  41 */       XPath xpath = xPathfactory.newXPath();
/*     */       
/*  43 */       XPathExpression expr = xpath.compile("/statistics/timestamp/text()");
/*  44 */       long tStamp = Long.parseLong((String)expr.evaluate(doc, XPathConstants.STRING));
/*  45 */       if (tStamp == this.timestamp) {
/*  46 */         this.loaded = true;
/*  47 */         return false;
/*     */       } 
/*  49 */       this.timestamp = tStamp;
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  54 */       expr = xpath.compile("/statistics/status/text()");
/*  55 */       this.status = (String)expr.evaluate(doc, XPathConstants.STRING);
/*     */       
/*  57 */       expr = xpath.compile("/statistics/wurmtime/text()");
/*  58 */       this.wurmTime = (String)expr.evaluate(doc, XPathConstants.STRING);
/*     */       
/*  60 */       expr = xpath.compile("/statistics/weather/text()");
/*  61 */       this.weather = (String)expr.evaluate(doc, XPathConstants.STRING);
/*     */       
/*  63 */       expr = xpath.compile("//statistics/servers/server");
/*  64 */       NodeList nodes = (NodeList)expr.evaluate(doc, XPathConstants.NODESET);
/*     */       
/*  66 */       this.servers.clear();
/*  67 */       for (int i = 0; i < nodes.getLength(); i++) {
/*     */         
/*  69 */         Element node = (Element)nodes.item(i);
/*  70 */         this.servers.add(new ServerStatus(node.getAttribute("name"), 
/*  71 */               Integer.parseInt(node.getAttribute("players")), 
/*  72 */               Integer.parseInt(node.getAttribute("maxplayers"))));
/*     */       } 
/*  74 */       this.loaded = true;
/*  75 */     } catch (Exception e) {
/*  76 */       e.printStackTrace();
/*     */     } 
/*  78 */     return this.loaded;
/*     */   }
/*     */   
/*     */   public String getWurmTime() {
/*  82 */     return this.wurmTime;
/*     */   }
/*     */   
/*     */   public String getWeather() {
/*  86 */     return this.weather;
/*     */   }
/*     */   
/*     */   public String getStatus() {
/*  90 */     return this.status;
/*     */   }
/*     */   
/*     */   public String[][] getServerTable() {
/*  94 */     ArrayList<String[]> data = (ArrayList)new ArrayList<>();
/*  95 */     this.servers.forEach(s -> data.add(new String[] { s.getName(), s.getStatus(), String.valueOf(s.getPlayers()) }));
/*  96 */     return data.<String[]>toArray(new String[data.size()][3]);
/*     */   }
/*     */   
/*     */   public boolean isLoaded() {
/* 100 */     return this.loaded;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\clien\\util\WurmXMLStats.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */