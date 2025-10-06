/*     */ package com.wurmonline.client.renderer;
/*     */ 
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.client.game.inventory.InventoryMetaItem;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.backend.Primitive;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.backend.RenderState;
/*     */ import com.wurmonline.client.renderer.backend.VertexBuffer;
/*     */ import com.wurmonline.client.resources.textures.BuiltinTexture;
/*     */ import com.wurmonline.client.resources.textures.IconLoader;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ import com.wurmonline.client.util.ColorPicker;
/*     */ import com.wurmonline.client.util.GLHelper;
/*     */ import com.wurmonline.mesh.FieldData;
/*     */ import com.wurmonline.mesh.FoliageAge;
/*     */ import com.wurmonline.mesh.GrassData;
/*     */ import com.wurmonline.mesh.Tiles;
/*     */ import com.wurmonline.shared.util.ItemTypeUtilites;
/*     */ import java.nio.FloatBuffer;
/*     */ import java.util.List;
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
/*     */ public final class TilePicker
/*     */   implements PickableUnit
/*     */ {
/*     */   private static final int TILE_MAIN = 0;
/*     */   private static final int NORTH_BORDER = 1;
/*     */   private static final int WEST_BORDER = 2;
/*     */   private static final int TILE_CORNER = 3;
/*     */   static final int TILE_PICK_SECTIONS = 4;
/*     */   private static final float PICK_WIDTH = 0.2F;
/*     */   private static final String HOVER_NAME_TILE_CORNER = "Tile corner";
/*     */   private final World world;
/*     */   private final int x;
/*     */   private final int y;
/*     */   private final int heightOffset;
/*     */   private final int section;
/*     */   private final VertexBuffer pickedBuffer;
/*     */   private static MaterialInstance material;
/*     */   
/*     */   TilePicker(World world, int x, int y, int section) {
/*  68 */     this.world = world;
/*  69 */     this.x = x;
/*  70 */     this.y = y;
/*  71 */     this.section = section;
/*  72 */     this.heightOffset = 0;
/*  73 */     this.pickedBuffer = VertexBuffer.create(VertexBuffer.Usage.PICK, 96, true, false, false, false, false, 0, 0, true, true);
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
/*     */   private int getDistance() {
/*  88 */     int playerX = this.world.getPlayerCurrentTileX();
/*  89 */     int playerY = this.world.getPlayerCurrentTileY();
/*     */     
/*  91 */     int distX = Math.abs(playerX - this.x);
/*  92 */     int distY = Math.abs(playerY - this.y);
/*     */     
/*  94 */     int dist = Math.max(distX, distY);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 100 */     if (this.section == 1 && playerY > this.y) {
/*     */       
/* 102 */       dist++;
/*     */     }
/* 104 */     else if (this.section == 2 && playerX > this.x) {
/*     */       
/* 106 */       dist++;
/*     */     } 
/*     */     
/* 109 */     return dist;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getHoverName() {
/* 115 */     String suffix = "";
/*     */     
/* 117 */     Tiles.Tile type = this.world.getNearTerrainBuffer().getTileType(this.x, this.y);
/* 118 */     byte data = this.world.getNearTerrainBuffer().getData(this.x, this.y);
/*     */ 
/*     */     
/* 121 */     InventoryMetaItem active = this.world.getHud().getSourceItem();
/*     */ 
/*     */     
/* 124 */     String customSuffix = null;
/* 125 */     boolean isSlopeShown = false;
/*     */ 
/*     */     
/* 128 */     if (active != null && ItemTypeUtilites.doesShowSlopes(active.getTypeBits())) {
/*     */       
/* 130 */       isSlopeShown = true;
/* 131 */       customSuffix = getSlopeSuffix(false);
/*     */     }
/* 133 */     else if (type == Tiles.Tile.TILE_FIELD || type == Tiles.Tile.TILE_FIELD2) {
/*     */ 
/*     */       
/* 136 */       customSuffix = getFieldSuffix(type, data);
/*     */     }
/* 138 */     else if (type.isTree()) {
/*     */ 
/*     */       
/* 141 */       customSuffix = getTreeSuffix(type, data);
/*     */     }
/* 143 */     else if (type.isBush()) {
/*     */ 
/*     */       
/* 146 */       customSuffix = getTreeSuffix(type, data);
/*     */     }
/* 148 */     else if (type == Tiles.Tile.TILE_GRASS) {
/*     */ 
/*     */       
/* 151 */       customSuffix = getGrassSuffix(data);
/*     */     } 
/*     */     
/* 154 */     if (customSuffix != null) {
/*     */       
/* 156 */       suffix = customSuffix;
/*     */       
/* 158 */       if (!isSlopeShown && this.world.getServerConnection().isDev())
/*     */       {
/* 160 */         String suffix2 = getSlopeSuffix(true);
/* 161 */         if (suffix2 != null) {
/* 162 */           suffix = suffix + " " + suffix2;
/*     */         }
/*     */       }
/*     */     
/*     */     }
/* 167 */     else if (this.world.getServerConnection().isDev()) {
/*     */       
/* 169 */       suffix = getSlopeSuffix(true);
/* 170 */       if (suffix == null) {
/* 171 */         suffix = "";
/*     */       }
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 178 */     if (this.section == 0)
/*     */     {
/* 180 */       return type.getTileName(data) + suffix; } 
/* 181 */     if (this.section == 3) {
/* 182 */       return "Tile corner" + suffix;
/*     */     }
/*     */     
/* 185 */     return "Tile border" + suffix;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void getHoverDescription(PickData pd) {
/* 191 */     Tiles.Tile type = this.world.getNearTerrainBuffer().getTileType(this.x, this.y);
/* 192 */     byte data = this.world.getNearTerrainBuffer().getData(this.x, this.y);
/* 193 */     if (type.isGrass() || type == Tiles.Tile.TILE_MYCELIUM) {
/*     */       
/* 195 */       int dist = getDistance();
/* 196 */       float skill = this.world.getPlayer().getSkillSet().getSkillValue("gardening");
/*     */       
/* 198 */       if ((dist * 15) < skill)
/* 199 */         addGrassDescription(pd); 
/*     */     } 
/* 201 */     if (type == Tiles.Tile.TILE_LAWN) {
/*     */       
/* 203 */       int dist = getDistance();
/* 204 */       float skill = this.world.getPlayer().getSkillSet().getSkillValue("gardening");
/*     */       
/* 206 */       if ((dist * 15) < skill)
/* 207 */         pd.addText("The lawn is neatly trimmed."); 
/*     */     } 
/* 209 */     if ((type.isTree() || type.isBush()) && !type.isTundra()) {
/*     */       
/* 211 */       int dist = getDistance();
/* 212 */       float skill = this.world.getPlayer().getSkillSet().getSkillValue("gardening");
/*     */       
/* 214 */       if ((dist * 15) < skill)
/* 215 */         addTreeGrassDescription(pd); 
/*     */     } 
/* 217 */     if (Options.USE_DEV_DEBUG) {
/*     */       
/* 219 */       pd.addDevText("x,y = [" + this.x + "," + this.y + "] world = [" + (this.x * 4) + "," + (this.y * 4) + "]");
/*     */       
/* 221 */       pd.addDevText(this.world.getCellRenderer().findCell((this.x * 4), (this.y * 4), 1).toString());
/*     */       
/* 223 */       if (this.section == 3) {
/*     */         
/* 225 */         pd.addDevText("Surface: " + this.world.getNearTerrainBuffer().getHeight(this.x, this.y));
/* 226 */         pd.addDevText("Ceiling: " + this.world.getCaveBuffer().getAdjustedCeiling(this.x, this.y));
/* 227 */         pd.addDevText("Floor: " + this.world.getCaveBuffer().getAdjustedFloor(this.x, this.y));
/*     */       } 
/*     */     } 
/* 230 */     pd.addDevText(type.getTextureResource(), this.world.getServerConnection().isDev());
/*     */   }
/*     */   
/*     */   private void addGrassDescription(PickData pd) {
/*     */     String grassDescription;
/* 235 */     Tiles.Tile type = this.world.getNearTerrainBuffer().getTileType(this.x, this.y);
/* 236 */     byte data = this.world.getNearTerrainBuffer().getData(this.x, this.y);
/* 237 */     String grassName = type.getTileName(data).toLowerCase();
/* 238 */     GrassData.GrowthStage growthStage = GrassData.GrowthStage.decodeTileData(data);
/*     */     
/* 240 */     switch (growthStage) {
/*     */       
/*     */       case LAWN:
/* 243 */         grassDescription = "The " + grassName + " is growing at medium height.";
/*     */         break;
/*     */       case SHORT:
/* 246 */         grassDescription = "The " + grassName + " has been cut short.";
/*     */         break;
/*     */       case MEDIUM:
/* 249 */         grassDescription = "The " + grassName + " is tall.";
/*     */         break;
/*     */       case TALL:
/* 252 */         grassDescription = "The " + grassName + " is growing wild.";
/*     */         break;
/*     */       
/*     */       default:
/* 256 */         grassDescription = ""; break;
/*     */     } 
/* 258 */     if (grassDescription.length() > 0) {
/* 259 */       pd.addText(grassDescription);
/*     */     }
/*     */   }
/*     */   
/*     */   private void addTreeGrassDescription(PickData pd) {
/* 264 */     Tiles.Tile type = this.world.getNearTerrainBuffer().getTileType(this.x, this.y);
/* 265 */     if (type.usesNewData()) {
/*     */       String grassDescription;
/* 267 */       byte data = this.world.getNearTerrainBuffer().getData(this.x, this.y);
/* 268 */       GrassData.GrowthTreeStage growthStage = GrassData.GrowthTreeStage.decodeTileData(data);
/*     */       
/* 270 */       switch (growthStage) {
/*     */         
/*     */         case LAWN:
/* 273 */           grassDescription = "The lawn is neatly trimmed.";
/*     */           break;
/*     */         case SHORT:
/* 276 */           grassDescription = "The " + (type.isMycelium() ? "mycelium" : "grass") + " has been cut short.";
/*     */           break;
/*     */         case MEDIUM:
/* 279 */           grassDescription = "The " + (type.isMycelium() ? "mycelium" : "grass") + " is growing at medium height.";
/*     */           break;
/*     */         case TALL:
/* 282 */           grassDescription = "The " + (type.isMycelium() ? "mycelium" : "grass") + " is tall.";
/*     */           break;
/*     */         
/*     */         default:
/* 286 */           grassDescription = ""; break;
/*     */       } 
/* 288 */       if (grassDescription.length() > 0) {
/* 289 */         pd.addText(grassDescription);
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   private String getSlopeSuffix(boolean isDev) {
/* 295 */     int dist = getDistance();
/* 296 */     String suffix = null;
/*     */ 
/*     */     
/* 299 */     if (isDev || ((dist - 1) * 15) < this.world.getPlayer().getSkillSet().getSkillValue("digging"))
/*     */     {
/* 301 */       if (this.section == 0) {
/*     */ 
/*     */         
/* 304 */         float h00 = this.world.getNearTerrainBuffer().getHeight(this.x, this.y);
/* 305 */         float h01 = this.world.getNearTerrainBuffer().getHeight(this.x, this.y + 1);
/* 306 */         float h10 = this.world.getNearTerrainBuffer().getHeight(this.x + 1, this.y);
/* 307 */         float h11 = this.world.getNearTerrainBuffer().getHeight(this.x + 1, this.y + 1);
/* 308 */         if (h00 == h01 && h00 == h10 && h00 == h11)
/*     */         {
/* 310 */           suffix = " (flat)";
/*     */         }
/*     */       } else {
/*     */         float hOther;
/*     */         int i;
/* 315 */         float hHere = this.world.getNearTerrainBuffer().getHeight(this.x, this.y);
/*     */ 
/*     */         
/* 318 */         if (this.section == 1) {
/*     */           
/* 320 */           float playerX = this.world.getPlayerPosX() / 4.0F;
/* 321 */           hOther = this.world.getNearTerrainBuffer().getHeight(this.x + 1, this.y);
/*     */           
/* 323 */           i = ((playerX < this.x + 0.5F) ? 1 : 0) ^ ((hHere > hOther) ? 1 : 0);
/*     */         }
/*     */         else {
/*     */           
/* 327 */           float playerY = this.world.getPlayerPosY() / 4.0F;
/* 328 */           hOther = this.world.getNearTerrainBuffer().getHeight(this.x, this.y + 1);
/*     */           
/* 330 */           i = ((playerY < this.y + 0.5F) ? 1 : 0) ^ ((hHere > hOther) ? 1 : 0);
/*     */         } 
/*     */ 
/*     */         
/* 334 */         float slopeDelta = (hHere - hOther) * 10.0F;
/* 335 */         int slope = Math.round(Math.abs(slopeDelta));
/*     */         
/* 337 */         if (slope == 0) {
/*     */           
/* 339 */           suffix = " (flat)";
/*     */         }
/*     */         else {
/*     */           
/* 343 */           suffix = " (" + slope + " slope " + ((i != 0) ? "up" : "down") + ")";
/*     */         } 
/*     */       } 
/*     */     }
/* 347 */     return suffix;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private String getFieldSuffix(Tiles.Tile type, byte data) {
/* 353 */     if (this.section == 0) {
/*     */       
/* 355 */       int dist = getDistance();
/* 356 */       float skill = this.world.getPlayer().getSkillSet().getSkillValue("farming");
/*     */ 
/*     */       
/* 359 */       if ((dist * 15) < skill) {
/*     */         
/* 361 */         String suffix = (FieldData.getAge(data) > 0) ? FieldData.getTypeName(type, data) : "Seeds";
/*     */         
/* 363 */         if (((dist + 1) * 15) < skill || dist == 0)
/*     */         {
/* 365 */           suffix = suffix + ", " + FieldData.getAgeName(data);
/*     */         }
/* 367 */         if (!FieldData.isTended(data))
/*     */         {
/* 369 */           suffix = suffix + ", untended";
/*     */         }
/* 371 */         return " (" + suffix + ")";
/*     */       } 
/*     */     } 
/*     */     
/* 375 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private String getGrassSuffix(byte data) {
/* 381 */     if (this.section == 0) {
/*     */       
/* 383 */       int dist = getDistance();
/* 384 */       float skill = this.world.getPlayer().getSkillSet().getSkillValue("gardening");
/*     */ 
/*     */       
/* 387 */       if ((dist * 15) < skill)
/*     */       {
/*     */         
/* 390 */         if (GrassData.getFlowerType(data) > 0) {
/*     */           
/* 392 */           String suffix = GrassData.getFlowerTypeName(data);
/*     */ 
/*     */ 
/*     */           
/* 396 */           return " (" + suffix + ")";
/*     */         } 
/*     */       }
/*     */     } 
/*     */     
/* 401 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private String getTreeSuffix(Tiles.Tile type, byte data) {
/* 407 */     String suffix = null;
/* 408 */     if (this.section == 0) {
/*     */       
/* 410 */       int dist = getDistance();
/* 411 */       float skill = this.world.getPlayer().getSkillSet().getSkillValue("forestry");
/*     */ 
/*     */       
/* 414 */       if (((dist + 1) * 15) < skill) {
/*     */         
/* 416 */         FoliageAge fage = FoliageAge.getFoliageAge(data);
/* 417 */         suffix = fage.getAgeName();
/*     */         
/* 419 */         if (type == Tiles.Tile.TILE_BUSH_LINGONBERRY)
/* 420 */           suffix = suffix.replace(", sprouting", ""); 
/* 421 */         if (fage.getAgeId() > FoliageAge.YOUNG_FOUR.getAgeId() && fage
/* 422 */           .getAgeId() < FoliageAge.OVERAGED.getAgeId() && 
/* 423 */           type.usesNewData() && type.isNormal() && (data & 0x8) > 0)
/* 424 */           suffix = suffix + ", harvestable"; 
/* 425 */         return " (" + suffix + ")";
/*     */       } 
/*     */     } 
/*     */     
/* 429 */     return suffix;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void renderPicked(Queue queue, RenderState state, Color color) {
/* 435 */     int numPriv = renderTile(queue, getOutlineColor(), color.a, this.world, this.x, this.y, this.section, this.pickedBuffer.lock(), true);
/* 436 */     this.pickedBuffer.unlock();
/*     */     
/* 438 */     Primitive prim = queue.reservePrimitive();
/*     */     
/* 440 */     prim.copyStateFrom(state);
/* 441 */     prim.type = Primitive.Type.TRIANGLES;
/* 442 */     prim.r = color.r;
/* 443 */     prim.g = color.g;
/* 444 */     prim.b = color.b;
/* 445 */     prim.a = color.a;
/* 446 */     prim.num = numPriv;
/* 447 */     prim.index = null;
/* 448 */     prim.vertex = this.pickedBuffer;
/* 449 */     if (GLHelper.useDeferredShading()) {
/*     */       
/* 451 */       prim.texture[0] = BuiltinTexture.getWhite();
/* 452 */       prim.materialInstance = material;
/* 453 */       prim.program = material.getProgram();
/* 454 */       prim.bindings = material.getProgramBindings(prim.program);
/*     */     } 
/* 456 */     queue.queue(prim, null);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Color getOutlineColor() {
/* 462 */     return OutlineColors.NEUTRAL;
/*     */   }
/*     */ 
/*     */   
/*     */   boolean isSame(TilePicker pick) {
/* 467 */     return (this.x == pick.x && this.y == pick.y && this.section == pick.section);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public long getId() {
/* 473 */     if (this.section == 0)
/*     */     {
/* 475 */       return Tiles.getTileId(this.x, this.y, 0);
/*     */     }
/* 477 */     if (this.section == 3)
/*     */     {
/* 479 */       return Tiles.getTileCornerId(this.x, this.y, this.heightOffset, (byte)0);
/*     */     }
/* 481 */     if (this.section == 1)
/*     */     {
/* 483 */       return Tiles.getBorderId(this.x, this.y, this.heightOffset, (byte)0, 0);
/*     */     }
/* 485 */     if (this.section == 2)
/*     */     {
/* 487 */       return Tiles.getBorderId(this.x, this.y, this.heightOffset, (byte)0, 2);
/*     */     }
/*     */ 
/*     */     
/* 491 */     throw new NullPointerException("Whoa");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void preparePick() {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void pick(Queue queue, boolean rough) {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int pick(Queue queue, World world, int x, int y, int section, FloatBuffer vertex) {
/* 509 */     return renderTile(queue, ColorPicker.colorCurrent(), 1.0F, world, x, y, section, vertex, false);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean targetMatches(int targetMask) {
/* 515 */     if (this.section == 0)
/* 516 */       return ((targetMask & 0x1) != 0); 
/* 517 */     if (this.section == 1 || this.section == 2 || this.section == 3)
/* 518 */       return ((targetMask & 0x2) != 0); 
/* 519 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   boolean isCorner() {
/* 524 */     return (this.section == 3);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static int renderTile(Queue queue, Color color, float alpha, World world, int x, int y, int section, FloatBuffer vertex, boolean picked) {
/* 533 */     float x0, x1, y0, y1, curX = (x * 4);
/* 534 */     float curY = (y * 4);
/* 535 */     float nextX = ((x + 1) * 4);
/* 536 */     float nextY = ((y + 1) * 4);
/*     */     
/* 538 */     int subdivX = 1;
/* 539 */     int subdivY = 1;
/*     */     
/* 541 */     if (section == 0) {
/*     */       
/* 543 */       x0 = curX + 0.2F;
/* 544 */       y0 = curY + 0.2F;
/* 545 */       x1 = nextX - 0.2F;
/* 546 */       y1 = nextY - 0.2F;
/*     */       
/* 548 */       subdivX = 4;
/* 549 */       subdivY = 4;
/*     */     }
/* 551 */     else if (section == 1) {
/*     */       
/* 553 */       x0 = curX + 0.2F;
/* 554 */       y0 = curY - 0.2F;
/* 555 */       x1 = nextX - 0.2F;
/* 556 */       y1 = curY + 0.2F;
/*     */     }
/* 558 */     else if (section == 2) {
/*     */       
/* 560 */       x0 = curX - 0.2F;
/* 561 */       y0 = curY + 0.2F;
/* 562 */       x1 = curX + 0.2F;
/* 563 */       y1 = nextY - 0.2F;
/*     */     }
/*     */     else {
/*     */       
/* 567 */       x0 = curX - 0.2F;
/* 568 */       y0 = curY - 0.2F;
/* 569 */       x1 = curX + 0.2F;
/* 570 */       y1 = curY + 0.2F;
/*     */     } 
/*     */     
/* 573 */     float ox = world.getRenderOriginX();
/* 574 */     float oy = world.getRenderOriginY();
/*     */     
/* 576 */     float xstep = (x1 - x0) / subdivX;
/* 577 */     float ystep = (y1 - y0) / subdivY;
/* 578 */     for (int suby = 0; suby < subdivY; suby++) {
/* 579 */       float ystart = y0 + suby * ystep;
/* 580 */       float yend = ystart + ystep;
/*     */       
/* 582 */       for (int subx = 0; subx < subdivX; subx++) {
/* 583 */         float xstart = x0 + subx * xstep;
/* 584 */         float xend = xstart + xstep;
/* 585 */         float z0 = world.getNearTerrainBuffer().getInterpolatedHeight(xstart, ystart);
/* 586 */         float z1 = world.getNearTerrainBuffer().getInterpolatedHeight(xend, ystart);
/* 587 */         float z2 = world.getNearTerrainBuffer().getInterpolatedHeight(xstart, yend);
/* 588 */         float z3 = world.getNearTerrainBuffer().getInterpolatedHeight(xend, yend);
/* 589 */         float a = color.a * alpha;
/*     */         
/* 591 */         vertex.put(xstart - ox); vertex.put(z0); vertex.put(ystart - oy);
/* 592 */         if (!picked) {
/*     */           
/* 594 */           vertex.put(color.r); vertex.put(color.g); vertex.put(color.b); vertex.put(a);
/*     */         } 
/* 596 */         vertex.put(xstart - ox); vertex.put(z2); vertex.put(yend - oy);
/* 597 */         if (!picked) {
/*     */           
/* 599 */           vertex.put(color.r); vertex.put(color.g); vertex.put(color.b); vertex.put(a);
/*     */         } 
/* 601 */         vertex.put(xend - ox); vertex.put(z1); vertex.put(ystart - oy);
/* 602 */         if (!picked) {
/*     */           
/* 604 */           vertex.put(color.r); vertex.put(color.g); vertex.put(color.b); vertex.put(a);
/*     */         } 
/* 606 */         vertex.put(xend - ox); vertex.put(z1); vertex.put(ystart - oy);
/* 607 */         if (!picked) {
/*     */           
/* 609 */           vertex.put(color.r); vertex.put(color.g); vertex.put(color.b); vertex.put(a);
/*     */         } 
/* 611 */         vertex.put(xstart - ox); vertex.put(z2); vertex.put(yend - oy);
/* 612 */         if (!picked) {
/*     */           
/* 614 */           vertex.put(color.r); vertex.put(color.g); vertex.put(color.b); vertex.put(a);
/*     */         } 
/* 616 */         vertex.put(xend - ox); vertex.put(z3); vertex.put(yend - oy);
/* 617 */         if (!picked) {
/*     */           
/* 619 */           vertex.put(color.r); vertex.put(color.g); vertex.put(color.b); vertex.put(a);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 624 */     return subdivX * subdivY * 2;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<SubPickableUnit> getSubPickableUnitList() {
/* 631 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Texture getIconTexture() {
/* 637 */     Tiles.Tile type = this.world.getNearTerrainBuffer().getTileType(this.x, this.y);
/* 638 */     if (type != null)
/*     */     {
/* 640 */       return (Texture)IconLoader.getIcon(Short.valueOf((short)type.getIconId()));
/*     */     }
/*     */     
/* 643 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public short getIconId() {
/* 649 */     Tiles.Tile type = this.world.getNearTerrainBuffer().getTileType(this.x, this.y);
/* 650 */     if (type != null)
/*     */     {
/* 652 */       return (short)type.getIconId();
/*     */     }
/*     */     
/* 655 */     return -1;
/*     */   }
/*     */ 
/*     */   
/*     */   public static void loadResources() {
/* 660 */     if (GLHelper.useDeferredShading())
/*     */     {
/* 662 */       material = Material.load("material.simple").instance();
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\TilePicker.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */