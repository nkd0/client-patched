/*     */ package com.wurmonline.client.resources.textures;
/*     */ 
/*     */ import com.wurmonline.client.GameCrashedException;
/*     */ import com.wurmonline.client.WurmClientBase;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.backend.Backend;
/*     */ import com.wurmonline.client.resources.ResourceUrl;
/*     */ import com.wurmonline.client.util.BufferUtil;
/*     */ import java.awt.color.ColorSpace;
/*     */ import java.awt.image.BufferedImage;
/*     */ import java.awt.image.ColorModel;
/*     */ import java.awt.image.ComponentColorModel;
/*     */ import java.awt.image.WritableRaster;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.lang.ref.Reference;
/*     */ import java.lang.ref.ReferenceQueue;
/*     */ import java.lang.ref.WeakReference;
/*     */ import java.nio.IntBuffer;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Hashtable;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.WeakHashMap;
/*     */ import javax.imageio.ImageIO;
/*     */ import javax.imageio.ImageReader;
/*     */ import javax.imageio.metadata.IIOMetadata;
/*     */ import javax.imageio.metadata.IIOMetadataNode;
/*     */ import javax.imageio.stream.ImageInputStream;
/*     */ import org.lwjgl.opengl.GL11;
/*     */ import org.w3c.dom.NamedNodeMap;
/*     */ import org.w3c.dom.Node;
/*     */ import org.w3c.dom.NodeList;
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
/*     */ public final class ResourceTextureLoader
/*     */ {
/*     */   private static final String BROKEN_TEXTURE_RESOURCE = "img.texture.broken";
/*  59 */   private static final PreProcessedTextureData DATA_LOADING = new PreProcessedTextureData(null, 0, 0, false);
/*     */ 
/*     */   
/*  62 */   private static final Map<ResourceUrl, ResourceTexture> residentTextures = new WeakHashMap<>();
/*     */   
/*  64 */   private static final Map<ResourceUrl, PreProcessedTextureData> preparedTextureMap = new WeakHashMap<>();
/*     */   
/*  66 */   private static final Map<ResourceUrl, Reference<ResourceTexture>> loadedTextureMap = new WeakHashMap<>();
/*     */   
/*  68 */   private static final Map<Reference<ResourceTexture>, Integer> loadedTextureReverse = new WeakHashMap<>();
/*     */   
/*  70 */   private static final Map<Reference<ResourceTexture>, ResourceUrl> loadedTextureDebugReverse = new WeakHashMap<>();
/*     */   
/*  72 */   private static final ReferenceQueue<ResourceTexture> referenceQueue = new ReferenceQueue<>();
/*     */   
/*  74 */   private static final Map<Object, ResourceUrl> preRequestedTextures = new HashMap<>();
/*     */   
/*  76 */   private static final Map<Object, ResourceTexture> requestedTextures = new HashMap<>();
/*     */   
/*  78 */   private static final List<Integer> deleteTextures = new ArrayList<>(32);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  87 */   private static ColorModel glAlphaColorModel = new ComponentColorModel(ColorSpace.getInstance(1000), new int[] { 8, 8, 8, 8 }, true, false, 3, 0);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  94 */   private static ColorModel glColorModel = new ComponentColorModel(ColorSpace.getInstance(1000), new int[] { 8, 8, 8, 0 }, false, false, 1, 0);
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
/*     */   public static ResourceTexture getResidentTexture(String resourceName, boolean useWrap) {
/* 111 */     return getResidentTexture(resourceName, TextureLoader.Filter.MIPMAP, useWrap, true);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static ResourceTexture getResidentTexture(String resourceName, TextureLoader.Filter filter, boolean useWrap, boolean anisotropicFiltering) {
/* 117 */     return getInternalTexture(true, resourceName, filter, useWrap, true, anisotropicFiltering);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static ResourceTexture getNearestTexture(String resourceName) {
/* 124 */     return getInternalTexture(false, resourceName, TextureLoader.Filter.NEAREST, true, true, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public static ResourceTexture getNearestTextureNonScaling(String resourceName) {
/* 129 */     return getInternalTexture(false, resourceName, TextureLoader.Filter.NEAREST, true, false, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public static ResourceTexture getTexture(String resourceName) {
/* 134 */     return getInternalTexture(false, resourceName, TextureLoader.Filter.MIPMAP, true, true, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public static ResourceTexture getNowrapLinearTexture(String resourceName) {
/* 139 */     return getInternalTexture(false, resourceName, TextureLoader.Filter.LINEAR, false, true, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public static ResourceTexture getNowrapMipmapNearestTexture(String resourceName) {
/* 144 */     return getInternalTexture(false, resourceName, TextureLoader.Filter.MIPMAPNEAREST, false, true, true);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static ResourceTexture getInternalTexture(boolean resident, String resourceName, TextureLoader.Filter filter, boolean useWrap, boolean useScaling, boolean anisotropicFiltering) {
/* 152 */     ResourceUrl url = WurmClientBase.getResourceManager().getResource(resourceName);
/*     */     
/* 154 */     if (url == null) {
/*     */       
/* 156 */       if ("img.texture.broken".equals(resourceName))
/*     */       {
/* 158 */         throw GameCrashedException.forCrash("Could not load broken texture texture, crashing.");
/*     */       }
/*     */       
/* 161 */       System.out.println("No mapping found for " + resourceName);
/* 162 */       return getInternalTexture(resident, "img.texture.broken", TextureLoader.Filter.MIPMAP, useWrap, useScaling, anisotropicFiltering);
/*     */     } 
/*     */ 
/*     */     
/* 166 */     if (resident) {
/*     */       
/* 168 */       ResourceTexture resourceTexture = null;
/* 169 */       synchronized (loadedTextureMap) {
/*     */         
/* 171 */         resourceTexture = residentTextures.get(url);
/*     */       } 
/*     */       
/* 174 */       if (resourceTexture != null)
/*     */       {
/* 176 */         return resourceTexture;
/*     */       }
/*     */     } 
/*     */     
/* 180 */     ResourceTexture texture = getInternalTexture(url, filter, useWrap, useScaling, anisotropicFiltering);
/*     */ 
/*     */     
/* 183 */     if (resident)
/*     */     {
/* 185 */       synchronized (loadedTextureMap) {
/*     */         
/* 187 */         residentTextures.put(url, texture);
/*     */       } 
/*     */     }
/*     */     
/* 191 */     return texture;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static ResourceTexture getInternalTexture(ResourceUrl url, TextureLoader.Filter filter, boolean useWrap, boolean useScaling, boolean anisotropicFiltering) {
/* 197 */     Object key = new Object();
/*     */     
/* 199 */     prepareTexture(url, key, useScaling);
/*     */     
/* 201 */     return getPreparedTexture(url, key, filter, useWrap, anisotropicFiltering);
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
/*     */   public static ResourceTexture getPreparedTexture(ResourceUrl url, Object key) {
/* 216 */     return getPreparedTexture(url, key, TextureLoader.Filter.MIPMAP, true, true);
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
/*     */   private static ResourceTexture getPreparedTexture(ResourceUrl url, Object key, TextureLoader.Filter filter, boolean useWrap, boolean anisotropicFiltering) {
/* 238 */     ResourceTexture texture, loadedTexture = null;
/*     */     
/* 240 */     synchronized (loadedTextureMap) {
/*     */       
/* 242 */       loadedTexture = requestedTextures.remove(key);
/*     */     } 
/*     */     
/* 245 */     if (loadedTexture != null)
/*     */     {
/* 247 */       return loadedTexture;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 256 */     PreProcessedTextureData data = null;
/*     */     
/* 258 */     synchronized (loadedTextureMap) {
/*     */       
/* 260 */       data = preparedTextureMap.get(url);
/*     */     } 
/*     */     
/* 263 */     if (data == DATA_LOADING) {
/*     */ 
/*     */       
/* 266 */       System.out.println("Unloaded texture data requested: " + url);
/* 267 */       return null;
/*     */     } 
/* 269 */     if (data == null) {
/*     */ 
/*     */       
/* 272 */       System.out.println("Missing texture data requested: " + url);
/* 273 */       return null;
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 279 */     boolean compress = false;
/* 280 */     if (url.toString().startsWith("internal:"))
/*     */     {
/* 282 */       compress = false;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 288 */     if (data.getFrames() > 1) {
/* 289 */       texture = new ResourceTextureGif(data, url, filter, compress, useWrap, anisotropicFiltering);
/*     */     } else {
/* 291 */       texture = new ResourceTexture(data, url, filter, compress, useWrap, anisotropicFiltering);
/*     */     } 
/*     */     
/* 294 */     Reference<ResourceTexture> newRef = new WeakReference<>(texture, referenceQueue);
/* 295 */     texture.setReference(newRef);
/*     */     
/* 297 */     if (Options.SHOW_MODEL_LOADING)
/*     */     {
/* 299 */       System.out.println("Loading " + texture);
/*     */     }
/*     */     
/* 302 */     if (Backend.isGLThread()) {
/* 303 */       texture.reinit();
/*     */     } else {
/* 305 */       texture.setNeedReinit(true);
/*     */     } 
/* 307 */     synchronized (loadedTextureMap) {
/*     */       
/* 309 */       loadedTextureMap.put(url, newRef);
/*     */ 
/*     */       
/* 312 */       preRequestedTextures.remove(key);
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 317 */       for (Iterator<Map.Entry<Object, ResourceUrl>> it = preRequestedTextures.entrySet().iterator(); it.hasNext(); ) {
/*     */         
/* 319 */         Map.Entry<Object, ResourceUrl> entry = it.next();
/* 320 */         if (((ResourceUrl)entry.getValue()).equals(url)) {
/*     */           
/* 322 */           requestedTextures.put(entry.getKey(), texture);
/* 323 */           it.remove();
/*     */         } 
/*     */       } 
/*     */ 
/*     */       
/* 328 */       preparedTextureMap.remove(url);
/*     */       
/* 330 */       loadedTextureReverse.put(newRef, Integer.valueOf(texture.getId()));
/* 331 */       loadedTextureDebugReverse.put(newRef, url);
/*     */ 
/*     */       
/* 334 */       if (Options.modelsAreResident.value())
/*     */       {
/* 336 */         residentTextures.put(url, texture);
/*     */       }
/*     */     } 
/* 339 */     return texture;
/*     */   }
/*     */ 
/*     */   
/*     */   public static void unload() {
/* 344 */     synchronized (loadedTextureMap) {
/*     */       Reference<? extends ResourceTexture> ref;
/*     */       
/* 347 */       while ((ref = referenceQueue.poll()) != null) {
/*     */         
/* 349 */         Integer idbox = loadedTextureReverse.remove(ref);
/* 350 */         if (idbox == null)
/*     */           continue; 
/* 352 */         int textureId = idbox.intValue();
/* 353 */         ResourceUrl url = loadedTextureDebugReverse.remove(ref);
/*     */         
/* 355 */         if (Options.SHOW_MODEL_LOADING)
/*     */         {
/* 357 */           System.out.println("Unloading " + textureId + " (" + url + ")");
/*     */         }
/*     */         
/* 360 */         deleteTextures.add(idbox);
/*     */       } 
/*     */     } 
/*     */     
/* 364 */     for (Integer idbox : deleteTextures)
/*     */     {
/* 366 */       GL11.glDeleteTextures(idbox.intValue());
/*     */     }
/* 368 */     deleteTextures.clear();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void reload(ResourceUrl oldUrl, ResourceUrl newUrl) {
/*     */     PreProcessedTextureData data;
/*     */     TextureLoader.Filter filter;
/* 380 */     Reference<ResourceTexture> ref = loadedTextureMap.get(oldUrl);
/* 381 */     if (ref == null) {
/*     */       return;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 387 */     ResourceTexture texture = ref.get();
/* 388 */     if (texture == null) {
/*     */       return;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 395 */     if (newUrl.isDDS()) {
/*     */       
/* 397 */       System.out.println("Reloading <" + oldUrl + "> as DDS <" + newUrl + ">");
/* 398 */       data = loadDDSTexture(newUrl);
/*     */     } else {
/*     */ 
/*     */       
/*     */       try {
/*     */         
/* 404 */         BufferedImage img = ImageIO.read(newUrl.openStream());
/* 405 */         data = TextureLoader.preprocessImage(img, true);
/*     */       }
/* 407 */       catch (IOException e) {
/*     */ 
/*     */         
/* 410 */         throw GameCrashedException.forFailure("Unable to load texture data from " + newUrl, e);
/*     */       } 
/*     */     } 
/*     */     
/* 414 */     System.out.println("Reloading " + texture + " (was " + oldUrl + ")");
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 419 */     GL11.glBindTexture(3553, texture.id);
/* 420 */     IntBuffer buf = BufferUtil.newIntBuffer(4);
/* 421 */     GL11.glGetTexParameter(3553, 10242, buf);
/* 422 */     boolean useWrap = (buf.get() == 10497);
/*     */     
/* 424 */     buf.clear();
/* 425 */     GL11.glGetTexParameter(3553, 10241, buf);
/* 426 */     int rawFilter = buf.get();
/*     */     
/* 428 */     buf.clear();
/* 429 */     GL11.glGetTexParameter(3553, 34046, buf);
/* 430 */     int rawAniso = buf.get();
/*     */ 
/*     */     
/* 433 */     if (rawFilter == 9729) {
/* 434 */       filter = TextureLoader.Filter.LINEAR;
/* 435 */     } else if (rawFilter == 9728) {
/* 436 */       filter = TextureLoader.Filter.NEAREST;
/*     */     } else {
/* 438 */       filter = TextureLoader.Filter.MIPMAP;
/*     */     } 
/* 440 */     texture.setData(data, newUrl, filter, false, useWrap, (rawAniso > 0));
/*     */     
/* 442 */     if (Backend.isGLThread()) {
/* 443 */       texture.reinit();
/*     */     } else {
/* 445 */       texture.setNeedReinit(true);
/*     */     } 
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void prepareTexture(ResourceUrl url, Object key, boolean useScaling) {
/* 477 */     boolean shouldPrepare = false;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 486 */     synchronized (loadedTextureMap) {
/*     */ 
/*     */       
/* 489 */       Reference<ResourceTexture> oldRef = loadedTextureMap.get(url);
/*     */ 
/*     */       
/* 492 */       if (oldRef != null) {
/*     */         
/* 494 */         ResourceTexture texture = oldRef.get();
/*     */ 
/*     */         
/* 497 */         if (texture != null) {
/*     */ 
/*     */           
/* 500 */           requestedTextures.put(key, texture);
/*     */ 
/*     */           
/*     */           return;
/*     */         } 
/*     */       } 
/*     */ 
/*     */       
/* 508 */       preRequestedTextures.put(key, url);
/*     */ 
/*     */       
/* 511 */       if (!preparedTextureMap.containsKey(url)) {
/*     */ 
/*     */         
/* 514 */         preparedTextureMap.put(url, DATA_LOADING);
/* 515 */         shouldPrepare = true;
/*     */       } 
/*     */     } 
/*     */     
/* 519 */     if (shouldPrepare) {
/*     */       PreProcessedTextureData data;
/*     */ 
/*     */ 
/*     */       
/* 524 */       if (url.isDDS()) {
/*     */         
/* 526 */         data = loadDDSTexture(url);
/*     */       }
/* 528 */       else if (url.isGIF()) {
/*     */         
/* 530 */         data = loadGIFTexture(url);
/*     */       } else {
/*     */ 
/*     */         
/*     */         try {
/*     */           
/* 536 */           BufferedImage img = ImageIO.read(url.openStream());
/* 537 */           data = TextureLoader.preprocessImage(img, useScaling);
/*     */         }
/* 539 */         catch (IOException e) {
/*     */ 
/*     */           
/* 542 */           throw GameCrashedException.forFailure("Unable to load texture data from " + url, e);
/*     */         } 
/*     */       } 
/*     */       
/* 546 */       synchronized (loadedTextureMap)
/*     */       {
/*     */         
/* 549 */         preparedTextureMap.put(url, data);
/*     */       }
/*     */     
/*     */     } else {
/*     */       
/*     */       while (true) {
/*     */         
/* 556 */         synchronized (loadedTextureMap) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 563 */           if (preparedTextureMap.get(url) != DATA_LOADING) {
/*     */             return;
/*     */           }
/*     */         } 
/*     */ 
/*     */         
/* 569 */         Thread.yield();
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private static PreProcessedTextureData loadDDSTexture(ResourceUrl url) {
/* 576 */     PreProcessedTextureData data = null;
/*     */     
/*     */     try {
/* 579 */       InputStream in = url.openStream();
/* 580 */       DdsUtils.LittleEndianDataInput inLE = new DdsUtils.LittleEndianDataInput(in);
/* 581 */       int MAGIC = inLE.readInt();
/* 582 */       assert MAGIC == 542327876 : "Image file not DDS!";
/* 583 */       DdsUtils.DdsHeader hdr = DdsUtils.DdsHeader.read(inLE);
/* 584 */       int dataSize = DdsUtils.DdsHeader.getTotStreamSize(hdr);
/* 585 */       byte[] compressedData = new byte[dataSize];
/* 586 */       int remains = dataSize;
/* 587 */       int currOffs = 0;
/* 588 */       while (remains != 0) {
/*     */         
/* 590 */         int got = in.read(compressedData, currOffs, remains);
/* 591 */         currOffs += got;
/* 592 */         remains -= got;
/*     */       } 
/* 594 */       data = new PreProcessedTextureData(compressedData, hdr.dwWidth, hdr.dwHeight, (hdr.dwAlphaBitDepth != 0), true, hdr.ddpf.dwFourCC, hdr.dwMipMapCount);
/*     */     }
/* 596 */     catch (IOException e) {
/*     */       
/* 598 */       System.out.println("Failed to load DDS <" + url + ">.\n" + e.getStackTrace().toString());
/*     */     }
/* 600 */     catch (Error e) {
/*     */       
/* 602 */       System.out.println("Error loading DDS <" + url + ">.\n");
/* 603 */       System.out.println(e.getMessage());
/*     */     } 
/* 605 */     return data;
/*     */   }
/*     */ 
/*     */   
/*     */   private static PreProcessedTextureData loadGIFTexture(ResourceUrl url) {
/* 610 */     PreProcessedTextureData data = null;
/*     */     
/* 612 */     int width = 0, height = 0;
/*     */     try {
/* 614 */       String[] imageatt = { "imageLeftPosition", "imageTopPosition", "imageWidth", "imageHeight" };
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 621 */       ImageReader reader = ImageIO.getImageReadersByFormatName("gif").next();
/* 622 */       ImageInputStream ciis = ImageIO.createImageInputStream(url.openStream());
/* 623 */       reader.setInput(ciis, false);
/*     */       
/* 625 */       int noi = reader.getNumImages(true);
/* 626 */       BufferedImage master = null;
/*     */       
/* 628 */       byte[][] images = new byte[noi][];
/* 629 */       int[] delays = new int[noi];
/* 630 */       boolean hasAlpha = false;
/*     */       
/* 632 */       for (int i = 0; i < noi; i++) {
/*     */         
/* 634 */         BufferedImage image = reader.read(i);
/* 635 */         IIOMetadata metadata = reader.getImageMetadata(i);
/*     */         
/* 637 */         IIOMetadataNode tree = (IIOMetadataNode)metadata.getAsTree("javax_imageio_gif_image_1.0");
/* 638 */         IIOMetadataNode gce = (IIOMetadataNode)tree.getElementsByTagName("GraphicControlExtension").item(0);
/*     */         
/* 640 */         int delay = Integer.valueOf(gce.getAttribute("delayTime")).intValue();
/* 641 */         delays[i] = delay;
/*     */         
/* 643 */         NodeList children = tree.getChildNodes();
/*     */         
/* 645 */         for (int j = 0; j < children.getLength(); j++) {
/*     */           
/* 647 */           Node nodeItem = children.item(j);
/*     */           
/* 649 */           if (nodeItem.getNodeName().equals("ImageDescriptor")) {
/*     */             
/* 651 */             Map<String, Integer> imageAttr = new HashMap<>();
/*     */             
/* 653 */             for (int k = 0; k < imageatt.length; k++) {
/*     */               
/* 655 */               NamedNodeMap attr = nodeItem.getAttributes();
/* 656 */               Node attnode = attr.getNamedItem(imageatt[k]);
/* 657 */               imageAttr.put(imageatt[k], Integer.valueOf(attnode.getNodeValue()));
/*     */             } 
/* 659 */             if (i == 0) {
/*     */               
/* 661 */               hasAlpha = image.getColorModel().hasAlpha();
/* 662 */               width = image.getWidth();
/* 663 */               height = image.getHeight();
/*     */               
/* 665 */               ColorModel colorModel = hasAlpha ? glAlphaColorModel : glColorModel;
/* 666 */               WritableRaster raster = colorModel.createCompatibleWritableRaster(width, height);
/* 667 */               master = new BufferedImage(colorModel, raster, false, new Hashtable<>());
/*     */             } 
/*     */             
/* 670 */             master.getGraphics().drawImage(image, ((Integer)imageAttr.get("imageLeftPosition")).intValue(), ((Integer)imageAttr.get("imageTopPosition")).intValue(), ((Integer)imageAttr
/* 671 */                 .get("imageWidth")).intValue(), ((Integer)imageAttr.get("imageHeight")).intValue(), null);
/*     */           } 
/*     */         } 
/*     */         
/* 675 */         byte[] bytes = (byte[])master.getRaster().getDataElements(0, 0, master.getWidth(), master
/* 676 */             .getHeight(), null);
/*     */         
/* 678 */         images[i] = bytes;
/*     */       } 
/*     */ 
/*     */       
/* 682 */       width = master.getWidth();
/* 683 */       height = master.getHeight();
/*     */       
/* 685 */       if (noi > 1) {
/* 686 */         data = new PreProcessedTextureData(images, delays, width, height, noi, hasAlpha);
/*     */       } else {
/* 688 */         data = new PreProcessedTextureData(images[0], width, height, hasAlpha);
/*     */       } 
/* 690 */     } catch (IOException e) {
/*     */       
/* 692 */       e.printStackTrace();
/*     */     } 
/*     */     
/* 695 */     return data;
/*     */   }
/*     */ 
/*     */   
/*     */   public static void fixReference(Reference<ResourceTexture> selfReference, int id) {
/* 700 */     synchronized (loadedTextureMap) {
/*     */       
/* 702 */       loadedTextureReverse.replace(selfReference, Integer.valueOf(id));
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\resources\textures\ResourceTextureLoader.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */