/*     */ package org.apache.http.impl.auth;
/*     */ 
/*     */ import java.net.InetAddress;
/*     */ import java.net.UnknownHostException;
/*     */ import org.apache.commons.codec.binary.Base64;
/*     */ import org.apache.commons.logging.Log;
/*     */ import org.apache.commons.logging.LogFactory;
/*     */ import org.apache.http.Header;
/*     */ import org.apache.http.HttpHost;
/*     */ import org.apache.http.HttpRequest;
/*     */ import org.apache.http.auth.AuthenticationException;
/*     */ import org.apache.http.auth.Credentials;
/*     */ import org.apache.http.auth.InvalidCredentialsException;
/*     */ import org.apache.http.auth.KerberosCredentials;
/*     */ import org.apache.http.auth.MalformedChallengeException;
/*     */ import org.apache.http.conn.routing.HttpRoute;
/*     */ import org.apache.http.message.BufferedHeader;
/*     */ import org.apache.http.protocol.HttpContext;
/*     */ import org.apache.http.util.Args;
/*     */ import org.apache.http.util.CharArrayBuffer;
/*     */ import org.ietf.jgss.GSSContext;
/*     */ import org.ietf.jgss.GSSCredential;
/*     */ import org.ietf.jgss.GSSException;
/*     */ import org.ietf.jgss.GSSManager;
/*     */ import org.ietf.jgss.GSSName;
/*     */ import org.ietf.jgss.Oid;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public abstract class GGSSchemeBase
/*     */   extends AuthSchemeBase
/*     */ {
/*     */   enum State
/*     */   {
/*  63 */     UNINITIATED,
/*  64 */     CHALLENGE_RECEIVED,
/*  65 */     TOKEN_GENERATED,
/*  66 */     FAILED;
/*     */   }
/*     */   
/*  69 */   private final Log log = LogFactory.getLog(getClass());
/*     */   
/*     */   private final Base64 base64codec;
/*     */   
/*     */   private final boolean stripPort;
/*     */   
/*     */   private final boolean useCanonicalHostname;
/*     */   
/*     */   private State state;
/*     */   
/*     */   private byte[] token;
/*     */ 
/*     */   
/*     */   GGSSchemeBase(boolean stripPort, boolean useCanonicalHostname) {
/*  83 */     this.base64codec = new Base64(0);
/*  84 */     this.stripPort = stripPort;
/*  85 */     this.useCanonicalHostname = useCanonicalHostname;
/*  86 */     this.state = State.UNINITIATED;
/*     */   }
/*     */   
/*     */   GGSSchemeBase(boolean stripPort) {
/*  90 */     this(stripPort, true);
/*     */   }
/*     */   
/*     */   GGSSchemeBase() {
/*  94 */     this(true, true);
/*     */   }
/*     */   
/*     */   protected GSSManager getManager() {
/*  98 */     return GSSManager.getInstance();
/*     */   }
/*     */ 
/*     */   
/*     */   protected byte[] generateGSSToken(byte[] input, Oid oid, String authServer) throws GSSException {
/* 103 */     return generateGSSToken(input, oid, authServer, (Credentials)null);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected byte[] generateGSSToken(byte[] input, Oid oid, String authServer, Credentials credentials) throws GSSException {
/*     */     GSSCredential gssCredential;
/* 112 */     GSSManager manager = getManager();
/* 113 */     GSSName serverName = manager.createName("HTTP@" + authServer, GSSName.NT_HOSTBASED_SERVICE);
/*     */ 
/*     */     
/* 116 */     if (credentials instanceof KerberosCredentials) {
/* 117 */       gssCredential = ((KerberosCredentials)credentials).getGSSCredential();
/*     */     } else {
/* 119 */       gssCredential = null;
/*     */     } 
/*     */     
/* 122 */     GSSContext gssContext = createGSSContext(manager, oid, serverName, gssCredential);
/* 123 */     if (input != null) {
/* 124 */       return gssContext.initSecContext(input, 0, input.length);
/*     */     }
/* 126 */     return gssContext.initSecContext(new byte[0], 0, 0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   GSSContext createGSSContext(GSSManager manager, Oid oid, GSSName serverName, GSSCredential gssCredential) throws GSSException {
/* 135 */     GSSContext gssContext = manager.createContext(serverName.canonicalize(oid), oid, gssCredential, 0);
/*     */     
/* 137 */     gssContext.requestMutualAuth(true);
/* 138 */     return gssContext;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @Deprecated
/*     */   protected byte[] generateToken(byte[] input, String authServer) throws GSSException {
/* 145 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected byte[] generateToken(byte[] input, String authServer, Credentials credentials) throws GSSException {
/* 155 */     return generateToken(input, authServer);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isComplete() {
/* 160 */     return (this.state == State.TOKEN_GENERATED || this.state == State.FAILED);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Deprecated
/*     */   public Header authenticate(Credentials credentials, HttpRequest request) throws AuthenticationException {
/* 172 */     return authenticate(credentials, request, (HttpContext)null);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Header authenticate(Credentials credentials, HttpRequest request, HttpContext context) throws AuthenticationException {
/*     */     String tokenstr;
/*     */     CharArrayBuffer buffer;
/* 180 */     Args.notNull(request, "HTTP request");
/* 181 */     switch (this.state) {
/*     */       case UNINITIATED:
/* 183 */         throw new AuthenticationException(getSchemeName() + " authentication has not been initiated");
/*     */       case FAILED:
/* 185 */         throw new AuthenticationException(getSchemeName() + " authentication has failed");
/*     */       case CHALLENGE_RECEIVED:
/*     */         try {
/* 188 */           HttpHost host; String authServer; HttpRoute route = (HttpRoute)context.getAttribute("http.route");
/* 189 */           if (route == null) {
/* 190 */             throw new AuthenticationException("Connection route is not available");
/*     */           }
/*     */           
/* 193 */           if (isProxy()) {
/* 194 */             host = route.getProxyHost();
/* 195 */             if (host == null) {
/* 196 */               host = route.getTargetHost();
/*     */             }
/*     */           } else {
/* 199 */             host = route.getTargetHost();
/*     */           } 
/*     */           
/* 202 */           String hostname = host.getHostName();
/*     */           
/* 204 */           if (this.useCanonicalHostname) {
/*     */             
/*     */             try {
/*     */ 
/*     */ 
/*     */               
/* 210 */               hostname = resolveCanonicalHostname(hostname);
/* 211 */             } catch (UnknownHostException ignore) {}
/*     */           }
/*     */           
/* 214 */           if (this.stripPort) {
/* 215 */             authServer = hostname;
/*     */           } else {
/* 217 */             authServer = hostname + ":" + host.getPort();
/*     */           } 
/*     */           
/* 220 */           if (this.log.isDebugEnabled()) {
/* 221 */             this.log.debug("init " + authServer);
/*     */           }
/* 223 */           this.token = generateToken(this.token, authServer, credentials);
/* 224 */           this.state = State.TOKEN_GENERATED;
/* 225 */         } catch (GSSException gsse) {
/* 226 */           this.state = State.FAILED;
/* 227 */           if (gsse.getMajor() == 9 || gsse.getMajor() == 8)
/*     */           {
/* 229 */             throw new InvalidCredentialsException(gsse.getMessage(), gsse);
/*     */           }
/* 231 */           if (gsse.getMajor() == 13) {
/* 232 */             throw new InvalidCredentialsException(gsse.getMessage(), gsse);
/*     */           }
/* 234 */           if (gsse.getMajor() == 10 || gsse.getMajor() == 19 || gsse.getMajor() == 20)
/*     */           {
/*     */             
/* 237 */             throw new AuthenticationException(gsse.getMessage(), gsse);
/*     */           }
/*     */           
/* 240 */           throw new AuthenticationException(gsse.getMessage());
/*     */         } 
/*     */       case TOKEN_GENERATED:
/* 243 */         tokenstr = new String(this.base64codec.encode(this.token));
/* 244 */         if (this.log.isDebugEnabled()) {
/* 245 */           this.log.debug("Sending response '" + tokenstr + "' back to the auth server");
/*     */         }
/* 247 */         buffer = new CharArrayBuffer(32);
/* 248 */         if (isProxy()) {
/* 249 */           buffer.append("Proxy-Authorization");
/*     */         } else {
/* 251 */           buffer.append("Authorization");
/*     */         } 
/* 253 */         buffer.append(": Negotiate ");
/* 254 */         buffer.append(tokenstr);
/* 255 */         return (Header)new BufferedHeader(buffer);
/*     */     } 
/* 257 */     throw new IllegalStateException("Illegal state: " + this.state);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void parseChallenge(CharArrayBuffer buffer, int beginIndex, int endIndex) throws MalformedChallengeException {
/* 265 */     String challenge = buffer.substringTrimmed(beginIndex, endIndex);
/* 266 */     if (this.log.isDebugEnabled()) {
/* 267 */       this.log.debug("Received challenge '" + challenge + "' from the auth server");
/*     */     }
/* 269 */     if (this.state == State.UNINITIATED) {
/* 270 */       this.token = Base64.decodeBase64(challenge.getBytes());
/* 271 */       this.state = State.CHALLENGE_RECEIVED;
/*     */     } else {
/* 273 */       this.log.debug("Authentication already attempted");
/* 274 */       this.state = State.FAILED;
/*     */     } 
/*     */   }
/*     */   
/*     */   private String resolveCanonicalHostname(String host) throws UnknownHostException {
/* 279 */     InetAddress in = InetAddress.getByName(host);
/* 280 */     String canonicalServer = in.getCanonicalHostName();
/* 281 */     if (in.getHostAddress().contentEquals(canonicalServer)) {
/* 282 */       return host;
/*     */     }
/* 284 */     return canonicalServer;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\apache\http\impl\auth\GGSSchemeBase.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */