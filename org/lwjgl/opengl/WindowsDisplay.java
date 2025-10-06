/*      */ package org.lwjgl.opengl;
/*      */ 
/*      */ import java.awt.Canvas;
/*      */ import java.awt.KeyboardFocusManager;
/*      */ import java.awt.event.FocusAdapter;
/*      */ import java.awt.event.FocusEvent;
/*      */ import java.lang.reflect.Method;
/*      */ import java.nio.ByteBuffer;
/*      */ import java.nio.FloatBuffer;
/*      */ import java.nio.IntBuffer;
/*      */ import java.util.concurrent.atomic.AtomicBoolean;
/*      */ import javax.swing.SwingUtilities;
/*      */ import org.lwjgl.BufferUtils;
/*      */ import org.lwjgl.LWJGLException;
/*      */ import org.lwjgl.LWJGLUtil;
/*      */ import org.lwjgl.MemoryUtil;
/*      */ import org.lwjgl.input.Mouse;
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
/*      */ final class WindowsDisplay
/*      */   implements DisplayImplementation
/*      */ {
/*      */   private static final int GAMMA_LENGTH = 256;
/*      */   private static final int WM_WINDOWPOSCHANGED = 71;
/*      */   private static final int WM_MOVE = 3;
/*      */   private static final int WM_CANCELMODE = 31;
/*      */   private static final int WM_MOUSEMOVE = 512;
/*      */   private static final int WM_LBUTTONDOWN = 513;
/*      */   private static final int WM_LBUTTONUP = 514;
/*      */   private static final int WM_LBUTTONDBLCLK = 515;
/*      */   private static final int WM_RBUTTONDOWN = 516;
/*      */   private static final int WM_RBUTTONUP = 517;
/*      */   private static final int WM_RBUTTONDBLCLK = 518;
/*      */   private static final int WM_MBUTTONDOWN = 519;
/*      */   private static final int WM_MBUTTONUP = 520;
/*      */   private static final int WM_MBUTTONDBLCLK = 521;
/*      */   private static final int WM_XBUTTONDOWN = 523;
/*      */   private static final int WM_XBUTTONUP = 524;
/*      */   private static final int WM_XBUTTONDBLCLK = 525;
/*      */   private static final int WM_MOUSEWHEEL = 522;
/*      */   private static final int WM_CAPTURECHANGED = 533;
/*      */   private static final int WM_MOUSELEAVE = 675;
/*      */   private static final int WM_ENTERSIZEMOVE = 561;
/*      */   private static final int WM_EXITSIZEMOVE = 562;
/*      */   private static final int WM_SIZING = 532;
/*      */   private static final int WM_KEYDOWN = 256;
/*      */   private static final int WM_KEYUP = 257;
/*      */   private static final int WM_SYSKEYUP = 261;
/*      */   private static final int WM_SYSKEYDOWN = 260;
/*      */   private static final int WM_SYSCHAR = 262;
/*      */   private static final int WM_CHAR = 258;
/*      */   private static final int WM_GETICON = 127;
/*      */   private static final int WM_SETICON = 128;
/*      */   private static final int WM_SETCURSOR = 32;
/*      */   private static final int WM_MOUSEACTIVATE = 33;
/*      */   private static final int WM_QUIT = 18;
/*      */   private static final int WM_SYSCOMMAND = 274;
/*      */   private static final int WM_PAINT = 15;
/*      */   private static final int WM_KILLFOCUS = 8;
/*      */   private static final int WM_SETFOCUS = 7;
/*      */   private static final int SC_SIZE = 61440;
/*      */   private static final int SC_MOVE = 61456;
/*      */   private static final int SC_MINIMIZE = 61472;
/*      */   private static final int SC_MAXIMIZE = 61488;
/*      */   private static final int SC_NEXTWINDOW = 61504;
/*      */   private static final int SC_PREVWINDOW = 61520;
/*      */   private static final int SC_CLOSE = 61536;
/*      */   private static final int SC_VSCROLL = 61552;
/*      */   private static final int SC_HSCROLL = 61568;
/*      */   private static final int SC_MOUSEMENU = 61584;
/*      */   private static final int SC_KEYMENU = 61696;
/*      */   private static final int SC_ARRANGE = 61712;
/*      */   private static final int SC_RESTORE = 61728;
/*      */   private static final int SC_TASKLIST = 61744;
/*      */   private static final int SC_SCREENSAVE = 61760;
/*      */   private static final int SC_HOTKEY = 61776;
/*      */   private static final int SC_DEFAULT = 61792;
/*      */   private static final int SC_MONITORPOWER = 61808;
/*      */   private static final int SC_CONTEXTHELP = 61824;
/*      */   private static final int SC_SEPARATOR = 61455;
/*      */   static final int SM_CXCURSOR = 13;
/*      */   static final int SM_CYCURSOR = 14;
/*      */   static final int SM_CMOUSEBUTTONS = 43;
/*      */   static final int SM_MOUSEWHEELPRESENT = 75;
/*      */   private static final int SIZE_RESTORED = 0;
/*      */   private static final int SIZE_MINIMIZED = 1;
/*      */   private static final int SIZE_MAXIMIZED = 2;
/*      */   private static final int WM_SIZE = 5;
/*      */   private static final int WM_ACTIVATE = 6;
/*      */   private static final int WA_INACTIVE = 0;
/*      */   private static final int WA_ACTIVE = 1;
/*      */   private static final int WA_CLICKACTIVE = 2;
/*      */   private static final int SW_NORMAL = 1;
/*      */   private static final int SW_SHOWMINNOACTIVE = 7;
/*      */   private static final int SW_SHOWDEFAULT = 10;
/*      */   private static final int SW_RESTORE = 9;
/*      */   private static final int SW_MAXIMIZE = 3;
/*      */   private static final int ICON_SMALL = 0;
/*      */   private static final int ICON_BIG = 1;
/*  143 */   private static final IntBuffer rect_buffer = BufferUtils.createIntBuffer(4);
/*  144 */   private static final Rect rect = new Rect();
/*      */   
/*      */   private static final long HWND_TOP = 0L;
/*      */   
/*      */   private static final long HWND_BOTTOM = 1L;
/*      */   
/*      */   private static final long HWND_TOPMOST = -1L;
/*      */   
/*      */   private static final long HWND_NOTOPMOST = -2L;
/*      */   
/*      */   private static final int SWP_NOSIZE = 1;
/*      */   
/*      */   private static final int SWP_NOMOVE = 2;
/*      */   
/*      */   private static final int SWP_NOZORDER = 4;
/*      */   
/*      */   private static final int SWP_FRAMECHANGED = 32;
/*      */   
/*      */   private static final int GWL_STYLE = -16;
/*      */   
/*      */   private static final int GWL_EXSTYLE = -20;
/*      */   
/*      */   private static final int WS_THICKFRAME = 262144;
/*      */   
/*      */   private static final int WS_MAXIMIZEBOX = 65536;
/*      */   
/*      */   private static final int HTCLIENT = 1;
/*      */   
/*      */   private static final int MK_XBUTTON1 = 32;
/*      */   
/*      */   private static final int MK_XBUTTON2 = 64;
/*      */   
/*      */   private static final int XBUTTON1 = 1;
/*      */   
/*      */   private static final int XBUTTON2 = 2;
/*      */   private static WindowsDisplay current_display;
/*      */   private static boolean cursor_clipped;
/*      */   private WindowsDisplayPeerInfo peer_info;
/*      */   private Object current_cursor;
/*      */   private static boolean hasParent;
/*      */   private Canvas parent;
/*      */   private long parent_hwnd;
/*      */   private FocusAdapter parent_focus_tracker;
/*      */   private AtomicBoolean parent_focused;
/*      */   private WindowsKeyboard keyboard;
/*      */   private WindowsMouse mouse;
/*      */   private boolean close_requested;
/*      */   private boolean is_dirty;
/*      */   private ByteBuffer current_gamma;
/*      */   private ByteBuffer saved_gamma;
/*      */   private DisplayMode current_mode;
/*      */   private boolean mode_set;
/*      */   private boolean isMinimized;
/*      */   private boolean isFocused;
/*      */   private boolean redoMakeContextCurrent;
/*      */   private boolean inAppActivate;
/*      */   private boolean resized;
/*      */   private boolean resizable;
/*      */   private boolean maximized;
/*      */   private int x;
/*      */   private int y;
/*      */   private int width;
/*      */   private int height;
/*      */   private long hwnd;
/*      */   private long hdc;
/*      */   private long small_icon;
/*      */   private long large_icon;
/*      */   private boolean iconsLoaded;
/*  212 */   private int captureMouse = -1;
/*      */   private boolean trackingMouse;
/*      */   private boolean mouseInside;
/*      */   
/*      */   static {
/*      */     try {
/*  218 */       Method windowProc = WindowsDisplay.class.getDeclaredMethod("handleMessage", new Class[] { long.class, int.class, long.class, long.class, long.class });
/*  219 */       setWindowProc(windowProc);
/*  220 */     } catch (NoSuchMethodException e) {
/*  221 */       throw new RuntimeException(e);
/*      */     } 
/*      */   }
/*      */   
/*      */   WindowsDisplay() {
/*  226 */     current_display = this;
/*      */   }
/*      */   
/*      */   public void createWindow(DrawableLWJGL drawable, DisplayMode mode, Canvas parent, int x, int y) throws LWJGLException {
/*  230 */     this.close_requested = false;
/*  231 */     this.is_dirty = false;
/*  232 */     this.isMinimized = false;
/*  233 */     this.isFocused = false;
/*  234 */     this.redoMakeContextCurrent = false;
/*  235 */     this.maximized = false;
/*  236 */     this.parent = parent;
/*  237 */     hasParent = (parent != null);
/*  238 */     this.parent_hwnd = (parent != null) ? getHwnd(parent) : 0L;
/*  239 */     this.hwnd = nCreateWindow(x, y, mode.getWidth(), mode.getHeight(), (Display.isFullscreen() || isUndecorated()), (parent != null), this.parent_hwnd);
/*  240 */     this.resizable = false;
/*  241 */     if (this.hwnd == 0L) {
/*  242 */       throw new LWJGLException("Failed to create window");
/*      */     }
/*  244 */     this.hdc = getDC(this.hwnd);
/*  245 */     if (this.hdc == 0L) {
/*  246 */       nDestroyWindow(this.hwnd);
/*  247 */       throw new LWJGLException("Failed to get dc");
/*      */     } 
/*      */     
/*      */     try {
/*  251 */       if (drawable instanceof DrawableGL) {
/*  252 */         int format = WindowsPeerInfo.choosePixelFormat(getHdc(), 0, 0, (PixelFormat)drawable.getPixelFormat(), (IntBuffer)null, true, true, false, true);
/*  253 */         WindowsPeerInfo.setPixelFormat(getHdc(), format);
/*      */       } else {
/*  255 */         this.peer_info = new WindowsDisplayPeerInfo(true);
/*  256 */         ((DrawableGLES)drawable).initialize(this.hwnd, this.hdc, 4, (PixelFormat)drawable.getPixelFormat());
/*      */       } 
/*  258 */       this.peer_info.initDC(getHwnd(), getHdc());
/*  259 */       showWindow(getHwnd(), 10);
/*      */       
/*  261 */       updateWidthAndHeight();
/*      */       
/*  263 */       if (parent == null) {
/*  264 */         if (Display.isResizable()) {
/*  265 */           setResizable(true);
/*      */         }
/*  267 */         setForegroundWindow(getHwnd());
/*      */       } else {
/*  269 */         this.parent_focused = new AtomicBoolean(false);
/*  270 */         parent.addFocusListener(this.parent_focus_tracker = new FocusAdapter() {
/*      */               public void focusGained(FocusEvent e) {
/*  272 */                 WindowsDisplay.this.parent_focused.set(true);
/*  273 */                 WindowsDisplay.this.clearAWTFocus();
/*      */               }
/*      */             });
/*  276 */         SwingUtilities.invokeLater(new Runnable() {
/*      */               public void run() {
/*  278 */                 WindowsDisplay.this.clearAWTFocus();
/*      */               }
/*      */             });
/*      */       } 
/*  282 */       grabFocus();
/*  283 */     } catch (LWJGLException e) {
/*  284 */       nReleaseDC(this.hwnd, this.hdc);
/*  285 */       nDestroyWindow(this.hwnd);
/*  286 */       throw e;
/*      */     } 
/*      */   }
/*      */   
/*      */   private void updateWidthAndHeight() {
/*  291 */     getClientRect(this.hwnd, rect_buffer);
/*  292 */     rect.copyFromBuffer(rect_buffer);
/*  293 */     this.width = rect.right - rect.left;
/*  294 */     this.height = rect.bottom - rect.top;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private static boolean isUndecorated() {
/*  300 */     return Display.getPrivilegedBoolean("org.lwjgl.opengl.Window.undecorated");
/*      */   }
/*      */   
/*      */   private static long getHwnd(Canvas parent) throws LWJGLException {
/*  304 */     AWTCanvasImplementation awt_impl = AWTGLCanvas.createImplementation();
/*  305 */     WindowsPeerInfo parent_peer_info = (WindowsPeerInfo)awt_impl.createPeerInfo(parent, null, null);
/*  306 */     ByteBuffer parent_peer_info_handle = parent_peer_info.lockAndGetHandle();
/*      */     try {
/*  308 */       return parent_peer_info.getHwnd();
/*      */     } finally {
/*  310 */       parent_peer_info.unlock();
/*      */     } 
/*      */   }
/*      */   
/*      */   public void destroyWindow() {
/*  315 */     if (this.parent != null) {
/*  316 */       this.parent.removeFocusListener(this.parent_focus_tracker);
/*  317 */       this.parent_focus_tracker = null;
/*      */     } 
/*      */     
/*  320 */     nReleaseDC(this.hwnd, this.hdc);
/*  321 */     nDestroyWindow(this.hwnd);
/*  322 */     freeLargeIcon();
/*  323 */     freeSmallIcon();
/*  324 */     resetCursorClipping();
/*      */   }
/*      */ 
/*      */   
/*      */   static void resetCursorClipping() {
/*  329 */     if (cursor_clipped) {
/*      */       try {
/*  331 */         clipCursor(null);
/*  332 */       } catch (LWJGLException e) {
/*  333 */         LWJGLUtil.log("Failed to reset cursor clipping: " + e);
/*      */       } 
/*  335 */       cursor_clipped = false;
/*      */     } 
/*      */   }
/*      */   
/*      */   private static void getGlobalClientRect(long hwnd, Rect rect) {
/*  340 */     rect_buffer.put(0, 0).put(1, 0);
/*  341 */     clientToScreen(hwnd, rect_buffer);
/*  342 */     int offset_x = rect_buffer.get(0);
/*  343 */     int offset_y = rect_buffer.get(1);
/*  344 */     getClientRect(hwnd, rect_buffer);
/*  345 */     rect.copyFromBuffer(rect_buffer);
/*  346 */     rect.offset(offset_x, offset_y);
/*      */   }
/*      */   
/*      */   static void setupCursorClipping(long hwnd) throws LWJGLException {
/*  350 */     cursor_clipped = true;
/*  351 */     getGlobalClientRect(hwnd, rect);
/*  352 */     rect.copyToBuffer(rect_buffer);
/*  353 */     clipCursor(rect_buffer);
/*      */   }
/*      */ 
/*      */   
/*      */   public void switchDisplayMode(DisplayMode mode) throws LWJGLException {
/*  358 */     nSwitchDisplayMode(mode);
/*  359 */     this.current_mode = mode;
/*  360 */     this.mode_set = true;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void appActivate(boolean active) {
/*  368 */     if (this.inAppActivate) {
/*      */       return;
/*      */     }
/*  371 */     this.inAppActivate = true;
/*  372 */     this.isFocused = active;
/*  373 */     if (active) {
/*  374 */       if (Display.isFullscreen()) {
/*  375 */         restoreDisplayMode();
/*      */       }
/*  377 */       if (this.parent == null) {
/*  378 */         setForegroundWindow(getHwnd());
/*      */       }
/*  380 */       setFocus(getHwnd());
/*  381 */       this.redoMakeContextCurrent = true;
/*  382 */       if (Display.isFullscreen()) {
/*  383 */         updateClipping();
/*      */       }
/*  385 */       if (this.keyboard != null)
/*  386 */         this.keyboard.fireLostKeyEvents(); 
/*  387 */     } else if (Display.isFullscreen()) {
/*  388 */       showWindow(getHwnd(), 7);
/*  389 */       resetDisplayMode();
/*      */     } else {
/*  391 */       updateClipping();
/*  392 */     }  updateCursor();
/*  393 */     this.inAppActivate = false;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void clearAWTFocus() {
/*  401 */     this.parent.setFocusable(false);
/*  402 */     this.parent.setFocusable(true);
/*      */ 
/*      */     
/*  405 */     KeyboardFocusManager.getCurrentKeyboardFocusManager().clearGlobalFocusOwner();
/*      */   }
/*      */   
/*      */   private void grabFocus() {
/*  409 */     if (this.parent == null) {
/*  410 */       setFocus(getHwnd());
/*      */     } else {
/*  412 */       SwingUtilities.invokeLater(new Runnable() {
/*      */             public void run() {
/*  414 */               WindowsDisplay.this.parent.requestFocus();
/*      */             }
/*      */           });
/*      */     } 
/*      */   }
/*      */   private void restoreDisplayMode() {
/*      */     try {
/*  421 */       doSetGammaRamp(this.current_gamma);
/*  422 */     } catch (LWJGLException e) {
/*  423 */       LWJGLUtil.log("Failed to restore gamma: " + e.getMessage());
/*      */     } 
/*      */     
/*  426 */     if (!this.mode_set) {
/*  427 */       this.mode_set = true;
/*      */       try {
/*  429 */         nSwitchDisplayMode(this.current_mode);
/*  430 */       } catch (LWJGLException e) {
/*  431 */         LWJGLUtil.log("Failed to restore display mode: " + e.getMessage());
/*      */       } 
/*      */     } 
/*      */   }
/*      */   
/*      */   public void resetDisplayMode() {
/*      */     try {
/*  438 */       doSetGammaRamp(this.saved_gamma);
/*  439 */     } catch (LWJGLException e) {
/*  440 */       LWJGLUtil.log("Failed to reset gamma ramp: " + e.getMessage());
/*      */     } 
/*  442 */     this.current_gamma = this.saved_gamma;
/*  443 */     if (this.mode_set) {
/*  444 */       this.mode_set = false;
/*  445 */       nResetDisplayMode();
/*      */     } 
/*  447 */     resetCursorClipping();
/*      */   }
/*      */ 
/*      */   
/*      */   public int getGammaRampLength() {
/*  452 */     return 256;
/*      */   }
/*      */   
/*      */   public void setGammaRamp(FloatBuffer gammaRamp) throws LWJGLException {
/*  456 */     doSetGammaRamp(convertToNativeRamp(gammaRamp));
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private void doSetGammaRamp(ByteBuffer native_gamma) throws LWJGLException {
/*  462 */     nSetGammaRamp(native_gamma);
/*  463 */     this.current_gamma = native_gamma;
/*      */   }
/*      */ 
/*      */   
/*      */   public String getAdapter() {
/*      */     try {
/*  469 */       String maxObjNo = WindowsRegistry.queryRegistrationKey(3, "HARDWARE\\DeviceMap\\Video", "MaxObjectNumber");
/*      */ 
/*      */ 
/*      */       
/*  473 */       int maxObjectNumber = maxObjNo.charAt(0);
/*  474 */       String vga_driver_value = "";
/*  475 */       for (int i = 0; i < maxObjectNumber; i++) {
/*  476 */         String adapter_string = WindowsRegistry.queryRegistrationKey(3, "HARDWARE\\DeviceMap\\Video", "\\Device\\Video" + i);
/*      */ 
/*      */ 
/*      */         
/*  480 */         String root_key = "\\registry\\machine\\";
/*  481 */         if (adapter_string.toLowerCase().startsWith(root_key)) {
/*  482 */           String driver_value = WindowsRegistry.queryRegistrationKey(3, adapter_string.substring(root_key.length()), "InstalledDisplayDrivers");
/*      */ 
/*      */ 
/*      */           
/*  486 */           if (driver_value.toUpperCase().startsWith("VGA")) {
/*  487 */             vga_driver_value = driver_value;
/*  488 */           } else if (!driver_value.toUpperCase().startsWith("RDP") && !driver_value.toUpperCase().startsWith("NMNDD")) {
/*  489 */             return driver_value;
/*      */           } 
/*      */         } 
/*      */       } 
/*  493 */       if (!vga_driver_value.equals("")) {
/*  494 */         return vga_driver_value;
/*      */       }
/*  496 */     } catch (LWJGLException e) {
/*  497 */       LWJGLUtil.log("Exception occurred while querying registry: " + e);
/*      */     } 
/*  499 */     return null;
/*      */   }
/*      */   
/*      */   public String getVersion() {
/*  503 */     String driver = getAdapter();
/*  504 */     if (driver != null) {
/*  505 */       String[] drivers = driver.split(",");
/*  506 */       if (drivers.length > 0) {
/*  507 */         WindowsFileVersion version = nGetVersion(drivers[0] + ".dll");
/*  508 */         if (version != null)
/*  509 */           return version.toString(); 
/*      */       } 
/*      */     } 
/*  512 */     return null;
/*      */   }
/*      */ 
/*      */   
/*      */   public DisplayMode init() throws LWJGLException {
/*  517 */     this.current_gamma = this.saved_gamma = getCurrentGammaRamp();
/*  518 */     return this.current_mode = getCurrentDisplayMode();
/*      */   }
/*      */ 
/*      */   
/*      */   public void setTitle(String title) {
/*  523 */     ByteBuffer buffer = MemoryUtil.encodeUTF16(title);
/*  524 */     nSetTitle(this.hwnd, MemoryUtil.getAddress0(buffer));
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isCloseRequested() {
/*  529 */     boolean saved = this.close_requested;
/*  530 */     this.close_requested = false;
/*  531 */     return saved;
/*      */   }
/*      */   
/*      */   public boolean isVisible() {
/*  535 */     return !this.isMinimized;
/*      */   }
/*      */   
/*      */   public boolean isActive() {
/*  539 */     return this.isFocused;
/*      */   }
/*      */   
/*      */   public boolean isDirty() {
/*  543 */     boolean saved = this.is_dirty;
/*  544 */     this.is_dirty = false;
/*  545 */     return saved;
/*      */   }
/*      */   
/*      */   public PeerInfo createPeerInfo(PixelFormat pixel_format, ContextAttribs attribs) throws LWJGLException {
/*  549 */     this.peer_info = new WindowsDisplayPeerInfo(false);
/*  550 */     return this.peer_info;
/*      */   }
/*      */   
/*      */   public void update() {
/*  554 */     nUpdate();
/*      */     
/*  556 */     if (!this.isFocused && this.parent != null && this.parent_focused.compareAndSet(true, false)) {
/*  557 */       setFocus(getHwnd());
/*      */     }
/*      */     
/*  560 */     if (this.redoMakeContextCurrent) {
/*  561 */       this.redoMakeContextCurrent = false;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*      */       try {
/*  568 */         Context context = ((DrawableLWJGL)Display.getDrawable()).getContext();
/*  569 */         if (context != null && context.isCurrent())
/*  570 */           context.makeCurrent(); 
/*  571 */       } catch (LWJGLException e) {
/*  572 */         LWJGLUtil.log("Exception occurred while trying to make context current: " + e);
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void reshape(int x, int y, int width, int height) {
/*  579 */     nReshape(getHwnd(), x, y, width, height, (Display.isFullscreen() || isUndecorated()), (this.parent != null));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean hasWheel() {
/*  586 */     return this.mouse.hasWheel();
/*      */   }
/*      */   
/*      */   public int getButtonCount() {
/*  590 */     return this.mouse.getButtonCount();
/*      */   }
/*      */   
/*      */   public void createMouse() throws LWJGLException {
/*  594 */     this.mouse = new WindowsMouse(getHwnd());
/*      */   }
/*      */   
/*      */   public void destroyMouse() {
/*  598 */     if (this.mouse != null)
/*  599 */       this.mouse.destroy(); 
/*  600 */     this.mouse = null;
/*      */   }
/*      */   
/*      */   public void pollMouse(IntBuffer coord_buffer, ByteBuffer buttons) {
/*  604 */     this.mouse.poll(coord_buffer, buttons);
/*      */   }
/*      */   
/*      */   public void readMouse(ByteBuffer buffer) {
/*  608 */     this.mouse.read(buffer);
/*      */   }
/*      */   
/*      */   public void grabMouse(boolean grab) {
/*  612 */     this.mouse.grab(grab, shouldGrab());
/*  613 */     updateCursor();
/*      */   }
/*      */   
/*      */   public int getNativeCursorCapabilities() {
/*  617 */     return 1;
/*      */   }
/*      */   
/*      */   public void setCursorPosition(int x, int y) {
/*  621 */     getGlobalClientRect(getHwnd(), rect);
/*  622 */     int transformed_x = rect.left + x;
/*  623 */     int transformed_y = rect.bottom - 1 - y;
/*  624 */     nSetCursorPosition(transformed_x, transformed_y);
/*  625 */     setMousePosition(x, y);
/*      */   }
/*      */ 
/*      */   
/*      */   public void setNativeCursor(Object handle) throws LWJGLException {
/*  630 */     this.current_cursor = handle;
/*  631 */     updateCursor();
/*      */   }
/*      */   
/*      */   private void updateCursor() {
/*      */     try {
/*  636 */       if (this.mouse != null && shouldGrab())
/*  637 */       { nSetNativeCursor(getHwnd(), this.mouse.getBlankCursor()); }
/*      */       else
/*  639 */       { nSetNativeCursor(getHwnd(), this.current_cursor); } 
/*  640 */     } catch (LWJGLException e) {
/*  641 */       LWJGLUtil.log("Failed to update cursor: " + e);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public int getMinCursorSize() {
/*  647 */     return getSystemMetrics(13);
/*      */   }
/*      */   
/*      */   public int getMaxCursorSize() {
/*  651 */     return getSystemMetrics(13);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private long getHwnd() {
/*  659 */     return this.hwnd;
/*      */   }
/*      */   
/*      */   private long getHdc() {
/*  663 */     return this.hdc;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   static void centerCursor(long hwnd) {
/*  671 */     if (getForegroundWindow() != hwnd && !hasParent)
/*      */       return; 
/*  673 */     getGlobalClientRect(hwnd, rect);
/*  674 */     int local_offset_x = rect.left;
/*  675 */     int local_offset_y = rect.top;
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  680 */     int center_x = (rect.left + rect.right) / 2;
/*  681 */     int center_y = (rect.top + rect.bottom) / 2;
/*  682 */     nSetCursorPosition(center_x, center_y);
/*  683 */     int local_x = center_x - local_offset_x;
/*  684 */     int local_y = center_y - local_offset_y;
/*  685 */     if (current_display != null)
/*  686 */       current_display.setMousePosition(local_x, transformY(hwnd, local_y)); 
/*      */   }
/*      */   
/*      */   private void setMousePosition(int x, int y) {
/*  690 */     if (this.mouse != null) {
/*  691 */       this.mouse.setPosition(x, y);
/*      */     }
/*      */   }
/*      */   
/*      */   public void createKeyboard() throws LWJGLException {
/*  696 */     this.keyboard = new WindowsKeyboard();
/*      */   }
/*      */   
/*      */   public void destroyKeyboard() {
/*  700 */     this.keyboard = null;
/*      */   }
/*      */   
/*      */   public void pollKeyboard(ByteBuffer keyDownBuffer) {
/*  704 */     this.keyboard.poll(keyDownBuffer);
/*      */   }
/*      */   
/*      */   public void readKeyboard(ByteBuffer buffer) {
/*  708 */     this.keyboard.read(buffer);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object createCursor(int width, int height, int xHotspot, int yHotspot, int numImages, IntBuffer images, IntBuffer delays) throws LWJGLException {
/*  716 */     return doCreateCursor(width, height, xHotspot, yHotspot, numImages, images, delays);
/*      */   }
/*      */   
/*      */   static Object doCreateCursor(int width, int height, int xHotspot, int yHotspot, int numImages, IntBuffer images, IntBuffer delays) throws LWJGLException {
/*  720 */     return nCreateCursor(width, height, xHotspot, yHotspot, numImages, images, images.position(), delays, (delays != null) ? delays.position() : -1);
/*      */   }
/*      */   
/*      */   public void destroyCursor(Object cursorHandle) {
/*  724 */     doDestroyCursor(cursorHandle);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public int getPbufferCapabilities() {
/*      */     try {
/*  731 */       return nGetPbufferCapabilities(new PixelFormat(0, 0, 0, 0, 0, 0, 0, 0, false));
/*  732 */     } catch (LWJGLException e) {
/*  733 */       LWJGLUtil.log("Exception occurred while determining pbuffer capabilities: " + e);
/*  734 */       return 0;
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isBufferLost(PeerInfo handle) {
/*  740 */     return ((WindowsPbufferPeerInfo)handle).isBufferLost();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public PeerInfo createPbuffer(int width, int height, PixelFormat pixel_format, ContextAttribs attribs, IntBuffer pixelFormatCaps, IntBuffer pBufferAttribs) throws LWJGLException {
/*  746 */     return new WindowsPbufferPeerInfo(width, height, pixel_format, pixelFormatCaps, pBufferAttribs);
/*      */   }
/*      */   
/*      */   public void setPbufferAttrib(PeerInfo handle, int attrib, int value) {
/*  750 */     ((WindowsPbufferPeerInfo)handle).setPbufferAttrib(attrib, value);
/*      */   }
/*      */   
/*      */   public void bindTexImageToPbuffer(PeerInfo handle, int buffer) {
/*  754 */     ((WindowsPbufferPeerInfo)handle).bindTexImageToPbuffer(buffer);
/*      */   }
/*      */   
/*      */   public void releaseTexImageFromPbuffer(PeerInfo handle, int buffer) {
/*  758 */     ((WindowsPbufferPeerInfo)handle).releaseTexImageFromPbuffer(buffer);
/*      */   }
/*      */   
/*      */   private void freeSmallIcon() {
/*  762 */     if (this.small_icon != 0L) {
/*  763 */       destroyIcon(this.small_icon);
/*  764 */       this.small_icon = 0L;
/*      */     } 
/*      */   }
/*      */   
/*      */   private void freeLargeIcon() {
/*  769 */     if (this.large_icon != 0L) {
/*  770 */       destroyIcon(this.large_icon);
/*  771 */       this.large_icon = 0L;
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
/*      */   public int setIcon(ByteBuffer[] icons) {
/*  788 */     boolean done_small = false;
/*  789 */     boolean done_large = false;
/*  790 */     int used = 0;
/*      */     
/*  792 */     int small_icon_size = 16;
/*  793 */     int large_icon_size = 32;
/*  794 */     for (ByteBuffer icon : icons) {
/*  795 */       int size = icon.limit() / 4;
/*      */       
/*  797 */       if ((int)Math.sqrt(size) == small_icon_size && !done_small) {
/*  798 */         long small_new_icon = createIcon(small_icon_size, small_icon_size, icon.asIntBuffer());
/*  799 */         sendMessage(this.hwnd, 128L, 0L, small_new_icon);
/*  800 */         freeSmallIcon();
/*  801 */         this.small_icon = small_new_icon;
/*  802 */         used++;
/*  803 */         done_small = true;
/*      */       } 
/*  805 */       if ((int)Math.sqrt(size) == large_icon_size && !done_large) {
/*  806 */         long large_new_icon = createIcon(large_icon_size, large_icon_size, icon.asIntBuffer());
/*  807 */         sendMessage(this.hwnd, 128L, 1L, large_new_icon);
/*  808 */         freeLargeIcon();
/*  809 */         this.large_icon = large_new_icon;
/*  810 */         used++;
/*  811 */         done_large = true;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  817 */         this.iconsLoaded = false;
/*      */ 
/*      */         
/*  820 */         long time = System.nanoTime();
/*  821 */         long MAX_WAIT = 500000000L;
/*      */         while (true) {
/*  823 */           nUpdate();
/*  824 */           if (this.iconsLoaded || MAX_WAIT < System.nanoTime() - time) {
/*      */             break;
/*      */           }
/*  827 */           Thread.yield();
/*      */         } 
/*      */       } 
/*      */     } 
/*      */     
/*  832 */     return used;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void handleMouseButton(int button, int state, long millis) {
/*  842 */     if (this.mouse != null) {
/*  843 */       this.mouse.handleMouseButton((byte)button, (byte)state, millis);
/*      */ 
/*      */       
/*  846 */       if (this.captureMouse == -1 && button != -1 && state == 1) {
/*  847 */         this.captureMouse = button;
/*  848 */         nSetCapture(this.hwnd);
/*      */       } 
/*      */ 
/*      */       
/*  852 */       if (this.captureMouse != -1 && button == this.captureMouse && state == 0) {
/*  853 */         this.captureMouse = -1;
/*  854 */         nReleaseCapture();
/*      */       } 
/*      */     } 
/*      */   }
/*      */   
/*      */   private boolean shouldGrab() {
/*  860 */     return (!this.isMinimized && this.isFocused && Mouse.isGrabbed());
/*      */   }
/*      */   
/*      */   private void handleMouseMoved(int x, int y, long millis) {
/*  864 */     if (this.mouse != null) {
/*  865 */       this.mouse.handleMouseMoved(x, y, millis, shouldGrab());
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void handleMouseScrolled(int amount, long millis) {
/*  873 */     if (this.mouse != null) {
/*  874 */       this.mouse.handleMouseScrolled(amount, millis);
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   private void handleChar(long wParam, long lParam, long millis) {
/*  880 */     byte previous_state = (byte)(int)(lParam >>> 30L & 0x1L);
/*  881 */     byte state = (byte)(int)(1L - (lParam >>> 31L & 0x1L));
/*  882 */     boolean repeat = (state == previous_state);
/*  883 */     if (this.keyboard != null)
/*  884 */       this.keyboard.handleChar((int)(wParam & 0xFFFFL), millis, repeat); 
/*      */   }
/*      */   
/*      */   private void handleKeyButton(long wParam, long lParam, long millis) {
/*  888 */     if (this.keyboard == null) {
/*      */       return;
/*      */     }
/*  891 */     byte previous_state = (byte)(int)(lParam >>> 30L & 0x1L);
/*  892 */     byte state = (byte)(int)(1L - (lParam >>> 31L & 0x1L));
/*  893 */     boolean repeat = (state == previous_state);
/*  894 */     byte extended = (byte)(int)(lParam >>> 24L & 0x1L);
/*  895 */     int scan_code = (int)(lParam >>> 16L & 0xFFL);
/*      */     
/*  897 */     this.keyboard.handleKey((int)wParam, scan_code, (extended != 0), state, millis, repeat);
/*      */   }
/*      */   
/*      */   private static int transformY(long hwnd, int y) {
/*  901 */     getClientRect(hwnd, rect_buffer);
/*  902 */     rect.copyFromBuffer(rect_buffer);
/*  903 */     return rect.bottom - rect.top - 1 - y;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static long handleMessage(long hwnd, int msg, long wParam, long lParam, long millis) {
/*  911 */     if (current_display != null) {
/*  912 */       return current_display.doHandleMessage(hwnd, msg, wParam, lParam, millis);
/*      */     }
/*  914 */     return defWindowProc(hwnd, msg, wParam, lParam);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private void checkCursorState() {
/*  920 */     updateClipping();
/*      */   }
/*      */   
/*      */   private void updateClipping() {
/*  924 */     if ((Display.isFullscreen() || (this.mouse != null && this.mouse.isGrabbed())) && !this.isMinimized && this.isFocused && (getForegroundWindow() == getHwnd() || hasParent)) {
/*      */       try {
/*  926 */         setupCursorClipping(getHwnd());
/*  927 */       } catch (LWJGLException e) {
/*  928 */         LWJGLUtil.log("setupCursorClipping failed: " + e.getMessage());
/*      */       } 
/*      */     } else {
/*  931 */       resetCursorClipping();
/*      */     } 
/*      */   }
/*      */   
/*      */   private void setMinimized(boolean m) {
/*  936 */     this.isMinimized = m;
/*  937 */     checkCursorState();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private long doHandleMessage(long hwnd, int msg, long wParam, long lParam, long millis) {
/*      */     int xPos;
/*      */     int yPos;
/*      */     int dwheel;
/*  951 */     if (this.parent != null && !this.isFocused) {
/*  952 */       switch (msg) {
/*      */         case 513:
/*      */         case 516:
/*      */         case 519:
/*      */         case 523:
/*  957 */           sendMessage(this.parent_hwnd, msg, wParam, lParam);
/*      */           break;
/*      */       } 
/*      */     }
/*  961 */     switch (msg) {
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
/*      */       case 6:
/*  973 */         return 0L;
/*      */       case 5:
/*  975 */         switch ((int)wParam) {
/*      */           case 0:
/*      */           case 2:
/*  978 */             this.maximized = ((int)wParam == 2);
/*  979 */             this.resized = true;
/*  980 */             updateWidthAndHeight();
/*  981 */             setMinimized(false);
/*      */             break;
/*      */           case 1:
/*  984 */             setMinimized(true);
/*      */             break;
/*      */         } 
/*      */         break;
/*      */       case 532:
/*  989 */         this.resized = true;
/*  990 */         updateWidthAndHeight();
/*      */         break;
/*      */       case 32:
/*  993 */         if ((lParam & 0xFFFFL) == 1L) {
/*      */ 
/*      */           
/*  996 */           updateCursor();
/*  997 */           return -1L;
/*      */         } 
/*      */         
/* 1000 */         return defWindowProc(hwnd, msg, wParam, lParam);
/*      */       
/*      */       case 8:
/* 1003 */         appActivate(false);
/* 1004 */         return 0L;
/*      */       case 7:
/* 1006 */         appActivate(true);
/* 1007 */         return 0L;
/*      */       case 33:
/* 1009 */         if (this.parent != null) {
/* 1010 */           if (!this.isFocused)
/* 1011 */             grabFocus(); 
/* 1012 */           return 3L;
/*      */         } 
/*      */         break;
/*      */       case 512:
/* 1016 */         xPos = (short)(int)(lParam & 0xFFFFL);
/* 1017 */         yPos = transformY(getHwnd(), (short)(int)(lParam >> 16L & 0xFFFFL));
/* 1018 */         handleMouseMoved(xPos, yPos, millis);
/* 1019 */         checkCursorState();
/* 1020 */         this.mouseInside = true;
/* 1021 */         if (!this.trackingMouse) {
/* 1022 */           this.trackingMouse = nTrackMouseEvent(hwnd);
/*      */         }
/* 1024 */         return 0L;
/*      */       case 522:
/* 1026 */         dwheel = (short)(int)(wParam >> 16L & 0xFFFFL);
/* 1027 */         handleMouseScrolled(dwheel, millis);
/* 1028 */         return 0L;
/*      */       case 513:
/* 1030 */         handleMouseButton(0, 1, millis);
/* 1031 */         return 0L;
/*      */       case 514:
/* 1033 */         handleMouseButton(0, 0, millis);
/* 1034 */         return 0L;
/*      */       case 516:
/* 1036 */         handleMouseButton(1, 1, millis);
/* 1037 */         return 0L;
/*      */       case 517:
/* 1039 */         handleMouseButton(1, 0, millis);
/* 1040 */         return 0L;
/*      */       case 519:
/* 1042 */         handleMouseButton(2, 1, millis);
/* 1043 */         return 0L;
/*      */       case 520:
/* 1045 */         handleMouseButton(2, 0, millis);
/* 1046 */         return 0L;
/*      */       case 524:
/* 1048 */         if (wParam >> 16L == 1L) {
/* 1049 */           handleMouseButton(3, 0, millis);
/*      */         } else {
/* 1051 */           handleMouseButton(4, 0, millis);
/*      */         } 
/* 1053 */         return 1L;
/*      */       case 523:
/* 1055 */         if ((wParam & 0xFFL) == 32L) {
/* 1056 */           handleMouseButton(3, 1, millis);
/*      */         } else {
/* 1058 */           handleMouseButton(4, 1, millis);
/*      */         } 
/* 1060 */         return 1L;
/*      */       case 258:
/*      */       case 262:
/* 1063 */         handleChar(wParam, lParam, millis);
/* 1064 */         return 0L;
/*      */ 
/*      */       
/*      */       case 257:
/*      */       case 261:
/* 1069 */         if (wParam == 44L && this.keyboard != null && !this.keyboard.isKeyDown(183)) {
/*      */ 
/*      */           
/* 1072 */           long fake_lparam = lParam & 0x7FFFFFFFL;
/*      */           
/* 1074 */           fake_lparam &= 0xFFFFFFFFBFFFFFFFL;
/* 1075 */           handleKeyButton(wParam, fake_lparam, millis);
/*      */         } 
/*      */ 
/*      */       
/*      */       case 256:
/*      */       case 260:
/* 1081 */         handleKeyButton(wParam, lParam, millis);
/*      */         break;
/*      */       case 18:
/* 1084 */         this.close_requested = true;
/* 1085 */         return 0L;
/*      */       case 274:
/* 1087 */         switch ((int)(wParam & 0xFFF0L)) {
/*      */           case 61584:
/*      */           case 61696:
/*      */           case 61760:
/*      */           case 61808:
/* 1092 */             return 0L;
/*      */           case 61536:
/* 1094 */             this.close_requested = true;
/* 1095 */             return 0L;
/*      */         } 
/*      */         
/*      */         break;
/*      */       
/*      */       case 15:
/* 1101 */         this.is_dirty = true;
/*      */         break;
/*      */       case 675:
/* 1104 */         this.mouseInside = false;
/* 1105 */         this.trackingMouse = false;
/*      */         break;
/*      */       case 31:
/* 1108 */         nReleaseCapture();
/*      */       
/*      */       case 533:
/* 1111 */         if (this.captureMouse != -1) {
/* 1112 */           handleMouseButton(this.captureMouse, 0, millis);
/* 1113 */           this.captureMouse = -1;
/*      */         } 
/* 1115 */         return 0L;
/*      */       case 71:
/* 1117 */         if (getWindowRect(hwnd, rect_buffer)) {
/* 1118 */           rect.copyFromBuffer(rect_buffer);
/* 1119 */           this.x = rect.top;
/* 1120 */           this.y = rect.bottom; break;
/*      */         } 
/* 1122 */         LWJGLUtil.log("WM_WINDOWPOSCHANGED: Unable to get window rect");
/*      */         break;
/*      */       
/*      */       case 127:
/* 1126 */         this.iconsLoaded = true;
/*      */         break;
/*      */     } 
/*      */     
/* 1130 */     return defWindowProc(hwnd, msg, wParam, lParam);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public int getX() {
/* 1136 */     return this.x;
/*      */   }
/*      */   
/*      */   public int getY() {
/* 1140 */     return this.y;
/*      */   }
/*      */   
/*      */   public int getWidth() {
/* 1144 */     return this.width;
/*      */   }
/*      */   
/*      */   public int getHeight() {
/* 1148 */     return this.height;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isInsideWindow() {
/* 1154 */     return this.mouseInside;
/*      */   }
/*      */   
/*      */   public void setResizable(boolean resizable) {
/* 1158 */     if (this.resizable != resizable) {
/* 1159 */       int style = (int)getWindowLongPtr(this.hwnd, -16);
/* 1160 */       int styleex = (int)getWindowLongPtr(this.hwnd, -20);
/*      */ 
/*      */       
/* 1163 */       if (resizable && !Display.isFullscreen()) {
/* 1164 */         setWindowLongPtr(this.hwnd, -16, (style |= 0x50000));
/*      */       } else {
/* 1166 */         setWindowLongPtr(this.hwnd, -16, (style &= 0xFFFAFFFF));
/*      */       } 
/*      */ 
/*      */ 
/*      */       
/* 1171 */       getClientRect(this.hwnd, rect_buffer);
/* 1172 */       rect.copyFromBuffer(rect_buffer);
/* 1173 */       adjustWindowRectEx(rect_buffer, style, false, styleex);
/* 1174 */       rect.copyFromBuffer(rect_buffer);
/*      */ 
/*      */       
/* 1177 */       setWindowPos(this.hwnd, 0L, 0, 0, rect.right - rect.left, rect.bottom - rect.top, 38L);
/*      */       
/* 1179 */       updateWidthAndHeight();
/* 1180 */       this.resized = false;
/*      */     } 
/* 1182 */     this.resizable = resizable;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean wasResized() {
/* 1188 */     if (this.resized) {
/* 1189 */       this.resized = false;
/* 1190 */       return true;
/*      */     } 
/* 1192 */     return false;
/*      */   }
/*      */   
/*      */   public float getPixelScaleFactor() {
/* 1196 */     return 1.0F;
/*      */   } private static native long nCreateWindow(int paramInt1, int paramInt2, int paramInt3, int paramInt4, boolean paramBoolean1, boolean paramBoolean2, long paramLong) throws LWJGLException; private static native void nReleaseDC(long paramLong1, long paramLong2); private static native void nDestroyWindow(long paramLong); private static native void clipCursor(IntBuffer paramIntBuffer) throws LWJGLException; private static native void nSwitchDisplayMode(DisplayMode paramDisplayMode) throws LWJGLException; private static native void showWindow(long paramLong, int paramInt); private static native void setForegroundWindow(long paramLong); private static native void setFocus(long paramLong); private static native void nResetDisplayMode(); private static native ByteBuffer convertToNativeRamp(FloatBuffer paramFloatBuffer) throws LWJGLException; private static native ByteBuffer getCurrentGammaRamp() throws LWJGLException; private static native void nSetGammaRamp(ByteBuffer paramByteBuffer) throws LWJGLException; private native WindowsFileVersion nGetVersion(String paramString); private static native DisplayMode getCurrentDisplayMode() throws LWJGLException; private static native void nSetTitle(long paramLong1, long paramLong2); private static native void nUpdate(); private static native void nReshape(long paramLong, int paramInt1, int paramInt2, int paramInt3, int paramInt4, boolean paramBoolean1, boolean paramBoolean2); public native DisplayMode[] getAvailableDisplayModes() throws LWJGLException; private static native void nSetCursorPosition(int paramInt1, int paramInt2); static native void nSetNativeCursor(long paramLong, Object paramObject) throws LWJGLException; static native int getSystemMetrics(int paramInt); private static native long getDllInstance(); private static native long getDC(long paramLong); private static native long getDesktopWindow(); private static native long getForegroundWindow(); public static native ByteBuffer nCreateCursor(int paramInt1, int paramInt2, int paramInt3, int paramInt4, int paramInt5, IntBuffer paramIntBuffer1, int paramInt6, IntBuffer paramIntBuffer2, int paramInt7) throws LWJGLException; static native void doDestroyCursor(Object paramObject); private native int nGetPbufferCapabilities(PixelFormat paramPixelFormat) throws LWJGLException; private static native long createIcon(int paramInt1, int paramInt2, IntBuffer paramIntBuffer); private static native void destroyIcon(long paramLong); private static native long sendMessage(long paramLong1, long paramLong2, long paramLong3, long paramLong4); private static native long setWindowLongPtr(long paramLong1, int paramInt, long paramLong2); private static native long getWindowLongPtr(long paramLong, int paramInt); private static native boolean setWindowPos(long paramLong1, long paramLong2, int paramInt1, int paramInt2, int paramInt3, int paramInt4, long paramLong3); private static native long nSetCapture(long paramLong); private static native boolean nReleaseCapture(); private static native void getClientRect(long paramLong, IntBuffer paramIntBuffer);
/*      */   private static native void clientToScreen(long paramLong, IntBuffer paramIntBuffer);
/*      */   private static native void setWindowProc(Method paramMethod);
/*      */   private static native long defWindowProc(long paramLong1, int paramInt, long paramLong2, long paramLong3);
/*      */   private native boolean getWindowRect(long paramLong, IntBuffer paramIntBuffer);
/*      */   private native boolean nTrackMouseEvent(long paramLong);
/*      */   private native boolean adjustWindowRectEx(IntBuffer paramIntBuffer, int paramInt1, boolean paramBoolean, int paramInt2);
/*      */   private static final class Rect { public int top; public int bottom;
/*      */     public void copyToBuffer(IntBuffer buffer) {
/* 1206 */       buffer.put(0, this.top).put(1, this.bottom).put(2, this.left).put(3, this.right);
/*      */     } public int left; public int right;
/*      */     private Rect() {}
/*      */     public void copyFromBuffer(IntBuffer buffer) {
/* 1210 */       this.top = buffer.get(0);
/* 1211 */       this.bottom = buffer.get(1);
/* 1212 */       this.left = buffer.get(2);
/* 1213 */       this.right = buffer.get(3);
/*      */     }
/*      */     
/*      */     public void offset(int offset_x, int offset_y) {
/* 1217 */       this.left += offset_x;
/* 1218 */       this.right += offset_x;
/* 1219 */       this.top += offset_y;
/* 1220 */       this.bottom += offset_y;
/*      */     }
/*      */     
/*      */     public static void intersect(Rect r1, Rect r2, Rect dst) {
/* 1224 */       dst.top = Math.max(r1.top, r2.top);
/* 1225 */       dst.bottom = Math.min(r1.bottom, r2.bottom);
/* 1226 */       dst.left = Math.max(r1.left, r2.left);
/* 1227 */       dst.right = Math.min(r1.right, r2.right);
/*      */     }
/*      */     
/*      */     public String toString() {
/* 1231 */       return "Rect: top = " + this.top + " bottom = " + this.bottom + " left = " + this.left + " right = " + this.right + ", width: " + (this.right - this.left) + ", height: " + (this.bottom - this.top);
/*      */     } }
/*      */ 
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\lwjgl\opengl\WindowsDisplay.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */