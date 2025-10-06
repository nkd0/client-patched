/*     */ package com.wurmonline.client;
/*     */ 
/*     */ import com.wurmonline.client.debug.Debugs;
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.client.launcherfx.WurmMain;
/*     */ import com.wurmonline.client.launcherfx.WurmStage;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.settings.Profile;
/*     */ import com.wurmonline.client.util.BufferUtil;
/*     */ import com.wurmonline.client.util.GLHelper;
/*     */ import de.matthiasmann.twl.utils.PNGDecoder;
/*     */ import java.awt.Dimension;
/*     */ import java.awt.Frame;
/*     */ import java.awt.GraphicsDevice;
/*     */ import java.awt.GraphicsEnvironment;
/*     */ import java.awt.Insets;
/*     */ import java.awt.Point;
/*     */ import java.awt.Rectangle;
/*     */ import java.awt.Toolkit;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Arrays;
/*     */ import java.util.Comparator;
/*     */ import java.util.List;
/*     */ import javax.swing.JFrame;
/*     */ import org.lwjgl.LWJGLException;
/*     */ import org.lwjgl.input.Keyboard;
/*     */ import org.lwjgl.input.Mouse;
/*     */ import org.lwjgl.opengl.Display;
/*     */ import org.lwjgl.opengl.DisplayMode;
/*     */ import org.lwjgl.opengl.PixelFormat;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class LwjglClient
/*     */ {
/*  42 */   private final List<PixelFormat> pixelFormats = new ArrayList<>();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static GraphicsDevice startDevice;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static final class DisplayModeComparator
/*     */     implements Comparator<DisplayMode>
/*     */   {
/*     */     public int compare(DisplayMode o1, DisplayMode o2) {
/*  59 */       int cDiff = o2.getBitsPerPixel() - o1.getBitsPerPixel();
/*  60 */       if (cDiff != 0)
/*  61 */         return cDiff; 
/*  62 */       int fDiff = o2.getFrequency() - o1.getFrequency();
/*  63 */       if (fDiff != 0)
/*  64 */         return fDiff; 
/*  65 */       return 0;
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void initWindow() {
/*  76 */     int bpp = Display.getDesktopDisplayMode().getBitsPerPixel();
/*  77 */     int samplesSetting = Options.antialiasSampleLevel.value();
/*  78 */     int samples = (samplesSetting > 0) ? (1 << samplesSetting) : 0;
/*  79 */     while (samples > 1) {
/*     */ 
/*     */       
/*  82 */       this.pixelFormats.add(new PixelFormat(bpp, 0, 24, 0, samples));
/*  83 */       samples /= 2;
/*     */     } 
/*     */     
/*  86 */     this.pixelFormats.add(new PixelFormat(bpp, 0, 24, 0, 0));
/*     */     
/*  88 */     this.pixelFormats.add(new PixelFormat());
/*     */ 
/*     */     
/*     */     try {
/*  92 */       Display.setTitle("(" + Profile.getProfile().getPlayer() + ") Wurm Unlimited " + "");
/*  93 */       Display.setFullscreen(Options.screenSettings.fullscreen);
/*  94 */       Display.setIcon(loadIcons());
/*     */       
/*  96 */       if (Options.screenSettings.fullscreen) {
/*     */         
/*  98 */         initFullscreen();
/*     */       }
/*     */       else {
/*     */         
/* 102 */         initRegular();
/*     */       } 
/*     */       
/* 105 */       System.out.printf("Using LWJGL display %s (%b)\n\n", new Object[] { str(Display.getDisplayMode()), 
/* 106 */             Boolean.valueOf(Display.isFullscreen()) });
/* 107 */       Display.setVSyncEnabled(Options.vsyncEnabled.value());
/*     */       
/* 109 */       Keyboard.create();
/* 110 */       Mouse.create();
/*     */     }
/* 112 */     catch (LWJGLException e) {
/*     */       
/* 114 */       throw GameCrashedException.forCrash("Unexpected problem setting up display.", e);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private ByteBuffer[] loadIcons() {
/* 120 */     String[] iconNames = WurmStage.getIconNames();
/* 121 */     ByteBuffer[] icons = new ByteBuffer[iconNames.length];
/* 122 */     for (int i = 0; i < iconNames.length; i++) {
/*     */ 
/*     */       
/*     */       try {
/* 126 */         InputStream is = WurmClientBase.class.getResourceAsStream(WurmMain.imageResources + iconNames[i]);
/* 127 */         PNGDecoder decoder = new PNGDecoder(is);
/* 128 */         ByteBuffer buf = BufferUtil.newByteBuffer(decoder.getWidth() * decoder.getHeight() * 4);
/* 129 */         decoder.decode(buf, decoder.getWidth() * 4, PNGDecoder.Format.RGBA);
/* 130 */         buf.flip();
/* 131 */         icons[i] = buf;
/*     */       }
/* 133 */       catch (IOException e) {
/*     */         
/* 135 */         GameCrashedException.forFailure("Bad icon, internal data corrupted?", e);
/*     */       } 
/*     */     } 
/* 138 */     return icons;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateWindow() {
/*     */     try {
/* 145 */       int w = Options.screenSettings.width;
/* 146 */       int h = Options.screenSettings.height;
/* 147 */       boolean maximizedWindow = (w == 0 && h == 0);
/*     */       
/* 149 */       if (Options.screenSettings.fullscreen)
/*     */       {
/* 151 */         int freq = Options.screenSettings.hz;
/* 152 */         DisplayMode[] displayModes = Display.getAvailableDisplayModes();
/* 153 */         List<DisplayMode> candidates = new ArrayList<>();
/* 154 */         DisplayMode exactMatch = null;
/* 155 */         for (DisplayMode candidate : displayModes) {
/*     */           
/* 157 */           if (candidate.getHeight() == h && candidate.getWidth() == w) {
/*     */             
/* 159 */             candidates.add(candidate);
/* 160 */             if (candidate.getFrequency() == freq)
/*     */             {
/* 162 */               exactMatch = candidate;
/*     */             }
/*     */           } 
/*     */         } 
/*     */         
/* 167 */         if (exactMatch == null)
/*     */         {
/* 169 */           exactMatch = candidates.remove(candidates.size() - 1);
/*     */         }
/*     */         
/* 172 */         LWJGLException error = null;
/* 173 */         for (DisplayMode candidate : candidates) {
/*     */ 
/*     */           
/*     */           try {
/* 177 */             Display.setDisplayModeAndFullscreen(candidate);
/* 178 */             error = null;
/*     */             
/*     */             break;
/* 181 */           } catch (LWJGLException e) {
/*     */             
/* 183 */             error = e;
/*     */           } 
/*     */         } 
/*     */         
/* 187 */         if (error != null)
/*     */         {
/* 189 */           throw error;
/*     */         }
/*     */       }
/*     */       else
/*     */       {
/* 194 */         Point windowLocation = null;
/* 195 */         if (Options.screenSettings.maximized) {
/*     */           
/* 197 */           System.setProperty("org.lwjgl.opengl.Window.undecorated", "true");
/*     */           
/* 199 */           Rectangle windowSizeAndPosition = getWindowedFullscreenSizeAndPosition();
/*     */           
/* 201 */           w = windowSizeAndPosition.width;
/* 202 */           h = windowSizeAndPosition.height;
/*     */           
/* 204 */           windowLocation = new Point(windowSizeAndPosition.x, windowSizeAndPosition.y);
/*     */         }
/*     */         else {
/*     */           
/* 208 */           System.setProperty("org.lwjgl.opengl.Window.undecorated", "false");
/*     */         } 
/*     */         
/* 211 */         if (Options.screenSettings.resizable && maximizedWindow) {
/*     */           
/* 213 */           Rectangle windowSize = getMaximizedWindowSize();
/* 214 */           w = windowSize.width;
/* 215 */           h = windowSize.height;
/*     */         } 
/*     */         
/* 218 */         Display.setDisplayMode(new DisplayMode(w, h));
/* 219 */         Display.setResizable(Options.screenSettings.resizable);
/*     */         
/* 221 */         if (windowLocation != null)
/*     */         {
/* 223 */           Display.setLocation((int)windowLocation.getX(), (int)windowLocation.getY());
/*     */         }
/*     */       }
/*     */     
/* 227 */     } catch (LWJGLException e) {
/*     */       
/* 229 */       System.out.println("Could not change display mode");
/* 230 */       e.printStackTrace();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void initFullscreen() {
/*     */     DisplayMode[] displayModes;
/*     */     LWJGLException lWJGLException;
/*     */     try {
/* 240 */       displayModes = Display.getAvailableDisplayModes();
/*     */     }
/* 242 */     catch (LWJGLException e) {
/*     */       
/* 244 */       throw GameCrashedException.forCrash("Could not fetch display modes.", e);
/*     */     } 
/*     */     
/* 247 */     int screenWidth = Options.screenSettings.width;
/* 248 */     int screenHeight = Options.screenSettings.height;
/* 249 */     List<DisplayMode> candidateList = new ArrayList<>();
/* 250 */     for (DisplayMode displayMode : displayModes) {
/*     */       
/* 252 */       if (displayMode.getHeight() == screenHeight && displayMode.getWidth() == screenWidth)
/*     */       {
/* 254 */         candidateList.add(displayMode);
/*     */       }
/*     */     } 
/*     */     
/* 258 */     if (candidateList.isEmpty()) {
/*     */ 
/*     */       
/* 261 */       System.out.println("Enumerating available display modes...");
/* 262 */       for (DisplayMode displayMode : displayModes) {
/*     */         
/* 264 */         System.out.printf("Found mode: %s\n", new Object[] { str(displayMode) });
/*     */       } 
/* 266 */       System.out.println("Wanted mode: " + Options.screenSettings.toString());
/* 267 */       throw GameCrashedException.forCrash("Couldn't find display mode with selected width and height.");
/*     */     } 
/*     */     
/* 270 */     DisplayMode[] candidateModes = candidateList.<DisplayMode>toArray(new DisplayMode[candidateList.size()]);
/* 271 */     Arrays.sort(candidateModes, new DisplayModeComparator());
/* 272 */     Exception exampleError = null;
/*     */     
/* 274 */     for (DisplayMode displayMode : candidateModes) {
/*     */       
/* 276 */       for (PixelFormat pixelFormat : this.pixelFormats) {
/*     */ 
/*     */         
/*     */         try {
/* 280 */           Display.setDisplayMode(displayMode);
/* 281 */           Display.create(pixelFormat);
/* 282 */           exampleError = null;
/*     */           
/*     */           break;
/* 285 */         } catch (LWJGLException e) {
/*     */           
/* 287 */           System.out.printf("Failed to create display: %s (%b), depth=%d, samples=%d\n", new Object[] {
/* 288 */                 str(displayMode), 
/* 289 */                 Boolean.valueOf(Display.isFullscreen()), 
/* 290 */                 Integer.valueOf(pixelFormat.getDepthBits()), 
/* 291 */                 Integer.valueOf(pixelFormat.getSamples()) });
/* 292 */           lWJGLException = e;
/*     */         } 
/*     */       } 
/*     */       
/* 296 */       if (lWJGLException == null) {
/*     */         break;
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 302 */     if (lWJGLException != null) {
/*     */ 
/*     */       
/* 305 */       System.out.println("Enumerating candidate display modes...");
/* 306 */       for (DisplayMode displayMode : candidateModes) {
/*     */         
/* 308 */         System.out.printf("Found mode: %s\n", new Object[] { str(displayMode) });
/*     */       } 
/* 310 */       System.out.println("Wanted mode: " + Options.screenSettings.toString());
/* 311 */       throw GameCrashedException.forCrash("Could not create display with selected width and height.", lWJGLException);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private Rectangle getWindowedFullscreenSizeAndPosition() {
/* 318 */     Rectangle result = new Rectangle();
/*     */     
/* 320 */     result.x = 0;
/* 321 */     result.y = 0;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 328 */     Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();
/*     */     
/* 330 */     result.width = screen.width;
/* 331 */     result.height = screen.height;
/*     */     
/* 333 */     GraphicsEnvironment graphicsEnvironment = GraphicsEnvironment.getLocalGraphicsEnvironment();
/* 334 */     if (graphicsEnvironment != null) {
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 339 */       GraphicsDevice[] devices = graphicsEnvironment.getScreenDevices();
/* 340 */       for (GraphicsDevice d : devices) {
/*     */ 
/*     */         
/* 343 */         if (startDevice == d) {
/*     */ 
/*     */           
/* 346 */           int defaultWidth = d.getDisplayMode().getWidth();
/* 347 */           int defaultHeight = d.getDisplayMode().getHeight();
/*     */           
/* 349 */           if (defaultWidth > 0 && defaultHeight > 0) {
/*     */             
/* 351 */             result.width = defaultWidth;
/* 352 */             result.height = defaultHeight;
/*     */           } 
/*     */ 
/*     */           
/* 356 */           Rectangle bounds = d.getDefaultConfiguration().getBounds();
/* 357 */           if (bounds != null) {
/*     */             
/* 359 */             result.x = (bounds.getLocation()).x;
/* 360 */             result.y = (bounds.getLocation()).y;
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/* 365 */     return result;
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
/*     */ 
/*     */   
/*     */   private Rectangle getMaximizedWindowSize() {
/* 380 */     Frame frame = new JFrame("Wurm Unlimited Maximized Size Detection", startDevice.getDefaultConfiguration());
/* 381 */     frame.pack();
/* 382 */     frame.setExtendedState(6);
/* 383 */     frame.setVisible(true);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 389 */       Thread.sleep(100L);
/*     */     }
/* 391 */     catch (InterruptedException interruptedException) {}
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 396 */     Insets insets = frame.getInsets();
/* 397 */     int maxWidth = frame.getWidth() - insets.left - insets.right;
/* 398 */     int maxHeight = frame.getHeight() - insets.top - insets.bottom;
/* 399 */     frame.setVisible(false);
/* 400 */     frame.dispose();
/*     */     
/* 402 */     return new Rectangle(maxWidth, maxHeight);
/*     */   }
/*     */   private void initRegular() {
/*     */     int screenWidth, screenHeight;
/*     */     LWJGLException lWJGLException;
/* 407 */     Point windowLocation = null;
/*     */ 
/*     */     
/* 410 */     boolean maximizedWindow = (Options.screenSettings.width == 0 && Options.screenSettings.height == 0);
/*     */ 
/*     */     
/* 413 */     if (Options.screenSettings.maximized) {
/*     */       
/* 415 */       System.setProperty("org.lwjgl.opengl.Window.undecorated", "true");
/*     */       
/* 417 */       Rectangle windowSizeAndPosition = getWindowedFullscreenSizeAndPosition();
/*     */       
/* 419 */       screenWidth = windowSizeAndPosition.width;
/* 420 */       screenHeight = windowSizeAndPosition.height;
/*     */       
/* 422 */       windowLocation = new Point(windowSizeAndPosition.x, windowSizeAndPosition.y);
/*     */     }
/* 424 */     else if (Options.screenSettings.resizable && maximizedWindow) {
/*     */       
/* 426 */       Rectangle windowSize = getMaximizedWindowSize();
/* 427 */       screenWidth = windowSize.width;
/* 428 */       screenHeight = windowSize.height;
/*     */     }
/*     */     else {
/*     */       
/* 432 */       screenWidth = Options.screenSettings.width;
/* 433 */       screenHeight = Options.screenSettings.height;
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 439 */       Display.setDisplayMode(new DisplayMode(screenWidth, screenHeight));
/* 440 */       if (Options.screenSettings.resizable)
/*     */       {
/* 442 */         Display.setResizable(true);
/*     */       }
/*     */     }
/* 445 */     catch (LWJGLException e) {
/*     */       
/* 447 */       throw GameCrashedException.forCrash("Could not set display mode.", lWJGLException);
/*     */     } 
/*     */     
/* 450 */     Exception exampleError = null;
/* 451 */     int max_retries = 4;
/*     */     
/* 453 */     for (int retry = 1; retry <= 4; ) {
/*     */       
/* 455 */       for (PixelFormat pixelFormat : this.pixelFormats) {
/*     */ 
/*     */         
/*     */         try {
/* 459 */           Display.create(pixelFormat);
/* 460 */           exampleError = null;
/*     */           
/*     */           break;
/* 463 */         } catch (LWJGLException e) {
/*     */           
/* 465 */           lWJGLException = e;
/* 466 */           System.out.println("Failed to create window (Depth=" + pixelFormat
/* 467 */               .getDepthBits() + ", AA level=" + pixelFormat
/* 468 */               .getSamples() + ")");
/*     */         } 
/*     */       } 
/*     */       
/* 472 */       if (windowLocation != null)
/*     */       {
/* 474 */         Display.setLocation((int)windowLocation.getX(), (int)windowLocation.getY());
/*     */       }
/*     */       
/* 477 */       if (lWJGLException != null) {
/*     */ 
/*     */         
/* 480 */         System.out.printf("Retrying main resolution (%d/%d)\n", new Object[] { Integer.valueOf(retry), Integer.valueOf(4) });
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*     */         try {
/* 486 */           Thread.sleep(100L);
/*     */         }
/* 488 */         catch (InterruptedException interruptedException) {}
/*     */ 
/*     */ 
/*     */         
/*     */         retry++;
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 498 */     if (lWJGLException != null) {
/*     */       
/* 500 */       DisplayMode displayMode = Display.getDisplayMode();
/* 501 */       System.out.printf("Failed to create display: %s (%b)\n", new Object[] { str(displayMode), Boolean.valueOf(Display.isFullscreen()) });
/* 502 */       System.out.println("Wanted mode: " + Options.screenSettings.toString());
/* 503 */       throw GameCrashedException.forCrash("Could not create window with selected width and height.", lWJGLException);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void update() {
/* 512 */     Debugs.beginDebugTimer(Debugs.DISPLAY_UPDATE);
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 517 */       if (Options.logGLErrors.value())
/* 518 */         GLHelper.checkGlError("Frame end"); 
/* 519 */       Display.update();
/*     */     }
/* 521 */     catch (RuntimeException e) {
/*     */       
/* 523 */       e.printStackTrace();
/*     */     } 
/* 525 */     Debugs.endDebugTimer(Debugs.DISPLAY_UPDATE);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getWidth() {
/* 530 */     return Display.getWidth();
/*     */   }
/*     */ 
/*     */   
/*     */   public int getHeight() {
/* 535 */     return Display.getHeight();
/*     */   }
/*     */ 
/*     */   
/*     */   private String str(DisplayMode displayMode) {
/* 540 */     return String.format("%d:%d:%d:%d", new Object[] { Integer.valueOf(displayMode.getWidth()), Integer.valueOf(displayMode.getHeight()), 
/* 541 */           Integer.valueOf(displayMode.getBitsPerPixel()), Integer.valueOf(displayMode.getFrequency()) });
/*     */   }
/*     */ 
/*     */   
/*     */   WurmEventHandler createEventHandler(World world) {
/* 546 */     WurmEventHandler newEventHandler = new WurmEventHandler(world, this);
/*     */     
/* 548 */     return newEventHandler;
/*     */   }
/*     */ 
/*     */   
/*     */   boolean wantsQuit() {
/* 553 */     return Display.isCloseRequested();
/*     */   }
/*     */ 
/*     */   
/*     */   void destroyWindow() {
/* 558 */     System.err.println("Destroying game window");
/*     */     
/* 560 */     Display.destroy();
/*     */   }
/*     */ 
/*     */   
/*     */   boolean isMinimized() {
/* 565 */     return !Display.isVisible();
/*     */   }
/*     */ 
/*     */   
/*     */   boolean hasFocus() {
/* 570 */     return Display.isActive();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void makeContextCurrent() {
/*     */     while (true) {
/*     */       try {
/* 579 */         Display.makeCurrent();
/*     */         
/*     */         break;
/* 582 */       } catch (LWJGLException e) {
/*     */         
/* 584 */         e.printStackTrace();
/* 585 */         Thread.yield();
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void releaseContext() {
/*     */     while (true) {
/*     */       try {
/* 596 */         Display.releaseContext();
/*     */         
/*     */         break;
/* 599 */       } catch (LWJGLException e) {
/*     */         
/* 601 */         e.printStackTrace();
/* 602 */         Thread.yield();
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void setStartupDevice(GraphicsDevice device) {
/* 615 */     startDevice = device;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\LwjglClient.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */