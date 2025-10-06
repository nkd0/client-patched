/*     */ package com.wurmonline.client.renderer.effects;
/*     */ 
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.client.renderer.Color;
/*     */ import com.wurmonline.client.renderer.CreatureData;
/*     */ import com.wurmonline.client.renderer.cell.CellRenderable;
/*     */ import com.wurmonline.client.renderer.cell.CreatureCellRenderable;
/*     */ import com.wurmonline.client.renderer.light.LightSource;
/*     */ import com.wurmonline.client.renderer.particles.Gas;
/*     */ import com.wurmonline.client.renderer.particles.Particle;
/*     */ import com.wurmonline.mesh.Tiles;
/*     */ import java.util.Random;
/*     */ import org.lwjgl.util.vector.Vector4f;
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
/*     */ public class IcePillar
/*     */   extends Effect
/*     */   implements LightSource
/*     */ {
/*     */   private final int tileX;
/*     */   private final int tileY;
/*     */   private final float xPosition;
/*     */   private float hPosition;
/*     */   private final float yPosition;
/*     */   private final int layer;
/*     */   private boolean remove = false;
/*     */   private final CreatureCellRenderable[] iceModelList;
/*     */   private final float groundHeight;
/*  38 */   private float time = 0.0F;
/*     */   
/*     */   private final Random random;
/*     */   
/*  42 */   private Color lightColor = new Color(0.3F, 0.3F, 1.0F, 1.0F);
/*  43 */   private Vector4f lightPosition = new Vector4f(0.0F, 0.0F, 0.0F, 1.0F);
/*     */ 
/*     */   
/*     */   public IcePillar(World world, int tileX, int tileY, int layer) {
/*  47 */     super(world);
/*  48 */     this.tileX = tileX;
/*  49 */     this.tileY = tileY;
/*  50 */     this.xPosition = (tileX * 4 + 2);
/*  51 */     this.yPosition = (tileY * 4 + 2);
/*  52 */     this.layer = layer;
/*  53 */     setLayer(layer);
/*     */     
/*  55 */     if (layer == 0) {
/*     */       
/*  57 */       this.hPosition = world.getNearTerrainBuffer().getInterpolatedHeight(this.xPosition, this.yPosition) - 5.0F;
/*  58 */       this.groundHeight = world.getNearTerrainBuffer().getInterpolatedHeight(this.xPosition, this.yPosition) - 0.2F;
/*     */       
/*  60 */       world.getNearTerrainBuffer().putTempType(tileX, tileY, Tiles.Tile.TILE_SNOW.id);
/*  61 */       world.getNearTerrainBuffer().tileChanged(tileX, tileY);
/*     */     }
/*     */     else {
/*     */       
/*  65 */       this.hPosition = world.getCaveBuffer().getInterpolatedFloor(this.xPosition, this.yPosition) - 5.0F;
/*  66 */       this.groundHeight = world.getCaveBuffer().getInterpolatedFloor(this.xPosition, this.yPosition) - 0.2F;
/*     */       
/*  68 */       world.getCaveBuffer().putTempType(tileX, tileY, Tiles.Tile.TILE_SNOW.id);
/*  69 */       world.getCaveBuffer().setTempTypesChanged(tileX, tileY, true);
/*     */     } 
/*     */     
/*  72 */     this.iceModelList = new CreatureCellRenderable[5];
/*     */     
/*  74 */     this.iceModelList[0] = new CreatureCellRenderable(world, new CreatureData(1L, "model.spell.icepillar.one", "Icepillar", (byte)0, this.xPosition, this.yPosition, this.hPosition, 0.0F, layer, false, (byte)0, (byte)0, (byte)0, -10L, (byte)0));
/*     */     
/*  76 */     this.iceModelList[0].initialize();
/*  77 */     this.iceModelList[0].setPercentHealth(100.0F);
/*     */     
/*  79 */     world.getCellRenderer().addRenderable((CellRenderable)this.iceModelList[0]);
/*     */     
/*  81 */     for (int i = 1; i < 5; i++) {
/*     */       
/*  83 */       this.iceModelList[i] = new CreatureCellRenderable(world, new CreatureData(1L, "model.spell.icepillar.two", "Icepillar", (byte)0, this.xPosition, this.yPosition, this.hPosition, 0.0F, layer, false, (byte)0, (byte)0, (byte)0, -10L, (byte)0));
/*     */ 
/*     */       
/*  86 */       this.iceModelList[i].initialize();
/*  87 */       this.iceModelList[i].setPercentHealth(100.0F);
/*  88 */       this.iceModelList[i].setRotImmediately((i * 90));
/*     */       
/*  90 */       world.getCellRenderer().addRenderable((CellRenderable)this.iceModelList[i]);
/*     */     } 
/*     */     
/*  93 */     this.random = new Random();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean gameTick() {
/*  99 */     this.lightPosition.x = this.xPosition;
/* 100 */     this.lightPosition.y = this.yPosition;
/* 101 */     this.lightPosition.z = this.groundHeight + 0.5F;
/*     */     
/* 103 */     (this.iceModelList[1]).pitch = 25.0F;
/* 104 */     (this.iceModelList[2]).pitch = 25.0F;
/* 105 */     (this.iceModelList[3]).pitch = 25.0F;
/* 106 */     (this.iceModelList[4]).pitch = 25.0F;
/*     */     
/* 108 */     for (int i = 0; i < 5; i++) {
/*     */       
/* 110 */       float xDirection = 2.0F * this.random.nextFloat() - 1.0F;
/* 111 */       float yDirection = 2.0F * this.random.nextFloat() - 1.0F;
/* 112 */       float len = (float)Math.sqrt((xDirection * xDirection + yDirection * yDirection));
/*     */       
/* 114 */       float A = (float)Math.toRadians((this.random.nextFloat() * 360.0F));
/* 115 */       float x = this.xPosition - (float)Math.sin(A) * 0.8F;
/* 116 */       float y = this.yPosition + (float)Math.cos(A) * 0.8F;
/* 117 */       Gas gas = new Gas(getWorld(), x, y, this.groundHeight, 1, new Random(), 1, 0.3F, 0.3F, 1.0F, xDirection / len, yDirection / len, 1.0F, 1.0F, 1.0F);
/*     */ 
/*     */       
/* 120 */       getWorld().getWorldRenderer().addParticle((Particle)gas);
/*     */     } 
/*     */     
/* 123 */     if (this.time < 50.0F) {
/*     */       
/* 125 */       float hPos = this.iceModelList[0].getHPos();
/* 126 */       float hPos1 = this.iceModelList[1].getHPos();
/* 127 */       float hPos2 = this.iceModelList[2].getHPos();
/* 128 */       float hPos3 = this.iceModelList[3].getHPos();
/* 129 */       float hPos4 = this.iceModelList[4].getHPos();
/*     */       
/* 131 */       if (this.time > 5.0F && hPos < this.groundHeight) {
/*     */         
/* 133 */         hPos += 0.5F;
/* 134 */         this.iceModelList[0].setPosImmediately(this.xPosition, this.yPosition, hPos, true, false);
/*     */       } 
/* 136 */       if (this.time > 10.0F && hPos1 < this.groundHeight) {
/*     */         
/* 138 */         hPos1 += 0.5F;
/* 139 */         this.iceModelList[1].setPosImmediately(this.xPosition, this.yPosition, hPos1, true, false);
/*     */       } 
/* 141 */       if (this.time > 15.0F && hPos3 < this.groundHeight) {
/*     */         
/* 143 */         hPos3 += 0.5F;
/* 144 */         this.iceModelList[3].setPosImmediately(this.xPosition, this.yPosition, hPos3, true, false);
/*     */       } 
/* 146 */       if (this.time > 20.0F && hPos2 < this.groundHeight) {
/*     */         
/* 148 */         hPos2 += 0.5F;
/* 149 */         this.iceModelList[2].setPosImmediately(this.xPosition, this.yPosition, hPos2, true, false);
/*     */       } 
/* 151 */       if (this.time > 25.0F && hPos4 < this.groundHeight) {
/*     */         
/* 153 */         hPos4 += 0.5F;
/* 154 */         this.iceModelList[4].setPosImmediately(this.xPosition, this.yPosition, hPos4, true, false);
/*     */       } 
/*     */       
/* 157 */       this.time++;
/*     */     } 
/*     */     
/* 160 */     if (this.remove) {
/* 161 */       return false;
/*     */     }
/* 163 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void removeIcePillar() {
/* 168 */     for (int i = 0; i < 5; i++)
/*     */     {
/* 170 */       getWorld().getCellRenderer().removeRenderable((CellRenderable)this.iceModelList[i], true);
/*     */     }
/*     */     
/* 173 */     if (this.layer == 0) {
/*     */       
/* 175 */       getWorld().getNearTerrainBuffer().putTempType(this.tileX, this.tileY, (byte)-1);
/* 176 */       getWorld().getNearTerrainBuffer().tileChanged(this.tileX, this.tileY);
/*     */     }
/*     */     else {
/*     */       
/* 180 */       getWorld().getCaveBuffer().putTempType(this.tileX, this.tileY, (byte)-1);
/* 181 */       getWorld().getCaveBuffer().setTempTypesChanged(this.tileX, this.tileY, true);
/*     */     } 
/*     */     
/* 184 */     this.remove = true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Color getLightColor(float alpha) {
/* 190 */     return this.lightColor;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Vector4f getLightPosition(float alpha) {
/* 196 */     return this.lightPosition;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public float getLightSize(float alpha) {
/* 202 */     return 10.0F;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isAlive() {
/* 208 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getLightModifier(float alpha) {
/* 214 */     return 0;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\effects\IcePillar.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */