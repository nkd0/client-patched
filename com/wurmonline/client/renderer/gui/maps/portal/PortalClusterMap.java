/*     */ package com.wurmonline.client.renderer.gui.maps.portal;
/*     */ 
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.client.renderer.PickData;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.gui.Renderer;
/*     */ import com.wurmonline.client.renderer.gui.TextureButton;
/*     */ import com.wurmonline.client.resources.textures.ResourceTextureLoader;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ import java.util.List;
/*     */ import java.util.logging.Level;
/*     */ import java.util.logging.Logger;
/*     */ 
/*     */ 
/*     */ public class PortalClusterMap
/*     */ {
/*  17 */   private static final Logger logger = Logger.getLogger(PortalClusterMap.class.getName());
/*     */   
/*     */   private final World world;
/*  20 */   private final int mapSizeWidht = 920;
/*  21 */   private final int mapSizeHeight = 620;
/*     */   
/*     */   private final String mapName;
/*     */   
/*     */   private Texture backgroundMap;
/*     */   
/*     */   private int xMap;
/*     */   private int yMap;
/*     */   final TextureButton clusterButton;
/*     */   private final List<PortalServerMapButton> serverMapButton;
/*     */   
/*     */   public PortalClusterMap(World world, String mapName, TextureButton clusterButton, List<PortalServerMapButton> serverMapButton) {
/*  33 */     this.world = world;
/*  34 */     this.mapName = mapName;
/*  35 */     this.serverMapButton = serverMapButton;
/*  36 */     this.clusterButton = clusterButton;
/*     */   }
/*     */ 
/*     */   
/*     */   public void load() {
/*  41 */     this.backgroundMap = (Texture)ResourceTextureLoader.getNearestTexture(this.mapName);
/*     */     
/*  43 */     this.clusterButton.loadTexture();
/*  44 */     for (int i = 0; i < this.serverMapButton.size(); i++)
/*     */     {
/*  46 */       ((PortalServerMapButton)this.serverMapButton.get(i)).loadTexture();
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
/*     */   public boolean leftReleased(int xMouse, int yMouse) {
/*  58 */     for (int i = 0; i < this.serverMapButton.size(); i++) {
/*     */       
/*  60 */       if (((PortalServerMapButton)this.serverMapButton.get(i)).checkIfHovered(xMouse, yMouse)) {
/*     */         
/*  62 */         int serverId = ((PortalServerMapButton)this.serverMapButton.get(i)).getId();
/*     */         
/*  64 */         if (serverId != -1) {
/*     */           
/*  66 */           this.world.getServerConnection().sendServerPortal(serverId);
/*  67 */           return true;
/*     */         } 
/*     */         
/*  70 */         logger.log(Level.WARNING, "Failed portal");
/*     */         
/*     */         break;
/*     */       } 
/*     */     } 
/*  75 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void pick(PickData pickData, int xMouse, int yMouse) {
/*  80 */     for (int i = 0; i < this.serverMapButton.size(); i++)
/*     */     {
/*  82 */       ((PortalServerMapButton)this.serverMapButton.get(i)).pick(pickData, xMouse, yMouse);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void gameTick(int windowX, int windowY) {
/*  88 */     this.xMap = windowX;
/*  89 */     this.yMap = windowY;
/*     */     
/*  91 */     for (int i = 0; i < this.serverMapButton.size(); i++)
/*     */     {
/*  93 */       ((PortalServerMapButton)this.serverMapButton.get(i)).gameTick(windowX, windowY);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void render(Queue queue) {
/*  99 */     renderTexture(queue, this.xMap, this.yMap, this.backgroundMap);
/*     */     
/* 101 */     for (int i = 0; i < this.serverMapButton.size(); i++) {
/*     */       
/* 103 */       if (((PortalServerMapButton)this.serverMapButton.get(i)).getIsToggled())
/*     */       {
/* 105 */         ((PortalServerMapButton)this.serverMapButton.get(i)).render(queue);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void renderTexture(Queue queue, float x, float y, Texture texture) {
/* 112 */     if (texture != null) {
/* 113 */       Renderer.texturedQuadAlphaBlend(queue, texture, 1.0F, 1.0F, 1.0F, 1.0F, x + 3.0F, y + 21.0F, 920.0F, 620.0F, 0.0F, 0.0F, 1.0F, 1.0F);
/*     */     }
/*     */   }
/*     */   
/*     */   public TextureButton getClusterButton() {
/* 118 */     return this.clusterButton;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\maps\portal\PortalClusterMap.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */