/*     */ package com.wurmonline.client.renderer.cell;
/*     */ 
/*     */ import com.wurmonline.client.renderer.Color;
/*     */ import com.wurmonline.client.renderer.ItemColorsXml;
/*     */ import com.wurmonline.client.renderer.Matrix;
/*     */ import com.wurmonline.client.renderer.ModelRenderMode;
/*     */ import com.wurmonline.client.renderer.SubPickableUnit;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.backend.RenderState;
/*     */ import com.wurmonline.client.renderer.model.AnimationData;
/*     */ import com.wurmonline.client.renderer.model.ModelResourceLoader;
/*     */ import com.wurmonline.client.renderer.model.ModelResourceWrapper;
/*     */ import com.wurmonline.client.renderer.model.collada.AbstractColladaModelData;
/*     */ import com.wurmonline.client.renderer.model.collada.ColladaModelData;
/*     */ import com.wurmonline.client.renderer.model.collada.importer.ColladaOffset;
/*     */ import com.wurmonline.client.renderer.model.collada.math.Matrix3f;
/*     */ import com.wurmonline.client.renderer.model.collada.math.Matrix4f;
/*     */ import com.wurmonline.client.renderer.model.collada.math.Quaternion;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ import com.wurmonline.client.util.SecureStrings;
/*     */ import com.wurmonline.math.Transform;
/*     */ import com.wurmonline.math.Vector;
/*     */ import com.wurmonline.math.Vector3f;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class AttachedCellRenderable
/*     */   extends StaticModelRenderable
/*     */ {
/*     */   private ModelResourceWrapper parentModel;
/*     */   private Matrix parentMatrix;
/*  32 */   private Color color = null;
/*  33 */   private Color secondaryColor = null;
/*  34 */   private Color materialColor = null;
/*     */   
/*  36 */   private final Transform nullTransform = new Transform();
/*  37 */   private final Matrix nullMatrix = new Matrix();
/*  38 */   private final Matrix tempMatrix = new Matrix();
/*  39 */   private final Matrix finalMatrix = new Matrix();
/*     */   
/*  41 */   private final Quaternion rotationQuaternion = new Quaternion();
/*  42 */   private Matrix4f transform = new Matrix4f();
/*  43 */   private final Matrix3f rotationMatrix = new Matrix3f();
/*  44 */   private final Vector3f axisOffset = new Vector3f();
/*     */   
/*     */   private final boolean isMale;
/*     */   
/*  48 */   private Vector3f axis = new Vector3f();
/*     */   
/*     */   private String itemName;
/*     */   
/*  52 */   private String nullName = new String();
/*     */   
/*  54 */   private int rarity = 0;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public AttachedCellRenderable(String modelName, ModelResourceWrapper parentModel, int rarity, boolean isMale, String itemName, float red, float green, float blue, float secondaryRed, float secondaryGreen, float secondaryBlue) {
/*  60 */     super(new SecureStrings(modelName), 0.0F, 0.0F, 0.0F, 0.0F, 0, 0.0F);
/*  61 */     this.parentModel = parentModel;
/*  62 */     this.rarity = rarity;
/*  63 */     this.isMale = isMale;
/*  64 */     this.itemName = itemName;
/*  65 */     this.color = new Color(red, green, blue);
/*  66 */     this.secondaryColor = new Color(secondaryRed, secondaryGreen, secondaryBlue);
/*  67 */     this.materialColor = ItemColorsXml.findItemColor(modelName);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setNullName(String nullName) {
/*  72 */     this.nullName = nullName;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setParentMatrix(Matrix parentMatrix) {
/*  77 */     this.parentMatrix = parentMatrix;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setParentModel(ModelResourceWrapper parentModel) {
/*  82 */     this.parentModel = parentModel;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getItemName() {
/*  87 */     return this.itemName;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void prepareRender() {
/*  93 */     if (this.model == ModelResourceLoader.getBrokenModel() || !this.model.isLoaded() || this.parentMatrix == null) {
/*     */       return;
/*     */     }
/*  96 */     super.prepareRender();
/*     */ 
/*     */     
/*  99 */     Vector pos = this.parentModel.getModelData().getNullOffset(this.nullName, new Vector());
/* 100 */     this.transform = ((ColladaModelData)this.parentModel.getModelData()).getNullTransformation(this.nullName, this.transform);
/* 101 */     this.transform.toRotationMatrix(this.rotationMatrix);
/* 102 */     this.rotationQuaternion.fromRotationMatrix(this.rotationMatrix);
/*     */     
/* 104 */     float angle = (float)Math.toDegrees(this.rotationQuaternion.toAngleAxis(this.axis));
/*     */ 
/*     */     
/* 107 */     this.transform = ((ColladaModelData)this.parentModel.getModelData()).getNullOriginalTransformation(this.nullName, this.transform);
/* 108 */     this.transform.toRotationMatrix(this.rotationMatrix);
/* 109 */     this.rotationQuaternion.fromRotationMatrix(this.rotationMatrix);
/* 110 */     float angleOffset = (float)Math.toDegrees(this.rotationQuaternion.toAngleAxis(this.axisOffset));
/*     */     
/* 112 */     if (this.model.isLoaded()) {
/*     */       
/* 114 */       this.nullTransform.translation.set(pos.vector[0], pos.vector[1], pos.vector[2]);
/* 115 */       this.nullTransform.rotation.fromAxisAngle(this.axis, (float)Math.toRadians(angle));
/* 116 */       this.nullMatrix.fromTransform(this.nullTransform);
/* 117 */       Matrix.mult(this.parentMatrix, this.nullMatrix, this.tempMatrix);
/*     */       
/* 119 */       this.nullTransform.translation.set(0.0F, 0.0F, 0.0F);
/* 120 */       this.nullTransform.rotation.fromAxisAngle(this.axisOffset, (float)Math.toRadians(-angleOffset));
/* 121 */       this.nullMatrix.fromTransform(this.nullTransform);
/* 122 */       Matrix.mult(this.tempMatrix, this.nullMatrix, this.finalMatrix);
/*     */ 
/*     */       
/* 125 */       if (this.model.getModelData() instanceof AbstractColladaModelData) {
/*     */ 
/*     */         
/* 128 */         ColladaOffset offset = (ColladaOffset)((AbstractColladaModelData)this.model.getModelData()).getModel().getModelsOffsetToNullList().get(this.nullName);
/*     */         
/* 130 */         if (offset != null) {
/*     */           
/* 132 */           this.nullTransform.translation.set((offset.getPositionOffset()).x, (offset.getPositionOffset()).y, (offset.getPositionOffset()).z);
/* 133 */           this.nullTransform.rotation.fromAxisAngle(offset.getAxisOffset(), (float)Math.toRadians(offset.getAngleOffset()));
/* 134 */           this.nullMatrix.fromTransformAndScale(this.nullTransform, offset.getScale(this.isMale));
/* 135 */           Matrix.mult(this.finalMatrix, this.nullMatrix, this.tempMatrix);
/* 136 */           this.finalMatrix.set(this.tempMatrix);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void render(Queue queue, ModelRenderMode mode, RenderState state, Color overrideColor) {
/* 144 */     if (this.model != ModelResourceLoader.getBrokenModel() && this.model.isLoaded())
/*     */     {
/* 146 */       this.model.render(queue, this.finalMatrix, (overrideColor == null) ? this.color : overrideColor, null, this.secondaryColor, this.materialColor, state, mode, 
/* 147 */           getRarity(), 0.0F, this.currentLod);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public Matrix getModelMatrix() {
/* 153 */     return this.finalMatrix;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected int getRarity() {
/* 159 */     return this.rarity;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean targetMatches(int targetMask) {
/* 165 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public List<SubPickableUnit> getSubPickableUnitList() {
/* 171 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Texture getIconTexture() {
/* 177 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public short getIconId() {
/* 183 */     return 0;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void preparePick() {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getHoverName() {
/* 195 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public AnimationData getAnimation(String name) {
/* 201 */     return null;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\cell\AttachedCellRenderable.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */