/*     */ package org.apache.http.impl;
/*     */ 
/*     */ import java.io.IOException;
/*     */ import java.net.InetAddress;
/*     */ import java.net.InetSocketAddress;
/*     */ import java.net.Socket;
/*     */ import java.net.SocketAddress;
/*     */ import java.net.SocketException;
/*     */ import org.apache.http.HttpInetConnection;
/*     */ import org.apache.http.impl.io.SocketInputBuffer;
/*     */ import org.apache.http.impl.io.SocketOutputBuffer;
/*     */ import org.apache.http.io.SessionInputBuffer;
/*     */ import org.apache.http.io.SessionOutputBuffer;
/*     */ import org.apache.http.params.HttpParams;
/*     */ import org.apache.http.util.Args;
/*     */ import org.apache.http.util.Asserts;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ @Deprecated
/*     */ public class SocketHttpClientConnection
/*     */   extends AbstractHttpClientConnection
/*     */   implements HttpInetConnection
/*     */ {
/*     */   private volatile boolean open;
/*  61 */   private volatile Socket socket = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void assertNotOpen() {
/*  68 */     Asserts.check(!this.open, "Connection is already open");
/*     */   }
/*     */ 
/*     */   
/*     */   protected void assertOpen() {
/*  73 */     Asserts.check(this.open, "Connection is not open");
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
/*     */   protected SessionInputBuffer createSessionInputBuffer(Socket socket, int buffersize, HttpParams params) throws IOException {
/*  95 */     return (SessionInputBuffer)new SocketInputBuffer(socket, buffersize, params);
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
/*     */   protected SessionOutputBuffer createSessionOutputBuffer(Socket socket, int buffersize, HttpParams params) throws IOException {
/* 117 */     return (SessionOutputBuffer)new SocketOutputBuffer(socket, buffersize, params);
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
/*     */   protected void bind(Socket socket, HttpParams params) throws IOException {
/* 141 */     Args.notNull(socket, "Socket");
/* 142 */     Args.notNull(params, "HTTP parameters");
/* 143 */     this.socket = socket;
/*     */     
/* 145 */     int buffersize = params.getIntParameter("http.socket.buffer-size", -1);
/* 146 */     init(createSessionInputBuffer(socket, buffersize, params), createSessionOutputBuffer(socket, buffersize, params), params);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 151 */     this.open = true;
/*     */   }
/*     */   
/*     */   public boolean isOpen() {
/* 155 */     return this.open;
/*     */   }
/*     */   
/*     */   protected Socket getSocket() {
/* 159 */     return this.socket;
/*     */   }
/*     */   
/*     */   public InetAddress getLocalAddress() {
/* 163 */     if (this.socket != null) {
/* 164 */       return this.socket.getLocalAddress();
/*     */     }
/* 166 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getLocalPort() {
/* 171 */     if (this.socket != null) {
/* 172 */       return this.socket.getLocalPort();
/*     */     }
/* 174 */     return -1;
/*     */   }
/*     */ 
/*     */   
/*     */   public InetAddress getRemoteAddress() {
/* 179 */     if (this.socket != null) {
/* 180 */       return this.socket.getInetAddress();
/*     */     }
/* 182 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getRemotePort() {
/* 187 */     if (this.socket != null) {
/* 188 */       return this.socket.getPort();
/*     */     }
/* 190 */     return -1;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setSocketTimeout(int timeout) {
/* 195 */     assertOpen();
/* 196 */     if (this.socket != null) {
/*     */       try {
/* 198 */         this.socket.setSoTimeout(timeout);
/* 199 */       } catch (SocketException ignore) {}
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getSocketTimeout() {
/* 208 */     if (this.socket != null) {
/*     */       try {
/* 210 */         return this.socket.getSoTimeout();
/* 211 */       } catch (SocketException ignore) {
/* 212 */         return -1;
/*     */       } 
/*     */     }
/* 215 */     return -1;
/*     */   }
/*     */ 
/*     */   
/*     */   public void shutdown() throws IOException {
/* 220 */     this.open = false;
/* 221 */     Socket tmpsocket = this.socket;
/* 222 */     if (tmpsocket != null) {
/* 223 */       tmpsocket.close();
/*     */     }
/*     */   }
/*     */   
/*     */   public void close() throws IOException {
/* 228 */     if (!this.open) {
/*     */       return;
/*     */     }
/* 231 */     this.open = false;
/* 232 */     Socket sock = this.socket;
/*     */     try {
/* 234 */       doFlush();
/*     */       try {
/*     */         try {
/* 237 */           sock.shutdownOutput();
/* 238 */         } catch (IOException ignore) {}
/*     */         
/*     */         try {
/* 241 */           sock.shutdownInput();
/* 242 */         } catch (IOException ignore) {}
/*     */       }
/* 244 */       catch (UnsupportedOperationException ignore) {}
/*     */     }
/*     */     finally {
/*     */       
/* 248 */       sock.close();
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void formatAddress(StringBuilder buffer, SocketAddress socketAddress) {
/* 253 */     if (socketAddress instanceof InetSocketAddress) {
/* 254 */       InetSocketAddress addr = (InetSocketAddress)socketAddress;
/* 255 */       buffer.append((addr.getAddress() != null) ? addr.getAddress().getHostAddress() : addr.getAddress()).append(':').append(addr.getPort());
/*     */     
/*     */     }
/*     */     else {
/*     */       
/* 260 */       buffer.append(socketAddress);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 266 */     if (this.socket != null) {
/* 267 */       StringBuilder buffer = new StringBuilder();
/* 268 */       SocketAddress remoteAddress = this.socket.getRemoteSocketAddress();
/* 269 */       SocketAddress localAddress = this.socket.getLocalSocketAddress();
/* 270 */       if (remoteAddress != null && localAddress != null) {
/* 271 */         formatAddress(buffer, localAddress);
/* 272 */         buffer.append("<->");
/* 273 */         formatAddress(buffer, remoteAddress);
/*     */       } 
/* 275 */       return buffer.toString();
/*     */     } 
/* 277 */     return super.toString();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\apache\http\impl\SocketHttpClientConnection.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */