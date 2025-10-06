/*     */ package de.vxart.net;
/*     */ 
/*     */ import de.vxart.io.LimitedInputStream;
/*     */ import java.io.ByteArrayOutputStream;
/*     */ import java.io.DataInputStream;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.Map;
/*     */ import java.util.regex.Matcher;
/*     */ import java.util.regex.Pattern;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class MultipartMessage
/*     */   implements Iterable<MultipartMessage.Part>, Iterator<MultipartMessage.Part>
/*     */ {
/*  43 */   private static final byte[] DASH_DELIM = new byte[] { 45, 45 };
/*     */ 
/*     */   
/*     */   private static final String CONTENT_LENGTH = "Content-Length";
/*     */ 
/*     */   
/*     */   private static final String CONTENT_RANGE = "Content-Range";
/*     */ 
/*     */   
/*     */   private final String DASH_BOUNDARY;
/*     */ 
/*     */   
/*     */   private DataInputStream input;
/*     */ 
/*     */   
/*     */   private Part previousPart;
/*     */ 
/*     */   
/*     */   public MultipartMessage(InputStream input, String boundary) {
/*  62 */     this.DASH_BOUNDARY = String.valueOf(new String(DASH_DELIM)) + boundary;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  70 */     this.input = new DataInputStream(input);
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
/*     */   private long getDataSize(Map<String, String> headers) throws IOException {
/*  84 */     long size = -1L;
/*     */     
/*  86 */     String contentLength = headers.get("Content-Length");
/*  87 */     if (contentLength == null) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  95 */       String contentRange = headers.get("Content-Range".toLowerCase());
/*     */       
/*  97 */       if (contentRange == null) {
/*  98 */         throw new IOException("Missing header to extract length of data.");
/*     */       }
/* 100 */       Pattern numberPattern = Pattern.compile("(\\d)+");
/* 101 */       Matcher matcher = numberPattern.matcher(contentRange);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 107 */       long[] rangeNumbers = new long[3];
/*     */ 
/*     */       
/*     */       try {
/* 111 */         for (int i = 0; matcher.find(); i++)
/*     */         {
/* 113 */           rangeNumbers[i] = Long.parseLong(matcher.group());
/*     */         }
/*     */       }
/* 116 */       catch (NumberFormatException nfex) {
/*     */         
/* 118 */         throw new IOException(
/* 119 */             "Invalid Content-Range header to extract length of data: " + 
/* 120 */             contentRange);
/*     */       } 
/*     */       
/* 123 */       size = rangeNumbers[1] - rangeNumbers[0];
/*     */     } else {
/*     */ 
/*     */       
/*     */       try {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 133 */         size = Long.parseLong(contentLength);
/*     */       }
/* 135 */       catch (NumberFormatException nfex) {
/*     */         
/* 137 */         throw new IOException(
/* 138 */             "Invalid Content-Length header to extract length of data: " + 
/* 139 */             contentLength);
/*     */       } 
/*     */     } 
/*     */     
/* 143 */     return size;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private String readLine() throws IOException {
/* 154 */     ByteArrayOutputStream baos = new ByteArrayOutputStream();
/*     */     
/*     */     int bite;
/* 157 */     while ((bite = this.input.read()) != -1) {
/*     */       
/* 159 */       if (bite == 13) {
/*     */         
/* 161 */         if (this.input.read() == 10) {
/*     */           break;
/*     */         }
/*     */ 
/*     */ 
/*     */         
/* 167 */         throw new IllegalArgumentException("Found CR in line but not followed by LF.");
/*     */       } 
/*     */ 
/*     */       
/* 171 */       baos.write(bite);
/*     */     } 
/*     */     
/* 174 */     return new String(baos.toByteArray(), "us-ascii");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void ensurePosition() {
/* 183 */     if (this.previousPart != null) {
/* 184 */       this.previousPart.skip();
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Iterator<Part> iterator() {
/* 194 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean hasNext() {
/* 204 */     ensurePosition();
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/*     */       String line;
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       do {
/* 216 */         line = readLine();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       }
/* 227 */       while (!line.startsWith(this.DASH_BOUNDARY));
/*     */       
/* 229 */       if (line.endsWith("--")) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 236 */         this.input.close();
/* 237 */         return false;
/*     */       } 
/*     */       
/* 240 */       return true;
/*     */     }
/* 242 */     catch (IOException ioex) {
/*     */       
/* 244 */       throw new RuntimeException(ioex);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Part next() {
/* 255 */     ensurePosition();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 262 */       Map<String, String> headers = new HashMap<String, String>();
/*     */       
/*     */       String line;
/* 265 */       while (!(line = readLine()).equals("")) {
/*     */         
/* 267 */         int colon = line.indexOf(':');
/*     */ 
/*     */         
/* 270 */         String headerName = line.substring(0, colon).trim().toLowerCase();
/* 271 */         String headerValue = line.substring(colon + 1).trim();
/*     */         
/* 273 */         headers.put(headerName, headerValue);
/*     */       } 
/*     */       
/* 276 */       Part part = new Part(headers, this.input, getDataSize(headers));
/*     */       
/* 278 */       this.previousPart = part;
/*     */       
/* 280 */       return part;
/*     */     }
/* 282 */     catch (IOException ioex) {
/*     */       
/* 284 */       throw new RuntimeException(ioex);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void remove() {
/* 295 */     throw new UnsupportedOperationException();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public class Part
/*     */   {
/*     */     private Map<String, String> headers;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     private LimitedInputStream data;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public Part(Map<String, String> headers, DataInputStream input, long size) {
/* 319 */       this.headers = headers;
/* 320 */       this.data = new LimitedInputStream(input, size + 1L);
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
/*     */     public boolean skip() {
/*     */       try {
/* 333 */         return (this.data.skipAll() > 0L);
/*     */       }
/* 335 */       catch (IOException ioex) {
/*     */         
/* 337 */         throw new RuntimeException("Failed to skip data", ioex);
/*     */       } 
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public InputStream openStream() {
/* 348 */       return (InputStream)this.data;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public Map<String, String> getHeaders() {
/* 358 */       return this.headers;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\de\vxart\net\MultipartMessage.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */