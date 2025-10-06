/*     */ package org.schwering.irc.lib;
/*     */ 
/*     */ import com.sun.net.ssl.SSLContext;
/*     */ import com.sun.net.ssl.TrustManager;
/*     */ import com.sun.net.ssl.internal.ssl.Provider;
/*     */ import java.io.IOException;
/*     */ import java.io.PrintWriter;
/*     */ import java.io.StringWriter;
/*     */ import java.net.SocketException;
/*     */ import java.security.Provider;
/*     */ import java.security.Security;
/*     */ import java.util.Vector;
/*     */ import javax.net.ssl.SSLException;
/*     */ import javax.net.ssl.SSLSocket;
/*     */ import javax.net.ssl.SSLSocketFactory;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class SSLIRCConnection
/*     */   extends IRCConnection
/*     */ {
/* 114 */   private Vector trustManagers = new Vector(1);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public SSLIRCConnection(String host, int[] ports, String pass, String nick, String username, String realname) {
/* 150 */     super(host, ports, pass, nick, username, realname);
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public SSLIRCConnection(String host, int portMin, int portMax, String pass, String nick, String username, String realname) {
/* 188 */     super(host, portMin, portMax, pass, nick, username, realname);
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
/*     */   
/*     */   public void connect() throws IOException {
/* 212 */     if (this.level != 0)
/* 213 */       throw new SocketException("Socket closed or already open (" + this.level + ")"); 
/* 214 */     IOException exception = null;
/* 215 */     SSLSocketFactory sf = null;
/* 216 */     SSLSocket s = null;
/* 217 */     for (int i = 0; i < this.ports.length && s == null; i++) {
/*     */       try {
/* 219 */         if (sf == null)
/* 220 */           sf = getSocketFactory(); 
/* 221 */         s = (SSLSocket)sf.createSocket(this.host, this.ports[i]);
/* 222 */         s.startHandshake();
/* 223 */         exception = null;
/* 224 */       } catch (IOException exc) {
/* 225 */         if (s != null)
/* 226 */           s.close(); 
/* 227 */         s = null;
/* 228 */         exception = exc;
/*     */       } 
/*     */     } 
/* 231 */     if (exception != null) {
/* 232 */       throw exception;
/*     */     }
/* 234 */     prepare(s);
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
/*     */   private SSLSocketFactory getSocketFactory() throws SSLException {
/* 255 */     if (this.trustManagers.size() == 0)
/* 256 */       addTrustManager((TrustManager)new SSLDefaultTrustManager()); 
/*     */     try {
/* 258 */       Security.addProvider((Provider)new Provider());
/* 259 */       SSLContext context = SSLContext.getInstance("SSL");
/* 260 */       context.init(null, getTrustManagers(), null);
/* 261 */       SSLSocketFactory socketFactory = context.getSocketFactory();
/* 262 */       return socketFactory;
/* 263 */     } catch (Exception exc) {
/* 264 */       StringWriter sw = new StringWriter();
/* 265 */       PrintWriter pw = new PrintWriter(sw);
/* 266 */       exc.printStackTrace(pw);
/* 267 */       pw.close();
/* 268 */       throw new SSLException("Exception while preparing the SSLSocket:\n---\n" + 
/* 269 */           sw.toString() + "---");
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
/*     */   
/*     */   public void addTrustManager(TrustManager trustManager) {
/* 285 */     this.trustManagers.add(trustManager);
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
/*     */   public boolean removeTrustManager(TrustManager trustManager) {
/* 302 */     return this.trustManagers.remove(trustManager);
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
/*     */   public TrustManager[] getTrustManagers() {
/* 321 */     TrustManager[] tm = new TrustManager[this.trustManagers.size()];
/* 322 */     this.trustManagers.copyInto((Object[])tm);
/* 323 */     return tm;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\schwering\irc\lib\SSLIRCConnection.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */