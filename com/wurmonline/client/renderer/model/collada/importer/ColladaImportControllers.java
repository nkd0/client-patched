/*     */ package com.wurmonline.client.renderer.model.collada.importer;
/*     */ 
/*     */ import com.jmex.model.collada.schema.IDREF_arrayType;
/*     */ import com.jmex.model.collada.schema.Name_arrayType;
/*     */ import com.jmex.model.collada.schema.controllerType;
/*     */ import com.jmex.model.collada.schema.float_arrayType;
/*     */ import com.jmex.model.collada.schema.library_controllersType;
/*     */ import com.jmex.model.collada.schema.skinType;
/*     */ import com.jmex.model.collada.schema.sourceType;
/*     */ import com.jmex.model.collada.schema.vertex_weightsType;
/*     */ import com.wurmonline.client.renderer.model.collada.animation.Joint;
/*     */ import com.wurmonline.client.renderer.model.collada.math.Matrix4f;
/*     */ import com.wurmonline.client.renderer.model.collada.util.Util;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.StringTokenizer;
/*     */ import java.util.logging.Level;
/*     */ import java.util.logging.Logger;
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class ColladaImportControllers
/*     */ {
/*  25 */   private static final Logger logger = Logger.getLogger(ColladaImportControllers.class.getName());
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
/*     */   public static void processControllerLibrary(library_controllersType controllerLibrary) throws Exception {
/*  37 */     if (controllerLibrary.hascontroller())
/*     */     {
/*  39 */       for (int i = 0; i < controllerLibrary.getcontrollerCount(); i++)
/*     */       {
/*  41 */         processController(controllerLibrary.getcontrollerAt(i));
/*     */       }
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   private static void processController(controllerType controller) throws Exception {
/*  48 */     if (controller.hasskin())
/*     */     {
/*  50 */       processSkin(controller.getid().toString(), controller.getskin());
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
/*     */   private static void processSkin(String id, skinType skin) throws Exception {
/*  63 */     String skinName = Util.removeFirstIfSign(skin.getsource().toString(), "#");
/*     */ 
/*     */     
/*  66 */     if (skin.hasbind_shape_matrix()) {
/*     */       
/*  68 */       StringTokenizer st = new StringTokenizer(skin.getbind_shape_matrix().getValue().toString());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  75 */       Matrix4f bindMatrix = new Matrix4f(Float.parseFloat(st.nextToken()), Float.parseFloat(st.nextToken()), Float.parseFloat(st.nextToken()), Float.parseFloat(st.nextToken()), Float.parseFloat(st.nextToken()), Float.parseFloat(st.nextToken()), Float.parseFloat(st.nextToken()), Float.parseFloat(st.nextToken()), Float.parseFloat(st.nextToken()), Float.parseFloat(st.nextToken()), Float.parseFloat(st.nextToken()), Float.parseFloat(st.nextToken()), Float.parseFloat(st.nextToken()), Float.parseFloat(st.nextToken()), Float.parseFloat(st.nextToken()), Float.parseFloat(st.nextToken()));
/*     */ 
/*     */       
/*  78 */       for (int i = 0; i < (ColladaImporter.getModel().getGeometryArray()).length; i++) {
/*     */         
/*  80 */         for (int j = 0; j < (ColladaImporter.getModel().getGeometryArray()[i].getTriangleMeshArray()).length; j++) {
/*     */           
/*  82 */           String meshName = ColladaImporter.getModel().getGeometryArray()[i].getTriangleMeshArray()[j].getName();
/*  83 */           if (meshName.contains(skinName)) {
/*     */             
/*  85 */             ColladaImporter.getModel().getGeometryArray()[i].getTriangleMeshArray()[j].setBindMatrix(bindMatrix);
/*  86 */             ColladaImporter.getModel().getGeometryArray()[i].getTriangleMeshArray()[j].setInvertBindMatrix(bindMatrix.invert());
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/*  92 */     if (skin.hassource2())
/*     */     {
/*  94 */       for (int i = 0; i < skin.getsource2Count(); i++)
/*     */       {
/*  96 */         processControllerSource(skin.getsource2At(i));
/*     */       }
/*     */     }
/*     */     
/* 100 */     if (skin.hasvertex_weights())
/*     */     {
/* 102 */       processVertexWeights(skin.getvertex_weights(), skinName);
/*     */     }
/*     */     
/* 105 */     if (skin.hasjoints()) {
/*     */       
/* 107 */       String[] boneIds = null;
/* 108 */       Matrix4f[] bindMatrices = null;
/*     */       
/* 110 */       if (skin.getjoints().hasinput())
/*     */       {
/* 112 */         for (int i = 0; i < skin.getjoints().getinputCount(); i++) {
/*     */           
/* 114 */           if ("JOINT".equals(skin.getjoints().getinputAt(i).getsemantic().toString())) {
/*     */             
/* 116 */             boneIds = (String[])ColladaImporter.getResourceLibrary().get(skin
/* 117 */                 .getjoints().getinputAt(i).getsource().toString().substring(1));
/*     */           }
/* 119 */           else if ("INV_BIND_MATRIX".equals(skin.getjoints().getinputAt(i).getsemantic().toString())) {
/*     */             
/* 121 */             bindMatrices = (Matrix4f[])ColladaImporter.getResourceLibrary().get(skin
/* 122 */                 .getjoints().getinputAt(i).getsource().toString().substring(1));
/*     */           } 
/*     */         } 
/*     */       }
/*     */       
/* 127 */       if (boneIds != null)
/*     */       {
/* 129 */         if (bindMatrices != null) {
/*     */           
/* 131 */           for (int i = 0; i < boneIds.length; i++) {
/*     */             
/* 133 */             Joint joint = (Joint)ColladaImporter.getResourceLibrary().get(boneIds[i]);
/*     */             
/* 135 */             joint.setBindMatrix(bindMatrices[i].invert());
/* 136 */             joint.setOriginalBindMatrix(bindMatrices[i].invert());
/* 137 */             joint.setOriginalInvertBindMatrix(bindMatrices[i]);
/*     */             
/* 139 */             ColladaImporter.getModel().addJoint(joint);
/*     */           } 
/* 141 */           ColladaImporter.getModel().setJointIds(ColladaImporter.getBoneIds());
/*     */         } else {
/*     */           
/* 144 */           logger.log(Level.WARNING, "Controller skin " + ColladaImporter.getModel().getUrl() + " missing INV_BIND_MATRIX values.");
/*     */         } 
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private static void processControllerSource(sourceType source) throws Exception {
/* 152 */     String key = source.gettechnique_common().getaccessor().getparam().gettype().getValue();
/*     */     
/* 154 */     if ("IDREF".equals(key)) {
/*     */       
/* 156 */       if (source.hasIDREF_array())
/*     */       {
/* 158 */         IDREF_arrayType idrefs = source.getIDREF_array();
/* 159 */         Joint[] bones = new Joint[idrefs.getcount().intValue()];
/* 160 */         ColladaImporter.setBoneIds(new String[bones.length]);
/*     */         
/* 162 */         StringTokenizer st = new StringTokenizer(idrefs.getValue().toString());
/*     */         
/* 164 */         for (int i = 0; i < bones.length; i++) {
/*     */           
/* 166 */           bones[i] = new Joint(st.nextToken());
/* 167 */           ColladaImporter.getBoneIds()[i] = bones[i].getName();
/* 168 */           ColladaImporter.put(ColladaImporter.getBoneIds()[i], bones[i]);
/*     */         } 
/* 170 */         ColladaImporter.put(source.getid().toString(), ColladaImporter.getBoneIds());
/*     */       }
/*     */     
/* 173 */     } else if (key.equalsIgnoreCase("Name")) {
/*     */       
/* 175 */       if (source.hasName_array())
/*     */       {
/* 177 */         Name_arrayType names = source.getName_array();
/* 178 */         Joint[] bones = new Joint[names.getcount().intValue()];
/* 179 */         ColladaImporter.setBoneIds(new String[bones.length]);
/*     */         
/* 181 */         StringTokenizer st = new StringTokenizer(names.getValue().toString());
/*     */         
/* 183 */         for (int i = 0; i < bones.length; i++) {
/*     */           
/* 185 */           bones[i] = new Joint(st.nextToken());
/* 186 */           ColladaImporter.getBoneIds()[i] = bones[i].getName();
/* 187 */           ColladaImporter.put(ColladaImporter.getBoneIds()[i], bones[i]);
/*     */         } 
/* 189 */         ColladaImporter.put(source.getid().toString(), ColladaImporter.getBoneIds());
/*     */       }
/*     */     
/* 192 */     } else if (key.equalsIgnoreCase("float4x4")) {
/*     */       
/* 194 */       StringTokenizer st = new StringTokenizer(source.getfloat_array().getValue().toString());
/*     */       
/* 196 */       int numberOfTransforms = st.countTokens() / 16;
/*     */       
/* 198 */       Matrix4f[] transformMatrix = new Matrix4f[numberOfTransforms];
/*     */       
/* 200 */       for (int i = 0; i < transformMatrix.length; i++) {
/*     */         
/* 202 */         transformMatrix[i] = new Matrix4f();
/* 203 */         float[] data = new float[16];
/*     */         
/* 205 */         for (int x = 0; x < 16; x++)
/*     */         {
/* 207 */           data[x] = Float.parseFloat(st.nextToken());
/*     */         }
/*     */         
/* 210 */         transformMatrix[i].set(data, true);
/*     */       } 
/*     */       
/* 213 */       ColladaImporter.put(source.getid().toString(), transformMatrix);
/*     */     }
/* 215 */     else if (key.equalsIgnoreCase("float")) {
/*     */       
/* 217 */       float_arrayType floats = source.getfloat_array();
/* 218 */       float[] weights = new float[floats.getcount().intValue()];
/*     */       
/* 220 */       StringTokenizer st = new StringTokenizer(floats.getValue().toString());
/*     */       
/* 222 */       for (int i = 0; i < weights.length; i++)
/*     */       {
/* 224 */         weights[i] = Float.parseFloat(st.nextToken());
/*     */       }
/* 226 */       ColladaImporter.put(source.getid().toString(), weights);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private static void processVertexWeights(vertex_weightsType weights, String skinName) throws Exception {
/* 232 */     int[] boneCount = new int[weights.getcount().intValue()];
/* 233 */     StringTokenizer st = new StringTokenizer(weights.getvcount().getValue().toString());
/*     */     
/* 235 */     for (int i = 0; i < boneCount.length; i++)
/*     */     {
/* 237 */       boneCount[i] = Integer.parseInt(st.nextToken());
/*     */     }
/*     */     
/* 240 */     st = new StringTokenizer(weights.getv().getValue());
/* 241 */     int count = 0;
/* 242 */     String[] boneIdArray = null;
/* 243 */     float[] weightArray = null;
/*     */ 
/*     */     
/* 246 */     for (int j = 0; j < weights.getinputCount(); j++) {
/*     */       
/* 248 */       if ("JOINT".equals(weights.getinputAt(j).getsemantic().toString())) {
/*     */         
/* 250 */         String key = weights.getinputAt(j).getsource().toString().substring(1);
/* 251 */         boneIdArray = (String[])ColladaImporter.getResourceLibrary().get(key);
/*     */       }
/* 253 */       else if ("WEIGHT".equals(weights.getinputAt(j).getsemantic().toString())) {
/*     */         
/* 255 */         String key = weights.getinputAt(j).getsource().toString().substring(1);
/* 256 */         weightArray = (float[])ColladaImporter.getResourceLibrary().get(key);
/*     */       } 
/*     */     } 
/*     */     
/* 260 */     if (boneIdArray == null || weightArray == null) {
/*     */       
/* 262 */       logger.warning("Missing resource values for either bone weights or bone vertex ids.");
/*     */       
/*     */       return;
/*     */     } 
/*     */     
/* 267 */     Map<Integer, ArrayList<ColladaImporter.MeshVertPair>> vertMap = (Map<Integer, ArrayList<ColladaImporter.MeshVertPair>>)ColladaImporter.getResourceLibrary().get(skinName + "VertMap");
/*     */     
/* 269 */     if (vertMap != null) while (st.hasMoreTokens()) {
/*     */         
/* 271 */         for (int k = 0; k < boneCount[count]; k++) {
/*     */           
/* 273 */           int idIndex = Integer.parseInt(st.nextToken());
/* 274 */           int key = Integer.parseInt(st.nextToken());
/* 275 */           float weight = weightArray[key];
/*     */           
/* 277 */           List<ColladaImporter.MeshVertPair> target = vertMap.get(Integer.valueOf(count));
/*     */           
/* 279 */           if (target != null) {
/*     */             
/* 281 */             int max = target.size();
/* 282 */             for (int m = 0; m < max; m++) {
/*     */               
/* 284 */               ColladaImporter.MeshVertPair boneVertexPosition = target.get(m);
/*     */               
/* 286 */               Joint joint = (Joint)ColladaImporter.getResourceLibrary().get(
/* 287 */                   ColladaImporter.getBoneIds()[idIndex]);
/*     */               
/* 289 */               joint.addBoneInfluence(boneVertexPosition, weight);
/*     */             } 
/*     */           } 
/*     */         } 
/* 293 */         count++;
/*     */       }  
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\model\collada\importer\ColladaImportControllers.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */