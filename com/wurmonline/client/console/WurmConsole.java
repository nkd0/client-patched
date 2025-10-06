/*      */ package com.wurmonline.client.console;
/*      */ 
/*      */ import com.wurmonline.client.ClientProperties;
/*      */ import com.wurmonline.client.GameCrashedException;
/*      */ import com.wurmonline.client.WurmClientBase;
/*      */ import com.wurmonline.client.debug.Debugs;
/*      */ import com.wurmonline.client.game.World;
/*      */ import com.wurmonline.client.launcherfx.WurmMain;
/*      */ import com.wurmonline.client.launcherfx.WurmSettingsFX;
/*      */ import com.wurmonline.client.options.Options;
/*      */ import com.wurmonline.client.renderer.Color;
/*      */ import com.wurmonline.client.renderer.GroundItemData;
/*      */ import com.wurmonline.client.renderer.ItemColorsXml;
/*      */ import com.wurmonline.client.renderer.backend.Queue;
/*      */ import com.wurmonline.client.renderer.cell.ArmorXmlParser;
/*      */ import com.wurmonline.client.renderer.cell.Cell;
/*      */ import com.wurmonline.client.renderer.cell.CellRenderable;
/*      */ import com.wurmonline.client.renderer.cell.GroundItemCellRenderable;
/*      */ import com.wurmonline.client.renderer.effects.CustomParticleEffect;
/*      */ import com.wurmonline.client.renderer.effects.CustomParticleEffectXml;
/*      */ import com.wurmonline.client.renderer.effects.Effect;
/*      */ import com.wurmonline.client.renderer.effects.FireEffect;
/*      */ import com.wurmonline.client.renderer.effects.FirePillarEffect;
/*      */ import com.wurmonline.client.renderer.light.LightSource;
/*      */ import com.wurmonline.client.renderer.model.ModelResourceLoader;
/*      */ import com.wurmonline.client.renderer.model.collada.importer.ColladaImporter;
/*      */ import com.wurmonline.client.renderer.terrain.TerrainLod;
/*      */ import com.wurmonline.client.renderer.terrain.TerrainTexture;
/*      */ import com.wurmonline.client.renderer.terrain.TilePropertiesXml;
/*      */ import com.wurmonline.client.renderer.terrain.weather.WeatherControls;
/*      */ import com.wurmonline.client.resources.textures.PlayerFaceTextureBuilder;
/*      */ import com.wurmonline.client.sound.FixedSoundSource;
/*      */ import com.wurmonline.client.sound.SoundEngine;
/*      */ import com.wurmonline.client.sound.SoundSource;
/*      */ import com.wurmonline.client.util.Computer;
/*      */ import com.wurmonline.common.CommonProperties;
/*      */ import com.wurmonline.math.Vector3f;
/*      */ import com.wurmonline.shared.constants.PlayerAction;
/*      */ import com.wurmonline.shared.util.IoUtilities;
/*      */ import com.wurmonline.shared.util.MulticolorLineSegment;
/*      */ import java.io.BufferedReader;
/*      */ import java.io.File;
/*      */ import java.io.FileInputStream;
/*      */ import java.io.FileNotFoundException;
/*      */ import java.io.IOException;
/*      */ import java.io.InputStreamReader;
/*      */ import java.io.PrintStream;
/*      */ import java.util.ArrayList;
/*      */ import java.util.HashMap;
/*      */ import java.util.List;
/*      */ import java.util.Locale;
/*      */ import java.util.Map;
/*      */ import java.util.Random;
/*      */ import org.lwjgl.input.Keyboard;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public final class WurmConsole
/*      */ {
/*      */   private static class ConsoleException
/*      */     extends RuntimeException
/*      */   {
/*      */     private static final long serialVersionUID = 6934020837956721807L;
/*      */     
/*      */     ConsoleException(String message) {
/*   67 */       super(message);
/*      */     }
/*      */   }
/*      */   
/*   71 */   private static final Map<String, String> legacyKeys = new HashMap<>();
/*      */   private static final int BUTTON_CODE_OFFSET = 4096;
/*      */   private static final int SHIFT_BIT = 65536;
/*      */   
/*      */   static {
/*   76 */     legacyKeys.put("BACK_SLASH", "BACKSLASH");
/*   77 */     legacyKeys.put("BACK_SPACE", "BACK");
/*   78 */     legacyKeys.put("CAPS_LOCK", "CAPITAL");
/*   79 */     legacyKeys.put("CLOSE_BRACKET", "RBRACKET");
/*   80 */     legacyKeys.put("ENTER", "RETURN");
/*   81 */     legacyKeys.put("OPEN_BRACKET", "LBRACKET");
/*   82 */     legacyKeys.put("PAGE_DOWN", "NEXT");
/*   83 */     legacyKeys.put("PAGE_UP", "PRIOR");
/*   84 */     legacyKeys.put("SCROLL_LOCK", "SCROLL");
/*   85 */     legacyKeys.put("SEPARATOR", "DECIMAL");
/*      */     
/*   87 */     legacyKeys.put("PLUS", "ADD");
/*   88 */     legacyKeys.put("BACK_QUOTE", "BACKSLASH");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static final int ALT_BIT = 131072;
/*      */ 
/*      */   
/*      */   private static final int CONTROL_BIT = 262144;
/*      */ 
/*      */   
/*      */   private final World world;
/*      */ 
/*      */   
/*  103 */   private final Map<Integer, KeyBinding> keyBinds = new HashMap<>();
/*      */   
/*  105 */   private final Map<Integer, Short> temporaryKeyBinds = new HashMap<>();
/*      */   
/*  107 */   private ArrayList<CustomParticleEffect> testEffectList = null;
/*      */ 
/*      */   
/*      */   private boolean streamerMode = false;
/*      */ 
/*      */   
/*      */   public WurmConsole(World aWorld) {
/*  114 */     this.world = aWorld;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  120 */     executeKeybinds();
/*      */     
/*  122 */     if (this.keyBinds.isEmpty()) {
/*      */       
/*  124 */       System.out.println("No keybinds found, reverting to default.");
/*      */       
/*  126 */       if (!WurmClientBase.getProfileManager().getKeybindsFile().delete())
/*      */       {
/*  128 */         throw GameCrashedException.forCrash("Unable to delete invalid keybinds file.");
/*      */       }
/*      */       
/*  131 */       executeKeybinds();
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void executeAutorun() {
/*  137 */     executeFile(WurmClientBase.getProfileManager().getAutorunFile());
/*      */   }
/*      */ 
/*      */   
/*      */   public void executeKeybinds() {
/*  142 */     this.keyBinds.clear();
/*  143 */     executeFile(WurmClientBase.getProfileManager().getKeybindsFile());
/*      */   }
/*      */ 
/*      */   
/*      */   public void executeFile(String filename) {
/*  148 */     executeFile(WurmClientBase.getProfileManager().getScriptFile(filename));
/*      */ 
/*      */     
/*  151 */     WurmSettingsFX.saveAllKeybinds();
/*  152 */     this.world.getHud().updateBinds(false);
/*      */   }
/*      */ 
/*      */   
/*      */   private void executeFile(File scriptFile) {
/*  157 */     String cleanFilename = Computer.filterUsername(scriptFile.toString());
/*      */     
/*  159 */     if (!scriptFile.exists()) {
/*      */       
/*  161 */       System.out.println("Not executing " + cleanFilename + " because it doesn't exist.");
/*      */     }
/*      */     else {
/*      */       
/*  165 */       System.out.println("Executing " + cleanFilename);
/*  166 */       BufferedReader br = null;
/*      */ 
/*      */       
/*      */       try {
/*  170 */         br = new BufferedReader(new InputStreamReader(new FileInputStream(scriptFile)));
/*  171 */         String line = "";
/*  172 */         while ((line = br.readLine()) != null)
/*      */         {
/*  174 */           handleInput(line, true);
/*      */         }
/*      */       }
/*  177 */       catch (IOException e) {
/*      */         
/*  179 */         System.out.println("Error executing " + cleanFilename + ": " + e.toString());
/*      */       }
/*      */       finally {
/*      */         
/*  183 */         IoUtilities.closeClosable(br);
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void showBml(String filename) {
/*  190 */     BufferedReader br = null;
/*      */     
/*      */     try {
/*  193 */       File bmlFile = WurmClientBase.getProfileManager().getScriptFile(filename);
/*  194 */       br = new BufferedReader(new InputStreamReader(new FileInputStream(bmlFile)));
/*  195 */       String bml = "";
/*  196 */       String line = "";
/*  197 */       while ((line = br.readLine()) != null)
/*      */       {
/*  199 */         bml = bml + line;
/*      */       }
/*  201 */       this.world.getHud().showBml(bml);
/*      */     }
/*  203 */     catch (Exception e) {
/*      */       
/*  205 */       System.out.println("Error executing file: " + e.toString());
/*      */     }
/*      */     finally {
/*      */       
/*  209 */       IoUtilities.closeClosable(br);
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
/*      */   public void handleInput(String input, boolean silent) {
/*  225 */     if (input.startsWith("//") || input.startsWith("#")) {
/*      */       return;
/*      */     }
/*      */ 
/*      */     
/*  230 */     String[] commands = input.split(";");
/*  231 */     int len = commands.length;
/*  232 */     if (len > 3) {
/*      */       
/*  234 */       len = 3;
/*  235 */       System.out.println("More than three commands per line is not supported.");
/*      */     } 
/*      */     
/*  238 */     for (int i = 0; i < len; i++) {
/*      */       
/*  240 */       String command = commands[i].trim();
/*      */ 
/*      */       
/*  243 */       if (command.length() != 0) {
/*      */         
/*      */         try {
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*  250 */           handleInput2(command, silent);
/*      */         }
/*  252 */         catch (ConsoleException e) {
/*      */           
/*  254 */           System.out.println(e.getMessage());
/*      */         }
/*  256 */         catch (Exception e) {
/*      */           
/*  258 */           System.out.println("Error parsing command <" + command + ">");
/*  259 */           e.printStackTrace();
/*      */         } 
/*      */       }
/*      */     } 
/*      */   }
/*      */   
/*      */   private void handleInput2(String input, boolean silent) {
/*  266 */     String[] data = input.split("\\s+");
/*      */     
/*  268 */     String cmd = data[0].toLowerCase();
/*      */     
/*  270 */     if (cmd.equals("bind")) {
/*      */       
/*  272 */       bind(data, silent);
/*      */     }
/*  274 */     else if (cmd.equals("cmd")) {
/*      */       
/*  276 */       System.out.println("Raw fight commands are no longer supported, use the keybinds instead.");
/*      */     }
/*  278 */     else if (cmd.equals("dump")) {
/*      */       
/*  280 */       dump(data);
/*      */     }
/*  282 */     else if (cmd.equals("exec")) {
/*      */       
/*  284 */       requireLength(data, 2, "Usage: exec <filename>");
/*  285 */       executeFile(data[1]);
/*      */     }
/*  287 */     else if (cmd.startsWith("fightmove")) {
/*      */       
/*  289 */       System.out.println("Raw fight commands are no longer supported, use the keybinds instead.");
/*      */     }
/*  291 */     else if (cmd.equals("irc")) {
/*      */       
/*  293 */       String nickname = this.world.getUsername();
/*  294 */       String serverName = "irc.rizon.net";
/*  295 */       int serverPort = 6667;
/*  296 */       String serverPassword = null;
/*      */       
/*  298 */       if (data.length > 1)
/*      */       {
/*  300 */         switch (data.length) {
/*      */           
/*      */           case 5:
/*  303 */             nickname = data[4];
/*      */           
/*      */           case 4:
/*  306 */             serverPassword = data[3];
/*      */           
/*      */           case 3:
/*  309 */             serverPort = Integer.parseInt(data[2]);
/*      */           
/*      */           case 2:
/*  312 */             serverName = data[1];
/*      */             break;
/*      */         } 
/*      */ 
/*      */ 
/*      */       
/*      */       }
/*  319 */       this.world.getHud().addIrcWindow(nickname, nickname, serverName, serverPort, serverPassword);
/*      */     }
/*  321 */     else if (cmd.equals("ircsay")) {
/*      */       
/*  323 */       requireLength(data, 2, "Usage: ircsay <text>");
/*  324 */       this.world.getHud().ircsay(join(data, 1));
/*      */     }
/*  326 */     else if (cmd.equals("quit")) {
/*      */       
/*  328 */       this.world.getHud().showQuitConfirmationWindow();
/*      */     }
/*  330 */     else if (cmd.equals("reallyquit")) {
/*      */       
/*  332 */       System.out.println("Quitting Wurm as requested by ReallyQuit console command.");
/*  333 */       WurmClientBase.performShutdown();
/*      */     }
/*  335 */     else if (cmd.equals("refresh")) {
/*      */       
/*  337 */       System.out.println("Performing the requested terrain refresh");
/*  338 */       this.world.setWantsRefresh(true);
/*      */     }
/*  340 */     else if (cmd.equals("resize")) {
/*      */       
/*  342 */       resizeWindow(data, silent);
/*      */     }
/*  344 */     else if (cmd.equals("say")) {
/*      */       
/*  346 */       requireLength(data, 2, "Usage: say <text>");
/*  347 */       this.world.getServerConnection().sendmessage5(":Local", join(data, 1));
/*      */     }
/*  349 */     else if (cmd.equals("screenshot")) {
/*      */       
/*  351 */       this.world.setScreenShotRequired(true, -1L, -1L);
/*      */     }
/*  353 */     else if (cmd.equals("sensitivity")) {
/*      */       
/*  355 */       requireLength(data, 2, "Usage: sensitivity <0-9>");
/*  356 */       this.world.getPlayer().setMouseSensitivity(Float.parseFloat(data[1]));
/*      */     }
/*  358 */     else if (cmd.equals("setoption")) {
/*      */       
/*  360 */       requireLength(data, 2, "Usage: setoption <name> [<value>]");
/*      */       
/*  362 */       if (data.length > 2)
/*      */       {
/*  364 */         Options.setOptionValue(data[1], data[2]);
/*      */       }
/*      */       else
/*      */       {
/*  368 */         Options.findOptionValue(data[1]);
/*      */       }
/*      */     
/*  371 */     } else if (cmd.equals("loadtoolbelt")) {
/*      */       
/*  373 */       requireLength(data, 2, "Usage: loadtoolbelt <0-9>");
/*  374 */       this.world.getHud().getToolBelt().loadArrangement(Integer.parseInt(data[1]));
/*      */     }
/*  376 */     else if (cmd.equals("nexttoolbelt")) {
/*      */       
/*  378 */       this.world.getHud().getToolBelt().nextArrangement();
/*      */     }
/*  380 */     else if (cmd.equals("prevtoolbelt")) {
/*      */       
/*  382 */       this.world.getHud().getToolBelt().prevArrangement();
/*      */     }
/*  384 */     else if (cmd.equals("savetoolbelt")) {
/*      */       
/*  386 */       requireLength(data, 2, "Usage: savetoolbelt <0-9>");
/*  387 */       this.world.getHud().getToolBelt().saveArrangement(Integer.parseInt(data[1]));
/*      */     }
/*  389 */     else if (cmd.equals("settoolbelt")) {
/*      */       
/*  391 */       requireLength(data, 3, "Usage: settoolbelt <id> <slot>");
/*  392 */       this.world.getHud().getToolBelt().setItem(Long.parseLong(data[1]), Integer.parseInt(data[2]) - 1);
/*      */     }
/*  394 */     else if (cmd.equals("switchlight")) {
/*      */       
/*  396 */       System.out.println("No alternate lighting exists.");
/*      */     }
/*  398 */     else if (cmd.equals("toggle")) {
/*      */       
/*  400 */       toggle(data);
/*      */     }
/*  402 */     else if (cmd.equals("timers")) {
/*      */       
/*  404 */       requireLength(data, 3, "Usage: timers <start|stop|pause> <id>");
/*      */       
/*  406 */       (this.world.getHud()).timerComponent.consoleCommand(data);
/*      */     }
/*  408 */     else if (cmd.equals("firepillar")) {
/*      */ 
/*      */       
/*  411 */       FirePillarEffect firePillarEffect = new FirePillarEffect(this.world, this.world.getPlayerPosX(), this.world.getPlayerPosY(), this.world.getPlayerPosH(), 0, 100, true);
/*  412 */       this.world.getWorldRenderer().getEffectRenderer().addEffect((Effect)firePillarEffect);
/*      */     }
/*  414 */     else if (!cmd.equals("projectile")) {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  436 */       if (cmd.equals("loadmodel")) {
/*      */         
/*  438 */         String modelName = "model.item.cylinder.collada";
/*  439 */         if (data.length > 1 && data[1].length() > 0)
/*      */         {
/*  441 */           modelName = data[1];
/*      */         }
/*      */         
/*  444 */         int rows = 1;
/*  445 */         if (data.length > 2 && data[2].length() > 0) {
/*      */           
/*  447 */           int newNumber = Integer.parseInt(data[2]);
/*  448 */           rows = Math.max(rows, newNumber);
/*      */         } 
/*      */         
/*  451 */         int column = 1;
/*  452 */         if (data.length > 3 && data[3].length() > 0) {
/*      */           
/*  454 */           int newNumber = Integer.parseInt(data[3]);
/*  455 */           column = Math.max(column, newNumber);
/*      */         } 
/*      */         
/*  458 */         Random rand = new Random();
/*  459 */         for (int i = 0; i < rows; i++)
/*      */         {
/*  461 */           for (int j = 0; j < column; j++)
/*      */           {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*  491 */             GroundItemData gItem = new GroundItemData(rand.nextLong(), modelName, modelName.replace("model.creature.", "").replace(".collada", ""), "", (byte)0, this.world.getPlayer().getPlayerBody().getXPos() + (i * 2), this.world.getPlayer().getPlayerBody().getYPos() + (j * 2), this.world.getNearTerrainBuffer().getInterpolatedHeight(this.world.getPlayer().getPlayerBody().getXPos() + (i * 2), this.world.getPlayer().getPlayerBody().getYPos() + (j * 2)), this.world.getPlayer().getPlayerBody().getRot(), 0.0F, 0.0F, 0.0F, 0.0F, 0, "HEJ", (short)1, 1.0F, (byte)0, -10L, (byte)0, -10L, 0);
/*  492 */             GroundItemCellRenderable itemC = new GroundItemCellRenderable(gItem);
/*  493 */             itemC.initialize();
/*      */             
/*  495 */             this.world.getCellRenderer().addRenderable((CellRenderable)itemC);
/*      */           }
/*      */         
/*      */         }
/*      */       
/*  500 */       } else if (cmd.equals("wiki")) {
/*      */         
/*  502 */         requireLength(data, 2, "Usage: wiki <subject>");
/*  503 */         this.world.getHud().showHelpFor(join(data, 1, '_'));
/*      */       }
/*  505 */       else if (cmd.equals("timelapse")) {
/*      */         
/*  507 */         if (ScreenshotsThread.getInstance().isRunning())
/*      */         {
/*  509 */           ScreenshotsThread.getInstance().stopTimelapse();
/*  510 */           System.out.println("Screenshot capturing stopped.");
/*      */         }
/*      */         else
/*      */         {
/*  514 */           int delay = -1;
/*      */ 
/*      */           
/*      */           try {
/*  518 */             delay = (data.length > 1) ? Integer.parseInt(data[1]) : -1;
/*      */           }
/*  520 */           catch (Exception ex) {
/*      */             
/*  522 */             throw new ConsoleException("Usage: timelapse <seconds>\nTakes screenshot every N seconds.");
/*      */           } 
/*      */           
/*  525 */           if (delay < 1)
/*      */           {
/*  527 */             throw new ConsoleException("Usage: timelapse <seconds>\nTakes screenshot every N seconds.");
/*      */           }
/*      */           
/*  530 */           ScreenshotsThread.getInstance().setWorld(this.world);
/*  531 */           ScreenshotsThread.getInstance().setDelay((delay * 1000));
/*  532 */           ScreenshotsThread.getInstance().startTimelapse();
/*      */           
/*  534 */           System.out.println("Screenshot capturing started - every " + delay + " seconds.");
/*      */         }
/*      */       
/*  537 */       } else if (cmd.equals("findbind")) {
/*      */         
/*  539 */         requireLength(data, 2, "Usage: findbind <action>");
/*  540 */         ArrayList<String> keys = getKeysForAction(data[1]);
/*      */         
/*  542 */         if (!keys.isEmpty())
/*      */         {
/*  544 */           String lastKey = keys.get(keys.size() - 1);
/*  545 */           StringBuilder sb = new StringBuilder();
/*      */           
/*  547 */           sb.append("The following keys are bound to '");
/*  548 */           sb.append(data[1]);
/*  549 */           sb.append("': ");
/*  550 */           for (String key : keys) {
/*      */             
/*  552 */             sb.append(key);
/*  553 */             if (!key.equals(lastKey)) {
/*  554 */               sb.append(", ");
/*      */             }
/*      */           } 
/*  557 */           System.out.println(sb.toString());
/*      */         }
/*      */         else
/*      */         {
/*  561 */           System.out.println("No key has been bound to the action: " + data[1]);
/*      */         }
/*      */       
/*  564 */       } else if (cmd.equals("sysinfo")) {
/*      */         
/*  566 */         int mb = 1048576;
/*  567 */         Runtime r = Runtime.getRuntime();
/*  568 */         System.out.println("CPUs: " + r.availableProcessors());
/*  569 */         System.out.println("Memory:");
/*  570 */         System.out.println("    Total: " + (r.totalMemory() / 1048576L) + "m (Current heap memory size)");
/*  571 */         System.out.println("     Used: " + ((r.totalMemory() - r.freeMemory()) / 1048576L) + "m (Current amount of heap used)");
/*  572 */         System.out.println("     Free: " + (r.freeMemory() / 1048576L) + "m (Available heap space left)");
/*  573 */         System.out.println("      Max: " + (r.maxMemory() / 1048576L) + "m (Total heap can grow only to this size)");
/*      */       }
/*  575 */       else if (cmd.equals("buildinfo")) {
/*      */         
/*  577 */         System.out.println("Client version: " + ClientProperties.VERSION.getProperty().getValue());
/*  578 */         System.out.println("Client build: " + ClientProperties.COMMIT.getProperty().getValue());
/*  579 */         System.out.println("Client build time: " + ClientProperties.BUILD_TIME.getProperty().getValue());
/*  580 */         System.out.println("Common version: " + CommonProperties.VERSION.getProperty().getValue());
/*  581 */         System.out.println("Common build: " + CommonProperties.COMMIT.getProperty().getValue());
/*  582 */         System.out.println("Common build time: " + CommonProperties.BUILD_TIME.getProperty().getValue());
/*      */ 
/*      */       
/*      */       }
/*  586 */       else if (cmd.equals("showcollidables")) {
/*      */         
/*  588 */         this.world.getHud().showCollidables(true);
/*      */       }
/*  590 */       else if (cmd.equals("hidecollidables")) {
/*      */         
/*  592 */         this.world.getHud().showCollidables(false);
/*      */       }
/*  594 */       else if (!handleDevInput(cmd, data)) {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  600 */         System.out.println("Unknown command: " + cmd);
/*      */       } 
/*      */     } 
/*      */   }
/*      */   
/*      */   private boolean handleDevInput(String cmd, String[] data) {
/*  606 */     if ((this.world.getServerConnection().canFly() || Options.USE_DEV_DEBUG) && cmd.equals("flight")) {
/*      */       
/*  608 */       this.world.getPlayer().toggleFlying();
/*  609 */       return true;
/*      */     } 
/*  611 */     if ((this.world.getServerConnection().canFly() || Options.USE_DEV_DEBUG) && cmd.equals("weather")) {
/*      */       
/*  613 */       this.world.getWeather().setIgnoreWeather(true);
/*  614 */       (new WeatherControls(this.world)).start();
/*      */       
/*  616 */       return true;
/*      */     } 
/*  618 */     if (!this.world.getServerConnection().isDev() && !Options.USE_DEV_DEBUG)
/*      */     {
/*  620 */       return false;
/*      */     }
/*      */     
/*  623 */     if (cmd.equals("anims")) {
/*      */       
/*  625 */       CellRenderable.logAnims = !CellRenderable.logAnims;
/*  626 */       if (CellRenderable.logAnims) {
/*  627 */         System.out.println("Now logging animations");
/*      */       } else {
/*  629 */         System.out.println("Stopped logging animations");
/*      */       } 
/*  631 */     } else if (cmd.equals("togglelines")) {
/*      */       
/*  633 */       Queue.toggleDoLines();
/*      */     }
/*  635 */     else if (cmd.equals("togglecolladadebug")) {
/*      */       
/*  637 */       ColladaImporter.DEBUG_COLLADA = !ColladaImporter.DEBUG_COLLADA;
/*      */       
/*  639 */       if (ColladaImporter.DEBUG_COLLADA) {
/*  640 */         System.out.println("Now logging Collada");
/*      */       } else {
/*  642 */         System.out.println("Stopped logging Collada");
/*      */       } 
/*  644 */     } else if (cmd.equals("togglegraphicsdebug")) {
/*      */       
/*  646 */       Options.SHOW_GRAPHICS_DEBUG = !Options.SHOW_GRAPHICS_DEBUG;
/*      */       
/*  648 */       if (Options.SHOW_GRAPHICS_DEBUG) {
/*  649 */         System.out.println("Now showing graphic debug");
/*      */       } else {
/*  651 */         System.out.println("Stopped showing graphic debug");
/*      */       } 
/*  653 */     } else if (cmd.equals("cell")) {
/*      */       
/*  655 */       Cell cell = this.world.getCellRenderer().findCell(this.world.getPlayerPosX(), this.world.getPlayerPosY(), this.world
/*  656 */           .getPlayerLayer());
/*  657 */       if (cell != null)
/*      */       {
/*  659 */         String cellString = "X: ";
/*  660 */         cellString = cellString + (int)(cell.getXCenter() / 64.0F - 0.5F);
/*  661 */         cellString = cellString + " Y: ";
/*  662 */         cellString = cellString + (int)(cell.getYCenter() / 64.0F - 0.5F);
/*  663 */         System.out.println(cellString);
/*      */       }
/*      */     
/*  666 */     } else if (cmd.equals("togglecelllights")) {
/*      */       
/*  668 */       Cell cell = this.world.getCellRenderer().findCell(this.world.getPlayerPosX(), this.world.getPlayerPosY(), this.world
/*  669 */           .getPlayerLayer());
/*  670 */       if (cell != null) {
/*  671 */         cell.debugLightManager = !cell.debugLightManager;
/*      */       }
/*  673 */     } else if (cmd.equals("togglecellstructurelights")) {
/*      */       
/*  675 */       Cell cell = this.world.getCellRenderer().findCell(this.world.getPlayerPosX(), this.world.getPlayerPosY(), this.world
/*  676 */           .getPlayerLayer());
/*  677 */       if (cell != null) {
/*  678 */         cell.debugStructureLightManager = !cell.debugStructureLightManager;
/*      */       }
/*  680 */     } else if (cmd.equals("toggleterrainlights")) {
/*      */       
/*  682 */       requireLength(data, 2, "Usage: toggleterrainlights <detail>");
/*  683 */       if (data.length > 1) {
/*      */         try {
/*  685 */           TerrainLod.toggleDebugLights(Integer.parseInt(data[1]));
/*      */         }
/*  687 */         catch (Exception exception) {}
/*      */       }
/*      */     }
/*  690 */     else if (cmd.equals("togglefacedebug")) {
/*      */       
/*  692 */       PlayerFaceTextureBuilder.DEBUG_MODE = !PlayerFaceTextureBuilder.DEBUG_MODE;
/*      */       
/*  694 */       if (PlayerFaceTextureBuilder.DEBUG_MODE) {
/*  695 */         System.out.println("Now logging Face Customization");
/*      */       } else {
/*  697 */         System.out.println("Stopped logging Face Customization");
/*      */       } 
/*  699 */     } else if (cmd.equals("disconnect")) {
/*      */       
/*  701 */       this.world.getServerConnection().disconnect("Player requested reconnection");
/*      */     }
/*  703 */     else if (cmd.equals("playsound")) {
/*      */       
/*  705 */       requireLength(data, 2, "Usage: playsound <resource>");
/*      */       
/*  707 */       this.world.getSoundEngine().play(
/*  708 */           WurmClientBase.getResourceManager().getResource(data[1]), (SoundSource)new FixedSoundSource(
/*  709 */             (float)(Math.random() - 0.5D) + SoundEngine.getPlayerPosition().getX(0.0F), 
/*  710 */             (float)(Math.random() - 0.5D) + SoundEngine.getPlayerPosition().getY(0.0F), 0.0F), 1.0F, 5.0F, 1.0F, false, true);
/*      */     }
/*  712 */     else if (cmd.equals("toggleserversound")) {
/*      */       
/*  714 */       this.world.toggleServerSound();
/*      */     }
/*  716 */     else if (cmd.equals("resourcedump")) {
/*      */       
/*  718 */       WurmClientBase.getResourceManager().getAllState((data.length > 1) ? data[1] : null);
/*      */     }
/*  720 */     else if (cmd.equals("resourceinfo")) {
/*      */       
/*  722 */       WurmClientBase.getResourceManager().getState(data[1]);
/*      */     }
/*  724 */     else if (cmd.equals("showbml")) {
/*      */       
/*  726 */       requireLength(data, 2, "Usage: showbml <filename>");
/*  727 */       showBml(data[1]);
/*      */     }
/*  729 */     else if (cmd.equals("facecustomization")) {
/*      */ 
/*      */       
/*  732 */       this.world.getHud().openFaceCustomization(0L, 0L);
/*      */     }
/*  734 */     else if (cmd.equals("characterwindow")) {
/*      */       
/*  736 */       this.world.getHud().toggleCharacterWindowVisible();
/*      */     }
/*  738 */     else if (cmd.equals("skilltracker")) {
/*      */       
/*  740 */       this.world.getHud().toggleSkillTrackerVisible();
/*      */     }
/*  742 */     else if (cmd.equals("quickbar")) {
/*      */       
/*  744 */       this.world.getHud().togglePlayerStateButtonsVisible();
/*      */     }
/*  746 */     else if (cmd.equals("creation")) {
/*      */       
/*  748 */       this.world.getHud().toggleCreationWindowVisible();
/*      */     }
/*  750 */     else if (cmd.equals("creationlist")) {
/*      */       
/*  752 */       this.world.getHud().toggleCreationListWindowVisible();
/*      */     }
/*  754 */     else if (cmd.equals("cooking")) {
/*      */       
/*  756 */       this.world.getHud().toggleRecipeListWindowVisible();
/*      */     }
/*  758 */     else if (cmd.equals("multicolor")) {
/*      */       
/*  760 */       List<MulticolorLineSegment> segments = new ArrayList<>();
/*  761 */       segments.add(new MulticolorLineSegment("RED ", (byte)4));
/*  762 */       segments.add(new MulticolorLineSegment("GRN ", (byte)3));
/*  763 */       segments.add(new MulticolorLineSegment("BLU ", (byte)2));
/*  764 */       segments.add(new MulticolorLineSegment("someother colored segment, which is incredibly long, so I can test line wrapping properly... ", (byte)7));
/*      */ 
/*      */       
/*  767 */       segments
/*  768 */         .add(new MulticolorLineSegment("aaand a bit longer line with another color.", (byte)5));
/*  769 */       this.world.getHud().textMessage(":Event", segments);
/*      */     }
/*  771 */     else if (cmd.equals("devtimelapse")) {
/*      */       
/*  773 */       if (!WurmMain.IS_RELEASE)
/*      */       {
/*      */ 
/*      */         
/*  777 */         if (TimelapseThread.getInstance().isRunning())
/*      */         {
/*  779 */           TimelapseThread.getInstance().stopTimelapse();
/*      */         }
/*      */         else
/*      */         {
/*  783 */           int delay = (data.length > 1) ? Integer.parseInt(data[1]) : 16;
/*      */           
/*  785 */           if (delay < 1 || delay > 100)
/*      */           {
/*  787 */             throw new ConsoleException("Usage: devtimelapse <delay 1-100>");
/*      */           }
/*      */           
/*  790 */           TimelapseThread.getInstance().setWorld(this.world);
/*  791 */           TimelapseThread.getInstance().setDelay(delay);
/*  792 */           TimelapseThread.getInstance().startTimelapse();
/*      */         }
/*      */       
/*      */       }
/*  796 */     } else if (cmd.equals("drumrolltest")) {
/*      */       
/*  798 */       this.world.setDrumrollEffectRequested(true);
/*      */     }
/*  800 */     else if (cmd.equals("modelinfo")) {
/*      */       
/*  802 */       ModelResourceLoader.showModelDebug();
/*      */     }
/*  804 */     else if (cmd.equals("reloadarmor")) {
/*      */       
/*  806 */       this.world.setArmorMeshDataList(ArmorXmlParser.parse());
/*      */     }
/*  808 */     else if (cmd.equals("reloadparticles")) {
/*      */       
/*  810 */       CustomParticleEffectXml.reloadParticlesFile();
/*      */     }
/*  812 */     else if (cmd.equals("reloadcolors")) {
/*      */       
/*  814 */       ItemColorsXml.reloadItemColors(this.world);
/*      */     }
/*  816 */     else if (cmd.equals("reloadtiles")) {
/*      */       
/*  818 */       TilePropertiesXml.reloadTiles();
/*  819 */       TerrainTexture.reloadNormalMaps();
/*      */     }
/*  821 */     else if (cmd.equals("terrainshine")) {
/*      */       
/*  823 */       if (data.length > 1)
/*      */       {
/*  825 */         float shininess = Float.parseFloat(data[1]);
/*  826 */         TerrainLod.setShininess(shininess);
/*      */       }
/*      */     
/*  829 */     } else if (cmd.equals("effect")) {
/*      */       
/*  831 */       if (data.length < 2) {
/*  832 */         return false;
/*      */       }
/*  834 */       float distance = 4.0F;
/*  835 */       float rot = (float)((this.world.getPlayerRotX() + 90.0F) * Math.PI / 180.0D);
/*  836 */       float tilt = (float)((this.world.getPlayerRotY() + 180.0F) * Math.PI / 180.0D);
/*      */ 
/*      */       
/*  839 */       Vector3f targetPos = new Vector3f((float)(distance * Math.cos(rot) * Math.cos(tilt)), (float)(distance * Math.sin(rot) * Math.cos(tilt)), (float)(distance * Math.sin(tilt)));
/*  840 */       targetPos = (new Vector3f(this.world.getPlayerPosX(), this.world.getPlayerPosY(), this.world.getPlayerPosH())).add(targetPos);
/*  841 */       CustomParticleEffect effTest = this.world.getServerConnection().getServerConnectionListener().addGenericParticle(data[1], targetPos.x, targetPos.y, 
/*  842 */           Math.max(this.world.getPlayerPosH(), targetPos.z + this.world.getPlayer().getCameraHeightOffSet()), (byte)this.world.getPlayerLayer());
/*      */       
/*  844 */       if (this.testEffectList == null) {
/*  845 */         this.testEffectList = new ArrayList<>();
/*      */       }
/*  847 */       this.testEffectList.add(effTest);
/*      */     }
/*  849 */     else if (cmd.equals("cleareffects")) {
/*      */       
/*  851 */       for (CustomParticleEffect e : this.testEffectList) {
/*  852 */         if (e != null)
/*  853 */           e.removeEffectInNextGameTick(); 
/*      */       } 
/*  855 */       this.testEffectList.clear();
/*      */     }
/*  857 */     else if (cmd.equals("mouselight")) {
/*      */       
/*  859 */       this.world.getWorldRenderer().toggleDebugLight();
/*      */     }
/*  861 */     else if (cmd.equals("light")) {
/*      */       
/*  863 */       int width = 1, height = 1;
/*  864 */       if (data.length > 1)
/*  865 */         width = Integer.parseInt(data[1]); 
/*  866 */       if (data.length > 2)
/*  867 */         height = Integer.parseInt(data[2]); 
/*  868 */       Random rand = new Random();
/*  869 */       for (int x = 0; x < width; x++)
/*      */       {
/*  871 */         for (int y = 0; y < height; y++)
/*      */         {
/*  873 */           float size = 0.1F;
/*  874 */           float posX = (x * 4) + this.world.getPlayerPosX();
/*  875 */           float posY = (y * 4) + this.world.getPlayerPosY();
/*  876 */           float posH = this.world.getNearTerrainBuffer().getInterpolatedHeight(posX, posY) + 4.0F;
/*  877 */           FireEffect fire = new FireEffect(this.world, posX, posY, posH);
/*  878 */           fire.setModifier(-64);
/*      */           
/*  880 */           fire.setLightColor(new Color(rand.nextFloat(), rand.nextFloat(), rand.nextFloat()));
/*  881 */           this.world.getLightManager(0).addLight((LightSource)fire);
/*      */         }
/*      */       
/*      */       }
/*      */     
/*  886 */     } else if (cmd.equals("streamer")) {
/*      */       
/*  888 */       toggleStreamerMode();
/*  889 */       System.out.println("Streamer mode " + (isStreamerMode() ? "on" : "off"));
/*      */     }
/*  891 */     else if (cmd.equals("freecam")) {
/*      */       
/*  893 */       this.world.getWorldRenderer().toggleFreeCamera();
/*  894 */       System.out.println("Free camera " + (this.world.getWorldRenderer().isFreeCamera() ? "on" : "off"));
/*      */     
/*      */     }
/*      */     else {
/*      */       
/*  899 */       return false;
/*      */     } 
/*      */ 
/*      */     
/*  903 */     return true;
/*      */   }
/*      */ 
/*      */   
/*      */   private void requireLength(String[] array, int length, String error) {
/*  908 */     if (array.length < length)
/*      */     {
/*  910 */       throw new ConsoleException(error);
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   private String join(String[] array, int fromIndex) {
/*  916 */     return join(array, fromIndex, ' ');
/*      */   }
/*      */ 
/*      */   
/*      */   private String join(String[] array, int fromIndex, char combiner) {
/*  921 */     StringBuilder sb = new StringBuilder(array[fromIndex]);
/*  922 */     for (int i = fromIndex + 1; i < array.length; i++) {
/*      */       
/*  924 */       sb.append(combiner);
/*  925 */       sb.append(array[i]);
/*      */     } 
/*  927 */     return sb.toString();
/*      */   }
/*      */ 
/*      */   
/*      */   private void toggle(String[] data) {
/*  932 */     String ERROR_USAGE = "Usage: toggle (achievements | chat | compass | console | debug | event | fightspam | friends | gui | health | improve | inventory | mainmenu | menubar | mouselook | options | selected | skills | skilltracker | spelleffects | stats | target | timers  | toolbelt | wikisearch | support | freelookmode | cookbook | journal)";
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  937 */     requireLength(data, 2, "Usage: toggle (achievements | chat | compass | console | debug | event | fightspam | friends | gui | health | improve | inventory | mainmenu | menubar | mouselook | options | selected | skills | skilltracker | spelleffects | stats | target | timers  | toolbelt | wikisearch | support | freelookmode | cookbook | journal)");
/*      */     
/*  939 */     String window = data[1].toLowerCase();
/*      */     
/*  941 */     if (window.equals("achievements")) {
/*      */       
/*  943 */       this.world.getHud().toggleAchievementWindowVisible();
/*      */     }
/*  945 */     else if (window.equals("chat")) {
/*      */       
/*  947 */       this.world.getHud().toggleChatWindow();
/*      */     }
/*  949 */     else if (window.equals("compass")) {
/*      */       
/*  951 */       this.world.getHud().toggleCompassVisible();
/*      */     }
/*  953 */     else if (window.equals("console")) {
/*      */       
/*  955 */       this.world.getHud().toggleConsoleVisible();
/*      */     }
/*  957 */     else if (window.equals("debug")) {
/*      */       
/*  959 */       this.world.getHud().toggleDebug();
/*      */     }
/*  961 */     else if (window.equals("event")) {
/*      */       
/*  963 */       this.world.getHud().toggleEventWindow();
/*      */     }
/*  965 */     else if (window.equals("fightspam")) {
/*      */       
/*  967 */       this.world.sendLocalAction(PlayerAction.SPAM_MODE);
/*      */     }
/*  969 */     else if (window.equals("friends")) {
/*      */       
/*  971 */       this.world.getHud().openFriends();
/*      */     }
/*  973 */     else if (window.equals("support")) {
/*      */       
/*  975 */       this.world.getHud().openSupportTab();
/*      */     }
/*  977 */     else if (window.equals("gui")) {
/*      */       
/*  979 */       this.world.getHud().toggleGui();
/*      */     }
/*  981 */     else if (window.equals("healthbar") || window.equals("health")) {
/*      */       
/*  983 */       this.world.getHud().toggleHealthBarVisible();
/*      */     }
/*  985 */     else if (window.equals("improve") || window.equals("imp")) {
/*      */       
/*  987 */       System.out.println("'toggle improve' has been removed. Right-click the imp header instead.");
/*      */     }
/*  989 */     else if (window.equals("inventory")) {
/*      */       
/*  991 */       this.world.getHud().toggleInventoryVisible();
/*      */     }
/*  993 */     else if (window.equals("equipment")) {
/*      */       
/*  995 */       this.world.getHud().toggleEquipmentVisible();
/*      */     }
/*  997 */     else if (window.equals("keyboard_hints")) {
/*      */       
/*  999 */       System.out.println("'toggle keyboard_hints' has been removed. Right-click the menu bar instead.");
/*      */     }
/* 1001 */     else if (window.equals("mainmenu")) {
/*      */       
/* 1003 */       this.world.getHud().toggleMainMenu();
/*      */     }
/* 1005 */     else if (window.equals("menubar")) {
/*      */       
/* 1007 */       this.world.getHud().toggleMenuWindow();
/*      */     }
/* 1009 */     else if (window.equals("freelookmode")) {
/*      */       
/* 1011 */       this.world.getClient().getEventHandler().toggleFreeLookMode();
/*      */     }
/* 1013 */     else if (window.equals("mouselook")) {
/*      */       
/* 1015 */       this.world.getClient().getEventHandler().toggleMouseLook();
/*      */     }
/* 1017 */     else if (window.equals("options")) {
/*      */       
/* 1019 */       this.world.getHud().toggleOptionsWindow();
/*      */     }
/* 1021 */     else if (window.equals("selected")) {
/*      */       
/* 1023 */       this.world.getHud().toggleSelectedBarVisible();
/*      */     }
/* 1025 */     else if (window.equals("skills")) {
/*      */       
/* 1027 */       this.world.getHud().toggleSkillsVisible();
/*      */     }
/* 1029 */     else if (window.equals("skilltracker")) {
/*      */       
/* 1031 */       this.world.getHud().toggleSkillTrackerVisible();
/*      */     }
/* 1033 */     else if (window.equals("spelleffects")) {
/*      */ 
/*      */       
/* 1036 */       this.world.getHud().toggleSpellEffectsVisible();
/*      */     }
/* 1038 */     else if (window.equals("stats")) {
/*      */       
/* 1040 */       this.world.getHud().toggleStats();
/*      */     }
/* 1042 */     else if (window.equals("target")) {
/*      */       
/* 1044 */       this.world.getHud().toggleTargetWindowVisible();
/*      */     }
/* 1046 */     else if (window.equals("timers")) {
/*      */       
/* 1048 */       this.world.getHud().toggleTimersVisible();
/*      */     }
/* 1050 */     else if (window.equals("toolbelt")) {
/*      */       
/* 1052 */       this.world.getHud().toggleToolbeltVisible();
/*      */     }
/* 1054 */     else if (window.equals("wikisearch")) {
/*      */       
/* 1056 */       this.world.getHud().toggleWikiSearchVisible();
/*      */     }
/* 1058 */     else if (window.equals("character")) {
/*      */       
/* 1060 */       this.world.getHud().togglePaperdollInventoryVisible();
/*      */     }
/* 1062 */     else if (window.equals("characterwindow")) {
/*      */       
/* 1064 */       this.world.getHud().toggleCharacterWindowVisible();
/*      */     }
/* 1066 */     else if (window.equals("quickbar")) {
/*      */       
/* 1068 */       this.world.getHud().togglePlayerStateButtonsVisible();
/*      */     }
/* 1070 */     else if (window.equals("tickets")) {
/*      */ 
/*      */       
/* 1073 */       this.world.getHud().toggleTicketWindow();
/*      */     }
/* 1075 */     else if (window.equals("cookbook")) {
/*      */       
/* 1077 */       this.world.getHud().toggleRecipeListWindowVisible();
/*      */     }
/* 1079 */     else if (window.equals("journal")) {
/*      */       
/* 1081 */       this.world.getHud().toggleJournalVisible();
/*      */     }
/*      */     else {
/*      */       
/* 1085 */       System.out.println("Can't toggle \"" + window + "\", no such thing to toggle.");
/* 1086 */       System.out.println("Usage: toggle (achievements | chat | compass | console | debug | event | fightspam | friends | gui | health | improve | inventory | mainmenu | menubar | mouselook | options | selected | skills | skilltracker | spelleffects | stats | target | timers  | toolbelt | wikisearch | support | freelookmode | cookbook | journal)");
/*      */ 
/*      */       
/* 1089 */       if (window.equals("firstpersonmode"))
/*      */       {
/* 1091 */         System.out.println("firstpersonmode toggle have been removed, please use freelookmode toggle instead.");
/*      */       }
/*      */     } 
/*      */   }
/*      */   
/*      */   private int translateKeyString(String key) {
/*      */     int rawKeyCode;
/* 1098 */     String[] keyParts = key.toUpperCase(Locale.ENGLISH).split("[-+]");
/* 1099 */     String keyName = keyParts[keyParts.length - 1];
/* 1100 */     String mappedKeyName = legacyKeys.get(keyName);
/* 1101 */     if (mappedKeyName != null) {
/*      */       
/* 1103 */       System.out.println("Translating legacy key " + keyName + " to " + mappedKeyName);
/* 1104 */       keyName = mappedKeyName;
/*      */     } 
/*      */ 
/*      */     
/* 1108 */     if ("ALT".equals(keyName) || "CTRL".equals(keyName) || "SHIFT".equals(keyName)) {
/*      */       
/* 1110 */       System.out.println("Keybinds must include at least one normal key.");
/* 1111 */       return 0;
/*      */     } 
/*      */ 
/*      */     
/* 1115 */     if (keyName.startsWith("MOUSE")) {
/*      */       
/* 1117 */       rawKeyCode = 4096 + Integer.parseInt(keyName.substring(5));
/*      */     }
/*      */     else {
/*      */       
/* 1121 */       rawKeyCode = Keyboard.getKeyIndex(keyName);
/*      */     } 
/*      */     
/* 1124 */     if (rawKeyCode == 0)
/*      */     {
/* 1126 */       return 0;
/*      */     }
/*      */     
/* 1129 */     int keyCode = rawKeyCode;
/* 1130 */     for (int i = 0; i < keyParts.length - 1; i++) {
/*      */       
/* 1132 */       if ("ALT".equals(keyParts[i])) {
/* 1133 */         keyCode += 131072;
/* 1134 */       } else if ("CTRL".equals(keyParts[i])) {
/* 1135 */         keyCode += 262144;
/* 1136 */       } else if ("SHIFT".equals(keyParts[i])) {
/* 1137 */         keyCode += 65536;
/*      */       } 
/*      */     } 
/* 1140 */     return keyCode;
/*      */   }
/*      */ 
/*      */   
/*      */   private String normalizeKeyString(String key, int keyCode) {
/* 1145 */     String[] keyParts = key.toUpperCase(Locale.ENGLISH).split("[-+]");
/* 1146 */     String rawKeyName = keyParts[keyParts.length - 1];
/*      */     
/* 1148 */     String normalizedKeyName = rawKeyName.charAt(0) + rawKeyName.substring(1).toLowerCase(Locale.ENGLISH);
/* 1149 */     if ((keyCode & 0x20000) > 0)
/* 1150 */       normalizedKeyName = "Alt+" + normalizedKeyName; 
/* 1151 */     if ((keyCode & 0x10000) > 0)
/* 1152 */       normalizedKeyName = "Shift+" + normalizedKeyName; 
/* 1153 */     if ((keyCode & 0x40000) > 0) {
/* 1154 */       normalizedKeyName = "Ctrl+" + normalizedKeyName;
/*      */     }
/* 1156 */     return normalizedKeyName;
/*      */   }
/*      */ 
/*      */   
/*      */   private String getKeyString(int keyCode) {
/* 1161 */     String normalizedKeyName = "";
/* 1162 */     int newKeyCode = keyCode;
/* 1163 */     if ((keyCode & 0x20000) > 0) {
/*      */       
/* 1165 */       normalizedKeyName = "Alt+" + normalizedKeyName;
/* 1166 */       newKeyCode -= 131072;
/*      */     } 
/* 1168 */     if ((keyCode & 0x10000) > 0) {
/*      */       
/* 1170 */       normalizedKeyName = "Shift+" + normalizedKeyName;
/* 1171 */       newKeyCode -= 65536;
/*      */     } 
/* 1173 */     if ((keyCode & 0x40000) > 0) {
/*      */       
/* 1175 */       normalizedKeyName = "Ctrl+" + normalizedKeyName;
/* 1176 */       newKeyCode -= 262144;
/*      */     } 
/*      */     
/* 1179 */     if (newKeyCode >= 4096) {
/* 1180 */       normalizedKeyName = normalizedKeyName + "Mouse" + (newKeyCode - 4096);
/*      */     } else {
/* 1182 */       normalizedKeyName = normalizedKeyName + Keyboard.getKeyName(newKeyCode);
/*      */     } 
/* 1184 */     return normalizedKeyName;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void temporaryBind(String key, short actionCode) {
/* 1190 */     int keyCode = translateKeyString(key);
/* 1191 */     if (keyCode == 0) {
/*      */       
/* 1193 */       System.out.println("Invalid keybind '" + key + "'");
/*      */       
/*      */       return;
/*      */     } 
/* 1197 */     this.keyBinds.remove(Integer.valueOf(keyCode));
/*      */     
/* 1199 */     ArrayList<Integer> toRemove = new ArrayList<>();
/* 1200 */     for (Map.Entry<Integer, Short> entry : this.temporaryKeyBinds.entrySet()) {
/*      */       
/* 1202 */       if (((Short)entry.getValue()).shortValue() == actionCode)
/*      */       {
/* 1204 */         toRemove.add(entry.getKey());
/*      */       }
/*      */     } 
/* 1207 */     for (Integer i : toRemove)
/*      */     {
/* 1209 */       this.temporaryKeyBinds.remove(i);
/*      */     }
/*      */     
/* 1212 */     this.temporaryKeyBinds.put(Integer.valueOf(keyCode), Short.valueOf(actionCode));
/*      */   }
/*      */ 
/*      */   
/*      */   private void bind(String[] data, boolean silent) {
/* 1217 */     requireLength(data, 2, "Usage: bind <key> [<action>|\"<command>\"]");
/*      */     
/* 1219 */     String key = data[1];
/*      */     
/* 1221 */     if (data.length == 2) {
/*      */       
/* 1223 */       int keyCode = translateKeyString(key);
/* 1224 */       if (keyCode == 0) {
/*      */         
/* 1226 */         System.out.println("Invalid key name '" + key + "'");
/*      */         
/*      */         return;
/*      */       } 
/* 1230 */       KeyBinding binding = this.keyBinds.get(Integer.valueOf(keyCode));
/* 1231 */       if (binding == null)
/*      */       {
/* 1233 */         String normalizedKeyString = normalizeKeyString(key, keyCode);
/* 1234 */         System.out.println("No bind for " + normalizedKeyString);
/*      */       }
/*      */       else
/*      */       {
/* 1238 */         System.out.println(binding);
/*      */       }
/*      */     
/*      */     } else {
/*      */       
/* 1243 */       bind(key, join(data, 2), silent);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private void bind(String key, String event, boolean silent) {
/* 1249 */     int keyCode = translateKeyString(key);
/* 1250 */     if (keyCode == 0) {
/*      */       
/* 1252 */       System.out.println("Invalid keybind '" + key + "'");
/*      */       
/*      */       return;
/*      */     } 
/* 1256 */     String normalizedKeyName = normalizeKeyString(key, keyCode);
/*      */     
/* 1258 */     String command = event;
/* 1259 */     ActionClass action = null;
/*      */     
/* 1261 */     if (event.charAt(0) != '"') {
/*      */       
/* 1263 */       command = command.toUpperCase(Locale.ENGLISH);
/*      */       
/*      */       try {
/* 1266 */         action = ActionClass.valueOf(command);
/*      */       }
/* 1268 */       catch (IllegalArgumentException e) {
/*      */         
/* 1270 */         if (!silent) {
/*      */           
/* 1272 */           System.out.println(command + " is not a supported action.");
/*      */           return;
/*      */         } 
/* 1275 */         System.out.println("Warning: Unrecognized action " + command);
/* 1276 */         action = ActionClass.UNSUPPORTED_ACTION;
/*      */       } 
/*      */     } 
/*      */     
/* 1280 */     KeyBinding binding = new KeyBinding(normalizedKeyName, command, action);
/*      */     
/* 1282 */     if (binding.strCommand.length() > 0) {
/*      */       
/* 1284 */       this.keyBinds.put(Integer.valueOf(keyCode), binding);
/*      */     }
/*      */     else {
/*      */       
/* 1288 */       this.keyBinds.remove(Integer.valueOf(keyCode));
/*      */     } 
/*      */     
/* 1291 */     this.temporaryKeyBinds.remove(Integer.valueOf(keyCode));
/*      */     
/* 1293 */     if (!silent) {
/*      */       
/* 1295 */       System.out.println(binding);
/*      */ 
/*      */       
/* 1298 */       WurmSettingsFX.addKeybind(event, key, false);
/* 1299 */       WurmSettingsFX.saveAllKeybinds();
/*      */       
/* 1301 */       this.world.getHud().updateBinds(false);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private void resizeWindow(String[] data, boolean silent) {
/*      */     boolean fullscreen, maximized, resizable;
/* 1309 */     if (silent)
/*      */     {
/* 1311 */       throw new ConsoleException("Error: resize cannot be used indirectly.");
/*      */     }
/*      */     
/* 1314 */     String ERROR_USAGE = "Usage: resize (fullscreen|maximized|windowed|resizable) width height [refresh rate]";
/*      */     
/* 1316 */     requireLength(data, 2, "Usage: resize (fullscreen|maximized|windowed|resizable) width height [refresh rate]");
/*      */     
/* 1318 */     String mode = data[1];
/*      */ 
/*      */ 
/*      */     
/* 1322 */     if ("fullscreen".equalsIgnoreCase(mode)) {
/*      */       
/* 1324 */       fullscreen = true;
/* 1325 */       maximized = false;
/* 1326 */       resizable = false;
/*      */     }
/* 1328 */     else if ("maximized".equalsIgnoreCase(mode)) {
/*      */       
/* 1330 */       fullscreen = false;
/* 1331 */       maximized = true;
/* 1332 */       resizable = false;
/*      */     }
/* 1334 */     else if ("windowed".equalsIgnoreCase(mode)) {
/*      */       
/* 1336 */       fullscreen = false;
/* 1337 */       maximized = false;
/* 1338 */       resizable = false;
/*      */     }
/* 1340 */     else if ("resizable".equalsIgnoreCase(mode)) {
/*      */       
/* 1342 */       fullscreen = false;
/* 1343 */       maximized = false;
/* 1344 */       resizable = true;
/*      */     }
/*      */     else {
/*      */       
/* 1348 */       throw new ConsoleException("Usage: resize (fullscreen|maximized|windowed|resizable) width height [refresh rate]");
/*      */     } 
/*      */     
/* 1351 */     if (fullscreen || !maximized)
/*      */     {
/* 1353 */       requireLength(data, 4, "Usage: resize (fullscreen|maximized|windowed|resizable) width height [refresh rate]");
/*      */     }
/*      */     
/* 1356 */     int width = (data.length > 2) ? Integer.parseInt(data[2]) : Options.screenSettings.width;
/* 1357 */     int height = (data.length > 3) ? Integer.parseInt(data[3]) : Options.screenSettings.height;
/* 1358 */     int freq = (data.length > 4) ? Integer.parseInt(data[4]) : Options.screenSettings.hz;
/*      */     
/* 1360 */     if (Options.screenSettings.fullscreen != fullscreen)
/*      */     {
/* 1362 */       this.world.setWantsRefresh(true);
/*      */     }
/*      */     
/* 1365 */     Options.screenSettings.set(maximized, width, height, freq, fullscreen, resizable);
/* 1366 */     WurmClientBase.getGameWindow().updateWindow();
/*      */   }
/*      */ 
/*      */   
/*      */   public void saveKeyBindings() {
/* 1371 */     File scriptFile = WurmClientBase.getProfileManager().getKeybindsFile();
/*      */     
/*      */     try {
/* 1374 */       PrintStream ps = new PrintStream(scriptFile);
/* 1375 */       ps.println("// This file contains your saved key bindings, DO NOT EDIT IT.");
/* 1376 */       ps.println("// The contents are replaced with your active keybinds every time you quit the game.");
/* 1377 */       ps.println("// If you want to add a new key binding, use bind in the game console instead.");
/* 1378 */       ps.println("// Use autorun.txt for non-bind commands that should run on game start.");
/* 1379 */       ps.println("");
/* 1380 */       ps.println("// This file will be automatically created with default values if it is missing.");
/* 1381 */       ps.println("// So if you ever manage to mess up this file, just delete it to get a clean one.");
/*      */       
/* 1383 */       dumpKeyBindings(ps);
/* 1384 */       System.out.println("Keybindings saved.");
/*      */     
/*      */     }
/* 1387 */     catch (FileNotFoundException e) {
/*      */       
/* 1389 */       System.out.println("Unable to save binds to " + scriptFile);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void dump(String[] data) {
/* 1398 */     String ERROR_USAGE = "Usage: dump (binds|debug|options|skills)";
/*      */     
/* 1400 */     requireLength(data, 2, "Usage: dump (binds|debug|options|skills)");
/*      */     
/* 1402 */     String printString = data[1].toLowerCase();
/*      */     
/* 1404 */     if (printString.equals("binds")) {
/*      */       
/* 1406 */       System.out.println("Dumping keybinds to console.");
/* 1407 */       dumpKeyBindings(System.out);
/* 1408 */       System.out.println("End of keybinds.");
/*      */     }
/* 1410 */     else if (printString.equals("debug")) {
/*      */       
/* 1412 */       Debugs.dumpToFile();
/*      */ 
/*      */ 
/*      */     
/*      */     }
/* 1417 */     else if (printString.equals("options")) {
/*      */       
/* 1419 */       System.out.println("Dumping Wurm option values to console.");
/* 1420 */       Options.dumpOptionValues();
/* 1421 */       System.out.println("End of option values.");
/*      */     }
/* 1423 */     else if (printString.equals("skills")) {
/*      */       
/* 1425 */       this.world.getPlayer().getSkillSet().dumpToFile();
/*      */     }
/*      */     else {
/*      */       
/* 1429 */       System.out.println("Can't dump <" + printString + "> - unknown value");
/* 1430 */       System.out.println("Usage: dump (binds|debug|options|skills)");
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void dumpKeyBindings(PrintStream ps) {
/* 1439 */     for (KeyBinding bind : this.keyBinds.values())
/*      */     {
/* 1441 */       ps.println(bind);
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public void toggleButton(int button, boolean pressed) {
/* 1447 */     toggleKey(4096 + button, pressed);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void toggleKey(int keyCode, boolean bPressed) {
/* 1454 */     if (bPressed) {
/*      */       
/* 1456 */       KeyBinding binding = getCurrentBinding(keyCode);
/* 1457 */       if (binding == null) {
/*      */         
/* 1459 */         if (this.world.getServerConnection().isDev()) {
/*      */           
/* 1461 */           Short actionId = this.temporaryKeyBinds.get(Integer.valueOf(getMetaCode(keyCode, this.world.getPlayer().isShiftDown(), this.world.getPlayer().isAltDown(), this.world
/* 1462 */                   .getPlayer().isControlDown())));
/*      */           
/* 1464 */           if (actionId == null)
/*      */             return; 
/* 1466 */           PlayerAction action = new PlayerAction(actionId.shortValue(), 65535, "", true);
/* 1467 */           this.world.sendHoveredAction(action);
/*      */         } 
/*      */         
/*      */         return;
/*      */       } 
/* 1472 */       if (binding.action != null)
/*      */       {
/* 1474 */         this.world.getPlayer().toggleKey(binding.action, bPressed);
/*      */       }
/*      */       else
/*      */       {
/* 1478 */         handleInput(binding.strCommand, false);
/*      */       
/*      */       }
/*      */ 
/*      */     
/*      */     }
/*      */     else {
/*      */ 
/*      */       
/* 1487 */       boolean isShiftDown = this.world.getPlayer().isShiftDown();
/* 1488 */       boolean isAltDown = this.world.getPlayer().isAltDown();
/* 1489 */       boolean isControlDown = this.world.getPlayer().isControlDown();
/*      */       
/* 1491 */       List<Integer> aPossibleStates = new ArrayList<>();
/*      */       
/* 1493 */       aPossibleStates.add(Integer.valueOf(keyCode));
/*      */       
/* 1495 */       if (isShiftDown) {
/* 1496 */         aPossibleStates.add(Integer.valueOf(keyCode + 65536));
/*      */       }
/* 1498 */       if (isAltDown) {
/* 1499 */         aPossibleStates.add(Integer.valueOf(keyCode + 131072));
/*      */       }
/* 1501 */       if (isControlDown) {
/* 1502 */         aPossibleStates.add(Integer.valueOf(keyCode + 262144));
/*      */       }
/* 1504 */       if (isShiftDown && isAltDown) {
/* 1505 */         aPossibleStates.add(Integer.valueOf(keyCode + 65536 + 131072));
/*      */       }
/* 1507 */       if (isShiftDown && isControlDown) {
/* 1508 */         aPossibleStates.add(Integer.valueOf(keyCode + 65536 + 262144));
/*      */       }
/* 1510 */       if (isAltDown && isControlDown) {
/* 1511 */         aPossibleStates.add(Integer.valueOf(keyCode + 131072 + 262144));
/*      */       }
/* 1513 */       if (isShiftDown && isAltDown && isControlDown) {
/* 1514 */         aPossibleStates.add(Integer.valueOf(keyCode + 65536 + 131072 + 262144));
/*      */       }
/* 1516 */       for (int i = 0; i < aPossibleStates.size(); i++) {
/*      */         
/* 1518 */         KeyBinding binding = this.keyBinds.get(aPossibleStates.get(i));
/*      */         
/* 1520 */         if (binding != null)
/*      */         {
/*      */           
/* 1523 */           if (binding.action != null)
/* 1524 */             this.world.getPlayer().toggleKey(binding.action, bPressed); 
/*      */         }
/*      */       } 
/*      */     } 
/*      */   }
/*      */   
/*      */   public boolean playerOverride(int keyCode) {
/* 1531 */     switch (keyCode) {
/*      */       
/*      */       case 59:
/*      */       case 60:
/*      */       case 61:
/*      */       case 62:
/*      */       case 63:
/*      */       case 64:
/*      */       case 65:
/*      */       case 66:
/*      */       case 67:
/*      */       case 68:
/*      */       case 87:
/*      */       case 88:
/* 1545 */         return true;
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/* 1550 */     KeyBinding binding = getCurrentBinding(keyCode);
/* 1551 */     if (binding == null || binding.action == null) {
/* 1552 */       return false;
/*      */     }
/* 1554 */     switch (binding.action) {
/*      */       
/*      */       case NEXT_TAB:
/*      */       case PREVIOUS_TAB:
/*      */       case NEXT_WINDOW:
/*      */       case PREVIOUS_WINDOW:
/* 1560 */         return true;
/*      */     } 
/* 1562 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean allowQuickBind(int keyCode) {
/* 1568 */     KeyBinding binding = getCurrentBinding(keyCode);
/* 1569 */     if (binding == null) {
/* 1570 */       return true;
/*      */     }
/* 1572 */     if (binding.getStrCommand().equalsIgnoreCase("flight")) {
/* 1573 */       return false;
/*      */     }
/*      */     
/* 1576 */     if (binding.action == null) {
/* 1577 */       return true;
/*      */     }
/* 1579 */     switch (binding.action) {
/*      */       
/*      */       case NEXT_TAB:
/*      */       case PREVIOUS_TAB:
/*      */       case NEXT_WINDOW:
/*      */       case PREVIOUS_WINDOW:
/*      */       case MOVE_FORWARD:
/*      */       case MOVE_BACK:
/*      */       case MOVE_LEFT:
/*      */       case MOVE_RIGHT:
/*      */       case TURN_LEFT:
/*      */       case TURN_RIGHT:
/*      */       case TOGGLE_CLIMB:
/* 1592 */         return false;
/*      */     } 
/* 1594 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int getMetaCode(int keyCode, boolean isShiftDown, boolean isAltDown, boolean isControlDown) {
/* 1601 */     int metaCode = keyCode;
/*      */     
/* 1603 */     if (isShiftDown)
/* 1604 */       metaCode += 65536; 
/* 1605 */     if (isAltDown)
/* 1606 */       metaCode += 131072; 
/* 1607 */     if (isControlDown) {
/* 1608 */       metaCode += 262144;
/*      */     }
/* 1610 */     return metaCode;
/*      */   }
/*      */ 
/*      */   
/*      */   public KeyBinding getBinding(int metaCode) {
/* 1615 */     return this.keyBinds.get(Integer.valueOf(metaCode));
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
/*      */   public String getAllBinding(ActionClass binding) {
/* 1636 */     String button = "";
/*      */     
/* 1638 */     for (Map.Entry<Integer, KeyBinding> it : this.keyBinds.entrySet()) {
/*      */       
/* 1640 */       KeyBinding keyBinding = it.getValue();
/* 1641 */       if (keyBinding != null)
/*      */       {
/* 1643 */         if (keyBinding.action == binding)
/*      */         {
/* 1645 */           button = button + ((KeyBinding)it.getValue()).strName + ", ";
/*      */         }
/*      */       }
/*      */     } 
/*      */ 
/*      */     
/* 1651 */     if (button.lastIndexOf(',') != -1)
/*      */     {
/* 1653 */       button = button.substring(0, button.lastIndexOf(','));
/*      */     }
/*      */     
/* 1656 */     return button;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getFirstBinding(ActionClass binding) {
/* 1667 */     String button = "";
/*      */     
/* 1669 */     for (Map.Entry<Integer, KeyBinding> it : this.keyBinds.entrySet()) {
/*      */       
/* 1671 */       KeyBinding keyBinding = it.getValue();
/* 1672 */       if (keyBinding != null)
/*      */       {
/* 1674 */         if (keyBinding.action == binding) {
/*      */           
/* 1676 */           button = button + ((KeyBinding)it.getValue()).strName;
/*      */           
/*      */           break;
/*      */         } 
/*      */       }
/*      */     } 
/* 1682 */     return button;
/*      */   }
/*      */ 
/*      */   
/*      */   public void deleteFirstBinding(ActionClass binding) {
/* 1687 */     for (Map.Entry<Integer, KeyBinding> it : this.keyBinds.entrySet()) {
/*      */       
/* 1689 */       KeyBinding keyBinding = it.getValue();
/* 1690 */       if (keyBinding != null)
/*      */       {
/* 1692 */         if (keyBinding.action == binding) {
/*      */           
/* 1694 */           this.keyBinds.remove(it.getKey());
/*      */           break;
/*      */         } 
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void deleteAllBindings(ActionClass binding) {
/* 1703 */     List<Integer> toRemove = new ArrayList<>();
/* 1704 */     for (Map.Entry<Integer, KeyBinding> it : this.keyBinds.entrySet()) {
/*      */       
/* 1706 */       KeyBinding keyBinding = it.getValue();
/* 1707 */       if (keyBinding != null)
/*      */       {
/* 1709 */         if (keyBinding.action == binding)
/*      */         {
/* 1711 */           toRemove.add(it.getKey());
/*      */         }
/*      */       }
/*      */     } 
/*      */     
/* 1716 */     for (Integer i : toRemove)
/*      */     {
/* 1718 */       this.keyBinds.remove(i);
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   private ArrayList<String> getKeysForAction(String action) {
/* 1724 */     ArrayList<String> keys = new ArrayList<>();
/* 1725 */     for (KeyBinding bind : this.keyBinds.values()) {
/*      */       
/* 1727 */       if (action.equalsIgnoreCase(bind.getStrCommand()))
/* 1728 */         keys.add(bind.getStrName()); 
/*      */     } 
/* 1730 */     return keys;
/*      */   }
/*      */ 
/*      */   
/*      */   public KeyBinding getCurrentBinding(int keyCode) {
/* 1735 */     int metaCode = getMetaCode(keyCode, this.world.getPlayer().isShiftDown(), this.world.getPlayer().isAltDown(), this.world
/* 1736 */         .getPlayer().isControlDown());
/* 1737 */     if (this.world.getWorldRenderer().isFreeCamera())
/*      */     {
/* 1739 */       metaCode = getMetaCode(keyCode, false, false, false);
/*      */     }
/* 1741 */     return getBinding(metaCode);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void removeKeybinding(String key, String modifier, String command) {
/* 1747 */     if (key.isEmpty()) {
/*      */       return;
/*      */     }
/*      */ 
/*      */ 
/*      */     
/* 1753 */     String keyToChange = "";
/* 1754 */     if (!modifier.isEmpty())
/*      */     {
/* 1756 */       keyToChange = keyToChange + modifier + "+";
/*      */     }
/* 1758 */     keyToChange = keyToChange + key;
/*      */ 
/*      */     
/* 1761 */     int keyCode = translateKeyString(keyToChange);
/* 1762 */     if (keyCode == 0) {
/*      */       
/* 1764 */       System.out.println("Invalid keybind '" + key + "'");
/*      */       
/*      */       return;
/*      */     } 
/*      */     
/* 1769 */     KeyBinding keybind = getBinding(keyCode);
/* 1770 */     if (keybind != null)
/*      */     {
/* 1772 */       if (keybind.strCommand.toUpperCase(Locale.ENGLISH).equals(command.toUpperCase(Locale.ENGLISH)))
/*      */       {
/* 1774 */         this.keyBinds.remove(Integer.valueOf(keyCode));
/*      */       }
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public String getFirstTemporaryBind(short id) {
/* 1781 */     for (Map.Entry<Integer, Short> entry : this.temporaryKeyBinds.entrySet()) {
/*      */       
/* 1783 */       if (((Short)entry.getValue()).shortValue() == id)
/*      */       {
/* 1785 */         return getKeyString(((Integer)entry.getKey()).intValue());
/*      */       }
/*      */     } 
/* 1788 */     return null;
/*      */   }
/*      */ 
/*      */   
/*      */   public void toggleStreamerMode() {
/* 1793 */     this.streamerMode = !this.streamerMode;
/* 1794 */     this.world.getHud().setStreamerMode(this.streamerMode);
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isStreamerMode() {
/* 1799 */     return this.streamerMode;
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\console\WurmConsole.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */