/*     */ package com.wurmonline.client.renderer.model.collada.importer;
/*     */ 
/*     */ import com.jmex.model.collada.schema.library_visual_scenesType;
/*     */ import com.jmex.model.collada.schema.nodeType2;
/*     */ import com.jmex.model.collada.schema.visual_sceneType;
/*     */ import com.wurmonline.client.renderer.model.collada.animation.Joint;
/*     */ import com.wurmonline.client.renderer.model.collada.math.Matrix4f;
/*     */ import com.wurmonline.client.renderer.model.collada.util.Util;
/*     */ import com.wurmonline.math.Vector3f;
/*     */ import java.util.ArrayList;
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
/*     */ 
/*     */ public final class ColladaImportVisualScene
/*     */ {
/*     */   public static void processVisualSceneLibrary(library_visual_scenesType libraryVisualScene) throws Exception {
/*  26 */     for (int i = 0; i < libraryVisualScene.getvisual_sceneCount(); i++)
/*     */     {
/*  28 */       processVisualScene(libraryVisualScene.getvisual_sceneAt(i));
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   private static void processVisualScene(visual_sceneType scene) throws Exception {
/*  34 */     for (int i = 0; i < scene.getnodeCount(); i++)
/*     */     {
/*  36 */       processNode(scene.getnodeAt(i), null, false);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   private static void processNode(nodeType2 node, Joint parent, boolean isChildofSpine) throws Exception {
/*  42 */     String childName = null;
/*  43 */     if (node.hasid()) {
/*     */       
/*  45 */       childName = node.getid().toString();
/*     */     }
/*  47 */     else if (node.hassid()) {
/*     */       
/*  49 */       childName = node.getsid().toString();
/*     */     }
/*  51 */     else if (node.hasname()) {
/*     */       
/*  53 */       childName = node.getname().toString();
/*     */     } 
/*     */     
/*  56 */     Joint child = null;
/*     */ 
/*     */     
/*  59 */     if (node.hasinstance_geometry())
/*     */     {
/*  61 */       if (node.getinstance_geometry().hasurl()) {
/*     */         
/*  63 */         String geometryName = node.getinstance_geometry().geturl().toString();
/*  64 */         geometryName = Util.removeFirstIfSign(geometryName, "#");
/*     */         
/*  66 */         for (int j = 0; j < (ColladaImporter.getModel().getGeometryArray()).length; j++) {
/*     */           
/*  68 */           for (int k = 0; k < (ColladaImporter.getModel().getGeometryArray()[j].getTriangleMeshArray()).length; k++) {
/*     */             
/*  70 */             String name = ColladaImporter.getModel().getGeometryArray()[j].getTriangleMeshArray()[k].getName();
/*     */             
/*  72 */             if (name.contains(geometryName)) {
/*     */               
/*  74 */               Matrix4f bindMatrix = ColladaImporter.getModel().getGeometryArray()[j].getTriangleMeshArray()[k].getBindmatrix();
/*  75 */               if (bindMatrix.isIdentity())
/*     */               {
/*     */                 
/*  78 */                 if (node.hasmatrix()) {
/*     */                   
/*  80 */                   StringTokenizer st = new StringTokenizer(node.getmatrix().getValue().getValue().toString());
/*     */                   
/*  82 */                   Matrix4f transform = new Matrix4f();
/*  83 */                   float[] data = new float[16];
/*  84 */                   for (int x = 0; x < 16; x++)
/*     */                   {
/*  86 */                     data[x] = Float.parseFloat(st.nextToken());
/*     */                   }
/*  88 */                   transform.set(data, true);
/*     */                   
/*  90 */                   ColladaImporter.getModel().getGeometryArray()[j].getTriangleMeshArray()[k].setBindMatrix(transform);
/*     */                 } 
/*     */               }
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     }
/*     */     
/*  99 */     if (node.hastype() && "JOINT".equals(node.gettype().toString()) && (node.hassid() || node.hasid())) {
/*     */       
/* 101 */       String key = (node.hassid() ? node.getsid() : node.getid()).toString();
/* 102 */       child = (Joint)ColladaImporter.getResourceLibrary().get(key);
/*     */ 
/*     */ 
/*     */       
/* 106 */       if (child == null) {
/*     */         
/* 108 */         child = new Joint(key);
/*     */ 
/*     */         
/* 111 */         if (node.hasmatrix()) {
/*     */           
/* 113 */           StringTokenizer st = new StringTokenizer(node.getmatrix().getValue().getValue().toString());
/*     */           
/* 115 */           Matrix4f transform = new Matrix4f();
/* 116 */           float[] data = new float[16];
/* 117 */           for (int j = 0; j < 16; j++)
/*     */           {
/* 119 */             data[j] = Float.parseFloat(st.nextToken());
/*     */           }
/* 121 */           transform.set(data, true);
/*     */           
/* 123 */           child.setBindmatrixOffset(new Matrix4f(transform));
/*     */ 
/*     */           
/* 126 */           Vector3f x = new Vector3f(transform.m00, transform.m10, transform.m20);
/* 127 */           Vector3f y = new Vector3f(transform.m01, transform.m11, transform.m21);
/* 128 */           Vector3f z = new Vector3f(transform.m02, transform.m12, transform.m22);
/* 129 */           child.setBindMatrixScale(new Vector3f(x.length(), y.length(), z.length()));
/*     */           
/* 131 */           if (parent != null)
/*     */           {
/* 133 */             transform = parent.getOriginalBindMatrix().mult(transform);
/*     */           }
/*     */           
/* 136 */           child.setOriginalBindMatrix(transform);
/* 137 */           child.setOriginalInvertBindMatrix(transform.invert());
/* 138 */           child.setBindMatrix(new Matrix4f(transform));
/*     */         } 
/*     */         
/* 141 */         ColladaImporter.getModel().addJoint(child);
/* 142 */         ColladaImporter.getResourceLibrary().put(key, child);
/*     */         
/* 144 */         String[] jointId = new String[1];
/* 145 */         jointId[0] = key;
/*     */         
/* 147 */         ColladaImporter.getModel().setJointIds(jointId);
/*     */ 
/*     */       
/*     */       }
/* 151 */       else if (node.hasmatrix()) {
/*     */ 
/*     */         
/* 154 */         StringTokenizer st = new StringTokenizer(node.getmatrix().getValue().getValue().toString());
/*     */         
/* 156 */         Matrix4f transform = new Matrix4f();
/* 157 */         float[] data = new float[16];
/* 158 */         for (int x = 0; x < 16; x++)
/*     */         {
/* 160 */           data[x] = Float.parseFloat(st.nextToken());
/*     */         }
/* 162 */         transform.set(data, true);
/*     */         
/* 164 */         child.setBindmatrixOffset(new Matrix4f(transform));
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 169 */     if (parent != null && child != null) {
/*     */       
/* 171 */       if (parent.getChildList() == null)
/*     */       {
/* 173 */         parent.setChildList(new ArrayList());
/*     */       }
/*     */       
/* 176 */       child.setParent(parent);
/* 177 */       parent.getChildList().add(child);
/*     */     } 
/*     */     
/* 180 */     if ("Root".equalsIgnoreCase(childName)) {
/*     */       
/* 182 */       Joint rootJoint = (Joint)ColladaImporter.getResourceLibrary().get(childName);
/*     */       
/* 184 */       if (rootJoint != null) {
/*     */         
/* 186 */         ColladaImporter.getModel().setRootJointName(rootJoint.getName());
/* 187 */         ColladaImporter.getModel().setHasSkeleton(true);
/* 188 */         ColladaImporter.getModel().calculateRootVectorLength(rootJoint);
/*     */       } 
/*     */     } 
/*     */     
/* 192 */     if (child != null)
/*     */     {
/*     */ 
/*     */       
/* 196 */       if (child.getName().equalsIgnoreCase("Blend") || isChildofSpine)
/*     */       {
/* 198 */         child.setIsBlendOrChildOfBlend(true);
/*     */       }
/*     */     }
/*     */ 
/*     */     
/* 203 */     for (int i = 0; i < node.getnodeCount(); i++) {
/*     */       
/* 205 */       if (child != null) {
/*     */         
/* 207 */         if (child.getName().equalsIgnoreCase("Blend") || isChildofSpine)
/*     */         {
/* 209 */           processNode(node.getnodeAt(i), child, true);
/*     */         }
/*     */         else
/*     */         {
/* 213 */           processNode(node.getnodeAt(i), child, false);
/*     */         }
/*     */       
/*     */       } else {
/*     */         
/* 218 */         processNode(node.getnodeAt(i), child, false);
/*     */       } 
/*     */     } 
/*     */     
/* 222 */     if (parent != null)
/*     */     {
/* 224 */       ColladaImporter.getModel().addJoint(parent);
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\model\collada\importer\ColladaImportVisualScene.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */