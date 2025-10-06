/*      */ package com.wurmonline.client.renderer.gui;
/*      */ 
/*      */ import com.wurmonline.client.options.Options;
/*      */ import com.wurmonline.client.renderer.PickData;
/*      */ import com.wurmonline.client.renderer.gui.text.TextFont;
/*      */ import com.wurmonline.client.resources.textures.Texture;
/*      */ import java.util.ArrayList;
/*      */ import java.util.HashMap;
/*      */ import java.util.LinkedList;
/*      */ import java.util.List;
/*      */ import java.util.Map;
/*      */ import java.util.StringTokenizer;
/*      */ import java.util.logging.Level;
/*      */ import java.util.logging.Logger;
/*      */ import org.w3c.dom.Document;
/*      */ import org.w3c.dom.Element;
/*      */ import org.w3c.dom.Node;
/*      */ import org.w3c.dom.NodeList;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public final class BmlWindowComponent
/*      */   extends WWindow
/*      */   implements ConfirmListener
/*      */ {
/*   33 */   private static final Logger logger = Logger.getLogger(BmlWindowComponent.class.getName());
/*      */   private String defaultButtonId;
/*   35 */   private final Map<String, RadioButtonGroup> radioButtonGroups = new HashMap<>();
/*   36 */   private final Map<String, WurmInputField> inputFields = new HashMap<>();
/*   37 */   private final Map<String, WurmRadioButton> radioButtons = new HashMap<>();
/*   38 */   private final Map<String, WCheckBox> checkBoxes = new HashMap<>();
/*   39 */   private final Map<String, WurmDropDown> dropDownLists = new HashMap<>();
/*   40 */   private final Map<String, WurmTreeList<BMLTreeListItem>> treeLists = new HashMap<>();
/*   41 */   private final Map<String, BMLTreeListItem> treeItems = new HashMap<>();
/*   42 */   private final Map<String, WButton> buttons = new HashMap<>();
/*   43 */   private final Map<String, String> passThroughs = new HashMap<>();
/*   44 */   private String closebuttonId = "";
/*   45 */   private String closebuttonConfirm = "";
/*   46 */   private String closebuttonQuestion = "";
/*      */   
/*      */   private final BmlWindowListener owner;
/*      */   
/*   50 */   private ConfirmWindow confirmWindow = null;
/*   51 */   private WurmComponent confirming = null;
/*   52 */   private String confirmingId = null;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   BmlWindowComponent(String bwtitle, String bml, BmlWindowListener owner) {
/*   61 */     super("BML Window - " + bwtitle);
/*      */     
/*   63 */     this.owner = owner;
/*      */     
/*   65 */     setTitle(bwtitle);
/*      */ 
/*      */     
/*      */     try {
/*   69 */       Document root = hud.xmlParser.parseBMLString(bml);
/*   70 */       setComponent(parseRoot(root));
/*      */     }
/*   72 */     catch (Exception e) {
/*      */       
/*   74 */       WurmTextPanel errorPanel = new WurmTextPanel();
/*   75 */       errorPanel.addLine("<input error>");
/*   76 */       setComponent(errorPanel);
/*   77 */       e.printStackTrace();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   BmlWindowComponent(String bwtitle, Document root, BmlWindowListener owner) {
/*   87 */     super("BML Window - " + bwtitle);
/*      */     
/*   89 */     this.owner = owner;
/*      */     
/*   91 */     setTitle(bwtitle);
/*      */     
/*      */     try {
/*   94 */       setComponent(parseRoot(root));
/*      */     }
/*   96 */     catch (Exception e) {
/*      */       
/*   98 */       WurmTextPanel errorPanel = new WurmTextPanel();
/*   99 */       errorPanel.addLine("<input error>");
/*  100 */       setComponent(errorPanel);
/*  101 */       e.printStackTrace();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void parseBMLUpdate(String bml) {
/*      */     try {
/*  109 */       Document root = hud.xmlParser.parseBMLString(bml);
/*  110 */       parseRoot(root);
/*      */     }
/*  112 */     catch (Exception e) {
/*      */       
/*  114 */       e.printStackTrace();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected FlexComponent parseRoot(Document document) {
/*  597 */     return parse(document.getDocumentElement());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private FlexComponent parse(Element node) {
/*  609 */     FlexComponent comp = parse2(node);
/*  610 */     if (comp != null) {
/*      */       
/*  612 */       if (node.hasAttribute("color")) {
/*      */         
/*  614 */         String color = node.getAttribute("color");
/*  615 */         StringTokenizer st = new StringTokenizer(color, ",");
/*  616 */         float lr = Integer.parseInt(st.nextToken().trim()) / 255.0F;
/*  617 */         float lg = Integer.parseInt(st.nextToken().trim()) / 255.0F;
/*  618 */         float lb = Integer.parseInt(st.nextToken().trim()) / 255.0F;
/*  619 */         comp.setColor(lr, lg, lb);
/*      */       } 
/*      */       
/*  622 */       if (node.hasAttribute("size")) {
/*      */         
/*  624 */         String size = node.getAttribute("size");
/*  625 */         StringTokenizer st = new StringTokenizer(size, ",");
/*  626 */         int lwidth = Integer.parseInt(st.nextToken().trim());
/*  627 */         int lheight = Integer.parseInt(st.nextToken().trim());
/*      */         
/*  629 */         if (comp instanceof WurmImage) {
/*      */           
/*  631 */           comp.setSize(lwidth * Options.fontSizeDefault.value() / Options.fontSizeDefault.defaultValue, lheight);
/*      */         }
/*      */         else {
/*      */           
/*  635 */           comp.width = lwidth * Options.fontSizeDefault.value() / Options.fontSizeDefault.defaultValue;
/*  636 */           comp.height = lheight;
/*  637 */           comp.componentResized();
/*      */         } 
/*      */       } 
/*      */     } 
/*  641 */     return comp;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private FlexComponent parse2(Element node) {
/*  648 */     float lr = 1.0F;
/*  649 */     float lg = 1.0F;
/*  650 */     float lb = 1.0F;
/*      */     
/*  652 */     if (node.hasAttribute("color")) {
/*      */       
/*  654 */       String color = node.getAttribute("color");
/*  655 */       StringTokenizer st = new StringTokenizer(color, ",");
/*  656 */       lr = Integer.parseInt(st.nextToken().trim()) / 255.0F;
/*  657 */       lg = Integer.parseInt(st.nextToken().trim()) / 255.0F;
/*  658 */       lb = Integer.parseInt(st.nextToken().trim()) / 255.0F;
/*      */     } 
/*      */     
/*  661 */     String nodeName = node.getNodeName();
/*      */     
/*  663 */     if ("text".equals(nodeName)) {
/*      */       
/*  665 */       WurmTextPanel panel = new WurmTextPanel(true);
/*  666 */       String hover = node.getAttribute("hover");
/*  667 */       if (hover.length() != 0) {
/*  668 */         panel.setHoverString(hover);
/*      */       }
/*  670 */       panel.newLineInset = "";
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  688 */       addNodeText(node, panel, lr, lg, lb);
/*  689 */       return panel;
/*      */     } 
/*  691 */     if ("header".equals(nodeName))
/*      */     {
/*  693 */       return new WurmHeader(node.getAttribute("text"), lr, lg, lb);
/*      */     }
/*  695 */     if ("label".equals(nodeName)) {
/*      */       
/*  697 */       WurmTextPanel textPanel = new WurmTextPanel();
/*  698 */       String hover = node.getAttribute("hover");
/*  699 */       if (hover.length() != 0) {
/*  700 */         textPanel.setHoverString(hover);
/*      */       }
/*  702 */       addNodeText(node, textPanel, lr, lg, lb);
/*  703 */       return textPanel;
/*      */     } 
/*  705 */     if ("input".equals(nodeName)) {
/*      */       
/*  707 */       final String id = node.getAttribute("id");
/*  708 */       final String onEnter = node.getAttribute("onenter");
/*  709 */       WurmInputField inputField = new WurmInputField("Input for " + id, new InputFieldListener()
/*      */           {
/*      */             
/*      */             public void handleInput(String input)
/*      */             {
/*  714 */               BmlWindowComponent.this.enterPressed(onEnter);
/*      */             }
/*      */ 
/*      */ 
/*      */             
/*      */             public void handleInputChanged(WurmInputField field, String input) {}
/*      */ 
/*      */ 
/*      */             
/*      */             public void handleEscape(WurmInputField field) {
/*  724 */               WurmComponent.hud.handleEscape(field);
/*      */             }
/*      */           });
/*  727 */       if ("false".equals(node.getAttribute("enabled")))
/*  728 */         inputField.enabled = false; 
/*  729 */       if (node.hasAttribute("text"))
/*  730 */         inputField.setTextAndSelect(node.getAttribute("text")); 
/*  731 */       if (node.hasAttribute("maxchars"))
/*  732 */         inputField.maxInput = Integer.parseInt(node.getAttribute("maxchars")); 
/*  733 */       if (node.hasAttribute("maxlines"))
/*  734 */         inputField.setMaxLines(Integer.parseInt(node.getAttribute("maxlines"))); 
/*  735 */       if (node.hasAttribute("color"))
/*  736 */         inputField.setPenColor(lr, lg, lb); 
/*  737 */       if (node.hasAttribute("bgcolor")) {
/*      */         
/*  739 */         String color = node.getAttribute("bgcolor");
/*  740 */         StringTokenizer st = new StringTokenizer(color, ",");
/*  741 */         float bgr = Integer.parseInt(st.nextToken().trim()) / 255.0F;
/*  742 */         float bgg = Integer.parseInt(st.nextToken().trim()) / 255.0F;
/*  743 */         float bgb = Integer.parseInt(st.nextToken().trim()) / 255.0F;
/*  744 */         inputField.setBackgroundColor(bgr, bgg, bgb);
/*      */       } 
/*  746 */       if (node.hasAttribute("bgtexture")) {
/*      */         
/*  748 */         String bgtexture = node.getAttribute("bgtexture");
/*  749 */         inputField.setBackgroundTexture(bgtexture);
/*      */       } 
/*      */       
/*  752 */       inputField.simpleInput = true;
/*  753 */       inputField.prompt = "";
/*      */       
/*  755 */       if (inputField.maxLines == 1 && inputField.maxInput > 0 && inputField.width > fontSize * inputField.maxInput)
/*      */       {
/*      */         
/*  758 */         inputField.width = fontSize * inputField.maxInput;
/*      */       }
/*      */       
/*  761 */       this.inputFields.put(id, inputField);
/*  762 */       return inputField;
/*      */     } 
/*  764 */     if ("passthrough".equals(nodeName)) {
/*      */       
/*  766 */       final String id = node.getAttribute("id");
/*  767 */       String ltext = node.getAttribute("text");
/*  768 */       this.passThroughs.put(id, ltext);
/*      */     } else {
/*  770 */       if ("dropdown".equals(nodeName)) {
/*      */ 
/*      */         
/*  773 */         int defaultValue = node.hasAttribute("default") ? Integer.parseInt(node.getAttribute("default")) : 0;
/*      */         
/*  775 */         String optionsString = node.getAttribute("options");
/*  776 */         StringTokenizer st = new StringTokenizer(optionsString, ",");
/*  777 */         int size = st.countTokens();
/*  778 */         String[] options = new String[size];
/*  779 */         for (int i = 0; i < size; i++)
/*      */         {
/*  781 */           options[i] = st.nextToken().trim();
/*      */         }
/*  783 */         final String id = node.getAttribute("id");
/*  784 */         WurmDropDown dropDown = new WurmDropDown("Dropdown for " + id, defaultValue, options);
/*  785 */         this.dropDownLists.put(id, dropDown);
/*  786 */         return dropDown;
/*      */       } 
/*  788 */       if ("button".equals(nodeName)) {
/*      */         
/*  790 */         final String id = node.getAttribute("id");
/*  791 */         String msg = node.getAttribute("confirm");
/*  792 */         String question = node.getAttribute("question");
/*  793 */         String hover = node.getAttribute("hover");
/*  794 */         WButton button = new WButton(node.getAttribute("text"), new ButtonListener()
/*      */             {
/*      */               public void buttonPressed(WButton aButton) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */               
/*      */               public void buttonClicked(WButton aButton) {
/*  805 */                 BmlWindowComponent.this.buttonClicked(aButton, id);
/*      */               }
/*      */             });
/*      */         
/*  809 */         if (msg.length() != 0)
/*  810 */           button.setConfirmMessage(msg); 
/*  811 */         if (question.length() != 0)
/*  812 */           button.setConfirmQuestion(question); 
/*  813 */         if (hover.length() != 0)
/*  814 */           button.setHoverString(hover); 
/*  815 */         if ("true".equals(node.getAttribute("default")) || this.defaultButtonId == null)
/*  816 */           this.defaultButtonId = id; 
/*  817 */         if ("false".equals(node.getAttribute("enabled"))) {
/*  818 */           button.setEnabled(false);
/*      */         }
/*  820 */         this.buttons.put(id, button);
/*  821 */         return button;
/*      */       } 
/*  823 */       if ("radio".equals(nodeName)) {
/*      */ 
/*      */         
/*  826 */         String group = node.hasAttribute("group") ? node.getAttribute("group") : "";
/*      */         
/*  828 */         RadioButtonGroup radioButtonGroup = this.radioButtonGroups.get(group);
/*  829 */         if (radioButtonGroup == null) {
/*      */           
/*  831 */           radioButtonGroup = new RadioButtonGroup();
/*  832 */           this.radioButtonGroups.put(group, radioButtonGroup);
/*      */         } 
/*      */         
/*  835 */         String ltext = node.getAttribute("text");
/*  836 */         String hover = node.getAttribute("hover");
/*  837 */         boolean hidden = false;
/*  838 */         if ("true".equals(node.getAttribute("hidden")))
/*  839 */           hidden = true; 
/*  840 */         WurmRadioButton radioButton = new WurmRadioButton(ltext, radioButtonGroup, hidden);
/*  841 */         if (hidden || "true".equals(node.getAttribute("selected"))) {
/*  842 */           radioButton.checked = true;
/*      */         }
/*  844 */         if ("false".equals(node.getAttribute("enabled")))
/*  845 */           radioButton.enabled = false; 
/*  846 */         if (hover.length() != 0) {
/*  847 */           radioButton.setHoverString(hover);
/*      */         }
/*  849 */         radioButtonGroup.add(radioButton);
/*  850 */         final String id = node.getAttribute("id");
/*  851 */         radioButton.id = id;
/*  852 */         this.radioButtons.put(id, radioButton);
/*  853 */         return radioButton;
/*      */       } 
/*  855 */       if ("checkbox".equals(nodeName)) {
/*      */         
/*  857 */         String ltext = node.getAttribute("text");
/*  858 */         String msg = node.getAttribute("confirm");
/*  859 */         String question = node.getAttribute("question");
/*  860 */         String unconfirm = node.getAttribute("unconfirm");
/*  861 */         String unquestion = node.getAttribute("unquestion");
/*  862 */         String hover = node.getAttribute("hover");
/*      */         
/*  864 */         WCheckBox checkBox = new WCheckBox(ltext);
/*      */         
/*  866 */         if ("true".equals(node.getAttribute("selected"))) {
/*  867 */           checkBox.checked = true;
/*      */         }
/*  869 */         if ("false".equals(node.getAttribute("enabled"))) {
/*  870 */           checkBox.enabled = false;
/*      */         }
/*  872 */         if (msg.length() != 0 || question.length() != 0 || unconfirm
/*  873 */           .length() != 0 || unquestion.length() != 0)
/*  874 */           checkBox.setConfirm(msg, question, unconfirm, unquestion); 
/*  875 */         if (hover.length() != 0) {
/*  876 */           checkBox.setHoverString(hover);
/*      */         }
/*  878 */         if (node.hasAttribute("color")) {
/*      */           
/*  880 */           String color = node.getAttribute("color");
/*  881 */           StringTokenizer st = new StringTokenizer(color, ",");
/*  882 */           float cr = Integer.parseInt(st.nextToken().trim()) / 255.0F;
/*  883 */           float cg = Integer.parseInt(st.nextToken().trim()) / 255.0F;
/*  884 */           float cb = Integer.parseInt(st.nextToken().trim()) / 255.0F;
/*  885 */           checkBox.setCustomColor(cr, cg, cb);
/*      */         } 
/*      */         
/*  888 */         this.checkBoxes.put(node.getAttribute("id"), checkBox);
/*  889 */         return checkBox;
/*      */       } 
/*  891 */       if ("table".equals(nodeName)) {
/*      */ 
/*      */         
/*  894 */         int cols = Integer.parseInt(node.getAttribute("cols"));
/*      */         
/*  896 */         WurmArrayPanel<FlexComponent> component = new WurmArrayPanel<>(1);
/*      */         
/*  898 */         Element[] children = getElementChildren(node);
/*  899 */         for (int i = 0; i < cols; i++) {
/*      */           
/*  901 */           WurmArrayPanel<FlexComponent> rowComponent = new WurmArrayPanel<>(0);
/*      */           
/*  903 */           for (int j = 0; j < children.length / cols; j++) {
/*      */             
/*  905 */             FlexComponent cmp = parse(children[i + j * cols]);
/*  906 */             if (cmp != null) {
/*  907 */               rowComponent.addComponent(cmp);
/*      */             }
/*      */           } 
/*  910 */           component.addComponent(rowComponent);
/*      */         } 
/*  912 */         return component;
/*      */       } 
/*  914 */       if ("border".equals(nodeName)) {
/*      */         
/*  916 */         Element[] children = getElementChildren(node);
/*  917 */         FlexComponent north = parse(children[0]);
/*  918 */         FlexComponent west = parse(children[1]);
/*  919 */         FlexComponent center = parse(children[2]);
/*  920 */         FlexComponent east = parse(children[3]);
/*  921 */         FlexComponent south = parse(children[4]);
/*  922 */         WurmBorderPanel borderPanel = new WurmBorderPanel("Anonymous border");
/*      */         
/*  924 */         int areasUsed = (north != null) ? 1 : 0;
/*  925 */         areasUsed += (south != null) ? 1 : 0;
/*  926 */         areasUsed += (east != null) ? 1 : 0;
/*  927 */         areasUsed += (west != null) ? 1 : 0;
/*  928 */         areasUsed += (center != null) ? 1 : 0;
/*  929 */         if (areasUsed == 1 && center == null) {
/*      */           
/*  931 */           if (north != null) {
/*  932 */             center = north;
/*  933 */           } else if (south != null) {
/*  934 */             center = south;
/*  935 */           } else if (east != null) {
/*  936 */             center = east;
/*  937 */           } else if (west != null) {
/*  938 */             center = west;
/*  939 */           }  borderPanel.setComponent(center, 4);
/*  940 */           return borderPanel;
/*      */         } 
/*  942 */         if (north != null)
/*  943 */           borderPanel.setComponent(north, 0); 
/*  944 */         if (west != null)
/*  945 */           borderPanel.setComponent(west, 3); 
/*  946 */         if (center != null)
/*  947 */           borderPanel.setComponent(center, 4); 
/*  948 */         if (east != null)
/*  949 */           borderPanel.setComponent(east, 1); 
/*  950 */         if (south != null)
/*  951 */           borderPanel.setComponent(south, 2); 
/*  952 */         return borderPanel;
/*      */       } 
/*  954 */       if ("scroll".equals(nodeName)) {
/*      */         
/*  956 */         Element[] children = getElementChildren(node);
/*  957 */         boolean vertical = !"false".equals(node.getAttribute("vertical"));
/*  958 */         boolean horizontal = !"false".equals(node.getAttribute("horizontal"));
/*  959 */         return new WurmScrollPanel(parse(children[0]), horizontal, vertical);
/*      */       } 
/*  961 */       if ("varray".equals(nodeName)) {
/*      */         WurmArrayPanel<FlexComponent> component;
/*      */         
/*  964 */         if ("true".equals(node.getAttribute("rescale"))) {
/*  965 */           component = new WurmArrayPanel<>(0, 16, 16);
/*      */         } else {
/*  967 */           component = new WurmArrayPanel<>(0);
/*      */         } 
/*  969 */         Element[] children = getElementChildren(node);
/*  970 */         for (int i = 0; i < children.length; i++) {
/*      */           
/*  972 */           FlexComponent cmp = parse(children[i]);
/*  973 */           if (cmp != null) component.addComponent(cmp); 
/*      */         } 
/*  975 */         return component;
/*      */       } 
/*  977 */       if ("harray".equals(nodeName)) {
/*      */         WurmArrayPanel<FlexComponent> component;
/*      */         
/*  980 */         if ("true".equals(node.getAttribute("rescale"))) {
/*  981 */           component = new WurmArrayPanel<>(1, 16, 16);
/*      */         } else {
/*  983 */           component = new WurmArrayPanel<>(1);
/*      */         } 
/*  985 */         Element[] children = getElementChildren(node);
/*  986 */         for (int i = 0; i < children.length; i++) {
/*      */           
/*  988 */           FlexComponent cmp = parse(children[i]);
/*  989 */           if (cmp != null)
/*  990 */             component.addComponent(cmp); 
/*      */         } 
/*  992 */         return component;
/*      */       } 
/*  994 */       if ("left".equals(nodeName)) {
/*      */         
/*  996 */         Element[] children = getElementChildren(node);
/*  997 */         WurmDecorator panel = new WurmDecorator(parse(children[0]));
/*  998 */         panel.align = 1;
/*  999 */         panel.pack();
/* 1000 */         return panel;
/*      */       } 
/* 1002 */       if ("right".equals(nodeName)) {
/*      */         
/* 1004 */         Element[] children = getElementChildren(node);
/* 1005 */         WurmDecorator panel = new WurmDecorator(parse(children[0]));
/* 1006 */         panel.align = 2;
/* 1007 */         panel.pack();
/* 1008 */         return panel;
/*      */       } 
/* 1010 */       if ("center".equals(nodeName)) {
/*      */         
/* 1012 */         Element[] children = getElementChildren(node);
/* 1013 */         FlexComponent child = parse(children[0]);
/* 1014 */         WurmDecorator panel = new WurmDecorator(child);
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1019 */         if (child.isCenterable()) {
/* 1020 */           panel.align = 3;
/*      */         } else {
/* 1022 */           panel.align = 0;
/*      */         } 
/* 1024 */         panel.pack();
/* 1025 */         return panel;
/*      */       } 
/* 1027 */       if ("image".equals(nodeName)) {
/*      */         
/* 1029 */         String resourceName = node.getAttribute("src");
/* 1030 */         String hoverText = node.getAttribute("text");
/* 1031 */         return new WurmImage(resourceName, hoverText, true);
/*      */       } 
/* 1033 */       if ("tree".equals(nodeName)) {
/*      */         
/* 1035 */         final String id = node.getAttribute("id");
/* 1036 */         boolean hideHeader = !"true".equals(node.getAttribute("showheader"));
/* 1037 */         String strHeight = node.getAttribute("height");
/* 1038 */         int cols = Integer.parseInt(node.getAttribute("cols"));
/* 1039 */         String[] columns = new String[cols];
/* 1040 */         int[] widths = new int[cols];
/* 1041 */         int colCount = 0;
/* 1042 */         Element[] children = getElementChildren(node);
/*      */ 
/*      */         
/* 1045 */         for (Element child : children) {
/*      */           
/* 1047 */           String childName = child.getNodeName();
/* 1048 */           if ("col".equals(childName)) {
/*      */             
/* 1050 */             columns[colCount] = child.getAttribute("text");
/* 1051 */             String wide = child.getAttribute("width");
/* 1052 */             if (wide == null || wide.length() == 0) {
/*      */ 
/*      */               
/* 1055 */               widths[colCount] = TextFont.getText().getWidth(columns[colCount]) + 4 * Options.fontSizeDefault
/* 1056 */                 .value();
/*      */             } else {
/*      */               
/* 1059 */               widths[colCount] = Integer.parseInt(wide);
/* 1060 */             }  colCount++;
/*      */           } 
/*      */         } 
/*      */         
/* 1064 */         WurmTreeList<BMLTreeListItem> treeList = new WurmTreeList<>("TreeList for " + id, widths, columns, columns, false, null, false, false, null, false, hideHeader, false);
/*      */ 
/*      */ 
/*      */         
/* 1068 */         LinkedList<BMLTreeListItem> parents = new LinkedList<>();
/* 1069 */         LinkedList<Integer> childs = new LinkedList<>();
/* 1070 */         BMLTreeListItem parentItem = null;
/* 1071 */         int childCount = 0;
/* 1072 */         for (Element child : children) {
/*      */           
/* 1074 */           String childName = child.getNodeName();
/* 1075 */           if ("row".equals(childName)) {
/*      */             
/* 1077 */             BMLTreeListItem row = parseTreeRow(treeList, cols, parentItem, child);
/* 1078 */             if (childCount > 0)
/* 1079 */               childCount--; 
/* 1080 */             if (row.getChildren() > 0) {
/*      */               
/* 1082 */               parents.addLast(parentItem);
/* 1083 */               parentItem = row;
/* 1084 */               childs.addLast(Integer.valueOf(childCount));
/* 1085 */               childCount = row.getChildren();
/*      */             } 
/* 1087 */             while (childCount == 0 && parentItem != null) {
/*      */               
/* 1089 */               parentItem = parents.pollLast();
/* 1090 */               childCount = ((Integer)childs.getLast()).intValue();
/*      */             } 
/*      */           } 
/*      */         } 
/* 1094 */         if (strHeight != null)
/* 1095 */           treeList.height = Integer.parseInt(strHeight); 
/* 1096 */         this.treeLists.put(id, treeList);
/* 1097 */         return treeList;
/*      */       } 
/* 1099 */       if ("closebutton".equals(nodeName)) {
/*      */         
/* 1101 */         this.closebuttonId = node.getAttribute("id");
/* 1102 */         this.closebuttonConfirm = node.getAttribute("confirm");
/* 1103 */         this.closebuttonQuestion = node.getAttribute("question");
/*      */       }
/* 1105 */       else if ("update".equals(nodeName)) {
/*      */         
/* 1107 */         Element[] children = getElementChildren(node);
/* 1108 */         for (Element child : children) {
/*      */           WButton button;
/* 1110 */           final String id = child.getAttribute("id");
/* 1111 */           switch (child.getNodeName()) {
/*      */             
/*      */             case "button":
/* 1114 */               button = this.buttons.get(id);
/* 1115 */               if (button != null) {
/*      */                 
/* 1117 */                 if (!"".equals(child.getAttribute("text")))
/* 1118 */                   button.setLabel(child.getAttribute("text"), false); 
/* 1119 */                 if (!"".equals(child.getAttribute("question")))
/* 1120 */                   button.setConfirmQuestion(child.getAttribute("question")); 
/* 1121 */                 if (!"".equals(child.getAttribute("confirm")))
/* 1122 */                   button.setConfirmMessage(child.getAttribute("confirm")); 
/* 1123 */                 if (!"".equals(child.getAttribute("hover")))
/* 1124 */                   button.setHoverString(child.getAttribute("hover")); 
/* 1125 */                 if (!"".equals(child.getAttribute("enabled"))) {
/* 1126 */                   button.setEnabled(!"false".equals(child.getAttribute("enabled")));
/*      */                 }
/*      */               } 
/*      */               break;
/*      */           } 
/*      */         
/*      */         } 
/*      */       } 
/*      */     } 
/* 1135 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private BMLTreeListItem parseTreeRow(WurmTreeList<BMLTreeListItem> treeList, int cols, BMLTreeListItem parentBranch, Element branch) {
/* 1188 */     String id = branch.getAttribute("id");
/* 1189 */     String hover = branch.getAttribute("hover");
/* 1190 */     String itemName = branch.getAttribute("name");
/* 1191 */     int rarity = Integer.parseInt(branch.getAttribute("rarity"));
/* 1192 */     int childs = Integer.parseInt(branch.getAttribute("children"));
/*      */     
/* 1194 */     String[] columns = new String[cols];
/* 1195 */     boolean[] checkboxes = new boolean[cols];
/* 1196 */     boolean[] selects = new boolean[cols];
/* 1197 */     String[] ids = new String[cols];
/* 1198 */     int colCount = 0;
/* 1199 */     Element[] children = getElementChildren(branch);
/*      */ 
/*      */     
/* 1202 */     for (Element child : children) {
/*      */       
/* 1204 */       String childName = child.getNodeName();
/* 1205 */       if ("col".equals(childName)) {
/*      */         
/* 1207 */         columns[colCount] = child.getAttribute("text");
/* 1208 */         checkboxes[colCount] = "true".equals(child.getAttribute("checkbox"));
/* 1209 */         selects[colCount] = "true".equals(child.getAttribute("selected"));
/* 1210 */         ids[colCount] = child.getAttribute("id");
/* 1211 */         colCount++;
/*      */       } 
/*      */     } 
/*      */     
/* 1215 */     BMLTreeListItem item = new BMLTreeListItem(id, itemName, hover, columns, checkboxes, selects, ids, childs);
/*      */ 
/*      */     
/* 1218 */     if (rarity == 1) {
/* 1219 */       item.setCustomColor(0.25882354F, 0.6F, 0.88235295F);
/* 1220 */     } else if (rarity == 2) {
/* 1221 */       item.setCustomColor(0.0F, 1.0F, 1.0F);
/* 1222 */     } else if (rarity == 3) {
/* 1223 */       item.setCustomColor(1.0F, 0.0F, 1.0F);
/*      */     } 
/* 1225 */     treeList.addTreeListItem(item, parentBranch);
/*      */     
/* 1227 */     this.treeItems.put(id, item);
/* 1228 */     return item;
/*      */   }
/*      */ 
/*      */   
/*      */   private WurmTextPanel addNodeText(Element node, WurmTextPanel panel, float r, float g, float b) {
/* 1233 */     String type = node.getAttribute("type");
/* 1234 */     if (type != null) {
/*      */       
/* 1236 */       if ("italic".equals(type))
/*      */       {
/* 1238 */         panel.text = TextFont.getItalicText();
/*      */       }
/* 1240 */       if ("bold".equals(type))
/*      */       {
/* 1242 */         panel.text = TextFont.getBoldText();
/*      */       }
/* 1244 */       if ("bolditalic".equals(type))
/*      */       {
/* 1246 */         panel.text = TextFont.getBoldItalicText();
/*      */       }
/*      */     } 
/* 1249 */     String string = node.getAttribute("text");
/* 1250 */     String[] parts = string.split("\\n");
/* 1251 */     for (String part : parts)
/* 1252 */       panel.addLine(part, r, g, b); 
/* 1253 */     return panel;
/*      */   }
/*      */ 
/*      */   
/*      */   private Element[] getElementChildren(Element node) {
/* 1258 */     NodeList children = node.getChildNodes();
/* 1259 */     List<Element> childNodes = new ArrayList<>(children.getLength());
/* 1260 */     for (int i = 0; i < children.getLength(); i++) {
/*      */       
/* 1262 */       Node child = children.item(i);
/* 1263 */       if (child instanceof Element)
/*      */       {
/* 1265 */         childNodes.add((Element)child);
/*      */       }
/*      */     } 
/* 1268 */     return childNodes.<Element>toArray(new Element[childNodes.size()]);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private void enterPressed(String onEnter) {
/* 1274 */     if (onEnter.length() > 0) {
/*      */       
/* 1276 */       WButton button = this.buttons.get(onEnter);
/* 1277 */       if (button != null) {
/* 1278 */         buttonClicked(button, onEnter);
/*      */       }
/*      */     } else {
/*      */       
/* 1282 */       WButton button = this.buttons.get(this.defaultButtonId);
/* 1283 */       if (button != null) {
/* 1284 */         buttonClicked(button, this.defaultButtonId);
/*      */       }
/*      */     } 
/*      */   }
/*      */   
/*      */   private void buttonClicked(WButton button, String id) {
/* 1290 */     if (Options.USE_DEV_DEBUG && logger.isLoggable(Level.FINER))
/*      */     {
/* 1292 */       logger.finer("Button clicked:" + id);
/*      */     }
/*      */     
/* 1295 */     if (button.needsConfirmation()) {
/*      */ 
/*      */       
/* 1298 */       closeConfirmWindow();
/* 1299 */       this.confirmWindow = new ConfirmWindow(this, button.getConfirmMessage(), button.getConfirmQuestion());
/* 1300 */       this.confirming = button;
/* 1301 */       this.confirmingId = id;
/*      */       
/*      */       return;
/*      */     } 
/* 1305 */     processButtonPressed(id);
/*      */   }
/*      */ 
/*      */   
/*      */   private void processButtonPressed(String id) {
/* 1310 */     close();
/* 1311 */     this.owner.submit(this, (id != null) ? id : null);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   protected void closePressed() {
/* 1317 */     if (Options.USE_DEV_DEBUG && logger.isLoggable(Level.FINER))
/*      */     {
/* 1319 */       logger.finer("BmlWindowComponent closed");
/*      */     }
/* 1321 */     if (this.closebuttonId.isEmpty()) {
/*      */       
/* 1323 */       close();
/* 1324 */       this.owner.cancel(this);
/*      */ 
/*      */     
/*      */     }
/* 1328 */     else if (this.closebuttonConfirm.isEmpty()) {
/* 1329 */       processButtonPressed(this.closebuttonId);
/*      */     }
/*      */     else {
/*      */       
/* 1333 */       closeConfirmWindow();
/* 1334 */       this.confirmWindow = new ConfirmWindow(this, this.closebuttonConfirm, this.closebuttonQuestion);
/* 1335 */       this.confirming = this;
/* 1336 */       this.confirmingId = this.closebuttonId;
/*      */       return;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private void close() {
/* 1344 */     closeConfirmWindow();
/*      */ 
/*      */     
/* 1347 */     for (String key : this.checkBoxes.keySet()) {
/*      */       
/* 1349 */       if (key != null) {
/*      */         
/* 1351 */         WCheckBox checkBox = this.checkBoxes.get(key);
/* 1352 */         checkBox.closeConfirmWindow();
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   Map<String, String> buildOutMap() {
/* 1359 */     Map<String, String> out = new HashMap<>();
/* 1360 */     for (String key : this.inputFields.keySet()) {
/*      */       
/* 1362 */       if (key != null) {
/*      */         
/* 1364 */         WurmInputField inputField = this.inputFields.get(key);
/* 1365 */         if (Options.USE_DEV_DEBUG && logger.isLoggable(Level.FINER))
/*      */         {
/* 1367 */           logger.finer(key + ':' + inputField.getText());
/*      */         }
/* 1369 */         out.put(key, inputField.getText());
/*      */       } 
/*      */     } 
/*      */     
/* 1373 */     for (String key : this.radioButtonGroups.keySet()) {
/*      */       
/* 1375 */       if (key != null) {
/*      */         
/* 1377 */         RadioButtonGroup radioButtonGroup = this.radioButtonGroups.get(key);
/* 1378 */         if (Options.USE_DEV_DEBUG && logger.isLoggable(Level.FINER))
/*      */         {
/* 1380 */           logger.finer(key + ':' + (radioButtonGroup.getCheckedRadioButton()).id);
/*      */         }
/* 1382 */         out.put(key, (radioButtonGroup.getCheckedRadioButton()).id);
/*      */       } 
/*      */     } 
/*      */     
/* 1386 */     for (String key : this.checkBoxes.keySet()) {
/*      */       
/* 1388 */       if (key != null) {
/*      */         
/* 1390 */         WCheckBox checkBox = this.checkBoxes.get(key);
/* 1391 */         if (Options.USE_DEV_DEBUG && logger.isLoggable(Level.FINER))
/*      */         {
/* 1393 */           logger.finer(key + ':' + checkBox.checked);
/*      */         }
/* 1395 */         out.put(key, Boolean.toString(checkBox.checked));
/*      */       } 
/*      */     } 
/*      */     
/* 1399 */     for (String key : this.passThroughs.keySet()) {
/*      */       
/* 1401 */       if (key != null) {
/*      */         
/* 1403 */         String val = this.passThroughs.get(key);
/* 1404 */         if (Options.USE_DEV_DEBUG && logger.isLoggable(Level.FINER))
/*      */         {
/* 1406 */           logger.finer(key + ':' + val);
/*      */         }
/* 1408 */         out.put(key, val);
/*      */       } 
/*      */     } 
/*      */     
/* 1412 */     for (String key : this.dropDownLists.keySet()) {
/*      */       
/* 1414 */       if (key != null) {
/*      */         
/* 1416 */         WurmDropDown dropDown = this.dropDownLists.get(key);
/* 1417 */         if (Options.USE_DEV_DEBUG && logger.isLoggable(Level.FINER))
/*      */         {
/* 1419 */           logger.finer(key + ':' + dropDown.getValue());
/*      */         }
/* 1421 */         out.put(key, Integer.toString(dropDown.getValue()));
/*      */       } 
/*      */     } 
/*      */     
/* 1425 */     for (String key : this.treeItems.keySet()) {
/*      */       
/* 1427 */       if (key != null) {
/*      */         
/* 1429 */         BMLTreeListItem treeItem = this.treeItems.get(key);
/* 1430 */         if (Options.USE_DEV_DEBUG && logger.isLoggable(Level.FINER))
/*      */         {
/* 1432 */           logger.finer(key + ':' + this.treeItems.toString());
/*      */         }
/* 1434 */         for (int i = 0; i < treeItem.getColumnCount(); i++) {
/*      */           
/* 1436 */           if (treeItem.hasCheckbox(i))
/*      */           {
/* 1438 */             out.put(treeItem.getId(i), Boolean.toString(treeItem.getChecked(i)));
/*      */           }
/*      */         } 
/*      */       } 
/*      */     } 
/* 1443 */     return out;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   boolean hasInputField() {
/* 1449 */     return !this.inputFields.isEmpty();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   WurmInputField getInputField() {
/* 1456 */     return this.inputFields.values().iterator().next();
/*      */   }
/*      */ 
/*      */   
/*      */   private void closeConfirmWindow() {
/* 1461 */     if (this.confirmWindow != null) {
/*      */       
/* 1463 */       this.confirmWindow.close();
/* 1464 */       this.confirmWindow = null;
/* 1465 */       this.confirming = null;
/* 1466 */       this.confirmingId = null;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void confirmed() {
/* 1473 */     if (this.confirming instanceof WButton) {
/*      */       
/* 1475 */       processButtonPressed(this.confirmingId);
/*      */     }
/* 1477 */     else if (this.confirming instanceof WWindow) {
/*      */ 
/*      */       
/* 1480 */       processButtonPressed(this.confirmingId);
/*      */     } 
/* 1482 */     closeConfirmWindow();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void cancelled() {
/* 1489 */     closeConfirmWindow();
/*      */   }
/*      */ 
/*      */   
/*      */   private static final class BMLTreeListItem
/*      */     extends TreeListItem
/*      */   {
/*      */     final String id;
/*      */     
/*      */     final String name;
/*      */     
/*      */     final String hover;
/*      */     
/*      */     final String[] columns;
/*      */     
/*      */     final int children;
/*      */     
/*      */     final boolean[] hasCheckboxes;
/*      */     
/*      */     final boolean[] checked;
/*      */     final String[] ids;
/*      */     
/*      */     BMLTreeListItem(String id, String name, String hover, String[] columns, boolean[] checkboxes, boolean[] selected, String[] ids, int children) {
/* 1512 */       this.id = id;
/* 1513 */       this.name = name;
/* 1514 */       this.hover = hover;
/* 1515 */       this.columns = columns;
/* 1516 */       this.children = children;
/* 1517 */       this.hasCheckboxes = checkboxes;
/* 1518 */       this.checked = selected;
/* 1519 */       this.ids = ids;
/*      */     }
/*      */ 
/*      */     
/*      */     int getChildren() {
/* 1524 */       return this.children;
/*      */     }
/*      */ 
/*      */     
/*      */     int getColumnCount() {
/* 1529 */       return this.columns.length;
/*      */     }
/*      */ 
/*      */     
/*      */     String getId(int param) {
/* 1534 */       return this.ids[param];
/*      */     }
/*      */ 
/*      */     
/*      */     String getId() {
/* 1539 */       return this.id;
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     String getName() {
/* 1545 */       return this.name;
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     final Texture getImpIcon() {
/* 1551 */       return null;
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     String getParameter(int param) {
/* 1557 */       return this.columns[param];
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public void getHoverDescription(PickData pd) {
/* 1563 */       pd.addText(this.hover);
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public boolean getChecked(int param) {
/* 1569 */       return this.checked[param];
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public void setChecked(int param, boolean checked) {
/* 1575 */       this.checked[param] = checked;
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public boolean hasCheckbox(int param) {
/* 1581 */       return this.hasCheckboxes[param];
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public void hasCheckbox(int param, boolean hasCheckBox) {
/* 1587 */       this.hasCheckboxes[param] = hasCheckBox;
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     protected static boolean isNumeric(String str) {
/*      */       try {
/* 1594 */         double d = Double.parseDouble(str);
/*      */       }
/* 1596 */       catch (NumberFormatException nfe) {
/*      */         
/* 1598 */         return false;
/*      */       } 
/* 1600 */       return true;
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     int compareTo(TreeListItem item, int sortOn) {
/* 1608 */       switch (sortOn) {
/*      */         
/*      */         case -2:
/* 1611 */           return getName().compareToIgnoreCase(item.getName());
/*      */       } 
/* 1613 */       if (sortOn >= 0 && getColumnCount() >= sortOn) {
/*      */         
/* 1615 */         String thisParam = getParameter(sortOn);
/* 1616 */         String itemParam = item.getParameter(sortOn);
/* 1617 */         if (isNumeric(thisParam) && isNumeric(itemParam)) {
/*      */           
/* 1619 */           double thisNum = Double.parseDouble(thisParam);
/* 1620 */           double itemNum = Double.parseDouble(itemParam);
/* 1621 */           return Double.compare(thisNum, itemNum);
/*      */         } 
/*      */ 
/*      */         
/* 1625 */         return thisParam.compareTo(itemParam);
/*      */       } 
/*      */ 
/*      */       
/* 1629 */       return this.name.compareToIgnoreCase(item.getName());
/*      */     }
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\BmlWindowComponent.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */