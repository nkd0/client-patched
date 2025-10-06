/*     */ package org.apache.http;
/*     */ 
/*     */ import java.io.Serializable;
/*     */ import java.net.InetAddress;
/*     */ import java.util.Locale;
/*     */ import org.apache.http.annotation.Contract;
/*     */ import org.apache.http.annotation.ThreadingBehavior;
/*     */ import org.apache.http.util.Args;
/*     */ import org.apache.http.util.LangUtils;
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
/*     */ @Contract(threading = ThreadingBehavior.IMMUTABLE)
/*     */ public final class HttpHost
/*     */   implements Cloneable, Serializable
/*     */ {
/*     */   private static final long serialVersionUID = -7529410654042457626L;
/*     */   public static final String DEFAULT_SCHEME_NAME = "http";
/*     */   protected final String hostname;
/*     */   protected final String lcHostname;
/*     */   protected final int port;
/*     */   protected final String schemeName;
/*     */   protected final InetAddress address;
/*     */   
/*     */   public HttpHost(String hostname, int port, String scheme) {
/*  81 */     this.hostname = (String)Args.containsNoBlanks(hostname, "Host name");
/*  82 */     this.lcHostname = hostname.toLowerCase(Locale.ROOT);
/*  83 */     if (scheme != null) {
/*  84 */       this.schemeName = scheme.toLowerCase(Locale.ROOT);
/*     */     } else {
/*  86 */       this.schemeName = "http";
/*     */     } 
/*  88 */     this.port = port;
/*  89 */     this.address = null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public HttpHost(String hostname, int port) {
/* 100 */     this(hostname, port, (String)null);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static HttpHost create(String s) {
/* 109 */     Args.containsNoBlanks(s, "HTTP Host");
/* 110 */     String text = s;
/* 111 */     String scheme = null;
/* 112 */     int schemeIdx = text.indexOf("://");
/* 113 */     if (schemeIdx > 0) {
/* 114 */       scheme = text.substring(0, schemeIdx);
/* 115 */       text = text.substring(schemeIdx + 3);
/*     */     } 
/* 117 */     int port = -1;
/* 118 */     int portIdx = text.lastIndexOf(":");
/* 119 */     if (portIdx > 0) {
/*     */       try {
/* 121 */         port = Integer.parseInt(text.substring(portIdx + 1));
/* 122 */       } catch (NumberFormatException ex) {
/* 123 */         throw new IllegalArgumentException("Invalid HTTP host: " + text);
/*     */       } 
/* 125 */       text = text.substring(0, portIdx);
/*     */     } 
/* 127 */     return new HttpHost(text, port, scheme);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public HttpHost(String hostname) {
/* 136 */     this(hostname, -1, (String)null);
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
/*     */   public HttpHost(InetAddress address, int port, String scheme) {
/* 152 */     this((InetAddress)Args.notNull(address, "Inet address"), address.getHostName(), port, scheme);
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
/*     */   public HttpHost(InetAddress address, String hostname, int port, String scheme) {
/* 170 */     this.address = (InetAddress)Args.notNull(address, "Inet address");
/* 171 */     this.hostname = (String)Args.notNull(hostname, "Hostname");
/* 172 */     this.lcHostname = this.hostname.toLowerCase(Locale.ROOT);
/* 173 */     if (scheme != null) {
/* 174 */       this.schemeName = scheme.toLowerCase(Locale.ROOT);
/*     */     } else {
/* 176 */       this.schemeName = "http";
/*     */     } 
/* 178 */     this.port = port;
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
/*     */   public HttpHost(InetAddress address, int port) {
/* 192 */     this(address, port, (String)null);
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
/*     */   public HttpHost(InetAddress address) {
/* 204 */     this(address, -1, (String)null);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public HttpHost(HttpHost httphost) {
/* 214 */     Args.notNull(httphost, "HTTP host");
/* 215 */     this.hostname = httphost.hostname;
/* 216 */     this.lcHostname = httphost.lcHostname;
/* 217 */     this.schemeName = httphost.schemeName;
/* 218 */     this.port = httphost.port;
/* 219 */     this.address = httphost.address;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getHostName() {
/* 228 */     return this.hostname;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getPort() {
/* 237 */     return this.port;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getSchemeName() {
/* 246 */     return this.schemeName;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public InetAddress getAddress() {
/* 257 */     return this.address;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toURI() {
/* 266 */     StringBuilder buffer = new StringBuilder();
/* 267 */     buffer.append(this.schemeName);
/* 268 */     buffer.append("://");
/* 269 */     buffer.append(this.hostname);
/* 270 */     if (this.port != -1) {
/* 271 */       buffer.append(':');
/* 272 */       buffer.append(Integer.toString(this.port));
/*     */     } 
/* 274 */     return buffer.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toHostString() {
/* 284 */     if (this.port != -1) {
/*     */       
/* 286 */       StringBuilder buffer = new StringBuilder(this.hostname.length() + 6);
/* 287 */       buffer.append(this.hostname);
/* 288 */       buffer.append(":");
/* 289 */       buffer.append(Integer.toString(this.port));
/* 290 */       return buffer.toString();
/*     */     } 
/* 292 */     return this.hostname;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 299 */     return toURI();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object obj) {
/* 305 */     if (this == obj) {
/* 306 */       return true;
/*     */     }
/* 308 */     if (obj instanceof HttpHost) {
/* 309 */       HttpHost that = (HttpHost)obj;
/* 310 */       return (this.lcHostname.equals(that.lcHostname) && this.port == that.port && this.schemeName.equals(that.schemeName) && ((this.address == null) ? (that.address == null) : this.address.equals(that.address)));
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 315 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 324 */     int hash = 17;
/* 325 */     hash = LangUtils.hashCode(hash, this.lcHostname);
/* 326 */     hash = LangUtils.hashCode(hash, this.port);
/* 327 */     hash = LangUtils.hashCode(hash, this.schemeName);
/* 328 */     if (this.address != null) {
/* 329 */       hash = LangUtils.hashCode(hash, this.address);
/*     */     }
/* 331 */     return hash;
/*     */   }
/*     */ 
/*     */   
/*     */   public Object clone() throws CloneNotSupportedException {
/* 336 */     return super.clone();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\apache\http\HttpHost.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */