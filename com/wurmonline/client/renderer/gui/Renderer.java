/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.GameCrashedException;
/*     */ import com.wurmonline.client.debug.Debugs;
/*     */ import com.wurmonline.client.job.Job;
/*     */ import com.wurmonline.client.job.JobCompletionCallback;
/*     */ import com.wurmonline.client.job.JobManager;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.Matrix;
/*     */ import com.wurmonline.client.renderer.PickData;
/*     */ import com.wurmonline.client.renderer.PickableUnit;
/*     */ import com.wurmonline.client.renderer.backend.BackBuffer;
/*     */ import com.wurmonline.client.renderer.backend.Pipeline;
/*     */ import com.wurmonline.client.renderer.backend.Primitive;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.backend.RenderState;
/*     */ import com.wurmonline.client.renderer.backend.Target;
/*     */ import com.wurmonline.client.renderer.backend.VertexBuffer;
/*     */ import com.wurmonline.client.renderer.gui.text.TextFont;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ import java.nio.FloatBuffer;
/*     */ import java.util.ConcurrentModificationException;
/*     */ import java.util.LinkedList;
/*     */ import java.util.List;
/*     */ import org.lwjgl.opengl.Display;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Renderer
/*     */   implements Job, JobCompletionCallback
/*     */ {
/*     */   private final HeadsUpDisplay hud;
/*  37 */   private final TextFont text = TextFont.getText();
/*  38 */   private final TextFont headerText = TextFont.getHeaderText();
/*     */   
/*     */   private final PickData pickData;
/*     */   
/*     */   private final Pipeline pipeline;
/*     */   
/*     */   private final BackBuffer targetBackBuffer;
/*     */   
/*     */   private final HudQueue queueHud;
/*     */   
/*     */   private Matrix projectionMatrix;
/*     */   
/*     */   private static final float rGuiColor = 0.13239437F;
/*     */   
/*     */   private static final float gGuiColor = 0.15774648F;
/*     */   
/*     */   private static final float bGuiColor = 0.22253521F;
/*     */   
/*     */   private volatile int jobToken;
/*     */   
/*     */   private volatile boolean jobDone;
/*     */   
/*     */   private float tickFraction;
/*     */   
/*     */   private boolean mouseAvailable;
/*     */   
/*     */   private int xMouse;
/*     */   
/*     */   private int yMouse;
/*     */   
/*  68 */   public static final RenderState stateAlphaBlend = new RenderState(); static {
/*  69 */     stateAlphaBlend.blendmode = Primitive.BlendMode.ALPHABLEND;
/*  70 */     stateAlphaBlend.depthwrite = false;
/*  71 */     stateAlphaBlend.depthtest = Primitive.TestFunc.ALWAYS;
/*     */   }
/*  73 */   private static final Matrix modelMatrix = new Matrix();
/*     */   
/*     */   private static VertexBuffer crosshairVbo;
/*     */   
/*     */   Renderer(HeadsUpDisplay hud) {
/*  78 */     this.hud = hud;
/*     */     
/*  80 */     this.pickData = new PickData(hud);
/*     */     
/*  82 */     this.targetBackBuffer = new BackBuffer();
/*  83 */     this.pipeline = new Pipeline((Target)this.targetBackBuffer);
/*  84 */     this.jobToken = -1;
/*  85 */     this.jobDone = false;
/*     */     
/*  87 */     this.projectionMatrix = new Matrix();
/*     */     
/*  89 */     this.queueHud = new HudQueue(2048);
/*  90 */     this.pipeline.addQueue(80, this.queueHud);
/*     */   }
/*     */ 
/*     */   
/*     */   public final void beginRender(float fraction, boolean isMouseAvailable, int mouseX, int mouseY) {
/*  95 */     this.pipeline.setViewport(0, 0, this.hud.getWidth(), this.hud.getHeight());
/*     */     
/*  97 */     if (this.jobToken != -1) {
/*  98 */       throw GameCrashedException.forFailure("GUI render already in progress");
/*     */     }
/* 100 */     this.tickFraction = fraction;
/* 101 */     this.mouseAvailable = isMouseAvailable;
/* 102 */     this.xMouse = mouseX;
/* 103 */     this.yMouse = mouseY;
/*     */     
/* 105 */     this.projectionMatrix.orthoProjection(0.0F, this.hud.getWidth(), 0.0F, this.hud.getHeight(), -1.0F, 1.0F);
/*     */     
/* 107 */     Debugs.bindAccumulator(Debugs.ACC_RENDER_HUD, Debugs.RENDER_HUD);
/*     */     
/* 109 */     this.queueHud.setProjectionMatrix(this.projectionMatrix);
/* 110 */     this.queueHud.setViewMatrix(null);
/*     */     
/* 112 */     this.jobDone = false;
/* 113 */     this.jobToken = JobManager.getInstance().nextToken();
/* 114 */     JobManager.getInstance().schedule(this.jobToken, this, this.queueHud, this);
/*     */   }
/*     */ 
/*     */   
/*     */   public final void endRender() {
/* 119 */     Object debugToken = Debugs.startAccumulatorThread(Debugs.ACC_RENDER_HUD);
/*     */     
/* 121 */     if (this.jobToken != -1) {
/*     */       
/* 123 */       Debugs.beginDebugTimer(Debugs.RENDER_HUD_WAIT);
/* 124 */       while (!this.jobDone)
/* 125 */         JobManager.getInstance().yield(); 
/* 126 */       Debugs.endDebugTimer(Debugs.RENDER_HUD_WAIT);
/* 127 */       this.jobToken = -1;
/*     */       
/* 129 */       Debugs.beginDebugTimer(Debugs.RENDER_HUD_FLUSH);
/* 130 */       this.pipeline.flush();
/* 131 */       this.queueHud.clear();
/* 132 */       Debugs.endDebugTimer(Debugs.RENDER_HUD_FLUSH);
/*     */     } 
/*     */     
/* 135 */     Debugs.stopAccumulatorThread(Debugs.ACC_RENDER_HUD, debugToken);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void execute(Object arg) {
/* 141 */     Queue queue = (Queue)arg;
/*     */     
/* 143 */     Object debugToken = Debugs.startAccumulatorThread(Debugs.ACC_RENDER_HUD);
/* 144 */     Debugs.beginDebugTimer(Debugs.RENDER_HUD_QUEUE);
/*     */ 
/*     */     
/* 147 */     if (this.hud.getWorld().getPlayer().isUsingBinoculars()) {
/*     */       
/* 149 */       renderSpyglassDistance(queue);
/* 150 */       renderCrosshair(queue);
/*     */     }
/* 152 */     else if (this.hud.getWorld().getClient().getEventHandler().getIsFreeLookMode()) {
/*     */       
/* 154 */       renderCrosshair(queue);
/*     */     } 
/*     */ 
/*     */     
/* 158 */     List<WurmComponent> components = this.hud.getComponents(); try {
/* 159 */       synchronized (components) {
/*     */         
/* 161 */         for (WurmComponent component : components) {
/*     */           
/* 163 */           if (component.isAvailable())
/* 164 */             component.render(queue, this.tickFraction); 
/*     */         } 
/*     */       } 
/* 167 */     } catch (ConcurrentModificationException e) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 174 */       e.printStackTrace();
/*     */     }
/* 176 */     catch (Exception e) {
/*     */       
/* 178 */       e.printStackTrace();
/*     */     } 
/*     */     
/* 181 */     if (this.hud.isStarted()) {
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
/* 198 */       if (this.mouseAvailable)
/*     */       {
/* 200 */         renderHoverInfo(queue, this.xMouse, this.yMouse);
/*     */       }
/*     */       
/* 203 */       renderOnscreenMessageViewer(queue);
/*     */     } 
/*     */     
/* 206 */     Debugs.endDebugTimer(Debugs.RENDER_HUD_QUEUE);
/* 207 */     Debugs.stopAccumulatorThread(Debugs.ACC_RENDER_HUD, debugToken);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void renderSpyglassDistance(Queue queue) {
/*     */     String str;
/* 214 */     if (this.hud.getPickDistance() < 2000.0F) {
/* 215 */       str = (int)this.hud.getPickDistance() + " m";
/*     */     } else {
/* 217 */       str = "---";
/*     */     } 
/* 219 */     int w = this.text.getWidth(str);
/* 220 */     int h = this.text.getHeight();
/* 221 */     int yo = this.text.getDescent();
/* 222 */     int x = this.hud.getWidth() / 2 + 10;
/* 223 */     int y = this.hud.getHeight() / 2 + yo + 1;
/*     */     
/* 225 */     modelMatrix.fromTranslationAndNonUniformScale((x - 2), (y - h + yo), 0.0F, (w + 4), h, 0.0F);
/*     */     
/* 227 */     Primitive bg = queue.reservePrimitive();
/* 228 */     bg.vertex = Primitive.staticVertexSquare2D;
/* 229 */     bg.texture[0] = null;
/* 230 */     bg.type = Primitive.Type.TRIANGLESTRIP;
/* 231 */     bg.num = 2;
/* 232 */     bg.setColor(0.13239437F, 0.15774648F, 0.22253521F, 0.5F);
/* 233 */     queue.queue(bg, modelMatrix);
/*     */     
/* 235 */     this.text.moveTo(x, y + yo);
/* 236 */     this.text.paint(queue, str);
/*     */   }
/*     */ 
/*     */   
/*     */   private void renderCrosshair(Queue queue) {
/* 241 */     Primitive p = queue.reservePrimitive();
/* 242 */     p.vertex = getCrosshairVbo();
/* 243 */     p.num = 2;
/* 244 */     p.type = Primitive.Type.LINES;
/* 245 */     p.setColor(1.0F, 1.0F, 1.0F, 0.5F);
/* 246 */     p.nolight = true;
/* 247 */     p.blendmode = Primitive.BlendMode.ALPHABLEND;
/* 248 */     p.texture[0] = null;
/* 249 */     modelMatrix.fromTranslationAndNonUniformScale((this.hud.getWidth() / 2), (this.hud.getHeight() / 2), 0.0F, 1.0F, 1.0F, 1.0F);
/* 250 */     queue.queue(p, modelMatrix);
/*     */   }
/*     */ 
/*     */   
/*     */   private void renderOnscreenMessageViewer(Queue queue) {
/* 255 */     OnScreenMessageViewer viewer = this.hud.getOnscreenMessageViewer();
/* 256 */     viewer.prepareRender(this.headerText, this.hud.getWidth(), this.hud.getHeight());
/* 257 */     viewer.render(queue, this.headerText);
/*     */   }
/*     */ 
/*     */   
/*     */   private void renderHoverInfo(Queue queue, int xMousePos, int yMousePos) {
/* 262 */     int x = xMousePos;
/* 263 */     int y = yMousePos;
/*     */     
/* 265 */     this.pickData.reset();
/*     */     
/* 267 */     boolean hudPicked = this.hud.pick(xMousePos, yMousePos, this.pickData);
/*     */ 
/*     */     
/* 270 */     if (this.hud.getDraggedItem() != null) {
/*     */ 
/*     */       
/* 273 */       Texture icon = this.hud.getDraggedItem().getIcon();
/* 274 */       if (icon != null) {
/* 275 */         texturedQuadAlphaBlend(queue, icon, 1.0F, 1.0F, 1.0F, 1.0F, x, y, 16.0F, 16.0F, 0.0F, 0.0F, 1.0F, 1.0F);
/*     */       }
/*     */       
/* 278 */       this.pickData.reset();
/* 279 */       this.hud.getDraggedItem().getHoverDescription(this.pickData);
/* 280 */       if (this.hud.getWorld().getCurrentHoveredObject() != null)
/* 281 */         this.pickData.addText(this.hud.getWorld().getCurrentHoveredObject().getHoverName()); 
/* 282 */       hudPicked = true;
/*     */     } 
/*     */     
/* 285 */     if (!hudPicked) {
/*     */ 
/*     */       
/* 288 */       PickableUnit pickTarget = this.hud.getWorld().getCurrentHoveredObject();
/* 289 */       if (pickTarget == null) {
/*     */         return;
/*     */       }
/*     */ 
/*     */ 
/*     */       
/* 295 */       this.pickData.addText(pickTarget.getHoverName());
/* 296 */       pickTarget.getHoverDescription(this.pickData);
/* 297 */       this.pickData.addDevText(pickTarget.toString());
/*     */     } 
/*     */     
/* 300 */     renderPickData(queue, xMousePos, yMousePos);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void renderPickData(Queue queue, int xMousePos, int yMousePos) {
/* 311 */     int maxAllowedWidth = Display.getWidth() / 3;
/* 312 */     int lineHeight = this.text.getHeight();
/*     */     
/* 314 */     int descent = this.text.getDescent();
/* 315 */     int lineCount = 0;
/* 316 */     int maxWidth = 0;
/* 317 */     boolean isDev = (this.hud.getWorld().getServerConnection().isDev() || Options.USE_DEV_DEBUG);
/*     */     
/* 319 */     List<String> linesToDraw = new LinkedList<>();
/*     */ 
/*     */     
/* 322 */     List<String> lines = this.pickData.getText();
/*     */     
/* 324 */     for (String line : lines) {
/*     */       
/* 326 */       int lineWidth = this.text.getWidth(line);
/*     */       
/* 328 */       if (lineWidth > maxAllowedWidth) {
/*     */         
/* 330 */         List<String> subdivided = new LinkedList<>();
/* 331 */         subdivide(subdivided, line, maxAllowedWidth, 0);
/* 332 */         for (String sub : subdivided) {
/*     */           
/* 334 */           linesToDraw.add(sub);
/* 335 */           int subLineWidth = this.text.getWidth(sub);
/* 336 */           if (subLineWidth > maxWidth) {
/* 337 */             maxWidth = subLineWidth;
/*     */           }
/*     */         } 
/*     */         continue;
/*     */       } 
/* 342 */       linesToDraw.add(line);
/*     */       
/* 344 */       if (lineWidth > maxWidth) {
/* 345 */         maxWidth = lineWidth;
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 350 */     if (isDev) {
/*     */       
/* 352 */       lines = this.pickData.getDevText();
/*     */       
/* 354 */       for (String line : lines) {
/*     */         
/* 356 */         int lineWidth = this.text.getWidth(line);
/*     */         
/* 358 */         if (lineWidth > maxAllowedWidth) {
/*     */           
/* 360 */           List<String> subdivided = new LinkedList<>();
/* 361 */           subdivide(subdivided, line, maxAllowedWidth, 0);
/* 362 */           for (String sub : subdivided) {
/*     */             
/* 364 */             linesToDraw.add(sub);
/* 365 */             int subLineWidth = this.text.getWidth(sub);
/* 366 */             if (subLineWidth > maxWidth) {
/* 367 */               maxWidth = subLineWidth;
/*     */             }
/*     */           } 
/*     */           continue;
/*     */         } 
/* 372 */         linesToDraw.add(line);
/*     */         
/* 374 */         if (lineWidth > maxWidth) {
/* 375 */           maxWidth = lineWidth;
/*     */         }
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 381 */     lineCount = linesToDraw.size();
/*     */     
/* 383 */     if (lineCount == 0) {
/*     */       return;
/*     */     }
/*     */ 
/*     */     
/* 388 */     int width = this.hud.getWidth();
/* 389 */     int height = this.hud.getHeight();
/* 390 */     int w = maxWidth;
/* 391 */     int h = lineHeight * lineCount;
/* 392 */     int x = xMousePos + 4;
/* 393 */     int y = yMousePos + lineHeight;
/*     */     
/* 395 */     if (x + w + 4 > width)
/*     */     {
/* 397 */       x = width - w - 4;
/*     */     }
/*     */     
/* 400 */     if (y + h + 4 > height)
/*     */     {
/* 402 */       y = yMousePos - h - 4;
/*     */     }
/*     */     
/* 405 */     Primitive bg = queue.reservePrimitive();
/* 406 */     bg.type = Primitive.Type.TRIANGLESTRIP;
/* 407 */     bg.num = 2;
/* 408 */     bg.vertex = Primitive.staticVertexSquare2D;
/* 409 */     bg.index = null;
/* 410 */     bg.texture[1] = null; bg.texture[0] = null;
/* 411 */     bg.r = 0.13239437F; bg.g = 0.15774648F; bg.b = 0.22253521F; bg.a = 0.75F;
/* 412 */     bg.clipRect = HeadsUpDisplay.scissor.getCurrent();
/* 413 */     modelMatrix.fromTranslationAndNonUniformScale((x - 2), (y + descent), 0.0F, (w + 4), h, 0.0F);
/* 414 */     queue.queue(bg, modelMatrix);
/*     */ 
/*     */     
/* 417 */     int h0 = this.text.getDescent();
/*     */     
/* 419 */     this.text.moveTo(x, y + h0);
/*     */     
/* 421 */     for (String line : linesToDraw) {
/*     */ 
/*     */       
/* 424 */       h0 += lineHeight;
/*     */       
/* 426 */       this.text.moveTo(x, y + h0);
/* 427 */       this.text.paint(queue, line, 1.0F, 1.0F, 1.0F, 1.0F);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void subdivide(List<String> output, String line, int maxAllowedWidth, int startIndex) {
/* 434 */     int len = line.length();
/* 435 */     char[] chars = line.toCharArray();
/*     */     
/* 437 */     float measuredLength = 0.0F;
/* 438 */     int measuredUntil = startIndex;
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 443 */     int pos = startIndex;
/*     */     
/* 445 */     while (measuredUntil < len) {
/*     */ 
/*     */       
/* 448 */       while (pos < len && line.charAt(pos) != ' ') {
/* 449 */         pos++;
/*     */       }
/*     */       
/* 452 */       measuredLength += this.text.getWidth(chars, measuredUntil, pos - measuredUntil);
/* 453 */       int previousMeasure = measuredUntil;
/* 454 */       measuredUntil = pos;
/*     */ 
/*     */       
/* 457 */       if (measuredLength > maxAllowedWidth) {
/*     */ 
/*     */         
/* 460 */         if (startIndex != previousMeasure) {
/*     */           
/* 462 */           pos = previousMeasure;
/*     */ 
/*     */           
/*     */           break;
/*     */         } 
/*     */         
/* 468 */         pos = startIndex + maxAllowedWidth / this.text.getWidth(".");
/* 469 */         if (pos > chars.length) {
/* 470 */           pos = chars.length;
/*     */         }
/*     */         
/*     */         break;
/*     */       } 
/*     */       
/* 476 */       while (pos < len && line.charAt(pos) == ' ') {
/* 477 */         pos++;
/*     */       }
/*     */     } 
/*     */     
/* 481 */     String segment = ((startIndex > 0) ? "    " : "") + new String(chars, startIndex, pos - startIndex);
/*     */ 
/*     */     
/* 484 */     output.add(segment);
/*     */ 
/*     */     
/* 487 */     while (pos < len && chars[pos] == ' ') {
/* 488 */       pos++;
/*     */     }
/*     */     
/* 491 */     if (pos < len)
/*     */     {
/* 493 */       subdivide(output, line, maxAllowedWidth, pos);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void texturedQuadAlphaBlend(Queue queue, Texture texture, float r, float g, float b, float a, float x, float y, float width, float height, float u, float v, float uwidth, float vheight) {
/* 502 */     Primitive p = queue.reservePrimitive();
/*     */     
/* 504 */     p.copyStateFrom(stateAlphaBlend);
/*     */     
/* 506 */     p.texture[0] = texture;
/* 507 */     p.texture[1] = null;
/*     */     
/* 509 */     p.texenv[0] = Primitive.TexEnv.MODULATE;
/*     */     
/* 511 */     p.num = 2;
/* 512 */     p.offset = 0;
/* 513 */     p.type = Primitive.Type.TRIANGLESTRIP;
/*     */     
/* 515 */     p.vertex = Primitive.staticVertexSquare2D;
/* 516 */     p.index = null;
/*     */     
/* 518 */     if (u != 0.0F || v != 0.0F || uwidth != 1.0F || vheight != 1.0F) {
/*     */       
/* 520 */       if (p.texturematrix == null)
/* 521 */         p.texturematrix = new Matrix(); 
/* 522 */       p.texturematrix.fromTranslationAndNonUniformScale(u, v, 0.0F, uwidth, vheight, 0.0F);
/*     */     }
/*     */     else {
/*     */       
/* 526 */       p.texturematrix = null;
/*     */     } 
/*     */     
/* 529 */     p.setColor(r, g, b, a);
/* 530 */     p.clipRect = HeadsUpDisplay.scissor.getCurrent();
/*     */     
/* 532 */     modelMatrix.fromTranslationAndNonUniformScale(x, y, 0.0F, width, height, 0.0F);
/* 533 */     queue.queue(p, modelMatrix);
/*     */   }
/*     */ 
/*     */   
/*     */   public VertexBuffer getCrosshairVbo() {
/* 538 */     if (crosshairVbo == null) {
/*     */       
/* 540 */       crosshairVbo = VertexBuffer.create(VertexBuffer.Usage.GUI, 4, true, false, false, false, false, 0, 0, false, true);
/* 541 */       int r = 6;
/*     */       
/* 543 */       FloatBuffer v = crosshairVbo.lock();
/* 544 */       v.put(-6.0F); v.put(0.0F); v.put(0.0F);
/* 545 */       v.put(6.0F); v.put(0.0F); v.put(0.0F);
/* 546 */       v.put(0.0F); v.put(-6.0F); v.put(0.0F);
/* 547 */       v.put(0.0F); v.put(6.0F); v.put(0.0F);
/* 548 */       crosshairVbo.unlock();
/*     */     } 
/* 550 */     return crosshairVbo;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void onJobComplete(int token) {
/* 556 */     if (token == this.jobToken) {
/* 557 */       this.jobDone = true;
/*     */     } else {
/* 559 */       throw GameCrashedException.forFailure("Unknown job in HUD callback");
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\Renderer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */