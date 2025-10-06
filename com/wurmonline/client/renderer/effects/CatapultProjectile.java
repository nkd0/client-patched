/*     */ package com.wurmonline.client.renderer.effects;
/*     */ 
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.client.renderer.cell.CellRenderable;
/*     */ import com.wurmonline.client.renderer.cell.ProjectileCellRenderable;
/*     */ import com.wurmonline.client.util.SecureStrings;
/*     */ import com.wurmonline.math.Vector;
/*     */ import com.wurmonline.math.Vector3f;
/*     */ import javax.vecmath.Vector2f;
/*     */ import javax.vecmath.Vector3f;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class CatapultProjectile
/*     */   extends Effect
/*     */ {
/*     */   private final ProjectileCellRenderable model;
/*     */   private final float gravity = 0.04F;
/*     */   private final float speedPerGameTick;
/*     */   private final Vector3f targetPosition;
/*     */   private final Vector3f startPosition;
/*     */   private final Vector3f velocity;
/*     */   private final Vector3f position;
/*     */   private float oldPositionY;
/*     */   private final float realTotalTimeInAir;
/*     */   private float timer;
/*     */   private float rotation;
/*     */   private float pitchRotation;
/*     */   private final boolean addSpinRotation;
/*     */   
/*     */   public CatapultProjectile(World world, SecureStrings modelName, Vector3f startingPosition, Vector3f startingVelocity, Vector3f endingPosition, float rotation, int layer) {
/*  37 */     super(world); this.gravity = 0.04F; this.timer = 0.0F; this.rotation = 0.0F;
/*     */     this.pitchRotation = 0.0F;
/*  39 */     this.world = world;
/*  40 */     this.velocity = startingVelocity;
/*  41 */     this.startPosition = startingPosition;
/*  42 */     this.targetPosition = endingPosition;
/*  43 */     this.position = new Vector3f(startingPosition);
/*  44 */     this.rotation = rotation;
/*     */     
/*  46 */     this.speedPerGameTick = -1.0F;
/*  47 */     this.realTotalTimeInAir = -1.0F;
/*  48 */     this.addSpinRotation = false;
/*     */     
/*  50 */     this.model = new ProjectileCellRenderable("catapult projectile", modelName, this.position.x, this.position.y, this.position.z, -rotation + 180.0F, layer);
/*  51 */     this.model.setRollRotation((float)(Math.random() * 360.0D));
/*  52 */     world.getCellRenderer().addRenderable((CellRenderable)this.model);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public CatapultProjectile(World world, SecureStrings modelName, float startX, float startY, float startH, float endX, float endY, float endH, float totalTimeInAir, float realTotalTimeInAir, float rotation, int layer, boolean addSpinRotation, CellRenderable source) {
/*  59 */     super(world); Vector3f offset; this.gravity = 0.04F; this.timer = 0.0F; this.rotation = 0.0F; this.pitchRotation = 0.0F;
/*  60 */     this.rotation = rotation;
/*     */ 
/*     */     
/*  63 */     if (source != null) {
/*     */       
/*  65 */       Vector offsetNonRotated = getOffset(source);
/*  66 */       offset = rotate(source.getRot(), new Vector2f(0.0F, 0.0F), new Vector2f(offsetNonRotated.vector[0], offsetNonRotated.vector[2]));
/*  67 */       offset.setZ(offsetNonRotated.vector[1]);
/*     */     }
/*     */     else {
/*     */       
/*  71 */       offset = new Vector3f();
/*     */     } 
/*     */ 
/*     */     
/*  75 */     this
/*     */ 
/*     */       
/*  78 */       .startPosition = new Vector3f(startX + offset.getX(), startH + offset.getZ(), startY + offset.getY());
/*  79 */     this.targetPosition = new Vector3f(endX, endH, endY);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  84 */     this.realTotalTimeInAir = realTotalTimeInAir;
/*  85 */     this.position = new Vector3f(this.startPosition.x, this.startPosition.y, this.startPosition.z);
/*  86 */     this.model = new ProjectileCellRenderable("catapult projectile", modelName, this.position.x, this.position.y, this.position.z, -rotation + 180.0F, layer);
/*  87 */     world.getCellRenderer().addRenderable((CellRenderable)this.model);
/*     */     
/*  89 */     Vector3f vectorToTarget = new Vector3f(this.targetPosition.x - this.startPosition.x, this.targetPosition.y - this.startPosition.y, this.targetPosition.z - this.startPosition.z);
/*     */ 
/*     */ 
/*     */     
/*  93 */     float lenght = vectorToTarget.length();
/*  94 */     float speedPerSecond = lenght / totalTimeInAir;
/*  95 */     this.speedPerGameTick = speedPerSecond / 24.0F;
/*     */ 
/*     */     
/*  98 */     vectorToTarget.normalize();
/*  99 */     this.velocity = new Vector3f();
/* 100 */     this.velocity.y = totalTimeInAir * 24.0F * 0.02F;
/* 101 */     this.velocity.y += vectorToTarget.y * this.speedPerGameTick;
/*     */     
/* 103 */     this.oldPositionY = 0.0F;
/*     */     
/* 105 */     this.addSpinRotation = addSpinRotation;
/*     */   }
/*     */ 
/*     */   
/*     */   private void calculateVelocity(float x, float z, float currentSpeed, Vector3f currentTarget, Vector3f outVelocity) {
/* 110 */     Vector3f force = new Vector3f(0.0F, 0.0F, 0.0F);
/* 111 */     Vector3f desired = new Vector3f(0.0F, 0.0F, 0.0F);
/* 112 */     Vector2f targetToProjectilePositionLenght = new Vector2f(0.0F, 0.0F);
/*     */     
/* 114 */     targetToProjectilePositionLenght.x = currentTarget.x - x;
/* 115 */     targetToProjectilePositionLenght.y = currentTarget.z - z;
/*     */     
/* 117 */     float targetPositionLenght = targetToProjectilePositionLenght.length();
/*     */     
/* 119 */     desired.x = targetToProjectilePositionLenght.x / targetPositionLenght * currentSpeed;
/* 120 */     desired.y = targetToProjectilePositionLenght.y / targetPositionLenght * currentSpeed;
/*     */     
/* 122 */     desired.x -= outVelocity.x;
/* 123 */     desired.y -= outVelocity.z;
/*     */     
/* 125 */     outVelocity.x += force.x;
/* 126 */     outVelocity.y -= 0.04F;
/* 127 */     outVelocity.z += force.y;
/*     */   }
/*     */ 
/*     */   
/*     */   private void calculatePosition(Vector3f velocityToAdd, Vector3f outPosition) {
/* 132 */     outPosition.x += velocityToAdd.x;
/* 133 */     outPosition.y += velocityToAdd.y;
/* 134 */     outPosition.z += velocityToAdd.z;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean gameTick() {
/* 140 */     if (this.speedPerGameTick < 0.0F) {
/*     */       
/* 142 */       this.position.set(this.position.add(this.velocity.mult(0.041666668F)));
/* 143 */       this.velocity.setZ(this.velocity.getZ() + -0.40833333F);
/*     */       
/* 145 */       this.model.setPosition(this.position.x, this.position.y, this.position.z);
/* 146 */       this.model.setPitchRotation(this.model.getPitch() + 0.5F);
/* 147 */       this.model.setRollRotation(this.model.getRoll() - 1.0F);
/* 148 */       if (this.position.distance(this.targetPosition) <= this.velocity.mult(0.0625F).length())
/*     */       {
/* 150 */         this.world.getCellRenderer().removeRenderable((CellRenderable)this.model, true);
/* 151 */         return false;
/*     */       }
/*     */     
/*     */     } else {
/*     */       
/* 156 */       calculateVelocity(this.position.x, this.position.z, this.speedPerGameTick, this.targetPosition, this.velocity);
/* 157 */       calculatePosition(this.velocity, this.position);
/*     */       
/* 159 */       this.model.setPosition(this.position.x, this.position.z, this.position.y);
/*     */       
/* 161 */       if (this.addSpinRotation) {
/*     */         
/* 163 */         this.rotation += 10.0F;
/* 164 */         this.model.setPitchRotation(this.rotation);
/*     */       }
/*     */       else {
/*     */         
/* 168 */         calculatePitchRotation(this.targetPosition);
/* 169 */         calculatePitchRotation();
/*     */       } 
/*     */       
/* 172 */       this.timer += 0.041666668F;
/*     */       
/* 174 */       if (this.timer >= this.realTotalTimeInAir) {
/*     */         
/* 176 */         this.world.getCellRenderer().removeRenderable((CellRenderable)this.model, true);
/* 177 */         return false;
/*     */       } 
/*     */       
/* 180 */       this.oldPositionY = this.position.y;
/*     */     } 
/*     */     
/* 183 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   private float calculatePitchRotation(Vector3f currentTarget) {
/* 188 */     Vector3f A = new Vector3f();
/* 189 */     Vector3f B = new Vector3f();
/*     */     
/* 191 */     A.x = currentTarget.x - this.position.x;
/* 192 */     A.y = currentTarget.y - this.position.z;
/* 193 */     A.z = 0.0F;
/*     */     
/* 195 */     B.x = currentTarget.x - this.position.x;
/* 196 */     B.y = currentTarget.y - this.position.z;
/* 197 */     B.z = currentTarget.z - this.position.y;
/*     */     
/* 199 */     A.normalize();
/* 200 */     B.normalize();
/*     */     
/* 202 */     float angle = Math.min(A.dot(B), 1.0F);
/* 203 */     angle = (float)Math.acos(angle);
/* 204 */     angle = (float)Math.toDegrees(angle);
/*     */     
/* 206 */     if (this.oldPositionY < this.position.y)
/*     */     {
/* 208 */       angle = -angle;
/*     */     }
/*     */     
/* 211 */     return angle;
/*     */   }
/*     */ 
/*     */   
/*     */   private void calculatePitchRotation() {
/* 216 */     float angle = 0.0F;
/*     */     
/* 218 */     angle = (float)Math.atan((this.velocity.y * this.speedPerGameTick));
/* 219 */     angle = (float)Math.toDegrees(angle);
/*     */     
/* 221 */     this.model.setPitchRotation(this.pitchRotation - angle);
/*     */   }
/*     */ 
/*     */   
/*     */   private Vector getOffset(CellRenderable source) {
/* 226 */     if (source != null)
/*     */     {
/* 228 */       if (source.getModelWrapper() != null)
/*     */       {
/* 230 */         if (source.getModelWrapper().isLoaded())
/*     */         {
/* 232 */           if (source.getModelWrapper().getModelData().hasNull("shoot")) {
/*     */             
/* 234 */             Vector pos = source.getModelWrapper().getModelData().getNullOffset("shoot", new Vector());
/*     */             
/* 236 */             if (pos != null)
/*     */             {
/* 238 */               return pos;
/*     */             }
/*     */           } 
/*     */         }
/*     */       }
/*     */     }
/*     */     
/* 245 */     return new Vector();
/*     */   }
/*     */ 
/*     */   
/*     */   private Vector3f rotate(float angle, Vector2f center, Vector2f point) {
/* 250 */     double rads = angle * Math.PI / 180.0D;
/* 251 */     Vector3f nPoint = new Vector3f();
/* 252 */     nPoint.x = (float)(center.x + (point.x - center.x) * Math.cos(rads) + (point.y - center.y) * Math.sin(rads));
/* 253 */     nPoint.y = (float)(center.y - (point.x - center.x) * Math.sin(rads) + (point.y - center.y) * Math.cos(rads));
/* 254 */     return nPoint;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\effects\CatapultProjectile.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */