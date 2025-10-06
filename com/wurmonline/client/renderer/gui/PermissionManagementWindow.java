/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.renderer.gui.text.TextFont;
/*     */ import com.wurmonline.shared.util.ColorDefinitions;
/*     */ import java.util.HashMap;
/*     */ import java.util.HashSet;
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
/*     */ 
/*     */ public final class PermissionManagementWindow
/*     */   extends WWindow
/*     */   implements InputFieldListener, ButtonListener, ConfirmListener
/*     */ {
/*     */   private WurmTreeList<PMTListItem> allowedList;
/*  24 */   private final WurmBorderPanel panel = new WurmBorderPanel("Permission Management window main panel");
/*  25 */   private final WurmArrayPanel<FlexComponent> panelTop = new WurmArrayPanel<>("Top Panel", 0, true);
/*     */   
/*  27 */   private final WurmBorderPanel borderPanelOwner = new WurmBorderPanel("Permission Management line 1");
/*  28 */   private final WurmArrayPanel<FlexComponent> panelOwner = new WurmArrayPanel<>(1);
/*     */ 
/*     */   
/*  31 */   private final WurmTextPanel textName = new WurmTextPanel(false);
/*  32 */   private final WurmInputField inputName = new WurmInputField("Permission Management window input name", new InputFieldListener()
/*     */       {
/*     */         
/*     */         public void handleInput(String input)
/*     */         {
/*  37 */           PermissionManagementWindow.this.buttonPressed(PermissionManagementWindow.this.buttonApply);
/*     */         }
/*     */ 
/*     */         
/*     */         public void handleInputChanged(WurmInputField field, String input) {
/*  42 */           PermissionManagementWindow.this.setModified(true);
/*     */         }
/*     */ 
/*     */ 
/*     */         
/*     */         public void handleEscape(WurmInputField field) {}
/*     */       },  1, 40);
/*     */ 
/*     */   
/*  51 */   private final WurmTextPanel textOwner = new WurmTextPanel(false);
/*  52 */   private final WurmInputField inputOwner = new WurmInputField("Permission Management window input owner", new InputFieldListener()
/*     */       {
/*     */         
/*     */         public void handleInput(String input)
/*     */         {
/*  57 */           PermissionManagementWindow.this.buttonPressed(PermissionManagementWindow.this.buttonApply);
/*     */         }
/*     */ 
/*     */         
/*     */         public void handleInputChanged(WurmInputField field, String input) {
/*  62 */           PermissionManagementWindow.this.setModified(true);
/*     */         }
/*     */ 
/*     */ 
/*     */         
/*     */         public void handleEscape(WurmInputField field) {}
/*     */       },  1, 40);
/*     */ 
/*     */   
/*  71 */   private final WurmArrayPanel<FlexComponent> panelClose = new WurmArrayPanel<>(1);
/*  72 */   private final WButton buttonClose = new WButton("Close", this, "You have outstanding changes", "Are you sure you want to discard them?");
/*  73 */   private final WButton buttonBack = new WButton("Back", this, "You have outstanding changes", "Are you sure you want to discard them?");
/*     */ 
/*     */   
/*  76 */   private final WurmTextPanel textWarning = new WurmTextPanel(false);
/*  77 */   private WurmDecorator optionalWarning = new WurmDecorator(this.textWarning);
/*     */   
/*  79 */   private final WurmArrayPanel<FlexComponent> panelAddPlayer = new WurmArrayPanel<>(1);
/*     */   
/*  81 */   final WButton buttonAdd = new WButton("Add", this);
/*  82 */   private final WurmInputField inputAdd = new WurmInputField("Permission Management window input add", new InputFieldListener()
/*     */       {
/*     */         
/*     */         public void handleInput(String input)
/*     */         {
/*  87 */           PermissionManagementWindow.this.buttonPressed(PermissionManagementWindow.this.buttonAdd);
/*     */         }
/*     */ 
/*     */ 
/*     */         
/*     */         public void handleInputChanged(WurmInputField field, String input) {}
/*     */ 
/*     */ 
/*     */         
/*     */         public void handleEscape(WurmInputField field) {}
/*     */       },  1, 40);
/*     */ 
/*     */   
/* 100 */   private final WurmTextPanel textAdd = new WurmTextPanel(false);
/*     */   
/* 102 */   private final WurmBorderPanel borderPanelApply = new WurmBorderPanel("Permission Management line 4");
/* 103 */   private final WurmArrayPanel<FlexComponent> panelManage = new WurmArrayPanel<>(1);
/* 104 */   private final WurmArrayPanel<FlexComponent> panelApply = new WurmArrayPanel<>(1);
/* 105 */   private final WCheckBox checkBoxManage = new WCheckBox("Settlement may manage ");
/* 106 */   final WButton buttonApply = new WButton("Apply Changes", this);
/*     */   
/* 108 */   private final float[] colourGreen = ColorDefinitions.COLOR_GREEN;
/*     */   
/* 110 */   private final float[] colourOrange = ColorDefinitions.COLOR_ORANGE;
/* 111 */   private final float[] colourCyan = ColorDefinitions.COLOR_CYAN;
/*     */   
/* 113 */   private final float[] colourYellow = ColorDefinitions.COLOR_YELLOW;
/*     */   
/* 115 */   private final float[] colourError = ColorDefinitions.COLOR_ERROR;
/*     */ 
/*     */   
/* 118 */   private int qId = 0;
/*     */   private boolean hasBackButton = false;
/*     */   private boolean isOwner = false;
/* 121 */   private String ownerName = "";
/*     */   private boolean canChangeOwner = false;
/*     */   private boolean showManage = false;
/*     */   private boolean hasWarning = false;
/* 125 */   private int cols = 1;
/* 126 */   private PMTListItem nodeManuallyAdded = null;
/* 127 */   private int errortimer = 0;
/*     */   private boolean modified = false;
/*     */   private boolean isManaged = false;
/* 130 */   private String mayManageText = "";
/* 131 */   private String mayManageHover = "";
/* 132 */   private String origName = "";
/*     */   
/* 134 */   private ConfirmWindow confirmWindow = null;
/* 135 */   private WurmComponent confirming = null;
/*     */   
/* 137 */   static long CONTAINER = -100L;
/*     */   
/*     */   private static final String legalNameChars = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
/*     */   private static final String legalDescriptionChars = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ'- 1234567890.,+/!()";
/*     */   
/*     */   public PermissionManagementWindow() {
/* 143 */     super("Permission Management window");
/* 144 */     setTitle("Manage Permissions");
/*     */ 
/*     */     
/* 147 */     int newHeight = fontSize + 10;
/* 148 */     int newWidth = this.width - 16;
/*     */     
/* 150 */     this.buttonBack.setHoverString("Go back to the list");
/* 151 */     makeOwnerPanel("Example");
/* 152 */     this.borderPanelOwner.setComponent(this.panelOwner, 4);
/* 153 */     this.borderPanelOwner.setComponent(this.panelClose, 1);
/* 154 */     this.borderPanelOwner.setSize(newWidth, newHeight);
/*     */     
/* 156 */     setWarningText("");
/* 157 */     setAddText("");
/* 158 */     this.inputAdd.prompt = "";
/* 159 */     this.panelAddPlayer.addComponents(new FlexComponent[] { new WurmPanel(4, 8, false), this.inputAdd, new WurmPanel(4, 8, false), this.buttonAdd, new WurmPanel(4, 8, false), this.textAdd });
/*     */     
/* 161 */     makeApplyPanel();
/* 162 */     this.borderPanelApply.setComponent(this.panelManage, 4);
/* 163 */     this.borderPanelApply.setComponent(this.panelApply, 1);
/* 164 */     this.borderPanelApply.setSize(newWidth, newHeight);
/*     */ 
/*     */     
/* 167 */     int[] widths = new int[0];
/* 168 */     String[] header1 = new String[0];
/* 169 */     String[] header2 = new String[0];
/* 170 */     String[] hover = new String[0];
/* 171 */     this.allowedList = new WurmTreeList<>("Allowed Tree", widths, header1, header2, hover);
/*     */     
/* 173 */     this.panel.setComponent(this.panelTop, 0);
/* 174 */     this.panel.setComponent(this.allowedList, 4);
/* 175 */     setComponent(this.panel);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void makeOwnerPanel(String aName) {
/* 182 */     this.panelOwner.removeAllComponents();
/* 183 */     this.textName.removeAllLines();
/* 184 */     this.textOwner.removeAllLines();
/* 185 */     this.inputName.setText("");
/* 186 */     this.inputName.prompt = "";
/* 187 */     this.inputOwner.setText("");
/* 188 */     this.inputOwner.prompt = "";
/*     */     
/* 190 */     if (this.isOwner) {
/*     */       
/* 192 */       this.textName.addLine("Name ");
/* 193 */       this.panelOwner.addComponent(this.textName);
/* 194 */       this.inputName.setText(aName);
/* 195 */       this.panelOwner.addComponent(this.inputName);
/* 196 */       this.origName = aName;
/*     */     }
/*     */     else {
/*     */       
/* 200 */       this.textName.addLine("Name: " + aName);
/* 201 */       this.panelOwner.addComponent(this.textName);
/* 202 */       this.panelOwner.addComponent(new WurmPanel(16, 8, false));
/*     */     } 
/* 204 */     if (this.canChangeOwner) {
/*     */       
/* 206 */       if (this.ownerName.length() > 0) {
/* 207 */         this.textOwner.addLine("Change owner (" + this.ownerName + ") to ");
/*     */       } else {
/* 209 */         this.textOwner.addLine("Change owner to ");
/* 210 */       }  this.panelOwner.addComponents(new FlexComponent[] { new WurmPanel(8, 8, false), this.textOwner, this.inputOwner });
/*     */     } 
/*     */     
/* 213 */     this.panelOwner.performLayout();
/*     */     
/* 215 */     this.panelClose.removeAllComponents();
/* 216 */     if (this.hasBackButton)
/* 217 */       this.panelClose.addComponents(new FlexComponent[] { new WurmPanel(8, 8, false), this.buttonBack }); 
/* 218 */     this.panelClose.addComponents(new FlexComponent[] { new WurmPanel(8, 8, false), this.buttonClose, new WurmPanel(8, 8, false) });
/*     */   }
/*     */ 
/*     */   
/*     */   private void makeApplyPanel() {
/* 223 */     this.panelApply.removeAllComponents();
/* 224 */     this.panelManage.removeAllComponents();
/* 225 */     if (this.showManage)
/*     */     {
/*     */       
/* 228 */       if (this.checkBoxManage.enabled) {
/* 229 */         this.panelManage.addComponents(new FlexComponent[] { this.checkBoxManage, new WurmPanel(8, 8, false) });
/*     */       } else {
/*     */         
/* 232 */         WurmTextPanel label = new WurmTextPanel(false);
/* 233 */         label.addLine(this.mayManageText);
/* 234 */         if (this.mayManageHover.length() > 0)
/* 235 */           label.setHoverString(this.mayManageHover); 
/* 236 */         String img = "img.gui." + (this.checkBoxManage.checked ? "vsmall" : "xsmall");
/* 237 */         this.panelManage.addComponents(new FlexComponent[] { new WurmImage(img, ""), label, new WurmPanel(8, 8, false) });
/*     */       } 
/*     */     }
/*     */     
/* 241 */     this.panelApply.addComponents(new FlexComponent[] { new WurmPanel(8, 8, false), this.buttonApply, new WurmPanel(8, 8, false) });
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
/*     */   public void setup(int qId, String objectType, String objectName, String ownerName, boolean canGoBack, boolean isOwner, boolean canChangeOwner, boolean isManaged, boolean managedEnabled, String mayManageText, String mayManageHover, String warningText, String messageOnTick, String questionOnTick, String messageUnTick, String questionUnTick, String allowAlliesText, String allowCitizensText, String allowKingdomText, String allowEveryoneText, String allowRolePermissionText, String[] header1, String[] header2, String[] hover, String[] trusted, long[] tIds, String[] friends, long[] fIds, String mySettlement, String[] citizens, long[] cIds, String[] permitted, long[] pIds, boolean[][] allowed) {
/* 297 */     clear();
/* 298 */     this.qId = qId;
/* 299 */     setTitle(objectType + " - Manage Permissions");
/* 300 */     this.hasBackButton = canGoBack;
/* 301 */     this.ownerName = ownerName;
/* 302 */     this.isOwner = isOwner;
/* 303 */     this.canChangeOwner = canChangeOwner;
/* 304 */     this.showManage = (mayManageText.length() > 0);
/* 305 */     this.isManaged = isManaged;
/* 306 */     this.mayManageText = mayManageText;
/* 307 */     this.mayManageHover = mayManageHover;
/* 308 */     this.checkBoxManage.checked = isManaged;
/* 309 */     this.checkBoxManage.enabled = managedEnabled;
/* 310 */     this.checkBoxManage.setLabel(mayManageText + "  ");
/* 311 */     if (mayManageHover.length() > 0) {
/* 312 */       this.checkBoxManage.setHoverString(mayManageHover);
/*     */     } else {
/* 314 */       this.checkBoxManage.setHoverString(null);
/* 315 */     }  this.checkBoxManage.setConfirm(messageOnTick, questionOnTick, messageUnTick, questionUnTick);
/* 316 */     this.hasWarning = (warningText.length() > 0);
/* 317 */     setWarningText(warningText);
/* 318 */     makeTopPanel(objectName);
/* 319 */     makeApplyPanel();
/*     */     
/* 321 */     this.cols = header1.length;
/* 322 */     int[] widths = new int[this.cols];
/* 323 */     this.allowedList = new WurmTreeList<>("Allowed Tree", widths, header1, header2, hover);
/* 324 */     this.panel.setComponent(this.allowedList, 4);
/* 325 */     boolean[] normalCheckboxes = new boolean[this.cols];
/* 326 */     boolean[] groupCheckboxes = new boolean[this.cols];
/* 327 */     for (int i = 0; i < this.cols; i++) {
/*     */       
/* 329 */       normalCheckboxes[i] = true;
/* 330 */       groupCheckboxes[i] = true;
/*     */       
/* 332 */       if (i == 0 && header1[0].equalsIgnoreCase("Manage") && header2[0].equals("Item")) {
/* 333 */         groupCheckboxes[i] = false;
/*     */       }
/*     */     } 
/* 336 */     if (trusted.length > 0) {
/*     */       
/* 338 */       boolean[] arrayOfBoolean = new boolean[this.cols];
/* 339 */       PMTListItem nodeTrusted = new PMTListItem("Trusted Friends", CONTAINER, normalCheckboxes, arrayOfBoolean);
/* 340 */       this.allowedList.addTreeListItem(nodeTrusted, null);
/* 341 */       for (int j = 0; j < trusted.length; j++) {
/*     */         
/* 343 */         boolean[] uncheckedChild = new boolean[this.cols];
/* 344 */         PMTListItem child = new PMTListItem(trusted[j], tIds[j], normalCheckboxes, uncheckedChild);
/* 345 */         this.allowedList.addTreeListItem(child, nodeTrusted);
/*     */       } 
/*     */     } 
/*     */     
/* 349 */     if (friends.length > 0) {
/*     */       
/* 351 */       boolean[] arrayOfBoolean = new boolean[this.cols];
/* 352 */       PMTListItem nodeFriends = new PMTListItem("Friends", CONTAINER, normalCheckboxes, arrayOfBoolean);
/* 353 */       this.allowedList.addTreeListItem(nodeFriends, null);
/* 354 */       for (int j = 0; j < friends.length; j++) {
/*     */         
/* 356 */         boolean[] uncheckedChild = new boolean[this.cols];
/* 357 */         PMTListItem child = new PMTListItem(friends[j], fIds[j], normalCheckboxes, uncheckedChild);
/* 358 */         this.allowedList.addTreeListItem(child, nodeFriends);
/*     */       } 
/*     */     } 
/*     */     
/* 362 */     if (citizens.length > 0) {
/*     */       
/* 364 */       boolean[] arrayOfBoolean = new boolean[this.cols];
/* 365 */       PMTListItem nodeCitizens = new PMTListItem(mySettlement, CONTAINER, normalCheckboxes, arrayOfBoolean);
/* 366 */       this.allowedList.addTreeListItem(nodeCitizens, null);
/* 367 */       for (int j = 0; j < citizens.length; j++) {
/*     */         
/* 369 */         boolean[] uncheckedChild = new boolean[this.cols];
/* 370 */         PMTListItem child = new PMTListItem(citizens[j], cIds[j], normalCheckboxes, uncheckedChild);
/* 371 */         this.allowedList.addTreeListItem(child, nodeCitizens);
/*     */       } 
/*     */     } 
/*     */     
/* 375 */     boolean foundAllies = false;
/* 376 */     boolean hasAllies = (allowAlliesText.length() > 0);
/* 377 */     boolean foundCitizens = false;
/* 378 */     boolean hasCitizens = (allowCitizensText.length() > 0);
/* 379 */     boolean foundKingdom = false;
/* 380 */     boolean hasKingdom = (allowKingdomText.length() > 0);
/* 381 */     boolean foundEveryone = false;
/* 382 */     boolean hasEveryone = (allowEveryoneText.length() > 0);
/* 383 */     boolean foundRolePermission = false;
/* 384 */     boolean hasRolePermission = (allowRolePermissionText.length() > 0);
/*     */     
/* 386 */     boolean[] isAGroup = new boolean[permitted.length];
/* 387 */     if (permitted.length > 0)
/*     */     {
/* 389 */       for (int j = 0; j < permitted.length; j++) {
/*     */         
/* 391 */         if (pIds[j] == -20L) {
/*     */           
/* 393 */           if (hasAllies)
/*     */           {
/* 395 */             foundAllies = true;
/* 396 */             permitted[j] = allowAlliesText;
/* 397 */             isAGroup[j] = true;
/*     */           }
/*     */         
/* 400 */         } else if (pIds[j] == -30L) {
/*     */           
/* 402 */           if (hasCitizens)
/*     */           {
/* 404 */             foundCitizens = true;
/* 405 */             permitted[j] = allowCitizensText;
/* 406 */             isAGroup[j] = true;
/*     */           }
/*     */         
/* 409 */         } else if (pIds[j] == -40L) {
/*     */           
/* 411 */           if (hasKingdom)
/*     */           {
/* 413 */             foundKingdom = true;
/* 414 */             permitted[j] = allowKingdomText;
/* 415 */             isAGroup[j] = true;
/*     */           }
/*     */         
/* 418 */         } else if (pIds[j] == -50L) {
/*     */           
/* 420 */           if (hasEveryone)
/*     */           {
/* 422 */             foundEveryone = true;
/* 423 */             permitted[j] = allowEveryoneText;
/* 424 */             isAGroup[j] = true;
/*     */           }
/*     */         
/* 427 */         } else if (pIds[j] == -60L) {
/*     */           
/* 429 */           if (hasRolePermission) {
/*     */             
/* 431 */             foundRolePermission = true;
/* 432 */             permitted[j] = allowRolePermissionText;
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     }
/*     */     
/* 438 */     if ((!foundAllies && hasAllies) || (!foundCitizens && hasCitizens) || (!foundKingdom && hasKingdom) || (!foundEveryone && hasEveryone) || (!foundRolePermission && hasRolePermission)) {
/*     */ 
/*     */ 
/*     */       
/* 442 */       boolean[] Gunchecked = new boolean[this.cols];
/* 443 */       PMTListItem nodeGroups = new PMTListItem("Available Groups", CONTAINER, groupCheckboxes, Gunchecked);
/* 444 */       WTreeListNode<PMTListItem> Gnode = this.allowedList.addTreeListItem(nodeGroups, null);
/* 445 */       Gnode.setOpen(true);
/* 446 */       if (!foundAllies && hasAllies) {
/*     */         
/* 448 */         boolean[] uncheckedChild = new boolean[this.cols];
/* 449 */         PMTListItem child = new PMTListItem(allowAlliesText, -20L, groupCheckboxes, uncheckedChild);
/*     */         
/* 451 */         this.allowedList.addTreeListItem(child, nodeGroups);
/*     */       } 
/* 453 */       if (!foundRolePermission && hasRolePermission) {
/*     */         
/* 455 */         boolean[] uncheckedChild = new boolean[this.cols];
/* 456 */         PMTListItem child = new PMTListItem(allowRolePermissionText, -60L, normalCheckboxes, uncheckedChild);
/*     */         
/* 458 */         this.allowedList.addTreeListItem(child, nodeGroups);
/*     */       } 
/* 460 */       if (!foundCitizens && hasCitizens) {
/*     */         
/* 462 */         boolean[] uncheckedChild = new boolean[this.cols];
/* 463 */         PMTListItem child = new PMTListItem(allowCitizensText, -30L, groupCheckboxes, uncheckedChild);
/*     */         
/* 465 */         this.allowedList.addTreeListItem(child, nodeGroups);
/*     */       } 
/* 467 */       if (!foundKingdom && hasKingdom) {
/*     */         
/* 469 */         boolean[] uncheckedChild = new boolean[this.cols];
/* 470 */         PMTListItem child = new PMTListItem(allowKingdomText, -40L, groupCheckboxes, uncheckedChild);
/*     */         
/* 472 */         this.allowedList.addTreeListItem(child, nodeGroups);
/*     */       } 
/* 474 */       if (!foundEveryone && hasEveryone) {
/*     */         
/* 476 */         boolean[] uncheckedChild = new boolean[this.cols];
/* 477 */         PMTListItem child = new PMTListItem(allowEveryoneText, -50L, groupCheckboxes, uncheckedChild);
/*     */         
/* 479 */         this.allowedList.addTreeListItem(child, nodeGroups);
/*     */       } 
/*     */     } 
/*     */     
/* 483 */     boolean[] MAunchecked = new boolean[this.cols];
/* 484 */     this.nodeManuallyAdded = new PMTListItem("Manually Added", CONTAINER, normalCheckboxes, MAunchecked);
/* 485 */     WTreeListNode<PMTListItem> MAnode = this.allowedList.addTreeListItem(this.nodeManuallyAdded, null);
/* 486 */     MAnode.setOpen(true);
/*     */     
/* 488 */     boolean[] unchecked = new boolean[this.cols];
/* 489 */     PMTListItem nodeAllowed = new PMTListItem("Active Permissions", CONTAINER, normalCheckboxes, unchecked);
/* 490 */     WTreeListNode<PMTListItem> node = this.allowedList.addTreeListItem(nodeAllowed, null);
/* 491 */     node.setOpen(true);
/* 492 */     if (permitted.length > 0)
/*     */     {
/* 494 */       for (int j = 0; j < permitted.length; j++) {
/*     */         
/* 496 */         if (isAGroup[j]) {
/*     */           
/* 498 */           PMTListItem child = new PMTListItem(permitted[j], pIds[j], groupCheckboxes, allowed[j]);
/* 499 */           this.allowedList.addTreeListItem(child, nodeAllowed);
/*     */         }
/*     */         else {
/*     */           
/* 503 */           PMTListItem child = new PMTListItem(permitted[j], pIds[j], normalCheckboxes, allowed[j]);
/* 504 */           this.allowedList.addTreeListItem(child, nodeAllowed);
/*     */         } 
/*     */       } 
/*     */     }
/* 508 */     hud.showPermissionManagementWindow();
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
/*     */   public void manuallyAddReply(String playerName, long id) {
/* 522 */     if (id == -10L) {
/*     */ 
/*     */       
/* 525 */       showError("Could not find player '" + playerName + "'.");
/*     */     }
/*     */     else {
/*     */       
/* 529 */       boolean[] uncheckedChild = new boolean[this.cols];
/* 530 */       boolean[] normalCheckboxes = new boolean[this.cols];
/* 531 */       for (int i = 0; i < this.cols; i++) {
/* 532 */         normalCheckboxes[i] = true;
/*     */       }
/* 534 */       PMTListItem child = new PMTListItem(playerName, id, normalCheckboxes, uncheckedChild);
/* 535 */       this.allowedList.addTreeListItem(child, this.nodeManuallyAdded);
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
/*     */   
/*     */   public void applyChangeFail(int qid, String errorMessage) {
/* 549 */     this.qId = qid;
/* 550 */     showError(errorMessage);
/*     */   }
/*     */ 
/*     */   
/*     */   public void showError(String errorMessage) {
/* 555 */     hud.textMessage(":Event", 0.4F, 0.72F, 0.47F, errorMessage);
/* 556 */     setAddText(errorMessage);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void clear() {
/* 565 */     setModified(false);
/* 566 */     this.origName = "";
/* 567 */     this.inputName.setText("");
/* 568 */     this.inputOwner.setText("");
/* 569 */     this.inputAdd.setText("");
/*     */     
/* 571 */     this.buttonApply.setEnabled(false);
/* 572 */     this.isOwner = false;
/* 573 */     this.showManage = false;
/* 574 */     this.isManaged = false;
/* 575 */     this.canChangeOwner = false;
/* 576 */     this.ownerName = "";
/* 577 */     this.hasWarning = false;
/* 578 */     setAddText("");
/* 579 */     this.allowedList.clear();
/* 580 */     this.nodeManuallyAdded = null;
/*     */   }
/*     */ 
/*     */   
/*     */   private void setAddText(String newText) {
/* 585 */     this.textAdd.removeAllLines();
/*     */     
/* 587 */     if (newText.length() > 0) {
/*     */       
/* 589 */       this.textAdd.addLine(newText, this.colourOrange[0], this.colourOrange[1], this.colourOrange[2]);
/* 590 */       this.errortimer = 120;
/*     */     } else {
/*     */       
/* 593 */       this.textAdd.addLine("player to list.");
/*     */     } 
/*     */   }
/*     */   
/*     */   private void setWarningText(String newText) {
/* 598 */     this.textWarning.removeAllLines();
/* 599 */     this.textWarning.text = TextFont.getAchievementText();
/* 600 */     this.textWarning.addLine(newText, this.colourError[0], this.colourError[1], this.colourError[2]);
/* 601 */     this.optionalWarning = new WurmDecorator(this.textWarning);
/* 602 */     this.optionalWarning.align = 3;
/* 603 */     this.optionalWarning.performLayout();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void makeTopPanel(String newName) {
/* 609 */     makeOwnerPanel(newName);
/* 610 */     this.panelTop.removeAllComponents();
/* 611 */     this.panelTop.addComponent(new WurmPanel(5, 5, false));
/* 612 */     this.panelTop.addComponent(this.borderPanelOwner);
/* 613 */     if (this.hasWarning)
/* 614 */       this.panelTop.addComponent(this.optionalWarning); 
/* 615 */     this.panelTop.addComponent(this.panelAddPlayer);
/* 616 */     this.panelTop.addComponent(this.borderPanelApply);
/* 617 */     this.panelTop.componentResized();
/*     */   }
/*     */ 
/*     */   
/*     */   private boolean anyOutstandingChanges() {
/* 622 */     return this.modified;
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
/*     */   protected void closePressed() {
/* 634 */     if (anyOutstandingChanges()) {
/*     */       
/* 636 */       closeConfirmWindow();
/* 637 */       this.confirmWindow = new ConfirmWindow(this, "You have outstanding changes", "Are you sure you want to discard them?");
/* 638 */       this.confirming = this;
/*     */       return;
/*     */     } 
/* 641 */     close();
/*     */   }
/*     */ 
/*     */   
/*     */   public void hide() {
/* 646 */     close();
/*     */   }
/*     */ 
/*     */   
/*     */   private void close() {
/* 651 */     clear();
/* 652 */     closeConfirmWindow();
/* 653 */     hud.hidePermissionManagementWindow();
/*     */   }
/*     */ 
/*     */   
/*     */   private void closeConfirmWindow() {
/* 658 */     if (this.confirmWindow != null) {
/*     */       
/* 660 */       this.confirmWindow.close();
/* 661 */       this.confirmWindow = null;
/* 662 */       this.confirming = null;
/*     */     } 
/* 664 */     this.checkBoxManage.closeConfirmWindow();
/*     */   }
/*     */ 
/*     */   
/*     */   void setModified(boolean change) {
/* 669 */     this.buttonApply.setEnabled(change);
/* 670 */     this.modified = change;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void buttonClicked(WButton button) {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void confirmed() {
/* 682 */     if (this.confirming instanceof WButton) {
/*     */       
/* 684 */       WButton button = (WButton)this.confirming;
/* 685 */       processButtonPressed(button);
/*     */     }
/* 687 */     else if (this.confirming instanceof WWindow) {
/*     */       
/* 689 */       close();
/*     */     } 
/* 691 */     closeConfirmWindow();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void cancelled() {
/* 698 */     closeConfirmWindow();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void gameTick() {
/* 704 */     super.gameTick();
/* 705 */     if (this.errortimer > 0) {
/*     */       
/* 707 */       if (this.errortimer == 1)
/* 708 */         setAddText(""); 
/* 709 */       this.errortimer--;
/*     */     } 
/* 711 */     if (!this.modified && this.isManaged != this.checkBoxManage.checked) {
/* 712 */       setModified(true);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean hasInputField() {
/* 718 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public WurmInputField getInputField() {
/* 724 */     return this.inputAdd;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void handleInput(String input) {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void handleInputChanged(WurmInputField field, String input) {
/* 737 */     setModified(true);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void handleEscape(WurmInputField field) {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void buttonPressed(WButton button) {
/* 749 */     closeConfirmWindow();
/* 750 */     if (button.needsConfirmation() && anyOutstandingChanges()) {
/*     */       
/* 752 */       this.confirmWindow = new ConfirmWindow(this, button.getConfirmMessage(), button.getConfirmQuestion());
/* 753 */       this.confirming = button;
/*     */       return;
/*     */     } 
/* 756 */     processButtonPressed(button);
/*     */   }
/*     */ 
/*     */   
/*     */   private void processButtonPressed(WButton button) {
/* 761 */     if (button.compareTo(this.buttonBack) == 0) {
/*     */       
/* 763 */       hud.getWorld().getServerConnection().sendPermissionsBack(this.qId);
/* 764 */       close();
/*     */     }
/* 766 */     else if (button.compareTo(this.buttonClose) == 0) {
/*     */       
/* 768 */       close();
/*     */     }
/* 770 */     else if (button.compareTo(this.buttonAdd) == 0) {
/*     */       
/* 772 */       String playerToAdd = raiseFirstLetter(this.inputAdd.getText());
/* 773 */       boolean failed = false;
/* 774 */       if (playerToAdd.length() < 3) {
/*     */         
/* 776 */         showError("Name too short '" + playerToAdd + "'.");
/* 777 */         failed = true;
/*     */       }
/* 779 */       else if (containsIllegalCharacters("abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ", playerToAdd)) {
/*     */         
/* 781 */         showError("Illegal name '" + playerToAdd + "'.");
/* 782 */         failed = true;
/*     */       
/*     */       }
/*     */       else {
/*     */         
/* 787 */         WTreeListNode<PMTListItem> rootNode = this.allowedList.getNode(null);
/* 788 */         for (WTreeListNode<PMTListItem> containerNode : rootNode.children) {
/*     */ 
/*     */           
/* 791 */           if (((PMTListItem)containerNode.item).getName().equalsIgnoreCase("Manually Added") || ((PMTListItem)containerNode.item)
/* 792 */             .getName().equalsIgnoreCase("Allowed"))
/*     */           {
/* 794 */             for (WTreeListNode<PMTListItem> playerNode : containerNode.children) {
/*     */ 
/*     */               
/* 797 */               PMTListItem pi = (PMTListItem)playerNode.item;
/* 798 */               if (pi.getName().equalsIgnoreCase(playerToAdd)) {
/*     */ 
/*     */                 
/* 801 */                 showError("Player '" + playerToAdd + "' is already in a Group.");
/* 802 */                 failed = true;
/*     */               } 
/*     */             } 
/*     */           }
/*     */         } 
/*     */       } 
/*     */ 
/*     */       
/* 810 */       if (!failed)
/*     */       {
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 816 */         hud.getWorld().getServerConnection().sendPermissionsAddedManually(playerToAdd);
/*     */       }
/*     */       
/* 819 */       this.inputAdd.setText("");
/*     */     
/*     */     }
/* 822 */     else if (button.compareTo(this.buttonApply) == 0) {
/*     */ 
/*     */ 
/*     */       
/* 826 */       String newName = this.inputName.getText();
/* 827 */       if (containsIllegalCharacters("abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ'- 1234567890.,+/!()", newName)) {
/*     */         
/* 829 */         showError("Illegal new object name '" + newName + "'.");
/*     */         return;
/*     */       } 
/* 832 */       String newOwner = raiseFirstLetter(this.inputOwner.getText());
/* 833 */       if (containsIllegalCharacters("abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ", newOwner)) {
/*     */         
/* 835 */         showError("Illegal new owners name '" + newOwner + "'.");
/*     */         
/*     */         return;
/*     */       } 
/* 839 */       Map<Long, HashSet<Integer>> out = new HashMap<>();
/* 840 */       WTreeListNode<PMTListItem> rootNode = this.allowedList.getNode(null);
/* 841 */       for (WTreeListNode<PMTListItem> containerNode : rootNode.children) {
/*     */ 
/*     */         
/* 844 */         for (WTreeListNode<PMTListItem> playerNode : containerNode.children) {
/*     */ 
/*     */           
/* 847 */           PMTListItem pi = (PMTListItem)playerNode.item;
/* 848 */           int col = 0;
/* 849 */           for (boolean checked : pi.getChecked()) {
/*     */             
/* 851 */             if (checked) {
/*     */               
/* 853 */               Long id = Long.valueOf(pi.getId());
/* 854 */               if (out.containsKey(id)) {
/*     */ 
/*     */                 
/* 857 */                 HashSet<Integer> ticked = out.get(id);
/* 858 */                 ticked.add(Integer.valueOf(col));
/* 859 */                 out.put(id, ticked);
/*     */               
/*     */               }
/*     */               else {
/*     */                 
/* 864 */                 HashSet<Integer> ticked = new HashSet<>();
/* 865 */                 ticked.add(Integer.valueOf(col));
/* 866 */                 out.put(id, ticked);
/*     */               } 
/*     */             } 
/* 869 */             col++;
/*     */           } 
/*     */         } 
/*     */       } 
/* 873 */       long[] pids = new long[out.size()];
/* 874 */       boolean[][] allowed = new boolean[out.size()][this.cols];
/* 875 */       int row = 0;
/*     */       
/* 877 */       for (Map.Entry<Long, HashSet<Integer>> entry : out.entrySet()) {
/*     */         
/* 879 */         pids[row] = ((Long)entry.getKey()).longValue();
/* 880 */         for (Integer i : entry.getValue())
/*     */         {
/* 882 */           allowed[row][i.intValue()] = true;
/*     */         }
/* 884 */         row++;
/*     */       } 
/*     */       
/* 887 */       hud.getWorld().getServerConnection().sendPermissionsApplyChanges(this.qId, newName, newOwner, this.checkBoxManage.checked, pids, allowed);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final String raiseFirstLetter(String oldString) {
/* 894 */     if (oldString.length() == 0)
/* 895 */       return oldString; 
/* 896 */     String lOldString = oldString.toLowerCase();
/* 897 */     String firstLetter = lOldString.substring(0, 1).toUpperCase();
/* 898 */     String newString = firstLetter + lOldString.substring(1, lOldString.length());
/* 899 */     return newString;
/*     */   }
/*     */ 
/*     */   
/*     */   public static final boolean containsIllegalCharacters(String legalChars, String name) {
/* 904 */     char[] chars = name.toCharArray();
/*     */     
/* 906 */     for (char lC : chars) {
/*     */       
/* 908 */       if (legalChars.indexOf(lC) < 0)
/* 909 */         return true; 
/*     */     } 
/* 911 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   private final class PMTListItem
/*     */     extends TreeListItem
/*     */   {
/*     */     final String playerName;
/*     */     final long playerId;
/*     */     final boolean[] colChecked;
/*     */     final boolean isContainer;
/*     */     final boolean[] hasCheckboxes;
/*     */     
/*     */     public PMTListItem(String pName, long pId, boolean[] checkboxes, boolean[] cChecked) {
/* 925 */       this.playerName = pName;
/* 926 */       this.playerId = pId;
/* 927 */       this.colChecked = cChecked;
/* 928 */       this.isContainer = (pId == PermissionManagementWindow.CONTAINER);
/* 929 */       this.hasCheckboxes = checkboxes;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     String getName() {
/* 935 */       return this.playerName;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     String getParameter(int param) {
/* 941 */       return "n/a";
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public boolean getChecked(int param) {
/* 947 */       return this.colChecked[param];
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public void setChecked(int param, boolean checked) {
/* 953 */       this.colChecked[param] = checked;
/* 954 */       PermissionManagementWindow.this.setModified(true);
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean[] getChecked() {
/* 959 */       return this.colChecked;
/*     */     }
/*     */ 
/*     */     
/*     */     public long getId() {
/* 964 */       return this.playerId;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     boolean isContainer() {
/* 970 */       return this.isContainer;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public boolean hasCheckbox(int param) {
/* 976 */       return this.hasCheckboxes[param];
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public void hasCheckbox(int param, boolean hasCheckBox) {
/* 982 */       this.hasCheckboxes[param] = hasCheckBox;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     int compareTo(TreeListItem item, int sortOn) {
/* 989 */       return 0;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\PermissionManagementWindow.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */