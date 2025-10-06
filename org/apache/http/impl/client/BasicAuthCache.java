/*     */ package org.apache.http.impl.client;
/*     */ 
/*     */ import java.io.ByteArrayInputStream;
/*     */ import java.io.ByteArrayOutputStream;
/*     */ import java.io.IOException;
/*     */ import java.io.ObjectInputStream;
/*     */ import java.io.ObjectOutputStream;
/*     */ import java.util.Map;
/*     */ import java.util.concurrent.ConcurrentHashMap;
/*     */ import org.apache.commons.logging.Log;
/*     */ import org.apache.commons.logging.LogFactory;
/*     */ import org.apache.http.HttpHost;
/*     */ import org.apache.http.annotation.Contract;
/*     */ import org.apache.http.annotation.ThreadingBehavior;
/*     */ import org.apache.http.auth.AuthScheme;
/*     */ import org.apache.http.client.AuthCache;
/*     */ import org.apache.http.conn.SchemePortResolver;
/*     */ import org.apache.http.conn.UnsupportedSchemeException;
/*     */ import org.apache.http.impl.conn.DefaultSchemePortResolver;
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
/*     */ @Contract(threading = ThreadingBehavior.SAFE)
/*     */ public class BasicAuthCache
/*     */   implements AuthCache
/*     */ {
/*  63 */   private final Log log = LogFactory.getLog(getClass());
/*     */ 
/*     */ 
/*     */   
/*     */   private final Map<HttpHost, byte[]> map;
/*     */ 
/*     */   
/*     */   private final SchemePortResolver schemePortResolver;
/*     */ 
/*     */ 
/*     */   
/*     */   public BasicAuthCache(SchemePortResolver schemePortResolver) {
/*  75 */     this.map = (Map)new ConcurrentHashMap<HttpHost, byte>();
/*  76 */     this.schemePortResolver = (schemePortResolver != null) ? schemePortResolver : (SchemePortResolver)DefaultSchemePortResolver.INSTANCE;
/*     */   }
/*     */ 
/*     */   
/*     */   public BasicAuthCache() {
/*  81 */     this(null);
/*     */   }
/*     */   
/*     */   protected HttpHost getKey(HttpHost host) {
/*  85 */     if (host.getPort() <= 0) {
/*     */       int port;
/*     */       try {
/*  88 */         port = this.schemePortResolver.resolve(host);
/*  89 */       } catch (UnsupportedSchemeException ignore) {
/*  90 */         return host;
/*     */       } 
/*  92 */       return new HttpHost(host.getHostName(), port, host.getSchemeName());
/*     */     } 
/*  94 */     return host;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void put(HttpHost host, AuthScheme authScheme) {
/* 100 */     Args.notNull(host, "HTTP host");
/* 101 */     if (authScheme == null) {
/*     */       return;
/*     */     }
/* 104 */     if (authScheme instanceof java.io.Serializable) {
/*     */       try {
/* 106 */         ByteArrayOutputStream buf = new ByteArrayOutputStream();
/* 107 */         ObjectOutputStream out = new ObjectOutputStream(buf);
/* 108 */         out.writeObject(authScheme);
/* 109 */         out.close();
/* 110 */         this.map.put(getKey(host), buf.toByteArray());
/* 111 */       } catch (IOException ex) {
/* 112 */         if (this.log.isWarnEnabled()) {
/* 113 */           this.log.warn("Unexpected I/O error while serializing auth scheme", ex);
/*     */         }
/*     */       }
/*     */     
/* 117 */     } else if (this.log.isDebugEnabled()) {
/* 118 */       this.log.debug("Auth scheme " + authScheme.getClass() + " is not serializable");
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public AuthScheme get(HttpHost host) {
/* 125 */     Args.notNull(host, "HTTP host");
/* 126 */     byte[] bytes = this.map.get(getKey(host));
/* 127 */     if (bytes != null) {
/*     */       try {
/* 129 */         ByteArrayInputStream buf = new ByteArrayInputStream(bytes);
/* 130 */         ObjectInputStream in = new ObjectInputStream(buf);
/* 131 */         AuthScheme authScheme = (AuthScheme)in.readObject();
/* 132 */         in.close();
/* 133 */         return authScheme;
/* 134 */       } catch (IOException ex) {
/* 135 */         if (this.log.isWarnEnabled()) {
/* 136 */           this.log.warn("Unexpected I/O error while de-serializing auth scheme", ex);
/*     */         }
/* 138 */         return null;
/* 139 */       } catch (ClassNotFoundException ex) {
/* 140 */         if (this.log.isWarnEnabled()) {
/* 141 */           this.log.warn("Unexpected error while de-serializing auth scheme", ex);
/*     */         }
/* 143 */         return null;
/*     */       } 
/*     */     }
/* 146 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void remove(HttpHost host) {
/* 152 */     Args.notNull(host, "HTTP host");
/* 153 */     this.map.remove(getKey(host));
/*     */   }
/*     */ 
/*     */   
/*     */   public void clear() {
/* 158 */     this.map.clear();
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 163 */     return this.map.toString();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\apache\http\impl\client\BasicAuthCache.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */