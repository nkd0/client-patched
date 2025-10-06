/*     */ package com.wurmonline.client.options.keybinding;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public enum PlayerKeybind
/*     */ {
/*  10 */   MOVE_FORWARD("Move forward", "MOVE_FORWARD", PlayerKeybindCategory.MOVEMENT),
/*  11 */   MOVE_BACK("Move backwards", "MOVE_BACK", PlayerKeybindCategory.MOVEMENT),
/*  12 */   MOVE_LEFT("Move left", "MOVE_LEFT", PlayerKeybindCategory.MOVEMENT),
/*  13 */   MOVE_RIGHT("Move right", "MOVE_RIGHT", PlayerKeybindCategory.MOVEMENT),
/*  14 */   TURN_LEFT("Turn left", "TURN_LEFT", PlayerKeybindCategory.MOVEMENT),
/*  15 */   TURN_RIGH("Turn right", "TURN_RIGHT", PlayerKeybindCategory.MOVEMENT),
/*  16 */   TURN_UP("Turn up", "TURN_UP", PlayerKeybindCategory.MOVEMENT),
/*  17 */   TURN_DOWN("Turn down", "TURN_DOWN", PlayerKeybindCategory.MOVEMENT),
/*  18 */   GLANCE_LEFT("Glance left", "GLANCE_LEFT", PlayerKeybindCategory.MOVEMENT),
/*  19 */   GLANCE_RIGHT("Glance right", "GLANCE_RIGHT", PlayerKeybindCategory.MOVEMENT),
/*  20 */   AUTORUN("Autorun", "AUTORUN", PlayerKeybindCategory.MOVEMENT),
/*  21 */   STRAFE("Strafe", "STRAFE", PlayerKeybindCategory.MOVEMENT),
/*  22 */   CENTER_VIEW("Center view", "CENTER_VIEW", PlayerKeybindCategory.MOVEMENT),
/*  23 */   TOGGLE_FREE_LOOK_MODE("Toggle free look mode", "\"toggle freelookmode\"", PlayerKeybindCategory.MOVEMENT),
/*     */ 
/*     */   
/*  26 */   TOGGLE_CHAT("Toggle chat", "TOGGLE_CHAT", PlayerKeybindCategory.HUD),
/*  27 */   NEXT_TAB("Next tab", "NEXT_TAB", PlayerKeybindCategory.HUD),
/*  28 */   PREVIOUS_TAB("Previous tab", "PREVIOUS_TAB", PlayerKeybindCategory.HUD),
/*  29 */   NEXT_WINDOW("Next window", "NEXT_WINDOW", PlayerKeybindCategory.HUD),
/*  30 */   PREVIOUS_WINDOW("Previous window", "PREVIOUS_WINDOW", PlayerKeybindCategory.HUD),
/*     */   
/*  32 */   MAIN_MENU("Main menu", "MAIN_MENU", PlayerKeybindCategory.HUD),
/*  33 */   STOP_OR_MAIN_MENU("Stop or main menu", "STOP_OR_MAIN_MENU", PlayerKeybindCategory.HUD),
/*     */   
/*  35 */   SELECT_BUTTON_1("Select button 1", "SELECT_BUTTON_1", PlayerKeybindCategory.HUD),
/*  36 */   SELECT_BUTTON_2("Select button 2", "SELECT_BUTTON_2", PlayerKeybindCategory.HUD),
/*  37 */   SELECT_BUTTON_3("Select button 3", "SELECT_BUTTON_3", PlayerKeybindCategory.HUD),
/*  38 */   SELECT_BUTTON_4("Select button 4", "SELECT_BUTTON_4", PlayerKeybindCategory.HUD),
/*  39 */   SELECT_BUTTON_5("Select button 5", "SELECT_BUTTON_5", PlayerKeybindCategory.HUD),
/*  40 */   SELECT_BUTTON_6("Select button 6", "SELECT_BUTTON_6", PlayerKeybindCategory.HUD),
/*  41 */   SELECT_BUTTON_7("Select button 7", "SELECT_BUTTON_7", PlayerKeybindCategory.HUD),
/*  42 */   SELECT_BUTTON_8("Select button 8", "SELECT_BUTTON_8", PlayerKeybindCategory.HUD),
/*     */   
/*  44 */   ACTIVATE_TOOL1("Activate toolbelt slot 1", "ACTIVATE_TOOL1", PlayerKeybindCategory.HUD),
/*  45 */   ACTIVATE_TOOL2("Activate toolbelt slot 2", "ACTIVATE_TOOL2", PlayerKeybindCategory.HUD),
/*  46 */   ACTIVATE_TOOL3("Activate toolbelt slot 3", "ACTIVATE_TOOL3", PlayerKeybindCategory.HUD),
/*  47 */   ACTIVATE_TOOL4("Activate toolbelt slot 4", "ACTIVATE_TOOL4", PlayerKeybindCategory.HUD),
/*  48 */   ACTIVATE_TOOL5("Activate toolbelt slot 5", "ACTIVATE_TOOL5", PlayerKeybindCategory.HUD),
/*  49 */   ACTIVATE_TOOL6("Activate toolbelt slot 6", "ACTIVATE_TOOL6", PlayerKeybindCategory.HUD),
/*  50 */   ACTIVATE_TOOL7("Activate toolbelt slot 7", "ACTIVATE_TOOL7", PlayerKeybindCategory.HUD),
/*  51 */   ACTIVATE_TOOL8("Activate toolbelt slot 8", "ACTIVATE_TOOL8", PlayerKeybindCategory.HUD),
/*  52 */   ACTIVATE_TOOL9("Activate toolbelt slot 9", "ACTIVATE_TOOL9", PlayerKeybindCategory.HUD),
/*  53 */   ACTIVATE_TOOL10("Activate toolbelt slot 10", "ACTIVATE_TOOL10", PlayerKeybindCategory.HUD),
/*     */   
/*  55 */   LOAD_TOOLBELT1("Load toolbelt arrangement 1", "LOAD_TOOLBELT1", PlayerKeybindCategory.HUD),
/*  56 */   LOAD_TOOLBELT2("Load toolbelt arrangement 2", "LOAD_TOOLBELT2", PlayerKeybindCategory.HUD),
/*  57 */   LOAD_TOOLBELT3("Load toolbelt arrangement 3", "LOAD_TOOLBELT3", PlayerKeybindCategory.HUD),
/*  58 */   LOAD_TOOLBELT4("Load toolbelt arrangement 4", "LOAD_TOOLBELT4", PlayerKeybindCategory.HUD),
/*  59 */   LOAD_TOOLBELT5("Load toolbelt arrangement 5", "LOAD_TOOLBELT5", PlayerKeybindCategory.HUD),
/*  60 */   LOAD_TOOLBELT6("Load toolbelt arrangement 6", "LOAD_TOOLBELT6", PlayerKeybindCategory.HUD),
/*  61 */   LOAD_TOOLBELT7("Load toolbelt arrangement 7", "LOAD_TOOLBELT7", PlayerKeybindCategory.HUD),
/*  62 */   LOAD_TOOLBELT8("Load toolbelt arrangement 8", "LOAD_TOOLBELT8", PlayerKeybindCategory.HUD),
/*  63 */   LOAD_TOOLBELT9("Load toolbelt arrangement 9", "LOAD_TOOLBELT9", PlayerKeybindCategory.HUD),
/*  64 */   LOAD_TOOLBELT0("Load toolbelt arrangement 0", "LOAD_TOOLBELT0", PlayerKeybindCategory.HUD),
/*     */   
/*  66 */   SAVE_TOOLBELT("Save current toolbelt arrangement", "SAVE_TOOLBELT", PlayerKeybindCategory.HUD),
/*  67 */   SAVE_TOOLBELT1("Save toolbelt arrangement 1", "SAVE_TOOLBELT1", PlayerKeybindCategory.HUD),
/*  68 */   SAVE_TOOLBELT2("Save toolbelt arrangement 2", "SAVE_TOOLBELT2", PlayerKeybindCategory.HUD),
/*  69 */   SAVE_TOOLBELT3("Save toolbelt arrangement 3", "SAVE_TOOLBELT3", PlayerKeybindCategory.HUD),
/*  70 */   SAVE_TOOLBELT4("Save toolbelt arrangement 4", "SAVE_TOOLBELT4", PlayerKeybindCategory.HUD),
/*  71 */   SAVE_TOOLBELT5("Save toolbelt arrangement 5", "SAVE_TOOLBELT5", PlayerKeybindCategory.HUD),
/*  72 */   SAVE_TOOLBELT6("Save toolbelt arrangement 6", "SAVE_TOOLBELT6", PlayerKeybindCategory.HUD),
/*  73 */   SAVE_TOOLBELT7("Save toolbelt arrangement 7", "SAVE_TOOLBELT7", PlayerKeybindCategory.HUD),
/*  74 */   SAVE_TOOLBELT8("Save toolbelt arrangement 8", "SAVE_TOOLBELT8", PlayerKeybindCategory.HUD),
/*  75 */   SAVE_TOOLBELT9("Save toolbelt arrangement 9", "SAVE_TOOLBELT9", PlayerKeybindCategory.HUD),
/*  76 */   SAVE_TOOLBELT0("Save toolbelt arrangement 0", "SAVE_TOOLBELT0", PlayerKeybindCategory.HUD),
/*     */   
/*  78 */   NEXT_TOOLBELT("Next toolbelt arrangement", "NEXT_TOOLBELT", PlayerKeybindCategory.HUD),
/*  79 */   PREV_TOOLBELT("Previous toolbelt arrangement", "PREV_TOOLBELT", PlayerKeybindCategory.HUD),
/*     */   
/*  81 */   SAVE_SKILL_TRACKER("Save current skill tracker arrangement", "SAVE_SKILL_TRACKER", PlayerKeybindCategory.HUD),
/*  82 */   SAVE_SKILL_TRACKER1("Save skill tracker arrangement 1", "SAVE_SKILL_TRACKER1", PlayerKeybindCategory.HUD),
/*  83 */   SAVE_SKILL_TRACKER2("Save skill tracker arrangement 2", "SAVE_SKILL_TRACKER2", PlayerKeybindCategory.HUD),
/*  84 */   SAVE_SKILL_TRACKER3("Save skill tracker arrangement 3", "SAVE_SKILL_TRACKER3", PlayerKeybindCategory.HUD),
/*  85 */   SAVE_SKILL_TRACKER4("Save skill tracker arrangement 4", "SAVE_SKILL_TRACKER4", PlayerKeybindCategory.HUD),
/*  86 */   SAVE_SKILL_TRACKER5("Save skill tracker arrangement 5", "SAVE_SKILL_TRACKER5", PlayerKeybindCategory.HUD),
/*  87 */   SAVE_SKILL_TRACKER6("Save skill tracker arrangement 6", "SAVE_SKILL_TRACKER6", PlayerKeybindCategory.HUD),
/*  88 */   SAVE_SKILL_TRACKER7("Save skill tracker arrangement 7", "SAVE_SKILL_TRACKER7", PlayerKeybindCategory.HUD),
/*  89 */   SAVE_SKILL_TRACKER8("Save skill tracker arrangement 8", "SAVE_SKILL_TRACKER8", PlayerKeybindCategory.HUD),
/*  90 */   SAVE_SKILL_TRACKER9("Save skill tracker arrangement 9", "SAVE_SKILL_TRACKER9", PlayerKeybindCategory.HUD),
/*  91 */   SAVE_SKILL_TRACKER0("Save skill tracker arrangement 0", "SAVE_SKILL_TRACKER0", PlayerKeybindCategory.HUD),
/*     */   
/*  93 */   LOAD_SKILL_TRACKER1("Load skill tracker arrangement 1", "LOAD_SKILL_TRACKER1", PlayerKeybindCategory.HUD),
/*  94 */   LOAD_SKILL_TRACKER2("Load skill tracker arrangement 2", "LOAD_SKILL_TRACKER2", PlayerKeybindCategory.HUD),
/*  95 */   LOAD_SKILL_TRACKER3("Load skill tracker arrangement 3", "LOAD_SKILL_TRACKER3", PlayerKeybindCategory.HUD),
/*  96 */   LOAD_SKILL_TRACKER4("Load skill tracker arrangement 4", "LOAD_SKILL_TRACKER4", PlayerKeybindCategory.HUD),
/*  97 */   LOAD_SKILL_TRACKER5("Load skill tracker arrangement 5", "LOAD_SKILL_TRACKER5", PlayerKeybindCategory.HUD),
/*  98 */   LOAD_SKILL_TRACKER6("Load skill tracker arrangement 6", "LOAD_SKILL_TRACKER6", PlayerKeybindCategory.HUD),
/*  99 */   LOAD_SKILL_TRACKER7("Load skill tracker arrangement 7", "LOAD_SKILL_TRACKER7", PlayerKeybindCategory.HUD),
/* 100 */   LOAD_SKILL_TRACKER8("Load skill tracker arrangement 8", "LOAD_SKILL_TRACKER8", PlayerKeybindCategory.HUD),
/* 101 */   LOAD_SKILL_TRACKER9("Load skill tracker arrangement 9", "LOAD_SKILL_TRACKER9", PlayerKeybindCategory.HUD),
/* 102 */   LOAD_SKILL_TRACKER0("Load skill tracker arrangement 0", "LOAD_SKILL_TRACKER0", PlayerKeybindCategory.HUD),
/*     */   
/* 104 */   NEXT_SKILL_TRACKER("Next skill tracker arrangement", "NEXT_SKILL_TRACKER", PlayerKeybindCategory.HUD),
/* 105 */   PREV_SKILL_TRACKER("Previous skill tracker arrangement", "PREV_SKILL_TRACKER", PlayerKeybindCategory.HUD),
/*     */   
/* 107 */   TOGGLE_CLIMB("Toggle climb", "TOGGLE_CLIMB", PlayerKeybindCategory.HUD),
/* 108 */   TOGGLE_FAITHFUL("Toggle faithful", "TOGGLE_FAITHFUL", PlayerKeybindCategory.HUD),
/* 109 */   TOGGLE_LAWFUL("Toggle lawful", "TOGGLE_LAWFUL", PlayerKeybindCategory.HUD),
/* 110 */   TOGGLE_FIGHT_SPAM("Toggle fight spam", "TOGGLE_FIGHT_SPAM", PlayerKeybindCategory.HUD),
/* 111 */   TOGGLE_CHARACTER_WINDOW("Toggle character window", "TOGGLE_CHARACTER_WINDOW", PlayerKeybindCategory.HUD),
/* 112 */   TOGGLE_CHARACTER("Toggle character", "TOGGLE_CHARACTER", PlayerKeybindCategory.HUD),
/* 113 */   TOGGLE_MAP("Toggle map", "TOGGLE_MAP", PlayerKeybindCategory.HUD),
/* 114 */   TOGGLE_VALREI_MAP("Toggle valrei map", "TOGGLE_VALREI_MAP", PlayerKeybindCategory.HUD),
/* 115 */   TOGGLE_HUD_SETTINGS("Toggle hud settings", "TOGGLE_HUD_SETTINGS", PlayerKeybindCategory.HUD),
/* 116 */   TOGGLE_BACKPACK("Toggle backpack", "TOGGLE_BACKPACK", PlayerKeybindCategory.HUD),
/* 117 */   TOGGLE_QUIVER("Toggle quiver", "TOGGLE_QUIVER", PlayerKeybindCategory.HUD),
/* 118 */   TOGGLE_CRAFTING("Toggle crafting window", "TOGGLE_CRAFTING", PlayerKeybindCategory.HUD),
/* 119 */   TOGGLE_CRAFTING_RECIPES("Toggle crafting recipes", "TOGGLE_CRAFTING_RECIPES", PlayerKeybindCategory.HUD),
/* 120 */   TOGGLE_COOKBOOK("Toggle cookbook window", "TOGGLE_COOKBOOK", PlayerKeybindCategory.HUD),
/* 121 */   TOGGLE_CONSOLE("Toggle console", "\"toggle console\"", PlayerKeybindCategory.HUD),
/* 122 */   TOGGLE_SKILLS("Toggle skills", "\"toggle skills\"", PlayerKeybindCategory.HUD),
/* 123 */   TOGGLE_INVENTORY("Toggle inventory", "\"toggle inventory\"", PlayerKeybindCategory.HUD),
/* 124 */   TOGGLE_STATS("Toggle stats", "\"toggle stats\"", PlayerKeybindCategory.HUD),
/* 125 */   CHECK_SLEEP("Check sleep", "\"say /sleep\"", PlayerKeybindCategory.HUD),
/* 126 */   CHECK_TIME("Check time", "\"say /time\"", PlayerKeybindCategory.HUD),
/* 127 */   TOGGLE_MISSION("Toggle mission", "\"say /mission\"", PlayerKeybindCategory.HUD),
/* 128 */   TOGGLE_FIGHT("Toggle fight", "\"say /fl\"", PlayerKeybindCategory.HUD),
/* 129 */   TOGGLE_GUI("Toggle gui", "\"toggle gui\"", PlayerKeybindCategory.HUD),
/* 130 */   SCREENSHOT("Screenshot", "\"screenshot\"", PlayerKeybindCategory.HUD),
/* 131 */   Quit("Quit", "\"quit\"", PlayerKeybindCategory.HUD),
/*     */ 
/*     */   
/* 134 */   EXAMINE("Examine", "EXAMINE", PlayerKeybindCategory.ACTION),
/* 135 */   DEFAULT_TERRAFORM_ACTION("Default terraform action", "DEFAULT_TERRAFORM_ACTION", PlayerKeybindCategory.ACTION),
/* 136 */   EQUIP("Equip", "EQUIP", PlayerKeybindCategory.ACTION),
/* 137 */   EQUIP_LEFT("Equip left", "EQUIP_LEFT", PlayerKeybindCategory.ACTION),
/* 138 */   EQUIP_RIGHT("Equip right", "EQUIP_RIGHT", PlayerKeybindCategory.ACTION),
/* 139 */   UNEQUIP("Unequip", "UNEQUIP", PlayerKeybindCategory.ACTION),
/* 140 */   FIRSTAID("First aid", "FIRSTAID", PlayerKeybindCategory.ACTION),
/* 141 */   TREAT("Treat", "TREAT", PlayerKeybindCategory.ACTION),
/* 142 */   ABSORB("Absorb", "ABSORB", PlayerKeybindCategory.ACTION),
/*     */   
/* 144 */   CLIMB_UP("Climb up", "CLIMB_UP", PlayerKeybindCategory.ACTION),
/* 145 */   CLIMB_DOWN("Climb down", "CLIMB_DOWN", PlayerKeybindCategory.ACTION),
/*     */   
/* 147 */   TRACK("Track", "TRACK", PlayerKeybindCategory.ACTION),
/* 148 */   FISH("Fish", "FISH", PlayerKeybindCategory.ACTION),
/* 149 */   STOP("Stop", "STOP", PlayerKeybindCategory.ACTION),
/*     */   
/* 151 */   SELL("Sell", "SELL", PlayerKeybindCategory.ACTION),
/* 152 */   TRADE("Trade", "TRADE", PlayerKeybindCategory.ACTION),
/* 153 */   FILET("Filet", "FILET", PlayerKeybindCategory.ACTION),
/* 154 */   PLANT_SIGN("Secure", "SECURE", PlayerKeybindCategory.ACTION),
/* 155 */   PLANT_LEFT("Plant on left", "PLANT_LEFT", PlayerKeybindCategory.ACTION),
/* 156 */   PLANT_RIGHT("Plant on right", "PLANT_RIGHT", PlayerKeybindCategory.ACTION),
/*     */   
/* 158 */   INVESTIGATE("Investigate tile", "INVESTIGATE", PlayerKeybindCategory.ACTION),
/*     */ 
/*     */   
/* 161 */   ADD_TO_CRAFTING_WINDOW("Add to crafting window", "ADD_TO_CRAFTING_WINDOW", PlayerKeybindCategory.CRAFTING),
/* 162 */   IMPROVE("Improve", "IMPROVE", PlayerKeybindCategory.CRAFTING),
/* 163 */   REPAIR("Repair", "REPAIR", PlayerKeybindCategory.CRAFTING),
/* 164 */   CONTINUE("Continue", "CONTINUE", PlayerKeybindCategory.CRAFTING),
/* 165 */   FINISH("Finish", "FINISH", PlayerKeybindCategory.CRAFTING),
/* 166 */   PLAN_BUILDING("Plan building", "PLAN_BUILDING", PlayerKeybindCategory.CRAFTING),
/* 167 */   FINALIZE_BUILDING("Finalize building", "FINALIZE_BUILDING", PlayerKeybindCategory.CRAFTING),
/*     */ 
/*     */   
/* 170 */   ACTIVATE("Activate", "ACTIVATE", PlayerKeybindCategory.ITEM),
/* 171 */   OPEN("Open", "OPEN", PlayerKeybindCategory.ITEM),
/* 172 */   CLOSE("Close", "CLOSE", PlayerKeybindCategory.ITEM),
/* 173 */   TAKE("Take", "TAKE", PlayerKeybindCategory.ITEM),
/* 174 */   DROP("Drop", "DROP", PlayerKeybindCategory.ITEM),
/* 175 */   DROP_AS_PILE("Drop as pile", "DROP_AS_PILE", PlayerKeybindCategory.ITEM),
/* 176 */   COMBINE("Combine", "COMBINE", PlayerKeybindCategory.ITEM),
/* 177 */   LOCK("Lock", "LOCK", PlayerKeybindCategory.ITEM),
/* 178 */   UNLOCK("Unlock", "UNLOCK", PlayerKeybindCategory.ITEM),
/* 179 */   DRAG("Drag", "DRAG", PlayerKeybindCategory.ITEM),
/* 180 */   STOP_DRAGGING("Stop dragging", "STOP_DRAGGING", PlayerKeybindCategory.ITEM),
/* 181 */   PUSH("Push", "PUSH", PlayerKeybindCategory.ITEM),
/* 182 */   PUSH_GENTLY("Push gently", "PUSH_GENTLY", PlayerKeybindCategory.ITEM),
/* 183 */   PULL("Pull", "PULL", PlayerKeybindCategory.ITEM),
/* 184 */   PULL_GENTLY("Pull gently", "PULL_GENTLY", PlayerKeybindCategory.ITEM),
/* 185 */   TURN_CLOCKWISE("Turn clockwise", "TURN_CLOCKWISE", PlayerKeybindCategory.ITEM),
/* 186 */   TURN_COUNTERCLOCKWISE("Turn counterclockwise", "TURN_COUNTERCLOCKWISE", PlayerKeybindCategory.ITEM),
/* 187 */   SIT("Sit", "SIT", PlayerKeybindCategory.ITEM),
/* 188 */   STAND_UP("Stand up", "STAND_UP", PlayerKeybindCategory.ITEM),
/* 189 */   MEDITATE("Meditate", "MEDITATE", PlayerKeybindCategory.ITEM),
/* 190 */   SACRIFICE("Sacrifice", "SACRIFICE", PlayerKeybindCategory.ITEM),
/* 191 */   LOAD_CARGO("Load cargo", "LOAD_CARGO", PlayerKeybindCategory.ITEM),
/* 192 */   UNLOAD_CARGO("Unload cargo", "UNLOAD_CARGO", PlayerKeybindCategory.ITEM),
/* 193 */   MOVE_CENTER("Move to center", "MOVE_CENTER", PlayerKeybindCategory.ITEM),
/* 194 */   IDENTIFY_FRAGMENT("Identify fragment", "IDENTIFY", PlayerKeybindCategory.ITEM),
/* 195 */   COMBINE_FRAGMENT("Combine fragment", "COMBINE_FRAGMENT", PlayerKeybindCategory.ITEM),
/*     */ 
/*     */ 
/*     */   
/* 199 */   LEAD("Lead", "LEAD", PlayerKeybindCategory.CREATURE),
/* 200 */   STOP_LEADING("Stop leading", "STOP_LEADING", PlayerKeybindCategory.CREATURE),
/* 201 */   TAME("Tame", "TAME", PlayerKeybindCategory.CREATURE),
/* 202 */   FEED("Feed", "FEED", PlayerKeybindCategory.CREATURE),
/* 203 */   BREED("Breed", "BREED", PlayerKeybindCategory.CREATURE),
/* 204 */   GROOM("Groom", "GROOM", PlayerKeybindCategory.CREATURE),
/* 205 */   BUTCHER("Butcher", "BUTCHER", PlayerKeybindCategory.CREATURE),
/* 206 */   BURY("Bury", "BURY", PlayerKeybindCategory.CREATURE),
/* 207 */   BURY_ALL("Bury all", "BURY_ALL", PlayerKeybindCategory.CREATURE),
/* 208 */   SHEAR("Shear", "SHEAR", PlayerKeybindCategory.CREATURE),
/* 209 */   MILK("Milk", "MILK", PlayerKeybindCategory.CREATURE),
/*     */ 
/*     */   
/* 212 */   HARVEST("Harvest", "HARVEST", PlayerKeybindCategory.NATURE),
/* 213 */   FARM("Farm", "FARM", PlayerKeybindCategory.NATURE),
/* 214 */   SOW("Sow", "SOW", PlayerKeybindCategory.NATURE),
/* 215 */   CULTIVATE("Cultivate", "CULTIVATE", PlayerKeybindCategory.NATURE),
/* 216 */   PICK_SPROUT("Pick sprout", "PICK_SPROUT", PlayerKeybindCategory.NATURE),
/* 217 */   PRUNE("Prune", "PRUNE", PlayerKeybindCategory.NATURE),
/* 218 */   CUT_DOWN("Cut down", "CUT_DOWN", PlayerKeybindCategory.NATURE),
/* 219 */   CHOP_UP("Chop up", "CHOP_UP", PlayerKeybindCategory.NATURE),
/* 220 */   FORAGE("Forage", "FORAGE", PlayerKeybindCategory.NATURE),
/* 221 */   FORAGE_VEG("Forage vegetable", "FORAGE_VEG", PlayerKeybindCategory.NATURE),
/* 222 */   FORAGE_RESOURCE("Forage resource", "FORAGE_RESOURCE", PlayerKeybindCategory.NATURE),
/* 223 */   FORAGE_BERRIES("Forage berries", "FORAGE_BERRIES", PlayerKeybindCategory.NATURE),
/*     */   
/* 225 */   BOTANIZE("Botanize", "BOTANIZE", PlayerKeybindCategory.NATURE),
/* 226 */   BOTANIZE_SEEDS("Botanize seeds", "BOTANIZE_SEEDS", PlayerKeybindCategory.NATURE),
/* 227 */   BOTANIZE_HERBS("Botanize herbs", "BOTANIZE_HERBS", PlayerKeybindCategory.NATURE),
/* 228 */   BOTANIZE_RESOURCE("Botanize resources", "BOTANIZE_RESOURCE", PlayerKeybindCategory.NATURE),
/* 229 */   BOTANIZE_SPICES("Botanize spices", "BOTANIZE_SPICES", PlayerKeybindCategory.NATURE),
/* 230 */   PICK("Pick herb/spice", "PICK", PlayerKeybindCategory.NATURE),
/* 231 */   PICK_FLOWERS("Pick flower", "PICK_FLOWERS", PlayerKeybindCategory.NATURE),
/* 232 */   PLANT("Plant naturally", "PLANT", PlayerKeybindCategory.NATURE),
/* 233 */   PLANT_CENTER("Plant in center", "PLANT_CENTER", PlayerKeybindCategory.NATURE),
/* 234 */   GATHER("Gather grass", "GATHER", PlayerKeybindCategory.NATURE),
/* 235 */   TRIM("Trim grass", "TRIM", PlayerKeybindCategory.NATURE),
/*     */ 
/*     */   
/* 238 */   DIG("Dig", "DIG", PlayerKeybindCategory.TERRAFORM),
/* 239 */   DIG_TO_PILE("Dig to pile", "DIG_TO_PILE", PlayerKeybindCategory.TERRAFORM),
/* 240 */   PACK("Pack", "PACK", PlayerKeybindCategory.TERRAFORM),
/* 241 */   PAVE("Pave", "PAVE", PlayerKeybindCategory.TERRAFORM),
/* 242 */   PAVE_CORNER("Pave nearest corner", "PAVE_CORNER", PlayerKeybindCategory.TERRAFORM),
/* 243 */   DREDGE("Dredge", "DREDGE", PlayerKeybindCategory.TERRAFORM),
/* 244 */   LEVEL("Level", "LEVEL", PlayerKeybindCategory.TERRAFORM),
/* 245 */   FLATTEN("Flatten", "FLATTEN", PlayerKeybindCategory.TERRAFORM),
/* 246 */   FLATTEN_BORDER("Flatten border", "FLATTEN_BORDER", PlayerKeybindCategory.TERRAFORM),
/*     */   
/* 248 */   MINE_SURFACE("Mine surface", "MINE_SURFACE", PlayerKeybindCategory.TERRAFORM),
/* 249 */   MINE_TUNNEL("Tunnel", "MINE_TUNNEL", PlayerKeybindCategory.TERRAFORM),
/* 250 */   MINE_FORWARD("Mine forward", "MINE_FORWARD", PlayerKeybindCategory.TERRAFORM),
/* 251 */   MINE_DOWN("Mine down", "MINE_DOWN", PlayerKeybindCategory.TERRAFORM),
/* 252 */   MINE_UP("Mine up", "MINE_UP", PlayerKeybindCategory.TERRAFORM),
/* 253 */   PROSPECT("Prospect", "PROSPECT", PlayerKeybindCategory.TERRAFORM),
/* 254 */   ANALYSE("Analyse", "ANALYSE", PlayerKeybindCategory.TERRAFORM),
/* 255 */   COLLECT("Gather snow", "COLLECT", PlayerKeybindCategory.TERRAFORM),
/*     */ 
/*     */   
/* 258 */   TARGET("Target", "TARGET", PlayerKeybindCategory.FIGHTING),
/* 259 */   TARGET_HOSTILE("Target hostile", "TARGET_HOSTILE", PlayerKeybindCategory.FIGHTING),
/* 260 */   NO_TARGET("No target", "NO_TARGET", PlayerKeybindCategory.FIGHTING),
/*     */   
/* 262 */   FIGHT_DEFENSIVE("Fight defensive", "FIGHT_DEFENSIVE", PlayerKeybindCategory.FIGHTING),
/* 263 */   FIGHT_NORMAL("Fight normal", "FIGHT_NORMAL", PlayerKeybindCategory.FIGHTING),
/* 264 */   FIGHT_AGGRESSIVELY("Fight aggressively", "FIGHT_AGGRESSIVELY", PlayerKeybindCategory.FIGHTING),
/*     */   
/* 266 */   AIM_UPPER_LEFT("Aim upper Left", "AIM_UPPER_LEFT", PlayerKeybindCategory.FIGHTING),
/* 267 */   AIM_UPPER_MIDDLE("Aim upper Middle", "AIM_UPPER_MIDDLE", PlayerKeybindCategory.FIGHTING),
/* 268 */   AIM_UPPER_RIGHT("Aim upper Right", "AIM_UPPER_RIGHT", PlayerKeybindCategory.FIGHTING),
/* 269 */   AIM_LEFT("Aim left", "AIM_LEFT", PlayerKeybindCategory.FIGHTING),
/* 270 */   AIM_MIDDLE("Aim middle", "AIM_MIDDLE", PlayerKeybindCategory.FIGHTING),
/* 271 */   AIM_RIGHT("Aim right", "AIM_RIGHT", PlayerKeybindCategory.FIGHTING),
/* 272 */   AIM_LOWER_LEFT("Aim lower left", "AIM_LOWER_LEFT", PlayerKeybindCategory.FIGHTING),
/* 273 */   AIM_LOWER_MIDDLE("Aim lower middle", "AIM_LOWER_MIDDLE", PlayerKeybindCategory.FIGHTING),
/* 274 */   AIM_LOWER_RIGHT("Aim lower right", "AIM_LOWER_RIGHT", PlayerKeybindCategory.FIGHTING),
/*     */   
/* 276 */   SHOOT("Archery Shoot", "SHOOT", PlayerKeybindCategory.FIGHTING),
/* 277 */   QUICK_SHOT("Archery Quick Shot", "QUICK_SHOT", PlayerKeybindCategory.FIGHTING),
/* 278 */   SHOOT_FACE("Archery Shoot Face", "SHOOT_FACE", PlayerKeybindCategory.FIGHTING),
/* 279 */   SHOOT_TORSO("Archery Shoot Torso", "SHOOT_TORSO", PlayerKeybindCategory.FIGHTING),
/* 280 */   SHOOT_LEFTARM("Archery Shoot Left Arm", "SHOOT_LEFTARM", PlayerKeybindCategory.FIGHTING),
/* 281 */   SHOOT_RIGHTARM("Archery Shoot Right Arm", "SHOOT_RIGHTARM", PlayerKeybindCategory.FIGHTING),
/* 282 */   SHOOT_LEGS("Archery Shoot Legs", "SHOOT_LEGS", PlayerKeybindCategory.FIGHTING),
/*     */   
/* 284 */   DEFEND_LEFT("Defend left", "DEFEND_LEFT", PlayerKeybindCategory.FIGHTING),
/* 285 */   DEFEND_RIGHT("Defend right", "DEFEND_RIGHT", PlayerKeybindCategory.FIGHTING),
/* 286 */   DEFEND_UPPER("Defend upper", "DEFEND_UPPER", PlayerKeybindCategory.FIGHTING),
/* 287 */   DEFEND_LOWER("Defend lower", "DEFEND_LOWER", PlayerKeybindCategory.FIGHTING),
/*     */   
/* 289 */   FOCUS("Focus", "FOCUS", PlayerKeybindCategory.FIGHTING),
/* 290 */   SHIELD_BASH("Shield bash", "SHIELD_BASH", PlayerKeybindCategory.FIGHTING),
/*     */   
/* 292 */   SPECIAL_MOVE1("Special move 1", "SPECIAL_MOVE1", PlayerKeybindCategory.FIGHTING),
/* 293 */   SPECIAL_MOVE2("Special move 2", "SPECIAL_MOVE2", PlayerKeybindCategory.FIGHTING),
/* 294 */   SPECIAL_MOVE3("Special move 3", "SPECIAL_MOVE3", PlayerKeybindCategory.FIGHTING),
/* 295 */   SPECIAL_MOVE4("Special move 4", "SPECIAL_MOVE4", PlayerKeybindCategory.FIGHTING),
/* 296 */   SPECIAL_MOVE5("Special move 5", "SPECIAL_MOVE5", PlayerKeybindCategory.FIGHTING),
/*     */ 
/*     */   
/* 299 */   PRAY("Pray", "PRAY", PlayerKeybindCategory.PRIEST),
/* 300 */   PREACH("Preach", "PREACH", PlayerKeybindCategory.PRIEST),
/* 301 */   LISTEN("Listen", "LISTEN", PlayerKeybindCategory.PRIEST),
/* 302 */   LINK("Link", "LINK", PlayerKeybindCategory.PRIEST),
/*     */   
/* 304 */   WINCH("Winch", "WINCH", PlayerKeybindCategory.ITEM),
/* 305 */   WINCH5("Winch 5", "WINCH5", PlayerKeybindCategory.ITEM),
/* 306 */   WINCH10("Winch 10", "WINCH10", PlayerKeybindCategory.ITEM),
/* 307 */   UNWIND("Unwind", "UNWIND", PlayerKeybindCategory.ITEM),
/* 308 */   LOAD("Load", "LOAD", PlayerKeybindCategory.ITEM),
/* 309 */   UNLOAD("Unload", "UNLOAD", PlayerKeybindCategory.ITEM),
/* 310 */   FIRE("Fire", "FIRE", PlayerKeybindCategory.ITEM),
/*     */ 
/*     */   
/* 313 */   BLESS("Bless", "BLESS", PlayerKeybindCategory.SPELLS),
/* 314 */   DISPEL("Dispel", "DISPEL", PlayerKeybindCategory.SPELLS),
/* 315 */   DIRT_SPELL("Dirt", "DIRT_SPELL", PlayerKeybindCategory.SPELLS),
/* 316 */   LOCATE_SOUL("Locate Soul", "LOCATE_SOUL", PlayerKeybindCategory.SPELLS),
/* 317 */   LIGHT_TOKEN("Light Token", "LIGHT_TOKEN", PlayerKeybindCategory.SPELLS),
/* 318 */   NOLOCATE("Nolocate", "NOLOCATE", PlayerKeybindCategory.SPELLS),
/* 319 */   CURE_LIGHT("Cure Light", "CURE_LIGHT", PlayerKeybindCategory.SPELLS),
/* 320 */   CURE_MEDIUM("Cure Medium", "CURE_MEDIUM", PlayerKeybindCategory.SPELLS),
/* 321 */   CURE_SERIOUS("Cure Serious", "CURE_SERIOUS", PlayerKeybindCategory.SPELLS),
/* 322 */   HUMID_DRIZZLE("Humid Drizzle", "HUMID_DRIZZLE", PlayerKeybindCategory.SPELLS),
/* 323 */   WARD("Ward", "WARD", PlayerKeybindCategory.SPELLS),
/* 324 */   WILD_GROWTH("Wild Growth", "WILD_GROWTH", PlayerKeybindCategory.SPELLS),
/* 325 */   LIGHT_OF_FO("Light of Fo", "LIGHT_OF_FO", PlayerKeybindCategory.SPELLS),
/* 326 */   WRATH_OF_MAGRANON("Wrath of Magranon", "WRATH_OF_MAGRANON", PlayerKeybindCategory.SPELLS),
/* 327 */   DISINTEGRATE("Disintegrate", "DISINTEGRATE", PlayerKeybindCategory.SPELLS),
/* 328 */   MASS_STAMINA("Mass Stamina", "MASS_STAMINA", PlayerKeybindCategory.SPELLS),
/* 329 */   FIRE_PILLAR("Fire Pillar", "FIRE_PILLAR", PlayerKeybindCategory.SPELLS),
/* 330 */   MOLE_SENSES("Mole Senses", "MOLE_SENSES", PlayerKeybindCategory.SPELLS),
/* 331 */   STRONGWALL("Strongwall", "STRONGWALL", PlayerKeybindCategory.SPELLS),
/* 332 */   LOCATE_ARTIFACT("Locate Artifact", "LOCATE_ARTIFACT", PlayerKeybindCategory.SPELLS),
/* 333 */   TORNADO("Tornado", "TORNADO", PlayerKeybindCategory.SPELLS),
/* 334 */   TENTACLES("Tentacles", "TENTACLES", PlayerKeybindCategory.SPELLS),
/* 335 */   REVEAL_CREATURES("Reveal Creatures", "REVEAL_CREATURES", PlayerKeybindCategory.SPELLS),
/* 336 */   ICE_PILLAR("Ice Pillar", "ICE_PILLAR", PlayerKeybindCategory.SPELLS),
/* 337 */   REVEAL_SETTLEMENTS("Reveal Settlements", "REVEAL_SETTLEMENTS", PlayerKeybindCategory.SPELLS),
/* 338 */   FUNGUS_TRAP("Fungus Trap", "FUNGUS_TRAP", PlayerKeybindCategory.SPELLS),
/* 339 */   FUNGUS_SPELL("Fungus", "FUNGUS_SPELL", PlayerKeybindCategory.SPELLS),
/* 340 */   PAINRAIN("Pain Rain", "PAINRAIN", PlayerKeybindCategory.SPELLS),
/* 341 */   SCORN_OF_LIBILA("Scorn of Libila", "SCORN_OF_LIBILA", PlayerKeybindCategory.SPELLS),
/* 342 */   BEARPAWS("Bearpaws", "BEARPAWS", PlayerKeybindCategory.SPELLS),
/* 343 */   WILLOWSPINE("Willowspine", "WILLOWSPINE", PlayerKeybindCategory.SPELLS),
/* 344 */   SIXTH_SENSE("Sixth Sense", "SIXTH_SENSE", PlayerKeybindCategory.SPELLS),
/* 345 */   MORNING_FOG("Morning Fog", "MORNING_FOG", PlayerKeybindCategory.SPELLS),
/* 346 */   CHARM("Charm", "CHARM", PlayerKeybindCategory.SPELLS),
/* 347 */   REFRESH_SPELL("Refresh", "REFRESH_SPELL", PlayerKeybindCategory.SPELLS),
/* 348 */   OAKSHELL("Oakshell", "OAKSHELL", PlayerKeybindCategory.SPELLS),
/* 349 */   FOREST_GIANT_STRENGTH("Forest Giant Strength", "FOREST_GIANT_STRENGTH", PlayerKeybindCategory.SPELLS),
/* 350 */   TANGLEWEAVE("Tangleweave", "TANGLEWEAVE", PlayerKeybindCategory.SPELLS),
/* 351 */   GENESIS("Genesis", "GENESIS", PlayerKeybindCategory.SPELLS),
/* 352 */   HEAL_SPELL("Heal", "HEAL_SPELL", PlayerKeybindCategory.SPELLS),
/* 353 */   FRANTIC_CHARGE("Frantic Charge", "FRANTIC_CHARGE", PlayerKeybindCategory.SPELLS),
/* 354 */   FIRE_HEART("Fire Heart", "FIRE_HEART", PlayerKeybindCategory.SPELLS),
/* 355 */   DOMINATE("Dominate", "DOMINATE", PlayerKeybindCategory.SPELLS),
/* 356 */   SMITE("Smite", "SMITE", PlayerKeybindCategory.SPELLS),
/* 357 */   GOAT_SHAPE("Goat Shape", "GOAT_SHAPE", PlayerKeybindCategory.SPELLS),
/* 358 */   SHARD_OF_ICE("Shard of Ice", "SHARD_OF_ICE", PlayerKeybindCategory.SPELLS),
/* 359 */   EXCEL("Excel", "EXCEL", PlayerKeybindCategory.SPELLS),
/* 360 */   WISDOM_OF_VYNORA("Wisdom of Vynora", "WISDOM_OF_VYNORA", PlayerKeybindCategory.SPELLS),
/* 361 */   DRAIN_HEALTH("Drain Health", "DRAIN_HEALTH", PlayerKeybindCategory.SPELLS),
/* 362 */   PHANTASMS("Phantasms", "PHANTASMS", PlayerKeybindCategory.SPELLS),
/* 363 */   ROTTING_GUT("Rotting Gut", "ROTTING_GUT", PlayerKeybindCategory.SPELLS),
/* 364 */   WEAKNESS("Weakness", "WEAKNESS", PlayerKeybindCategory.SPELLS),
/* 365 */   TRUEHIT("Truehit", "TRUEHIT", PlayerKeybindCategory.SPELLS),
/* 366 */   HELL_STRENGTH("Hell Strength", "HELL_STRENGTH", PlayerKeybindCategory.SPELLS),
/* 367 */   DRAIN_STAMINA("Drain Stamina", "DRAIN_STAMINA", PlayerKeybindCategory.SPELLS),
/* 368 */   WORM_BRAINS("Worm Brains", "WORM_BRAINS", PlayerKeybindCategory.SPELLS),
/* 369 */   LIBILAS_DEMISE("Libilas Demise", "LIBILAS_DEMISE", PlayerKeybindCategory.SPELLS),
/* 370 */   LURKER_IN_THE_WOODS("Lurker in the Woods", "LURKER_IN_THE_WOODS", PlayerKeybindCategory.SPELLS),
/* 371 */   LIFETRANSFER("Life Transfer", "LIFETRANSFER", PlayerKeybindCategory.SPELLS),
/* 372 */   VESSEL("Vessel", "VESSEL", PlayerKeybindCategory.SPELLS),
/* 373 */   DARK_MESSENGER("Dark Messenger", "DARK_MESSENGER", PlayerKeybindCategory.SPELLS),
/* 374 */   COURIER("Courier", "COURIER", PlayerKeybindCategory.SPELLS),
/* 375 */   VENOM("Venom", "VENOM", PlayerKeybindCategory.SPELLS),
/* 376 */   BREAK_ALTAR("Break Altar", "BREAK_ALTAR", PlayerKeybindCategory.SPELLS),
/* 377 */   FOS_TOUCH("Fos Touch", "FOS_TOUCH", PlayerKeybindCategory.SPELLS),
/* 378 */   FOS_DEMISE("Fos Demise", "FOS_DEMISE", PlayerKeybindCategory.SPELLS),
/* 379 */   DRAGONS_DEMISE("Dragons Demise", "DRAGONS_DEMISE", PlayerKeybindCategory.SPELLS),
/* 380 */   VYNORAS_DEMISE("Vynoras Demise", "VYNORAS_DEMISE", PlayerKeybindCategory.SPELLS),
/* 381 */   MAGRANONS_SHIELD("Magranons Shield", "MAGRANONS_SHIELD", PlayerKeybindCategory.SPELLS),
/* 382 */   FLAMING_AURA("Flaming Aura", "FLAMING_AURA", PlayerKeybindCategory.SPELLS),
/* 383 */   LURKER_IN_THE_DARK("Lurker in the Dark", "LURKER_IN_THE_DARK", PlayerKeybindCategory.SPELLS),
/* 384 */   SELFHEALERS_DEMISE("Selfhealers Demise", "SELFHEALERS_DEMISE", PlayerKeybindCategory.SPELLS),
/* 385 */   AURA_OF_SHARED_PAIN("Aura of Shared Pain", "AURA_OF_SHARED_PAIN", PlayerKeybindCategory.SPELLS),
/* 386 */   SUNDER("Sunder", "SUNDER", PlayerKeybindCategory.SPELLS),
/* 387 */   ANIMALS_DEMISE("Animals Demise", "ANIMALS_DEMISE", PlayerKeybindCategory.SPELLS),
/* 388 */   CIRCLE_OF_CUNNING("Circle of Cunning", "CIRCLE_OF_CUNNING", PlayerKeybindCategory.SPELLS),
/* 389 */   OPULENCE("Opulence", "OPULENCE", PlayerKeybindCategory.SPELLS),
/* 390 */   FROSTBRAND("Frostbrand", "FROSTBRAND", PlayerKeybindCategory.SPELLS),
/* 391 */   MIND_STEALER("Mind Stealer", "MIND_STEALER", PlayerKeybindCategory.SPELLS),
/* 392 */   LURKER_IN_THE_DEEP("Lurker in the Deep", "LURKER_IN_THE_DEEP", PlayerKeybindCategory.SPELLS),
/* 393 */   VYNORAS_HAND("Vynoras Hand", "VYNORAS_HAND", PlayerKeybindCategory.SPELLS),
/* 394 */   MEND("Mend", "MEND", PlayerKeybindCategory.SPELLS),
/* 395 */   WIND_OF_AGES("Wind of Ages", "WIND_OF_AGES", PlayerKeybindCategory.SPELLS),
/* 396 */   NIMBLENESS("Nimbleness", "NIMBLENESS", PlayerKeybindCategory.SPELLS),
/* 397 */   HUMANS_DEMISE("Humans Demise", "HUMANS_DEMISE", PlayerKeybindCategory.SPELLS),
/* 398 */   ROTTING_TOUCH("Rotting Touch", "ROTTING_TOUCH", PlayerKeybindCategory.SPELLS),
/* 399 */   MAGRANONS_DEMISE("Magranons Demise", "MAGRANONS_DEMISE", PlayerKeybindCategory.SPELLS),
/* 400 */   BLOODTHIRST("Bloodthirst", "BLOODTHIRST", PlayerKeybindCategory.SPELLS),
/* 401 */   WEB_ARMOUR("Web Armour", "WEB_ARMOUR", PlayerKeybindCategory.SPELLS),
/* 402 */   BLESSINGS_OF_THE_DARK("Blessings of the Dark", "BLESSINGS_OF_THE_DARK", PlayerKeybindCategory.SPELLS),
/* 403 */   LIBILAS_SHIELDING("Libilas Shielding", "LIBILAS_SHIELDING", PlayerKeybindCategory.SPELLS),
/* 404 */   REBIRTH("Rebirth", "REBIRTH", PlayerKeybindCategory.SPELLS);
/*     */   
/*     */   private final String displayName;
/*     */   
/*     */   private final String command;
/*     */   
/*     */   private final PlayerKeybindCategory category;
/*     */ 
/*     */   
/*     */   PlayerKeybind(String displayName, String command, PlayerKeybindCategory category) {
/* 414 */     this.displayName = displayName;
/* 415 */     this.command = command;
/* 416 */     this.category = category;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getDisplayName() {
/* 424 */     return this.displayName;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getCommand() {
/* 432 */     return this.command;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PlayerKeybindCategory getCategory() {
/* 440 */     return this.category;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\options\keybinding\PlayerKeybind.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */