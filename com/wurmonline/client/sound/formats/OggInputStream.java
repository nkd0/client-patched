/*     */ package com.wurmonline.client.sound.formats;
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
/*     */ import java.util.logging.Level;
/*     */ import java.util.logging.Logger;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class OggInputStream
/*     */   extends InputStream
/*     */ {
/*  29 */   private static final Logger logger = Logger.getLogger(OggInputStream.class.getName());
/*     */ 
/*     */   
/*  32 */   private int convsize = 16384;
/*     */   
/*  34 */   private byte[] convbuffer = new byte[this.convsize];
/*     */   
/*     */   private final InputStream input;
/*     */   
/*  38 */   private final Info oggInfo = new Info();
/*     */ 
/*     */   
/*     */   private boolean endOfStream;
/*     */   
/*  43 */   private final SyncState syncState = new SyncState();
/*     */   
/*  45 */   private final StreamState streamState = new StreamState();
/*     */   
/*  47 */   private final Page page = new Page();
/*     */   
/*  49 */   private final Packet packet = new Packet();
/*     */ 
/*     */   
/*  52 */   private final Comment comment = new Comment();
/*     */   
/*  54 */   private final DspState dspState = new DspState();
/*     */ 
/*     */   
/*  57 */   private final Block vorbisBlock = new Block(this.dspState);
/*     */ 
/*     */   
/*     */   private byte[] buffer;
/*     */ 
/*     */   
/*  63 */   private int bytes = 0;
/*     */   
/*  65 */   private final boolean bigEndian = ByteOrder.nativeOrder().equals(ByteOrder.BIG_ENDIAN);
/*     */ 
/*     */   
/*     */   private boolean endOfBitStream = true;
/*     */   
/*     */   private boolean inited = false;
/*     */   
/*     */   private int readIndex;
/*     */   
/*  74 */   private final ByteBuffer pcmBuffer = ByteBuffer.allocate(819200);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private final String filePath;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   OggInputStream(InputStream input, String filePath) throws IOException {
/*  88 */     this.input = input;
/*  89 */     this.filePath = filePath;
/*     */     
/*  91 */     init();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   int getChannels() {
/*  99 */     return this.oggInfo.channels;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   int getRate() {
/* 107 */     return this.oggInfo.rate;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void init() throws IOException {
/* 118 */     initVorbis();
/* 119 */     readPCM();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int available() {
/* 128 */     return this.endOfStream ? 0 : 1;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void initVorbis() {
/* 136 */     this.syncState.init();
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
/*     */   private boolean getPageAndPacket() {
/* 152 */     int index = this.syncState.buffer(4096);
/*     */     
/* 154 */     this.buffer = this.syncState.data;
/* 155 */     if (this.buffer == null) {
/*     */       
/* 157 */       this.endOfStream = true;
/* 158 */       return false;
/*     */     } 
/*     */ 
/*     */     
/*     */     try {
/* 163 */       this.bytes = this.input.read(this.buffer, index, 4096);
/*     */     }
/* 165 */     catch (Exception e) {
/*     */       
/* 167 */       logger.log(Level.SEVERE, "Failure reading in vorbis", e);
/* 168 */       this.endOfStream = true;
/* 169 */       return false;
/*     */     } 
/* 171 */     this.syncState.wrote(this.bytes);
/*     */ 
/*     */     
/* 174 */     if (this.syncState.pageout(this.page) != 1) {
/*     */ 
/*     */       
/* 177 */       if (this.bytes < 4096) {
/* 178 */         return false;
/*     */       }
/*     */       
/* 181 */       logger.log(Level.SEVERE, "Input does not appear to be an Ogg bitstream.");
/* 182 */       logger.log(Level.SEVERE, this.filePath);
/* 183 */       this.endOfStream = true;
/* 184 */       return false;
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 189 */     this.streamState.init(this.page.serialno());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 199 */     this.oggInfo.init();
/* 200 */     this.comment.init();
/* 201 */     if (this.streamState.pagein(this.page) < 0) {
/*     */ 
/*     */       
/* 204 */       logger.log(Level.SEVERE, "Error reading first page of Ogg bitstream data.");
/* 205 */       this.endOfStream = true;
/* 206 */       return false;
/*     */     } 
/*     */     
/* 209 */     if (this.streamState.packetout(this.packet) != 1) {
/*     */ 
/*     */       
/* 212 */       logger.log(Level.SEVERE, "Error reading initial header packet.");
/* 213 */       this.endOfStream = true;
/* 214 */       return false;
/*     */     } 
/*     */     
/* 217 */     if (this.oggInfo.synthesis_headerin(this.comment, this.packet) < 0) {
/*     */ 
/*     */       
/* 220 */       logger.log(Level.SEVERE, "This Ogg bitstream does not contain Vorbis audio data.");
/* 221 */       this.endOfStream = true;
/* 222 */       return false;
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
/* 235 */     int i = 0;
/* 236 */     while (i < 2) {
/*     */       
/* 238 */       while (i < 2) {
/*     */ 
/*     */         
/* 241 */         int result = this.syncState.pageout(this.page);
/* 242 */         if (result == 0) {
/*     */           break;
/*     */         }
/*     */ 
/*     */         
/* 247 */         if (result == 1) {
/*     */           
/* 249 */           this.streamState.pagein(this.page);
/*     */ 
/*     */           
/* 252 */           while (i < 2) {
/*     */             
/* 254 */             result = this.streamState.packetout(this.packet);
/* 255 */             if (result == 0)
/*     */               break; 
/* 257 */             if (result == -1) {
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 262 */               logger.log(Level.SEVERE, "Corrupt secondary header.  Exiting.");
/* 263 */               this.endOfStream = true;
/* 264 */               return false;
/*     */             } 
/* 266 */             this.oggInfo.synthesis_headerin(this.comment, this.packet);
/* 267 */             i++;
/*     */           } 
/*     */         } 
/*     */       } 
/*     */       
/* 272 */       index = this.syncState.buffer(4096);
/* 273 */       this.buffer = this.syncState.data;
/*     */       
/*     */       try {
/* 276 */         this.bytes = this.input.read(this.buffer, index, 4096);
/*     */       }
/* 278 */       catch (Exception e) {
/*     */         
/* 280 */         logger.log(Level.SEVERE, "Failed to read Vorbis: ", e);
/* 281 */         this.endOfStream = true;
/* 282 */         return false;
/*     */       } 
/* 284 */       if (this.bytes == 0 && i < 2) {
/*     */         
/* 286 */         logger.log(Level.SEVERE, "End of file before finding all Vorbis headers!");
/* 287 */         this.endOfStream = true;
/* 288 */         return false;
/*     */       } 
/* 290 */       this.syncState.wrote(this.bytes);
/*     */     } 
/*     */     
/* 293 */     this.convsize = 4096 / this.oggInfo.channels;
/*     */ 
/*     */ 
/*     */     
/* 297 */     this.dspState.synthesis_init(this.oggInfo);
/* 298 */     this.vorbisBlock.init(this.dspState);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 304 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void readPCM() {
/* 315 */     boolean wrote = false;
/*     */ 
/*     */     
/*     */     while (true) {
/* 319 */       if (this.endOfBitStream) {
/*     */         
/* 321 */         if (!getPageAndPacket()) {
/*     */           break;
/*     */         }
/*     */         
/* 325 */         this.endOfBitStream = false;
/*     */       } 
/*     */       
/* 328 */       if (!this.inited) {
/*     */         
/* 330 */         this.inited = true;
/*     */         
/*     */         return;
/*     */       } 
/* 334 */       float[][][] _pcm = new float[1][][];
/* 335 */       int[] _index = new int[this.oggInfo.channels];
/*     */       
/* 337 */       while (!this.endOfBitStream) {
/*     */         
/* 339 */         while (!this.endOfBitStream) {
/*     */           
/* 341 */           int result = this.syncState.pageout(this.page);
/*     */           
/* 343 */           if (result == 0) {
/*     */             break;
/*     */           }
/*     */ 
/*     */           
/* 348 */           if (result == -1) {
/*     */             
/* 350 */             logger.log(Level.SEVERE, "Corrupt or missing data in bitstream; continuing...");
/*     */             
/*     */             continue;
/*     */           } 
/* 354 */           this.streamState.pagein(this.page);
/*     */ 
/*     */           
/*     */           while (true) {
/* 358 */             result = this.streamState.packetout(this.packet);
/*     */             
/* 360 */             if (result == 0)
/*     */               break; 
/* 362 */             if (result == -1) {
/*     */               continue;
/*     */             }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 371 */             if (this.vorbisBlock.synthesis(this.packet) == 0)
/*     */             {
/* 373 */               this.dspState.synthesis_blockin(this.vorbisBlock);
/*     */             }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*     */             int samples;
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 385 */             while ((samples = this.dspState.synthesis_pcmout(_pcm, _index)) > 0) {
/*     */               
/* 387 */               float[][] pcm = _pcm[0];
/*     */               
/* 389 */               int bout = (samples < this.convsize) ? samples : this.convsize;
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 394 */               for (int i = 0; i < this.oggInfo.channels; i++) {
/*     */                 
/* 396 */                 int ptr = i * 2;
/*     */                 
/* 398 */                 int mono = _index[i];
/* 399 */                 for (int j = 0; j < bout; j++) {
/*     */                   
/* 401 */                   int val = (int)(pcm[i][mono + j] * 32767.0D);
/*     */ 
/*     */                   
/* 404 */                   if (val > 32767)
/*     */                   {
/* 406 */                     val = 32767;
/*     */                   }
/* 408 */                   if (val < -32768)
/*     */                   {
/* 410 */                     val = -32768;
/*     */                   }
/* 412 */                   if (val < 0) {
/* 413 */                     val |= 0x8000;
/*     */                   }
/* 415 */                   if (this.bigEndian) {
/*     */                     
/* 417 */                     this.convbuffer[ptr] = (byte)(val >>> 8);
/* 418 */                     this.convbuffer[ptr + 1] = (byte)val;
/*     */                   }
/*     */                   else {
/*     */                     
/* 422 */                     this.convbuffer[ptr] = (byte)val;
/* 423 */                     this.convbuffer[ptr + 1] = (byte)(val >>> 8);
/*     */                   } 
/* 425 */                   ptr += 2 * this.oggInfo.channels;
/*     */                 } 
/*     */               } 
/*     */               
/* 429 */               int bytesToWrite = 2 * this.oggInfo.channels * bout;
/* 430 */               this.pcmBuffer.put(this.convbuffer, 0, bytesToWrite);
/* 431 */               wrote = true;
/* 432 */               this.dspState.synthesis_read(bout);
/*     */             } 
/*     */           } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 440 */           if (this.page.eos() != 0)
/*     */           {
/* 442 */             this.endOfBitStream = true;
/*     */           }
/*     */           
/* 445 */           if (!this.endOfBitStream && wrote) {
/*     */             return;
/*     */           }
/*     */         } 
/*     */ 
/*     */ 
/*     */         
/* 452 */         if (!this.endOfBitStream) {
/*     */           
/* 454 */           this.bytes = 0;
/* 455 */           int index = this.syncState.buffer(4096);
/* 456 */           if (index >= 0) {
/*     */             
/* 458 */             this.buffer = this.syncState.data;
/*     */             
/*     */             try {
/* 461 */               this.bytes = this.input.read(this.buffer, index, 4096);
/*     */             }
/* 463 */             catch (Exception e) {
/*     */               
/* 465 */               logger.log(Level.SEVERE, "Failure during vorbis decoding", e);
/* 466 */               this.endOfStream = true;
/*     */ 
/*     */               
/*     */               return;
/*     */             } 
/*     */           } else {
/* 472 */             this.bytes = 0;
/*     */           } 
/* 474 */           this.syncState.wrote(this.bytes);
/* 475 */           if (this.bytes == 0)
/*     */           {
/* 477 */             this.endOfBitStream = true;
/*     */           }
/*     */         } 
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/* 484 */       this.streamState.clear();
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 489 */       this.vorbisBlock.clear();
/* 490 */       this.dspState.clear();
/* 491 */       this.oggInfo.clear();
/*     */     } 
/*     */ 
/*     */     
/* 495 */     this.syncState.clear();
/* 496 */     this.endOfStream = true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int read() {
/* 505 */     if (this.readIndex >= this.pcmBuffer.position()) {
/*     */       
/* 507 */       this.pcmBuffer.clear();
/* 508 */       readPCM();
/* 509 */       this.readIndex = 0;
/*     */     } 
/* 511 */     if (this.readIndex >= this.pcmBuffer.position())
/*     */     {
/* 513 */       return -1;
/*     */     }
/*     */     
/* 516 */     int value = this.pcmBuffer.get(this.readIndex);
/* 517 */     if (value < 0)
/*     */     {
/* 519 */       value = 256 + value;
/*     */     }
/* 521 */     this.readIndex++;
/*     */     
/* 523 */     return value;
/*     */   }
/*     */ 
/*     */   
/*     */   public byte readByte() {
/* 528 */     if (this.readIndex >= this.pcmBuffer.position()) {
/*     */       
/* 530 */       this.pcmBuffer.clear();
/* 531 */       readPCM();
/* 532 */       this.readIndex = 0;
/*     */     } 
/* 534 */     if (this.readIndex >= this.pcmBuffer.position())
/*     */     {
/* 536 */       return -1;
/*     */     }
/*     */     
/* 539 */     byte value = this.pcmBuffer.get(this.readIndex);
/* 540 */     this.readIndex++;
/*     */     
/* 542 */     return value;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   boolean atEnd() {
/* 550 */     return (this.endOfStream && this.readIndex >= this.pcmBuffer.position());
/*     */   }
/*     */   
/*     */   public void close() {}
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\sound\formats\OggInputStream.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */