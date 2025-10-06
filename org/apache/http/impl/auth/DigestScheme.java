/*     */ package org.apache.http.impl.auth;
/*     */ 
/*     */ import java.io.IOException;
/*     */ import java.nio.charset.Charset;
/*     */ import java.security.MessageDigest;
/*     */ import java.security.SecureRandom;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Formatter;
/*     */ import java.util.HashSet;
/*     */ import java.util.List;
/*     */ import java.util.Locale;
/*     */ import java.util.Set;
/*     */ import java.util.StringTokenizer;
/*     */ import org.apache.http.Consts;
/*     */ import org.apache.http.Header;
/*     */ import org.apache.http.HttpEntity;
/*     */ import org.apache.http.HttpEntityEnclosingRequest;
/*     */ import org.apache.http.HttpRequest;
/*     */ import org.apache.http.NameValuePair;
/*     */ import org.apache.http.auth.AuthenticationException;
/*     */ import org.apache.http.auth.ChallengeState;
/*     */ import org.apache.http.auth.Credentials;
/*     */ import org.apache.http.auth.MalformedChallengeException;
/*     */ import org.apache.http.message.BasicHeaderValueFormatter;
/*     */ import org.apache.http.message.BasicNameValuePair;
/*     */ import org.apache.http.message.BufferedHeader;
/*     */ import org.apache.http.protocol.BasicHttpContext;
/*     */ import org.apache.http.protocol.HttpContext;
/*     */ import org.apache.http.util.Args;
/*     */ import org.apache.http.util.CharArrayBuffer;
/*     */ import org.apache.http.util.EncodingUtils;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class DigestScheme
/*     */   extends RFC2617Scheme
/*     */ {
/*     */   private static final long serialVersionUID = 3883908186234566916L;
/*  84 */   private static final char[] HEXADECIMAL = new char[] { '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f' };
/*     */   
/*     */   private boolean complete;
/*     */   
/*     */   private static final int QOP_UNKNOWN = -1;
/*     */   
/*     */   private static final int QOP_MISSING = 0;
/*     */   
/*     */   private static final int QOP_AUTH_INT = 1;
/*     */   
/*     */   private static final int QOP_AUTH = 2;
/*     */   
/*     */   private String lastNonce;
/*     */   
/*     */   private long nounceCount;
/*     */   
/*     */   private String cnonce;
/*     */   
/*     */   private String a1;
/*     */   
/*     */   private String a2;
/*     */   
/*     */   public DigestScheme(Charset credentialsCharset) {
/* 107 */     super(credentialsCharset);
/* 108 */     this.complete = false;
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
/*     */   @Deprecated
/*     */   public DigestScheme(ChallengeState challengeState) {
/* 121 */     super(challengeState);
/*     */   }
/*     */   
/*     */   public DigestScheme() {
/* 125 */     this(Consts.ASCII);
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
/*     */   public void processChallenge(Header header) throws MalformedChallengeException {
/* 139 */     super.processChallenge(header);
/* 140 */     this.complete = true;
/* 141 */     if (getParameters().isEmpty()) {
/* 142 */       throw new MalformedChallengeException("Authentication challenge is empty");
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
/*     */   public boolean isComplete() {
/* 154 */     String s = getParameter("stale");
/* 155 */     if ("true".equalsIgnoreCase(s)) {
/* 156 */       return false;
/*     */     }
/* 158 */     return this.complete;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getSchemeName() {
/* 169 */     return "digest";
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isConnectionBased() {
/* 179 */     return false;
/*     */   }
/*     */   
/*     */   public void overrideParamter(String name, String value) {
/* 183 */     getParameters().put(name, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Deprecated
/*     */   public Header authenticate(Credentials credentials, HttpRequest request) throws AuthenticationException {
/* 194 */     return authenticate(credentials, request, (HttpContext)new BasicHttpContext());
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
/*     */   public Header authenticate(Credentials credentials, HttpRequest request, HttpContext context) throws AuthenticationException {
/* 217 */     Args.notNull(credentials, "Credentials");
/* 218 */     Args.notNull(request, "HTTP request");
/* 219 */     if (getParameter("realm") == null) {
/* 220 */       throw new AuthenticationException("missing realm in challenge");
/*     */     }
/* 222 */     if (getParameter("nonce") == null) {
/* 223 */       throw new AuthenticationException("missing nonce in challenge");
/*     */     }
/*     */     
/* 226 */     getParameters().put("methodname", request.getRequestLine().getMethod());
/* 227 */     getParameters().put("uri", request.getRequestLine().getUri());
/* 228 */     String charset = getParameter("charset");
/* 229 */     if (charset == null) {
/* 230 */       getParameters().put("charset", getCredentialsCharset(request));
/*     */     }
/* 232 */     return createDigestHeader(credentials, request);
/*     */   }
/*     */ 
/*     */   
/*     */   private static MessageDigest createMessageDigest(String digAlg) throws UnsupportedDigestAlgorithmException {
/*     */     try {
/* 238 */       return MessageDigest.getInstance(digAlg);
/* 239 */     } catch (Exception e) {
/* 240 */       throw new UnsupportedDigestAlgorithmException("Unsupported algorithm in HTTP Digest authentication: " + digAlg);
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
/*     */   private Header createDigestHeader(Credentials credentials, HttpRequest request) throws AuthenticationException {
/*     */     MessageDigest digester;
/* 256 */     String digestValue, uri = getParameter("uri");
/* 257 */     String realm = getParameter("realm");
/* 258 */     String nonce = getParameter("nonce");
/* 259 */     String opaque = getParameter("opaque");
/* 260 */     String method = getParameter("methodname");
/* 261 */     String algorithm = getParameter("algorithm");
/*     */     
/* 263 */     if (algorithm == null) {
/* 264 */       algorithm = "MD5";
/*     */     }
/*     */     
/* 267 */     Set<String> qopset = new HashSet<String>(8);
/* 268 */     int qop = -1;
/* 269 */     String qoplist = getParameter("qop");
/* 270 */     if (qoplist != null) {
/* 271 */       StringTokenizer tok = new StringTokenizer(qoplist, ",");
/* 272 */       while (tok.hasMoreTokens()) {
/* 273 */         String variant = tok.nextToken().trim();
/* 274 */         qopset.add(variant.toLowerCase(Locale.ROOT));
/*     */       } 
/* 276 */       if (request instanceof HttpEntityEnclosingRequest && qopset.contains("auth-int")) {
/* 277 */         qop = 1;
/* 278 */       } else if (qopset.contains("auth")) {
/* 279 */         qop = 2;
/*     */       } 
/*     */     } else {
/* 282 */       qop = 0;
/*     */     } 
/*     */     
/* 285 */     if (qop == -1) {
/* 286 */       throw new AuthenticationException("None of the qop methods is supported: " + qoplist);
/*     */     }
/*     */     
/* 289 */     String charset = getParameter("charset");
/* 290 */     if (charset == null) {
/* 291 */       charset = "ISO-8859-1";
/*     */     }
/*     */     
/* 294 */     String digAlg = algorithm;
/* 295 */     if (digAlg.equalsIgnoreCase("MD5-sess")) {
/* 296 */       digAlg = "MD5";
/*     */     }
/*     */ 
/*     */     
/*     */     try {
/* 301 */       digester = createMessageDigest(digAlg);
/* 302 */     } catch (UnsupportedDigestAlgorithmException ex) {
/* 303 */       throw new AuthenticationException("Unsuppported digest algorithm: " + digAlg);
/*     */     } 
/*     */     
/* 306 */     String uname = credentials.getUserPrincipal().getName();
/* 307 */     String pwd = credentials.getPassword();
/*     */     
/* 309 */     if (nonce.equals(this.lastNonce)) {
/* 310 */       this.nounceCount++;
/*     */     } else {
/* 312 */       this.nounceCount = 1L;
/* 313 */       this.cnonce = null;
/* 314 */       this.lastNonce = nonce;
/*     */     } 
/* 316 */     StringBuilder sb = new StringBuilder(256);
/* 317 */     Formatter formatter = new Formatter(sb, Locale.US);
/* 318 */     formatter.format("%08x", new Object[] { Long.valueOf(this.nounceCount) });
/* 319 */     formatter.close();
/* 320 */     String nc = sb.toString();
/*     */     
/* 322 */     if (this.cnonce == null) {
/* 323 */       this.cnonce = createCnonce();
/*     */     }
/*     */     
/* 326 */     this.a1 = null;
/* 327 */     this.a2 = null;
/*     */     
/* 329 */     if (algorithm.equalsIgnoreCase("MD5-sess")) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 335 */       sb.setLength(0);
/* 336 */       sb.append(uname).append(':').append(realm).append(':').append(pwd);
/* 337 */       String checksum = encode(digester.digest(EncodingUtils.getBytes(sb.toString(), charset)));
/* 338 */       sb.setLength(0);
/* 339 */       sb.append(checksum).append(':').append(nonce).append(':').append(this.cnonce);
/* 340 */       this.a1 = sb.toString();
/*     */     } else {
/*     */       
/* 343 */       sb.setLength(0);
/* 344 */       sb.append(uname).append(':').append(realm).append(':').append(pwd);
/* 345 */       this.a1 = sb.toString();
/*     */     } 
/*     */     
/* 348 */     String hasha1 = encode(digester.digest(EncodingUtils.getBytes(this.a1, charset)));
/*     */     
/* 350 */     if (qop == 2) {
/*     */       
/* 352 */       this.a2 = method + ':' + uri;
/* 353 */     } else if (qop == 1) {
/*     */       
/* 355 */       HttpEntity entity = null;
/* 356 */       if (request instanceof HttpEntityEnclosingRequest) {
/* 357 */         entity = ((HttpEntityEnclosingRequest)request).getEntity();
/*     */       }
/* 359 */       if (entity != null && !entity.isRepeatable()) {
/*     */         
/* 361 */         if (qopset.contains("auth")) {
/* 362 */           qop = 2;
/* 363 */           this.a2 = method + ':' + uri;
/*     */         } else {
/* 365 */           throw new AuthenticationException("Qop auth-int cannot be used with a non-repeatable entity");
/*     */         } 
/*     */       } else {
/*     */         
/* 369 */         HttpEntityDigester entityDigester = new HttpEntityDigester(digester);
/*     */         try {
/* 371 */           if (entity != null) {
/* 372 */             entity.writeTo(entityDigester);
/*     */           }
/* 374 */           entityDigester.close();
/* 375 */         } catch (IOException ex) {
/* 376 */           throw new AuthenticationException("I/O error reading entity content", ex);
/*     */         } 
/* 378 */         this.a2 = method + ':' + uri + ':' + encode(entityDigester.getDigest());
/*     */       } 
/*     */     } else {
/* 381 */       this.a2 = method + ':' + uri;
/*     */     } 
/*     */     
/* 384 */     String hasha2 = encode(digester.digest(EncodingUtils.getBytes(this.a2, charset)));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 389 */     if (qop == 0) {
/* 390 */       sb.setLength(0);
/* 391 */       sb.append(hasha1).append(':').append(nonce).append(':').append(hasha2);
/* 392 */       digestValue = sb.toString();
/*     */     } else {
/* 394 */       sb.setLength(0);
/* 395 */       sb.append(hasha1).append(':').append(nonce).append(':').append(nc).append(':').append(this.cnonce).append(':').append((qop == 1) ? "auth-int" : "auth").append(':').append(hasha2);
/*     */ 
/*     */       
/* 398 */       digestValue = sb.toString();
/*     */     } 
/*     */     
/* 401 */     String digest = encode(digester.digest(EncodingUtils.getAsciiBytes(digestValue)));
/*     */     
/* 403 */     CharArrayBuffer buffer = new CharArrayBuffer(128);
/* 404 */     if (isProxy()) {
/* 405 */       buffer.append("Proxy-Authorization");
/*     */     } else {
/* 407 */       buffer.append("Authorization");
/*     */     } 
/* 409 */     buffer.append(": Digest ");
/*     */     
/* 411 */     List<BasicNameValuePair> params = new ArrayList<BasicNameValuePair>(20);
/* 412 */     params.add(new BasicNameValuePair("username", uname));
/* 413 */     params.add(new BasicNameValuePair("realm", realm));
/* 414 */     params.add(new BasicNameValuePair("nonce", nonce));
/* 415 */     params.add(new BasicNameValuePair("uri", uri));
/* 416 */     params.add(new BasicNameValuePair("response", digest));
/*     */     
/* 418 */     if (qop != 0) {
/* 419 */       params.add(new BasicNameValuePair("qop", (qop == 1) ? "auth-int" : "auth"));
/* 420 */       params.add(new BasicNameValuePair("nc", nc));
/* 421 */       params.add(new BasicNameValuePair("cnonce", this.cnonce));
/*     */     } 
/*     */     
/* 424 */     params.add(new BasicNameValuePair("algorithm", algorithm));
/* 425 */     if (opaque != null) {
/* 426 */       params.add(new BasicNameValuePair("opaque", opaque));
/*     */     }
/*     */     
/* 429 */     for (int i = 0; i < params.size(); i++) {
/* 430 */       BasicNameValuePair param = params.get(i);
/* 431 */       if (i > 0) {
/* 432 */         buffer.append(", ");
/*     */       }
/* 434 */       String name = param.getName();
/* 435 */       boolean noQuotes = ("nc".equals(name) || "qop".equals(name) || "algorithm".equals(name));
/*     */       
/* 437 */       BasicHeaderValueFormatter.INSTANCE.formatNameValuePair(buffer, (NameValuePair)param, !noQuotes);
/*     */     } 
/* 439 */     return (Header)new BufferedHeader(buffer);
/*     */   }
/*     */   
/*     */   String getCnonce() {
/* 443 */     return this.cnonce;
/*     */   }
/*     */   
/*     */   String getA1() {
/* 447 */     return this.a1;
/*     */   }
/*     */   
/*     */   String getA2() {
/* 451 */     return this.a2;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static String encode(byte[] binaryData) {
/* 462 */     int n = binaryData.length;
/* 463 */     char[] buffer = new char[n * 2];
/* 464 */     for (int i = 0; i < n; i++) {
/* 465 */       int low = binaryData[i] & 0xF;
/* 466 */       int high = (binaryData[i] & 0xF0) >> 4;
/* 467 */       buffer[i * 2] = HEXADECIMAL[high];
/* 468 */       buffer[i * 2 + 1] = HEXADECIMAL[low];
/*     */     } 
/*     */     
/* 471 */     return new String(buffer);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String createCnonce() {
/* 481 */     SecureRandom rnd = new SecureRandom();
/* 482 */     byte[] tmp = new byte[8];
/* 483 */     rnd.nextBytes(tmp);
/* 484 */     return encode(tmp);
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 489 */     StringBuilder builder = new StringBuilder();
/* 490 */     builder.append("DIGEST [complete=").append(this.complete).append(", nonce=").append(this.lastNonce).append(", nc=").append(this.nounceCount).append("]");
/*     */ 
/*     */ 
/*     */     
/* 494 */     return builder.toString();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\apache\http\impl\auth\DigestScheme.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */