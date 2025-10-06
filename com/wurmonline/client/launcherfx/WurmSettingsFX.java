/*      */ package com.wurmonline.client.launcherfx;
/*      */ 
/*      */ import com.wurmonline.client.launcherfx.controls.BooleanOptionControl;
/*      */ import com.wurmonline.client.launcherfx.controls.ColorOptionControl;
/*      */ import com.wurmonline.client.launcherfx.controls.DisplayOptionControl;
/*      */ import com.wurmonline.client.launcherfx.controls.FloatRangeOptionControl;
/*      */ import com.wurmonline.client.launcherfx.controls.InverseBooleanOptionControl;
/*      */ import com.wurmonline.client.launcherfx.controls.KeybindOptionControl;
/*      */ import com.wurmonline.client.launcherfx.controls.MultiOptionControl;
/*      */ import com.wurmonline.client.launcherfx.controls.OptionControl;
/*      */ import com.wurmonline.client.launcherfx.controls.RangeOptionControl;
/*      */ import com.wurmonline.client.launcherfx.controls.RangeSpinOptionControl;
/*      */ import com.wurmonline.client.options.MultiOption;
/*      */ import com.wurmonline.client.options.Options;
/*      */ import com.wurmonline.client.options.keybinding.PlayerKeybind;
/*      */ import com.wurmonline.client.options.keybinding.PlayerKeybindCategory;
/*      */ import com.wurmonline.client.settings.Profile;
/*      */ import com.wurmonline.client.startup.ServerBrowserFX;
/*      */ import com.wurmonline.client.util.Computer;
/*      */ import com.wurmonline.shared.util.IoUtilities;
/*      */ import java.io.BufferedReader;
/*      */ import java.io.File;
/*      */ import java.io.FileInputStream;
/*      */ import java.io.FileNotFoundException;
/*      */ import java.io.IOException;
/*      */ import java.io.InputStreamReader;
/*      */ import java.io.PrintStream;
/*      */ import java.util.ArrayList;
/*      */ import java.util.Arrays;
/*      */ import java.util.HashMap;
/*      */ import java.util.Iterator;
/*      */ import java.util.LinkedHashMap;
/*      */ import java.util.List;
/*      */ import java.util.Map;
/*      */ import java.util.Optional;
/*      */ import javafx.beans.value.ChangeListener;
/*      */ import javafx.beans.value.ObservableValue;
/*      */ import javafx.event.ActionEvent;
/*      */ import javafx.event.Event;
/*      */ import javafx.event.EventHandler;
/*      */ import javafx.geometry.Pos;
/*      */ import javafx.scene.Node;
/*      */ import javafx.scene.Parent;
/*      */ import javafx.scene.Scene;
/*      */ import javafx.scene.control.Button;
/*      */ import javafx.scene.control.ScrollPane;
/*      */ import javafx.scene.control.Separator;
/*      */ import javafx.scene.control.Tab;
/*      */ import javafx.scene.control.TabPane;
/*      */ import javafx.scene.control.TextInputDialog;
/*      */ import javafx.scene.layout.BorderPane;
/*      */ import javafx.scene.layout.ColumnConstraints;
/*      */ import javafx.scene.layout.GridPane;
/*      */ import javafx.scene.layout.HBox;
/*      */ import javafx.scene.layout.Region;
/*      */ import javafx.scene.layout.VBox;
/*      */ import javafx.stage.WindowEvent;
/*      */ 
/*      */ public final class WurmSettingsFX
/*      */   extends WurmStage
/*      */ {
/*      */   private static final int WIDTH = 800;
/*      */   private static final int HEIGHT = 600;
/*   64 */   private static HashMap<String, ArrayList<String>> currentKeybinds = new HashMap<>();
/*      */   
/*      */   private static final WurmSettingsFX instance;
/*      */   
/*      */   private static final String CAT_GAME = "Game";
/*      */   
/*      */   private static final String CAT_GRAPHICS = "Graphics";
/*      */   
/*      */   private static final String CAT_SOUND = "Sound";
/*      */   
/*      */   static {
/*   75 */     lazyTabLoadingListener = ((observable, oldValue, newValue) -> {
/*      */         if (newValue instanceof WurmSettingsTab) {
/*      */           WurmSettingsTab settingsTab = (WurmSettingsTab)newValue;
/*      */           
/*      */           settingsTab.finalizeTab();
/*      */         } 
/*      */       });
/*   82 */     instance = new WurmSettingsFX();
/*   83 */     instance.setTitle("Wurm Online - Settings");
/*      */     
/*   85 */     instance.addCategory("Game", true);
/*   86 */     instance.addCategory("Graphics", true);
/*   87 */     instance.addCategory("Adv. Graphics", true);
/*   88 */     instance.addCategory("Post-Process", true);
/*   89 */     instance.addCategory("Sound", true);
/*   90 */     instance.addCategory("Text", true);
/*   91 */     instance.addCategory("Compatibility", false);
/*      */     
/*   93 */     instance.addOption("Game", (OptionControl<?>)new BooleanOptionControl(Options.chatCensor, "Chat Censor", "Censor bad language in chat messages in game. Recommended: On", true));
/*      */     
/*   95 */     instance.addOption("Game", (OptionControl<?>)new BooleanOptionControl(Options.inverseMouse, "Inverse Mouse", "Inverse mouse controls. Recommended: Off", true));
/*      */ 
/*      */     
/*   98 */     instance.addOption("Game", (OptionControl<?>)new RangeOptionControl(Options.freeLookModeSensitivity, "Free look mode mouse sensitivity", "Sets the mouse sensitivity when in free look mode", true));
/*      */     
/*  100 */     instance.addOption("Game", (OptionControl<?>)new BooleanOptionControl(Options.freeLookModeDisableOnOpenComponent, "Disable free look mode on open component", "Disable free look mode when open component, example open inventory", true));
/*      */     
/*  102 */     instance.addOption("Game", (OptionControl<?>)new BooleanOptionControl(Options.freeLookModeDisableOnCloseComponent, "Disable free look mode on close component", "Disable free look mode when closing component, example closing inventory", true));
/*      */     
/*  104 */     instance.addOption("Game", (OptionControl<?>)new BooleanOptionControl(Options.freeLookModeDisableOnCombat, "Disable free look mode on combat", "Disable free look mode when entering combat", true));
/*      */ 
/*      */     
/*  107 */     instance.addOption("Game", (OptionControl<?>)new BooleanOptionControl(Options.loadInventoryStartup, "Pre-fetch Inventory", "Whether to load the inventory contents at loading time or not. Recommended: On", true));
/*      */     
/*  109 */     instance.addOption("Game", (OptionControl<?>)new BooleanOptionControl(Options.colorItemsDamage, "Show damage on items", "Toggles color display for damaged items in inventories", false));
/*      */     
/*  111 */     instance.addOption("Game", (OptionControl<?>)new BooleanOptionControl(Options.enableQuickKeybinds, "Enable quick keybinds", "Enable keybinding using holding a key over a context option", true));
/*      */ 
/*      */     
/*  114 */     instance.addSpacer("Game");
/*      */     
/*  116 */     instance.addOption("Game", (OptionControl<?>)new BooleanOptionControl(Options.hidePersonalGoalOnStarup, "Hide personal goal on startup", "Prevents the server from opening the personal goal window automatically when logging in.", true));
/*      */ 
/*      */     
/*  119 */     instance.addOption("Game", (OptionControl<?>)new BooleanOptionControl(Options.hideOnScreenInfoMessages, "Hide info on screen messages", "If checked the info on screen messages will not be shown, example when a player is added to your village.", true));
/*      */     
/*  121 */     instance.addOption("Game", (OptionControl<?>)new BooleanOptionControl(Options.hideOnScreenFailMessages, "Hide fail on screen messages", "If checked the fail on screen messages will not be shown, example when standing too far away from an item when preforming an action.", true));
/*      */     
/*  123 */     instance.addOption("Game", (OptionControl<?>)new BooleanOptionControl(Options.hideOnScreenHostileMessages, "Hide hostile on screen messages", "If checked the hostile on screen messages will not be shown, example when a guard tower is being capped.", true));
/*      */ 
/*      */     
/*  126 */     instance.addOption("Game", (OptionControl<?>)new InverseBooleanOptionControl(Options.hideMenuExamine, "Show 'Examine' in Menus", "Adds the \"Examine\" action to right click menus. Recommended: On", true));
/*      */     
/*  128 */     instance.addOption("Game", (OptionControl<?>)new InverseBooleanOptionControl(Options.hideMenuNoTarget, "Show 'No Target' in Menus", "Adds the \"No Target\" action to right click menus. Recommended: On", true));
/*      */     
/*  130 */     instance.addOption("Game", (OptionControl<?>)new InverseBooleanOptionControl(Options.hideMenuSpamMode, "Show 'Spam Mode' in Menus", "Adds the \"Spam Mode\" action to right click menus. Recommended: On", true));
/*      */     
/*  132 */     instance.addOption("Game", (OptionControl<?>)new InverseBooleanOptionControl(Options.hideMenuStop, "Show 'Stop' in Menus", "Adds the \"Stop\" action to right click menus. Recommended: On", true));
/*      */     
/*  134 */     instance.addOption("Game", (OptionControl<?>)new BooleanOptionControl(Options.showBodyInInventory, "Show Body in Inventory", "Adds player body parts to the inventory window. Recommended: Off", true));
/*      */     
/*  136 */     instance.addOption("Game", (OptionControl<?>)new BooleanOptionControl(Options.showOldQuickbarButtons, "Show Old Quickbar", "Uses the old quickbar display. Recommended: Off", true));
/*      */     
/*  138 */     instance.addOption("Game", (OptionControl<?>)new BooleanOptionControl(Options.localInEvent, "Show Local in Event", "Adds the local player list to the event window instead of the chat window. Recommended: On", true));
/*      */     
/*  140 */     instance.addOption("Game", (OptionControl<?>)new BooleanOptionControl(Options.hideInactiveFriendsFromList, "Hide Inactive Friends", "Hides all friends who have not logged in for at least a year.", true));
/*      */     
/*  142 */     instance.addSpacer("Game");
/*  143 */     instance.addOption("Game", (OptionControl<?>)new BooleanOptionControl(Options.treeListOutline, "Outline Hovered Item in Lists", "Shows an outline around any hovered item in any list. Recommended: On", true));
/*      */     
/*  145 */     instance.addOption("Game", (OptionControl<?>)new BooleanOptionControl(Options.materialAsSuffix, "Show Material Suffix on Items", "Adds the material of items to the end of their name. Recommended: On", true));
/*      */     
/*  147 */     instance.addOption("Game", (OptionControl<?>)new BooleanOptionControl(Options.shiftDragEnabled, "Enable Shift-Drag in GUI", "Allows shift-dragging items to select a certain amount to move. Recommended: On", true));
/*      */     
/*  149 */     instance.addOption("Game", (OptionControl<?>)new RangeSpinOptionControl(Options.shiftDragDefault, "Default Shift-Drag Value", "Default value for shift-drag behaviour.", true));
/*      */     
/*  151 */     instance.addOption("Game", (OptionControl<?>)new MultiOptionControl(Options.guiSkins, "GUI Skin", "Which GUI skin is used in-game.", true));
/*      */     
/*  153 */     instance.addOption("Game", (OptionControl<?>)new MultiOptionControl(Options.guiTransparancy, "GUI Opacity", "Controls the opacity of all in-game windows. Recommended: 75%", true));
/*      */     
/*  155 */     instance.addSpacer("Game");
/*  156 */     instance.addOption("Game", (OptionControl<?>)new ColorOptionControl(Options.colorNeutralOutline, "Neutral Outline", "Color of neutral entities' outlines", true));
/*      */     
/*  158 */     instance.addOption("Game", (OptionControl<?>)new ColorOptionControl(Options.colorAllyOutline, "Allied Outline", "Color of allies' outlines", true));
/*      */     
/*  160 */     instance.addOption("Game", (OptionControl<?>)new ColorOptionControl(Options.colorFriendOutline, "Friend Outline", "Color of friends' outlines", true));
/*      */     
/*  162 */     instance.addOption("Game", (OptionControl<?>)new ColorOptionControl(Options.colorMaroon, "Hostile Outline", "Color of enemies' outlines", true));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  167 */     instance.addOption("Graphics", (OptionControl<?>)new DisplayOptionControl(Options.screenSettings, "Display options", null, false));
/*  168 */     instance.addOption("Graphics", (OptionControl<?>)new FloatRangeOptionControl(Options.screenBrightness, "Display Brightness", "Default brightness: 0", true));
/*  169 */     instance.addSpacer("Graphics");
/*  170 */     instance.addOption("Graphics", (OptionControl<?>)new MultiOptionControl(Options.rendererType, "Renderer", "Recommended: Modern", false));
/*  171 */     instance.addSpacer("Graphics");
/*  172 */     instance.addOption("Graphics", (OptionControl<?>)new MultiOptionControl(Options.terrainDetail, "Terrain Detail", "How detailed the terrain is, higher will make farther terrain look better. Recommended: High", false));
/*      */     
/*  174 */     instance.addOption("Graphics", (OptionControl<?>)new MultiOptionControl(Options.tileDecorations, "Tile Detail", "Sets the amount of tile decoration on each tile. Recommended: Dense", false));
/*      */     
/*  176 */     instance.addOption("Graphics", (OptionControl<?>)new MultiOptionControl(Options.skyDetail, "Sky Detail", "How detailed the sky and clouds are. Recommended: High", true));
/*      */     
/*  178 */     instance.addOption("Graphics", (OptionControl<?>)new MultiOptionControl(Options.caveDetail, "Cave Detail", "How detailed caves look. Recommended: High", true));
/*      */     
/*  180 */     instance.addOption("Graphics", (OptionControl<?>)new MultiOptionControl(Options.shadowLevel, "Shadow Detail", "How detailed shadows are. Recommended: Disabled", true));
/*      */     
/*  182 */     instance.addOption("Graphics", (OptionControl<?>)new MultiOptionControl(Options.shadowMapSize, "Shadowmap Size", "Sets size of the shadow map. Recommended: Medium", true));
/*      */     
/*  184 */     instance.addSpacer("Graphics");
/*  185 */     instance.addOption("Graphics", (OptionControl<?>)new MultiOptionControl(Options.waterDetail, "Water Detail", "How detailed the water is. High setting will allow reflection. Recommended: High", true));
/*      */     
/*  187 */     instance.addOption("Graphics", (OptionControl<?>)new MultiOptionControl(Options.reflections, "Water Reflections", "Sets what is reflected in water. May have an impact on performance. Recommended: Almost Everything", true));
/*      */     
/*  189 */     instance.addSpacer("Graphics");
/*  190 */     instance.addOption("Graphics", (OptionControl<?>)new BooleanOptionControl(Options.renderDistant, "Distant Terrain", "Whether to render less detailed distant terrain. Recommended: On", false));
/*      */     
/*  192 */     instance.addOption("Graphics", (OptionControl<?>)new MultiOptionControl(Options.treeRenderingDistance, "Tree Render Dist.", "How far away trees will start to render. Recommended: Far", true));
/*      */     
/*  194 */     instance.addOption("Graphics", (OptionControl<?>)new MultiOptionControl(Options.itemCreatureRenderingDistance, "Item & Creature Render Dist.", "How far away items and creatures will start to render. Recommended: Far", true));
/*      */     
/*  196 */     instance.addOption("Graphics", (OptionControl<?>)new MultiOptionControl(Options.structureRenderingDistance, "Structure Render Dist.", "How far away houses and bridges will start to render. Recommended: Far", true));
/*      */     
/*  198 */     instance.addSpacer("Graphics");
/*  199 */     instance.addOption("Graphics", (OptionControl<?>)new MultiOptionControl(Options.colladaAnimations, "Animation Quality", "How detailed and smooth all animations are. Recommended: High", false));
/*      */     
/*  201 */     instance.addOption("Graphics", (OptionControl<?>)new MultiOptionControl(Options.selfAnimationplayback, "Player Animations", "Sets which animations to play for all player characters. Recommended: All", false));
/*      */     
/*  203 */     instance.addOption("Graphics", (OptionControl<?>)new BooleanOptionControl(Options.mountRotation, "Rotate Player w/ Mount", "Player model rotates with mount/vehicle.", true));
/*      */     
/*  205 */     instance.addOption("Graphics", (OptionControl<?>)new BooleanOptionControl(Options.cameraBob, "Enable Head Bob", "Camera follows the animations.", true));
/*      */     
/*  207 */     instance.addSpacer("Graphics");
/*  208 */     instance.addOption("Graphics", (OptionControl<?>)new BooleanOptionControl(Options.renderSunGlare, "Sun Glare", "Enables a glar around the sun. Recommended: Off", true));
/*      */     
/*  210 */     instance.addOption("Graphics", (OptionControl<?>)new BooleanOptionControl(Options.renderPicked, "Outline Hovered Objects", "Renders an outline on hovered objects. Recommended: On", true));
/*      */ 
/*      */     
/*  213 */     instance.addOption("Adv. Graphics", (OptionControl<?>)new BooleanOptionControl(Options.vsyncEnabled, "VSync", "Synchronize game refresh with monitor refresh. Recommended: On", false));
/*      */     
/*  215 */     instance.addOption("Adv. Graphics", (OptionControl<?>)new BooleanOptionControl(Options.fpsLimitEnabled, "FPS Limit", "Allow the restricting of FPS to a set number. Recommended: Off", false));
/*      */     
/*  217 */     instance.addOption("Adv. Graphics", (OptionControl<?>)new RangeOptionControl(Options.fpsLimit, "FPS Limit", "Set FPS to limit to. Recommended: 60", false));
/*      */     
/*  219 */     instance.addOption("Adv. Graphics", (OptionControl<?>)new RangeOptionControl(Options.fpsLimitBackground, "FPS Limit (Background)", "Set FPS to limit to while the game is in the background. Recommended: 30", false));
/*      */     
/*  221 */     instance.addSpacer("Adv. Graphics");
/*  222 */     instance.addOption("Adv. Graphics", (OptionControl<?>)new MultiOptionControl(Options.maxTextureSize, "Texture Quality", "General texture quality. Recommended: Very High", false));
/*      */     
/*  224 */     instance.addOption("Adv. Graphics", (OptionControl<?>)new BooleanOptionControl(Options.normalMapping, "Use normal mapping", "Adds visual depth to textures.", false));
/*  225 */     instance.addSpacer("Adv. Graphics");
/*  226 */     instance.addOption("Adv. Graphics", (OptionControl<?>)new MultiOptionControl(Options.reflectionTextureSize, "Reflection Detail", "How detailed water reflections are. Recommended: High", true));
/*      */     
/*  228 */     instance.addOption("Adv. Graphics", (OptionControl<?>)new MultiOptionControl(Options.offscreenTextureSize, "Terrain/Shadow Detail", "How detailed terrain and some shadows are. Recommended: High", true));
/*      */     
/*  230 */     instance.addOption("Adv. Graphics", (OptionControl<?>)new BooleanOptionControl(Options.phobiaModels, "Phobia Mode", "If checked, models that are considered phobic will be switched to a blob.", true));
/*      */     
/*  232 */     instance.addOption("Adv. Graphics", (OptionControl<?>)new BooleanOptionControl(Options.prettyWeather, "Detailed Weather", "Improves weather effects. Recommended: On", true));
/*      */     
/*  234 */     instance.addOption("Adv. Graphics", (OptionControl<?>)new BooleanOptionControl(Options.useNonAlphaParticles, "Ambient Environment", "Renders birds, butterflies, fish and falling leaves. Recommended: On", true));
/*      */     
/*  236 */     instance.addOption("Adv. Graphics", (OptionControl<?>)new BooleanOptionControl(Options.useAlphaParticles, "Particles & Effects", "Renders particles & effects, e.g. smoke and fire. Recommended: On", true));
/*      */     
/*  238 */     instance.addOption("Adv. Graphics", (OptionControl<?>)new BooleanOptionControl(Options.prettyTrees, "Pretty Trees", "Renders trees as high quality models instead of flat textures. Recommended: On", true));
/*      */     
/*  240 */     instance.addSpacer("Adv. Graphics");
/*  241 */     instance.addOption("Adv. Graphics", (OptionControl<?>)new MultiOptionControl(Options.anisotropicFilteringLevel, "Anisotropic Filtering", "How details textures look at an oblique angle at a distance. Recommended: 4", false));
/*      */     
/*  243 */     instance.addOption("Adv. Graphics", (OptionControl<?>)new MultiOptionControl(Options.antialiasSampleLevel, "Antialiasing", "Reduces jagged edges on objects. Recommended: 2", false));
/*      */     
/*  245 */     instance.addOption("Adv. Graphics", (OptionControl<?>)new BooleanOptionControl(Options.enableLod, "LoD (Level of Detail)", "Allow models to change detail depending on their distance. Recommended: On", false));
/*      */     
/*  247 */     instance.addOption("Adv. Graphics", (OptionControl<?>)new MultiOptionControl(Options.lod, "LoD Distance", "Distance to start using LoD from. Recommended: Normal", false));
/*      */     
/*  249 */     instance.addOption("Adv. Graphics", (OptionControl<?>)new BooleanOptionControl(Options.limitDynamicLights, "Limit max dynamic lights", "Enables the max dynamic lights limit", true));
/*      */     
/*  251 */     instance.addOption("Adv. Graphics", (OptionControl<?>)new RangeOptionControl(Options.maxDynamicLights, "Max Dynamic Lights (if limit is enabled)", "If set to non-zero, limit the maximum number of dynamic lights in rendering to the set number. Recommended: 0", true));
/*      */     
/*  253 */     instance.addOption("Adv. Graphics", (OptionControl<?>)new BooleanOptionControl(Options.enableContributionCulling, "Contribution Culling", "Disables rendering of models if they are under a very small rendering size. Recommended: Off", true));
/*      */     
/*  255 */     instance.addOption("Adv. Graphics", (OptionControl<?>)new RangeOptionControl(Options.contributionCullingStatic, "Contribution Culling Dist.", "Distance to start using contribution culling from. Recommended: 200", true));
/*      */     
/*  257 */     instance.addSpacer("Adv. Graphics");
/*  258 */     instance.addOption("Adv. Graphics", (OptionControl<?>)new RangeOptionControl(Options.fovHorizontal, "Field of View", "Horizontal FoV of the in-game camera. Recommended: 80", false));
/*      */     
/*  260 */     instance.addOption("Adv. Graphics", (OptionControl<?>)new BooleanOptionControl(Options.highResBinoculars, "Detailed Spyglass", "Use high resolution when using a spyglass.", false));
/*      */     
/*  262 */     instance.addOption("Adv. Graphics", (OptionControl<?>)new MultiOptionControl(Options.modelLoaderThreadCount, "Model Loading Threads", "Sets how many models can be loaded simultaneously. Recommended: CPU Core Count", false));
/*      */     
/*  264 */     instance.addOption("Adv. Graphics", (OptionControl<?>)new MultiOptionControl(Options.modelLoaderThreadPriority, "Model Loading Priority", "Sets how much priority is given to each model loading thread. Recommended: Normal", false));
/*      */     
/*  266 */     instance.addOption("Adv. Graphics", (OptionControl<?>)new MultiOptionControl(Options.screenshotFileFormat, "Screenshot File Format", "Format to save screenshot images in. Recommended: JPG", false));
/*      */ 
/*      */     
/*  269 */     instance.addOption("Post-Process", (OptionControl<?>)new MultiOptionControl(Options.resolutionScale, "Resolution Scale", "Supersampling - renders in higher resolution, very slow, no jagged edges", true));
/*  270 */     instance.addOption("Post-Process", (OptionControl<?>)new BooleanOptionControl(Options.useFXAA, "Antialiasing (FXAA)", "Fast postprocess antialiasing", true));
/*      */     
/*  272 */     instance.addOption("Post-Process", (OptionControl<?>)new BooleanOptionControl(Options.useBloom, "Bloom", "Brighten light areas", true));
/*      */     
/*  274 */     instance.addOption("Post-Process", (OptionControl<?>)new BooleanOptionControl(Options.useVignette, "Vignette", "Darken areas on screen borders", true));
/*      */ 
/*      */ 
/*      */     
/*  278 */     instance.addOption("Sound", (OptionControl<?>)new MultiOptionControl(Options.soundEngine, "Sound Engine", "Sets whether to use a software sound engine, hardware (OpenAL) sound engine, or disable sound all together.", false));
/*      */     
/*  280 */     instance.addOption("Sound", (OptionControl<?>)new RangeOptionControl(Options.soundAlGain, "Master Volume", "Sets the volume of sounds played in-game. Default: 10", true));
/*      */     
/*  282 */     instance.addSpacer("Sound");
/*  283 */     instance.addOption("Sound", (OptionControl<?>)new BooleanOptionControl(Options.playMusic, "Music", "Enables the playback of background music tracks. Recommended: On", true));
/*      */     
/*  285 */     instance.addOption("Sound", (OptionControl<?>)new RangeOptionControl(Options.musicsLevel, "Music Volume", "Sets the volume of music played in-game. Default: 5", true));
/*      */     
/*  287 */     instance.addOption("Sound", (OptionControl<?>)new BooleanOptionControl(Options.playFootsteps, "Footsteps", "Enables the playback of footsteps. Recommended: On", true));
/*      */     
/*  289 */     instance.addOption("Sound", (OptionControl<?>)new RangeOptionControl(Options.footStepsLevel, "Footsteps Volume", "Sets the volume of footsteps played in-game. Default: 10", true));
/*      */ 
/*      */ 
/*      */     
/*  293 */     instance.addOption("Sound", (OptionControl<?>)new RangeOptionControl(Options.buzzLevel, "Background Static Volume", "Sets the volume of background static played in-game. Default: 2", true));
/*      */     
/*  295 */     instance.addOption("Sound", (OptionControl<?>)new BooleanOptionControl(Options.playAmbients, "Ambient Sounds", "Enables the playback of ambient sounds specific to the current time and location. Recommended: On", true));
/*      */     
/*  297 */     instance.addOption("Sound", (OptionControl<?>)new BooleanOptionControl(Options.playWeather, "Weather", "Enables the playback of weather sounds. Recommended: On", true));
/*      */     
/*  299 */     instance.addOption("Sound", (OptionControl<?>)new BooleanOptionControl(Options.playWork, "Action Sounds", "Enables the playback of action sounds like hammering and sawing. Recommended: On", true));
/*      */     
/*  301 */     instance.addOption("Sound", (OptionControl<?>)new BooleanOptionControl(Options.playCombat, "Combat Sounds", "Enables the playback of combat sounds. Recommended: On", true));
/*      */     
/*  303 */     instance.addOption("Sound", (OptionControl<?>)new BooleanOptionControl(Options.playDoor, "Door Sounds", "Enables the playback of door sounds. Recommended: On", true));
/*      */     
/*  305 */     instance.addOption("Sound", (OptionControl<?>)new BooleanOptionControl(Options.playEmotes, "Emotes", "Enables the playback of emotes. Recommended: On", true));
/*      */     
/*  307 */     instance.addOption("Sound", (OptionControl<?>)new BooleanOptionControl(Options.playPMAlert, "PM Alerts", "Enables the playback of alert for new private messages.", true));
/*      */     
/*  309 */     instance.addSpacer("Sound");
/*  310 */     instance.addOption("Sound", (OptionControl<?>)new BooleanOptionControl(Options.cacheSounds, "Cache Decoded Sounds", "Stores decoded sounds in RAM for re-use. Reduces CPU load at the cost of using more RAM.", true));
/*      */     
/*  312 */     instance.addOption("Sound", (OptionControl<?>)new BooleanOptionControl(Options.soundDoppler, "Doppler Effect", "Enables Doppler effect in-game. Only available with OpenAL sound engine.", true));
/*      */ 
/*      */     
/*  315 */     instance.addOption("Text", (OptionControl<?>)new RangeOptionControl(Options.fontSizeStatic, "Static Font Size", "Sets the font size for static text in tab headers and other areas. Default: " + Options.fontSizeStatic.defaultValue, false));
/*      */     
/*  317 */     instance.addOption("Text", (OptionControl<?>)new RangeOptionControl(Options.fontSizeDefault, "Default Font Size", "Sets the font size for most text in game. Default: " + Options.fontSizeDefault.defaultValue, false));
/*      */     
/*  319 */     instance.addOption("Text", (OptionControl<?>)new RangeOptionControl(Options.fontSizeHeader, "Header Font Size", "Sets the font size for headers in game. Default: " + Options.fontSizeHeader.defaultValue, false));
/*      */     
/*  321 */     instance.addOption("Text", (OptionControl<?>)new MultiOptionControl(Options.enableFontSmoothing, "Text Antialiasing", "Enables antialiasing on all text in game. Recommended: On", false));
/*      */     
/*  323 */     instance.addSpacer("Text");
/*  324 */     instance.addOption("Text", (OptionControl<?>)new MultiOptionControl(Options.eventLogRotation, "Event Message Logging", "Enables and sets log rotations for the event window. Recommended: Monthly Files", false));
/*      */     
/*  326 */     instance.addOption("Text", (OptionControl<?>)new MultiOptionControl(Options.ircLogRotation, "IRC Message Logging", "Enables and sets log rotations for the irc window. Recommended: Monthly Files", false));
/*      */     
/*  328 */     instance.addOption("Text", (OptionControl<?>)new MultiOptionControl(Options.otherLogRotation, "Other Message Logging", "Enables and sets log rotations for all other messages. Recommended: Monthly Files", false));
/*      */     
/*  330 */     instance.addOption("Text", (OptionControl<?>)new BooleanOptionControl(Options.logExtraErrors, "Log Obscure Errors", "Logs trivial messages to console. Only need to enable if told to by a developer. Recommended: Off", false));
/*      */     
/*  332 */     instance.addSpacer("Text");
/*  333 */     instance.addOption("Text", (OptionControl<?>)new BooleanOptionControl(Options.timestamps, "Timestamps", "All messages logged will include a timestamp. Recommended: On", true));
/*      */     
/*  335 */     instance.addOption("Text", (OptionControl<?>)new BooleanOptionControl(Options.markTextRead, "Mark Text As Read", "Marks text as read when switching away from the tab. Recommended: On", true));
/*      */     
/*  337 */     instance.addOption("Text", (OptionControl<?>)new MultiOptionControl(Options.skillgainMinimum, "Skill Tab Updates", "How often notifications of skill gain will be given. Recommended: Per 1.0 Increase", true));
/*      */     
/*  339 */     instance.addOption("Text", (OptionControl<?>)new BooleanOptionControl(Options.hideAlignmentSkillgain, "Hide Alignment Updates", "Hides skill update messages for Alignment changes. Recommended: On", true));
/*      */     
/*  341 */     instance.addOption("Text", (OptionControl<?>)new BooleanOptionControl(Options.hideFavorSkillgain, "Hide Favor Updates", "Hides skill update messages for Favor changes. Recommended: On", true));
/*      */     
/*  343 */     instance.addOption("Text", (OptionControl<?>)new BooleanOptionControl(Options.saveSkillsOnExit, "Save Skills On Exit", "Saves all skills to a text file when exiting Wurm. Recommended: Off", true));
/*      */     
/*  345 */     instance.addSpacer("Text");
/*  346 */     instance.addOption("Text", (OptionControl<?>)new MultiOptionControl(Options.sendClientData, "Send Client Data", "Sends data to the Wurm Online servers for debugging information. No personal information is sent.", true));
/*      */     
/*  348 */     instance.addOption("Text", (OptionControl<?>)new MultiOptionControl(Options.ircNotifications, "IRC Tab Notifications", "Sets when IRC tabs will blink for new messages.", true));
/*      */     
/*  350 */     instance.addOption("Text", (OptionControl<?>)new MultiOptionControl(Options.keyboardLayout, "Keyboard Layout", "Windows Only. Changes the keyboard layout. Recommended: Default", false));
/*      */     
/*  352 */     instance.addSpacer("Text");
/*  353 */     instance.addOption("Text", (OptionControl<?>)new MultiOptionControl(Options.customTimerSource, "Custom Timer Source", "Source location for saving & loading custom timer values.", false));
/*      */     
/*  355 */     instance.addOption("Text", (OptionControl<?>)new MultiOptionControl(Options.keybindingsSource, "Keybindings Source", "Source location for saving & loading keybindings.", false));
/*      */     
/*  357 */     instance.addOption("Text", (OptionControl<?>)new MultiOptionControl(Options.autorunSource, "Autorun Source", "Source location for the autorun file.", false));
/*      */     
/*  359 */     instance.addOption("Text", (OptionControl<?>)new MultiOptionControl(Options.execSource, "Exec Source", "Source location for scripts for exec commands.", false));
/*      */     
/*  361 */     instance.addSpacer("Text");
/*  362 */     instance.addOption("Text", (OptionControl<?>)new MultiOptionControl(Options.multiColorUsage, "Colored chat text", "Chat tabs that should use colored text", true));
/*      */     
/*  364 */     instance.addSpacer("Text");
/*  365 */     instance.addOption("Text", (OptionControl<?>)new ColorOptionControl(Options.colorSystem, "IRC System Text", "Color of IRC system text.", true));
/*      */     
/*  367 */     instance.addOption("Text", (OptionControl<?>)new ColorOptionControl(Options.colorError, "IRC Error Text", "Color of IRC error text.", true));
/*      */     
/*  369 */     instance.addOption("Text", (OptionControl<?>)new ColorOptionControl(Options.colorWhite, "White Text - General", "Color of white text.", true));
/*      */     
/*  371 */     instance.addOption("Text", (OptionControl<?>)new ColorOptionControl(Options.colorBlack, "Black Text", "Color of black text.", true));
/*      */     
/*  373 */     instance.addOption("Text", (OptionControl<?>)new ColorOptionControl(Options.colorNavyBlue, "Navy Blue Text", "Color of navy blue text.", true));
/*      */     
/*  375 */     instance.addOption("Text", (OptionControl<?>)new ColorOptionControl(Options.colorGreen, "Green Text - Combat Good", "Color of green text.", true));
/*      */     
/*  377 */     instance.addOption("Text", (OptionControl<?>)new ColorOptionControl(Options.colorRed, "Red Text - Enemy Names", "Color of red text.", true));
/*      */     
/*  379 */     instance.addOption("Text", (OptionControl<?>)new ColorOptionControl(Options.colorMaroon, "Maroon Text", "Color of maroon text.", true));
/*      */     
/*  381 */     instance.addOption("Text", (OptionControl<?>)new ColorOptionControl(Options.colorPurple, "Purple Text", "Color of purple text.", true));
/*      */     
/*  383 */     instance.addOption("Text", (OptionControl<?>)new ColorOptionControl(Options.colorOrange, "Orange Text - Combat Bad", "Color of orange text.", true));
/*      */     
/*  385 */     instance.addOption("Text", (OptionControl<?>)new ColorOptionControl(Options.colorYellow, "Yellow Text - GM Names", "Color of yellow text.", true));
/*      */     
/*  387 */     instance.addOption("Text", (OptionControl<?>)new ColorOptionControl(Options.colorLime, "Lime Text - Allied Names", "Color of lime text.", true));
/*      */     
/*  389 */     instance.addOption("Text", (OptionControl<?>)new ColorOptionControl(Options.colorTeal, "Teal Text", "Color of teal text.", true));
/*      */     
/*  391 */     instance.addOption("Text", (OptionControl<?>)new ColorOptionControl(Options.colorCyan, "Cyan Text - Combat Special", "Color of cyan text.", true));
/*      */     
/*  393 */     instance.addOption("Text", (OptionControl<?>)new ColorOptionControl(Options.colorRoyalBlue, "Royal Blue Text - Neutral Names", "Color of royal blue text.", true));
/*      */     
/*  395 */     instance.addOption("Text", (OptionControl<?>)new ColorOptionControl(Options.colorFuchsia, "Fuchsia Text", "Color of fuchsia text.", true));
/*      */     
/*  397 */     instance.addOption("Text", (OptionControl<?>)new ColorOptionControl(Options.colorGrey, "Grey Text - Friend Names", "Color of grey text.", true));
/*      */     
/*  399 */     instance.addOption("Text", (OptionControl<?>)new ColorOptionControl(Options.colorSilver, "Silver Text", "Color of silver text.", true));
/*      */     
/*  401 */     instance.addOption("Text", (OptionControl<?>)new ColorOptionControl(Options.colorEnchantName, "Enchant Name Text", "Color of enchant name text.", true));
/*      */     
/*  403 */     instance.addOption("Text", (OptionControl<?>)new ColorOptionControl(Options.colorEnchantDesc, "Enchant Description Text", "Color of enchant description text.", true));
/*      */     
/*  405 */     instance.addOption("Text", (OptionControl<?>)new ColorOptionControl(Options.colorEnchantPower, "Enchant Power Text", "Color of enchant power text.", true));
/*      */     
/*  407 */     instance.addOption("Text", (OptionControl<?>)new ColorOptionControl(Options.colorAcid, "Acid Damage Text", "Color of acid damage text.", true));
/*      */     
/*  409 */     instance.addOption("Text", (OptionControl<?>)new ColorOptionControl(Options.colorFire, "Fire Damage Text", "Color of fire damage text.", true));
/*      */     
/*  411 */     instance.addOption("Text", (OptionControl<?>)new ColorOptionControl(Options.colorFrost, "Frost Damage Text", "Color of frost damage text.", true));
/*      */ 
/*      */     
/*  414 */     instance.addOption("Compatibility", (OptionControl<?>)new MultiOptionControl((MultiOption)Options.useMultiDraw, "Multidraw Support", "Used for certain Intel workarounds.", false));
/*      */     
/*  416 */     instance.addOption("Compatibility", (OptionControl<?>)new MultiOptionControl((MultiOption)Options.useGLSL, "GLSL Support", "Used for certain ATI workarounds.", false));
/*      */     
/*  418 */     instance.addOption("Compatibility", (OptionControl<?>)new MultiOptionControl((MultiOption)Options.useVBO, "VBO Support", "Used for certain Intel workarounds.", false));
/*      */     
/*  420 */     instance.addOption("Compatibility", (OptionControl<?>)new MultiOptionControl((MultiOption)Options.useFBO, "FBO Support", "Used for certain Intel workarounds.", false));
/*      */     
/*  422 */     instance.addOption("Compatibility", (OptionControl<?>)new MultiOptionControl((MultiOption)Options.useAutoMipMaps, "Automatic Mipmap Support", "Disabling this will crash your game on startup.", false));
/*      */     
/*  424 */     instance.addOption("Compatibility", (OptionControl<?>)new MultiOptionControl((MultiOption)Options.useNonPowerOfTwo, "Non Power-Of-Two Textures", "Used for certain ATI workarounds.", false));
/*      */ 
/*      */ 
/*      */     
/*  428 */     instance.addOption("Compatibility", (OptionControl<?>)new InverseBooleanOptionControl(Options.useFastClockWorkAround, "Disable Clock Protection", "Disables system clock protection.", false));
/*      */     
/*  430 */     instance.addOption("Compatibility", (OptionControl<?>)new BooleanOptionControl(Options.useNanoTimer, "NanoTime Support", "Enables use of nanoTime timers.", false));
/*      */     
/*  432 */     instance.addOption("Compatibility", (OptionControl<?>)new BooleanOptionControl(Options.debugMode, "Debug Mode", "Debug mode for finding errors. Causes the client to run slower than normal.", false));
/*      */ 
/*      */     
/*  435 */     List<PlayerKeybindCategory> categoryList = Arrays.asList(PlayerKeybindCategory.values());
/*  436 */     ArrayList<String> nameList = new ArrayList<>();
/*  437 */     for (PlayerKeybindCategory pk : categoryList) {
/*  438 */       if (pk.getIsVisible())
/*  439 */         nameList.add(pk.getName()); 
/*      */     } 
/*  441 */     String[] catList = nameList.<String>toArray(new String[nameList.size()]);
/*      */     
/*  443 */     instance.addParentCategory("Keybinds", true, catList);
/*      */     
/*  445 */     for (PlayerKeybind pk : Arrays.<PlayerKeybind>asList(PlayerKeybind.values()))
/*  446 */       instance.addOption("Keybinds", pk.getCategory().getName(), (OptionControl<?>)new KeybindOptionControl(pk)); 
/*      */   }
/*      */   private static final String CAT_ADV_GRAPHICS = "Adv. Graphics"; private static final String CAT_POSTPROCESS = "Post-Process"; private static final String CAT_TEXT = "Text"; private static final String CAT_COMPAT = "Compatibility";
/*      */   private static final String CAT_KEYBINDS = "Keybinds";
/*      */   private static ChangeListener<? super Tab> lazyTabLoadingListener;
/*      */   private static final int LABEL_SPACE_PERCENT = 35;
/*      */   private static final int HELP_BUTTON_SPACE_PERCENT = 7;
/*      */   private static final int CONTROL_SPACE_PERCENT = 53;
/*      */   
/*      */   public static WurmSettingsFX getInstance(boolean launcher) {
/*  456 */     instance.checkSettingsVisibility(launcher);
/*  457 */     instance.inLauncher = launcher;
/*      */     
/*  459 */     return instance;
/*      */   }
/*      */ 
/*      */   
/*      */   private static final int NULL_SPACE_PERCENT = 5;
/*      */   
/*      */   private static final double DEFAULT_SPACER_HEIGHT = 15.0D;
/*      */   
/*      */   private final TabPane tabsPanel;
/*      */   
/*      */   private final Map<String, WurmSettingsTab> tabsMap;
/*      */   
/*      */   private final Map<String, WurmSettingsParentTab> parentTabsMap;
/*      */   
/*      */   private boolean inLauncher = true;
/*      */   
/*      */   public boolean keybindsNeedUpdate = false;
/*      */   
/*      */   public boolean closeSettings = false;
/*      */   
/*  479 */   private ServerBrowserFX launcherWindow = null;
/*      */   
/*      */   private WurmSettingsFX() {
/*  482 */     setResizable(false);
/*      */     
/*  484 */     this.tabsMap = new LinkedHashMap<>();
/*  485 */     this.parentTabsMap = new LinkedHashMap<>();
/*      */     
/*  487 */     BorderPane mainPanel = new BorderPane();
/*      */     
/*  489 */     this.tabsPanel = new TabPane();
/*  490 */     this.tabsPanel.getSelectionModel().selectedItemProperty().addListener(lazyTabLoadingListener);
/*      */     
/*  492 */     Button saveButton = new Button("Save");
/*  493 */     saveButton.setOnAction(this::saveAllSettingsAndClose);
/*  494 */     Button saveAsButton = new Button("Save As");
/*  495 */     saveAsButton.setOnAction(this::saveAsSettingsAndClose);
/*  496 */     Button cancelButton = new Button("Cancel");
/*  497 */     cancelButton.setOnAction(this::restartAndClose);
/*      */     
/*  499 */     HBox controlPanel = new HBox(5.0D);
/*  500 */     controlPanel.setAlignment(Pos.CENTER_RIGHT);
/*  501 */     controlPanel.getChildren().addAll((Object[])new Node[] { (Node)saveButton, (Node)saveAsButton, (Node)cancelButton, (Node)new Region() });
/*      */     
/*  503 */     VBox controlOuterPanel = new VBox(5.0D);
/*  504 */     controlOuterPanel.getChildren().addAll((Object[])new Node[] { (Node)controlPanel, (Node)new Region() });
/*      */     
/*  506 */     mainPanel.setCenter((Node)this.tabsPanel);
/*  507 */     mainPanel.setBottom((Node)controlOuterPanel);
/*      */     
/*  509 */     setOnCloseRequest(new EventHandler<WindowEvent>()
/*      */         {
/*      */           public void handle(WindowEvent event) {
/*  512 */             event.consume();
/*  513 */             WurmSettingsFX.this.close();
/*      */           }
/*      */         });
/*      */     
/*  517 */     Scene scene = new Scene((Parent)mainPanel, 800.0D, 600.0D);
/*      */     
/*  519 */     setScene(scene);
/*      */   }
/*      */   
/*      */   public void setLauncherWindow(ServerBrowserFX window) {
/*  523 */     this.launcherWindow = window;
/*      */   }
/*      */   
/*      */   public void addCategory(String name, boolean runtimeVisible) {
/*  527 */     if (this.tabsMap.containsKey(name)) {
/*  528 */       throw new IllegalArgumentException("Settings tab with name " + name + " already exists.");
/*      */     }
/*      */     
/*  531 */     WurmSettingsTab tab = new WurmSettingsTab(name, runtimeVisible);
/*      */     
/*  533 */     this.tabsMap.put(name, tab);
/*      */   }
/*      */   
/*      */   public void addParentCategory(String name, boolean runtimeVisible, String... subcategories) {
/*  537 */     if (this.parentTabsMap.containsKey(name)) {
/*  538 */       throw new IllegalArgumentException("Settings tab with name " + name + " already exists.");
/*      */     }
/*      */     
/*  541 */     WurmSettingsParentTab tab = new WurmSettingsParentTab(name, runtimeVisible, subcategories);
/*      */     
/*  543 */     this.parentTabsMap.put(name, tab);
/*      */   }
/*      */   
/*      */   public void addOption(String category, OptionControl<?> option) {
/*  547 */     if (!this.tabsMap.containsKey(category)) {
/*  548 */       throw new IllegalArgumentException("Settings tab with name " + category + " does not exists.");
/*      */     }
/*      */     
/*  551 */     ((WurmSettingsTab)this.tabsMap.get(category)).addOptionControl(option);
/*      */   }
/*      */   
/*      */   public void addOption(String category, String subcategory, OptionControl<?> option) {
/*  555 */     if (!this.parentTabsMap.containsKey(category)) {
/*  556 */       throw new IllegalArgumentException("Settings tab with name " + category + " does not exists.");
/*      */     }
/*      */     
/*  559 */     ((WurmSettingsParentTab)this.parentTabsMap.get(category)).addOptionControl(subcategory, option);
/*      */   }
/*      */   
/*      */   public void addSpacer(String category) {
/*  563 */     addSpacer(category, 15.0D);
/*      */   }
/*      */   
/*      */   public void addSpacer(String category, double height) {
/*  567 */     if (!this.tabsMap.containsKey(category)) {
/*  568 */       throw new IllegalArgumentException("Settings tab with name " + category + " does not exist.");
/*      */     }
/*      */     
/*  571 */     ((WurmSettingsTab)this.tabsMap.get(category)).addSpacer(height);
/*      */   }
/*      */   
/*      */   private void checkSettingsVisibility(boolean launcher) {
/*  575 */     this.tabsPanel.getTabs().clear();
/*  576 */     for (WurmSettingsTab tab : this.tabsMap.values()) {
/*  577 */       if (launcher || tab.isVisibleAtRuntime()) {
/*  578 */         this.tabsPanel.getTabs().add(tab);
/*      */         
/*  580 */         for (OptionControl<?> control : (Iterable<OptionControl<?>>)tab) {
/*  581 */           control.setEnabled((launcher || control.isEditableAtRuntime()));
/*      */         }
/*      */       } 
/*      */     } 
/*      */     
/*  586 */     for (WurmSettingsParentTab parentTab : this.parentTabsMap.values()) {
/*  587 */       if (launcher || parentTab.isVisibleAtRuntime()) {
/*  588 */         this.tabsPanel.getTabs().add(parentTab);
/*      */         
/*  590 */         for (WurmSettingsTab tab : parentTab) {
/*  591 */           for (OptionControl<?> control : (Iterable<OptionControl<?>>)tab) {
/*  592 */             control.setEnabled((launcher || control.isEditableAtRuntime()));
/*      */           }
/*      */         } 
/*      */       } 
/*      */     } 
/*      */   }
/*      */   
/*      */   private void saveAllSettings(ActionEvent evt) {
/*  600 */     for (WurmSettingsTab tab : this.tabsMap.values()) {
/*  601 */       for (OptionControl<?> control : (Iterable<OptionControl<?>>)tab) {
/*  602 */         control.saveChanges();
/*      */       }
/*      */     } 
/*      */     
/*  606 */     for (WurmSettingsParentTab parentTab : this.parentTabsMap.values()) {
/*  607 */       for (WurmSettingsTab tab : parentTab) {
/*  608 */         for (OptionControl<?> control : (Iterable<OptionControl<?>>)tab) {
/*  609 */           control.saveChanges();
/*      */         }
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void restart() {
/*  617 */     for (WurmSettingsTab tab : this.tabsMap.values()) {
/*  618 */       for (OptionControl<?> control : (Iterable<OptionControl<?>>)tab) {
/*  619 */         control.setToDefault();
/*      */       }
/*      */     } 
/*      */     
/*  623 */     for (WurmSettingsParentTab parentTab : this.parentTabsMap.values()) {
/*  624 */       for (WurmSettingsTab tab : parentTab) {
/*  625 */         for (OptionControl<?> control : (Iterable<OptionControl<?>>)tab) {
/*  626 */           control.setToDefault();
/*      */         }
/*      */       } 
/*      */     } 
/*      */   }
/*      */   
/*      */   private void restart(ActionEvent evt) {
/*  633 */     for (WurmSettingsTab tab : this.tabsMap.values()) {
/*  634 */       for (OptionControl<?> control : (Iterable<OptionControl<?>>)tab) {
/*  635 */         control.setToDefault();
/*      */       }
/*      */     } 
/*      */     
/*  639 */     for (WurmSettingsParentTab parentTab : this.parentTabsMap.values()) {
/*  640 */       for (WurmSettingsTab tab : parentTab) {
/*  641 */         for (OptionControl<?> control : (Iterable<OptionControl<?>>)tab) {
/*  642 */           control.setToDefault();
/*      */         }
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private void saveAsSettingsAndClose(ActionEvent evt) {
/*  650 */     TextInputDialog input = new TextInputDialog();
/*  651 */     input.setHeaderText(null);
/*  652 */     input.setGraphic(null);
/*  653 */     input.setTitle("Config Name");
/*      */     
/*  655 */     Optional<String> resp = input.showAndWait();
/*  656 */     if (resp.isPresent() && !((String)resp.get()).equals("")) {
/*      */       
/*  658 */       Profile.getProfile().loadConfig(resp.get());
/*  659 */       saveAllSettings(evt);
/*  660 */       Profile.getProfile().storeConfig();
/*  661 */       close();
/*      */       
/*  663 */       if (this.launcherWindow != null) {
/*  664 */         this.launcherWindow.updateConfigSelection();
/*      */       }
/*      */     } 
/*  667 */     if (!this.inLauncher) {
/*  668 */       this.keybindsNeedUpdate = true;
/*      */     }
/*      */   }
/*      */   
/*      */   private void saveAllSettingsAndClose(ActionEvent evt) {
/*  673 */     saveAllSettings(evt);
/*  674 */     Profile.getProfile().storeConfig();
/*  675 */     close();
/*      */     
/*  677 */     if (!this.inLauncher) {
/*  678 */       this.keybindsNeedUpdate = true;
/*      */     }
/*      */   }
/*      */   
/*      */   public void restartAndClose(ActionEvent evt) {
/*  683 */     restart(evt);
/*  684 */     close();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void close() {
/*  690 */     super.close();
/*      */     
/*  692 */     if (!this.inLauncher) {
/*  693 */       this.closeSettings = true;
/*      */     }
/*      */   }
/*      */   
/*      */   public static void saveAllKeybinds() {
/*      */     File keybindsFile;
/*  699 */     if (Options.keybindingsSource.value() == 0) {
/*  700 */       keybindsFile = new File(Profile.getProfile().getConfigDir(), "keybindings.txt");
/*      */     } else {
/*  702 */       keybindsFile = new File(Profile.getProfile().getPlayerDir(), "keybindings.txt");
/*      */     } 
/*  704 */     String cleanFilename = Computer.filterUsername(keybindsFile.toString());
/*      */     
/*  706 */     if (!keybindsFile.exists()) {
/*      */       
/*  708 */       System.out.println("Not saving " + cleanFilename + " because it doesn't exist.");
/*      */       
/*      */       return;
/*      */     } 
/*      */     
/*      */     try {
/*  714 */       PrintStream ps = new PrintStream(keybindsFile);
/*  715 */       ps.println("// This file contains your saved key bindings, DO NOT EDIT IT.");
/*  716 */       ps.println("// The contents are replaced with your active keybinds every time you quit the game.");
/*  717 */       ps.println("// If you want to add a new key binding, use bind in the game console instead.");
/*  718 */       ps.println("// Use autorun.txt for non-bind commands that should run on game start.");
/*  719 */       ps.println();
/*  720 */       ps.println("// This file will be automatically created with default values if it is missing.");
/*  721 */       ps.println("// So if you ever manage to mess up this file, just delete it to get a clean one.");
/*  722 */       ps.println();
/*      */       
/*  724 */       for (String action : currentKeybinds.keySet()) {
/*      */         
/*  726 */         ArrayList<String> keyList = currentKeybinds.get(action);
/*  727 */         if (keyList != null && !keyList.isEmpty()) {
/*  728 */           for (String key : currentKeybinds.get(action)) {
/*  729 */             ps.println("bind " + key + " " + action);
/*      */           }
/*      */         }
/*      */       } 
/*  733 */       ps.close();
/*      */       
/*  735 */       System.out.println("Keybindings saved.");
/*      */     }
/*  737 */     catch (FileNotFoundException e) {
/*      */       
/*  739 */       System.out.println("Unable to save binds to " + keybindsFile);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public static void loadAllKeybinds(File keybindsFile) {
/*  745 */     String cleanFilename = Computer.filterUsername(keybindsFile.toString());
/*      */     
/*  747 */     if (!keybindsFile.exists()) {
/*      */       
/*  749 */       System.out.println("Not executing " + cleanFilename + " because it doesn't exist.");
/*      */     }
/*      */     else {
/*      */       
/*  753 */       System.out.println("Executing " + cleanFilename);
/*  754 */       BufferedReader br = null;
/*      */ 
/*      */       
/*      */       try {
/*  758 */         br = new BufferedReader(new InputStreamReader(new FileInputStream(keybindsFile)));
/*  759 */         String line = "";
/*  760 */         while ((line = br.readLine()) != null) {
/*  761 */           loadKeybind(line);
/*      */         }
/*  763 */       } catch (IOException e) {
/*      */         
/*  765 */         System.out.println("Error executing " + cleanFilename + ": " + e.toString());
/*      */       }
/*      */       finally {
/*      */         
/*  769 */         IoUtilities.closeClosable(br);
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private static void loadKeybind(String input) {
/*  777 */     if (input.startsWith("//") || input.startsWith("#")) {
/*      */       return;
/*      */     }
/*  780 */     String[] commands = input.split(";");
/*  781 */     int len = commands.length;
/*  782 */     if (len > 3) {
/*      */       
/*  784 */       len = 3;
/*  785 */       System.out.println("More than three commands per line is not supported.");
/*      */     } 
/*      */     
/*  788 */     for (int i = 0; i < len; i++) {
/*      */       
/*  790 */       String command = commands[i].trim();
/*      */ 
/*      */       
/*  793 */       if (command.length() != 0) {
/*      */ 
/*      */ 
/*      */         
/*  797 */         String[] data = input.split("\\s+");
/*      */ 
/*      */         
/*  800 */         if (data.length > 2) {
/*      */ 
/*      */ 
/*      */           
/*  804 */           String button = data[1];
/*      */ 
/*      */           
/*  807 */           String action = "";
/*  808 */           for (int j = 2; j < data.length; j++) {
/*      */             
/*  810 */             action = action + data[j];
/*  811 */             action = action + " ";
/*      */           } 
/*  813 */           action = action.trim();
/*      */           
/*  815 */           addKeybind(action, button, false);
/*      */         } 
/*      */       } 
/*      */     } 
/*      */   }
/*      */   public static boolean removeKeybind(String action) {
/*  821 */     action = action.toUpperCase();
/*      */     
/*  823 */     if (!currentKeybinds.containsKey(action)) {
/*  824 */       return false;
/*      */     }
/*  826 */     ArrayList<String> keyList = currentKeybinds.get(action);
/*  827 */     if (keyList.isEmpty()) {
/*      */       
/*  829 */       currentKeybinds.remove(action);
/*  830 */       return false;
/*      */     } 
/*      */     
/*  833 */     keyList.remove(0);
/*      */     
/*  835 */     if (keyList.isEmpty()) {
/*  836 */       currentKeybinds.remove(action);
/*      */     }
/*  838 */     return true;
/*      */   }
/*      */ 
/*      */   
/*      */   public static boolean addKeybind(String action, String key, boolean replace) {
/*  843 */     key = key.toUpperCase();
/*  844 */     if (!action.contains("\"")) {
/*  845 */       action = action.toUpperCase();
/*      */     }
/*  847 */     String existingBind = isDuplicateKeybind(key);
/*  848 */     if (existingBind != null && !existingBind.equalsIgnoreCase(action) && (
/*  849 */       (ArrayList)currentKeybinds.get(existingBind)).remove(key)) {
/*  850 */       System.out.println("Keybinds UI: Key " + key + " already bound to " + existingBind + ". Replaced with " + action);
/*      */     }
/*  852 */     if (!currentKeybinds.containsKey(action)) {
/*  853 */       currentKeybinds.put(action, new ArrayList<>());
/*      */     }
/*  855 */     ArrayList<String> keyList = currentKeybinds.get(action);
/*  856 */     if (keyList.isEmpty()) {
/*  857 */       keyList.add(key);
/*      */     
/*      */     }
/*  860 */     else if (replace) {
/*      */       
/*  862 */       if (!((String)keyList.get(0)).equalsIgnoreCase(key))
/*      */       {
/*  864 */         System.out.println("Keybinds UI: Replacing default keybind for " + action + ": " + key);
/*  865 */         keyList.set(0, key);
/*      */       }
/*      */     
/*      */     } else {
/*      */       
/*  870 */       System.out.println("Keybinds UI: Secondary keybind for " + action + ": " + key);
/*  871 */       keyList.add(key);
/*      */     } 
/*      */ 
/*      */     
/*  875 */     return true;
/*      */   }
/*      */ 
/*      */   
/*      */   public static String getKeybind(String action) {
/*  880 */     return getKeybind(action, 0);
/*      */   }
/*      */ 
/*      */   
/*      */   public static String getKeybind(String action, int index) {
/*  885 */     if (!currentKeybinds.containsKey(action)) {
/*  886 */       return null;
/*      */     }
/*  888 */     ArrayList<String> keyList = currentKeybinds.get(action);
/*  889 */     if (keyList.isEmpty()) {
/*  890 */       return null;
/*      */     }
/*  892 */     if (keyList.size() <= index) {
/*  893 */       return null;
/*      */     }
/*  895 */     return keyList.get(index);
/*      */   }
/*      */ 
/*      */   
/*      */   public static String isDuplicateKeybind(String key) {
/*  900 */     for (String action : currentKeybinds.keySet()) {
/*  901 */       if (((ArrayList)currentKeybinds.get(action)).contains(key.toUpperCase()))
/*  902 */         return action; 
/*      */     } 
/*  904 */     return null;
/*      */   }
/*      */   
/*      */   private static final class WurmSettingsTab
/*      */     extends Tab
/*      */     implements Iterable<OptionControl<?>> {
/*      */     private final boolean runtimeVisible;
/*      */     private final GridPane panel;
/*  912 */     private int controlsCount = 0;
/*      */     
/*      */     private List<OptionControl<?>> controls;
/*      */     
/*      */     private boolean finalized = false;
/*      */     
/*      */     WurmSettingsTab(String name, boolean runtimeVisible) {
/*  919 */       setClosable(false);
/*  920 */       setText(name);
/*  921 */       this.runtimeVisible = runtimeVisible;
/*      */       
/*  923 */       this.controls = new ArrayList<>();
/*      */       
/*  925 */       this.panel = new GridPane();
/*  926 */       this.panel.setVgap(4.0D);
/*      */       
/*  928 */       ColumnConstraints labelCol = new ColumnConstraints();
/*  929 */       labelCol.setPercentWidth(35.0D);
/*  930 */       ColumnConstraints helpCol = new ColumnConstraints();
/*  931 */       helpCol.setPercentWidth(7.0D);
/*  932 */       ColumnConstraints controlCol = new ColumnConstraints();
/*  933 */       controlCol.setPercentWidth(53.0D);
/*  934 */       ColumnConstraints nullCol = new ColumnConstraints();
/*  935 */       nullCol.setPercentWidth(5.0D);
/*  936 */       this.panel.getColumnConstraints().addAll((Object[])new ColumnConstraints[] { labelCol, helpCol, controlCol, nullCol });
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     void addOptionControl(OptionControl<?> control) {
/*  942 */       this.controlsCount++;
/*      */       
/*  944 */       control.getLabel().setMinWidth(((ColumnConstraints)this.panel.getColumnConstraints().get(0)).getPercentWidth() * 800.0D / 100.0D);
/*  945 */       control.getHelp().setMinWidth(((ColumnConstraints)this.panel.getColumnConstraints().get(1)).getPercentWidth() * 800.0D / 100.0D);
/*      */       
/*  947 */       this.panel.add((Node)control.getLabel(), 0, this.controlsCount);
/*  948 */       this.panel.add((Node)control.getHelp(), 1, this.controlsCount);
/*  949 */       this.panel.add(control.getControl(), 2, this.controlsCount);
/*      */       
/*  951 */       this.controls.add(control);
/*      */     }
/*      */     
/*      */     void addSpacer(double height) {
/*  955 */       this.controlsCount++;
/*      */       
/*  957 */       for (int i = 0; i < 4; i++) {
/*  958 */         Separator separator = new Separator();
/*  959 */         separator.setPrefHeight(height);
/*  960 */         this.panel.add((Node)separator, i, this.controlsCount);
/*      */       } 
/*      */     }
/*      */     
/*      */     void finalizeTab() {
/*  965 */       if (this.finalized) {
/*      */         return;
/*      */       }
/*      */       
/*  969 */       ScrollPane scrollPanel = new ScrollPane();
/*  970 */       scrollPanel.setFitToWidth(true);
/*  971 */       scrollPanel.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
/*      */       
/*  973 */       scrollPanel.setContent((Node)this.panel);
/*  974 */       setContent((Node)scrollPanel);
/*      */       
/*  976 */       this.finalized = true;
/*      */     }
/*      */     
/*      */     boolean isVisibleAtRuntime() {
/*  980 */       return this.runtimeVisible;
/*      */     }
/*      */ 
/*      */     
/*      */     public Iterator<OptionControl<?>> iterator() {
/*  985 */       return this.controls.iterator();
/*      */     }
/*      */   }
/*      */   
/*      */   private static final class WurmSettingsParentTab
/*      */     extends Tab
/*      */     implements Iterable<WurmSettingsTab> {
/*      */     private final boolean runtimeVisible;
/*      */     private final Map<String, WurmSettingsFX.WurmSettingsTab> tabsMap;
/*      */     private final TabPane tabsPanel;
/*      */     
/*      */     WurmSettingsParentTab(String name, boolean runtimeVisible, String... subcategories) {
/*  997 */       setClosable(false);
/*  998 */       setText(name);
/*  999 */       this.runtimeVisible = runtimeVisible;
/*      */       
/* 1001 */       this.tabsPanel = new TabPane();
/* 1002 */       this.tabsPanel.getSelectionModel().selectedItemProperty().addListener(WurmSettingsFX.lazyTabLoadingListener);
/* 1003 */       this.tabsMap = new LinkedHashMap<>();
/* 1004 */       for (String str : subcategories) {
/* 1005 */         WurmSettingsFX.WurmSettingsTab tab = new WurmSettingsFX.WurmSettingsTab(str, true);
/* 1006 */         this.tabsMap.put(str, tab);
/* 1007 */         this.tabsPanel.getTabs().add(tab);
/*      */       } 
/*      */       
/* 1010 */       setContent((Node)this.tabsPanel);
/*      */     }
/*      */     
/*      */     void addOptionControl(String subcategory, OptionControl<?> control) {
/* 1014 */       if (!this.tabsMap.containsKey(subcategory)) {
/* 1015 */         throw new IllegalArgumentException("Settings tab with name " + subcategory + " does not exists.");
/*      */       }
/*      */       
/* 1018 */       ((WurmSettingsFX.WurmSettingsTab)this.tabsMap.get(subcategory)).addOptionControl(control);
/*      */     }
/*      */     
/*      */     boolean isVisibleAtRuntime() {
/* 1022 */       return this.runtimeVisible;
/*      */     }
/*      */ 
/*      */     
/*      */     public Iterator<WurmSettingsFX.WurmSettingsTab> iterator() {
/* 1027 */       return this.tabsMap.values().iterator();
/*      */     }
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\launcherfx\WurmSettingsFX.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */