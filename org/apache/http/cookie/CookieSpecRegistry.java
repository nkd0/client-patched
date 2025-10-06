/*     */ package org.apache.http.cookie;
/*     */ 
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.Locale;
/*     */ import java.util.Map;
/*     */ import java.util.concurrent.ConcurrentHashMap;
/*     */ import org.apache.http.HttpRequest;
/*     */ import org.apache.http.annotation.Contract;
/*     */ import org.apache.http.annotation.ThreadingBehavior;
/*     */ import org.apache.http.config.Lookup;
/*     */ import org.apache.http.params.HttpParams;
/*     */ import org.apache.http.protocol.HttpContext;
/*     */ import org.apache.http.util.Args;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ @Deprecated
/*     */ @Contract(threading = ThreadingBehavior.SAFE)
/*     */ public final class CookieSpecRegistry
/*     */   implements Lookup<CookieSpecProvider>
/*     */ {
/*  62 */   private final ConcurrentHashMap<String, CookieSpecFactory> registeredSpecs = new ConcurrentHashMap<String, CookieSpecFactory>();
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
/*     */   public void register(String name, CookieSpecFactory factory) {
/*  77 */     Args.notNull(name, "Name");
/*  78 */     Args.notNull(factory, "Cookie spec factory");
/*  79 */     this.registeredSpecs.put(name.toLowerCase(Locale.ENGLISH), factory);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void unregister(String id) {
/*  88 */     Args.notNull(id, "Id");
/*  89 */     this.registeredSpecs.remove(id.toLowerCase(Locale.ENGLISH));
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
/*     */   public CookieSpec getCookieSpec(String name, HttpParams params) throws IllegalStateException {
/* 106 */     Args.notNull(name, "Name");
/* 107 */     CookieSpecFactory factory = this.registeredSpecs.get(name.toLowerCase(Locale.ENGLISH));
/* 108 */     if (factory != null) {
/* 109 */       return factory.newInstance(params);
/*     */     }
/* 111 */     throw new IllegalStateException("Unsupported cookie spec: " + name);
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
/*     */   public CookieSpec getCookieSpec(String name) throws IllegalStateException {
/* 126 */     return getCookieSpec(name, null);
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
/*     */   public List<String> getSpecNames() {
/* 139 */     return new ArrayList<String>(this.registeredSpecs.keySet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setItems(Map<String, CookieSpecFactory> map) {
/* 149 */     if (map == null) {
/*     */       return;
/*     */     }
/* 152 */     this.registeredSpecs.clear();
/* 153 */     this.registeredSpecs.putAll(map);
/*     */   }
/*     */ 
/*     */   
/*     */   public CookieSpecProvider lookup(final String name) {
/* 158 */     return new CookieSpecProvider()
/*     */       {
/*     */         public CookieSpec create(HttpContext context)
/*     */         {
/* 162 */           HttpRequest request = (HttpRequest)context.getAttribute("http.request");
/*     */           
/* 164 */           return CookieSpecRegistry.this.getCookieSpec(name, request.getParams());
/*     */         }
/*     */       };
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\apache\http\cookie\CookieSpecRegistry.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */