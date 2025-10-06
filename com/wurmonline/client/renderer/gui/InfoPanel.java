/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.gui.text.TextFont;
/*     */ import com.wurmonline.client.util.Computer;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.regex.Matcher;
/*     */ import java.util.regex.Pattern;
/*     */ import javax.xml.parsers.DocumentBuilderFactory;
/*     */ import org.w3c.dom.Document;
/*     */ import org.w3c.dom.NodeList;
/*     */ 
/*     */ 
/*     */ 
/*     */ final class InfoPanel
/*     */   extends WWindow
/*     */   implements Runnable, ButtonListener
/*     */ {
/*     */   private static final String URL_PREFIX = "https://www.wurmpedia.com/index.php?title=Special:Export/";
/*  21 */   private final WurmTextPanel textPanel = new WurmTextPanel(true);
/*     */   
/*     */   private final WurmHeader header;
/*     */   
/*  25 */   private final List<String> linesToAdd = new ArrayList<>();
/*     */   
/*     */   private String subject;
/*     */   
/*  29 */   private static final Pattern WIKI_HEADING = Pattern.compile("==+(.*?)\\s*==+");
/*     */   
/*  31 */   private static final Pattern WIKI_CATEGORY = Pattern.compile("\\[\\[Category:.*?\\]\\]", 2);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  37 */   private static final Pattern WIKI_LINK = Pattern.compile("\\[\\[(?:[^\\]\\|]*\\|)?(\\s*[^\\]]+)\\]\\]");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  44 */   private static final Pattern WIKI_REDIRECT = Pattern.compile("^\\s*#redirect\\s*\\[\\[([^\\]\\|]+)", 2);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   InfoPanel(String aSubject) {
/*  53 */     super("Info panel - " + aSubject);
/*     */     
/*  55 */     this.textPanel.newLineInset = "";
/*  56 */     this.subject = aSubject;
/*  57 */     this.textPanel.maxLines = 800;
/*  58 */     this.textPanel.text = TextFont.getText();
/*     */     
/*  60 */     WurmArrayPanel<FlexComponent> arrayPanel = new WurmArrayPanel<>(0, 16, 16);
/*  61 */     this.header = new WurmHeader(aSubject);
/*  62 */     arrayPanel.addComponent(this.header);
/*  63 */     arrayPanel.addComponent(this.textPanel);
/*     */     
/*  65 */     WurmBorderPanel borderPanel = new WurmBorderPanel("Info edit panel");
/*  66 */     borderPanel.setComponent(new WButton("Edit this description", this), 3);
/*  67 */     borderPanel.setComponent(new WurmPanel(false), 4);
/*  68 */     borderPanel.setSize(16, 16);
/*     */     
/*  70 */     WurmBorderPanel borderPanel2 = new WurmBorderPanel("Info edit panel 2");
/*  71 */     borderPanel2.setComponent(new WurmPanel(4, 4, false), 3);
/*  72 */     borderPanel2.setComponent(borderPanel, 4);
/*  73 */     borderPanel2.setSize(16, 16);
/*  74 */     arrayPanel.addComponent(borderPanel);
/*     */     
/*  76 */     WurmScrollPanel textListScrollPanel = new WurmScrollPanel(arrayPanel, false, true);
/*  77 */     textListScrollPanel.setColor(this.r, this.g, this.b);
/*     */     
/*  79 */     textListScrollPanel.stickyBottom = true;
/*     */     
/*  81 */     setComponent(textListScrollPanel);
/*  82 */     setTitle("What is " + aSubject + "? [loading...]");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void renderComponent(Queue queue, float alpha) {
/*  89 */     synchronized (this.linesToAdd) {
/*     */       
/*  91 */       for (int i = 0; i < this.linesToAdd.size(); i++)
/*     */       {
/*  93 */         this.textPanel.addLine(this.linesToAdd.get(i));
/*     */       }
/*  95 */       this.linesToAdd.clear();
/*     */     } 
/*  97 */     super.renderComponent(queue, alpha);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void closePressed() {
/* 103 */     hud.removeComponent(this);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void run() {
/* 109 */     displayHelp(true);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void displayHelp(boolean allowRedirect) {
/* 120 */     String url = "https://www.wurmpedia.com/index.php?title=Special:Export/" + this.subject.replace(" ", "_");
/*     */     
/*     */     try {
/* 123 */       Document document = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(url);
/* 124 */       NodeList nodeList = document.getElementsByTagName("text");
/* 125 */       if (nodeList.getLength() == 0)
/*     */       {
/*     */         
/* 128 */         setTitle("What is " + this.subject + "? [no documentation]");
/* 129 */         addLine("There's no documentation for this feature yet.");
/* 130 */         addLine("");
/* 131 */         addLine("You can help out by adding a description yourself by clicking the edit button.");
/*     */       
/*     */       }
/*     */       else
/*     */       {
/* 136 */         String str = nodeList.item(0).getTextContent();
/*     */ 
/*     */         
/* 139 */         if (allowRedirect) {
/*     */           
/* 141 */           Matcher m = WIKI_REDIRECT.matcher(str);
/* 142 */           if (m.find()) {
/*     */             
/* 144 */             this.subject = m.group(1).trim();
/* 145 */             this.header.setLabel(this.subject);
/* 146 */             setTitle("Loading redirect...");
/* 147 */             displayHelp(false);
/*     */             
/*     */             return;
/*     */           } 
/*     */         } 
/* 152 */         setTitle("What is " + this.subject + "?");
/*     */         
/* 154 */         str = WIKI_CATEGORY.matcher(str).replaceAll("");
/* 155 */         str = WIKI_LINK.matcher(str).replaceAll("$1");
/* 156 */         str = WIKI_HEADING.matcher(str).replaceAll("$1");
/*     */         
/* 158 */         String[] lines = str.split("<br>|\\n");
/* 159 */         for (String line : lines) {
/* 160 */           addLine(line.trim());
/*     */         }
/*     */       }
/*     */     
/*     */     }
/* 165 */     catch (Exception e) {
/*     */       
/* 167 */       setTitle("What is " + this.subject + "? [error]");
/* 168 */       addLine("Failed to open " + url);
/* 169 */       addLine(e.toString());
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void addLine(String line) {
/* 175 */     synchronized (this.linesToAdd) {
/*     */       
/* 177 */       this.linesToAdd.add(line);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void buttonPressed(WButton button) {}
/*     */ 
/*     */ 
/*     */   
/*     */   public void buttonClicked(WButton button) {
/* 189 */     String urlToEdit = "http://wurmpedia.com/index.php?title=" + this.subject + "&action=edit";
/* 190 */     Computer.openURL(urlToEdit);
/*     */   }
/*     */ 
/*     */   
/*     */   public void startThread() {
/* 195 */     Thread t = new Thread(this, "InfoPanel loading thread");
/* 196 */     t.setDaemon(true);
/* 197 */     t.start();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\InfoPanel.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */