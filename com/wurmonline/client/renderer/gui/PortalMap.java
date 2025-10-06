/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.client.renderer.PickData;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.gui.maps.portal.PortalClusterMap;
/*     */ import com.wurmonline.client.renderer.gui.maps.portal.PortalMapXml;
/*     */ import com.wurmonline.client.resources.textures.ResourceTextureLoader;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Map;
/*     */ 
/*     */ 
/*     */ public class PortalMap
/*     */   extends WWindow
/*     */ {
/*     */   public boolean isOpen = false;
/*     */   private final WurmBorderPanel mainPanel;
/*  20 */   private final int mapSizeWidht = 920;
/*  21 */   private final int mapSizeHeight = 620;
/*     */   
/*     */   final World world;
/*     */   
/*     */   private Texture overViewMap;
/*  26 */   private Map<Integer, PortalClusterMap> clusterList = new HashMap<>();
/*     */   
/*     */   private PortalClusterMap failedCluster;
/*     */   
/*     */   private PortalClusterMap currentCluster;
/*     */   
/*     */   boolean showingOneCluster = false;
/*     */   
/*     */   private TextureButton backButton;
/*     */   
/*     */   PortalMap(World world) {
/*  37 */     super("Portal Map");
/*  38 */     this.world = world;
/*  39 */     setTitle("Portal Map");
/*  40 */     this.resizable = false;
/*  41 */     this.mainPanel = new WurmBorderPanel("Portal Map");
/*     */     
/*  43 */     setInitialSize(926, 645, false);
/*  44 */     setComponent(this.mainPanel);
/*     */     
/*  46 */     this.failedCluster = new PortalClusterMap(world, "map.failed", new TextureButton("", 0, 0, 0, 0, "", 0, 0), new ArrayList());
/*  47 */     this.currentCluster = this.failedCluster;
/*     */     
/*  49 */     this.backButton = new TextureButton("portal.map.back", 85, 64, 822, 0, "Back", 3, 21);
/*     */   }
/*     */ 
/*     */   
/*     */   public void load() {
/*  54 */     this.overViewMap = (Texture)ResourceTextureLoader.getNearestTextureNonScaling("portal.map");
/*  55 */     this.backButton.loadTexture();
/*     */     
/*  57 */     this.clusterList = PortalMapXml.load(this.world);
/*     */     
/*  59 */     for (PortalClusterMap cluster : this.clusterList.values())
/*     */     {
/*  61 */       cluster.load();
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void closePressed() {
/*  68 */     hud.removeDynamicComponent(this);
/*  69 */     this.isOpen = false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void leftPressed(int xMouse, int yMouse, int clickCount) {
/*  75 */     if (this.showingOneCluster)
/*     */     {
/*  77 */       if (this.backButton.checkIfHovered(xMouse, yMouse)) {
/*     */         
/*  79 */         this.backButton.setIsToggled(true);
/*     */       }
/*     */       else {
/*     */         
/*  83 */         this.backButton.setIsToggled(false);
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void leftReleased(int xMouse, int yMouse) {
/*  91 */     if (this.showingOneCluster) {
/*     */       
/*  93 */       boolean shouldClose = this.currentCluster.leftReleased(xMouse, yMouse);
/*     */       
/*  95 */       if (this.backButton.checkIfHovered(xMouse, yMouse))
/*     */       {
/*  97 */         if (this.backButton.getIsToggled())
/*     */         {
/*  99 */           this.showingOneCluster = false;
/*     */         }
/*     */       }
/*     */       
/* 103 */       this.backButton.setIsToggled(false);
/*     */       
/* 105 */       if (shouldClose)
/*     */       {
/* 107 */         this.showingOneCluster = false;
/* 108 */         closePressed();
/*     */       }
/*     */     
/*     */     } else {
/*     */       
/* 113 */       for (PortalClusterMap cluster : this.clusterList.values()) {
/*     */         
/* 115 */         if (cluster.getClusterButton().checkIfHovered(xMouse, yMouse)) {
/*     */           
/* 117 */           this.showingOneCluster = true;
/* 118 */           this.currentCluster = cluster;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void gameTick() {
/* 127 */     if (this.showingOneCluster) {
/*     */       
/* 129 */       this.currentCluster.gameTick(this.x, this.y);
/*     */       
/* 131 */       this.backButton.gameTick(this.x, this.y);
/*     */     }
/*     */     else {
/*     */       
/* 135 */       for (PortalClusterMap cluster : this.clusterList.values())
/*     */       {
/* 137 */         cluster.getClusterButton().gameTick(this.x, this.y);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void pick(PickData pickData, int xMouse, int yMouse) {
/* 145 */     if (this.showingOneCluster) {
/*     */       
/* 147 */       this.currentCluster.pick(pickData, xMouse, yMouse);
/*     */       
/* 149 */       this.backButton.pick(pickData, xMouse, yMouse);
/*     */     }
/*     */     else {
/*     */       
/* 153 */       for (PortalClusterMap cluster : this.clusterList.values()) {
/*     */         
/* 155 */         cluster.getClusterButton().pick(pickData, xMouse, yMouse);
/*     */         
/* 157 */         if (cluster.getClusterButton().checkIfHovered(xMouse, yMouse)) {
/*     */           
/* 159 */           cluster.getClusterButton().setIsToggled(true);
/*     */           
/*     */           continue;
/*     */         } 
/* 163 */         cluster.getClusterButton().setIsToggled(false);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void renderComponent(Queue queue, float frac) {
/* 172 */     super.renderComponent(queue, frac);
/*     */     
/* 174 */     if (this.showingOneCluster) {
/*     */       
/* 176 */       this.currentCluster.render(queue);
/*     */       
/* 178 */       this.backButton.render(queue, this.backButton.getIsToggled());
/*     */     }
/*     */     else {
/*     */       
/* 182 */       Renderer.texturedQuadAlphaBlend(queue, this.overViewMap, this.r, this.g, this.b, 1.0F, (this.x + 3), (this.y + 21), 920.0F, 620.0F, 0.0F, 0.0F, 1.0F, 1.0F);
/*     */       
/* 184 */       for (PortalClusterMap cluster : this.clusterList.values()) {
/*     */         
/* 186 */         if (cluster.getClusterButton().getIsToggled())
/*     */         {
/* 188 */           cluster.getClusterButton().render(queue, false);
/*     */         }
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\PortalMap.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */