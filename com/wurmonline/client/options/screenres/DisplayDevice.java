/*    */ package com.wurmonline.client.options.screenres;
/*    */ 
/*    */ import com.wurmonline.client.GameCrashedException;
/*    */ import java.util.Arrays;
/*    */ import java.util.Collection;
/*    */ import java.util.HashMap;
/*    */ import java.util.Map;
/*    */ import org.lwjgl.LWJGLException;
/*    */ import org.lwjgl.opengl.Display;
/*    */ import org.lwjgl.opengl.DisplayMode;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class DisplayDevice
/*    */ {
/*    */   private static DisplayDevice instance;
/*    */   public DisplayResolution[] resolutions;
/*    */   
/*    */   public static DisplayDevice getInstance() {
/* 28 */     if (instance == null)
/*    */     {
/* 30 */       instance = new DisplayDevice();
/*    */     }
/* 32 */     return instance;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   DisplayDevice() {
/*    */     try {
/* 46 */       Map<String, DisplayResolution> resolutionMap = new HashMap<>();
/* 47 */       for (DisplayMode mode : Display.getAvailableDisplayModes()) {
/*    */         
/* 49 */         int height = mode.getHeight();
/* 50 */         int width = mode.getWidth();
/* 51 */         int bpp = mode.getBitsPerPixel();
/* 52 */         if (bpp >= 24 && height >= 480 && width >= 640) {
/*    */ 
/*    */ 
/*    */ 
/*    */           
/* 57 */           String key = height + " " + width;
/* 58 */           DisplayResolution resolution = resolutionMap.get(key);
/* 59 */           if (resolution == null) {
/*    */             
/* 61 */             resolution = new DisplayResolution(width, height);
/* 62 */             resolutionMap.put(key, resolution);
/*    */           } 
/* 64 */           resolution.addRate(mode.getFrequency());
/*    */         } 
/*    */       } 
/* 67 */       Collection<DisplayResolution> resCollection = resolutionMap.values();
/* 68 */       this.resolutions = resCollection.<DisplayResolution>toArray(new DisplayResolution[resCollection.size()]);
/* 69 */       Arrays.sort((Object[])this.resolutions);
/*    */       
/* 71 */       for (DisplayResolution res : this.resolutions)
/*    */       {
/* 73 */         res.compile();
/*    */       }
/*    */     }
/* 76 */     catch (LWJGLException e) {
/*    */       
/* 78 */       throw GameCrashedException.forFailure("Error getting display info", e);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public DisplayResolution getResolution(int width, int height) {
/* 84 */     for (DisplayResolution candidate : this.resolutions) {
/*    */       
/* 86 */       if (candidate.width == width && candidate.height == height)
/*    */       {
/* 88 */         return candidate;
/*    */       }
/*    */     } 
/* 91 */     return this.resolutions[0];
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\options\screenres\DisplayDevice.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */