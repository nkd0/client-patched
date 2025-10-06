/*     */ package org.apache.http.impl.execchain;
/*     */ 
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.io.OutputStream;
/*     */ import java.net.SocketException;
/*     */ import org.apache.http.HttpEntity;
/*     */ import org.apache.http.HttpResponse;
/*     */ import org.apache.http.conn.EofSensorInputStream;
/*     */ import org.apache.http.conn.EofSensorWatcher;
/*     */ import org.apache.http.entity.HttpEntityWrapper;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class ResponseEntityProxy
/*     */   extends HttpEntityWrapper
/*     */   implements EofSensorWatcher
/*     */ {
/*     */   private final ConnectionHolder connHolder;
/*     */   
/*     */   public static void enchance(HttpResponse response, ConnectionHolder connHolder) {
/*  51 */     HttpEntity entity = response.getEntity();
/*  52 */     if (entity != null && entity.isStreaming() && connHolder != null) {
/*  53 */       response.setEntity((HttpEntity)new ResponseEntityProxy(entity, connHolder));
/*     */     }
/*     */   }
/*     */   
/*     */   ResponseEntityProxy(HttpEntity entity, ConnectionHolder connHolder) {
/*  58 */     super(entity);
/*  59 */     this.connHolder = connHolder;
/*     */   }
/*     */   
/*     */   private void cleanup() throws IOException {
/*  63 */     if (this.connHolder != null) {
/*  64 */       this.connHolder.close();
/*     */     }
/*     */   }
/*     */   
/*     */   private void abortConnection() throws IOException {
/*  69 */     if (this.connHolder != null) {
/*  70 */       this.connHolder.abortConnection();
/*     */     }
/*     */   }
/*     */   
/*     */   public void releaseConnection() throws IOException {
/*  75 */     if (this.connHolder != null) {
/*  76 */       this.connHolder.releaseConnection();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isRepeatable() {
/*  82 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public InputStream getContent() throws IOException {
/*  87 */     return (InputStream)new EofSensorInputStream(this.wrappedEntity.getContent(), this);
/*     */   }
/*     */ 
/*     */   
/*     */   @Deprecated
/*     */   public void consumeContent() throws IOException {
/*  93 */     releaseConnection();
/*     */   }
/*     */ 
/*     */   
/*     */   public void writeTo(OutputStream outstream) throws IOException {
/*     */     try {
/*  99 */       if (outstream != null) {
/* 100 */         this.wrappedEntity.writeTo(outstream);
/*     */       }
/* 102 */       releaseConnection();
/* 103 */     } catch (IOException ex) {
/* 104 */       abortConnection();
/* 105 */       throw ex;
/* 106 */     } catch (RuntimeException ex) {
/* 107 */       abortConnection();
/* 108 */       throw ex;
/*     */     } finally {
/* 110 */       cleanup();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean eofDetected(InputStream wrapped) throws IOException {
/*     */     try {
/* 119 */       if (wrapped != null) {
/* 120 */         wrapped.close();
/*     */       }
/* 122 */       releaseConnection();
/* 123 */     } catch (IOException ex) {
/* 124 */       abortConnection();
/* 125 */       throw ex;
/* 126 */     } catch (RuntimeException ex) {
/* 127 */       abortConnection();
/* 128 */       throw ex;
/*     */     } finally {
/* 130 */       cleanup();
/*     */     } 
/* 132 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean streamClosed(InputStream wrapped) throws IOException {
/*     */     try {
/* 138 */       boolean open = (this.connHolder != null && !this.connHolder.isReleased());
/*     */ 
/*     */       
/*     */       try {
/* 142 */         if (wrapped != null) {
/* 143 */           wrapped.close();
/*     */         }
/* 145 */         releaseConnection();
/* 146 */       } catch (SocketException ex) {
/* 147 */         if (open) {
/* 148 */           throw ex;
/*     */         }
/*     */       } 
/* 151 */     } catch (IOException ex) {
/* 152 */       abortConnection();
/* 153 */       throw ex;
/* 154 */     } catch (RuntimeException ex) {
/* 155 */       abortConnection();
/* 156 */       throw ex;
/*     */     } finally {
/* 158 */       cleanup();
/*     */     } 
/* 160 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean streamAbort(InputStream wrapped) throws IOException {
/* 165 */     cleanup();
/* 166 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 171 */     StringBuilder sb = new StringBuilder("ResponseEntityProxy{");
/* 172 */     sb.append(this.wrappedEntity);
/* 173 */     sb.append('}');
/* 174 */     return sb.toString();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\apache\http\impl\execchain\ResponseEntityProxy.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */