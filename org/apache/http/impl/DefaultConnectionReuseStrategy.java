/*     */ package org.apache.http.impl;
/*     */ 
/*     */ import org.apache.http.ConnectionReuseStrategy;
/*     */ import org.apache.http.Header;
/*     */ import org.apache.http.HeaderIterator;
/*     */ import org.apache.http.HttpRequest;
/*     */ import org.apache.http.HttpResponse;
/*     */ import org.apache.http.HttpVersion;
/*     */ import org.apache.http.ParseException;
/*     */ import org.apache.http.ProtocolVersion;
/*     */ import org.apache.http.TokenIterator;
/*     */ import org.apache.http.annotation.Contract;
/*     */ import org.apache.http.annotation.ThreadingBehavior;
/*     */ import org.apache.http.message.BasicTokenIterator;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ @Contract(threading = ThreadingBehavior.IMMUTABLE)
/*     */ public class DefaultConnectionReuseStrategy
/*     */   implements ConnectionReuseStrategy
/*     */ {
/*  70 */   public static final DefaultConnectionReuseStrategy INSTANCE = new DefaultConnectionReuseStrategy();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean keepAlive(HttpResponse response, HttpContext context) {
/*  80 */     Args.notNull(response, "HTTP response");
/*  81 */     Args.notNull(context, "HTTP context");
/*     */     
/*  83 */     HttpRequest request = (HttpRequest)context.getAttribute("http.request");
/*  84 */     if (request != null) {
/*     */       try {
/*  86 */         BasicTokenIterator basicTokenIterator = new BasicTokenIterator(request.headerIterator("Connection"));
/*  87 */         while (basicTokenIterator.hasNext()) {
/*  88 */           String token = basicTokenIterator.nextToken();
/*  89 */           if ("Close".equalsIgnoreCase(token)) {
/*  90 */             return false;
/*     */           }
/*     */         } 
/*  93 */       } catch (ParseException px) {
/*     */         
/*  95 */         return false;
/*     */       } 
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 101 */     ProtocolVersion ver = response.getStatusLine().getProtocolVersion();
/* 102 */     Header teh = response.getFirstHeader("Transfer-Encoding");
/* 103 */     if (teh != null) {
/* 104 */       if (!"chunked".equalsIgnoreCase(teh.getValue())) {
/* 105 */         return false;
/*     */       }
/*     */     }
/* 108 */     else if (canResponseHaveBody(request, response)) {
/* 109 */       Header[] clhs = response.getHeaders("Content-Length");
/*     */       
/* 111 */       if (clhs.length == 1) {
/* 112 */         Header clh = clhs[0];
/*     */         try {
/* 114 */           int contentLen = Integer.parseInt(clh.getValue());
/* 115 */           if (contentLen < 0) {
/* 116 */             return false;
/*     */           }
/* 118 */         } catch (NumberFormatException ex) {
/* 119 */           return false;
/*     */         } 
/*     */       } else {
/* 122 */         return false;
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 130 */     HeaderIterator headerIterator = response.headerIterator("Connection");
/* 131 */     if (!headerIterator.hasNext()) {
/* 132 */       headerIterator = response.headerIterator("Proxy-Connection");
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 158 */     if (headerIterator.hasNext()) {
/*     */       try {
/* 160 */         BasicTokenIterator basicTokenIterator = new BasicTokenIterator(headerIterator);
/* 161 */         boolean keepalive = false;
/* 162 */         while (basicTokenIterator.hasNext()) {
/* 163 */           String token = basicTokenIterator.nextToken();
/* 164 */           if ("Close".equalsIgnoreCase(token))
/* 165 */             return false; 
/* 166 */           if ("Keep-Alive".equalsIgnoreCase(token))
/*     */           {
/* 168 */             keepalive = true;
/*     */           }
/*     */         } 
/* 171 */         if (keepalive) {
/* 172 */           return true;
/*     */         
/*     */         }
/*     */       }
/* 176 */       catch (ParseException px) {
/*     */         
/* 178 */         return false;
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/* 183 */     return !ver.lessEquals((ProtocolVersion)HttpVersion.HTTP_1_0);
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
/*     */   protected TokenIterator createTokenIterator(HeaderIterator hit) {
/* 197 */     return (TokenIterator)new BasicTokenIterator(hit);
/*     */   }
/*     */   
/*     */   private boolean canResponseHaveBody(HttpRequest request, HttpResponse response) {
/* 201 */     if (request != null && request.getRequestLine().getMethod().equalsIgnoreCase("HEAD")) {
/* 202 */       return false;
/*     */     }
/* 204 */     int status = response.getStatusLine().getStatusCode();
/* 205 */     return (status >= 200 && status != 204 && status != 304 && status != 205);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\apache\http\impl\DefaultConnectionReuseStrategy.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */