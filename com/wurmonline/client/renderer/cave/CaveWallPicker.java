/*     */ package com.wurmonline.client.renderer.cave;
/*     */ 
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.client.game.inventory.InventoryMetaItem;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.Color;
/*     */ import com.wurmonline.client.renderer.Material;
/*     */ import com.wurmonline.client.renderer.MaterialInstance;
/*     */ import com.wurmonline.client.renderer.OutlineColors;
/*     */ import com.wurmonline.client.renderer.PickData;
/*     */ import com.wurmonline.client.renderer.PickableUnit;
/*     */ import com.wurmonline.client.renderer.SubPickableUnit;
/*     */ import com.wurmonline.client.renderer.backend.Primitive;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.backend.RenderState;
/*     */ import com.wurmonline.client.renderer.backend.VertexBuffer;
/*     */ import com.wurmonline.client.resources.textures.BuiltinTexture;
/*     */ import com.wurmonline.client.resources.textures.IconLoader;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ import com.wurmonline.client.util.ColorPicker;
/*     */ import com.wurmonline.client.util.GLHelper;
/*     */ import com.wurmonline.mesh.Tiles;
/*     */ import java.nio.FloatBuffer;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class CaveWallPicker
/*     */   implements PickableUnit
/*     */ {
/*     */   private final World world;
/*     */   private int x;
/*     */   private int y;
/*     */   private int xNeighbor;
/*     */   private int yNeighbor;
/*     */   private int wallSide;
/*     */   private String name;
/*     */   private List<CaveTriangle> triangles;
/*     */   private VertexBuffer vbo;
/*     */   private int numTriangles;
/*     */   private static MaterialInstance materialPicked;
/*     */   
/*     */   CaveWallPicker(World world) {
/*  47 */     this.world = world;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void init(int cx, int cy, int dir, int xneighbor, int yneighbor, String initname, List<CaveTriangle> inittriangles) {
/*  53 */     this.x = cx;
/*  54 */     this.y = cy;
/*  55 */     this.wallSide = dir;
/*  56 */     this.xNeighbor = xneighbor;
/*  57 */     this.yNeighbor = yneighbor;
/*  58 */     this.name = initname;
/*  59 */     this.triangles = inittriangles;
/*  60 */     this.numTriangles = this.triangles.size();
/*  61 */     if (this.vbo == null) {
/*  62 */       this.vbo = VertexBuffer.create(VertexBuffer.Usage.PICK, this.triangles.size() * 3, true, false, false, false, false, 0, 0, false, true);
/*  63 */     } else if (this.vbo.getNumVertex() < this.triangles.size() * 3) {
/*  64 */       this.vbo.resize(this.triangles.size() * 3);
/*  65 */     }  FloatBuffer vertex = this.vbo.lock();
/*  66 */     float ox = this.world.getRenderOriginX();
/*  67 */     float oy = this.world.getRenderOriginY();
/*  68 */     for (CaveTriangle triangle : this.triangles) {
/*     */       
/*  70 */       vertex.put(triangle.corner0.point.x - ox); vertex.put(triangle.corner0.point.z); vertex.put(triangle.corner0.point.y - oy);
/*  71 */       vertex.put(triangle.corner1.point.x - ox); vertex.put(triangle.corner1.point.z); vertex.put(triangle.corner1.point.y - oy);
/*  72 */       vertex.put(triangle.corner2.point.x - ox); vertex.put(triangle.corner2.point.z); vertex.put(triangle.corner2.point.y - oy);
/*     */     } 
/*  74 */     this.vbo.unlock();
/*     */     
/*  76 */     if (GLHelper.useDeferredShading() && materialPicked == null)
/*     */     {
/*  78 */       materialPicked = Material.load("material.simple").instance();
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void preparePick() {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getHoverName() {
/*  91 */     if (this.wallSide == 0 || this.wallSide == 1) {
/*     */ 
/*     */       
/*  94 */       int playerX = this.world.getPlayerCurrentTileX();
/*  95 */       int playerY = this.world.getPlayerCurrentTileY();
/*     */       
/*  97 */       int distX = Math.abs(playerX - this.x);
/*  98 */       int distY = Math.abs(playerY - this.y);
/*     */       
/* 100 */       int dist = Math.max(distX, distY);
/* 101 */       if (dist > 0) {
/* 102 */         dist--;
/*     */       }
/* 104 */       if (this.world.getServerConnection().isDev() || ((dist + 1) * 15) < this.world.getPlayer().getSkillSet().getSkillValue("mining")) {
/*     */         
/* 106 */         InventoryMetaItem active = this.world.getHud().getSourceItem();
/*     */         
/* 108 */         if ((active != null && active.getBaseName().contains("pickaxe")) || this.world
/* 109 */           .getServerConnection().isDev()) {
/*     */           
/* 111 */           boolean isFlat = false;
/* 112 */           if (this.wallSide == 1) {
/*     */             
/* 114 */             short h00 = this.world.getCaveBuffer().getRawCeiling(this.x, this.y);
/* 115 */             short h01 = this.world.getCaveBuffer().getRawCeiling(this.x, this.y + 1);
/* 116 */             short h10 = this.world.getCaveBuffer().getRawCeiling(this.x + 1, this.y);
/* 117 */             short h11 = this.world.getCaveBuffer().getRawCeiling(this.x + 1, this.y + 1);
/* 118 */             isFlat = (h00 == h01 && h00 == h10 && h00 == h11);
/*     */           }
/*     */           else {
/*     */             
/* 122 */             short h00 = this.world.getCaveBuffer().getRawFloor(this.x, this.y);
/* 123 */             short h01 = this.world.getCaveBuffer().getRawFloor(this.x, this.y + 1);
/* 124 */             short h10 = this.world.getCaveBuffer().getRawFloor(this.x + 1, this.y);
/* 125 */             short h11 = this.world.getCaveBuffer().getRawFloor(this.x + 1, this.y + 1);
/* 126 */             isFlat = (h00 == h01 && h00 == h10 && h00 == h11);
/*     */           } 
/* 128 */           if (isFlat)
/*     */           {
/* 130 */             return this.name + " (flat)";
/*     */           }
/*     */         } 
/*     */       } 
/*     */     } else {
/* 135 */       if (this.wallSide == 7)
/*     */       {
/* 137 */         return "Tile corner";
/*     */       }
/* 139 */       if (this.wallSide == 8 || this.wallSide == 9 || this.wallSide == 11 || this.wallSide == 10) {
/*     */ 
/*     */         
/* 142 */         String customSuffix = "";
/* 143 */         InventoryMetaItem active = this.world.getHud().getSourceItem();
/* 144 */         if (this.world.getServerConnection().isDev()) {
/*     */           
/* 146 */           customSuffix = getSlopeSuffix(true);
/*     */         }
/* 148 */         else if (active != null && (active
/* 149 */           .getBaseName().contains("pickaxe") || active
/* 150 */           .getBaseName().contains("concrete") || active
/* 151 */           .getBaseName().contains("trowel") || active
/* 152 */           .getBaseName().contains("mallet") || active
/* 153 */           .getBaseName().contains("hammer"))) {
/*     */           
/* 155 */           customSuffix = getSlopeSuffix(false);
/*     */         } 
/* 157 */         return "Tile border" + customSuffix;
/*     */       } 
/* 159 */     }  return this.name;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private String getSlopeSuffix(boolean isDev) {
/* 166 */     int dist = getDistance();
/* 167 */     String suffix = "";
/*     */ 
/*     */     
/* 170 */     if (isDev || ((dist + 1) * 15) < this.world.getPlayer().getSkillSet().getSkillValue("mining")) {
/*     */       float hOther;
/*     */ 
/*     */       
/* 174 */       int i, xOrigin = this.xNeighbor;
/* 175 */       int yOrigin = this.yNeighbor;
/*     */       
/* 177 */       if (this.wallSide == 10) {
/* 178 */         yOrigin++;
/* 179 */       } else if (this.wallSide == 11) {
/* 180 */         xOrigin++;
/*     */       } 
/* 182 */       float hHere = this.world.getCaveBuffer().getHeight(xOrigin, yOrigin);
/*     */       
/* 184 */       if (this.wallSide == 8 || this.wallSide == 10) {
/*     */         
/* 186 */         float playerX = this.world.getPlayerPosX() / 4.0F;
/* 187 */         hOther = this.world.getCaveBuffer().getHeight(xOrigin + 1, yOrigin);
/*     */         
/* 189 */         i = ((playerX < xOrigin + 0.5F) ? 1 : 0) ^ ((hHere > hOther) ? 1 : 0);
/*     */       }
/*     */       else {
/*     */         
/* 193 */         float playerY = this.world.getPlayerPosY() / 4.0F;
/* 194 */         hOther = this.world.getCaveBuffer().getHeight(xOrigin, yOrigin + 1);
/*     */         
/* 196 */         i = ((playerY < yOrigin + 0.5F) ? 1 : 0) ^ ((hHere > hOther) ? 1 : 0);
/*     */       } 
/*     */ 
/*     */       
/* 200 */       float slopeDelta = (hHere - hOther) * 10.0F;
/* 201 */       int slope = Math.round(Math.abs(slopeDelta));
/*     */       
/* 203 */       if (slope == 0) {
/*     */         
/* 205 */         suffix = " (flat)";
/*     */       }
/*     */       else {
/*     */         
/* 209 */         suffix = " (" + slope + " slope " + ((i != 0) ? "up" : "down") + ")";
/*     */       } 
/*     */     } 
/* 212 */     return suffix;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void getHoverDescription(PickData pd) {
/* 218 */     int tilex = (this.wallSide == 4) ? (this.x + 1) : ((this.wallSide == 2) ? (this.x - 1) : this.x);
/* 219 */     int tiley = (this.wallSide == 5) ? (this.y + 1) : ((this.wallSide == 3) ? (this.y - 1) : this.y);
/* 220 */     Tiles.Tile type = this.world.getCaveBuffer().getTileType(tilex, tiley);
/* 221 */     if (Options.USE_DEV_DEBUG) {
/*     */       
/* 223 */       pd.addDevText("x,y = [" + tilex + "," + tiley + "] world = [" + (tilex * 4) + "," + (tiley * 4) + "]");
/*     */       
/* 225 */       if (this.wallSide == 7) {
/*     */         
/* 227 */         pd.addDevText("Surface: " + this.world.getNearTerrainBuffer().getHeight(tilex, tiley));
/* 228 */         pd.addDevText("Ceiling: " + this.world.getCaveBuffer().getAdjustedCeiling(tilex, tiley));
/* 229 */         pd.addDevText("Floor: " + this.world.getCaveBuffer().getAdjustedFloor(tilex, tiley));
/*     */       } 
/*     */     } 
/* 232 */     pd.addDevText(type.getTextureResource(), this.world.getServerConnection().isDev());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void renderPicked(Queue queue, RenderState state, Color color) {
/* 238 */     Primitive p = queue.reservePrimitive();
/* 239 */     p.copyStateFrom(state);
/* 240 */     p.setColor(color);
/* 241 */     p.vertex = this.vbo;
/* 242 */     p.index = null;
/* 243 */     p.type = Primitive.Type.TRIANGLES;
/* 244 */     p.num = this.numTriangles;
/* 245 */     if (materialPicked != null) {
/*     */       
/* 247 */       p.texture[0] = BuiltinTexture.getWhite();
/* 248 */       p.materialInstance = materialPicked;
/* 249 */       p.program = materialPicked.getProgram();
/* 250 */       p.bindings = materialPicked.getProgramBindings();
/*     */     } 
/* 252 */     queue.queue(p, null);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private int getDistance() {
/* 258 */     int playerX = this.world.getPlayerCurrentTileX();
/* 259 */     int playerY = this.world.getPlayerCurrentTileY();
/*     */     
/* 261 */     int distX = Math.abs(playerX - this.x);
/* 262 */     int distY = Math.abs(playerY - this.y);
/*     */     
/* 264 */     int dist = Math.max(distX, distY);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 270 */     if (this.wallSide == 8 && playerY > this.y) {
/*     */       
/* 272 */       dist++;
/*     */     }
/* 274 */     else if (this.wallSide == 9 && playerX > this.x) {
/*     */       
/* 276 */       dist++;
/*     */     } 
/*     */     
/* 279 */     return (dist > 0) ? (dist - 1) : 0;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public long getId() {
/* 285 */     return getCaveWallId(this.xNeighbor, this.yNeighbor, this.wallSide);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Color getOutlineColor() {
/* 291 */     return OutlineColors.NEUTRAL;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isSame(CaveWallPicker pick) {
/* 296 */     return (getId() == pick.getId());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void pick(Queue queue, boolean rough) {
/* 302 */     renderPicked(queue, RenderState.RENDERSTATE_DEFAULT, ColorPicker.colorCurrent());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean targetMatches(int targetMask) {
/* 308 */     if (this.wallSide == 6)
/* 309 */       return ((targetMask & 0x1) != 0); 
/* 310 */     return ((targetMask & 0x10) != 0);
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
/*     */   public static long getCaveWallId(int x, int y, int wallSide) {
/* 323 */     if (wallSide == 8)
/* 324 */       return Tiles.getBorderId(x, y, 0, (byte)-1, Tiles.TileBorderDirection.DIR_HORIZ.getCode()); 
/* 325 */     if (wallSide == 9)
/* 326 */       return Tiles.getBorderId(x, y, 0, (byte)-1, Tiles.TileBorderDirection.DIR_DOWN.getCode()); 
/* 327 */     if (wallSide == 10)
/* 328 */       return Tiles.getBorderId(x, y + 1, 0, (byte)-1, Tiles.TileBorderDirection.DIR_HORIZ.getCode()); 
/* 329 */     if (wallSide == 11)
/* 330 */       return Tiles.getBorderId(x + 1, y, 0, (byte)-1, Tiles.TileBorderDirection.DIR_DOWN.getCode()); 
/* 331 */     if (wallSide == 7) {
/* 332 */       return Tiles.getTileCornerId(x, y, 0, (byte)-1);
/*     */     }
/* 334 */     return Tiles.getTileId(x, y, wallSide, false);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getXNeighbor() {
/* 339 */     return this.xNeighbor;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getYNeighbor() {
/* 344 */     return this.yNeighbor;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getWallId() {
/* 349 */     return this.wallSide;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<SubPickableUnit> getSubPickableUnitList() {
/* 356 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Texture getIconTexture() {
/* 362 */     Tiles.Tile type = this.world.getCaveBuffer().getTileType(this.xNeighbor, this.yNeighbor);
/* 363 */     if (type != null)
/*     */     {
/* 365 */       return (Texture)IconLoader.getIcon(Short.valueOf((short)type.getIconId()));
/*     */     }
/*     */     
/* 368 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public short getIconId() {
/* 374 */     Tiles.Tile type = this.world.getCaveBuffer().getTileType(this.xNeighbor, this.yNeighbor);
/* 375 */     if (type != null)
/*     */     {
/* 377 */       return (short)type.getIconId();
/*     */     }
/*     */     
/* 380 */     return -1;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\cave\CaveWallPicker.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */