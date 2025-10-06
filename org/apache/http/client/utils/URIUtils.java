/*     */ package org.apache.http.client.utils;
/*     */ 
/*     */ import java.net.URI;
/*     */ import java.net.URISyntaxException;
/*     */ import java.util.List;
/*     */ import java.util.Locale;
/*     */ import java.util.Stack;
/*     */ import org.apache.http.HttpHost;
/*     */ import org.apache.http.conn.routing.RouteInfo;
/*     */ import org.apache.http.util.Args;
/*     */ import org.apache.http.util.TextUtils;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class URIUtils
/*     */ {
/*     */   @Deprecated
/*     */   public static URI createURI(String scheme, String host, int port, String path, String query, String fragment) throws URISyntaxException {
/*  84 */     StringBuilder buffer = new StringBuilder();
/*  85 */     if (host != null) {
/*  86 */       if (scheme != null) {
/*  87 */         buffer.append(scheme);
/*  88 */         buffer.append("://");
/*     */       } 
/*  90 */       buffer.append(host);
/*  91 */       if (port > 0) {
/*  92 */         buffer.append(':');
/*  93 */         buffer.append(port);
/*     */       } 
/*     */     } 
/*  96 */     if (path == null || !path.startsWith("/")) {
/*  97 */       buffer.append('/');
/*     */     }
/*  99 */     if (path != null) {
/* 100 */       buffer.append(path);
/*     */     }
/* 102 */     if (query != null) {
/* 103 */       buffer.append('?');
/* 104 */       buffer.append(query);
/*     */     } 
/* 106 */     if (fragment != null) {
/* 107 */       buffer.append('#');
/* 108 */       buffer.append(fragment);
/*     */     } 
/* 110 */     return new URI(buffer.toString());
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
/*     */   public static URI rewriteURI(URI uri, HttpHost target, boolean dropFragment) throws URISyntaxException {
/* 133 */     Args.notNull(uri, "URI");
/* 134 */     if (uri.isOpaque()) {
/* 135 */       return uri;
/*     */     }
/* 137 */     URIBuilder uribuilder = new URIBuilder(uri);
/* 138 */     if (target != null) {
/* 139 */       uribuilder.setScheme(target.getSchemeName());
/* 140 */       uribuilder.setHost(target.getHostName());
/* 141 */       uribuilder.setPort(target.getPort());
/*     */     } else {
/* 143 */       uribuilder.setScheme(null);
/* 144 */       uribuilder.setHost(null);
/* 145 */       uribuilder.setPort(-1);
/*     */     } 
/* 147 */     if (dropFragment) {
/* 148 */       uribuilder.setFragment(null);
/*     */     }
/* 150 */     if (TextUtils.isEmpty(uribuilder.getPath())) {
/* 151 */       uribuilder.setPath("/");
/*     */     }
/* 153 */     return uribuilder.build();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static URI rewriteURI(URI uri, HttpHost target) throws URISyntaxException {
/* 164 */     return rewriteURI(uri, target, false);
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
/*     */   public static URI rewriteURI(URI uri) throws URISyntaxException {
/* 179 */     Args.notNull(uri, "URI");
/* 180 */     if (uri.isOpaque()) {
/* 181 */       return uri;
/*     */     }
/* 183 */     URIBuilder uribuilder = new URIBuilder(uri);
/* 184 */     if (uribuilder.getUserInfo() != null) {
/* 185 */       uribuilder.setUserInfo(null);
/*     */     }
/* 187 */     if (TextUtils.isEmpty(uribuilder.getPath())) {
/* 188 */       uribuilder.setPath("/");
/*     */     }
/* 190 */     if (uribuilder.getHost() != null) {
/* 191 */       uribuilder.setHost(uribuilder.getHost().toLowerCase(Locale.ROOT));
/*     */     }
/* 193 */     uribuilder.setFragment(null);
/* 194 */     return uribuilder.build();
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
/*     */   public static URI rewriteURIForRoute(URI uri, RouteInfo route) throws URISyntaxException {
/* 209 */     if (uri == null) {
/* 210 */       return null;
/*     */     }
/* 212 */     if (route.getProxyHost() != null && !route.isTunnelled()) {
/*     */       
/* 214 */       if (!uri.isAbsolute()) {
/* 215 */         HttpHost target = route.getTargetHost();
/* 216 */         return rewriteURI(uri, target, true);
/*     */       } 
/* 218 */       return rewriteURI(uri);
/*     */     } 
/*     */ 
/*     */     
/* 222 */     if (uri.isAbsolute()) {
/* 223 */       return rewriteURI(uri, null, true);
/*     */     }
/* 225 */     return rewriteURI(uri);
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
/*     */   public static URI resolve(URI baseURI, String reference) {
/* 239 */     return resolve(baseURI, URI.create(reference));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static URI resolve(URI baseURI, URI reference) {
/*     */     URI resolved;
/* 251 */     Args.notNull(baseURI, "Base URI");
/* 252 */     Args.notNull(reference, "Reference URI");
/* 253 */     String s = reference.toASCIIString();
/* 254 */     if (s.startsWith("?")) {
/* 255 */       String baseUri = baseURI.toASCIIString();
/* 256 */       int i = baseUri.indexOf('?');
/* 257 */       baseUri = (i > -1) ? baseUri.substring(0, i) : baseUri;
/* 258 */       return URI.create(baseUri + s);
/*     */     } 
/* 260 */     boolean emptyReference = s.isEmpty();
/*     */     
/* 262 */     if (emptyReference) {
/* 263 */       resolved = baseURI.resolve(URI.create("#"));
/* 264 */       String resolvedString = resolved.toASCIIString();
/* 265 */       resolved = URI.create(resolvedString.substring(0, resolvedString.indexOf('#')));
/*     */     } else {
/* 267 */       resolved = baseURI.resolve(reference);
/*     */     } 
/*     */     try {
/* 270 */       return normalizeSyntax(resolved);
/* 271 */     } catch (URISyntaxException ex) {
/* 272 */       throw new IllegalArgumentException(ex);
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
/*     */   static URI normalizeSyntax(URI uri) throws URISyntaxException {
/* 284 */     if (uri.isOpaque() || uri.getAuthority() == null)
/*     */     {
/* 286 */       return uri;
/*     */     }
/* 288 */     Args.check(uri.isAbsolute(), "Base URI must be absolute");
/* 289 */     URIBuilder builder = new URIBuilder(uri);
/* 290 */     String path = builder.getPath();
/* 291 */     if (path != null && !path.equals("/")) {
/* 292 */       String[] inputSegments = path.split("/");
/* 293 */       Stack<String> outputSegments = new Stack<String>();
/* 294 */       for (String inputSegment : inputSegments) {
/* 295 */         if (!inputSegment.isEmpty() && !".".equals(inputSegment))
/*     */         {
/* 297 */           if ("..".equals(inputSegment)) {
/* 298 */             if (!outputSegments.isEmpty()) {
/* 299 */               outputSegments.pop();
/*     */             }
/*     */           } else {
/* 302 */             outputSegments.push(inputSegment);
/*     */           }  } 
/*     */       } 
/* 305 */       StringBuilder outputBuffer = new StringBuilder();
/* 306 */       for (String outputSegment : outputSegments) {
/* 307 */         outputBuffer.append('/').append(outputSegment);
/*     */       }
/* 309 */       if (path.lastIndexOf('/') == path.length() - 1)
/*     */       {
/* 311 */         outputBuffer.append('/');
/*     */       }
/* 313 */       builder.setPath(outputBuffer.toString());
/*     */     } 
/* 315 */     if (builder.getScheme() != null) {
/* 316 */       builder.setScheme(builder.getScheme().toLowerCase(Locale.ROOT));
/*     */     }
/* 318 */     if (builder.getHost() != null) {
/* 319 */       builder.setHost(builder.getHost().toLowerCase(Locale.ROOT));
/*     */     }
/* 321 */     return builder.build();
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
/*     */   public static HttpHost extractHost(URI uri) {
/* 334 */     if (uri == null) {
/* 335 */       return null;
/*     */     }
/* 337 */     HttpHost target = null;
/* 338 */     if (uri.isAbsolute()) {
/* 339 */       int port = uri.getPort();
/* 340 */       String host = uri.getHost();
/* 341 */       if (host == null) {
/*     */         
/* 343 */         host = uri.getAuthority();
/* 344 */         if (host != null) {
/*     */           
/* 346 */           int at = host.indexOf('@');
/* 347 */           if (at >= 0) {
/* 348 */             if (host.length() > at + 1) {
/* 349 */               host = host.substring(at + 1);
/*     */             } else {
/* 351 */               host = null;
/*     */             } 
/*     */           }
/*     */           
/* 355 */           if (host != null) {
/* 356 */             int colon = host.indexOf(':');
/* 357 */             if (colon >= 0) {
/* 358 */               int pos = colon + 1;
/* 359 */               int len = 0;
/* 360 */               for (int i = pos; i < host.length() && 
/* 361 */                 Character.isDigit(host.charAt(i)); i++) {
/* 362 */                 len++;
/*     */               }
/*     */ 
/*     */ 
/*     */               
/* 367 */               if (len > 0) {
/*     */                 try {
/* 369 */                   port = Integer.parseInt(host.substring(pos, pos + len));
/* 370 */                 } catch (NumberFormatException ex) {}
/*     */               }
/*     */               
/* 373 */               host = host.substring(0, colon);
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/* 378 */       String scheme = uri.getScheme();
/* 379 */       if (!TextUtils.isBlank(host)) {
/*     */         try {
/* 381 */           target = new HttpHost(host, port, scheme);
/* 382 */         } catch (IllegalArgumentException ignore) {}
/*     */       }
/*     */     } 
/*     */     
/* 386 */     return target;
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
/*     */   public static URI resolve(URI originalURI, HttpHost target, List<URI> redirects) throws URISyntaxException {
/*     */     URIBuilder uribuilder;
/* 409 */     Args.notNull(originalURI, "Request URI");
/*     */     
/* 411 */     if (redirects == null || redirects.isEmpty()) {
/* 412 */       uribuilder = new URIBuilder(originalURI);
/*     */     } else {
/* 414 */       uribuilder = new URIBuilder(redirects.get(redirects.size() - 1));
/* 415 */       String frag = uribuilder.getFragment();
/*     */       
/* 417 */       for (int i = redirects.size() - 1; frag == null && i >= 0; i--) {
/* 418 */         frag = ((URI)redirects.get(i)).getFragment();
/*     */       }
/* 420 */       uribuilder.setFragment(frag);
/*     */     } 
/*     */     
/* 423 */     if (uribuilder.getFragment() == null) {
/* 424 */       uribuilder.setFragment(originalURI.getFragment());
/*     */     }
/*     */     
/* 427 */     if (target != null && !uribuilder.isAbsolute()) {
/* 428 */       uribuilder.setScheme(target.getSchemeName());
/* 429 */       uribuilder.setHost(target.getHostName());
/* 430 */       uribuilder.setPort(target.getPort());
/*     */     } 
/* 432 */     return uribuilder.build();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\apache\http\clien\\utils\URIUtils.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */