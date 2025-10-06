/*     */ package com.wurmonline.client.settings;
/*     */ 
/*     */ import com.wurmonline.client.game.SkillLogicSet;
/*     */ import com.wurmonline.client.launcherfx.WurmMain;
/*     */ import com.wurmonline.client.launcherfx.WurmSettingsFX;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.startup.DesEncrypter;
/*     */ import com.wurmonline.client.util.Computer;
/*     */ import java.io.BufferedReader;
/*     */ import java.io.File;
/*     */ import java.io.FileInputStream;
/*     */ import java.io.FileReader;
/*     */ import java.io.IOException;
/*     */ import java.text.DecimalFormat;
/*     */ import java.text.SimpleDateFormat;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
/*     */ import java.util.List;
/*     */ import java.util.Properties;
/*     */ import java.util.StringTokenizer;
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
/*     */ public final class Profile
/*     */ {
/*     */   private static final String AUTORUN_NAME = "autorun.txt";
/*     */   private static final String CONFIG_NAME = "config.txt";
/*     */   private static final String FILTER_NAME = "words.dat";
/*     */   public static final String KEYBINDS_NAME = "keybindings.txt";
/*     */   private static final String PASSWORD_NAME = "password.txt";
/*     */   private static final String SETTINGS_NAME = "gamesettings.txt";
/*     */   private static final String STATS_NAME = "stats.txt";
/*  40 */   private static final String PLAYER_DATA_NAME = WurmMain.USES_TEST_SERVER ? "playerdata_test.txt" : "playerdata.txt";
/*     */   
/*     */   private static final String WINDOWS_NAME = "windows_%dx%d.txt";
/*     */   
/*     */   private static final String WINDOWS_NAME_LEGACY = "window_positions.txt";
/*     */   
/*     */   private static final String SCREENSHOT_FORMAT = "wurm.%s.%s";
/*     */   
/*     */   private static final String DUMP_SKILL_FORMAT = "skills.%s.txt";
/*     */   
/*     */   private static final String DUMP_DEBUG_FORMAT = "debug.%s.txt";
/*     */   
/*     */   private static final String PLAYERS_DIR = "players";
/*     */   
/*     */   private static final String CONFIGS_DIR = "configs";
/*     */   
/*     */   private static final String LOGS_DIR = "logs";
/*     */   
/*     */   private static final String SCREENSHOTS_DIR = "screenshots";
/*     */   private static final String DUMPS_DIR = "dumps";
/*     */   private static final String LOGS_DIR_TEST = "test_logs";
/*     */   private static final String SCREENSHOTS_DIR_TEST = "test_screenshots";
/*     */   private static final String DUMPS_DIR_TEST = "test_dumps";
/*     */   private static final String DEFAULT_CONFIG = "default";
/*     */   private static final String DEFAULT_AUTORUN = "defaults/autorun.txt";
/*     */   private static final String DEFAULT_KEYBINDS = "defaults/keybindings.txt";
/*     */   private static final String DEFAULT_FILTER = "defaults/badwords.dat";
/*     */   private File wurmDir;
/*     */   private File playerListDir;
/*     */   private File configListDir;
/*     */   private String playerName;
/*     */   private String configName;
/*  72 */   private static DesEncrypter encrypter = new DesEncrypter();
/*     */ 
/*     */   
/*     */   private static final String PASSWORD_KEY = "thisisnotsecurebutpeopleaskedforit";
/*     */ 
/*     */   
/*     */   SkillLogicSet skillSet;
/*     */   
/*     */   SavePosManager savePosManager;
/*     */   
/*     */   private boolean initialized = false;
/*     */   
/*  84 */   public static final Properties properties = new Properties();
/*     */   
/*  86 */   public static final Properties statistics = new Properties();
/*     */   
/*  88 */   public static final Properties playerData = new Properties();
/*     */   
/*  90 */   private static final Properties passwordProperties = new Properties();
/*     */   
/*     */   private boolean gameStarted = false;
/*     */   
/*     */   private boolean gameStopped = false;
/*     */   
/*  96 */   private static final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyyMMdd.HHmm");
/*  97 */   protected static final DecimalFormat screenshotIdFormater = new DecimalFormat("0000000000");
/*     */   
/*  99 */   private static final Profile instance = new Profile();
/*     */ 
/*     */   
/*     */   public static Profile getProfile() {
/* 103 */     if (!instance.initialized)
/* 104 */       instance.init(); 
/* 105 */     return instance;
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
/*     */   private void init() {
/* 117 */     this.wurmDir = new File("PlayerFiles");
/* 118 */     this.playerListDir = new File(this.wurmDir, "players");
/* 119 */     this.configListDir = new File(this.wurmDir, "configs");
/*     */     
/* 121 */     checkProfileVersion();
/*     */     
/* 123 */     Computer.ensureDirectoryExists(this.playerListDir, true);
/* 124 */     Computer.ensureDirectoryExists(this.configListDir, true);
/*     */     
/* 126 */     String savedPlayer = GlobalData.getWurmPlayer();
/* 127 */     if (savedPlayer != null) {
/*     */       
/* 129 */       loadPlayer(savedPlayer);
/*     */     }
/*     */     else {
/*     */       
/* 133 */       loadConfig("default");
/*     */     } 
/*     */     
/* 136 */     this.initialized = true;
/*     */   }
/*     */ 
/*     */   
/*     */   public File getPlayerDir() {
/* 141 */     return getPlayerDir(this.playerName);
/*     */   }
/*     */ 
/*     */   
/*     */   private File getPlayerDir(String player) {
/* 146 */     return new File(this.playerListDir, player);
/*     */   }
/*     */ 
/*     */   
/*     */   public File getConfigDir() {
/* 151 */     return getConfigDir(this.configName);
/*     */   }
/*     */ 
/*     */   
/*     */   private File getConfigDir(String config) {
/* 156 */     return new File(this.configListDir, config);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String[] getPlayerList() {
/* 166 */     List<String> players = new ArrayList<>();
/* 167 */     File[] candidates = this.playerListDir.listFiles();
/* 168 */     for (File candidate : candidates) {
/*     */       
/* 170 */       if (candidate.isDirectory())
/* 171 */         players.add(candidate.getName()); 
/*     */     } 
/* 173 */     players.sort((s1, s2) -> s1.compareToIgnoreCase(s2));
/* 174 */     return players.<String>toArray(new String[0]);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String[] getConfigList() {
/* 184 */     List<String> configs = new ArrayList<>();
/* 185 */     File[] candidates = this.configListDir.listFiles();
/* 186 */     for (File candidate : candidates) {
/*     */       
/* 188 */       if (candidate.isDirectory())
/* 189 */         configs.add(candidate.getName()); 
/*     */     } 
/* 191 */     configs.sort((s1, s2) -> s1.compareToIgnoreCase(s2));
/* 192 */     return configs.<String>toArray(new String[0]);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getPlayer() {
/* 200 */     return this.playerName;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getConfig() {
/* 208 */     return this.configName;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getPassword() {
/* 216 */     if (this.playerName == null) {
/*     */       
/* 218 */       System.out.println("No user player active, not loading password.");
/* 219 */       return "";
/*     */     } 
/* 221 */     loadPassword();
/* 222 */     String enc_pass = passwordProperties.getProperty("player_password");
/* 223 */     return (enc_pass == null) ? "" : encrypter.decrypt(enc_pass, "thisisnotsecurebutpeopleaskedforit");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPassword(String newPassword) {
/* 232 */     String enc_pass = (newPassword == null) ? "" : encrypter.encrypt(newPassword, "thisisnotsecurebutpeopleaskedforit");
/* 233 */     passwordProperties.setProperty("player_password", enc_pass);
/* 234 */     savePassword();
/*     */   }
/*     */ 
/*     */   
/*     */   public void createPlayer(String name) {
/* 239 */     File newDir = getPlayerDir(name);
/* 240 */     Computer.ensureDirectoryExists(newDir, false);
/*     */   }
/*     */ 
/*     */   
/*     */   public void createConfig(String name) {
/* 245 */     File newDir = getConfigDir(name);
/* 246 */     Computer.ensureDirectoryExists(newDir, false);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void loadPlayer(String player) {
/* 257 */     if (player == null)
/* 258 */       throw new NullPointerException(); 
/* 259 */     if (player.equals(this.playerName))
/*     */       return; 
/* 261 */     this.playerName = player;
/* 262 */     System.out.println("Loading character " + this.playerName);
/*     */     
/* 264 */     File f_playerDir = getPlayerDir();
/* 265 */     if (!f_playerDir.isDirectory()) {
/*     */ 
/*     */       
/* 268 */       System.out.println("Could not find character '" + this.playerName + "', creating it.");
/* 269 */       createPlayer(this.playerName);
/*     */     } 
/*     */ 
/*     */     
/* 273 */     String conf = "default";
/* 274 */     BufferedReader br = null;
/*     */     
/*     */     try {
/* 277 */       File f_configFile = new File(f_playerDir, "config.txt");
/* 278 */       if (f_configFile.exists())
/*     */       {
/* 280 */         br = new BufferedReader(new FileReader(f_configFile));
/* 281 */         String text = br.readLine();
/* 282 */         br.close();
/* 283 */         conf = (text == null) ? "default" : text.trim();
/*     */       }
/*     */     
/* 286 */     } catch (IOException e) {
/*     */       
/* 288 */       System.out.println("Error reading player config.");
/* 289 */       e.printStackTrace();
/*     */     }
/*     */     finally {
/*     */       
/* 293 */       if (br != null)
/*     */         
/*     */         try {
/* 296 */           br.close();
/*     */         }
/* 298 */         catch (IOException e) {
/*     */           
/* 300 */           e.printStackTrace();
/*     */         }  
/*     */     } 
/* 303 */     loadConfig(conf);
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
/*     */   public void loadConfig(String config) {
/* 316 */     if (config == null)
/* 317 */       throw new NullPointerException(); 
/* 318 */     if (config.equals(this.configName))
/*     */       return; 
/* 320 */     this.configName = config;
/* 321 */     System.out.println("Loading config " + this.configName);
/*     */ 
/*     */     
/* 324 */     File f_configDir = getConfigDir();
/* 325 */     if (!f_configDir.isDirectory()) {
/*     */       
/* 327 */       System.out.println("Could not find config '" + this.configName + "', creating it.");
/* 328 */       createConfig(this.configName);
/*     */     } 
/*     */     
/* 331 */     loadSettings();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void associateConfig() {
/* 339 */     File f_config = new File(getPlayerDir(), "config.txt");
/* 340 */     Computer.writeOneLiner(f_config, getConfig());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void storeConfig() {
/* 348 */     saveSettings(false);
/*     */   }
/*     */ 
/*     */   
/*     */   private void loadPassword() {
/* 353 */     File passFile = new File(getPlayerDir(), "password.txt");
/* 354 */     if (passFile.exists())
/*     */     {
/* 356 */       Computer.loadPropertiesGeneric(passFile, passwordProperties);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   private void savePassword() {
/* 362 */     Computer.savePropertiesGeneric(new File(getPlayerDir(), "password.txt"), passwordProperties, "Wurm Unlimited client saved password");
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void loadSettings() {
/* 368 */     File fileKeybinds, fileSettings = new File(getConfigDir(), "gamesettings.txt");
/* 369 */     if (fileSettings.exists())
/*     */     {
/* 371 */       Computer.loadPropertiesGeneric(fileSettings, properties);
/*     */     }
/* 373 */     Options.touchAllOptions();
/*     */ 
/*     */     
/* 376 */     if (Options.keybindingsSource.value() == 0 || this.playerName == null) {
/*     */       
/* 378 */       fileKeybinds = new File(getConfigDir(), "keybindings.txt");
/*     */     }
/*     */     else {
/*     */       
/* 382 */       fileKeybinds = new File(getPlayerDir(), "keybindings.txt");
/*     */     } 
/*     */ 
/*     */     
/* 386 */     if (!fileKeybinds.isFile())
/*     */     {
/* 388 */       Computer.copyInternalFile("defaults/keybindings.txt", fileKeybinds);
/*     */     }
/*     */     
/* 391 */     if (fileKeybinds.exists())
/*     */     {
/*     */ 
/*     */       
/* 395 */       WurmSettingsFX.loadAllKeybinds(fileKeybinds);
/*     */     }
/*     */     
/* 398 */     Options.checkOptionsVersion();
/*     */   }
/*     */ 
/*     */   
/*     */   private void saveSettings(boolean isShutingDown) {
/* 403 */     Options.saveAllOptions();
/* 404 */     Computer.savePropertiesGeneric(new File(getConfigDir(), "gamesettings.txt"), properties, "Wurm Unlimited client properties");
/*     */ 
/*     */     
/* 407 */     if (!isShutingDown) {
/*     */       File fileKeybinds;
/*     */       
/* 410 */       if (Options.keybindingsSource.value() == 0) {
/*     */         
/* 412 */         fileKeybinds = new File(getConfigDir(), "keybindings.txt");
/*     */       }
/*     */       else {
/*     */         
/* 416 */         fileKeybinds = new File(getPlayerDir(), "keybindings.txt");
/*     */       } 
/*     */       
/* 419 */       if (!fileKeybinds.isFile())
/*     */       {
/* 421 */         Computer.copyInternalFile("defaults/keybindings.txt", fileKeybinds);
/*     */       }
/*     */       
/* 424 */       if (fileKeybinds.exists())
/*     */       {
/*     */         
/* 427 */         WurmSettingsFX.saveAllKeybinds();
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void loadStatistics() {
/* 434 */     File statsFile = new File(getPlayerDir(), "stats.txt");
/*     */     
/* 436 */     if (statsFile.exists())
/*     */     {
/* 438 */       Computer.loadPropertiesGeneric(statsFile, statistics);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   private void saveStatistics() {
/* 444 */     Computer.savePropertiesGeneric(new File(getPlayerDir(), "stats.txt"), statistics, "Wurm Unlimited client saved statistics");
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void loadPlayerData() {
/* 450 */     File playerDataFile = new File(getPlayerDir(), PLAYER_DATA_NAME);
/* 451 */     if (playerDataFile.exists())
/*     */     {
/* 453 */       Computer.loadPropertiesGeneric(new File(getPlayerDir(), PLAYER_DATA_NAME), playerData);
/*     */     }
/* 455 */     PlayerData.loadData();
/*     */   }
/*     */ 
/*     */   
/*     */   private void savePlayerData() {
/* 460 */     PlayerData.saveData();
/* 461 */     Computer.savePropertiesGeneric(new File(getPlayerDir(), PLAYER_DATA_NAME), playerData, "Wurm Unlimited saved player data");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PlayerProfile launchProfile() {
/* 470 */     if (this.gameStarted) {
/*     */       
/* 472 */       System.out.println("ERROR: handleGameStart called more than once.");
/* 473 */       Thread.dumpStack();
/*     */     } 
/* 475 */     this.gameStarted = true;
/*     */     
/* 477 */     GlobalData.setWurmPlayer(this.playerName);
/*     */     
/* 479 */     loadPlayerData();
/* 480 */     loadStatistics();
/*     */     
/* 482 */     File consoleFile = new File(this.wurmDir, "console." + this.playerName + ".log");
/* 483 */     if (WurmMain.USES_TEST_SERVER) {
/* 484 */       return new PlayerProfile(getPlayerDir(), getConfigDir(), consoleFile, "test_logs", "test_screenshots", "test_dumps");
/*     */     }
/* 486 */     return new PlayerProfile(getPlayerDir(), getConfigDir(), consoleFile, "logs", "screenshots", "dumps");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void finalizeProfile() {
/* 494 */     if (this.gameStopped) {
/*     */       
/* 496 */       System.out.println("ERROR: handleGameQuit called more than once.");
/* 497 */       Thread.dumpStack();
/*     */     } 
/* 499 */     this.gameStopped = true;
/*     */     
/* 501 */     if (this.gameStarted)
/*     */     {
/* 503 */       savePlayerData();
/*     */     }
/* 505 */     saveSettings(true);
/* 506 */     if (this.gameStarted) {
/*     */       
/* 508 */       saveStatistics();
/* 509 */       if (Options.saveSkillsOnExit.value())
/*     */       {
/* 511 */         if (this.skillSet != null) {
/* 512 */           this.skillSet.dumpToFile();
/*     */         } else {
/* 514 */           System.out.println("There was no registered skillset, nothing to dump.");
/*     */         } 
/*     */       }
/* 517 */       if (this.savePosManager != null) {
/* 518 */         this.savePosManager.savePositions();
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public final class PlayerProfile
/*     */   {
/*     */     private final File playerDir;
/*     */     
/*     */     private final File configDir;
/*     */     
/*     */     private final File consoleFile;
/*     */     
/*     */     private final File logsDir;
/*     */     
/*     */     private final File screenshotsDir;
/*     */     
/*     */     private final File dumpsDir;
/*     */ 
/*     */     
/*     */     PlayerProfile(File playerDir, File configDir, File consoleFile, String logsName, String screenshotsName, String dumpsName) {
/* 540 */       this.playerDir = playerDir;
/* 541 */       this.configDir = configDir;
/* 542 */       this.consoleFile = consoleFile;
/*     */       
/* 544 */       this.logsDir = new File(playerDir, logsName);
/* 545 */       this.screenshotsDir = new File(playerDir, screenshotsName);
/* 546 */       this.dumpsDir = new File(playerDir, dumpsName);
/*     */     }
/*     */ 
/*     */     
/*     */     public void registerSavePosManager(SavePosManager man) {
/* 551 */       Profile.this.savePosManager = man;
/*     */     }
/*     */ 
/*     */     
/*     */     public void registerSkillSet(SkillLogicSet set) {
/* 556 */       Profile.this.skillSet = set;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public File getScriptFile(String name) {
/* 568 */       if (Options.execSource.value() == 0)
/* 569 */         return new File(this.configDir, name); 
/* 570 */       return new File(this.playerDir, name);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public File getWordFilterFile() {
/* 580 */       File f_filter = getScriptFile("words.dat");
/* 581 */       if (!f_filter.isFile())
/*     */       {
/* 583 */         Computer.copyInternalFile("defaults/badwords.dat", f_filter);
/*     */       }
/* 585 */       return f_filter;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public File getAutorunFile() {
/*     */       File f_autorun;
/* 596 */       if (Options.autorunSource.value() == 0) {
/*     */         
/* 598 */         f_autorun = new File(this.configDir, "autorun.txt");
/*     */       }
/*     */       else {
/*     */         
/* 602 */         f_autorun = new File(this.playerDir, "autorun.txt");
/*     */       } 
/* 604 */       if (!f_autorun.isFile())
/*     */       {
/* 606 */         Computer.copyInternalFile("defaults/autorun.txt", f_autorun);
/*     */       }
/* 608 */       return f_autorun;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public File getKeybindsFile() {
/*     */       File f_keybinds;
/* 619 */       if (Options.keybindingsSource.value() == 0) {
/*     */         
/* 621 */         f_keybinds = new File(this.configDir, "keybindings.txt");
/*     */       }
/*     */       else {
/*     */         
/* 625 */         f_keybinds = new File(this.playerDir, "keybindings.txt");
/*     */       } 
/*     */       
/* 628 */       if (!f_keybinds.isFile())
/*     */       {
/* 630 */         Computer.copyInternalFile("defaults/keybindings.txt", f_keybinds);
/*     */       }
/* 632 */       return f_keybinds;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public File getWindowPositionsFile(int width, int height) {
/* 642 */       String fName = Profile.formatWindowPositionsName(Integer.valueOf(width), Integer.valueOf(height));
/* 643 */       return new File(this.playerDir, fName);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public File getDebugDumpFile() {
/* 651 */       return getGenericFile(this.dumpsDir, "debug.%s.txt", new Object[0]);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public File getSkillDumpFile() {
/* 659 */       return getGenericFile(this.dumpsDir, "skills.%s.txt", new Object[0]);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public File getScreenshotFile() {
/* 667 */       String typeString = Options.getScreenshotFileFomat();
/* 668 */       return getGenericFile(this.screenshotsDir, "wurm.%s.%s", new Object[] { typeString });
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public File getScreenshotFileIncremental(long series, long id) {
/* 676 */       String typeString = Options.getScreenshotFileFomat();
/* 677 */       Computer.ensureDirectoryExists(this.screenshotsDir, false);
/* 678 */       File finalScreenDir = new File(this.screenshotsDir.getAbsolutePath() + File.separator + "wurm.timelapse." + series);
/* 679 */       Computer.ensureDirectoryExists(finalScreenDir, false);
/* 680 */       File candidate = new File(finalScreenDir, Profile.screenshotIdFormater.format(id) + "." + typeString);
/* 681 */       return candidate;
/*     */     }
/*     */ 
/*     */     
/*     */     public File getGenericFile(File f_dir, String format, Object... rest) {
/* 686 */       Computer.ensureDirectoryExists(f_dir, false);
/* 687 */       String timeString = Profile.getCurrentTimeString();
/*     */       
/* 689 */       Object[] paddedRest = new Object[rest.length + 1];
/* 690 */       System.arraycopy(rest, 0, paddedRest, 1, rest.length);
/*     */       
/* 692 */       paddedRest[0] = timeString;
/* 693 */       String fName = String.format(format, paddedRest);
/* 694 */       File candidate = new File(f_dir, fName);
/*     */       
/* 696 */       int i = 0;
/* 697 */       while (candidate.exists()) {
/*     */         
/* 699 */         paddedRest[0] = timeString + "_" + ++i;
/* 700 */         fName = String.format(format, paddedRest);
/* 701 */         candidate = new File(f_dir, fName);
/*     */       } 
/* 703 */       return candidate;
/*     */     }
/*     */ 
/*     */     
/*     */     public File getLogFile(String fName) {
/* 708 */       File f_logs = this.logsDir;
/* 709 */       Computer.ensureDirectoryExists(f_logs, false);
/*     */       
/* 711 */       return new File(f_logs, fName);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public File getConsoleLog() {
/* 721 */       return this.consoleFile;
/*     */     }
/*     */ 
/*     */     
/*     */     public void handleGameQuit() {
/* 726 */       Profile.this.finalizeProfile();
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void checkProfileVersion() {
/* 734 */     if (this.playerListDir.isDirectory() || this.configListDir.isDirectory()) {
/*     */       return;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 742 */     File settingsFile = new File(this.wurmDir, "gamesettings.txt");
/* 743 */     if (!settingsFile.isFile()) {
/*     */       
/* 745 */       String cleanName = Computer.filterUsername(settingsFile.toString());
/* 746 */       System.out.println("No game settings found, assuming new install: " + cleanName);
/*     */       
/*     */       return;
/*     */     } 
/* 750 */     System.out.println("Old profile format detected, starting conversion.");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 756 */     Computer.ensureDirectoryExists(this.playerListDir, true);
/* 757 */     Computer.ensureDirectoryExists(this.configListDir, true);
/*     */ 
/*     */     
/* 760 */     Properties props = new Properties();
/* 761 */     FileInputStream fis = null;
/*     */     
/*     */     try {
/* 764 */       fis = new FileInputStream(settingsFile);
/* 765 */       props.load(fis);
/*     */     }
/* 767 */     catch (IOException e) {
/*     */       
/* 769 */       e.printStackTrace();
/* 770 */       System.out.println("Error opening legacy settings file: " + settingsFile);
/* 771 */       System.out.println("Creating clean install, user can migrate manually.");
/*     */ 
/*     */       
/*     */       return;
/*     */     } finally {
/* 776 */       if (fis != null) {
/*     */         
/*     */         try {
/* 779 */           fis.close();
/*     */         }
/* 781 */         catch (IOException iOException) {}
/*     */       }
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 787 */     File f_configDir = new File(this.configListDir, "default");
/* 788 */     Computer.ensureDirectoryExists(f_configDir, true);
/*     */     
/* 790 */     Computer.copyFile(new File(this.wurmDir, "autorun.txt"), new File(f_configDir, "autorun.txt"));
/* 791 */     Computer.copyFile(new File(this.wurmDir, "gamesettings.txt"), new File(f_configDir, "gamesettings.txt"));
/* 792 */     Computer.copyFile(new File(this.wurmDir, "keybindings.txt"), new File(f_configDir, "keybindings.txt"));
/*     */ 
/*     */     
/* 795 */     String user = props.getProperty("player_username");
/* 796 */     if (user != null) {
/*     */       
/* 798 */       GlobalData.setWurmPlayer(user);
/* 799 */       createPlayer(user);
/* 800 */       File f_playerDir = getPlayerDir(user);
/*     */ 
/*     */       
/* 803 */       Computer.copyFile(new File(this.wurmDir, "password.txt"), new File(f_playerDir, "password.txt"));
/* 804 */       Computer.copyFile(new File(this.wurmDir, "stats.txt"), new File(f_playerDir, "stats.txt"));
/*     */ 
/*     */       
/* 807 */       String dimString = props.getProperty("screen_device");
/* 808 */       if (dimString != null) {
/*     */         
/* 810 */         StringTokenizer st = new StringTokenizer(dimString, ":");
/* 811 */         st.nextToken();
/* 812 */         Integer w = new Integer(st.nextToken());
/* 813 */         Integer h = new Integer(st.nextToken());
/* 814 */         Computer.copyFile(new File(this.wurmDir, "window_positions.txt"), new File(f_playerDir, 
/* 815 */               formatWindowPositionsName(w, h)));
/*     */       }
/*     */       else {
/*     */         
/* 819 */         System.out.println("Could not find resolution, ignoring window positions.");
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 825 */     System.out.println("Screenshots, logs and skill dumps will not be moved, as there is a new structure for those.");
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   static String formatWindowPositionsName(Integer w, Integer h) {
/* 831 */     return String.format("windows_%dx%d.txt", new Object[] { w, h });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static synchronized String getCurrentTimeString() {
/* 842 */     return dateFormat.format(new Date());
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\settings\Profile.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */