/*     */ package com.wurmonline.client.options.keybinding;
/*     */ 
/*     */ public enum KeybindButtons
/*     */ {
/*   5 */   Empty(""),
/*   6 */   A("A"),
/*   7 */   B("B"),
/*   8 */   C("C"),
/*   9 */   D("D"),
/*  10 */   E("E"),
/*  11 */   F("F"),
/*  12 */   G("G"),
/*  13 */   H("H"),
/*  14 */   I("I"),
/*  15 */   J("J"),
/*  16 */   K("K"),
/*  17 */   L("L"),
/*  18 */   M("M"),
/*  19 */   N("N"),
/*  20 */   O("O"),
/*  21 */   P("P"),
/*  22 */   Q("Q"),
/*  23 */   R("R"),
/*  24 */   S("S"),
/*  25 */   T("T"),
/*  26 */   U("U"),
/*  27 */   V("V"),
/*  28 */   W("W"),
/*  29 */   X("X"),
/*  30 */   Y("Y"),
/*  31 */   Z("Z"),
/*     */   
/*  33 */   UP("Up", "UP"),
/*  34 */   DOWN("Down", "DOWN"),
/*  35 */   LEFT("Left", "LEFT"),
/*  36 */   RIGHT("Right", "RIGHT"),
/*     */   
/*  38 */   NUMPAD1("Numpad 1", "Numpad1"),
/*  39 */   NUMPAD2("Numpad 2", "Numpad2"),
/*  40 */   NUMPAD3("Numpad 3", "Numpad3"),
/*  41 */   NUMPAD4("Numpad 4", "Numpad4"),
/*  42 */   NUMPAD5("Numpad 5", "Numpad5"),
/*  43 */   NUMPAD6("Numpad 6", "Numpad6"),
/*  44 */   NUMPAD7("Numpad 7", "Numpad7"),
/*  45 */   NUMPAD8("Numpad 8", "Numpad8"),
/*  46 */   NUMPAD9("Numpad 9", "Numpad9"),
/*  47 */   NUMPAD0("Numpad 0", "Numpad0"),
/*     */   
/*  49 */   DECIMAL("Decimal"),
/*  50 */   DIVIDE("Divide"),
/*  51 */   MULTIPLY("Multiply"),
/*  52 */   SUBTRACT("Subtract"),
/*  53 */   ADD("Add"),
/*  54 */   DOT("Dot", "PERIOD"),
/*     */   
/*  56 */   F1("F1"),
/*  57 */   F2("F2"),
/*  58 */   F3("F3"),
/*  59 */   F4("F4"),
/*  60 */   F5("F5"),
/*  61 */   F6("F6"),
/*  62 */   F7("F7"),
/*  63 */   F8("F8"),
/*  64 */   F9("F9"),
/*  65 */   F10("F10"),
/*  66 */   F11("F11"),
/*  67 */   F12("F12"),
/*     */   
/*  69 */   KEY1("1"),
/*  70 */   KEY2("2"),
/*  71 */   KEY3("3"),
/*  72 */   KEY4("4"),
/*  73 */   KEY5("5"),
/*  74 */   KEY6("6"),
/*  75 */   KEY7("7"),
/*  76 */   KEY8("8"),
/*  77 */   KEY9("9"),
/*  78 */   KEY0("0"),
/*     */   
/*  80 */   SPACE("Space", "SPACE"),
/*  81 */   ESCAPE("Escape", "ESCAPE"),
/*  82 */   INSERT("Insert", "INSERT"),
/*  83 */   HOME("Home", "HOME"),
/*  84 */   PAGE_UP("Page up", "PAGE_UP"),
/*  85 */   CAPS_LOCK("Caps lock", "CAPITAL"),
/*  86 */   BACK_SPACE("Back space", "BACK"),
/*     */   
/*  88 */   EQUALS("Equals", "EQUALS"),
/*  89 */   COMMA("Comma", "COMMA"),
/*  90 */   SEMICOLON("Semicolon", "SEMICOLON"),
/*  91 */   SLASH("Slash", "SLASH"),
/*  92 */   BACKSLASH("Back slash", "BACKSLASH"),
/*  93 */   RBRACKET("Right bracket", "RBRACKET"),
/*  94 */   LBRACKET("Left bracket", "LBRACKET"),
/*  95 */   MINUS("Minus", "MINUS"),
/*     */   
/*  97 */   DELETE("Delete", "DELETE"),
/*  98 */   END("End", "END"),
/*  99 */   PAGE_DOWN("Page down", "PAGE_DOWN"),
/*     */   
/* 101 */   TAB("Tab", "TAB"),
/* 102 */   ENTER("Enter", "ENTER"),
/* 103 */   MOUSE2("Mouse button 2", "MOUSE2"),
/* 104 */   MOUSE3("Mouse button 3", "MOUSE3"),
/* 105 */   MOUSE4("Mouse button 4", "MOUSE4"),
/* 106 */   PAUSE("Pause", "PAUSE"),
/* 107 */   GRAVE("Grave", "GRAVE");
/*     */   
/*     */   private final String displayName;
/*     */   
/*     */   private final String commandName;
/*     */   
/*     */   KeybindButtons(String displayName) {
/* 114 */     this.displayName = displayName;
/* 115 */     this.commandName = displayName;
/*     */   }
/*     */ 
/*     */   
/*     */   KeybindButtons(String displayName, String commandName) {
/* 120 */     this.displayName = displayName;
/* 121 */     this.commandName = commandName;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getDisplayName() {
/* 129 */     return this.displayName;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getCommandName() {
/* 137 */     return this.commandName;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 143 */     return this.commandName;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\options\keybinding\KeybindButtons.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */