/*     */ package de.vxart.zipupdate;
/*     */ 
/*     */ import de.vxart.io.ThrottledInputStream;
/*     */ import de.vxart.io.ZipEntryInputStream;
/*     */ import de.vxart.net.MultipartMessage;
/*     */ import java.io.BufferedInputStream;
/*     */ import java.io.DataInputStream;
/*     */ import java.io.File;
/*     */ import java.io.FileInputStream;
/*     */ import java.io.FileOutputStream;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.io.OutputStream;
/*     */ import java.net.HttpURLConnection;
/*     */ import java.net.URL;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.LinkedHashSet;
/*     */ import java.util.LinkedList;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Set;
/*     */ import java.util.SortedSet;
/*     */ import java.util.TreeSet;
/*     */ import java.util.logging.Level;
/*     */ import java.util.logging.Logger;
/*     */ import java.util.zip.CRC32;
/*     */ import java.util.zip.CheckedInputStream;
/*     */ import java.util.zip.Checksum;
/*     */ import java.util.zip.InflaterInputStream;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class UpdateLocation
/*     */ {
/*  64 */   protected Logger logger = UpdateEngine.logger;
/*     */   
/*     */   private static final String CONTENT_TYPE = "Content-Type";
/*     */   
/*     */   private static final String BOUNDARY_DELIM = "boundary=";
/*     */   
/*     */   private static long DOWNLOAD_SPEED;
/*     */   
/*     */   private URL url;
/*     */   
/*     */   private Set<Resource> resources;
/*     */   
/*     */   private ProgressListenerManager listeners;
/*     */   
/*     */   private Map<Map<Resource, String>, CacheEntry> cache;
/*     */   private final Map<String, Range> namedRanges;
/*     */   final Map<String, String> rangedNames;
/*  81 */   private int bufferSize = 8192;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public UpdateLocation(URL url) {
/*  90 */     this.url = url;
/*     */ 
/*     */     
/*     */     try {
/*  94 */       String prop = System.getProperty("de.vxart.zipupdate.UpdateLocation.downloadSpeed", "-1");
/*  95 */       DOWNLOAD_SPEED = Long.parseLong(prop);
/*     */       
/*  97 */       if (DOWNLOAD_SPEED < -1L)
/*     */       {
/*  99 */         throw new IllegalArgumentException("Illegal value for de.vxart.zipupdate.UpdateLocation.downloadSpeed: " + prop);
/*     */       }
/* 101 */       if (DOWNLOAD_SPEED == -1L || DOWNLOAD_SPEED == 0L)
/*     */       {
/* 103 */         this.logger.log(Level.CONFIG, "Disabling throttling");
/* 104 */         DOWNLOAD_SPEED = -1L;
/*     */       }
/* 106 */       else if (DOWNLOAD_SPEED > -1L)
/*     */       {
/* 108 */         this.logger.log(Level.CONFIG, "Enabling throttling: " + DOWNLOAD_SPEED + " KB/s max");
/*     */       }
/*     */     
/* 111 */     } catch (Exception ex) {
/*     */       
/* 113 */       this.logger.log(Level.CONFIG, "Disabling throttling: ", ex);
/* 114 */       DOWNLOAD_SPEED = -1L;
/*     */     } 
/*     */ 
/*     */     
/*     */     try {
/* 119 */       String prop = System.getProperty("de.vxart.zipupdate.UpdateLocation.bufferSize", String.valueOf(8192));
/* 120 */       this.bufferSize = Integer.parseInt(prop);
/*     */       
/* 122 */       if (this.bufferSize < 0) {
/* 123 */         throw new IllegalArgumentException("Illegal value for de.vxart.zipupdate.UpdateLocation.bufferSize: " + prop);
/*     */       }
/* 125 */       this.logger.log(Level.CONFIG, "Setting download buffer size to: " + this.bufferSize + " bytes");
/*     */     }
/* 127 */     catch (Exception ex) {
/*     */       
/* 129 */       this.logger.log(Level.CONFIG, "Using default download buffer size of : " + this.bufferSize + " bytes - ", ex);
/*     */     } 
/*     */     
/* 132 */     this.listeners = new ProgressListenerManager();
/* 133 */     this.cache = new HashMap<Map<Resource, String>, CacheEntry>();
/* 134 */     this.namedRanges = new HashMap<String, Range>();
/* 135 */     this.rangedNames = new HashMap<String, String>();
/* 136 */     this.resources = new LinkedHashSet<Resource>();
/*     */   }
/*     */ 
/*     */   
/*     */   public URL getUrl() {
/* 141 */     return this.url;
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
/*     */   public Set<Resource> getResources() throws IOException {
/* 153 */     this.resources.clear();
/* 154 */     this.namedRanges.clear();
/* 155 */     this.rangedNames.clear();
/*     */     
/* 157 */     Checksum checker = new CRC32();
/*     */     
/* 159 */     DataInputStream index = new DataInputStream(
/* 160 */         new CheckedInputStream(
/* 161 */           new InflaterInputStream(
/* 162 */             new BufferedInputStream((
/* 163 */               new URL(String.valueOf(this.url.toString()) + ".idx")).openStream(), this.bufferSize)), 
/*     */           
/* 165 */           checker));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 173 */     long previousEndOffset = -1L;
/*     */     String name;
/* 175 */     while (!"".equals(name = index.readUTF())) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 181 */       Resource resource = new Resource(name);
/* 182 */       resource.setCrc(index.readLong());
/* 183 */       this.resources.add(resource);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 190 */       long endOffset = index.readLong();
/*     */       
/* 192 */       Range range = new Range(previousEndOffset, endOffset);
/* 193 */       this.rangedNames.put(range.toString(), name);
/* 194 */       this.namedRanges.put(name, range);
/*     */       
/* 196 */       previousEndOffset = endOffset;
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 205 */     long computedChecksum = checker.getValue();
/* 206 */     long storedChecksum = index.readLong();
/*     */     
/* 208 */     if (computedChecksum != storedChecksum)
/*     */     {
/* 210 */       throw new IOException("Index file corrupted or out-of-date: " + this.url);
/*     */     }
/*     */     
/* 213 */     return this.resources;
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
/*     */   public void fetchData(Map<Resource, String> diff) throws IOException {
/*     */     InputStream remote;
/*     */     ThrottledInputStream throttledInputStream;
/* 238 */     SortedSet<Range> sortedRanges = new TreeSet<Range>();
/* 239 */     for (Resource resource : diff.keySet()) {
/*     */       
/* 241 */       String flag = diff.get(resource);
/* 242 */       if (flag == "+++" || flag == "!!!") {
/* 243 */         sortedRanges.add(this.namedRanges.get(resource.getName()));
/*     */       }
/*     */     } 
/* 246 */     if (sortedRanges.size() == 0) {
/*     */       return;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 254 */     StringBuilder byteRangesHeader = new StringBuilder("bytes=");
/*     */     
/* 256 */     int estimatedSize = 0;
/*     */ 
/*     */ 
/*     */     
/* 260 */     boolean first = true;
/* 261 */     for (Range range : sortedRanges) {
/*     */       
/* 263 */       if (!first)
/*     */       {
/* 265 */         byteRangesHeader.append(',');
/*     */       }
/*     */ 
/*     */ 
/*     */       
/* 270 */       byteRangesHeader.append(range.start + 1L);
/* 271 */       byteRangesHeader.append('-');
/* 272 */       byteRangesHeader.append(range.end);
/*     */       
/* 274 */       estimatedSize = (int)(estimatedSize + range.end - range.start);
/*     */       
/* 276 */       first = false;
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 282 */     HttpURLConnection conn = (HttpURLConnection)this.url.openConnection();
/* 283 */     conn.setRequestProperty("Range", byteRangesHeader.toString());
/* 284 */     conn.connect();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 292 */       remote = conn.getInputStream();
/* 293 */     } catch (IOException e) {
/* 294 */       this.logger.log(Level.INFO, "IOException while connecting to source: " + this.url + " , " + e.getMessage());
/* 295 */       Map<String, List<String>> lHeaderFields = conn.getHeaderFields();
/* 296 */       Iterator<String> lHeaders = lHeaderFields.keySet().iterator();
/* 297 */       while (lHeaders.hasNext()) {
/* 298 */         Object lHeaderObject = lHeaders.next();
/* 299 */         this.logger.log(Level.INFO, "HTTPResponseHeader - " + lHeaderObject + ": " + lHeaderFields.get(lHeaderObject));
/*     */       } 
/* 301 */       throw e;
/*     */     } 
/*     */     
/* 304 */     if (DOWNLOAD_SPEED > 0L) {
/* 305 */       throttledInputStream = new ThrottledInputStream(remote, DOWNLOAD_SPEED);
/*     */     }
/* 307 */     BufferedInputStream bufferedInputStream = new BufferedInputStream((InputStream)throttledInputStream);
/* 308 */     File cacheFile = File.createTempFile("banana", null);
/* 309 */     cacheFile.delete();
/* 310 */     cacheFile.deleteOnExit();
/*     */     
/* 312 */     this.logger.log(Level.FINE, "Downloading data into cache: source=" + this.url + " cache=" + cacheFile.getAbsolutePath());
/*     */     
/* 314 */     byte[] buf = new byte[4096];
/*     */     
/* 316 */     int bytesRead = 0;
/*     */     
/* 318 */     this.listeners.init("Downloading new resources...", 0, estimatedSize);
/*     */     
/* 320 */     OutputStream cacheOut = new FileOutputStream(cacheFile); int len;
/* 321 */     while ((len = bufferedInputStream.read(buf)) != -1) {
/*     */       
/* 323 */       cacheOut.write(buf, 0, len);
/* 324 */       bytesRead += len;
/* 325 */       this.listeners.update(bytesRead);
/*     */     } 
/*     */     
/* 328 */     CacheEntry cacheEntry = new CacheEntry();
/* 329 */     cacheEntry.file = cacheFile;
/* 330 */     cacheEntry.headers = conn.getHeaderFields();
/* 331 */     this.cache.put(diff, cacheEntry);
/*     */     
/* 333 */     this.logger.log(Level.FINE, "Downloaded data successfully: source=" + this.url + " cache=" + cacheFile.getAbsolutePath());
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
/*     */   public Iterator<Resource> getData(Map<Resource, String> diff) throws IOException {
/* 348 */     CacheEntry cacheEntry = this.cache.get(diff);
/*     */     
/* 350 */     if (cacheEntry == null)
/*     */     {
/* 352 */       return null;
/*     */     }
/*     */     
/* 355 */     InputStream input = new FileInputStream(cacheEntry.file);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 362 */     int remoteResources = 0;
/* 363 */     for (Resource resource : diff.keySet()) {
/*     */       
/* 365 */       String flag = diff.get(resource);
/* 366 */       if (flag == "+++" || flag == "!!!") {
/* 367 */         remoteResources++;
/*     */       }
/*     */     } 
/* 370 */     if (remoteResources == 1) {
/*     */       ZipEntryInputStream zipEntryInputStream;
/*     */ 
/*     */ 
/*     */       
/* 375 */       InputStream data = null;
/*     */ 
/*     */       
/*     */       try {
/* 379 */         zipEntryInputStream = new ZipEntryInputStream(new DataInputStream(input));
/*     */       }
/* 381 */       catch (IOException ioex) {
/*     */         
/* 383 */         throw new RuntimeException(ioex);
/*     */       } 
/*     */       
/* 386 */       Resource resource = new Resource(((Resource)diff.keySet().iterator().next()).getName());
/* 387 */       resource.setData((InputStream)zipEntryInputStream);
/*     */       
/* 389 */       List<Resource> list = new LinkedList<Resource>();
/* 390 */       list.add(resource);
/*     */       
/* 392 */       return list.iterator();
/*     */     } 
/*     */     
/* 395 */     String contentType = ((List<String>)cacheEntry.headers.get("Content-Type")).get(0);
/* 396 */     String boundary = getBoundary(contentType);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 402 */     final MultipartMessage multi = new MultipartMessage(input, boundary);
/*     */     
/* 404 */     return new Iterator<Resource>()
/*     */       {
/*     */         public boolean hasNext()
/*     */         {
/* 408 */           return multi.hasNext();
/*     */         }
/*     */         
/*     */         public Resource next() {
/*     */           ZipEntryInputStream zipEntryInputStream;
/* 413 */           MultipartMessage.Part part = multi.next();
/*     */           
/* 415 */           String rangeHeader = (String)part.getHeaders().get(
/* 416 */               "Content-Range".toLowerCase());
/*     */           
/* 418 */           String range = rangeHeader.substring(
/* 419 */               rangeHeader.indexOf(' ') + 1, 
/* 420 */               rangeHeader.indexOf('/'));
/*     */           
/* 422 */           String name = UpdateLocation.this.rangedNames.get(range);
/*     */           
/* 424 */           InputStream data = null;
/*     */ 
/*     */           
/*     */           try {
/* 428 */             zipEntryInputStream = new ZipEntryInputStream(
/* 429 */                 new DataInputStream(part.openStream()));
/*     */           }
/* 431 */           catch (IOException ioex) {
/*     */             
/* 433 */             throw new RuntimeException(ioex);
/*     */           } 
/*     */           
/* 436 */           Resource resource = new Resource(name);
/* 437 */           resource.setData((InputStream)zipEntryInputStream);
/* 438 */           return resource;
/*     */         }
/*     */ 
/*     */         
/*     */         public void remove() {
/* 443 */           throw new UnsupportedOperationException();
/*     */         }
/*     */ 
/*     */ 
/*     */         
/*     */         public String toString() {
/* 449 */           return String.valueOf(getClass().getName()) + ":Iterator[multipart]";
/*     */         }
/*     */       };
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static String getBoundary(String contentType) {
/* 460 */     int boundaryIndex = contentType.indexOf("boundary=");
/* 461 */     if (boundaryIndex < 0)
/*     */     {
/* 463 */       throw new NullPointerException("No boundary was found.");
/*     */     }
/*     */     
/* 466 */     String boundary = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 472 */     int charsetIndex = contentType.indexOf(";", boundaryIndex);
/* 473 */     if (charsetIndex > 0) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 479 */       boundary = contentType.substring(
/* 480 */           boundaryIndex + "boundary=".length(), 
/* 481 */           charsetIndex);
/*     */ 
/*     */     
/*     */     }
/*     */     else {
/*     */ 
/*     */       
/* 488 */       boundary = contentType.substring(
/* 489 */           boundaryIndex + "boundary=".length());
/*     */     } 
/*     */     
/* 492 */     return boundary;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected class CacheEntry
/*     */   {
/*     */     File file;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     Map<String, List<String>> headers;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected class Range
/*     */     implements Comparable<Object>
/*     */   {
/*     */     long start;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     long end;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     Range(long start, long end) {
/* 532 */       this.start = start;
/* 533 */       this.end = end;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public String toString() {
/* 539 */       return String.valueOf(this.start + 1L) + "-" + this.end;
/*     */     }
/*     */ 
/*     */     
/*     */     public int compareTo(Object o) {
/* 544 */       if (o instanceof Range) {
/*     */         
/* 546 */         Range r = (Range)o;
/* 547 */         return (int)this.start - (int)r.start;
/*     */       } 
/*     */ 
/*     */       
/* 551 */       throw new ClassCastException("Different class: " + o.getClass());
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void addProgressListener(ProgressListener listener) {
/* 558 */     this.listeners.add(listener);
/*     */   }
/*     */ 
/*     */   
/*     */   public void removeProgressListener(ProgressListener listener) {
/* 563 */     this.listeners.remove(listener);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 569 */     String speed = 
/* 570 */       (DOWNLOAD_SPEED > 0L) ? (
/* 571 */       String.valueOf(String.valueOf(DOWNLOAD_SPEED)) + " KB/s") : 
/* 572 */       "no throttling";
/* 573 */     return String.valueOf(getClass().getName()) + "[" + this.url + ";" + speed + "]";
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\de\vxart\zipupdate\UpdateLocation.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */