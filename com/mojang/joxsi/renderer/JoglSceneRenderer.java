/*     */ package com.mojang.joxsi.renderer;
/*     */ 
/*     */ import com.mojang.joxsi.Envelope;
/*     */ import com.mojang.joxsi.Material;
/*     */ import com.mojang.joxsi.Model;
/*     */ import com.mojang.joxsi.Scene;
/*     */ import com.mojang.joxsi.TriangleList;
/*     */ import com.mojang.joxsi.loader.SI_Transform;
/*     */ import javax.media.opengl.GL;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class JoglSceneRenderer
/*     */ {
/*     */   private EnvelopeBuilder envelopeBuilder;
/*     */   private TextureLoader textureLoader;
/*     */   private GL gl;
/*     */   
/*     */   public JoglSceneRenderer(GL gl, TextureLoader textureloader) {
/*  21 */     this.gl = gl;
/*  22 */     this.textureLoader = textureloader;
/*  23 */     this.envelopeBuilder = new EnvelopeBuilder();
/*     */   }
/*     */   
/*     */   private void renderModel(Model model) {
/*  27 */     if (model.animated != null) {
/*  28 */       this.gl.glPushMatrix();
/*  29 */       applyTransform(model.animated);
/*     */     } 
/*  31 */     this.gl.glEnable(32826); int i;
/*  32 */     for (i = 0; i < model.meshes.length; i++) {
/*  33 */       for (int i_0_ = 0; i_0_ < (model.meshes[i]).triangleLists.length; 
/*  34 */         i_0_++)
/*  35 */         renderTriangleList((model.meshes[i]).triangleLists[i_0_]); 
/*     */     } 
/*  37 */     for (i = 0; i < model.models.length; i++)
/*  38 */       renderModel(model.models[i]); 
/*  39 */     if (model.animated != null)
/*  40 */       this.gl.glPopMatrix(); 
/*     */   }
/*     */   
/*     */   private void setupMaterial(Material material) {
/*  44 */     if (material.imageName != null) {
/*     */       try {
/*  46 */         int i = this.textureLoader.loadTexture(material.imageName);
/*  47 */         this.gl.glEnable(3553);
/*  48 */         this.gl.glBindTexture(3553, i);
/*  49 */       } catch (Exception exception) {
/*  50 */         exception.printStackTrace();
/*  51 */         material.imageName = null;
/*     */       } 
/*     */     } else {
/*  54 */       this.gl.glDisable(3553);
/*     */     } 
/*     */   }
/*     */   private void renderTriangleList(TriangleList trianglelist) {
/*  58 */     if (trianglelist.vertices != 0) {
/*  59 */       setupMaterial(
/*  60 */           trianglelist.scene.getMaterial(trianglelist.material));
/*  61 */       this.envelopeBuilder.buildBuffers(trianglelist);
/*  62 */       this.gl.glEnableClientState(32884);
/*  63 */       this.gl.glVertexPointer(3, 5126, 0, 
/*  64 */           this.envelopeBuilder.vertexBuffer2.position(0));
/*  65 */       if (trianglelist.hasNormals) {
/*  66 */         this.gl.glEnableClientState(32885);
/*  67 */         this.gl.glNormalPointer(5126, 0, 
/*  68 */             this.envelopeBuilder.normalBuffer2.position(0));
/*     */       } 
/*  70 */       if (trianglelist.hasColors) {
/*  71 */         this.gl.glEnableClientState(32886);
/*  72 */         this.gl.glColorPointer(4, 5126, 0, 
/*  73 */             this.envelopeBuilder.colorBuffer2.position(0));
/*     */       }  int i;
/*  75 */       for (i = 0; i < 4; i++) {
/*  76 */         if (trianglelist.hasTexCoords[i]) {
/*  77 */           this.gl.glClientActiveTexture(33984 + i);
/*  78 */           this.gl.glEnableClientState(32888);
/*  79 */           this.gl.glTexCoordPointer(2, 5126, 0, 
/*  80 */               this.envelopeBuilder.texCoordBuffers2[
/*  81 */                 i].position(0));
/*  82 */           this.gl.glEnable(3553);
/*     */         } 
/*  84 */         this.gl.glClientActiveTexture(33984);
/*     */       } 
/*  86 */       this.gl.glDrawArrays(4, 0, trianglelist.vertices);
/*  87 */       this.gl.glDisableClientState(32884);
/*  88 */       if (trianglelist.hasNormals)
/*  89 */         this.gl.glDisableClientState(32885); 
/*  90 */       if (trianglelist.hasColors)
/*  91 */         this.gl.glDisableClientState(32886); 
/*  92 */       for (i = 0; i < 4; i++) {
/*  93 */         if (trianglelist.hasTexCoords[i]) {
/*  94 */           this.gl.glClientActiveTexture(33984 + i);
/*  95 */           this.gl.glDisableClientState(32888);
/*  96 */           this.gl.glDisable(3553);
/*     */         } 
/*  98 */         this.gl.glClientActiveTexture(33984);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private void updateDeformerMatrix(Envelope envelope) {
/* 104 */     this.gl.glLoadIdentity();
/* 105 */     applyInverseTransform(envelope.envelopeModel.animated);
/* 106 */     recursivelyTransformTo(envelope.deformerModel);
/* 107 */     applyInverseTransform(envelope.deformerModel.basepose);
/* 108 */     applyTransform(envelope.envelopeModel.animated);
/* 109 */     this.gl.glGetFloatv(2982, envelope.deformationMatrix, 0);
/*     */   }
/*     */   
/*     */   private void recursivelyTransformTo(Model model) {
/* 113 */     if (model.parent != null)
/* 114 */       recursivelyTransformTo(model.parent); 
/* 115 */     applyTransform(model.animated);
/*     */   }
/*     */   
/*     */   public void applyTransform(SI_Transform si_transform) {
/* 119 */     this.gl.glTranslatef(si_transform.transX, si_transform.transY, 
/* 120 */         si_transform.transZ);
/* 121 */     this.gl.glRotatef(si_transform.rotZ, 0.0F, 0.0F, 1.0F);
/* 122 */     this.gl.glRotatef(si_transform.rotY, 0.0F, 1.0F, 0.0F);
/* 123 */     this.gl.glRotatef(si_transform.rotX, 1.0F, 0.0F, 0.0F);
/* 124 */     this.gl.glScalef(si_transform.scalX, si_transform.scalY, 
/* 125 */         si_transform.scalZ);
/*     */   }
/*     */   
/*     */   private void applyInverseTransform(SI_Transform si_transform) {
/* 129 */     this.gl.glScalef(1.0F / si_transform.scalX, 1.0F / si_transform.scalY, 
/* 130 */         1.0F / si_transform.scalZ);
/* 131 */     this.gl.glRotatef(-si_transform.rotX, 1.0F, 0.0F, 0.0F);
/* 132 */     this.gl.glRotatef(-si_transform.rotY, 0.0F, 1.0F, 0.0F);
/* 133 */     this.gl.glRotatef(-si_transform.rotZ, 0.0F, 0.0F, 1.0F);
/* 134 */     this.gl.glTranslatef(-si_transform.transX, -si_transform.transY, 
/* 135 */         -si_transform.transZ);
/*     */   }
/*     */   
/*     */   public void render(Scene scene) {
/* 139 */     if (scene.envelopes != null) {
/* 140 */       this.gl.glPushMatrix();
/* 141 */       for (int j = 0; j < scene.envelopes.length; j++)
/* 142 */         updateDeformerMatrix(scene.envelopes[j]); 
/* 143 */       this.gl.glPopMatrix();
/*     */     } 
/* 145 */     for (int i = 0; i < scene.models.length; i++)
/* 146 */       renderModel(scene.models[i]); 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\mojang\joxsi\renderer\JoglSceneRenderer.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */