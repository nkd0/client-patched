/*     */ package com.wurmonline.client.renderer.model;
/*     */ 
/*     */ import com.wurmonline.client.GameCrashedException;
/*     */ import com.wurmonline.client.WurmClientBase;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.model.collada.ColladaDataLoader;
/*     */ import com.wurmonline.client.renderer.model.wom.WOMDataLoader;
/*     */ import com.wurmonline.client.resources.ResourceUrl;
/*     */ import java.lang.ref.Reference;
/*     */ import java.lang.ref.ReferenceQueue;
/*     */ import java.lang.ref.WeakReference;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.WeakHashMap;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class ModelResourceLoader
/*     */ {
/*     */   public static final String BROKEN_MODEL_RESOURCE = "model.broken";
/*  44 */   private static final ModelResourceLoader instance = new ModelResourceLoader();
/*     */ 
/*     */   
/*  47 */   private final List<ModelResourceWrapper> residentModels = new ArrayList<>();
/*     */   
/*     */   private final Map<ResourceUrl, ModelResourceWrapper> loadingModels;
/*     */   
/*     */   private final Map<ResourceUrl, Reference<ModelResourceWrapper>> loadedModels;
/*     */   
/*     */   private final Map<Reference<ModelResourceWrapper>, AbstractModelData> modelDatas;
/*     */   
/*     */   private final ModelResourceWrapper brokenModel;
/*     */   
/*     */   private final ReferenceQueue<ModelResourceWrapper> referenceQueue;
/*     */ 
/*     */   
/*     */   private ModelResourceLoader() {
/*  61 */     this.loadingModels = new HashMap<>();
/*  62 */     this.loadedModels = new WeakHashMap<>();
/*  63 */     this.modelDatas = new WeakHashMap<>();
/*  64 */     this.referenceQueue = new ReferenceQueue<>();
/*  65 */     this.brokenModel = getModelImpl("model.broken");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static ModelResourceWrapper getBrokenModel() {
/*  75 */     return instance.brokenModel;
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
/*     */   
/*     */   public static ModelResourceWrapper getModel(String resourceName) {
/*  90 */     return instance.getModelImpl(resourceName);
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
/*     */   private synchronized ModelResourceWrapper getModelImpl(String code) {
/* 103 */     ResourceUrl url = WurmClientBase.getResourceManager().getResource(code);
/*     */     
/* 105 */     if (url == null) {
/*     */       
/* 107 */       System.out.println("No mapping found for " + code);
/* 108 */       return this.brokenModel;
/*     */     } 
/*     */     
/* 111 */     Reference<ModelResourceWrapper> ref = this.loadedModels.get(url);
/*     */ 
/*     */     
/* 114 */     if (ref != null) {
/*     */       
/* 116 */       ModelResourceWrapper loadedModel = ref.get();
/*     */ 
/*     */       
/* 119 */       if (loadedModel != null)
/*     */       {
/* 121 */         return loadedModel;
/*     */       }
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 130 */     ModelResourceWrapper loadingModel = this.loadingModels.get(url);
/*     */     
/* 132 */     if (loadingModel != null)
/*     */     {
/* 134 */       return loadingModel;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 140 */     ModelResourceWrapper wrapper = new ModelResourceWrapper(url);
/* 141 */     this.loadingModels.put(url, wrapper);
/*     */ 
/*     */     
/* 144 */     if (!loadModel(url)) {
/*     */ 
/*     */ 
/*     */       
/* 148 */       this.loadingModels.remove(url);
/* 149 */       return this.brokenModel;
/*     */     } 
/*     */     
/* 152 */     return wrapper;
/*     */   }
/*     */ 
/*     */   
/*     */   private boolean loadModel(ResourceUrl url) {
/* 157 */     if (url.getFilePath().toLowerCase().endsWith(".dae")) {
/*     */       
/* 159 */       ColladaDataLoader.getInstance().load(url);
/* 160 */       return true;
/*     */     } 
/* 162 */     if (url.getFilePath().toLowerCase().endsWith(".wom")) {
/*     */       
/* 164 */       WOMDataLoader.getInstance().load(url);
/* 165 */       return true;
/*     */     } 
/*     */     
/* 168 */     System.out.println("Can't load model " + url + ": Not a compatible format");
/* 169 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public static synchronized void loaded(AbstractModelData model) {
/* 174 */     ResourceUrl url = model.getUrl();
/* 175 */     ModelResourceWrapper wrapper = instance.loadingModels.remove(url);
/* 176 */     if (wrapper == null) {
/*     */       
/* 178 */       GameCrashedException.warn("No loading wrapper for " + url);
/* 179 */       wrapper = new ModelResourceWrapper(url);
/*     */     } 
/*     */     
/* 182 */     wrapper.setModel(model);
/*     */ 
/*     */     
/* 185 */     storeWeakReference(model, url, wrapper);
/*     */     
/* 187 */     if (Options.SHOW_MODEL_LOADING)
/*     */     {
/* 189 */       System.out.println("Loaded model " + url);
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
/*     */   public static void storeWeakReference(AbstractModelData model, ResourceUrl url, ModelResourceWrapper wrapper) {
/* 203 */     Reference<ModelResourceWrapper> ref = new WeakReference<>(wrapper, instance.referenceQueue);
/* 204 */     instance.modelDatas.put(ref, model);
/* 205 */     instance.loadedModels.put(url, ref);
/*     */     
/* 207 */     if (Options.modelsAreResident.value())
/*     */     {
/* 209 */       instance.residentModels.add(wrapper);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static synchronized void unload() {
/*     */     Reference<? extends ModelResourceWrapper> ref;
/* 219 */     while ((ref = instance.referenceQueue.poll()) != null) {
/*     */       
/* 221 */       AbstractModelData model = instance.modelDatas.remove(ref);
/*     */       
/* 223 */       if (model == null) {
/*     */         continue;
/*     */       }
/* 226 */       model.unload();
/* 227 */       instance.loadedModels.remove(model.getUrl());
/*     */       
/* 229 */       if (Options.SHOW_MODEL_LOADING)
/*     */       {
/* 231 */         System.out.println("Unloaded model " + model.getUrl());
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void showModelDebug() {
/* 240 */     System.out.println("LOADED MODELS");
/* 241 */     int count = 0;
/* 242 */     for (Map.Entry<ResourceUrl, Reference<ModelResourceWrapper>> e : instance.loadedModels.entrySet()) {
/*     */       
/* 244 */       count++;
/* 245 */       ModelResourceWrapper m = ((Reference<ModelResourceWrapper>)e.getValue()).get();
/* 246 */       System.out.println(count + ") " + ((ResourceUrl)e.getKey()).toString() + " : (" + ((Reference)e.getValue()).toString() + ") [" + m.hashCode() + "] Animation: " + m
/* 247 */           .getModelData().hasAnimation());
/*     */     } 
/* 249 */     System.out.println("");
/*     */     
/* 251 */     System.out.println("LOADED MODELDATAS");
/* 252 */     int dcount = 0;
/* 253 */     for (Map.Entry<Reference<ModelResourceWrapper>, AbstractModelData> e : instance.modelDatas.entrySet()) {
/*     */       
/* 255 */       dcount++;
/* 256 */       ModelResourceWrapper m = ((Reference<ModelResourceWrapper>)e.getKey()).get();
/* 257 */       boolean isLoadedRef = instance.loadedModels.containsValue(e.getKey());
/* 258 */       boolean isLoadedUrl = instance.loadedModels.containsKey(m.getResourceUrl());
/* 259 */       String r = isLoadedRef ? " R: True" : " R: **FALSE**";
/* 260 */       String u = isLoadedUrl ? " U: True" : " U: **FALSE**";
/* 261 */       System.out.println(dcount + ") " + ((Reference)e.getKey()).toString() + " : (" + ((AbstractModelData)e.getValue()).getUrl().toString() + ") [" + m.hashCode() + "] A: " + m
/* 262 */           .getModelData().hasAnimation() + r + u);
/*     */     } 
/* 264 */     System.out.println("Loaded - Models: " + count + " Data: " + dcount);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\model\ModelResourceLoader.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */