/*     */ package com.wurmonline.client.options.keybinding;
/*     */ 
/*     */ import java.awt.Color;
/*     */ import java.awt.event.ActionEvent;
/*     */ import java.awt.event.ActionListener;
/*     */ import java.util.List;
/*     */ import javax.swing.JComboBox;
/*     */ import javax.swing.JLabel;
/*     */ import javax.swing.JOptionPane;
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
/*     */ public class KeybindItem
/*     */   implements ActionListener
/*     */ {
/*     */   private final JLabel name;
/*     */   private final String command;
/*     */   private final JComboBox<KeybindButtons> selectionBox;
/*     */   private final JComboBox<String> modifierSelectionBox;
/*     */   private final JLabel modifier;
/*     */   private final JLabel errorLabel;
/*     */   private String oldModifier;
/*     */   private String oldButton;
/*     */   private String lastSavedModifier;
/*     */   private String lastSavedButton;
/*     */   private final PlayerKeybindCategory category;
/*     */   private boolean hasBeenLoaded;
/*     */   private boolean hasAddedActionListener = false;
/*     */   private boolean hasKeyBindChanged;
/*     */   private boolean isAlreadyInAcionPerformed = false;
/*  45 */   private final String[] options = new String[] { "Yes", "No" };
/*     */   
/*  47 */   private final String[] modifierOptions = new String[] { "", "shift", "ctrl", "alt", "ctrl+alt", "ctrl+shift", "alt+shift", "ctrl+alt+shift" };
/*     */ 
/*     */   
/*     */   public KeybindItem(String displayName, String command, List<KeybindButtons> buttonList, PlayerKeybindCategory category) {
/*  51 */     this.name = new JLabel(displayName + ": ");
/*  52 */     this.command = command;
/*  53 */     this.selectionBox = new JComboBox<>();
/*  54 */     this.modifier = new JLabel("  Modifiers: ");
/*  55 */     this.errorLabel = new JLabel("");
/*  56 */     this.errorLabel.setForeground(Color.RED);
/*  57 */     this.category = category;
/*     */     
/*  59 */     setHasBeenLoaded(false);
/*     */     
/*  61 */     this.oldModifier = "";
/*  62 */     this.oldButton = "";
/*  63 */     this.lastSavedModifier = "";
/*  64 */     this.lastSavedButton = "";
/*     */     
/*  66 */     for (KeybindButtons keyBindbutton : buttonList)
/*     */     {
/*  68 */       this.selectionBox.addItem(keyBindbutton);
/*     */     }
/*     */     
/*  71 */     this.modifierSelectionBox = new JComboBox<>();
/*  72 */     for (int i = 0; i < this.modifierOptions.length; i++)
/*     */     {
/*  74 */       this.modifierSelectionBox.addItem(this.modifierOptions[i]);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void addActionListener() {
/*  80 */     if (!this.hasAddedActionListener) {
/*     */       
/*  82 */       this.selectionBox.addActionListener(this);
/*  83 */       this.modifierSelectionBox.addActionListener(this);
/*  84 */       this.hasAddedActionListener = true;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void removeActionListener() {
/*  90 */     this.selectionBox.removeActionListener(this);
/*  91 */     this.modifierSelectionBox.removeActionListener(this);
/*  92 */     this.hasAddedActionListener = false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public JLabel getName() {
/* 100 */     return this.name;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public JComboBox<KeybindButtons> getSelectionBox() {
/* 108 */     return this.selectionBox;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public JComboBox<String> getModifierSelectionBox() {
/* 116 */     return this.modifierSelectionBox;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public JLabel getModifier() {
/* 124 */     return this.modifier;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getSelectedItem() {
/* 129 */     return ((KeybindButtons)this.selectionBox.getSelectedItem()).getCommandName();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setButton(String button) {
/*     */     try {
/* 136 */       KeybindButtons keybind = KeybindProperties.getEnumFromString(button);
/* 137 */       this.selectionBox.setSelectedItem(keybind);
/*     */     }
/* 139 */     catch (Exception e) {
/*     */       
/* 141 */       System.out.println(e.toString());
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public String getModifierSelectedItem() {
/* 147 */     return (String)getModifierSelectionBox().getSelectedItem();
/*     */   }
/*     */ 
/*     */   
/*     */   public void setModifierSelectionItem(String item) {
/* 152 */     getModifierSelectionBox().setSelectedItem(item);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setModifierSelectionItem(boolean hasAlt, boolean hasCtrl, boolean hasShift) {
/* 157 */     String result = "";
/*     */     
/* 159 */     if (hasCtrl)
/*     */     {
/* 161 */       result = result + "ctrl";
/*     */     }
/*     */     
/* 164 */     if (hasAlt) {
/*     */       
/* 166 */       if (!result.isEmpty())
/*     */       {
/* 168 */         result = result + "+";
/*     */       }
/* 170 */       result = result + "alt";
/*     */     } 
/*     */     
/* 173 */     if (hasShift) {
/*     */       
/* 175 */       if (!result.isEmpty())
/*     */       {
/* 177 */         result = result + "+";
/*     */       }
/* 179 */       result = result + "shift";
/*     */     } 
/*     */     
/* 182 */     getModifierSelectionBox().setSelectedItem(result);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setOldValues() {
/* 187 */     this.oldModifier = getModifierSelectedItem();
/* 188 */     this.oldButton = getSelectedItem();
/*     */   }
/*     */ 
/*     */   
/*     */   public void setLastSavedValues() {
/* 193 */     this.lastSavedModifier = getModifierSelectedItem();
/* 194 */     this.lastSavedButton = getSelectedItem();
/*     */   }
/*     */ 
/*     */   
/*     */   public String getBindingText() {
/* 199 */     if (getSelectedItem().isEmpty())
/*     */     {
/* 201 */       return "";
/*     */     }
/*     */     
/* 204 */     if (this.command.contains("quit") && "F12".equals(getSelectedItem()))
/*     */     {
/* 206 */       return "";
/*     */     }
/*     */     
/* 209 */     String result = "bind ";
/*     */     
/* 211 */     if (!getModifierSelectedItem().isEmpty())
/*     */     {
/* 213 */       result = result + getModifierSelectedItem() + "+";
/*     */     }
/*     */     
/* 216 */     result = result + getSelectedItem() + " " + this.command;
/*     */     
/* 218 */     return result;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean hasChanged() {
/* 223 */     return this.hasKeyBindChanged;
/*     */   }
/*     */ 
/*     */   
/*     */   public void calculateIfKeybindHasChanged() {
/* 228 */     String otherModifier = getModifierSelectedItem();
/* 229 */     if (!this.oldModifier.equals(otherModifier)) {
/*     */       
/* 231 */       this.hasKeyBindChanged = true;
/*     */     }
/* 233 */     else if (this.oldButton != getSelectedItem()) {
/*     */       
/* 235 */       this.hasKeyBindChanged = true;
/*     */     }
/*     */     else {
/*     */       
/* 239 */       this.hasKeyBindChanged = false;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void setHasKeyBindChanged(boolean hasKeyBindChanged) {
/* 245 */     this.hasKeyBindChanged = hasKeyBindChanged;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isHasBeenLoaded() {
/* 253 */     return this.hasBeenLoaded;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setHasBeenLoaded(boolean hasBeenLoaded) {
/* 261 */     this.hasBeenLoaded = hasBeenLoaded;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getCommand() {
/* 269 */     return this.command;
/*     */   }
/*     */ 
/*     */   
/*     */   public final String getLastSavedModifier() {
/* 274 */     return this.lastSavedModifier;
/*     */   }
/*     */ 
/*     */   
/*     */   public final String getLastSavedButton() {
/* 279 */     return this.lastSavedButton;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void resetToOldValues() {
/* 287 */     setModifierSelectionItem(this.oldModifier);
/* 288 */     setButton(this.oldButton);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void resetToLastSavedValues() {
/* 296 */     setModifierSelectionItem(this.lastSavedModifier);
/* 297 */     setButton(this.lastSavedButton);
/* 298 */     setHasKeyBindChanged(false);
/*     */   }
/*     */ 
/*     */   
/*     */   public void reset() {
/* 303 */     setModifierSelectionItem("");
/* 304 */     setButton("");
/*     */     
/* 306 */     this.oldButton = "";
/* 307 */     this.oldModifier = "";
/* 308 */     this.lastSavedButton = "";
/* 309 */     this.lastSavedButton = "";
/*     */     
/* 311 */     setHasBeenLoaded(false);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public JLabel getErrorLabel() {
/* 319 */     return this.errorLabel;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setErrorLabelText(String errorText) {
/* 324 */     this.errorLabel.setText(errorText);
/*     */   }
/*     */ 
/*     */   
/*     */   public PlayerKeybindCategory getCategory() {
/* 329 */     return this.category;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionPerformed(ActionEvent e) {
/* 336 */     if (this.isAlreadyInAcionPerformed) {
/*     */       return;
/*     */     }
/*     */ 
/*     */     
/* 341 */     this.isAlreadyInAcionPerformed = true;
/*     */ 
/*     */     
/* 344 */     KeybindItem equalItem = KeybindProperties.getEqualKeys(this);
/*     */ 
/*     */     
/* 347 */     if (equalItem != null) {
/*     */ 
/*     */       
/* 350 */       int result = addChangeQuestionPopUp(equalItem);
/*     */       
/* 352 */       if (result == 0) {
/*     */ 
/*     */         
/* 355 */         equalItem.setButton("");
/* 356 */         equalItem.getModifierSelectionBox().setSelectedItem("");
/* 357 */         equalItem.setOldValues();
/* 358 */         equalItem.calculateIfKeybindHasChanged();
/*     */       }
/*     */       else {
/*     */         
/* 362 */         setButton(this.oldButton);
/* 363 */         setModifierSelectionItem(this.oldModifier);
/*     */       } 
/*     */     } 
/*     */     
/* 367 */     calculateIfKeybindHasChanged();
/* 368 */     setOldValues();
/*     */     
/* 370 */     this.isAlreadyInAcionPerformed = false;
/*     */   }
/*     */ 
/*     */   
/*     */   private int addChangeQuestionPopUp(KeybindItem equalItem) {
/* 375 */     String popUpDescription = "";
/* 376 */     popUpDescription = popUpDescription + getModifierSelectedItem();
/* 377 */     popUpDescription = popUpDescription + equalItem.getSelectedItem() + " is already bound to " + equalItem.getName().getText() + " do you want to change it anyway?";
/*     */ 
/*     */     
/* 380 */     int result = JOptionPane.showOptionDialog(null, new String[] { popUpDescription }, "Conflicting keybind", -1, 3, null, (Object[])this.options, this.options[0]);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 386 */     return result;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\options\keybinding\KeybindItem.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */