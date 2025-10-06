/*     */ package org.lwjgl.opengl;
/*     */ 
/*     */ import java.awt.Canvas;
/*     */ import java.awt.Robot;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.nio.FloatBuffer;
/*     */ import java.nio.IntBuffer;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import org.lwjgl.BufferUtils;
/*     */ import org.lwjgl.LWJGLException;
/*     */ import org.lwjgl.LWJGLUtil;
/*     */ import org.lwjgl.MemoryUtil;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ final class MacOSXDisplay
/*     */   implements DisplayImplementation
/*     */ {
/*     */   private static final int PBUFFER_HANDLE_SIZE = 24;
/*     */   private static final int GAMMA_LENGTH = 256;
/*     */   private Canvas canvas;
/*     */   private Robot robot;
/*     */   private MacOSXMouseEventQueue mouse_queue;
/*     */   private KeyboardEventQueue keyboard_queue;
/*     */   private DisplayMode requested_mode;
/*     */   private MacOSXNativeMouse mouse;
/*     */   private MacOSXNativeKeyboard keyboard;
/*     */   private ByteBuffer window;
/*     */   private ByteBuffer context;
/*     */   private boolean skipViewportValue = false;
/*  83 */   private static final IntBuffer current_viewport = BufferUtils.createIntBuffer(16);
/*     */   
/*     */   private boolean mouseInsideWindow;
/*     */   
/*     */   private boolean close_requested;
/*     */   
/*     */   private boolean native_mode = true;
/*     */   
/*     */   private boolean updateNativeCursor = false;
/*     */   
/*  93 */   private long currentNativeCursor = 0L;
/*     */   
/*     */   private boolean enableHighDPI = false;
/*     */   
/*  97 */   private float scaleFactor = 1.0F;
/*     */ 
/*     */   
/*     */   private native ByteBuffer nCreateWindow(int paramInt1, int paramInt2, int paramInt3, int paramInt4, boolean paramBoolean1, boolean paramBoolean2, boolean paramBoolean3, boolean paramBoolean4, boolean paramBoolean5, boolean paramBoolean6, ByteBuffer paramByteBuffer1, ByteBuffer paramByteBuffer2) throws LWJGLException;
/*     */ 
/*     */   
/*     */   private native Object nGetCurrentDisplayMode();
/*     */ 
/*     */   
/*     */   private native void nGetDisplayModes(Object paramObject);
/*     */ 
/*     */   
/*     */   private native boolean nIsMiniaturized(ByteBuffer paramByteBuffer);
/*     */   
/*     */   private native boolean nIsFocused(ByteBuffer paramByteBuffer);
/*     */   
/*     */   private native void nSetResizable(ByteBuffer paramByteBuffer, boolean paramBoolean);
/*     */   
/*     */   private native void nResizeWindow(ByteBuffer paramByteBuffer, int paramInt1, int paramInt2, int paramInt3, int paramInt4);
/*     */   
/*     */   private native boolean nWasResized(ByteBuffer paramByteBuffer);
/*     */   
/*     */   private native int nGetX(ByteBuffer paramByteBuffer);
/*     */   
/*     */   private native int nGetY(ByteBuffer paramByteBuffer);
/*     */   
/*     */   private native int nGetWidth(ByteBuffer paramByteBuffer);
/*     */   
/*     */   private native int nGetHeight(ByteBuffer paramByteBuffer);
/*     */   
/*     */   private native boolean nIsNativeMode(ByteBuffer paramByteBuffer);
/*     */   
/*     */   private static boolean isUndecorated() {
/* 130 */     return Display.getPrivilegedBoolean("org.lwjgl.opengl.Window.undecorated");
/*     */   }
/*     */   
/*     */   public void createWindow(DrawableLWJGL drawable, DisplayMode mode, Canvas parent, int x, int y) throws LWJGLException {
/* 134 */     boolean fullscreen = Display.isFullscreen();
/* 135 */     boolean resizable = Display.isResizable();
/* 136 */     boolean parented = (parent != null && !fullscreen);
/*     */ 
/*     */     
/* 139 */     boolean enableFullscreenModeAPI = (LWJGLUtil.isMacOSXEqualsOrBetterThan(10, 7) && parent == null && !Display.getPrivilegedBoolean("org.lwjgl.opengl.Display.disableOSXFullscreenModeAPI"));
/*     */ 
/*     */ 
/*     */     
/* 143 */     this.enableHighDPI = (LWJGLUtil.isMacOSXEqualsOrBetterThan(10, 7) && parent == null && (Display.getPrivilegedBoolean("org.lwjgl.opengl.Display.enableHighDPI") || fullscreen));
/*     */ 
/*     */     
/* 146 */     if (parented) { this.canvas = parent; }
/* 147 */     else { this.canvas = null; }
/*     */     
/* 149 */     this.close_requested = false;
/*     */     
/* 151 */     DrawableGL gl_drawable = (DrawableGL)Display.getDrawable();
/* 152 */     PeerInfo peer_info = gl_drawable.peer_info;
/* 153 */     ByteBuffer peer_handle = peer_info.lockAndGetHandle();
/* 154 */     ByteBuffer window_handle = parented ? ((MacOSXCanvasPeerInfo)peer_info).window_handle : this.window;
/*     */ 
/*     */     
/*     */     try {
/* 158 */       this.window = nCreateWindow(x, y, mode.getWidth(), mode.getHeight(), fullscreen, isUndecorated(), resizable, parented, enableFullscreenModeAPI, this.enableHighDPI, peer_handle, window_handle);
/*     */ 
/*     */ 
/*     */       
/* 162 */       if (fullscreen) {
/*     */         
/* 164 */         this.skipViewportValue = true;
/*     */         
/* 166 */         if (current_viewport.get(2) == 0 && current_viewport.get(3) == 0) {
/* 167 */           current_viewport.put(2, mode.getWidth());
/* 168 */           current_viewport.put(3, mode.getHeight());
/*     */         } 
/*     */       } 
/*     */       
/* 172 */       this.native_mode = nIsNativeMode(peer_handle);
/*     */       
/* 174 */       if (!this.native_mode) {
/* 175 */         this.robot = AWTUtil.createRobot(this.canvas);
/*     */       }
/*     */     }
/* 178 */     catch (LWJGLException e) {
/* 179 */       destroyWindow();
/* 180 */       throw e;
/*     */     } finally {
/* 182 */       peer_info.unlock();
/*     */     } 
/*     */   }
/*     */   
/*     */   public void doHandleQuit() {
/* 187 */     synchronized (this) {
/* 188 */       this.close_requested = true;
/*     */     } 
/*     */   }
/*     */   
/*     */   public void mouseInsideWindow(boolean inside) {
/* 193 */     synchronized (this) {
/* 194 */       this.mouseInsideWindow = inside;
/*     */     } 
/* 196 */     this.updateNativeCursor = true;
/*     */   }
/*     */   
/*     */   public void setScaleFactor(float scale) {
/* 200 */     synchronized (this) {
/* 201 */       this.scaleFactor = scale;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public native void nDestroyCALayer(ByteBuffer paramByteBuffer);
/*     */   
/*     */   public native void nDestroyWindow(ByteBuffer paramByteBuffer);
/*     */   
/*     */   public void destroyWindow() {
/* 211 */     if (!this.native_mode) {
/* 212 */       DrawableGL gl_drawable = (DrawableGL)Display.getDrawable();
/* 213 */       PeerInfo peer_info = gl_drawable.peer_info;
/* 214 */       if (peer_info != null) {
/* 215 */         ByteBuffer peer_handle = peer_info.getHandle();
/* 216 */         nDestroyCALayer(peer_handle);
/*     */       } 
/* 218 */       this.robot = null;
/*     */     } 
/*     */     
/* 221 */     nDestroyWindow(this.window);
/*     */   }
/*     */   
/*     */   public int getGammaRampLength() {
/* 225 */     return 256;
/*     */   }
/*     */   
/*     */   public native void setGammaRamp(FloatBuffer paramFloatBuffer) throws LWJGLException;
/*     */   
/*     */   public String getAdapter() {
/* 231 */     return null;
/*     */   }
/*     */   
/*     */   public String getVersion() {
/* 235 */     return null;
/*     */   }
/*     */   
/*     */   private static boolean equals(DisplayMode mode1, DisplayMode mode2) {
/* 239 */     return (mode1.getWidth() == mode2.getWidth() && mode1.getHeight() == mode2.getHeight() && mode1.getBitsPerPixel() == mode2.getBitsPerPixel() && mode1.getFrequency() == mode2.getFrequency());
/*     */   }
/*     */ 
/*     */   
/*     */   public void switchDisplayMode(DisplayMode mode) throws LWJGLException {
/* 244 */     DisplayMode[] modes = getAvailableDisplayModes();
/*     */     
/* 246 */     for (DisplayMode available_mode : modes) {
/* 247 */       if (equals(available_mode, mode)) {
/* 248 */         this.requested_mode = available_mode;
/*     */         
/*     */         return;
/*     */       } 
/*     */     } 
/* 253 */     throw new LWJGLException(mode + " is not supported");
/*     */   }
/*     */   
/*     */   public void resetDisplayMode() {
/* 257 */     this.requested_mode = null;
/* 258 */     restoreGamma();
/*     */   }
/*     */   
/*     */   private native void restoreGamma();
/*     */   
/*     */   public Object createDisplayMode(int width, int height, int bitsPerPixel, int refreshRate) {
/* 264 */     return new DisplayMode(width, height, bitsPerPixel, refreshRate);
/*     */   }
/*     */   
/*     */   public DisplayMode init() throws LWJGLException {
/* 268 */     return (DisplayMode)nGetCurrentDisplayMode();
/*     */   }
/*     */   
/*     */   public void addDisplayMode(Object modesList, int width, int height, int bitsPerPixel, int refreshRate) {
/* 272 */     List<DisplayMode> modes = (List<DisplayMode>)modesList;
/* 273 */     DisplayMode displayMode = new DisplayMode(width, height, bitsPerPixel, refreshRate);
/* 274 */     modes.add(displayMode);
/*     */   }
/*     */   
/*     */   public DisplayMode[] getAvailableDisplayModes() throws LWJGLException {
/* 278 */     List<DisplayMode> modes = new ArrayList<DisplayMode>();
/* 279 */     nGetDisplayModes(modes);
/* 280 */     modes.add(Display.getDesktopDisplayMode());
/* 281 */     return modes.<DisplayMode>toArray(new DisplayMode[modes.size()]);
/*     */   }
/*     */   
/*     */   private native void nSetTitle(ByteBuffer paramByteBuffer1, ByteBuffer paramByteBuffer2);
/*     */   
/*     */   public void setTitle(String title) {
/* 287 */     ByteBuffer buffer = MemoryUtil.encodeUTF8(title);
/* 288 */     nSetTitle(this.window, buffer);
/*     */   }
/*     */   
/*     */   public boolean isCloseRequested() {
/*     */     boolean result;
/* 293 */     synchronized (this) {
/* 294 */       result = this.close_requested;
/* 295 */       this.close_requested = false;
/*     */     } 
/* 297 */     return result;
/*     */   }
/*     */   
/*     */   public boolean isVisible() {
/* 301 */     return true;
/*     */   }
/*     */   
/*     */   public boolean isActive() {
/* 305 */     if (this.native_mode) {
/* 306 */       return nIsFocused(this.window);
/*     */     }
/*     */     
/* 309 */     return Display.getParent().hasFocus();
/*     */   }
/*     */ 
/*     */   
/*     */   public Canvas getCanvas() {
/* 314 */     return this.canvas;
/*     */   }
/*     */   
/*     */   public boolean isDirty() {
/* 318 */     return false;
/*     */   }
/*     */   
/*     */   public PeerInfo createPeerInfo(PixelFormat pixel_format, ContextAttribs attribs) throws LWJGLException {
/*     */     try {
/* 323 */       return new MacOSXDisplayPeerInfo(pixel_format, attribs, true);
/* 324 */     } catch (LWJGLException e) {
/* 325 */       return new MacOSXDisplayPeerInfo(pixel_format, attribs, false);
/*     */     } 
/*     */   }
/*     */   
/*     */   public void update() {
/* 330 */     boolean should_update = true;
/*     */     
/* 332 */     DrawableGL drawable = (DrawableGL)Display.getDrawable();
/* 333 */     if (should_update) {
/* 334 */       drawable.context.update();
/*     */       
/* 336 */       if (this.skipViewportValue) { this.skipViewportValue = false; }
/* 337 */       else { GL11.glGetInteger(2978, current_viewport); }
/* 338 */        GL11.glViewport(current_viewport.get(0), current_viewport.get(1), current_viewport.get(2), current_viewport.get(3));
/*     */     } 
/*     */     
/* 341 */     if (this.native_mode && this.updateNativeCursor) {
/* 342 */       this.updateNativeCursor = false;
/*     */       try {
/* 344 */         setNativeCursor(Long.valueOf(this.currentNativeCursor));
/* 345 */       } catch (LWJGLException e) {
/* 346 */         e.printStackTrace();
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void reshape(int x, int y, int width, int height) {}
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean hasWheel() {
/* 359 */     return AWTUtil.hasWheel();
/*     */   }
/*     */   
/*     */   public int getButtonCount() {
/* 363 */     return AWTUtil.getButtonCount();
/*     */   }
/*     */   
/*     */   public void createMouse() throws LWJGLException {
/* 367 */     if (this.native_mode) {
/* 368 */       this.mouse = new MacOSXNativeMouse(this, this.window);
/* 369 */       this.mouse.register();
/*     */     } else {
/*     */       
/* 372 */       this.mouse_queue = new MacOSXMouseEventQueue(this.canvas);
/* 373 */       this.mouse_queue.register();
/*     */     } 
/*     */   }
/*     */   
/*     */   public void destroyMouse() {
/* 378 */     if (this.native_mode) {
/*     */       
/*     */       try {
/* 381 */         MacOSXNativeMouse.setCursor(0L);
/* 382 */       } catch (LWJGLException e) {}
/*     */ 
/*     */       
/* 385 */       grabMouse(false);
/*     */       
/* 387 */       if (this.mouse != null) {
/* 388 */         this.mouse.unregister();
/*     */       }
/* 390 */       this.mouse = null;
/*     */     } else {
/*     */       
/* 393 */       if (this.mouse_queue != null) {
/* 394 */         MacOSXMouseEventQueue.nGrabMouse(false);
/* 395 */         this.mouse_queue.unregister();
/*     */       } 
/* 397 */       this.mouse_queue = null;
/*     */     } 
/*     */   }
/*     */   
/*     */   public void pollMouse(IntBuffer coord_buffer, ByteBuffer buttons_buffer) {
/* 402 */     if (this.native_mode) {
/* 403 */       this.mouse.poll(coord_buffer, buttons_buffer);
/*     */     } else {
/*     */       
/* 406 */       this.mouse_queue.poll(coord_buffer, buttons_buffer);
/*     */     } 
/*     */   }
/*     */   
/*     */   public void readMouse(ByteBuffer buffer) {
/* 411 */     if (this.native_mode) {
/* 412 */       this.mouse.copyEvents(buffer);
/*     */     } else {
/*     */       
/* 415 */       this.mouse_queue.copyEvents(buffer);
/*     */     } 
/*     */   }
/*     */   
/*     */   public void grabMouse(boolean grab) {
/* 420 */     if (this.native_mode) {
/* 421 */       this.mouse.setGrabbed(grab);
/*     */     } else {
/*     */       
/* 424 */       this.mouse_queue.setGrabbed(grab);
/*     */     } 
/*     */   }
/*     */   
/*     */   public int getNativeCursorCapabilities() {
/* 429 */     if (this.native_mode) {
/* 430 */       return 7;
/*     */     }
/*     */     
/* 433 */     return AWTUtil.getNativeCursorCapabilities();
/*     */   }
/*     */   
/*     */   public void setCursorPosition(int x, int y) {
/* 437 */     if (this.native_mode && 
/* 438 */       this.mouse != null) {
/* 439 */       this.mouse.setCursorPosition(x, y);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setNativeCursor(Object handle) throws LWJGLException {
/* 448 */     if (this.native_mode) {
/* 449 */       this.currentNativeCursor = getCursorHandle(handle);
/* 450 */       if (Display.isCreated())
/* 451 */         if (this.mouseInsideWindow) { MacOSXNativeMouse.setCursor(this.currentNativeCursor); }
/* 452 */         else { MacOSXNativeMouse.setCursor(0L); }
/*     */          
/*     */     } 
/*     */   }
/*     */   
/*     */   public int getMinCursorSize() {
/* 458 */     return 1;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getMaxCursorSize() {
/* 464 */     DisplayMode dm = Display.getDesktopDisplayMode();
/* 465 */     return Math.min(dm.getWidth(), dm.getHeight()) / 2;
/*     */   }
/*     */ 
/*     */   
/*     */   public void createKeyboard() throws LWJGLException {
/* 470 */     if (this.native_mode) {
/* 471 */       this.keyboard = new MacOSXNativeKeyboard(this.window);
/* 472 */       this.keyboard.register();
/*     */     } else {
/*     */       
/* 475 */       this.keyboard_queue = new KeyboardEventQueue(this.canvas);
/* 476 */       this.keyboard_queue.register();
/*     */     } 
/*     */   }
/*     */   
/*     */   public void destroyKeyboard() {
/* 481 */     if (this.native_mode) {
/* 482 */       if (this.keyboard != null) {
/* 483 */         this.keyboard.unregister();
/*     */       }
/* 485 */       this.keyboard = null;
/*     */     } else {
/*     */       
/* 488 */       if (this.keyboard_queue != null) {
/* 489 */         this.keyboard_queue.unregister();
/*     */       }
/* 491 */       this.keyboard_queue = null;
/*     */     } 
/*     */   }
/*     */   
/*     */   public void pollKeyboard(ByteBuffer keyDownBuffer) {
/* 496 */     if (this.native_mode) {
/* 497 */       this.keyboard.poll(keyDownBuffer);
/*     */     } else {
/*     */       
/* 500 */       this.keyboard_queue.poll(keyDownBuffer);
/*     */     } 
/*     */   }
/*     */   
/*     */   public void readKeyboard(ByteBuffer buffer) {
/* 505 */     if (this.native_mode) {
/* 506 */       this.keyboard.copyEvents(buffer);
/*     */     } else {
/*     */       
/* 509 */       this.keyboard_queue.copyEvents(buffer);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public Object createCursor(int width, int height, int xHotspot, int yHotspot, int numImages, IntBuffer images, IntBuffer delays) throws LWJGLException {
/* 515 */     if (this.native_mode) {
/* 516 */       long cursor = MacOSXNativeMouse.createCursor(width, height, xHotspot, yHotspot, numImages, images, delays);
/* 517 */       return Long.valueOf(cursor);
/*     */     } 
/*     */     
/* 520 */     return AWTUtil.createCursor(width, height, xHotspot, yHotspot, numImages, images, delays);
/*     */   }
/*     */ 
/*     */   
/*     */   public void destroyCursor(Object cursor_handle) {
/* 525 */     long handle = getCursorHandle(cursor_handle);
/*     */ 
/*     */     
/* 528 */     if (this.currentNativeCursor == handle) {
/* 529 */       this.currentNativeCursor = 0L;
/*     */     }
/*     */     
/* 532 */     MacOSXNativeMouse.destroyCursor(handle);
/*     */   }
/*     */   
/*     */   private static long getCursorHandle(Object cursor_handle) {
/* 536 */     return (cursor_handle != null) ? ((Long)cursor_handle).longValue() : 0L;
/*     */   }
/*     */   
/*     */   public int getPbufferCapabilities() {
/* 540 */     return 1;
/*     */   }
/*     */   
/*     */   public boolean isBufferLost(PeerInfo handle) {
/* 544 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public PeerInfo createPbuffer(int width, int height, PixelFormat pixel_format, ContextAttribs attribs, IntBuffer pixelFormatCaps, IntBuffer pBufferAttribs) throws LWJGLException {
/* 550 */     return new MacOSXPbufferPeerInfo(width, height, pixel_format, attribs);
/*     */   }
/*     */   
/*     */   public void setPbufferAttrib(PeerInfo handle, int attrib, int value) {
/* 554 */     throw new UnsupportedOperationException();
/*     */   }
/*     */   
/*     */   public void bindTexImageToPbuffer(PeerInfo handle, int buffer) {
/* 558 */     throw new UnsupportedOperationException();
/*     */   }
/*     */   
/*     */   public void releaseTexImageFromPbuffer(PeerInfo handle, int buffer) {
/* 562 */     throw new UnsupportedOperationException();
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int setIcon(ByteBuffer[] icons) {
/* 606 */     return 0;
/*     */   }
/*     */   
/*     */   public int getX() {
/* 610 */     return nGetX(this.window);
/*     */   }
/*     */   
/*     */   public int getY() {
/* 614 */     return nGetY(this.window);
/*     */   }
/*     */   
/*     */   public int getWidth() {
/* 618 */     return nGetWidth(this.window);
/*     */   }
/*     */   
/*     */   public int getHeight() {
/* 622 */     return nGetHeight(this.window);
/*     */   }
/*     */   
/*     */   public boolean isInsideWindow() {
/* 626 */     return this.mouseInsideWindow;
/*     */   }
/*     */   
/*     */   public void setResizable(boolean resizable) {
/* 630 */     nSetResizable(this.window, resizable);
/*     */   }
/*     */   
/*     */   public boolean wasResized() {
/* 634 */     return nWasResized(this.window);
/*     */   }
/*     */   
/*     */   public float getPixelScaleFactor() {
/* 638 */     return (this.enableHighDPI && !Display.isFullscreen()) ? this.scaleFactor : 1.0F;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\lwjgl\opengl\MacOSXDisplay.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */