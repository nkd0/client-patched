/*     */ package org.newdawn.slick.openal;
/*     */ 
/*     */ import java.io.IOException;
/*     */ import java.net.URL;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.nio.IntBuffer;
/*     */ import org.lwjgl.BufferUtils;
/*     */ import org.lwjgl.openal.AL10;
/*     */ import org.lwjgl.openal.OpenALException;
/*     */ import org.newdawn.slick.util.Log;
/*     */ import org.newdawn.slick.util.ResourceLoader;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class OpenALStreamPlayer
/*     */ {
/*     */   public static final int BUFFER_COUNT = 3;
/*     */   private static final int sectionSize = 40960;
/*  27 */   private byte[] buffer = new byte[40960];
/*     */   
/*     */   private IntBuffer bufferNames;
/*     */   
/*  31 */   private ByteBuffer bufferData = BufferUtils.createByteBuffer(40960);
/*     */   
/*  33 */   private IntBuffer unqueued = BufferUtils.createIntBuffer(1);
/*     */ 
/*     */   
/*     */   private int source;
/*     */ 
/*     */   
/*     */   private int remainingBufferCount;
/*     */ 
/*     */   
/*     */   private boolean loop;
/*     */ 
/*     */   
/*     */   private boolean done = true;
/*     */ 
/*     */   
/*     */   private AudioInputStream audio;
/*     */   
/*     */   private String ref;
/*     */   
/*     */   private URL url;
/*     */ 
/*     */   
/*     */   public OpenALStreamPlayer(int source, String ref) {
/*  56 */     this.source = source;
/*  57 */     this.ref = ref;
/*     */     
/*  59 */     this.bufferNames = BufferUtils.createIntBuffer(3);
/*  60 */     AL10.alGenBuffers(this.bufferNames);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public OpenALStreamPlayer(int source, URL url) {
/*  70 */     this.source = source;
/*  71 */     this.url = url;
/*     */     
/*  73 */     this.bufferNames = BufferUtils.createIntBuffer(3);
/*  74 */     AL10.alGenBuffers(this.bufferNames);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void initStreams() throws IOException {
/*  83 */     if (this.audio != null) {
/*  84 */       this.audio.close();
/*     */     }
/*     */     
/*  87 */     if (this.url != null) {
/*  88 */       this.audio = new OggInputStream(this.url.openStream());
/*     */     } else {
/*  90 */       this.audio = new OggInputStream(ResourceLoader.getResourceAsStream(this.ref));
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getSource() {
/* 100 */     return (this.url == null) ? this.ref : this.url.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void removeBuffers() {
/* 107 */     IntBuffer buffer = BufferUtils.createIntBuffer(1);
/* 108 */     int queued = AL10.alGetSourcei(this.source, 4117);
/*     */     
/* 110 */     while (queued > 0) {
/*     */       
/* 112 */       AL10.alSourceUnqueueBuffers(this.source, buffer);
/* 113 */       queued--;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void play(boolean loop) throws IOException {
/* 124 */     this.loop = loop;
/* 125 */     initStreams();
/*     */     
/* 127 */     this.done = false;
/*     */     
/* 129 */     AL10.alSourceStop(this.source);
/* 130 */     removeBuffers();
/* 131 */     AL10.alSourcei(this.source, 4103, 0);
/*     */     
/* 133 */     this.remainingBufferCount = 3;
/*     */     
/* 135 */     for (int i = 0; i < 3; i++) {
/* 136 */       stream(this.bufferNames.get(i));
/*     */     }
/*     */     
/* 139 */     AL10.alSourceQueueBuffers(this.source, this.bufferNames);
/* 140 */     AL10.alSourcePlay(this.source);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setup(float pitch, float gain) {
/* 150 */     AL10.alSourcef(this.source, 4099, pitch);
/* 151 */     AL10.alSourcef(this.source, 4106, gain);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean done() {
/* 161 */     return this.done;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void update() {
/* 171 */     if (this.done) {
/*     */       return;
/*     */     }
/*     */     
/* 175 */     int processed = AL10.alGetSourcei(this.source, 4118);
/* 176 */     while (processed > 0) {
/* 177 */       this.unqueued.clear();
/*     */       
/* 179 */       AL10.alSourceUnqueueBuffers(this.source, this.unqueued);
/* 180 */       if (stream(this.unqueued.get(0))) {
/* 181 */         AL10.alSourceQueueBuffers(this.source, this.unqueued);
/*     */       } else {
/* 183 */         this.remainingBufferCount--;
/* 184 */         if (this.remainingBufferCount == 0) {
/* 185 */           this.done = true;
/*     */         }
/*     */       } 
/* 188 */       processed--;
/*     */     } 
/*     */     
/* 191 */     int state = AL10.alGetSourcei(this.source, 4112);
/*     */     
/* 193 */     if (state != 4114) {
/* 194 */       AL10.alSourcePlay(this.source);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean stream(int bufferId) {
/*     */     try {
/* 206 */       int count = this.audio.read(this.buffer);
/*     */       
/* 208 */       if (count != -1) {
/* 209 */         this.bufferData.clear();
/* 210 */         this.bufferData.put(this.buffer, 0, count);
/* 211 */         this.bufferData.flip();
/*     */         
/* 213 */         int format = (this.audio.getChannels() > 1) ? 4355 : 4353;
/*     */         try {
/* 215 */           AL10.alBufferData(bufferId, format, this.bufferData, this.audio.getRate());
/* 216 */         } catch (OpenALException e) {
/* 217 */           e.printStackTrace();
/* 218 */           Log.error("Failed to loop buffer: " + bufferId + " " + format + " " + count + " " + this.audio.getRate());
/* 219 */           return false;
/*     */         }
/*     */       
/*     */       }
/* 223 */       else if (this.loop) {
/* 224 */         initStreams();
/* 225 */         stream(bufferId);
/*     */       } else {
/* 227 */         this.done = true;
/* 228 */         return false;
/*     */       } 
/*     */ 
/*     */       
/* 232 */       return true;
/* 233 */     } catch (IOException e) {
/* 234 */       Log.error(e);
/* 235 */       return false;
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\newdawn\slick\openal\OpenALStreamPlayer.class
 * Java compiler version: 4 (48.0)
 * JD-Core Version:       1.1.3
 */