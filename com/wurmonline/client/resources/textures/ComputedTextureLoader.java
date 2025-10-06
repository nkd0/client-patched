/*     */ package com.wurmonline.client.resources.textures;
/*     */ 
/*     */ import com.wurmonline.client.options.Options;
/*     */ import java.lang.ref.Reference;
/*     */ import java.lang.ref.ReferenceQueue;
/*     */ import java.lang.ref.WeakReference;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.concurrent.ExecutionException;
/*     */ import java.util.concurrent.ExecutorService;
/*     */ import java.util.concurrent.Executors;
/*     */ import java.util.concurrent.Future;
/*     */ import java.util.concurrent.ThreadFactory;
/*     */ import java.util.concurrent.TimeUnit;
/*     */ import java.util.concurrent.TimeoutException;
/*     */ import org.lwjgl.opengl.GL11;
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
/*     */ public final class ComputedTextureLoader
/*     */ {
/*     */   private static class LoaderThreadFactory
/*     */     implements ThreadFactory
/*     */   {
/*  59 */     private static int count = 0;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public Thread newThread(Runnable r) {
/*  69 */       Thread t = new Thread(r);
/*  70 */       t.setPriority(5);
/*  71 */       t.setName("Texture Loader " + count++);
/*  72 */       t.setDaemon(true);
/*  73 */       return t;
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static final class ListenedFuture<V>
/*     */     implements Future<V>
/*     */   {
/*     */     private final Future<V> future;
/*     */ 
/*     */     
/*     */     private final String key;
/*     */     
/*  87 */     private final List<TextureLoadListener> listeners = new ArrayList<>(1);
/*     */ 
/*     */     
/*     */     public ListenedFuture(Future<V> future, String key) {
/*  91 */       this.future = future;
/*  92 */       this.key = key;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public synchronized void addListener(TextureLoadListener listener) {
/* 104 */       this.listeners.add(listener);
/*     */     }
/*     */ 
/*     */     
/*     */     public synchronized List<TextureLoadListener> getListeners() {
/* 109 */       return this.listeners;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public String getKey() {
/* 119 */       return this.key;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public boolean cancel(boolean mayInterruptIfRunning) {
/* 125 */       return this.future.cancel(mayInterruptIfRunning);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public V get() throws ExecutionException, InterruptedException {
/* 131 */       return this.future.get();
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public V get(long timeout, TimeUnit unit) throws ExecutionException, InterruptedException, TimeoutException {
/* 137 */       return this.future.get(timeout, unit);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public boolean isCancelled() {
/* 143 */       return this.future.isCancelled();
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public boolean isDone() {
/* 149 */       return this.future.isDone();
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static final class LoadRequest
/*     */   {
/*     */     private final TextureLoadListener listener;
/*     */ 
/*     */     
/*     */     private final RawTexture texture;
/*     */ 
/*     */ 
/*     */     
/*     */     public LoadRequest(TextureLoadListener listener, RawTexture texture) {
/* 166 */       this.listener = listener;
/* 167 */       this.texture = texture;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public void notifyListener() {
/* 175 */       this.listener.textureLoaded(this.texture);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/* 180 */   private static final long MAX_LOAD_TIME = TimeUnit.MILLISECONDS.toNanos(25L);
/*     */ 
/*     */   
/*     */   private final ExecutorService pool;
/*     */ 
/*     */   
/*     */   private final Map<String, ListenedFuture<PreProcessedTextureData>> pending;
/*     */ 
/*     */   
/*     */   private final List<LoadRequest> cachedRequests;
/*     */ 
/*     */   
/*     */   private final Map<String, Reference<RawTexture>> loadedTextures;
/*     */   
/*     */   private final Map<Reference<RawTexture>, Integer> loadedTextureIds;
/*     */   
/*     */   private final Map<Reference<RawTexture>, String> loadedTextureKeys;
/*     */   
/* 198 */   private final ReferenceQueue<RawTexture> referenceQueue = new ReferenceQueue<>();
/*     */ 
/*     */   
/*     */   public ComputedTextureLoader() {
/* 202 */     this.pool = Executors.newFixedThreadPool(1, new LoaderThreadFactory());
/* 203 */     this.pending = new HashMap<>();
/* 204 */     this.loadedTextures = new HashMap<>();
/* 205 */     this.loadedTextureIds = new HashMap<>();
/* 206 */     this.loadedTextureKeys = new HashMap<>();
/* 207 */     this.cachedRequests = new ArrayList<>(5);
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
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void submitTask(ComputeTextureTask task, TextureLoadListener listener) {
/* 226 */     String key = task.getKey();
/*     */ 
/*     */     
/* 229 */     if (this.loadedTextures.containsKey(key)) {
/*     */       
/* 231 */       RawTexture texture = ((Reference<RawTexture>)this.loadedTextures.get(key)).get();
/* 232 */       if (texture != null) {
/*     */         
/* 234 */         this.cachedRequests.add(new LoadRequest(listener, ((Reference<RawTexture>)this.loadedTextures.get(key)).get()));
/*     */         return;
/*     */       } 
/* 237 */       this.loadedTextures.remove(key);
/*     */     } 
/*     */ 
/*     */     
/* 241 */     ListenedFuture<PreProcessedTextureData> future = this.pending.get(key);
/* 242 */     if (future != null) {
/*     */       
/* 244 */       future.addListener(listener);
/*     */       
/*     */       return;
/*     */     } 
/*     */     
/* 249 */     Future<PreProcessedTextureData> newFuture = this.pool.submit(task);
/*     */     
/* 251 */     ListenedFuture<PreProcessedTextureData> listenedFuture = new ListenedFuture<>(newFuture, task.getKey());
/* 252 */     listenedFuture.addListener(listener);
/* 253 */     this.pending.put(key, listenedFuture);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void sync() {
/* 264 */     initNewTextures();
/*     */ 
/*     */     
/* 267 */     for (LoadRequest request : this.cachedRequests)
/*     */     {
/* 269 */       request.notifyListener();
/*     */     }
/* 271 */     this.cachedRequests.clear();
/*     */ 
/*     */     
/* 274 */     unloadTextures();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void initNewTextures() {
/* 282 */     long startTime = System.nanoTime();
/*     */ 
/*     */     
/* 285 */     for (Iterator<ListenedFuture<PreProcessedTextureData>> i = this.pending.values().iterator(); i.hasNext(); ) {
/*     */       
/* 287 */       ListenedFuture<PreProcessedTextureData> future = i.next();
/*     */       
/* 289 */       if (future.isDone() || future.isCancelled()) {
/*     */         
/* 291 */         PreProcessedTextureData data = null;
/*     */ 
/*     */         
/*     */         try {
/* 295 */           data = future.get();
/*     */         }
/* 297 */         catch (InterruptedException interruptedException) {
/*     */ 
/*     */         
/*     */         }
/* 301 */         catch (ExecutionException e) {
/*     */ 
/*     */           
/* 304 */           e.printStackTrace();
/*     */         } 
/*     */         
/* 307 */         i.remove();
/*     */         
/* 309 */         if (data != null)
/*     */         {
/* 311 */           initializeTexture(future, data);
/*     */         }
/*     */       } 
/*     */       
/* 315 */       if (System.nanoTime() - startTime > MAX_LOAD_TIME) {
/*     */         break;
/*     */       }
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
/*     */   private void initializeTexture(ListenedFuture<PreProcessedTextureData> future, PreProcessedTextureData data) {
/* 332 */     int textureId = GL11.glGenTextures();
/*     */     
/* 334 */     RawTexture texture = new RawTexture(textureId, data);
/* 335 */     TextureLoader.initTexture(texture, data, TextureLoader.Filter.MIPMAP, false, true, true);
/*     */     
/* 337 */     if (Options.SHOW_MODEL_LOADING)
/*     */     {
/* 339 */       System.out.println("Loading " + textureId + " (" + null + ")");
/*     */     }
/*     */     
/* 342 */     for (TextureLoadListener listener : future.getListeners())
/*     */     {
/* 344 */       listener.textureLoaded(texture);
/*     */     }
/*     */     
/* 347 */     Reference<RawTexture> ref = new WeakReference<>(texture, this.referenceQueue);
/* 348 */     this.loadedTextures.put(future.getKey(), ref);
/* 349 */     this.loadedTextureIds.put(ref, Integer.valueOf(textureId));
/* 350 */     this.loadedTextureKeys.put(ref, future.getKey());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void unloadTextures() {
/*     */     Reference<? extends RawTexture> ref;
/* 359 */     while ((ref = this.referenceQueue.poll()) != null) {
/*     */       
/* 361 */       Integer texId = this.loadedTextureIds.remove(ref);
/* 362 */       String key = this.loadedTextureKeys.remove(ref);
/* 363 */       this.loadedTextures.remove(key);
/* 364 */       if (Options.SHOW_MODEL_LOADING)
/*     */       {
/* 366 */         System.out.println("Unloading " + texId);
/*     */       }
/*     */       
/* 369 */       GL11.glDeleteTextures(texId.intValue());
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\resources\textures\ComputedTextureLoader.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */