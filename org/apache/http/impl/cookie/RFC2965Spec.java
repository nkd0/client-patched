/*     */ package org.apache.http.impl.cookie;
/*     */ 
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import java.util.Locale;
/*     */ import java.util.Map;
/*     */ import org.apache.http.Header;
/*     */ import org.apache.http.HeaderElement;
/*     */ import org.apache.http.NameValuePair;
/*     */ import org.apache.http.annotation.Contract;
/*     */ import org.apache.http.annotation.Obsolete;
/*     */ import org.apache.http.annotation.ThreadingBehavior;
/*     */ import org.apache.http.cookie.ClientCookie;
/*     */ import org.apache.http.cookie.CommonCookieAttributeHandler;
/*     */ import org.apache.http.cookie.Cookie;
/*     */ import org.apache.http.cookie.CookieAttributeHandler;
/*     */ import org.apache.http.cookie.CookieOrigin;
/*     */ import org.apache.http.cookie.CookieRestrictionViolationException;
/*     */ import org.apache.http.cookie.MalformedCookieException;
/*     */ import org.apache.http.message.BufferedHeader;
/*     */ import org.apache.http.util.Args;
/*     */ import org.apache.http.util.CharArrayBuffer;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ @Obsolete
/*     */ @Contract(threading = ThreadingBehavior.SAFE)
/*     */ public class RFC2965Spec
/*     */   extends RFC2109Spec
/*     */ {
/*     */   public RFC2965Spec() {
/*  70 */     this((String[])null, false);
/*     */   }
/*     */   
/*     */   public RFC2965Spec(String[] datepatterns, boolean oneHeader) {
/*  74 */     super(oneHeader, new CommonCookieAttributeHandler[] { new RFC2965VersionAttributeHandler(), new BasicPathHandler()
/*     */           {
/*     */ 
/*     */ 
/*     */             
/*     */             public void validate(Cookie cookie, CookieOrigin origin) throws MalformedCookieException
/*     */             {
/*  81 */               if (!match(cookie, origin)) {
/*  82 */                 throw new CookieRestrictionViolationException("Illegal 'path' attribute \"" + cookie.getPath() + "\". Path of origin: \"" + origin.getPath() + "\"");
/*     */               }
/*     */             }
/*     */           }, new RFC2965DomainAttributeHandler(), new RFC2965PortAttributeHandler(), new BasicMaxAgeHandler(), new BasicSecureHandler(), new BasicCommentHandler(), new BasicExpiresHandler((datepatterns != null) ? (String[])datepatterns.clone() : DATE_PATTERNS), new RFC2965CommentUrlAttributeHandler(), new RFC2965DiscardAttributeHandler() });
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
/*     */   RFC2965Spec(boolean oneHeader, CommonCookieAttributeHandler... handlers) {
/* 102 */     super(oneHeader, handlers);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Cookie> parse(Header header, CookieOrigin origin) throws MalformedCookieException {
/* 109 */     Args.notNull(header, "Header");
/* 110 */     Args.notNull(origin, "Cookie origin");
/* 111 */     if (!header.getName().equalsIgnoreCase("Set-Cookie2")) {
/* 112 */       throw new MalformedCookieException("Unrecognized cookie header '" + header.toString() + "'");
/*     */     }
/*     */     
/* 115 */     HeaderElement[] elems = header.getElements();
/* 116 */     return createCookies(elems, adjustEffectiveHost(origin));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected List<Cookie> parse(HeaderElement[] elems, CookieOrigin origin) throws MalformedCookieException {
/* 123 */     return createCookies(elems, adjustEffectiveHost(origin));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private List<Cookie> createCookies(HeaderElement[] elems, CookieOrigin origin) throws MalformedCookieException {
/* 129 */     List<Cookie> cookies = new ArrayList<Cookie>(elems.length);
/* 130 */     for (HeaderElement headerelement : elems) {
/* 131 */       String name = headerelement.getName();
/* 132 */       String value = headerelement.getValue();
/* 133 */       if (name == null || name.isEmpty()) {
/* 134 */         throw new MalformedCookieException("Cookie name may not be empty");
/*     */       }
/*     */       
/* 137 */       BasicClientCookie2 cookie = new BasicClientCookie2(name, value);
/* 138 */       cookie.setPath(getDefaultPath(origin));
/* 139 */       cookie.setDomain(getDefaultDomain(origin));
/* 140 */       cookie.setPorts(new int[] { origin.getPort() });
/*     */       
/* 142 */       NameValuePair[] attribs = headerelement.getParameters();
/*     */ 
/*     */ 
/*     */       
/* 146 */       Map<String, NameValuePair> attribmap = new HashMap<String, NameValuePair>(attribs.length);
/*     */       
/* 148 */       for (int j = attribs.length - 1; j >= 0; j--) {
/* 149 */         NameValuePair param = attribs[j];
/* 150 */         attribmap.put(param.getName().toLowerCase(Locale.ROOT), param);
/*     */       } 
/* 152 */       for (Map.Entry<String, NameValuePair> entry : attribmap.entrySet()) {
/* 153 */         NameValuePair attrib = entry.getValue();
/* 154 */         String s = attrib.getName().toLowerCase(Locale.ROOT);
/*     */         
/* 156 */         cookie.setAttribute(s, attrib.getValue());
/*     */         
/* 158 */         CookieAttributeHandler handler = findAttribHandler(s);
/* 159 */         if (handler != null) {
/* 160 */           handler.parse(cookie, attrib.getValue());
/*     */         }
/*     */       } 
/* 163 */       cookies.add(cookie);
/*     */     } 
/* 165 */     return cookies;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void validate(Cookie cookie, CookieOrigin origin) throws MalformedCookieException {
/* 171 */     Args.notNull(cookie, "Cookie");
/* 172 */     Args.notNull(origin, "Cookie origin");
/* 173 */     super.validate(cookie, adjustEffectiveHost(origin));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean match(Cookie cookie, CookieOrigin origin) {
/* 178 */     Args.notNull(cookie, "Cookie");
/* 179 */     Args.notNull(origin, "Cookie origin");
/* 180 */     return super.match(cookie, adjustEffectiveHost(origin));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void formatCookieAsVer(CharArrayBuffer buffer, Cookie cookie, int version) {
/* 189 */     super.formatCookieAsVer(buffer, cookie, version);
/*     */     
/* 191 */     if (cookie instanceof ClientCookie) {
/*     */       
/* 193 */       String s = ((ClientCookie)cookie).getAttribute("port");
/* 194 */       if (s != null) {
/* 195 */         buffer.append("; $Port");
/* 196 */         buffer.append("=\"");
/* 197 */         if (!s.trim().isEmpty()) {
/* 198 */           int[] ports = cookie.getPorts();
/* 199 */           if (ports != null) {
/* 200 */             int len = ports.length;
/* 201 */             for (int i = 0; i < len; i++) {
/* 202 */               if (i > 0) {
/* 203 */                 buffer.append(",");
/*     */               }
/* 205 */               buffer.append(Integer.toString(ports[i]));
/*     */             } 
/*     */           } 
/*     */         } 
/* 209 */         buffer.append("\"");
/*     */       } 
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
/*     */   private static CookieOrigin adjustEffectiveHost(CookieOrigin origin) {
/* 225 */     String host = origin.getHost();
/*     */ 
/*     */ 
/*     */     
/* 229 */     boolean isLocalHost = true;
/* 230 */     for (int i = 0; i < host.length(); i++) {
/* 231 */       char ch = host.charAt(i);
/* 232 */       if (ch == '.' || ch == ':') {
/* 233 */         isLocalHost = false;
/*     */         break;
/*     */       } 
/*     */     } 
/* 237 */     if (isLocalHost) {
/* 238 */       host = host + ".local";
/* 239 */       return new CookieOrigin(host, origin.getPort(), origin.getPath(), origin.isSecure());
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 245 */     return origin;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getVersion() {
/* 251 */     return 1;
/*     */   }
/*     */ 
/*     */   
/*     */   public Header getVersionHeader() {
/* 256 */     CharArrayBuffer buffer = new CharArrayBuffer(40);
/* 257 */     buffer.append("Cookie2");
/* 258 */     buffer.append(": ");
/* 259 */     buffer.append("$Version=");
/* 260 */     buffer.append(Integer.toString(getVersion()));
/* 261 */     return (Header)new BufferedHeader(buffer);
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 266 */     return "rfc2965";
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\apache\http\impl\cookie\RFC2965Spec.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */