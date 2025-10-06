/*     */ package org.newdawn.slick.openal;
/*     */ 
/*     */ import com.jcraft.jogg.Packet;
/*     */ import com.jcraft.jogg.Page;
/*     */ import com.jcraft.jogg.StreamState;
/*     */ import com.jcraft.jogg.SyncState;
/*     */ import com.jcraft.jorbis.Block;
/*     */ import com.jcraft.jorbis.Comment;
/*     */ import com.jcraft.jorbis.DspState;
/*     */ import com.jcraft.jorbis.Info;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.nio.ByteOrder;
/*     */ import org.lwjgl.BufferUtils;
/*     */ import org.newdawn.slick.util.Log;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class OggInputStream
/*     */   extends InputStream
/*     */   implements AudioInputStream
/*     */ {
/*  29 */   private int convsize = 16384;
/*     */   
/*  31 */   private byte[] convbuffer = new byte[this.convsize];
/*     */   
/*     */   private InputStream input;
/*     */   
/*  35 */   private Info oggInfo = new Info();
/*     */ 
/*     */   
/*     */   private boolean endOfStream;
/*     */   
/*  40 */   private SyncState syncState = new SyncState();
/*     */   
/*  42 */   private StreamState streamState = new StreamState();
/*     */   
/*  44 */   private Page page = new Page();
/*     */   
/*  46 */   private Packet packet = new Packet();
/*     */ 
/*     */   
/*  49 */   private Comment comment = new Comment();
/*     */   
/*  51 */   private DspState dspState = new DspState();
/*     */   
/*  53 */   private Block vorbisBlock = new Block(this.dspState);
/*     */ 
/*     */   
/*     */   byte[] buffer;
/*     */   
/*  58 */   int bytes = 0;
/*     */   
/*  60 */   boolean bigEndian = ByteOrder.nativeOrder().equals(ByteOrder.BIG_ENDIAN);
/*     */ 
/*     */   
/*     */   boolean endOfBitStream = true;
/*     */   
/*     */   boolean inited = false;
/*     */   
/*     */   private int readIndex;
/*     */   
/*  69 */   private ByteBuffer pcmBuffer = BufferUtils.createByteBuffer(819200);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public OggInputStream(InputStream input) throws IOException {
/*  78 */     this.input = input;
/*     */     
/*  80 */     init();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getChannels() {
/*  87 */     return this.oggInfo.channels;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getRate() {
/*  94 */     return this.oggInfo.rate;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void init() throws IOException {
/* 103 */     initVorbis();
/* 104 */     readPCM();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int available() {
/* 111 */     return this.endOfStream ? 0 : 1;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void initVorbis() {
/* 118 */     this.syncState.init();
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
/*     */   private boolean getPageAndPacket() {
/* 133 */     int index = this.syncState.buffer(4096);
/*     */     
/* 135 */     this.buffer = this.syncState.data;
/* 136 */     if (this.buffer == null) {
/* 137 */       this.endOfStream = true;
/* 138 */       return false;
/*     */     } 
/*     */     
/*     */     try {
/* 142 */       this.bytes = this.input.read(this.buffer, index, 4096);
/* 143 */     } catch (Exception e) {
/* 144 */       Log.error("Failure reading in vorbis");
/* 145 */       Log.error(e);
/* 146 */       this.endOfStream = true;
/* 147 */       return false;
/*     */     } 
/* 149 */     this.syncState.wrote(this.bytes);
/*     */ 
/*     */     
/* 152 */     if (this.syncState.pageout(this.page) != 1) {
/*     */       
/* 154 */       if (this.bytes < 4096) {
/* 155 */         return false;
/*     */       }
/*     */       
/* 158 */       Log.error("Input does not appear to be an Ogg bitstream.");
/* 159 */       this.endOfStream = true;
/* 160 */       return false;
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 165 */     this.streamState.init(this.page.serialno());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 175 */     this.oggInfo.init();
/* 176 */     this.comment.init();
/* 177 */     if (this.streamState.pagein(this.page) < 0) {
/*     */       
/* 179 */       Log.error("Error reading first page of Ogg bitstream data.");
/* 180 */       this.endOfStream = true;
/* 181 */       return false;
/*     */     } 
/*     */     
/* 184 */     if (this.streamState.packetout(this.packet) != 1) {
/*     */       
/* 186 */       Log.error("Error reading initial header packet.");
/* 187 */       this.endOfStream = true;
/* 188 */       return false;
/*     */     } 
/*     */     
/* 191 */     if (this.oggInfo.synthesis_headerin(this.comment, this.packet) < 0) {
/*     */       
/* 193 */       Log.error("This Ogg bitstream does not contain Vorbis audio data.");
/* 194 */       this.endOfStream = true;
/* 195 */       return false;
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
/*     */ 
/*     */     
/* 208 */     int i = 0;
/* 209 */     while (i < 2) {
/* 210 */       while (i < 2) {
/*     */         
/* 212 */         int result = this.syncState.pageout(this.page);
/* 213 */         if (result == 0) {
/*     */           break;
/*     */         }
/*     */ 
/*     */         
/* 218 */         if (result == 1) {
/* 219 */           this.streamState.pagein(this.page);
/*     */ 
/*     */           
/* 222 */           while (i < 2) {
/* 223 */             result = this.streamState.packetout(this.packet);
/* 224 */             if (result == 0)
/*     */               break; 
/* 226 */             if (result == -1) {
/*     */ 
/*     */               
/* 229 */               Log.error("Corrupt secondary header.  Exiting.");
/* 230 */               this.endOfStream = true;
/* 231 */               return false;
/*     */             } 
/* 233 */             this.oggInfo.synthesis_headerin(this.comment, this.packet);
/* 234 */             i++;
/*     */           } 
/*     */         } 
/*     */       } 
/*     */       
/* 239 */       index = this.syncState.buffer(4096);
/* 240 */       this.buffer = this.syncState.data;
/*     */       try {
/* 242 */         this.bytes = this.input.read(this.buffer, index, 4096);
/* 243 */       } catch (Exception e) {
/* 244 */         Log.error("Failed to read Vorbis: ");
/* 245 */         Log.error(e);
/* 246 */         this.endOfStream = true;
/* 247 */         return false;
/*     */       } 
/* 249 */       if (this.bytes == 0 && i < 2) {
/* 250 */         Log.error("End of file before finding all Vorbis headers!");
/* 251 */         this.endOfStream = true;
/* 252 */         return false;
/*     */       } 
/* 254 */       this.syncState.wrote(this.bytes);
/*     */     } 
/*     */     
/* 257 */     this.convsize = 4096 / this.oggInfo.channels;
/*     */ 
/*     */ 
/*     */     
/* 261 */     this.dspState.synthesis_init(this.oggInfo);
/* 262 */     this.vorbisBlock.init(this.dspState);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 268 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void readPCM() throws IOException {
/* 277 */     boolean wrote = false;
/*     */     
/*     */     while (true) {
/* 280 */       if (this.endOfBitStream) {
/* 281 */         if (!getPageAndPacket()) {
/*     */           break;
/*     */         }
/* 284 */         this.endOfBitStream = false;
/*     */       } 
/*     */       
/* 287 */       if (!this.inited) {
/* 288 */         this.inited = true;
/*     */         
/*     */         return;
/*     */       } 
/* 292 */       float[][][] _pcm = new float[1][][];
/* 293 */       int[] _index = new int[this.oggInfo.channels];
/*     */       
/* 295 */       while (!this.endOfBitStream) {
/* 296 */         while (!this.endOfBitStream) {
/* 297 */           int result = this.syncState.pageout(this.page);
/*     */           
/* 299 */           if (result == 0) {
/*     */             break;
/*     */           }
/*     */           
/* 303 */           if (result == -1) {
/* 304 */             Log.error("Corrupt or missing data in bitstream; continuing..."); continue;
/*     */           } 
/* 306 */           this.streamState.pagein(this.page);
/*     */           
/*     */           while (true) {
/* 309 */             result = this.streamState.packetout(this.packet);
/*     */             
/* 311 */             if (result == 0)
/*     */               break; 
/* 313 */             if (result == -1) {
/*     */               continue;
/*     */             }
/*     */ 
/*     */             
/* 318 */             if (this.vorbisBlock.synthesis(this.packet) == 0) {
/* 319 */               this.dspState.synthesis_blockin(this.vorbisBlock);
/*     */             }
/*     */ 
/*     */ 
/*     */             
/*     */             int samples;
/*     */ 
/*     */ 
/*     */             
/* 328 */             while ((samples = this.dspState.synthesis_pcmout(_pcm, _index)) > 0) {
/* 329 */               float[][] pcm = _pcm[0];
/*     */               
/* 331 */               int bout = (samples < this.convsize) ? samples : this.convsize;
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 336 */               for (int i = 0; i < this.oggInfo.channels; i++) {
/* 337 */                 int ptr = i * 2;
/*     */                 
/* 339 */                 int mono = _index[i];
/* 340 */                 for (int j = 0; j < bout; j++) {
/* 341 */                   int val = (int)(pcm[i][mono + j] * 32767.0D);
/*     */                   
/* 343 */                   if (val > 32767) {
/* 344 */                     val = 32767;
/*     */                   }
/* 346 */                   if (val < -32768) {
/* 347 */                     val = -32768;
/*     */                   }
/* 349 */                   if (val < 0) {
/* 350 */                     val |= 0x8000;
/*     */                   }
/* 352 */                   if (this.bigEndian) {
/* 353 */                     this.convbuffer[ptr] = (byte)(val >>> 8);
/* 354 */                     this.convbuffer[ptr + 1] = (byte)val;
/*     */                   } else {
/* 356 */                     this.convbuffer[ptr] = (byte)val;
/* 357 */                     this.convbuffer[ptr + 1] = (byte)(val >>> 8);
/*     */                   } 
/* 359 */                   ptr += 2 * this.oggInfo.channels;
/*     */                 } 
/*     */               } 
/*     */               
/* 363 */               int bytesToWrite = 2 * this.oggInfo.channels * bout;
/* 364 */               this.pcmBuffer.put(this.convbuffer, 0, bytesToWrite);
/* 365 */               wrote = true;
/* 366 */               this.dspState.synthesis_read(bout);
/*     */             } 
/*     */           } 
/*     */ 
/*     */ 
/*     */           
/* 372 */           if (this.page.eos() != 0) {
/* 373 */             this.endOfBitStream = true;
/*     */           }
/*     */           
/* 376 */           if (!this.endOfBitStream && wrote) {
/*     */             return;
/*     */           }
/*     */         } 
/*     */ 
/*     */         
/* 382 */         if (!this.endOfBitStream) {
/* 383 */           this.bytes = 0;
/* 384 */           int index = this.syncState.buffer(4096);
/* 385 */           if (index >= 0) {
/* 386 */             this.buffer = this.syncState.data;
/*     */             try {
/* 388 */               this.bytes = this.input.read(this.buffer, index, 4096);
/* 389 */             } catch (Exception e) {
/* 390 */               Log.error("Failure during vorbis decoding");
/* 391 */               Log.error(e);
/* 392 */               this.endOfStream = true;
/*     */               return;
/*     */             } 
/*     */           } else {
/* 396 */             this.bytes = 0;
/*     */           } 
/* 398 */           this.syncState.wrote(this.bytes);
/* 399 */           if (this.bytes == 0) {
/* 400 */             this.endOfBitStream = true;
/*     */           }
/*     */         } 
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/* 407 */       this.streamState.clear();
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 412 */       this.vorbisBlock.clear();
/* 413 */       this.dspState.clear();
/* 414 */       this.oggInfo.clear();
/*     */     } 
/*     */ 
/*     */     
/* 418 */     this.syncState.clear();
/* 419 */     this.endOfStream = true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int read() throws IOException {
/* 426 */     if (this.readIndex >= this.pcmBuffer.position()) {
/* 427 */       this.pcmBuffer.clear();
/* 428 */       readPCM();
/* 429 */       this.readIndex = 0;
/*     */     } 
/* 431 */     if (this.readIndex >= this.pcmBuffer.position()) {
/* 432 */       return -1;
/*     */     }
/*     */     
/* 435 */     int value = this.pcmBuffer.get(this.readIndex);
/* 436 */     if (value < 0) {
/* 437 */       value = 256 + value;
/*     */     }
/* 439 */     this.readIndex++;
/*     */     
/* 441 */     return value;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean atEnd() {
/* 448 */     return (this.endOfStream && this.readIndex >= this.pcmBuffer.position());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int read(byte[] b, int off, int len) throws IOException {
/* 455 */     for (int i = 0; i < len; i++) {
/*     */       try {
/* 457 */         int value = read();
/* 458 */         if (value >= 0) {
/* 459 */           b[i] = (byte)value;
/*     */         } else {
/* 461 */           if (i == 0) {
/* 462 */             return -1;
/*     */           }
/* 464 */           return i;
/*     */         }
/*     */       
/* 467 */       } catch (IOException e) {
/* 468 */         Log.error(e);
/* 469 */         return i;
/*     */       } 
/*     */     } 
/*     */     
/* 473 */     return len;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int read(byte[] b) throws IOException {
/* 480 */     return read(b, 0, b.length);
/*     */   }
/*     */   
/*     */   public void close() throws IOException {}
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\newdawn\slick\openal\OggInputStream.class
 * Java compiler version: 4 (48.0)
 * JD-Core Version:       1.1.3
 */