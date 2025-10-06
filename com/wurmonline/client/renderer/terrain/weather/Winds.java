/*     */ package com.wurmonline.client.renderer.terrain.weather;
/*     */ 
/*     */ import com.wurmonline.client.timing.IFloat;
/*     */ import java.util.Random;
/*     */ 
/*     */ 
/*     */ public final class Winds
/*     */ {
/*   9 */   private final Random random = new Random();
/*     */   
/*  11 */   private float ambientWindPower = 0.0F;
/*  12 */   private final WindNode[][] nodes = new WindNode[16][16];
/*     */   private float xwAt;
/*     */   private float ywAt;
/*  15 */   private int tick = 0;
/*     */   
/*     */   private static final int updateInterval = 3;
/*  18 */   WindNode wNode = new WindNode();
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
/*     */   public final class WindNode
/*     */   {
/*  40 */     private final IFloat xInternal = new IFloat(0.0F);
/*  41 */     private final IFloat yInternal = new IFloat(0.0F);
/*  42 */     private IFloat treePow = new IFloat(0.0F);
/*  43 */     private final IFloat x = new IFloat(0.0F);
/*  44 */     private final IFloat y = new IFloat(0.0F);
/*     */     private float xw;
/*     */     private float yw;
/*     */     
/*     */     private void spread(int xo, int yo) {
/*  49 */       float d = (float)Math.sqrt((this.xw * this.xw + this.yw * this.yw));
/*  50 */       if (d < 1.0E-4F) {
/*     */         return;
/*     */       }
/*  53 */       float xDir = this.xw / d;
/*  54 */       float yDir = this.yw / d;
/*     */       
/*  56 */       for (int x1 = -1; x1 <= 1; x1++) {
/*     */         
/*  58 */         for (int y1 = -1; y1 <= 1; y1++) {
/*     */           
/*  60 */           if (x1 != 0 || y1 != 0) {
/*     */             
/*  62 */             float xd = x1 - xDir;
/*  63 */             float yd = y1 - yDir;
/*  64 */             float dd = xd * xd + yd * yd;
/*     */             
/*  66 */             spreadTo(Winds.this.getNode(x1 + xo, y1 + yo), 1.0F / (dd + 1.0F));
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     private float xwA;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     private float ywA;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     private float xwAa;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     private float ywAa;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     private float tp;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     private float tpa;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     private void spreadTo(WindNode node, float d) {
/* 117 */       node.xwAa += (this.xw - node.xw) * d * 0.2F;
/* 118 */       node.ywAa += (this.yw - node.yw) * d * 0.2F;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     private void randomWind() {
/* 124 */       this.xwA += (Winds.this.random.nextFloat() - Winds.this.random.nextFloat()) * Winds.this.ambientWindPower;
/* 125 */       this.ywA += (Winds.this.random.nextFloat() - Winds.this.random.nextFloat()) * Winds.this.ambientWindPower;
/*     */ 
/*     */ 
/*     */       
/* 129 */       float wp = (Winds.this.random.nextFloat() + Winds.this.random.nextFloat()) * Winds.this.random.nextFloat() * Winds.this.random.nextFloat() * Winds.this.random.nextFloat();
/* 130 */       this.xwA += Winds.this.xwAt * wp;
/* 131 */       this.ywA += Winds.this.ywAt * wp;
/*     */       
/* 133 */       float p = Winds.this.random.nextFloat() + Winds.this.random.nextFloat();
/* 134 */       Winds.this.xwAt = (Weather.getInstance()).xWind * p;
/* 135 */       Winds.this.ywAt = (Weather.getInstance()).yWind * p;
/*     */     }
/*     */ 
/*     */     
/*     */     private void tick() {
/* 140 */       this.xwA += this.xwAa;
/* 141 */       this.xwAa = 0.0F;
/* 142 */       this.ywA += this.ywAa;
/* 143 */       this.ywAa = 0.0F;
/*     */       
/* 145 */       this.xwA -= this.xw * 0.1F;
/* 146 */       this.ywA -= this.yw * 0.1F;
/*     */       
/* 148 */       this.xw *= 0.8F;
/* 149 */       this.yw *= 0.8F;
/* 150 */       this.xwA *= 0.9F;
/* 151 */       this.ywA *= 0.9F;
/*     */ 
/*     */       
/* 154 */       this.xw += this.xwA;
/* 155 */       this.yw += this.ywA;
/*     */       
/* 157 */       this.xInternal.setValue(this.xw);
/* 158 */       this.yInternal.setValue(this.yw);
/*     */     }
/*     */ 
/*     */     
/*     */     private void tick(float a) {
/* 163 */       this.x.setValue(this.xInternal.getValue(a));
/* 164 */       this.y.setValue(this.yInternal.getValue(a));
/*     */       
/* 166 */       this.tp += this.tpa;
/* 167 */       this.tp = (float)(this.tp * 0.999D);
/* 168 */       this.tpa = (float)(this.tpa * 0.999D);
/* 169 */       this.tpa = (float)(this.tpa - this.tp * 0.002D);
/* 170 */       this.tpa = (float)(this.tpa + Math.sqrt((this.xwA * this.xwA + this.ywA * this.ywA)) * 0.009999999776482582D);
/* 171 */       this.treePow.setValue(this.tp);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public float getTreePow(float a) {
/* 179 */       return this.treePow.getValue(a);
/*     */     }
/*     */     
/*     */     private WindNode() {}
/*     */   }
/*     */   
/*     */   Winds() {
/* 186 */     for (int x = 0; x < 16; x++) {
/*     */       
/* 188 */       for (int y = 0; y < 16; y++)
/*     */       {
/* 190 */         this.nodes[x][y] = new WindNode();
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   void tick() {
/* 198 */     this.tick++;
/* 199 */     if (this.tick == 3) {
/*     */       
/* 201 */       this.xwAt = (Weather.getInstance()).xWind;
/* 202 */       this.ywAt = (Weather.getInstance()).yWind;
/*     */       
/* 204 */       this.ambientWindPower = (float)Math.sqrt((this.xwAt * this.xwAt + this.ywAt * this.ywAt)) * 0.2F;
/*     */       int i;
/* 206 */       for (i = 0; i < 16; i++) {
/*     */         
/* 208 */         for (int y = 0; y < 16; y++)
/*     */         {
/* 210 */           this.nodes[i][y].spread(i, y);
/*     */         }
/*     */       } 
/*     */       
/* 214 */       for (i = 0; i < 16; i++) {
/*     */         
/* 216 */         for (int y = 0; y < 16; y++) {
/*     */           
/* 218 */           this.nodes[i][y].randomWind();
/* 219 */           this.nodes[i][y].tick();
/*     */         } 
/*     */       } 
/* 222 */       this.tick = 0;
/*     */     } 
/*     */     
/* 225 */     for (int x = 0; x < 16; x++) {
/*     */       
/* 227 */       for (int y = 0; y < 16; y++)
/*     */       {
/* 229 */         this.nodes[x][y].tick(this.tick / 3.0F);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public WindNode getNode(int x, int y) {
/* 236 */     return this.nodes[x & 0xF][y & 0xF];
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\terrain\weather\Winds.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */