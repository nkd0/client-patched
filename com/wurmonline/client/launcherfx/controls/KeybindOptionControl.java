/*     */ package com.wurmonline.client.launcherfx.controls;
/*     */ 
/*     */ import com.wurmonline.client.launcherfx.WurmSettingsFX;
/*     */ import com.wurmonline.client.options.keybinding.KeybindButtons;
/*     */ import com.wurmonline.client.options.keybinding.PlayerKeybind;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Arrays;
/*     */ import java.util.List;
/*     */ import java.util.Locale;
/*     */ import javafx.beans.value.ChangeListener;
/*     */ import javafx.beans.value.ObservableValue;
/*     */ import javafx.geometry.Pos;
/*     */ import javafx.scene.Node;
/*     */ import javafx.scene.control.Alert;
/*     */ import javafx.scene.control.ComboBox;
/*     */ import javafx.scene.control.Label;
/*     */ import javafx.scene.layout.HBox;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class KeybindOptionControl
/*     */   extends OptionControl<PlayerKeybind>
/*     */ {
/*  24 */   private static final List<KeybindButtons> buttonList = Arrays.asList(KeybindButtons.values());
/*     */   
/*  26 */   private static final String[] modifierOptions = new String[] { "", "SHIFT", "CTRL", "ALT", "CTRL+ALT", "CTRL+SHIFT", "ALT+SHIFT", "CTRL+ALT+SHIFT" };
/*     */   
/*  28 */   private static ArrayList<String> numberKeys = new ArrayList<>();
/*     */   
/*     */   static {
/*  31 */     for (int i = 0; i < 10; i++) {
/*  32 */       numberKeys.add(String.valueOf(i));
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   private final HBox box;
/*     */   private final ComboBox<KeybindButtons> keyCombo;
/*     */   private final ComboBox<String> modifierCombo;
/*     */   private String defaultKey;
/*     */   private String defaultModifier;
/*     */   private boolean settingDefaults = false;
/*     */   
/*     */   public KeybindOptionControl(PlayerKeybind option) {
/*  45 */     super(option, option.getDisplayName(), null, true);
/*  46 */     this.keyCombo = new ComboBox();
/*  47 */     this.keyCombo.getItems().addAll((Object[])KeybindButtons.values());
/*     */     
/*  49 */     Label modifierLabel = new Label(" Mod ");
/*     */     
/*  51 */     this.modifierCombo = new ComboBox();
/*  52 */     this.modifierCombo.getItems().addAll((Object[])modifierOptions);
/*     */     
/*  54 */     this.keyCombo.valueProperty().addListener(new ChangeListener<KeybindButtons>()
/*     */         {
/*     */           public void changed(ObservableValue<? extends KeybindButtons> observable, KeybindButtons oldValue, KeybindButtons newValue)
/*     */           {
/*  58 */             KeybindOptionControl.this.checkExistingKeybinds();
/*     */           }
/*     */         });
/*     */     
/*  62 */     this.modifierCombo.valueProperty().addListener(new ChangeListener<String>()
/*     */         {
/*     */           public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
/*  65 */             KeybindOptionControl.this.checkExistingKeybinds();
/*     */           }
/*     */         });
/*     */     
/*  69 */     this.box = new HBox();
/*  70 */     this.box.setPrefWidth(Double.MAX_VALUE);
/*  71 */     this.box.getChildren().addAll((Object[])new Node[] { (Node)this.keyCombo, (Node)modifierLabel, (Node)this.modifierCombo });
/*  72 */     this.box.setAlignment(Pos.CENTER);
/*     */   }
/*     */ 
/*     */   
/*     */   private void checkExistingKeybinds() {
/*  77 */     if (this.settingDefaults || getKeyString() == null) {
/*     */       return;
/*     */     }
/*  80 */     String existingBind = WurmSettingsFX.isDuplicateKeybind(getKeyString());
/*  81 */     if (existingBind != null && !existingBind.equals(this.option.getCommand())) {
/*     */       
/*  83 */       Alert alert = new Alert(Alert.AlertType.WARNING);
/*  84 */       alert.setTitle("Keybind Duplication: " + this.option.getCommand());
/*  85 */       alert.setHeaderText(null);
/*  86 */       alert.setContentText("Keybind with the key " + getKeyString() + " already exists for " + existingBind + ". Please correct this before saving or one of these will not save correctly.");
/*     */ 
/*     */       
/*  89 */       alert.showAndWait();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private String getBindingText() {
/*  95 */     if (this.keyCombo.getValue() == null) {
/*  96 */       return "";
/*     */     }
/*  98 */     String result = "bind ";
/*     */     
/* 100 */     if (this.modifierCombo.getValue() != null && !((String)this.modifierCombo.getValue()).equals(""))
/*     */     {
/* 102 */       result = result + (String)this.modifierCombo.getValue() + "+";
/*     */     }
/*     */     
/* 105 */     result = result + this.keyCombo.getValue() + " " + this.option.getCommand();
/*     */     
/* 107 */     return result;
/*     */   }
/*     */ 
/*     */   
/*     */   private String getKeyString() {
/* 112 */     if (this.keyCombo.getValue() == null || ((KeybindButtons)this.keyCombo.getValue()).getCommandName().equals("")) {
/* 113 */       return null;
/*     */     }
/* 115 */     String key = "";
/*     */     
/* 117 */     if (this.modifierCombo.getValue() != null && !((String)this.modifierCombo.getValue()).equals("")) {
/* 118 */       key = key + (String)this.modifierCombo.getValue() + "+";
/*     */     }
/* 120 */     key = key + this.keyCombo.getValue();
/*     */     
/* 122 */     return key;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Node getControl() {
/* 128 */     return (Node)this.box;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveChanges() {
/* 134 */     if (getKeyString() == null) {
/*     */       
/* 136 */       WurmSettingsFX.removeKeybind(this.option.getCommand());
/*     */       
/*     */       return;
/*     */     } 
/* 140 */     if (!WurmSettingsFX.addKeybind(this.option.getCommand(), getKeyString(), true)) {
/* 141 */       System.out.println("Keybinds UI: Failed to set keybind due to duplicates: " + getBindingText());
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void setToDefault() {
/* 147 */     this.settingDefaults = true;
/*     */     
/* 149 */     String key = WurmSettingsFX.getKeybind(this.option.getCommand());
/* 150 */     if (key != null) {
/*     */       
/* 152 */       String[] keyParts = key.toUpperCase(Locale.ENGLISH).split("[-+]");
/*     */       
/* 154 */       this.defaultKey = keyParts[keyParts.length - 1];
/* 155 */       if (keyParts.length > 1) {
/*     */         
/* 157 */         this.defaultModifier = "";
/* 158 */         for (int i = 0; i < keyParts.length - 1; i++) {
/*     */           
/* 160 */           this.defaultModifier += keyParts[i];
/* 161 */           if (i + 1 < keyParts.length - 1) {
/* 162 */             this.defaultModifier += "+";
/*     */           }
/*     */         } 
/*     */       } 
/*     */ 
/*     */       
/*     */       try {
/* 169 */         boolean numKey = false;
/* 170 */         if (numberKeys.contains(this.defaultKey)) {
/*     */           
/* 172 */           this.defaultKey = "KEY" + this.defaultKey;
/* 173 */           numKey = true;
/*     */         } 
/*     */         
/* 176 */         for (KeybindButtons temp : buttonList) {
/*     */           
/* 178 */           if (temp.getCommandName().equalsIgnoreCase(numKey ? this.defaultKey.substring(3) : this.defaultKey)) {
/*     */             
/* 180 */             this.keyCombo.setValue(temp);
/*     */             
/*     */             break;
/*     */           } 
/*     */         } 
/* 185 */         this.modifierCombo.setValue(this.defaultModifier);
/*     */       }
/* 187 */       catch (Exception e) {
/*     */         
/* 189 */         System.out.println("Failed to set Keybinds UI: " + key);
/* 190 */         e.printStackTrace();
/*     */       }
/*     */     
/*     */     } else {
/*     */       
/* 195 */       this.keyCombo.setValue(null);
/* 196 */       this.modifierCombo.setValue(null);
/*     */     } 
/*     */     
/* 199 */     this.settingDefaults = false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isChanged() {
/* 205 */     return false;
/*     */   }
/*     */   
/*     */   public void setEnabled(boolean state) {}
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\launcherfx\controls\KeybindOptionControl.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */