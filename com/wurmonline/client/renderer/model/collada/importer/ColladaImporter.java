/*      */ package com.wurmonline.client.renderer.model.collada.importer;
/*      */ 
/*      */ import com.jmex.model.collada.schema.COLLADAType;
/*      */ import com.jmex.model.collada.schema.accessorType;
/*      */ import com.jmex.model.collada.schema.collada_schema_1_4_1Doc;
/*      */ import com.jmex.model.collada.schema.float_arrayType;
/*      */ import com.jmex.model.collada.schema.geometryType;
/*      */ import com.jmex.model.collada.schema.library_geometriesType;
/*      */ import com.jmex.model.collada.schema.meshType;
/*      */ import com.jmex.model.collada.schema.polylistType;
/*      */ import com.jmex.model.collada.schema.sourceType;
/*      */ import com.jmex.model.collada.schema.trianglesType;
/*      */ import com.wurmonline.client.GameCrashedException;
/*      */ import com.wurmonline.client.options.Options;
/*      */ import com.wurmonline.client.renderer.model.collada.ColladaAnimationSound;
/*      */ import com.wurmonline.client.renderer.model.collada.animation.ColladaAnimation;
/*      */ import com.wurmonline.client.renderer.model.collada.animation.Joint;
/*      */ import com.wurmonline.client.renderer.model.collada.material.ColladaMaterial;
/*      */ import com.wurmonline.client.renderer.model.collada.util.BufferUtils;
/*      */ import com.wurmonline.client.renderer.model.collada.util.Util;
/*      */ import com.wurmonline.client.resources.ResourceUrl;
/*      */ import com.wurmonline.client.util.BufferUtil;
/*      */ import com.wurmonline.math.Vector2f;
/*      */ import com.wurmonline.math.Vector3f;
/*      */ import com.wurmonline.shared.xml.XmlNode;
/*      */ import java.io.IOException;
/*      */ import java.io.InputStream;
/*      */ import java.nio.FloatBuffer;
/*      */ import java.nio.ShortBuffer;
/*      */ import java.util.ArrayList;
/*      */ import java.util.Arrays;
/*      */ import java.util.HashMap;
/*      */ import java.util.List;
/*      */ import java.util.Map;
/*      */ import java.util.StringTokenizer;
/*      */ import java.util.logging.Level;
/*      */ import java.util.logging.Logger;
/*      */ 
/*      */ 
/*      */ 
/*      */ public final class ColladaImporter
/*      */ {
/*   43 */   private static final Logger logger = Logger.getLogger(ColladaImporter.class.getName());
/*      */ 
/*      */   
/*      */   public static boolean DEBUG_COLLADA = false;
/*      */   
/*      */   private static ColladaImporter instance;
/*      */   
/*   50 */   private static final Object INSTANCE_LOCK = new Object();
/*      */   
/*      */   private static Map<String, Object> resourceLibrary;
/*      */   
/*      */   private static String[] boneIds;
/*      */   
/*      */   private static ColladaModel model;
/*      */   
/*   58 */   protected static Map<String, ColladaAnimation> animationResources = new HashMap<>();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void clear() {
/*   66 */     if (resourceLibrary != null)
/*      */     {
/*   68 */       resourceLibrary.clear();
/*      */     }
/*      */     
/*   71 */     resourceLibrary = null;
/*   72 */     boneIds = null;
/*   73 */     model = null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final ColladaModel loadModel(String url, InputStream source) {
/*   85 */     synchronized (INSTANCE_LOCK) {
/*      */       
/*   87 */       if (instance == null) {
/*      */         
/*   89 */         instance = new ColladaImporter();
/*      */       }
/*      */       else {
/*      */         
/*   93 */         instance.clear();
/*      */       } 
/*   95 */       return instance.load(url, source);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private ColladaModel load(String url, InputStream source) {
/*  101 */     model = new ColladaModel(url);
/*      */     
/*  103 */     resourceLibrary = new HashMap<>();
/*  104 */     collada_schema_1_4_1Doc doc = new collada_schema_1_4_1Doc();
/*      */ 
/*      */     
/*      */     try {
/*  108 */       COLLADAType root = new COLLADAType(doc.load(source));
/*  109 */       if (Options.USE_DEV_DEBUG && DEBUG_COLLADA)
/*      */       {
/*  111 */         logger.info("Start loading collada model Version: " + root.getversion().getValue());
/*      */       }
/*  113 */       processCollada(root);
/*      */     }
/*  115 */     catch (Exception ex) {
/*      */       
/*  117 */       logger.log(Level.WARNING, "Unable to load Collada file", ex);
/*  118 */       return null;
/*      */     } 
/*      */     
/*  121 */     if (Options.USE_DEV_DEBUG && DEBUG_COLLADA)
/*      */     {
/*  123 */       logger.log(Level.INFO, "Collada file is loaded: " + model.getUrl());
/*      */     }
/*      */     
/*  126 */     return model;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadModelAnimations(ColladaModel colladaModel, ResourceUrl url, XmlNode animRootNode) {
/*  139 */     synchronized (INSTANCE_LOCK) {
/*      */       
/*  141 */       if (instance == null) {
/*      */         
/*  143 */         instance = new ColladaImporter();
/*      */       }
/*      */       else {
/*      */         
/*  147 */         instance.clear();
/*      */       } 
/*      */       
/*  150 */       instance.loadAnimations(colladaModel, url, animRootNode);
/*      */       return;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void loadAnimations(ColladaModel colladaModel, ResourceUrl url, XmlNode animRootNode) {
/*  162 */     if (animRootNode != null) {
/*      */       
/*  164 */       List<XmlNode> animations = animRootNode.getChildren();
/*  165 */       for (XmlNode animation : animations) {
/*      */         ResourceUrl animUrl;
/*  167 */         String animationName = animation.getName();
/*      */         
/*  169 */         String[] animationFile = new String[1];
/*  170 */         boolean[] animateCamera = new boolean[1];
/*  171 */         animateCamera[0] = false;
/*      */         
/*  173 */         ColladaAnimationSound[] animationSounds = loadXml(animation, animationFile, animateCamera);
/*      */ 
/*      */ 
/*      */         
/*      */         try {
/*  178 */           animUrl = url.derive(animationFile[0]);
/*      */         }
/*  180 */         catch (Exception e) {
/*      */ 
/*      */           
/*      */           try {
/*      */             
/*  185 */             animUrl = url.changeFilePath(animationFile[0]);
/*      */           }
/*  187 */           catch (Exception e1) {
/*      */             
/*  189 */             if (Options.USE_DEV_DEBUG && DEBUG_COLLADA)
/*      */             {
/*  191 */               logger.log(Level.INFO, "Could not find animation file: " + animationFile[0]);
/*      */             }
/*      */             
/*      */             continue;
/*      */           } 
/*      */         } 
/*  197 */         if (animUrl == null) {
/*      */           
/*  199 */           if (Options.USE_DEV_DEBUG && DEBUG_COLLADA)
/*      */           {
/*  201 */             logger.log(Level.INFO, "Could not find animation file: " + Arrays.toString((Object[])animationFile));
/*      */           }
/*      */ 
/*      */           
/*      */           continue;
/*      */         } 
/*      */ 
/*      */         
/*      */         try {
/*  210 */           InputStream animInputStream = animUrl.openStream();
/*  211 */           loadAnimation(colladaModel, animationName, animUrl.toString(), animInputStream, animateCamera[0]);
/*      */         }
/*  213 */         catch (IOException e) {
/*      */ 
/*      */           
/*  216 */           e.printStackTrace();
/*      */         } 
/*      */         
/*  219 */         ColladaAnimation colladaAnimation = colladaModel.getColladaAnimation(animationName);
/*  220 */         if (colladaAnimation != null)
/*      */         {
/*  222 */           colladaAnimation.setAnimSound(animationSounds);
/*      */         }
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private ColladaAnimationSound[] loadXml(XmlNode animation, String[] animationFile, boolean[] animateCamera) {
/*  230 */     ColladaAnimationSound[] animationSounds = null;
/*  231 */     List<XmlNode> children = animation.getChildren();
/*  232 */     if (children != null)
/*      */     {
/*  234 */       for (XmlNode child : children) {
/*      */         
/*  236 */         if (child.getName().equalsIgnoreCase("file")) {
/*      */           
/*  238 */           animationFile[0] = child.getText(); continue;
/*      */         } 
/*  240 */         if (child.getName().equalsIgnoreCase("animateCamera")) {
/*      */           
/*  242 */           animateCamera[0] = true; continue;
/*      */         } 
/*  244 */         if (child.getName().equalsIgnoreCase("sound")) {
/*      */           
/*  246 */           List<XmlNode> sounds = child.getChildren();
/*  247 */           if (sounds != null) {
/*      */             
/*  249 */             animationSounds = new ColladaAnimationSound[sounds.size()];
/*  250 */             int soundCount = 0;
/*  251 */             for (XmlNode sound : sounds) {
/*      */               
/*  253 */               String soundName = sound.getName();
/*  254 */               List<XmlNode> times = sound.getChildren();
/*      */               
/*  256 */               if (times != null) {
/*      */                 
/*  258 */                 float[] tider = new float[times.size()];
/*  259 */                 int timeCount = 0;
/*  260 */                 for (XmlNode time : times) {
/*      */                   
/*  262 */                   tider[timeCount] = Float.parseFloat(time.getText());
/*  263 */                   timeCount++;
/*      */                 } 
/*  265 */                 animationSounds[soundCount] = new ColladaAnimationSound(soundName, tider);
/*  266 */                 soundCount++;
/*      */               } 
/*      */             } 
/*      */           } 
/*      */         } 
/*      */       } 
/*      */     }
/*      */     
/*  274 */     return animationSounds;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private void loadAnimation(ColladaModel colladaModel, String animationName, String url, InputStream source, boolean animateCamera) {
/*  280 */     resourceLibrary = new HashMap<>();
/*  281 */     collada_schema_1_4_1Doc doc = new collada_schema_1_4_1Doc();
/*      */ 
/*      */     
/*      */     try {
/*  285 */       COLLADAType root = new COLLADAType(doc.load(source));
/*  286 */       if (Options.USE_DEV_DEBUG && DEBUG_COLLADA)
/*      */       {
/*  288 */         logger.info("Start loading collada Animation Version: " + root.getversion().getValue());
/*      */       }
/*      */       
/*  291 */       if (root.haslibrary_animations()) {
/*      */         try
/*      */         {
/*      */           
/*  295 */           ColladaImportAnimation.loadAnimation(colladaModel, animationName, url, root.getlibrary_animations(), animateCamera);
/*      */         
/*      */         }
/*  298 */         catch (Exception ex)
/*      */         {
/*  300 */           logger.log(Level.WARNING, "Error processing animation library information", ex);
/*      */         }
/*      */       
/*      */       }
/*      */     }
/*  305 */     catch (Exception ex) {
/*      */       
/*  307 */       if (Options.USE_DEV_DEBUG)
/*      */       {
/*  309 */         logger.log(Level.INFO, "Could not load collada animation Name: " + animationName + " Url: " + url.toString());
/*      */       }
/*      */     } 
/*      */     
/*  313 */     if (Options.USE_DEV_DEBUG && DEBUG_COLLADA)
/*      */     {
/*  315 */       logger.log(Level.INFO, "Collada Animation file is loaded");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private final void processCollada(COLLADAType root) {
/*  323 */     if (root.haslibrary_images()) {
/*      */       
/*      */       try {
/*      */         
/*  327 */         ColladaImportImage.processImageLibrary(root.getlibrary_images());
/*      */       }
/*  329 */       catch (Exception ex) {
/*      */         
/*  331 */         logger.log(Level.WARNING, "Error processing image library information", ex);
/*      */       } 
/*      */     }
/*      */ 
/*      */     
/*  336 */     if (root.haslibrary_materials()) {
/*      */       
/*      */       try {
/*      */         
/*  340 */         ColladaImportMaterial.processMaterialLibrary(root.getlibrary_materials());
/*      */       }
/*  342 */       catch (Exception ex) {
/*      */         
/*  344 */         logger.log(Level.WARNING, "Error processing material library information", ex);
/*      */       } 
/*      */     }
/*      */     
/*  348 */     if (root.haslibrary_effects()) {
/*      */       
/*      */       try {
/*      */         
/*  352 */         ColladaImportEffect.processEffects(root.getlibrary_effects());
/*      */       }
/*  354 */       catch (Exception ex) {
/*      */         
/*  356 */         logger.log(Level.WARNING, "Error processing effects library information", ex);
/*      */       } 
/*      */     }
/*      */     
/*  360 */     if (root.haslibrary_geometries()) {
/*      */       
/*      */       try {
/*      */         
/*  364 */         processGeometry(root.getlibrary_geometries());
/*      */       }
/*  366 */       catch (Exception ex) {
/*      */         
/*  368 */         logger.log(Level.WARNING, "Error processing geometry library information", ex);
/*      */       } 
/*      */     }
/*      */     
/*  372 */     if (root.haslibrary_controllers()) {
/*      */       
/*      */       try {
/*      */         
/*  376 */         ColladaImportControllers.processControllerLibrary(root.getlibrary_controllers());
/*      */       }
/*  378 */       catch (Exception ex) {
/*      */         
/*  380 */         logger.log(Level.WARNING, "Error processing controller library information", ex);
/*      */       } 
/*      */     }
/*      */     
/*  384 */     if (root.haslibrary_visual_scenes()) {
/*      */       
/*      */       try {
/*      */         
/*  388 */         ColladaImportVisualScene.processVisualSceneLibrary(root.getlibrary_visual_scenes());
/*      */       }
/*  390 */       catch (Exception ex) {
/*      */         
/*  392 */         logger.log(Level.WARNING, "Error processing visual scene library information", ex);
/*      */       } 
/*      */     }
/*      */     
/*  396 */     if (model.getJointIds() != null)
/*      */     {
/*  398 */       processWeightLists();
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  432 */     if (root.haslibrary_animations()) {
/*      */       
/*      */       try {
/*      */         
/*  436 */         ColladaImportAnimation.processAnimationLibrary(root.getlibrary_animations());
/*      */       }
/*  438 */       catch (Exception ex) {
/*      */         
/*  440 */         logger.log(Level.WARNING, "Error processing animation library information", ex);
/*      */       } 
/*      */     }
/*      */     
/*  444 */     if (model.getJointIds() != null);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private final void processWeightLists() {
/*  452 */     boolean hasTooManyWeights = false;
/*      */     
/*  454 */     short boneIndex = 0;
/*  455 */     for (String jointName : model.getJointIds()) {
/*      */       
/*  457 */       Joint joint = model.getJoint(jointName);
/*      */       
/*  459 */       joint.setBoneIndex(boneIndex);
/*  460 */       model.setJointByIndex(joint, boneIndex);
/*      */       
/*  462 */       for (Joint.BoneInfluence boneInfluence : joint.getBoneInfluenceList()) {
/*      */         
/*  464 */         MeshVertPair boneVertexPosition = boneInfluence.getBoneVertexPosition();
/*  465 */         int geometryIndex = boneVertexPosition.getGeometry();
/*  466 */         int meshIndex = boneVertexPosition.getMesh();
/*  467 */         int vertexIndex = boneVertexPosition.getVertexIndex();
/*  468 */         float weight = boneInfluence.getWeight();
/*      */         
/*  470 */         TriangleMesh mesh = model.getGeometryArray()[geometryIndex].getTriangleMeshArray()[meshIndex];
/*      */         
/*  472 */         if (mesh.getWeightBuffer() == null) {
/*      */ 
/*      */           
/*  475 */           int vertexBufferSize = mesh.getVertexBuffer().capacity();
/*  476 */           if (vertexBufferSize > vertexIndex) {
/*      */             
/*  478 */             mesh.setWeightBuffer(BufferUtil.newFloatBuffer(vertexBufferSize * 4));
/*  479 */             mesh.setBoneBuffer(BufferUtil.newShortBuffer(vertexBufferSize * 4));
/*  480 */             mesh.setHasWeightBuffer(true);
/*      */           
/*      */           }
/*      */           else {
/*      */             
/*  485 */             throw GameCrashedException.forFailure("Invalid collada model, weight list has invalid vertex index");
/*      */           } 
/*      */         } 
/*      */ 
/*      */         
/*  490 */         FloatBuffer weightBuffer = mesh.getWeightBuffer();
/*  491 */         ShortBuffer boneBuffer = mesh.getBoneBuffer();
/*      */ 
/*      */         
/*  494 */         for (int i = 0; i < 4; i++) {
/*      */           
/*  496 */           if (weightBuffer.get(vertexIndex * 4 + i) < weight) {
/*      */             
/*  498 */             if (!hasTooManyWeights && weightBuffer.get(vertexIndex * 4 + 3) > 0.0F) {
/*      */               
/*  500 */               hasTooManyWeights = true;
/*  501 */               logger.log(Level.WARNING, "Model " + model.getUrl() + " has too many bones influencing vertices");
/*      */             } 
/*      */             
/*  504 */             for (int j = 2; j >= i; j--) {
/*      */               
/*  506 */               float prevWeight = weightBuffer.get(vertexIndex * 4 + j);
/*  507 */               short prevBone = boneBuffer.get(vertexIndex * 4 + j);
/*  508 */               weightBuffer.put(vertexIndex * 4 + j + 1, prevWeight);
/*  509 */               boneBuffer.put(vertexIndex * 4 + j + 1, prevBone);
/*      */             } 
/*      */             
/*  512 */             weightBuffer.put(vertexIndex * 4 + i, weight);
/*  513 */             boneBuffer.put(vertexIndex * 4 + i, boneIndex);
/*      */             
/*      */             break;
/*      */           } 
/*      */         } 
/*      */       } 
/*  519 */       joint.clearBoneInfluenceList();
/*      */       
/*  521 */       boneIndex = (short)(boneIndex + 1);
/*      */     } 
/*      */     
/*  524 */     for (ColladaGeometry geometry : model.getGeometryArray()) {
/*      */       
/*  526 */       for (TriangleMesh mesh : geometry.getTriangleMeshArray()) {
/*      */         
/*  528 */         mesh.normalizeBoneWeights();
/*  529 */         mesh.setBones(model.getJointByIndexArr());
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private final void processGeometry(library_geometriesType geometryLibrary) throws Exception {
/*  589 */     model.setGeometryArray(new ColladaGeometry[geometryLibrary.getgeometryCount()]);
/*      */     
/*  591 */     for (int i = 0; i < geometryLibrary.getgeometryCount(); i++) {
/*      */       
/*  593 */       geometryType geometry = geometryLibrary.getgeometryAt(i);
/*  594 */       String name = geometry.getid().toString();
/*      */       
/*  596 */       model.getGeometryArray()[i] = new ColladaGeometry(name);
/*  597 */       if (geometry.hasmesh())
/*      */       {
/*  599 */         for (int j = 0; j < geometry.getmeshCount(); j++)
/*      */         {
/*  601 */           processMesh(geometry.getmeshAt(j), geometry, i);
/*      */         }
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private final void processMesh(meshType mesh, geometryType geometry, int geometryCount) throws Exception {
/*  611 */     for (int i = 0; i < mesh.getsourceCount(); i++) {
/*      */       
/*  613 */       sourceType source = mesh.getsourceAt(i);
/*      */       
/*  615 */       if (source.hasfloat_array()) {
/*      */         
/*  617 */         float_arrayType floatArray = source.getfloat_array();
/*  618 */         StringTokenizer st = new StringTokenizer(floatArray.getValue().toString());
/*      */ 
/*      */         
/*  621 */         float[] floats = new float[floatArray.getcount().intValue()];
/*  622 */         for (int j = 0; j < floats.length; j++)
/*      */         {
/*  624 */           floats[j] = Float.parseFloat(st.nextToken());
/*      */         }
/*      */ 
/*      */         
/*  628 */         if (source.hastechnique_common()) {
/*      */           
/*  630 */           accessorType accessor = source.gettechnique_common().getaccessor();
/*      */ 
/*      */ 
/*      */           
/*  634 */           Vector3f[] vecs = new Vector3f[accessor.getcount().intValue()];
/*      */           
/*  636 */           int stride = accessor.getstride().intValue();
/*      */           
/*  638 */           if (2 == stride) {
/*      */             
/*  640 */             for (int k = 0; k < vecs.length; k++)
/*      */             {
/*  642 */               vecs[k] = new Vector3f(floats[k * stride], -floats[k * stride + 1], 0.0F);
/*      */             }
/*      */           }
/*      */           else {
/*      */             
/*  647 */             assert 3 == stride : "Stride should be 3, not " + stride + " for ColladaModel " + model;
/*      */             
/*  649 */             for (int k = 0; k < vecs.length; k++)
/*      */             {
/*  651 */               vecs[k] = new Vector3f(floats[k * stride], floats[k * stride + 1], floats[k * stride + 2]);
/*      */             }
/*      */           } 
/*      */           
/*  655 */           put(source.getid().toString(), vecs);
/*      */         } 
/*      */       } 
/*      */     } 
/*      */     
/*  660 */     String normalSourceName = null;
/*      */ 
/*      */     
/*  663 */     if (mesh.hasvertices())
/*      */     {
/*  665 */       if (mesh.getvertices().hasinput()) {
/*      */         
/*  667 */         put(mesh.getvertices().getid().toString(), mesh.getvertices().getinput().getsource().toString());
/*      */         
/*  669 */         for (int j = 0; j < mesh.getvertices().getinputCount(); j++) {
/*      */           
/*  671 */           if (mesh.getvertices().getinputAt(j).hassemantic())
/*      */           {
/*      */             
/*  674 */             if (mesh.getvertices().getinputAt(j).getsemantic().toString().equals("NORMAL"))
/*      */             {
/*  676 */               normalSourceName = mesh.getvertices().getinputAt(j).getsource().toString();
/*      */             }
/*      */           }
/*      */         } 
/*      */       } 
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*  685 */     if (mesh.hastriangles()) {
/*      */       
/*  687 */       model.getGeometryArray()[geometryCount].setTriangleMeshArray(processTriangles(geometryCount, mesh, geometry, normalSourceName));
/*      */     }
/*  689 */     else if (mesh.haspolylist()) {
/*      */       
/*  691 */       model.getGeometryArray()[geometryCount].setTriangleMeshArray(processPolyList(geometryCount, mesh, geometry, normalSourceName));
/*      */     }
/*  693 */     else if (mesh.haspolygons()) {
/*      */ 
/*      */       
/*  696 */       logger.log(Level.WARNING, "We do not support Polygons yet");
/*      */     }
/*  698 */     else if (mesh.haslines()) {
/*      */ 
/*      */ 
/*      */       
/*  702 */       logger.log(Level.WARNING, "We do not support Lines yet");
/*      */     }
/*      */     else {
/*      */       
/*  706 */       logger.log(Level.WARNING, "We do not support ???? yet");
/*      */       return;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private final TriangleMesh[] processPolyList(int geometryCount, meshType mesh, geometryType geometry, String normalSourceName) throws Exception {
/*  714 */     Map<Integer, List<MeshVertPair>> vertMap = new HashMap<>();
/*  715 */     String name = geometry.getid().toString();
/*  716 */     put(name + "VertMap", vertMap);
/*      */     
/*  718 */     TriangleMesh[] triangleMeshList = new TriangleMesh[mesh.getpolylistCount()];
/*      */     
/*  720 */     int polyListIndex = 0; while (true) { TriangleMesh triangleMesh; if (polyListIndex < mesh.getpolylistCount())
/*      */       
/*  722 */       { polylistType polyList = mesh.getpolylistAt(polyListIndex);
/*      */         
/*  724 */         triangleMesh = new TriangleMesh(geometry.getid().toString());
/*      */         
/*  726 */         if (polyList.hasmaterial()) {
/*      */ 
/*      */           
/*  729 */           String materialKey = (String)resourceLibrary.get(polyList.getmaterial().toString());
/*  730 */           triangleMesh.setName(triangleMesh.getName() + "-" + polyList.getmaterial().toString());
/*  731 */           ColladaMaterial colladaMaterial = (ColladaMaterial)resourceLibrary.get(materialKey);
/*  732 */           triangleMesh.setColladaMaterial(colladaMaterial);
/*  733 */           if (colladaMaterial != null) {
/*      */             
/*  735 */             triangleMesh.setHasMaterial(true);
/*      */           }
/*      */           else {
/*      */             
/*  739 */             String materialname = polyList.getmaterial().toString();
/*  740 */             materialname = materialname.substring(0, materialname.length() - 2);
/*      */             
/*  742 */             materialKey = (String)resourceLibrary.get(materialname);
/*  743 */             triangleMesh.setName(triangleMesh.getName() + "-" + materialname);
/*  744 */             colladaMaterial = (ColladaMaterial)resourceLibrary.get(materialKey);
/*  745 */             triangleMesh.setColladaMaterial(colladaMaterial);
/*      */             
/*  747 */             if (colladaMaterial != null)
/*      */             {
/*  749 */               triangleMesh.setHasMaterial(true);
/*      */             }
/*      */           } 
/*      */         } 
/*      */ 
/*      */         
/*  755 */         int maxOffset = -1; int i;
/*  756 */         for (i = 0; i < polyList.getinputCount(); i++) {
/*      */           
/*  758 */           int triangleInputOffset = polyList.getinputAt(i).getoffset().intValue();
/*      */           
/*  760 */           if (maxOffset < triangleInputOffset)
/*      */           {
/*  762 */             maxOffset = triangleInputOffset;
/*      */           }
/*      */         } 
/*      */ 
/*      */         
/*  767 */         for (i = 0; i < polyList.getinputCount(); i++) {
/*      */           
/*  769 */           if ("VERTEX".equals(polyList.getinputAt(i).getsemantic().toString())) {
/*      */ 
/*      */             
/*  772 */             String key = Util.removeFirstIfSign(polyList.getinputAt(i).getsource().getValue(), "#");
/*  773 */             Object data = resourceLibrary.get(key);
/*      */             
/*  775 */             while (data instanceof String) {
/*      */               
/*  777 */               key = Util.removeFirstIfSign((String)data, "#");
/*  778 */               data = resourceLibrary.get(key);
/*      */             } 
/*  780 */             if (data == null) {
/*      */               
/*  782 */               if (Options.USE_DEV_DEBUG && DEBUG_COLLADA)
/*      */               {
/*  784 */                 logger.warning("Invalid source: " + key);
/*      */               }
/*      */             }
/*      */             else {
/*      */               
/*  789 */               Vector3f[] v = (Vector3f[])data;
/*  790 */               StringTokenizer st = new StringTokenizer(polyList.getp().getValue());
/*  791 */               int vertexCount = polyList.getcount().intValue() * 3;
/*  792 */               FloatBuffer vertexBuffer = BufferUtil.newFloatBuffer(vertexCount * 3);
/*  793 */               float[] originalVertexBuffer = new float[vertexCount * 3];
/*      */               
/*  795 */               for (int j = 0; j < vertexCount; j++) {
/*      */                 
/*  797 */                 int vertKey = Integer.parseInt(st.nextToken());
/*      */                 
/*  799 */                 List<MeshVertPair> storage = vertMap.get(Integer.valueOf(vertKey));
/*  800 */                 if (storage == null) {
/*      */                   
/*  802 */                   storage = new ArrayList<>();
/*  803 */                   storage.add(new MeshVertPair(geometryCount, polyListIndex, j));
/*  804 */                   vertMap.put(Integer.valueOf(vertKey), storage);
/*      */                 }
/*      */                 else {
/*      */                   
/*  808 */                   storage.add(new MeshVertPair(geometryCount, polyListIndex, j));
/*      */                 } 
/*      */                 
/*  811 */                 BufferUtils.setInBuffer(v[vertKey], vertexBuffer, j);
/*      */                 
/*  813 */                 originalVertexBuffer[j * 3] = (v[vertKey]).x;
/*  814 */                 originalVertexBuffer[j * 3 + 1] = (v[vertKey]).y;
/*  815 */                 originalVertexBuffer[j * 3 + 2] = (v[vertKey]).z;
/*      */                 
/*  817 */                 for (int k = 0; k < maxOffset; k++)
/*      */                 {
/*  819 */                   st.nextToken();
/*      */                 }
/*      */               } 
/*      */               
/*  823 */               triangleMesh.setVertexBuffer(vertexBuffer);
/*  824 */               triangleMesh.setOriginalVertexBuffer(originalVertexBuffer);
/*      */             } 
/*  826 */           } else if ("COLOR".equals(polyList.getinputAt(i).getsemantic().toString())) {
/*      */ 
/*      */             
/*  829 */             String key = Util.removeFirstIfSign(polyList.getinputAt(i).getsource().getValue(), "#");
/*  830 */             Object data = resourceLibrary.get(key);
/*      */             
/*  832 */             while (data instanceof String) {
/*      */               
/*  834 */               key = Util.removeFirstIfSign((String)data, "#");
/*  835 */               data = resourceLibrary.get(key);
/*      */             } 
/*      */             
/*  838 */             Vector3f[] v = (Vector3f[])data;
/*  839 */             StringTokenizer st = new StringTokenizer(polyList.getp().getValue());
/*  840 */             int colorCount = polyList.getcount().intValue() * 3;
/*  841 */             FloatBuffer colorBuffer = BufferUtil.newFloatBuffer(colorCount * 4);
/*  842 */             int offset = polyList.getinputAt(i).getoffset().intValue();
/*      */             
/*  844 */             for (int j = 0; j < offset; j++)
/*      */             {
/*  846 */               st.nextToken();
/*      */             }
/*      */             
/*  849 */             ColorRGBA color = new ColorRGBA();
/*      */             
/*  851 */             for (int k = 0; k < colorCount; k++) {
/*      */               
/*  853 */               int index = Integer.parseInt(st.nextToken());
/*  854 */               Vector3f value = v[index];
/*  855 */               color.set(value.x, value.y, value.z, 1.0F);
/*      */               
/*  857 */               BufferUtils.setInBuffer(color, colorBuffer, k);
/*      */               
/*  859 */               for (int m = 0; m < maxOffset; m++) {
/*      */                 
/*  861 */                 if (st.hasMoreTokens())
/*      */                 {
/*  863 */                   st.nextToken();
/*      */                 }
/*      */               } 
/*      */             } 
/*  867 */             triangleMesh.setHasColorBuffer(true);
/*  868 */             triangleMesh.setColorBuffer(colorBuffer);
/*      */           
/*      */           }
/*  871 */           else if ("NORMAL".equals(polyList.getinputAt(i).getsemantic().toString())) {
/*      */ 
/*      */             
/*  874 */             String key = Util.removeFirstIfSign(polyList.getinputAt(i).getsource().getValue(), "#");
/*  875 */             Object data = resourceLibrary.get(key);
/*      */             
/*  877 */             while (data instanceof String) {
/*      */               
/*  879 */               key = Util.removeFirstIfSign((String)data, "#");
/*  880 */               data = resourceLibrary.get(key);
/*      */             } 
/*      */             
/*  883 */             if (data == null) {
/*      */               
/*  885 */               logger.warning("Invalid source " + key);
/*      */             }
/*      */             else {
/*      */               
/*  889 */               Vector3f[] v = (Vector3f[])data;
/*  890 */               StringTokenizer st = new StringTokenizer(polyList.getp().getValue());
/*  891 */               int normalCount = polyList.getcount().intValue() * 3;
/*  892 */               FloatBuffer normalBuffer = BufferUtil.newFloatBuffer(normalCount * 3);
/*  893 */               float[] originalNormalBuffer = new float[normalCount * 3];
/*  894 */               int offset = polyList.getinputAt(i).getoffset().intValue();
/*      */               int j;
/*  896 */               for (j = 0; j < offset; j++)
/*      */               {
/*  898 */                 st.nextToken();
/*      */               }
/*      */               
/*  901 */               for (j = 0; j < normalCount; j++) {
/*      */                 
/*  903 */                 int index = Integer.parseInt(st.nextToken());
/*  904 */                 if (index < v.length) {
/*      */                   
/*  906 */                   BufferUtils.setInBuffer(v[index], normalBuffer, j);
/*      */                   
/*  908 */                   originalNormalBuffer[j * 3] = (v[index]).x;
/*  909 */                   originalNormalBuffer[j * 3 + 1] = (v[index]).y;
/*  910 */                   originalNormalBuffer[j * 3 + 2] = (v[index]).z;
/*      */                 } 
/*      */                 
/*  913 */                 for (int k = 0; k < maxOffset; k++) {
/*      */                   
/*  915 */                   if (st.hasMoreTokens())
/*      */                   {
/*  917 */                     st.nextToken();
/*      */                   }
/*      */                 } 
/*      */               } 
/*  921 */               triangleMesh.setNormalBuffer(normalBuffer);
/*  922 */               triangleMesh.setOriginalNormalBuffer(originalNormalBuffer);
/*      */               
/*  924 */               triangleMesh.setHasNormalBuffer(true);
/*      */             } 
/*  926 */           } else if ("TEXCOORD".equals(polyList.getinputAt(i).getsemantic().toString())) {
/*      */             int unit;
/*      */             
/*  929 */             String key = Util.removeFirstIfSign(polyList.getinputAt(i).getsource().getValue(), "#");
/*  930 */             Object data = resourceLibrary.get(key);
/*      */             
/*  932 */             while (data instanceof String) {
/*      */               
/*  934 */               key = Util.removeFirstIfSign((String)data, "#");
/*  935 */               data = resourceLibrary.get(key);
/*      */             } 
/*      */             
/*  938 */             if (data == null)
/*      */             {
/*  940 */               logger.warning("Invalid source: " + key);
/*      */             }
/*      */ 
/*      */             
/*  944 */             Vector3f[] v = (Vector3f[])data;
/*  945 */             StringTokenizer st = new StringTokenizer(polyList.getp().getValue());
/*  946 */             int texCount = polyList.getcount().intValue() * 3;
/*  947 */             FloatBuffer texBuffer = BufferUtil.newFloatBuffer(texCount * 2);
/*  948 */             int offset = polyList.getinputAt(i).getoffset().intValue();
/*  949 */             int set = polyList.getinputAt(i).getset().intValue();
/*      */             
/*  951 */             for (int j = 0; j < offset; j++)
/*      */             {
/*  953 */               st.nextToken();
/*      */             }
/*      */ 
/*      */ 
/*      */             
/*  958 */             float maxX = -10.0F;
/*  959 */             float maxY = -10.0F;
/*  960 */             float minX = 10.0F;
/*  961 */             float minY = 10.0F;
/*      */             
/*  963 */             Vector2f tempTexCoord = new Vector2f();
/*  964 */             if (v != null) for (int k = 0; k < texCount; k++) {
/*      */                 
/*  966 */                 int index = Integer.parseInt(st.nextToken());
/*  967 */                 Vector3f value = v[index];
/*  968 */                 if (value.x > maxX)
/*      */                 {
/*  970 */                   maxX = value.x;
/*      */                 }
/*  972 */                 if (value.x < minX)
/*      */                 {
/*  974 */                   minX = value.x;
/*      */                 }
/*  976 */                 if (value.y > maxY)
/*      */                 {
/*  978 */                   maxY = value.y;
/*      */                 }
/*  980 */                 if (value.y < minY)
/*      */                 {
/*  982 */                   minY = value.y;
/*      */                 }
/*      */                 
/*  985 */                 tempTexCoord.set(value.x, value.y);
/*  986 */                 BufferUtils.setInBuffer(tempTexCoord, texBuffer, k);
/*      */                 
/*  988 */                 for (int m = 0; m < maxOffset; m++) {
/*      */                   
/*  990 */                   if (st.hasMoreTokens())
/*      */                   {
/*  992 */                     st.nextToken();
/*      */                   }
/*      */                 } 
/*      */               } 
/*      */             
/*  997 */             if (set == 0) {
/*      */               
/*  999 */               unit = 0;
/*      */             }
/*      */             else {
/*      */               
/* 1003 */               unit = set - 1;
/*      */             } 
/* 1005 */             triangleMesh.setTextureCoordBuffer(texBuffer, unit, 2);
/*      */           } 
/*      */         } 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1012 */         if (normalSourceName != null)
/*      */         
/*      */         { 
/* 1015 */           String key = Util.removeFirstIfSign(normalSourceName, "#");
/* 1016 */           Object data = resourceLibrary.get(key);
/*      */           
/* 1018 */           while (data instanceof String) {
/*      */             
/* 1020 */             key = Util.removeFirstIfSign((String)data, "#");
/* 1021 */             data = resourceLibrary.get(key);
/*      */           } 
/*      */           
/* 1024 */           if (data == null)
/*      */           
/* 1026 */           { logger.warning("Invalid source " + key); }
/*      */           
/*      */           else
/*      */           
/* 1030 */           { Vector3f[] v = (Vector3f[])data;
/* 1031 */             StringTokenizer st = new StringTokenizer(polyList.getp().getValue());
/* 1032 */             int normalCount = polyList.getcount().intValue() * 3;
/* 1033 */             FloatBuffer normalBuffer = BufferUtil.newFloatBuffer(normalCount * 3);
/* 1034 */             float[] originalNormalBuffer = new float[normalCount * 3];
/*      */             
/* 1036 */             for (int j = 0; j < normalCount; j++) {
/*      */               
/* 1038 */               int index = Integer.parseInt(st.nextToken());
/* 1039 */               if (index < v.length) {
/*      */                 
/* 1041 */                 BufferUtils.setInBuffer(v[index], normalBuffer, j);
/*      */                 
/* 1043 */                 originalNormalBuffer[j * 3] = (v[index]).x;
/* 1044 */                 originalNormalBuffer[j * 3 + 1] = (v[index]).y;
/* 1045 */                 originalNormalBuffer[j * 3 + 2] = (v[index]).z;
/*      */               } 
/*      */               
/* 1048 */               for (int k = 0; k < maxOffset; k++) {
/*      */                 
/* 1050 */                 if (st.hasMoreTokens())
/*      */                 {
/* 1052 */                   st.nextToken();
/*      */                 }
/*      */               } 
/*      */             } 
/* 1056 */             triangleMesh.setNormalBuffer(normalBuffer);
/* 1057 */             triangleMesh.setOriginalNormalBuffer(originalNormalBuffer);
/*      */             
/* 1059 */             triangleMesh.setHasNormalBuffer(true);
/*      */ 
/*      */             
/* 1062 */             triangleMeshList[polyListIndex] = triangleMesh; }  continue; }  } else { break; }  triangleMeshList[polyListIndex] = triangleMesh;
/*      */       polyListIndex++; }
/*      */     
/* 1065 */     return triangleMeshList;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private final TriangleMesh[] processTriangles(int geometryCount, meshType mesh, geometryType geometry, String normalSourceName) throws Exception {
/* 1071 */     Map<Integer, List<MeshVertPair>> vertMap = new HashMap<>();
/* 1072 */     put(geometry.getid().toString() + "VertMap", vertMap);
/*      */     
/* 1074 */     TriangleMesh[] triangleMeshList = new TriangleMesh[mesh.gettrianglesCount()];
/* 1075 */     int triangleIndex = 0; while (true) { TriangleMesh triangleMesh; if (triangleIndex < mesh.gettrianglesCount())
/*      */       
/* 1077 */       { trianglesType triangle = mesh.gettrianglesAt(triangleIndex);
/*      */         
/* 1079 */         triangleMesh = new TriangleMesh(geometry.getid().toString());
/*      */         
/* 1081 */         if (triangle.hasmaterial()) {
/*      */ 
/*      */           
/* 1084 */           String materialKey = (String)resourceLibrary.get(triangle.getmaterial().toString());
/* 1085 */           triangleMesh.setName(triangleMesh.getName() + "-" + triangle.getmaterial().toString());
/* 1086 */           ColladaMaterial colladaMaterial = (ColladaMaterial)resourceLibrary.get(materialKey);
/* 1087 */           triangleMesh.setColladaMaterial(colladaMaterial);
/* 1088 */           if (colladaMaterial != null) {
/*      */             
/* 1090 */             triangleMesh.setHasMaterial(true);
/*      */           }
/*      */           else {
/*      */             
/* 1094 */             String materialname = triangle.getmaterial().toString();
/* 1095 */             materialname = materialname.substring(0, materialname.length() - 2);
/*      */             
/* 1097 */             materialKey = (String)resourceLibrary.get(materialname);
/* 1098 */             triangleMesh.setName(triangleMesh.getName() + "-" + materialname);
/* 1099 */             colladaMaterial = (ColladaMaterial)resourceLibrary.get(materialKey);
/* 1100 */             triangleMesh.setColladaMaterial(colladaMaterial);
/*      */             
/* 1102 */             if (colladaMaterial != null)
/*      */             {
/* 1104 */               triangleMesh.setHasMaterial(true);
/*      */             }
/*      */           } 
/*      */         } 
/*      */ 
/*      */         
/* 1110 */         int maxOffset = -1;
/*      */         int i;
/* 1112 */         for (i = 0; i < triangle.getinputCount(); i++) {
/*      */           
/* 1114 */           int triangleInputOffset = triangle.getinputAt(i).getoffset().intValue();
/*      */           
/* 1116 */           if (maxOffset < triangleInputOffset)
/*      */           {
/* 1118 */             maxOffset = triangleInputOffset;
/*      */           }
/*      */         } 
/*      */ 
/*      */         
/* 1123 */         for (i = 0; i < triangle.getinputCount(); i++) {
/*      */           
/* 1125 */           if ("VERTEX".equals(triangle.getinputAt(i).getsemantic().toString())) {
/*      */ 
/*      */             
/* 1128 */             String key = Util.removeFirstIfSign(triangle.getinputAt(i).getsource().getValue(), "#");
/* 1129 */             Object data = resourceLibrary.get(key);
/*      */             
/* 1131 */             while (data instanceof String) {
/*      */               
/* 1133 */               key = Util.removeFirstIfSign((String)data, "#");
/* 1134 */               data = resourceLibrary.get(key);
/*      */             } 
/*      */             
/* 1137 */             if (data == null)
/*      */             {
/* 1139 */               logger.warning("Invalid source: " + key);
/*      */             }
/*      */             else
/*      */             {
/* 1143 */               Vector3f[] v = (Vector3f[])data;
/* 1144 */               StringTokenizer st = new StringTokenizer(triangle.getp().getValue());
/* 1145 */               int vertexCount = triangle.getcount().intValue() * 3;
/* 1146 */               FloatBuffer vertexBuffer = BufferUtil.newFloatBuffer(vertexCount * 3);
/* 1147 */               float[] originalVertexBuffer = new float[vertexCount * 3];
/*      */               
/* 1149 */               for (int j = 0; j < vertexCount; j++) {
/*      */                 
/* 1151 */                 int vertKey = Integer.parseInt(st.nextToken());
/*      */                 
/* 1153 */                 List<MeshVertPair> storage = vertMap.get(Integer.valueOf(vertKey));
/* 1154 */                 if (storage == null) {
/*      */                   
/* 1156 */                   storage = new ArrayList<>();
/* 1157 */                   storage.add(new MeshVertPair(geometryCount, triangleIndex, j));
/* 1158 */                   vertMap.put(Integer.valueOf(vertKey), storage);
/*      */                 }
/*      */                 else {
/*      */                   
/* 1162 */                   storage.add(new MeshVertPair(geometryCount, triangleIndex, j));
/*      */                 } 
/*      */                 
/* 1165 */                 BufferUtils.setInBuffer(v[vertKey], vertexBuffer, j);
/*      */                 
/* 1167 */                 originalVertexBuffer[j * 3] = (v[vertKey]).x;
/* 1168 */                 originalVertexBuffer[j * 3 + 1] = (v[vertKey]).y;
/* 1169 */                 originalVertexBuffer[j * 3 + 2] = (v[vertKey]).z;
/*      */                 
/* 1171 */                 for (int k = 0; k < maxOffset; k++)
/*      */                 {
/* 1173 */                   st.nextToken();
/*      */                 }
/*      */               } 
/*      */               
/* 1177 */               triangleMesh.setVertexBuffer(vertexBuffer);
/* 1178 */               triangleMesh.setOriginalVertexBuffer(originalVertexBuffer);
/*      */             }
/*      */           
/* 1181 */           } else if ("COLOR".equals(triangle.getinputAt(i).getsemantic().toString())) {
/*      */ 
/*      */             
/* 1184 */             String key = Util.removeFirstIfSign(triangle.getinputAt(i).getsource().getValue(), "#");
/* 1185 */             Object data = resourceLibrary.get(key);
/*      */             
/* 1187 */             while (data instanceof String) {
/*      */               
/* 1189 */               key = Util.removeFirstIfSign((String)data, "#");
/* 1190 */               data = resourceLibrary.get(key);
/*      */             } 
/*      */             
/* 1193 */             Vector3f[] v = (Vector3f[])data;
/* 1194 */             StringTokenizer st = new StringTokenizer(triangle.getp().getValue());
/* 1195 */             int colorCount = triangle.getcount().intValue() * 3;
/* 1196 */             FloatBuffer colorBuffer = BufferUtil.newFloatBuffer(colorCount * 4);
/* 1197 */             int offset = triangle.getinputAt(i).getoffset().intValue();
/*      */             
/* 1199 */             for (int j = 0; j < offset; j++)
/*      */             {
/* 1201 */               st.nextToken();
/*      */             }
/*      */             
/* 1204 */             ColorRGBA color = new ColorRGBA();
/*      */             
/* 1206 */             for (int k = 0; k < colorCount; k++) {
/*      */               
/* 1208 */               int index = Integer.parseInt(st.nextToken());
/* 1209 */               Vector3f value = v[index];
/* 1210 */               color.set(value.x, value.y, value.z, 1.0F);
/*      */               
/* 1212 */               BufferUtils.setInBuffer(color, colorBuffer, k);
/* 1213 */               for (int m = 0; m < maxOffset; m++) {
/*      */                 
/* 1215 */                 if (st.hasMoreTokens())
/*      */                 {
/* 1217 */                   st.nextToken();
/*      */                 }
/*      */               } 
/*      */             } 
/* 1221 */             triangleMesh.setHasColorBuffer(true);
/* 1222 */             triangleMesh.setColorBuffer(colorBuffer);
/*      */           
/*      */           }
/* 1225 */           else if ("NORMAL".equals(triangle.getinputAt(i).getsemantic().toString())) {
/*      */ 
/*      */             
/* 1228 */             String key = Util.removeFirstIfSign(triangle.getinputAt(i).getsource().getValue(), "#");
/* 1229 */             Object data = resourceLibrary.get(key);
/*      */             
/* 1231 */             while (data instanceof String) {
/*      */               
/* 1233 */               key = Util.removeFirstIfSign((String)data, "#");
/* 1234 */               data = resourceLibrary.get(key);
/*      */             } 
/*      */             
/* 1237 */             if (data == null) {
/*      */               
/* 1239 */               logger.warning("Invalid source " + key);
/*      */             }
/*      */             else {
/*      */               
/* 1243 */               Vector3f[] v = (Vector3f[])data;
/* 1244 */               StringTokenizer st = new StringTokenizer(triangle.getp().getValue());
/* 1245 */               int normalCount = triangle.getcount().intValue() * 3;
/* 1246 */               FloatBuffer normalBuffer = BufferUtil.newFloatBuffer(normalCount * 3);
/* 1247 */               float[] originalNormalBuffer = new float[normalCount * 3];
/* 1248 */               int offset = triangle.getinputAt(i).getoffset().intValue();
/*      */               int j;
/* 1250 */               for (j = 0; j < offset; j++)
/*      */               {
/* 1252 */                 st.nextToken();
/*      */               }
/*      */               
/* 1255 */               for (j = 0; j < normalCount; j++) {
/*      */                 
/* 1257 */                 int index = Integer.parseInt(st.nextToken());
/* 1258 */                 if (index < v.length) {
/*      */                   
/* 1260 */                   BufferUtils.setInBuffer(v[index], normalBuffer, j);
/*      */                   
/* 1262 */                   originalNormalBuffer[j * 3] = (v[index]).x;
/* 1263 */                   originalNormalBuffer[j * 3 + 1] = (v[index]).y;
/* 1264 */                   originalNormalBuffer[j * 3 + 2] = (v[index]).z;
/*      */                 } 
/*      */                 
/* 1267 */                 for (int k = 0; k < maxOffset; k++) {
/*      */                   
/* 1269 */                   if (st.hasMoreTokens())
/*      */                   {
/* 1271 */                     st.nextToken();
/*      */                   }
/*      */                 } 
/*      */               } 
/* 1275 */               triangleMesh.setNormalBuffer(normalBuffer);
/* 1276 */               triangleMesh.setOriginalNormalBuffer(originalNormalBuffer);
/* 1277 */               triangleMesh.setHasNormalBuffer(true);
/*      */             } 
/* 1279 */           } else if ("TEXCOORD".equals(triangle.getinputAt(i).getsemantic().toString())) {
/*      */             int unit;
/*      */             
/* 1282 */             String key = Util.removeFirstIfSign(triangle.getinputAt(i).getsource().getValue(), "#");
/*      */             
/* 1284 */             Object data = resourceLibrary.get(key);
/* 1285 */             while (data instanceof String) {
/*      */               
/* 1287 */               key = Util.removeFirstIfSign((String)data, "#");
/* 1288 */               data = resourceLibrary.get(key);
/*      */             } 
/*      */             
/* 1291 */             if (data == null)
/*      */             {
/* 1293 */               logger.warning("Invalid source: " + key);
/*      */             }
/*      */             
/* 1296 */             Vector3f[] v = (Vector3f[])data;
/* 1297 */             StringTokenizer st = new StringTokenizer(triangle.getp().getValue());
/* 1298 */             int texCount = triangle.getcount().intValue() * 3;
/* 1299 */             FloatBuffer texBuffer = BufferUtil.newFloatBuffer(texCount * 2);
/* 1300 */             int offset = triangle.getinputAt(i).getoffset().intValue();
/* 1301 */             int set = triangle.getinputAt(i).getset().intValue();
/*      */             
/* 1303 */             for (int j = 0; j < offset; j++)
/*      */             {
/* 1305 */               st.nextToken();
/*      */             }
/*      */ 
/*      */ 
/*      */             
/* 1310 */             float maxX = -10.0F;
/* 1311 */             float maxY = -10.0F;
/* 1312 */             float minX = 10.0F;
/* 1313 */             float minY = 10.0F;
/*      */             
/* 1315 */             Vector2f tempTexCoord = new Vector2f();
/* 1316 */             for (int k = 0; k < texCount; k++) {
/*      */               
/* 1318 */               int index = Integer.parseInt(st.nextToken());
/*      */               
/* 1320 */               if (v == null || index >= v.length || index < 0) {
/*      */                 
/* 1322 */                 logger.log(Level.WARNING, "Somthing is wrong with the texture coordinates, index is = " + index);
/*      */                 
/*      */                 break;
/*      */               } 
/* 1326 */               Vector3f value = v[index];
/* 1327 */               if (value.x > maxX)
/*      */               {
/* 1329 */                 maxX = value.x;
/*      */               }
/* 1331 */               if (value.x < minX)
/*      */               {
/* 1333 */                 minX = value.x;
/*      */               }
/* 1335 */               if (value.y > maxY)
/*      */               {
/* 1337 */                 maxY = value.y;
/*      */               }
/* 1339 */               if (value.y < minY)
/*      */               {
/* 1341 */                 minY = value.y;
/*      */               }
/*      */               
/* 1344 */               tempTexCoord.set(value.x, value.y);
/* 1345 */               BufferUtils.setInBuffer(tempTexCoord, texBuffer, k);
/*      */               
/* 1347 */               for (int m = 0; m < maxOffset; m++) {
/*      */                 
/* 1349 */                 if (st.hasMoreTokens())
/*      */                 {
/* 1351 */                   st.nextToken();
/*      */                 }
/*      */               } 
/*      */             } 
/*      */             
/* 1356 */             if (set == 0) {
/*      */               
/* 1358 */               unit = 0;
/*      */             }
/*      */             else {
/*      */               
/* 1362 */               unit = set - 1;
/*      */             } 
/* 1364 */             triangleMesh.setTextureCoordBuffer(texBuffer, unit, 2);
/*      */           } 
/*      */         } 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1371 */         if (normalSourceName != null)
/*      */         
/*      */         { 
/* 1374 */           String key = Util.removeFirstIfSign(normalSourceName, "#");
/* 1375 */           Object data = resourceLibrary.get(key);
/*      */           
/* 1377 */           while (data instanceof String) {
/*      */             
/* 1379 */             key = Util.removeFirstIfSign((String)data, "#");
/* 1380 */             data = resourceLibrary.get(key);
/*      */           } 
/*      */           
/* 1383 */           if (data == null)
/*      */           
/* 1385 */           { logger.warning("Invalid source " + key); }
/*      */           
/*      */           else
/*      */           
/* 1389 */           { Vector3f[] v = (Vector3f[])data;
/* 1390 */             StringTokenizer st = new StringTokenizer(triangle.getp().getValue());
/* 1391 */             int normalCount = triangle.getcount().intValue() * 3;
/* 1392 */             FloatBuffer normalBuffer = BufferUtil.newFloatBuffer(normalCount * 3);
/* 1393 */             float[] originalNormalBuffer = new float[normalCount * 3];
/*      */             
/* 1395 */             for (int j = 0; j < normalCount; j++) {
/*      */               
/* 1397 */               int index = Integer.parseInt(st.nextToken());
/* 1398 */               if (index < v.length) {
/*      */                 
/* 1400 */                 BufferUtils.setInBuffer(v[index], normalBuffer, j);
/*      */                 
/* 1402 */                 originalNormalBuffer[j * 3] = (v[index]).x;
/* 1403 */                 originalNormalBuffer[j * 3 + 1] = (v[index]).y;
/* 1404 */                 originalNormalBuffer[j * 3 + 2] = (v[index]).z;
/*      */               } 
/*      */               
/* 1407 */               for (int k = 0; k < maxOffset; k++) {
/*      */                 
/* 1409 */                 if (st.hasMoreTokens())
/*      */                 {
/* 1411 */                   st.nextToken();
/*      */                 }
/*      */               } 
/*      */             } 
/*      */             
/* 1416 */             triangleMesh.setNormalBuffer(normalBuffer);
/* 1417 */             triangleMesh.setOriginalNormalBuffer(originalNormalBuffer);
/* 1418 */             triangleMesh.setHasNormalBuffer(true);
/*      */ 
/*      */ 
/*      */             
/* 1422 */             triangleMeshList[triangleIndex] = triangleMesh; }  continue; }  } else { break; }  triangleMeshList[triangleIndex] = triangleMesh;
/*      */       triangleIndex++; }
/*      */     
/* 1425 */     return triangleMeshList;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void put(String key, Object value) {
/* 1440 */     Object data = resourceLibrary.get(key);
/* 1441 */     if (data != value) {
/*      */       
/* 1443 */       if (data != null) {
/*      */         
/* 1445 */         if (Options.USE_DEV_DEBUG && DEBUG_COLLADA)
/*      */         {
/* 1447 */           logger.warning("Key: " + key + " already in use. Not Overriding previous data.");
/*      */         }
/*      */         
/*      */         return;
/*      */       } 
/* 1452 */       resourceLibrary.put(key, value);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   static Map<String, Object> getResourceLibrary() {
/* 1463 */     return resourceLibrary;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   static String[] getBoneIds() {
/* 1473 */     return boneIds;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   static void setBoneIds(String[] aBoneIds) {
/* 1484 */     boneIds = aBoneIds;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   static ColladaModel getModel() {
/* 1494 */     return model;
/*      */   }
/*      */ 
/*      */   
/*      */   public static final class MeshVertPair
/*      */   {
/*      */     private final int geometry;
/*      */     private final int mesh;
/*      */     private final int index;
/*      */     
/*      */     public MeshVertPair(int aGeometry, int aMesh, int aIndex) {
/* 1505 */       this.geometry = aGeometry;
/* 1506 */       this.mesh = aMesh;
/* 1507 */       this.index = aIndex;
/*      */     }
/*      */ 
/*      */     
/*      */     public MeshVertPair(MeshVertPair orig) {
/* 1512 */       this.geometry = orig.geometry;
/* 1513 */       this.mesh = orig.mesh;
/* 1514 */       this.index = orig.index;
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public int getGeometry() {
/* 1524 */       return this.geometry;
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public int getMesh() {
/* 1534 */       return this.mesh;
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public int getVertexIndex() {
/* 1544 */       return this.index;
/*      */     }
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\model\collada\importer\ColladaImporter.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */