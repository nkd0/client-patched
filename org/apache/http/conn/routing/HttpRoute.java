/*     */ package org.apache.http.conn.routing;
/*     */ 
/*     */ import java.net.InetAddress;
/*     */ import java.net.InetSocketAddress;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Arrays;
/*     */ import java.util.Collections;
/*     */ import java.util.List;
/*     */ import org.apache.http.HttpHost;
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
/*     */ @Contract(threading = ThreadingBehavior.IMMUTABLE)
/*     */ public final class HttpRoute
/*     */   implements RouteInfo, Cloneable
/*     */ {
/*     */   private final HttpHost targetHost;
/*     */   private final InetAddress localAddress;
/*     */   private final List<HttpHost> proxyChain;
/*     */   private final RouteInfo.TunnelType tunnelled;
/*     */   private final RouteInfo.LayerType layered;
/*     */   private final boolean secure;
/*     */   
/*     */   private HttpRoute(HttpHost target, InetAddress local, List<HttpHost> proxies, boolean secure, RouteInfo.TunnelType tunnelled, RouteInfo.LayerType layered) {
/*  74 */     Args.notNull(target, "Target host");
/*  75 */     this.targetHost = normalize(target);
/*  76 */     this.localAddress = local;
/*  77 */     if (proxies != null && !proxies.isEmpty()) {
/*  78 */       this.proxyChain = new ArrayList<HttpHost>(proxies);
/*     */     } else {
/*  80 */       this.proxyChain = null;
/*     */     } 
/*  82 */     if (tunnelled == RouteInfo.TunnelType.TUNNELLED) {
/*  83 */       Args.check((this.proxyChain != null), "Proxy required if tunnelled");
/*     */     }
/*  85 */     this.secure = secure;
/*  86 */     this.tunnelled = (tunnelled != null) ? tunnelled : RouteInfo.TunnelType.PLAIN;
/*  87 */     this.layered = (layered != null) ? layered : RouteInfo.LayerType.PLAIN;
/*     */   }
/*     */ 
/*     */   
/*     */   private static int getDefaultPort(String schemeName) {
/*  92 */     if ("http".equalsIgnoreCase(schemeName))
/*  93 */       return 80; 
/*  94 */     if ("https".equalsIgnoreCase(schemeName)) {
/*  95 */       return 443;
/*     */     }
/*  97 */     return -1;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static HttpHost normalize(HttpHost target) {
/* 104 */     if (target.getPort() >= 0) {
/* 105 */       return target;
/*     */     }
/* 107 */     InetAddress address = target.getAddress();
/* 108 */     String schemeName = target.getSchemeName();
/* 109 */     if (address != null) {
/* 110 */       return new HttpHost(address, getDefaultPort(schemeName), schemeName);
/*     */     }
/* 112 */     String hostName = target.getHostName();
/* 113 */     return new HttpHost(hostName, getDefaultPort(schemeName), schemeName);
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
/*     */   
/*     */   public HttpRoute(HttpHost target, InetAddress local, HttpHost[] proxies, boolean secure, RouteInfo.TunnelType tunnelled, RouteInfo.LayerType layered) {
/* 133 */     this(target, local, (proxies != null) ? Arrays.<HttpHost>asList(proxies) : null, secure, tunnelled, layered);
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
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public HttpRoute(HttpHost target, InetAddress local, HttpHost proxy, boolean secure, RouteInfo.TunnelType tunnelled, RouteInfo.LayerType layered) {
/* 156 */     this(target, local, (proxy != null) ? Collections.<HttpHost>singletonList(proxy) : null, secure, tunnelled, layered);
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
/*     */   public HttpRoute(HttpHost target, InetAddress local, boolean secure) {
/* 171 */     this(target, local, Collections.emptyList(), secure, RouteInfo.TunnelType.PLAIN, RouteInfo.LayerType.PLAIN);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public HttpRoute(HttpHost target) {
/* 181 */     this(target, (InetAddress)null, Collections.emptyList(), false, RouteInfo.TunnelType.PLAIN, RouteInfo.LayerType.PLAIN);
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
/*     */   public HttpRoute(HttpHost target, InetAddress local, HttpHost proxy, boolean secure) {
/* 200 */     this(target, local, Collections.singletonList(Args.notNull(proxy, "Proxy host")), secure, secure ? RouteInfo.TunnelType.TUNNELLED : RouteInfo.TunnelType.PLAIN, secure ? RouteInfo.LayerType.LAYERED : RouteInfo.LayerType.PLAIN);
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
/*     */   public HttpRoute(HttpHost target, HttpHost proxy) {
/* 214 */     this(target, null, proxy, false);
/*     */   }
/*     */ 
/*     */   
/*     */   public final HttpHost getTargetHost() {
/* 219 */     return this.targetHost;
/*     */   }
/*     */ 
/*     */   
/*     */   public final InetAddress getLocalAddress() {
/* 224 */     return this.localAddress;
/*     */   }
/*     */   
/*     */   public final InetSocketAddress getLocalSocketAddress() {
/* 228 */     return (this.localAddress != null) ? new InetSocketAddress(this.localAddress, 0) : null;
/*     */   }
/*     */ 
/*     */   
/*     */   public final int getHopCount() {
/* 233 */     return (this.proxyChain != null) ? (this.proxyChain.size() + 1) : 1;
/*     */   }
/*     */ 
/*     */   
/*     */   public final HttpHost getHopTarget(int hop) {
/* 238 */     Args.notNegative(hop, "Hop index");
/* 239 */     int hopcount = getHopCount();
/* 240 */     Args.check((hop < hopcount), "Hop index exceeds tracked route length");
/* 241 */     if (hop < hopcount - 1) {
/* 242 */       return this.proxyChain.get(hop);
/*     */     }
/* 244 */     return this.targetHost;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final HttpHost getProxyHost() {
/* 250 */     return (this.proxyChain != null && !this.proxyChain.isEmpty()) ? this.proxyChain.get(0) : null;
/*     */   }
/*     */ 
/*     */   
/*     */   public final RouteInfo.TunnelType getTunnelType() {
/* 255 */     return this.tunnelled;
/*     */   }
/*     */ 
/*     */   
/*     */   public final boolean isTunnelled() {
/* 260 */     return (this.tunnelled == RouteInfo.TunnelType.TUNNELLED);
/*     */   }
/*     */ 
/*     */   
/*     */   public final RouteInfo.LayerType getLayerType() {
/* 265 */     return this.layered;
/*     */   }
/*     */ 
/*     */   
/*     */   public final boolean isLayered() {
/* 270 */     return (this.layered == RouteInfo.LayerType.LAYERED);
/*     */   }
/*     */ 
/*     */   
/*     */   public final boolean isSecure() {
/* 275 */     return this.secure;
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
/*     */   public final boolean equals(Object obj) {
/* 288 */     if (this == obj) {
/* 289 */       return true;
/*     */     }
/* 291 */     if (obj instanceof HttpRoute) {
/* 292 */       HttpRoute that = (HttpRoute)obj;
/* 293 */       return (this.secure == that.secure && this.tunnelled == that.tunnelled && this.layered == that.layered && LangUtils.equals(this.targetHost, that.targetHost) && LangUtils.equals(this.localAddress, that.localAddress) && LangUtils.equals(this.proxyChain, that.proxyChain));
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 302 */     return false;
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
/*     */   public final int hashCode() {
/* 314 */     int hash = 17;
/* 315 */     hash = LangUtils.hashCode(hash, this.targetHost);
/* 316 */     hash = LangUtils.hashCode(hash, this.localAddress);
/* 317 */     if (this.proxyChain != null) {
/* 318 */       for (HttpHost element : this.proxyChain) {
/* 319 */         hash = LangUtils.hashCode(hash, element);
/*     */       }
/*     */     }
/* 322 */     hash = LangUtils.hashCode(hash, this.secure);
/* 323 */     hash = LangUtils.hashCode(hash, this.tunnelled);
/* 324 */     hash = LangUtils.hashCode(hash, this.layered);
/* 325 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final String toString() {
/* 335 */     StringBuilder cab = new StringBuilder(50 + getHopCount() * 30);
/* 336 */     if (this.localAddress != null) {
/* 337 */       cab.append(this.localAddress);
/* 338 */       cab.append("->");
/*     */     } 
/* 340 */     cab.append('{');
/* 341 */     if (this.tunnelled == RouteInfo.TunnelType.TUNNELLED) {
/* 342 */       cab.append('t');
/*     */     }
/* 344 */     if (this.layered == RouteInfo.LayerType.LAYERED) {
/* 345 */       cab.append('l');
/*     */     }
/* 347 */     if (this.secure) {
/* 348 */       cab.append('s');
/*     */     }
/* 350 */     cab.append("}->");
/* 351 */     if (this.proxyChain != null) {
/* 352 */       for (HttpHost aProxyChain : this.proxyChain) {
/* 353 */         cab.append(aProxyChain);
/* 354 */         cab.append("->");
/*     */       } 
/*     */     }
/* 357 */     cab.append(this.targetHost);
/* 358 */     return cab.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Object clone() throws CloneNotSupportedException {
/* 364 */     return super.clone();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\apache\http\conn\routing\HttpRoute.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */