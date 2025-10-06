/*      */ package com.wurmonline.client.renderer.gui;
/*      */ 
/*      */ import com.wurmonline.client.WurmClientBase;
/*      */ import com.wurmonline.client.WurmEventListener;
/*      */ import com.wurmonline.client.bml.XMLParser;
/*      */ import com.wurmonline.client.console.ConsoleListenerClass;
/*      */ import com.wurmonline.client.console.WurmConsole;
/*      */ import com.wurmonline.client.game.World;
/*      */ import com.wurmonline.client.game.inventory.InventoryMetaItem;
/*      */ import com.wurmonline.client.game.inventory.InventoryMetaWindowListener;
/*      */ import com.wurmonline.client.game.inventory.InventoryMetaWindowManager;
/*      */ import com.wurmonline.client.game.inventory.InventoryMetaWindowView;
/*      */ import com.wurmonline.client.launcherfx.WurmSettingsFX;
/*      */ import com.wurmonline.client.options.Option;
/*      */ import com.wurmonline.client.options.OptionChangeListener;
/*      */ import com.wurmonline.client.options.Options;
/*      */ import com.wurmonline.client.renderer.OutlineColors;
/*      */ import com.wurmonline.client.renderer.PickData;
/*      */ import com.wurmonline.client.renderer.PickableUnit;
/*      */ import com.wurmonline.client.renderer.backend.ScissorControl;
/*      */ import com.wurmonline.client.renderer.cell.CreatureCellRenderable;
/*      */ import com.wurmonline.client.renderer.gui.text.TextFont;
/*      */ import com.wurmonline.client.settings.SavePosManager;
/*      */ import com.wurmonline.client.stats.Stats;
/*      */ import com.wurmonline.client.util.Computer;
/*      */ import com.wurmonline.client.util.WindowState;
/*      */ import com.wurmonline.shared.constants.PlayerAction;
/*      */ import com.wurmonline.shared.constants.UIConstants;
/*      */ import com.wurmonline.shared.util.ItemTypeUtilites;
/*      */ import com.wurmonline.shared.util.MaterialUtilities;
/*      */ import com.wurmonline.shared.util.MulticolorLineSegment;
/*      */ import java.nio.ByteBuffer;
/*      */ import java.text.DecimalFormat;
/*      */ import java.util.ArrayList;
/*      */ import java.util.HashMap;
/*      */ import java.util.Iterator;
/*      */ import java.util.LinkedHashMap;
/*      */ import java.util.List;
/*      */ import java.util.Map;
/*      */ import java.util.Set;
/*      */ import java.util.regex.Matcher;
/*      */ import java.util.regex.Pattern;
/*      */ import javafx.application.Platform;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public final class HeadsUpDisplay
/*      */   implements InputFieldListener, InventoryMetaWindowListener, ConsoleListenerClass, WurmEventListener, OptionChangeListener, UIConstants
/*      */ {
/*   67 */   public static final ScissorControl scissor = new ScissorControl();
/*      */   
/*      */   private static final String WIKI_URL_PREFIX = "https://www.wurmpedia.com/index.php?search=";
/*      */   
/*      */   private Renderer renderer;
/*      */   
/*      */   private PaperDollRenderer paperDollRendererCharacterWindow;
/*      */   
/*      */   private PaperDollRenderer paperDollRendererFaceCustomization;
/*      */   
/*      */   private PaperDollRenderer paperDollRendererInventory;
/*      */   
/*      */   private SavePosManager savePosManager;
/*      */   
/*      */   private InventoryMetaItem activeToolItem;
/*      */   private int width;
/*      */   private int height;
/*   84 */   private String actionString = null;
/*   85 */   private String oldActionString = "";
/*   86 */   private String shortActionName = "";
/*      */ 
/*      */   
/*      */   private float startTime;
/*      */ 
/*      */   
/*      */   private float now;
/*      */   
/*      */   private float endTime;
/*      */   
/*   96 */   private final DecimalFormat minuteDecimalFormat = new DecimalFormat("####0");
/*      */   
/*   98 */   private final DecimalFormat secondDecimalFormat = new DecimalFormat("00");
/*      */   
/*  100 */   private final DecimalFormat tenthsDecimalFormat = new DecimalFormat("0");
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  105 */   private final List<WurmComponent> components = new ArrayList<>();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  111 */   private final Map<Short, WurmComponent> dynamicComponents = new HashMap<>();
/*      */ 
/*      */   
/*      */   private DraggableComponent draggedItem;
/*      */   
/*      */   private boolean hasLocalPick;
/*      */   
/*      */   private final ChatManagerManager chatManager;
/*      */   
/*      */   private final WurmTabbedWindow eventWindow;
/*      */   
/*      */   private final WurmTabbedWindow chatWindow;
/*      */   
/*      */   private final WurmTabbedWindow friendWindow;
/*      */   
/*      */   private final WurmTabbedWindow ticketWindow;
/*      */   
/*      */   private final WurmInputField chatInput;
/*      */   
/*      */   private final WikiSearchComponent wikiSearchComponent;
/*      */   
/*      */   private final ConsoleComponent consoleComponent;
/*      */   
/*      */   private final SkillWindowComponent skillWindow;
/*      */   
/*      */   private final MenuWindow menuWindow;
/*      */   
/*      */   private final SpellEffectWindow spelleffectWindow;
/*      */   
/*      */   private final MissionWindow missionWindow;
/*      */   
/*      */   private final AchievementWindow achievementWindow;
/*      */   
/*      */   private final JournalWindow journalWindow;
/*      */   
/*      */   private final InventoryWindow inventoryWindow;
/*      */   
/*      */   private final EquipmentWindow equipmentWindow;
/*      */   
/*      */   private final StatisticsWindow statisticsWindow;
/*      */   
/*      */   private final DebugWindowComponent debugWindow;
/*      */   
/*      */   private final TradeWindow tradeWindow;
/*      */   
/*      */   private final OptionsWindow optionsWindow;
/*      */   
/*      */   private final WurmLabel statusPanel;
/*      */   
/*      */   private final WurmProgressBar progressBar;
/*      */   
/*      */   private HealthBar healthBar;
/*      */   
/*      */   private final MissionBar missionProgress;
/*      */   
/*      */   private final CompassComponent compassComponent;
/*      */   
/*      */   private final WurmItemPlate itemPlateComponent;
/*      */   
/*      */   private TargetWindow targetWindow;
/*      */   
/*      */   private SelectBar selectBar;
/*      */   
/*      */   private final ToolBeltComponent toolbeltComponent;
/*      */   
/*      */   public final CustomTimerComponent timerComponent;
/*      */   
/*      */   public final FightWindowComponent fightWindow;
/*      */   
/*      */   private final QuitConfirmationWindow quitConfirmationWindow;
/*      */   
/*      */   private NewAchievementEffect newAchievementEffect;
/*      */   
/*      */   private FaceCustomisation faceCustomisation;
/*      */   
/*      */   private CharacterWindow characterWindow;
/*      */   
/*      */   private PaperDollInventory paperdollInventory;
/*      */   
/*      */   private WorldMap worldMap;
/*      */   
/*      */   private ValreiMap valreiMap;
/*      */   
/*      */   private ValreiFightWindow valreiFightWindow;
/*      */   
/*      */   private ValreiFightListWindow valreiFightListWindow;
/*      */   
/*      */   private CreationWindow creationWindow;
/*      */   
/*      */   private CreationListWindow creationListWindow;
/*      */   
/*      */   private PlonkViewer plonkViewer;
/*      */   
/*      */   private PlonkComponent notificationWindow;
/*      */   
/*      */   private PlonkLibraryWindow plonkLibraryWindow;
/*      */   
/*      */   private LookingForVillageWindow lookingForVillageWindow;
/*      */   
/*      */   private StatusEffectComponent statusEffectComponent;
/*      */   
/*      */   private final SupportWindowComponent supportWindow;
/*      */   
/*      */   private final PermissionManagementWindow permissionManagementWindow;
/*      */   
/*      */   private final ShowDeedWindow showDeedWindow;
/*      */   
/*      */   private final BridgePlanWindowComponent bridgePlanWindow;
/*      */   
/*      */   private final MuteWindowComponent muteWindow;
/*      */   
/*      */   final MainMenu mainMenu;
/*      */   
/*      */   final HudSettings hudSettings;
/*      */   
/*      */   private WurmInputField kbFocusComponent;
/*      */   
/*      */   private boolean canSeeMgmt = false;
/*      */   
/*      */   private boolean isTyping;
/*      */   
/*      */   private boolean started = false;
/*      */   
/*      */   private boolean visible = true;
/*      */   
/*      */   final World world;
/*      */   
/*      */   protected final WurmConsole console;
/*      */   
/*      */   private CreatureCellRenderable targetRenderable;
/*      */   
/*      */   private int lastXMouse;
/*      */   
/*      */   private int lastYMouse;
/*      */   
/*      */   private final StateButton[] stateButtons;
/*      */   
/*      */   private WurmTabbedWindow activeWindow;
/*      */   
/*      */   private WurmComponent mouseFocusComponent;
/*      */   
/*      */   private WurmComponent lastHoveredComponent;
/*      */   
/*  254 */   private final Map<InventoryMetaWindowView, ItemListWindow> inventoryWindows = new HashMap<>();
/*  255 */   private final Map<Long, InventoryContainerWindow> inventoryContainerWindows = new HashMap<>();
/*      */   
/*  257 */   private final Map<Long, WindowState> cachedInventoryWindowsPositions = new HashMap<>();
/*      */   
/*      */   private WurmPopup lastPopup;
/*      */   
/*  261 */   private final List<WurmPopup> popups = new ArrayList<>();
/*      */   
/*  263 */   private final List<WurmDropdownPopup> dropdownPopups = new ArrayList<>();
/*      */   
/*  265 */   private final Map<String, List<PlayerAction>> cachedPopupActions = new LinkedHashMap<String, List<PlayerAction>>()
/*      */     {
/*      */       private static final long serialVersionUID = -8695537775059281669L;
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*      */       protected boolean removeEldestEntry(Map.Entry<String, List<PlayerAction>> eldest) {
/*  273 */         return (size() > 64);
/*      */       }
/*      */     };
/*      */ 
/*      */ 
/*      */   
/*      */   private byte popupRequestId;
/*      */ 
/*      */   
/*      */   private long[] popupTargets;
/*      */ 
/*      */   
/*  285 */   private TextFont headerText = TextFont.getHeaderText();
/*      */   
/*      */   final XMLParser xmlParser;
/*      */   
/*      */   private SkillTracker skillTracker;
/*      */   
/*      */   private PlayerStateButtons quickBar;
/*      */   
/*      */   private boolean noDefaultOptions = false;
/*      */   
/*      */   private boolean addCopyTicket = false;
/*  296 */   private String line = null;
/*      */   
/*      */   private PortalMap portalMap;
/*      */   
/*      */   private final MindLogicCalculator mindLogicCalculator;
/*      */   
/*      */   private final OnScreenMessageViewer onScreenMessageViewer;
/*      */   
/*      */   private final WurmSettingsFX settingsWindow;
/*      */   
/*      */   private RecipeListWindow recipeListWindow;
/*      */   
/*      */   private float pickDistance;
/*      */   
/*  310 */   private long lastBlinkTime = System.currentTimeMillis();
/*      */   
/*  312 */   private HashMap<Short, Integer> blinkingWindowTimer = new HashMap<>();
/*      */   
/*      */   private boolean skipKeyType;
/*      */   
/*      */   public HeadsUpDisplay(World aWorld, WurmConsole console) {
/*  317 */     this.console = console;
/*  318 */     this.world = aWorld;
/*      */     
/*  320 */     this.renderer = new Renderer(this);
/*  321 */     this.paperDollRendererCharacterWindow = new PaperDollRenderer(this);
/*  322 */     this.paperDollRendererFaceCustomization = new PaperDollRenderer(this);
/*  323 */     this.paperDollRendererInventory = new PaperDollRenderer(this);
/*      */     
/*  325 */     WurmComponent.preInit(this);
/*      */     
/*  327 */     Options.guiSkins.addListener(this);
/*      */     
/*  329 */     InventoryMetaWindowManager inventoryManager = this.world.getInventoryManager();
/*  330 */     inventoryManager.addWindowListener(this);
/*  331 */     InventoryMetaWindowView playerInventory = inventoryManager.getPlayerInventory();
/*  332 */     InventoryMetaWindowView playerEquipment = inventoryManager.getPlayerEquipment();
/*      */     
/*  334 */     this.xmlParser = new XMLParser();
/*  335 */     this.healthBar = new HealthBar(this.world.getPlayer());
/*      */     
/*  337 */     this.missionProgress = new MissionBar(this.world);
/*  338 */     this.supportWindow = new SupportWindowComponent(this.world.getPlayer());
/*  339 */     this.permissionManagementWindow = new PermissionManagementWindow();
/*  340 */     this.showDeedWindow = new ShowDeedWindow();
/*  341 */     this.bridgePlanWindow = new BridgePlanWindowComponent();
/*  342 */     this.compassComponent = new CompassComponent(this.world);
/*  343 */     this.timerComponent = new CustomTimerComponent("Custom timers");
/*  344 */     this.itemPlateComponent = new WurmItemPlate();
/*      */     
/*  346 */     this.quitConfirmationWindow = new QuitConfirmationWindow();
/*  347 */     this.toolbeltComponent = new ToolBeltComponent(playerInventory);
/*  348 */     this.skillTracker = new SkillTracker(this.world);
/*  349 */     this.quickBar = new PlayerStateButtons();
/*      */     
/*  351 */     this.targetWindow = new TargetWindow();
/*      */     
/*  353 */     this.selectBar = new SelectBar();
/*      */     
/*  355 */     this.statusPanel = new WurmLabel("");
/*  356 */     this.progressBar = new WurmProgressBar("Action progress");
/*      */     
/*  358 */     this.fightWindow = new FightWindowComponent();
/*  359 */     this.optionsWindow = new OptionsWindow();
/*      */     
/*  361 */     this.skillWindow = new SkillWindowComponent(this.world.getPlayer().getSkillSet());
/*      */ 
/*      */     
/*  364 */     this.menuWindow = new MenuWindow(console);
/*      */ 
/*      */     
/*  367 */     this.spelleffectWindow = new SpellEffectWindow(this.world.getPlayer().getSpelleffectSet());
/*      */ 
/*      */ 
/*      */     
/*  371 */     this.missionWindow = new MissionWindow(this.world.getPlayer().getMissions());
/*      */ 
/*      */     
/*  374 */     this.achievementWindow = new AchievementWindow();
/*      */     
/*  376 */     this.inventoryWindow = new InventoryWindow(playerInventory);
/*      */ 
/*      */     
/*  379 */     this.equipmentWindow = new EquipmentWindow(playerEquipment);
/*  380 */     this.equipmentWindow.setColor(0.7647059F, 0.7294118F, 0.6392157F);
/*      */     
/*  382 */     this.wikiSearchComponent = new WikiSearchComponent();
/*  383 */     this.wikiSearchComponent.setTitle("Wiki Search. Type in an object's name below.");
/*      */     
/*  385 */     this.consoleComponent = new ConsoleComponent(console);
/*  386 */     this.consoleComponent.setTitle("WurmConsole");
/*      */ 
/*      */     
/*  389 */     this.statisticsWindow = new StatisticsWindow();
/*      */ 
/*      */     
/*  392 */     this.debugWindow = new DebugWindowComponent();
/*      */ 
/*      */     
/*  395 */     this.mindLogicCalculator = new MindLogicCalculator(this);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  410 */     String[] stateButtonTitles = { "Climbing", "Faithful", "Lawful", "Stealth", "Autofight" };
/*      */     
/*  412 */     String[] stateButtonHoverTexts = { "Toggle climbing mode. No stamina regeneration!", "Ignore religious limitations. Beware of faith loss.", "Ignore village rules. Village guards may attack you.", "Attempt to be invisible.", "Perform essential fighting moves automatically." };
/*      */ 
/*      */ 
/*      */     
/*  416 */     this.stateButtons = new StateButton[stateButtonTitles.length];
/*      */ 
/*      */     
/*  419 */     WurmArrayPanel<StateButton> sp = new WurmArrayPanel<>(1, 16, Options.fontSizeDefault.value() + 5);
/*  420 */     for (int i = 0; i < this.stateButtons.length; i++) {
/*      */       
/*  422 */       this.stateButtons[i] = new StateButton(i, stateButtonTitles[i]);
/*  423 */       this.stateButtons[i].setHoverString(stateButtonHoverTexts[i]);
/*      */       
/*  425 */       if (Options.showOldQuickbarButtons.value())
/*      */       {
/*  427 */         sp.addComponent(this.stateButtons[i]);
/*      */       }
/*      */     } 
/*      */     
/*  431 */     WurmBorderPanel bp = new WurmBorderPanel("HUD state buttons", 0, 0, 16, Options.fontSizeDefault.value() + 5);
/*  432 */     bp.setComponent(sp, 3);
/*  433 */     bp.setComponent(this.statusPanel, 4);
/*      */ 
/*      */     
/*  436 */     WurmArrayPanel<FlexComponent> wp = new WurmArrayPanel<>(0, 32, (Options.fontSizeDefault.value() + 5) * 2);
/*  437 */     wp.addComponent(bp);
/*  438 */     wp.addComponent(this.progressBar);
/*      */     
/*  440 */     this.eventWindow = new WurmTabbedWindow("Event chat window", wp);
/*  441 */     this.eventWindow.setTitle("Events");
/*      */ 
/*      */ 
/*      */     
/*  445 */     this.chatInput = new WurmInputField("Chat input", this);
/*  446 */     this.chatInput.defaultFocusable = true;
/*  447 */     this.chatInput.setMaxInput(200);
/*      */     
/*  449 */     this.chatWindow = new WurmTabbedWindow("Local chat window", this.chatInput)
/*      */       {
/*      */         
/*      */         public boolean hasInputField()
/*      */         {
/*  454 */           return true;
/*      */         }
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*      */         public WurmInputField getInputField() {
/*  461 */           return HeadsUpDisplay.this.chatInput;
/*      */         }
/*      */       };
/*  464 */     this.chatWindow.setTitle("Chat");
/*      */ 
/*      */     
/*  467 */     this.friendWindow = new WurmTabbedWindow("Friends window", null);
/*  468 */     this.friendWindow.setTitle("Friends");
/*      */     
/*  470 */     this.ticketWindow = new WurmTabbedWindow("Tickets window", null);
/*  471 */     this.ticketWindow.setTitle("Tickets");
/*      */     
/*  473 */     this.chatManager = new ChatManagerManager(this, this.chatWindow, this.eventWindow, this.friendWindow, this.ticketWindow);
/*      */     
/*  475 */     this.tradeWindow = new TradeWindow();
/*      */ 
/*      */     
/*  478 */     this.mainMenu = new MainMenu();
/*  479 */     this.hudSettings = new HudSettings();
/*  480 */     this.characterWindow = new CharacterWindow(this.world.getPlayer().getPlayerBody());
/*  481 */     this.paperdollInventory = new PaperDollInventory(this.world.getPlayer().getPlayerBody(), playerInventory);
/*      */     
/*  483 */     this.journalWindow = new JournalWindow();
/*      */     
/*  485 */     this.worldMap = new WorldMap();
/*  486 */     this.valreiMap = new ValreiMap();
/*      */     
/*  488 */     this.valreiFightListWindow = new ValreiFightListWindow();
/*      */     
/*  490 */     this.lookingForVillageWindow = new LookingForVillageWindow();
/*      */     
/*  492 */     this.plonkViewer = new PlonkViewer();
/*  493 */     this.notificationWindow = new PlonkComponent();
/*  494 */     this.plonkLibraryWindow = new PlonkLibraryWindow();
/*  495 */     this.muteWindow = new MuteWindowComponent();
/*      */     
/*  497 */     this.creationWindow = new CreationWindow(playerInventory);
/*  498 */     this.creationListWindow = new CreationListWindow(this.inventoryWindow);
/*      */     
/*  500 */     this.statusEffectComponent = new StatusEffectComponent();
/*  501 */     this.settingsWindow = WurmSettingsFX.getInstance(false);
/*  502 */     this.onScreenMessageViewer = new OnScreenMessageViewer();
/*      */     
/*  504 */     this.recipeListWindow = new RecipeListWindow(this.inventoryWindow);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void checkForOptionUpdates() {
/*  510 */     this.optionsWindow.checkForUpdates();
/*      */   }
/*      */ 
/*      */   
/*      */   public void setSize(int aWidth, int aHeight) {
/*  515 */     if (this.width == 0 || this.height == 0) {
/*      */       
/*  517 */       this.width = aWidth;
/*  518 */       this.height = aHeight;
/*  519 */       WurmComponent.SCREEN_WIDTH = aWidth;
/*  520 */       WurmComponent.SCREEN_HEIGHT = aHeight;
/*      */       
/*      */       return;
/*      */     } 
/*      */     
/*  525 */     if (aWidth == this.width && aHeight == this.height) {
/*      */       return;
/*      */     }
/*      */ 
/*      */     
/*  530 */     this.width = aWidth;
/*  531 */     this.height = aHeight;
/*  532 */     WurmComponent.SCREEN_WIDTH = aWidth;
/*  533 */     WurmComponent.SCREEN_HEIGHT = aHeight;
/*      */     
/*  535 */     updatePositionManager();
/*      */ 
/*      */     
/*  538 */     this.menuWindow.metaKeysChanged();
/*      */     
/*  540 */     for (WurmComponent component : this.components)
/*      */     {
/*      */ 
/*      */       
/*  544 */       component.ensureVisible();
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public void gameTick() {
/*  550 */     if (this.actionString != null) {
/*      */       
/*  552 */       Stats.waitOnProgressBar.add(1);
/*      */       
/*  554 */       float remainingSeconds = this.endTime - this.now;
/*  555 */       String timeRemainingMessage = (remainingSeconds >= 0.0F) ? getRemainingTime(remainingSeconds) : "Finishing..";
/*  556 */       String actionMessage = this.actionString + ": " + timeRemainingMessage;
/*      */       
/*  558 */       float progress = (this.now - this.startTime) / (this.endTime - this.startTime);
/*  559 */       boolean changeColor = (remainingSeconds > this.endTime - this.startTime - 2.0F);
/*  560 */       this.progressBar.setProgress(progress, actionMessage, changeColor);
/*      */ 
/*      */       
/*  563 */       int maxCharacterToRender = 30;
/*  564 */       if (actionMessage.length() > 30) {
/*      */         
/*  566 */         if (!this.actionString.equals(this.oldActionString)) {
/*      */           
/*  568 */           int endCharacter = Math.max(0, 30 - timeRemainingMessage.length());
/*  569 */           this.shortActionName = actionMessage.substring(0, Math.min(actionMessage.length(), endCharacter));
/*  570 */           this.shortActionName = this.shortActionName.trim();
/*  571 */           this.shortActionName += "... ";
/*      */         } 
/*      */         
/*  574 */         this.creationWindow.setProgress(progress, this.shortActionName + timeRemainingMessage, changeColor);
/*  575 */         this.selectBar.setProgress(progress, actionMessage, changeColor);
/*      */       }
/*      */       else {
/*      */         
/*  579 */         this.creationWindow.setProgress(progress, actionMessage, changeColor);
/*  580 */         this.selectBar.setProgress(progress, actionMessage, changeColor);
/*      */       } 
/*      */       
/*  583 */       this.oldActionString = this.actionString;
/*      */     }
/*      */     else {
/*      */       
/*  587 */       this.progressBar.setProgress(0.0F, "", false);
/*  588 */       this.selectBar.setProgress(0.0F, "", false);
/*  589 */       this.creationWindow.setProgress(0.0F, "", false);
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  603 */     OutlineColors.refresh();
/*  604 */     if (this.settingsWindow.keybindsNeedUpdate) {
/*      */       
/*  606 */       this.settingsWindow.keybindsNeedUpdate = false;
/*  607 */       this.console.executeKeybinds();
/*  608 */       getSelectBar().updateActions();
/*      */     } 
/*      */     
/*  611 */     if (this.settingsWindow.closeSettings) {
/*      */       
/*  613 */       this.settingsWindow.closeSettings = false;
/*  614 */       this.mainMenu.setEnabled(this.optionsWindow, false);
/*  615 */       hideComponent(this.optionsWindow);
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  634 */     for (WurmComponent component : this.components)
/*      */     {
/*  636 */       component.gameTick();
/*      */     }
/*      */     
/*  639 */     if (this.settingsWindow.keybindsNeedUpdate) {
/*      */       
/*  641 */       this.settingsWindow.keybindsNeedUpdate = false;
/*  642 */       this.console.executeKeybinds();
/*  643 */       getSelectBar().updateActions();
/*      */     } 
/*      */     
/*  646 */     if (this.settingsWindow.closeSettings) {
/*      */       
/*  648 */       this.settingsWindow.closeSettings = false;
/*  649 */       this.mainMenu.setEnabled(this.optionsWindow, false);
/*  650 */       hideComponent(this.optionsWindow);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void init(int aWidth, int aHeight) {
/*  660 */     this.targetWindow.createRenderer();
/*  661 */     this.selectBar.createRenderer();
/*  662 */     this.healthBar.createRenderer();
/*  663 */     this.skillTracker.init();
/*  664 */     this.quickBar.init();
/*  665 */     this.quickBar.loadTextures();
/*  666 */     this.worldMap.load();
/*  667 */     this.plonkLibraryWindow.load();
/*  668 */     this.notificationWindow.initialize();
/*  669 */     this.creationWindow.load();
/*  670 */     this.mindLogicCalculator.init();
/*  671 */     this.toolbeltComponent.loadTexture();
/*  672 */     this.valreiMap.load();
/*      */ 
/*      */     
/*  675 */     this.width = aWidth;
/*  676 */     this.height = aHeight;
/*      */     
/*  678 */     this.savePosManager = new SavePosManager();
/*  679 */     WurmClientBase.getProfileManager().registerSavePosManager(this.savePosManager);
/*  680 */     updatePositionManager();
/*      */     
/*  682 */     WurmComponent.init(this.width, this.height);
/*      */     
/*  684 */     this.paperdollInventory.loadTextures();
/*      */     
/*  686 */     this.hudSettings.registerComponent("Achievement Window", this.achievementWindow);
/*  687 */     this.hudSettings.registerComponent("Journal", this.journalWindow);
/*  688 */     this.hudSettings.registerComponent("Chat window", this.chatWindow);
/*  689 */     this.hudSettings.registerComponent("Compass", this.compassComponent);
/*  690 */     this.hudSettings.registerComponent("Debug timing", this.debugWindow);
/*  691 */     this.hudSettings.registerComponent("Event window", this.eventWindow);
/*  692 */     this.hudSettings.registerComponent("Fight window", this.fightWindow);
/*  693 */     this.hudSettings.registerComponent("Healthbar", this.healthBar);
/*  694 */     this.hudSettings.registerComponent("Menu bar", this.menuWindow);
/*  695 */     this.hudSettings.registerComponent("Mission progress", this.missionProgress);
/*  696 */     this.hudSettings.registerComponent("Mission details", this.missionWindow);
/*  697 */     this.hudSettings.registerComponent("Statistics", this.statisticsWindow);
/*  698 */     this.hudSettings.registerComponent("Target window", this.targetWindow);
/*  699 */     this.hudSettings.registerComponent("Select bar", this.selectBar);
/*  700 */     this.hudSettings.registerComponent("Timers", this.timerComponent);
/*  701 */     this.hudSettings.registerComponent("Toolbelt", this.toolbeltComponent);
/*  702 */     this.hudSettings.registerComponent("Character window", this.characterWindow);
/*  703 */     this.hudSettings.registerComponent("Skill tracker", this.skillTracker);
/*  704 */     this.hudSettings.registerComponent("Quickbar", this.quickBar);
/*  705 */     this.hudSettings.registerComponent("Notification", this.notificationWindow);
/*  706 */     this.hudSettings.registerComponent("Crafting", this.creationWindow);
/*  707 */     this.hudSettings.registerComponent("Status effects", this.statusEffectComponent);
/*  708 */     this.hudSettings.registerComponent("Spell effects", this.spelleffectWindow);
/*  709 */     this.hudSettings.registerComponent("Cooking", this.recipeListWindow);
/*      */ 
/*      */ 
/*      */     
/*  713 */     this.mainMenu.registerComponent("Character", this.paperdollInventory);
/*  714 */     this.mainMenu.registerComponent("Inventory", this.inventoryWindow);
/*  715 */     this.mainMenu.registerComponent("Skills", this.skillWindow);
/*  716 */     this.mainMenu.registerComponent("Map", this.worldMap);
/*  717 */     this.mainMenu.registerComponent("Valrei map", this.valreiMap);
/*  718 */     this.mainMenu.registerComponent("Console", this.consoleComponent);
/*  719 */     this.mainMenu.registerComponent("Settings", this.optionsWindow);
/*  720 */     this.mainMenu.registerComponent("Hud settings", this.hudSettings);
/*  721 */     this.mainMenu.registerComponent("Support", this.supportWindow);
/*  722 */     this.mainMenu.registerComponent("Wiki search", this.wikiSearchComponent);
/*  723 */     this.mainMenu.registerComponent("Quit", this.quitConfirmationWindow);
/*      */     
/*  725 */     this.mainMenu.setInitialSize(this.mainMenu.width, this.mainMenu.height, false, 0.5F, 0.3F);
/*  726 */     this.hudSettings.setInitialSize(this.hudSettings.width, this.hudSettings.height, false);
/*  727 */     this.hudSettings.setPosition(this.mainMenu.x + this.mainMenu.width, this.mainMenu.y + this.mainMenu.height / 2);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  733 */     this.components.add(this.chatWindow);
/*  734 */     this.components.add(this.compassComponent);
/*  735 */     this.components.add(this.eventWindow);
/*  736 */     this.components.add(this.fightWindow);
/*  737 */     this.components.add(this.healthBar);
/*      */     
/*  739 */     this.components.add(this.toolbeltComponent);
/*      */     
/*  741 */     this.components.add(this.quickBar);
/*      */     
/*  743 */     this.components.add(this.targetWindow);
/*  744 */     this.components.add(this.selectBar);
/*      */     
/*  746 */     this.components.add(this.statusEffectComponent);
/*      */     
/*  748 */     this.mainMenu.setInitialEnabled(this.components);
/*  749 */     this.hudSettings.setInitialEnabled(this.components);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  756 */     this.hudSettings.setAvailable(this.compassComponent, false);
/*  757 */     this.hudSettings.setAvailable(this.toolbeltComponent, false);
/*      */     
/*  759 */     this.healthBar.setPosition(25, 15);
/*  760 */     this.fightWindow.setPosition(25, this.healthBar.y + this.healthBar.height + 25);
/*  761 */     this.missionProgress.setPosition(this.fightWindow.x + this.fightWindow.width + 25, this.fightWindow.y);
/*  762 */     this.targetWindow.setPosition(this.healthBar.x + this.healthBar.width + 25, 25);
/*  763 */     this.selectBar.setPosition(this.targetWindow.x + this.targetWindow.width + 25, 25);
/*  764 */     this.quickBar.setPosition(this.width / 2 - this.quickBar.width / 2, this.height - this.quickBar.height);
/*  765 */     this.toolbeltComponent.setPosition(this.width / 2 - this.quickBar.width / 2 - 75, this.height - this.quickBar.height - this.toolbeltComponent.height);
/*  766 */     this.compassComponent.setPosition(this.width - this.compassComponent.width - 25, 25);
/*  767 */     this.statusEffectComponent.setPosition(this.width - this.quickBar.width - this.compassComponent.width - 25, 25);
/*  768 */     this.skillTracker.setPosition(this.width - this.skillTracker.width - 25, (int)(this.height * 0.5F) - this.skillTracker.height);
/*  769 */     this.creationWindow.setPosition(this.width / 2 - this.creationWindow.width / 2, 240);
/*  770 */     this.creationListWindow.setPosition(this.creationWindow.x - this.creationListWindow.width, this.creationWindow.y);
/*      */     
/*  772 */     this.chatWindow.setInitialSize((int)Math.min(530.0F, this.width * 0.3F), (int)Math.min(240.0F, this.height * 0.25F), true, 0.0F, 1.0F);
/*      */     
/*  774 */     this.eventWindow.setInitialSize((int)Math.min(530.0F, this.width * 0.3F), (int)Math.min(240.0F, this.height * 0.25F), true, 1.0F, 1.0F);
/*      */     
/*  776 */     this.notificationWindow.setPosition(this.width - this.notificationWindow.width, this.eventWindow.y - this.notificationWindow.height - 25);
/*      */     
/*  778 */     this.recipeListWindow.setInitialSize((int)Math.min(300.0F, this.width * 0.15F), (int)Math.min(400.0F, this.height * 0.25F), true);
/*  779 */     this.recipeListWindow.setPosition(0, this.chatWindow.y - this.recipeListWindow.height - 25);
/*      */     
/*  781 */     this.journalWindow.setInitialSize((int)Math.min(300.0F, this.width * 0.15F), (int)Math.min(400.0F, this.height * 0.25F), true);
/*  782 */     this.journalWindow.setPosition(0, this.recipeListWindow.y - this.journalWindow.height - 25);
/*      */     
/*  784 */     this.skillWindow.setInitialSize((int)Math.min(300.0F, this.width * 0.15F), (int)Math.min(580.0F, this.height * 0.55F), true);
/*  785 */     this.skillWindow.setPosition(this.journalWindow.x + this.journalWindow.width, Math.min(this.journalWindow.y, this.eventWindow.y - this.skillWindow.height));
/*      */     
/*  787 */     this.spelleffectWindow.setInitialSize((int)Math.min(300.0F, this.width * 0.15F), (int)Math.min(580.0F, this.height * 0.55F), true);
/*  788 */     this.spelleffectWindow.setPosition(this.skillWindow.x + this.skillWindow.width, this.skillWindow.y);
/*      */     
/*  790 */     this.achievementWindow.setInitialSize((int)Math.min(400.0F, this.width * 0.2F), (int)Math.min(580.0F, this.height * 0.55F), true);
/*  791 */     this.achievementWindow.setPosition(this.skillWindow.x + this.skillWindow.width, this.skillWindow.y);
/*      */     
/*  793 */     this.inventoryWindow.setInitialSize((int)Math.min(360.0F, this.width * 0.175F), (int)Math.min(580.0F, this.height * 0.55F), true);
/*  794 */     this.inventoryWindow.setPosition(this.width - this.inventoryWindow.width, this.skillWindow.y);
/*      */     
/*  796 */     this.missionWindow.setInitialSize((int)Math.min(1000.0F, this.width * 0.5F), 180, true, 0.5F, 0.1F);
/*      */     
/*  798 */     this.paperdollInventory.setInitialSize(326, 475, false);
/*  799 */     this.paperdollInventory.setPosition(this.inventoryWindow.x - this.paperdollInventory.width, this.skillWindow.y);
/*      */     
/*  801 */     this.timerComponent.setInitialSize(150, 50, false);
/*  802 */     this.timerComponent.setPosition(this.width - this.timerComponent.width - 25, this.compassComponent.y + this.compassComponent.height + 25);
/*      */     
/*  804 */     this.savePosManager.registerAndRefresh(this.fightWindow, "fightwindow");
/*  805 */     this.savePosManager.registerAndRefresh(this.healthBar, "healthbar");
/*  806 */     this.savePosManager.registerAndRefresh(this.missionProgress, "missionprogress");
/*  807 */     this.savePosManager.registerAndRefresh(this.targetWindow, "target");
/*  808 */     this.savePosManager.registerAndRefresh(this.selectBar, "selected");
/*  809 */     this.savePosManager.registerAndRefresh(this.quickBar, "quickbar");
/*  810 */     this.savePosManager.registerAndRefresh(this.toolbeltComponent, "toolbelt");
/*  811 */     this.savePosManager.registerAndRefresh(this.compassComponent, "compass");
/*  812 */     this.savePosManager.registerAndRefresh(this.skillTracker, "skillTracker");
/*  813 */     this.savePosManager.registerAndRefresh(this.notificationWindow, "notification");
/*  814 */     this.savePosManager.registerAndRefresh(this.statusEffectComponent, "statusEffect");
/*      */     
/*  816 */     this.savePosManager.registerAndRefresh(this.skillWindow, "skills");
/*  817 */     this.savePosManager.registerAndRefresh(this.spelleffectWindow, "spelleffects");
/*  818 */     this.savePosManager.registerAndRefresh(this.missionWindow, "missions");
/*  819 */     this.savePosManager.registerAndRefresh(this.achievementWindow, "achievementWindow");
/*  820 */     this.savePosManager.registerAndRefresh(this.chatWindow, "chat");
/*  821 */     this.savePosManager.registerAndRefresh(this.eventWindow, "event");
/*  822 */     this.savePosManager.registerAndRefresh(this.inventoryWindow, "inventory");
/*  823 */     this.savePosManager.registerAndRefresh(this.paperdollInventory, "Character");
/*  824 */     this.savePosManager.registerAndRefresh(this.timerComponent, "timers");
/*  825 */     this.savePosManager.registerAndRefresh(this.creationWindow, "creation");
/*  826 */     this.savePosManager.registerAndRefresh(this.creationListWindow, "creationList");
/*  827 */     this.savePosManager.registerAndRefresh(this.recipeListWindow, "recipeList");
/*  828 */     this.savePosManager.registerAndRefresh(this.journalWindow, "journal");
/*      */     
/*  830 */     this.equipmentWindow.setInitialSize(320, this.height / 2, true, 0.75F);
/*  831 */     this.savePosManager.registerAndRefresh(this.equipmentWindow, "equipment");
/*      */     
/*  833 */     this.wikiSearchComponent.setInitialSize(250, 50, true);
/*  834 */     this.savePosManager.registerAndRefresh(this.wikiSearchComponent, "wikisearch");
/*      */     
/*  836 */     this.statisticsWindow.setInitialSize(320, 240, true, 0.75F, 0.2F);
/*  837 */     this.savePosManager.registerAndRefresh(this.statisticsWindow, "stats");
/*      */     
/*  839 */     this.friendWindow.setInitialSize(326, 475, false, 0.9F, 0.1F);
/*  840 */     this.savePosManager.registerAndRefresh(this.friendWindow, "friend");
/*      */     
/*  842 */     this.ticketWindow.setInitialSize(326, 475, false, 0.9F, 0.1F);
/*  843 */     this.savePosManager.registerAndRefresh(this.ticketWindow, "support");
/*      */     
/*  845 */     this.tradeWindow.setInitialSize(this.width * 3 / 4, this.height * 3 / 4, false);
/*  846 */     this.savePosManager.registerAndRefresh(this.tradeWindow, "trade");
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  866 */     this.menuWindow.metaKeysChanged();
/*  867 */     this.savePosManager.registerAndRefresh(this.menuWindow, "menuwindow");
/*      */ 
/*      */     
/*  870 */     this.consoleComponent.setInitialSize(this.width * 2 / 3, this.height * 2 / 3, false);
/*  871 */     this.debugWindow.setInitialSize(400, this.height * 3 / 4, true, 0.65F, 0.2F);
/*  872 */     this.quitConfirmationWindow.setInitialSize(200, 100, false);
/*  873 */     this.supportWindow.setInitialSize(this.width * 3 / 4, 450, false);
/*  874 */     this.permissionManagementWindow.setInitialSize(720, 450, false);
/*  875 */     this.showDeedWindow.setInitialSize(720, 450, false);
/*  876 */     this.muteWindow.setInitialSize(450, 350, false);
/*      */ 
/*      */     
/*  879 */     setActiveWindow(this.chatWindow);
/*      */ 
/*      */     
/*  882 */     stopTyping();
/*      */     
/*  884 */     this.paperDollRendererCharacterWindow.initialize();
/*  885 */     this.paperDollRendererFaceCustomization.initialize();
/*  886 */     this.paperDollRendererInventory.initialize();
/*      */ 
/*      */     
/*  889 */     Set<Map.Entry<WButton, WurmComponent>> buttonSet = this.mainMenu.getMenuSet();
/*  890 */     for (Map.Entry<WButton, WurmComponent> entry : buttonSet)
/*      */     {
/*  892 */       this.mainMenu.setEnabled(entry.getValue(), this.components.contains(entry.getValue()));
/*      */     }
/*      */ 
/*      */     
/*  896 */     Set<Map.Entry<WButton, WurmComponent>> hudSettingsbuttonSet = this.hudSettings.getMenuSet();
/*  897 */     for (Map.Entry<WButton, WurmComponent> entry : hudSettingsbuttonSet)
/*      */     {
/*  899 */       this.hudSettings.setEnabled(entry.getValue(), this.components.contains(entry.getValue()));
/*      */     }
/*      */     
/*  902 */     System.out.println("Gui initialized");
/*      */     
/*  904 */     this.started = true;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void addIrcWindow(String nick, String username, String server, int port, String password) {
/*  910 */     this.chatManager.addIrcWindow(nick, username, server, port, password);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean pick(int xMouse, int yMouse, PickData pickData) {
/*  918 */     if (this.draggedItem != null)
/*      */     {
/*  920 */       this.hasLocalPick = true;
/*      */     }
/*      */ 
/*      */     
/*  924 */     if (this.world.getClient().getEventHandler().getIsFreeLookMode())
/*      */     {
/*  926 */       return false;
/*      */     }
/*      */     
/*  929 */     WurmComponent component = getComponentAt(xMouse, yMouse);
/*  930 */     if (component == null)
/*      */     {
/*      */       
/*  933 */       return false;
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  947 */     if (pickData != null)
/*      */     {
/*  949 */       component.pick(pickData, xMouse, yMouse);
/*      */     }
/*      */ 
/*      */     
/*  953 */     this.hasLocalPick = true;
/*  954 */     return true;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setSecondsPlayed(float secondsPlayed) {
/*  959 */     this.now = secondsPlayed;
/*      */   }
/*      */ 
/*      */   
/*      */   public final float getSecondsPlayed() {
/*  964 */     return this.now;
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
/*      */   public void beginRender(float fraction, boolean mouseAvailable, int xMouse, int yMouse) {
/*  979 */     scissor.reset(this.width, this.height);
/*      */     
/*  981 */     if (!this.visible) {
/*      */       return;
/*      */     }
/*  984 */     if (this.draggedItem != null) {
/*      */       
/*  986 */       WurmComponent dragTarget = getComponentAt(xMouse, yMouse);
/*  987 */       if (dragTarget != null)
/*      */       {
/*  989 */         dragTarget.mouseDraggedOver(xMouse, yMouse);
/*      */       }
/*      */     } 
/*      */     
/*  993 */     this.paperDollRendererCharacterWindow.beginRender();
/*  994 */     this.paperDollRendererFaceCustomization.beginRender();
/*  995 */     this.paperDollRendererInventory.beginRender();
/*      */     
/*  997 */     this.renderer.beginRender(fraction, mouseAvailable, xMouse, yMouse);
/*      */   }
/*      */ 
/*      */   
/*      */   public final void endRender() {
/* 1002 */     if (this.valreiFightWindow != null)
/*      */     {
/* 1004 */       this.valreiFightWindow.renderFight();
/*      */     }
/* 1006 */     this.renderer.endRender();
/*      */     
/* 1008 */     this.paperDollRendererCharacterWindow.endRender();
/* 1009 */     this.paperDollRendererFaceCustomization.endRender();
/* 1010 */     this.paperDollRendererInventory.endRender();
/*      */   }
/*      */ 
/*      */   
/*      */   public String getRemainingTime(float secondsRemaining) {
/* 1015 */     if (secondsRemaining > this.endTime - this.startTime - 2.0F)
/* 1016 */       return getFullTime(); 
/* 1017 */     int minutes = (int)secondsRemaining / 60;
/*      */     
/* 1019 */     int seconds = (int)secondsRemaining % 60;
/*      */     
/* 1021 */     if (minutes > 0) {
/* 1022 */       return this.minuteDecimalFormat.format(minutes) + ":" + this.secondDecimalFormat.format(seconds) + ".0 s";
/*      */     }
/*      */     
/* 1025 */     return this.secondDecimalFormat.format(seconds) + ".0 s";
/*      */   }
/*      */ 
/*      */   
/*      */   private final String getFullTime() {
/* 1030 */     float t = this.endTime - this.startTime;
/* 1031 */     int minutes = (int)t / 60;
/*      */     
/* 1033 */     int seconds = (int)t % 60;
/*      */     
/* 1035 */     float tenths = t % 60.0F - seconds;
/* 1036 */     if (minutes > 0) {
/* 1037 */       return this.minuteDecimalFormat.format(minutes) + ":" + this.secondDecimalFormat.format(seconds) + "." + this.tenthsDecimalFormat
/* 1038 */         .format((tenths * 10.0F)) + " s";
/*      */     }
/*      */     
/* 1041 */     return this.secondDecimalFormat.format(seconds) + "." + this.tenthsDecimalFormat.format((tenths * 10.0F)) + " s";
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isShiftDown() {
/* 1046 */     return this.world.getPlayer().isShiftDown();
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isAltDown() {
/* 1051 */     return this.world.getPlayer().isAltDown();
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isControlDown() {
/* 1056 */     return this.world.getPlayer().isControlDown();
/*      */   }
/*      */ 
/*      */   
/*      */   public void updateBinds(boolean isTrivial) {
/* 1061 */     if (!isTrivial || !this.isTyping)
/*      */     {
/* 1063 */       this.menuWindow.metaKeysChanged();
/*      */     }
/*      */     
/* 1066 */     if (this.lastPopup != null) {
/*      */       
/* 1068 */       this.lastPopup.updateWithKeybinds();
/* 1069 */       this.lastPopup.recalculateWidth();
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public final String getActionString() {
/* 1075 */     return this.actionString;
/*      */   }
/*      */ 
/*      */   
/*      */   public final float getStartTime() {
/* 1080 */     return this.startTime;
/*      */   }
/*      */ 
/*      */   
/*      */   public final float getEndTime() {
/* 1085 */     return this.endTime;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void keyPressed(int keyCode, char keyChar) {
/* 1096 */     if (this.isTyping && !this.console.playerOverride(keyCode)) {
/*      */       
/* 1098 */       this.kbFocusComponent.keyPressed(keyCode, keyChar);
/* 1099 */       this.skipKeyType = false;
/*      */       return;
/*      */     } 
/* 1102 */     if (this.console.allowQuickBind(keyCode) && this.lastHoveredComponent instanceof WurmPopup.WPopupActionButton && Options.enableQuickKeybinds.value()) {
/*      */       
/* 1104 */       this.lastPopup.startQuickKeybind(keyCode, (WurmPopup.WPopupActionButton)this.lastHoveredComponent);
/*      */       
/*      */       return;
/*      */     } 
/* 1108 */     this.console.toggleKey(keyCode, true);
/* 1109 */     this.skipKeyType = true;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void keyTyped(char keyChar) {
/* 1115 */     if (this.isTyping && !this.skipKeyType)
/*      */     {
/* 1117 */       this.kbFocusComponent.keyTyped(keyChar);
/*      */     }
/* 1119 */     this.skipKeyType = false;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void keyReleased(int keyCode, char keyChar) {
/* 1125 */     if (this.isTyping)
/*      */     {
/* 1127 */       this.kbFocusComponent.keyReleased(keyCode, keyChar);
/*      */     }
/*      */     
/* 1130 */     if (this.lastPopup != null)
/* 1131 */       this.lastPopup.resetQuickBind(); 
/* 1132 */     this.console.toggleKey(keyCode, false);
/*      */   }
/*      */ 
/*      */   
/*      */   public void previousTab() {
/* 1137 */     this.activeWindow.gotoPreviousTab();
/*      */   }
/*      */ 
/*      */   
/*      */   public void nextTab() {
/* 1142 */     this.activeWindow.gotoNextTab();
/*      */   }
/*      */ 
/*      */   
/*      */   public void previousWindow() {
/* 1147 */     for (int i = this.components.size() - 1; i >= 0; i--) {
/*      */       
/* 1149 */       WurmComponent comp = this.components.get(i);
/*      */       
/* 1151 */       if (comp instanceof WurmTabbedWindow && comp != this.activeWindow) {
/*      */         
/* 1153 */         setActiveWindow(comp);
/*      */         return;
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void nextWindow() {
/* 1162 */     for (int i = 0; i <= this.components.size(); i++) {
/*      */ 
/*      */       
/* 1165 */       WurmComponent comp = this.components.get(i);
/* 1166 */       if (comp instanceof WurmTabbedWindow) {
/*      */         
/* 1168 */         setActiveWindow(comp);
/*      */         return;
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void optionChanged(Option option) {
/* 1177 */     if (option == Options.guiSkins) {
/*      */ 
/*      */       
/* 1180 */       this.healthBar.createRenderer();
/* 1181 */       this.targetWindow.createRenderer();
/* 1182 */       this.selectBar.createRenderer();
/*      */       
/* 1184 */       WurmComponent.init(this.width, this.height);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void openChat(String player) {
/* 1190 */     String fixed = player.substring(0, 1).toUpperCase() + player.substring(1).toLowerCase();
/* 1191 */     textMessage("PM: " + fixed, 1.0F, 1.0F, 1.0F, "Chat opened.");
/*      */   }
/*      */ 
/*      */   
/*      */   public void clearWindow(String window) {
/* 1196 */     this.chatManager.clearWindow(window);
/*      */   }
/*      */ 
/*      */   
/*      */   public void textMessage(String title, float r, float g, float b, String message) {
/* 1201 */     this.chatManager.textMessage(title, r, g, b, message, false);
/*      */   }
/*      */ 
/*      */   
/*      */   public void textMessage(String title, List<MulticolorLineSegment> segments) {
/* 1206 */     this.chatManager.textMessage(title, segments, false);
/*      */   }
/*      */ 
/*      */   
/*      */   public void setStatusString(String status) {
/* 1211 */     this.statusPanel.setLabel(status);
/*      */   }
/*      */ 
/*      */   
/*      */   private WurmComponent getTopComponentAt(int x, int y) {
/* 1216 */     if (!this.visible)
/*      */     {
/* 1218 */       return null;
/*      */     }
/*      */     
/* 1221 */     for (int i = this.components.size() - 1; i >= 0; i--) {
/*      */       
/* 1223 */       WurmComponent component = this.components.get(i);
/* 1224 */       if (component.contains(x, y) && component.isAvailable())
/*      */       {
/* 1226 */         return component;
/*      */       }
/*      */     } 
/*      */     
/* 1230 */     return null;
/*      */   }
/*      */ 
/*      */   
/*      */   public WurmComponent getComponentAt(int x, int y) {
/* 1235 */     if (!this.visible)
/*      */     {
/* 1237 */       return null;
/*      */     }
/*      */     
/* 1240 */     WurmComponent top = getTopComponentAt(x, y);
/* 1241 */     if (top == null)
/*      */     {
/* 1243 */       return null;
/*      */     }
/*      */     
/* 1246 */     return top.getComponentAt(x, y);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void mouseWheeled(int xMouse, int yMouse, int wheelDelta) {
/* 1252 */     if (!this.visible) {
/*      */       return;
/*      */     }
/*      */ 
/*      */     
/* 1257 */     WurmComponent comp = getComponentAt(xMouse, yMouse);
/* 1258 */     if (comp != null)
/*      */     {
/* 1260 */       comp.mouseWheeled(0, 0, wheelDelta);
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public long[] getCommandTargetsFrom(int xMouse, int yMouse) {
/* 1266 */     WurmComponent active = getComponentAt(xMouse, yMouse);
/* 1267 */     if (active == null)
/* 1268 */       return null; 
/* 1269 */     return active.getCommandTargetsFrom(xMouse, yMouse);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean mousePressed(int xMouse, int yMouse, int button, int clickCount) {
/*      */     boolean isLeftButton;
/* 1276 */     if (this.world.getClient().getEventHandler().getIsFreeLookMode())
/*      */     {
/* 1278 */       return false;
/*      */     }
/*      */     
/* 1281 */     if (this.lastHoveredComponent instanceof WurmPopup.WPopupActionButton && button != 0 && button != 1 && Options.enableQuickKeybinds.value()) {
/*      */       
/* 1283 */       this.lastPopup.startQuickMousebind(button, (WurmPopup.WPopupActionButton)this.lastHoveredComponent);
/* 1284 */       return true;
/*      */     } 
/*      */ 
/*      */     
/* 1288 */     switch (button) {
/*      */       
/*      */       case 0:
/* 1291 */         isLeftButton = true;
/*      */         break;
/*      */       case 1:
/* 1294 */         isLeftButton = false;
/*      */         break;
/*      */       default:
/* 1297 */         this.console.toggleButton(button, true);
/* 1298 */         return true;
/*      */     } 
/*      */     
/* 1301 */     if (!this.visible)
/*      */     {
/* 1303 */       return false;
/*      */     }
/*      */ 
/*      */     
/* 1307 */     resetDrag();
/*      */ 
/*      */     
/* 1310 */     WurmComponent topComponent = getTopComponentAt(xMouse, yMouse);
/* 1311 */     if (topComponent != null) {
/*      */       
/* 1313 */       this.mouseFocusComponent = topComponent.getComponentAt(xMouse, yMouse);
/*      */     }
/*      */     else {
/*      */       
/* 1317 */       this.mouseFocusComponent = null;
/*      */     } 
/*      */ 
/*      */     
/* 1321 */     if (topComponent == null || !topComponent.isPopup())
/*      */     {
/* 1323 */       clearAllPopups();
/*      */     }
/*      */     
/* 1326 */     hideItemPlate();
/*      */ 
/*      */     
/* 1329 */     if (topComponent == null) {
/*      */       
/* 1331 */       resetKeyboardFocus();
/* 1332 */       return false;
/*      */     } 
/*      */ 
/*      */     
/* 1336 */     setActiveWindow(topComponent);
/*      */     
/* 1338 */     if (this.mouseFocusComponent instanceof WurmInputField) {
/*      */       
/* 1340 */       setKeyboardFocus((WurmInputField)this.mouseFocusComponent);
/* 1341 */       startTyping();
/*      */     }
/*      */     else {
/*      */       
/* 1345 */       stopTyping();
/*      */     } 
/*      */     
/* 1348 */     if (isLeftButton) {
/*      */       
/* 1350 */       this.mouseFocusComponent.leftPressed(xMouse, yMouse, clickCount);
/*      */     }
/*      */     else {
/*      */       
/* 1354 */       this.mouseFocusComponent.rightPressed(xMouse, yMouse, clickCount);
/*      */     } 
/*      */     
/* 1357 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void mouseDragged(int xMouse, int yMouse) {
/* 1363 */     if (!this.visible) {
/*      */       return;
/*      */     }
/*      */ 
/*      */ 
/*      */     
/* 1369 */     if (this.mouseFocusComponent != null)
/*      */     {
/* 1371 */       this.mouseFocusComponent.mouseDragged(xMouse, yMouse);
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public void mouseReleased(int xMouse, int yMouse, int button) {
/*      */     boolean isLeftButton;
/* 1378 */     if (this.lastPopup != null)
/*      */     {
/* 1380 */       this.lastPopup.interruptQuickKeybind();
/*      */     }
/*      */ 
/*      */     
/* 1384 */     switch (button) {
/*      */       
/*      */       case 0:
/* 1387 */         isLeftButton = true;
/*      */         break;
/*      */       case 1:
/* 1390 */         isLeftButton = false;
/*      */         break;
/*      */       default:
/* 1393 */         this.console.toggleButton(button, false);
/*      */         return;
/*      */     } 
/*      */ 
/*      */     
/* 1398 */     if (!this.visible) {
/*      */       return;
/*      */     }
/*      */ 
/*      */ 
/*      */     
/* 1404 */     if (this.draggedItem == null) {
/*      */ 
/*      */       
/* 1407 */       if (this.mouseFocusComponent == null) {
/*      */         return;
/*      */       }
/*      */ 
/*      */ 
/*      */       
/* 1413 */       if (isLeftButton) {
/*      */         
/* 1415 */         this.mouseFocusComponent.leftReleased(xMouse, yMouse);
/*      */       }
/*      */       else {
/*      */         
/* 1419 */         this.mouseFocusComponent.rightReleased(xMouse, yMouse);
/*      */       } 
/*      */       
/* 1422 */       this.mouseFocusComponent = null;
/*      */ 
/*      */       
/*      */       return;
/*      */     } 
/*      */     
/* 1428 */     WurmComponent comp = getComponentAt(xMouse, yMouse);
/*      */     
/* 1430 */     if (comp != null) {
/*      */ 
/*      */       
/* 1433 */       comp.itemDropped(xMouse, yMouse, this.draggedItem);
/* 1434 */       resetDrag();
/*      */       
/*      */       return;
/*      */     } 
/* 1438 */     if (dropItemWorld(this.draggedItem)) {
/*      */       
/* 1440 */       resetDrag();
/*      */       
/*      */       return;
/*      */     } 
/*      */     
/* 1445 */     resetDrag();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void mouseMoved(int xMouse, int yMouse) {
/* 1451 */     this.lastXMouse = xMouse;
/* 1452 */     this.lastYMouse = yMouse;
/*      */     
/* 1454 */     if (!this.visible) {
/*      */       return;
/*      */     }
/*      */ 
/*      */     
/* 1459 */     WurmComponent comp = getComponentAt(xMouse, yMouse);
/* 1460 */     if (comp == null) {
/*      */       
/* 1462 */       this.lastHoveredComponent = null;
/*      */       
/*      */       return;
/*      */     } 
/* 1466 */     if (comp != this.lastHoveredComponent) {
/*      */       
/* 1468 */       if (this.lastHoveredComponent != null)
/*      */       {
/* 1470 */         this.lastHoveredComponent.mouseExited();
/*      */       }
/* 1472 */       this.lastHoveredComponent = comp;
/*      */       
/* 1474 */       if (this.lastPopup != null) {
/* 1475 */         this.lastPopup.interruptQuickKeybind();
/*      */       }
/*      */     } 
/* 1478 */     comp.mouseMoved(xMouse, yMouse);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void mouseExited() {
/* 1484 */     if (!this.visible) {
/*      */       return;
/*      */     }
/*      */ 
/*      */     
/* 1489 */     if (this.lastHoveredComponent != null) {
/*      */       
/* 1491 */       this.lastHoveredComponent.mouseExited();
/* 1492 */       this.lastHoveredComponent = null;
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean progressDone() {
/* 1498 */     return (this.actionString == null);
/*      */   }
/*      */ 
/*      */   
/*      */   private boolean dropItemWorld(DraggableComponent draggableItem) {
/* 1503 */     if (this.world.getCurrentHoveredObject() instanceof com.wurmonline.client.renderer.cell.GroundItemCellRenderable || this.world
/* 1504 */       .getCurrentHoveredObject() instanceof com.wurmonline.client.renderer.cell.MobileModelRenderable) {
/*      */       
/* 1506 */       long targetId = this.world.getCurrentHoveredObject().getId();
/* 1507 */       long[] sourceIds = null;
/* 1508 */       if (this.draggedItem instanceof InventoryListComponent.InventoryTreeListItem) {
/*      */         
/* 1510 */         sourceIds = ((InventoryListComponent.InventoryTreeListItem)this.draggedItem).getOwner().getSelectedCommandTargets();
/*      */       }
/* 1512 */       else if (this.draggedItem instanceof PaperDollItem) {
/*      */         
/* 1514 */         sourceIds = new long[] { ((PaperDollItem)this.draggedItem).getId() };
/*      */       }
/* 1516 */       else if (this.draggedItem instanceof InventoryContainerWindow.InventoryContainerItem) {
/*      */         
/* 1518 */         sourceIds = new long[] { ((InventoryContainerWindow.InventoryContainerItem)this.draggedItem).getId() };
/*      */       } else {
/*      */         
/* 1521 */         return false;
/*      */       } 
/* 1523 */       this.world.getServerConnection().sendMoveSomeItems(targetId, sourceIds);
/* 1524 */       return true;
/*      */     } 
/* 1526 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void setTargetCreature(long creatureID, CreatureCellRenderable creature) {
/* 1532 */     if (this.targetRenderable != null && !this.targetRenderable.equals(creature))
/*      */     {
/* 1534 */       this.targetRenderable.setTarget(false);
/*      */     }
/* 1536 */     if (creature != null) {
/*      */ 
/*      */       
/* 1539 */       creature.setTarget(true);
/* 1540 */       this.targetWindow.setTarget(creatureID, creature.getHoverName(), creature);
/*      */     }
/*      */     else {
/*      */       
/* 1544 */       this.targetWindow.clearTarget();
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void setAction(String _actionString, float time) {
/* 1550 */     this.actionString = (_actionString.length() > 0) ? _actionString : null;
/* 1551 */     this.startTime = this.now;
/* 1552 */     this.endTime = this.now + time;
/*      */ 
/*      */     
/* 1555 */     this.world.getPlayer().getPlayerBody().setCalculateAnimationLoop(time);
/*      */ 
/*      */     
/* 1558 */     if (time == 0.0F) {
/*      */       
/* 1560 */       if (this.world.getPlayer().getPlayerBody().getAnimationTarget() != null)
/*      */       {
/* 1562 */         this.world.getPlayer().getPlayerBody().getAnimationTarget().setCalculateAnimationLoop(0.0F);
/*      */       }
/*      */ 
/*      */       
/* 1566 */       this.world.getPlayer().getPlayerBody().setAnimationTarget(null);
/*      */       
/* 1568 */       getCreationWindow().decreaseActionInUse();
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
/*      */   public void setTimeLeft(float time) {
/* 1585 */     this.endTime = this.now + time;
/*      */   }
/*      */ 
/*      */   
/*      */   public void addCreature(String group, String name, long id) {
/* 1590 */     this.chatManager.addCreature(group, name, id);
/*      */   }
/*      */ 
/*      */   
/*      */   public void removeCreature(String group, String name) {
/* 1595 */     this.chatManager.removeCreature(group, name);
/*      */   }
/*      */ 
/*      */   
/*      */   public void setCreatureAttitude(long id, int attitude) {
/* 1600 */     this.chatManager.setCreatureAttitude(id, attitude);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void handleEscape(WurmInputField field) {
/* 1606 */     stopTyping();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void handleInput(String input) {
/* 1612 */     this.chatManager.handleInput(input);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void handleInputChanged(WurmInputField field, String input) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   void setChatInput(String text) {
/* 1629 */     this.chatInput.setTextMoveToEnd(text);
/* 1630 */     setKeyboardFocus(this.chatInput);
/* 1631 */     startTyping();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   void sendSupportMessage(String string) {
/* 1637 */     this.world.getServerConnection().sendmessage5((this.chatWindow.getSelectedTab()).name, "/support " + string);
/* 1638 */     hideSupportWindow();
/*      */   }
/*      */ 
/*      */   
/*      */   void sendNewTicket(byte category, String message) {
/* 1643 */     this.world.getServerConnection().sendNewTicket(category, message);
/* 1644 */     hideSupportWindow();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   void sendMuteMessage(String playername, String hours, String reason) {
/* 1650 */     this.world.getServerConnection().sendmessage5((this.chatWindow.getSelectedTab()).name, "#mute " + playername + " " + hours + " " + reason);
/*      */     
/* 1652 */     hideMuteWindow();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   void sendMutewarnMessage(String playername, String reason) {
/* 1658 */     this.world.getServerConnection().sendmessage5((this.chatWindow.getSelectedTab()).name, "#mutewarn " + playername + " " + reason);
/* 1659 */     hideMuteWindow();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void setKeyboardFocus(WurmInputField component) {
/* 1667 */     stopTyping();
/*      */     
/* 1669 */     this.kbFocusComponent = component;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void resetKeyboardFocus() {
/* 1677 */     stopTyping();
/*      */ 
/*      */     
/* 1680 */     for (int i = this.components.size() - 1; i >= 0; i--) {
/*      */       
/* 1682 */       WurmComponent comp = this.components.get(i);
/* 1683 */       if (comp.hasInputField() && comp.isAvailable()) {
/*      */         
/* 1685 */         this.kbFocusComponent = comp.getInputField();
/*      */         
/*      */         return;
/*      */       } 
/*      */     } 
/*      */     
/* 1691 */     this.kbFocusComponent = this.chatInput;
/*      */   }
/*      */ 
/*      */   
/*      */   public void startTyping() {
/* 1696 */     if (!this.isTyping) {
/*      */       
/* 1698 */       this.kbFocusComponent.setKbFocus(true);
/* 1699 */       this.isTyping = true;
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void stopTyping() {
/* 1705 */     if (this.isTyping) {
/*      */       
/* 1707 */       this.kbFocusComponent.setKbFocus(false);
/* 1708 */       this.isTyping = false;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setActiveWindow(WurmComponent comp) {
/* 1718 */     this.components.remove(comp);
/* 1719 */     this.components.add(comp);
/*      */     
/* 1721 */     if (comp instanceof WurmTabbedWindow) {
/*      */       
/* 1723 */       if (this.activeWindow != null)
/* 1724 */         this.activeWindow.setActiveWindow(false); 
/* 1725 */       this.activeWindow = (WurmTabbedWindow)comp;
/* 1726 */       if (this.activeWindow != null) {
/* 1727 */         this.activeWindow.setActiveWindow(true);
/*      */       }
/*      */     } 
/*      */     
/* 1731 */     if (comp.hasInputField() && !this.isTyping)
/*      */     {
/* 1733 */       setKeyboardFocus(comp.getInputField());
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private boolean addComponent(WurmComponent comp) {
/* 1744 */     if (this.components.contains(comp))
/*      */     {
/* 1746 */       return false;
/*      */     }
/*      */ 
/*      */     
/* 1750 */     if (Options.freeLookModeDisableOnOpenComponent.value())
/*      */     {
/*      */       
/* 1753 */       if (!(comp instanceof FightWindowComponent))
/*      */       {
/* 1755 */         this.world.getClient().getEventHandler().disableFreeLookMode();
/*      */       }
/*      */     }
/*      */     
/* 1759 */     this.components.add(comp);
/* 1760 */     comp.setPosition(comp.x, comp.y);
/*      */     
/* 1762 */     this.mainMenu.setEnabled(comp, true);
/* 1763 */     this.hudSettings.setEnabled(comp, true);
/* 1764 */     this.quickBar.setEnabled(comp, true);
/* 1765 */     if (comp == this.optionsWindow) {
/*      */       
/* 1767 */       Platform.runLater(() -> {
/*      */             this.settingsWindow.restart();
/*      */             this.settingsWindow.show();
/*      */           });
/* 1771 */       System.out.println("Should have opened settings.");
/*      */     } 
/*      */ 
/*      */     
/* 1775 */     if (this.isTyping) {
/*      */       
/* 1777 */       WurmComponent kbFocusRoot = this.kbFocusComponent;
/* 1778 */       while (kbFocusRoot.parent != null)
/*      */       {
/* 1780 */         kbFocusRoot = kbFocusRoot.parent;
/*      */       }
/* 1782 */       this.components.remove(kbFocusRoot);
/* 1783 */       this.components.add(kbFocusRoot);
/*      */     
/*      */     }
/* 1786 */     else if (comp.hasInputField()) {
/*      */ 
/*      */       
/* 1789 */       setKeyboardFocus(comp.getInputField());
/* 1790 */       startTyping();
/*      */     } 
/*      */     
/* 1793 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   boolean removeComponent(WurmComponent comp) {
/* 1803 */     if (!this.components.contains(comp))
/*      */     {
/* 1805 */       return false;
/*      */     }
/*      */ 
/*      */     
/* 1809 */     if (Options.freeLookModeDisableOnCloseComponent.value())
/*      */     {
/*      */       
/* 1812 */       if (!(comp instanceof FightWindowComponent))
/*      */       {
/* 1814 */         this.world.getClient().getEventHandler().disableFreeLookMode();
/*      */       }
/*      */     }
/*      */ 
/*      */     
/* 1819 */     synchronized (this.components) {
/*      */       
/* 1821 */       this.components.remove(comp);
/*      */     } 
/*      */     
/* 1824 */     this.mainMenu.setEnabled(comp, false);
/* 1825 */     this.hudSettings.setEnabled(comp, false);
/* 1826 */     this.quickBar.setEnabled(comp, false);
/* 1827 */     if (comp == this.optionsWindow)
/*      */     {
/*      */       
/* 1830 */       Platform.runLater(() -> this.settingsWindow.restartAndClose(null));
/*      */     }
/*      */ 
/*      */     
/* 1834 */     if (comp.hasInputField() && this.kbFocusComponent == comp.getInputField())
/*      */     {
/* 1836 */       resetKeyboardFocus();
/*      */     }
/*      */     
/* 1839 */     return true;
/*      */   }
/*      */ 
/*      */   
/*      */   void addDynamicComponent(WurmComponent comp) {
/* 1844 */     if (addComponent(comp))
/*      */     {
/* 1846 */       this.dynamicComponents.put(Short.valueOf(comp.getId()), comp);
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   void removeDynamicComponent(WurmComponent comp) {
/* 1852 */     if (removeComponent(comp))
/*      */     {
/* 1854 */       this.dynamicComponents.remove(Short.valueOf(comp.getId()));
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   boolean isComponentEnabled(WurmComponent comp) {
/* 1860 */     return this.components.contains(comp);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   boolean toggleComponent(WurmComponent comp) {
/* 1871 */     if (this.components.contains(comp)) {
/*      */       
/* 1873 */       removeComponent(comp);
/* 1874 */       return false;
/*      */     } 
/*      */     
/* 1877 */     addComponent(comp);
/* 1878 */     return true;
/*      */   }
/*      */ 
/*      */   
/*      */   void showComponent(WurmComponent comp) {
/* 1883 */     if (!this.components.contains(comp)) {
/* 1884 */       addComponent(comp);
/*      */     }
/*      */   }
/*      */   
/*      */   void hideComponent(WurmComponent comp) {
/* 1889 */     if (this.components.contains(comp)) {
/* 1890 */       removeComponent(comp);
/*      */     }
/*      */   }
/*      */   
/*      */   public void toggleQuickbarBtn(short buttonId, boolean enabled) {
/* 1895 */     switch (buttonId) {
/*      */       
/*      */       case 2001:
/* 1898 */         getPlayerStateButtons().setActiveOnButton(PlayerStateButtons.StateButtonsProperties.CLIMB, enabled);
/*      */         break;
/*      */       case 2002:
/* 1901 */         getPlayerStateButtons().setActiveOnButton(PlayerStateButtons.StateButtonsProperties.FAITHFUL, enabled);
/*      */         break;
/*      */       case 2003:
/* 1904 */         getPlayerStateButtons().setActiveOnButton(PlayerStateButtons.StateButtonsProperties.LAWFUL, enabled);
/*      */         break;
/*      */       case 2004:
/* 1907 */         getPlayerStateButtons().setActiveOnButton(PlayerStateButtons.StateButtonsProperties.STEALTH, enabled);
/*      */         break;
/*      */       case 2005:
/* 1910 */         getPlayerStateButtons().setActiveOnButton(PlayerStateButtons.StateButtonsProperties.AUTOFIGHT, enabled);
/*      */         break;
/*      */       case 2006:
/* 1913 */         getPlayerStateButtons().setActiveOnButton(PlayerStateButtons.StateButtonsProperties.SLEEP, enabled);
/*      */         break;
/*      */       case 2007:
/* 1916 */         getPlayerStateButtons().setActiveOnButton(PlayerStateButtons.StateButtonsProperties.INVENTORY, enabled);
/*      */         break;
/*      */       case 2008:
/* 1919 */         getPlayerStateButtons().setActiveOnButton(PlayerStateButtons.StateButtonsProperties.SKILLS, enabled);
/*      */         break;
/*      */       case 2009:
/* 1922 */         getPlayerStateButtons().setActiveOnButton(PlayerStateButtons.StateButtonsProperties.CHARACTER, enabled);
/*      */         break;
/*      */       case 2010:
/* 1925 */         getPlayerStateButtons().setActiveOnButton(PlayerStateButtons.StateButtonsProperties.JOURNAL, enabled);
/*      */         break;
/*      */       case 2011:
/* 1928 */         getPlayerStateButtons().setActiveOnButton(PlayerStateButtons.StateButtonsProperties.CRAFTING, enabled);
/*      */         break;
/*      */       case 2012:
/* 1931 */         getPlayerStateButtons().setActiveOnButton(PlayerStateButtons.StateButtonsProperties.COOKING, enabled);
/*      */         break;
/*      */       case 2013:
/* 1934 */         getPlayerStateButtons().setActiveOnButton(PlayerStateButtons.StateButtonsProperties.MAP, enabled);
/*      */         break;
/*      */       case 2014:
/* 1937 */         getPlayerStateButtons().setActiveOnButton(PlayerStateButtons.StateButtonsProperties.MAINMENU, enabled);
/*      */         break;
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
/*      */   public boolean setComponentVisible(short componentId, boolean visible) {
/* 1951 */     switch (componentId) {
/*      */       
/*      */       case 1:
/* 1954 */         return toggleComponent(this.chatWindow, visible);
/*      */       case 2:
/* 1956 */         return toggleComponent(this.compassComponent, visible);
/*      */       case 3:
/* 1958 */         return toggleComponent(this.eventWindow, visible);
/*      */       case 4:
/* 1960 */         return toggleComponent(this.fightWindow, visible);
/*      */       case 5:
/* 1962 */         return toggleComponent(this.healthBar, visible);
/*      */       case 6:
/* 1964 */         return toggleComponent(this.menuWindow, visible);
/*      */       case 7:
/* 1966 */         return toggleComponent(this.toolbeltComponent, visible);
/*      */       case 8:
/* 1968 */         return toggleComponent(this.missionProgress, visible);
/*      */       case 9:
/* 1970 */         return toggleComponent(this.quickBar, visible);
/*      */       case 10:
/* 1972 */         return toggleComponent(this.notificationWindow, visible);
/*      */       case 11:
/* 1974 */         return toggleComponent(this.targetWindow, visible);
/*      */       case 12:
/* 1976 */         return toggleComponent(this.selectBar, visible);
/*      */       case 13:
/* 1978 */         return toggleComponent(this.statusEffectComponent, visible);
/*      */       case 14:
/* 1980 */         return toggleComponent(this.mainMenu, visible);
/*      */       case 15:
/* 1982 */         return toggleComponent(this.hudSettings, visible);
/*      */       case 16:
/* 1984 */         return toggleComponent(this.skillWindow, visible);
/*      */       case 17:
/* 1986 */         return toggleComponent(this.missionWindow, visible);
/*      */       case 18:
/* 1988 */         return toggleComponent(this.spelleffectWindow, visible);
/*      */       case 19:
/* 1990 */         return toggleComponent(this.achievementWindow, visible);
/*      */       case 20:
/* 1992 */         return toggleComponent(this.inventoryWindow, visible);
/*      */       case 21:
/* 1994 */         return toggleComponent(this.equipmentWindow, visible);
/*      */       case 22:
/* 1996 */         return toggleComponent(this.wikiSearchComponent, visible);
/*      */       case 23:
/* 1998 */         return toggleComponent(this.statisticsWindow, visible);
/*      */       case 24:
/* 2000 */         return toggleComponent(this.timerComponent, visible);
/*      */       case 25:
/* 2002 */         return toggleComponent(this.skillTracker, visible);
/*      */       case 26:
/* 2004 */         return toggleComponent(this.paperdollInventory, visible);
/*      */       case 28:
/* 2006 */         return toggleComponent(this.friendWindow, visible);
/*      */       case 29:
/* 2008 */         return toggleComponent(this.supportWindow, visible);
/*      */       case 30:
/* 2010 */         return toggleComponent(this.consoleComponent, visible);
/*      */       case 31:
/* 2012 */         return toggleComponent(this.debugWindow, visible);
/*      */       case 32:
/* 2014 */         return toggleComponent(this.quitConfirmationWindow, visible);
/*      */       case 33:
/* 2016 */         return toggleComponent(this.recipeListWindow, visible);
/*      */       case 34:
/* 2018 */         return toggleComponent(this.valreiFightWindow, visible);
/*      */       case 35:
/* 2020 */         return toggleComponent(this.worldMap, visible);
/*      */       case 36:
/* 2022 */         return toggleComponent(this.valreiMap, visible);
/*      */       case 37:
/* 2024 */         return toggleComponent(this.characterWindow, visible);
/*      */       case 38:
/* 2026 */         return toggleComponent(this.ticketWindow, visible);
/*      */       case 39:
/* 2028 */         return toggleComponent(this.creationListWindow, visible);
/*      */       case 40:
/* 2030 */         return toggleComponent(this.creationWindow, visible);
/*      */       case 1001:
/* 2032 */         return toggleComponent(this.permissionManagementWindow, visible);
/*      */       case 1002:
/* 2034 */         return toggleComponent(this.showDeedWindow, visible);
/*      */       case 1003:
/* 2036 */         return toggleComponent(this.muteWindow, visible);
/*      */       case 1004:
/* 2038 */         return toggleComponent(this.tradeWindow, visible);
/*      */       case 1005:
/* 2040 */         return toggleComponent(this.bridgePlanWindow, visible);
/*      */       case 1006:
/* 2042 */         return toggleComponent(this.lookingForVillageWindow, visible);
/*      */       case 41:
/* 2044 */         return toggleComponent(this.journalWindow, visible);
/*      */     } 
/* 2046 */     BmlWindowComponent comp = getBmlWindow(componentId);
/* 2047 */     if (comp != null) {
/*      */       
/* 2049 */       comp.closePressed();
/* 2050 */       return true;
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/* 2055 */     return false;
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
/*      */   boolean toggleComponent(WurmComponent comp, boolean setEnabled) {
/* 2067 */     if (this.components.contains(comp)) {
/*      */       
/* 2069 */       if (!setEnabled)
/*      */       {
/* 2071 */         removeComponent(comp);
/* 2072 */         return true;
/*      */       
/*      */       }
/*      */     
/*      */     }
/* 2077 */     else if (setEnabled) {
/*      */       
/* 2079 */       addComponent(comp);
/* 2080 */       return true;
/*      */     } 
/*      */ 
/*      */     
/* 2084 */     return false;
/*      */   }
/*      */ 
/*      */   
/*      */   public void toggleChatWindow() {
/* 2089 */     toggleComponent(this.chatWindow);
/*      */   }
/*      */ 
/*      */   
/*      */   public void toggleEventWindow() {
/* 2094 */     toggleComponent(this.eventWindow);
/*      */   }
/*      */ 
/*      */   
/*      */   public void toggleHealthBarVisible() {
/* 2099 */     toggleComponent(this.healthBar);
/*      */   }
/*      */ 
/*      */   
/*      */   public void toggleTargetWindowVisible() {
/* 2104 */     toggleComponent(this.targetWindow);
/*      */   }
/*      */ 
/*      */   
/*      */   public void toggleSelectedBarVisible() {
/* 2109 */     toggleComponent(this.selectBar);
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean toggleSkillsVisible() {
/* 2114 */     toggleComponent(this.skillWindow);
/*      */     
/* 2116 */     boolean isEnabled = isComponentEnabled(this.skillWindow);
/* 2117 */     this.quickBar.setEnabledOnButton(PlayerStateButtons.StateButtonsProperties.SKILLS, isEnabled);
/*      */     
/* 2119 */     return isEnabled;
/*      */   }
/*      */ 
/*      */   
/*      */   public void toggleSpellEffectsVisible() {
/* 2124 */     toggleComponent(this.spelleffectWindow);
/*      */   }
/*      */ 
/*      */   
/*      */   public void toggleAchievementWindowVisible() {
/* 2129 */     toggleComponent(this.achievementWindow);
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean toggleJournalVisible() {
/* 2134 */     toggleComponent(this.journalWindow);
/*      */     
/* 2136 */     boolean isEnabled = isComponentEnabled(this.journalWindow);
/* 2137 */     this.quickBar.setEnabledOnButton(PlayerStateButtons.StateButtonsProperties.JOURNAL, isEnabled);
/* 2138 */     this.world.getServerConnection().sendOpenCloseWindow((short)41, isEnabled);
/*      */     
/* 2140 */     return isEnabled;
/*      */   }
/*      */ 
/*      */   
/*      */   public void toggleCharacterWindowVisible() {
/* 2145 */     toggleComponent(this.characterWindow);
/*      */   }
/*      */ 
/*      */   
/*      */   public void toggleMissionsVisible() {
/* 2150 */     toggleComponent(this.missionWindow);
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean toggleInventoryVisible() {
/* 2155 */     toggleComponent(this.inventoryWindow);
/*      */     
/* 2157 */     boolean isEnabled = isComponentEnabled(this.inventoryWindow);
/* 2158 */     this.quickBar.setEnabledOnButton(PlayerStateButtons.StateButtonsProperties.INVENTORY, isEnabled);
/* 2159 */     this.world.getServerConnection().sendOpenCloseWindow((short)20, isEnabled);
/*      */     
/* 2161 */     return isEnabled;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean togglePaperdollInventoryVisible() {
/* 2166 */     toggleComponent(this.paperdollInventory);
/*      */     
/* 2168 */     boolean isEnabled = isComponentEnabled(this.paperdollInventory);
/* 2169 */     this.quickBar.setEnabledOnButton(PlayerStateButtons.StateButtonsProperties.CHARACTER, isEnabled);
/* 2170 */     this.world.getServerConnection().sendOpenCloseWindow((short)26, isEnabled);
/*      */     
/* 2172 */     return isEnabled;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean toggleWorldMapVisible() {
/* 2177 */     toggleComponent(this.worldMap);
/* 2178 */     this.worldMap.changeToPlayersMap();
/*      */     
/* 2180 */     boolean isEnabled = isComponentEnabled(this.worldMap);
/* 2181 */     this.quickBar.setEnabledOnButton(PlayerStateButtons.StateButtonsProperties.MAP, isEnabled);
/*      */     
/* 2183 */     return isEnabled;
/*      */   }
/*      */ 
/*      */   
/*      */   public void toggleValreiMapVisible() {
/* 2188 */     toggleComponent(this.valreiMap);
/*      */   }
/*      */ 
/*      */   
/*      */   public void openValreiFight(long fighter1, String fighterName1, long fighter2, String fighterName2, short[] actionIds, ByteBuffer[] actions) {
/* 2193 */     if (this.valreiFightWindow != null)
/* 2194 */       removeComponent(this.valreiFightWindow); 
/* 2195 */     this.valreiFightWindow = new ValreiFightWindow(fighter1, fighterName1, fighter2, fighterName2, actionIds, actions);
/* 2196 */     addComponent(this.valreiFightWindow);
/*      */   }
/*      */ 
/*      */   
/*      */   public void togglePlonkComponentVisible() {
/* 2201 */     toggleComponent(this.notificationWindow);
/*      */   }
/*      */ 
/*      */   
/*      */   public void togglePlonkLibraryVisible() {
/* 2206 */     toggleComponent(this.plonkLibraryWindow);
/*      */   }
/*      */ 
/*      */   
/*      */   public void openLookingForVillageVisible() {
/* 2211 */     if (!LookingForVillageWindow.isOpen) {
/*      */       
/* 2213 */       addDynamicComponent(this.lookingForVillageWindow);
/* 2214 */       LookingForVillageWindow.isOpen = true;
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void toggleEquipmentVisible() {
/* 2220 */     toggleComponent(this.equipmentWindow);
/*      */   }
/*      */ 
/*      */   
/*      */   public void toggleConsoleVisible() {
/* 2225 */     if (toggleComponent(this.consoleComponent))
/*      */     {
/*      */       
/* 2228 */       this.consoleComponent.setInitialSize(this.width * 3 / 4, this.height * 3 / 4, false);
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public void toggleTutorialVisible() {
/* 2234 */     toggleComponent(this.missionProgress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void toggleToolbeltVisible() {
/* 2242 */     toggleComponent(this.toolbeltComponent);
/*      */   }
/*      */ 
/*      */   
/*      */   public void toggleCompassVisible() {
/* 2247 */     toggleComponent(this.compassComponent);
/*      */   }
/*      */ 
/*      */   
/*      */   public void toggleSkillTrackerVisible() {
/* 2252 */     toggleComponent(this.skillTracker);
/*      */   }
/*      */ 
/*      */   
/*      */   public void togglePlayerStateButtonsVisible() {
/* 2257 */     toggleComponent(this.quickBar);
/*      */   }
/*      */ 
/*      */   
/*      */   public void toggleStatusEffectComponentVisible() {
/* 2262 */     toggleComponent(this.statusEffectComponent);
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean toggleCreationWindowVisible() {
/* 2267 */     toggleComponent(this.creationWindow);
/*      */     
/* 2269 */     boolean isEnabled = isComponentEnabled(this.creationWindow);
/* 2270 */     this.quickBar.setEnabledOnButton(PlayerStateButtons.StateButtonsProperties.CRAFTING, isEnabled);
/* 2271 */     this.world.getServerConnection().sendOpenCloseWindow((short)40, isEnabled);
/*      */     
/* 2273 */     return isEnabled;
/*      */   }
/*      */ 
/*      */   
/*      */   public void openCreationWindowVisible() {
/* 2278 */     addComponent(this.creationWindow);
/*      */   }
/*      */ 
/*      */   
/*      */   public void openCreationListWindowVisible() {
/* 2283 */     addComponent(this.creationListWindow);
/*      */   }
/*      */ 
/*      */   
/*      */   public void toggleCreationListWindowVisible() {
/* 2288 */     toggleComponent(this.creationListWindow);
/*      */   }
/*      */ 
/*      */   
/*      */   public void openRecipeListWindowVisible() {
/* 2293 */     addComponent(this.recipeListWindow);
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean toggleRecipeListWindowVisible() {
/* 2298 */     this.recipeListWindow.close();
/* 2299 */     toggleComponent(this.recipeListWindow);
/* 2300 */     boolean isEnabled = isComponentEnabled(this.recipeListWindow);
/* 2301 */     this.quickBar.setEnabledOnButton(PlayerStateButtons.StateButtonsProperties.COOKING, isEnabled);
/* 2302 */     return isEnabled;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void toggleEigcPushToTalkVisible() {}
/*      */ 
/*      */ 
/*      */   
/*      */   public void toggleTimersVisible() {
/* 2312 */     toggleComponent(this.timerComponent);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void toggleWikiSearchVisible() {
/* 2320 */     toggleComponent(this.wikiSearchComponent);
/*      */   }
/*      */ 
/*      */   
/*      */   public void toggleMenuWindow() {
/* 2325 */     toggleComponent(this.menuWindow);
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean toggleMainMenu() {
/* 2330 */     toggleComponent(this.mainMenu);
/*      */     
/* 2332 */     boolean isEnabled = isComponentEnabled(this.mainMenu);
/* 2333 */     this.quickBar.setEnabledOnButton(PlayerStateButtons.StateButtonsProperties.MAINMENU, isEnabled);
/* 2334 */     return isEnabled;
/*      */   }
/*      */ 
/*      */   
/*      */   public void toggleHudSettings() {
/* 2339 */     toggleComponent(this.hudSettings);
/*      */   }
/*      */ 
/*      */   
/*      */   public void toggleOptionsWindow() {
/* 2344 */     toggleComponent(this.optionsWindow);
/*      */   }
/*      */ 
/*      */   
/*      */   void showSupportWindow(String string) {
/* 2349 */     this.supportWindow.init(string);
/* 2350 */     setActiveWindow(this.supportWindow);
/*      */     
/* 2352 */     startTyping();
/*      */   }
/*      */ 
/*      */   
/*      */   void hideSupportWindow() {
/* 2357 */     toggleComponent(this.supportWindow);
/*      */   }
/*      */ 
/*      */   
/*      */   public void showPermissionManagementWindow() {
/* 2362 */     setActiveWindow(this.permissionManagementWindow);
/* 2363 */     startTyping();
/*      */   }
/*      */ 
/*      */   
/*      */   void hidePermissionManagementWindow() {
/* 2368 */     toggleComponent(this.permissionManagementWindow);
/*      */   }
/*      */ 
/*      */   
/*      */   public void showShowDeedWindow() {
/* 2373 */     setActiveWindow(this.showDeedWindow);
/*      */   }
/*      */ 
/*      */   
/*      */   void hideShowDeedWindow() {
/* 2378 */     toggleComponent(this.showDeedWindow);
/*      */   }
/*      */ 
/*      */   
/*      */   void showMuteWindow(String name, String reason) {
/* 2383 */     this.muteWindow.init(name, reason);
/* 2384 */     setActiveWindow(this.muteWindow);
/*      */     
/* 2386 */     startTyping();
/*      */   }
/*      */ 
/*      */   
/*      */   void hideMuteWindow() {
/* 2391 */     toggleComponent(this.muteWindow);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void toggleStats() {
/* 2399 */     toggleComponent(this.statisticsWindow);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void toggleDebug() {
/* 2407 */     toggleComponent(this.debugWindow);
/*      */   }
/*      */ 
/*      */   
/*      */   public void toggleFriendWindow() {
/* 2412 */     toggleComponent(this.friendWindow);
/*      */   }
/*      */ 
/*      */   
/*      */   public void showFriendWindow() {
/* 2417 */     showComponent(this.friendWindow);
/*      */   }
/*      */ 
/*      */   
/*      */   public void hideFriendWindow() {
/* 2422 */     hideComponent(this.friendWindow);
/*      */   }
/*      */ 
/*      */   
/*      */   public void toggleTicketWindow() {
/* 2427 */     toggleComponent(this.ticketWindow);
/*      */   }
/*      */ 
/*      */   
/*      */   public void showTicketWindow() {
/* 2432 */     showComponent(this.ticketWindow);
/*      */   }
/*      */ 
/*      */   
/*      */   public void hideTicketWindow() {
/* 2437 */     hideComponent(this.ticketWindow);
/*      */   }
/*      */ 
/*      */   
/*      */   public void showQuitConfirmationWindow() {
/* 2442 */     int xNew = (this.width - this.quitConfirmationWindow.width) / 2;
/* 2443 */     int yNew = (this.height - this.quitConfirmationWindow.height) / 2;
/* 2444 */     this.quitConfirmationWindow.setPosition(xNew, yNew);
/* 2445 */     setActiveWindow(this.quitConfirmationWindow);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void reconnected() {
/* 2453 */     this.chatManager.reconnected();
/*      */     
/* 2455 */     this.components.removeAll(this.dynamicComponents.values());
/* 2456 */     this.dynamicComponents.clear();
/*      */     
/* 2458 */     this.components.removeAll(this.inventoryWindows.values());
/* 2459 */     this.inventoryWindows.clear();
/*      */ 
/*      */     
/* 2462 */     setToolbeltQl(0);
/* 2463 */     setCompassQl(0);
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2468 */     this.actionString = null;
/* 2469 */     this.startTime = 0.0F;
/* 2470 */     this.endTime = 0.0F;
/*      */     
/* 2472 */     this.draggedItem = null;
/* 2473 */     this.targetRenderable = null;
/* 2474 */     this.fightWindow.reconnected();
/*      */     
/* 2476 */     resetKeyboardFocus();
/* 2477 */     this.mouseFocusComponent = null;
/* 2478 */     setActiveWindow(this.chatWindow);
/*      */     
/* 2480 */     this.hasLocalPick = false;
/* 2481 */     this.lastHoveredComponent = null;
/* 2482 */     this.lastXMouse = 0;
/* 2483 */     this.lastYMouse = 0;
/*      */     
/* 2485 */     this.popupTargets = null;
/* 2486 */     this.lastPopup = null;
/* 2487 */     clearAllPopups();
/*      */     
/* 2489 */     if (this.achievementWindow != null) {
/* 2490 */       this.achievementWindow.reset();
/*      */     }
/* 2492 */     this.journalWindow.reset();
/*      */     
/* 2494 */     if (this.worldMap != null) {
/* 2495 */       this.worldMap.reset();
/*      */     }
/* 2497 */     if (this.valreiMap != null)
/*      */     {
/* 2499 */       this.valreiMap.reset();
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void addInventoryWindow(InventoryMetaWindowView newWindow) {
/* 2506 */     ItemListWindow iw = new ItemListWindow(newWindow);
/*      */     
/* 2508 */     this.inventoryWindows.put(newWindow, iw);
/* 2509 */     iw.setInitialSize(320, this.height / 2, true);
/*      */     
/* 2511 */     addDynamicComponent(iw);
/* 2512 */     iw.setPosition(iw.x, iw.y);
/*      */     
/* 2514 */     createOrRestoreWindowState(iw, newWindow.getWindowId());
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void removeInventoryWindow(InventoryMetaWindowView oldWindow) {
/* 2520 */     ItemListWindow iw = this.inventoryWindows.remove(oldWindow);
/* 2521 */     if (iw != null) {
/*      */       
/* 2523 */       saveWindowState(iw, oldWindow.getWindowId());
/*      */       
/* 2525 */       iw.destroy();
/* 2526 */       removeDynamicComponent(iw);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void addInventoryContainerWindow(long containerId) {
/* 2532 */     InventoryMetaItem container = this.world.getInventoryManager().getPlayerInventory().getItem(containerId);
/*      */     
/* 2534 */     Long id = Long.valueOf(containerId);
/* 2535 */     InventoryContainerWindow oldWindow = this.inventoryContainerWindows.get(id);
/*      */     
/* 2537 */     if (oldWindow != null) {
/*      */       
/* 2539 */       if (Options.USE_DEV_DEBUG)
/*      */       {
/* 2541 */         System.out.println("INFO: Window " + containerId + " already existed. Can't create two exact windows");
/*      */       }
/*      */       
/*      */       return;
/*      */     } 
/* 2546 */     if (container != null) {
/*      */       
/* 2548 */       InventoryContainerWindow newWindow = new InventoryContainerWindow(container, this.activeToolItem);
/* 2549 */       this.inventoryContainerWindows.put(id, newWindow);
/* 2550 */       addDynamicComponent(newWindow);
/*      */       
/* 2552 */       createOrRestoreWindowState(newWindow, containerId);
/*      */ 
/*      */     
/*      */     }
/* 2556 */     else if (Options.logExtraErrors.value()) {
/*      */       
/* 2558 */       System.out.println("Warning: Can't open inventory container window, because the item dosent exist");
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void addManageRecruitmentAdWindow(String inputString) {
/* 2565 */     if (ManageRecruitmentAd.isOpen)
/*      */       return; 
/* 2567 */     ManageRecruitmentAd adWindow = new ManageRecruitmentAd(inputString);
/* 2568 */     addDynamicComponent(adWindow);
/*      */   }
/*      */ 
/*      */   
/*      */   public void addPortalWindow() {
/* 2573 */     if (this.portalMap == null) {
/*      */       
/* 2575 */       this.portalMap = new PortalMap(this.world);
/* 2576 */       this.portalMap.load();
/*      */     } 
/*      */     
/* 2579 */     if (this.portalMap.isOpen) {
/*      */       return;
/*      */     }
/* 2582 */     this.portalMap.isOpen = true;
/* 2583 */     addDynamicComponent(this.portalMap);
/*      */   }
/*      */ 
/*      */   
/*      */   public void removePortalWindow() {
/* 2588 */     if (this.portalMap != null) {
/*      */       
/* 2590 */       this.portalMap.isOpen = false;
/* 2591 */       removeDynamicComponent(this.portalMap);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void removeInventoryContainerWindow(long containerId) {
/* 2597 */     Long id = Long.valueOf(containerId);
/* 2598 */     InventoryContainerWindow windowToRemove = this.inventoryContainerWindows.get(id);
/*      */     
/* 2600 */     if (windowToRemove != null) {
/*      */       
/* 2602 */       saveWindowState(windowToRemove, containerId);
/*      */       
/* 2604 */       removeDynamicComponent(windowToRemove);
/* 2605 */       this.inventoryContainerWindows.remove(id);
/*      */ 
/*      */     
/*      */     }
/* 2609 */     else if (Options.logExtraErrors.value()) {
/*      */       
/* 2611 */       System.out.println("Warning: Can't remove inventory container window, because the window dosent exist");
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean toggleInventoryContainerWindow(long containerId) {
/* 2618 */     InventoryMetaItem container = this.world.getInventoryManager().getPlayerInventory().getItem(containerId);
/*      */     
/* 2620 */     Long id = Long.valueOf(containerId);
/* 2621 */     InventoryContainerWindow oldWindow = this.inventoryContainerWindows.get(id);
/*      */     
/* 2623 */     if (oldWindow != null) {
/*      */       
/* 2625 */       saveWindowState(oldWindow, containerId);
/*      */       
/* 2627 */       this.world.getInventoryManager().getPlayerInventory().removeItemListener(oldWindow);
/* 2628 */       removeDynamicComponent(oldWindow);
/* 2629 */       this.inventoryContainerWindows.remove(id);
/* 2630 */       return false;
/*      */     } 
/*      */     
/* 2633 */     if (container != null) {
/*      */       
/* 2635 */       InventoryContainerWindow newWindow = new InventoryContainerWindow(container, this.activeToolItem);
/* 2636 */       this.inventoryContainerWindows.put(id, newWindow);
/* 2637 */       addDynamicComponent(newWindow);
/*      */       
/* 2639 */       createOrRestoreWindowState(newWindow, containerId);
/*      */       
/* 2641 */       return true;
/*      */     } 
/*      */     
/* 2644 */     if (Options.logExtraErrors.value())
/*      */     {
/* 2646 */       System.out.println("Warning: Can't toggle inventory container window, because the item dosent exist");
/*      */     }
/*      */     
/* 2649 */     return false;
/*      */   }
/*      */ 
/*      */   
/*      */   private void saveWindowState(WWindow window, long id) {
/*      */     WindowState state;
/* 2655 */     if (window.minimized) {
/*      */       
/* 2657 */       state = new WindowState(window.x, window.y, window.width, window.storedHeight, window.minimized, window.dragger.isDisabled());
/*      */     }
/*      */     else {
/*      */       
/* 2661 */       state = new WindowState(window.x, window.y, window.width, window.height, window.minimized, window.dragger.isDisabled());
/*      */     } 
/*      */     
/* 2664 */     this.cachedInventoryWindowsPositions.put(Long.valueOf(id), state);
/* 2665 */     this.savePosManager.register((WindowSerializer)state, Long.toString(id));
/*      */   }
/*      */ 
/*      */   
/*      */   private void createOrRestoreWindowState(WWindow window, long id) {
/* 2670 */     WindowState savedState = this.cachedInventoryWindowsPositions.get(Long.valueOf(id));
/* 2671 */     if (savedState == null && this.savePosManager.hasComponentRawPositions(Long.toString(id))) {
/*      */       
/* 2673 */       savedState = new WindowState();
/* 2674 */       this.savePosManager.refreshComponent((WindowSerializer)savedState, Long.toString(id));
/*      */     } 
/* 2676 */     if (savedState != null) {
/*      */       
/* 2678 */       window.setLocation(savedState.getX(), savedState.getY(), savedState.getWidth(), savedState.getHeight());
/* 2679 */       window.dragger.setDisabled(savedState.isDragDisabled());
/* 2680 */       if (savedState.isMinimized())
/*      */       {
/* 2682 */         window.toggleSize();
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   boolean isDragging() {
/* 2689 */     return (this.draggedItem != null);
/*      */   }
/*      */ 
/*      */   
/*      */   void resetDrag() {
/* 2694 */     this.draggedItem = null;
/*      */   }
/*      */ 
/*      */   
/*      */   void startDrag(DraggableComponent o) {
/* 2699 */     this.draggedItem = o;
/*      */   }
/*      */ 
/*      */   
/*      */   public void openTradeWindow(String opponent, boolean playerInitiated) {
/* 2704 */     this.tradeWindow.setTrader(opponent, playerInitiated);
/* 2705 */     addDynamicComponent(this.tradeWindow);
/*      */   }
/*      */ 
/*      */   
/*      */   public void closeTradeWindow() {
/* 2710 */     removeDynamicComponent(this.tradeWindow);
/*      */   }
/*      */ 
/*      */   
/*      */   public void openFaceCustomization(long oldFaceId, long mirrorItemId) {
/* 2715 */     if (this.faceCustomisation == null)
/*      */     {
/* 2717 */       this.faceCustomisation = new FaceCustomisation(this.world.getPlayer().getPlayerBody());
/*      */     }
/*      */     
/* 2720 */     this.faceCustomisation.setMirrorItemId(mirrorItemId);
/* 2721 */     this.faceCustomisation.setTypeFromOldFace(oldFaceId);
/* 2722 */     addDynamicComponent(this.faceCustomisation);
/*      */   }
/*      */ 
/*      */   
/*      */   public void setTradeAgree(boolean isAgree) {
/* 2727 */     if (this.tradeWindow != null)
/*      */     {
/* 2729 */       this.tradeWindow.setAgree(isAgree);
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public void tradeChanged(int changeId) {
/* 2735 */     if (this.tradeWindow != null)
/*      */     {
/* 2737 */       this.tradeWindow.tradeChanged(changeId);
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void popupRequested(int xMouse, int yMouse, String title, long targetId) {
/* 2748 */     popupRequested(xMouse, yMouse, title, targetId, new long[] { targetId });
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void popupRequested(int xMouse, int yMouse, String title, long targetId, boolean aNoDefaultOptions, boolean aAddCopyTicket, String aLine) {
/* 2755 */     this.noDefaultOptions = aNoDefaultOptions;
/* 2756 */     this.addCopyTicket = aAddCopyTicket;
/* 2757 */     this.line = aLine;
/* 2758 */     doPopupRequest(xMouse, yMouse, title, targetId, new long[] { targetId });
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
/*      */   public void showItemPlate(InventoryMetaItem item, int xMouse, int yMouse) {
/* 2771 */     this.itemPlateComponent.show(item, xMouse, yMouse);
/* 2772 */     addComponent(this.itemPlateComponent);
/*      */   }
/*      */ 
/*      */   
/*      */   public void hideItemPlate() {
/* 2777 */     this.itemPlateComponent.hide();
/* 2778 */     removeComponent(this.itemPlateComponent);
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
/*      */   public void popupRequested(int xMouse, int yMouse, String title, long primaryTarget, long[] targetIds) {
/* 2797 */     this.noDefaultOptions = false;
/* 2798 */     this.addCopyTicket = false;
/* 2799 */     this.line = null;
/* 2800 */     doPopupRequest(xMouse, yMouse, title, primaryTarget, targetIds);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private void doPopupRequest(int xMouse, int yMouse, String title, long primaryTarget, long[] targetIds) {
/* 2806 */     Stats.rightClicks.add(1);
/* 2807 */     this.popupRequestId = (byte)(this.popupRequestId + 1);
/* 2808 */     this.popupTargets = targetIds;
/*      */     
/* 2810 */     InventoryMetaItem sourceItem = getSourceItem();
/* 2811 */     String uniqueId = ((sourceItem == null) ? "" : sourceItem.getGroupName()) + "->" + title;
/*      */     
/* 2813 */     this.lastPopup = new WurmPopup(uniqueId, title, xMouse, yMouse);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2820 */     List<PlayerAction> actions = this.cachedPopupActions.get(uniqueId);
/* 2821 */     if (actions != null) {
/*      */       
/* 2823 */       showPopupData(this.lastPopup, actions, null, new HashMap<>(0), true);
/*      */     }
/*      */     else {
/*      */       
/* 2827 */       showPopupData(this.lastPopup, null, null, null, true);
/*      */     } 
/*      */     
/* 2830 */     long sourceItemId = getSourceItemId();
/*      */     
/* 2832 */     this.world.getServerConnection().requestActions(this.popupRequestId, sourceItemId, primaryTarget);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void popupReceived(byte requestId, List<PlayerAction> actionList, String helpTopic) {
/* 2838 */     if (requestId != this.popupRequestId) {
/*      */       return;
/*      */     }
/*      */ 
/*      */ 
/*      */     
/* 2844 */     if (!this.noDefaultOptions)
/*      */     {
/* 2846 */       for (PlayerAction action : PlayerAction.emotes)
/*      */       {
/* 2848 */         actionList.add(action);
/*      */       }
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2857 */     this.cachedPopupActions.remove(this.lastPopup.id);
/* 2858 */     this.cachedPopupActions.put(this.lastPopup.id, actionList);
/*      */ 
/*      */     
/* 2861 */     Map<String, WurmPopup> oldPopups = new HashMap<>();
/* 2862 */     for (WurmPopup oldPopup : this.popups)
/*      */     {
/* 2864 */       oldPopups.put(oldPopup.id, oldPopup);
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2871 */     clearAllPopups();
/*      */ 
/*      */     
/* 2874 */     WurmPopup newRoot = new WurmPopup(this.lastPopup.id, this.lastPopup.title, this.lastPopup.x, this.lastPopup.y, false);
/*      */ 
/*      */     
/* 2877 */     showPopupData(newRoot, actionList, helpTopic, oldPopups, false);
/*      */ 
/*      */     
/* 2880 */     newRoot.updateWithKeybinds();
/* 2881 */     newRoot.recalculateWidth();
/*      */     
/* 2883 */     this.lastPopup = newRoot;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void showPopupData(WurmPopup rootPopup, List<PlayerAction> actionList, String helpTopic, Map<String, WurmPopup> oldPopups, boolean grayedOut) {
/* 2892 */     showPopupComponent(rootPopup);
/*      */     
/* 2894 */     rootPopup.setColor(1.0F, 1.0F, 1.0F);
/* 2895 */     rootPopup.addSeparator();
/*      */     
/* 2897 */     if (!this.noDefaultOptions) {
/*      */       
/* 2899 */       if (!Options.hideMenuExamine.value())
/* 2900 */         rootPopup.addButton(PlayerAction.EXAMINE, (WurmPopup)null, grayedOut); 
/* 2901 */       if (!Options.hideMenuNoTarget.value())
/* 2902 */         rootPopup.addButton(PlayerAction.NO_TARGET, (WurmPopup)null, grayedOut); 
/* 2903 */       if (!Options.hideMenuSpamMode.value()) {
/* 2904 */         rootPopup.addButton(PlayerAction.SPAM_MODE, (WurmPopup)null, grayedOut);
/*      */       }
/*      */     } 
/* 2907 */     if (actionList != null)
/*      */     {
/*      */       
/* 2910 */       for (Iterator<PlayerAction> it = actionList.iterator(); it.hasNext(); ) {
/*      */         
/* 2912 */         PlayerAction action = it.next();
/*      */         
/* 2914 */         WurmPopup subMenu = null;
/* 2915 */         if (action.getId() < 0) {
/* 2916 */           subMenu = buildSubMenu(oldPopups, action.getName(), it, -action.getId(), grayedOut);
/*      */         }
/* 2918 */         rootPopup.addButton(action, subMenu, grayedOut);
/*      */       } 
/*      */     }
/*      */     
/* 2922 */     if (!this.noDefaultOptions && !Options.hideMenuStop.value() && !progressDone()) {
/* 2923 */       rootPopup.addButton(PlayerAction.STOP, (WurmPopup)null, grayedOut);
/*      */     }
/* 2925 */     if (grayedOut) {
/*      */       
/* 2927 */       rootPopup.addSeparator();
/* 2928 */       rootPopup.addTimer(helpTopic);
/*      */     }
/* 2930 */     else if (!this.noDefaultOptions) {
/*      */       
/* 2932 */       rootPopup.addSeparator();
/* 2933 */       rootPopup.addHelpButton("Find on Wurmpedia", helpTopic);
/*      */     } 
/* 2935 */     if (this.addCopyTicket && this.canSeeMgmt) {
/*      */       
/* 2937 */       rootPopup.addSeparator();
/* 2938 */       rootPopup.getClass(); rootPopup.addButton(new WurmPopup.WPopupLiveButton(rootPopup, "Copy Ticket", null)
/*      */           {
/*      */ 
/*      */             
/*      */             protected void handleLeftClick()
/*      */             {
/* 2944 */               HeadsUpDisplay.this.chatManager.copyTicket();
/*      */             }
/*      */           });
/*      */     } 
/*      */     
/* 2949 */     if (this.line != null && this.canSeeMgmt) {
/*      */       
/* 2951 */       boolean foundNone = true;
/* 2952 */       Pattern urlPattern = Pattern.compile("(https?://[^/ ]+)[^ ]*");
/* 2953 */       Matcher urlMatcher = urlPattern.matcher(this.line);
/* 2954 */       while (urlMatcher.find()) {
/*      */         
/* 2956 */         if (foundNone) {
/*      */           
/* 2958 */           rootPopup.addSeparator();
/* 2959 */           foundNone = false;
/*      */         } 
/* 2961 */         final String url = urlMatcher.group();
/* 2962 */         String trimmedUrl = urlMatcher.group(1);
/* 2963 */         if (trimmedUrl.length() < url.length())
/*      */         {
/* 2965 */           trimmedUrl = trimmedUrl + "...";
/*      */         }
/*      */         
/* 2968 */         rootPopup.getClass(); rootPopup.addButton(new WurmPopup.WPopupLiveButton(rootPopup, "Copy " + trimmedUrl, null)
/*      */             {
/*      */               
/*      */               protected void handleLeftClick()
/*      */               {
/* 2973 */                 Computer.setClipboardContents(url);
/*      */               }
/*      */             });
/*      */         
/* 2977 */         rootPopup.getClass(); rootPopup.addButton(new WurmPopup.WPopupLiveButton(rootPopup, "Open in browser: " + trimmedUrl, null)
/*      */             {
/*      */               
/*      */               protected void handleLeftClick()
/*      */               {
/* 2982 */                 Computer.openURL(url);
/*      */               }
/*      */             });
/*      */       } 
/*      */     } 
/*      */     
/* 2988 */     mouseMoved(this.lastXMouse, this.lastYMouse);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private WurmPopup buildSubMenu(Map<String, WurmPopup> oldPopups, String preString, Iterator<PlayerAction> it, int count, boolean grayedOut) {
/* 2994 */     WurmPopup popup = new WurmPopup(preString);
/*      */ 
/*      */ 
/*      */     
/* 2998 */     WurmPopup oldPopup = oldPopups.get(popup.id);
/* 2999 */     if (oldPopup != null) {
/*      */       
/* 3001 */       showPopupComponent(popup);
/* 3002 */       popup.x = oldPopup.x;
/* 3003 */       popup.y = oldPopup.y;
/*      */     } 
/*      */ 
/*      */     
/* 3007 */     for (int i = 0; i < count; i++) {
/*      */       
/* 3009 */       PlayerAction action = it.hasNext() ? it.next() : null;
/* 3010 */       if (action != null) {
/*      */ 
/*      */         
/* 3013 */         WurmPopup subMenu = null;
/* 3014 */         if (action.getId() < 0) {
/* 3015 */           subMenu = buildSubMenu(oldPopups, preString + "->" + action.getName(), it, -action.getId(), grayedOut);
/*      */         }
/* 3017 */         popup.addButton(action, subMenu, grayedOut);
/*      */       } 
/*      */     } 
/* 3020 */     popup.updateWithKeybinds();
/* 3021 */     popup.recalculateWidth();
/* 3022 */     return popup;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void clearAllPopups() {
/* 3028 */     if (this.lastHoveredComponent instanceof WurmPopup || this.lastHoveredComponent instanceof WurmPopup.WPopupAbstractButton) {
/*      */       
/* 3030 */       this.lastHoveredComponent.mouseExited();
/* 3031 */       this.lastHoveredComponent = null;
/*      */     } 
/*      */     
/* 3034 */     for (WurmComponent comp : this.popups)
/* 3035 */       removeComponent(comp); 
/* 3036 */     for (WurmComponent comp : this.dropdownPopups) {
/* 3037 */       removeComponent(comp);
/*      */     }
/*      */     
/* 3040 */     this.popupRequestId = (byte)(this.popupRequestId + 1);
/*      */     
/* 3042 */     this.popups.clear();
/* 3043 */     this.dropdownPopups.clear();
/*      */   }
/*      */ 
/*      */   
/*      */   void showPopupComponent(WurmPopup popupComponent) {
/* 3048 */     addComponent(popupComponent);
/* 3049 */     this.popups.add(popupComponent);
/*      */   }
/*      */ 
/*      */   
/*      */   public void removePopup(WurmPopup popupComponent) {
/* 3054 */     removeComponent(popupComponent);
/* 3055 */     this.popups.remove(popupComponent);
/*      */   }
/*      */ 
/*      */   
/*      */   void showDropdownPopupComponent(WurmDropdownPopup popupComponent) {
/* 3060 */     addComponent(popupComponent);
/* 3061 */     this.dropdownPopups.add(popupComponent);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   void showNewPopupSubmenu(WurmPopup popup, WurmPopup submenu) {
/* 3070 */     int idx = this.popups.indexOf(popup);
/* 3071 */     if (idx != -1)
/*      */     {
/* 3073 */       for (int i = this.popups.size() - 1; i > idx; i--)
/*      */       {
/* 3075 */         removeComponent(this.popups.remove(i));
/*      */       }
/*      */     }
/*      */     
/* 3079 */     if (submenu != null)
/*      */     {
/* 3081 */       showPopupComponent(submenu);
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public void showHelpFor(String requestString) {
/* 3087 */     System.out.println(requestString);
/* 3088 */     Computer.openURL("https://www.wurmpedia.com/index.php?search=" + requestString);
/*      */   }
/*      */ 
/*      */   
/*      */   public void setToggle(int toggle, int value) {
/* 3093 */     this.stateButtons[toggle].setState(value);
/* 3094 */     this.quickBar.setState(toggle, value);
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
/*      */   public void sendAction(PlayerAction action, long[] targetIds) {
/* 3107 */     long limitedTargetIds[], sourceItemId = getSourceItemId();
/*      */     
/* 3109 */     if (!action.isAtomic() && targetIds.length > this.mindLogicCalculator.getMaxNumberOfActions()) {
/*      */       
/* 3111 */       limitedTargetIds = new long[this.mindLogicCalculator.getMaxNumberOfActions()];
/* 3112 */       System.arraycopy(targetIds, 0, limitedTargetIds, 0, limitedTargetIds.length);
/*      */     }
/*      */     else {
/*      */       
/* 3116 */       limitedTargetIds = targetIds;
/*      */     } 
/*      */     
/* 3119 */     this.world.getServerConnection().sendAction(sourceItemId, limitedTargetIds, action);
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
/*      */   public void sendAction(PlayerAction action, long targetId) {
/* 3132 */     long[] targetIds = { targetId };
/*      */     
/* 3134 */     sendAction(action, targetIds);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void sendPopupAction(PlayerAction action) {
/* 3145 */     long[] targetIds = this.popupTargets;
/* 3146 */     sendAction(action, targetIds);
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
/*      */   public void sendDefaultAction(long targetid) {
/* 3158 */     sendAction(PlayerAction.DEFAULT_ACTION, targetid);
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
/*      */   public void sendCombatAction(short command) {
/* 3170 */     sendAction(new PlayerAction("", command, 65535), -1L);
/*      */   }
/*      */ 
/*      */   
/*      */   public void setToolbeltQl(int ql) {
/* 3175 */     this.toolbeltComponent.setQl(ql);
/*      */   }
/*      */ 
/*      */   
/*      */   public void setCompassQl(int ql) {
/* 3180 */     this.compassComponent.setQl(ql);
/*      */   }
/*      */ 
/*      */   
/*      */   public void showFightWindow(boolean show) {
/* 3185 */     if (show) {
/*      */ 
/*      */       
/* 3188 */       this.components.remove(this.fightWindow);
/* 3189 */       addComponent(this.fightWindow);
/*      */     } 
/*      */ 
/*      */     
/* 3193 */     if (!this.fightWindow.getFighting() && show)
/*      */     {
/* 3195 */       if (Options.freeLookModeDisableOnCombat.value())
/*      */       {
/* 3197 */         this.world.getClient().getEventHandler().disableFreeLookMode();
/*      */       }
/*      */     }
/*      */     
/* 3201 */     this.fightWindow.toggleFighting(show);
/*      */   }
/*      */ 
/*      */   
/*      */   public void showBml(String bml) {
/* 3206 */     BmlWindowComponent bmlWindow = new BmlWindowComponent("Bml test", bml, new BmlWindowListener()
/*      */         {
/*      */           
/*      */           public void cancel(BmlWindowComponent window)
/*      */           {
/* 3211 */             HeadsUpDisplay.this.removeDynamicComponent(window);
/*      */           }
/*      */ 
/*      */ 
/*      */           
/*      */           public void submit(BmlWindowComponent window, String buttonName) {
/* 3217 */             HeadsUpDisplay.this.removeDynamicComponent(window);
/*      */           }
/*      */         });
/* 3220 */     bmlWindow.setInitialSize(400, 300, true);
/*      */ 
/*      */ 
/*      */     
/* 3224 */     bmlWindow.resizable = true;
/* 3225 */     addDynamicComponent(bmlWindow);
/* 3226 */     if (!this.visible) {
/* 3227 */       toggleGui();
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void showBml(short id, String title, int w, int h, float x, float y, boolean closeable, boolean resizeable, float r, float g, float b, String bml) {
/* 3235 */     if (w <= 0)
/* 3236 */       w = 400; 
/* 3237 */     if (w > WurmComponent.SCREEN_WIDTH)
/* 3238 */       w = WurmComponent.SCREEN_WIDTH; 
/* 3239 */     if (h <= 0)
/* 3240 */       h = 300; 
/* 3241 */     if (h > WurmComponent.SCREEN_HEIGHT)
/* 3242 */       h = WurmComponent.SCREEN_HEIGHT; 
/* 3243 */     BmlWindowComponent bmlWindow = new BmlWindowComponent(title, bml, new BmlWindowListener()
/*      */         {
/*      */           
/*      */           public void cancel(BmlWindowComponent window)
/*      */           {
/* 3248 */             HeadsUpDisplay.this.world.getServerConnection().sendBmlResponse(window.buildOutMap(), "");
/* 3249 */             HeadsUpDisplay.this.removeDynamicComponent(window);
/*      */           }
/*      */ 
/*      */ 
/*      */           
/*      */           public void submit(BmlWindowComponent window, String buttonName) {
/* 3255 */             HeadsUpDisplay.this.world.getServerConnection().sendBmlResponse(window.buildOutMap(), buttonName);
/* 3256 */             HeadsUpDisplay.this.removeDynamicComponent(window);
/*      */           }
/*      */         });
/* 3259 */     bmlWindow.setId(id);
/* 3260 */     bmlWindow.closeable = closeable;
/* 3261 */     bmlWindow.resizable = resizeable;
/* 3262 */     bmlWindow.setInitialSize(w, h, true, true, x, y);
/* 3263 */     bmlWindow.setColor(r, g, b);
/* 3264 */     addDynamicComponent(bmlWindow);
/* 3265 */     if (!this.visible) {
/* 3266 */       toggleGui();
/*      */     }
/*      */   }
/*      */   
/*      */   public void ircsay(String message) {
/* 3271 */     this.chatManager.ircsay(message);
/*      */   }
/*      */ 
/*      */   
/*      */   public void toggleGui() {
/* 3276 */     this.visible = !this.visible;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setVisible(boolean visible) {
/* 3281 */     this.visible = visible;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void toggleStateButton(int index) {
/* 3292 */     if (index == 0 || index == 1 || index == 2)
/*      */     {
/* 3294 */       this.world.getServerConnection().sendToggleSwitchD(index, (this.stateButtons[index]).enabled ? 0 : 1);
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public OnScreenMessageViewer getOnscreenMessageViewer() {
/* 3300 */     return this.onScreenMessageViewer;
/*      */   }
/*      */ 
/*      */   
/*      */   TradeWindow getTradeWindow() {
/* 3305 */     return this.tradeWindow;
/*      */   }
/*      */ 
/*      */   
/*      */   public ToolBelt getToolBelt() {
/* 3310 */     return this.toolbeltComponent.getToolBelt();
/*      */   }
/*      */ 
/*      */   
/*      */   public SkillTracker getSkillTracker() {
/* 3315 */     return this.skillTracker;
/*      */   }
/*      */ 
/*      */   
/*      */   public InventoryWindow getInventoryWindow() {
/* 3320 */     return this.inventoryWindow;
/*      */   }
/*      */ 
/*      */   
/*      */   public EquipmentWindow getEquipmentWindow() {
/* 3325 */     return this.equipmentWindow;
/*      */   }
/*      */ 
/*      */   
/*      */   public PlayerStateButtons getPlayerStateButtons() {
/* 3330 */     return this.quickBar;
/*      */   }
/*      */ 
/*      */   
/*      */   public PaperDollInventory getPaperDollInventory() {
/* 3335 */     return this.paperdollInventory;
/*      */   }
/*      */ 
/*      */   
/*      */   public HealthBar getHealthBar() {
/* 3340 */     return this.healthBar;
/*      */   }
/*      */ 
/*      */   
/*      */   public WorldMap getWorldMap() {
/* 3345 */     return this.worldMap;
/*      */   }
/*      */ 
/*      */   
/*      */   public CreationWindow getCreationWindow() {
/* 3350 */     return this.creationWindow;
/*      */   }
/*      */ 
/*      */   
/*      */   public CreationListWindow getCreationListWindow() {
/* 3355 */     return this.creationListWindow;
/*      */   }
/*      */ 
/*      */   
/*      */   public RecipeListWindow getRecipeListWindow() {
/* 3360 */     return this.recipeListWindow;
/*      */   }
/*      */ 
/*      */   
/*      */   public PlonkViewer getPlonkViewer() {
/* 3365 */     return this.plonkViewer;
/*      */   }
/*      */ 
/*      */   
/*      */   public StatusEffectComponent getStatusEffectComponent() {
/* 3370 */     return this.statusEffectComponent;
/*      */   }
/*      */ 
/*      */   
/*      */   public SelectBar getSelectBar() {
/* 3375 */     return this.selectBar;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setSelected(PickableUnit pickable) {
/* 3386 */     this.selectBar.setSelected(pickable);
/*      */   }
/*      */ 
/*      */   
/*      */   private void updatePositionManager() {
/* 3391 */     this.savePosManager.resize(this.width, this.height);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void consoleClosed() {}
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void consoleOutput(String s) {
/* 3403 */     if (this.consoleComponent != null && !FlexComponent.DEBUG_LAYOUT)
/*      */     {
/* 3405 */       this.consoleComponent.addLine(s, 1.0F, 1.0F, 1.0F);
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public InventoryMetaItem getSourceItem() {
/* 3414 */     return this.activeToolItem;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected long getSourceItemId() {
/* 3422 */     return (this.activeToolItem != null) ? this.activeToolItem.getId() : -1L;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setActiveTool(int index) {
/* 3427 */     InventoryMetaItem item = this.toolbeltComponent.getItemInSlot(index);
/*      */ 
/*      */ 
/*      */     
/* 3431 */     if (item != null && item.getChildren() != null && !item.getChildren().isEmpty() && 
/* 3432 */       !item.getBaseName().endsWith("t hand") && !MaterialUtilities.isLiquid(((InventoryMetaItem)item.getChildren().get(0)).getMaterialId()) && 
/* 3433 */       !ItemTypeUtilites.toolbeltIgnoreContents(item.getTypeBits())) {
/*      */       
/* 3435 */       setActiveToolItem(item.getChildren().get(0));
/*      */     }
/*      */     else {
/*      */       
/* 3439 */       setActiveToolItem(item);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void setActiveToolAt(int xMouse, int yMouse) {
/* 3445 */     if (!this.hasLocalPick) {
/*      */       return;
/*      */     }
/*      */ 
/*      */     
/* 3450 */     WurmComponent top = getTopComponentAt(xMouse, yMouse);
/* 3451 */     if (top == this.inventoryWindow) {
/*      */       
/* 3453 */       InventoryMetaItem item = this.inventoryWindow.getInventoryListComponent().getItemAt(xMouse, yMouse);
/* 3454 */       if (item == null) {
/*      */         return;
/*      */       }
/*      */ 
/*      */       
/* 3459 */       setActiveToolItem(item);
/*      */     }
/* 3461 */     else if (top == this.paperdollInventory) {
/*      */       
/* 3463 */       InventoryMetaItem item = this.paperdollInventory.getInventoryMetaItemAt(xMouse, yMouse);
/* 3464 */       if (item == null) {
/*      */         return;
/*      */       }
/*      */ 
/*      */       
/* 3469 */       setActiveToolItem(item);
/*      */     }
/* 3471 */     else if (top instanceof InventoryContainerWindow) {
/*      */       
/* 3473 */       InventoryContainerWindow.InventoryContainerItem item = ((InventoryContainerWindow)top).getItemAt(xMouse, yMouse);
/* 3474 */       if (item == null || item.getItem() == null) {
/*      */         return;
/*      */       }
/*      */       
/* 3478 */       setActiveToolItem(item.getItem());
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   void setActiveToolItem(InventoryMetaItem item) {
/* 3485 */     if (item != this.activeToolItem) {
/*      */       
/* 3487 */       InventoryMetaItem oldItem = this.activeToolItem;
/* 3488 */       this.activeToolItem = item;
/* 3489 */       this.equipmentWindow.setItem(item, oldItem);
/* 3490 */       this.inventoryWindow.setItem(item, oldItem);
/*      */       
/* 3492 */       for (Map.Entry<Long, InventoryContainerWindow> iter : this.inventoryContainerWindows.entrySet()) {
/*      */         
/* 3494 */         InventoryContainerWindow window = iter.getValue();
/* 3495 */         if (window != null)
/*      */         {
/* 3497 */           window.setItem(item, oldItem);
/*      */         }
/*      */       } 
/*      */ 
/*      */       
/* 3502 */       this.selectBar.sendActionRequest(true);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   void removeActiveToolItem(InventoryMetaItem item) {
/* 3508 */     if (item == this.activeToolItem) {
/*      */       
/* 3510 */       this.activeToolItem = null;
/* 3511 */       this.equipmentWindow.setItem((InventoryMetaItem)null, item);
/* 3512 */       this.inventoryWindow.setItem((InventoryMetaItem)null, item);
/*      */ 
/*      */       
/* 3515 */       getSelectBar().sendActionRequest(true);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public int getWidth() {
/* 3521 */     return this.width;
/*      */   }
/*      */ 
/*      */   
/*      */   public int getHeight() {
/* 3526 */     return this.height;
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
/*      */   public boolean findBml(short id) {
/* 3539 */     WurmComponent bmlWindow = this.dynamicComponents.get(Short.valueOf(id));
/* 3540 */     if (bmlWindow == null)
/*      */     {
/*      */       
/* 3543 */       return false;
/*      */     }
/*      */ 
/*      */     
/* 3547 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public BmlWindowComponent getBmlWindow(short id) {
/*      */     try {
/* 3554 */       return (BmlWindowComponent)this.dynamicComponents.get(Short.valueOf(id));
/*      */     }
/* 3556 */     catch (ClassCastException cce) {
/*      */       
/* 3558 */       return null;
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
/*      */   public void addNewAchievement(String name, byte type) {
/* 3574 */     if (this.world.getWorldRenderer().getEffectRenderer() != null && this.newAchievementEffect == null) {
/*      */       
/* 3576 */       this.newAchievementEffect = new NewAchievementEffect(this.world, this);
/* 3577 */       this.world.getWorldRenderer().getEffectRenderer().addEffect(this.newAchievementEffect);
/*      */     } 
/*      */     
/* 3580 */     if (this.newAchievementEffect != null)
/*      */     {
/* 3582 */       this.newAchievementEffect.addNewAchievement(name, type);
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public void addPlonk(short id) {
/* 3588 */     PlonkLibraryItem plonkLibItem = this.plonkLibraryWindow.getPlonkLibraryItem(id);
/*      */     
/* 3590 */     if (plonkLibItem != null) {
/*      */       
/* 3592 */       boolean showNow = plonkLibItem.getShowNow();
/* 3593 */       if (showNow) {
/*      */         
/* 3595 */         plonkLibItem.showPlonk();
/*      */       }
/*      */       else {
/*      */         
/* 3599 */         String title = plonkLibItem.getTitle();
/* 3600 */         String mapping = plonkLibItem.getMappings();
/* 3601 */         String buttonIcon = plonkLibItem.getButtonIcon();
/* 3602 */         int windowWidth = plonkLibItem.getWindowWidth();
/* 3603 */         int windowHeight = plonkLibItem.getWindowHeight();
/* 3604 */         this.notificationWindow.addPlonk(id, title, mapping, buttonIcon, windowWidth, windowHeight);
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void addAchievementToList(String name, String description, byte type, long timeAchieved, int counter) {
/* 3612 */     this.achievementWindow.addAchievementToList(name, description, type, timeAchieved, counter);
/*      */   }
/*      */ 
/*      */   
/*      */   public void updateAchievementToList(String name, int counter) {
/* 3617 */     this.achievementWindow.updateAchievementToList(name, counter);
/*      */   }
/*      */ 
/*      */   
/*      */   public void addJournalTier(byte tierId, String tierName, String tierHover, boolean completed) {
/* 3622 */     this.journalWindow.addBaseTier(tierId, tierName, tierHover, completed);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void addJournalAchievement(byte tierId, int achievementId, String achievementName, String achievementHover, boolean completed, byte completionPercent) {
/* 3628 */     this.journalWindow.addAchievement(tierId, achievementId, achievementName, achievementHover, completed, completionPercent);
/*      */   }
/*      */ 
/*      */   
/*      */   public void updateJournalTier(byte tierId, String tierHover, boolean completed) {
/* 3633 */     this.journalWindow.updateTier(tierId, tierHover, completed);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateJournalAchievement(int achievementId, String achievementName, String achievementHover, boolean completed, byte completionPercent) {
/* 3639 */     this.journalWindow.updateAchievement(achievementId, achievementName, achievementHover, completed, completionPercent);
/*      */   }
/*      */ 
/*      */   
/*      */   public void addJournalTutorial(byte parentId, byte tutorialId, String name) {
/* 3644 */     this.journalWindow.addTutorial(parentId, tutorialId, name);
/*      */   }
/*      */ 
/*      */   
/*      */   public World getWorld() {
/* 3649 */     return this.world;
/*      */   }
/*      */ 
/*      */   
/*      */   public void openFriends() {
/* 3654 */     this.chatManager.openFriends();
/*      */   }
/*      */ 
/*      */   
/*      */   public void toggleFloatFriends() {
/* 3659 */     this.chatManager.toggleFloatFriends();
/*      */   }
/*      */ 
/*      */   
/*      */   public void openSupportTab() {
/* 3664 */     this.chatManager.openSupportTab();
/*      */   }
/*      */ 
/*      */   
/*      */   public void toggleFloatSupport() {
/* 3669 */     this.chatManager.toggleFloatSupport();
/*      */   }
/*      */ 
/*      */   
/*      */   public void setEnabledOnPlayerStateButton(long windowId, boolean isOpen) {
/* 3674 */     if (getPaperDollInventory().isItemIdEquipedInSlot(windowId, (byte)23)) {
/*      */       
/* 3676 */       getPlayerStateButtons().setEnabledOnButton(PlayerStateButtons.StateButtonsProperties.QUIVER, isOpen);
/*      */     }
/* 3678 */     else if (getPaperDollInventory().isItemIdEquipedInSlot(windowId, (byte)20)) {
/*      */       
/* 3680 */       getPlayerStateButtons().setEnabledOnButton(PlayerStateButtons.StateButtonsProperties.BACKPACK, isOpen);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public LookingForVillageWindow getLookingForVillageWindow() {
/* 3686 */     return this.lookingForVillageWindow;
/*      */   }
/*      */ 
/*      */   
/*      */   public PermissionManagementWindow getPermissionManagementWindow() {
/* 3691 */     return this.permissionManagementWindow;
/*      */   }
/*      */ 
/*      */   
/*      */   public ShowDeedWindow getDeedWindow() {
/* 3696 */     return this.showDeedWindow;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean canSeeMgmt() {
/* 3701 */     return this.canSeeMgmt;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setCanSeeMgmt(boolean canSee) {
/* 3706 */     this.canSeeMgmt |= canSee;
/*      */   }
/*      */ 
/*      */   
/*      */   public void showCollidables(boolean showit) {
/* 3711 */     Options.SHOW_COLLISION_DATA = (Options.USE_DEV_DEBUG && showit);
/*      */   }
/*      */ 
/*      */   
/*      */   public void AddToCraftingKeybind() {
/* 3716 */     PickableUnit currentHoveredObject = this.world.getCurrentHoveredObject();
/*      */     
/* 3718 */     if (currentHoveredObject != null) {
/*      */       
/* 3720 */       this.world.sendHoveredAction(PlayerAction.ADD_TO_CRAFTING_WINDOW);
/*      */     }
/*      */     else {
/*      */       
/* 3724 */       int x = this.world.getClient().getXMouse();
/* 3725 */       int y = this.world.getClient().getYMouse();
/* 3726 */       WurmComponent topComponent = getTopComponentAt(x, y);
/*      */       
/* 3728 */       if (topComponent instanceof InventoryWindow) {
/*      */         
/* 3730 */         InventoryListComponent comp = ((InventoryWindow)topComponent).getInventoryListComponent();
/* 3731 */         DraggableComponent item = comp.getDraggableComponentAt(x, y);
/*      */         
/* 3733 */         if (item != null)
/*      */         {
/* 3735 */           getCreationWindow().itemDroppedKeyBind(item);
/*      */         }
/*      */       }
/* 3738 */       else if (topComponent instanceof InventoryContainerWindow) {
/*      */         
/* 3740 */         DraggableComponent item = ((InventoryContainerWindow)topComponent).getDraggableComponentAt(x, y);
/*      */         
/* 3742 */         if (item != null)
/*      */         {
/* 3744 */           getCreationWindow().itemDroppedKeyBind(item);
/*      */         }
/*      */       }
/* 3747 */       else if (topComponent instanceof PaperDollInventory) {
/*      */         
/* 3749 */         DraggableComponent item = ((PaperDollInventory)topComponent).getDraggableComponentAt(x, y);
/* 3750 */         if (item != null)
/*      */         {
/* 3752 */           getCreationWindow().itemDroppedKeyBind(item);
/*      */         }
/*      */       }
/* 3755 */       else if (topComponent instanceof ToolBeltComponent) {
/*      */         
/* 3757 */         InventoryMetaItem item = ((ToolBeltComponent)topComponent).getSlotItemAt(x, y);
/* 3758 */         if (item != null)
/*      */         {
/* 3760 */           getCreationWindow().itemDroppedKeyBindSingle(item);
/*      */         }
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public final List<WurmComponent> getComponents() {
/* 3768 */     return this.components;
/*      */   }
/*      */ 
/*      */   
/*      */   public final boolean isStarted() {
/* 3773 */     return this.started;
/*      */   }
/*      */ 
/*      */   
/*      */   public final DraggableComponent getDraggedItem() {
/* 3778 */     return this.draggedItem;
/*      */   }
/*      */ 
/*      */   
/*      */   public final void setPickDistance(float pickDistance) {
/* 3783 */     this.pickDistance = pickDistance;
/*      */   }
/*      */ 
/*      */   
/*      */   public final float getPickDistance() {
/* 3788 */     return this.pickDistance;
/*      */   }
/*      */ 
/*      */   
/*      */   public final boolean hasLocalPick() {
/* 3793 */     return this.hasLocalPick;
/*      */   }
/*      */ 
/*      */   
/*      */   public final PaperDollRenderer getPaperDollRendererCharacterWindow() {
/* 3798 */     return this.paperDollRendererCharacterWindow;
/*      */   }
/*      */ 
/*      */   
/*      */   public final PaperDollRenderer getPaperDollRendererFaceCustomization() {
/* 3803 */     return this.paperDollRendererFaceCustomization;
/*      */   }
/*      */ 
/*      */   
/*      */   public final PaperDollRenderer getPaperDollRendererInventory() {
/* 3808 */     return this.paperDollRendererInventory;
/*      */   }
/*      */ 
/*      */   
/*      */   public void closeBridgePlanWindow() {
/* 3813 */     removeDynamicComponent(this.bridgePlanWindow);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void openBridgePlanWindow(String planName, byte planDirection, byte planLength, byte planWidth, int startX, int startY, int startH, int endX, int endY, int endH, byte planMaterial, String planCustom) {
/* 3820 */     this.bridgePlanWindow.init(planName, planDirection, planLength, planWidth, startX, startY, startH, endX, endY, endH, planMaterial, planCustom);
/*      */     
/* 3822 */     addDynamicComponent(this.bridgePlanWindow);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void sendBuildingPlan(int startX, int startY, int startH, int endX, int endY, int endH, String bridgeName, byte planDirection, byte bridgeMaterial, String plan) {
/* 3829 */     this.world.getServerConnection().sendBuildingPlan(startX, startY, startH, endX, endY, endH, bridgeName, planDirection, bridgeMaterial, plan);
/*      */ 
/*      */     
/* 3832 */     closeBridgePlanWindow();
/*      */   }
/*      */ 
/*      */   
/*      */   public ValreiMap getValreiMap() {
/* 3837 */     return this.valreiMap;
/*      */   }
/*      */ 
/*      */   
/*      */   public void toggleValreiFightListWindow() {
/* 3842 */     this.valreiFightListWindow.setPage(0);
/* 3843 */     toggleComponent(this.valreiFightListWindow);
/*      */   }
/*      */ 
/*      */   
/*      */   public ValreiFightListWindow getValreiFightListWindow() {
/* 3848 */     return this.valreiFightListWindow;
/*      */   }
/*      */ 
/*      */   
/*      */   public void addOnscreenMessage(String message, float r, float g, float b, byte onScreenType) {
/* 3853 */     this.onScreenMessageViewer.addMessage(message, r, g, b, this.headerText, this.width, this.height, onScreenType);
/*      */   }
/*      */ 
/*      */   
/*      */   long getActiveToolItemId() {
/* 3858 */     return (this.activeToolItem != null) ? this.activeToolItem.getId() : 0L;
/*      */   }
/*      */ 
/*      */   
/*      */   public void addBlinkingWindow(short windowId, int times) {
/* 3863 */     this.blinkingWindowTimer.put(Short.valueOf(windowId), Integer.valueOf(times));
/*      */   }
/*      */ 
/*      */   
/*      */   public void processBlinkingWindows() {
/* 3868 */     if (this.blinkingWindowTimer.isEmpty()) {
/*      */       return;
/*      */     }
/* 3871 */     if (System.currentTimeMillis() - this.lastBlinkTime < 500L) {
/*      */       return;
/*      */     }
/* 3874 */     this.lastBlinkTime = System.currentTimeMillis();
/*      */     
/* 3876 */     ArrayList<Short> toRemove = new ArrayList<>(); Iterator<Short> iterator;
/* 3877 */     for (iterator = this.blinkingWindowTimer.keySet().iterator(); iterator.hasNext(); ) { short windowId = ((Short)iterator.next()).shortValue();
/*      */       
/* 3879 */       int timer = ((Integer)this.blinkingWindowTimer.get(Short.valueOf(windowId))).intValue();
/* 3880 */       setComponentVisible(windowId, (timer % 2 == 0));
/* 3881 */       if (timer <= 0) {
/* 3882 */         toRemove.add(Short.valueOf(windowId)); continue;
/*      */       } 
/* 3884 */       this.blinkingWindowTimer.put(Short.valueOf(windowId), Integer.valueOf(timer - 1)); }
/*      */ 
/*      */     
/* 3887 */     for (iterator = toRemove.iterator(); iterator.hasNext(); ) { short id = ((Short)iterator.next()).shortValue();
/* 3888 */       this.blinkingWindowTimer.remove(Short.valueOf(id)); }
/*      */   
/*      */   }
/*      */   
/*      */   public void setStreamerMode(boolean mode) {
/* 3893 */     this.chatManager.setStreamerMode(mode);
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isStreamerMode() {
/* 3898 */     return this.console.isStreamerMode();
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\HeadsUpDisplay.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */