/*     */ package com.wurmonline.client.options;
/*     */ 
/*     */ import com.wurmonline.client.WurmClientBase;
/*     */ import com.wurmonline.client.options.screenres.DisplayDevice;
/*     */ import com.wurmonline.client.options.screenres.DisplayResolution;
/*     */ import com.wurmonline.client.options.screenres.FrameRate;
/*     */ import com.wurmonline.client.settings.Profile;
/*     */ import java.util.Set;
/*     */ import java.util.StringTokenizer;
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
/*     */ public final class DisplayOption
/*     */   extends Option
/*     */ {
/*     */   public boolean maximized;
/*     */   public boolean resizable;
/*     */   public int width;
/*     */   public int height;
/*     */   public int hz;
/*     */   public boolean fullscreen;
/*     */   
/*     */   DisplayOption(String aKey, Set<Option> aSet) {
/*  31 */     super(aKey, aSet);
/*     */     
/*  33 */     setString(null);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void setString(String newValue) {
/*  40 */     boolean _maximized = true;
/*  41 */     boolean _resizable = true;
/*  42 */     int _width = 1024;
/*  43 */     int _height = 768;
/*  44 */     int _hz = -1;
/*  45 */     boolean _fullscreen = false;
/*     */ 
/*     */     
/*  48 */     if (newValue == null) {
/*     */       
/*  50 */       String oldRenderer = Profile.properties.getProperty("game_renderer");
/*  51 */       String oldResolution = Profile.properties.getProperty("screen_device");
/*     */       
/*  53 */       if (oldRenderer != null && oldResolution != null) {
/*     */         
/*  55 */         int rendererIndex = Integer.parseInt(oldRenderer);
/*  56 */         newValue = ((rendererIndex == 0) ? 1 : 0) + ":false:" + oldResolution;
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/*  61 */     if (newValue != null) {
/*     */       
/*  63 */       StringTokenizer st = new StringTokenizer(newValue, ":");
/*     */ 
/*     */       
/*     */       try {
/*  67 */         st.nextToken();
/*  68 */         _maximized = Boolean.parseBoolean(st.nextToken());
/*     */         
/*  70 */         st.nextToken();
/*  71 */         _width = Integer.parseInt(st.nextToken());
/*  72 */         _height = Integer.parseInt(st.nextToken());
/*     */         
/*  74 */         st.nextToken();
/*  75 */         _hz = Integer.parseInt(st.nextToken());
/*  76 */         _fullscreen = Boolean.valueOf(st.nextToken()).booleanValue();
/*  77 */         if (st.hasMoreTokens())
/*     */         {
/*  79 */           _resizable = Boolean.valueOf(st.nextToken()).booleanValue();
/*     */         }
/*     */       }
/*  82 */       catch (Exception e) {
/*     */         
/*  84 */         System.out.println("Malformed screen setting: <" + newValue + ">");
/*     */       } 
/*     */     } 
/*     */     
/*  88 */     set(_maximized, _width, _height, _hz, _fullscreen, _resizable);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void set(boolean maximized, int aWidth, int aHeight, int aHz, boolean aFullscreen, boolean aResizable) {
/*  94 */     if (this.maximized != maximized || this.resizable != this.resizable || this.width != aWidth || this.height != aHeight || this.hz != aHz || this.fullscreen != aFullscreen)
/*     */     {
/*     */       
/*  97 */       WurmClientBase.setWindowDirty(true);
/*     */     }
/*  99 */     this.maximized = maximized;
/* 100 */     this.resizable = aResizable;
/* 101 */     this.width = aWidth;
/* 102 */     this.height = aHeight;
/* 103 */     this.hz = aHz;
/* 104 */     this.fullscreen = aFullscreen;
/*     */     
/* 106 */     validate();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   String valueString() {
/* 112 */     return "false:" + this.maximized + ":" + Character.MIN_VALUE + ":" + this.width + ":" + this.height + ":" + ' ' + ":" + this.hz + ":" + this.fullscreen + ":" + this.resizable;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void validate() {
/* 121 */     DisplayDevice tDevice = DisplayDevice.getInstance();
/*     */ 
/*     */     
/* 124 */     if (!this.resizable || this.width != 0 || this.height != 0) {
/*     */       
/* 126 */       if (this.width < 640)
/* 127 */         this.width = 640; 
/* 128 */       if (this.height < 480) {
/* 129 */         this.height = 480;
/*     */       }
/*     */     } 
/*     */     
/* 133 */     if (!this.fullscreen) {
/*     */       
/* 135 */       this.hz = -1;
/* 136 */       this.fullscreen = false;
/*     */       
/*     */       return;
/*     */     } 
/* 140 */     DisplayResolution tResolution = tDevice.getResolution(this.width, this.height);
/* 141 */     this.width = tResolution.width;
/* 142 */     this.height = tResolution.height;
/*     */     
/* 144 */     FrameRate tRate = tResolution.getRate(this.hz);
/* 145 */     this.hz = tRate.rate;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\options\DisplayOption.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */