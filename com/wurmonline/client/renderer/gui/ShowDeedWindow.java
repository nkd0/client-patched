/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.client.plugins.deedexport.DeedExportUtils;
/*     */ import com.wurmonline.client.plugins.deedexport.DeedExporter;
/*     */ import com.wurmonline.client.renderer.structures.FenceData;
/*     */ import com.wurmonline.client.renderer.structures.StructureData;
/*     */ import com.wurmonline.client.renderer.structures.WallData;
/*     */ import com.wurmonline.mesh.Tiles;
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
/*     */ public final class ShowDeedWindow
/*     */   extends WWindow
/*     */   implements ButtonListener, ConfirmListener
/*     */ {
/*  35 */   private final WurmBorderPanel panel = new WurmBorderPanel("Deed Plan window main panel");
/*  36 */   private final WurmBorderPanel borderPanelNorth = new WurmBorderPanel("North Border panel");
/*  37 */   private final WurmTextPanel textNorth = new WurmTextPanel(false);
/*  38 */   private WurmDecorator compassNorth = new WurmDecorator(this.textNorth);
/*  39 */   private final WurmArrayPanel<FlexComponent> panelClose = new WurmArrayPanel<>(1);
/*  40 */   private final WButton buttonClose = new WButton("Close", this);
/*     */   
/*  42 */   private final WurmTextPanel textWest = new WurmTextPanel(false);
/*  43 */   private final WurmTextPanel textEast = new WurmTextPanel(false);
/*     */   
/*  45 */   private final WurmBorderPanel borderPanelSouth = new WurmBorderPanel("South Border panel");
/*  46 */   private final WurmTextPanel textSouth = new WurmTextPanel(false);
/*  47 */   private WurmDecorator compassSouth = new WurmDecorator(this.textSouth);
/*  48 */   private final WurmArrayPanel<FlexComponent> panelExport = new WurmArrayPanel<>(1);
/*  49 */   private final WButton buttonExport = new WButton("Export", this);
/*     */   
/*  51 */   private final WurmArrayPanel<FlexComponent> panelCenter = new WurmArrayPanel<>("Center Panel", 0, true);
/*     */   
/*  53 */   final WurmScrollPanel scrollPanel = new WurmScrollPanel(this.panelCenter, true, true);
/*     */   
/*     */   private String deedName;
/*  56 */   private int qId = 0;
/*  57 */   private int tokenX = 5;
/*  58 */   private int tokenY = 5;
/*  59 */   private int startX = 0;
/*  60 */   private int startY = 10;
/*  61 */   private int endX = 0;
/*  62 */   private int endY = 10;
/*  63 */   private int perimSize = 5;
/*     */   
/*  65 */   private ConfirmWindow confirmWindow = null;
/*  66 */   private WurmComponent confirming = null;
/*     */ 
/*     */   
/*     */   public ShowDeedWindow() {
/*  70 */     super("Deed Plan window");
/*  71 */     setTitle("Deed Plan Window");
/*     */ 
/*     */     
/*  74 */     int newHeight = fontSize + 10;
/*  75 */     int newWidth = this.width - 16;
/*     */     
/*  77 */     this.textNorth.addLine("N");
/*  78 */     this.compassNorth = new WurmDecorator(this.textNorth);
/*  79 */     this.compassNorth.align = 3;
/*  80 */     this.compassNorth.performLayout();
/*  81 */     this.panelClose.removeAllComponents();
/*  82 */     this.panelClose.addComponents(new FlexComponent[] { new WurmPanel(8, 8, false), this.buttonClose, new WurmPanel(8, 8, false) });
/*  83 */     this.borderPanelNorth.setComponent(this.compassNorth, 4);
/*  84 */     this.borderPanelNorth.setComponent(this.panelClose, 1);
/*  85 */     this.borderPanelNorth.setSize(newWidth, newHeight);
/*  86 */     this.panel.setComponent(this.borderPanelNorth, 0);
/*     */     
/*  88 */     this.textWest.addLine("");
/*  89 */     this.textWest.addLine("");
/*  90 */     this.textWest.addLine("W");
/*  91 */     this.panel.setComponent(this.textWest, 3);
/*     */     
/*  93 */     this.textEast.addLine("");
/*  94 */     this.textEast.addLine("");
/*  95 */     this.textEast.addLine("E");
/*  96 */     this.panel.setComponent(this.textEast, 1);
/*     */     
/*  98 */     this.textSouth.addLine("S");
/*  99 */     this.compassSouth = new WurmDecorator(this.textSouth);
/* 100 */     this.compassSouth.align = 3;
/* 101 */     this.compassSouth.performLayout();
/* 102 */     this.panelExport.removeAllComponents();
/* 103 */     this.panelExport.addComponents(new FlexComponent[] { new WurmPanel(8, 8, false), this.buttonExport, new WurmPanel(8, 8, false) });
/* 104 */     this.borderPanelSouth.setComponent(this.compassSouth, 4);
/* 105 */     this.borderPanelSouth.setComponent(this.panelExport, 1);
/* 106 */     this.borderPanelSouth.setSize(newWidth, newHeight);
/* 107 */     this.panel.setComponent(this.borderPanelSouth, 2);
/*     */     
/* 109 */     this.panel.setComponent(this.scrollPanel, 4);
/*     */     
/* 111 */     setComponent(this.panel);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setup(int qId, String deedName, int atokenX, int atokenY, int astartX, int astartY, int aendX, int aendY, int aperimSize) {
/* 117 */     this.qId = qId;
/* 118 */     this.deedName = deedName;
/* 119 */     setTitle("Plan of " + deedName);
/* 120 */     this.tokenX = atokenX;
/* 121 */     this.tokenY = atokenY;
/* 122 */     this.startX = astartX;
/* 123 */     this.startY = astartY;
/* 124 */     this.endX = aendX;
/* 125 */     this.endY = aendY;
/* 126 */     this.perimSize = aperimSize;
/* 127 */     displayDeedPlan();
/*     */   }
/*     */ 
/*     */   
/*     */   private void displayDeedPlan() {
/* 132 */     this.panelCenter.removeAllComponents();
/*     */     
/* 134 */     World world = hud.getWorld();
/* 135 */     StructureData[] sds = DeedExportUtils.getStructures(world);
/*     */     
/* 137 */     WurmArrayPanel<FlexComponent> tabImg = new WurmArrayPanel<>(0);
/* 138 */     for (int yy = this.startY - this.perimSize; yy <= this.endY + this.perimSize + 1; yy++) {
/*     */       
/* 140 */       WurmArrayPanel<FlexComponent> rowImg = new WurmArrayPanel<>(1);
/* 141 */       for (int xx = this.startX - this.perimSize; xx <= this.endX + this.perimSize + 1; xx++) {
/*     */         
/* 143 */         boolean cellEast = (xx == this.endX + this.perimSize + 1);
/* 144 */         boolean cellSouth = (yy == this.endY + this.perimSize + 1);
/* 145 */         StructureData sdHoriz = DeedExportUtils.getHorizontalWallOrFence(sds, xx, yy, (byte)0, 0);
/* 146 */         StructureData sdVert = DeedExportUtils.getVerticalWallOrFence(sds, xx, yy, (byte)0, 0);
/* 147 */         Tiles.Tile tile = world.getNearTerrainBuffer().getTileType(xx, yy);
/* 148 */         float ht = world.getNearTerrainBuffer().getHeight(xx, yy);
/* 149 */         boolean atToken = (xx == this.tokenX && yy == this.tokenY);
/* 150 */         boolean isPerim = ((xx < this.startX && xx >= this.startX - this.perimSize) || (xx > this.endX && xx <= this.endX + this.perimSize) || (yy < this.startY && yy >= this.startY - this.perimSize) || (yy > this.endY && yy <= this.endY + this.perimSize));
/*     */ 
/*     */         
/* 153 */         if (sdHoriz != null && sdVert != null) {
/*     */ 
/*     */           
/* 156 */           WurmArrayPanel<FlexComponent> cellImg = new WurmArrayPanel<>(0);
/* 157 */           cellImg.addComponent(getHorizImage(sdHoriz, cellEast ? 4 : 32));
/* 158 */           WurmArrayPanel<FlexComponent> colImg = new WurmArrayPanel<>(1);
/*     */           
/* 160 */           colImg.addComponent(getVertImage(sdVert, cellSouth ? 4 : 28));
/* 161 */           if (!cellEast && !cellSouth) {
/*     */             
/* 163 */             WurmImage wurmImage = getTileImage(tile, 28, 28, ht, atToken, isPerim);
/* 164 */             colImg.addComponent(wurmImage);
/*     */           } 
/*     */           
/* 167 */           cellImg.addComponent(colImg);
/* 168 */           rowImg.addComponent(cellImg);
/*     */         }
/* 170 */         else if (sdHoriz != null && sdVert == null) {
/*     */ 
/*     */           
/* 173 */           WurmArrayPanel<FlexComponent> cellImg = new WurmArrayPanel<>(0);
/* 174 */           cellImg.addComponent(getHorizImage(sdHoriz, cellEast ? 4 : 32));
/* 175 */           if (!cellSouth) {
/*     */             
/* 177 */             WurmImage wurmImage = getTileImage(tile, cellEast ? 4 : 32, 28, ht, atToken, isPerim);
/* 178 */             cellImg.addComponent(wurmImage);
/*     */           } 
/*     */           
/* 181 */           rowImg.addComponent(cellImg);
/*     */         }
/* 183 */         else if (sdHoriz == null && sdVert != null) {
/*     */           
/* 185 */           WurmArrayPanel<FlexComponent> cellImg = new WurmArrayPanel<>(1);
/*     */           
/* 187 */           cellImg.addComponent(getVertImage(sdVert, cellSouth ? 4 : 32));
/* 188 */           if (!cellEast) {
/*     */             
/* 190 */             WurmImage wurmImage = getTileImage(tile, 28, cellSouth ? 4 : 32, ht, atToken, isPerim);
/* 191 */             cellImg.addComponent(wurmImage);
/*     */           } 
/*     */           
/* 194 */           rowImg.addComponent(cellImg);
/*     */         }
/*     */         else {
/*     */           
/* 198 */           WurmImage wurmImage = getTileImage(tile, cellEast ? 4 : 32, cellSouth ? 4 : 32, ht, atToken, (cellEast || cellSouth) ? false : isPerim);
/* 199 */           rowImg.addComponent(wurmImage);
/*     */         } 
/*     */       } 
/*     */       
/* 203 */       tabImg.addComponent(rowImg);
/*     */     } 
/* 205 */     this.panelCenter.addComponent(tabImg);
/*     */     
/* 207 */     hud.showShowDeedWindow();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private WurmImage getTileImage(Tiles.Tile tile, int wid, int len, float ht, boolean atToken, boolean isPerimeter) {
/* 214 */     String tileResource, overlayResource = "";
/* 215 */     String tileDesc = tile.getDesc();
/* 216 */     if (atToken) {
/*     */       
/* 218 */       overlayResource = "img.villageview.token";
/* 219 */       tileDesc = tileDesc + " @ Token";
/*     */     }
/* 221 */     else if (isPerimeter) {
/*     */       
/* 223 */       if (ht < 0.0F)
/*     */       {
/* 225 */         overlayResource = "img.villageview.perim.water";
/* 226 */         tileDesc = "Underwater perimeter " + tileDesc;
/*     */       }
/*     */       else
/*     */       {
/* 230 */         overlayResource = "img.villageview.perim";
/* 231 */         tileDesc = "Perimeter " + tileDesc;
/*     */       }
/*     */     
/* 234 */     } else if (ht < 0.0F) {
/*     */       
/* 236 */       overlayResource = "img.villageview.water";
/* 237 */       tileDesc = "Underwater " + tileDesc;
/*     */     } 
/* 239 */     if (tile.isTree()) {
/* 240 */       tileResource = "img.villageview.tree";
/* 241 */     } else if (tile.isBush()) {
/* 242 */       tileResource = "img.villageview.bush";
/* 243 */     } else if (tile.isEnchantedTree()) {
/* 244 */       tileResource = "img.villageview.tree.enchanted";
/* 245 */     } else if (tile.isEnchantedBush()) {
/* 246 */       tileResource = "img.villageview.bush.enchanted";
/* 247 */     } else if (tile.isMyceliumTree()) {
/* 248 */       tileResource = "img.villageview.tree.mycelium";
/* 249 */     } else if (tile.isMyceliumBush()) {
/* 250 */       tileResource = "img.villageview.bush.mycelium";
/*     */     } else {
/* 252 */       tileResource = tile.textureResource;
/* 253 */     }  return new WurmImage(tileResource, tileDesc, wid, len, overlayResource);
/*     */   }
/*     */ 
/*     */   
/*     */   private WurmImage getHorizImage(StructureData sdHoriz, int wid) {
/* 258 */     String img = "";
/* 259 */     if (sdHoriz instanceof WallData) {
/*     */       
/* 261 */       if (((WallData)sdHoriz).isGate()) {
/* 262 */         img = "img.villageview.door";
/*     */       } else {
/* 264 */         img = "img.villageview.housewall";
/*     */       }
/*     */     
/*     */     }
/* 268 */     else if (((FenceData)sdHoriz).isGate()) {
/* 269 */       img = "img.villageview.fence.gate";
/*     */     } else {
/* 271 */       img = "img.villageview.fence";
/*     */     } 
/* 273 */     return new WurmImage(img, sdHoriz.getHoverName(), wid, 4);
/*     */   }
/*     */ 
/*     */   
/*     */   private WurmImage getVertImage(StructureData sdVert, int ht) {
/* 278 */     String img = "";
/* 279 */     if (sdVert instanceof WallData) {
/*     */       
/* 281 */       if (((WallData)sdVert).isGate()) {
/* 282 */         img = "img.villageview.door.vertical";
/*     */       } else {
/* 284 */         img = "img.villageview.housewall.vertical";
/*     */       }
/*     */     
/*     */     }
/* 288 */     else if (((FenceData)sdVert).isGate()) {
/* 289 */       img = "img.villageview.fence.gate.vertical";
/*     */     } else {
/* 291 */       img = "img.villageview.fence.vertical";
/*     */     } 
/* 293 */     return new WurmImage(img, sdVert.getHoverName(), 4, ht);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void buttonPressed(WButton button) {
/* 299 */     closeConfirmWindow();
/* 300 */     if (button.needsConfirmation()) {
/*     */       
/* 302 */       this.confirmWindow = new ConfirmWindow(this, button.getConfirmMessage(), button.getConfirmQuestion());
/* 303 */       this.confirming = button;
/*     */       return;
/*     */     } 
/* 306 */     processButtonPressed(button);
/*     */   }
/*     */ 
/*     */   
/*     */   private void closeConfirmWindow() {
/* 311 */     if (this.confirmWindow != null) {
/*     */       
/* 313 */       this.confirmWindow.close();
/* 314 */       this.confirmWindow = null;
/* 315 */       this.confirming = null;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void processButtonPressed(WButton button) {
/* 321 */     if (button.compareTo(this.buttonExport) == 0) {
/*     */       
/* 323 */       World world = hud.getWorld();
/*     */       
/* 325 */       DeedExporter.export(world, this.deedName, this.startX - this.perimSize, this.startY - this.perimSize, this.endX + this.perimSize, this.endY + this.perimSize, this.tokenX, this.tokenY, this.perimSize);
/*     */     }
/* 327 */     else if (button.compareTo(this.buttonClose) == 0) {
/*     */       
/* 329 */       close();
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
/*     */   protected void closePressed() {
/* 341 */     close();
/*     */   }
/*     */ 
/*     */   
/*     */   private void close() {
/* 346 */     clear();
/* 347 */     hud.hideShowDeedWindow();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void clear() {
/* 356 */     this.panelCenter.removeAllComponents();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void confirmed() {
/* 367 */     if (this.confirming instanceof WButton) {
/*     */       
/* 369 */       WButton button = (WButton)this.confirming;
/* 370 */       processButtonPressed(button);
/*     */     }
/* 372 */     else if (this.confirming instanceof WWindow) {
/*     */       
/* 374 */       close();
/*     */     } 
/* 376 */     closeConfirmWindow();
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
/*     */   public void cancelled() {
/* 388 */     closeConfirmWindow();
/*     */   }
/*     */   
/*     */   public void buttonClicked(WButton button) {}
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\ShowDeedWindow.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */