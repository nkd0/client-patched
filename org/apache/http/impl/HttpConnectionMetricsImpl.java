/*     */ package org.apache.http.impl;
/*     */ 
/*     */ import java.util.HashMap;
/*     */ import java.util.Map;
/*     */ import org.apache.http.HttpConnectionMetrics;
/*     */ import org.apache.http.io.HttpTransportMetrics;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class HttpConnectionMetricsImpl
/*     */   implements HttpConnectionMetrics
/*     */ {
/*     */   public static final String REQUEST_COUNT = "http.request-count";
/*     */   public static final String RESPONSE_COUNT = "http.response-count";
/*     */   public static final String SENT_BYTES_COUNT = "http.sent-bytes-count";
/*     */   public static final String RECEIVED_BYTES_COUNT = "http.received-bytes-count";
/*     */   private final HttpTransportMetrics inTransportMetric;
/*     */   private final HttpTransportMetrics outTransportMetric;
/*  50 */   private long requestCount = 0L;
/*  51 */   private long responseCount = 0L;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private Map<String, Object> metricsCache;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public HttpConnectionMetricsImpl(HttpTransportMetrics inTransportMetric, HttpTransportMetrics outTransportMetric) {
/*  62 */     this.inTransportMetric = inTransportMetric;
/*  63 */     this.outTransportMetric = outTransportMetric;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public long getReceivedBytesCount() {
/*  70 */     if (this.inTransportMetric != null) {
/*  71 */       return this.inTransportMetric.getBytesTransferred();
/*     */     }
/*  73 */     return -1L;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public long getSentBytesCount() {
/*  79 */     if (this.outTransportMetric != null) {
/*  80 */       return this.outTransportMetric.getBytesTransferred();
/*     */     }
/*  82 */     return -1L;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public long getRequestCount() {
/*  88 */     return this.requestCount;
/*     */   }
/*     */   
/*     */   public void incrementRequestCount() {
/*  92 */     this.requestCount++;
/*     */   }
/*     */ 
/*     */   
/*     */   public long getResponseCount() {
/*  97 */     return this.responseCount;
/*     */   }
/*     */   
/*     */   public void incrementResponseCount() {
/* 101 */     this.responseCount++;
/*     */   }
/*     */ 
/*     */   
/*     */   public Object getMetric(String metricName) {
/* 106 */     Object value = null;
/* 107 */     if (this.metricsCache != null) {
/* 108 */       value = this.metricsCache.get(metricName);
/*     */     }
/* 110 */     if (value == null) {
/* 111 */       if ("http.request-count".equals(metricName))
/* 112 */       { value = Long.valueOf(this.requestCount); }
/* 113 */       else if ("http.response-count".equals(metricName))
/* 114 */       { value = Long.valueOf(this.responseCount); }
/* 115 */       else { if ("http.received-bytes-count".equals(metricName)) {
/* 116 */           if (this.inTransportMetric != null) {
/* 117 */             return Long.valueOf(this.inTransportMetric.getBytesTransferred());
/*     */           }
/* 119 */           return null;
/*     */         } 
/* 121 */         if ("http.sent-bytes-count".equals(metricName)) {
/* 122 */           if (this.outTransportMetric != null) {
/* 123 */             return Long.valueOf(this.outTransportMetric.getBytesTransferred());
/*     */           }
/* 125 */           return null;
/*     */         }  }
/*     */     
/*     */     }
/* 129 */     return value;
/*     */   }
/*     */   
/*     */   public void setMetric(String metricName, Object obj) {
/* 133 */     if (this.metricsCache == null) {
/* 134 */       this.metricsCache = new HashMap<String, Object>();
/*     */     }
/* 136 */     this.metricsCache.put(metricName, obj);
/*     */   }
/*     */ 
/*     */   
/*     */   public void reset() {
/* 141 */     if (this.outTransportMetric != null) {
/* 142 */       this.outTransportMetric.reset();
/*     */     }
/* 144 */     if (this.inTransportMetric != null) {
/* 145 */       this.inTransportMetric.reset();
/*     */     }
/* 147 */     this.requestCount = 0L;
/* 148 */     this.responseCount = 0L;
/* 149 */     this.metricsCache = null;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\apache\http\impl\HttpConnectionMetricsImpl.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */