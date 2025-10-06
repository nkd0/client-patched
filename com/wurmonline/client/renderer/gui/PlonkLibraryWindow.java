/*     */ package com.wurmonline.client.renderer.gui;
/*     */ import com.wurmonline.client.WurmClientBase;
/*     */ import com.wurmonline.client.bml.XMLParser;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.shared.xml.XmlNode;
/*     */ import com.wurmonline.shared.xml.XmlParser;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.LinkedHashMap;
/*     */ import java.util.List;
/*     */ import java.util.Locale;
/*     */ import java.util.Map;
/*     */ import java.util.logging.Logger;
/*     */ import org.w3c.dom.Document;
/*     */ import org.w3c.dom.NamedNodeMap;
/*     */ import org.w3c.dom.Node;
/*     */ import org.w3c.dom.NodeList;
/*     */ import org.xml.sax.SAXException;
/*     */ 
/*     */ public class PlonkLibraryWindow extends WWindow implements InputFieldListener {
/*     */   private static final String TITLE = "Book of Wisdom";
/*     */   private static final String SEARCH_TEXT = "Search here";
/*  26 */   private static Logger logger = Logger.getLogger(PlonkLibraryWindow.class.getName());
/*     */   
/*     */   private static final int DEFAULT_WINDOW_WIDTH = 400;
/*     */   
/*     */   private static final int DEFAULT_WINDOW_HEIGHT = 300;
/*     */   
/*     */   private static final int INITIAL_WIDTH = 320;
/*     */   
/*     */   private static final int INITIAL_HEIGHT = 270;
/*     */   
/*     */   private final Map<Short, PlonkLibraryItem> plonkLibraryItems;
/*     */   
/*     */   private final WurmArrayPanel<FlexComponent> displayedCategoryList;
/*  39 */   private final LinkedHashMap<PlonkLibraryCategory, List<PlonkLibraryItem>> categories = new LinkedHashMap<>();
/*     */   
/*  41 */   private final Map<String, String> texts = new HashMap<>();
/*     */   private final WurmInputField searchField;
/*  43 */   private final XMLParser bmlParser = new XMLParser();
/*     */   
/*     */   private boolean removeTextOnClick = true;
/*     */ 
/*     */   
/*     */   public PlonkLibraryWindow() {
/*  49 */     super("BookOfWisdom");
/*  50 */     setTitle("Book of Wisdom");
/*     */     
/*  52 */     this.plonkLibraryItems = new HashMap<>();
/*  53 */     this.displayedCategoryList = new WurmArrayPanel<>(0);
/*  54 */     WurmScrollPanel scroll = new WurmScrollPanel(this.displayedCategoryList);
/*  55 */     scroll.setSize(this.width, this.height);
/*  56 */     scroll.stickyBottom = false;
/*     */     
/*  58 */     this.searchField = new WurmInputField("Search", this);
/*  59 */     WurmArrayPanel<FlexComponent> searchArray = new WurmArrayPanel<>(1);
/*  60 */     WButton searchButton = new WButton("Search", new ClickButtonListener(this.searchField)
/*     */         {
/*     */ 
/*     */           
/*     */           public void buttonClicked(WButton button)
/*     */           {
/*  66 */             PlonkLibraryWindow.this.filterText(PlonkLibraryWindow.this.searchField.getText());
/*     */           }
/*     */         });
/*     */     
/*  70 */     WButton clearButton = new WButton("Clear", new ClickButtonListener(this.searchField)
/*     */         {
/*     */ 
/*     */           
/*     */           public void buttonClicked(WButton button)
/*     */           {
/*  76 */             PlonkLibraryWindow.this.showAll();
/*  77 */             PlonkLibraryWindow.this.removeTextOnClick = true;
/*  78 */             this.aSearchField.setTextMoveToEnd("Search here");
/*     */           }
/*     */         });
/*  81 */     searchArray.addComponents(new FlexComponent[] { this.searchField, searchButton, clearButton });
/*     */     
/*  83 */     WurmBorderPanel mainPanel = new WurmBorderPanel("Book of Wisdom");
/*  84 */     mainPanel.setComponent(scroll, 4);
/*  85 */     mainPanel.setComponent(searchArray, 2);
/*     */     
/*  87 */     setInitialSize(320, 270, false);
/*  88 */     setComponent(mainPanel);
/*     */     
/*  90 */     this.searchField.setInitialSize(mainPanel.width - searchButton.width - clearButton.width, searchButton.height, false);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void renderComponent(Queue queue, float alpha) {
/*  96 */     super.renderComponent(queue, alpha);
/*  97 */     if (this.searchField.hasKbFocus)
/*     */     {
/*  99 */       if (this.removeTextOnClick) {
/*     */         
/* 101 */         this.removeTextOnClick = false;
/* 102 */         this.searchField.setTextAndSelect("");
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void load() {
/* 112 */     XmlNode rootNode = null;
/*     */     
/*     */     try {
/* 115 */       InputStream input = WurmClientBase.getResourceManager().getResourceAsStream("plonk.xml");
/* 116 */       rootNode = XmlParser.parse(input);
/*     */     }
/* 118 */     catch (IOException e) {
/*     */       
/* 120 */       if (Options.USE_DEV_DEBUG)
/*     */       {
/* 122 */         logger.warning("IOException while attempting to parse plonk.xml");
/*     */       }
/*     */     }
/* 125 */     catch (SAXException e) {
/*     */       
/* 127 */       if (Options.USE_DEV_DEBUG)
/*     */       {
/* 129 */         logger.warning("SAXException while attempting to parse plonk.xml");
/*     */       }
/*     */     } 
/*     */     
/* 133 */     if (rootNode != null) {
/*     */       
/* 135 */       List<XmlNode> categoriesNode = rootNode.getChildren();
/* 136 */       for (XmlNode categoryNode : categoriesNode) {
/*     */         
/* 138 */         String categoryName = categoryNode.getName();
/*     */         
/* 140 */         XmlNode nameNode = categoryNode.getFirst("name");
/* 141 */         if (nameNode != null)
/*     */         {
/* 143 */           categoryName = nameNode.getText();
/*     */         }
/*     */         
/* 146 */         PlonkLibraryCategory category = new PlonkLibraryCategory(categoryName);
/* 147 */         this.displayedCategoryList.addComponent(category);
/* 148 */         ArrayList<PlonkLibraryItem> children = new ArrayList<>();
/* 149 */         this.categories.put(category, children);
/*     */         
/* 151 */         List<XmlNode> items = categoryNode.getChildren();
/*     */         
/* 153 */         for (XmlNode itemNode : items) {
/*     */ 
/*     */           
/* 156 */           if (itemNode.getName().equals("name")) {
/*     */             continue;
/*     */           }
/*     */ 
/*     */           
/* 161 */           PlonkLibraryItem item = buildPlonkLibraryItem(itemNode.getChildren());
/*     */           
/* 163 */           if (item.hasPlonkId())
/*     */           {
/* 165 */             this.plonkLibraryItems.put(Short.valueOf(item.getPlonkId()), item);
/*     */           }
/*     */           
/* 168 */           category.addItem(item);
/* 169 */           children.add(item);
/* 170 */           this.texts.put(item.getMappings(), extractText(item));
/*     */         } 
/*     */         
/* 173 */         category.sortList();
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private String extractText(PlonkLibraryItem item) {
/* 185 */     String mappings = item.getMappings();
/* 186 */     StringBuilder textbuilder = new StringBuilder();
/* 187 */     if (mappings != null) {
/*     */       
/* 189 */       String bmlString = WurmClientBase.getResourceManager().getResourceAsString(mappings);
/* 190 */       Document document = this.bmlParser.parseBMLString(bmlString);
/* 191 */       extractText(document, textbuilder);
/*     */     } 
/* 193 */     return textbuilder.toString();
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
/*     */   private void extractText(Node node, StringBuilder text) {
/* 206 */     NamedNodeMap attributes = node.getAttributes();
/* 207 */     if (attributes != null) {
/* 208 */       Node textNode = attributes.getNamedItem("text");
/* 209 */       if (textNode != null) {
/* 210 */         String filteredText = textNode.getNodeValue();
/* 211 */         if (filteredText != null) {
/* 212 */           filteredText = filteredText.replaceAll("'", "").replaceAll("[^\\p{Alnum}]+", " ").toLowerCase(Locale.ENGLISH);
/* 213 */           text.append(" ").append(filteredText);
/*     */         } 
/* 215 */         extractText(textNode, text);
/*     */       } 
/*     */     } 
/*     */     
/* 219 */     NodeList nodes = node.getChildNodes();
/* 220 */     for (int i = 0; i < nodes.getLength(); i++) {
/*     */       
/* 222 */       if (nodes.item(i) != null)
/*     */       {
/* 224 */         extractText(nodes.item(i), text);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private PlonkLibraryItem buildPlonkLibraryItem(List<XmlNode> values) {
/* 235 */     String itemName = "";
/* 236 */     Short id = Short.valueOf((short)0);
/* 237 */     String mapping = "";
/* 238 */     String icon1 = "";
/* 239 */     String icon2 = "";
/* 240 */     String buttonIcon = "";
/* 241 */     boolean showNow = false;
/* 242 */     int windowWidth = 400;
/* 243 */     int windowHeight = 300;
/*     */     
/* 245 */     for (XmlNode value : values) {
/*     */       
/* 247 */       String xmlName = value.getName();
/* 248 */       if (xmlName.equals("id")) {
/*     */         
/* 250 */         String t = value.getText();
/*     */         
/*     */         try {
/* 253 */           id = Short.valueOf(t);
/*     */         }
/* 255 */         catch (NumberFormatException e) {
/*     */           
/* 257 */           if (Options.logExtraErrors.value())
/*     */           {
/* 259 */             logger.warning("Unable to parse plonk id " + t); } 
/*     */         } 
/*     */         continue;
/*     */       } 
/* 263 */       if (xmlName.equals("title")) {
/*     */         
/* 265 */         itemName = value.getText(); continue;
/*     */       } 
/* 267 */       if (xmlName.equals("mapping")) {
/*     */         
/* 269 */         mapping = value.getText(); continue;
/*     */       } 
/* 271 */       if (xmlName.equals("icon1")) {
/*     */         
/* 273 */         icon1 = value.getText(); continue;
/*     */       } 
/* 275 */       if (xmlName.equals("icon2")) {
/*     */         
/* 277 */         icon2 = value.getText(); continue;
/*     */       } 
/* 279 */       if (xmlName.equals("buttonIcon")) {
/*     */         
/* 281 */         buttonIcon = value.getText(); continue;
/*     */       } 
/* 283 */       if (xmlName.equals("showNow")) {
/*     */         
/* 285 */         showNow = Boolean.parseBoolean(value.getText()); continue;
/*     */       } 
/* 287 */       if (xmlName.equals("windowWidth")) {
/*     */         
/* 289 */         windowWidth = Integer.parseInt(value.getText()); continue;
/*     */       } 
/* 291 */       if (xmlName.equals("windowHeight"))
/*     */       {
/* 293 */         windowHeight = Integer.parseInt(value.getText());
/*     */       }
/*     */     } 
/* 296 */     if (id == null)
/*     */     {
/* 298 */       return new PlonkLibraryItem(itemName, mapping, icon1, icon2, buttonIcon, showNow, windowWidth, windowHeight);
/*     */     }
/* 300 */     return new PlonkLibraryItem(id.shortValue(), itemName, mapping, icon1, icon2, buttonIcon, showNow, windowWidth, windowHeight);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void filterText(String input) {
/* 311 */     String filter = input.toLowerCase(Locale.ENGLISH);
/* 312 */     String[] words = filter.split(" ");
/* 313 */     this.displayedCategoryList.removeAllComponents();
/* 314 */     for (PlonkLibraryCategory category : this.categories.keySet()) {
/*     */       
/* 316 */       category.removeAllItems();
/* 317 */       boolean containsAtLeastOne = false;
/* 318 */       for (PlonkLibraryItem item : this.categories.get(category)) {
/*     */         
/* 320 */         if (item.getTitle().toLowerCase(Locale.ENGLISH).contains(filter)) {
/*     */           
/* 322 */           category.addItem(item);
/* 323 */           containsAtLeastOne = true; continue;
/*     */         } 
/* 325 */         if (item.getMappings() != null && this.texts.containsKey(item.getMappings())) {
/*     */           
/* 327 */           String searchText = this.texts.get(item.getMappings());
/* 328 */           int wordsContained = 0; String[] arrayOfString; int i; byte b;
/* 329 */           for (arrayOfString = words, i = arrayOfString.length, b = 0; b < i; ) { String word = arrayOfString[b];
/*     */             
/* 331 */             if (searchText.contains(word)) {
/*     */               
/* 333 */               wordsContained++;
/*     */ 
/*     */               
/*     */               b++;
/*     */             }  }
/*     */ 
/*     */           
/* 340 */           if (wordsContained == words.length) {
/*     */             
/* 342 */             category.addItem(item);
/* 343 */             containsAtLeastOne = true;
/*     */           } 
/*     */         } 
/*     */       } 
/* 347 */       if (containsAtLeastOne) {
/*     */         
/* 349 */         this.displayedCategoryList.addComponent(category);
/* 350 */         category.sortList();
/* 351 */         category.layout();
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private void showAll() {
/* 357 */     this.displayedCategoryList.removeAllComponents();
/* 358 */     for (PlonkLibraryCategory category : this.categories.keySet()) {
/*     */       
/* 360 */       category.removeAllItems();
/* 361 */       for (PlonkLibraryItem item : this.categories.get(category))
/*     */       {
/* 363 */         category.addItem(item);
/*     */       }
/* 365 */       this.displayedCategoryList.addComponent(category);
/* 366 */       category.sortList();
/* 367 */       category.layout();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void closePressed() {
/* 374 */     hud.removeDynamicComponent(this);
/*     */   }
/*     */ 
/*     */   
/*     */   public PlonkLibraryItem getPlonkLibraryItem(short id) {
/* 379 */     return this.plonkLibraryItems.get(Short.valueOf(id));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   boolean hasInputField() {
/* 385 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   WurmInputField getInputField() {
/* 390 */     return this.searchField;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void gameTick() {
/* 397 */     this.searchField.gameTick();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void handleInput(String input) {
/* 403 */     filterText(input);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void handleInputChanged(WurmInputField field, String input) {
/* 409 */     filterText(input);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void handleEscape(WurmInputField field) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private abstract class ClickButtonListener
/*     */     implements ButtonListener
/*     */   {
/*     */     protected WurmInputField aSearchField;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     protected ClickButtonListener(WurmInputField searchField) {
/* 433 */       this.aSearchField = searchField;
/*     */     }
/*     */     
/*     */     public final void buttonPressed(WButton button) {}
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\PlonkLibraryWindow.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */