/*     */ package org.newdawn.slick.opengl;
/*     */ 
/*     */ import java.io.BufferedInputStream;
/*     */ import java.io.File;
/*     */ import java.io.FileInputStream;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.lang.ref.SoftReference;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.nio.ByteOrder;
/*     */ import java.nio.IntBuffer;
/*     */ import java.util.HashMap;
/*     */ import org.lwjgl.BufferUtils;
/*     */ import org.lwjgl.opengl.GL11;
/*     */ import org.lwjgl.opengl.glu.GLU;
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
/*     */ public class InternalTextureLoader
/*     */ {
/*  29 */   private static final InternalTextureLoader loader = new InternalTextureLoader();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static InternalTextureLoader get() {
/*  37 */     return loader;
/*     */   }
/*     */ 
/*     */   
/*  41 */   private HashMap texturesLinear = new HashMap();
/*     */   
/*  43 */   private HashMap texturesNearest = new HashMap();
/*     */   
/*  45 */   private int dstPixelFormat = 6408;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean deferred;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setDeferredLoading(boolean deferred) {
/*  62 */     this.deferred = deferred;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isDeferredLoading() {
/*  71 */     return this.deferred;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void clear() {
/*  78 */     this.texturesLinear.clear();
/*  79 */     this.texturesNearest.clear();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void set16BitMode() {
/*  86 */     this.dstPixelFormat = 32859;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int createTextureID() {
/*  96 */     IntBuffer tmp = createIntBuffer(1);
/*  97 */     GL11.glGenTextures(tmp);
/*  98 */     return tmp.get(0);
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
/*     */   public Texture getTexture(File source, boolean flipped, int filter) throws IOException {
/* 111 */     String resourceName = source.getAbsolutePath();
/* 112 */     InputStream in = new FileInputStream(source);
/*     */     
/* 114 */     return getTexture(in, resourceName, flipped, filter, null);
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
/*     */   public Texture getTexture(File source, boolean flipped, int filter, int[] transparent) throws IOException {
/* 128 */     String resourceName = source.getAbsolutePath();
/* 129 */     InputStream in = new FileInputStream(source);
/*     */     
/* 131 */     return getTexture(in, resourceName, flipped, filter, transparent);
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
/*     */   public Texture getTexture(String resourceName, boolean flipped, int filter) throws IOException {
/* 144 */     InputStream in = ResourceLoader.getResourceAsStream(resourceName);
/*     */     
/* 146 */     return getTexture(in, resourceName, flipped, filter, null);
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
/*     */   public Texture getTexture(String resourceName, boolean flipped, int filter, int[] transparent) throws IOException {
/* 160 */     InputStream in = ResourceLoader.getResourceAsStream(resourceName);
/*     */     
/* 162 */     return getTexture(in, resourceName, flipped, filter, transparent);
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
/*     */   public Texture getTexture(InputStream in, String resourceName, boolean flipped, int filter) throws IOException {
/* 175 */     return getTexture(in, resourceName, flipped, filter, null);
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
/*     */   public TextureImpl getTexture(InputStream in, String resourceName, boolean flipped, int filter, int[] transparent) throws IOException {
/* 190 */     if (this.deferred) {
/* 191 */       return new DeferredTexture(in, resourceName, flipped, filter, transparent);
/*     */     }
/*     */     
/* 194 */     HashMap hash = this.texturesLinear;
/* 195 */     if (filter == 9728) {
/* 196 */       hash = this.texturesNearest;
/*     */     }
/*     */     
/* 199 */     String resName = resourceName;
/* 200 */     if (transparent != null) {
/* 201 */       resName = resName + ":" + transparent[0] + ":" + transparent[1] + ":" + transparent[2];
/*     */     }
/*     */     
/* 204 */     SoftReference ref = (SoftReference)hash.get(resName);
/* 205 */     if (ref != null) {
/* 206 */       TextureImpl textureImpl = ref.get();
/* 207 */       if (textureImpl != null) {
/* 208 */         return textureImpl;
/*     */       }
/* 210 */       hash.remove(resName);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 216 */       GL11.glGetError();
/* 217 */     } catch (NullPointerException e) {
/* 218 */       throw new RuntimeException("Image based resources must be loaded as part of init() or the game loop. They cannot be loaded before initialisation.");
/*     */     } 
/*     */     
/* 221 */     TextureImpl tex = getTexture(in, resourceName, 3553, filter, filter, flipped, transparent);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 226 */     hash.put(resName, new SoftReference(tex));
/*     */     
/* 228 */     return tex;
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
/*     */   private TextureImpl getTexture(InputStream in, String resourceName, int target, int magFilter, int minFilter, boolean flipped, int[] transparent) throws IOException {
/* 251 */     int textureID = createTextureID();
/* 252 */     TextureImpl texture = new TextureImpl(resourceName, target, textureID);
/*     */ 
/*     */     
/* 255 */     GL11.glBindTexture(target, textureID);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 265 */     LoadableImageData imageData = ImageDataFactory.getImageDataFor(resourceName);
/* 266 */     ByteBuffer textureBuffer = imageData.loadImage(new BufferedInputStream(in), flipped, transparent);
/*     */     
/* 268 */     int width = imageData.getWidth();
/* 269 */     int height = imageData.getHeight();
/* 270 */     boolean hasAlpha = (imageData.getDepth() == 32);
/*     */     
/* 272 */     texture.setTextureWidth(imageData.getTexWidth());
/* 273 */     texture.setTextureHeight(imageData.getTexHeight());
/*     */     
/* 275 */     int texWidth = texture.getTextureWidth();
/* 276 */     int texHeight = texture.getTextureHeight();
/*     */     
/* 278 */     IntBuffer temp = BufferUtils.createIntBuffer(16);
/* 279 */     GL11.glGetInteger(3379, temp);
/* 280 */     int max = temp.get(0);
/* 281 */     if (texWidth > max || texHeight > max) {
/* 282 */       throw new IOException("Attempt to allocate a texture to big for the current hardware");
/*     */     }
/*     */     
/* 285 */     int srcPixelFormat = hasAlpha ? 6408 : 6407;
/* 286 */     int componentCount = hasAlpha ? 4 : 3;
/*     */     
/* 288 */     texture.setWidth(width);
/* 289 */     texture.setHeight(height);
/* 290 */     texture.setAlpha(hasAlpha);
/*     */     
/* 292 */     GL11.glTexParameteri(target, 10241, minFilter);
/* 293 */     GL11.glTexParameteri(target, 10240, magFilter);
/*     */     
/* 295 */     if (minFilter == 9985) {
/*     */       
/* 297 */       GLU.gluBuild2DMipmaps(3553, componentCount, texWidth, texHeight, srcPixelFormat, 5121, textureBuffer);
/*     */     
/*     */     }
/*     */     else {
/*     */       
/* 302 */       GL11.glTexImage2D(target, 0, this.dstPixelFormat, get2Fold(width), get2Fold(height), 0, srcPixelFormat, 5121, textureBuffer);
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
/* 313 */     return texture;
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
/*     */   public Texture createTexture(int width, int height) throws IOException {
/* 325 */     ImageData ds = new EmptyImageData(width, height);
/*     */     
/* 327 */     return getTexture(ds, 9728);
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
/*     */   public Texture getTexture(ImageData dataSource, int filter) throws IOException {
/* 340 */     int target = 3553;
/*     */ 
/*     */     
/* 343 */     int textureID = createTextureID();
/* 344 */     TextureImpl texture = new TextureImpl("generated:" + dataSource, target, textureID);
/*     */     
/* 346 */     int minFilter = filter;
/* 347 */     int magFilter = filter;
/* 348 */     boolean flipped = false;
/*     */ 
/*     */     
/* 351 */     GL11.glBindTexture(target, textureID);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 360 */     ByteBuffer textureBuffer = dataSource.getImageBufferData();
/*     */     
/* 362 */     int width = dataSource.getWidth();
/* 363 */     int height = dataSource.getHeight();
/* 364 */     boolean hasAlpha = (dataSource.getDepth() == 32);
/*     */     
/* 366 */     texture.setTextureWidth(dataSource.getTexWidth());
/* 367 */     texture.setTextureHeight(dataSource.getTexHeight());
/*     */     
/* 369 */     int texWidth = texture.getTextureWidth();
/* 370 */     int texHeight = texture.getTextureHeight();
/*     */     
/* 372 */     int srcPixelFormat = hasAlpha ? 6408 : 6407;
/* 373 */     int componentCount = hasAlpha ? 4 : 3;
/*     */     
/* 375 */     texture.setWidth(width);
/* 376 */     texture.setHeight(height);
/* 377 */     texture.setAlpha(hasAlpha);
/*     */     
/* 379 */     IntBuffer temp = BufferUtils.createIntBuffer(16);
/* 380 */     GL11.glGetInteger(3379, temp);
/* 381 */     int max = temp.get(0);
/* 382 */     if (texWidth > max || texHeight > max) {
/* 383 */       throw new IOException("Attempt to allocate a texture to big for the current hardware");
/*     */     }
/*     */     
/* 386 */     GL11.glTexParameteri(target, 10241, minFilter);
/* 387 */     GL11.glTexParameteri(target, 10240, magFilter);
/*     */     
/* 389 */     if (minFilter == 9985) {
/*     */       
/* 391 */       GLU.gluBuild2DMipmaps(3553, componentCount, texWidth, texHeight, srcPixelFormat, 5121, textureBuffer);
/*     */     
/*     */     }
/*     */     else {
/*     */       
/* 396 */       GL11.glTexImage2D(target, 0, this.dstPixelFormat, get2Fold(width), get2Fold(height), 0, srcPixelFormat, 5121, textureBuffer);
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
/* 407 */     return texture;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int get2Fold(int fold) {
/* 417 */     int ret = 2;
/* 418 */     while (ret < fold) {
/* 419 */       ret *= 2;
/*     */     }
/* 421 */     return ret;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static IntBuffer createIntBuffer(int size) {
/* 432 */     ByteBuffer temp = ByteBuffer.allocateDirect(4 * size);
/* 433 */     temp.order(ByteOrder.nativeOrder());
/*     */     
/* 435 */     return temp.asIntBuffer();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\newdawn\slick\opengl\InternalTextureLoader.class
 * Java compiler version: 4 (48.0)
 * JD-Core Version:       1.1.3
 */