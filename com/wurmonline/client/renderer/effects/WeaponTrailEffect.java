/*     */ package com.wurmonline.client.renderer.effects;
/*     */ 
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.client.renderer.Matrix;
/*     */ import com.wurmonline.client.renderer.backend.Primitive;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.backend.RenderState;
/*     */ import com.wurmonline.client.renderer.backend.VertexBuffer;
/*     */ import com.wurmonline.client.renderer.cell.CellRenderable;
/*     */ import com.wurmonline.client.renderer.model.collada.ColladaModelData;
/*     */ import com.wurmonline.client.resources.textures.ResourceTexture;
/*     */ import com.wurmonline.client.resources.textures.ResourceTextureLoader;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ import com.wurmonline.math.Vector;
/*     */ import java.nio.FloatBuffer;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class WeaponTrailEffect
/*     */   extends Effect {
/*  21 */   List<Float> vertexBufferList = new ArrayList<>();
/*     */   
/*  23 */   float time = 0.0F;
/*  24 */   float changeTime = 1.0F;
/*  25 */   float resetcounter = 0.0F;
/*  26 */   float resetTime = 50.0F;
/*     */   
/*     */   final CellRenderable cellRenderable;
/*  29 */   ColladaModelData modelData = null;
/*     */   
/*  31 */   float test = 0.0F;
/*     */ 
/*     */   
/*     */   final boolean followJoint;
/*     */ 
/*     */   
/*     */   private ResourceTexture texture;
/*     */ 
/*     */   
/*     */   private final VertexBuffer vbo;
/*     */   
/*     */   private final Matrix modelMatrix;
/*     */ 
/*     */   
/*     */   public WeaponTrailEffect(World world, CellRenderable cellRenderable, boolean followJoint) {
/*  46 */     super(world);
/*  47 */     this.cellRenderable = cellRenderable;
/*  48 */     this.followJoint = followJoint;
/*  49 */     this.vbo = VertexBuffer.create(VertexBuffer.Usage.EFFECT, 64, true, false, false, false, false, 2, 0, true, false);
/*  50 */     this.modelMatrix = followJoint ? Matrix.createIdentity() : null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void delete() {
/*  56 */     this.vbo.delete();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean gameTick() {
/*  62 */     if (this.followJoint)
/*     */     {
/*  64 */       return updateFollowJoint();
/*     */     }
/*     */     
/*  67 */     update();
/*     */     
/*  69 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   private void update() {
/*  74 */     this.time++;
/*     */     
/*  76 */     if (this.time > this.changeTime) {
/*     */       
/*  78 */       this.time = 0.0F;
/*  79 */       this.resetcounter++;
/*     */       
/*  81 */       this.vertexBufferList.add(Float.valueOf(this.cellRenderable.getXPos()));
/*  82 */       this.vertexBufferList.add(Float.valueOf(this.cellRenderable.getHPos()));
/*  83 */       this.vertexBufferList.add(Float.valueOf(this.cellRenderable.getYPos()));
/*     */       
/*  85 */       this.vertexBufferList.add(Float.valueOf(this.cellRenderable.getXPos()));
/*  86 */       this.vertexBufferList.add(Float.valueOf(this.cellRenderable.getHPos() + 0.1F));
/*  87 */       this.vertexBufferList.add(Float.valueOf(this.cellRenderable.getYPos()));
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private boolean updateFollowJoint() {
/*  93 */     if (this.cellRenderable.getModelWrapper() != null)
/*     */     {
/*  95 */       if (this.cellRenderable.getModelWrapper().isLoaded())
/*     */       {
/*  97 */         if (this.cellRenderable.getModelWrapper().isCollada()) {
/*     */           
/*  99 */           this.modelData = (ColladaModelData)this.cellRenderable.getModelWrapper().getModelData();
/*     */         
/*     */         }
/*     */         else {
/*     */           
/* 104 */           return false;
/*     */         } 
/*     */       }
/*     */     }
/*     */     
/* 109 */     this.changeTime = 1.0F;
/* 110 */     this.resetTime = 10.0F;
/*     */     
/* 112 */     if (this.modelData != null) {
/*     */       
/* 114 */       this.time++;
/*     */       
/* 116 */       if (this.resetcounter > this.resetTime) {
/*     */         
/* 118 */         if (this.resetcounter > 10.0F) {
/*     */ 
/*     */           
/* 121 */           int lenght = this.vertexBufferList.size();
/* 122 */           for (int i = 0; i < 6; i++) {
/*     */             
/* 124 */             if (lenght > 0)
/*     */             {
/* 126 */               if (i < lenght)
/*     */               {
/* 128 */                 this.vertexBufferList.remove(0);
/*     */               }
/*     */             }
/*     */             else
/*     */             {
/* 133 */               this.resetcounter = 0.0F;
/*     */               
/* 135 */               return false;
/*     */             }
/*     */           
/*     */           } 
/*     */         } 
/* 140 */       } else if (this.time > this.changeTime) {
/*     */         
/* 142 */         this.time = 0.0F;
/* 143 */         this.resetcounter++;
/*     */         
/* 145 */         Vector result = new Vector();
/* 146 */         this.modelData.getNullOffset("NullRightHand", result);
/* 147 */         float x = result.vector[0];
/* 148 */         float y = result.vector[1];
/* 149 */         float z = result.vector[2];
/*     */         
/* 151 */         this.vertexBufferList.add(Float.valueOf(x));
/* 152 */         this.vertexBufferList.add(Float.valueOf(y));
/* 153 */         this.vertexBufferList.add(Float.valueOf(z));
/*     */         
/* 155 */         this.modelData.getNullOffset("RightForeArm", result);
/* 156 */         float x1 = result.vector[0];
/* 157 */         float y1 = result.vector[1];
/* 158 */         float z1 = result.vector[2];
/*     */         
/* 160 */         this.vertexBufferList.add(Float.valueOf(x1));
/* 161 */         this.vertexBufferList.add(Float.valueOf(y1));
/* 162 */         this.vertexBufferList.add(Float.valueOf(z1));
/*     */       } 
/*     */     } 
/*     */     
/* 166 */     this.modelMatrix.fromTranslationRotation(this.cellRenderable
/* 167 */         .getXPos(), this.cellRenderable.getHPos(), this.cellRenderable.getYPos(), 0.0F, 
/* 168 */         (float)Math.toRadians(this.cellRenderable.getRot()), 0.0F);
/*     */ 
/*     */     
/* 171 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void render(Queue queue, float alpha) {
/* 177 */     int numVertex = this.vertexBufferList.size() / 3;
/* 178 */     if (this.vbo.getNumVertex() < numVertex)
/* 179 */       this.vbo.resize(numVertex + 16); 
/* 180 */     FloatBuffer vertex = this.vbo.lock();
/* 181 */     for (int i = 0; i < this.vertexBufferList.size(); i++) {
/*     */       
/* 183 */       float t = i / this.vertexBufferList.size();
/*     */       
/* 185 */       float x = ((Float)this.vertexBufferList.get(i)).floatValue();
/* 186 */       float y = ((Float)this.vertexBufferList.get(++i)).floatValue();
/* 187 */       float z = ((Float)this.vertexBufferList.get(++i)).floatValue();
/*     */       
/* 189 */       vertex.put(x); vertex.put(y); vertex.put(z);
/* 190 */       vertex.put(t); vertex.put(0.0F);
/*     */       
/* 192 */       x = ((Float)this.vertexBufferList.get(++i)).floatValue();
/* 193 */       y = ((Float)this.vertexBufferList.get(++i)).floatValue();
/* 194 */       z = ((Float)this.vertexBufferList.get(++i)).floatValue();
/*     */       
/* 196 */       vertex.put(x); vertex.put(y); vertex.put(z);
/* 197 */       vertex.put(t); vertex.put(1.0F);
/*     */     } 
/* 199 */     this.vbo.unlock();
/*     */     
/* 201 */     Primitive p = queue.reservePrimitive();
/* 202 */     p.copyStateFrom(RenderState.RENDERSTATE_ALPHABLEND);
/* 203 */     p.blendmode = Primitive.BlendMode.ALPHAADD;
/* 204 */     p.texture[0] = (Texture)ResourceTextureLoader.getNowrapMipmapNearestTexture("swing");
/* 205 */     p.type = Primitive.Type.QUADSTRIP;
/* 206 */     p.num = (numVertex - 2) / 2;
/* 207 */     p.twosided = true;
/* 208 */     p.vertex = this.vbo;
/* 209 */     p.index = null;
/* 210 */     queue.queue(p, this.modelMatrix);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\effects\WeaponTrailEffect.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */