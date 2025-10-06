/*     */ package com.bulletphysics.util;
/*     */ 
/*     */ import java.util.HashMap;
/*     */ import java.util.Map;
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
/*     */ public class ObjectPool<T>
/*     */ {
/*     */   private Class<T> cls;
/*  37 */   private ObjectArrayList<T> list = new ObjectArrayList<T>();
/*     */   
/*     */   public ObjectPool(Class<T> cls) {
/*  40 */     this.cls = cls;
/*     */   }
/*     */   
/*     */   private T create() {
/*     */     try {
/*  45 */       return this.cls.newInstance();
/*     */     }
/*  47 */     catch (InstantiationException e) {
/*  48 */       throw new IllegalStateException(e);
/*     */     }
/*  50 */     catch (IllegalAccessException e) {
/*  51 */       throw new IllegalStateException(e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public T get() {
/*  61 */     if (this.list.size() > 0) {
/*  62 */       return this.list.remove(this.list.size() - 1);
/*     */     }
/*     */     
/*  65 */     return create();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void release(T obj) {
/*  75 */     this.list.add(obj);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*  80 */   private static ThreadLocal<Map> threadLocal = new ThreadLocal<Map>()
/*     */     {
/*     */       protected Map initialValue() {
/*  83 */         return new HashMap<Object, Object>();
/*     */       }
/*     */     };
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static <T> ObjectPool<T> get(Class<T> cls) {
/*  95 */     Map<Class<T>, ObjectPool<T>> map = threadLocal.get();
/*     */     
/*  97 */     ObjectPool<T> pool = (ObjectPool<T>)map.get(cls);
/*  98 */     if (pool == null) {
/*  99 */       pool = new ObjectPool<T>(cls);
/* 100 */       map.put(cls, pool);
/*     */     } 
/*     */     
/* 103 */     return pool;
/*     */   }
/*     */   
/*     */   public static void cleanCurrentThread() {
/* 107 */     threadLocal.remove();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\bulletphysic\\util\ObjectPool.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */