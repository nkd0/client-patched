/*      */ package com.bulletphysics.collision.shapes;
/*      */ 
/*      */ import com.bulletphysics.;
/*      */ import com.bulletphysics.linearmath.AabbUtil2;
/*      */ import com.bulletphysics.linearmath.MiscUtil;
/*      */ import com.bulletphysics.linearmath.VectorUtil;
/*      */ import com.bulletphysics.util.ObjectArrayList;
/*      */ import java.io.Serializable;
/*      */ import javax.vecmath.Tuple3f;
/*      */ import javax.vecmath.Vector3f;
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
/*      */ public class OptimizedBvh
/*      */   implements Serializable
/*      */ {
/*      */   private static final long serialVersionUID = 1L;
/*      */   private static final boolean DEBUG_TREE_BUILDING = false;
/*   48 */   private static int gStackDepth = 0;
/*   49 */   private static int gMaxStackDepth = 0;
/*      */   
/*   51 */   private static int maxIterations = 0;
/*      */ 
/*      */ 
/*      */   
/*      */   public static final int MAX_SUBTREE_SIZE_IN_BYTES = 2048;
/*      */ 
/*      */ 
/*      */   
/*      */   public static final int MAX_NUM_PARTS_IN_BITS = 10;
/*      */ 
/*      */   
/*   62 */   private final ObjectArrayList<OptimizedBvhNode> leafNodes = new ObjectArrayList();
/*   63 */   private final ObjectArrayList<OptimizedBvhNode> contiguousNodes = new ObjectArrayList();
/*      */   
/*   65 */   private QuantizedBvhNodes quantizedLeafNodes = new QuantizedBvhNodes();
/*   66 */   private QuantizedBvhNodes quantizedContiguousNodes = new QuantizedBvhNodes();
/*      */   
/*      */   private int curNodeIndex;
/*      */   
/*      */   private boolean useQuantization;
/*      */   
/*   72 */   private final Vector3f bvhAabbMin = new Vector3f();
/*   73 */   private final Vector3f bvhAabbMax = new Vector3f();
/*   74 */   private final Vector3f bvhQuantization = new Vector3f();
/*      */   
/*   76 */   protected TraversalMode traversalMode = TraversalMode.STACKLESS;
/*   77 */   protected final ObjectArrayList<BvhSubtreeInfo> SubtreeHeaders = new ObjectArrayList();
/*      */ 
/*      */   
/*      */   protected int subtreeHeaderCount;
/*      */ 
/*      */   
/*      */   public void setInternalNodeAabbMin(int nodeIndex, Vector3f aabbMin) {
/*   84 */     if (this.useQuantization) {
/*   85 */       this.quantizedContiguousNodes.setQuantizedAabbMin(nodeIndex, quantizeWithClamp(aabbMin));
/*      */     } else {
/*      */       
/*   88 */       ((OptimizedBvhNode)this.contiguousNodes.getQuick(nodeIndex)).aabbMinOrg.set((Tuple3f)aabbMin);
/*      */     } 
/*      */   }
/*      */   
/*      */   public void setInternalNodeAabbMax(int nodeIndex, Vector3f aabbMax) {
/*   93 */     if (this.useQuantization) {
/*   94 */       this.quantizedContiguousNodes.setQuantizedAabbMax(nodeIndex, quantizeWithClamp(aabbMax));
/*      */     } else {
/*      */       
/*   97 */       ((OptimizedBvhNode)this.contiguousNodes.getQuick(nodeIndex)).aabbMaxOrg.set((Tuple3f)aabbMax);
/*      */     } 
/*      */   }
/*      */   
/*      */   public Vector3f getAabbMin(int nodeIndex) {
/*  102 */     if (this.useQuantization) {
/*  103 */       Vector3f tmp = new Vector3f();
/*  104 */       unQuantize(tmp, this.quantizedLeafNodes.getQuantizedAabbMin(nodeIndex));
/*  105 */       return tmp;
/*      */     } 
/*      */ 
/*      */     
/*  109 */     return ((OptimizedBvhNode)this.leafNodes.getQuick(nodeIndex)).aabbMinOrg;
/*      */   }
/*      */   
/*      */   public Vector3f getAabbMax(int nodeIndex) {
/*  113 */     if (this.useQuantization) {
/*  114 */       Vector3f tmp = new Vector3f();
/*  115 */       unQuantize(tmp, this.quantizedLeafNodes.getQuantizedAabbMax(nodeIndex));
/*  116 */       return tmp;
/*      */     } 
/*      */ 
/*      */     
/*  120 */     return ((OptimizedBvhNode)this.leafNodes.getQuick(nodeIndex)).aabbMaxOrg;
/*      */   }
/*      */   
/*      */   public void setQuantizationValues(Vector3f aabbMin, Vector3f aabbMax) {
/*  124 */     setQuantizationValues(aabbMin, aabbMax, 1.0F);
/*      */   }
/*      */ 
/*      */   
/*      */   public void setQuantizationValues(Vector3f aabbMin, Vector3f aabbMax, float quantizationMargin) {
/*  129 */     .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); Vector3f clampValue = stack.get$javax$vecmath$Vector3f();
/*  130 */       clampValue.set(SYNTHETIC_LOCAL_VARIABLE_3, SYNTHETIC_LOCAL_VARIABLE_3, SYNTHETIC_LOCAL_VARIABLE_3);
/*  131 */       this.bvhAabbMin.sub((Tuple3f)SYNTHETIC_LOCAL_VARIABLE_1, (Tuple3f)clampValue);
/*  132 */       this.bvhAabbMax.add((Tuple3f)SYNTHETIC_LOCAL_VARIABLE_2, (Tuple3f)clampValue);
/*  133 */       Vector3f aabbSize = stack.get$javax$vecmath$Vector3f();
/*  134 */       aabbSize.sub((Tuple3f)this.bvhAabbMax, (Tuple3f)this.bvhAabbMin);
/*  135 */       this.bvhQuantization.set(65535.0F, 65535.0F, 65535.0F);
/*  136 */       VectorUtil.div(this.bvhQuantization, this.bvhQuantization, aabbSize); return; }
/*  137 */     finally { stack.pop$javax$vecmath$Vector3f(); }
/*      */   
/*      */   } public void setInternalNodeEscapeIndex(int nodeIndex, int escapeIndex) {
/*  140 */     if (this.useQuantization) {
/*  141 */       this.quantizedContiguousNodes.setEscapeIndexOrTriangleIndex(nodeIndex, -escapeIndex);
/*      */     } else {
/*      */       
/*  144 */       ((OptimizedBvhNode)this.contiguousNodes.getQuick(nodeIndex)).escapeIndex = escapeIndex;
/*      */     } 
/*      */   }
/*      */   
/*      */   public void mergeInternalNodeAabb(int nodeIndex, Vector3f newAabbMin, Vector3f newAabbMax) {
/*  149 */     if (this.useQuantization) {
/*      */ 
/*      */ 
/*      */       
/*  153 */       long quantizedAabbMin = quantizeWithClamp(newAabbMin);
/*  154 */       long quantizedAabbMax = quantizeWithClamp(newAabbMax);
/*  155 */       for (int i = 0; i < 3; i++) {
/*  156 */         if (this.quantizedContiguousNodes.getQuantizedAabbMin(nodeIndex, i) > QuantizedBvhNodes.getCoord(quantizedAabbMin, i)) {
/*  157 */           this.quantizedContiguousNodes.setQuantizedAabbMin(nodeIndex, i, QuantizedBvhNodes.getCoord(quantizedAabbMin, i));
/*      */         }
/*      */         
/*  160 */         if (this.quantizedContiguousNodes.getQuantizedAabbMax(nodeIndex, i) < QuantizedBvhNodes.getCoord(quantizedAabbMax, i)) {
/*  161 */           this.quantizedContiguousNodes.setQuantizedAabbMax(nodeIndex, i, QuantizedBvhNodes.getCoord(quantizedAabbMax, i));
/*      */         }
/*      */       }
/*      */     
/*      */     } else {
/*      */       
/*  167 */       VectorUtil.setMin(((OptimizedBvhNode)this.contiguousNodes.getQuick(nodeIndex)).aabbMinOrg, newAabbMin);
/*  168 */       VectorUtil.setMax(((OptimizedBvhNode)this.contiguousNodes.getQuick(nodeIndex)).aabbMaxOrg, newAabbMax);
/*      */     } 
/*      */   }
/*      */   
/*      */   public void swapLeafNodes(int i, int splitIndex) {
/*  173 */     if (this.useQuantization) {
/*  174 */       this.quantizedLeafNodes.swap(i, splitIndex);
/*      */     }
/*      */     else {
/*      */       
/*  178 */       OptimizedBvhNode tmp = (OptimizedBvhNode)this.leafNodes.getQuick(i);
/*  179 */       this.leafNodes.setQuick(i, this.leafNodes.getQuick(splitIndex));
/*  180 */       this.leafNodes.setQuick(splitIndex, tmp);
/*      */     } 
/*      */   }
/*      */   
/*      */   public void assignInternalNodeFromLeafNode(int internalNode, int leafNodeIndex) {
/*  185 */     if (this.useQuantization) {
/*  186 */       this.quantizedContiguousNodes.set(internalNode, this.quantizedLeafNodes, leafNodeIndex);
/*      */     } else {
/*      */       
/*  189 */       ((OptimizedBvhNode)this.contiguousNodes.getQuick(internalNode)).set((OptimizedBvhNode)this.leafNodes.getQuick(leafNodeIndex));
/*      */     } 
/*      */   }
/*      */   
/*      */   private static class NodeTriangleCallback
/*      */     extends InternalTriangleIndexCallback {
/*      */     public ObjectArrayList<OptimizedBvhNode> triangleNodes;
/*      */     private final Vector3f aabbMin;
/*      */     private final Vector3f aabbMax;
/*      */     
/*      */     public NodeTriangleCallback(ObjectArrayList<OptimizedBvhNode> triangleNodes) {
/*  200 */       this.aabbMin = new Vector3f(); this.aabbMax = new Vector3f();
/*      */       this.triangleNodes = triangleNodes;
/*      */     } public void internalProcessTriangleIndex(Vector3f[] triangle, int partId, int triangleIndex) {
/*  203 */       OptimizedBvhNode node = new OptimizedBvhNode();
/*  204 */       this.aabbMin.set(1.0E30F, 1.0E30F, 1.0E30F);
/*  205 */       this.aabbMax.set(-1.0E30F, -1.0E30F, -1.0E30F);
/*  206 */       VectorUtil.setMin(this.aabbMin, triangle[0]);
/*  207 */       VectorUtil.setMax(this.aabbMax, triangle[0]);
/*  208 */       VectorUtil.setMin(this.aabbMin, triangle[1]);
/*  209 */       VectorUtil.setMax(this.aabbMax, triangle[1]);
/*  210 */       VectorUtil.setMin(this.aabbMin, triangle[2]);
/*  211 */       VectorUtil.setMax(this.aabbMax, triangle[2]);
/*      */ 
/*      */       
/*  214 */       node.aabbMinOrg.set((Tuple3f)this.aabbMin);
/*  215 */       node.aabbMaxOrg.set((Tuple3f)this.aabbMax);
/*      */       
/*  217 */       node.escapeIndex = -1;
/*      */ 
/*      */       
/*  220 */       node.subPart = partId;
/*  221 */       node.triangleIndex = triangleIndex;
/*  222 */       this.triangleNodes.add(node);
/*      */     }
/*      */   }
/*      */   
/*      */   private static class QuantizedNodeTriangleCallback
/*      */     extends InternalTriangleIndexCallback
/*      */   {
/*      */     public QuantizedBvhNodes triangleNodes;
/*      */     public OptimizedBvh optimizedTree;
/*      */     
/*      */     public QuantizedNodeTriangleCallback(QuantizedBvhNodes triangleNodes, OptimizedBvh tree) {
/*  233 */       this.triangleNodes = triangleNodes;
/*  234 */       this.optimizedTree = tree;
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
/*      */     public void internalProcessTriangleIndex(Vector3f[] triangle, int partId, int triangleIndex) {
/*      */       // Byte code:
/*      */       //   0: invokestatic get : ()Lcom/bulletphysics/$Stack;
/*      */       //   3: astore #9
/*      */       //   5: aload #9
/*      */       //   7: invokevirtual push$javax$vecmath$Vector3f : ()V
/*      */       //   10: getstatic com/bulletphysics/collision/shapes/OptimizedBvh$QuantizedNodeTriangleCallback.$assertionsDisabled : Z
/*      */       //   13: ifne -> 31
/*      */       //   16: iload_2
/*      */       //   17: sipush #1024
/*      */       //   20: if_icmplt -> 31
/*      */       //   23: new java/lang/AssertionError
/*      */       //   26: dup
/*      */       //   27: invokespecial <init> : ()V
/*      */       //   30: athrow
/*      */       //   31: getstatic com/bulletphysics/collision/shapes/OptimizedBvh$QuantizedNodeTriangleCallback.$assertionsDisabled : Z
/*      */       //   34: ifne -> 51
/*      */       //   37: iload_3
/*      */       //   38: ldc 2097152
/*      */       //   40: if_icmplt -> 51
/*      */       //   43: new java/lang/AssertionError
/*      */       //   46: dup
/*      */       //   47: invokespecial <init> : ()V
/*      */       //   50: athrow
/*      */       //   51: getstatic com/bulletphysics/collision/shapes/OptimizedBvh$QuantizedNodeTriangleCallback.$assertionsDisabled : Z
/*      */       //   54: ifne -> 69
/*      */       //   57: iload_3
/*      */       //   58: ifge -> 69
/*      */       //   61: new java/lang/AssertionError
/*      */       //   64: dup
/*      */       //   65: invokespecial <init> : ()V
/*      */       //   68: athrow
/*      */       //   69: aload_0
/*      */       //   70: getfield triangleNodes : Lcom/bulletphysics/collision/shapes/QuantizedBvhNodes;
/*      */       //   73: invokevirtual add : ()I
/*      */       //   76: istore #4
/*      */       //   78: aload #9
/*      */       //   80: invokevirtual get$javax$vecmath$Vector3f : ()Ljavax/vecmath/Vector3f;
/*      */       //   83: astore #5
/*      */       //   85: aload #9
/*      */       //   87: invokevirtual get$javax$vecmath$Vector3f : ()Ljavax/vecmath/Vector3f;
/*      */       //   90: astore #6
/*      */       //   92: aload #5
/*      */       //   94: ldc 1.0E30
/*      */       //   96: ldc 1.0E30
/*      */       //   98: ldc 1.0E30
/*      */       //   100: invokevirtual set : (FFF)V
/*      */       //   103: aload #6
/*      */       //   105: ldc -1.0E30
/*      */       //   107: ldc -1.0E30
/*      */       //   109: ldc -1.0E30
/*      */       //   111: invokevirtual set : (FFF)V
/*      */       //   114: aload #5
/*      */       //   116: aload_1
/*      */       //   117: iconst_0
/*      */       //   118: aaload
/*      */       //   119: invokestatic setMin : (Ljavax/vecmath/Vector3f;Ljavax/vecmath/Vector3f;)V
/*      */       //   122: aload #6
/*      */       //   124: aload_1
/*      */       //   125: iconst_0
/*      */       //   126: aaload
/*      */       //   127: invokestatic setMax : (Ljavax/vecmath/Vector3f;Ljavax/vecmath/Vector3f;)V
/*      */       //   130: aload #5
/*      */       //   132: aload_1
/*      */       //   133: iconst_1
/*      */       //   134: aaload
/*      */       //   135: invokestatic setMin : (Ljavax/vecmath/Vector3f;Ljavax/vecmath/Vector3f;)V
/*      */       //   138: aload #6
/*      */       //   140: aload_1
/*      */       //   141: iconst_1
/*      */       //   142: aaload
/*      */       //   143: invokestatic setMax : (Ljavax/vecmath/Vector3f;Ljavax/vecmath/Vector3f;)V
/*      */       //   146: aload #5
/*      */       //   148: aload_1
/*      */       //   149: iconst_2
/*      */       //   150: aaload
/*      */       //   151: invokestatic setMin : (Ljavax/vecmath/Vector3f;Ljavax/vecmath/Vector3f;)V
/*      */       //   154: aload #6
/*      */       //   156: aload_1
/*      */       //   157: iconst_2
/*      */       //   158: aaload
/*      */       //   159: invokestatic setMax : (Ljavax/vecmath/Vector3f;Ljavax/vecmath/Vector3f;)V
/*      */       //   162: ldc 0.002
/*      */       //   164: fstore #7
/*      */       //   166: ldc 0.001
/*      */       //   168: fstore #8
/*      */       //   170: aload #6
/*      */       //   172: getfield x : F
/*      */       //   175: aload #5
/*      */       //   177: getfield x : F
/*      */       //   180: fsub
/*      */       //   181: ldc 0.002
/*      */       //   183: fcmpg
/*      */       //   184: ifge -> 213
/*      */       //   187: aload #6
/*      */       //   189: aload #6
/*      */       //   191: getfield x : F
/*      */       //   194: ldc 0.001
/*      */       //   196: fadd
/*      */       //   197: putfield x : F
/*      */       //   200: aload #5
/*      */       //   202: aload #5
/*      */       //   204: getfield x : F
/*      */       //   207: ldc 0.001
/*      */       //   209: fsub
/*      */       //   210: putfield x : F
/*      */       //   213: aload #6
/*      */       //   215: getfield y : F
/*      */       //   218: aload #5
/*      */       //   220: getfield y : F
/*      */       //   223: fsub
/*      */       //   224: ldc 0.002
/*      */       //   226: fcmpg
/*      */       //   227: ifge -> 256
/*      */       //   230: aload #6
/*      */       //   232: aload #6
/*      */       //   234: getfield y : F
/*      */       //   237: ldc 0.001
/*      */       //   239: fadd
/*      */       //   240: putfield y : F
/*      */       //   243: aload #5
/*      */       //   245: aload #5
/*      */       //   247: getfield y : F
/*      */       //   250: ldc 0.001
/*      */       //   252: fsub
/*      */       //   253: putfield y : F
/*      */       //   256: aload #6
/*      */       //   258: getfield z : F
/*      */       //   261: aload #5
/*      */       //   263: getfield z : F
/*      */       //   266: fsub
/*      */       //   267: ldc 0.002
/*      */       //   269: fcmpg
/*      */       //   270: ifge -> 299
/*      */       //   273: aload #6
/*      */       //   275: aload #6
/*      */       //   277: getfield z : F
/*      */       //   280: ldc 0.001
/*      */       //   282: fadd
/*      */       //   283: putfield z : F
/*      */       //   286: aload #5
/*      */       //   288: aload #5
/*      */       //   290: getfield z : F
/*      */       //   293: ldc 0.001
/*      */       //   295: fsub
/*      */       //   296: putfield z : F
/*      */       //   299: aload_0
/*      */       //   300: getfield triangleNodes : Lcom/bulletphysics/collision/shapes/QuantizedBvhNodes;
/*      */       //   303: iload #4
/*      */       //   305: aload_0
/*      */       //   306: getfield optimizedTree : Lcom/bulletphysics/collision/shapes/OptimizedBvh;
/*      */       //   309: aload #5
/*      */       //   311: invokevirtual quantizeWithClamp : (Ljavax/vecmath/Vector3f;)J
/*      */       //   314: invokevirtual setQuantizedAabbMin : (IJ)V
/*      */       //   317: aload_0
/*      */       //   318: getfield triangleNodes : Lcom/bulletphysics/collision/shapes/QuantizedBvhNodes;
/*      */       //   321: iload #4
/*      */       //   323: aload_0
/*      */       //   324: getfield optimizedTree : Lcom/bulletphysics/collision/shapes/OptimizedBvh;
/*      */       //   327: aload #6
/*      */       //   329: invokevirtual quantizeWithClamp : (Ljavax/vecmath/Vector3f;)J
/*      */       //   332: invokevirtual setQuantizedAabbMax : (IJ)V
/*      */       //   335: aload_0
/*      */       //   336: getfield triangleNodes : Lcom/bulletphysics/collision/shapes/QuantizedBvhNodes;
/*      */       //   339: iload #4
/*      */       //   341: iload_2
/*      */       //   342: bipush #21
/*      */       //   344: ishl
/*      */       //   345: iload_3
/*      */       //   346: ior
/*      */       //   347: invokevirtual setEscapeIndexOrTriangleIndex : (II)V
/*      */       //   350: aload #9
/*      */       //   352: invokevirtual pop$javax$vecmath$Vector3f : ()V
/*      */       //   355: return
/*      */       //   356: aload #9
/*      */       //   358: invokevirtual pop$javax$vecmath$Vector3f : ()V
/*      */       //   361: athrow
/*      */       // Line number table:
/*      */       //   Java source line number -> byte code offset
/*      */       //   #239	-> 10
/*      */       //   #240	-> 31
/*      */       //   #242	-> 51
/*      */       //   #244	-> 69
/*      */       //   #245	-> 78
/*      */       //   #246	-> 92
/*      */       //   #247	-> 103
/*      */       //   #248	-> 114
/*      */       //   #249	-> 122
/*      */       //   #250	-> 130
/*      */       //   #251	-> 138
/*      */       //   #252	-> 146
/*      */       //   #253	-> 154
/*      */       //   #256	-> 162
/*      */       //   #257	-> 166
/*      */       //   #258	-> 170
/*      */       //   #259	-> 187
/*      */       //   #260	-> 200
/*      */       //   #262	-> 213
/*      */       //   #263	-> 230
/*      */       //   #264	-> 243
/*      */       //   #266	-> 256
/*      */       //   #267	-> 273
/*      */       //   #268	-> 286
/*      */       //   #271	-> 299
/*      */       //   #272	-> 317
/*      */       //   #274	-> 335
/*      */       //   #275	-> 350
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   10	346	0	this	Lcom/bulletphysics/collision/shapes/OptimizedBvh$QuantizedNodeTriangleCallback;
/*      */       //   10	346	1	triangle	[Ljavax/vecmath/Vector3f;
/*      */       //   10	346	2	partId	I
/*      */       //   10	346	3	triangleIndex	I
/*      */       //   78	278	4	nodeId	I
/*      */       //   85	271	5	aabbMin	Ljavax/vecmath/Vector3f;
/*      */       //   92	264	6	aabbMax	Ljavax/vecmath/Vector3f;
/*      */       //   166	190	7	MIN_AABB_DIMENSION	F
/*      */       //   170	186	8	MIN_AABB_HALF_DIMENSION	F
/*      */       // Exception table:
/*      */       //   from	to	target	type
/*      */       //   5	356	356	finally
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
/*      */   public void build(StridingMeshInterface triangles, boolean useQuantizedAabbCompression, Vector3f _aabbMin, Vector3f _aabbMax) {
/*  279 */     .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); this.useQuantization = SYNTHETIC_LOCAL_VARIABLE_2;
/*      */ 
/*      */ 
/*      */       
/*  283 */       int numLeafNodes = 0;
/*      */       
/*  285 */       if (this.useQuantization) {
/*      */         
/*  287 */         setQuantizationValues((Vector3f)SYNTHETIC_LOCAL_VARIABLE_3, (Vector3f)SYNTHETIC_LOCAL_VARIABLE_4);
/*      */         
/*  289 */         QuantizedNodeTriangleCallback callback = new QuantizedNodeTriangleCallback(this.quantizedLeafNodes, this);
/*      */         
/*  291 */         SYNTHETIC_LOCAL_VARIABLE_1.internalProcessAllTriangles(callback, this.bvhAabbMin, this.bvhAabbMax);
/*      */ 
/*      */         
/*  294 */         numLeafNodes = this.quantizedLeafNodes.size();
/*      */         
/*  296 */         this.quantizedContiguousNodes.resize(2 * numLeafNodes);
/*      */       } else {
/*      */         
/*  299 */         NodeTriangleCallback callback = new NodeTriangleCallback(this.leafNodes);
/*      */         
/*  301 */         Vector3f aabbMin = stack.get$javax$vecmath$Vector3f();
/*  302 */         aabbMin.set(-1.0E30F, -1.0E30F, -1.0E30F);
/*  303 */         Vector3f aabbMax = stack.get$javax$vecmath$Vector3f();
/*  304 */         aabbMax.set(1.0E30F, 1.0E30F, 1.0E30F);
/*      */         
/*  306 */         SYNTHETIC_LOCAL_VARIABLE_1.internalProcessAllTriangles(callback, aabbMin, aabbMax);
/*      */ 
/*      */         
/*  309 */         numLeafNodes = this.leafNodes.size();
/*      */ 
/*      */ 
/*      */         
/*  313 */         MiscUtil.resize(this.contiguousNodes, 2 * numLeafNodes, OptimizedBvhNode.class);
/*      */       } 
/*      */       
/*  316 */       this.curNodeIndex = 0;
/*      */       
/*  318 */       buildTree(0, numLeafNodes);
/*      */ 
/*      */       
/*  321 */       if (this.useQuantization && this.SubtreeHeaders.size() == 0) {
/*  322 */         BvhSubtreeInfo subtree = new BvhSubtreeInfo();
/*  323 */         this.SubtreeHeaders.add(subtree);
/*      */         
/*  325 */         subtree.setAabbFromQuantizeNode(this.quantizedContiguousNodes, 0);
/*  326 */         subtree.rootNodeIndex = 0;
/*  327 */         subtree.subtreeSize = this.quantizedContiguousNodes.isLeafNode(0) ? 1 : this.quantizedContiguousNodes.getEscapeIndex(0);
/*      */       } 
/*      */ 
/*      */       
/*  331 */       this.subtreeHeaderCount = this.SubtreeHeaders.size();
/*      */ 
/*      */       
/*  334 */       this.quantizedLeafNodes.clear();
/*  335 */       this.leafNodes.clear(); return; }
/*  336 */     finally { stack.pop$javax$vecmath$Vector3f(); }
/*      */   
/*      */   } public void refit(StridingMeshInterface meshInterface) {
/*  339 */     .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); if (this.useQuantization) {
/*      */         
/*  341 */         Vector3f aabbMin = stack.get$javax$vecmath$Vector3f(), aabbMax = stack.get$javax$vecmath$Vector3f();
/*  342 */         SYNTHETIC_LOCAL_VARIABLE_1.calculateAabbBruteForce(aabbMin, aabbMax);
/*      */         
/*  344 */         setQuantizationValues(aabbMin, aabbMax);
/*      */         
/*  346 */         updateBvhNodes((StridingMeshInterface)SYNTHETIC_LOCAL_VARIABLE_1, 0, this.curNodeIndex, 0);
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  351 */         for (int i = 0; i < this.SubtreeHeaders.size(); i++) {
/*  352 */           BvhSubtreeInfo subtree = (BvhSubtreeInfo)this.SubtreeHeaders.getQuick(i);
/*  353 */           subtree.setAabbFromQuantizeNode(this.quantizedContiguousNodes, subtree.rootNodeIndex);
/*      */         }
/*      */       
/*      */       }
/*      */       else {
/*      */         
/*  359 */         build((StridingMeshInterface)SYNTHETIC_LOCAL_VARIABLE_1, false, null, null);
/*      */       }  return; }
/*  361 */     finally { stack.pop$javax$vecmath$Vector3f(); }
/*      */   
/*      */   } public void refitPartial(StridingMeshInterface meshInterface, Vector3f aabbMin, Vector3f aabbMax) {
/*  364 */     throw new UnsupportedOperationException();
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
/*      */   public void updateBvhNodes(StridingMeshInterface meshInterface, int firstNode, int endNode, int index) {
/*  402 */     .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); assert this.useQuantization;
/*      */       
/*  404 */       int curNodeSubPart = -1;
/*      */       
/*  406 */       Vector3f[] triangleVerts = { stack.get$javax$vecmath$Vector3f(), stack.get$javax$vecmath$Vector3f(), stack.get$javax$vecmath$Vector3f() };
/*  407 */       Vector3f aabbMin = stack.get$javax$vecmath$Vector3f(), aabbMax = stack.get$javax$vecmath$Vector3f();
/*  408 */       Vector3f meshScaling = SYNTHETIC_LOCAL_VARIABLE_1.getScaling(stack.get$javax$vecmath$Vector3f());
/*      */       
/*  410 */       VertexData data = null;
/*      */       
/*  412 */       for (int i = SYNTHETIC_LOCAL_VARIABLE_3 - 1; i >= SYNTHETIC_LOCAL_VARIABLE_2; i--) {
/*  413 */         QuantizedBvhNodes curNodes = this.quantizedContiguousNodes;
/*  414 */         int curNodeId = i;
/*      */         
/*  416 */         if (curNodes.isLeafNode(curNodeId)) {
/*      */           
/*  418 */           int nodeSubPart = curNodes.getPartId(curNodeId);
/*  419 */           int nodeTriangleIndex = curNodes.getTriangleIndex(curNodeId);
/*  420 */           if (nodeSubPart != curNodeSubPart) {
/*  421 */             if (curNodeSubPart >= 0) {
/*  422 */               SYNTHETIC_LOCAL_VARIABLE_1.unLockReadOnlyVertexBase(curNodeSubPart);
/*      */             }
/*  424 */             data = SYNTHETIC_LOCAL_VARIABLE_1.getLockedReadOnlyVertexIndexBase(nodeSubPart);
/*      */           } 
/*      */ 
/*      */           
/*  428 */           data.getTriangle(nodeTriangleIndex * 3, meshScaling, triangleVerts);
/*      */           
/*  430 */           aabbMin.set(1.0E30F, 1.0E30F, 1.0E30F);
/*  431 */           aabbMax.set(-1.0E30F, -1.0E30F, -1.0E30F);
/*  432 */           VectorUtil.setMin(aabbMin, triangleVerts[0]);
/*  433 */           VectorUtil.setMax(aabbMax, triangleVerts[0]);
/*  434 */           VectorUtil.setMin(aabbMin, triangleVerts[1]);
/*  435 */           VectorUtil.setMax(aabbMax, triangleVerts[1]);
/*  436 */           VectorUtil.setMin(aabbMin, triangleVerts[2]);
/*  437 */           VectorUtil.setMax(aabbMax, triangleVerts[2]);
/*      */           
/*  439 */           curNodes.setQuantizedAabbMin(curNodeId, quantizeWithClamp(aabbMin));
/*  440 */           curNodes.setQuantizedAabbMax(curNodeId, quantizeWithClamp(aabbMax));
/*      */         
/*      */         }
/*      */         else {
/*      */ 
/*      */           
/*  446 */           int leftChildNodeId = i + 1;
/*      */           
/*  448 */           int rightChildNodeId = this.quantizedContiguousNodes.isLeafNode(leftChildNodeId) ? (i + 2) : (i + 1 + this.quantizedContiguousNodes.getEscapeIndex(leftChildNodeId));
/*      */           
/*  450 */           for (int i2 = 0; i2 < 3; i2++) {
/*  451 */             curNodes.setQuantizedAabbMin(curNodeId, i2, this.quantizedContiguousNodes.getQuantizedAabbMin(leftChildNodeId, i2));
/*  452 */             if (curNodes.getQuantizedAabbMin(curNodeId, i2) > this.quantizedContiguousNodes.getQuantizedAabbMin(rightChildNodeId, i2)) {
/*  453 */               curNodes.setQuantizedAabbMin(curNodeId, i2, this.quantizedContiguousNodes.getQuantizedAabbMin(rightChildNodeId, i2));
/*      */             }
/*      */             
/*  456 */             curNodes.setQuantizedAabbMax(curNodeId, i2, this.quantizedContiguousNodes.getQuantizedAabbMax(leftChildNodeId, i2));
/*  457 */             if (curNodes.getQuantizedAabbMax(curNodeId, i2) < this.quantizedContiguousNodes.getQuantizedAabbMax(rightChildNodeId, i2)) {
/*  458 */               curNodes.setQuantizedAabbMax(curNodeId, i2, this.quantizedContiguousNodes.getQuantizedAabbMax(rightChildNodeId, i2));
/*      */             }
/*      */           } 
/*      */         } 
/*      */       } 
/*      */       
/*  464 */       if (curNodeSubPart >= 0)
/*  465 */         SYNTHETIC_LOCAL_VARIABLE_1.unLockReadOnlyVertexBase(curNodeSubPart);  return; }
/*      */     finally
/*  467 */     { stack.pop$javax$vecmath$Vector3f(); }
/*      */   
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
/*      */   protected void buildTree(int startIndex, int endIndex) {
/*  480 */     .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); int numIndices = SYNTHETIC_LOCAL_VARIABLE_2 - SYNTHETIC_LOCAL_VARIABLE_1;
/*  481 */       int curIndex = this.curNodeIndex;
/*      */       
/*  483 */       assert numIndices > 0;
/*      */       
/*  485 */       if (numIndices == 1) {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  492 */         assignInternalNodeFromLeafNode(this.curNodeIndex, SYNTHETIC_LOCAL_VARIABLE_1);
/*      */         
/*  494 */         this.curNodeIndex++;
/*      */         
/*      */         return;
/*      */       } 
/*      */       
/*  499 */       int splitAxis = calcSplittingAxis(SYNTHETIC_LOCAL_VARIABLE_1, SYNTHETIC_LOCAL_VARIABLE_2);
/*      */       
/*  501 */       int splitIndex = sortAndCalcSplittingIndex(SYNTHETIC_LOCAL_VARIABLE_1, SYNTHETIC_LOCAL_VARIABLE_2, splitAxis);
/*      */       
/*  503 */       int internalNodeIndex = this.curNodeIndex;
/*      */       
/*  505 */       Vector3f tmp1 = stack.get$javax$vecmath$Vector3f();
/*  506 */       tmp1.set(-1.0E30F, -1.0E30F, -1.0E30F);
/*  507 */       setInternalNodeAabbMax(this.curNodeIndex, tmp1);
/*  508 */       Vector3f tmp2 = stack.get$javax$vecmath$Vector3f();
/*  509 */       tmp2.set(1.0E30F, 1.0E30F, 1.0E30F);
/*  510 */       setInternalNodeAabbMin(this.curNodeIndex, tmp2);
/*      */       
/*  512 */       for (Object object = SYNTHETIC_LOCAL_VARIABLE_1; object < SYNTHETIC_LOCAL_VARIABLE_2; object++) {
/*  513 */         mergeInternalNodeAabb(this.curNodeIndex, getAabbMin(object), getAabbMax(object));
/*      */       }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  520 */       int leftChildNodexIndex = ++this.curNodeIndex;
/*      */ 
/*      */       
/*  523 */       buildTree(SYNTHETIC_LOCAL_VARIABLE_1, splitIndex);
/*      */       
/*  525 */       int rightChildNodexIndex = this.curNodeIndex;
/*      */       
/*  527 */       buildTree(splitIndex, SYNTHETIC_LOCAL_VARIABLE_2);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  535 */       int escapeIndex = this.curNodeIndex - curIndex;
/*      */       
/*  537 */       if (this.useQuantization) {
/*      */         
/*  539 */         int sizeQuantizedNode = QuantizedBvhNodes.getNodeSize();
/*  540 */         int treeSizeInBytes = escapeIndex * sizeQuantizedNode;
/*  541 */         if (treeSizeInBytes > 2048) {
/*  542 */           updateSubtreeHeaders(leftChildNodexIndex, rightChildNodexIndex);
/*      */         }
/*      */       } 
/*      */       
/*  546 */       setInternalNodeEscapeIndex(internalNodeIndex, escapeIndex); return; }
/*  547 */     finally { stack.pop$javax$vecmath$Vector3f(); }
/*      */   
/*      */   } protected boolean testQuantizedAabbAgainstQuantizedAabb(long aabbMin1, long aabbMax1, long aabbMin2, long aabbMax2) {
/*  550 */     int aabbMin1_0 = QuantizedBvhNodes.getCoord(aabbMin1, 0);
/*  551 */     int aabbMin1_1 = QuantizedBvhNodes.getCoord(aabbMin1, 1);
/*  552 */     int aabbMin1_2 = QuantizedBvhNodes.getCoord(aabbMin1, 2);
/*      */     
/*  554 */     int aabbMax1_0 = QuantizedBvhNodes.getCoord(aabbMax1, 0);
/*  555 */     int aabbMax1_1 = QuantizedBvhNodes.getCoord(aabbMax1, 1);
/*  556 */     int aabbMax1_2 = QuantizedBvhNodes.getCoord(aabbMax1, 2);
/*      */     
/*  558 */     int aabbMin2_0 = QuantizedBvhNodes.getCoord(aabbMin2, 0);
/*  559 */     int aabbMin2_1 = QuantizedBvhNodes.getCoord(aabbMin2, 1);
/*  560 */     int aabbMin2_2 = QuantizedBvhNodes.getCoord(aabbMin2, 2);
/*      */     
/*  562 */     int aabbMax2_0 = QuantizedBvhNodes.getCoord(aabbMax2, 0);
/*  563 */     int aabbMax2_1 = QuantizedBvhNodes.getCoord(aabbMax2, 1);
/*  564 */     int aabbMax2_2 = QuantizedBvhNodes.getCoord(aabbMax2, 2);
/*      */     
/*  566 */     boolean overlap = true;
/*  567 */     overlap = (aabbMin1_0 > aabbMax2_0 || aabbMax1_0 < aabbMin2_0) ? false : overlap;
/*  568 */     overlap = (aabbMin1_2 > aabbMax2_2 || aabbMax1_2 < aabbMin2_2) ? false : overlap;
/*  569 */     overlap = (aabbMin1_1 > aabbMax2_1 || aabbMax1_1 < aabbMin2_1) ? false : overlap;
/*  570 */     return overlap;
/*      */   }
/*      */   
/*      */   protected void updateSubtreeHeaders(int leftChildNodexIndex, int rightChildNodexIndex) {
/*  574 */     assert this.useQuantization;
/*      */ 
/*      */     
/*  577 */     int leftSubTreeSize = this.quantizedContiguousNodes.isLeafNode(leftChildNodexIndex) ? 1 : this.quantizedContiguousNodes.getEscapeIndex(leftChildNodexIndex);
/*  578 */     int leftSubTreeSizeInBytes = leftSubTreeSize * QuantizedBvhNodes.getNodeSize();
/*      */ 
/*      */     
/*  581 */     int rightSubTreeSize = this.quantizedContiguousNodes.isLeafNode(rightChildNodexIndex) ? 1 : this.quantizedContiguousNodes.getEscapeIndex(rightChildNodexIndex);
/*  582 */     int rightSubTreeSizeInBytes = rightSubTreeSize * QuantizedBvhNodes.getNodeSize();
/*      */     
/*  584 */     if (leftSubTreeSizeInBytes <= 2048) {
/*  585 */       BvhSubtreeInfo subtree = new BvhSubtreeInfo();
/*  586 */       this.SubtreeHeaders.add(subtree);
/*      */       
/*  588 */       subtree.setAabbFromQuantizeNode(this.quantizedContiguousNodes, leftChildNodexIndex);
/*  589 */       subtree.rootNodeIndex = leftChildNodexIndex;
/*  590 */       subtree.subtreeSize = leftSubTreeSize;
/*      */     } 
/*      */     
/*  593 */     if (rightSubTreeSizeInBytes <= 2048) {
/*  594 */       BvhSubtreeInfo subtree = new BvhSubtreeInfo();
/*  595 */       this.SubtreeHeaders.add(subtree);
/*      */       
/*  597 */       subtree.setAabbFromQuantizeNode(this.quantizedContiguousNodes, rightChildNodexIndex);
/*  598 */       subtree.rootNodeIndex = rightChildNodexIndex;
/*  599 */       subtree.subtreeSize = rightSubTreeSize;
/*      */     } 
/*      */ 
/*      */     
/*  603 */     this.subtreeHeaderCount = this.SubtreeHeaders.size();
/*      */   }
/*      */ 
/*      */   
/*      */   protected int sortAndCalcSplittingIndex(int startIndex, int endIndex, int splitAxis) {
/*  608 */     .Stack stack = .Stack.get(); try { int i; stack.push$javax$vecmath$Vector3f(); Object object2 = SYNTHETIC_LOCAL_VARIABLE_1;
/*  609 */       int numIndices = SYNTHETIC_LOCAL_VARIABLE_2 - SYNTHETIC_LOCAL_VARIABLE_1;
/*      */ 
/*      */       
/*  612 */       Vector3f means = stack.get$javax$vecmath$Vector3f();
/*  613 */       means.set(0.0F, 0.0F, 0.0F);
/*  614 */       Vector3f center = stack.get$javax$vecmath$Vector3f(); Object object1;
/*  615 */       for (object1 = SYNTHETIC_LOCAL_VARIABLE_1; object1 < SYNTHETIC_LOCAL_VARIABLE_2; object1++) {
/*  616 */         center.add((Tuple3f)getAabbMax(object1), (Tuple3f)getAabbMin(object1));
/*  617 */         center.scale(0.5F);
/*  618 */         means.add((Tuple3f)center);
/*      */       } 
/*  620 */       means.scale(1.0F / numIndices);
/*      */       
/*  622 */       float splitValue = VectorUtil.getCoord(means, SYNTHETIC_LOCAL_VARIABLE_3);
/*      */ 
/*      */       
/*  625 */       for (object1 = SYNTHETIC_LOCAL_VARIABLE_1; object1 < SYNTHETIC_LOCAL_VARIABLE_2; object1++) {
/*      */         
/*  627 */         center.add((Tuple3f)getAabbMax(object1), (Tuple3f)getAabbMin(object1));
/*  628 */         center.scale(0.5F);
/*      */         
/*  630 */         if (VectorUtil.getCoord(center, SYNTHETIC_LOCAL_VARIABLE_3) > splitValue) {
/*      */           
/*  632 */           swapLeafNodes(object1, object2);
/*  633 */           object2++;
/*      */         } 
/*      */       } 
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
/*  646 */       int rangeBalancedIndices = numIndices / 3;
/*  647 */       boolean unbalanced = (object2 <= SYNTHETIC_LOCAL_VARIABLE_1 + rangeBalancedIndices || object2 >= SYNTHETIC_LOCAL_VARIABLE_2 - 1 - rangeBalancedIndices);
/*      */       
/*  649 */       if (unbalanced) {
/*  650 */         i = SYNTHETIC_LOCAL_VARIABLE_1 + (numIndices >> 1);
/*      */       }
/*      */       
/*  653 */       boolean unbal = (i == SYNTHETIC_LOCAL_VARIABLE_1 || i == SYNTHETIC_LOCAL_VARIABLE_2);
/*  654 */       assert !unbal;
/*      */       
/*  656 */       return i; } finally { stack.pop$javax$vecmath$Vector3f(); }
/*      */   
/*      */   }
/*      */ 
/*      */   
/*      */   protected int calcSplittingAxis(int startIndex, int endIndex) {
/*  662 */     .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); Vector3f means = stack.get$javax$vecmath$Vector3f();
/*  663 */       means.set(0.0F, 0.0F, 0.0F);
/*  664 */       Vector3f variance = stack.get$javax$vecmath$Vector3f();
/*  665 */       variance.set(0.0F, 0.0F, 0.0F);
/*  666 */       int numIndices = SYNTHETIC_LOCAL_VARIABLE_2 - SYNTHETIC_LOCAL_VARIABLE_1;
/*      */       
/*  668 */       Vector3f center = stack.get$javax$vecmath$Vector3f(); Object object;
/*  669 */       for (object = SYNTHETIC_LOCAL_VARIABLE_1; object < SYNTHETIC_LOCAL_VARIABLE_2; object++) {
/*  670 */         center.add((Tuple3f)getAabbMax(object), (Tuple3f)getAabbMin(object));
/*  671 */         center.scale(0.5F);
/*  672 */         means.add((Tuple3f)center);
/*      */       } 
/*  674 */       means.scale(1.0F / numIndices);
/*      */       
/*  676 */       Vector3f diff2 = stack.get$javax$vecmath$Vector3f();
/*  677 */       for (object = SYNTHETIC_LOCAL_VARIABLE_1; object < SYNTHETIC_LOCAL_VARIABLE_2; object++) {
/*  678 */         center.add((Tuple3f)getAabbMax(object), (Tuple3f)getAabbMin(object));
/*  679 */         center.scale(0.5F);
/*  680 */         diff2.sub((Tuple3f)center, (Tuple3f)means);
/*      */         
/*  682 */         VectorUtil.mul(diff2, diff2, diff2);
/*  683 */         variance.add((Tuple3f)diff2);
/*      */       } 
/*  685 */       variance.scale(1.0F / (numIndices - 1.0F));
/*      */       
/*  687 */       return VectorUtil.maxAxis(variance); } finally { stack.pop$javax$vecmath$Vector3f(); }
/*      */   
/*      */   }
/*      */ 
/*      */   
/*      */   public void reportAabbOverlappingNodex(NodeOverlapCallback nodeCallback, Vector3f aabbMin, Vector3f aabbMax) {
/*  693 */     if (this.useQuantization) {
/*      */ 
/*      */ 
/*      */       
/*  697 */       long quantizedQueryAabbMin = quantizeWithClamp(aabbMin);
/*  698 */       long quantizedQueryAabbMax = quantizeWithClamp(aabbMax);
/*      */ 
/*      */       
/*  701 */       switch (this.traversalMode) {
/*      */         case STACKLESS:
/*  703 */           walkStacklessQuantizedTree(nodeCallback, quantizedQueryAabbMin, quantizedQueryAabbMax, 0, this.curNodeIndex);
/*      */           return;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*      */         case RECURSIVE:
/*  711 */           walkRecursiveQuantizedTreeAgainstQueryAabb(this.quantizedContiguousNodes, 0, nodeCallback, quantizedQueryAabbMin, quantizedQueryAabbMax);
/*      */           return;
/*      */       } 
/*      */ 
/*      */ 
/*      */       
/*      */       assert false;
/*      */     } else {
/*  719 */       walkStacklessTree(nodeCallback, aabbMin, aabbMax);
/*      */     } 
/*      */   }
/*      */   
/*      */   protected void walkStacklessTree(NodeOverlapCallback nodeCallback, Vector3f aabbMin, Vector3f aabbMax) {
/*  724 */     assert !this.useQuantization;
/*      */ 
/*      */     
/*  727 */     OptimizedBvhNode rootNode = null;
/*  728 */     int rootNode_index = 0;
/*      */     
/*  730 */     int curIndex = 0;
/*  731 */     int walkIterations = 0;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  737 */     while (curIndex < this.curNodeIndex) {
/*      */       
/*  739 */       assert walkIterations < this.curNodeIndex;
/*      */       
/*  741 */       walkIterations++;
/*      */       
/*  743 */       rootNode = (OptimizedBvhNode)this.contiguousNodes.getQuick(rootNode_index);
/*      */       
/*  745 */       boolean aabbOverlap = AabbUtil2.testAabbAgainstAabb2(aabbMin, aabbMax, rootNode.aabbMinOrg, rootNode.aabbMaxOrg);
/*  746 */       boolean isLeafNode = (rootNode.escapeIndex == -1);
/*      */ 
/*      */       
/*  749 */       if (isLeafNode && aabbOverlap) {
/*  750 */         nodeCallback.processNode(rootNode.subPart, rootNode.triangleIndex);
/*      */       }
/*      */       
/*  753 */       rootNode = null;
/*      */ 
/*      */       
/*  756 */       if (aabbOverlap || isLeafNode) {
/*  757 */         rootNode_index++;
/*  758 */         curIndex++;
/*      */         continue;
/*      */       } 
/*  761 */       int escapeIndex = ((OptimizedBvhNode)this.contiguousNodes.getQuick(rootNode_index)).escapeIndex;
/*  762 */       rootNode_index += escapeIndex;
/*  763 */       curIndex += escapeIndex;
/*      */     } 
/*      */     
/*  766 */     if (maxIterations < walkIterations) {
/*  767 */       maxIterations = walkIterations;
/*      */     }
/*      */   }
/*      */   
/*      */   protected void walkRecursiveQuantizedTreeAgainstQueryAabb(QuantizedBvhNodes currentNodes, int currentNodeId, NodeOverlapCallback nodeCallback, long quantizedQueryAabbMin, long quantizedQueryAabbMax) {
/*  772 */     assert this.useQuantization;
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  777 */     boolean aabbOverlap = testQuantizedAabbAgainstQuantizedAabb(quantizedQueryAabbMin, quantizedQueryAabbMax, currentNodes.getQuantizedAabbMin(currentNodeId), currentNodes.getQuantizedAabbMax(currentNodeId));
/*  778 */     boolean isLeafNode = currentNodes.isLeafNode(currentNodeId);
/*      */     
/*  780 */     if (aabbOverlap) {
/*  781 */       if (isLeafNode) {
/*  782 */         nodeCallback.processNode(currentNodes.getPartId(currentNodeId), currentNodes.getTriangleIndex(currentNodeId));
/*      */       }
/*      */       else {
/*      */         
/*  786 */         int leftChildNodeId = currentNodeId + 1;
/*  787 */         walkRecursiveQuantizedTreeAgainstQueryAabb(currentNodes, leftChildNodeId, nodeCallback, quantizedQueryAabbMin, quantizedQueryAabbMax);
/*      */         
/*  789 */         int rightChildNodeId = currentNodes.isLeafNode(leftChildNodeId) ? (leftChildNodeId + 1) : (leftChildNodeId + currentNodes.getEscapeIndex(leftChildNodeId));
/*  790 */         walkRecursiveQuantizedTreeAgainstQueryAabb(currentNodes, rightChildNodeId, nodeCallback, quantizedQueryAabbMin, quantizedQueryAabbMax);
/*      */       } 
/*      */     }
/*      */   }
/*      */   
/*      */   protected void walkStacklessQuantizedTreeAgainstRay(NodeOverlapCallback nodeCallback, Vector3f raySource, Vector3f rayTarget, Vector3f aabbMin, Vector3f aabbMax, int startNodeIndex, int endNodeIndex) {
/*  796 */     .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); assert this.useQuantization;
/*      */       
/*  798 */       Vector3f tmp = stack.get$javax$vecmath$Vector3f();
/*      */       
/*  800 */       Object object1 = SYNTHETIC_LOCAL_VARIABLE_6;
/*  801 */       int walkIterations = 0;
/*  802 */       int subTreeSize = SYNTHETIC_LOCAL_VARIABLE_7 - SYNTHETIC_LOCAL_VARIABLE_6;
/*      */       
/*  804 */       QuantizedBvhNodes rootNode = this.quantizedContiguousNodes;
/*  805 */       Object object2 = SYNTHETIC_LOCAL_VARIABLE_6;
/*      */ 
/*      */ 
/*      */       
/*  809 */       boolean boxBoxOverlap = false;
/*  810 */       boolean rayBoxOverlap = false;
/*      */       
/*  812 */       float lambda_max = 1.0F;
/*      */ 
/*      */       
/*  815 */       Vector3f rayFrom = stack.get$javax$vecmath$Vector3f((Vector3f)SYNTHETIC_LOCAL_VARIABLE_2);
/*  816 */       Vector3f rayDirection = stack.get$javax$vecmath$Vector3f();
/*  817 */       tmp.sub((Tuple3f)SYNTHETIC_LOCAL_VARIABLE_3, (Tuple3f)SYNTHETIC_LOCAL_VARIABLE_2);
/*  818 */       rayDirection.normalize(tmp);
/*  819 */       lambda_max = rayDirection.dot(tmp);
/*  820 */       rayDirection.x = 1.0F / rayDirection.x;
/*  821 */       rayDirection.y = 1.0F / rayDirection.y;
/*  822 */       rayDirection.z = 1.0F / rayDirection.z;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  829 */       Vector3f rayAabbMin = stack.get$javax$vecmath$Vector3f((Vector3f)SYNTHETIC_LOCAL_VARIABLE_2);
/*  830 */       Vector3f rayAabbMax = stack.get$javax$vecmath$Vector3f((Vector3f)SYNTHETIC_LOCAL_VARIABLE_2);
/*  831 */       VectorUtil.setMin(rayAabbMin, (Vector3f)SYNTHETIC_LOCAL_VARIABLE_3);
/*  832 */       VectorUtil.setMax(rayAabbMax, (Vector3f)SYNTHETIC_LOCAL_VARIABLE_3);
/*      */ 
/*      */       
/*  835 */       rayAabbMin.add((Tuple3f)SYNTHETIC_LOCAL_VARIABLE_4);
/*  836 */       rayAabbMax.add((Tuple3f)SYNTHETIC_LOCAL_VARIABLE_5);
/*      */ 
/*      */ 
/*      */       
/*  840 */       long quantizedQueryAabbMin = quantizeWithClamp(rayAabbMin);
/*  841 */       long quantizedQueryAabbMax = quantizeWithClamp(rayAabbMax);
/*      */       
/*  843 */       Vector3f bounds_0 = stack.get$javax$vecmath$Vector3f();
/*  844 */       Vector3f bounds_1 = stack.get$javax$vecmath$Vector3f();
/*  845 */       Vector3f normal = stack.get$javax$vecmath$Vector3f();
/*  846 */       float[] param = new float[1];
/*      */       
/*  848 */       while (object1 < SYNTHETIC_LOCAL_VARIABLE_7) {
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
/*  867 */         assert walkIterations < subTreeSize;
/*      */         
/*  869 */         walkIterations++;
/*      */         
/*  871 */         param[0] = 1.0F;
/*  872 */         rayBoxOverlap = false;
/*  873 */         boxBoxOverlap = testQuantizedAabbAgainstQuantizedAabb(quantizedQueryAabbMin, quantizedQueryAabbMax, rootNode.getQuantizedAabbMin(object2), rootNode.getQuantizedAabbMax(object2));
/*  874 */         boolean isLeafNode = rootNode.isLeafNode(object2);
/*  875 */         if (boxBoxOverlap) {
/*  876 */           unQuantize(bounds_0, rootNode.getQuantizedAabbMin(object2));
/*  877 */           unQuantize(bounds_1, rootNode.getQuantizedAabbMax(object2));
/*      */           
/*  879 */           bounds_0.add((Tuple3f)SYNTHETIC_LOCAL_VARIABLE_4);
/*  880 */           bounds_1.add((Tuple3f)SYNTHETIC_LOCAL_VARIABLE_5);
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
/*  892 */           rayBoxOverlap = AabbUtil2.rayAabb((Vector3f)SYNTHETIC_LOCAL_VARIABLE_2, (Vector3f)SYNTHETIC_LOCAL_VARIABLE_3, bounds_0, bounds_1, param, normal);
/*      */         } 
/*      */ 
/*      */         
/*  896 */         if (isLeafNode && rayBoxOverlap) {
/*  897 */           SYNTHETIC_LOCAL_VARIABLE_1.processNode(rootNode.getPartId(object2), rootNode.getTriangleIndex(object2));
/*      */         }
/*      */         
/*  900 */         if (rayBoxOverlap || isLeafNode) {
/*  901 */           object2++;
/*  902 */           object1++;
/*      */           continue;
/*      */         } 
/*  905 */         int escapeIndex = rootNode.getEscapeIndex(object2);
/*  906 */         int j = object2 + escapeIndex;
/*  907 */         int i = object1 + escapeIndex;
/*      */       } 
/*      */ 
/*      */       
/*  911 */       if (maxIterations < walkIterations)
/*  912 */         maxIterations = walkIterations;  return; }
/*      */     finally
/*  914 */     { stack.pop$javax$vecmath$Vector3f(); }
/*      */   
/*      */   } protected void walkStacklessQuantizedTree(NodeOverlapCallback nodeCallback, long quantizedQueryAabbMin, long quantizedQueryAabbMax, int startNodeIndex, int endNodeIndex) {
/*  917 */     assert this.useQuantization;
/*      */     
/*  919 */     int curIndex = startNodeIndex;
/*  920 */     int walkIterations = 0;
/*  921 */     int subTreeSize = endNodeIndex - startNodeIndex;
/*      */     
/*  923 */     QuantizedBvhNodes rootNode = this.quantizedContiguousNodes;
/*  924 */     int rootNode_idx = startNodeIndex;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  930 */     while (curIndex < endNodeIndex) {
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
/*  948 */       assert walkIterations < subTreeSize;
/*      */       
/*  950 */       walkIterations++;
/*  951 */       boolean aabbOverlap = testQuantizedAabbAgainstQuantizedAabb(quantizedQueryAabbMin, quantizedQueryAabbMax, rootNode.getQuantizedAabbMin(rootNode_idx), rootNode.getQuantizedAabbMax(rootNode_idx));
/*  952 */       boolean isLeafNode = rootNode.isLeafNode(rootNode_idx);
/*      */       
/*  954 */       if (isLeafNode && aabbOverlap) {
/*  955 */         nodeCallback.processNode(rootNode.getPartId(rootNode_idx), rootNode.getTriangleIndex(rootNode_idx));
/*      */       }
/*      */       
/*  958 */       if (aabbOverlap || isLeafNode) {
/*  959 */         rootNode_idx++;
/*  960 */         curIndex++;
/*      */         continue;
/*      */       } 
/*  963 */       int escapeIndex = rootNode.getEscapeIndex(rootNode_idx);
/*  964 */       rootNode_idx += escapeIndex;
/*  965 */       curIndex += escapeIndex;
/*      */     } 
/*      */ 
/*      */     
/*  969 */     if (maxIterations < walkIterations) {
/*  970 */       maxIterations = walkIterations;
/*      */     }
/*      */   }
/*      */   
/*      */   public void reportRayOverlappingNodex(NodeOverlapCallback nodeCallback, Vector3f raySource, Vector3f rayTarget) {
/*  975 */     .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); boolean fast_path = (this.useQuantization && this.traversalMode == TraversalMode.STACKLESS);
/*  976 */       if (fast_path) {
/*  977 */         Vector3f tmp = stack.get$javax$vecmath$Vector3f();
/*  978 */         tmp.set(0.0F, 0.0F, 0.0F);
/*  979 */         walkStacklessQuantizedTreeAgainstRay((NodeOverlapCallback)SYNTHETIC_LOCAL_VARIABLE_1, (Vector3f)SYNTHETIC_LOCAL_VARIABLE_2, (Vector3f)SYNTHETIC_LOCAL_VARIABLE_3, tmp, tmp, 0, this.curNodeIndex);
/*      */       }
/*      */       else {
/*      */         
/*  983 */         Vector3f aabbMin = stack.get$javax$vecmath$Vector3f((Vector3f)SYNTHETIC_LOCAL_VARIABLE_2);
/*  984 */         Vector3f aabbMax = stack.get$javax$vecmath$Vector3f((Vector3f)SYNTHETIC_LOCAL_VARIABLE_2);
/*  985 */         VectorUtil.setMin(aabbMin, (Vector3f)SYNTHETIC_LOCAL_VARIABLE_3);
/*  986 */         VectorUtil.setMax(aabbMax, (Vector3f)SYNTHETIC_LOCAL_VARIABLE_3);
/*  987 */         reportAabbOverlappingNodex((NodeOverlapCallback)SYNTHETIC_LOCAL_VARIABLE_1, aabbMin, aabbMax);
/*      */       }  return; }
/*  989 */     finally { stack.pop$javax$vecmath$Vector3f(); }
/*      */   
/*      */   } public void reportBoxCastOverlappingNodex(NodeOverlapCallback nodeCallback, Vector3f raySource, Vector3f rayTarget, Vector3f aabbMin, Vector3f aabbMax) {
/*  992 */     .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); boolean fast_path = (this.useQuantization && this.traversalMode == TraversalMode.STACKLESS);
/*  993 */       if (fast_path) {
/*  994 */         walkStacklessQuantizedTreeAgainstRay((NodeOverlapCallback)SYNTHETIC_LOCAL_VARIABLE_1, (Vector3f)SYNTHETIC_LOCAL_VARIABLE_2, (Vector3f)SYNTHETIC_LOCAL_VARIABLE_3, (Vector3f)SYNTHETIC_LOCAL_VARIABLE_4, (Vector3f)SYNTHETIC_LOCAL_VARIABLE_5, 0, this.curNodeIndex);
/*      */       
/*      */       }
/*      */       else {
/*      */         
/*  999 */         Vector3f qaabbMin = stack.get$javax$vecmath$Vector3f((Vector3f)SYNTHETIC_LOCAL_VARIABLE_2);
/* 1000 */         Vector3f qaabbMax = stack.get$javax$vecmath$Vector3f((Vector3f)SYNTHETIC_LOCAL_VARIABLE_2);
/* 1001 */         VectorUtil.setMin(qaabbMin, (Vector3f)SYNTHETIC_LOCAL_VARIABLE_3);
/* 1002 */         VectorUtil.setMax(qaabbMax, (Vector3f)SYNTHETIC_LOCAL_VARIABLE_3);
/* 1003 */         qaabbMin.add((Tuple3f)SYNTHETIC_LOCAL_VARIABLE_4);
/* 1004 */         qaabbMax.add((Tuple3f)SYNTHETIC_LOCAL_VARIABLE_5);
/* 1005 */         reportAabbOverlappingNodex((NodeOverlapCallback)SYNTHETIC_LOCAL_VARIABLE_1, qaabbMin, qaabbMax);
/*      */       }  return; }
/* 1007 */     finally { stack.pop$javax$vecmath$Vector3f(); }
/*      */   
/*      */   } public long quantizeWithClamp(Vector3f point) {
/* 1010 */     .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); assert this.useQuantization;
/*      */       
/* 1012 */       Vector3f clampedPoint = stack.get$javax$vecmath$Vector3f((Vector3f)SYNTHETIC_LOCAL_VARIABLE_1);
/* 1013 */       VectorUtil.setMax(clampedPoint, this.bvhAabbMin);
/* 1014 */       VectorUtil.setMin(clampedPoint, this.bvhAabbMax);
/*      */       
/* 1016 */       Vector3f v = stack.get$javax$vecmath$Vector3f();
/* 1017 */       v.sub((Tuple3f)clampedPoint, (Tuple3f)this.bvhAabbMin);
/* 1018 */       VectorUtil.mul(v, v, this.bvhQuantization);
/*      */       
/* 1020 */       int out0 = (int)(v.x + 0.5F) & 0xFFFF;
/* 1021 */       int out1 = (int)(v.y + 0.5F) & 0xFFFF;
/* 1022 */       int out2 = (int)(v.z + 0.5F) & 0xFFFF;
/*      */       
/* 1024 */       return out0 | out1 << 16L | out2 << 32L; } finally { stack.pop$javax$vecmath$Vector3f(); }
/*      */   
/*      */   }
/*      */   public void unQuantize(Vector3f vecOut, long vecIn) {
/* 1028 */     int vecIn0 = (int)(vecIn & 0xFFFFL);
/* 1029 */     int vecIn1 = (int)((vecIn & 0xFFFF0000L) >>> 16L);
/* 1030 */     int vecIn2 = (int)((vecIn & 0xFFFF00000000L) >>> 32L);
/*      */     
/* 1032 */     vecOut.x = vecIn0 / this.bvhQuantization.x;
/* 1033 */     vecOut.y = vecIn1 / this.bvhQuantization.y;
/* 1034 */     vecOut.z = vecIn2 / this.bvhQuantization.z;
/*      */     
/* 1036 */     vecOut.add((Tuple3f)this.bvhAabbMin);
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\bulletphysics\collision\shapes\OptimizedBvh.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */