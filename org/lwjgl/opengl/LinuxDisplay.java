/*      */ package org.lwjgl.opengl;
/*      */ 
/*      */ import java.awt.Canvas;
/*      */ import java.awt.event.FocusEvent;
/*      */ import java.awt.event.FocusListener;
/*      */ import java.io.BufferedReader;
/*      */ import java.io.IOException;
/*      */ import java.io.InputStreamReader;
/*      */ import java.nio.ByteBuffer;
/*      */ import java.nio.ByteOrder;
/*      */ import java.nio.FloatBuffer;
/*      */ import java.nio.IntBuffer;
/*      */ import java.security.AccessController;
/*      */ import java.security.PrivilegedAction;
/*      */ import java.util.ArrayList;
/*      */ import java.util.List;
/*      */ import org.lwjgl.BufferUtils;
/*      */ import org.lwjgl.LWJGLException;
/*      */ import org.lwjgl.LWJGLUtil;
/*      */ import org.lwjgl.MemoryUtil;
/*      */ import org.lwjgl.opengles.GLContext;
/*      */ import org.lwjgl.opengles.PixelFormat;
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
/*      */ final class LinuxDisplay
/*      */   implements DisplayImplementation
/*      */ {
/*      */   public static final int CurrentTime = 0;
/*      */   public static final int GrabSuccess = 0;
/*      */   public static final int AutoRepeatModeOff = 0;
/*      */   public static final int AutoRepeatModeOn = 1;
/*      */   public static final int AutoRepeatModeDefault = 2;
/*      */   public static final int None = 0;
/*      */   private static final int KeyPressMask = 1;
/*      */   private static final int KeyReleaseMask = 2;
/*      */   private static final int ButtonPressMask = 4;
/*      */   private static final int ButtonReleaseMask = 8;
/*      */   private static final int NotifyAncestor = 0;
/*      */   private static final int NotifyNonlinear = 3;
/*      */   private static final int NotifyPointer = 5;
/*      */   private static final int NotifyPointerRoot = 6;
/*      */   private static final int NotifyDetailNone = 7;
/*      */   private static final int SetModeInsert = 0;
/*      */   private static final int SaveSetRoot = 1;
/*      */   private static final int SaveSetUnmap = 1;
/*      */   private static final int X_SetInputFocus = 42;
/*      */   private static final int FULLSCREEN_LEGACY = 1;
/*      */   private static final int FULLSCREEN_NETWM = 2;
/*      */   private static final int WINDOWED = 3;
/*   98 */   private static int current_window_mode = 3;
/*      */   
/*      */   private static final int XRANDR = 10;
/*      */   
/*      */   private static final int XF86VIDMODE = 11;
/*      */   
/*      */   private static final int NONE = 12;
/*      */   
/*      */   private static long display;
/*      */   
/*      */   private static long current_window;
/*      */   
/*      */   private static long saved_error_handler;
/*      */   
/*      */   private static int display_connection_usage_count;
/*  113 */   private final LinuxEvent event_buffer = new LinuxEvent();
/*  114 */   private final LinuxEvent tmp_event_buffer = new LinuxEvent();
/*      */ 
/*      */   
/*  117 */   private int current_displaymode_extension = 12;
/*      */   
/*      */   private long delete_atom;
/*      */   
/*      */   private PeerInfo peer_info;
/*      */   
/*      */   private ByteBuffer saved_gamma;
/*      */   
/*      */   private ByteBuffer current_gamma;
/*      */   
/*      */   private DisplayMode saved_mode;
/*      */   
/*      */   private DisplayMode current_mode;
/*      */   
/*      */   private XRandR.Screen[] savedXrandrConfig;
/*      */   
/*      */   private boolean keyboard_grabbed;
/*      */   
/*      */   private boolean pointer_grabbed;
/*      */   
/*      */   private boolean input_released;
/*      */   
/*      */   private boolean grab;
/*      */   private boolean focused;
/*      */   private boolean minimized;
/*      */   private boolean dirty;
/*      */   private boolean close_requested;
/*      */   private long current_cursor;
/*      */   private long blank_cursor;
/*      */   private boolean mouseInside = true;
/*      */   private boolean resizable;
/*      */   private boolean resized;
/*      */   private int window_x;
/*      */   private int window_y;
/*      */   private int window_width;
/*      */   private int window_height;
/*      */   private Canvas parent;
/*      */   private long parent_window;
/*      */   private static boolean xembedded;
/*      */   private long parent_proxy_focus_window;
/*      */   private boolean parent_focused;
/*      */   private boolean parent_focus_changed;
/*  159 */   private long last_window_focus = 0L;
/*      */   
/*      */   private LinuxKeyboard keyboard;
/*      */   
/*      */   private LinuxMouse mouse;
/*      */   private String wm_class;
/*      */   
/*  166 */   private final FocusListener focus_listener = new FocusListener() {
/*      */       public void focusGained(FocusEvent e) {
/*  168 */         synchronized (GlobalLock.lock) {
/*  169 */           LinuxDisplay.this.parent_focused = true;
/*  170 */           LinuxDisplay.this.parent_focus_changed = true;
/*      */         } 
/*      */       }
/*      */       public void focusLost(FocusEvent e) {
/*  174 */         synchronized (GlobalLock.lock) {
/*  175 */           LinuxDisplay.this.parent_focused = false;
/*  176 */           LinuxDisplay.this.parent_focus_changed = true;
/*      */         } 
/*      */       }
/*      */     };
/*      */   
/*      */   private static ByteBuffer getCurrentGammaRamp() throws LWJGLException {
/*  182 */     lockAWT();
/*      */     try {
/*  184 */       incDisplay();
/*      */ 
/*      */ 
/*      */     
/*      */     }
/*      */     finally {
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  194 */       unlockAWT();
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private static int getBestDisplayModeExtension() {
/*      */     int result;
/*  201 */     if (isXrandrSupported()) {
/*  202 */       LWJGLUtil.log("Using Xrandr for display mode switching");
/*  203 */       result = 10;
/*  204 */     } else if (isXF86VidModeSupported()) {
/*  205 */       LWJGLUtil.log("Using XF86VidMode for display mode switching");
/*  206 */       result = 11;
/*      */     } else {
/*  208 */       LWJGLUtil.log("No display mode extensions available");
/*  209 */       result = 12;
/*      */     } 
/*  211 */     return result;
/*      */   }
/*      */   
/*      */   private static boolean isXrandrSupported() {
/*  215 */     if (Display.getPrivilegedBoolean("LWJGL_DISABLE_XRANDR"))
/*  216 */       return false; 
/*  217 */     lockAWT();
/*      */     try {
/*  219 */       incDisplay();
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     }
/*  225 */     catch (LWJGLException e) {
/*  226 */       LWJGLUtil.log("Got exception while querying Xrandr support: " + e);
/*  227 */       return false;
/*      */     } finally {
/*  229 */       unlockAWT();
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private static boolean isXF86VidModeSupported() {
/*  235 */     lockAWT();
/*      */     try {
/*  237 */       incDisplay();
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     }
/*  243 */     catch (LWJGLException e) {
/*  244 */       LWJGLUtil.log("Got exception while querying XF86VM support: " + e);
/*  245 */       return false;
/*      */     } finally {
/*  247 */       unlockAWT();
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private static boolean isNetWMFullscreenSupported() throws LWJGLException {
/*  253 */     if (Display.getPrivilegedBoolean("LWJGL_DISABLE_NETWM"))
/*  254 */       return false; 
/*  255 */     lockAWT();
/*      */     try {
/*  257 */       incDisplay();
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     }
/*  263 */     catch (LWJGLException e) {
/*  264 */       LWJGLUtil.log("Got exception while querying NetWM support: " + e);
/*  265 */       return false;
/*      */     } finally {
/*  267 */       unlockAWT();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   static void lockAWT() {
/*      */     try {
/*  278 */       nLockAWT();
/*  279 */     } catch (LWJGLException e) {
/*  280 */       LWJGLUtil.log("Caught exception while locking AWT: " + e);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   static void unlockAWT() {
/*      */     try {
/*  287 */       nUnlockAWT();
/*  288 */     } catch (LWJGLException e) {
/*  289 */       LWJGLUtil.log("Caught exception while unlocking AWT: " + e);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   static void incDisplay() throws LWJGLException {
/*  298 */     if (display_connection_usage_count == 0) {
/*      */       
/*      */       try {
/*  301 */         GLContext.loadOpenGLLibrary();
/*  302 */         GLContext.loadOpenGLLibrary();
/*  303 */       } catch (Throwable t) {}
/*      */       
/*  305 */       saved_error_handler = setErrorHandler();
/*  306 */       display = openDisplay();
/*      */     } 
/*      */     
/*  309 */     display_connection_usage_count++;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static int globalErrorHandler(long display, long event_ptr, long error_display, long serial, long error_code, long request_code, long minor_code) throws LWJGLException {
/*  317 */     if (xembedded && request_code == 42L) return 0;
/*      */     
/*  319 */     if (display == getDisplay()) {
/*  320 */       String error_msg = getErrorText(display, error_code);
/*  321 */       throw new LWJGLException("X Error - disp: 0x" + Long.toHexString(error_display) + " serial: " + serial + " error: " + error_msg + " request_code: " + request_code + " minor_code: " + minor_code);
/*  322 */     }  if (saved_error_handler != 0L)
/*  323 */       return callErrorHandler(saved_error_handler, display, event_ptr); 
/*  324 */     return 0;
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
/*      */   static void decDisplay() {}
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
/*      */   private int getWindowMode(boolean fullscreen) throws LWJGLException {
/*  349 */     if (fullscreen) {
/*  350 */       if (this.current_displaymode_extension == 10 && isNetWMFullscreenSupported()) {
/*  351 */         LWJGLUtil.log("Using NetWM for fullscreen window");
/*  352 */         return 2;
/*      */       } 
/*  354 */       LWJGLUtil.log("Using legacy mode for fullscreen window");
/*  355 */       return 1;
/*      */     } 
/*      */     
/*  358 */     return 3;
/*      */   }
/*      */   
/*      */   static long getDisplay() {
/*  362 */     if (display_connection_usage_count <= 0)
/*  363 */       throw new InternalError("display_connection_usage_count = " + display_connection_usage_count); 
/*  364 */     return display;
/*      */   }
/*      */   
/*      */   static int getDefaultScreen() {
/*  368 */     return nGetDefaultScreen(getDisplay());
/*      */   }
/*      */ 
/*      */   
/*      */   static long getWindow() {
/*  373 */     return current_window;
/*      */   }
/*      */   
/*      */   private void ungrabKeyboard() {
/*  377 */     if (this.keyboard_grabbed) {
/*  378 */       nUngrabKeyboard(getDisplay());
/*  379 */       this.keyboard_grabbed = false;
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private void grabKeyboard() {
/*  385 */     if (!this.keyboard_grabbed) {
/*  386 */       int res = nGrabKeyboard(getDisplay(), getWindow());
/*  387 */       if (res == 0) {
/*  388 */         this.keyboard_grabbed = true;
/*      */       }
/*      */     } 
/*      */   }
/*      */   
/*      */   private void grabPointer() {
/*  394 */     if (!this.pointer_grabbed) {
/*  395 */       int result = nGrabPointer(getDisplay(), getWindow(), 0L);
/*  396 */       if (result == 0) {
/*  397 */         this.pointer_grabbed = true;
/*      */         
/*  399 */         if (isLegacyFullscreen()) {
/*  400 */           nSetViewPort(getDisplay(), getWindow(), getDefaultScreen());
/*      */         }
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private void ungrabPointer() {
/*  409 */     if (this.pointer_grabbed) {
/*  410 */       this.pointer_grabbed = false;
/*  411 */       nUngrabPointer(getDisplay());
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private static boolean isFullscreen() {
/*  417 */     return (current_window_mode == 1 || current_window_mode == 2);
/*      */   }
/*      */   
/*      */   private boolean shouldGrab() {
/*  421 */     return (!this.input_released && this.grab && this.mouse != null);
/*      */   }
/*      */   
/*      */   private void updatePointerGrab() {
/*  425 */     if (isFullscreen() || shouldGrab()) {
/*  426 */       grabPointer();
/*      */     } else {
/*  428 */       ungrabPointer();
/*      */     } 
/*  430 */     updateCursor();
/*      */   }
/*      */   
/*      */   private void updateCursor() {
/*      */     long cursor;
/*  435 */     if (shouldGrab()) {
/*  436 */       cursor = this.blank_cursor;
/*      */     } else {
/*  438 */       cursor = this.current_cursor;
/*      */     } 
/*  440 */     nDefineCursor(getDisplay(), getWindow(), cursor);
/*      */   }
/*      */ 
/*      */   
/*      */   private static boolean isLegacyFullscreen() {
/*  445 */     return (current_window_mode == 1);
/*      */   }
/*      */   
/*      */   private void updateKeyboardGrab() {
/*  449 */     if (isLegacyFullscreen()) {
/*  450 */       grabKeyboard();
/*      */     } else {
/*  452 */       ungrabKeyboard();
/*      */     } 
/*      */   }
/*      */   public void createWindow(DrawableLWJGL drawable, DisplayMode mode, Canvas parent, int x, int y) throws LWJGLException {
/*  456 */     lockAWT();
/*      */     try {
/*  458 */       incDisplay();
/*      */       try {
/*  460 */         if (drawable instanceof DrawableGLES) {
/*  461 */           this.peer_info = new LinuxDisplayPeerInfo();
/*      */         }
/*  463 */         ByteBuffer handle = this.peer_info.lockAndGetHandle();
/*      */         try {
/*  465 */           current_window_mode = getWindowMode(Display.isFullscreen());
/*      */ 
/*      */ 
/*      */           
/*  469 */           if (current_window_mode != 3) {
/*  470 */             Compiz.setLegacyFullscreenSupport(true);
/*      */           }
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*  476 */           boolean undecorated = (Display.getPrivilegedBoolean("org.lwjgl.opengl.Window.undecorated") || (current_window_mode != 3 && Display.getPrivilegedBoolean("org.lwjgl.opengl.Window.undecorated_fs")));
/*      */           
/*  478 */           this.parent = parent;
/*  479 */           this.parent_window = (parent != null) ? getHandle(parent) : getRootWindow(getDisplay(), getDefaultScreen());
/*  480 */           this.resizable = Display.isResizable();
/*  481 */           this.resized = false;
/*  482 */           this.window_x = x;
/*  483 */           this.window_y = y;
/*  484 */           this.window_width = mode.getWidth();
/*  485 */           this.window_height = mode.getHeight();
/*      */           
/*  487 */           current_window = nCreateWindow(getDisplay(), getDefaultScreen(), handle, mode, current_window_mode, x, y, undecorated, this.parent_window, this.resizable);
/*      */ 
/*      */           
/*  490 */           this.wm_class = Display.getPrivilegedString("LWJGL_WM_CLASS");
/*  491 */           if (this.wm_class == null) this.wm_class = Display.getTitle(); 
/*  492 */           setClassHint(Display.getTitle(), this.wm_class);
/*      */           
/*  494 */           mapRaised(getDisplay(), current_window);
/*  495 */           xembedded = (parent != null && isAncestorXEmbedded(this.parent_window));
/*  496 */           this.blank_cursor = createBlankCursor();
/*  497 */           this.current_cursor = 0L;
/*  498 */           this.focused = false;
/*  499 */           this.input_released = false;
/*  500 */           this.pointer_grabbed = false;
/*  501 */           this.keyboard_grabbed = false;
/*  502 */           this.close_requested = false;
/*  503 */           this.grab = false;
/*  504 */           this.minimized = false;
/*  505 */           this.dirty = true;
/*      */           
/*  507 */           if (drawable instanceof DrawableGLES) {
/*  508 */             ((DrawableGLES)drawable).initialize(current_window, getDisplay(), 4, (PixelFormat)drawable.getPixelFormat());
/*      */           }
/*  510 */           if (parent != null) {
/*  511 */             parent.addFocusListener(this.focus_listener);
/*  512 */             this.parent_focused = parent.isFocusOwner();
/*  513 */             this.parent_focus_changed = true;
/*      */           } 
/*      */         } finally {
/*  516 */           this.peer_info.unlock();
/*      */         } 
/*  518 */       } catch (LWJGLException e) {
/*  519 */         decDisplay();
/*  520 */         throw e;
/*      */       } 
/*      */     } finally {
/*  523 */       unlockAWT();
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
/*      */ 
/*      */   
/*      */   private static boolean isAncestorXEmbedded(long window) throws LWJGLException {
/*  542 */     long xembed_atom = internAtom("_XEMBED_INFO", true);
/*  543 */     if (xembed_atom != 0L) {
/*  544 */       long w = window;
/*  545 */       while (w != 0L) {
/*  546 */         if (hasProperty(getDisplay(), w, xembed_atom))
/*  547 */           return true; 
/*  548 */         w = getParentWindow(getDisplay(), w);
/*      */       } 
/*      */     } 
/*  551 */     return false;
/*      */   }
/*      */   
/*      */   private static long getHandle(Canvas parent) throws LWJGLException {
/*  555 */     AWTCanvasImplementation awt_impl = AWTGLCanvas.createImplementation();
/*  556 */     LinuxPeerInfo parent_peer_info = (LinuxPeerInfo)awt_impl.createPeerInfo(parent, null, null);
/*  557 */     ByteBuffer parent_peer_info_handle = parent_peer_info.lockAndGetHandle();
/*      */     try {
/*  559 */       return parent_peer_info.getDrawable();
/*      */     } finally {
/*  561 */       parent_peer_info.unlock();
/*      */     } 
/*      */   }
/*      */   
/*      */   private void updateInputGrab() {
/*  566 */     updatePointerGrab();
/*  567 */     updateKeyboardGrab();
/*      */   }
/*      */   
/*      */   public void destroyWindow() {
/*  571 */     lockAWT();
/*      */     try {
/*  573 */       if (this.parent != null) {
/*  574 */         this.parent.removeFocusListener(this.focus_listener);
/*      */       }
/*      */       try {
/*  577 */         setNativeCursor(null);
/*  578 */       } catch (LWJGLException e) {
/*  579 */         LWJGLUtil.log("Failed to reset cursor: " + e.getMessage());
/*      */       } 
/*  581 */       nDestroyCursor(getDisplay(), this.blank_cursor);
/*  582 */       this.blank_cursor = 0L;
/*  583 */       ungrabKeyboard();
/*  584 */       nDestroyWindow(getDisplay(), getWindow());
/*  585 */       decDisplay();
/*      */       
/*  587 */       if (current_window_mode != 3)
/*  588 */         Compiz.setLegacyFullscreenSupport(false); 
/*      */     } finally {
/*  590 */       unlockAWT();
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void switchDisplayMode(DisplayMode mode) throws LWJGLException {
/*  596 */     lockAWT();
/*      */     try {
/*  598 */       switchDisplayModeOnTmpDisplay(mode);
/*  599 */       this.current_mode = mode;
/*      */     } finally {
/*  601 */       unlockAWT();
/*      */     } 
/*      */   }
/*      */   
/*      */   private void switchDisplayModeOnTmpDisplay(DisplayMode mode) throws LWJGLException {
/*  606 */     incDisplay();
/*      */     try {
/*  608 */       nSwitchDisplayMode(getDisplay(), getDefaultScreen(), this.current_displaymode_extension, mode);
/*      */     } finally {
/*  610 */       decDisplay();
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private static long internAtom(String atom_name, boolean only_if_exists) throws LWJGLException {
/*  616 */     incDisplay();
/*      */     try {
/*  618 */       return nInternAtom(getDisplay(), atom_name, only_if_exists);
/*      */     } finally {
/*  620 */       decDisplay();
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void resetDisplayMode() {
/*  626 */     lockAWT();
/*      */     try {
/*  628 */       if (this.current_displaymode_extension == 10 && this.savedXrandrConfig.length > 0) {
/*      */         
/*  630 */         AccessController.doPrivileged(new PrivilegedAction() {
/*      */               public Object run() {
/*  632 */                 XRandR.setConfiguration(LinuxDisplay.this.savedXrandrConfig);
/*  633 */                 return null;
/*      */               }
/*      */             });
/*      */       }
/*      */       else {
/*      */         
/*  639 */         switchDisplayMode(this.saved_mode);
/*      */       } 
/*  641 */       if (isXF86VidModeSupported()) {
/*  642 */         doSetGamma(this.saved_gamma);
/*      */       }
/*  644 */       Compiz.setLegacyFullscreenSupport(false);
/*  645 */     } catch (LWJGLException e) {
/*  646 */       LWJGLUtil.log("Caught exception while resetting mode: " + e);
/*      */     } finally {
/*  648 */       unlockAWT();
/*      */     } 
/*      */   }
/*      */   
/*      */   public int getGammaRampLength() {
/*  653 */     if (!isXF86VidModeSupported())
/*  654 */       return 0; 
/*  655 */     lockAWT();
/*      */     
/*      */     try {
/*  658 */       incDisplay();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     }
/*  667 */     catch (LWJGLException e) {
/*  668 */       LWJGLUtil.log("Failed to get gamma ramp length: " + e);
/*  669 */       return 0;
/*      */     } finally {
/*      */       
/*  672 */       unlockAWT();
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void setGammaRamp(FloatBuffer gammaRamp) throws LWJGLException {
/*  678 */     if (!isXF86VidModeSupported())
/*  679 */       throw new LWJGLException("No gamma ramp support (Missing XF86VM extension)"); 
/*  680 */     doSetGamma(convertToNativeRamp(gammaRamp));
/*      */   }
/*      */   
/*      */   private void doSetGamma(ByteBuffer native_gamma) throws LWJGLException {
/*  684 */     lockAWT();
/*      */     try {
/*  686 */       setGammaRampOnTmpDisplay(native_gamma);
/*  687 */       this.current_gamma = native_gamma;
/*      */     } finally {
/*  689 */       unlockAWT();
/*      */     } 
/*      */   }
/*      */   
/*      */   private static void setGammaRampOnTmpDisplay(ByteBuffer native_gamma) throws LWJGLException {
/*  694 */     incDisplay();
/*      */     try {
/*  696 */       nSetGammaRamp(getDisplay(), getDefaultScreen(), native_gamma);
/*      */     } finally {
/*  698 */       decDisplay();
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private static ByteBuffer convertToNativeRamp(FloatBuffer ramp) throws LWJGLException {
/*  704 */     return nConvertToNativeRamp(ramp, ramp.position(), ramp.remaining());
/*      */   }
/*      */ 
/*      */   
/*      */   public String getAdapter() {
/*  709 */     return null;
/*      */   }
/*      */   
/*      */   public String getVersion() {
/*  713 */     return null;
/*      */   }
/*      */   
/*      */   public DisplayMode init() throws LWJGLException {
/*  717 */     lockAWT(); 
/*      */     try { DisplayMode displayMode;
/*  719 */       Compiz.init();
/*      */       
/*  721 */       this.delete_atom = internAtom("WM_DELETE_WINDOW", false);
/*  722 */       this.current_displaymode_extension = getBestDisplayModeExtension();
/*  723 */       if (this.current_displaymode_extension == 12)
/*  724 */         throw new LWJGLException("No display mode extension is available"); 
/*  725 */       DisplayMode[] modes = getAvailableDisplayModes();
/*  726 */       if (modes == null || modes.length == 0)
/*  727 */         throw new LWJGLException("No modes available"); 
/*  728 */       switch (this.current_displaymode_extension)
/*      */       { case 10:
/*  730 */           this.savedXrandrConfig = AccessController.<XRandR.Screen[]>doPrivileged((PrivilegedAction)new PrivilegedAction<XRandR.Screen[]>() {
/*      */                 public XRandR.Screen[] run() {
/*  732 */                   return XRandR.getConfiguration();
/*      */                 }
/*      */               });
/*  735 */           this.saved_mode = getCurrentXRandrMode();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*  743 */           this.current_mode = this.saved_mode;
/*  744 */           this.saved_gamma = getCurrentGammaRamp();
/*  745 */           this.current_gamma = this.saved_gamma;
/*  746 */           displayMode = this.saved_mode;
/*      */           
/*  748 */           return displayMode;case 11: this.saved_mode = modes[0]; this.current_mode = this.saved_mode; this.saved_gamma = getCurrentGammaRamp(); this.current_gamma = this.saved_gamma; displayMode = this.saved_mode; return displayMode; }  throw new LWJGLException("Unknown display mode extension: " + this.current_displaymode_extension); } finally { unlockAWT(); }
/*      */   
/*      */   }
/*      */   
/*      */   private static DisplayMode getCurrentXRandrMode() throws LWJGLException {
/*  753 */     lockAWT();
/*      */     try {
/*  755 */       incDisplay();
/*      */ 
/*      */     
/*      */     }
/*      */     finally {
/*      */ 
/*      */       
/*  762 */       unlockAWT();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setTitle(String title) {
/*  770 */     lockAWT();
/*      */     try {
/*  772 */       ByteBuffer titleText = MemoryUtil.encodeUTF8(title);
/*  773 */       nSetTitle(getDisplay(), getWindow(), MemoryUtil.getAddress(titleText), titleText.remaining() - 1);
/*      */     } finally {
/*  775 */       unlockAWT();
/*      */     } 
/*      */ 
/*      */     
/*  779 */     if (Display.isCreated()) setClassHint(title, this.wm_class);
/*      */   
/*      */   }
/*      */ 
/*      */   
/*      */   private void setClassHint(String wm_name, String wm_class) {
/*  785 */     lockAWT();
/*      */     try {
/*  787 */       ByteBuffer nameText = MemoryUtil.encodeUTF8(wm_name);
/*  788 */       ByteBuffer classText = MemoryUtil.encodeUTF8(wm_class);
/*      */       
/*  790 */       nSetClassHint(getDisplay(), getWindow(), MemoryUtil.getAddress(nameText), MemoryUtil.getAddress(classText));
/*      */     } finally {
/*  792 */       unlockAWT();
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isCloseRequested() {
/*  798 */     boolean result = this.close_requested;
/*  799 */     this.close_requested = false;
/*  800 */     return result;
/*      */   }
/*      */   
/*      */   public boolean isVisible() {
/*  804 */     return !this.minimized;
/*      */   }
/*      */   
/*      */   public boolean isActive() {
/*  808 */     return (this.focused || isLegacyFullscreen());
/*      */   }
/*      */   
/*      */   public boolean isDirty() {
/*  812 */     boolean result = this.dirty;
/*  813 */     this.dirty = false;
/*  814 */     return result;
/*      */   }
/*      */   
/*      */   public PeerInfo createPeerInfo(PixelFormat pixel_format, ContextAttribs attribs) throws LWJGLException {
/*  818 */     this.peer_info = new LinuxDisplayPeerInfo(pixel_format);
/*  819 */     return this.peer_info;
/*      */   }
/*      */   
/*      */   private void relayEventToParent(LinuxEvent event_buffer, int event_mask) {
/*  823 */     this.tmp_event_buffer.copyFrom(event_buffer);
/*  824 */     this.tmp_event_buffer.setWindow(this.parent_window);
/*  825 */     this.tmp_event_buffer.sendEvent(getDisplay(), this.parent_window, true, event_mask);
/*      */   }
/*      */   
/*      */   private void relayEventToParent(LinuxEvent event_buffer) {
/*  829 */     if (this.parent == null)
/*      */       return; 
/*  831 */     switch (event_buffer.getType()) {
/*      */       case 2:
/*  833 */         relayEventToParent(event_buffer, 1);
/*      */         break;
/*      */       case 3:
/*  836 */         relayEventToParent(event_buffer, 1);
/*      */         break;
/*      */       case 4:
/*  839 */         if (xembedded || !this.focused) relayEventToParent(event_buffer, 1); 
/*      */         break;
/*      */       case 5:
/*  842 */         if (xembedded || !this.focused) relayEventToParent(event_buffer, 1);
/*      */         
/*      */         break;
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private void processEvents() {
/*  850 */     while (LinuxEvent.getPending(getDisplay()) > 0) {
/*  851 */       int x, y, width, height; this.event_buffer.nextEvent(getDisplay());
/*  852 */       long event_window = this.event_buffer.getWindow();
/*  853 */       relayEventToParent(this.event_buffer);
/*  854 */       if (event_window != getWindow() || this.event_buffer.filterEvent(event_window) || (this.mouse != null && this.mouse.filterEvent(this.grab, shouldWarpPointer(), this.event_buffer)) || (this.keyboard != null && this.keyboard.filterEvent(this.event_buffer))) {
/*      */         continue;
/*      */       }
/*      */       
/*  858 */       switch (this.event_buffer.getType()) {
/*      */         case 9:
/*  860 */           setFocused(true, this.event_buffer.getFocusDetail());
/*      */         
/*      */         case 10:
/*  863 */           setFocused(false, this.event_buffer.getFocusDetail());
/*      */         
/*      */         case 33:
/*  866 */           if (this.event_buffer.getClientFormat() == 32 && this.event_buffer.getClientData(0) == this.delete_atom) {
/*  867 */             this.close_requested = true;
/*      */           }
/*      */         case 19:
/*  870 */           this.dirty = true;
/*  871 */           this.minimized = false;
/*      */         
/*      */         case 18:
/*  874 */           this.dirty = true;
/*  875 */           this.minimized = true;
/*      */         
/*      */         case 12:
/*  878 */           this.dirty = true;
/*      */         
/*      */         case 22:
/*  881 */           x = nGetX(getDisplay(), getWindow());
/*  882 */           y = nGetY(getDisplay(), getWindow());
/*      */           
/*  884 */           width = nGetWidth(getDisplay(), getWindow());
/*  885 */           height = nGetHeight(getDisplay(), getWindow());
/*      */           
/*  887 */           this.window_x = x;
/*  888 */           this.window_y = y;
/*      */           
/*  890 */           if (this.window_width != width || this.window_height != height) {
/*  891 */             this.resized = true;
/*  892 */             this.window_width = width;
/*  893 */             this.window_height = height;
/*      */           } 
/*      */ 
/*      */         
/*      */         case 7:
/*  898 */           this.mouseInside = true;
/*      */         
/*      */         case 8:
/*  901 */           this.mouseInside = false;
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void update() {
/*  910 */     lockAWT();
/*      */     try {
/*  912 */       processEvents();
/*  913 */       checkInput();
/*      */     } finally {
/*  915 */       unlockAWT();
/*      */     } 
/*      */   }
/*      */   
/*      */   public void reshape(int x, int y, int width, int height) {
/*  920 */     lockAWT();
/*      */     try {
/*  922 */       nReshape(getDisplay(), getWindow(), x, y, width, height);
/*      */     } finally {
/*  924 */       unlockAWT();
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public DisplayMode[] getAvailableDisplayModes() throws LWJGLException {
/*  930 */     lockAWT();
/*      */     try {
/*  932 */       incDisplay();
/*      */ 
/*      */     
/*      */     }
/*      */     finally {
/*      */ 
/*      */ 
/*      */       
/*  940 */       unlockAWT();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean hasWheel() {
/*  947 */     return true;
/*      */   }
/*      */   
/*      */   public int getButtonCount() {
/*  951 */     return this.mouse.getButtonCount();
/*      */   }
/*      */   
/*      */   public void createMouse() throws LWJGLException {
/*  955 */     lockAWT();
/*      */     try {
/*  957 */       this.mouse = new LinuxMouse(getDisplay(), getWindow(), getWindow());
/*      */     } finally {
/*  959 */       unlockAWT();
/*      */     } 
/*      */   }
/*      */   
/*      */   public void destroyMouse() {
/*  964 */     this.mouse = null;
/*  965 */     updateInputGrab();
/*      */   }
/*      */   
/*      */   public void pollMouse(IntBuffer coord_buffer, ByteBuffer buttons) {
/*  969 */     lockAWT();
/*      */     try {
/*  971 */       this.mouse.poll(this.grab, coord_buffer, buttons);
/*      */     } finally {
/*  973 */       unlockAWT();
/*      */     } 
/*      */   }
/*      */   
/*      */   public void readMouse(ByteBuffer buffer) {
/*  978 */     lockAWT();
/*      */     try {
/*  980 */       this.mouse.read(buffer);
/*      */     } finally {
/*  982 */       unlockAWT();
/*      */     } 
/*      */   }
/*      */   
/*      */   public void setCursorPosition(int x, int y) {
/*  987 */     lockAWT();
/*      */     try {
/*  989 */       this.mouse.setCursorPosition(x, y);
/*      */     } finally {
/*  991 */       unlockAWT();
/*      */     } 
/*      */   }
/*      */   
/*      */   private void checkInput() {
/*  996 */     if (this.parent == null)
/*      */       return; 
/*  998 */     if (xembedded) {
/*  999 */       long current_focus_window = 0L;
/*      */       
/* 1001 */       if (this.last_window_focus != current_focus_window || this.parent_focused != this.focused) {
/* 1002 */         if (isParentWindowActive(current_focus_window)) {
/* 1003 */           if (this.parent_focused) {
/* 1004 */             nSetInputFocus(getDisplay(), current_window, 0L);
/* 1005 */             this.last_window_focus = current_window;
/* 1006 */             this.focused = true;
/*      */           }
/*      */           else {
/*      */             
/* 1010 */             nSetInputFocus(getDisplay(), this.parent_proxy_focus_window, 0L);
/* 1011 */             this.last_window_focus = this.parent_proxy_focus_window;
/* 1012 */             this.focused = false;
/*      */           } 
/*      */         } else {
/*      */           
/* 1016 */           this.last_window_focus = current_focus_window;
/* 1017 */           this.focused = false;
/*      */         }
/*      */       
/*      */       }
/*      */     }
/* 1022 */     else if (this.parent_focus_changed && this.parent_focused) {
/* 1023 */       setInputFocusUnsafe(getWindow());
/* 1024 */       this.parent_focus_changed = false;
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private void setInputFocusUnsafe(long window) {
/*      */     try {
/* 1031 */       nSetInputFocus(getDisplay(), window, 0L);
/* 1032 */       nSync(getDisplay(), false);
/* 1033 */     } catch (LWJGLException e) {
/*      */       
/* 1035 */       LWJGLUtil.log("Got exception while trying to focus: " + e);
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
/*      */   
/*      */   private boolean isParentWindowActive(long window) {
/*      */     try {
/* 1054 */       if (window == current_window) return true;
/*      */ 
/*      */       
/* 1057 */       if (getChildCount(getDisplay(), window) != 0) return false;
/*      */ 
/*      */       
/* 1060 */       long parent_window = getParentWindow(getDisplay(), window);
/*      */ 
/*      */       
/* 1063 */       if (parent_window == 0L) return false;
/*      */ 
/*      */       
/* 1066 */       long w = current_window;
/*      */       
/* 1068 */       while (w != 0L) {
/* 1069 */         w = getParentWindow(getDisplay(), w);
/* 1070 */         if (w == parent_window) {
/* 1071 */           this.parent_proxy_focus_window = window;
/* 1072 */           return true;
/*      */         } 
/*      */       } 
/* 1075 */     } catch (LWJGLException e) {
/* 1076 */       LWJGLUtil.log("Failed to detect if parent window is active: " + e.getMessage());
/* 1077 */       return true;
/*      */     } 
/*      */     
/* 1080 */     return false;
/*      */   }
/*      */   
/*      */   private void setFocused(boolean got_focus, int focus_detail) {
/* 1084 */     if (this.focused == got_focus || focus_detail == 7 || focus_detail == 5 || focus_detail == 6 || xembedded)
/*      */       return; 
/* 1086 */     this.focused = got_focus;
/*      */     
/* 1088 */     if (this.focused) {
/* 1089 */       acquireInput();
/*      */     } else {
/*      */       
/* 1092 */       releaseInput();
/*      */     } 
/*      */   }
/*      */   
/*      */   private void releaseInput() {
/* 1097 */     if (isLegacyFullscreen() || this.input_released)
/*      */       return; 
/* 1099 */     this.input_released = true;
/* 1100 */     updateInputGrab();
/* 1101 */     if (current_window_mode == 2) {
/* 1102 */       nIconifyWindow(getDisplay(), getWindow(), getDefaultScreen());
/*      */       try {
/* 1104 */         if (this.current_displaymode_extension == 10 && this.savedXrandrConfig.length > 0) {
/*      */           
/* 1106 */           AccessController.doPrivileged(new PrivilegedAction() {
/*      */                 public Object run() {
/* 1108 */                   XRandR.setConfiguration(LinuxDisplay.this.savedXrandrConfig);
/* 1109 */                   return null;
/*      */                 }
/*      */               });
/*      */         }
/*      */         else {
/*      */           
/* 1115 */           switchDisplayModeOnTmpDisplay(this.saved_mode);
/*      */         } 
/* 1117 */         setGammaRampOnTmpDisplay(this.saved_gamma);
/* 1118 */       } catch (LWJGLException e) {
/* 1119 */         LWJGLUtil.log("Failed to restore saved mode: " + e.getMessage());
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private void acquireInput() {
/* 1126 */     if (isLegacyFullscreen() || !this.input_released)
/*      */       return; 
/* 1128 */     this.input_released = false;
/* 1129 */     updateInputGrab();
/* 1130 */     if (current_window_mode == 2) {
/*      */       try {
/* 1132 */         switchDisplayModeOnTmpDisplay(this.current_mode);
/* 1133 */         setGammaRampOnTmpDisplay(this.current_gamma);
/* 1134 */       } catch (LWJGLException e) {
/* 1135 */         LWJGLUtil.log("Failed to restore mode: " + e.getMessage());
/*      */       } 
/*      */     }
/*      */   }
/*      */   
/*      */   public void grabMouse(boolean new_grab) {
/* 1141 */     lockAWT();
/*      */     try {
/* 1143 */       if (new_grab != this.grab) {
/* 1144 */         this.grab = new_grab;
/* 1145 */         updateInputGrab();
/* 1146 */         this.mouse.changeGrabbed(this.grab, shouldWarpPointer());
/*      */       } 
/*      */     } finally {
/* 1149 */       unlockAWT();
/*      */     } 
/*      */   }
/*      */   
/*      */   private boolean shouldWarpPointer() {
/* 1154 */     return (this.pointer_grabbed && shouldGrab());
/*      */   }
/*      */   
/*      */   public int getNativeCursorCapabilities() {
/* 1158 */     lockAWT();
/*      */     try {
/* 1160 */       incDisplay();
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     }
/* 1166 */     catch (LWJGLException e) {
/* 1167 */       throw new RuntimeException(e);
/*      */     } finally {
/* 1169 */       unlockAWT();
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void setNativeCursor(Object handle) throws LWJGLException {
/* 1175 */     this.current_cursor = getCursorHandle(handle);
/* 1176 */     lockAWT();
/*      */     try {
/* 1178 */       updateCursor();
/*      */     } finally {
/* 1180 */       unlockAWT();
/*      */     } 
/*      */   }
/*      */   
/*      */   public int getMinCursorSize() {
/* 1185 */     lockAWT();
/*      */     try {
/* 1187 */       incDisplay();
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     }
/* 1193 */     catch (LWJGLException e) {
/* 1194 */       LWJGLUtil.log("Exception occurred in getMinCursorSize: " + e);
/* 1195 */       return 0;
/*      */     } finally {
/* 1197 */       unlockAWT();
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public int getMaxCursorSize() {
/* 1203 */     lockAWT();
/*      */     try {
/* 1205 */       incDisplay();
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     }
/* 1211 */     catch (LWJGLException e) {
/* 1212 */       LWJGLUtil.log("Exception occurred in getMaxCursorSize: " + e);
/* 1213 */       return 0;
/*      */     } finally {
/* 1215 */       unlockAWT();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void createKeyboard() throws LWJGLException {
/* 1222 */     lockAWT();
/*      */     try {
/* 1224 */       this.keyboard = new LinuxKeyboard(getDisplay(), getWindow());
/*      */     } finally {
/* 1226 */       unlockAWT();
/*      */     } 
/*      */   }
/*      */   
/*      */   public void destroyKeyboard() {
/* 1231 */     lockAWT();
/*      */     try {
/* 1233 */       this.keyboard.destroy(getDisplay());
/* 1234 */       this.keyboard = null;
/*      */     } finally {
/* 1236 */       unlockAWT();
/*      */     } 
/*      */   }
/*      */   
/*      */   public void pollKeyboard(ByteBuffer keyDownBuffer) {
/* 1241 */     lockAWT();
/*      */     try {
/* 1243 */       this.keyboard.poll(keyDownBuffer);
/*      */     } finally {
/* 1245 */       unlockAWT();
/*      */     } 
/*      */   }
/*      */   
/*      */   public void readKeyboard(ByteBuffer buffer) {
/* 1250 */     lockAWT();
/*      */     try {
/* 1252 */       this.keyboard.read(buffer);
/*      */     } finally {
/* 1254 */       unlockAWT();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private static long createBlankCursor() {
/* 1261 */     return nCreateBlankCursor(getDisplay(), getWindow());
/*      */   }
/*      */ 
/*      */   
/*      */   public Object createCursor(int width, int height, int xHotspot, int yHotspot, int numImages, IntBuffer images, IntBuffer delays) throws LWJGLException {
/* 1266 */     lockAWT();
/*      */     try {
/* 1268 */       incDisplay();
/*      */ 
/*      */ 
/*      */     
/*      */     }
/*      */     finally {
/*      */ 
/*      */ 
/*      */       
/* 1277 */       unlockAWT();
/*      */     } 
/*      */   }
/*      */   
/*      */   private static long getCursorHandle(Object cursor_handle) {
/* 1282 */     return (cursor_handle != null) ? ((Long)cursor_handle).longValue() : 0L;
/*      */   }
/*      */   
/*      */   public void destroyCursor(Object cursorHandle) {
/* 1286 */     lockAWT();
/*      */     try {
/* 1288 */       nDestroyCursor(getDisplay(), getCursorHandle(cursorHandle));
/* 1289 */       decDisplay();
/*      */     } finally {
/* 1291 */       unlockAWT();
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public int getPbufferCapabilities() {
/* 1297 */     lockAWT();
/*      */     try {
/* 1299 */       incDisplay();
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     }
/* 1305 */     catch (LWJGLException e) {
/* 1306 */       LWJGLUtil.log("Exception occurred in getPbufferCapabilities: " + e);
/* 1307 */       return 0;
/*      */     } finally {
/* 1309 */       unlockAWT();
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isBufferLost(PeerInfo handle) {
/* 1315 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public PeerInfo createPbuffer(int width, int height, PixelFormat pixel_format, ContextAttribs attribs, IntBuffer pixelFormatCaps, IntBuffer pBufferAttribs) throws LWJGLException {
/* 1321 */     return new LinuxPbufferPeerInfo(width, height, pixel_format);
/*      */   }
/*      */   
/*      */   public void setPbufferAttrib(PeerInfo handle, int attrib, int value) {
/* 1325 */     throw new UnsupportedOperationException();
/*      */   }
/*      */   
/*      */   public void bindTexImageToPbuffer(PeerInfo handle, int buffer) {
/* 1329 */     throw new UnsupportedOperationException();
/*      */   }
/*      */   
/*      */   public void releaseTexImageFromPbuffer(PeerInfo handle, int buffer) {
/* 1333 */     throw new UnsupportedOperationException();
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
/*      */   private static ByteBuffer convertIcons(ByteBuffer[] icons) {
/* 1346 */     int bufferSize = 0;
/*      */ 
/*      */     
/* 1349 */     for (ByteBuffer icon : icons) {
/* 1350 */       int size = icon.limit() / 4;
/* 1351 */       int dimension = (int)Math.sqrt(size);
/* 1352 */       if (dimension > 0) {
/* 1353 */         bufferSize += 8;
/* 1354 */         bufferSize += dimension * dimension * 4;
/*      */       } 
/*      */     } 
/*      */     
/* 1358 */     if (bufferSize == 0) return null;
/*      */     
/* 1360 */     ByteBuffer icon_argb = BufferUtils.createByteBuffer(bufferSize);
/* 1361 */     icon_argb.order(ByteOrder.BIG_ENDIAN);
/*      */     
/* 1363 */     for (ByteBuffer icon : icons) {
/* 1364 */       int size = icon.limit() / 4;
/* 1365 */       int dimension = (int)Math.sqrt(size);
/*      */       
/* 1367 */       icon_argb.putInt(dimension);
/* 1368 */       icon_argb.putInt(dimension);
/*      */       
/* 1370 */       for (int y = 0; y < dimension; y++) {
/* 1371 */         for (int x = 0; x < dimension; x++) {
/*      */           
/* 1373 */           byte r = icon.get(x * 4 + y * dimension * 4);
/* 1374 */           byte g = icon.get(x * 4 + y * dimension * 4 + 1);
/* 1375 */           byte b = icon.get(x * 4 + y * dimension * 4 + 2);
/* 1376 */           byte a = icon.get(x * 4 + y * dimension * 4 + 3);
/*      */           
/* 1378 */           icon_argb.put(a);
/* 1379 */           icon_argb.put(r);
/* 1380 */           icon_argb.put(g);
/* 1381 */           icon_argb.put(b);
/*      */         } 
/*      */       } 
/*      */     } 
/*      */     
/* 1386 */     return icon_argb;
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
/*      */   public int setIcon(ByteBuffer[] icons) {
/* 1402 */     lockAWT();
/*      */     try {
/* 1404 */       incDisplay();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     }
/* 1414 */     catch (LWJGLException e) {
/* 1415 */       LWJGLUtil.log("Failed to set display icon: " + e);
/* 1416 */       return 0;
/*      */     } finally {
/* 1418 */       unlockAWT();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public int getX() {
/* 1425 */     return this.window_x;
/*      */   }
/*      */   
/*      */   public int getY() {
/* 1429 */     return this.window_y;
/*      */   }
/*      */   
/*      */   public int getWidth() {
/* 1433 */     return this.window_width;
/*      */   }
/*      */   
/*      */   public int getHeight() {
/* 1437 */     return this.window_height;
/*      */   }
/*      */   
/*      */   public boolean isInsideWindow() {
/* 1441 */     return this.mouseInside;
/*      */   }
/*      */   
/*      */   public void setResizable(boolean resizable) {
/* 1445 */     if (this.resizable == resizable) {
/*      */       return;
/*      */     }
/*      */     
/* 1449 */     this.resizable = resizable;
/* 1450 */     nSetWindowSize(getDisplay(), getWindow(), this.window_width, this.window_height, resizable);
/*      */   }
/*      */   
/*      */   public boolean wasResized() {
/* 1454 */     if (this.resized) {
/* 1455 */       this.resized = false;
/* 1456 */       return true;
/*      */     } 
/*      */     
/* 1459 */     return false;
/*      */   }
/*      */   
/*      */   public float getPixelScaleFactor() {
/* 1463 */     return 1.0F;
/*      */   } private static native ByteBuffer nGetCurrentGammaRamp(long paramLong, int paramInt) throws LWJGLException; private static native boolean nIsXrandrSupported(long paramLong) throws LWJGLException; private static native boolean nIsXF86VidModeSupported(long paramLong) throws LWJGLException; private static native boolean nIsNetWMFullscreenSupported(long paramLong, int paramInt) throws LWJGLException; private static native void nLockAWT() throws LWJGLException; private static native void nUnlockAWT() throws LWJGLException; private static native int callErrorHandler(long paramLong1, long paramLong2, long paramLong3); private static native long setErrorHandler(); private static native long resetErrorHandler(long paramLong); private static native void synchronize(long paramLong, boolean paramBoolean); private static native String getErrorText(long paramLong1, long paramLong2); static native long openDisplay() throws LWJGLException; static native void closeDisplay(long paramLong); static native int nGetDefaultScreen(long paramLong); static native int nUngrabKeyboard(long paramLong); static native int nGrabKeyboard(long paramLong1, long paramLong2); static native int nGrabPointer(long paramLong1, long paramLong2, long paramLong3); private static native void nSetViewPort(long paramLong1, long paramLong2, int paramInt); static native int nUngrabPointer(long paramLong); private static native void nDefineCursor(long paramLong1, long paramLong2, long paramLong3); private static native long nCreateWindow(long paramLong1, int paramInt1, ByteBuffer paramByteBuffer, DisplayMode paramDisplayMode, int paramInt2, int paramInt3, int paramInt4, boolean paramBoolean1, long paramLong2, boolean paramBoolean2) throws LWJGLException; private static native long getRootWindow(long paramLong, int paramInt); private static native boolean hasProperty(long paramLong1, long paramLong2, long paramLong3); private static native long getParentWindow(long paramLong1, long paramLong2) throws LWJGLException; private static native int getChildCount(long paramLong1, long paramLong2) throws LWJGLException; private static native void mapRaised(long paramLong1, long paramLong2); private static native void reparentWindow(long paramLong1, long paramLong2, long paramLong3, int paramInt1, int paramInt2); private static native long nGetInputFocus(long paramLong) throws LWJGLException; private static native void nSetInputFocus(long paramLong1, long paramLong2, long paramLong3); private static native void nSetWindowSize(long paramLong1, long paramLong2, int paramInt1, int paramInt2, boolean paramBoolean); private static native int nGetX(long paramLong1, long paramLong2); private static native int nGetY(long paramLong1, long paramLong2); private static native int nGetWidth(long paramLong1, long paramLong2); private static native int nGetHeight(long paramLong1, long paramLong2); static native void nDestroyWindow(long paramLong1, long paramLong2); private static native void nSwitchDisplayMode(long paramLong, int paramInt1, int paramInt2, DisplayMode paramDisplayMode) throws LWJGLException; static native long nInternAtom(long paramLong, String paramString, boolean paramBoolean); private static native int nGetGammaRampLength(long paramLong, int paramInt) throws LWJGLException;
/*      */   private static native void nSetGammaRamp(long paramLong, int paramInt, ByteBuffer paramByteBuffer) throws LWJGLException;
/*      */   private static native ByteBuffer nConvertToNativeRamp(FloatBuffer paramFloatBuffer, int paramInt1, int paramInt2) throws LWJGLException;
/*      */   private static native DisplayMode nGetCurrentXRandrMode(long paramLong, int paramInt) throws LWJGLException;
/*      */   private static native void nSetTitle(long paramLong1, long paramLong2, long paramLong3, int paramInt);
/*      */   private static native void nSetClassHint(long paramLong1, long paramLong2, long paramLong3, long paramLong4);
/*      */   private static native void nReshape(long paramLong1, long paramLong2, int paramInt1, int paramInt2, int paramInt3, int paramInt4);
/*      */   private static native DisplayMode[] nGetAvailableDisplayModes(long paramLong, int paramInt1, int paramInt2) throws LWJGLException;
/*      */   private static native void nSync(long paramLong, boolean paramBoolean) throws LWJGLException;
/*      */   private static native void nIconifyWindow(long paramLong1, long paramLong2, int paramInt);
/*      */   private static native int nGetNativeCursorCapabilities(long paramLong) throws LWJGLException;
/*      */   private static native int nGetMinCursorSize(long paramLong1, long paramLong2);
/*      */   private static native int nGetMaxCursorSize(long paramLong1, long paramLong2);
/*      */   private static native long nCreateCursor(long paramLong, int paramInt1, int paramInt2, int paramInt3, int paramInt4, int paramInt5, IntBuffer paramIntBuffer1, int paramInt6, IntBuffer paramIntBuffer2, int paramInt7) throws LWJGLException;
/*      */   static native long nCreateBlankCursor(long paramLong1, long paramLong2);
/*      */   static native void nDestroyCursor(long paramLong1, long paramLong2);
/*      */   private static native int nGetPbufferCapabilities(long paramLong, int paramInt);
/*      */   private static native void nSetWindowIcon(long paramLong1, long paramLong2, ByteBuffer paramByteBuffer, int paramInt);
/*      */   private static final class Compiz { private static boolean applyFix;
/*      */     static void init() {
/* 1484 */       if (Display.getPrivilegedBoolean("org.lwjgl.opengl.Window.nocompiz_lfs")) {
/*      */         return;
/*      */       }
/* 1487 */       AccessController.doPrivileged(new PrivilegedAction()
/*      */           {
/*      */             public Object run() {
/*      */               
/* 1491 */               try { if (!LinuxDisplay.Compiz.isProcessActive("compiz"))
/*      */                 {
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */                   
/* 1582 */                   return null; }  LinuxDisplay.Compiz.provider = null; String providerName = null; if (LinuxDisplay.Compiz.isProcessActive("dbus-daemon")) { providerName = "Dbus"; LinuxDisplay.Compiz.provider = new LinuxDisplay.Compiz.Provider() { private static final String KEY = "/org/freedesktop/compiz/workarounds/allscreens/legacy_fullscreen"; public boolean hasLegacyFullscreenSupport() throws LWJGLException { List<String> output = LinuxDisplay.Compiz.run(new String[] { "dbus-send", "--print-reply", "--type=method_call", "--dest=org.freedesktop.compiz", "/org/freedesktop/compiz/workarounds/allscreens/legacy_fullscreen", "org.freedesktop.compiz.get" }); if (output == null || output.size() < 2) throw new LWJGLException("Invalid Dbus reply.");  String line = output.get(0); if (!line.startsWith("method return")) throw new LWJGLException("Invalid Dbus reply.");  line = ((String)output.get(1)).trim(); if (!line.startsWith("boolean") || line.length() < 12) throw new LWJGLException("Invalid Dbus reply.");  return "true".equalsIgnoreCase(line.substring("boolean".length() + 1)); } public void setLegacyFullscreenSupport(boolean state) throws LWJGLException { if (LinuxDisplay.Compiz.run(new String[] { "dbus-send", "--type=method_call", "--dest=org.freedesktop.compiz", "/org/freedesktop/compiz/workarounds/allscreens/legacy_fullscreen", "org.freedesktop.compiz.set", "boolean:" + Boolean.toString(state) }) == null) throw new LWJGLException("Failed to apply Compiz LFS workaround.");  } }; } else { try { Runtime.getRuntime().exec("gconftool"); providerName = "gconftool"; LinuxDisplay.Compiz.provider = new LinuxDisplay.Compiz.Provider() { private static final String KEY = "/apps/compiz/plugins/workarounds/allscreens/options/legacy_fullscreen"; public boolean hasLegacyFullscreenSupport() throws LWJGLException { List<String> output = LinuxDisplay.Compiz.run(new String[] { "gconftool", "-g", "/apps/compiz/plugins/workarounds/allscreens/options/legacy_fullscreen" }); if (output == null || output.size() == 0) throw new LWJGLException("Invalid gconftool reply.");  return Boolean.parseBoolean(((String)output.get(0)).trim()); } public void setLegacyFullscreenSupport(boolean state) throws LWJGLException { if (LinuxDisplay.Compiz.run(new String[] { "gconftool", "-s", "/apps/compiz/plugins/workarounds/allscreens/options/legacy_fullscreen", "-s", Boolean.toString(state), "-t", "bool" }) == null) throw new LWJGLException("Failed to apply Compiz LFS workaround.");  if (state) try { Thread.sleep(200L); } catch (InterruptedException e) { e.printStackTrace(); }   } }; } catch (IOException e) {} }  return null; } catch (LWJGLException e) { return null; } finally { Exception exception = null; }
/*      */             
/*      */             }
/*      */           });
/*      */     }
/*      */     private static Provider provider;
/*      */     static void setLegacyFullscreenSupport(final boolean enabled) {
/* 1589 */       if (!applyFix) {
/*      */         return;
/*      */       }
/* 1592 */       AccessController.doPrivileged(new PrivilegedAction() {
/*      */             public Object run() {
/*      */               try {
/* 1595 */                 LinuxDisplay.Compiz.provider.setLegacyFullscreenSupport(enabled);
/* 1596 */               } catch (LWJGLException e) {
/* 1597 */                 LWJGLUtil.log("Failed to change Compiz Legacy Fullscreen Support. Reason: " + e.getMessage());
/*      */               } 
/* 1599 */               return null;
/*      */             }
/*      */           });
/*      */     }
/*      */     
/*      */     private static List<String> run(String... command) throws LWJGLException {
/* 1605 */       List<String> output = new ArrayList<String>();
/*      */       
/*      */       try {
/* 1608 */         Process p = Runtime.getRuntime().exec(command);
/*      */         try {
/* 1610 */           int exitValue = p.waitFor();
/* 1611 */           if (exitValue != 0)
/* 1612 */             return null; 
/* 1613 */         } catch (InterruptedException e) {
/* 1614 */           throw new LWJGLException("Process interrupted.", e);
/*      */         } 
/*      */         
/* 1617 */         BufferedReader br = new BufferedReader(new InputStreamReader(p.getInputStream()));
/*      */         
/*      */         String line;
/* 1620 */         while ((line = br.readLine()) != null) {
/* 1621 */           output.add(line);
/*      */         }
/* 1623 */         br.close();
/* 1624 */       } catch (IOException e) {
/* 1625 */         throw new LWJGLException("Process failed.", e);
/*      */       } 
/*      */       
/* 1628 */       return output;
/*      */     }
/*      */     
/*      */     private static boolean isProcessActive(String processName) throws LWJGLException {
/* 1632 */       List<String> output = run(new String[] { "ps", "-C", processName });
/* 1633 */       if (output == null) {
/* 1634 */         return false;
/*      */       }
/* 1636 */       for (String line : output) {
/* 1637 */         if (line.contains(processName)) {
/* 1638 */           return true;
/*      */         }
/*      */       } 
/* 1641 */       return false;
/*      */     }
/*      */     
/*      */     private static interface Provider {
/*      */       boolean hasLegacyFullscreenSupport() throws LWJGLException;
/*      */       
/*      */       void setLegacyFullscreenSupport(boolean param2Boolean) throws LWJGLException;
/*      */     } }
/*      */ 
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\lwjgl\opengl\LinuxDisplay.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */