/*     */ package org.schwering.irc.lib.ssl;
/*     */ 
/*     */ import java.io.IOException;
/*     */ import java.net.SocketException;
/*     */ import java.util.Vector;
/*     */ import javax.net.ssl.SSLSocket;
/*     */ import javax.net.ssl.SSLSocketFactory;
/*     */ import org.schwering.irc.lib.IRCConnection;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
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
/* 103 */   public static String protocol = "SSL";
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 108 */   private Vector trustManagers = new Vector(1);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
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
/* 144 */     super(host, ports, pass, nick, username, realname);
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
/* 182 */     super(host, portMin, portMax, pass, nick, username, realname);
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
/*     */   public void connect() throws IOException {
/* 214 */     if (this.level != 0)
/* 215 */       throw new SocketException("Socket closed or already open (" + this.level + ")"); 
/* 216 */     IOException exception = null;
/* 217 */     if (this.trustManagers.size() == 0)
/* 218 */       addTrustManager(new SSLDefaultTrustManager()); 
/* 219 */     SSLSocketFactory sf = null;
/* 220 */     SSLSocket s = null;
/* 221 */     for (int i = 0; i < this.ports.length && s == null; i++) {
/*     */       try {
/* 223 */         if (sf == null)
/* 224 */           sf = SSLSocketFactoryFactory.createSSLSocketFactory(getTrustManagers()); 
/* 225 */         s = (SSLSocket)sf.createSocket(this.host, this.ports[i]);
/* 226 */         s.startHandshake();
/* 227 */         exception = null;
/* 228 */       } catch (SSLNotSupportedException exc) {
/* 229 */         if (s != null)
/* 230 */           s.close(); 
/* 231 */         s = null;
/* 232 */         throw exc;
/* 233 */       } catch (IOException exc) {
/* 234 */         if (s != null)
/* 235 */           s.close(); 
/* 236 */         s = null;
/* 237 */         exception = exc;
/*     */       } 
/*     */     } 
/* 240 */     if (exception != null) {
/* 241 */       throw exception;
/*     */     }
/* 243 */     prepare(s);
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
/*     */   public void addTrustManager(SSLTrustManager trustManager) {
/* 256 */     this.trustManagers.add(trustManager);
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
/*     */   public boolean removeTrustManager(SSLTrustManager trustManager) {
/* 270 */     return this.trustManagers.remove(trustManager);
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
/*     */   public SSLTrustManager[] getTrustManagers() {
/* 286 */     SSLTrustManager[] tm = new SSLTrustManager[this.trustManagers.size()];
/* 287 */     this.trustManagers.copyInto((Object[])tm);
/* 288 */     return tm;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\schwering\irc\lib\ssl\SSLIRCConnection.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */