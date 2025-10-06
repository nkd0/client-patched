/*     */ package com.wurmonline.client.launcherfx;
/*     */ 
/*     */ import com.wurmonline.client.ClientProperties;
/*     */ import com.wurmonline.client.GameCrashedException;
/*     */ import com.wurmonline.client.WurmClientBase;
/*     */ import com.wurmonline.client.console.ConsoleListenerClass;
/*     */ import com.wurmonline.client.console.WurmConsoleOutputStream;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.startup.ServerBrowserFX;
/*     */ import com.wurmonline.client.steam.SteamHandler;
/*     */ import com.wurmonline.client.util.Computer;
/*     */ import com.wurmonline.shared.util.IoUtilities;
/*     */ import java.awt.image.BufferedImage;
/*     */ import java.io.BufferedReader;
/*     */ import java.io.File;
/*     */ import java.io.FileNotFoundException;
/*     */ import java.io.FileOutputStream;
/*     */ import java.io.FileReader;
/*     */ import java.io.OutputStream;
/*     */ import java.io.PrintStream;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
/*     */ import java.util.List;
/*     */ import javafx.application.Application;
/*     */ import javafx.embed.swing.SwingFXUtils;
/*     */ import javafx.event.Event;
/*     */ import javafx.event.EventTarget;
/*     */ import javafx.scene.Parent;
/*     */ import javafx.scene.Scene;
/*     */ import javafx.scene.control.Label;
/*     */ import javafx.scene.image.Image;
/*     */ import javafx.scene.image.ImageView;
/*     */ import javafx.scene.image.WritableImage;
/*     */ import javafx.scene.input.MouseButton;
/*     */ import javafx.scene.input.MouseEvent;
/*     */ import javafx.scene.input.TouchEvent;
/*     */ import javafx.scene.input.TouchPoint;
/*     */ import javafx.scene.layout.AnchorPane;
/*     */ import javafx.stage.Stage;
/*     */ import javafx.stage.StageStyle;
/*     */ import javax.swing.JFrame;
/*     */ import javax.swing.UIManager;
/*     */ 
/*     */ public final class WurmMain
/*     */   extends Application {
/*  46 */   public static final boolean IS_RELEASE = ClientProperties.IS_RELEASE.getProperty().getBooleanValue();
/*     */ 
/*     */   
/*  49 */   public static final boolean IS_TEST_CLIENT = ClientProperties.IS_TEST_CLIENT.getProperty().getBooleanValue();
/*  50 */   public static final boolean IS_TEST_UNSTABLE = ClientProperties.IS_UNSTABLE_CLIENT.getProperty().getBooleanValue();
/*     */   
/*  52 */   public static final boolean USES_TEST_SERVER = ClientProperties.isTest();
/*     */ 
/*     */   
/*     */   public static final String CLIENT_VERSION = "";
/*     */ 
/*     */   
/*     */   public static final boolean USES_TEST_PACKS = false;
/*     */ 
/*     */   
/*     */   public static final boolean USE_DEBUG_MODE = false;
/*     */ 
/*     */   
/*     */   private static final WurmConsoleOutputStream consoleOutputStream;
/*     */ 
/*     */   
/*     */   private static final ConsoleListenerClass consoleMemoryLogger;
/*     */   
/*     */   private static ConsoleListenerClass consoleFileLogger;
/*     */   
/*  71 */   static final List<String> consoleMemoryData = new ArrayList<>();
/*     */ 
/*     */   
/*  74 */   public static String serverIp = "";
/*     */   
/*  76 */   public static int serverPort = 3724;
/*     */ 
/*     */   
/*     */   private static WurmStage splash;
/*     */   
/*  81 */   public static String imageResources = "/com/wurmonline/client/images";
/*     */ 
/*     */   
/*     */   private static boolean firstLaunch = false;
/*     */ 
/*     */   
/*     */   private static boolean installed = false;
/*     */ 
/*     */   
/*     */   static {
/*  91 */     consoleOutputStream = new WurmConsoleOutputStream(System.out);
/*     */     
/*  93 */     consoleMemoryLogger = new ConsoleListenerClass()
/*     */       {
/*     */         
/*     */         public void consoleOutput(String s)
/*     */         {
/*  98 */           WurmMain.consoleMemoryData.add(s);
/*     */         }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*     */         public void consoleClosed() {}
/*     */       };
/* 108 */     consoleOutputStream.addCopy(consoleMemoryLogger);
/*     */ 
/*     */     
/* 111 */     PrintStream consoleOutputWrapper = new PrintStream((OutputStream)consoleOutputStream);
/*     */     
/* 113 */     System.setOut(consoleOutputWrapper);
/* 114 */     System.setErr(consoleOutputWrapper);
/*     */   }
/*     */   
/*     */   public static void main(String[] args) {
/* 118 */     System.out.println("java.library.path: " + System.getProperty("java.library.path"));
/*     */     
/* 120 */     new JFrame();
/*     */     
/*     */     try {
/* 123 */       launch(args);
/* 124 */     } catch (Exception e) {
/*     */       
/* 126 */       System.out.println(e.getMessage());
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void start(Stage primaryStage) throws Exception {
/* 133 */     List<String> args = getParameters().getRaw();
/*     */     
/* 135 */     String SteamServerConnectionString = null;
/* 136 */     for (int i = 0; i < args.size(); i++) {
/*     */       
/* 138 */       String argString = args.get(i);
/* 139 */       if (argString != null)
/*     */       {
/*     */         
/* 142 */         if (argString.contains("+connect"))
/*     */         {
/* 144 */           SteamServerConnectionString = argString;
/*     */         }
/*     */       }
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 153 */       if (Options.USE_DEV_DEBUG) {
/* 154 */         System.out.println("\t************************************************************");
/* 155 */         System.out.println("                 Developer Debug Mode");
/* 156 */         System.out.println("\t************************************************************");
/* 157 */         System.out.println();
/*     */       } 
/*     */       
/* 160 */       logSystemInfo();
/*     */       
/*     */       try {
/* 163 */         if (System.getProperty("os.name").contains("Windows")) {
/* 164 */           UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
/*     */         } else {
/*     */           
/* 167 */           UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
/*     */         } 
/* 169 */       } catch (Exception e) {
/* 170 */         System.out.println("Could not setup system L&F, proceding with default.");
/* 171 */         e.printStackTrace();
/*     */       } 
/*     */       
/* 174 */       if (WurmClientBase.steamHandler == null)
/*     */       {
/* 176 */         WurmClientBase.steamHandler = new SteamHandler();
/*     */       }
/*     */ 
/*     */       
/* 180 */       SteamHandler.SteamInitializeResults steamInitializeResults = WurmClientBase.steamHandler.initializeSteam();
/*     */       
/* 182 */       if (steamInitializeResults == SteamHandler.SteamInitializeResults.SteamisNotRunningNeedToRestart) {
/*     */ 
/*     */         
/* 185 */         WurmClientBase.performShutdown();
/*     */       }
/* 187 */       else if (steamInitializeResults == SteamHandler.SteamInitializeResults.SteamApiFailed) {
/*     */ 
/*     */         
/* 190 */         throw new Throwable("Could not start SteamApi Shutting down (Steam is not Running)");
/*     */       } 
/*     */       
/* 193 */       prepareLaunch(SteamServerConnectionString);
/*     */     }
/* 195 */     catch (Throwable e) {
/*     */       
/* 197 */       WurmClientBase.processError(e, "while setting up login");
/*     */     }
/*     */     finally {
/*     */       
/* 201 */       System.out.println(">>> Main thread exiting.");
/*     */     } 
/*     */   }
/*     */   
/*     */   private void prepareLaunch(String SteamServerConnectionString) {
/*     */     Label label;
/* 207 */     splash = new WurmStage();
/* 208 */     splash.setTitle("Wurm Startup ");
/* 209 */     splash.addEventFilter(TouchEvent.ANY, event -> {
/*     */           event.consume();
/*     */           
/*     */           TouchPoint touchPoint = event.getTouchPoint();
/*     */           
/*     */           int clickCount = 1;
/*     */           
/*     */           MouseEvent mouseEvent = new MouseEvent(event.getSource(), event.getTarget(), MouseEvent.MOUSE_CLICKED, touchPoint.getX(), touchPoint.getY(), touchPoint.getScreenX(), touchPoint.getScreenY(), MouseButton.PRIMARY, clickCount, false, false, false, false, true, false, false, true, false, false, null);
/*     */           
/*     */           Scene yourScene = splash.getScene();
/*     */           
/*     */           Event.fireEvent((EventTarget)yourScene.getRoot(), (Event)mouseEvent);
/*     */         });
/*     */     
/* 223 */     splash.initStyle(StageStyle.UNDECORATED);
/* 224 */     splash.setAlwaysOnTop(true);
/*     */     
/* 226 */     BufferedImage img = Computer.loadIcon("/wurm_banner.jpg");
/*     */     
/* 228 */     if (img != null) {
/* 229 */       WritableImage imgFX = new WritableImage(img.getWidth(), img.getHeight());
/* 230 */       ImageView imageView = new ImageView((Image)SwingFXUtils.toFXImage(img, imgFX));
/*     */     }
/*     */     else {
/*     */       
/* 234 */       label = new Label("Starting wurm...");
/*     */     } 
/*     */     
/* 237 */     AnchorPane panel = new AnchorPane();
/* 238 */     panel.getChildren().add(label);
/*     */     
/* 240 */     Scene scene = new Scene((Parent)panel, 320.0D, 160.0D);
/* 241 */     splash.setScene(scene);
/* 242 */     splash.show();
/* 243 */     ServerBrowserFX serverBrowser = new ServerBrowserFX(this, () -> splash.hide());
/* 244 */     serverBrowser.show();
/* 245 */     WurmClientBase.steamHandler.setServerBrowserFX(serverBrowser);
/* 246 */     if (SteamServerConnectionString != null)
/*     */     {
/* 248 */       WurmClientBase.steamHandler.ConnectToServerConvert(SteamServerConnectionString, true);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   private static final void logSystemInfo() {
/* 254 */     System.out.println("Time is " + (new Date()).toString());
/* 255 */     System.out.println("Running client version ");
/* 256 */     System.out.println();
/* 257 */     System.out.println("=== System information ===");
/* 258 */     String cleanPath = Computer.filterUsername(System.getProperty("user.dir"));
/* 259 */     System.out.println("Executing from " + cleanPath + System.getProperty("file.separator"));
/* 260 */     System.out.println("Operating system: " + System.getProperty("os.name") + " (arch: " + System.getProperty("os.arch") + ", version: " + 
/* 261 */         System.getProperty("os.version") + ")");
/* 262 */     System.out.println("Java version: " + System.getProperty("java.version") + " (" + System.getProperty("java.vendor") + ") <" + 
/* 263 */         System.getProperty("java.vendor.url") + ">");
/* 264 */     System.out.println("Jvm version: " + System.getProperty("java.vm.version") + " (" + 
/* 265 */         System.getProperty("java.vm.vendor") + ") [" + System.getProperty("java.vm.name") + "]");
/* 266 */     System.out.println("Available CPUs: " + Runtime.getRuntime().availableProcessors());
/* 267 */     System.out.println();
/*     */   }
/*     */ 
/*     */   
/*     */   public static boolean isFirstLaunch() {
/* 272 */     return firstLaunch;
/*     */   }
/*     */ 
/*     */   
/*     */   public static final WurmConsoleOutputStream getConsoleOutputStream() {
/* 277 */     return consoleOutputStream;
/*     */   }
/*     */ 
/*     */   
/*     */   public static final String getLogContents() {
/* 282 */     StringBuilder report = new StringBuilder();
/* 283 */     if (consoleFileLogger != null) {
/*     */       
/* 285 */       File consoleLogFile = WurmClientBase.getProfileManager().getConsoleLog();
/*     */       
/* 287 */       BufferedReader br = null;
/*     */       
/*     */       try {
/* 290 */         br = new BufferedReader(new FileReader(consoleLogFile));
/* 291 */         report.append("Contents of console.log:\n");
/*     */         String line;
/* 293 */         while ((line = br.readLine()) != null)
/*     */         {
/* 295 */           report.append(line).append("\n");
/*     */         }
/*     */       }
/* 298 */       catch (Exception e) {
/*     */         
/* 300 */         report.append("Failed to open console.log.\n");
/* 301 */         report.append("If you want to manually open it, it's located at ").append(consoleLogFile);
/*     */       }
/*     */       finally {
/*     */         
/* 305 */         IoUtilities.closeClosable(br);
/*     */       }
/*     */     
/*     */     } else {
/*     */       
/* 310 */       report.append("Contents of temporary launch log:\n");
/* 311 */       for (String s : consoleMemoryData)
/*     */       {
/* 313 */         report.append(s).append("\n");
/*     */       }
/*     */     } 
/* 316 */     return report.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void logToFile(File consoleLogFile) {
/*     */     final PrintStream ps;
/* 323 */     if (consoleFileLogger != null) {
/* 324 */       throw GameCrashedException.forFailure("Bug in client");
/*     */     }
/* 326 */     System.out.println();
/* 327 */     System.out.println("Preparing to enable console logging.");
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 332 */       ps = new PrintStream(new FileOutputStream(consoleLogFile));
/*     */     }
/* 334 */     catch (FileNotFoundException e) {
/*     */       
/* 336 */       e.printStackTrace();
/* 337 */       System.out.println("Failed to open " + consoleLogFile);
/* 338 */       System.out.println("Will continue with in-memory logging instead.");
/*     */       
/*     */       return;
/*     */     } 
/* 342 */     if (consoleFileLogger != null) {
/* 343 */       consoleFileLogger.consoleClosed();
/*     */     }
/* 345 */     consoleFileLogger = new ConsoleListenerClass()
/*     */       {
/*     */         
/*     */         public void consoleOutput(String s)
/*     */         {
/* 350 */           ps.println(s);
/*     */         }
/*     */ 
/*     */ 
/*     */         
/*     */         public void consoleClosed() {
/* 356 */           ps.close();
/*     */         }
/*     */       };
/*     */ 
/*     */     
/* 361 */     consoleOutputStream.addCopy(consoleFileLogger);
/* 362 */     consoleOutputStream.removeCopy(consoleMemoryLogger);
/*     */ 
/*     */ 
/*     */     
/* 366 */     for (String s : consoleMemoryData)
/*     */     {
/* 368 */       consoleFileLogger.consoleOutput(s);
/*     */     }
/*     */     
/* 371 */     consoleMemoryData.clear();
/*     */     
/* 373 */     String cleanPath = Computer.filterUsername(consoleLogFile.toString());
/* 374 */     System.out.println("Now logging to " + cleanPath);
/*     */   }
/*     */ 
/*     */   
/*     */   public static String getServerIp() {
/* 379 */     return serverIp;
/*     */   }
/*     */ 
/*     */   
/*     */   public static int getServerPort() {
/* 384 */     return serverPort;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\launcherfx\WurmMain.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */