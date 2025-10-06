/*     */ package com.wurmonline.client.renderer;
/*     */ 
/*     */ import com.wurmonline.client.WurmEventListener;
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.backend.Offscreen;
/*     */ import com.wurmonline.client.renderer.backend.Pipeline;
/*     */ import com.wurmonline.client.renderer.backend.Primitive;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.backend.RenderState;
/*     */ import com.wurmonline.client.renderer.backend.Target;
/*     */ import com.wurmonline.client.renderer.cell.CaveCell;
/*     */ import com.wurmonline.client.renderer.cell.GroundItemCellRenderable;
/*     */ import com.wurmonline.client.renderer.cell.SurfaceCell;
/*     */ import com.wurmonline.client.renderer.model.collada.ColladaModelData;
/*     */ import com.wurmonline.client.renderer.model.collada.importer.TriangleMesh;
/*     */ import com.wurmonline.client.renderer.shaders.Program;
/*     */ import com.wurmonline.client.renderer.structures.BridgePartData;
/*     */ import com.wurmonline.client.renderer.structures.StructureData;
/*     */ import com.wurmonline.client.util.BufferUtil;
/*     */ import com.wurmonline.client.util.GLHelper;
/*     */ import com.wurmonline.math.Vector3f;
/*     */ import java.nio.ByteBuffer;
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
/*     */ public class ItemPlacer
/*     */   implements WurmEventListener
/*     */ {
/*     */   private static final long NOID = -10L;
/*     */   private static final long CLICK_TIME = 150L;
/*     */   private static final float SNAP_ANGLE = 22.5F;
/*     */   private static final float MINIMAL_UP_DIRECTION = 0.96F;
/*  49 */   private static final RenderState renderStatePlace = new RenderState(); static {
/*  50 */     renderStatePlace.depthwrite = false;
/*  51 */     renderStatePlace.blendmode = Primitive.BlendMode.ALPHABLEND;
/*  52 */     renderStatePlace.nolight = true;
/*     */     
/*  54 */     if (!Options.useGLSL.disabled()) {
/*     */       
/*  56 */       placingProgram = Program.load("program.itemplacer");
/*  57 */       renderStatePlace.program = placingProgram;
/*     */     } 
/*     */   }
/*     */   public static Program placingProgram;
/*  61 */   private long timeLMBClicked = 0L;
/*     */   
/*     */   private boolean active = false;
/*     */   
/*     */   private GroundItemCellRenderable item;
/*     */   
/*     */   private PickableUnit pickedItem;
/*  68 */   private Vector3f pickedSurface = new Vector3f(); private float x;
/*     */   private float h;
/*     */   private float y;
/*  71 */   private float rot = 0.0F;
/*     */   
/*     */   private World world;
/*     */   
/*  75 */   private Color color = new Color();
/*     */   
/*     */   public Offscreen offscreen;
/*     */   
/*     */   private Pipeline pipeline;
/*     */   private Queue queue;
/*     */   public static Offscreen offs;
/*  82 */   private ByteBuffer readPixels = BufferUtil.newByteBuffer(4);
/*     */ 
/*     */   
/*     */   public ItemPlacer(World world) {
/*  86 */     this.world = world;
/*     */     
/*  88 */     (world.getWorldRenderer()).targetRender.getWidth();
/*  89 */     this.offscreen = new Offscreen();
/*  90 */     this.pipeline = new Pipeline((Target)this.offscreen);
/*     */     
/*  92 */     this.queue = new Queue(256, false);
/*  93 */     this.queue.setProjectionMatrix((world.getWorldRenderer()).projectionMatrixWorld);
/*  94 */     this.queue.setViewMatrix((world.getWorldRenderer()).viewMatrixWorldRender);
/*  95 */     this.queue.setFrustum(Frustum.mainFrustum);
/*  96 */     this.pipeline.addQueue(31, this.queue);
/*  97 */     offs = this.offscreen;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setPosition(float x, float h, float y) {
/* 102 */     this.x = x;
/* 103 */     this.h = h;
/* 104 */     this.y = y;
/*     */     
/* 106 */     updatePosOnTable();
/*     */   }
/*     */ 
/*     */   
/*     */   public void startPlacingItem(long id, String name, String model, byte material, float scale, byte rarity) {
/* 111 */     this.active = true;
/*     */     
/* 113 */     if (Options.useGLSL.disabled()) {
/*     */       
/* 115 */       this.world.getHud().addOnscreenMessage("GLSL shaders need to be enabled for this to work!", 1.0F, 1.0F, 1.0F, (byte)1);
/* 116 */       cancelPlacing(true);
/*     */       return;
/*     */     } 
/* 119 */     if (this.item != null)
/*     */     {
/* 121 */       this.item.removed(true);
/*     */     }
/* 123 */     GroundItemData gid = new GroundItemData(id, model, name, "", material, 0.0F, 0.0F, -3000.0F, 0.0F, 1.0F, 1.0F, 1.0F, 1.0F, 2, "", (short)0, scale, rarity, 0L, (byte)0, -10L, 0);
/* 124 */     this.item = new GroundItemCellRenderable(gid);
/* 125 */     this.item.initialize();
/* 126 */     this.rot = 0.0F;
/*     */   }
/*     */ 
/*     */   
/*     */   public void render(Queue queue) {
/* 131 */     if (canPlaceItem()) {
/* 132 */       this.color.set(Color.GREEN);
/*     */     } else {
/* 134 */       this.color.set(Color.RED);
/* 135 */     }  this.color.a = 0.7F;
/*     */     
/* 137 */     boolean isOnTable = false;
/*     */     
/* 139 */     this.item.resetPitchRoll();
/* 140 */     float offRot = 0.0F;
/* 141 */     if (this.pickedItem instanceof com.wurmonline.client.renderer.structures.FloorData) {
/*     */       
/* 143 */       this.item.resetPitchRoll();
/* 144 */       snapToGrid();
/* 145 */       this.h = ((StructureData)this.pickedItem).getHPos() + 0.25F;
/*     */     }
/* 147 */     else if (this.pickedItem instanceof BridgePartData) {
/*     */       
/* 149 */       snapToGrid();
/* 150 */       this.h = ((BridgePartData)this.pickedItem).getBridgeInterpolatedHeight(this.x, this.y);
/*     */     }
/* 152 */     else if (this.pickedItem instanceof GroundItemCellRenderable) {
/*     */       
/* 154 */       GroundItemCellRenderable rend = (GroundItemCellRenderable)this.pickedItem;
/* 155 */       if (!rend.canPlaceOn())
/*     */       {
/* 157 */         snapToGrid();
/* 158 */         this.h = rend.isOnGround() ? -3000.0F : rend.getHPos();
/*     */       }
/*     */       else
/*     */       {
/* 162 */         isOnTable = true;
/* 163 */         offRot = -rend.getRot();
/*     */       }
/*     */     
/*     */     } else {
/*     */       
/* 168 */       snapToGrid();
/* 169 */       this.h = -3000.0F;
/*     */     } 
/*     */     
/* 172 */     if (this.item.getModelWrapper().getModelData() instanceof ColladaModelData) {
/*     */       
/* 174 */       ColladaModelData cmd = (ColladaModelData)this.item.getModelWrapper().getModelData();
/* 175 */       if (cmd != null) {
/* 176 */         cmd.setShouldBeRendered(true);
/*     */       }
/*     */     } 
/* 179 */     if (isOnTable) {
/*     */       
/* 181 */       GroundItemCellRenderable rend = (GroundItemCellRenderable)this.pickedItem;
/* 182 */       this.item.setParent(rend);
/*     */     } else {
/*     */       
/* 185 */       this.item.setParent(null);
/*     */     } 
/* 187 */     this.item.setLayer(this.world.getPlayerLayer());
/* 188 */     this.item.setTransparency(true);
/* 189 */     this.item.setPos(this.x, this.h, this.y, true);
/* 190 */     this.item.setRotation(this.rot + offRot);
/* 191 */     this.item.touch();
/* 192 */     this.item.updated();
/* 193 */     this.item.gameTick();
/* 194 */     this.item.prepareRender();
/* 195 */     renderStatePlace.blendmode = Primitive.BlendMode.ALPHABLEND;
/* 196 */     renderStatePlace.nolight = true;
/* 197 */     Matrix model = this.item.getModelMatrix();
/*     */     
/* 199 */     if (this.item.getModelWrapper().isLoaded()) {
/* 200 */       this.item.getModelWrapper().render(queue, model, this.color, null, this.color, this.color, renderStatePlace, ModelRenderMode.RENDER_NORMAL, 0, 0.0F, TriangleMesh.LODLevel.NONE);
/*     */     }
/*     */   }
/*     */   
/*     */   public void renderOffscreen(int width, int height) {
/* 205 */     if (this.offscreen.getWidth() != width || this.offscreen.getHeight() != height || this.offscreen.getTexture() == null)
/*     */     {
/* 207 */       this.offscreen.init(width, height, true, false, false, false, false);
/*     */     }
/* 209 */     this.queue.setProjectionMatrix((this.world.getWorldRenderer()).projectionMatrixWorld);
/* 210 */     this.queue.setViewMatrix((this.world.getWorldRenderer()).viewMatrixWorldRender);
/* 211 */     this.queue.setFrustum(Frustum.mainFrustum);
/* 212 */     this.queue.clear();
/* 213 */     this.pipeline.clear(false, true, Color.ONE, 1.0F);
/* 214 */     this.pipeline.setViewport(0, 0, this.offscreen.getWidth(), this.offscreen.getHeight());
/*     */     
/* 216 */     this.world.getWorldRenderer().getTerrainRenderer().execute(this.queue);
/* 217 */     this.world.getWorldRenderer().getCaveRenderer().render(this.queue);
/*     */     
/* 219 */     for (int x = -1; x <= 1; x++) {
/*     */       
/* 221 */       for (int y = -1; y <= 1; y++) {
/*     */         
/* 223 */         if (this.world.getPlayerLayer() < 0) {
/*     */           
/* 225 */           CaveCell cell = (CaveCell)this.world.getCellRenderer().findCell(this.world.getPlayerPosX() + (64 * x), this.world.getPlayerPosY() + (64 * y), -1);
/* 226 */           if (cell != null)
/*     */           {
/* 228 */             cell.renderPlacing(this.queue, this.queue.getFrustum());
/*     */           }
/*     */         } else {
/*     */           
/* 232 */           SurfaceCell cell = (SurfaceCell)this.world.getCellRenderer().findCell(this.world.getPlayerPosX() + (64 * x), this.world.getPlayerPosY() + (64 * y), 0);
/* 233 */           if (cell != null)
/*     */           {
/* 235 */             cell.renderPlacing(this.queue, this.queue.getFrustum());
/*     */           }
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public void analyzeOffscreen(int xMouse, int yMouse) {
/* 243 */     this.pipeline.flush();
/* 244 */     this.offscreen.activate();
/* 245 */     float[] pos = GLHelper.screenPosToWorld(this.offscreen.getWidth(), this.offscreen.getHeight(), xMouse, yMouse);
/* 246 */     this.readPixels.rewind();
/* 247 */     this.offscreen.readPixels(xMouse, this.offscreen.getHeight() - yMouse, 1, 1, this.readPixels);
/* 248 */     this.offscreen.deactivate();
/*     */     
/* 250 */     setPosition(pos[0], pos[1], pos[2]);
/* 251 */     byte r = this.readPixels.get();
/* 252 */     byte g = this.readPixels.get();
/* 253 */     byte b = this.readPixels.get();
/* 254 */     int cr = r;
/* 255 */     if (cr < 0)
/* 256 */       cr = 256 + cr; 
/* 257 */     int cg = g;
/* 258 */     if (cg < 0)
/* 259 */       cg = 256 + cg; 
/* 260 */     int cb = b;
/* 261 */     if (cb < 0)
/* 262 */       cb = 256 + cb; 
/* 263 */     this.pickedSurface.set(cr / 255.0F, cg / 255.0F, cb / 255.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   public void cancelPlacing(boolean send) {
/* 268 */     if (send && this.active)
/*     */     {
/* 270 */       this.world.getServerConnection().sendCancelPlacingItem();
/*     */     }
/*     */     
/* 273 */     this.active = false;
/*     */   }
/*     */ 
/*     */   
/*     */   private void updatePosOnTable() {
/* 278 */     if (!(this.pickedItem instanceof GroundItemCellRenderable))
/*     */       return; 
/* 280 */     GroundItemCellRenderable rend = (GroundItemCellRenderable)this.pickedItem;
/* 281 */     if (!rend.canPlaceOn()) {
/*     */       return;
/*     */     }
/* 284 */     Matrix inverse = new Matrix();
/* 285 */     rend.getModelMatrix().invert(inverse);
/* 286 */     Vector3f pos = new Vector3f(this.x - this.world.getRenderOriginX(), this.h, this.y - this.world.getRenderOriginY());
/* 287 */     inverse.transformInPlace(pos);
/*     */     
/* 289 */     this.x = pos.x;
/* 290 */     this.h = pos.y;
/* 291 */     this.y = pos.z;
/*     */   }
/*     */ 
/*     */   
/*     */   private void snapToGrid() {
/* 296 */     if (this.world.getPlayer().isControlDown())
/* 297 */       snapToGrid(8.0F); 
/* 298 */     if (this.world.getPlayer().isAltDown()) {
/* 299 */       snapToGrid(4.0F);
/*     */     }
/*     */   }
/*     */   
/*     */   private void snapToGrid(float gridSize) {
/* 304 */     this.x = (Math.round(this.x / 4.0F * gridSize) * 4) / gridSize;
/* 305 */     this.y = (Math.round(this.y / 4.0F * gridSize) * 4) / gridSize;
/*     */   }
/*     */ 
/*     */   
/*     */   private void snapAngle() {
/* 310 */     this.rot = Math.round(this.rot / 22.5F) * 22.5F;
/*     */   }
/*     */ 
/*     */   
/*     */   private boolean canPlaceItem() {
/* 315 */     if (this.pickedItem instanceof TilePicker || this.pickedItem instanceof com.wurmonline.client.renderer.structures.FloorData || this.pickedItem instanceof BridgePartData || this.pickedItem instanceof com.wurmonline.client.renderer.cave.CaveWallPicker)
/*     */     {
/* 317 */       return true; } 
/* 318 */     if (this.pickedItem instanceof GroundItemCellRenderable)
/*     */     {
/* 320 */       if (((GroundItemCellRenderable)this.pickedItem).canPlaceOn()) {
/*     */         
/* 322 */         if (this.pickedSurface.y > 0.96F) {
/* 323 */           return true;
/*     */         }
/*     */       } else {
/* 326 */         return true;
/*     */       }  } 
/* 328 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isActive() {
/* 333 */     return this.active;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setPickedItem(PickableUnit item) {
/* 338 */     if (item instanceof SubPickableUnit) {
/* 339 */       this.pickedItem = ((SubPickableUnit)item).getParent();
/*     */     } else {
/* 341 */       this.pickedItem = item;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void keyPressed(int keyCode, char keyChar) {
/* 347 */     switch (keyCode) {
/*     */       
/*     */       case 1:
/* 350 */         cancelPlacing(true);
/*     */         break;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void keyTyped(char keyChar) {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void keyReleased(int keyCode, char keyChar) {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean mousePressed(int xMouse, int yMouse, int button, int clickCount) {
/* 370 */     if (!this.active || this.pickedItem == null) {
/* 371 */       return false;
/*     */     }
/* 373 */     if (button == 0) {
/*     */       
/* 375 */       this.timeLMBClicked = System.currentTimeMillis();
/*     */     }
/* 377 */     else if (button == 1) {
/*     */       
/* 379 */       cancelPlacing(true);
/* 380 */       return true;
/*     */     } 
/* 382 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void mouseReleased(int xMouse, int yMouse, int button) {
/* 388 */     if (System.currentTimeMillis() - this.timeLMBClicked < 150L)
/*     */     {
/* 390 */       mouseClicked();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   private void mouseClicked() {
/* 396 */     if (canPlaceItem() && (this.pickedItem != null || this.world.getClient().isMouseUnavailable())) {
/*     */       
/* 398 */       snapToGrid();
/* 399 */       long parentid = -10L;
/* 400 */       float offRot = 0.0F;
/* 401 */       if (this.pickedItem instanceof GroundItemCellRenderable) {
/*     */         
/* 403 */         GroundItemCellRenderable rend = (GroundItemCellRenderable)this.pickedItem;
/* 404 */         if (rend.canPlaceOn()) {
/*     */           
/* 406 */           parentid = rend.getId();
/* 407 */           offRot = rend.getRot();
/*     */         } 
/*     */       } 
/* 410 */       this.world.getServerConnection().sendPlaceItem(this.item.getId(), parentid, this.x, this.y, this.h, -this.rot + offRot);
/* 411 */       cancelPlacing(false);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void mouseDragged(int xMouse, int yMouse) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void mouseMoved(int xMouse, int yMouse) {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void mouseExited() {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void mouseWheeled(int xMouse, int yMouse, int wheelDelta) {
/* 436 */     if (this.world.getPlayer().isShiftDown()) {
/*     */       
/* 438 */       this.rot += wheelDelta;
/*     */     }
/*     */     else {
/*     */       
/* 442 */       this.rot += (wheelDelta > 0) ? 22.5F : -22.5F;
/* 443 */       snapAngle();
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\ItemPlacer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */