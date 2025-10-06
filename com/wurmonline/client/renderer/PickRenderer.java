/*     */ package com.wurmonline.client.renderer;
/*     */ 
/*     */ import com.wurmonline.client.debug.Debugs;
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.client.job.Job;
/*     */ import com.wurmonline.client.renderer.backend.Pipeline;
/*     */ import com.wurmonline.client.renderer.backend.Primitive;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.backend.RenderState;
/*     */ import com.wurmonline.client.renderer.backend.SkyQueue;
/*     */ import com.wurmonline.client.renderer.backend.VertexBuffer;
/*     */ import com.wurmonline.client.renderer.cave.CaveRender;
/*     */ import com.wurmonline.client.renderer.terrain.sky.SkyRenderer;
/*     */ import com.wurmonline.client.util.ColorPicker;
/*     */ import com.wurmonline.mesh.Tiles;
/*     */ import java.nio.FloatBuffer;
/*     */ import org.lwjgl.opengl.GL11;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class PickRenderer
/*     */   implements Job
/*     */ {
/*     */   private final World world;
/*     */   private final WorldRender worldRenderer;
/*     */   private final CaveRender caveRenderer;
/*     */   private final SkyRenderer skyRenderer;
/*     */   public static final int PICK_CELL = 0;
/*     */   public static final int PICK_TILE = 1;
/*     */   public static final int PICK_CAVE = 2;
/*     */   public static final int PICK_SKY_BODY = 3;
/*     */   public static final int PICK_FAKE_TERRAIN = 4;
/*     */   public static final int PICK_SUBPICK = 5;
/*     */   public static final int TILE_PICK_DISTANCE = 8;
/*     */   public static final int PICK_TILE_COUNT = 17;
/*     */   private final VertexBuffer terrainVertex;
/*     */   private final Queue skyQueue;
/*  43 */   private static final RenderState renderstate = new RenderState();
/*     */ 
/*     */   
/*     */   public final class CustomPickFillRender
/*     */     implements Primitive.CustomPrimitive
/*     */   {
/*     */     public void preRender(Primitive primitive) {
/*  50 */       GL11.glDepthRange(0.0D, 0.009999999776482582D);
/*  51 */       GL11.glColorMask(false, false, false, false);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public void postRender(Primitive primitive) {
/*  57 */       GL11.glDepthRange(0.0D, 1.0D);
/*  58 */       GL11.glColorMask(true, true, true, true);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public final class CustomPickFillDepthRender
/*     */     implements Primitive.CustomPrimitive
/*     */   {
/*     */     public void preRender(Primitive primitive) {
/*  67 */       GL11.glColorMask(false, false, false, false);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public void postRender(Primitive primitive) {
/*  73 */       GL11.glColorMask(true, true, true, true);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public final class CustomPickOutlineRender
/*     */     implements Primitive.CustomPrimitive
/*     */   {
/*     */     public void preRender(Primitive primitive) {
/*  82 */       GL11.glDepthRange(0.009999999776482582D, 0.019999999552965164D);
/*  83 */       GL11.glLineWidth(primitive.alphaval * 3.5F);
/*  84 */       GL11.glPolygonMode(1028, 6913);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public void postRender(Primitive primitive) {
/*  90 */       GL11.glDepthRange(0.0D, 1.0D);
/*  91 */       GL11.glLineWidth(1.0F);
/*  92 */       GL11.glPolygonMode(1028, 6914);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public PickRenderer(World world, Pipeline pipeline, WorldRender worldRenderer, CaveRender caveRenderer, SkyRenderer skyRenderer) {
/*  98 */     this.world = world;
/*  99 */     this.worldRenderer = worldRenderer;
/* 100 */     this.caveRenderer = caveRenderer;
/* 101 */     this.skyRenderer = skyRenderer;
/* 102 */     this.skyQueue = (Queue)new SkyQueue(32);
/* 103 */     this.terrainVertex = VertexBuffer.create(VertexBuffer.Usage.PICK, 110976, true, false, false, true, false, 0, 0, true, false);
/*     */     
/* 105 */     pipeline.addQueue(20, this.skyQueue);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void execute(Object arg) {
/* 111 */     Queue queue = (Queue)arg;
/* 112 */     Frustum frustum = queue.getFrustum();
/*     */     
/* 114 */     Object debugstoken = Debugs.startAccumulatorThread(Debugs.ACC_RENDER_PICK);
/* 115 */     Debugs.beginDebugTimer(queue.timeDebug);
/*     */     
/* 117 */     ColorPicker.colorBegin();
/*     */ 
/*     */     
/* 120 */     ColorPicker.pushName(0);
/* 121 */     this.worldRenderer.getCellRenderer().pick(queue);
/* 122 */     ColorPicker.popName();
/*     */ 
/*     */     
/* 125 */     if (frustum.surfaceVisible) {
/*     */       
/* 127 */       ColorPicker.pushName(1);
/* 128 */       pickTerrain(queue);
/* 129 */       ColorPicker.popName();
/*     */     } 
/*     */     
/* 132 */     if (frustum.cavesVisible) {
/*     */       
/* 134 */       ColorPicker.pushName(2);
/* 135 */       this.caveRenderer.pick(queue);
/* 136 */       ColorPicker.popName();
/*     */     } 
/*     */     
/* 139 */     if (frustum.surfaceVisible) {
/*     */       
/* 141 */       this.skyQueue.setFrustum(queue.getFrustum());
/* 142 */       this.skyQueue.setProjectionMatrix(queue.getProjectionMatrix());
/* 143 */       this.skyQueue.setViewMatrix(queue.getViewMatrix()).clearTranslation();
/* 144 */       this.skyQueue.clear();
/*     */       
/* 146 */       ColorPicker.pushName(3);
/* 147 */       this.skyRenderer.pick(this.skyQueue);
/* 148 */       ColorPicker.popName();
/*     */     } 
/*     */     
/* 151 */     pickSubObjects();
/*     */     
/* 153 */     ColorPicker.colorEnd();
/*     */     
/* 155 */     Debugs.endDebugTimer(queue.timeDebug);
/* 156 */     Debugs.stopAccumulatorThread(Debugs.ACC_RENDER_PICK, debugstoken);
/*     */   }
/*     */ 
/*     */   
/*     */   private void pickTerrain(Queue queue) {
/* 161 */     Frustum frustum = queue.getFrustum();
/*     */     
/* 163 */     float xPlayer = this.worldRenderer.getPlayerX();
/* 164 */     float yPlayer = this.worldRenderer.getPlayerY();
/*     */     
/* 166 */     int xTile = (int)(xPlayer / 4.0F);
/* 167 */     int yTile = (int)(yPlayer / 4.0F);
/*     */     
/* 169 */     FloatBuffer vertex = this.terrainVertex.lock();
/* 170 */     int numTriangles = 0;
/*     */     
/* 172 */     for (int x = xTile - 8; x <= xTile + 8; x++) {
/*     */       
/* 174 */       ColorPicker.pushName(x);
/* 175 */       for (int y = yTile - 8; y <= yTile + 8; y++) {
/*     */         
/* 177 */         ColorPicker.pushName(y);
/*     */         
/* 179 */         float z0 = this.world.getNearTerrainBuffer().getHeight(x, y);
/* 180 */         float z1 = this.world.getNearTerrainBuffer().getHeight(x + 1, y);
/* 181 */         float z2 = this.world.getNearTerrainBuffer().getHeight(x + 1, y + 1);
/* 182 */         float z3 = this.world.getNearTerrainBuffer().getHeight(x, y + 1);
/*     */         
/* 184 */         float zLow = z0;
/* 185 */         if (z1 < zLow)
/* 186 */           zLow = z1; 
/* 187 */         if (z2 < zLow)
/* 188 */           zLow = z2; 
/* 189 */         if (z3 < zLow) {
/* 190 */           zLow = z3;
/*     */         }
/* 192 */         float zHigh = z0;
/* 193 */         if (z1 > zHigh)
/* 194 */           zHigh = z1; 
/* 195 */         if (z2 > zHigh)
/* 196 */           zHigh = z2; 
/* 197 */         if (z3 > zHigh) {
/* 198 */           zHigh = z3;
/*     */         }
/* 200 */         if (frustum.boxInFrustumQuick((x * 4) - 0.2F, zLow - 0.2F, (y * 4) - 0.2F, ((x + 1) * 4) + 0.2F, zHigh + 0.2F, ((y + 1) * 4) + 0.2F))
/*     */         {
/*     */           
/* 203 */           for (int dir = 0; dir < 4; dir++) {
/*     */ 
/*     */             
/* 206 */             if (dir != 0 || this.world.getNearTerrainBuffer().getTileType(x, y) != Tiles.Tile.TILE_HOLE) {
/*     */               
/* 208 */               ColorPicker.pushName(dir);
/*     */               
/* 210 */               numTriangles += TilePicker.pick(queue, this.world, x, y, dir, vertex);
/*     */               
/* 212 */               ColorPicker.popName();
/*     */             } 
/*     */           } 
/*     */         }
/* 216 */         ColorPicker.popName();
/*     */       } 
/* 218 */       ColorPicker.popName();
/*     */     } 
/*     */     
/* 221 */     this.terrainVertex.unlock();
/*     */     
/* 223 */     Primitive prim = queue.reservePrimitive();
/*     */     
/* 225 */     prim.copyStateFrom(renderstate);
/* 226 */     prim.type = Primitive.Type.TRIANGLES;
/* 227 */     prim.num = numTriangles;
/* 228 */     prim.index = null;
/* 229 */     prim.vertex = this.terrainVertex;
/*     */     
/* 231 */     queue.queue(prim, null);
/*     */   }
/*     */ 
/*     */   
/*     */   private final void pickSubObjects() {
/* 236 */     PickableUnit pickedItem = this.worldRenderer.getPickedItem();
/* 237 */     if (pickedItem == null)
/*     */       return; 
/* 239 */     if (!(pickedItem instanceof SubPickableUnit) && (pickedItem
/* 240 */       .getSubPickableUnitList() == null || pickedItem.getSubPickableUnitList().size() == 0)) {
/*     */       return;
/*     */     }
/* 243 */     Queue queue = ColorPicker.getQueue();
/*     */     
/* 245 */     ColorPicker.pushName(5);
/*     */     
/* 247 */     if (pickedItem instanceof SubPickableUnit) {
/*     */       
/* 249 */       ColorPicker.pushName(0);
/*     */       
/* 251 */       pickedItem.pick(queue, true);
/*     */       
/* 253 */       ColorPicker.popName();
/*     */     } else {
/* 255 */       for (int i = 0; i < pickedItem.getSubPickableUnitList().size(); i++) {
/*     */         
/* 257 */         ColorPicker.pushName(i + 1);
/*     */         
/* 259 */         PickableUnit pickable = pickedItem.getSubPickableUnitList().get(i);
/* 260 */         pickable.pick(queue, true);
/*     */         
/* 262 */         ColorPicker.popName();
/*     */       } 
/*     */     } 
/* 265 */     ColorPicker.popName();
/*     */   }
/*     */ 
/*     */   
/*     */   public final Queue getSkyQueue() {
/* 270 */     return this.skyQueue;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\PickRenderer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */