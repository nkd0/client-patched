/*     */ package com.wurmonline.client.resources;
/*     */ 
/*     */ import com.wurmonline.client.GameCrashedException;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.terrain.TerrainTexture;
/*     */ import com.wurmonline.client.renderer.terrain.TilePropertiesXml;
/*     */ import com.wurmonline.client.renderer.terrain.weather.Weather;
/*     */ import com.wurmonline.client.resources.textures.IconLoader;
/*     */ import com.wurmonline.client.resources.textures.ResourceTextureLoader;
/*     */ import com.wurmonline.client.util.GLHelper;
/*     */ import com.wurmonline.client.util.HashUtil;
/*     */ import com.wurmonline.shared.constants.IconConstants;
/*     */ import com.wurmonline.shared.util.IoUtilities;
/*     */ import java.awt.image.BufferedImage;
/*     */ import java.io.BufferedInputStream;
/*     */ import java.io.File;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Arrays;
/*     */ import java.util.HashMap;
/*     */ import java.util.LinkedHashMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Set;
/*     */ import java.util.TreeSet;
/*     */ import java.util.logging.Level;
/*     */ import java.util.logging.Logger;
/*     */ import javax.imageio.ImageIO;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class Resources
/*     */ {
/*  37 */   private static final Logger logger = Logger.getLogger(Resources.class.getName());
/*     */ 
/*     */   
/*  40 */   private final Map<Pack, List<String>> packLog = new LinkedHashMap<>();
/*     */ 
/*     */   
/*  43 */   private final Map<String, ResourceUrl> resolvedResources = new HashMap<>(250);
/*     */   
/*  45 */   private List<Pack> packs = new ArrayList<>();
/*     */   
/*  47 */   private final Set<String> unresolvedResources = new TreeSet<>();
/*     */ 
/*     */ 
/*     */   
/*     */   private Pack rootPack;
/*     */ 
/*     */ 
/*     */   
/*     */   private File packDir;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Resources(File aPackDir, List<String> packNames) {
/*  61 */     if (Options.USE_DEV_DEBUG && logger.isLoggable(Level.FINER))
/*     */     {
/*  63 */       logger.entering(Resources.class.getName(), "Constructor", aPackDir);
/*     */     }
/*  65 */     this.packDir = aPackDir;
/*  66 */     if (!this.packDir.isDirectory()) {
/*     */       
/*  68 */       System.out.println("Pack directory does not exist, attemptint to create it.");
/*  69 */       boolean success = this.packDir.mkdir();
/*  70 */       if (!success)
/*     */       {
/*  72 */         throw GameCrashedException.forCrash("Could not create pack directory, exiting.");
/*     */       }
/*     */     } 
/*     */     
/*  76 */     selectPacks(packNames);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void selectPacks(List<String> packNames) {
/*  87 */     this.rootPack = new InternalPack();
/*  88 */     this.rootPack.init(this);
/*     */     
/*  90 */     for (String packName : packNames) {
/*     */       
/*  92 */       File file = new File(this.packDir, packName);
/*     */ 
/*     */       
/*     */       try {
/*  96 */         JarPack pack = new JarPack(file);
/*  97 */         pack.init(this);
/*  98 */         this.packs.add(pack);
/*  99 */         System.out.println("Loaded pack " + packName + " (" + pack.getVersion() + ")");
/*     */       }
/* 101 */       catch (IOException e) {
/*     */         
/* 103 */         System.out.println("Failed to load pack " + file + ": " + e);
/* 104 */         e.printStackTrace();
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private ResourceUrl findResource(String resourceName) {
/* 111 */     for (Pack pack : this.packs) {
/*     */       
/* 113 */       ResourceUrl resourceUrl = pack.getResource(resourceName);
/*     */       
/* 115 */       if (resourceUrl != null) {
/* 116 */         return resourceUrl;
/*     */       }
/*     */     } 
/* 119 */     ResourceUrl url = this.rootPack.getResource(resourceName);
/* 120 */     if (url != null) {
/* 121 */       return url;
/*     */     }
/* 123 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public ResourceUrl getResource(String resourceName) {
/* 129 */     ResourceUrl url = this.resolvedResources.get(resourceName);
/* 130 */     if (url != null) return url;
/*     */ 
/*     */     
/* 133 */     url = findResource(resourceName);
/*     */ 
/*     */     
/* 136 */     if (url == null) {
/*     */ 
/*     */       
/* 139 */       synchronized (this.unresolvedResources) { this.unresolvedResources.add(resourceName); }
/*     */ 
/*     */       
/* 142 */       if (resourceName.lastIndexOf('.') >= 0)
/*     */       {
/* 144 */         url = getResource(resourceName.substring(0, resourceName.lastIndexOf('.')));
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 149 */     this.resolvedResources.put(resourceName, url);
/* 150 */     return url;
/*     */   }
/*     */ 
/*     */   
/*     */   public InputStream getResourceAsStream(String resourceName) throws IOException {
/* 155 */     ResourceUrl url = getResource(resourceName);
/* 156 */     if (url == null)
/* 157 */       throw new IOException(resourceName + " not found"); 
/* 158 */     return url.openStream();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public BufferedImage getResourceAsImage(String resourceName) {
/*     */     try {
/* 165 */       InputStream streamBuffer = getResourceAsStream(resourceName);
/* 166 */       BufferedImage imageBuffer = ImageIO.read(streamBuffer);
/* 167 */       streamBuffer.close();
/* 168 */       return imageBuffer;
/*     */     }
/* 170 */     catch (IOException e) {
/*     */       
/* 172 */       System.out.println("Unable to load resource " + resourceName);
/* 173 */       e.printStackTrace();
/* 174 */       return null;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public String getResourceAsString(String resourceName) {
/* 180 */     if (resourceName == null || resourceName.length() == 0) {
/*     */       
/* 182 */       System.out.println("Invalid resource request, empty name string");
/* 183 */       (new Throwable()).printStackTrace();
/* 184 */       return "";
/*     */     } 
/*     */     
/* 187 */     ResourceUrl url = getResource(resourceName);
/* 188 */     if (url == null) {
/*     */       
/* 190 */       System.out.println("Missing required resource: " + resourceName);
/* 191 */       return "";
/*     */     } 
/*     */     
/* 194 */     BufferedInputStream f = null;
/*     */     
/*     */     try {
/* 197 */       byte[] buffer = new byte[(int)url.getSize()];
/* 198 */       f = new BufferedInputStream(url.openStream());
/* 199 */       f.read(buffer);
/* 200 */       return new String(buffer);
/*     */     }
/* 202 */     catch (IOException e) {
/*     */       
/* 204 */       System.out.println("Error while loading resource: " + resourceName);
/* 205 */       e.printStackTrace();
/* 206 */       return "";
/*     */     }
/*     */     finally {
/*     */       
/* 210 */       IoUtilities.closeClosable(f);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean resourceExists(String resourceName, boolean fallback) {
/* 216 */     if (!fallback) {
/* 217 */       getResource(resourceName);
/* 218 */       synchronized (this.unresolvedResources) { if (this.unresolvedResources.contains(resourceName))
/*     */         {
/* 220 */           return false;
/*     */         } }
/*     */ 
/*     */     
/*     */     }
/* 225 */     else if (getResource(resourceName) == null) {
/*     */       
/* 227 */       return false;
/*     */     } 
/*     */ 
/*     */     
/* 231 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setDevMode(boolean isDev) {
/* 237 */     if (!isDev) {
/*     */       return;
/*     */     }
/*     */ 
/*     */     
/* 242 */     List<Pack> devPacks = new ArrayList<>();
/* 243 */     File[] files = this.packDir.listFiles();
/*     */     
/* 245 */     for (File file : files) {
/*     */       
/* 247 */       String name = file.getName();
/* 248 */       if (name.startsWith("dev_") && name.endsWith(".jar")) {
/*     */         
/*     */         try {
/*     */           
/* 252 */           Pack devPack = new JarPack(file);
/* 253 */           devPack.init(this);
/* 254 */           devPacks.add(devPack);
/* 255 */           System.out.println("Loaded pack " + devPack.getName());
/*     */         }
/* 257 */         catch (IOException e) {
/*     */           
/* 259 */           System.out.println("Failed to load pack " + file + ": " + e);
/* 260 */           e.printStackTrace();
/*     */         } 
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 266 */     if (devPacks.isEmpty()) {
/*     */       return;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 275 */     Map<String, ResourceUrl> oldResolved = new HashMap<>(this.resolvedResources);
/* 276 */     this.resolvedResources.clear();
/* 277 */     synchronized (this.unresolvedResources) { this.unresolvedResources.clear(); }
/*     */ 
/*     */     
/* 280 */     devPacks.addAll(this.packs);
/*     */     
/* 282 */     this.packs = devPacks;
/*     */ 
/*     */     
/* 285 */     boolean reloadIcons = false;
/*     */     
/* 287 */     for (Map.Entry<String, ResourceUrl> entry : oldResolved.entrySet()) {
/*     */       
/* 289 */       ResourceUrl oldUrl = entry.getValue();
/* 290 */       ResourceUrl newUrl = getResource(entry.getKey());
/*     */ 
/*     */       
/* 293 */       if (newUrl != null && !newUrl.equals(oldUrl)) {
/*     */ 
/*     */         
/* 296 */         boolean iconsFound = false;
/* 297 */         for (String iconResName : IconConstants.ICON_SHEET_FILE_NAMES) {
/*     */           
/* 299 */           if (iconResName.equals(entry.getKey())) {
/*     */             
/* 301 */             iconsFound = true;
/*     */             
/*     */             break;
/*     */           } 
/*     */         } 
/* 306 */         if (iconsFound) {
/*     */ 
/*     */           
/* 309 */           reloadIcons = true;
/*     */           
/*     */           continue;
/*     */         } 
/* 313 */         ResourceTextureLoader.reload(oldUrl, newUrl);
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 318 */     TilePropertiesXml.reloadTiles();
/* 319 */     if (GLHelper.useNormalMaps()) {
/* 320 */       TerrainTexture.reloadNormalMaps();
/*     */     }
/* 322 */     (Weather.getInstance()).sky.reloadTextures();
/*     */     
/* 324 */     if (reloadIcons) {
/*     */ 
/*     */       
/* 327 */       IconLoader.initIcons();
/*     */       
/* 329 */       IconLoader.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 338 */     if (!this.packLog.isEmpty()) {
/*     */       
/* 340 */       for (Map.Entry<Pack, List<String>> entry : this.packLog.entrySet()) {
/*     */         
/* 342 */         System.out.println("Messages for pack " + ((Pack)entry.getKey()).getName());
/* 343 */         for (String line : entry.getValue())
/*     */         {
/* 345 */           System.out.println(line);
/*     */         }
/*     */       } 
/* 348 */       System.out.println("End of pack log.");
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   void logPackMessage(Pack pack, String message) {
/* 354 */     List<String> list = this.packLog.get(pack);
/* 355 */     if (list == null) {
/*     */       
/* 357 */       list = new ArrayList<>();
/* 358 */       this.packLog.put(pack, list);
/*     */     } 
/* 360 */     list.add(message);
/*     */   }
/*     */ 
/*     */   
/*     */   public void getState(String resource) {
/* 365 */     ResourceUrl r = this.resolvedResources.get(resource);
/* 366 */     System.out.println((r == null) ? "not loaded" : r.toString());
/*     */   }
/*     */ 
/*     */   
/*     */   public void getAllState(String prefix) {
/* 371 */     boolean found = false;
/* 372 */     String[] keys = (String[])this.resolvedResources.keySet().toArray((Object[])new String[0]);
/* 373 */     Arrays.sort((Object[])keys);
/* 374 */     for (String key : keys) {
/*     */       
/* 376 */       if (prefix == null || key.startsWith(prefix)) {
/*     */         
/* 378 */         System.out.println(key + ": " + this.resolvedResources.get(key));
/* 379 */         found = true;
/*     */       } 
/*     */     } 
/* 382 */     if (!found)
/*     */     {
/* 384 */       System.out.println("No loaded resources matched.");
/*     */     }
/*     */     
/* 387 */     found = false;
/* 388 */     synchronized (this.unresolvedResources) { for (String mapping : this.unresolvedResources) {
/*     */         
/* 390 */         if (prefix == null || mapping.startsWith(prefix)) {
/*     */           
/* 392 */           System.out.println(mapping + ": not found");
/* 393 */           found = true;
/*     */         } 
/*     */       }  }
/* 396 */      if (!found)
/*     */     {
/* 398 */       System.out.println("No unresolved resources matched.");
/*     */     }
/*     */   }
/*     */   
/*     */   public static void debugResource(ResourceUrl url) {
/*     */     String hash;
/* 404 */     if (url == null) {
/*     */       
/* 406 */       System.out.println("Null resource");
/*     */       
/*     */       return;
/*     */     } 
/* 410 */     long size = url.getSize();
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 415 */       InputStream is = url.openStream();
/* 416 */       hash = HashUtil.hash(is);
/*     */     }
/* 418 */     catch (IOException e) {
/*     */       
/* 420 */       e.printStackTrace();
/* 421 */       hash = "<error>";
/*     */     } 
/*     */     
/* 424 */     System.out.println("Resource " + url + " has size=" + size + " and hash=" + hash);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\resources\Resources.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */