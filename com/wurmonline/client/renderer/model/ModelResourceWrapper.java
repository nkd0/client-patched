/*     */ package com.wurmonline.client.renderer.model;
/*     */ 
/*     */ import com.wurmonline.client.GameCrashedException;
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.Color;
/*     */ import com.wurmonline.client.renderer.Matrix;
/*     */ import com.wurmonline.client.renderer.ModelRenderMode;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.backend.RenderState;
/*     */ import com.wurmonline.client.renderer.model.collada.ColladaDataLoader;
/*     */ import com.wurmonline.client.renderer.model.collada.importer.TriangleMesh;
/*     */ import com.wurmonline.client.resources.ResourceUrl;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.logging.Level;
/*     */ import java.util.logging.Logger;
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
/*     */ public final class ModelResourceWrapper
/*     */ {
/*  31 */   private static final Logger logger = Logger.getLogger(ModelResourceWrapper.class.getName());
/*     */   
/*     */   private AbstractModelData modelData;
/*     */   
/*     */   private final ResourceUrl resourceUrl;
/*     */   
/*  37 */   private List<ModelLoadListener> loadListeners = new ArrayList<>();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ModelResourceWrapper(ResourceUrl _resourceUrl) {
/*  45 */     this.resourceUrl = _resourceUrl;
/*     */   }
/*     */ 
/*     */   
/*     */   private ModelResourceWrapper(ResourceUrl _resourceUrl, AbstractModelData _model) {
/*  50 */     this.resourceUrl = _resourceUrl;
/*  51 */     this.modelData = _model;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isLoaded() {
/*  62 */     return (this.modelData != null);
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
/*     */   public void render(Queue queue, Matrix model, Color color, Color emissive, Color secondaryColor, Color materialColor, RenderState state, ModelRenderMode mode, int rarity, float time, TriangleMesh.LODLevel currentLodLevel) {
/*  74 */     if (!isLoaded()) {
/*     */       
/*  76 */       GameCrashedException.warn("Unloaded model rendered.");
/*     */       return;
/*     */     } 
/*  79 */     this.modelData.render(queue, model, color, emissive, secondaryColor, materialColor, state, mode, rarity, time, currentLodLevel);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void waitUntilLoaded() {
/*  89 */     long startTime = 0L;
/*  90 */     if (Options.USE_DEV_DEBUG && logger.isLoggable(Level.FINER))
/*     */     {
/*  92 */       startTime = System.nanoTime();
/*     */     }
/*     */     
/*  95 */     while (!isLoaded()) {
/*     */       
/*  97 */       ColladaDataLoader.getInstance().synch(0);
/*     */       
/*  99 */       if (!isLoaded()) {
/*     */         
/*     */         try {
/*     */           
/* 103 */           Thread.sleep(1L);
/*     */         }
/* 105 */         catch (InterruptedException interruptedException) {}
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 110 */     if (Options.USE_DEV_DEBUG && logger.isLoggable(Level.FINER))
/*     */     {
/* 112 */       logger.finer("Using " + Thread.currentThread().getName() + " to wait until model is loaded, resourceName: " + this.resourceUrl + " took " + ((
/* 113 */           System.nanoTime() - startTime) / 1000L) + " usecs");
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
/*     */ 
/*     */ 
/*     */   
/*     */   public void setModel(AbstractModelData _model) {
/* 128 */     if (this.modelData != null) {
/*     */       
/* 130 */       System.out.println("Model already set - tell the Devteam, please!!");
/* 131 */       System.out.println("Was " + this.modelData);
/* 132 */       System.out.println("Becomes " + this.modelData);
/*     */     } 
/* 134 */     this.modelData = _model;
/*     */     
/* 136 */     if (!this.loadListeners.isEmpty()) {
/*     */ 
/*     */ 
/*     */       
/* 140 */       boolean firstCopy = true;
/* 141 */       for (ModelLoadListener listener : this.loadListeners) {
/*     */         
/* 143 */         if (isShareable() && !listener.wantNewModelCopy()) {
/*     */           
/* 145 */           listener.modelLoaded(this);
/*     */           
/*     */           continue;
/*     */         } 
/* 149 */         if (firstCopy) {
/*     */           
/* 151 */           listener.modelLoaded(this);
/* 152 */           firstCopy = false;
/*     */           
/*     */           continue;
/*     */         } 
/* 156 */         notifyWithCopy(listener);
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/* 161 */       this.loadListeners.clear();
/* 162 */       this.loadListeners = new ArrayList<>();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public ModelResourceWrapper clone() {
/* 169 */     AbstractModelData modelCopy = this.modelData.getCopy();
/* 170 */     ModelResourceWrapper newWrapper = new ModelResourceWrapper(this.resourceUrl, modelCopy);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 176 */     ModelResourceLoader.storeWeakReference(modelCopy, this.resourceUrl, newWrapper);
/*     */     
/* 178 */     return newWrapper;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void notifyWithCopy(ModelLoadListener listener) {
/* 189 */     listener.modelLoaded(clone());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addLoadListener(ModelLoadListener loadListener) {
/* 200 */     if (isLoaded()) {
/*     */       
/* 202 */       if (isShareable() && !loadListener.wantNewModelCopy()) {
/*     */         
/* 204 */         loadListener.modelLoaded(this);
/*     */       }
/*     */       else {
/*     */         
/* 208 */         notifyWithCopy(loadListener);
/*     */       } 
/*     */       
/*     */       return;
/*     */     } 
/* 213 */     this.loadListeners.add(loadListener);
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
/*     */   public void removeLoadListener(ModelLoadListener loadListener) {
/* 225 */     this.loadListeners.remove(loadListener);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public AnimationData getAnimation(String name) {
/* 236 */     if (getModelData() != null)
/* 237 */       return getModelData().getAnimation(name); 
/* 238 */     return null;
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
/*     */   
/*     */   public ModelDataBounds getBounds() {
/* 251 */     if (!isLoaded()) {
/*     */       
/* 253 */       GameCrashedException.warn("Unloaded model bounds requested.");
/* 254 */       return null;
/*     */     } 
/*     */     
/* 257 */     return this.modelData.getBounds();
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
/*     */   public ModelDataBounds getPickingBounds() {
/* 269 */     if (!isLoaded()) {
/*     */       
/* 271 */       GameCrashedException.warn("Unloaded model bounds requested.");
/* 272 */       return null;
/*     */     } 
/*     */     
/* 275 */     return this.modelData.getPickingBounds();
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
/*     */   public void renderBounds(Queue queue, World world) {
/* 287 */     if (!isLoaded()) {
/*     */       
/* 289 */       GameCrashedException.warn("Unloaded model bounds rendered.");
/*     */       
/*     */       return;
/*     */     } 
/* 293 */     getBounds().renderAABB(queue, true, world);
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
/*     */   public void renderPickingBounds(Queue queue, Matrix model, boolean solid) {
/* 305 */     if (!isLoaded()) {
/*     */       
/* 307 */       GameCrashedException.warn("Unloaded model bounds rendered.");
/*     */       
/*     */       return;
/*     */     } 
/* 311 */     getPickingBounds().renderAABB(queue, true, model);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ResourceUrl getResourceUrl() {
/* 321 */     return this.resourceUrl;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public AbstractModelData getModelData() {
/* 331 */     return this.modelData;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isCollada() {
/* 336 */     return (this.modelData != null && this.modelData.isCollada());
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isShareable() {
/* 341 */     return this.modelData.isShareable();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean hasAnimation() {
/* 346 */     return (this.modelData != null && this.modelData.hasAnimation());
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean useWindAsRotation() {
/* 351 */     return (this.modelData != null && this.modelData.useWindAsRotation());
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isXSI() {
/* 356 */     return (this.modelData != null && this.modelData.isXSI());
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\model\ModelResourceWrapper.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */