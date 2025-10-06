/*     */ package com.wurmonline.client.util;
/*     */ 
/*     */ import com.wurmonline.client.WurmClientBase;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.Frustum;
/*     */ import java.nio.FloatBuffer;
/*     */ import org.lwjgl.opengl.GL11;
/*     */ import org.lwjgl.opengl.GLContext;
/*     */ import org.lwjgl.util.glu.GLU;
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
/*     */ public class GLHelper
/*     */ {
/*     */   public static GLSupport occlusionQueries;
/*     */   private static boolean isAnisoAvailable;
/*     */   private static int maxAnisoAvailable;
/*     */   
/*     */   public enum GLSupport
/*     */   {
/*  42 */     CORE,
/*  43 */     EXT,
/*  44 */     NOT_SUPPORTED;
/*     */   }
/*     */ 
/*     */   
/*     */   private static boolean compressTextures = false;
/*     */ 
/*     */   
/*     */   private static boolean useInstancing;
/*     */ 
/*     */   
/*     */   private static int maxUBOSize;
/*     */ 
/*     */   
/*     */   private static int maxInstances;
/*     */ 
/*     */   
/*     */   private static boolean useDeferredShading;
/*     */ 
/*     */   
/*     */   public static void initialize() {
/*  64 */     isAnisoAvailable = WurmClientBase.isExtensionAvailable("GL_EXT_texture_filter_anisotropic");
/*  65 */     maxAnisoAvailable = GL11.glGetInteger(34047);
/*  66 */     compressTextures = WurmClientBase.isExtensionAvailable("GL_EXT_texture_compression_s3tc");
/*     */ 
/*     */     
/*  69 */     occlusionQueries = (GLContext.getCapabilities()).OpenGL15 ? GLSupport.CORE : (WurmClientBase.isExtensionAvailable("GL_ARB_occlusion_query") ? GLSupport.EXT : GLSupport.NOT_SUPPORTED);
/*     */ 
/*     */     
/*  72 */     useDeferredShading = (Options.rendererType.value() != 0 && Options.useFBO.inCore() && Options.useGLSL.inCore() && Options.useVBO.inCore() && (GLContext.getCapabilities()).OpenGL33);
/*     */     
/*  74 */     useInstancing = (useDeferredShading() && (GLContext.getCapabilities()).OpenGL33);
/*     */     
/*  76 */     if (useInstancing) {
/*     */       
/*  78 */       maxUBOSize = GL11.glGetInteger(35376);
/*  79 */       maxUBOSize = Math.min(maxUBOSize, 65536);
/*     */       
/*  81 */       if (maxUBOSize < 16000)
/*  82 */         useInstancing = false; 
/*  83 */       maxInstances = (maxUBOSize > 64000) ? 128 : 80;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static boolean canCompressTextures() {
/*  89 */     return compressTextures;
/*     */   }
/*     */ 
/*     */   
/*     */   public static void setCanCompressTextures(boolean canCompress) {
/*  94 */     compressTextures = canCompress;
/*     */   }
/*     */ 
/*     */   
/*     */   public static boolean isOcclusionQueryAvailable() {
/*  99 */     return (occlusionQueries != GLSupport.NOT_SUPPORTED);
/*     */   }
/*     */ 
/*     */   
/*     */   public static boolean useNormalMaps() {
/* 104 */     return (Options.normalMapping.value() && Options.useGLSL.inCore());
/*     */   }
/*     */ 
/*     */   
/*     */   public static boolean useDeferredShading() {
/* 109 */     return useDeferredShading;
/*     */   }
/*     */ 
/*     */   
/*     */   public static boolean useInstancing() {
/* 114 */     return useInstancing;
/*     */   }
/*     */ 
/*     */   
/*     */   public static int getMaxUBOSize() {
/* 119 */     return maxUBOSize;
/*     */   }
/*     */ 
/*     */   
/*     */   public static int getMaxInstances() {
/* 124 */     return maxInstances;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void setAnisotropicTextureFiltering() {
/*     */     int wantedAniso;
/* 136 */     if (!isAnisoAvailable) {
/*     */       return;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 142 */     switch (Options.anisotropicFilteringLevel.value()) {
/*     */       
/*     */       case 1:
/* 145 */         wantedAniso = 2;
/*     */         break;
/*     */       case 2:
/* 148 */         wantedAniso = 4;
/*     */         break;
/*     */       case 3:
/* 151 */         wantedAniso = 8;
/*     */         break;
/*     */       case 4:
/* 154 */         wantedAniso = 16;
/*     */         break;
/*     */       
/*     */       default:
/*     */         return;
/*     */     } 
/* 160 */     int newAniso = Math.min(maxAnisoAvailable, wantedAniso);
/* 161 */     GL11.glTexParameteri(3553, 34046, newAniso);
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
/*     */   public static String getInternalTextureFormatAsString(int aInternalFormat) {
/* 174 */     switch (aInternalFormat)
/*     */     
/*     */     { case 6407:
/* 177 */         lReturn = "GL_RGB";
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
/* 224 */         return lReturn;case 32847: lReturn = "GL_RGB4"; return lReturn;case 32849: lReturn = "GL_RGB8"; return lReturn;case 6408: lReturn = "GL_RGBA"; return lReturn;case 34029: lReturn = "GL_COMPRESSED_RGB"; return lReturn;case 33776: lReturn = "GL_COMPRESSED_RGB_S3TC_DXT1_EXT"; return lReturn;case 34030: lReturn = "GL_COMPRESSED_RGBA"; return lReturn;case 33777: lReturn = "GL_COMPRESSED_RGBA_S3TC_DXT1_EXT"; return lReturn;case 33778: lReturn = "GL_COMPRESSED_RGBA_S3TC_DXT3_EXT"; return lReturn;case 33779: lReturn = "GL_COMPRESSED_RGBA_S3TC_DXT5_EXT"; return lReturn;case 34025: lReturn = "GL_COMPRESSED_ALPHA"; return lReturn;case 34028: lReturn = "GL_COMPRESSED_INTENSITY"; return lReturn;case 34026: lReturn = "GL_COMPRESSED_LUMINANCE"; return lReturn;case 34027: lReturn = "GL_COMPRESSED_LUMINANCE_ALPHA"; return lReturn; }  String lReturn = "Unknown Internal format: " + aInternalFormat; return lReturn;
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
/*     */   public static float[] screenPosToWorld(int width, int height, int x, int y) {
/* 237 */     int[] viewport = { 0, 0, width, height };
/*     */ 
/*     */     
/* 240 */     FloatBuffer mvBuf = Frustum.modelviewBuffer;
/* 241 */     FloatBuffer pBuf = Frustum.projectionBuffer;
/*     */     
/* 243 */     mvBuf.clear();
/* 244 */     mvBuf.put(Frustum.mainFrustum.modelviewMatrix);
/* 245 */     mvBuf.flip();
/*     */     
/* 247 */     pBuf.clear();
/* 248 */     pBuf.put(Frustum.mainFrustum.projectionMatrix);
/* 249 */     pBuf.flip();
/*     */ 
/*     */     
/* 252 */     float winX = x;
/* 253 */     float winY = (viewport[3] - y);
/* 254 */     float winZ = 0.0F;
/*     */     
/* 256 */     FloatBuffer zBuf = BufferUtil.floatBuffer(1);
/* 257 */     zBuf.rewind();
/* 258 */     GL11.glReadPixels(x, (int)winY, 1, 1, 6402, 5126, zBuf);
/* 259 */     winZ = zBuf.get(0);
/*     */     
/* 261 */     float[] poss = new float[3];
/* 262 */     GLU.gluUnProject(winX, winY, winZ, mvBuf, pBuf, BufferUtil.wrap(viewport), BufferUtil.floatBuffer(3));
/* 263 */     BufferUtil.unwrap(poss);
/*     */     
/* 265 */     return poss;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static float[] screenPosOnPlane(int width, int height, int x, int y, int plane) {
/* 274 */     int[] viewport = { 0, 0, width, height };
/*     */ 
/*     */     
/* 277 */     int winX = x;
/* 278 */     int winY = height - y;
/*     */     
/* 280 */     FloatBuffer mvBuf = Frustum.modelviewBuffer;
/* 281 */     FloatBuffer pBuf = Frustum.projectionBuffer;
/*     */     
/* 283 */     mvBuf.clear();
/* 284 */     mvBuf.put(Frustum.mainFrustum.modelviewMatrix);
/* 285 */     mvBuf.flip();
/*     */     
/* 287 */     pBuf.clear();
/* 288 */     pBuf.put(Frustum.mainFrustum.projectionMatrix);
/* 289 */     pBuf.flip();
/*     */     
/* 291 */     float[] poss0 = new float[3];
/* 292 */     GLU.gluUnProject(winX, winY, 0.0F, mvBuf, pBuf, BufferUtil.wrap(viewport), BufferUtil.floatBuffer(3));
/* 293 */     BufferUtil.unwrap(poss0);
/*     */     
/* 295 */     float[] poss1 = new float[3];
/* 296 */     GLU.gluUnProject(winX, winY, 1.0F, mvBuf, pBuf, BufferUtil.wrap(viewport), BufferUtil.floatBuffer(3));
/* 297 */     BufferUtil.unwrap(poss1);
/*     */ 
/*     */     
/* 300 */     if (poss1[1] - poss0[1] == 0.0F)
/* 301 */       return new float[] { 0.0F, 0.0F }; 
/* 302 */     float f = poss0[1] / (poss1[1] - poss0[1]);
/* 303 */     float xc = poss0[0] - f * (poss1[0] - poss0[0]);
/* 304 */     float zc = poss0[2] - f * (poss1[2] - poss0[2]);
/* 305 */     return new float[] { xc, zc };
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
/*     */   public static boolean checkGlError(String prefix) {
/* 317 */     if (!Options.debugsEnabled.value())
/* 318 */       return false; 
/* 319 */     int count = 0;
/*     */     int error;
/* 321 */     while ((error = GL11.glGetError()) != 0) {
/*     */       
/* 323 */       count++;
/* 324 */       System.out.println(prefix + ": " + getGlErrorString(error));
/*     */     } 
/* 326 */     return (count > 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public static boolean checkGlError(String prefix, Object object) {
/* 331 */     if (!Options.debugsEnabled.value())
/* 332 */       return false; 
/* 333 */     int count = 0;
/*     */     int error;
/* 335 */     while ((error = GL11.glGetError()) != 0) {
/*     */       
/* 337 */       count++;
/* 338 */       System.out.println(prefix + object + ": " + getGlErrorString(error));
/*     */     } 
/* 340 */     return (count > 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public static String getGlErrorString(int error) {
/* 345 */     return GLU.gluErrorString(error) + " (" + error + ")";
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\clien\\util\GLHelper.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */