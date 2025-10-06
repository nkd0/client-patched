/*     */ package org.apache.http.entity;
/*     */ 
/*     */ import java.io.ByteArrayInputStream;
/*     */ import java.io.ByteArrayOutputStream;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.io.ObjectOutputStream;
/*     */ import java.io.OutputStream;
/*     */ import java.io.Serializable;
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
/*     */ public class SerializableEntity
/*     */   extends AbstractHttpEntity
/*     */ {
/*     */   private byte[] objSer;
/*     */   private Serializable objRef;
/*     */   
/*     */   public SerializableEntity(Serializable ser, boolean bufferize) throws IOException {
/*  64 */     Args.notNull(ser, "Source object");
/*  65 */     if (bufferize) {
/*  66 */       createBytes(ser);
/*     */     } else {
/*  68 */       this.objRef = ser;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public SerializableEntity(Serializable ser) {
/*  77 */     Args.notNull(ser, "Source object");
/*  78 */     this.objRef = ser;
/*     */   }
/*     */   
/*     */   private void createBytes(Serializable ser) throws IOException {
/*  82 */     ByteArrayOutputStream baos = new ByteArrayOutputStream();
/*  83 */     ObjectOutputStream out = new ObjectOutputStream(baos);
/*  84 */     out.writeObject(ser);
/*  85 */     out.flush();
/*  86 */     this.objSer = baos.toByteArray();
/*     */   }
/*     */ 
/*     */   
/*     */   public InputStream getContent() throws IOException, IllegalStateException {
/*  91 */     if (this.objSer == null) {
/*  92 */       createBytes(this.objRef);
/*     */     }
/*  94 */     return new ByteArrayInputStream(this.objSer);
/*     */   }
/*     */ 
/*     */   
/*     */   public long getContentLength() {
/*  99 */     if (this.objSer == null) {
/* 100 */       return -1L;
/*     */     }
/* 102 */     return this.objSer.length;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isRepeatable() {
/* 108 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isStreaming() {
/* 113 */     return (this.objSer == null);
/*     */   }
/*     */ 
/*     */   
/*     */   public void writeTo(OutputStream outstream) throws IOException {
/* 118 */     Args.notNull(outstream, "Output stream");
/* 119 */     if (this.objSer == null) {
/* 120 */       ObjectOutputStream out = new ObjectOutputStream(outstream);
/* 121 */       out.writeObject(this.objRef);
/* 122 */       out.flush();
/*     */     } else {
/* 124 */       outstream.write(this.objSer);
/* 125 */       outstream.flush();
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\apache\http\entity\SerializableEntity.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */