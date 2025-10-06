/*     */ package com.wurmonline.client.renderer.effects;
/*     */ 
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.client.renderer.Color;
/*     */ import com.wurmonline.client.renderer.cell.CellRenderable;
/*     */ import com.wurmonline.client.renderer.cell.ProjectileCellRenderable;
/*     */ import com.wurmonline.client.renderer.light.LightSource;
/*     */ import com.wurmonline.client.renderer.particles.Gas;
/*     */ import com.wurmonline.client.renderer.particles.Particle;
/*     */ import com.wurmonline.client.util.SecureStrings;
/*     */ import java.util.Random;
/*     */ import javax.vecmath.Vector3f;
/*     */ import org.lwjgl.util.vector.Vector4f;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ShardOfIce
/*     */   extends Effect
/*     */   implements LightSource
/*     */ {
/*     */   private final CellRenderable target;
/*     */   private final ProjectileCellRenderable model;
/*     */   private float rotation;
/*     */   private final float speed;
/*     */   private final Vector3f velocity;
/*     */   private Vector3f oldTargetPosition;
/*     */   private boolean remove;
/*     */   private static final float lightSize = 5.0F;
/*     */   private final Random random;
/*  33 */   private Color lightColor = new Color(0.3F, 0.3F, 1.0F, 1.0F);
/*  34 */   private Vector4f lightPosition = new Vector4f(0.0F, 0.0F, 0.0F, 1.0F);
/*     */ 
/*     */   
/*     */   private boolean once = true;
/*     */ 
/*     */   
/*     */   public ShardOfIce(World world, SecureStrings modelName, float x, float h, float y, float rot, CellRenderable target, int layer) {
/*  41 */     super(world);
/*  42 */     this.target = target;
/*     */     
/*  44 */     this.model = new ProjectileCellRenderable("Shard Of Ice", modelName, x, h, y, -rot + 180.0F, layer);
/*  45 */     this.model.initialize();
/*  46 */     this.rotation = -rot + 180.0F;
/*  47 */     this.model.setYawRotation(this.rotation);
/*     */     
/*  49 */     Vector3f direction = new Vector3f(0.0F, 0.0F, 0.0F);
/*  50 */     direction.x = target.getXPos() - x;
/*  51 */     direction.y = target.getYPos() - y;
/*  52 */     direction.z = target.getHPos() - h;
/*  53 */     direction.normalize();
/*     */     
/*  55 */     this.lightPosition.x = x + direction.x * 0.7F;
/*  56 */     this.lightPosition.y = y + direction.y * 0.7F;
/*  57 */     this.lightPosition.z = h;
/*     */     
/*  59 */     this.speed = 1.0F;
/*  60 */     this.velocity = new Vector3f(0.0F, 0.0F, 0.0F);
/*  61 */     this.oldTargetPosition = new Vector3f(target.getXPos(), target.getYPos(), target.getHPos());
/*  62 */     this.remove = false;
/*  63 */     this.random = new Random();
/*     */     
/*  65 */     this.model.setPitchRotation(-calculatePitchRotation(h));
/*  66 */     world.getCellRenderer().addRenderable((CellRenderable)this.model);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean gameTick() {
/*  72 */     if (this.once) {
/*     */       
/*  74 */       this.once = false;
/*     */       
/*  76 */       for (int i = 0; i < 3; i++) {
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*  81 */         Gas snowGasTail = new Gas(getWorld(), this.lightPosition.x, this.lightPosition.y, this.lightPosition.z + 1.0F, 1, new Random(), 1, 0.3F, 0.3F, 1.0F, this.random.nextFloat() * 2.0F - 1.0F, this.random.nextFloat() * 2.0F - 1.0F, this.random.nextFloat() * 2.0F - 1.0F, 0.3F, 1.0F);
/*     */         
/*  83 */         getWorld().getWorldRenderer().addParticle((Particle)snowGasTail);
/*     */       } 
/*     */     } 
/*     */     
/*  87 */     if (this.target != null) {
/*     */       
/*  89 */       Vector3f force = new Vector3f(0.0F, 0.0F, 0.0F);
/*     */       
/*  91 */       Vector3f currentTarget = new Vector3f(this.target.getXPos(), this.target.getYPos(), this.target.getHPos());
/*  92 */       Vector3f projectilePosition = new Vector3f(this.lightPosition.x, this.lightPosition.y, this.lightPosition.z);
/*     */       
/*  94 */       Vector3f targetToProjectilePositionLenght = new Vector3f(0.0F, 0.0F, 0.0F);
/*  95 */       currentTarget.x -= projectilePosition.x;
/*  96 */       currentTarget.y -= projectilePosition.y;
/*  97 */       currentTarget.z -= projectilePosition.z;
/*     */       
/*  99 */       float targetPositionLenght = targetToProjectilePositionLenght.length();
/*     */       
/* 101 */       if (targetPositionLenght > 1.0F) {
/*     */         
/* 103 */         Vector3f desired = new Vector3f(0.0F, 0.0F, 0.0F);
/* 104 */         desired.x = targetToProjectilePositionLenght.x / targetPositionLenght * this.speed;
/* 105 */         desired.y = targetToProjectilePositionLenght.y / targetPositionLenght * this.speed;
/* 106 */         desired.z = targetToProjectilePositionLenght.z / targetPositionLenght * this.speed;
/*     */         
/* 108 */         desired.x -= this.velocity.x;
/* 109 */         desired.y -= this.velocity.y;
/* 110 */         desired.z -= this.velocity.z;
/*     */         
/* 112 */         this.velocity.x += force.x;
/* 113 */         this.velocity.y += force.y;
/* 114 */         this.velocity.z += force.z;
/*     */         
/* 116 */         this.lightPosition.x += this.velocity.x;
/* 117 */         this.lightPosition.y += this.velocity.y;
/* 118 */         this.lightPosition.z += this.velocity.z;
/*     */       }
/*     */       else {
/*     */         
/* 122 */         this.remove = true;
/*     */         
/* 124 */         for (int i = 0; i < 5; i++) {
/*     */ 
/*     */ 
/*     */           
/* 128 */           Gas snowGas = new Gas(getWorld(), this.lightPosition.x, this.lightPosition.y, this.lightPosition.z + 1.0F, 1, new Random(), 1, 0.3F, 0.3F, 1.0F, this.random.nextFloat(), this.random.nextFloat(), this.random.nextFloat(), 1.0F, 1.0F);
/*     */           
/* 130 */           getWorld().getWorldRenderer().addParticle((Particle)snowGas);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 135 */     this.rotation = calculateRotation();
/* 136 */     this.model.setYawRotation(this.rotation);
/* 137 */     this.model.setPitchRotation(-calculatePitchRotation(this.lightPosition.z));
/* 138 */     this.model.setPosition(this.lightPosition.x, this.lightPosition.y, this.lightPosition.z + 1.0F);
/*     */ 
/*     */     
/* 141 */     this.oldTargetPosition = new Vector3f(this.target.getXPos(), this.target.getYPos(), this.target.getHPos());
/*     */     
/* 143 */     if (this.remove) {
/*     */       
/* 145 */       getWorld().getCellRenderer().removeRenderable((CellRenderable)this.model, true);
/* 146 */       return false;
/*     */     } 
/*     */     
/* 149 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   private float calculateRotation() {
/* 154 */     Vector3f A = new Vector3f(this.target.getXPos() - this.lightPosition.x, this.target.getYPos() - this.lightPosition.y, this.target.getHPos() - this.lightPosition.z);
/* 155 */     Vector3f B = new Vector3f(this.oldTargetPosition.x - this.lightPosition.x, this.oldTargetPosition.y - this.lightPosition.y, this.oldTargetPosition.z - this.lightPosition.z);
/*     */     
/* 157 */     A.normalize();
/* 158 */     B.normalize();
/*     */     
/* 160 */     Vector3f axis = new Vector3f();
/* 161 */     axis.cross(A, B);
/*     */     
/* 163 */     float angle = Math.min(A.dot(B), 1.0F);
/* 164 */     angle = (float)Math.acos(angle);
/*     */     
/* 166 */     if (axis.z < 0.0F)
/*     */     {
/* 168 */       angle = -angle;
/*     */     }
/*     */     
/* 171 */     return this.rotation + (float)Math.toDegrees(angle);
/*     */   }
/*     */ 
/*     */   
/*     */   private float calculatePitchRotation(float currentPositionH) {
/* 176 */     Vector3f A = new Vector3f(this.oldTargetPosition.x - this.lightPosition.x, this.oldTargetPosition.y - this.lightPosition.y, currentPositionH - this.lightPosition.z);
/* 177 */     Vector3f B = new Vector3f(this.oldTargetPosition.x - this.lightPosition.x, this.oldTargetPosition.y - this.lightPosition.y, this.oldTargetPosition.z - this.lightPosition.z);
/*     */     
/* 179 */     A.normalize();
/* 180 */     B.normalize();
/*     */     
/* 182 */     Vector3f axis = new Vector3f();
/* 183 */     axis.cross(A, B);
/*     */     
/* 185 */     float angle = Math.min(A.dot(B), 1.0F);
/* 186 */     angle = (float)Math.acos(angle);
/* 187 */     angle = (float)Math.toDegrees(angle);
/*     */     
/* 189 */     if (this.oldTargetPosition.z < this.lightPosition.z)
/*     */     {
/* 191 */       angle = -angle;
/*     */     }
/*     */     
/* 194 */     return angle;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Color getLightColor(float alpha) {
/* 200 */     return this.lightColor;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Vector4f getLightPosition(float alpha) {
/* 206 */     return this.lightPosition;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public float getLightSize(float alpha) {
/* 212 */     return 5.0F;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isAlive() {
/* 218 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getLightModifier(float alpha) {
/* 224 */     return 0;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\effects\ShardOfIce.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */