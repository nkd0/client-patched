/*     */ package com.wurmonline.client.renderer.cell;
/*     */ 
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.client.renderer.Frustum;
/*     */ import com.wurmonline.client.renderer.Matrix;
/*     */ import com.wurmonline.client.renderer.ModelRenderMode;
/*     */ import com.wurmonline.client.renderer.SubPickableUnit;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.backend.RenderState;
/*     */ import com.wurmonline.client.renderer.model.AnimationData;
/*     */ import com.wurmonline.client.renderer.model.ModelResourceLoader;
/*     */ import com.wurmonline.client.renderer.model.ModelResourceWrapper;
/*     */ import com.wurmonline.client.renderer.model.collada.importer.TriangleMesh;
/*     */ import com.wurmonline.client.renderer.structures.BridgeData;
/*     */ import com.wurmonline.client.renderer.structures.BridgePartData;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ import com.wurmonline.math.Vector2f;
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
/*     */ public class LinkProtection
/*     */   extends CellRenderable
/*     */ {
/*     */   private static ModelResourceWrapper linkModel;
/*     */   private static final int MAX_LINK_TILES = 4;
/*     */   private static final int MAX_LINKS = 8;
/*     */   private static LinkProtection activeLinkProtection;
/*     */   private static World world;
/*     */   private TilesOverlay protectionOverlay;
/*     */   private boolean dirty = false;
/*     */   private int[] xTileLink;
/*     */   private int[] yTileLink;
/*     */   private byte[] layerTileLink;
/*     */   private long[] bridgeTileLink;
/*     */   private byte[] floorTileLink;
/*  53 */   private byte[] glowLink = new byte[8];
/*  54 */   private Matrix[] linkModelMatrix = new Matrix[8];
/*     */   
/*  56 */   private int currentLinks = 0;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private LinkProtection(float x, float y, float z) {
/*  62 */     if (linkModel == null) {
/*  63 */       linkModel = ModelResourceLoader.getModel("model.road.link.arrow");
/*     */     }
/*  65 */     setPos(x, y, z);
/*  66 */     setTransparency(true);
/*  67 */     this.protectionOverlay = new TilesOverlay(x, y, z);
/*  68 */     this.xTileLink = new int[4];
/*  69 */     this.yTileLink = new int[4];
/*  70 */     this.layerTileLink = new byte[4];
/*  71 */     this.bridgeTileLink = new long[4];
/*  72 */     this.floorTileLink = new byte[4];
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static LinkProtection getActive() {
/*  78 */     return activeLinkProtection;
/*     */   }
/*     */ 
/*     */   
/*     */   public static LinkProtection create(World theWorld, float x, float y, float z) {
/*  83 */     world = theWorld;
/*  84 */     LinkProtection linkProtection = new LinkProtection(x, y, z);
/*     */     
/*  86 */     if (activeLinkProtection != null) {
/*  87 */       activeLinkProtection.delete();
/*     */     }
/*  89 */     return activeLinkProtection = linkProtection;
/*     */   }
/*     */ 
/*     */   
/*     */   public void delete() {
/*  94 */     if (activeLinkProtection != null)
/*  95 */       world.getCellRenderer().removeRenderable(activeLinkProtection, false); 
/*  96 */     if (this.protectionOverlay != null)
/*  97 */       this.protectionOverlay.delete(); 
/*  98 */     activeLinkProtection = null;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean addTile(int x, int y, byte layer, long bridge, byte floor) {
/* 103 */     this.protectionOverlay.addTile(x, y, layer, bridge, floor);
/* 104 */     setLayer(layer);
/* 105 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean addLinkTile(int x, int y, byte layer, long bridge, byte floor) {
/* 110 */     if (this.currentLinks >= 4) {
/* 111 */       return false;
/*     */     }
/* 113 */     this.xTileLink[this.currentLinks] = x;
/* 114 */     this.yTileLink[this.currentLinks] = y;
/* 115 */     this.bridgeTileLink[this.currentLinks] = bridge;
/* 116 */     this.layerTileLink[this.currentLinks] = layer;
/* 117 */     this.floorTileLink[this.currentLinks] = floor;
/* 118 */     this.currentLinks++;
/* 119 */     setLayer(layer);
/* 120 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setGlows(byte[] glow) {
/* 125 */     this.glowLink = glow;
/* 126 */     this.dirty = true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean wantsGameTicks() {
/* 132 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void render(Queue queue) {
/* 138 */     if (this.protectionOverlay != null) {
/* 139 */       this.protectionOverlay.render(queue);
/*     */     }
/* 141 */     if (!linkModel.isLoaded()) {
/*     */       return;
/*     */     }
/* 144 */     for (int i = 0; i < 8; i++) {
/*     */       
/* 146 */       if (this.linkModelMatrix[i] != null) {
/* 147 */         linkModel.render(queue, this.linkModelMatrix[i], null, null, null, null, RenderState.RENDERSTATE_DEFAULT, ModelRenderMode.RENDER_NORMAL, 0, 0.0F, TriangleMesh.LODLevel.NONE);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void prepareRender() {
/* 154 */     if (this.protectionOverlay != null) {
/* 155 */       this.protectionOverlay.prepareRender();
/*     */     }
/* 157 */     if (!this.dirty) {
/*     */       return;
/*     */     }
/* 160 */     this.dirty = false;
/* 161 */     for (int i = 0; i < 8; i++) {
/*     */       
/* 163 */       if (this.glowLink[i] != -1) {
/*     */ 
/*     */         
/* 166 */         float height1, height2, angle = -i * 45.0F;
/* 167 */         float radAngle = (float)Math.toRadians(angle);
/* 168 */         float originX = this.xTileLink[0] * 4.0F;
/* 169 */         float originY = this.yTileLink[0] * 4.0F;
/* 170 */         Vector2f offset = new Vector2f(-((float)Math.sin(radAngle)) * 3.0F, -((float)Math.cos(radAngle)) * 3.0F);
/*     */ 
/*     */ 
/*     */         
/* 174 */         int tileNum = 2;
/* 175 */         if (offset.x < 0.0F)
/* 176 */           tileNum = 3; 
/* 177 */         if (offset.y < 0.0F)
/* 178 */           tileNum = 2; 
/* 179 */         if (offset.y > 0.0F) {
/* 180 */           tileNum = 0;
/*     */         }
/* 182 */         if (this.layerTileLink[0] < 0) {
/* 183 */           height1 = world.getCaveBuffer().getHeight(this.xTileLink[0], this.yTileLink[0]);
/*     */         } else {
/* 185 */           height1 = world.getNearTerrainBuffer().getHeight(this.xTileLink[0], this.yTileLink[0]);
/*     */         } 
/* 187 */         if (this.layerTileLink[tileNum] < 0) {
/* 188 */           height2 = world.getCaveBuffer().getInterpolatedHeight(originX + offset.x, originY + offset.y);
/*     */         } else {
/* 190 */           height2 = world.getNearTerrainBuffer().getInterpolatedHeight(originX + offset.x, originY + offset.y);
/*     */         } 
/* 192 */         if (this.floorTileLink[0] > 0) {
/*     */           
/* 194 */           float floorOffset = 0.2F + (30 * this.floorTileLink[0]) / 10.0F;
/* 195 */           height1 += floorOffset;
/*     */         } 
/* 197 */         if (this.floorTileLink[tileNum] > 0) {
/*     */           
/* 199 */           float floorOffset = 0.2F + (30 * this.floorTileLink[tileNum]) / 10.0F;
/* 200 */           height2 += floorOffset;
/*     */         } 
/*     */         
/* 203 */         if (this.bridgeTileLink[0] > 0L) {
/*     */           
/* 205 */           BridgeData bd = (BridgeData)world.getServerConnection().getServerConnectionListener().getStructures().get(Long.valueOf(this.bridgeTileLink[0]));
/* 206 */           if (bd != null)
/*     */           {
/* 208 */             for (BridgePartData bpd : bd.getBridgeParts().values()) {
/*     */               
/* 210 */               if (bpd.getTileX() == this.xTileLink[0] && bpd.getTileY() == this.yTileLink[0]) {
/*     */                 
/* 212 */                 height1 = bpd.getBridgeInterpolatedHeight(this.xTileLink[0] * 4.0F, this.yTileLink[0] * 4.0F);
/*     */                 
/*     */                 break;
/*     */               } 
/*     */             } 
/*     */           }
/*     */         } 
/* 219 */         if (this.bridgeTileLink[tileNum] > 0L) {
/*     */           
/* 221 */           BridgeData bd = (BridgeData)world.getServerConnection().getServerConnectionListener().getStructures().get(Long.valueOf(this.bridgeTileLink[tileNum]));
/* 222 */           if (bd != null)
/*     */           {
/* 224 */             for (BridgePartData bpd : bd.getBridgeParts().values()) {
/*     */               
/* 226 */               if (bpd.getTileX() == this.xTileLink[tileNum] && bpd.getTileY() == this.yTileLink[tileNum]) {
/*     */                 
/* 228 */                 height2 = bpd.getBridgeInterpolatedHeight(originX + offset.x, originY + offset.y);
/*     */                 
/*     */                 break;
/*     */               } 
/*     */             } 
/*     */           }
/*     */         } 
/* 235 */         float xangle = (float)Math.atan2((height1 - height2), offset.length());
/* 236 */         Matrix model = new Matrix(); model.fromTranslationRotation((this.xTileLink[0] * 4) - world.getRenderOriginX(), height1, (this.yTileLink[0] * 4) - world.getRenderOriginY(), -xangle, (float)Math.toRadians(angle), 0.0F);
/* 237 */         this.linkModelMatrix[i] = model;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean targetMatches(int targetMask) {
/* 244 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public List<SubPickableUnit> getSubPickableUnitList() {
/* 250 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Texture getIconTexture() {
/* 256 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public short getIconId() {
/* 262 */     return 0;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getHoverName() {
/* 268 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public AnimationData getAnimation(String name) {
/* 274 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean isVisible(Frustum frustum) {
/* 280 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public ModelResourceWrapper getModelWrapper() {
/* 286 */     return linkModel;
/*     */   }
/*     */   
/*     */   public void preparePick() {}
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\cell\LinkProtection.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */