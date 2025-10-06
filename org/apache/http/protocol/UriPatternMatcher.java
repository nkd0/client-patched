/*     */ package org.apache.http.protocol;
/*     */ 
/*     */ import java.util.HashMap;
/*     */ import java.util.Map;
/*     */ import org.apache.http.annotation.Contract;
/*     */ import org.apache.http.annotation.ThreadingBehavior;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ @Contract(threading = ThreadingBehavior.SAFE)
/*     */ public class UriPatternMatcher<T>
/*     */ {
/*  59 */   private final Map<String, T> map = new HashMap<String, T>();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public synchronized void register(String pattern, T obj) {
/*  69 */     Args.notNull(pattern, "URI request pattern");
/*  70 */     this.map.put(pattern, obj);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public synchronized void unregister(String pattern) {
/*  79 */     if (pattern == null) {
/*     */       return;
/*     */     }
/*  82 */     this.map.remove(pattern);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Deprecated
/*     */   public synchronized void setHandlers(Map<String, T> map) {
/*  90 */     Args.notNull(map, "Map of handlers");
/*  91 */     this.map.clear();
/*  92 */     this.map.putAll(map);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Deprecated
/*     */   public synchronized void setObjects(Map<String, T> map) {
/* 100 */     Args.notNull(map, "Map of handlers");
/* 101 */     this.map.clear();
/* 102 */     this.map.putAll(map);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Deprecated
/*     */   public synchronized Map<String, T> getObjects() {
/* 110 */     return this.map;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public synchronized T lookup(String path) {
/* 120 */     Args.notNull(path, "Request path");
/*     */     
/* 122 */     T obj = this.map.get(path);
/* 123 */     if (obj == null) {
/*     */       
/* 125 */       String bestMatch = null;
/* 126 */       for (String pattern : this.map.keySet()) {
/* 127 */         if (matchUriRequestPattern(pattern, path))
/*     */         {
/* 129 */           if (bestMatch == null || bestMatch.length() < pattern.length() || (bestMatch.length() == pattern.length() && pattern.endsWith("*"))) {
/*     */ 
/*     */             
/* 132 */             obj = this.map.get(pattern);
/* 133 */             bestMatch = pattern;
/*     */           } 
/*     */         }
/*     */       } 
/*     */     } 
/* 138 */     return obj;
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
/*     */   protected boolean matchUriRequestPattern(String pattern, String path) {
/* 150 */     if (pattern.equals("*")) {
/* 151 */       return true;
/*     */     }
/* 153 */     return ((pattern.endsWith("*") && path.startsWith(pattern.substring(0, pattern.length() - 1))) || (pattern.startsWith("*") && path.endsWith(pattern.substring(1, pattern.length()))));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 161 */     return this.map.toString();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\apache\http\protocol\UriPatternMatcher.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */