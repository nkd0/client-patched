/*     */ package org.apache.http.client.utils;
/*     */ 
/*     */ import java.net.URI;
/*     */ import java.net.URISyntaxException;
/*     */ import java.nio.charset.Charset;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import org.apache.http.Consts;
/*     */ import org.apache.http.NameValuePair;
/*     */ import org.apache.http.conn.util.InetAddressUtils;
/*     */ import org.apache.http.message.BasicNameValuePair;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class URIBuilder
/*     */ {
/*     */   private String scheme;
/*     */   private String encodedSchemeSpecificPart;
/*     */   private String encodedAuthority;
/*     */   private String userInfo;
/*     */   private String encodedUserInfo;
/*     */   private String host;
/*     */   private int port;
/*     */   private String path;
/*     */   private String encodedPath;
/*     */   private String encodedQuery;
/*     */   private List<NameValuePair> queryParams;
/*     */   private String query;
/*     */   private Charset charset;
/*     */   private String fragment;
/*     */   private String encodedFragment;
/*     */   
/*     */   public URIBuilder() {
/*  69 */     this.port = -1;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public URIBuilder(String string) throws URISyntaxException {
/*  80 */     digestURI(new URI(string));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public URIBuilder(URI uri) {
/*  89 */     digestURI(uri);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public URIBuilder setCharset(Charset charset) {
/*  96 */     this.charset = charset;
/*  97 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Charset getCharset() {
/* 104 */     return this.charset;
/*     */   }
/*     */   
/*     */   private List<NameValuePair> parseQuery(String query, Charset charset) {
/* 108 */     if (query != null && !query.isEmpty()) {
/* 109 */       return URLEncodedUtils.parse(query, charset);
/*     */     }
/* 111 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public URI build() throws URISyntaxException {
/* 118 */     return new URI(buildString());
/*     */   }
/*     */   
/*     */   private String buildString() {
/* 122 */     StringBuilder sb = new StringBuilder();
/* 123 */     if (this.scheme != null) {
/* 124 */       sb.append(this.scheme).append(':');
/*     */     }
/* 126 */     if (this.encodedSchemeSpecificPart != null) {
/* 127 */       sb.append(this.encodedSchemeSpecificPart);
/*     */     } else {
/* 129 */       if (this.encodedAuthority != null) {
/* 130 */         sb.append("//").append(this.encodedAuthority);
/* 131 */       } else if (this.host != null) {
/* 132 */         sb.append("//");
/* 133 */         if (this.encodedUserInfo != null) {
/* 134 */           sb.append(this.encodedUserInfo).append("@");
/* 135 */         } else if (this.userInfo != null) {
/* 136 */           sb.append(encodeUserInfo(this.userInfo)).append("@");
/*     */         } 
/* 138 */         if (InetAddressUtils.isIPv6Address(this.host)) {
/* 139 */           sb.append("[").append(this.host).append("]");
/*     */         } else {
/* 141 */           sb.append(this.host);
/*     */         } 
/* 143 */         if (this.port >= 0) {
/* 144 */           sb.append(":").append(this.port);
/*     */         }
/*     */       } 
/* 147 */       if (this.encodedPath != null) {
/* 148 */         sb.append(normalizePath(this.encodedPath));
/* 149 */       } else if (this.path != null) {
/* 150 */         sb.append(encodePath(normalizePath(this.path)));
/*     */       } 
/* 152 */       if (this.encodedQuery != null) {
/* 153 */         sb.append("?").append(this.encodedQuery);
/* 154 */       } else if (this.queryParams != null) {
/* 155 */         sb.append("?").append(encodeUrlForm(this.queryParams));
/* 156 */       } else if (this.query != null) {
/* 157 */         sb.append("?").append(encodeUric(this.query));
/*     */       } 
/*     */     } 
/* 160 */     if (this.encodedFragment != null) {
/* 161 */       sb.append("#").append(this.encodedFragment);
/* 162 */     } else if (this.fragment != null) {
/* 163 */       sb.append("#").append(encodeUric(this.fragment));
/*     */     } 
/* 165 */     return sb.toString();
/*     */   }
/*     */   
/*     */   private void digestURI(URI uri) {
/* 169 */     this.scheme = uri.getScheme();
/* 170 */     this.encodedSchemeSpecificPart = uri.getRawSchemeSpecificPart();
/* 171 */     this.encodedAuthority = uri.getRawAuthority();
/* 172 */     this.host = uri.getHost();
/* 173 */     this.port = uri.getPort();
/* 174 */     this.encodedUserInfo = uri.getRawUserInfo();
/* 175 */     this.userInfo = uri.getUserInfo();
/* 176 */     this.encodedPath = uri.getRawPath();
/* 177 */     this.path = uri.getPath();
/* 178 */     this.encodedQuery = uri.getRawQuery();
/* 179 */     this.queryParams = parseQuery(uri.getRawQuery(), (this.charset != null) ? this.charset : Consts.UTF_8);
/* 180 */     this.encodedFragment = uri.getRawFragment();
/* 181 */     this.fragment = uri.getFragment();
/*     */   }
/*     */   
/*     */   private String encodeUserInfo(String userInfo) {
/* 185 */     return URLEncodedUtils.encUserInfo(userInfo, (this.charset != null) ? this.charset : Consts.UTF_8);
/*     */   }
/*     */   
/*     */   private String encodePath(String path) {
/* 189 */     return URLEncodedUtils.encPath(path, (this.charset != null) ? this.charset : Consts.UTF_8);
/*     */   }
/*     */   
/*     */   private String encodeUrlForm(List<NameValuePair> params) {
/* 193 */     return URLEncodedUtils.format(params, (this.charset != null) ? this.charset : Consts.UTF_8);
/*     */   }
/*     */   
/*     */   private String encodeUric(String fragment) {
/* 197 */     return URLEncodedUtils.encUric(fragment, (this.charset != null) ? this.charset : Consts.UTF_8);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public URIBuilder setScheme(String scheme) {
/* 204 */     this.scheme = scheme;
/* 205 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public URIBuilder setUserInfo(String userInfo) {
/* 213 */     this.userInfo = userInfo;
/* 214 */     this.encodedSchemeSpecificPart = null;
/* 215 */     this.encodedAuthority = null;
/* 216 */     this.encodedUserInfo = null;
/* 217 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public URIBuilder setUserInfo(String username, String password) {
/* 225 */     return setUserInfo(username + ':' + password);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public URIBuilder setHost(String host) {
/* 232 */     this.host = host;
/* 233 */     this.encodedSchemeSpecificPart = null;
/* 234 */     this.encodedAuthority = null;
/* 235 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public URIBuilder setPort(int port) {
/* 242 */     this.port = (port < 0) ? -1 : port;
/* 243 */     this.encodedSchemeSpecificPart = null;
/* 244 */     this.encodedAuthority = null;
/* 245 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public URIBuilder setPath(String path) {
/* 252 */     this.path = path;
/* 253 */     this.encodedSchemeSpecificPart = null;
/* 254 */     this.encodedPath = null;
/* 255 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public URIBuilder removeQuery() {
/* 262 */     this.queryParams = null;
/* 263 */     this.query = null;
/* 264 */     this.encodedQuery = null;
/* 265 */     this.encodedSchemeSpecificPart = null;
/* 266 */     return this;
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
/*     */   @Deprecated
/*     */   public URIBuilder setQuery(String query) {
/* 280 */     this.queryParams = parseQuery(query, (this.charset != null) ? this.charset : Consts.UTF_8);
/* 281 */     this.query = null;
/* 282 */     this.encodedQuery = null;
/* 283 */     this.encodedSchemeSpecificPart = null;
/* 284 */     return this;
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
/*     */   public URIBuilder setParameters(List<NameValuePair> nvps) {
/* 298 */     if (this.queryParams == null) {
/* 299 */       this.queryParams = new ArrayList<NameValuePair>();
/*     */     } else {
/* 301 */       this.queryParams.clear();
/*     */     } 
/* 303 */     this.queryParams.addAll(nvps);
/* 304 */     this.encodedQuery = null;
/* 305 */     this.encodedSchemeSpecificPart = null;
/* 306 */     this.query = null;
/* 307 */     return this;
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
/*     */   public URIBuilder addParameters(List<NameValuePair> nvps) {
/* 321 */     if (this.queryParams == null) {
/* 322 */       this.queryParams = new ArrayList<NameValuePair>();
/*     */     }
/* 324 */     this.queryParams.addAll(nvps);
/* 325 */     this.encodedQuery = null;
/* 326 */     this.encodedSchemeSpecificPart = null;
/* 327 */     this.query = null;
/* 328 */     return this;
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
/*     */   public URIBuilder setParameters(NameValuePair... nvps) {
/* 342 */     if (this.queryParams == null) {
/* 343 */       this.queryParams = new ArrayList<NameValuePair>();
/*     */     } else {
/* 345 */       this.queryParams.clear();
/*     */     } 
/* 347 */     for (NameValuePair nvp : nvps) {
/* 348 */       this.queryParams.add(nvp);
/*     */     }
/* 350 */     this.encodedQuery = null;
/* 351 */     this.encodedSchemeSpecificPart = null;
/* 352 */     this.query = null;
/* 353 */     return this;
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
/*     */   public URIBuilder addParameter(String param, String value) {
/* 365 */     if (this.queryParams == null) {
/* 366 */       this.queryParams = new ArrayList<NameValuePair>();
/*     */     }
/* 368 */     this.queryParams.add(new BasicNameValuePair(param, value));
/* 369 */     this.encodedQuery = null;
/* 370 */     this.encodedSchemeSpecificPart = null;
/* 371 */     this.query = null;
/* 372 */     return this;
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
/*     */   public URIBuilder setParameter(String param, String value) {
/* 384 */     if (this.queryParams == null) {
/* 385 */       this.queryParams = new ArrayList<NameValuePair>();
/*     */     }
/* 387 */     if (!this.queryParams.isEmpty()) {
/* 388 */       for (Iterator<NameValuePair> it = this.queryParams.iterator(); it.hasNext(); ) {
/* 389 */         NameValuePair nvp = it.next();
/* 390 */         if (nvp.getName().equals(param)) {
/* 391 */           it.remove();
/*     */         }
/*     */       } 
/*     */     }
/* 395 */     this.queryParams.add(new BasicNameValuePair(param, value));
/* 396 */     this.encodedQuery = null;
/* 397 */     this.encodedSchemeSpecificPart = null;
/* 398 */     this.query = null;
/* 399 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public URIBuilder clearParameters() {
/* 408 */     this.queryParams = null;
/* 409 */     this.encodedQuery = null;
/* 410 */     this.encodedSchemeSpecificPart = null;
/* 411 */     return this;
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
/*     */   public URIBuilder setCustomQuery(String query) {
/* 425 */     this.query = query;
/* 426 */     this.encodedQuery = null;
/* 427 */     this.encodedSchemeSpecificPart = null;
/* 428 */     this.queryParams = null;
/* 429 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public URIBuilder setFragment(String fragment) {
/* 437 */     this.fragment = fragment;
/* 438 */     this.encodedFragment = null;
/* 439 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isAbsolute() {
/* 446 */     return (this.scheme != null);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isOpaque() {
/* 453 */     return (this.path == null);
/*     */   }
/*     */   
/*     */   public String getScheme() {
/* 457 */     return this.scheme;
/*     */   }
/*     */   
/*     */   public String getUserInfo() {
/* 461 */     return this.userInfo;
/*     */   }
/*     */   
/*     */   public String getHost() {
/* 465 */     return this.host;
/*     */   }
/*     */   
/*     */   public int getPort() {
/* 469 */     return this.port;
/*     */   }
/*     */   
/*     */   public String getPath() {
/* 473 */     return this.path;
/*     */   }
/*     */   
/*     */   public List<NameValuePair> getQueryParams() {
/* 477 */     if (this.queryParams != null) {
/* 478 */       return new ArrayList<NameValuePair>(this.queryParams);
/*     */     }
/* 480 */     return new ArrayList<NameValuePair>();
/*     */   }
/*     */ 
/*     */   
/*     */   public String getFragment() {
/* 485 */     return this.fragment;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 490 */     return buildString();
/*     */   }
/*     */   
/*     */   private static String normalizePath(String path) {
/* 494 */     String s = path;
/* 495 */     if (s == null) {
/* 496 */       return "/";
/*     */     }
/* 498 */     int n = 0;
/* 499 */     for (; n < s.length() && 
/* 500 */       s.charAt(n) == '/'; n++);
/*     */ 
/*     */ 
/*     */     
/* 504 */     if (n > 1) {
/* 505 */       s = s.substring(n - 1);
/*     */     }
/* 507 */     if (!s.startsWith("/")) {
/* 508 */       s = "/" + s;
/*     */     }
/* 510 */     return s;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\apache\http\clien\\utils\URIBuilder.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */