/*     */ package org.apache.http.client.protocol;
/*     */ 
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.util.Locale;
/*     */ import java.util.zip.GZIPInputStream;
/*     */ import org.apache.http.Header;
/*     */ import org.apache.http.HeaderElement;
/*     */ import org.apache.http.HttpEntity;
/*     */ import org.apache.http.HttpException;
/*     */ import org.apache.http.HttpResponse;
/*     */ import org.apache.http.HttpResponseInterceptor;
/*     */ import org.apache.http.annotation.Contract;
/*     */ import org.apache.http.annotation.ThreadingBehavior;
/*     */ import org.apache.http.client.config.RequestConfig;
/*     */ import org.apache.http.client.entity.DecompressingEntity;
/*     */ import org.apache.http.client.entity.DeflateInputStream;
/*     */ import org.apache.http.client.entity.InputStreamFactory;
/*     */ import org.apache.http.config.Lookup;
/*     */ import org.apache.http.config.RegistryBuilder;
/*     */ import org.apache.http.protocol.HttpContext;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ @Contract(threading = ThreadingBehavior.IMMUTABLE_CONDITIONAL)
/*     */ public class ResponseContentEncoding
/*     */   implements HttpResponseInterceptor
/*     */ {
/*     */   public static final String UNCOMPRESSED = "http.client.response.uncompressed";
/*     */   
/*  64 */   private static final InputStreamFactory GZIP = new InputStreamFactory()
/*     */     {
/*     */       public InputStream create(InputStream instream) throws IOException
/*     */       {
/*  68 */         return new GZIPInputStream(instream);
/*     */       }
/*     */     };
/*     */   
/*  72 */   private static final InputStreamFactory DEFLATE = new InputStreamFactory()
/*     */     {
/*     */       public InputStream create(InputStream instream) throws IOException
/*     */       {
/*  76 */         return (InputStream)new DeflateInputStream(instream);
/*     */       }
/*     */     };
/*     */ 
/*     */ 
/*     */   
/*     */   private final Lookup<InputStreamFactory> decoderRegistry;
/*     */   
/*     */   private final boolean ignoreUnknown;
/*     */ 
/*     */   
/*     */   public ResponseContentEncoding(Lookup<InputStreamFactory> decoderRegistry, boolean ignoreUnknown) {
/*  88 */     this.decoderRegistry = (decoderRegistry != null) ? decoderRegistry : (Lookup<InputStreamFactory>)RegistryBuilder.create().register("gzip", GZIP).register("x-gzip", GZIP).register("deflate", DEFLATE).build();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  94 */     this.ignoreUnknown = ignoreUnknown;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ResponseContentEncoding(boolean ignoreUnknown) {
/* 101 */     this(null, ignoreUnknown);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ResponseContentEncoding(Lookup<InputStreamFactory> decoderRegistry) {
/* 108 */     this(decoderRegistry, true);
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
/*     */   public ResponseContentEncoding() {
/* 120 */     this((Lookup<InputStreamFactory>)null);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void process(HttpResponse response, HttpContext context) throws HttpException, IOException {
/* 127 */     HttpEntity entity = response.getEntity();
/*     */     
/* 129 */     HttpClientContext clientContext = HttpClientContext.adapt(context);
/* 130 */     RequestConfig requestConfig = clientContext.getRequestConfig();
/*     */ 
/*     */     
/* 133 */     if (requestConfig.isContentCompressionEnabled() && entity != null && entity.getContentLength() != 0L) {
/* 134 */       Header ceheader = entity.getContentEncoding();
/* 135 */       if (ceheader != null) {
/* 136 */         HeaderElement[] codecs = ceheader.getElements();
/* 137 */         for (HeaderElement codec : codecs) {
/* 138 */           String codecname = codec.getName().toLowerCase(Locale.ROOT);
/* 139 */           InputStreamFactory decoderFactory = (InputStreamFactory)this.decoderRegistry.lookup(codecname);
/* 140 */           if (decoderFactory != null) {
/* 141 */             response.setEntity((HttpEntity)new DecompressingEntity(response.getEntity(), decoderFactory));
/* 142 */             response.removeHeaders("Content-Length");
/* 143 */             response.removeHeaders("Content-Encoding");
/* 144 */             response.removeHeaders("Content-MD5");
/*     */           }
/* 146 */           else if (!"identity".equals(codecname) && !this.ignoreUnknown) {
/* 147 */             throw new HttpException("Unsupported Content-Encoding: " + codec.getName());
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\apache\http\client\protocol\ResponseContentEncoding.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */