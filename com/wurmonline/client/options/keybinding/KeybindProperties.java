/*     */ package com.wurmonline.client.options.keybinding;
/*     */ 
/*     */ import com.wurmonline.client.console.WurmConsole;
/*     */ import com.wurmonline.client.util.Computer;
/*     */ import com.wurmonline.shared.util.IoUtilities;
/*     */ import java.io.BufferedReader;
/*     */ import java.io.File;
/*     */ import java.io.FileInputStream;
/*     */ import java.io.FileNotFoundException;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStreamReader;
/*     */ import java.io.PrintStream;
/*     */ import java.util.Arrays;
/*     */ import java.util.Collection;
/*     */ import java.util.LinkedHashMap;
/*     */ import java.util.List;
/*     */ import java.util.Locale;
/*     */ import java.util.Map;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class KeybindProperties
/*     */ {
/*  27 */   private static final List<KeybindButtons> buttonList = Arrays.asList(KeybindButtons.values());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  33 */   private static final Map<String, KeybindItem> keybindItemList = new LinkedHashMap<>();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  39 */   private static final Map<String, KeybindItem> AdditionalKeybindItemList = new LinkedHashMap<>();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  45 */   private static final Map<String, KeybindItem> keybindSpecialItemList = new LinkedHashMap<>();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  50 */   private static final Map<String, String> customButtonKeybindItemList = new LinkedHashMap<>();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static boolean isInitialized = false;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static boolean shouldSaveKeybinds = false;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static void initialize() {
/*  66 */     List<PlayerKeybind> list = Arrays.asList(PlayerKeybind.values());
/*  67 */     for (PlayerKeybind playerKeyBindings : list) {
/*     */       
/*  69 */       KeybindItem item = new KeybindItem(playerKeyBindings.getDisplayName(), playerKeyBindings.getCommand(), buttonList, playerKeyBindings.getCategory());
/*  70 */       keybindItemList.put(playerKeyBindings.getCommand().toUpperCase(Locale.ENGLISH), item);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static Map<String, KeybindItem> getKeybindItemList() {
/*  76 */     if (!isInitialized) {
/*     */       
/*  78 */       initialize();
/*  79 */       isInitialized = true;
/*     */     } 
/*     */     
/*  82 */     return keybindItemList;
/*     */   }
/*     */ 
/*     */   
/*     */   public static void loadKeybindings(File scriptFile) {
/*  87 */     if (!isInitialized) {
/*     */       
/*  89 */       initialize();
/*  90 */       isInitialized = true;
/*     */     } 
/*     */ 
/*     */     
/*  94 */     for (Map.Entry<String, KeybindItem> iterator : keybindItemList.entrySet()) {
/*     */       
/*  96 */       KeybindItem item = iterator.getValue();
/*  97 */       item.removeActionListener();
/*     */     } 
/*     */     
/* 100 */     String cleanFilename = Computer.filterUsername(scriptFile.toString());
/*     */     
/* 102 */     if (!scriptFile.exists()) {
/*     */       
/* 104 */       System.out.println("Not executing " + cleanFilename + " because it doesn't exist.");
/*     */     }
/*     */     else {
/*     */       
/* 108 */       System.out.println("Executing " + cleanFilename);
/* 109 */       BufferedReader br = null;
/*     */ 
/*     */       
/*     */       try {
/* 113 */         br = new BufferedReader(new InputStreamReader(new FileInputStream(scriptFile)));
/* 114 */         String line = "";
/* 115 */         while ((line = br.readLine()) != null)
/*     */         {
/* 117 */           handleInput(line);
/*     */         }
/*     */       }
/* 120 */       catch (IOException e) {
/*     */         
/* 122 */         System.out.println("Error executing " + cleanFilename + ": " + e.toString());
/*     */       }
/*     */       finally {
/*     */         
/* 126 */         IoUtilities.closeClosable(br);
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 131 */     for (Map.Entry<String, KeybindItem> iterator : keybindItemList.entrySet()) {
/*     */       
/* 133 */       KeybindItem item = iterator.getValue();
/* 134 */       item.addActionListener();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static void handleInput(String input) {
/* 141 */     if (input.startsWith("//") || input.startsWith("#")) {
/*     */       return;
/*     */     }
/*     */ 
/*     */     
/* 146 */     String[] commands = input.split(";");
/* 147 */     int len = commands.length;
/* 148 */     if (len > 3) {
/*     */       
/* 150 */       len = 3;
/* 151 */       System.out.println("More than three commands per line is not supported.");
/*     */     } 
/*     */     
/* 154 */     for (int i = 0; i < len; i++) {
/*     */       
/* 156 */       boolean isRegularKeybind = true;
/* 157 */       String command = commands[i].trim();
/*     */ 
/*     */       
/* 160 */       if (command.length() != 0) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 166 */         String[] data = input.split("\\s+");
/*     */ 
/*     */         
/* 169 */         if (data.length > 2) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 175 */           String button = data[1];
/*     */ 
/*     */           
/* 178 */           String action = "";
/* 179 */           for (int j = 2; j < data.length; j++) {
/*     */             
/* 181 */             action = action + data[j];
/* 182 */             action = action + " ";
/*     */           } 
/* 184 */           action = action.trim();
/*     */ 
/*     */           
/* 187 */           if (action != null)
/*     */           {
/* 189 */             if (action.contains("toggle firstpersonmode"))
/*     */             {
/* 191 */               action = PlayerKeybind.TOGGLE_FREE_LOOK_MODE.getCommand();
/*     */             }
/*     */           }
/*     */ 
/*     */           
/* 196 */           String[] keyParts = button.toUpperCase(Locale.ENGLISH).split("[-+]");
/*     */ 
/*     */           
/* 199 */           if (shouldWeLoadAsCustomButtonKeybind(button, keyParts)) {
/*     */ 
/*     */             
/* 202 */             customButtonKeybindItemList.put(button, "bind " + button + " " + action);
/*     */             
/*     */             return;
/*     */           } 
/* 206 */           KeybindItem keybindItem = keybindItemList.get(action.toUpperCase(Locale.ENGLISH));
/* 207 */           if (keybindItem != null) {
/*     */ 
/*     */             
/* 210 */             if (!keybindItem.isHasBeenLoaded())
/*     */             {
/*     */               
/* 213 */               loadKeybind(keybindItem, keyParts, button);
/* 214 */               keybindItem.setHasBeenLoaded(true);
/*     */             }
/*     */             else
/*     */             {
/* 218 */               loadAdditionalKeybind(keybindItem, keyParts, button);
/*     */             }
/*     */           
/*     */           }
/*     */           else {
/*     */             
/* 224 */             isRegularKeybind = false;
/*     */           } 
/*     */           
/* 227 */           if (!isRegularKeybind)
/*     */           {
/* 229 */             loadCustomKeybind(keyParts, button, action); } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private static boolean shouldWeLoadAsCustomButtonKeybind(String button, String[] keyParts) {
/* 236 */     if (keyParts.length > 1) {
/*     */       
/* 238 */       KeybindButtons resultKeybind = getEnumFromString(keyParts[keyParts.length - 1]);
/* 239 */       if (resultKeybind == KeybindButtons.Empty)
/*     */       {
/* 241 */         return true;
/*     */       }
/*     */     }
/*     */     else {
/*     */       
/* 246 */       KeybindButtons resultKeybind = getEnumFromString(button);
/* 247 */       if (resultKeybind == KeybindButtons.Empty)
/*     */       {
/* 249 */         return true;
/*     */       }
/*     */     } 
/*     */     
/* 253 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static void loadAdditionalKeybind(KeybindItem keybindItem, String[] keyParts, String button) {
/* 264 */     KeybindItem newKeybindItem = new KeybindItem(keybindItem.getName().getText(), keybindItem.getCommand(), buttonList, PlayerKeybindCategory.ADDITIONAL);
/* 265 */     loadKeybind(newKeybindItem, keyParts, button);
/*     */     
/* 267 */     AdditionalKeybindItemList.put(button, newKeybindItem);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static void loadCustomKeybind(String[] keyParts, String button, String action) {
/* 278 */     KeybindItem keybindItem = new KeybindItem(action, action, buttonList, PlayerKeybindCategory.CUSTOM);
/* 279 */     loadKeybind(keybindItem, keyParts, button);
/*     */     
/* 281 */     keybindSpecialItemList.put(action, keybindItem);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static void loadKeybind(KeybindItem keybindItem, String[] keyParts, String button) {
/* 287 */     if (keyParts.length == 1) {
/*     */       
/* 289 */       keybindItem.setButton(button);
/* 290 */       keybindItem.setOldValues();
/* 291 */       keybindItem.setLastSavedValues();
/* 292 */       keybindItem.setHasKeyBindChanged(false);
/*     */     }
/*     */     else {
/*     */       
/* 296 */       boolean hasCtrl = false;
/* 297 */       boolean hasAlt = false;
/* 298 */       boolean hasShift = false;
/*     */       
/* 300 */       for (int j = 0; j < keyParts.length; j++) {
/*     */         
/* 302 */         if (keyParts[j].toLowerCase(Locale.ENGLISH).equals("alt")) {
/*     */           
/* 304 */           hasAlt = true;
/*     */         }
/* 306 */         else if (keyParts[j].toLowerCase(Locale.ENGLISH).equals("ctrl")) {
/*     */           
/* 308 */           hasCtrl = true;
/*     */         }
/* 310 */         else if (keyParts[j].toLowerCase(Locale.ENGLISH).equals("shift")) {
/*     */           
/* 312 */           hasShift = true;
/*     */         } 
/*     */       } 
/*     */ 
/*     */       
/* 317 */       keybindItem.setButton(keyParts[keyParts.length - 1]);
/* 318 */       keybindItem.setModifierSelectionItem(hasAlt, hasCtrl, hasShift);
/* 319 */       keybindItem.setOldValues();
/* 320 */       keybindItem.setLastSavedValues();
/* 321 */       keybindItem.setHasKeyBindChanged(false);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static void saveInGame(WurmConsole console) {
/* 327 */     checkForEqualKeys();
/*     */     
/* 329 */     for (Map.Entry<String, KeybindItem> iterator : keybindItemList.entrySet()) {
/*     */       
/* 331 */       KeybindItem keybind = iterator.getValue();
/*     */ 
/*     */       
/* 334 */       if (keybind.hasChanged()) {
/*     */         
/* 336 */         String bindingText = keybind.getBindingText();
/*     */ 
/*     */         
/* 339 */         if (!bindingText.isEmpty()) {
/*     */ 
/*     */           
/* 342 */           console.removeKeybinding(keybind.getLastSavedButton(), keybind.getLastSavedModifier(), keybind.getCommand());
/*     */ 
/*     */ 
/*     */           
/* 346 */           console.handleInput(bindingText, true);
/*     */ 
/*     */           
/* 349 */           keybind.setLastSavedValues();
/* 350 */           keybind.setOldValues();
/* 351 */           keybind.setHasKeyBindChanged(false);
/*     */ 
/*     */           
/*     */           continue;
/*     */         } 
/*     */         
/* 357 */         console.removeKeybinding(keybind.getLastSavedButton(), keybind.getLastSavedModifier(), keybind.getCommand());
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 363 */     console.saveKeyBindings();
/*     */   }
/*     */ 
/*     */   
/*     */   public static void saveKeyBindingsToFile(File scriptFile) {
/* 368 */     checkForEqualKeys();
/*     */     
/* 370 */     String cleanFilename = Computer.filterUsername(scriptFile.toString());
/*     */     
/* 372 */     if (!scriptFile.exists()) {
/*     */       
/* 374 */       System.out.println("Not saving " + cleanFilename + " because it doesn't exist.");
/*     */       
/*     */       return;
/*     */     } 
/*     */     
/*     */     try {
/* 380 */       PrintStream ps = new PrintStream(scriptFile);
/* 381 */       ps.println("// This file contains your saved key bindings, DO NOT EDIT IT.");
/* 382 */       ps.println("// The contents are replaced with your active keybinds every time you quit the game.");
/* 383 */       ps.println("// If you want to add a new key binding, use bind in the game console instead.");
/* 384 */       ps.println("// Use autorun.txt for non-bind commands that should run on game start.");
/* 385 */       ps.println("");
/* 386 */       ps.println("// This file will be automatically created with default values if it is missing.");
/* 387 */       ps.println("// So if you ever manage to mess up this file, just delete it to get a clean one.");
/*     */ 
/*     */       
/* 390 */       saveKeybind(ps, keybindItemList.values());
/*     */ 
/*     */       
/* 393 */       saveKeybind(ps, AdditionalKeybindItemList.values());
/*     */ 
/*     */       
/* 396 */       saveKeybind(ps, keybindSpecialItemList.values());
/*     */ 
/*     */       
/* 399 */       saveCustomButtonKeybind(ps);
/*     */       
/* 401 */       ps.close();
/*     */       
/* 403 */       System.out.println("Keybindings saved.");
/*     */     }
/* 405 */     catch (FileNotFoundException e) {
/*     */       
/* 407 */       System.out.println("Unable to save binds to " + scriptFile);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private static void saveKeybind(PrintStream ps, Collection<KeybindItem> values) {
/* 413 */     for (KeybindItem item : values) {
/*     */       
/* 415 */       if (!item.getBindingText().isEmpty())
/*     */       {
/* 417 */         ps.println(item.getBindingText());
/*     */       }
/*     */       
/* 420 */       item.setLastSavedValues();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private static void saveCustomButtonKeybind(PrintStream ps) {
/* 426 */     for (String binding : customButtonKeybindItemList.values()) {
/*     */       
/* 428 */       if (!binding.isEmpty())
/*     */       {
/* 430 */         ps.println(binding);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean isShouldSaveKeybinds() {
/* 440 */     return shouldSaveKeybinds;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void setShouldSaveKeybinds(boolean shouldSaveKeybinds) {
/* 448 */     KeybindProperties.shouldSaveKeybinds = shouldSaveKeybinds;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean hasKeybindsChange() {
/* 457 */     for (Map.Entry<String, KeybindItem> iterator : keybindItemList.entrySet()) {
/*     */       
/* 459 */       KeybindItem keybind = iterator.getValue();
/*     */       
/* 461 */       if (keybind.hasChanged())
/*     */       {
/* 463 */         return true;
/*     */       }
/*     */     } 
/*     */     
/* 467 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void resetKeybinds() {
/* 475 */     for (Map.Entry<String, KeybindItem> iterator : keybindItemList.entrySet()) {
/*     */       
/* 477 */       KeybindItem keybind = iterator.getValue();
/* 478 */       if (keybind.hasChanged())
/*     */       {
/* 480 */         keybind.resetToLastSavedValues();
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void resetToDefault() {
/* 490 */     for (Map.Entry<String, KeybindItem> iterator : keybindItemList.entrySet()) {
/*     */       
/* 492 */       KeybindItem keybind = iterator.getValue();
/*     */ 
/*     */       
/* 495 */       keybind.removeActionListener();
/*     */       
/* 497 */       keybind.reset();
/*     */ 
/*     */       
/* 500 */       keybind.addActionListener();
/*     */     } 
/*     */     
/* 503 */     AdditionalKeybindItemList.clear();
/* 504 */     keybindSpecialItemList.clear();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static void checkForEqualKeys() {
/* 512 */     for (Map.Entry<String, KeybindItem> iterator : keybindItemList.entrySet()) {
/*     */       
/* 514 */       KeybindItem equalToThisItem = iterator.getValue();
/*     */       
/* 516 */       String button = equalToThisItem.getSelectedItem();
/* 517 */       String modifier = equalToThisItem.getModifierSelectedItem();
/*     */       
/* 519 */       for (Map.Entry<String, KeybindItem> iterator1 : keybindItemList.entrySet()) {
/*     */         
/* 521 */         KeybindItem item1 = iterator1.getValue();
/*     */ 
/*     */         
/* 524 */         if (equalToThisItem.equals(item1)) {
/*     */           continue;
/*     */         }
/*     */ 
/*     */ 
/*     */         
/* 530 */         if (button.isEmpty()) {
/*     */           continue;
/*     */         }
/*     */ 
/*     */         
/* 535 */         String button1 = item1.getSelectedItem();
/* 536 */         String modifier1 = item1.getModifierSelectedItem();
/*     */ 
/*     */         
/* 539 */         if (button.equals(button1) && modifier
/* 540 */           .equals(modifier1)) {
/*     */           
/* 542 */           item1.setButton("");
/* 543 */           item1.getModifierSelectionBox().setSelectedItem("");
/* 544 */           item1.setOldValues();
/* 545 */           item1.calculateIfKeybindHasChanged();
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected static KeybindItem getEqualKeys(KeybindItem equalToThisItem) {
/* 557 */     String button = equalToThisItem.getSelectedItem();
/* 558 */     String modifier = equalToThisItem.getModifierSelectedItem();
/*     */     
/* 560 */     for (Map.Entry<String, KeybindItem> iterator1 : keybindItemList.entrySet()) {
/*     */       
/* 562 */       KeybindItem item1 = iterator1.getValue();
/*     */ 
/*     */       
/* 565 */       if (equalToThisItem.equals(item1)) {
/*     */         continue;
/*     */       }
/*     */ 
/*     */       
/* 570 */       if (button.isEmpty()) {
/*     */         continue;
/*     */       }
/*     */ 
/*     */       
/* 575 */       String button1 = item1.getSelectedItem();
/* 576 */       String modifier1 = item1.getModifierSelectedItem();
/*     */       
/* 578 */       if (button.equals(button1) && modifier
/* 579 */         .equals(modifier1))
/*     */       {
/* 581 */         return item1;
/*     */       }
/*     */     } 
/*     */     
/* 585 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   protected static KeybindButtons getEnumFromString(String button) {
/* 590 */     for (KeybindButtons keybindButtons : buttonList) {
/*     */       
/* 592 */       if (keybindButtons.getCommandName().toUpperCase(Locale.ENGLISH).equals(button.toUpperCase(Locale.ENGLISH)))
/*     */       {
/* 594 */         return keybindButtons;
/*     */       }
/*     */     } 
/* 597 */     System.out.println("Cant find " + button);
/* 598 */     return KeybindButtons.Empty;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void UpdateKeybind(String key, String action) {
/* 608 */     if (!action.isEmpty()) {
/*     */       
/* 610 */       KeybindItem keybindItem = keybindItemList.get(action.toUpperCase(Locale.ENGLISH));
/* 611 */       if (keybindItem != null) {
/*     */ 
/*     */         
/* 614 */         String[] keyParts = key.toUpperCase(Locale.ENGLISH).split("[-+]");
/*     */ 
/*     */         
/* 617 */         keybindItem.removeActionListener();
/*     */ 
/*     */         
/* 620 */         loadKeybind(keybindItem, keyParts, key);
/*     */ 
/*     */         
/* 623 */         keybindItem.addActionListener();
/*     */ 
/*     */         
/* 626 */         KeybindItem keybindToRemove = getEqualKeys(keybindItem);
/* 627 */         if (keybindToRemove != null) {
/*     */           
/* 629 */           keybindToRemove.setButton("");
/* 630 */           keybindToRemove.getModifierSelectionBox().setSelectedItem("");
/* 631 */           keybindToRemove.setOldValues();
/* 632 */           keybindToRemove.calculateIfKeybindHasChanged();
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\options\keybinding\KeybindProperties.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */